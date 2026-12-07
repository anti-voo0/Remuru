package com.loc;

import androidx.camera.core.impl.r3;
import java.io.Serializable;

/* JADX INFO: compiled from: AmapCellGsm.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ed extends eb implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f92054j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f92055k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f92056l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f92057m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f92058n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f92059o;

    public ed() {
        this.f92054j = 0;
        this.f92055k = 0;
        this.f92056l = Integer.MAX_VALUE;
        this.f92057m = Integer.MAX_VALUE;
        this.f92058n = Integer.MAX_VALUE;
        this.f92059o = Integer.MAX_VALUE;
    }

    @Override // com.loc.eb
    /* JADX INFO: renamed from: a */
    public final eb clone() {
        ed edVar = new ed(this.f92047h, this.f92048i);
        edVar.a(this);
        edVar.f92054j = this.f92054j;
        edVar.f92055k = this.f92055k;
        edVar.f92056l = this.f92056l;
        edVar.f92057m = this.f92057m;
        edVar.f92058n = this.f92058n;
        edVar.f92059o = this.f92059o;
        return edVar;
    }

    @Override // com.loc.eb
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AmapCellGsm{lac=");
        sb2.append(this.f92054j);
        sb2.append(", cid=");
        sb2.append(this.f92055k);
        sb2.append(", psc=");
        sb2.append(this.f92056l);
        sb2.append(", arfcn=");
        sb2.append(this.f92057m);
        sb2.append(", bsic=");
        sb2.append(this.f92058n);
        sb2.append(", timingAdvance=");
        sb2.append(this.f92059o);
        sb2.append(", mcc='");
        sb2.append(this.f92040a);
        sb2.append("', mnc='");
        sb2.append(this.f92041b);
        sb2.append("', signalStrength=");
        sb2.append(this.f92042c);
        sb2.append(", asuLevel=");
        sb2.append(this.f92043d);
        sb2.append(", lastUpdateSystemMills=");
        sb2.append(this.f92044e);
        sb2.append(", lastUpdateUtcMills=");
        sb2.append(this.f92045f);
        sb2.append(", age=");
        sb2.append(this.f92046g);
        sb2.append(", main=");
        sb2.append(this.f92047h);
        sb2.append(", newApi=");
        return r3.a(sb2, this.f92048i, '}');
    }

    public ed(boolean z10, boolean z11) {
        super(z10, z11);
        this.f92054j = 0;
        this.f92055k = 0;
        this.f92056l = Integer.MAX_VALUE;
        this.f92057m = Integer.MAX_VALUE;
        this.f92058n = Integer.MAX_VALUE;
        this.f92059o = Integer.MAX_VALUE;
    }
}