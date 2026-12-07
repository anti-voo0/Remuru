package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.p;
import androidx.compose.foundation.lazy.layout.r1;
import androidx.compose.foundation.lazy.layout.w2;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.media3.exoplayer.i5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyStaggeredGridItemProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\fH\u0017¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\fH\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0007\u001a\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\"R\u0014\u0010#\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001bR\u0014\u0010'\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/t;", "Landroidx/compose/foundation/lazy/staggeredgrid/q;", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "state", "Landroidx/compose/foundation/lazy/staggeredgrid/o;", "intervalContent", "Landroidx/compose/foundation/lazy/layout/w0;", "keyIndexMap", "<init>", "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;Landroidx/compose/foundation/lazy/staggeredgrid/o;Landroidx/compose/foundation/lazy/layout/w0;)V", "", "index", "", "g0", "(I)Ljava/lang/Object;", "key", "h0", "(Ljava/lang/Object;)I", "i0", "", "j0", "(ILjava/lang/Object;Landroidx/compose/runtime/h0;I)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Landroidx/compose/foundation/lazy/staggeredgrid/a1;", "b", "Landroidx/compose/foundation/lazy/staggeredgrid/o;", "c", "Landroidx/compose/foundation/lazy/layout/w0;", "()Landroidx/compose/foundation/lazy/layout/w0;", "itemCount", "Landroidx/compose/foundation/lazy/staggeredgrid/w0;", "d", "()Landroidx/compose/foundation/lazy/staggeredgrid/w0;", "spanProvider", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyStaggeredGridItemProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyStaggeredGridItemProvider.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderImpl\n+ 2 LazyLayoutIntervalContent.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutIntervalContent\n*L\n1#1,100:1\n50#2,3:101\n*S KotlinDebug\n*F\n+ 1 LazyStaggeredGridItemProvider.kt\nandroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemProviderImpl\n*L\n78#1:101,3\n*E\n"})
final class t implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final a1 f12152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final o f12153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.lazy.layout.w0 f12154c;

    public t(@qd.l a1 a1Var, @qd.l o oVar, @qd.l androidx.compose.foundation.lazy.layout.w0 w0Var) {
        this.f12152a = a1Var;
        this.f12153b = oVar;
        this.f12154c = w0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.internal.k0(endOffset = 3211, key = 608834466, startOffset = 3040)
    @androidx.compose.runtime.q
    public static final Unit i(t tVar, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        if (h0Var.r((i11 & 3) != 2, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(608834466, i11, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl.Item.<anonymous> (LazyStaggeredGridItemProvider.kt:77)");
            }
            p.a aVar = ((w2) tVar.f12153b.I()).get(i10);
            ((l) aVar.c()).a().H(y.f12168a, Integer.valueOf(i10 - aVar.b()), h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(t tVar, int i10, Object obj, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        tVar.j0(i10, obj, h0Var, n6.a(i11 | 1));
        return Unit.f107790a;
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    public int a() {
        return this.f12153b.J();
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.q
    @qd.l
    public androidx.compose.foundation.lazy.layout.w0 b() {
        return this.f12154c;
    }

    @Override // androidx.compose.foundation.lazy.staggeredgrid.q
    @qd.l
    public w0 d() {
        return this.f12153b.R();
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            return Intrinsics.g(this.f12153b, ((t) obj).f12153b);
        }
        return false;
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    @qd.l
    public Object g0(int i10) {
        Object objG0 = this.f12154c.g0(i10);
        return objG0 == null ? this.f12153b.K(i10) : objG0;
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    public int h0(@qd.l Object obj) {
        return this.f12154c.h0(obj);
    }

    public int hashCode() {
        return this.f12153b.hashCode();
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    @qd.m
    public Object i0(int i10) {
        return this.f12153b.H(i10);
    }

    @Override // androidx.compose.foundation.lazy.layout.t0
    @androidx.compose.runtime.internal.k0(endOffset = 3217, key = 89098518, startOffset = 2945)
    @androidx.compose.runtime.q
    public void j0(final int i10, @qd.l Object obj, @qd.m androidx.compose.runtime.h0 h0Var, final int i11) {
        int i12;
        final int i13;
        final Object obj2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(89098518);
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
                androidx.compose.runtime.j0.Q(89098518, i12, -1, "androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridItemProviderImpl.Item (LazyStaggeredGridItemProvider.kt:75)");
            }
            i13 = i10;
            obj2 = obj;
            r1.c(obj2, i13, this.f12152a.V(), androidx.compose.runtime.internal.a0.e(608834466, true, new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return t.i(this.f12142a, i10, (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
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
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.lazy.staggeredgrid.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return t.j(this.f12146a, i13, obj2, i11, (androidx.compose.runtime.h0) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }
}