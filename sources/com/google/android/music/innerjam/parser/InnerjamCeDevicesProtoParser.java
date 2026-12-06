package com.google.android.music.innerjam.parser;

import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.text.TextUtils;
import com.google.android.music.innerjam.InnerjamDocumentBuilder;
import com.google.android.music.innerjam.models.InnerjamCluster;
import com.google.android.music.innerjam.models.InnerjamItem;
import com.google.android.music.innerjam.models.InnerjamPage;
import com.google.android.music.innerjam.models.InnerjamScreen;
import com.google.android.music.log.Log;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.DebugUtils;
import com.google.internal.play.music.innerjam.v1.elements.TitleSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.CeDeviceCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.CeDeviceModuleV1Proto;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public final class InnerjamCeDevicesProtoParser {
    private static final boolean DEBUG = DebugUtils.isLoggable(DebugUtils.MusicTag.INNERJAM);
    private static final String[] PROJ = InnerjamDocumentBuilder.PROJECTION;
    private final Context mContext;

    public InnerjamCeDevicesProtoParser(Context context) {
        this.mContext = context;
    }

    public Cursor getHomePageFromCeDeviceModuleList(CeDeviceModuleV1Proto.CeDeviceModuleList moduleList, String version, boolean isExpired) {
        logd("Returning Cursor for CEDevices home page.");
        List<CeDeviceModuleV1Proto.CeDeviceModule> modulesList = moduleList.getModulesList();
        if (modulesList.size() < 1) {
            Log.e("CeDevicesProtoParser", "CeDeviceModuleList is empty.");
            return null;
        }
        return parseCeDeviceModuleToCursor(modulesList.get(0), 0, version, isExpired);
    }

    public Cursor getModuleFromCeDeviceModuleList(CeDeviceModuleV1Proto.CeDeviceModuleList moduleList, final String moduleToken, String version, boolean isExpired) {
        CeDeviceModuleV1Proto.CeDeviceModule ceDeviceModule;
        if (TextUtils.isEmpty(moduleToken)) {
            throw new IllegalArgumentException("No module token provided");
        }
        int i = 0;
        Iterator<CeDeviceModuleV1Proto.CeDeviceModule> it = moduleList.getModulesList().iterator();
        while (true) {
            if (!it.hasNext()) {
                ceDeviceModule = null;
                break;
            }
            ceDeviceModule = it.next();
            if (moduleToken.equals(ceDeviceModule.getModuleToken())) {
                break;
            }
            i++;
        }
        if (ceDeviceModule == null) {
            String valueOf = String.valueOf(moduleToken);
            logd(valueOf.length() != 0 ? "Could not find CeDeviceModule: ".concat(valueOf) : new String("Could not find CeDeviceModule: "));
            return null;
        }
        String valueOf2 = String.valueOf(moduleToken);
        logd(valueOf2.length() != 0 ? "Returning Cursor for CeDeviceModule: ".concat(valueOf2) : new String("Returning Cursor for CeDeviceModule: "));
        return parseCeDeviceModuleToCursor(ceDeviceModule, i, version, isExpired);
    }

    private Cursor parseCeDeviceModuleToCursor(CeDeviceModuleV1Proto.CeDeviceModule module, int pageIndex, String version, boolean isExpired) {
        MatrixCursor matrixCursor = new MatrixCursor(PROJ);
        InnerjamPage parseCeDeviceModuleToInnerjamPage = parseCeDeviceModuleToInnerjamPage(module, pageIndex, matrixCursor);
        if (parseCeDeviceModuleToInnerjamPage == null) {
            Log.e("CeDevicesProtoParser", "Failed to parse CeDeviceModuleList into pages.");
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(parseCeDeviceModuleToInnerjamPage);
        return setFieldsForInnerjamScreen(arrayList, matrixCursor, version, isExpired);
    }

    private InnerjamPage parseCeDeviceModuleToInnerjamPage(CeDeviceModuleV1Proto.CeDeviceModule module, int pageIndex, MatrixCursor cursor) {
        InnerjamCluster parseCeDeviceCardListToInnerjamCluster;
        if (!module.hasSection()) {
            Log.e("CeDevicesProtoParser", "Malformed CeDeviceModule - no section found");
            return null;
        }
        InnerjamPage.Builder newBuilder = InnerjamPage.newBuilder();
        String moduleToken = module.getModuleToken();
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$CeDeviceModuleV1Proto$CeDeviceSection$ContentCase[module.getSection().getContentCase().ordinal()];
        if (i == 1) {
            parseCeDeviceCardListToInnerjamCluster = parseCeDeviceCardListToInnerjamCluster(module.getSection().getCeDeviceCardList(), pageIndex, moduleToken, cursor);
        } else if (i == 2 || i == 3) {
            return null;
        } else {
            String valueOf = String.valueOf(module.getSection().getContentCase());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 33);
            sb.append("Parsing of: ");
            sb.append(valueOf);
            sb.append(" not yet implemented.");
            Log.w("CeDevicesProtoParser", sb.toString());
            parseCeDeviceCardListToInnerjamCluster = null;
        }
        ArrayList arrayList = new ArrayList();
        if (parseCeDeviceCardListToInnerjamCluster != null) {
            arrayList.add(parseCeDeviceCardListToInnerjamCluster);
        }
        if (module.hasRenderContext()) {
            newBuilder.setLogToken(module.getRenderContext().getLogToken());
        }
        return newBuilder.setClusterList(arrayList).setTitle(module.hasModuleTitle() ? module.getModuleTitle().getText() : null).setModuleToken(moduleToken).build();
    }

    private InnerjamCluster parseCeDeviceCardListToInnerjamCluster(CeDeviceCardV1Proto.CeDeviceCardList cardList, int pageIndex, String pageToken, MatrixCursor cursor) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (CeDeviceCardV1Proto.CeDeviceCardDescriptor ceDeviceCardDescriptor : cardList.getCardsList()) {
            if (parseCeDeviceCardToInnerjamDocument(ceDeviceCardDescriptor, pageIndex, pageToken, cursor)) {
                arrayList.add(InnerjamItem.newBuilder().setCursorIndex(i).build());
                i++;
            }
        }
        return InnerjamCluster.newBuilder().setClusterDisplayType(2).setItemList(arrayList).build();
    }

    private boolean parseCeDeviceCardToInnerjamDocument(CeDeviceCardV1Proto.CeDeviceCardDescriptor card, int pageIndex, String pageToken, MatrixCursor cursor) {
        String str;
        Object[] objArr = new Object[PROJ.length];
        InnerjamParserUtils.setFieldInRow(cursor, objArr, Integer.valueOf(pageIndex), "innerjam_page_pos");
        InnerjamParserUtils.setFieldInRow(cursor, objArr, pageToken, "innerjam_page_token");
        String str2 = null;
        if (!card.hasTitleSection()) {
            str = null;
        } else {
            TitleSectionV1Proto.TitleSection titleSection = card.getTitleSection();
            if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$elements$TitleSectionV1Proto$TitleSection$TitleTypeCase[titleSection.getTitleTypeCase().ordinal()] == 1) {
                str = titleSection.getTitle().getText();
            } else {
                String valueOf = String.valueOf(titleSection.getTitleTypeCase());
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 24);
                sb.append("Unsupported title type: ");
                sb.append(valueOf);
                Log.i("CeDevicesProtoParser", sb.toString());
                str = null;
            }
            int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$elements$TitleSectionV1Proto$TitleSection$SubtitleTypeCase[titleSection.getSubtitleTypeCase().ordinal()];
            if (i == 1) {
                str2 = titleSection.getSubtitle().getText();
            } else if (i != 2) {
                String valueOf2 = String.valueOf(titleSection.getSubtitleTypeCase());
                StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf2).length() + 27);
                sb2.append("Unsupported subtitle type: ");
                sb2.append(valueOf2);
                logd(sb2.toString());
            }
        }
        if (!TextUtils.isEmpty(str)) {
            InnerjamParserUtils.setFieldInRow(cursor, objArr, str, "innerjam_title");
            if (!TextUtils.isEmpty(str2)) {
                InnerjamParserUtils.setFieldInRow(cursor, objArr, str2, "innerjam_subtitle");
            }
            String moduleToken = card.getModuleToken();
            InnerjamParserUtils.setFieldInRow(cursor, objArr, moduleToken, "innerjam_module_header_token");
            InnerjamParserUtils.setFieldInRow(cursor, objArr, str, "innerjam_module_header_title");
            if (card.hasItemId()) {
                InnerjamPlayableItemIdProtoParser.setPlayableItemIdForItem(cursor, objArr, card.getItemId());
            } else {
                InnerjamParserUtils.setFieldInRow(cursor, objArr, moduleToken, "browsable_card");
            }
            if (card.hasImageReference()) {
                InnerjamImageReferenceProtoParser.setImageReferenceForItem(cursor, objArr, card.getImageReference());
            }
            cursor.addRow(objArr);
            return true;
        }
        Log.w("CeDevicesProtoParser", "CEDeviceCardDescriptor does not have a title.");
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.innerjam.parser.InnerjamCeDevicesProtoParser$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$TitleSectionV1Proto$TitleSection$SubtitleTypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$TitleSectionV1Proto$TitleSection$TitleTypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$CeDeviceModuleV1Proto$CeDeviceSection$ContentCase;

        static {
            int[] iArr = new int[TitleSectionV1Proto.TitleSection.SubtitleTypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$TitleSectionV1Proto$TitleSection$SubtitleTypeCase = iArr;
            try {
                iArr[TitleSectionV1Proto.TitleSection.SubtitleTypeCase.SUBTITLE.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$TitleSectionV1Proto$TitleSection$SubtitleTypeCase[TitleSectionV1Proto.TitleSection.SubtitleTypeCase.SUBTITLETYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            int[] iArr2 = new int[TitleSectionV1Proto.TitleSection.TitleTypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$elements$TitleSectionV1Proto$TitleSection$TitleTypeCase = iArr2;
            try {
                iArr2[TitleSectionV1Proto.TitleSection.TitleTypeCase.TITLE.ordinal()] = 1;
            } catch (NoSuchFieldError e3) {
            }
            int[] iArr3 = new int[CeDeviceModuleV1Proto.CeDeviceSection.ContentCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$CeDeviceModuleV1Proto$CeDeviceSection$ContentCase = iArr3;
            try {
                iArr3[CeDeviceModuleV1Proto.CeDeviceSection.ContentCase.CE_DEVICE_CARD_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$CeDeviceModuleV1Proto$CeDeviceSection$ContentCase[CeDeviceModuleV1Proto.CeDeviceSection.ContentCase.RECENTS.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$CeDeviceModuleV1Proto$CeDeviceSection$ContentCase[CeDeviceModuleV1Proto.CeDeviceSection.ContentCase.LIBRARY.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
        }
    }

    private ColumnIndexableCursor setFieldsForInnerjamScreen(List<InnerjamPage> pageList, MatrixCursor cursor, String version, boolean isExpired) {
        ColumnIndexableCursor newCursor = ColumnIndexableCursor.newCursor(cursor);
        InnerjamScreen.setPageListOnCursor(newCursor, pageList);
        InnerjamScreen.setInitialPageIndexOnCursor(newCursor, 0);
        InnerjamScreen.setVersionOnCursor(newCursor, version);
        InnerjamScreen.setIsStaleOnCursor(newCursor, isExpired);
        return newCursor;
    }

    private static void logd(String log) {
        if (DEBUG) {
            Log.d("CeDevicesProtoParser", log);
        }
    }
}
