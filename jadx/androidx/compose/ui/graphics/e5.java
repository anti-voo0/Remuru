package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphicsLayerScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0003R\"\u0010\u000e\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR*\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R*\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\t\u0010\u0014\"\u0004\b\u0019\u0010\u0016R*\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0012\u001a\u0004\b\u001c\u0010\u0014\"\u0004\b\u001d\u0010\u0016R*\u0010!\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b \u0010\u0014\"\u0004\b\u0012\u0010\u0016R*\u0010%\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u0012\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R*\u0010)\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b&\u0010\u0012\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R*\u00101\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R*\u00105\u001a\u00020*2\u0006\u0010\u0010\u001a\u00020*8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b2\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R*\u00109\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b6\u0010\u0012\u001a\u0004\b7\u0010\u0014\"\u0004\b8\u0010\u0016R*\u0010=\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0012\u001a\u0004\b;\u0010\u0014\"\u0004\b<\u0010\u0016R*\u0010A\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0012\u001a\u0004\b?\u0010\u0014\"\u0004\b@\u0010\u0016R*\u0010E\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bB\u0010\u0012\u001a\u0004\bC\u0010\u0014\"\u0004\bD\u0010\u0016R*\u0010I\u001a\u00020F2\u0006\u0010\u0010\u001a\u00020F8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010,\u001a\u0004\bG\u0010.\"\u0004\bH\u00100R*\u0010Q\u001a\u00020J2\u0006\u0010\u0010\u001a\u00020J8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR*\u0010W\u001a\u00020R2\u0006\u0010\u0010\u001a\u00020R8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bC\u0010S\u001a\u0004\b\u001b\u0010T\"\u0004\bU\u0010VR*\u0010[\u001a\u00020X2\u0006\u0010\u0010\u001a\u00020X8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\bD\u0010\t\u001a\u0004\bY\u0010\u000b\"\u0004\bZ\u0010\rR\"\u0010^\u001a\u00020\\8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b8\u0010,\u001a\u0004\b\u001f\u0010.\"\u0004\b]\u00100R\"\u0010d\u001a\u00020_8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b<\u0010`\u001a\u0004\b2\u0010a\"\u0004\bb\u0010cR\"\u0010j\u001a\u00020e8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010f\u001a\u0004\bK\u0010g\"\u0004\bh\u0010iR.\u0010p\u001a\u0004\u0018\u00010k2\b\u0010\u0010\u001a\u0004\u0018\u00010k8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b#\u0010l\u001a\u0004\bB\u0010m\"\u0004\bn\u0010oR.\u0010u\u001a\u0004\u0018\u00010q2\b\u0010\u0010\u001a\u0004\u0018\u00010q8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010r\u001a\u0004\b&\u0010s\"\u0004\b:\u0010tR*\u0010w\u001a\u00020v2\u0006\u0010\u0010\u001a\u00020v8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b\n\u0010\t\u001a\u0004\b+\u0010\u000b\"\u0004\b\"\u0010\rR$\u0010~\u001a\u0004\u0018\u00010x8\u0000@\u0001X\u0080\u000e¢\u0006\u0012\n\u0004\b;\u0010y\u001a\u0004\bz\u0010{\"\u0004\b|\u0010}R\u0014\u0010\u007f\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0014R\u0016\u0010\u0081\u0001\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0007\u001a\u0005\b\u0080\u0001\u0010\u0014¨\u0006\u0082\u0001"}, d2 = {"Landroidx/compose/ui/graphics/e5;", "Landroidx/compose/ui/graphics/j3;", "<init>", "()V", "", "G", "T", "", "a", "I", "w", "()I", "O", "(I)V", "mutatedFields", "", "value", "b", "F", "C", "()F", "A", "(F)V", "scaleX", "c", "D", "scaleY", "d", "getAlpha", "setAlpha", "alpha", "e", "v", "translationX", "f", "u", "n", "translationY", "g", "f0", "U", "shadowElevation", "Landroidx/compose/ui/graphics/h2;", "h", "J", "k0", "()J", "m0", "(J)V", "ambientShadowColor", "i", "N", "o0", "spotShadowColor", "j", "E", "r", "rotationX", "k", "x", "s", "rotationY", "l", "y", "t", "rotationZ", "m", "p", "q", "cameraDistance", "Landroidx/compose/ui/graphics/s5;", "b8", "D2", "transformOrigin", "Landroidx/compose/ui/graphics/j5;", "o", "Landroidx/compose/ui/graphics/j5;", "w4", "()Landroidx/compose/ui/graphics/j5;", "Y4", "(Landroidx/compose/ui/graphics/j5;)V", "shape", "", "Z", "()Z", "Q", "(Z)V", "clip", "Landroidx/compose/ui/graphics/y2;", "V", "K", "compositingStrategy", "Lo0/n;", "S", "size", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/unit/e;", "()Landroidx/compose/ui/unit/e;", "L", "(Landroidx/compose/ui/unit/e;)V", "graphicsDensity", "Landroidx/compose/ui/unit/x;", "Landroidx/compose/ui/unit/x;", "()Landroidx/compose/ui/unit/x;", "M", "(Landroidx/compose/ui/unit/x;)V", "layoutDirection", "Landroidx/compose/ui/graphics/x4;", "Landroidx/compose/ui/graphics/x4;", "()Landroidx/compose/ui/graphics/x4;", "B", "(Landroidx/compose/ui/graphics/x4;)V", "renderEffect", "Landroidx/compose/ui/graphics/i2;", "Landroidx/compose/ui/graphics/i2;", "()Landroidx/compose/ui/graphics/i2;", "(Landroidx/compose/ui/graphics/i2;)V", "colorFilter", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroidx/compose/ui/graphics/y3;", "Landroidx/compose/ui/graphics/y3;", "z", "()Landroidx/compose/ui/graphics/y3;", "P", "(Landroidx/compose/ui/graphics/y3;)V", "outline", "density", "s0", "fontScale", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class e5 implements j3 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f32447y = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f32448a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f32452e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private float f32453f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private float f32454g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private float f32457j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f32458k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f32459l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f32461n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private j5 f32462o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f32463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f32464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f32465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f32466s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f32467t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private x4 f32468u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private i2 f32469v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f32470w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private y3 f32471x;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f32449b = 1.0f;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f32450c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f32451d = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f32455h = k3.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f32456i = k3.b();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private float f32460m = 8.0f;

    public e5() {
        s5.f32902b.getClass();
        this.f32461n = s5.f32903c;
        this.f32462o = w4.a();
        y2.f33479b.getClass();
        this.f32464q = y2.f33480c;
        o0.n.f114514b.getClass();
        this.f32465r = o0.n.f114516d;
        this.f32466s = androidx.compose.ui.unit.g.b(1.0f, 0.0f, 2, null);
        this.f32467t = androidx.compose.ui.unit.x.Ltr;
        n1.f32781b.getClass();
        this.f32470w = n1.f32785f;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void A(float f10) {
        if (this.f32449b == f10) {
            return;
        }
        this.f32448a |= 1;
        this.f32449b = f10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void B(@qd.m x4 x4Var) {
        if (Intrinsics.g(this.f32468u, x4Var)) {
            return;
        }
        this.f32448a |= 131072;
        this.f32468u = x4Var;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float C() {
        return this.f32449b;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void D(float f10) {
        if (this.f32450c == f10) {
            return;
        }
        this.f32448a |= 2;
        this.f32450c = f10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void D2(long j10) {
        if (s5.i(this.f32461n, j10)) {
            return;
        }
        this.f32448a |= 4096;
        this.f32461n = j10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float E() {
        return this.f32457j;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void F(float f10) {
        if (this.f32452e == f10) {
            return;
        }
        this.f32448a |= 8;
        this.f32452e = f10;
    }

    public final void G() {
        A(1.0f);
        D(1.0f);
        setAlpha(1.0f);
        F(0.0f);
        n(0.0f);
        U(0.0f);
        m0(k3.b());
        o0(k3.b());
        r(0.0f);
        s(0.0f);
        t(0.0f);
        q(8.0f);
        s5.f32902b.getClass();
        D2(s5.f32903c);
        Y4(w4.a());
        Q(false);
        B(null);
        k(null);
        n1.f32781b.getClass();
        f(n1.f32785f);
        y2.f33479b.getClass();
        K(y2.f33480c);
        o0.n.f114514b.getClass();
        this.f32465r = o0.n.f114516d;
        this.f32471x = null;
        this.f32448a = 0;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float I() {
        return this.f32450c;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void K(int i10) {
        if (this.f32464q == i10) {
            return;
        }
        this.f32448a |= 32768;
        this.f32464q = i10;
    }

    public final void L(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f32466s = eVar;
    }

    public final void M(@qd.l androidx.compose.ui.unit.x xVar) {
        this.f32467t = xVar;
    }

    @Override // androidx.compose.ui.graphics.j3
    public long N() {
        return this.f32456i;
    }

    public final void O(int i10) {
        this.f32448a = i10;
    }

    @androidx.annotation.m1
    public final void P(@qd.m y3 y3Var) {
        this.f32471x = y3Var;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void Q(boolean z10) {
        if (this.f32463p != z10) {
            this.f32448a |= 16384;
            this.f32463p = z10;
        }
    }

    public void S(long j10) {
        this.f32465r = j10;
    }

    public final void T() {
        this.f32471x = this.f32462o.a(this.f32465r, this.f32467t, this.f32466s);
    }

    @Override // androidx.compose.ui.graphics.j3
    public void U(float f10) {
        if (this.f32454g == f10) {
            return;
        }
        this.f32448a |= 32;
        this.f32454g = f10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public int V() {
        return this.f32464q;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void Y4(@qd.l j5 j5Var) {
        if (Intrinsics.g(this.f32462o, j5Var)) {
            return;
        }
        this.f32448a |= 8192;
        this.f32462o = j5Var;
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f32466s.a();
    }

    @Override // androidx.compose.ui.graphics.j3
    public long b8() {
        return this.f32461n;
    }

    @Override // androidx.compose.ui.graphics.j3
    public boolean d() {
        return this.f32463p;
    }

    @Override // androidx.compose.ui.graphics.j3
    public long e() {
        return this.f32465r;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void f(int i10) {
        if (this.f32470w == i10) {
            return;
        }
        this.f32448a |= 524288;
        this.f32470w = i10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float f0() {
        return this.f32454g;
    }

    @Override // androidx.compose.ui.graphics.j3
    @qd.m
    public i2 g() {
        return this.f32469v;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float getAlpha() {
        return this.f32451d;
    }

    @Override // androidx.compose.ui.graphics.j3
    public int h() {
        return this.f32470w;
    }

    @qd.l
    public final androidx.compose.ui.unit.e i() {
        return this.f32466s;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void k(@qd.m i2 i2Var) {
        if (Intrinsics.g(this.f32469v, i2Var)) {
            return;
        }
        this.f32448a |= 262144;
        this.f32469v = i2Var;
    }

    @Override // androidx.compose.ui.graphics.j3
    public long k0() {
        return this.f32455h;
    }

    @Override // androidx.compose.ui.graphics.j3
    @qd.m
    public x4 m() {
        return this.f32468u;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void m0(long j10) {
        if (h2.y(this.f32455h, j10)) {
            return;
        }
        this.f32448a |= 64;
        this.f32455h = j10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void n(float f10) {
        if (this.f32453f == f10) {
            return;
        }
        this.f32448a |= 16;
        this.f32453f = f10;
    }

    @qd.l
    public final androidx.compose.ui.unit.x o() {
        return this.f32467t;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void o0(long j10) {
        if (h2.y(this.f32456i, j10)) {
            return;
        }
        this.f32448a |= 128;
        this.f32456i = j10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float p() {
        return this.f32460m;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void q(float f10) {
        if (this.f32460m == f10) {
            return;
        }
        this.f32448a |= 2048;
        this.f32460m = f10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void r(float f10) {
        if (this.f32457j == f10) {
            return;
        }
        this.f32448a |= 256;
        this.f32457j = f10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void s(float f10) {
        if (this.f32458k == f10) {
            return;
        }
        this.f32448a |= 512;
        this.f32458k = f10;
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f32466s.s0();
    }

    @Override // androidx.compose.ui.graphics.j3
    public void setAlpha(float f10) {
        if (this.f32451d == f10) {
            return;
        }
        this.f32448a |= 4;
        this.f32451d = f10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public void t(float f10) {
        if (this.f32459l == f10) {
            return;
        }
        this.f32448a |= 1024;
        this.f32459l = f10;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float u() {
        return this.f32453f;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float v() {
        return this.f32452e;
    }

    public final int w() {
        return this.f32448a;
    }

    @Override // androidx.compose.ui.graphics.j3
    @qd.l
    public j5 w4() {
        return this.f32462o;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float x() {
        return this.f32458k;
    }

    @Override // androidx.compose.ui.graphics.j3
    public float y() {
        return this.f32459l;
    }

    @qd.m
    public final y3 z() {
        return this.f32471x;
    }
}