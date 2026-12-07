package androidx.constraintlayout.core.dsl;

import androidx.compose.material3.ob;

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: classes2.dex */
public class u {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f38753e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f38754f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f38755g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s f38749a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final int f38750b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f38751c = 400;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f38752d = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f38756h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f38757i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f38758j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f38759k = 400;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f38760l = 0.0f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private m f38761m = new m();

    public u(String str, String str2) {
        this.f38753e = null;
        this.f38754f = null;
        this.f38755g = null;
        this.f38753e = "default";
        this.f38755g = str;
        this.f38754f = str2;
    }

    public String a() {
        return this.f38753e;
    }

    public void b(int i10) {
        this.f38759k = i10;
    }

    public void c(String str) {
        this.f38755g = str;
    }

    public void d(String str) {
        this.f38753e = str;
    }

    public void e(q qVar) {
        this.f38761m.a(qVar);
    }

    public void f(s sVar) {
        this.f38749a = sVar;
    }

    public void g(float f10) {
        this.f38760l = f10;
    }

    public void h(String str) {
        this.f38754f = str;
    }

    String i() {
        return toString();
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f38753e);
        sb2.append(":{\nfrom:'");
        sb2.append(this.f38755g);
        sb2.append("',\nto:'");
        String strA = android.support.v4.media.c.a(sb2, this.f38754f, "',\n");
        if (this.f38759k != 400) {
            strA = android.support.v4.media.b.a(androidx.camera.core.processing.util.e.a(strA, "duration:"), this.f38759k, ",\n");
        }
        if (this.f38760l != 0.0f) {
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(strA, "stagger:");
            sbA.append(this.f38760l);
            sbA.append(",\n");
            strA = sbA.toString();
        }
        if (this.f38749a != null) {
            StringBuilder sbA2 = ob.a(strA);
            sbA2.append(this.f38749a.toString());
            strA = sbA2.toString();
        }
        StringBuilder sbA3 = ob.a(strA);
        sbA3.append(this.f38761m.toString());
        return androidx.camera.core.k.a(sbA3.toString(), "},\n");
    }

    public u(String str, String str2, String str3) {
        this.f38753e = null;
        this.f38754f = null;
        this.f38755g = null;
        this.f38753e = str;
        this.f38755g = str2;
        this.f38754f = str3;
    }
}