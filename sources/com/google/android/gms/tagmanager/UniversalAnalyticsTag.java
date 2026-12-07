package com.google.android.gms.tagmanager;

import android.content.Context;
import com.google.android.gms.analytics.Tracker;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.internal.zzak;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class UniversalAnalyticsTag extends TrackingTag {
    private static final String ID = com.google.android.gms.internal.zzah.UNIVERSAL_ANALYTICS.toString();
    private static final String zzcwY = com.google.android.gms.internal.zzai.ACCOUNT.toString();
    private static final String zzcwZ = com.google.android.gms.internal.zzai.ANALYTICS_PASS_THROUGH.toString();
    private static final String zzcxa = com.google.android.gms.internal.zzai.ENABLE_ECOMMERCE.toString();
    private static final String zzcxb = com.google.android.gms.internal.zzai.ECOMMERCE_USE_DATA_LAYER.toString();
    private static final String zzcxc = com.google.android.gms.internal.zzai.ECOMMERCE_MACRO_DATA.toString();
    private static final String zzcxd = com.google.android.gms.internal.zzai.ANALYTICS_FIELDS.toString();
    private static final String zzcxe = com.google.android.gms.internal.zzai.TRACK_TRANSACTION.toString();
    private static final String zzcxf = com.google.android.gms.internal.zzai.TRANSACTION_DATALAYER_MAP.toString();
    private static final String zzcxg = com.google.android.gms.internal.zzai.TRANSACTION_ITEM_DATALAYER_MAP.toString();
    private static final List<String> zzcxh = Arrays.asList("detail", "checkout", "checkout_option", "click", "add", "remove", "purchase", "refund");
    private static final Pattern zzcxi = Pattern.compile("dimension(\\d+)");
    private static final Pattern zzcxj = Pattern.compile("metric(\\d+)");
    private static Map<String, String> zzcxk;
    private static Map<String, String> zzcxl;
    private final DataLayer zzctb;
    private final Set<String> zzcxm;
    private final TrackerProvider zzcxn;

    public UniversalAnalyticsTag(Context context, DataLayer dataLayer) {
        this(context, dataLayer, new TrackerProvider(context));
    }

    UniversalAnalyticsTag(Context context, DataLayer dataLayer, TrackerProvider trackerProvider) {
        super(ID, new String[0]);
        this.zzctb = dataLayer;
        this.zzcxn = trackerProvider;
        HashSet hashSet = new HashSet();
        this.zzcxm = hashSet;
        hashSet.add("");
        this.zzcxm.add("0");
        this.zzcxm.add("false");
    }

    private void zza(Tracker tracker, Map<String, zzak.zza> map) {
        String zzkf = zzkf("transactionId");
        if (zzkf == null) {
            Log.e("Cannot find transactionId in data layer.");
            return;
        }
        LinkedList<Map<String, String>> linkedList = new LinkedList();
        try {
            Map<String, String> zzk = zzk(map.get(zzcxd));
            zzk.put("&t", "transaction");
            for (Map.Entry<String, String> entry : zzao(map).entrySet()) {
                zze(zzk, entry.getValue(), zzkf(entry.getKey()));
            }
            linkedList.add(zzk);
            List<Map<String, String>> zzkg = zzkg("transactionProducts");
            if (zzkg != null) {
                for (Map<String, String> map2 : zzkg) {
                    if (map2.get("name") == null) {
                        Log.e("Unable to send transaction item hit due to missing 'name' field.");
                        return;
                    }
                    Map<String, String> zzk2 = zzk(map.get(zzcxd));
                    zzk2.put("&t", "item");
                    zzk2.put("&ti", zzkf);
                    for (Map.Entry<String, String> entry2 : zzap(map).entrySet()) {
                        zze(zzk2, entry2.getValue(), map2.get(entry2.getKey()));
                    }
                    linkedList.add(zzk2);
                }
            }
            for (Map<String, String> map3 : linkedList) {
                tracker.send(map3);
            }
        } catch (IllegalArgumentException e) {
            Log.e("Unable to send transaction", e);
        }
    }

    private Double zzaf(Object obj) {
        if (obj instanceof String) {
            try {
                return Double.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String valueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(valueOf.length() != 0 ? "Cannot convert the object to Double: ".concat(valueOf) : new String("Cannot convert the object to Double: "));
            }
        } else if (obj instanceof Integer) {
            return Double.valueOf(((Integer) obj).doubleValue());
        } else {
            if (obj instanceof Double) {
                return (Double) obj;
            }
            String valueOf2 = String.valueOf(obj.toString());
            throw new RuntimeException(valueOf2.length() != 0 ? "Cannot convert the object to Double: ".concat(valueOf2) : new String("Cannot convert the object to Double: "));
        }
    }

    private Integer zzag(Object obj) {
        if (obj instanceof String) {
            try {
                return Integer.valueOf((String) obj);
            } catch (NumberFormatException e) {
                String valueOf = String.valueOf(e.getMessage());
                throw new RuntimeException(valueOf.length() != 0 ? "Cannot convert the object to Integer: ".concat(valueOf) : new String("Cannot convert the object to Integer: "));
            }
        } else if (obj instanceof Double) {
            return Integer.valueOf(((Double) obj).intValue());
        } else {
            if (obj instanceof Integer) {
                return (Integer) obj;
            }
            String valueOf2 = String.valueOf(obj.toString());
            throw new RuntimeException(valueOf2.length() != 0 ? "Cannot convert the object to Integer: ".concat(valueOf2) : new String("Cannot convert the object to Integer: "));
        }
    }

    private Promotion zzam(Map<String, String> map) {
        Promotion promotion = new Promotion();
        String str = map.get("id");
        if (str != null) {
            promotion.setId(String.valueOf(str));
        }
        String str2 = map.get("name");
        if (str2 != null) {
            promotion.setName(String.valueOf(str2));
        }
        String str3 = map.get("creative");
        if (str3 != null) {
            promotion.setCreative(String.valueOf(str3));
        }
        String str4 = map.get("position");
        if (str4 != null) {
            promotion.setPosition(String.valueOf(str4));
        }
        return promotion;
    }

    private Product zzan(Map<String, Object> map) {
        String str;
        String valueOf;
        String str2;
        Product product = new Product();
        Object obj = map.get("id");
        if (obj != null) {
            product.setId(String.valueOf(obj));
        }
        Object obj2 = map.get("name");
        if (obj2 != null) {
            product.setName(String.valueOf(obj2));
        }
        Object obj3 = map.get("brand");
        if (obj3 != null) {
            product.setBrand(String.valueOf(obj3));
        }
        Object obj4 = map.get("category");
        if (obj4 != null) {
            product.setCategory(String.valueOf(obj4));
        }
        Object obj5 = map.get("variant");
        if (obj5 != null) {
            product.setVariant(String.valueOf(obj5));
        }
        Object obj6 = map.get("coupon");
        if (obj6 != null) {
            product.setCouponCode(String.valueOf(obj6));
        }
        Object obj7 = map.get("position");
        if (obj7 != null) {
            product.setPosition(zzag(obj7).intValue());
        }
        Object obj8 = map.get("price");
        if (obj8 != null) {
            product.setPrice(zzaf(obj8).doubleValue());
        }
        Object obj9 = map.get("quantity");
        if (obj9 != null) {
            product.setQuantity(zzag(obj9).intValue());
        }
        for (String str3 : map.keySet()) {
            Matcher matcher = zzcxi.matcher(str3);
            if (matcher.matches()) {
                try {
                    product.setCustomDimension(Integer.parseInt(matcher.group(1)), String.valueOf(map.get(str3)));
                } catch (NumberFormatException e) {
                    str = "illegal number in custom dimension value: ";
                    valueOf = String.valueOf(str3);
                    if (valueOf.length() == 0) {
                        str2 = new String("illegal number in custom dimension value: ");
                        Log.w(str2);
                    }
                    str2 = str.concat(valueOf);
                    Log.w(str2);
                }
            } else {
                Matcher matcher2 = zzcxj.matcher(str3);
                if (matcher2.matches()) {
                    try {
                        product.setCustomMetric(Integer.parseInt(matcher2.group(1)), zzag(map.get(str3)).intValue());
                    } catch (NumberFormatException e2) {
                        str = "illegal number in custom metric value: ";
                        valueOf = String.valueOf(str3);
                        if (valueOf.length() == 0) {
                            str2 = new String("illegal number in custom metric value: ");
                            Log.w(str2);
                        }
                        str2 = str.concat(valueOf);
                        Log.w(str2);
                    }
                }
            }
        }
        return product;
    }

    private Map<String, String> zzao(Map<String, zzak.zza> map) {
        zzak.zza zzaVar = map.get(zzcxf);
        if (zzaVar != null) {
            return zzc(zzaVar);
        }
        if (zzcxk == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("transactionId", "&ti");
            hashMap.put("transactionAffiliation", "&ta");
            hashMap.put("transactionTax", "&tt");
            hashMap.put("transactionShipping", "&ts");
            hashMap.put("transactionTotal", "&tr");
            hashMap.put("transactionCurrency", "&cu");
            zzcxk = hashMap;
        }
        return zzcxk;
    }

    private Map<String, String> zzap(Map<String, zzak.zza> map) {
        zzak.zza zzaVar = map.get(zzcxg);
        if (zzaVar != null) {
            return zzc(zzaVar);
        }
        if (zzcxl == null) {
            HashMap hashMap = new HashMap();
            hashMap.put("name", "&in");
            hashMap.put("sku", "&ic");
            hashMap.put("category", "&iv");
            hashMap.put("price", "&ip");
            hashMap.put("quantity", "&iq");
            hashMap.put("currency", "&cu");
            zzcxl = hashMap;
        }
        return zzcxl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003f, code lost:
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0029, code lost:
        if ((r11 instanceof java.util.Map) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x003a, code lost:
        if ((r11 instanceof java.util.Map) != false) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003c, code lost:
        r11 = (java.util.Map) r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void zzb(com.google.android.gms.analytics.Tracker r10, java.util.Map<java.lang.String, com.google.android.gms.internal.zzak.zza> r11) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.tagmanager.UniversalAnalyticsTag.zzb(com.google.android.gms.analytics.Tracker, java.util.Map):void");
    }

    private Map<String, String> zzc(zzak.zza zzaVar) {
        Object zzj = zzcw.zzj(zzaVar);
        if (zzj instanceof Map) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : (Iterable<Map.Entry>) (Iterable) (((Map) zzj).entrySet())) {
                linkedHashMap.put(entry.getKey().toString(), entry.getValue().toString());
            }
            return linkedHashMap;
        }
        return null;
    }

    private void zze(Map<String, String> map, String str, String str2) {
        if (str2 != null) {
            map.put(str, str2);
        }
    }

    private ProductAction zzh(String str, Map<String, Object> map) {
        ProductAction productAction = new ProductAction(str);
        Object obj = map.get("id");
        if (obj != null) {
            productAction.setTransactionId(String.valueOf(obj));
        }
        Object obj2 = map.get("affiliation");
        if (obj2 != null) {
            productAction.setTransactionAffiliation(String.valueOf(obj2));
        }
        Object obj3 = map.get("coupon");
        if (obj3 != null) {
            productAction.setTransactionCouponCode(String.valueOf(obj3));
        }
        Object obj4 = map.get("list");
        if (obj4 != null) {
            productAction.setProductActionList(String.valueOf(obj4));
        }
        Object obj5 = map.get("option");
        if (obj5 != null) {
            productAction.setCheckoutOptions(String.valueOf(obj5));
        }
        Object obj6 = map.get("revenue");
        if (obj6 != null) {
            productAction.setTransactionRevenue(zzaf(obj6).doubleValue());
        }
        Object obj7 = map.get("tax");
        if (obj7 != null) {
            productAction.setTransactionTax(zzaf(obj7).doubleValue());
        }
        Object obj8 = map.get("shipping");
        if (obj8 != null) {
            productAction.setTransactionShipping(zzaf(obj8).doubleValue());
        }
        Object obj9 = map.get("step");
        if (obj9 != null) {
            productAction.setCheckoutStep(zzag(obj9).intValue());
        }
        return productAction;
    }

    private boolean zzi(Map<String, zzak.zza> map, String str) {
        zzak.zza zzaVar = map.get(str);
        if (zzaVar == null) {
            return false;
        }
        return zzcw.zzi(zzaVar).booleanValue();
    }

    private Map<String, String> zzk(zzak.zza zzaVar) {
        Map<String, String> zzc;
        if (zzaVar != null && (zzc = zzc(zzaVar)) != null) {
            String str = zzc.get("&aip");
            if (str != null && this.zzcxm.contains(str.toLowerCase())) {
                zzc.remove("&aip");
            }
            return zzc;
        }
        return new HashMap();
    }

    private String zzkf(String str) {
        Object obj = this.zzctb.get(str);
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    private List<Map<String, String>> zzkg(String str) {
        Object obj = this.zzctb.get(str);
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            List<Map<String, String>> list = (List) obj;
            for (Map<String, String> map : list) {
                if (!(map instanceof Map)) {
                    throw new IllegalArgumentException("Each element of transactionProducts should be of type Map.");
                }
            }
            return list;
        }
        throw new IllegalArgumentException("transactionProducts should be of type List.");
    }

    @Override // com.google.android.gms.tagmanager.TrackingTag, com.google.android.gms.tagmanager.FunctionCallImplementation
    public /* bridge */ /* synthetic */ zzak.zza evaluate(Map map) {
        return super.evaluate(map);
    }

    @Override // com.google.android.gms.tagmanager.TrackingTag
    public void evaluateTrackingTag(Map<String, zzak.zza> map) {
        Tracker tracker = this.zzcxn.getTracker("_GTM_DEFAULT_TRACKER_");
        tracker.enableAdvertisingIdCollection(zzi(map, "collect_adid"));
        if (zzi(map, zzcxa)) {
            zzb(tracker, map);
        } else if (zzi(map, zzcwZ)) {
            tracker.send(zzk(map.get(zzcxd)));
        } else if (zzi(map, zzcxe)) {
            zza(tracker, map);
        } else {
            Log.w("Ignoring unknown tag.");
        }
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public /* bridge */ /* synthetic */ String getInstanceFunctionId() {
        return super.getInstanceFunctionId();
    }

    @Override // com.google.android.gms.tagmanager.FunctionCallImplementation
    public /* bridge */ /* synthetic */ Set getRequiredKeys() {
        return super.getRequiredKeys();
    }

    @Override // com.google.android.gms.tagmanager.TrackingTag, com.google.android.gms.tagmanager.FunctionCallImplementation
    public /* bridge */ /* synthetic */ boolean isCacheable() {
        return super.isCacheable();
    }
}
