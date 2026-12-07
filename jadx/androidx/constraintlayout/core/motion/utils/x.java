package androidx.constraintlayout.core.motion.utils;

/* JADX INFO: compiled from: VelocityMatrix.java */
/* JADX INFO: loaded from: classes2.dex */
public class x {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f39535g = "VelocityMatrix";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    float f39536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    float f39537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    float f39538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    float f39539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    float f39540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    float f39541f;

    public void a(float f10, float f11, int i10, int i11, float[] fArr) {
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = (f10 - 0.5f) * 2.0f;
        float f15 = (f11 - 0.5f) * 2.0f;
        float f16 = f12 + this.f39538c;
        float f17 = f13 + this.f39539d;
        float f18 = (this.f39536a * f14) + f16;
        float f19 = (this.f39537b * f15) + f17;
        float radians = (float) Math.toRadians(this.f39541f);
        float radians2 = (float) Math.toRadians(this.f39540e);
        double d10 = radians;
        double d11 = i11 * f15;
        float fSin = (((float) ((Math.sin(d10) * ((double) ((-i10) * f14))) - (Math.cos(d10) * d11))) * radians2) + f18;
        float fCos = (radians2 * ((float) ((Math.cos(d10) * ((double) (i10 * f14))) - (Math.sin(d10) * d11)))) + f19;
        fArr[0] = fSin;
        fArr[1] = fCos;
    }

    public void b() {
        this.f39540e = 0.0f;
        this.f39539d = 0.0f;
        this.f39538c = 0.0f;
        this.f39537b = 0.0f;
        this.f39536a = 0.0f;
    }

    public void c(h hVar, float f10) {
        if (hVar != null) {
            this.f39540e = hVar.c(f10);
        }
    }

    public void d(o oVar, float f10) {
        if (oVar != null) {
            this.f39540e = oVar.c(f10);
            this.f39541f = oVar.a(f10);
        }
    }

    public void e(h hVar, h hVar2, float f10) {
        if (hVar != null) {
            this.f39536a = hVar.c(f10);
        }
        if (hVar2 != null) {
            this.f39537b = hVar2.c(f10);
        }
    }

    public void f(o oVar, o oVar2, float f10) {
        if (oVar != null) {
            this.f39536a = oVar.c(f10);
        }
        if (oVar2 != null) {
            this.f39537b = oVar2.c(f10);
        }
    }

    public void g(h hVar, h hVar2, float f10) {
        if (hVar != null) {
            this.f39538c = hVar.c(f10);
        }
        if (hVar2 != null) {
            this.f39539d = hVar2.c(f10);
        }
    }

    public void h(o oVar, o oVar2, float f10) {
        if (oVar != null) {
            this.f39538c = oVar.c(f10);
        }
        if (oVar2 != null) {
            this.f39539d = oVar2.c(f10);
        }
    }
}