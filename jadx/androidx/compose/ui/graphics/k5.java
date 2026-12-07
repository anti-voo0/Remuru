package androidx.compose.ui.graphics;

import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: GraphicsLayerModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\bA\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B©\u0001\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u0019\u001a\u00020\u0017\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J#\u0010+\u001a\u00020**\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J\u0013\u00101\u001a\u00020\"*\u000200H\u0016¢\u0006\u0004\b1\u00102R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00104\u001a\u0004\b:\u00106\"\u0004\b;\u00108R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u00104\u001a\u0004\b=\u00106\"\u0004\b>\u00108R\"\u0010\b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00104\u001a\u0004\b@\u00106\"\u0004\b4\u00108R\"\u0010\t\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00104\u001a\u0004\bB\u00106\"\u0004\bC\u00108R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00104\u001a\u0004\bD\u00106\"\u0004\bE\u00108R\"\u0010\u000b\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b@\u00104\u001a\u0004\bF\u00106\"\u0004\b<\u00108R\"\u0010\f\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u00104\u001a\u0004\bH\u00106\"\u0004\b?\u00108R\"\u0010\r\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u00104\u001a\u0004\bI\u00106\"\u0004\bA\u00108R\"\u0010\u000e\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u00104\u001a\u0004\b3\u00106\"\u0004\b9\u00108R\"\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u0010V\u001a\u0004\bW\u0010X\"\u0004\bY\u0010ZR$\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010[\u001a\u0004\b\\\u0010]\"\u0004\bU\u0010^R\"\u0010\u0018\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010K\u001a\u0004\b_\u0010M\"\u0004\b`\u0010OR\"\u0010\u0019\u001a\u00020\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010K\u001a\u0004\ba\u0010M\"\u0004\bb\u0010OR\"\u0010\u001b\u001a\u00020\u001a8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u0010:\u001a\u0004\bc\u0010d\"\u0004\be\u0010fR\"\u0010\u001d\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010:\u001a\u0004\bh\u0010d\"\u0004\bi\u0010fR$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\u001a\u0010q\u001a\u00020\u00138\u0016X\u0096D¢\u0006\f\n\u0004\b:\u0010V\u001a\u0004\bp\u0010XR'\u0010w\u001a\u0013\u0012\u0004\u0012\u00020s\u0012\u0004\u0012\u00020\"0r¢\u0006\u0002\bt8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0014\u0010y\u001a\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bx\u0010X¨\u0006z"}, d2 = {"Landroidx/compose/ui/graphics/k5;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/g0$d;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/s5;", "transformOrigin", "Landroidx/compose/ui/graphics/j5;", "shape", "", "clip", "Landroidx/compose/ui/graphics/x4;", "renderEffect", "Landroidx/compose/ui/graphics/h2;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/y2;", "compositingStrategy", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "hc", "()V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "i", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "p", "F", "C", "()F", "A", "(F)V", "q", "I", "D", "r", "getAlpha", "setAlpha", "s", "v", "t", "u", "n", "f0", "U", "E", "w", "x", "y", "z", "J", "b8", "()J", "D2", "(J)V", "Landroidx/compose/ui/graphics/j5;", "w4", "()Landroidx/compose/ui/graphics/j5;", "Y4", "(Landroidx/compose/ui/graphics/j5;)V", "B", "Z", "d", "()Z", "Q", "(Z)V", "Landroidx/compose/ui/graphics/x4;", "m", "()Landroidx/compose/ui/graphics/x4;", "(Landroidx/compose/ui/graphics/x4;)V", "k0", "m0", "N", "o0", "V", "()I", "K", "(I)V", "G", "h", "f", "H", "Landroidx/compose/ui/graphics/i2;", "g", "()Landroidx/compose/ui/graphics/i2;", "k", "(Landroidx/compose/ui/graphics/i2;)V", "q6", "isImportantForBounds", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/j3;", "Lkotlin/ExtensionFunctionType;", "L", "Lkotlin/jvm/functions/Function1;", "layerBlock", "Ib", "shouldAutoInvalidate", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class k5 extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.k2 {

    @qd.l
    private j5 A;
    private boolean B;

    @qd.m
    private x4 C;
    private long D;
    private long E;
    private int F;
    private int G;

    @qd.m
    private i2 H;
    private final boolean I;

    @qd.l
    private Function1<? super j3, Unit> L;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private float f32552p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f32553q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private float f32554r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private float f32555s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private float f32556t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private float f32557u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private float f32558v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private float f32559w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private float f32560x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private float f32561y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f32562z;

    /* JADX INFO: compiled from: GraphicsLayerModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<j3, Unit> {
        a() {
            super(1);
        }

        public final void d(j3 j3Var) {
            j3Var.A(k5.this.C());
            j3Var.D(k5.this.I());
            j3Var.setAlpha(k5.this.getAlpha());
            j3Var.F(k5.this.v());
            j3Var.n(k5.this.u());
            j3Var.U(k5.this.f0());
            j3Var.r(k5.this.E());
            j3Var.s(k5.this.x());
            j3Var.t(k5.this.y());
            j3Var.q(k5.this.p());
            j3Var.D2(k5.this.b8());
            j3Var.Y4(k5.this.w4());
            j3Var.Q(k5.this.d());
            j3Var.B(k5.this.m());
            j3Var.m0(k5.this.k0());
            j3Var.o0(k5.this.N());
            j3Var.K(k5.this.V());
            j3Var.f(k5.this.h());
            j3Var.k(k5.this.g());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(j3 j3Var) {
            d(j3Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: GraphicsLayerModifier.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/t2$a;", "", "d", "(Landroidx/compose/ui/layout/t2$a;)V"}, k = 3, mv = {2, 1, 0})
    static final class b extends Lambda implements Function1<t2.a, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.t2 f32564b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ k5 f32565c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.layout.t2 t2Var, k5 k5Var) {
            super(1);
            this.f32564b = t2Var;
            this.f32565c = k5Var;
        }

        public final void d(t2.a aVar) {
            t2.a.F0(aVar, this.f32564b, 0, 0, 0.0f, this.f32565c.L, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(t2.a aVar) {
            d(aVar);
            return Unit.f107790a;
        }
    }

    public /* synthetic */ k5(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10, int i11, i2 i2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, j5Var, z10, x4Var, j11, j12, i10, i11, i2Var);
    }

    public final void A(float f10) {
        this.f32552p = f10;
    }

    public final void B(@qd.m x4 x4Var) {
        this.C = x4Var;
    }

    public final float C() {
        return this.f32552p;
    }

    public final void D(float f10) {
        this.f32553q = f10;
    }

    public final void D2(long j10) {
        this.f32562z = j10;
    }

    public final float E() {
        return this.f32558v;
    }

    public final void F(float f10) {
        this.f32555s = f10;
    }

    public final float I() {
        return this.f32553q;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    public final void K(int i10) {
        this.F = i10;
    }

    public final long N() {
        return this.E;
    }

    public final void Q(boolean z10) {
        this.B = z10;
    }

    public final void U(float f10) {
        this.f32557u = f10;
    }

    public final int V() {
        return this.F;
    }

    public final void Y4(@qd.l j5 j5Var) {
        this.A = j5Var;
    }

    public final long b8() {
        return this.f32562z;
    }

    public final boolean d() {
        return this.B;
    }

    public final void f(int i10) {
        this.G = i10;
    }

    public final float f0() {
        return this.f32557u;
    }

    @qd.m
    public final i2 g() {
        return this.H;
    }

    public final float getAlpha() {
        return this.f32554r;
    }

    public final int h() {
        return this.G;
    }

    public final void hc() throws Throwable {
        androidx.compose.ui.node.j0.f(this, this.L);
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public androidx.compose.ui.layout.g1 i(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l androidx.compose.ui.layout.e1 e1Var, long j10) {
        androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(j10);
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new b(t2VarZ0, this), 4, null);
    }

    public final void k(@qd.m i2 i2Var) {
        this.H = i2Var;
    }

    public final long k0() {
        return this.D;
    }

    @qd.m
    public final x4 m() {
        return this.C;
    }

    public final void m0(long j10) {
        this.D = j10;
    }

    public final void n(float f10) {
        this.f32556t = f10;
    }

    public final void o0(long j10) {
        this.E = j10;
    }

    public final float p() {
        return this.f32561y;
    }

    public final void q(float f10) {
        this.f32561y = f10;
    }

    @Override // androidx.compose.ui.node.k2
    public boolean q6() {
        return this.I;
    }

    public final void r(float f10) {
        this.f32558v = f10;
    }

    public final void s(float f10) {
        this.f32559w = f10;
    }

    public final void setAlpha(float f10) {
        this.f32554r = f10;
    }

    public final void t(float f10) {
        this.f32560x = f10;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SimpleGraphicsLayerModifier(scaleX=");
        sb2.append(this.f32552p);
        sb2.append(", scaleY=");
        sb2.append(this.f32553q);
        sb2.append(", alpha = ");
        sb2.append(this.f32554r);
        sb2.append(", translationX=");
        sb2.append(this.f32555s);
        sb2.append(", translationY=");
        sb2.append(this.f32556t);
        sb2.append(", shadowElevation=");
        sb2.append(this.f32557u);
        sb2.append(", rotationX=");
        sb2.append(this.f32558v);
        sb2.append(", rotationY=");
        sb2.append(this.f32559w);
        sb2.append(", rotationZ=");
        sb2.append(this.f32560x);
        sb2.append(", cameraDistance=");
        sb2.append(this.f32561y);
        sb2.append(", transformOrigin=");
        sb2.append((Object) s5.n(this.f32562z));
        sb2.append(", shape=");
        sb2.append(this.A);
        sb2.append(", clip=");
        sb2.append(this.B);
        sb2.append(", renderEffect=");
        sb2.append(this.C);
        sb2.append(", ambientShadowColor=");
        androidx.compose.animation.c1.a(this.D, sb2, ", spotShadowColor=");
        androidx.compose.animation.c1.a(this.E, sb2, ", compositingStrategy=");
        sb2.append((Object) y2.i(this.F));
        sb2.append(", blendMode=");
        sb2.append((Object) n1.I(this.G));
        sb2.append(", colorFilter=");
        sb2.append(this.H);
        sb2.append(')');
        return sb2.toString();
    }

    public final float u() {
        return this.f32556t;
    }

    public final float v() {
        return this.f32555s;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        if (androidx.compose.ui.l.f34031h && this.B) {
            androidx.compose.ui.semantics.h0.Z1(k0Var, this.A);
        }
    }

    @qd.l
    public final j5 w4() {
        return this.A;
    }

    public final float x() {
        return this.f32559w;
    }

    public final float y() {
        return this.f32560x;
    }

    private k5(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10, int i11, i2 i2Var) {
        this.f32552p = f10;
        this.f32553q = f11;
        this.f32554r = f12;
        this.f32555s = f13;
        this.f32556t = f14;
        this.f32557u = f15;
        this.f32558v = f16;
        this.f32559w = f17;
        this.f32560x = f18;
        this.f32561y = f19;
        this.f32562z = j10;
        this.A = j5Var;
        this.B = z10;
        this.C = x4Var;
        this.D = j11;
        this.E = j12;
        this.F = i10;
        this.G = i11;
        this.H = i2Var;
        this.L = new a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public k5(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10, int i11, i2 i2Var, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        int i13;
        int i14;
        if ((i12 & 65536) != 0) {
            y2.f33479b.getClass();
            i13 = y2.f33480c;
        } else {
            i13 = i10;
        }
        if ((i12 & 131072) != 0) {
            n1.f32781b.getClass();
            i14 = n1.f32785f;
        } else {
            i14 = i11;
        }
        this(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, j5Var, z10, x4Var, j11, j12, i13, i14, (i12 & 262144) != 0 ? null : i2Var);
    }
}