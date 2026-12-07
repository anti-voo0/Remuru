package com.loc;

import android.text.TextUtils;
import com.amap.api.location.AMapLocation;

/* JADX INFO: compiled from: LocFilter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class ex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ey f92195a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    long f92196b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    long f92197c = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f92202h = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f92198d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f92199e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    AMapLocation f92200f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    long f92201g = 0;

    private ey b(ey eyVar) {
        int i10;
        if (gd.a(eyVar)) {
            if (!this.f92202h || !fu.a(eyVar.getTime())) {
                i10 = this.f92198d;
            } else if (eyVar.getLocationType() == 5 || eyVar.getLocationType() == 6) {
                i10 = 4;
            }
            eyVar.setLocationType(i10);
            return eyVar;
        }
        return eyVar;
    }

    public final AMapLocation a(AMapLocation aMapLocation) {
        if (gd.a(aMapLocation)) {
            long jB = gd.b() - this.f92201g;
            this.f92201g = gd.b();
            if (jB <= 5000) {
                AMapLocation aMapLocation2 = this.f92200f;
                if (aMapLocation2 == null) {
                    this.f92200f = aMapLocation;
                    return aMapLocation;
                }
                if (1 != aMapLocation2.getLocationType() && !"gps".equalsIgnoreCase(this.f92200f.getProvider())) {
                    this.f92200f = aMapLocation;
                    return aMapLocation;
                }
                if (this.f92200f.getAltitude() == aMapLocation.getAltitude() && this.f92200f.getLongitude() == aMapLocation.getLongitude()) {
                    this.f92200f = aMapLocation;
                    return aMapLocation;
                }
                long jAbs = Math.abs(aMapLocation.getTime() - this.f92200f.getTime());
                if (30000 < jAbs) {
                    this.f92200f = aMapLocation;
                    return aMapLocation;
                }
                if (gd.a(aMapLocation, this.f92200f) > ((aMapLocation.getAccuracy() + this.f92200f.getAccuracy()) * 2.0f) + (((aMapLocation.getSpeed() + this.f92200f.getSpeed()) * jAbs) / 2000.0f) + 3000.0f) {
                    return this.f92200f;
                }
                this.f92200f = aMapLocation;
                return aMapLocation;
            }
        }
        return aMapLocation;
    }

    public final ey a(ey eyVar) {
        if (gd.b() - this.f92199e > 30000) {
            this.f92195a = eyVar;
            this.f92199e = gd.b();
            return this.f92195a;
        }
        this.f92199e = gd.b();
        if (!gd.a(this.f92195a) || !gd.a(eyVar)) {
            this.f92196b = gd.b();
            this.f92195a = eyVar;
            return eyVar;
        }
        if (eyVar.getTime() == this.f92195a.getTime() && eyVar.getAccuracy() < 300.0f) {
            return eyVar;
        }
        if ("gps".equals(eyVar.getProvider())) {
            this.f92196b = gd.b();
            this.f92195a = eyVar;
            return eyVar;
        }
        if (eyVar.c() != this.f92195a.c()) {
            this.f92196b = gd.b();
            this.f92195a = eyVar;
            return eyVar;
        }
        if (eyVar.getBuildingId() != null && !eyVar.getBuildingId().equals(this.f92195a.getBuildingId()) && !TextUtils.isEmpty(eyVar.getBuildingId())) {
            this.f92196b = gd.b();
            this.f92195a = eyVar;
            return eyVar;
        }
        this.f92198d = eyVar.getLocationType();
        float fA = gd.a(eyVar, this.f92195a);
        float accuracy = this.f92195a.getAccuracy();
        float accuracy2 = eyVar.getAccuracy();
        float f10 = accuracy2 - accuracy;
        long jB = gd.b();
        long j10 = jB - this.f92196b;
        boolean z10 = false;
        boolean z11 = accuracy <= 100.0f && accuracy2 > 299.0f;
        if (accuracy > 299.0f && accuracy2 > 299.0f) {
            z10 = true;
        }
        if (z11 || z10) {
            long j11 = this.f92197c;
            if (j11 == 0) {
                this.f92197c = jB;
            } else if (jB - j11 > 30000) {
                this.f92196b = jB;
                this.f92195a = eyVar;
                this.f92197c = 0L;
                return eyVar;
            }
            ey eyVarB = b(this.f92195a);
            this.f92195a = eyVarB;
            return eyVarB;
        }
        if (accuracy2 < 100.0f && accuracy > 299.0f) {
            this.f92196b = jB;
            this.f92195a = eyVar;
            this.f92197c = 0L;
            return eyVar;
        }
        if (accuracy2 <= 299.0f) {
            this.f92197c = 0L;
        }
        if (fA >= 10.0f || fA <= 0.1d || accuracy2 <= 5.0f) {
            if (f10 < 300.0f) {
                this.f92196b = gd.b();
                this.f92195a = eyVar;
                return eyVar;
            }
            if (j10 >= 30000) {
                this.f92196b = gd.b();
                this.f92195a = eyVar;
                return eyVar;
            }
            ey eyVarB2 = b(this.f92195a);
            this.f92195a = eyVarB2;
            return eyVarB2;
        }
        if (f10 >= -300.0f) {
            ey eyVarB3 = b(this.f92195a);
            this.f92195a = eyVarB3;
            return eyVarB3;
        }
        if (accuracy / accuracy2 >= 2.0f) {
            this.f92196b = jB;
            this.f92195a = eyVar;
            return eyVar;
        }
        ey eyVarB4 = b(this.f92195a);
        this.f92195a = eyVarB4;
        return eyVarB4;
    }

    public final void a() {
        this.f92195a = null;
        this.f92196b = 0L;
        this.f92197c = 0L;
        this.f92200f = null;
        this.f92201g = 0L;
    }

    public final void a(boolean z10) {
        this.f92202h = z10;
    }
}