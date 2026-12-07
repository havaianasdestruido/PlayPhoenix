package com.google.android.gms.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.google.android.gms.ads.internal.config.Flags;
import java.util.Map;
import org.json.JSONObject;

@zzlz
/* loaded from: classes.dex */
public final class zzij implements zzhy {
    private boolean zzIk;

    private static int zza(Context context, Map<String, String> map, String str, int i) {
        String str2 = map.get(str);
        if (str2 != null) {
            try {
                return zzeo.zzfd().zzb(context, Integer.parseInt(str2));
            } catch (NumberFormatException e) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 34 + String.valueOf(str2).length());
                sb.append("Could not parse ");
                sb.append(str);
                sb.append(" in a video GMSG: ");
                sb.append(str2);
                zzpf.w(sb.toString());
                return i;
            }
        }
        return i;
    }

    @Override // com.google.android.gms.internal.zzhy
    public void zza(zzqr zzqrVar, Map<String, String> map) {
        int i;
        int i2;
        String concat = null;
        String str;
        String valueOf;
        String str2 = null;
        String str3 = map.get("action");
        if (str3 == null) {
            str2 = "Action missing from video GMSG.";
        } else {
            if (zzpf.zzao(3)) {
                JSONObject jSONObject = new JSONObject(map);
                jSONObject.remove("google.afma.Notify_dt");
                String valueOf2 = String.valueOf(jSONObject.toString());
                StringBuilder sb = new StringBuilder(String.valueOf(str3).length() + 13 + String.valueOf(valueOf2).length());
                sb.append("Video GMSG: ");
                sb.append(str3);
                sb.append(" ");
                sb.append(valueOf2);
                zzpf.d(sb.toString());
            }
            if ("background".equals(str3)) {
                String str4 = map.get("color");
                if (!TextUtils.isEmpty(str4)) {
                    try {
                        zzqrVar.setBackgroundColor(Color.parseColor(str4));
                        return;
                    } catch (IllegalArgumentException e) {
                        zzpf.w("Invalid color parameter in video GMSG.");
                        return;
                    }
                }
                str2 = "Color parameter missing from color video GMSG.";
            } else {
                zzqq zzlI = zzqrVar.zzlI();
                if (zzlI == null) {
                    str2 = "Could not get underlay container for a video GMSG.";
                } else {
                    boolean equals = "new".equals(str3);
                    boolean equals2 = "position".equals(str3);
                    int i3 = 0;
                    if (equals || equals2) {
                        Context context = zzqrVar.getContext();
                        int zza = zza(context, map, "x", 0);
                        int zza2 = zza(context, map, "y", 0);
                        int zza3 = zza(context, map, "w", -1);
                        int zza4 = zza(context, map, "h", -1);
                        if (Flags.zzEA.get().booleanValue()) {
                            i2 = Math.min(zza3, zzqrVar.getMeasuredWidth() - zza);
                            i = Math.min(zza4, zzqrVar.getMeasuredHeight() - zza2);
                        } else {
                            i = zza4;
                            i2 = zza3;
                        }
                        try {
                            i3 = Integer.parseInt(map.get("player"));
                        } catch (NumberFormatException e2) {
                        }
                        boolean parseBoolean = Boolean.parseBoolean(map.get("spherical"));
                        if (equals && zzlI.zzlt() == null) {
                            zzlI.zza(zza, zza2, i2, i, i3, parseBoolean);
                            return;
                        } else {
                            zzlI.zze(zza, zza2, i2, i);
                            return;
                        }
                    }
                    com.google.android.gms.ads.internal.overlay.zzl zzlt = zzlI.zzlt();
                    if (zzlt == null) {
                        com.google.android.gms.ads.internal.overlay.zzl.zzi(zzqrVar);
                        return;
                    } else if ("click".equals(str3)) {
                        Context context2 = zzqrVar.getContext();
                        int zza5 = zza(context2, map, "x", 0);
                        int zza6 = zza(context2, map, "y", 0);
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 0, zza5, zza6, 0);
                        zzlt.zze(obtain);
                        obtain.recycle();
                        return;
                    } else if (!"currentTime".equals(str3)) {
                        if ("hide".equals(str3)) {
                            zzlt.setVisibility(4);
                            return;
                        } else if ("load".equals(str3)) {
                            zzlt.zzih();
                            return;
                        } else if ("muted".equals(str3)) {
                            if (Boolean.parseBoolean(map.get("muted"))) {
                                zzlt.mute();
                                return;
                            } else {
                                zzlt.unmute();
                                return;
                            }
                        } else if ("pause".equals(str3)) {
                            zzlt.pause();
                            return;
                        } else if ("play".equals(str3)) {
                            zzlt.play();
                            return;
                        } else if ("show".equals(str3)) {
                            zzlt.setVisibility(0);
                            return;
                        } else if ("src".equals(str3)) {
                            zzlt.zzaB(map.get("src"));
                            return;
                        } else if ("touchMove".equals(str3)) {
                            Context context3 = zzqrVar.getContext();
                            zzlt.zza(zza(context3, map, "dx", 0), zza(context3, map, "dy", 0));
                            if (this.zzIk) {
                                return;
                            }
                            zzqrVar.zzly().zzhU();
                            this.zzIk = true;
                            return;
                        } else {
                            if ("volume".equals(str3)) {
                                String str5 = map.get("volume");
                                if (str5 == null) {
                                    str2 = "Level parameter missing from volume video GMSG.";
                                } else {
                                    try {
                                        zzlt.zzb(Float.parseFloat(str5));
                                        return;
                                    } catch (NumberFormatException e3) {
                                        str = "Could not parse volume parameter from volume video GMSG: ";
                                        valueOf = String.valueOf(str5);
                                        if (valueOf.length() == 0) {
                                            concat = new String("Could not parse volume parameter from volume video GMSG: ");
                                        }
                                        concat = str.concat(valueOf);
                                    }
                                }
                            } else if ("watermark".equals(str3)) {
                                zzlt.zzii();
                                return;
                            } else {
                                String valueOf3 = String.valueOf(str3);
                                concat = valueOf3.length() != 0 ? "Unknown video action: ".concat(valueOf3) : new String("Unknown video action: ");
                            }
                            zzpf.w(concat);
                            return;
                        }
                    } else {
                        String str6 = map.get("time");
                        if (str6 == null) {
                            str2 = "Time parameter missing from currentTime video GMSG.";
                        } else {
                            try {
                                zzlt.seekTo((int) (Float.parseFloat(str6) * 1000.0f));
                                return;
                            } catch (NumberFormatException e4) {
                                str = "Could not parse time parameter from currentTime video GMSG: ";
                                valueOf = String.valueOf(str6);
                                if (valueOf.length() == 0) {
                                    concat = new String("Could not parse time parameter from currentTime video GMSG: ");
                                }
                                concat = str.concat(valueOf);
                            }
                        }
                    }
                }
            }
        }
        zzpf.w(str2);
    }
}
