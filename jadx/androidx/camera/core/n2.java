package androidx.camera.core;

import android.util.Rational;
import androidx.annotation.c1;

/* JADX INFO: compiled from: MeteringPoint.java */
/* JADX INFO: loaded from: classes.dex */
public class n2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f5185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f5186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f5187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private Rational f5188d;

    n2(float f10, float f11, float f12, @androidx.annotation.q0 Rational rational) {
        this.f5185a = f10;
        this.f5186b = f11;
        this.f5187c = f12;
        this.f5188d = rational;
    }

    public float a() {
        return this.f5187c;
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public Rational b() {
        return this.f5188d;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public float c() {
        return this.f5185a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public float d() {
        return this.f5186b;
    }
}