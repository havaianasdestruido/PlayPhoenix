package com.google.android.music.ui.settings;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.DialogFragment;
import android.support.v4.app.FragmentActivity;
import android.support.v4.util.Pair;
import android.support.v7.app.AlertDialog;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.music.Feature;
import com.google.android.music.R;
import com.google.android.music.download.cache.CacheLocation;
import com.google.android.music.download.cache.CacheLocationManager;
import com.google.android.music.download.cache.CacheUtils;
import com.google.android.music.preferences.MusicPreferences;
import com.google.android.music.ui.UIStateManager;
import com.google.android.music.utils.DebugUtils;
import com.google.android.music.utils.IOUtils;
import com.google.android.music.utils.MusicUtils;
import com.google.android.music.utils.async.AsyncRunner;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;

/* loaded from: classes2.dex */
public class SDCardSelectorFragment extends DialogFragment implements AdapterView.OnItemClickListener {
    private static final boolean LOGV = DebugUtils.isLoggable(DebugUtils.MusicTag.CACHE);
    private CacheLocation mCurrentLocation;
    private ListView mListView;
    private List<CacheLocation> mLocationList;
    private CacheLocationManager mLocationManager;
    private float mUnavailableOpacity;
    private String[] mUnitStrings;
    public Comparator<CacheLocation> SIZE_SORT_COMPARATOR = new Comparator<CacheLocation>() { // from class: com.google.android.music.ui.settings.SDCardSelectorFragment.1
        @Override // java.util.Comparator
        public int compare(CacheLocation a2, CacheLocation b) {
            CacheLocationManager.VolumeInformation volumeInformation = SDCardSelectorFragment.this.mLocationManager.getVolumeInformation(a2);
            CacheLocationManager.VolumeInformation volumeInformation2 = SDCardSelectorFragment.this.mLocationManager.getVolumeInformation(b);
            return (int) (volumeInformation2.getFreeSpaceInMegaBytes() - volumeInformation.getFreeSpaceInMegaBytes());
        }
    };
    private boolean mShowMissingCard = false;
    private boolean mShowCardCapability = false;
    private boolean mEnableDebugUi = false;
    private Object mFakeRowObject = new Object();
    private BaseAdapter mListAdapter = new BaseAdapter() { // from class: com.google.android.music.ui.settings.SDCardSelectorFragment.3
        @Override // android.widget.Adapter
        public int getCount() {
            if (SDCardSelectorFragment.this.mLocationList == null) {
                return 0;
            }
            int size = SDCardSelectorFragment.this.mLocationList.size();
            if ((size == 1 && SDCardSelectorFragment.this.mShowCardCapability) || SDCardSelectorFragment.this.mShowMissingCard) {
                return size + 1;
            }
            return size;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            return i < SDCardSelectorFragment.this.mLocationList.size() ? SDCardSelectorFragment.this.mLocationList.get(i) : SDCardSelectorFragment.this.mFakeRowObject;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return getItem(i).hashCode();
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            ViewHolder viewHolder;
            if (view == null) {
                LayoutInflater from = LayoutInflater.from(SDCardSelectorFragment.this.getActivity());
                if (SDCardSelectorFragment.this.mEnableDebugUi && SDCardSelectorFragment.LOGV) {
                    viewHolder = new DebugViewHolder();
                } else {
                    viewHolder = new ViewHolder();
                }
                view = viewHolder.createView(from, viewGroup);
            }
            ViewHolder viewHolder2 = (ViewHolder) view.getTag();
            if (getItem(i) == SDCardSelectorFragment.this.mFakeRowObject) {
                viewHolder2.showFake();
            } else {
                viewHolder2.update((CacheLocation) getItem(i));
            }
            return view;
        }
    };

