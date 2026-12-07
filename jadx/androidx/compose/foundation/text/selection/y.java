package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.text.q8;
import androidx.compose.foundation.text.selection.w0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import o0.g;

/* JADX INFO: compiled from: MultiWidgetSelectionDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b(\u0010'J\u0017\u0010)\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b)\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020 H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020%2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b/\u0010'R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001c\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00103R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u00103R\u0018\u00107\u001a\u000604j\u0002`58\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u00106R\u0018\u0010:\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010<\u001a\u00020 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010;R\u0018\u0010>\u001a\u00020 *\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b8\u0010=¨\u0006?"}, d2 = {"Landroidx/compose/foundation/text/selection/y;", "Landroidx/compose/foundation/text/selection/t0;", "", "selectableId", "Lkotlin/Function0;", "Landroidx/compose/ui/layout/j0;", "coordinatesCallback", "Landroidx/compose/ui/text/m4;", "layoutResultCallback", "<init>", "(JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/text/selection/g2;", "builder", "", "m", "(Landroidx/compose/foundation/text/selection/g2;)V", "Landroidx/compose/foundation/text/selection/w0;", "l", "()Landroidx/compose/foundation/text/selection/w0;", "selection", "", "isStartHandle", "Lo0/g;", "h", "(Landroidx/compose/foundation/text/selection/w0;Z)J", "O", "()Landroidx/compose/ui/layout/j0;", "g", "()Landroidx/compose/ui/text/m4;", "Landroidx/compose/ui/text/f;", "b", "()Landroidx/compose/ui/text/f;", "", "offset", "Lo0/j;", "f", "(I)Lo0/j;", "", "c", "(I)F", "d", "j", "Landroidx/compose/ui/text/t4;", "n", "(I)J", "i", "()I", "a", "J", "k", "()J", "Lkotlin/jvm/functions/Function0;", "", "Landroidx/compose/foundation/platform/SynchronizedObject;", "Ljava/lang/Object;", "lock", "e", "Landroidx/compose/ui/text/m4;", "_previousTextLayoutResult", "I", "_previousLastVisibleOffset", "(Landroidx/compose/ui/text/m4;)I", "lastVisibleOffset", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMultiWidgetSelectionDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiWidgetSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegate\n+ 2 Synchronization.android.kt\nandroidx/compose/foundation/platform/Synchronization_androidKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,366:1\n26#2:367\n32#2:368\n59#3:369\n59#3:371\n90#4:370\n90#4:372\n278#5:373\n*S KotlinDebug\n*F\n+ 1 MultiWidgetSelectionDelegate.kt\nandroidx/compose/foundation/text/selection/MultiWidgetSelectionDelegate\n*L\n36#1:367\n52#1:368\n59#1:369\n68#1:371\n59#1:370\n68#1:372\n87#1:373\n*E\n"})
public final class y implements t0 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f15760g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f15761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function0<androidx.compose.ui.layout.j0> f15762b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function0<androidx.compose.ui.text.m4> f15763c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.text.m4 f15765e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Object f15764d = this;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15766f = -1;

    /* JADX WARN: Multi-variable type inference failed */
    public y(long j10, @qd.l Function0<? extends androidx.compose.ui.layout.j0> function0, @qd.l Function0<androidx.compose.ui.text.m4> function02) {
        this.f15761a = j10;
        this.f15762b = function0;
        this.f15763c = function02;
    }

    private final int e(androidx.compose.ui.text.m4 m4Var) {
        int i10;
        int iO;
        synchronized (this.f15764d) {
            try {
                if (this.f15765e != m4Var) {
                    if (!m4Var.f() || m4Var.x().i()) {
                        iO = m4Var.o() - 1;
                    } else {
                        iO = m4Var.s((int) (m4Var.C() & 4294967295L));
                        int iO2 = m4Var.o() - 1;
                        if (iO > iO2) {
                            iO = iO2;
                        }
                        while (iO >= 0 && m4Var.w(iO) >= ((int) (m4Var.C() & 4294967295L))) {
                            iO--;
                        }
                        if (iO < 0) {
                            iO = 0;
                        }
                    }
                    this.f15766f = m4Var.p(iO, true);
                    this.f15765e = m4Var;
                }
                i10 = this.f15766f;
            } catch (Throwable th) {
                throw th;
            }
        }
        return i10;
    }

    @Override // androidx.compose.foundation.text.selection.t0
    @qd.m
    public androidx.compose.ui.layout.j0 O() {
        androidx.compose.ui.layout.j0 j0VarInvoke = this.f15762b.invoke();
        if (j0VarInvoke == null || !j0VarInvoke.z()) {
            return null;
        }
        return j0VarInvoke;
    }

    @Override // androidx.compose.foundation.text.selection.t0
    public float a(int i10) {
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        if (m4VarInvoke != null) {
            return q8.b(m4VarInvoke, i10);
        }
        return 0.0f;
    }

    @Override // androidx.compose.foundation.text.selection.t0
    @qd.l
    public androidx.compose.ui.text.f b() {
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        return m4VarInvoke == null ? new androidx.compose.ui.text.f("", null, 2, null) : m4VarInvoke.l().n();
    }

    @Override // androidx.compose.foundation.text.selection.t0
    public float c(int i10) {
        int iR;
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        if (m4VarInvoke != null && (iR = m4VarInvoke.r(i10)) < m4VarInvoke.o()) {
            return m4VarInvoke.t(iR);
        }
        return -1.0f;
    }

    @Override // androidx.compose.foundation.text.selection.t0
    public float d(int i10) {
        int iR;
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        if (m4VarInvoke != null && (iR = m4VarInvoke.r(i10)) < m4VarInvoke.o()) {
            return m4VarInvoke.u(iR);
        }
        return -1.0f;
    }

    @Override // androidx.compose.foundation.text.selection.t0
    @qd.l
    public o0.j f(int i10) {
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        if (m4VarInvoke == null) {
            o0.j.f114495e.getClass();
            return o0.j.f114497g;
        }
        int length = m4VarInvoke.l().n().length();
        if (length >= 1) {
            return m4VarInvoke.d(RangesKt.I(i10, 0, length - 1));
        }
        o0.j.f114495e.getClass();
        return o0.j.f114497g;
    }

    @Override // androidx.compose.foundation.text.selection.t0
    @qd.m
    public androidx.compose.ui.text.m4 g() {
        return this.f15763c.invoke();
    }

    @Override // androidx.compose.foundation.text.selection.t0
    public long h(@qd.l w0 w0Var, boolean z10) {
        if ((z10 && w0Var.h().h() != this.f15761a) || (!z10 && w0Var.f().h() != this.f15761a)) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        if (O() == null) {
            o0.g.f114490b.getClass();
            return o0.g.f114493e;
        }
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        if (m4VarInvoke != null) {
            return y5.b(m4VarInvoke, RangesKt.I((z10 ? w0Var.h() : w0Var.f()).g(), 0, e(m4VarInvoke)), z10, w0Var.g());
        }
        o0.g.f114490b.getClass();
        return o0.g.f114493e;
    }

    @Override // androidx.compose.foundation.text.selection.t0
    public int i() {
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        if (m4VarInvoke == null) {
            return 0;
        }
        return e(m4VarInvoke);
    }

    @Override // androidx.compose.foundation.text.selection.t0
    public float j(int i10) {
        int iR;
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        if (m4VarInvoke == null || (iR = m4VarInvoke.r(i10)) >= m4VarInvoke.o()) {
            return -1.0f;
        }
        float fW = m4VarInvoke.w(iR);
        return ((m4VarInvoke.n(iR) - fW) / 2) + fW;
    }

    @Override // androidx.compose.foundation.text.selection.t0
    public long k() {
        return this.f15761a;
    }

    @Override // androidx.compose.foundation.text.selection.t0
    @qd.m
    public w0 l() {
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        if (m4VarInvoke == null) {
            return null;
        }
        int length = m4VarInvoke.l().n().length();
        return new w0(new w0.a(m4VarInvoke.c(0), 0, this.f15761a), new w0.a(m4VarInvoke.c(Math.max(length - 1, 0)), length, this.f15761a), false);
    }

    @Override // androidx.compose.foundation.text.selection.t0
    public void m(@qd.l g2 g2Var) {
        androidx.compose.ui.text.m4 m4VarInvoke;
        long jV;
        androidx.compose.ui.layout.j0 j0VarO = O();
        if (j0VarO == null || (m4VarInvoke = this.f15763c.invoke()) == null) {
            return;
        }
        androidx.compose.ui.layout.j0 j0VarC = g2Var.c();
        g.a aVar = o0.g.f114490b;
        aVar.getClass();
        long jW0 = j0VarC.w0(j0VarO, o0.g.f114491c);
        long jV2 = o0.g.v(g2Var.d(), jW0);
        if ((g2Var.e() & 9223372034707292159L) == o0.d.f114479d) {
            aVar.getClass();
            jV = o0.g.f114493e;
        } else {
            jV = o0.g.v(g2Var.e(), jW0);
        }
        z.a(g2Var, m4VarInvoke, jV2, jV, this.f15761a);
    }

    @Override // androidx.compose.foundation.text.selection.t0
    public long n(int i10) {
        androidx.compose.ui.text.m4 m4VarInvoke = this.f15763c.invoke();
        if (m4VarInvoke == null) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            return androidx.compose.ui.text.t4.f37107c;
        }
        int iE = e(m4VarInvoke);
        if (iE < 1) {
            androidx.compose.ui.text.t4.f37106b.getClass();
            return androidx.compose.ui.text.t4.f37107c;
        }
        int iR = m4VarInvoke.r(RangesKt.I(i10, 0, iE - 1));
        return androidx.compose.ui.text.u4.b(m4VarInvoke.v(iR), m4VarInvoke.p(iR, true));
    }
}