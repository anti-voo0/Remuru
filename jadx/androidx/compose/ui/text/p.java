package androidx.compose.ui.text;

import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.text.f;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Bullet.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0019\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001\u001dBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJU\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010)\u001a\u0004\b*\u0010+R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b.\u00100\u001a\u0004\b1\u00102¨\u00063"}, d2 = {"Landroidx/compose/ui/text/p;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/ui/graphics/j5;", "shape", "Landroidx/compose/ui/unit/a0;", "width", "height", "padding", "Landroidx/compose/ui/graphics/x1;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "<init>", "(Landroidx/compose/ui/graphics/j5;JJJLandroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "e", "(Landroidx/compose/ui/graphics/j5;JJJLandroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/drawscope/i;)Landroidx/compose/ui/text/p;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/graphics/j5;", "l", "()Landroidx/compose/ui/graphics/j5;", "b", "J", "m", "()J", "c", "j", "d", "k", "Landroidx/compose/ui/graphics/x1;", "h", "()Landroidx/compose/ui/graphics/x1;", "f", "F", "g", "()F", "Landroidx/compose/ui/graphics/drawscope/i;", "i", "()Landroidx/compose/ui/graphics/drawscope/i;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class p implements f.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f36884h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f36885i = androidx.compose.ui.graphics.drawscope.i.f32411a;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final long f36886j = androidx.compose.ui.unit.b0.g(1);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final long f36887k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final long f36888l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final p f36889m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final j5 f36890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f36891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f36892c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f36893d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.graphics.x1 f36894e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final float f36895f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.graphics.drawscope.i f36896g;

    /* JADX INFO: compiled from: Bullet.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/p$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/a0;", "DefaultIndentation", "J", "b", "()J", "DefaultSize", "d", "DefaultPadding", "c", "Landroidx/compose/ui/text/p;", "Default", "Landroidx/compose/ui/text/p;", "a", "()Landroidx/compose/ui/text/p;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final p a() {
            return p.f36889m;
        }

        public final long b() {
            return p.f36886j;
        }

        public final long c() {
            return p.f36888l;
        }

        public final long d() {
            return p.f36887k;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        long jE = androidx.compose.ui.unit.b0.e(0.25d);
        f36887k = jE;
        long jE2 = androidx.compose.ui.unit.b0.e(0.25d);
        f36888l = jE2;
        f36889m = new p(t.f37104b, jE, jE, jE2, null, 0.0f, null, org.objectweb.asm.w.Y1, null);
    }

    public /* synthetic */ p(j5 j5Var, long j10, long j11, long j12, androidx.compose.ui.graphics.x1 x1Var, float f10, androidx.compose.ui.graphics.drawscope.i iVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(j5Var, j10, j11, j12, x1Var, f10, iVar);
    }

    public static p f(p pVar, j5 j5Var, long j10, long j11, long j12, androidx.compose.ui.graphics.x1 x1Var, float f10, androidx.compose.ui.graphics.drawscope.i iVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j5Var = pVar.f36890a;
        }
        if ((i10 & 2) != 0) {
            j10 = pVar.f36891b;
        }
        if ((i10 & 4) != 0) {
            j11 = pVar.f36892c;
        }
        if ((i10 & 8) != 0) {
            j12 = pVar.f36893d;
        }
        if ((i10 & 16) != 0) {
            x1Var = pVar.f36894e;
        }
        if ((i10 & 32) != 0) {
            f10 = pVar.f36895f;
        }
        if ((i10 & 64) != 0) {
            iVar = pVar.f36896g;
        }
        androidx.compose.ui.graphics.drawscope.i iVar2 = iVar;
        pVar.getClass();
        long j13 = j12;
        long j14 = j11;
        return new p(j5Var, j10, j14, j13, x1Var, f10, iVar2);
    }

    @qd.l
    public final p e(@qd.l j5 j5Var, long j10, long j11, long j12, @qd.m androidx.compose.ui.graphics.x1 x1Var, float f10, @qd.l androidx.compose.ui.graphics.drawscope.i iVar) {
        return new p(j5Var, j10, j11, j12, x1Var, f10, iVar);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof p)) {
            p pVar = (p) obj;
            return Intrinsics.g(this.f36890a, pVar.f36890a) && androidx.compose.ui.unit.a0.j(this.f36891b, pVar.f36891b) && androidx.compose.ui.unit.a0.j(this.f36892c, pVar.f36892c) && androidx.compose.ui.unit.a0.j(this.f36893d, pVar.f36893d) && Intrinsics.g(this.f36894e, pVar.f36894e) && this.f36895f == pVar.f36895f && Intrinsics.g(this.f36896g, pVar.f36896g);
        }
        return false;
    }

    public final float g() {
        return this.f36895f;
    }

    @qd.m
    public final androidx.compose.ui.graphics.x1 h() {
        return this.f36894e;
    }

    public int hashCode() {
        int iA = androidx.compose.foundation.h4.a(this.f36893d, androidx.compose.foundation.h4.a(this.f36892c, androidx.compose.foundation.h4.a(this.f36891b, this.f36890a.hashCode() * 31, 31), 31), 31);
        androidx.compose.ui.graphics.x1 x1Var = this.f36894e;
        return this.f36896g.hashCode() + androidx.compose.animation.v0.a(this.f36895f, (iA + (x1Var != null ? x1Var.hashCode() : 0)) * 31, 31);
    }

    @qd.l
    public final androidx.compose.ui.graphics.drawscope.i i() {
        return this.f36896g;
    }

    public final long j() {
        return this.f36892c;
    }

    public final long k() {
        return this.f36893d;
    }

    @qd.l
    public final j5 l() {
        return this.f36890a;
    }

    public final long m() {
        return this.f36891b;
    }

    @qd.l
    public String toString() {
        return "Bullet(shape=" + this.f36890a + ", size=(" + ((Object) androidx.compose.ui.unit.a0.u(this.f36891b)) + ", " + ((Object) androidx.compose.ui.unit.a0.u(this.f36892c)) + "), padding=" + ((Object) androidx.compose.ui.unit.a0.u(this.f36893d)) + ", brush=" + this.f36894e + ", alpha=" + this.f36895f + ", drawStyle=" + this.f36896g + ')';
    }

    private p(j5 j5Var, long j10, long j11, long j12, androidx.compose.ui.graphics.x1 x1Var, float f10, androidx.compose.ui.graphics.drawscope.i iVar) {
        this.f36890a = j5Var;
        this.f36891b = j10;
        this.f36892c = j11;
        this.f36893d = j12;
        this.f36894e = x1Var;
        this.f36895f = f10;
        this.f36896g = iVar;
    }

    public /* synthetic */ p(j5 j5Var, long j10, long j11, long j12, androidx.compose.ui.graphics.x1 x1Var, float f10, androidx.compose.ui.graphics.drawscope.i iVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j5Var, j10, j11, j12, (i10 & 16) != 0 ? null : x1Var, (i10 & 32) != 0 ? Float.NaN : f10, (i10 & 64) != 0 ? androidx.compose.ui.graphics.drawscope.m.f32414b : iVar);
    }
}