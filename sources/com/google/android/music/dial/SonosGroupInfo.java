package com.google.android.music.dial;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.music.cloudclient.TrackJson;

/* loaded from: classes.dex */
public class SonosGroupInfo {
    private String mGroupId;
    private String mGroupName;
    private boolean mIsGroupCoordinator;

    public static SonosGroupInfo fromString(String groupinfoHeader) {
        if (TextUtils.isEmpty(groupinfoHeader)) {
            Log.w("DIAL:SonosGroupInfo", "groupinfo should not empty or null.");
            return null;
        }
        String[] split = TextUtils.split(groupinfoHeader, ";");
        if (split.length < 3) {
            String valueOf = String.valueOf(groupinfoHeader);
            Log.w("DIAL:SonosGroupInfo", valueOf.length() != 0 ? "groupinfo should have atleast 3 attributes separated by semicolons.  ".concat(valueOf) : new String("groupinfo should have atleast 3 attributes separated by semicolons.  "));
            return null;
        }
        SonosGroupInfo sonosGroupInfo = new SonosGroupInfo();
        for (String str : split) {
            String[] split2 = str.trim().split("=", 2);
            if (split2.length != 2) {
                String valueOf2 = String.valueOf(str);
                Log.w("DIAL:SonosGroupInfo", valueOf2.length() != 0 ? "groupinfo attribute is not of the form key=value.  ".concat(valueOf2) : new String("groupinfo attribute is not of the form key=value.  "));
                return null;
            }
            if (split2[0].equalsIgnoreCase("gc")) {
                if (split2[1].equals(TrackJson.MEDIA_TYPE_TRACK)) {
                    sonosGroupInfo.mIsGroupCoordinator = true;
                }
            } else if (split2[0].equalsIgnoreCase("gid")) {
                sonosGroupInfo.mGroupId = split2[1];
            } else if (split2[0].equalsIgnoreCase("gname")) {
                sonosGroupInfo.mGroupName = split2[1].replaceAll("^\"|\"$", "");
            }
        }
        return sonosGroupInfo;
    }

    public boolean getIsGroupCoordinator() {
        return this.mIsGroupCoordinator;
    }

    public String getGroupId() {
        return this.mGroupId;
    }

    public String getGroupName() {
        return this.mGroupName;
    }
}
