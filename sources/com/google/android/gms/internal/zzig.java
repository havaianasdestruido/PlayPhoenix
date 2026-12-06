package com.google.android.gms.internal;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.music.cloudclient.TrackJson;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@zzlz
/* loaded from: classes.dex */
public final class zzig implements zzhy {
    private final com.google.android.gms.ads.internal.zzf zzId;
    private final zzkm zzIe;
    private final zzia zzIg;

    /* loaded from: classes.dex */
    public static class zza {
        private final zzqr zzIh;

        public zza(zzqr zzqrVar) {
            this.zzIh = zzqrVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x008a  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public android.content.Intent zza(android.content.Context r8, java.util.Map<java.lang.String, java.lang.String> r9) {
            /*
                r7 = this;
                java.lang.String r0 = "activity"
                java.lang.Object r0 = r8.getSystemService(r0)
                android.app.ActivityManager r0 = (android.app.ActivityManager) r0
                java.lang.String r1 = "u"
                java.lang.Object r1 = r9.get(r1)
                java.lang.String r1 = (java.lang.String) r1
                boolean r2 = android.text.TextUtils.isEmpty(r1)
                r3 = 0
                if (r2 == 0) goto L18
                return r3
            L18:
                com.google.android.gms.internal.zzqr r2 = r7.zzIh
                if (r2 == 0) goto L26
                com.google.android.gms.internal.zzpj r2 = com.google.android.gms.ads.internal.zzw.zzcX()
                com.google.android.gms.internal.zzqr r4 = r7.zzIh
                java.lang.String r1 = r2.zza(r4, r1)
            L26:
                android.net.Uri r1 = android.net.Uri.parse(r1)
                java.lang.String r2 = "use_first_package"
                java.lang.Object r2 = r9.get(r2)
                java.lang.String r2 = (java.lang.String) r2
                boolean r2 = java.lang.Boolean.parseBoolean(r2)
                java.lang.String r4 = "use_running_process"
                java.lang.Object r9 = r9.get(r4)
                java.lang.String r9 = (java.lang.String) r9
                boolean r9 = java.lang.Boolean.parseBoolean(r9)
                java.lang.String r4 = r1.getScheme()
                java.lang.String r5 = "http"
                boolean r4 = r5.equalsIgnoreCase(r4)
                java.lang.String r6 = "https"
                if (r4 == 0) goto L5f
                android.net.Uri$Builder r3 = r1.buildUpon()
                android.net.Uri$Builder r3 = r3.scheme(r6)
            L5a:
                android.net.Uri r3 = r3.build()
                goto L72
            L5f:
                java.lang.String r4 = r1.getScheme()
                boolean r4 = r6.equalsIgnoreCase(r4)
                if (r4 == 0) goto L72
                android.net.Uri$Builder r3 = r1.buildUpon()
                android.net.Uri$Builder r3 = r3.scheme(r5)
                goto L5a
            L72:
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                android.content.Intent r1 = r7.zze(r1)
                android.content.Intent r3 = r7.zze(r3)
                android.content.pm.ResolveInfo r5 = r7.zza(r8, r1, r4)
                if (r5 == 0) goto L8a
                android.content.Intent r8 = r7.zza(r1, r5)
                return r8
            L8a:
                if (r3 == 0) goto L9d
                android.content.pm.ResolveInfo r3 = r7.zza(r8, r3)
                if (r3 == 0) goto L9d
                android.content.Intent r3 = r7.zza(r1, r3)
                android.content.pm.ResolveInfo r8 = r7.zza(r8, r3)
                if (r8 == 0) goto L9d
                return r3
            L9d:
                int r8 = r4.size()
                if (r8 != 0) goto La4
                return r1
            La4:
                if (r9 == 0) goto Ldf
                if (r0 == 0) goto Ldf
                java.util.List r8 = r0.getRunningAppProcesses()
                if (r8 == 0) goto Ldf
                java.util.Iterator r9 = r4.iterator()
            Lb2:
                boolean r0 = r9.hasNext()
                if (r0 == 0) goto Ldf
                java.lang.Object r0 = r9.next()
                android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0
                java.util.Iterator r3 = r8.iterator()
            Lc2:
                boolean r5 = r3.hasNext()
                if (r5 == 0) goto Lb2
                java.lang.Object r5 = r3.next()
                android.app.ActivityManager$RunningAppProcessInfo r5 = (android.app.ActivityManager.RunningAppProcessInfo) r5
                java.lang.String r5 = r5.processName
                android.content.pm.ActivityInfo r6 = r0.activityInfo
                java.lang.String r6 = r6.packageName
                boolean r5 = r5.equals(r6)
                if (r5 == 0) goto Lc2
                android.content.Intent r8 = r7.zza(r1, r0)
                return r8
            Ldf:
                if (r2 == 0) goto Led
                r8 = 0
                java.lang.Object r8 = r4.get(r8)
                android.content.pm.ResolveInfo r8 = (android.content.pm.ResolveInfo) r8
                android.content.Intent r8 = r7.zza(r1, r8)
                return r8
            Led:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.zzig.zza.zza(android.content.Context, java.util.Map):android.content.Intent");
        }

        public Intent zza(Intent intent, ResolveInfo resolveInfo) {
            Intent intent2 = new Intent(intent);
            intent2.setClassName(resolveInfo.activityInfo.packageName, resolveInfo.activityInfo.name);
            return intent2;
        }

        public ResolveInfo zza(Context context, Intent intent) {
            return zza(context, intent, new ArrayList<>());
        }

        public ResolveInfo zza(Context context, Intent intent, ArrayList<ResolveInfo> arrayList) {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                return null;
            }
            List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(intent, 65536);
            ResolveInfo resolveActivity = packageManager.resolveActivity(intent, 65536);
            if (queryIntentActivities != null && resolveActivity != null) {
                for (int i = 0; i < queryIntentActivities.size(); i++) {
                    ResolveInfo resolveInfo = queryIntentActivities.get(i);
                    if (resolveActivity != null && resolveActivity.activityInfo.name.equals(resolveInfo.activityInfo.name)) {
                        break;
                    }
                }
            }
            resolveActivity = null;
            arrayList.addAll(queryIntentActivities);
            return resolveActivity;
        }

        public Intent zze(Uri uri) {
            if (uri == null) {
                return null;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.setData(uri);
            intent.setAction("android.intent.action.VIEW");
            return intent;
        }
    }

    public zzig(zzia zziaVar, com.google.android.gms.ads.internal.zzf zzfVar, zzkm zzkmVar) {
        this.zzIg = zziaVar;
        this.zzId = zzfVar;
        this.zzIe = zzkmVar;
    }

    private static boolean zzd(Map<String, String> map) {
        return TrackJson.MEDIA_TYPE_TRACK.equals(map.get("custom_close"));
    }

    private static int zze(Map<String, String> map) {
        String str = map.get("o");
        if (str != null) {
            if ("p".equalsIgnoreCase(str)) {
                return com.google.android.gms.ads.internal.zzw.zzcZ().zzkW();
            }
            if ("l".equalsIgnoreCase(str)) {
                return com.google.android.gms.ads.internal.zzw.zzcZ().zzkV();
            }
            if ("c".equalsIgnoreCase(str)) {
                return com.google.android.gms.ads.internal.zzw.zzcZ().zzkX();
            }
            return -1;
        }
        return -1;
    }

    private static void zzf(zzqr zzqrVar, Map<String, String> map) {
        Context context = zzqrVar.getContext();
        if (TextUtils.isEmpty(map.get("u"))) {
            zzpf.w("Destination url cannot be empty.");
            return;
        }
        try {
            zzqrVar.zzlA().zza(new com.google.android.gms.ads.internal.overlay.zzc(new zza(zzqrVar).zza(context, map)));
        } catch (ActivityNotFoundException e) {
            zzpf.w(e.getMessage());
        }
    }

    private void zzr(boolean z) {
        zzkm zzkmVar = this.zzIe;
        if (zzkmVar != null) {
            zzkmVar.zzs(z);
        }
    }

    @Override // com.google.android.gms.internal.zzhy
    public void zza(zzqr zzqrVar, Map<String, String> map) {
        com.google.android.gms.ads.internal.overlay.zzc zzcVar;
        String str = map.get("a");
        if (str == null) {
            zzpf.w("Action missing from an open GMSG.");
            return;
        }
        com.google.android.gms.ads.internal.zzf zzfVar = this.zzId;
        if (zzfVar != null && !zzfVar.zzco()) {
            this.zzId.zzw(map.get("u"));
            return;
        }
        zzqs zzlA = zzqrVar.zzlA();
        if ("expand".equalsIgnoreCase(str)) {
            if (zzqrVar.zzlE()) {
                zzpf.w("Cannot expand WebView that is already expanded.");
                return;
            }
            zzr(false);
            zzlA.zza(zzd(map), zze(map));
        } else if ("webapp".equalsIgnoreCase(str)) {
            String str2 = map.get("u");
            zzr(false);
            if (str2 != null) {
                zzlA.zza(zzd(map), zze(map), str2);
            } else {
                zzlA.zza(zzd(map), zze(map), map.get("html"), map.get("baseurl"));
            }
        } else if ("in_app_purchase".equalsIgnoreCase(str)) {
            String str3 = map.get("product_id");
            String str4 = map.get("report_urls");
            if (this.zzIg == null) {
                return;
            }
            if (str4 == null || str4.isEmpty()) {
                this.zzIg.zza(str3, new ArrayList<>());
            } else {
                this.zzIg.zza(str3, new ArrayList<>(Arrays.asList(str4.split(" "))));
            }
        } else if ("app".equalsIgnoreCase(str) && "true".equalsIgnoreCase(map.get("system_browser"))) {
            zzr(true);
            zzf(zzqrVar, map);
        } else {
            zzr(true);
            String str5 = map.get("intent_url");
            String str6 = map.get("u");
            Intent intent = null;
            if (!TextUtils.isEmpty(str5)) {
                try {
                    intent = Intent.parseUri(str5, 0);
                } catch (URISyntaxException e) {
                    String valueOf = String.valueOf(str5);
                    zzpf.e(valueOf.length() != 0 ? "Error parsing the url: ".concat(valueOf) : new String("Error parsing the url: "), e);
                }
            }
            if (intent != null && intent.getData() != null) {
                Uri data = intent.getData();
                String uri = data.toString();
                if (!TextUtils.isEmpty(uri)) {
                    String zza2 = com.google.android.gms.ads.internal.zzw.zzcX().zza(zzqrVar, uri);
                    try {
                        data = Uri.parse(zza2);
                    } catch (Exception e2) {
                        String valueOf2 = String.valueOf(zza2);
                        zzpf.e(valueOf2.length() != 0 ? "Error parsing the uri: ".concat(valueOf2) : new String("Error parsing the uri: "), e2);
                    }
                }
                intent.setData(data);
            }
            if (intent != null) {
                zzcVar = new com.google.android.gms.ads.internal.overlay.zzc(intent);
            } else {
                if (!TextUtils.isEmpty(str6)) {
                    str6 = com.google.android.gms.ads.internal.zzw.zzcX().zza(zzqrVar, str6);
                }
                zzcVar = new com.google.android.gms.ads.internal.overlay.zzc(map.get("i"), str6, map.get("m"), map.get("p"), map.get("c"), map.get("f"), map.get("e"));
            }
            zzlA.zza(zzcVar);
        }
    }
}
