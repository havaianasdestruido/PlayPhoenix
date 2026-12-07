package com.google.android.music.innerjam.parser;

import android.accounts.Account;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.innerjam.InnerjamDocumentBuilder;
import com.google.android.music.innerjam.models.InnerjamCluster;
import com.google.android.music.innerjam.models.InnerjamContextMenuItem;
import com.google.android.music.innerjam.models.InnerjamDocument;
import com.google.android.music.innerjam.models.InnerjamItem;
import com.google.android.music.innerjam.models.InnerjamPage;
import com.google.android.music.innerjam.models.InnerjamPlayButton;
import com.google.android.music.innerjam.models.InnerjamScreen;
import com.google.android.music.models.innerjam.elements.Action;
import com.google.android.music.models.innerjam.elements.ShowModule;
import com.google.android.music.models.innerjam.renderers.RenderContext;
import com.google.android.music.models.innerjam.renderers.TextButtonDescriptor;
import com.google.android.music.models.innerjam.visuals.AttributedText;
import com.google.android.music.store.ActivityEventsUtils;
import com.google.android.music.store.MusicContent;
import com.google.android.music.store.Store;
import com.google.android.music.utils.Clock;
import com.google.android.music.utils.ColorUtils;
import com.google.android.music.utils.ColumnIndexableCursor;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.PlayableItemIdUtils;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.internal.play.music.ads.v1.AdInfoV1Proto;
import com.google.internal.play.music.identifiers.v1.PlayableItemIdV1Proto;
import com.google.internal.play.music.innerjam.v1.ContentPageV1Proto;
import com.google.internal.play.music.innerjam.v1.HomePageV1Proto;
import com.google.internal.play.music.innerjam.v1.InnerJamApiV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.NumberedDescriptionSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.PlayButtonV1Proto;
import com.google.internal.play.music.innerjam.v1.elements.TitleSectionV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.ContextMenuV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.FullBleedModuleV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.HomeRecentsV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.ModuleNowCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.NowCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.NumberedItemV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.ServerRecentsV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.SquarePlayableCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.TallPlayableCardV1Proto;
import com.google.internal.play.music.innerjam.v1.renderers.WidePlayableCardV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.AttributedTextV1Proto;
import com.google.internal.play.music.innerjam.v1.visuals.ColorV1Proto;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes2.dex */
public class InnerjamProtoParser {
    private final String TAG = "InnerjamProtoParser";
    private Account mAccount;
    private ActivityEventsUtils mActivityEventsUtils;
    private final Clock mClock;
    private final Context mContext;
    private MatrixCursor mCursor;
    private int mCursorIndex;
    private String[] mProjection;

    /* loaded from: classes2.dex */
    public interface ModuleFilter {
        boolean wants(ContentPageV1Proto.ContentPage page, FullBleedModuleV1Proto.FullBleedModule module, int modulePosition);
    }

    /* loaded from: classes2.dex */
    public static class AllModulesFilter implements ModuleFilter {
        @Override // com.google.android.music.innerjam.parser.InnerjamProtoParser.ModuleFilter
        public boolean wants(ContentPageV1Proto.ContentPage page, FullBleedModuleV1Proto.FullBleedModule module, int modulePosition) {
            return true;
        }
    }

    /* loaded from: classes2.dex */
    public static class ModuleByTokenFilter implements ModuleFilter {
        private final String mModuleToken;

        public ModuleByTokenFilter(String moduleToken) {
            Preconditions.checkNotNull(moduleToken);
            this.mModuleToken = moduleToken;
        }

        @Override // com.google.android.music.innerjam.parser.InnerjamProtoParser.ModuleFilter
        public boolean wants(ContentPageV1Proto.ContentPage page, FullBleedModuleV1Proto.FullBleedModule module, int modulePosition) {
            return this.mModuleToken.equals(module.getModuleToken());
        }
    }

    public InnerjamProtoParser(ActivityEventsUtils activityEventsUtils, Context context, Clock clock) {
        this.mActivityEventsUtils = activityEventsUtils;
        this.mContext = context;
        this.mClock = clock;
    }

    public Cursor parseHomeContentFromHomeResponse(InnerJamApiV1Proto.GetHomeResponse response, String[] projection, String version, long responseFetchTime, boolean isStale, Account account) {
        return parseGetHomeResponse(response, projection, version, responseFetchTime, isStale, new AllModulesFilter(), account);
    }

    public Cursor parseModuleContentFromHomeResponse(InnerJamApiV1Proto.GetHomeResponse response, String moduleToken, String[] projection, String version, long responseFetchTime, boolean isStale, Account account) {
        return parseGetHomeResponse(response, projection, version, responseFetchTime, isStale, new ModuleByTokenFilter(moduleToken), account);
    }

    public Cursor parseGetHomeResponse(InnerJamApiV1Proto.GetHomeResponse response, String[] projection, String version, long responseFetchTime, boolean isStale, ModuleFilter moduleFilter, Account account) {
        Preconditions.checkNotNull(response);
        Preconditions.checkNotNull(projection);
        this.mProjection = projection;
        this.mCursor = new MatrixCursor(this.mProjection);
        this.mCursorIndex = 0;
        this.mAccount = account;
        if (response.hasHomeContentPage()) {
            return parseHomeContentPage(response.getHomeContentPage(), moduleFilter, version, responseFetchTime, isStale);
        }
        return null;
    }

    private static boolean isNowModule(FullBleedModuleV1Proto.FullBleedModule module) {
        return module.hasSingleSection() && FullBleedModuleV1Proto.FullBleedSection.ContentCase.NOW_CARD_LIST.equals(module.getSingleSection().getContentCase());
    }

    private static int getPageDisplayType(FullBleedModuleV1Proto.FullBleedModule module) {
        if (isNowModule(module)) {
            return 2;
        }
        if (!module.hasBackgroundImageReference()) {
            return 3;
        }
        return 1;
    }

    private boolean hasLocalRecents() {
        ColumnIndexableCursor columnIndexableCursor = null;
        try {
            columnIndexableCursor = MusicUtils.safeQuery(this.mContext, MusicContent.Recent.getRecentUri(1), new String[]{"_id"}, null, null, null);
            return columnIndexableCursor.getCount() > 0;
        } catch (MusicUtils.QueryException e) {
            return false;
        } finally {
            IOUtils.safeClose(columnIndexableCursor);
        }
    }

    private TextButtonDescriptor makeNowModuleButton(String title, String moduleToken, FullBleedModuleV1Proto.FullBleedModule module) {
        return TextButtonDescriptor.newBuilder().setRenderContext(RenderContext.newBuilder().setLogToken(String.format("fake-button-token-linking-to:%s", moduleToken)).build()).setDisplayText(AttributedText.newBuilder().setText(title).setColor(ContextCompat.getColor(this.mContext, R.color.thriller_home_module_button_text_color)).setDecorations(null).build()).setAccessibilityText(title).setClickActions(ImmutableList.of(Action.newBuilder().setShowModule(ShowModule.newBuilder().setModuleToken(moduleToken).build()).build())).setBackgroundColor(ContextCompat.getColor(this.mContext, R.color.thriller_home_module_button_background_color)).build();
    }

