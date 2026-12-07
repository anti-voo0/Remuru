package com.loc;

import androidx.camera.core.impl.r3;
import java.io.Serializable;

/* JADX INFO: compiled from: AmapCellCdma.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ec extends eb implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f92049j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f92050k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f92051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f92052m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f92053n;

    public ec() {
        this.f92049j = 0;
        this.f92050k = 0;
        this.f92051l = 0;
    }

    @Override // com.loc.eb
    /* JADX INFO: renamed from: a */
    public final eb clone() {
        ec ecVar = new ec(this.f92047h, this.f92048i);
        ecVar.a(this);
        ecVar.f92049j = this.f92049j;
        ecVar.f92050k = this.f92050k;
        ecVar.f92051l = this.f92051l;
        ecVar.f92052m = this.f92052m;
        ecVar.f92053n = this.f92053n;
        return ecVar;
    }

    @Override // com.loc.eb
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AmapCellCdma{sid=");
        sb2.append(this.f92049j);
        sb2.append(", nid=");
        sb2.append(this.f92050k);
        sb2.append(", bid=");
        sb2.append(this.f92051l);
        sb2.append(", latitude=");
        sb2.append(this.f92052m);
        sb2.append(", longitude=");
        sb2.append(this.f92053n);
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

    public ec(boolean z10, boolean z11) {
        super(z10, z11);
        this.f92049j = 0;
        this.f92050k = 0;
        this.f92051l = 0;
    }
}