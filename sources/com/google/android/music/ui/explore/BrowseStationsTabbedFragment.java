package com.google.android.music.ui.explore;

import com.google.wireless.android.skyjam.proto.log.client.nano.PlayMusicLogClient;

import android.database.Cursor;
import android.os.Bundle;
import android.support.v4.app.LoaderManager;
import android.support.v4.content.CursorLoader;
import android.support.v4.content.Loader;
import com.google.android.music.Factory;
import com.google.android.music.R;
import com.google.android.music.document.Document;
import com.google.android.music.provider.contracts.BrowseStationCategoryContract;
import com.google.android.music.provider.contracts.BrowseStationContract;
import com.google.android.music.ui.FragmentTabInfo;
import com.google.android.music.ui.cardlib.model.CategoryDocumentClickHandler;
import com.google.android.music.ui.common.DocumentListFragment;
import com.google.android.music.utils.MusicUtils;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes2.dex */
public class BrowseStationsTabbedFragment extends DynamicTabbedFragment implements LoaderManager.LoaderCallbacks<Cursor> {
    private static final String[] PROJECTION = {"category_id", "display_name", "category_has_sub_categories"};
    private HashMap<String, String> mNameToIdMappings = new HashMap<>();
    private int mTopCategoriesCnt;
    private String[] mTopCategoryNames;

    @Override // com.google.android.music.ui.explore.DynamicTabbedFragment, com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        if (savedInstanceState != null) {
            this.mLastSelectedTab = savedInstanceState.getInt("lastSelectedTab", 0);
        }
        getLoaderManager().initLoader(100, null, this);
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onResume() {
        super.onResume();
        Factory.getMusicEventLogger(getActivity()).startNewImpressionSession();
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public Loader<Cursor> onCreateLoader(int id, Bundle args) {
        toggleEmptyScreenVisibility(true);
        if (id == 100) {
            return new CursorLoader(getActivity(), BrowseStationCategoryContract.getTopCategoriesUri(), PROJECTION, null, null, null);
        }
        if (id == 200) {
            return new CursorLoader(getActivity(), BrowseStationContract.getStationsUri(this.mNameToIdMappings.get(this.mTopCategoryNames[0])), CategoryDocumentClickHandler.RADIO_PROJECTION, null, null, null);
        }
        StringBuilder sb = new StringBuilder(30);
        sb.append("Invalid loader id: ");
        sb.append(id);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoadFinished(Loader<Cursor> loader, Cursor data) {
        int i;
        toggleEmptyScreenVisibility(false);
        if (data == null) {
            return;
        }
        if (loader.getId() == 100) {
            int count = data.getCount();
            this.mTopCategoriesCnt = count;
            this.mTopCategoryNames = new String[count];
            if (count > 0) {
                int i2 = 0;
                while (true) {
                    i = this.mTopCategoriesCnt;
                    if (i2 >= i) {
                        break;
                    }
                    data.moveToPosition(i2);
                    if (!data.isNull(0)) {
                        String string = data.getString(0);
                        if (!data.isNull(1)) {
                            String string2 = data.getString(1);
                            this.mTopCategoryNames[i2] = string2;
                            this.mNameToIdMappings.put(string2, string);
                        }
                    }
                    i2++;
                }
                if (i == 1) {
                    getLoaderManager().initLoader(200, null, this);
                } else {
                    updateTabs();
                }
            }
        } else if (loader.getId() == 200) {
            showAllStations(data);
        } else {
            int id = loader.getId();
            StringBuilder sb = new StringBuilder(30);
            sb.append("Invalid loader id: ");
            sb.append(id);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    @Override // android.support.v4.app.LoaderManager.LoaderCallbacks
    public void onLoaderReset(Loader<Cursor> loader) {
        if (loader.getId() == 100) {
            this.mTopCategoryNames = null;
            this.mNameToIdMappings.clear();
        } else if (loader.getId() != 200) {
            int id = loader.getId();
            StringBuilder sb = new StringBuilder(30);
            sb.append("Invalid loader id: ");
            sb.append(id);
            throw new IllegalArgumentException(sb.toString());
        }
    }

    private void updateTabs() {
        int i;
        if (MusicUtils.isContextValid(getActivity())) {
            ArrayList arrayList = new ArrayList();
            int i2 = 0;
            while (true) {
                i = this.mTopCategoriesCnt;
                if (i2 >= i) {
                    break;
                }
                Bundle bundle = new Bundle();
                bundle.putString("parentCategory", this.mNameToIdMappings.get(this.mTopCategoryNames[i2]));
                bundle.putInt("parentCategoryPos", i2);
                arrayList.add(new FragmentTabInfo(this.mTopCategoryNames[i2], StationCategoryFragment.class, bundle, false));
                i2++;
            }
            if (i > 0) {
                initializeTabs(arrayList, this.mLastSelectedTab);
            }
        }
    }

    @Override // com.google.android.music.ui.BaseFragment, android.support.v4.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putInt("lastSelectedTab", getCurrentTabIndex());
    }

    private void showAllStations(Cursor cursor) {
        String str;
        if (MusicUtils.isContextValid(getActivity())) {
            ArrayList<Document> buildRadioDocumentList = CategoryDocumentClickHandler.buildRadioDocumentList(getActivity(), cursor);
            String[] strArr = this.mTopCategoryNames;
            if (strArr != null && strArr.length > 0) {
                str = this.mNameToIdMappings.get(strArr[0]);
            } else {
                str = "browse_stations_short_response";
            }
            DocumentListFragment newInstance = DocumentListFragment.newInstance(buildRadioDocumentList, Document.Type.RADIO, false, null, false, false, PlayMusicLogClient.PlaylogMusicClientExtension.Section.BROWSE_STATIONS, str, false);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new FragmentTabInfo(getString(R.string.top_menu_browse_stations), DocumentListFragment.class, newInstance.getArguments(), false));
            initializeTabs(arrayList, 0);
        }
    }
}