    private List<TextButtonDescriptor> getTextButtons(FullBleedModuleV1Proto.FullBleedModule module, List<FullBleedModuleV1Proto.FullBleedModule> wantedModules, FullBleedModuleV1Proto.FullBleedModuleList fullBleedModuleList) {
        if (isNowModule(module)) {
            Optional<String> recentsModuleToken = getRecentsModuleToken(fullBleedModuleList);
            boolean z = false;
            for (FullBleedModuleV1Proto.FullBleedModule fullBleedModule : wantedModules) {
                if (recentsModuleToken.isPresent() && fullBleedModule.getModuleToken().equals(recentsModuleToken.get())) {
                    z = true;
                }
            }
            if (recentsModuleToken.isPresent() && z) {
                return ImmutableList.of(makeNowModuleButton(this.mContext.getString(R.string.adaptive_home_recent_button_title), recentsModuleToken.get(), module));
            }
        }
        return ImmutableList.of();
    }

    private Optional<String> getRecentsModuleToken(FullBleedModuleV1Proto.FullBleedModuleList fullBleedModuleList) {
        if (!hasLocalRecents()) {
            return Optional.absent();
        }
        String recentsModuleToken = fullBleedModuleList.getRecentsModuleToken();
        if (!TextUtils.isEmpty(recentsModuleToken)) {
            return Optional.of(recentsModuleToken);
        }
        for (FullBleedModuleV1Proto.FullBleedModule fullBleedModule : fullBleedModuleList.getModulesList()) {
            if (fullBleedModule.hasSingleSection() && FullBleedModuleV1Proto.FullBleedSection.ContentCase.RECENTS.equals(fullBleedModule.getSingleSection().getContentCase())) {
                return Optional.fromNullable(fullBleedModule.getModuleToken());
            }
        }
        return Optional.absent();
    }

