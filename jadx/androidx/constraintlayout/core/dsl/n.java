package androidx.constraintlayout.core.dsl;

import androidx.compose.material3.ob;

/* JADX INFO: compiled from: KeyPosition.java */
/* JADX INFO: loaded from: classes2.dex */
public class n extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f38709a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f38711c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f38710b = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f38712d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f38713e = Float.NaN;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f38714f = Float.NaN;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f38715g = Float.NaN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a f38716h = a.CARTESIAN;

    /* JADX INFO: compiled from: KeyPosition.java */
    public enum a {
        CARTESIAN,
        SCREEN,
        PATH
    }

    public n(String str, int i10) {
        this.f38709a = null;
        this.f38711c = 0;
        this.f38709a = str;
        this.f38711c = i10;
    }

    public int g() {
        return this.f38711c;
    }

    public float h() {
        return this.f38713e;
    }

    public float i() {
        return this.f38712d;
    }

    public float j() {
        return this.f38714f;
    }

    public float k() {
        return this.f38715g;
    }

    public a l() {
        return this.f38716h;
    }

    public String m() {
        return this.f38709a;
    }

    public String n() {
        return this.f38710b;
    }

    public void o(int i10) {
        this.f38711c = i10;
    }

    public void p(float f10) {
        this.f38713e = f10;
    }

    public void q(float f10) {
        this.f38712d = f10;
    }

    public void r(float f10) {
        this.f38714f = f10;
    }

    public void s(float f10) {
        this.f38715g = f10;
    }

    public void t(a aVar) {
        this.f38716h = aVar;
    }

    public String toString() {
        StringBuilder sbA = ob.a("KeyPositions:{\n");
        c(sbA, "target", this.f38709a);
        sbA.append("frame:");
        sbA.append(this.f38711c);
        sbA.append(",\n");
        if (this.f38716h != null) {
            sbA.append("type:'");
            sbA.append(this.f38716h);
            sbA.append("',\n");
        }
        c(sbA, "easing", this.f38710b);
        a(sbA, "percentX", this.f38714f);
        a(sbA, "percentY", this.f38715g);
        a(sbA, "percentWidth", this.f38712d);
        a(sbA, "percentHeight", this.f38713e);
        sbA.append("},\n");
        return sbA.toString();
    }

    public void u(String str) {
        this.f38709a = str;
    }

    public void v(String str) {
        this.f38710b = str;
    }
}