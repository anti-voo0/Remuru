package com.loc;

import androidx.camera.core.impl.r3;
import java.io.Serializable;

/* JADX INFO: compiled from: AmapCellLte.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ee extends eb implements Serializable {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f92060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f92061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f92062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f92063m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f92064n;

    public ee() {
        this.f92060j = 0;
        this.f92061k = 0;
        this.f92062l = Integer.MAX_VALUE;
        this.f92063m = Integer.MAX_VALUE;
        this.f92064n = Integer.MAX_VALUE;
    }

    @Override // com.loc.eb
    /* JADX INFO: renamed from: a */
    public final eb clone() {
        ee eeVar = new ee(this.f92047h);
        eeVar.a(this);
        eeVar.f92060j = this.f92060j;
        eeVar.f92061k = this.f92061k;
        eeVar.f92062l = this.f92062l;
        eeVar.f92063m = this.f92063m;
        eeVar.f92064n = this.f92064n;
        return eeVar;
    }

    @Override // com.loc.eb
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AmapCellLte{tac=");
        sb2.append(this.f92060j);
        sb2.append(", ci=");
        sb2.append(this.f92061k);
        sb2.append(", pci=");
        sb2.append(this.f92062l);
        sb2.append(", earfcn=");
        sb2.append(this.f92063m);
        sb2.append(", timingAdvance=");
        sb2.append(this.f92064n);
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

    public ee(boolean z10) {
        super(z10, true);
        this.f92060j = 0;
        this.f92061k = 0;
        this.f92062l = Integer.MAX_VALUE;
        this.f92063m = Integer.MAX_VALUE;
        this.f92064n = Integer.MAX_VALUE;
    }
}