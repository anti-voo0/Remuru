package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.ULong;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: GraphicsLayerModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u001e\b\u0082\b\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B£\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0016\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020$*\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b,\u0010+J\u0010\u0010-\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b-\u0010+J\u0010\u0010.\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b.\u0010+J\u0010\u0010/\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b/\u0010+J\u0010\u00100\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b0\u0010+J\u0010\u00101\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b1\u0010+J\u0010\u00102\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b2\u0010+J\u0010\u00103\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b3\u0010+J\u0010\u00104\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b4\u0010+J\u0010\u00105\u001a\u00020\u000eHÆ\u0003¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0010HÆ\u0003¢\u0006\u0004\b7\u00108J\u0010\u00109\u001a\u00020\u0012HÆ\u0003¢\u0006\u0004\b9\u0010:J\u0012\u0010;\u001a\u0004\u0018\u00010\u0014HÆ\u0003¢\u0006\u0004\b;\u0010<J\u0010\u0010=\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b=\u00106J\u0010\u0010>\u001a\u00020\u0016HÆ\u0003¢\u0006\u0004\b>\u00106J\u0010\u0010?\u001a\u00020\u0019HÆ\u0003¢\u0006\u0004\b?\u0010@J\u0010\u0010A\u001a\u00020\u001bHÆ\u0003¢\u0006\u0004\bA\u0010@J\u0012\u0010B\u001a\u0004\u0018\u00010\u001dHÆ\u0003¢\u0006\u0004\bB\u0010CJÒ\u0001\u0010D\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u00162\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÆ\u0001¢\u0006\u0004\bD\u0010EJ\u0010\u0010G\u001a\u00020FHÖ\u0001¢\u0006\u0004\bG\u0010HJ\u0010\u0010J\u001a\u00020IHÖ\u0001¢\u0006\u0004\bJ\u0010@J\u001a\u0010M\u001a\u00020\u00122\b\u0010L\u001a\u0004\u0018\u00010KHÖ\u0003¢\u0006\u0004\bM\u0010NR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010O\u001a\u0004\bP\u0010+R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bQ\u0010O\u001a\u0004\bR\u0010+R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010O\u001a\u0004\bS\u0010+R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b4\u0010O\u001a\u0004\bT\u0010+R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b5\u0010O\u001a\u0004\bU\u0010+R\u0017\u0010\t\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b7\u0010O\u001a\u0004\bV\u0010+R\u0017\u0010\n\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\bW\u0010O\u001a\u0004\bX\u0010+R\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b9\u0010O\u001a\u0004\bY\u0010+R\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b;\u0010O\u001a\u0004\bZ\u0010+R\u0017\u0010\r\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b=\u0010O\u001a\u0004\b[\u0010+R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b>\u0010\\\u001a\u0004\b]\u00106R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b?\u0010^\u001a\u0004\b_\u00108R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b`\u0010a\u001a\u0004\b\\\u0010:R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\bA\u0010b\u001a\u0004\bc\u0010<R\u0017\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\bB\u0010\\\u001a\u0004\bO\u00106R\u0017\u0010\u0018\u001a\u00020\u00168\u0006¢\u0006\f\n\u0004\b,\u0010\\\u001a\u0004\bd\u00106R\u0017\u0010\u001a\u001a\u00020\u00198\u0006¢\u0006\f\n\u0004\b-\u0010[\u001a\u0004\be\u0010@R\u0017\u0010\u001c\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b.\u0010[\u001a\u0004\bf\u0010@R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b/\u0010g\u001a\u0004\bh\u0010C¨\u0006i"}, d2 = {"Landroidx/compose/ui/graphics/h3;", "Landroidx/compose/ui/node/g1;", "Landroidx/compose/ui/graphics/k5;", "", "scaleX", "scaleY", "alpha", "translationX", "translationY", "shadowElevation", "rotationX", "rotationY", "rotationZ", "cameraDistance", "Landroidx/compose/ui/graphics/s5;", "transformOrigin", "Landroidx/compose/ui/graphics/j5;", "shape", "", "clip", "Landroidx/compose/ui/graphics/x4;", "renderEffect", "Landroidx/compose/ui/graphics/h2;", "ambientShadowColor", "spotShadowColor", "Landroidx/compose/ui/graphics/y2;", "compositingStrategy", "Landroidx/compose/ui/graphics/n1;", "blendMode", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "<init>", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "D", "()Landroidx/compose/ui/graphics/k5;", "node", "", "m0", "(Landroidx/compose/ui/graphics/k5;)V", "Landroidx/compose/ui/platform/n2;", "c", "(Landroidx/compose/ui/platform/n2;)V", "e", "()F", "r", "s", "t", "u", "v", "x", "y", "A", "f", "g", "()J", "h", "()Landroidx/compose/ui/graphics/j5;", "j", "()Z", "k", "()Landroidx/compose/ui/graphics/x4;", "l", "m", "n", "()I", "p", "q", "()Landroidx/compose/ui/graphics/i2;", "B", "(FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILandroidx/compose/ui/graphics/i2;)Landroidx/compose/ui/graphics/h3;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "F", "V", "d", "X", "E", "i0", "k0", "a0", "i", "R", "T", "U", "I", "J", "g0", "Landroidx/compose/ui/graphics/j5;", "d0", "o", "Z", "Landroidx/compose/ui/graphics/x4;", "Q", "f0", "N", "H", "Landroidx/compose/ui/graphics/i2;", "K", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class h3 extends androidx.compose.ui.node.g1<k5> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f32509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f32510d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f32511e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f32512f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f32513g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float f32514h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float f32515i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final float f32516j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final float f32517k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final float f32518l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final long f32519m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final j5 f32520n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final boolean f32521o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private final x4 f32522p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final long f32523q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final long f32524r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final int f32525s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final int f32526t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.m
    private final i2 f32527u;

    public /* synthetic */ h3(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10, int i11, i2 i2Var, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, j5Var, z10, x4Var, j11, j12, i10, i11, i2Var);
    }

    public static h3 C(h3 h3Var, float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10, int i11, i2 i2Var, int i12, Object obj) {
        float f20 = (i12 & 1) != 0 ? h3Var.f32509c : f10;
        float f21 = (i12 & 2) != 0 ? h3Var.f32510d : f11;
        float f22 = (i12 & 4) != 0 ? h3Var.f32511e : f12;
        float f23 = (i12 & 8) != 0 ? h3Var.f32512f : f13;
        float f24 = (i12 & 16) != 0 ? h3Var.f32513g : f14;
        float f25 = (i12 & 32) != 0 ? h3Var.f32514h : f15;
        float f26 = (i12 & 64) != 0 ? h3Var.f32515i : f16;
        float f27 = (i12 & 128) != 0 ? h3Var.f32516j : f17;
        float f28 = (i12 & 256) != 0 ? h3Var.f32517k : f18;
        float f29 = (i12 & 512) != 0 ? h3Var.f32518l : f19;
        long j13 = (i12 & 1024) != 0 ? h3Var.f32519m : j10;
        j5 j5Var2 = (i12 & 2048) != 0 ? h3Var.f32520n : j5Var;
        boolean z11 = (i12 & 4096) != 0 ? h3Var.f32521o : z10;
        float f30 = f20;
        x4 x4Var2 = (i12 & 8192) != 0 ? h3Var.f32522p : x4Var;
        long j14 = (i12 & 16384) != 0 ? h3Var.f32523q : j11;
        long j15 = (i12 & 32768) != 0 ? h3Var.f32524r : j12;
        int i13 = (i12 & 65536) != 0 ? h3Var.f32525s : i10;
        int i14 = (i12 & 131072) != 0 ? h3Var.f32526t : i11;
        int i15 = i13;
        i2 i2Var2 = (i12 & 262144) != 0 ? h3Var.f32527u : i2Var;
        h3Var.getClass();
        return new h3(f30, f21, f22, f23, f24, f25, f26, f27, f28, f29, j13, j5Var2, z11, x4Var2, j14, j15, i15, i14, i2Var2);
    }

    public final float A() {
        return this.f32517k;
    }

    @qd.l
    public final h3 B(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, @qd.l j5 j5Var, boolean z10, @qd.m x4 x4Var, long j11, long j12, int i10, int i11, @qd.m i2 i2Var) {
        return new h3(f10, f11, f12, f13, f14, f15, f16, f17, f18, f19, j10, j5Var, z10, x4Var, j11, j12, i10, i11, i2Var);
    }

    @Override // androidx.compose.ui.node.g1
    @qd.l
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public k5 a() {
        return new k5(this.f32509c, this.f32510d, this.f32511e, this.f32512f, this.f32513g, this.f32514h, this.f32515i, this.f32516j, this.f32517k, this.f32518l, this.f32519m, this.f32520n, this.f32521o, this.f32522p, this.f32523q, this.f32524r, this.f32525s, this.f32526t, this.f32527u, null);
    }

    public final float E() {
        return this.f32511e;
    }

    public final long F() {
        return this.f32523q;
    }

    public final int H() {
        return this.f32526t;
    }

    public final float I() {
        return this.f32518l;
    }

    public final boolean J() {
        return this.f32521o;
    }

    @qd.m
    public final i2 K() {
        return this.f32527u;
    }

    public final int N() {
        return this.f32525s;
    }

    @qd.m
    public final x4 Q() {
        return this.f32522p;
    }

    public final float R() {
        return this.f32515i;
    }

    public final float T() {
        return this.f32516j;
    }

    public final float U() {
        return this.f32517k;
    }

    public final float V() {
        return this.f32509c;
    }

    public final float X() {
        return this.f32510d;
    }

    public final float a0() {
        return this.f32514h;
    }

    @Override // androidx.compose.ui.node.g1
    public void c(@qd.l androidx.compose.ui.platform.n2 n2Var) {
        n2Var.d("graphicsLayer");
        n2Var.b().c("scaleX", Float.valueOf(this.f32509c));
        n2Var.b().c("scaleY", Float.valueOf(this.f32510d));
        n2Var.b().c("alpha", Float.valueOf(this.f32511e));
        n2Var.b().c("translationX", Float.valueOf(this.f32512f));
        n2Var.b().c("translationY", Float.valueOf(this.f32513g));
        n2Var.b().c("shadowElevation", Float.valueOf(this.f32514h));
        n2Var.b().c("rotationX", Float.valueOf(this.f32515i));
        n2Var.b().c("rotationY", Float.valueOf(this.f32516j));
        n2Var.b().c("rotationZ", Float.valueOf(this.f32517k));
        n2Var.b().c("cameraDistance", Float.valueOf(this.f32518l));
        n2Var.b().c("transformOrigin", s5.b(this.f32519m));
        n2Var.b().c("shape", this.f32520n);
        androidx.compose.foundation.s1.a(this.f32521o, n2Var.b(), "clip", n2Var).c("renderEffect", this.f32522p);
        n2Var.b().c("ambientShadowColor", h2.n(this.f32523q));
        n2Var.b().c("spotShadowColor", h2.n(this.f32524r));
        n2Var.b().c("compositingStrategy", y2.d(this.f32525s));
        n2Var.b().c("blendMode", n1.D(this.f32526t));
        n2Var.b().c("colorFilter", this.f32527u);
    }

    @qd.l
    public final j5 d0() {
        return this.f32520n;
    }

    public final float e() {
        return this.f32509c;
    }

    @Override // androidx.compose.ui.node.g1
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) obj;
        return Float.compare(this.f32509c, h3Var.f32509c) == 0 && Float.compare(this.f32510d, h3Var.f32510d) == 0 && Float.compare(this.f32511e, h3Var.f32511e) == 0 && Float.compare(this.f32512f, h3Var.f32512f) == 0 && Float.compare(this.f32513g, h3Var.f32513g) == 0 && Float.compare(this.f32514h, h3Var.f32514h) == 0 && Float.compare(this.f32515i, h3Var.f32515i) == 0 && Float.compare(this.f32516j, h3Var.f32516j) == 0 && Float.compare(this.f32517k, h3Var.f32517k) == 0 && Float.compare(this.f32518l, h3Var.f32518l) == 0 && s5.i(this.f32519m, h3Var.f32519m) && Intrinsics.g(this.f32520n, h3Var.f32520n) && this.f32521o == h3Var.f32521o && Intrinsics.g(this.f32522p, h3Var.f32522p) && h2.y(this.f32523q, h3Var.f32523q) && ULong.o(this.f32524r, h3Var.f32524r) && this.f32525s == h3Var.f32525s && this.f32526t == h3Var.f32526t && Intrinsics.g(this.f32527u, h3Var.f32527u);
    }

    public final float f() {
        return this.f32518l;
    }

    public final long f0() {
        return this.f32524r;
    }

    public final long g() {
        return this.f32519m;
    }

    public final long g0() {
        return this.f32519m;
    }

    @qd.l
    public final j5 h() {
        return this.f32520n;
    }

    @Override // androidx.compose.ui.node.g1
    public int hashCode() {
        int iA = androidx.compose.animation.y2.a(this.f32521o, (this.f32520n.hashCode() + ((s5.m(this.f32519m) + androidx.compose.animation.v0.a(this.f32518l, androidx.compose.animation.v0.a(this.f32517k, androidx.compose.animation.v0.a(this.f32516j, androidx.compose.animation.v0.a(this.f32515i, androidx.compose.animation.v0.a(this.f32514h, androidx.compose.animation.v0.a(this.f32513g, androidx.compose.animation.v0.a(this.f32512f, androidx.compose.animation.v0.a(this.f32511e, androidx.compose.animation.v0.a(this.f32510d, Float.hashCode(this.f32509c) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31)) * 31)) * 31, 31);
        x4 x4Var = this.f32522p;
        int iA2 = androidx.compose.animation.core.r1.a(this.f32526t, androidx.compose.animation.core.r1.a(this.f32525s, androidx.compose.animation.d1.a(this.f32524r, (h2.K(this.f32523q) + ((iA + (x4Var == null ? 0 : x4Var.hashCode())) * 31)) * 31, 31), 31), 31);
        i2 i2Var = this.f32527u;
        return iA2 + (i2Var != null ? i2Var.hashCode() : 0);
    }

    public final float i0() {
        return this.f32512f;
    }

    public final boolean j() {
        return this.f32521o;
    }

    @qd.m
    public final x4 k() {
        return this.f32522p;
    }

    public final float k0() {
        return this.f32513g;
    }

    public final long l() {
        return this.f32523q;
    }

    public final long m() {
        return this.f32524r;
    }

    @Override // androidx.compose.ui.node.g1
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public void d(@qd.l k5 k5Var) throws Throwable {
        k5Var.A(this.f32509c);
        k5Var.D(this.f32510d);
        k5Var.setAlpha(this.f32511e);
        k5Var.F(this.f32512f);
        k5Var.n(this.f32513g);
        k5Var.U(this.f32514h);
        k5Var.r(this.f32515i);
        k5Var.s(this.f32516j);
        k5Var.t(this.f32517k);
        k5Var.q(this.f32518l);
        k5Var.D2(this.f32519m);
        k5Var.Y4(this.f32520n);
        k5Var.Q(this.f32521o);
        k5Var.B(this.f32522p);
        k5Var.m0(this.f32523q);
        k5Var.o0(this.f32524r);
        k5Var.K(this.f32525s);
        k5Var.f(this.f32526t);
        k5Var.k(this.f32527u);
        k5Var.hc();
    }

    public final int n() {
        return this.f32525s;
    }

    public final int p() {
        return this.f32526t;
    }

    @qd.m
    public final i2 q() {
        return this.f32527u;
    }

    public final float r() {
        return this.f32510d;
    }

    public final float s() {
        return this.f32511e;
    }

    public final float t() {
        return this.f32512f;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("GraphicsLayerElement(scaleX=");
        sb2.append(this.f32509c);
        sb2.append(", scaleY=");
        sb2.append(this.f32510d);
        sb2.append(", alpha=");
        sb2.append(this.f32511e);
        sb2.append(", translationX=");
        sb2.append(this.f32512f);
        sb2.append(", translationY=");
        sb2.append(this.f32513g);
        sb2.append(", shadowElevation=");
        sb2.append(this.f32514h);
        sb2.append(", rotationX=");
        sb2.append(this.f32515i);
        sb2.append(", rotationY=");
        sb2.append(this.f32516j);
        sb2.append(", rotationZ=");
        sb2.append(this.f32517k);
        sb2.append(", cameraDistance=");
        sb2.append(this.f32518l);
        sb2.append(", transformOrigin=");
        sb2.append((Object) s5.n(this.f32519m));
        sb2.append(", shape=");
        sb2.append(this.f32520n);
        sb2.append(", clip=");
        sb2.append(this.f32521o);
        sb2.append(", renderEffect=");
        sb2.append(this.f32522p);
        sb2.append(", ambientShadowColor=");
        androidx.compose.animation.c1.a(this.f32523q, sb2, ", spotShadowColor=");
        androidx.compose.animation.c1.a(this.f32524r, sb2, ", compositingStrategy=");
        sb2.append((Object) y2.i(this.f32525s));
        sb2.append(", blendMode=");
        sb2.append((Object) n1.I(this.f32526t));
        sb2.append(", colorFilter=");
        sb2.append(this.f32527u);
        sb2.append(')');
        return sb2.toString();
    }

    public final float u() {
        return this.f32513g;
    }

    public final float v() {
        return this.f32514h;
    }

    public final float x() {
        return this.f32515i;
    }

    public final float y() {
        return this.f32516j;
    }

    private h3(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, float f19, long j10, j5 j5Var, boolean z10, x4 x4Var, long j11, long j12, int i10, int i11, i2 i2Var) {
        this.f32509c = f10;
        this.f32510d = f11;
        this.f32511e = f12;
        this.f32512f = f13;
        this.f32513g = f14;
        this.f32514h = f15;
        this.f32515i = f16;
        this.f32516j = f17;
        this.f32517k = f18;
        this.f32518l = f19;
        this.f32519m = j10;
        this.f32520n = j5Var;
        this.f32521o = z10;
        this.f32522p = x4Var;
        this.f32523q = j11;
        this.f32524r = j12;
        this.f32525s = i10;
        this.f32526t = i11;
        this.f32527u = i2Var;
    }
}