    Cursor parseHomeContentPage(ContentPageV1Proto.ContentPage contentPage, ModuleFilter moduleFilter, String version, long responseFetchTime, boolean isStale) {
        Preconditions.checkNotNull(contentPage);
        Preconditions.checkArgument(contentPage.getPageTypeCase().equals(ContentPageV1Proto.ContentPage.PageTypeCase.HOME_PAGE));
        HomePageV1Proto.HomePage homePage = contentPage.getHomePage();
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$HomePageV1Proto$HomePage$RendererCase[homePage.getRendererCase().ordinal()];
        if (i != 1) {
            if (i == 2) {
                if (moduleFilter instanceof ModuleByTokenFilter) {
                    return new InnerjamCeDevicesProtoParser(this.mContext).getModuleFromCeDeviceModuleList(homePage.getCeDeviceModuleList(), ((ModuleByTokenFilter) moduleFilter).mModuleToken, version, isStale);
                }
                return new InnerjamCeDevicesProtoParser(this.mContext).getHomePageFromCeDeviceModuleList(homePage.getCeDeviceModuleList(), version, isStale);
            }
            String valueOf = String.valueOf(homePage.getRendererCase());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 42);
            sb.append("Cannot handle renderer case for HomePage: ");
            sb.append(valueOf);
            Log.w("InnerjamProtoParser", sb.toString());
            return null;
        }
        return convertPageListToCursor(parseFullBleedModuleList(contentPage, homePage.getFullBleedModuleList(), moduleFilter, responseFetchTime), version, isStale);
    }

    private Cursor convertPageListToCursor(List<InnerjamPage> pageList, String version, boolean isStale) {
        if (pageList.isEmpty()) {
            return null;
        }
        ColumnIndexableCursor newCursor = ColumnIndexableCursor.newCursor(this.mCursor);
        InnerjamScreen.setPageListOnCursor(newCursor, pageList);
        int i = 0;
        for (InnerjamPage innerjamPage : pageList) {
            if (innerjamPage.getIsLandingPage()) {
                InnerjamScreen.setInitialPageIndexOnCursor(newCursor, i);
            }
            i++;
        }
        InnerjamScreen.setIsStaleOnCursor(newCursor, isStale);
        InnerjamScreen.setVersionOnCursor(newCursor, version);
        return this.mCursor;
    }

    List<InnerjamPage> parseFullBleedModuleList(ContentPageV1Proto.ContentPage contentPage, FullBleedModuleV1Proto.FullBleedModuleList fullBleedModuleList, ModuleFilter moduleFilter, long responseFetchTime) {
        HashMap hashMap;
        int argbColor;
        int argbColor2;
        int argbColor3;
        String str;
        String str2;
        int i;
        String str3;
        int i2;
        int i3;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        int i4 = 0;
        for (FullBleedModuleV1Proto.FullBleedModule fullBleedModule : fullBleedModuleList.getModulesList()) {
            hashMap2.put(fullBleedModule, Integer.valueOf(i4));
            if (moduleFilter.wants(contentPage, fullBleedModule, i4)) {
                arrayList2.add(fullBleedModule);
            }
            i4++;
        }
        int i5 = 0;
        for (FullBleedModuleV1Proto.FullBleedModule fullBleedModule2 : (Iterable<FullBleedModuleV1Proto.FullBleedModule>) (Iterable) (arrayList2)) {
            List<InnerjamCluster> parseFullBleedModule = parseFullBleedModule(fullBleedModule2, i5, responseFetchTime);
            int intValue = ((Integer) hashMap2.get(fullBleedModule2)).intValue();
            if (parseFullBleedModule.isEmpty()) {
                hashMap = hashMap2;
            } else {
                if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModuleTitleUnderlineColorTypeCase[fullBleedModule2.getModuleTitleUnderlineColorTypeCase().ordinal()] == 1) {
                    argbColor = ColorUtils.getArgbColor(fullBleedModule2.getModuleTitleUnderlineColor());
                } else {
                    argbColor = Integer.MAX_VALUE;
                }
                if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModulePaginationActiveColorTypeCase[fullBleedModule2.getModulePaginationActiveColorTypeCase().ordinal()] == 1) {
                    argbColor2 = ColorUtils.getArgbColor(fullBleedModule2.getModulePaginationActiveColor());
                } else {
                    argbColor2 = Integer.MAX_VALUE;
                }
                if (AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModulePaginationInactiveColorTypeCase[fullBleedModule2.getModulePaginationInactiveColorTypeCase().ordinal()] == 1) {
                    argbColor3 = ColorUtils.getArgbColor(fullBleedModule2.getModulePaginationInactiveColor());
                } else {
                    argbColor3 = Integer.MAX_VALUE;
                }
                hashMap = hashMap2;
                InnerjamPage.Builder clusterList = InnerjamPage.newBuilder().setPageDisplayType(getPageDisplayType(fullBleedModule2)).setTextButtons(getTextButtons(fullBleedModule2, arrayList2, fullBleedModuleList)).setClusterList(parseFullBleedModule);
                if (fullBleedModule2.hasRenderContext()) {
                    str = fullBleedModule2.getRenderContext().getLogToken();
                } else {
                    str = null;
                }
                InnerjamPage.Builder a11yText = clusterList.setLogToken(str).setModuleToken(fullBleedModule2.getModuleToken()).setA11yText(fullBleedModule2.getA11YText());
                if (fullBleedModule2.hasModuleTitle()) {
                    str2 = fullBleedModule2.getModuleTitle().getText();
                } else {
                    str2 = null;
                }
                InnerjamPage.Builder title = a11yText.setTitle(str2);
                if (fullBleedModule2.hasModuleTitle()) {
                    i = ColorUtils.getArgbColor(fullBleedModule2.getModuleTitle().getColor());
                } else {
                    i = Integer.MAX_VALUE;
                }
                InnerjamPage.Builder paginationInactiveColor = title.setTitleColor(i).setUnderlineColor(argbColor).setPaginationActiveColor(argbColor2).setPaginationInactiveColor(argbColor3);
                if (fullBleedModule2.hasModuleSubtitle()) {
                    str3 = fullBleedModule2.getModuleSubtitle().getText();
                } else {
                    str3 = null;
                }
                InnerjamPage.Builder subtitle = paginationInactiveColor.setSubtitle(str3);
                if (fullBleedModule2.hasModuleSubtitle()) {
                    i2 = ColorUtils.getArgbColor(fullBleedModule2.getModuleSubtitle().getColor());
                } else {
                    i2 = Integer.MAX_VALUE;
                }
                InnerjamPage.Builder subtitleColor = subtitle.setSubtitleColor(i2);
                if (fullBleedModule2.hasBackgroundColor()) {
                    i3 = ColorUtils.getArgbColor(fullBleedModule2.getBackgroundColor());
                } else {
                    i3 = Integer.MAX_VALUE;
                }
                arrayList.add(subtitleColor.setBackgroundColor(i3).setBackgroundArtUrl(fullBleedModule2.hasBackgroundImageReference() ? fullBleedModule2.getBackgroundImageReference().getUrl() : null).setIsLandingPage(fullBleedModuleList.getInitialModuleIndex() == intValue).build());
            }
            i5++;
            hashMap2 = hashMap;
        }
        return arrayList;
    }

    List<InnerjamCluster> parseFullBleedModule(FullBleedModuleV1Proto.FullBleedModule module, int pagePos, long responseFetchTime) {
        InnerjamCluster parseFullBleedSection;
        Preconditions.checkNotNull(module);
        ArrayList arrayList = new ArrayList();
        String moduleToken = module.getModuleToken();
        if (module.hasSingleSection() && (parseFullBleedSection = parseFullBleedSection(module.getSingleSection(), moduleToken, pagePos, responseFetchTime)) != null) {
            arrayList.add(parseFullBleedSection);
        }
        return arrayList;
    }

    InnerjamCluster parseFullBleedSection(FullBleedModuleV1Proto.FullBleedSection section, String pageToken, int pagePos, long responseFetchTime) {
        Preconditions.checkNotNull(section);
        switch (AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase[section.getContentCase().ordinal()]) {
            case 1:
                return parseHomeRecentsSection(section.getRecents(), pageToken, pagePos);
            case 2:
                return parseServerRecentsSection(section.getServerRecents(), pageToken, pagePos, responseFetchTime);
            case 3:
                return parseNumberedListSection(section.getNumberedItemList(), pageToken, pagePos);
            case 4:
                return parseSquarePlayCardListSection(section.getSquarePlayableCardList(), pageToken, pagePos);
            case 5:
                return parseNowListSection(section.getNowCardList(), pageToken, pagePos);
            case 6:
                return parseWidePlayCardListSection(section.getWidePlayableCardList(), pageToken, pagePos);
            case 7:
                return parseTallPlayCardListSection(section.getTallPlayableCardList(), pageToken, pagePos);
            default:
                Log.e("InnerjamProtoParser", "FullBleedSection content not set, has empty section");
                return null;
        }
    }

    InnerjamCluster parseHomeRecentsSection(HomeRecentsV1Proto.HomeRecents homeRecents, String pageToken, int pagePos) {
        ColumnIndexableCursor columnIndexableCursor;
        Preconditions.checkNotNull(homeRecents);
        ArrayList arrayList = new ArrayList();
        int max = Math.max(0, homeRecents.getRecentIndex());
        try {
            columnIndexableCursor = MusicUtils.safeQuery(this.mContext, MusicContent.Recent.CONTENT_URI, this.mProjection, null, null, null);
        } catch (MusicUtils.QueryException e) {
            columnIndexableCursor = null;
        } catch (Throwable th) {
            th = th;
            columnIndexableCursor = null;
        }
        try {
            if (false) { throw (MusicUtils.QueryException) null; }
            if (columnIndexableCursor.moveToPosition(max)) {
                int i = 0;
                while (true) {
                    int i2 = i + 1;
                    copyRecentCursorRowIntoDocumentCursor(columnIndexableCursor, homeRecents.getRenderContext().getLogToken(), pageToken, pagePos, i);
                    InnerjamItem.Builder newBuilder = InnerjamItem.newBuilder();
                    int i3 = this.mCursorIndex;
                    this.mCursorIndex = i3 + 1;
                    InnerjamItem build = newBuilder.setCursorIndex(i3).build();
                    if (homeRecents.hasPlayButton()) {
                        build = setPlayButtonOnItem(build, homeRecents.getPlayButton());
                    }
                    arrayList.add(build);
                    if (!columnIndexableCursor.moveToNext()) {
                        break;
                    }
                    i = i2;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            if (arrayList.isEmpty()) {
                return null;
            }
            return InnerjamCluster.newBuilder().setItemList(arrayList).setClusterDisplayType(1).build();
        } catch (MusicUtils.QueryException e2) {
            IOUtils.safeClose(columnIndexableCursor);
            return null;
        } catch (Throwable th) {
            IOUtils.safeClose(columnIndexableCursor);
            throw th;
        }
    }

    InnerjamCluster parseServerRecentsSection(ServerRecentsV1Proto.ServerRecents serverRecents, String pageToken, int pagePos, long responseFetchTime) {
        ColumnIndexableCursor columnIndexableCursor;
        Document document;
        PlayableItemIdV1Proto.PlayableItemId fromDocument;
        Preconditions.checkNotNull(serverRecents);
        ArrayList arrayList = new ArrayList();
        long minimumUnpropagatedPlayTime = this.mActivityEventsUtils.getMinimumUnpropagatedPlayTime(Store.computeAccountHash(this.mAccount));
        long min = minimumUnpropagatedPlayTime != -1 ? Math.min(responseFetchTime, minimumUnpropagatedPlayTime) : responseFetchTime;
        HashSet hashSet = new HashSet();
        ImmutableList.Builder add = ImmutableList.builder().add("ItemDate");
        for (String str : this.mProjection) {
            add.add(str);
        }
        try {
            columnIndexableCursor = MusicUtils.safeQuery(this.mContext, MusicContent.Recent.CONTENT_URI, (String[]) add.build().toArray(new String[0]), null, null, null);
            int i = 0;
            while (columnIndexableCursor.moveToNext()) {
                try {
                    try {
                        if (columnIndexableCursor.getLong("ItemDate") >= min) {
                            int i2 = i + 1;
                            copyRecentCursorRowIntoDocumentCursor(columnIndexableCursor, pageToken, pageToken, pagePos, i);
                            InnerjamItem.Builder newBuilder = InnerjamItem.newBuilder();
                            int i3 = this.mCursorIndex;
                            this.mCursorIndex = i3 + 1;
                            arrayList.add(newBuilder.setCursorIndex(i3).build());
                            InnerjamDocument document2 = InnerjamDocumentBuilder.getDocument(this.mContext, columnIndexableCursor);
                            if (document2 != null && (document = document2.getDocument()) != null && (fromDocument = PlayableItemIdUtils.fromDocument(document)) != null) {
                                hashSet.add(fromDocument);
                            }
                            i = i2;
                        }
                    } catch (Throwable th) {
                        th = th;
                        IOUtils.safeClose(columnIndexableCursor);
                        throw th;
                    }
                } catch (MusicUtils.QueryException e) {
                    e = e;
                    Log.e("InnerjamProtoParser", "Error fetching recents when populating ServerRecent section.", e);
                    IOUtils.safeClose(columnIndexableCursor);
                    return null;
                }
            }
            IOUtils.safeClose(columnIndexableCursor);
            for (SquarePlayableCardV1Proto.SquarePlayableCardDescriptor squarePlayableCardDescriptor : serverRecents.getSquarePlayableCardList().getCardsList()) {
                if (!hashSet.contains(squarePlayableCardDescriptor.getItemId())) {
                    Object[] objArr = new Object[this.mProjection.length];
                    InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, pageToken, "innerjam_page_token");
                    InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(pagePos), "innerjam_page_pos");
                    InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(i), "innerjam_pos_in_page");
                    arrayList.add(parseSquarePlayCardItem(squarePlayableCardDescriptor, objArr));
                    this.mCursor.addRow(objArr);
                    this.mCursorIndex++;
                    i++;
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return InnerjamCluster.newBuilder().setItemList(arrayList).setClusterDisplayType(1).build();
        } catch (MusicUtils.QueryException e) {
            columnIndexableCursor = null;
        } catch (Throwable th) {
            columnIndexableCursor = null;
            IOUtils.safeClose(columnIndexableCursor);
            if (th instanceof RuntimeException) { throw (RuntimeException) th; } if (th instanceof Error) { throw (Error) th; } throw new RuntimeException(th);
        }
        throw new AssertionError("Unreachable");
    }

    private void copyRecentCursorRowIntoDocumentCursor(Cursor recentCursor, String logToken, String pageToken, int pagePos, int itemPosInPage) {
        Object[] objArr = new Object[this.mProjection.length];
        int i = 0;
        while (true) {
            String[] strArr = this.mProjection;
            if (i < strArr.length) {
                int columnIndex = recentCursor.getColumnIndex(strArr[i]);
                int type = recentCursor.getType(columnIndex);
                if (type == 1) {
                    objArr[i] = Long.valueOf(recentCursor.getLong(columnIndex));
                } else if (type == 3) {
                    objArr[i] = recentCursor.getString(columnIndex);
                } else {
                    objArr[i] = null;
                }
                i++;
            } else {
                InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, logToken, "innerjam_log_token");
                InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, pageToken, "innerjam_page_token");
                InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(pagePos), "innerjam_page_pos");
                InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(itemPosInPage), "innerjam_pos_in_page");
                this.mCursor.addRow(objArr);
                return;
            }
        }
    }

    InnerjamCluster parseNumberedListSection(NumberedItemV1Proto.NumberedItemList numberedList, String pageLogToken, int pagePos) {
        Preconditions.checkNotNull(numberedList);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (NumberedItemV1Proto.NumberedItemDescriptor numberedItemDescriptor : numberedList.getItemsList()) {
            Object[] objArr = new Object[this.mProjection.length];
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, pageLogToken, "innerjam_page_token");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(pagePos), "innerjam_page_pos");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(i), "innerjam_pos_in_page");
            arrayList.add(parseNumberedItem(numberedItemDescriptor, objArr));
            this.mCursor.addRow(objArr);
            this.mCursorIndex++;
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InnerjamCluster.newBuilder().setItemList(arrayList).setClusterDisplayType(2).build();
    }

    InnerjamItem parseNumberedItem(NumberedItemV1Proto.NumberedItemDescriptor numberedItemCard, Object[] row) {
        Preconditions.checkNotNull(numberedItemCard);
        Preconditions.checkNotNull(row);
        InnerjamItem build = InnerjamItem.newBuilder().setCursorIndex(this.mCursorIndex).build();
        if (numberedItemCard.hasContextMenu()) {
            build = setContextMenuOnItem(build, numberedItemCard.getContextMenu());
        }
        if (numberedItemCard.hasImageReference()) {
            InnerjamImageReferenceProtoParser.setImageReferenceForItem(this.mCursor, row, numberedItemCard.getImageReference());
        }
        if (numberedItemCard.hasItemId()) {
            InnerjamPlayableItemIdProtoParser.setAudioIdForItem(this.mCursor, row, numberedItemCard.getItemId());
        }
        if (numberedItemCard.hasTitleSection()) {
            setTitleSectionForItem(row, numberedItemCard.getTitleSection());
        }
        if (numberedItemCard.hasNumber()) {
            setNumberForItem(row, numberedItemCard.getNumber());
        }
        if (numberedItemCard.hasRenderContext()) {
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, numberedItemCard.getRenderContext().getLogToken(), "innerjam_log_token");
        }
        setExplicitnessIconTypeForItem(row, numberedItemCard.getExplicitnessIconTypeValue());
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, numberedItemCard.getA11YText(), "innerjam_a11y_text");
        return build;
    }

    InnerjamCluster parseSquarePlayCardListSection(SquarePlayableCardV1Proto.SquarePlayableCardList gridList, String pageLogToken, int pagePos) {
        Preconditions.checkNotNull(gridList);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (SquarePlayableCardV1Proto.SquarePlayableCardDescriptor squarePlayableCardDescriptor : gridList.getCardsList()) {
            Object[] objArr = new Object[this.mProjection.length];
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, pageLogToken, "innerjam_page_token");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(pagePos), "innerjam_page_pos");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(i), "innerjam_pos_in_page");
            arrayList.add(parseSquarePlayCardItem(squarePlayableCardDescriptor, objArr));
            this.mCursor.addRow(objArr);
            this.mCursorIndex++;
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InnerjamCluster.newBuilder().setItemList(arrayList).setClusterDisplayType(1).build();
    }

    InnerjamItem parseSquarePlayCardItem(SquarePlayableCardV1Proto.SquarePlayableCardDescriptor card, Object[] row) {
        Preconditions.checkNotNull(card);
        Preconditions.checkNotNull(row);
        InnerjamItem build = InnerjamItem.newBuilder().setCursorIndex(this.mCursorIndex).build();
        if (card.hasContextMenu()) {
            build = setContextMenuOnItem(build, card.getContextMenu());
        }
        if (card.hasPlayButton()) {
            build = setPlayButtonOnItem(build, card.getPlayButton());
        }
        if (card.hasImageReference()) {
            InnerjamImageReferenceProtoParser.setImageReferenceForItem(this.mCursor, row, card.getImageReference());
        }
        if (card.hasItemId()) {
            InnerjamPlayableItemIdProtoParser.setPlayableItemIdForItem(this.mCursor, row, card.getItemId());
        }
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$SquarePlayableCardV1Proto$SquarePlayableCardDescriptor$DescriptionSectionCase[card.getDescriptionSectionCase().ordinal()];
        if (i == 1) {
            setTitleSectionForItem(row, card.getTitleSection());
        } else if (i == 2) {
            setNumberedDescriptionSectionForItem(row, card.getNumberedDescriptionSection());
        } else {
            Log.w("InnerjamProtoParser", "SquarePlayableCardDescriptor description section not set");
        }
        if (card.hasRenderContext()) {
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getRenderContext().getLogToken(), "innerjam_log_token");
        }
        setExplicitnessIconTypeForItem(row, card.getExplicitnessIconTypeValue());
        if (card.hasAdInfo()) {
            setAdInfoForItem(row, card.getAdInfo());
        }
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getDismissalKey(), "innerjam_dismissal_key");
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getA11YText(), "innerjam_a11y_text");
        return build;
    }

    InnerjamCluster parseNowListSection(NowCardV1Proto.NowCardList nowList, String pageLogToken, int pagePos) {
        Preconditions.checkNotNull(nowList);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (NowCardV1Proto.NowCardDescriptor nowCardDescriptor : nowList.getCardsList()) {
            Object[] objArr = new Object[this.mProjection.length];
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, pageLogToken, "innerjam_page_token");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(pagePos), "innerjam_page_pos");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(i), "innerjam_pos_in_page");
            arrayList.add(parseNowItem(nowCardDescriptor, objArr));
            this.mCursor.addRow(objArr);
            this.mCursorIndex++;
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InnerjamCluster.newBuilder().setItemList(arrayList).setClusterDisplayType(3).build();
    }

    InnerjamItem parseNowItem(NowCardV1Proto.NowCardDescriptor card, Object[] row) {
        Preconditions.checkNotNull(card);
        Preconditions.checkNotNull(row);
        InnerjamItem build = InnerjamItem.newBuilder().setCursorIndex(this.mCursorIndex).build();
        if (card.hasRenderContext()) {
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getRenderContext().getLogToken(), "innerjam_log_token");
        }
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$NowCardV1Proto$NowCardDescriptor$CardContentCase[card.getCardContentCase().ordinal()];
        if (i != 1) {
            if (i == 2) {
                return configurePlayableItemNowCard(card, build, row);
            }
            Log.w("InnerjamProtoParser", "NowCardDescriptor card content not set");
            return build;
        }
        return configureModuleNowCard(card, build, row);
    }

    private InnerjamItem configureModuleNowCard(NowCardV1Proto.NowCardDescriptor card, InnerjamItem item, Object[] row) {
        InnerjamItem itemCardType = setItemCardType(item, 1);
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getModuleCardDescriptor().getModuleToken(), "innerjam_module_header_token");
        if (card.getModuleCardDescriptor().hasModuleRenderContext()) {
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getModuleCardDescriptor().getModuleRenderContext().getLogToken(), "innerjam_module_header_log_token");
        }
        if (card.getModuleCardDescriptor().hasModuleTitleSection()) {
            TitleSectionV1Proto.TitleSection moduleTitleSection = card.getModuleCardDescriptor().getModuleTitleSection();
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, moduleTitleSection.getTitle().getText(), "innerjam_module_header_title");
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(ColorUtils.getArgbColor(moduleTitleSection.getTitle().getColor())), "innerjam_module_header_title_color");
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, moduleTitleSection.getSubtitle().getText(), "innerjam_module_header_subtitle");
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(ColorUtils.getArgbColor(moduleTitleSection.getSubtitle().getColor())), "innerjam_module_header_subtitle_color");
        }
        if (card.getModuleCardDescriptor().hasModuleTitleUnderlineColor()) {
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(ColorUtils.getArgbColor(card.getModuleCardDescriptor().getModuleTitleUnderlineColor())), "innerjam_module_title_underline_color");
        }
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getModuleCardDescriptor().getModuleA11YText(), "innerjam_module_header_a11y_text");
        if (card.getModuleCardDescriptor().hasModuleImageReference()) {
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getModuleCardDescriptor().getModuleImageReference().getUrl(), "innerjam_module_header_image_url");
        }
        if (card.getModuleCardDescriptor().hasModuleScrimColor()) {
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(ColorUtils.getArgbColor(card.getModuleCardDescriptor().getModuleScrimColor())), "innerjam_module_header_scrim_color");
        }
        if (card.getModuleCardDescriptor().hasItemId()) {
            InnerjamPlayableItemIdProtoParser.setPlayableItemIdForItem(this.mCursor, row, card.getModuleCardDescriptor().getItemId());
        }
        if (card.getModuleCardDescriptor().hasItemImageReference()) {
            InnerjamImageReferenceProtoParser.setImageReferenceForItem(this.mCursor, row, card.getModuleCardDescriptor().getItemImageReference());
        }
        int i = AnonymousClass1.$SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$ModuleNowCardV1Proto$ModuleNowCardDescriptor$ItemTitleSectionTypeCase[card.getModuleCardDescriptor().getItemTitleSectionTypeCase().ordinal()];
        if (i == 1) {
            setTitleSectionForItem(row, card.getModuleCardDescriptor().getItemTitleSection());
        } else if (i == 2) {
            setNumberedDescriptionSectionForItem(row, card.getModuleCardDescriptor().getItemNumberedTitleSection());
        }
        if (card.getModuleCardDescriptor().hasItemDescription()) {
            setDescriptionForItem(row, card.getModuleCardDescriptor().getItemDescription());
        }
        if (card.getModuleCardDescriptor().hasItemPlayButton()) {
            itemCardType = setPlayButtonOnItem(itemCardType, card.getModuleCardDescriptor().getItemPlayButton());
        }
        setExplicitnessIconTypeForItem(row, card.getModuleCardDescriptor().getExplicitnessIconTypeValue());
        if (card.getModuleCardDescriptor().hasAdInfo()) {
            setAdInfoForItem(row, card.getModuleCardDescriptor().getAdInfo());
        }
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getModuleCardDescriptor().getItemA11YText(), "innerjam_a11y_text");
        return itemCardType;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.music.innerjam.parser.InnerjamProtoParser$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$ContentPageV1Proto$ContentPage$PageTypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$HomePageV1Proto$HomePage$RendererCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModulePaginationActiveColorTypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModulePaginationInactiveColorTypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModuleTitleUnderlineColorTypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$ModuleNowCardV1Proto$ModuleNowCardDescriptor$ItemTitleSectionTypeCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$NowCardV1Proto$NowCardDescriptor$CardContentCase;
        static final /* synthetic */ int[] $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$SquarePlayableCardV1Proto$SquarePlayableCardDescriptor$DescriptionSectionCase;

        static {
            int[] iArr = new int[ModuleNowCardV1Proto.ModuleNowCardDescriptor.ItemTitleSectionTypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$ModuleNowCardV1Proto$ModuleNowCardDescriptor$ItemTitleSectionTypeCase = iArr;
            try {
                iArr[ModuleNowCardV1Proto.ModuleNowCardDescriptor.ItemTitleSectionTypeCase.ITEM_TITLE_SECTION.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$ModuleNowCardV1Proto$ModuleNowCardDescriptor$ItemTitleSectionTypeCase[ModuleNowCardV1Proto.ModuleNowCardDescriptor.ItemTitleSectionTypeCase.ITEM_NUMBERED_TITLE_SECTION.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$ModuleNowCardV1Proto$ModuleNowCardDescriptor$ItemTitleSectionTypeCase[ModuleNowCardV1Proto.ModuleNowCardDescriptor.ItemTitleSectionTypeCase.ITEMTITLESECTIONTYPE_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
            }
            int[] iArr2 = new int[NowCardV1Proto.NowCardDescriptor.CardContentCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$NowCardV1Proto$NowCardDescriptor$CardContentCase = iArr2;
            try {
                iArr2[NowCardV1Proto.NowCardDescriptor.CardContentCase.MODULE_CARD_DESCRIPTOR.ordinal()] = 1;
            } catch (NoSuchFieldError e4) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$NowCardV1Proto$NowCardDescriptor$CardContentCase[NowCardV1Proto.NowCardDescriptor.CardContentCase.PLAYABLE_ITEM_CARD_DESCRIPTOR.ordinal()] = 2;
            } catch (NoSuchFieldError e5) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$NowCardV1Proto$NowCardDescriptor$CardContentCase[NowCardV1Proto.NowCardDescriptor.CardContentCase.CARDCONTENT_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError e6) {
            }
            int[] iArr3 = new int[SquarePlayableCardV1Proto.SquarePlayableCardDescriptor.DescriptionSectionCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$SquarePlayableCardV1Proto$SquarePlayableCardDescriptor$DescriptionSectionCase = iArr3;
            try {
                iArr3[SquarePlayableCardV1Proto.SquarePlayableCardDescriptor.DescriptionSectionCase.TITLE_SECTION.ordinal()] = 1;
            } catch (NoSuchFieldError e7) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$SquarePlayableCardV1Proto$SquarePlayableCardDescriptor$DescriptionSectionCase[SquarePlayableCardV1Proto.SquarePlayableCardDescriptor.DescriptionSectionCase.NUMBERED_DESCRIPTION_SECTION.ordinal()] = 2;
            } catch (NoSuchFieldError e8) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$SquarePlayableCardV1Proto$SquarePlayableCardDescriptor$DescriptionSectionCase[SquarePlayableCardV1Proto.SquarePlayableCardDescriptor.DescriptionSectionCase.DESCRIPTIONSECTION_NOT_SET.ordinal()] = 3;
            } catch (NoSuchFieldError e9) {
            }
            int[] iArr4 = new int[FullBleedModuleV1Proto.FullBleedSection.ContentCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase = iArr4;
            try {
                iArr4[FullBleedModuleV1Proto.FullBleedSection.ContentCase.RECENTS.ordinal()] = 1;
            } catch (NoSuchFieldError e10) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase[FullBleedModuleV1Proto.FullBleedSection.ContentCase.SERVER_RECENTS.ordinal()] = 2;
            } catch (NoSuchFieldError e11) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase[FullBleedModuleV1Proto.FullBleedSection.ContentCase.NUMBERED_ITEM_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError e12) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase[FullBleedModuleV1Proto.FullBleedSection.ContentCase.SQUARE_PLAYABLE_CARD_LIST.ordinal()] = 4;
            } catch (NoSuchFieldError e13) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase[FullBleedModuleV1Proto.FullBleedSection.ContentCase.NOW_CARD_LIST.ordinal()] = 5;
            } catch (NoSuchFieldError e14) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase[FullBleedModuleV1Proto.FullBleedSection.ContentCase.WIDE_PLAYABLE_CARD_LIST.ordinal()] = 6;
            } catch (NoSuchFieldError e15) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase[FullBleedModuleV1Proto.FullBleedSection.ContentCase.TALL_PLAYABLE_CARD_LIST.ordinal()] = 7;
            } catch (NoSuchFieldError e16) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedSection$ContentCase[FullBleedModuleV1Proto.FullBleedSection.ContentCase.CONTENT_NOT_SET.ordinal()] = 8;
            } catch (NoSuchFieldError e17) {
            }
            int[] iArr5 = new int[FullBleedModuleV1Proto.FullBleedModule.ModulePaginationInactiveColorTypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModulePaginationInactiveColorTypeCase = iArr5;
            try {
                iArr5[FullBleedModuleV1Proto.FullBleedModule.ModulePaginationInactiveColorTypeCase.MODULE_PAGINATION_INACTIVE_COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError e18) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModulePaginationInactiveColorTypeCase[FullBleedModuleV1Proto.FullBleedModule.ModulePaginationInactiveColorTypeCase.MODULEPAGINATIONINACTIVECOLORTYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError e19) {
            }
            int[] iArr6 = new int[FullBleedModuleV1Proto.FullBleedModule.ModulePaginationActiveColorTypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModulePaginationActiveColorTypeCase = iArr6;
            try {
                iArr6[FullBleedModuleV1Proto.FullBleedModule.ModulePaginationActiveColorTypeCase.MODULE_PAGINATION_ACTIVE_COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError e20) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModulePaginationActiveColorTypeCase[FullBleedModuleV1Proto.FullBleedModule.ModulePaginationActiveColorTypeCase.MODULEPAGINATIONACTIVECOLORTYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError e21) {
            }
            int[] iArr7 = new int[FullBleedModuleV1Proto.FullBleedModule.ModuleTitleUnderlineColorTypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModuleTitleUnderlineColorTypeCase = iArr7;
            try {
                iArr7[FullBleedModuleV1Proto.FullBleedModule.ModuleTitleUnderlineColorTypeCase.MODULE_TITLE_UNDERLINE_COLOR.ordinal()] = 1;
            } catch (NoSuchFieldError e22) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$renderers$FullBleedModuleV1Proto$FullBleedModule$ModuleTitleUnderlineColorTypeCase[FullBleedModuleV1Proto.FullBleedModule.ModuleTitleUnderlineColorTypeCase.MODULETITLEUNDERLINECOLORTYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError e23) {
            }
            int[] iArr8 = new int[HomePageV1Proto.HomePage.RendererCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$HomePageV1Proto$HomePage$RendererCase = iArr8;
            try {
                iArr8[HomePageV1Proto.HomePage.RendererCase.FULL_BLEED_MODULE_LIST.ordinal()] = 1;
            } catch (NoSuchFieldError e24) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$HomePageV1Proto$HomePage$RendererCase[HomePageV1Proto.HomePage.RendererCase.CE_DEVICE_MODULE_LIST.ordinal()] = 2;
            } catch (NoSuchFieldError e25) {
            }
            int[] iArr9 = new int[ContentPageV1Proto.ContentPage.PageTypeCase.values().length];
            $SwitchMap$com$google$internal$play$music$innerjam$v1$ContentPageV1Proto$ContentPage$PageTypeCase = iArr9;
            try {
                iArr9[ContentPageV1Proto.ContentPage.PageTypeCase.HOME_PAGE.ordinal()] = 1;
            } catch (NoSuchFieldError e26) {
            }
            try {
                $SwitchMap$com$google$internal$play$music$innerjam$v1$ContentPageV1Proto$ContentPage$PageTypeCase[ContentPageV1Proto.ContentPage.PageTypeCase.PAGETYPE_NOT_SET.ordinal()] = 2;
            } catch (NoSuchFieldError e27) {
            }
        }
    }

    private InnerjamItem configurePlayableItemNowCard(NowCardV1Proto.NowCardDescriptor card, InnerjamItem item, Object[] row) {
        InnerjamItem itemCardType = setItemCardType(item, 2);
        if (card.getPlayableItemCardDescriptor().hasItemId()) {
            InnerjamPlayableItemIdProtoParser.setPlayableItemIdForItem(this.mCursor, row, card.getPlayableItemCardDescriptor().getItemId());
        }
        if (card.getPlayableItemCardDescriptor().hasImageReference()) {
            InnerjamImageReferenceProtoParser.setImageReferenceForItem(this.mCursor, row, card.getPlayableItemCardDescriptor().getImageReference());
        }
        if (card.getPlayableItemCardDescriptor().hasTitleSection()) {
            setTitleSectionForItem(row, card.getPlayableItemCardDescriptor().getTitleSection());
        }
        if (card.getPlayableItemCardDescriptor().hasPlayButton()) {
            itemCardType = setPlayButtonOnItem(itemCardType, card.getPlayableItemCardDescriptor().getPlayButton());
        }
        setExplicitnessIconTypeForItem(row, card.getPlayableItemCardDescriptor().getExplicitnessIconTypeValue());
        if (card.getPlayableItemCardDescriptor().hasAdInfo()) {
            setAdInfoForItem(row, card.getPlayableItemCardDescriptor().getAdInfo());
        }
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getPlayableItemCardDescriptor().getA11YText(), "innerjam_a11y_text");
        return itemCardType;
    }

    InnerjamCluster parseWidePlayCardListSection(WidePlayableCardV1Proto.WidePlayableCardList cardList, String pageLogToken, int pagePos) {
        Preconditions.checkNotNull(cardList);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (WidePlayableCardV1Proto.WidePlayableCardDescriptor widePlayableCardDescriptor : cardList.getCardsList()) {
            Object[] objArr = new Object[this.mProjection.length];
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, pageLogToken, "innerjam_page_token");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(pagePos), "innerjam_page_pos");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(i), "innerjam_pos_in_page");
            arrayList.add(parseWidePlayCardItem(widePlayableCardDescriptor, objArr));
            this.mCursor.addRow(objArr);
            this.mCursorIndex++;
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InnerjamCluster.newBuilder().setItemList(arrayList).setClusterDisplayType(4).build();
    }

    InnerjamCluster parseTallPlayCardListSection(TallPlayableCardV1Proto.TallPlayableCardList cardList, String pageLogToken, int pagePos) {
        Preconditions.checkNotNull(cardList);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (TallPlayableCardV1Proto.TallPlayableCardDescriptor tallPlayableCardDescriptor : cardList.getCardsList()) {
            Object[] objArr = new Object[this.mProjection.length];
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, pageLogToken, "innerjam_page_token");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(pagePos), "innerjam_page_pos");
            InnerjamParserUtils.setFieldInRow(this.mCursor, objArr, Integer.valueOf(i), "innerjam_pos_in_page");
            arrayList.add(parseTallPlayCardItem(tallPlayableCardDescriptor, objArr));
            this.mCursor.addRow(objArr);
            this.mCursorIndex++;
            i++;
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return InnerjamCluster.newBuilder().setItemList(arrayList).setClusterDisplayType(1).build();
    }

    InnerjamItem parseWidePlayCardItem(WidePlayableCardV1Proto.WidePlayableCardDescriptor card, Object[] row) {
        Preconditions.checkNotNull(card);
        Preconditions.checkNotNull(row);
        InnerjamItem build = InnerjamItem.newBuilder().setCursorIndex(this.mCursorIndex).build();
        if (card.hasContextMenu()) {
            build = setContextMenuOnItem(build, card.getContextMenu());
        }
        if (card.hasPlayButton()) {
            build = setPlayButtonOnItem(build, card.getPlayButton());
        }
        if (card.hasImageReference()) {
            InnerjamImageReferenceProtoParser.setImageReferenceForItem(this.mCursor, row, card.getImageReference());
        }
        if (card.hasItemId()) {
            InnerjamPlayableItemIdProtoParser.setPlayableItemIdForItem(this.mCursor, row, card.getItemId());
        }
        if (card.getTitleTypeCase() == WidePlayableCardV1Proto.WidePlayableCardDescriptor.TitleTypeCase.TITLE) {
            setTitleForItem(row, card.getTitle());
        }
        if (card.hasDescription()) {
            setDescriptionForItem(row, card.getDescription());
        }
        if (card.hasRenderContext()) {
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getRenderContext().getLogToken(), "innerjam_log_token");
        }
        setExplicitnessIconTypeForItem(row, card.getExplicitnessIconTypeValue());
        if (card.hasAdInfo()) {
            setAdInfoForItem(row, card.getAdInfo());
        }
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getDismissalKey(), "innerjam_dismissal_key");
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getA11YText(), "innerjam_a11y_text");
        return build;
    }

    InnerjamItem parseTallPlayCardItem(TallPlayableCardV1Proto.TallPlayableCardDescriptor card, Object[] row) {
        Preconditions.checkNotNull(card);
        Preconditions.checkNotNull(row);
        InnerjamItem build = InnerjamItem.newBuilder().setCursorIndex(this.mCursorIndex).build();
        if (card.hasContextMenu()) {
            build = setContextMenuOnItem(build, card.getContextMenu());
        }
        if (card.hasPlayButton()) {
            build = setPlayButtonOnItem(build, card.getPlayButton());
        }
        if (card.hasImageReference()) {
            InnerjamImageReferenceProtoParser.setImageReferenceForItem(this.mCursor, row, card.getImageReference());
        }
        if (card.hasItemId()) {
            InnerjamPlayableItemIdProtoParser.setPlayableItemIdForItem(this.mCursor, row, card.getItemId());
        }
        if (card.hasTitleSection()) {
            if (card.getTitleSection().getTitleTypeCase() == TitleSectionV1Proto.TitleSection.TitleTypeCase.TITLE) {
                setTitleForItem(row, card.getTitleSection().getTitle());
            }
            if (card.getTitleSection().getSubtitleTypeCase() == TitleSectionV1Proto.TitleSection.SubtitleTypeCase.SUBTITLE) {
                setSubTitleForItem(row, card.getTitleSection().getSubtitle());
            }
        }
        if (card.hasDescription()) {
            setDescriptionForItem(row, card.getDescription());
        }
        if (card.hasRenderContext()) {
            InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getRenderContext().getLogToken(), "innerjam_log_token");
        }
        setExplicitnessIconTypeForItem(row, card.getExplicitnessIconTypeValue());
        if (card.hasAdInfo()) {
            setAdInfoForItem(row, card.getAdInfo());
        }
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getDismissalKey(), "innerjam_dismissal_key");
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, card.getA11YText(), "innerjam_a11y_text");
        return build;
    }

    void setNumberedDescriptionSectionForItem(Object[] row, NumberedDescriptionSectionV1Proto.NumberedDescriptionSection numberedDescriptionSection) {
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(numberedDescriptionSection);
        if (numberedDescriptionSection.hasTitleSection()) {
            setTitleSectionForItem(row, numberedDescriptionSection.getTitleSection());
        }
        if (numberedDescriptionSection.hasNumber()) {
            setNumberForItem(row, numberedDescriptionSection.getNumber());
        }
        if (numberedDescriptionSection.hasNumberBackgroundColor()) {
            setNumberBackgroundColorForItem(row, numberedDescriptionSection.getNumberBackgroundColor());
        }
    }

    void setTitleSectionForItem(Object[] row, TitleSectionV1Proto.TitleSection titleSection) {
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(titleSection);
        setTitleForItem(row, titleSection.getTitle());
        setSubTitleForItem(row, titleSection.getSubtitle());
    }

    void setTitleForItem(Object[] row, AttributedTextV1Proto.AttributedText title) {
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(title);
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, title.getText(), "innerjam_title");
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(ColorUtils.getArgbColor(title.getColor())), "innerjam_title_color");
    }

    void setSubTitleForItem(Object[] row, AttributedTextV1Proto.AttributedText subTitle) {
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(subTitle);
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, subTitle.getText(), "innerjam_subtitle");
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(ColorUtils.getArgbColor(subTitle.getColor())), "innerjam_subtitle_color");
    }

    void setExplicitnessIconTypeForItem(Object[] row, int explicitnessType) {
        Preconditions.checkNotNull(row);
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(explicitnessType), "innerjam_explicitness_icon_type");
    }

    void setAdInfoForItem(Object[] row, AdInfoV1Proto.AdInfo adInfo) {
        Preconditions.checkNotNull(row);
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, adInfo.toByteArray(), "innerjam_ad_info");
    }

    void setDescriptionForItem(Object[] row, AttributedTextV1Proto.AttributedText description) {
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(description);
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, description.getText(), "innerjam_description");
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(ColorUtils.getArgbColor(description.getColor())), "innerjam_description_color");
    }

    void setNumberForItem(Object[] row, AttributedTextV1Proto.AttributedText number) {
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(number);
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, number.getText(), "innerjam_number");
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(ColorUtils.getArgbColor(number.getColor())), "innerjam_number_color");
    }

    void setNumberBackgroundColorForItem(Object[] row, ColorV1Proto.Color color) {
        Preconditions.checkNotNull(row);
        Preconditions.checkNotNull(color);
        InnerjamParserUtils.setFieldInRow(this.mCursor, row, Integer.valueOf(ColorUtils.getArgbColor(color)), "innerjam_number_background_color");
    }

    InnerjamItem setContextMenuOnItem(InnerjamItem item, ContextMenuV1Proto.ContextMenuDescriptor contextMenu) {
        Preconditions.checkNotNull(item);
        Preconditions.checkNotNull(contextMenu);
        ArrayList arrayList = new ArrayList();
        for (ContextMenuV1Proto.ContextMenuItemDescriptor contextMenuItemDescriptor : contextMenu.getItemsList()) {
            if (InnerjamContextMenuItem.isValid(contextMenuItemDescriptor)) {
                arrayList.add(InnerjamContextMenuItem.newBuilder().setRenderContext(RenderContext.fromProto(contextMenuItemDescriptor.getRenderContext())).setDisplayText(contextMenuItemDescriptor.getDisplayText()).setA11yText(contextMenuItemDescriptor.getA11YText()).setClickAction(Action.fromProto(contextMenuItemDescriptor.getClickAction())).build());
            }
        }
        if (arrayList.isEmpty()) {
            return item;
        }
        return item.toBuilder().setContextMenuItemList(arrayList).build();
    }

    private InnerjamItem setItemCardType(InnerjamItem item, int type) {
        return item.toBuilder().setCardType(type).build();
    }

    InnerjamItem setPlayButtonOnItem(InnerjamItem item, PlayButtonV1Proto.PlayButton playButton) {
        int i;
        int i2;
        Preconditions.checkNotNull(item);
        Preconditions.checkNotNull(playButton);
        PlayButtonV1Proto.PlayButtonSize buttonSize = playButton.getButtonSize();
        if (!playButton.hasBackgroundColor()) {
            i = -1;
        } else {
            i = ColorUtils.getArgbColor(playButton.getBackgroundColor());
        }
        if (!playButton.hasForegroundColor()) {
            i2 = -1;
        } else {
            i2 = ColorUtils.getArgbColor(playButton.getForegroundColor());
        }
        return item.toBuilder().setPlayButton(InnerjamPlayButton.newBuilder().setBackgroundColor(i).setForegroundColor(i2).setRingColor(playButton.hasRingColor() ? ColorUtils.getArgbColor(playButton.getRingColor()) : -1).setSize(buttonSize).build()).build();
    }
}
