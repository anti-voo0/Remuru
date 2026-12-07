package com.loc;

import androidx.camera.core.impl.r3;
import java.io.Serializable;

/* JADX INFO: compiled from: AmapCell.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class eb implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f92040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f92041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f92042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f92043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f92044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f92045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f92046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f92047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f92048i;

    public eb() {
        this.f92040a = "";
        this.f92041b = "";
        this.f92042c = 99;
        this.f92043d = Integer.MAX_VALUE;
        this.f92044e = 0L;
        this.f92045f = 0L;
        this.f92046g = 0;
        this.f92048i = true;
    }

    private static int a(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e10) {
            el.a(e10);
            return 0;
        }
    }

    @Override // 
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public abstract eb clone();

    public final int b() {
        return a(this.f92040a);
    }

    public final int c() {
        return a(this.f92041b);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("AmapCell{mcc=");
        sb2.append(this.f92040a);
        sb2.append(", mnc=");
        sb2.append(this.f92041b);
        sb2.append(", signalStrength=");
        sb2.append(this.f92042c);
        sb2.append(", asulevel=");
        sb2.append(this.f92043d);
        sb2.append(", lastUpdateSystemMills=");
        sb2.append(this.f92044e);
        sb2.append(", lastUpdateUtcMills=");
        sb2.append(this.f92045f);
        sb2.append(", age=");
        sb2.append(this.f92046g);
        sb2.append(", main=");
        sb2.append(this.f92047h);
        sb2.append(", newapi=");
        return r3.a(sb2, this.f92048i, '}');
    }

    public eb(boolean z10, boolean z11) {
        this.f92040a = "";
        this.f92041b = "";
        this.f92042c = 99;
        this.f92043d = Integer.MAX_VALUE;
        this.f92044e = 0L;
        this.f92045f = 0L;
        this.f92046g = 0;
        this.f92047h = z10;
        this.f92048i = z11;
    }

    public final void a(eb ebVar) {
        this.f92040a = ebVar.f92040a;
        this.f92041b = ebVar.f92041b;
        this.f92042c = ebVar.f92042c;
        this.f92043d = ebVar.f92043d;
        this.f92044e = ebVar.f92044e;
        this.f92045f = ebVar.f92045f;
        this.f92046g = ebVar.f92046g;
        this.f92047h = ebVar.f92047h;
        this.f92048i = ebVar.f92048i;
    }
}