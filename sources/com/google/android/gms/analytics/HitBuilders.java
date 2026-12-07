package com.google.android.gms.analytics;

import android.text.TextUtils;
import com.google.android.gms.analytics.ecommerce.Product;
import com.google.android.gms.analytics.ecommerce.ProductAction;
import com.google.android.gms.analytics.ecommerce.Promotion;
import com.google.android.gms.analytics.internal.zzae;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public class HitBuilders {

    /* loaded from: classes.dex */
    protected static class HitBuilder<T extends HitBuilder> {
        ProductAction zzabz;
        private Map<String, String> zzaby = new HashMap();
        Map<String, List<Product>> zzabA = new HashMap();
        List<Promotion> zzabB = new ArrayList();
        List<Product> zzabC = new ArrayList();

        protected HitBuilder() {
        }

        public T addImpression(Product product, String str) {
            if (product == null) {
                zzae.w("product should be non-null");
                return (T) this;
            }
            if (str == null) {
                str = "";
            }
            if (!this.zzabA.containsKey(str)) {
                this.zzabA.put(str, new ArrayList());
            }
            this.zzabA.get(str).add(product);
            return (T) this;
        }

        public T addProduct(Product product) {
            if (product == null) {
                zzae.w("product should be non-null");
                return (T) this;
            }
            this.zzabC.add(product);
            return (T) this;
        }

        public T addPromotion(Promotion promotion) {
            if (promotion == null) {
                zzae.w("promotion should be non-null");
                return (T) this;
            }
            this.zzabB.add(promotion);
            return (T) this;
        }

        public Map<String, String> build() {
            HashMap hashMap = new HashMap(this.zzaby);
            ProductAction productAction = this.zzabz;
            if (productAction != null) {
                hashMap.putAll(productAction.build());
            }
            int i = 1;
            for (Promotion promotion : this.zzabB) {
                hashMap.putAll(promotion.zzbo(zzc.promotionPrefix(i)));
                i++;
            }
            int i2 = 1;
            for (Product product : this.zzabC) {
                hashMap.putAll(product.zzbo(zzc.productPrefix(i2)));
                i2++;
            }
            int i3 = 1;
            for (Map.Entry<String, List<Product>> entry : this.zzabA.entrySet()) {
                String impressionListPrefix = zzc.impressionListPrefix(i3);
                int i4 = 1;
                for (Product product2 : entry.getValue()) {
                    String valueOf = String.valueOf(impressionListPrefix);
                    String valueOf2 = String.valueOf(zzc.impressionPrefix(i4));
                    hashMap.putAll(product2.zzbo(valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf)));
                    i4++;
                }
                if (!TextUtils.isEmpty(entry.getKey())) {
                    String valueOf3 = String.valueOf(impressionListPrefix);
                    String valueOf4 = String.valueOf("nm");
                    hashMap.put(valueOf4.length() != 0 ? valueOf3.concat(valueOf4) : new String(valueOf3), entry.getKey());
                }
                i3++;
            }
            return hashMap;
        }

        public final T set(String str, String str2) {
            if (str != null) {
                this.zzaby.put(str, str2);
            } else {
                zzae.w("HitBuilder.set() called with a null paramName.");
            }
            return (T) this;
        }

        public final T setAll(Map<String, String> map) {
            if (map == null) {
                return (T) this;
            }
            this.zzaby.putAll(new HashMap(map));
            return (T) this;
        }

        public T setProductAction(ProductAction productAction) {
            this.zzabz = productAction;
            return (T) this;
        }
    }

    /* loaded from: classes.dex */
    public static class ScreenViewBuilder extends HitBuilder<ScreenViewBuilder> {
        public ScreenViewBuilder() {
            set("&t", "screenview");
        }

        @Override // com.google.android.gms.analytics.HitBuilders.HitBuilder
        public /* bridge */ /* synthetic */ Map build() {
            return super.build();
        }
    }
}
