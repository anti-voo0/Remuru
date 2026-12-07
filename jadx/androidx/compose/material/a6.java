package androidx.compose.material;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Colors.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001Bo\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u008f\u0001\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR+\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u001dR+\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u0019\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR+\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010\u0019\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR+\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010\u0019\u001a\u0004\b!\u0010\u001b\"\u0004\b(\u0010\u001dR+\u0010\b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b)\u0010\u0019\u001a\u0004\b*\u0010\u001b\"\u0004\b+\u0010\u001dR+\u0010\t\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010\u0019\u001a\u0004\b$\u0010\u001b\"\u0004\b-\u0010\u001dR+\u0010\n\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b.\u0010\u0019\u001a\u0004\b,\u0010\u001b\"\u0004\b/\u0010\u001dR+\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0019\u001a\u0004\b.\u0010\u001b\"\u0004\b1\u0010\u001dR+\u0010\f\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b'\u0010\u001b\"\u0004\b2\u0010\u001dR+\u0010\r\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0019\u001a\u0004\b0\u0010\u001b\"\u0004\b3\u0010\u001dR+\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00028F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0019\u001a\u0004\b)\u0010\u001b\"\u0004\b4\u0010\u001dR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\u000f8F@@X\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b%\u0010\u0019\u001a\u0004\b5\u00106\"\u0004\b7\u00108¨\u00069"}, d2 = {"Landroidx/compose/material/a6;", "", "Landroidx/compose/ui/graphics/h2;", "primary", "primaryVariant", "secondary", "secondaryVariant", "background", "surface", "error", "onPrimary", "onSecondary", "onBackground", "onSurface", "onError", "", "isLight", "<init>", "(JJJJJJJJJJJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "(JJJJJJJJJJJJZ)Landroidx/compose/material/a6;", "", "toString", "()Ljava/lang/String;", "<set-?>", "Landroidx/compose/runtime/e5;", "j", "()J", "x", "(J)V", "b", "k", "y", "c", "l", "z", "d", "m", "A", "e", "p", "f", "n", "B", "g", "q", "h", "u", "i", "v", "s", "w", "t", "o", "()Z", "r", "(Z)V", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nColors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Colors.kt\nandroidx/compose/material/Colors\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,351:1\n85#2:352\n117#2,2:353\n85#2:355\n117#2,2:356\n85#2:358\n117#2,2:359\n85#2:361\n117#2,2:362\n85#2:364\n117#2,2:365\n85#2:367\n117#2,2:368\n85#2:370\n117#2,2:371\n85#2:373\n117#2,2:374\n85#2:376\n117#2,2:377\n85#2:379\n117#2,2:380\n85#2:382\n117#2,2:383\n85#2:385\n117#2,2:386\n85#2:388\n117#2,2:389\n*S KotlinDebug\n*F\n+ 1 Colors.kt\nandroidx/compose/material/Colors\n*L\n84#1:352\n84#1:353,2\n87#1:355\n87#1:356,2\n90#1:358\n90#1:359,2\n93#1:361\n93#1:362,2\n96#1:364\n96#1:365,2\n99#1:367\n99#1:368,2\n102#1:370\n102#1:371,2\n105#1:373\n105#1:374,2\n108#1:376\n108#1:377,2\n111#1:379\n111#1:380,2\n114#1:382\n114#1:383,2\n117#1:385\n117#1:386,2\n120#1:388\n120#1:389,2\n*E\n"})
public final class a6 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f16237n = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16239b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16240c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16241d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16242e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16243f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16244g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16245h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16246i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16247j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16248k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16249l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f16250m;

    public /* synthetic */ a6(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, z10);
    }

    public static a6 b(a6 a6Var, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, boolean z10, int i10, Object obj) {
        long j22 = (i10 & 1) != 0 ? a6Var.j() : j10;
        long jK = (i10 & 2) != 0 ? a6Var.k() : j11;
        long jL = (i10 & 4) != 0 ? a6Var.l() : j12;
        long jM = (i10 & 8) != 0 ? a6Var.m() : j13;
        long jC = (i10 & 16) != 0 ? a6Var.c() : j14;
        long jN = (i10 & 32) != 0 ? a6Var.n() : j15;
        long jD = (i10 & 64) != 0 ? a6Var.d() : j16;
        long jG = (i10 & 128) != 0 ? a6Var.g() : j17;
        long j23 = j22;
        long jH = (i10 & 256) != 0 ? a6Var.h() : j18;
        long jE = (i10 & 512) != 0 ? a6Var.e() : j19;
        long jI = (i10 & 1024) != 0 ? a6Var.i() : j20;
        long jF = (i10 & 2048) != 0 ? a6Var.f() : j21;
        boolean zO = (i10 & 4096) != 0 ? a6Var.o() : z10;
        a6Var.getClass();
        return new a6(j23, jK, jL, jM, jC, jN, jD, jG, jH, jE, jI, jF, zO);
    }

    public final void A(long j10) {
        this.f16241d.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    public final void B(long j10) {
        this.f16243f.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    @qd.l
    public final a6 a(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, boolean z10) {
        return new a6(j10, j11, j12, j13, j14, j15, j16, j17, j18, j19, j20, j21, z10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long c() {
        return ((androidx.compose.ui.graphics.h2) this.f16242e.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long d() {
        return ((androidx.compose.ui.graphics.h2) this.f16244g.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long e() {
        return ((androidx.compose.ui.graphics.h2) this.f16247j.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long f() {
        return ((androidx.compose.ui.graphics.h2) this.f16249l.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long g() {
        return ((androidx.compose.ui.graphics.h2) this.f16245h.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long h() {
        return ((androidx.compose.ui.graphics.h2) this.f16246i.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long i() {
        return ((androidx.compose.ui.graphics.h2) this.f16248k.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long j() {
        return ((androidx.compose.ui.graphics.h2) this.f16238a.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long k() {
        return ((androidx.compose.ui.graphics.h2) this.f16239b.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long l() {
        return ((androidx.compose.ui.graphics.h2) this.f16240c.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long m() {
        return ((androidx.compose.ui.graphics.h2) this.f16241d.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final long n() {
        return ((androidx.compose.ui.graphics.h2) this.f16243f.getValue()).M();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean o() {
        return ((Boolean) this.f16250m.getValue()).booleanValue();
    }

    public final void p(long j10) {
        this.f16242e.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    public final void q(long j10) {
        this.f16244g.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    public final void r(boolean z10) {
        this.f16250m.setValue(Boolean.valueOf(z10));
    }

    public final void s(long j10) {
        this.f16247j.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    public final void t(long j10) {
        this.f16249l.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    @qd.l
    public String toString() {
        return "Colors(primary=" + ((Object) androidx.compose.ui.graphics.h2.L(j())) + ", primaryVariant=" + ((Object) androidx.compose.ui.graphics.h2.L(k())) + ", secondary=" + ((Object) androidx.compose.ui.graphics.h2.L(l())) + ", secondaryVariant=" + ((Object) androidx.compose.ui.graphics.h2.L(m())) + ", background=" + ((Object) androidx.compose.ui.graphics.h2.L(c())) + ", surface=" + ((Object) androidx.compose.ui.graphics.h2.L(n())) + ", error=" + ((Object) androidx.compose.ui.graphics.h2.L(d())) + ", onPrimary=" + ((Object) androidx.compose.ui.graphics.h2.L(g())) + ", onSecondary=" + ((Object) androidx.compose.ui.graphics.h2.L(h())) + ", onBackground=" + ((Object) androidx.compose.ui.graphics.h2.L(e())) + ", onSurface=" + ((Object) androidx.compose.ui.graphics.h2.L(i())) + ", onError=" + ((Object) androidx.compose.ui.graphics.h2.L(f())) + ", isLight=" + o() + ')';
    }

    public final void u(long j10) {
        this.f16245h.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    public final void v(long j10) {
        this.f16246i.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    public final void w(long j10) {
        this.f16248k.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    public final void x(long j10) {
        this.f16238a.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    public final void y(long j10) {
        this.f16239b.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    public final void z(long j10) {
        this.f16240c.setValue(androidx.compose.ui.graphics.h2.n(j10));
    }

    private a6(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, boolean z10) {
        this.f16238a = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j10), androidx.compose.runtime.t8.A());
        this.f16239b = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j11), androidx.compose.runtime.t8.A());
        this.f16240c = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j12), androidx.compose.runtime.t8.A());
        this.f16241d = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j13), androidx.compose.runtime.t8.A());
        this.f16242e = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j14), androidx.compose.runtime.t8.A());
        this.f16243f = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j15), androidx.compose.runtime.t8.A());
        this.f16244g = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j16), androidx.compose.runtime.t8.A());
        this.f16245h = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j17), androidx.compose.runtime.t8.A());
        this.f16246i = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j18), androidx.compose.runtime.t8.A());
        this.f16247j = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j19), androidx.compose.runtime.t8.A());
        this.f16248k = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j20), androidx.compose.runtime.t8.A());
        this.f16249l = androidx.compose.runtime.t8.k(androidx.compose.ui.graphics.h2.n(j21), androidx.compose.runtime.t8.A());
        this.f16250m = androidx.compose.runtime.t8.k(Boolean.valueOf(z10), androidx.compose.runtime.t8.A());
    }
}