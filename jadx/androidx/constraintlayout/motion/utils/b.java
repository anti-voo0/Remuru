package androidx.constraintlayout.motion.utils;

import androidx.constraintlayout.core.motion.utils.p;
import androidx.constraintlayout.core.motion.utils.r;
import androidx.constraintlayout.core.motion.utils.s;
import androidx.constraintlayout.motion.widget.q;

/* JADX INFO: compiled from: StopLogic.java */
/* JADX INFO: loaded from: classes2.dex */
public class b extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f40216a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p f40217b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private r f40218c;

    public b() {
        s sVar = new s();
        this.f40216a = sVar;
        this.f40218c = sVar;
    }

    @Override // androidx.constraintlayout.motion.widget.q
    public float a() {
        return this.f40218c.a();
    }

    public void b(float f10, float f11, float f12, float f13, float f14, float f15) {
        s sVar = this.f40216a;
        this.f40218c = sVar;
        sVar.c(f10, f11, f12, f13, f14, f15);
    }

    public String c(String str, float f10) {
        return this.f40218c.A(str, f10);
    }

    public float d(float f10) {
        return this.f40218c.z(f10);
    }

    public boolean e() {
        return this.f40218c.y();
    }

    public void f(float f10, float f11, float f12, float f13, float f14, float f15, float f16, int i10) {
        if (this.f40217b == null) {
            this.f40217b = new p();
        }
        p pVar = this.f40217b;
        this.f40218c = pVar;
        pVar.e(f10, f11, f12, f13, f14, f15, f16, i10);
    }

    @Override // androidx.constraintlayout.motion.widget.q, android.animation.TimeInterpolator
    public float getInterpolation(float f10) {
        return this.f40218c.getInterpolation(f10);
    }
}