package com.loc;

import androidx.camera.core.impl.r3;
import java.io.Serializable;

/* JADX INFO: compiled from: AmapCellWcdma.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ef extends eb implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f92065j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f92066k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f92067l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f92068m;

    public ef() {
        this.f92065j = 0;
        this.f92066k = 0;
        this.f92067l = Integer.MAX_VALUE;
        this.f92068m = Integer.MAX_VALUE;
    }

    @Override // com.loc.eb
    /* JADX INFO: renamed from: a */
    public final eb clone() {
        ef efVar = new ef(this.f92047h, this.f92048i);
        efVar.a(this);
        efVar.f92065j = this.f92065j;
        efVar.f92066k = this.f92066k;
        efVar.f92067l = this.f92067l;
        efVar.f92068m = this.f92068m;
        return efVar;
    }

    @Override // com.loc.eb
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AmapCellWcdma{lac=");
        sb2.append(this.f92065j);
        sb2.append(", cid=");
        sb2.append(this.f92066k);
        sb2.append(", psc=");
        sb2.append(this.f92067l);
        sb2.append(", uarfcn=");
        sb2.append(this.f92068m);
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

    public ef(boolean z10, boolean z11) {
        super(z10, z11);
        this.f92065j = 0;
        this.f92066k = 0;
        this.f92067l = Integer.MAX_VALUE;
        this.f92068m = Integer.MAX_VALUE;
    }
}