    @Override // android.support.v4.app.DialogFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        boolean z = true;
        boolean z2 = Feature.get().isMusicDebugLogEnabled(getContext()) && LOGV;
        this.mEnableDebugUi = z2;
        if (LOGV) {
            String valueOf = String.valueOf(z2 ? "enabled" : "disabled");
            Log.i("SDCardSelectorFragment", valueOf.length() != 0 ? "Debug UI is ".concat(valueOf) : new String("Debug UI is "));
        }
        this.mLocationManager = CacheLocationManager.getInstance(getActivity());
        init();
        this.mUnitStrings = IOUtils.getSizeUnitStrings(getActivity());
        UUID selectedStorageVolumeId = null;
        try {
            selectedStorageVolumeId = UIStateManager.getInstance(getActivity()).getPrefs().getSelectedStorageVolumeId();
        } catch (Throwable e2) {
        }
        CacheLocation knownLocationByID = this.mLocationManager.getKnownLocationByID(selectedStorageVolumeId);
        this.mCurrentLocation = knownLocationByID;
        this.mShowMissingCard = (selectedStorageVolumeId == null || knownLocationByID != null) ? false : false;
        if (this.mCurrentLocation == null) {
            this.mCurrentLocation = this.mLocationManager.getInternal(getActivity());
        }
        this.mShowCardCapability = this.mLocationManager.deviceHasExternalStorage();
        this.mUnavailableOpacity = getResources().getInteger(R.integer.unavailable_card_opacity) / 100.0f;
    }

    @Override // android.support.v4.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        View inflate = LayoutInflater.from(getActivity()).inflate(R.layout.sdcard_selector, (ViewGroup) null);
        MusicPreferences prefs = UIStateManager.getInstance().getPrefs();
        ListView listView = (ListView) inflate.findViewById(R.id.list);
        this.mListView = listView;
        listView.setAdapter((ListAdapter) this.mListAdapter);
        this.mListView.setOnItemClickListener(this);
        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity());
        builder.setTitle(R.string.sdcard_dialog_title);
        builder.setView(inflate);
        if (LOGV) {
            String valueOf = null;
            try {
                valueOf = String.valueOf(prefs.getSelectedStorageVolumeId());
            } catch (Throwable e2) {
            }
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 38);
            sb.append("current secondary external storage is ");
            sb.append(valueOf);
            Log.v("SDCardSelectorFragment", sb.toString());
        }
        AlertDialog create = builder.create();
        create.setCanceledOnTouchOutside(true);
        return create;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean checkLocation(CacheLocation loc) {
        CacheLocationManager.VolumeInformation volumeInformation = this.mLocationManager.getVolumeInformation(loc);
        CacheLocationManager.StorageMetadata storageMetadata = this.mLocationManager.getStorageMetadata(loc);
        return (!storageMetadata.isEmulated() || storageMetadata.isRemovable()) && ((volumeInformation.getFreeSpaceInMegaBytes() > 500L ? 1 : (volumeInformation.getFreeSpaceInMegaBytes() == 500L ? 0 : -1)) > 0 || loc.hasMusicFiles());
    }

    private void init() {
        MusicUtils.runAsyncWithCallback(new AsyncRunner() { // from class: com.google.android.music.ui.settings.SDCardSelectorFragment.2
            List<CacheLocation> mLocations;

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void backgroundTask() {
                this.mLocations = new ArrayList();
                for (CacheLocation cacheLocation : CacheLocationManager.getInstance(SDCardSelectorFragment.this.getActivity()).getKnownUsableLocations()) {
                    if (SDCardSelectorFragment.this.checkLocation(cacheLocation)) {
                        this.mLocations.add(cacheLocation);
                    }
                }
                Collections.sort(this.mLocations, SDCardSelectorFragment.this.SIZE_SORT_COMPARATOR);
            }

            @Override // com.google.android.music.utils.async.AsyncRunner
            public void taskCompleted() {
                SDCardSelectorFragment.this.mLocationList = this.mLocations;
                SDCardSelectorFragment.this.updateList();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateList() {
        this.mListAdapter.notifyDataSetChanged();
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        super.onDismiss(dialog);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* loaded from: classes2.dex */
    private class ViewHolder {
        TextView mDescriptionView;
        RadioButton mRadioButton;
        private View mRootView;
        TextView mSizeView;

        private ViewHolder() {
        }

        void update(CacheLocation location) {
            this.mRootView.setAlpha(1.0f);
            setDescription(formatDescriptionLine(location));
            this.mSizeView.setText(formatStorageSize(location));
            this.mRadioButton.setChecked(!SDCardSelectorFragment.this.mShowMissingCard && location.equals(SDCardSelectorFragment.this.mCurrentLocation));
        }

        void setDescription(String description) {
            this.mDescriptionView.setText(description);
        }

        View createView(LayoutInflater inflater, ViewGroup parent) {
            View inflate = inflater.inflate(R.layout.simple_list_item_2_single_choice, parent, false);
            bindBaseViews(inflate);
            inflate.setTag(this);
            return inflate;
        }

        void bindBaseViews(View v) {
            this.mRootView = v;
            this.mDescriptionView = (TextView) v.findViewById(16908308);
            this.mSizeView = (TextView) v.findViewById(16908309);
            this.mRadioButton = (RadioButton) v.findViewById(R.id.radio);
        }

        String formatDescriptionLine(CacheLocation location) {
            return SDCardSelectorFragment.this.mLocationManager.getStorageMetadata(location).getDescription(SDCardSelectorFragment.this.getContext(), this instanceof DebugViewHolder, location);
        }

        String formatStorageSize(CacheLocation loc) {
            Pair<String, String> readableFileSize = IOUtils.readableFileSize(SDCardSelectorFragment.this.mLocationManager.getVolumeInformation(loc).getFreeSpace(), SDCardSelectorFragment.this.mUnitStrings);
            return SDCardSelectorFragment.this.getString(R.string.sdcard_space_formatting, readableFileSize.first, readableFileSize.second);
        }

        void showFake() {
            this.mRootView.setAlpha(SDCardSelectorFragment.this.mUnavailableOpacity);
            if (SDCardSelectorFragment.this.mShowMissingCard) {
                Pair<String, String> readableFileSize = IOUtils.readableFileSize(UIStateManager.getInstance(SDCardSelectorFragment.this.getActivity()).getPrefs().getSelectedStorageVolumeCapacity(), SDCardSelectorFragment.this.mUnitStrings);
                this.mDescriptionView.setText(SDCardSelectorFragment.this.getString(R.string.sdcard_external_storage, readableFileSize.first, readableFileSize.second));
                this.mSizeView.setText(R.string.sdcard_missing_nocard_message);
            } else {
                this.mDescriptionView.setText(R.string.sdcard_missing_nodevice);
                this.mSizeView.setText(R.string.sdcard_missing_nodevice_message);
            }
            this.mRadioButton.setChecked(SDCardSelectorFragment.this.mShowMissingCard);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes2.dex */
    public class DebugViewHolder extends ViewHolder {
        TextView mDiscoveryMethodView;
        TextView mMountPointView;
        TextView mPathView;
        TextView mStorageTypeView;

        private DebugViewHolder() {
            super();
        }

        @Override // com.google.android.music.ui.settings.SDCardSelectorFragment.ViewHolder
        void update(CacheLocation location) {
            super.update(location);
            CacheLocationManager.StorageMetadata storageMetadata = SDCardSelectorFragment.this.mLocationManager.getStorageMetadata(location);
            String str = "";
            if (storageMetadata != null) {
                TextView textView = this.mDiscoveryMethodView;
                String valueOf = String.valueOf(TextUtils.join(", ", storageMetadata.getDiscoveryMethods()));
                textView.setText(valueOf.length() != 0 ? "Discovered by: ".concat(valueOf) : new String("Discovered by: "));
                TextView textView2 = this.mMountPointView;
                String valueOf2 = String.valueOf(storageMetadata.getMountPoint());
                textView2.setText(valueOf2.length() != 0 ? "Mounted at: ".concat(valueOf2) : new String("Mounted at: "));
                if (storageMetadata.isEmulated()) {
                    str = " storage is Emulated";
                }
            }
            TextView textView3 = this.mPathView;
            String valueOf3 = String.valueOf(location.getPath().getAbsolutePath());
            textView3.setText(valueOf3.length() != 0 ? "Path to cache: ".concat(valueOf3) : new String("Path to cache: "));
            TextView textView4 = this.mStorageTypeView;
            String valueOf4 = String.valueOf(location.getStorageType());
            StringBuilder sb = new StringBuilder(String.valueOf(valueOf4).length() + 14 + String.valueOf(str).length());
            sb.append("Storage Type: ");
            sb.append(valueOf4);
            sb.append(str);
            textView4.setText(sb.toString());
        }

        @Override // com.google.android.music.ui.settings.SDCardSelectorFragment.ViewHolder
        View createView(LayoutInflater inflater, ViewGroup parent) {
            View inflate = inflater.inflate(R.layout.simple_list_item_debug_single_choice, parent, false);
            bindBaseViews(inflate);
            this.mPathView = (TextView) inflate.findViewById(R.id.text3);
            this.mMountPointView = (TextView) inflate.findViewById(R.id.text4);
            this.mDiscoveryMethodView = (TextView) inflate.findViewById(R.id.text5);
            this.mStorageTypeView = (TextView) inflate.findViewById(R.id.text6);
            inflate.setTag(this);
            return inflate;
        }

        @Override // com.google.android.music.ui.settings.SDCardSelectorFragment.ViewHolder
        String formatStorageSize(CacheLocation loc) {
            CacheLocationManager.VolumeInformation volumeInformation = SDCardSelectorFragment.this.mLocationManager.getVolumeInformation(loc);
            String formatStorageSize = super.formatStorageSize(loc);
            Pair<String, String> readableFileSize = IOUtils.readableFileSize(SDCardSelectorFragment.this.mLocationManager.calculateMusicUsedSpace(loc), SDCardSelectorFragment.this.mUnitStrings);
            Pair<String, String> readableFileSize2 = IOUtils.readableFileSize(volumeInformation.getTotalSpace(), SDCardSelectorFragment.this.mUnitStrings);
            String valueOf = String.valueOf(formatStorageSize);
            String valueOf2 = String.valueOf(String.format(" (%s %s total, %s %s used for Music)", readableFileSize2.first, readableFileSize2.second, readableFileSize.first, readableFileSize.second));
            return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
        Object item = this.mListAdapter.getItem(i);
        if (item == this.mFakeRowObject) {
            dismiss();
            return;
        }
        CacheLocation cacheLocation = (CacheLocation) item;
        CacheLocationManager.VolumeInformation volumeInformation = this.mLocationManager.getVolumeInformation(cacheLocation);
        CacheLocationManager.StorageMetadata storageMetadata = this.mLocationManager.getStorageMetadata(cacheLocation);
        String valueOf = String.valueOf(cacheLocation);
        StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
        sb.append("Storage selected: ");
        sb.append(valueOf);
        Log.i("SDCardSelectorFragment", sb.toString());
        MusicPreferences prefs = UIStateManager.getInstance().getPrefs();
        if (cacheLocation.getStorageType() == CacheUtils.StorageType.INTERNAL) {
            prefs.clearSelectedStorageVolume();
            dismiss();
        } else if (CacheUtils.setupSecondaryStorageLocation(cacheLocation)) {
            try {
                try {
            } catch (Exception e2) {
            }
                try {
                    cacheLocation.createVolumeIdIfMissing();
                } catch (Throwable e2) {
                }
            } catch (Exception e2) {
            }
            prefs.setSelectedStorageVolume(cacheLocation, storageMetadata, volumeInformation);
            dismiss();
        } else {
            Toast.makeText(getActivity(), R.string.sdcard_error, 1).show();
        }
    }
}
