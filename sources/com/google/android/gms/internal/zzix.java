package com.google.android.gms.internal;

import android.os.Bundle;

@zzlz
/* loaded from: classes.dex */
public class zzix {
    private static zzix zzJd = new zzix();
    private int zzJe;
    private int zzJf;
    private int zzJg;
    private int zzJh;
    private int zzJi;

    public static zzix zzgL() {
        return zzJd;
    }

    public Bundle asBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt("ipl", this.zzJe);
        bundle.putInt("ipds", this.zzJf);
        bundle.putInt("ipde", this.zzJg);
        bundle.putInt("iph", this.zzJh);
        bundle.putInt("ipm", this.zzJi);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzI(int i) {
        this.zzJe += i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzgM() {
        this.zzJf++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzgN() {
        this.zzJg++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzgO() {
        this.zzJh++;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzgP() {
        this.zzJi++;
    }

    public int zzgQ() {
        return this.zzJf;
    }

    public int zzgR() {
        return this.zzJg;
    }

    public int zzgS() {
        return this.zzJh;
    }
}
