package com.google.ads.mediation;

import android.location.Location;
import com.google.ads.AdRequest;
import java.util.Date;
import java.util.Set;

@Deprecated
/* loaded from: classes.dex */
public class MediationAdRequest {
    private final Date zzcQ;
    private final AdRequest.Gender zzcR;
    private final Set<String> zzcS;
    private final boolean zzcT;
    private final Location zzcU;

    public MediationAdRequest(Date date, AdRequest.Gender gender, Set<String> set, boolean z, Location location) {
        this.zzcQ = date;
        this.zzcR = gender;
        this.zzcS = set;
        this.zzcT = z;
        this.zzcU = location;
    }
}
