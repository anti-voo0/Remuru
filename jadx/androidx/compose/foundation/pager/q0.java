package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.p;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyLayoutPager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0017¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010&\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001b¨\u0006'"}, d2 = {"Landroidx/compose/foundation/pager/q0;", "Landroidx/compose/foundation/lazy/layout/t0;", "Landroidx/compose/foundation/pager/o1;", "state", "Landroidx/compose/foundation/lazy/layout/d0;", "Landroidx/compose/foundation/pager/a0;", "intervalContent", "Landroidx/compose/foundation/lazy/layout/w0;", "keyIndexMap", "<init>", "(Landroidx/compose/foundation/pager/o1;Landroidx/compose/foundation/lazy/layout/d0;Landroidx/compose/foundation/lazy/layout/w0;)V", "", "index", "", "key", "", "j0", "(ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V", "g0", "(I)Ljava/lang/Object;", "h0", "(Ljava/lang/Object;)I", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Landroidx/compose/foundation/pager/o1;", "b", "Landroidx/compose/foundation/lazy/layout/d0;", "c", "Landroidx/compose/foundation/lazy/layout/w0;", "Landroidx/compose/foundation/pager/b1;", "d", "Landroidx/compose/foundation/pager/b1;", "pagerScopeImpl", "itemCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nLazyLayoutPager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider\n+ 2 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,513:1\n50#2,3:514\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPager.kt\nandroidx/compose/foundation/pager/PagerLazyLayoutItemProvider\n*L\n222#1:514,3\n*E\n"})
public final class q0 implements androidx.compose.foundation.lazy.layout.t0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f12563e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final o1 f12564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.d0<a0> f12565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.w0 f12566c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final b1 f12567d = b1.f12334a;

    public q0(@qd.l o1 o1Var, @qd.l androidx.compose.foundation.lazy.layout.d0<a0> d0Var, @qd.l androidx.compose.foundation.lazy.layout.w0 w0Var) {
        this.f12564a = o1Var;
        this.f12565b = d0Var;
        this.f12566c = w0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 9812, key = 1142237095, startOffset = 9657)
    @androidx.compose.runtime.q
    public static final Unit i(q0 q0Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        if (h0Var.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1142237095, i11, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item.<anonymous> (LazyLayoutPager.kt:221)");
            }
            p.a aVar = q0Var.f12565b.I().get(i10);
            ((a0) aVar.c()).a().H(q0Var.f12567d, Integer.valueOf(i10 - aVar.b()), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(q0 q0Var, int i10, Object obj, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q0Var.j0(i10, obj, h0Var, n6.a(i11 | 1));
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    public int a() {
        return this.f12565b.J();
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof q0) {
            return Intrinsics.g(this.f12565b, ((q0) obj).f12565b);
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    @qd.l
    public Object g0(int i10) {
        Object objG0 = this.f12566c.g0(i10);
        return objG0 == null ? this.f12565b.K(i10) : objG0;
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    public int h0(@qd.l Object obj) {
        return this.f12566c.h0(obj);
    }

    public int hashCode() {
        return this.f12565b.hashCode();
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    @androidx.compose.runtime.internal.k0(endOffset = 9818, key = -1201380429, startOffset = 9562)
    @androidx.compose.runtime.q
    public void j0(final int i10, @qd.l Object obj, @qd.m androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        final int i13;
        final Object obj2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1201380429);
        if ((i11 & 6) == 0) {
            i12 = (h0VarA0.T(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= h0VarA0.t0(obj) ? 32 : 16;
        }
        if ((i11 & i5.R0) == 0) {
            i12 |= h0VarA0.M(this) ? 256 : 128;
        }
        if (h0VarA0.r((i12 & org.objectweb.asm.w.H2) != 146, i12 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1201380429, i12, -1, "androidx.compose.foundation.pager.PagerLazyLayoutItemProvider.Item (LazyLayoutPager.kt:219)");
            }
            i13 = i10;
            obj2 = obj;
            androidx.compose.foundation.lazy.layout.r1.c(obj2, i13, this.f12564a.h0(), androidx.compose.runtime.internal.a0.e(1142237095, true, new Function2() { // from class: androidx.compose.foundation.pager.o0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return q0.i(this.f12499a, i10, (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
                }
            }, h0VarA0, 54), h0VarA0, ((i12 >> 3) & 14) | 3072 | ((i12 << 3) & org.objectweb.asm.w.Y1));
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            i13 = i10;
            obj2 = obj;
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.pager.p0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return q0.j(this.f12554a, i13, obj2, i11, (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }
}