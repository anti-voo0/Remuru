package androidx.constraintlayout.core.dsl;

/* JADX INFO: compiled from: OnSwipe.java */
/* JADX INFO: loaded from: classes2.dex */
public class s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f38727q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f38728r = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f38729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private d f38730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f38731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f38732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f38733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f38734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f38735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f38736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private float f38737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f38738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f38739k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f38740l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f38741m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f38742n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f38743o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private c f38744p;

    /* JADX INFO: compiled from: OnSwipe.java */
    public enum a {
        OVERSHOOT,
        BOUNCE_START,
        BOUNCE_END,
        BOUNCE_BOTH
    }

    /* JADX INFO: compiled from: OnSwipe.java */
    public enum b {
        UP,
        DOWN,
        LEFT,
        RIGHT,
        START,
        END,
        CLOCKWISE,
        ANTICLOCKWISE
    }

    /* JADX INFO: compiled from: OnSwipe.java */
    public enum c {
        VELOCITY,
        SPRING
    }

    /* JADX INFO: compiled from: OnSwipe.java */
    public enum d {
        TOP,
        LEFT,
        RIGHT,
        BOTTOM,
        MIDDLE,
        START,
        END
    }

    /* JADX INFO: compiled from: OnSwipe.java */
    public enum e {
        AUTOCOMPLETE,
        TO_START,
        NEVER_COMPLETE_END,
        TO_END,
        STOP,
        DECELERATE,
        DECELERATE_COMPLETE,
        NEVER_COMPLETE_START
    }

    public s() {
        this.f38729a = null;
        this.f38730b = null;
        this.f38731c = null;
        this.f38732d = null;
        this.f38733e = null;
        this.f38734f = null;
        this.f38735g = Float.NaN;
        this.f38736h = Float.NaN;
        this.f38737i = Float.NaN;
        this.f38738j = Float.NaN;
        this.f38739k = Float.NaN;
        this.f38740l = Float.NaN;
        this.f38741m = Float.NaN;
        this.f38742n = Float.NaN;
        this.f38743o = null;
        this.f38744p = null;
    }

    public s A(float f10) {
        this.f38739k = f10;
        return this;
    }

    public s B(float f10) {
        this.f38740l = f10;
        return this;
    }

    public s C(float f10) {
        this.f38741m = f10;
        return this;
    }

    public s D(float f10) {
        this.f38742n = f10;
        return this;
    }

    public s E(String str) {
        this.f38731c = str;
        return this;
    }

    public s F(d dVar) {
        this.f38730b = dVar;
        return this;
    }

    public c a() {
        return this.f38744p;
    }

    public b b() {
        return this.f38729a;
    }

    public float c() {
        return this.f38737i;
    }

    public float d() {
        return this.f38738j;
    }

    public String e() {
        return this.f38732d;
    }

    public float f() {
        return this.f38736h;
    }

    public float g() {
        return this.f38735g;
    }

    public e h() {
        return this.f38733e;
    }

    public String i() {
        return this.f38734f;
    }

    public a j() {
        return this.f38743o;
    }

    public float k() {
        return this.f38739k;
    }

    public float l() {
        return this.f38740l;
    }

    public float m() {
        return this.f38741m;
    }

    public float n() {
        return this.f38742n;
    }

    public String o() {
        return this.f38731c;
    }

    public d p() {
        return this.f38730b;
    }

    public void q(c cVar) {
        this.f38744p = cVar;
    }

    public s r(b bVar) {
        this.f38729a = bVar;
        return this;
    }

    public s s(int i10) {
        this.f38737i = i10;
        return this;
    }

    public s t(int i10) {
        this.f38738j = i10;
        return this;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OnSwipe:{\n");
        if (this.f38731c != null) {
            sb2.append("anchor:'");
            sb2.append(this.f38731c);
            sb2.append("',\n");
        }
        if (this.f38729a != null) {
            sb2.append("direction:'");
            sb2.append(this.f38729a.toString().toLowerCase());
            sb2.append("',\n");
        }
        if (this.f38730b != null) {
            sb2.append("side:'");
            sb2.append(this.f38730b.toString().toLowerCase());
            sb2.append("',\n");
        }
        if (!Float.isNaN(this.f38737i)) {
            sb2.append("scale:'");
            sb2.append(this.f38737i);
            sb2.append("',\n");
        }
        if (!Float.isNaN(this.f38738j)) {
            sb2.append("threshold:'");
            sb2.append(this.f38738j);
            sb2.append("',\n");
        }
        if (!Float.isNaN(this.f38735g)) {
            sb2.append("maxVelocity:'");
            sb2.append(this.f38735g);
            sb2.append("',\n");
        }
        if (!Float.isNaN(this.f38736h)) {
            sb2.append("maxAccel:'");
            sb2.append(this.f38736h);
            sb2.append("',\n");
        }
        if (this.f38732d != null) {
            sb2.append("limitBounds:'");
            sb2.append(this.f38732d);
            sb2.append("',\n");
        }
        if (this.f38744p != null) {
            sb2.append("mode:'");
            sb2.append(this.f38744p.toString().toLowerCase());
            sb2.append("',\n");
        }
        if (this.f38733e != null) {
            sb2.append("touchUp:'");
            sb2.append(this.f38733e.toString().toLowerCase());
            sb2.append("',\n");
        }
        if (!Float.isNaN(this.f38740l)) {
            sb2.append("springMass:'");
            sb2.append(this.f38740l);
            sb2.append("',\n");
        }
        if (!Float.isNaN(this.f38741m)) {
            sb2.append("springStiffness:'");
            sb2.append(this.f38741m);
            sb2.append("',\n");
        }
        if (!Float.isNaN(this.f38739k)) {
            sb2.append("springDamping:'");
            sb2.append(this.f38739k);
            sb2.append("',\n");
        }
        if (!Float.isNaN(this.f38742n)) {
            sb2.append("stopThreshold:'");
            sb2.append(this.f38742n);
            sb2.append("',\n");
        }
        if (this.f38743o != null) {
            sb2.append("springBoundary:'");
            sb2.append(this.f38743o);
            sb2.append("',\n");
        }
        if (this.f38734f != null) {
            sb2.append("around:'");
            sb2.append(this.f38734f);
            sb2.append("',\n");
        }
        sb2.append("},\n");
        return sb2.toString();
    }

    public s u(String str) {
        this.f38732d = str;
        return this;
    }

    public s v(int i10) {
        this.f38736h = i10;
        return this;
    }

    public s w(int i10) {
        this.f38735g = i10;
        return this;
    }

    public s x(e eVar) {
        this.f38733e = eVar;
        return this;
    }

    public s y(String str) {
        this.f38734f = str;
        return this;
    }

    public s z(a aVar) {
        this.f38743o = aVar;
        return this;
    }

    public s(String str, d dVar, b bVar) {
        this.f38732d = null;
        this.f38733e = null;
        this.f38734f = null;
        this.f38735g = Float.NaN;
        this.f38736h = Float.NaN;
        this.f38737i = Float.NaN;
        this.f38738j = Float.NaN;
        this.f38739k = Float.NaN;
        this.f38740l = Float.NaN;
        this.f38741m = Float.NaN;
        this.f38742n = Float.NaN;
        this.f38743o = null;
        this.f38744p = null;
        this.f38731c = str;
        this.f38730b = dVar;
        this.f38729a = bVar;
    }
}