package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.w2;
import androidx.media3.exoplayer.i5;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyGridState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/grid/y1;", "j", "(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;", "Landroidx/compose/foundation/lazy/grid/e1;", "prefetchStrategy", "i", "(IILandroidx/compose/foundation/lazy/grid/e1;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "k", "(Landroidx/compose/foundation/lazy/layout/b0;IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/grid/y1;", "Landroidx/compose/foundation/lazy/grid/v0;", "a", "Landroidx/compose/foundation/lazy/grid/v0;", "EmptyLazyGridLayoutInfo", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyGridState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,772:1\n1047#2,6:773\n1047#2,6:779\n1047#2,6:785\n1047#2,6:791\n*S KotlinDebug\n*F\n+ 1 LazyGridState.kt\nandroidx/compose/foundation/lazy/grid/LazyGridStateKt\n*L\n81#1:773,6\n103#1:779,6\n105#1:785,6\n133#1:791,6\n*E\n"})
public final class f2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final v0 f10915a;

    /* JADX INFO: compiled from: LazyGridState.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0006\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"androidx/compose/foundation/lazy/grid/f2$a", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "c", "Ljava/util/Map;", "w", "()Ljava/util/Map;", "alignmentLines", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.compose.ui.layout.g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f10916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f10917b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<androidx.compose.ui.layout.a, Integer> f10918c = MapsKt.z();

        a() {
        }

        public static /* synthetic */ void a() {
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f10917b;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f10916a;
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f10918c;
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
        }
    }

    static {
        a aVar = new a();
        EmptyList emptyList = EmptyList.f107855a;
        u3 u3Var = u3.Vertical;
        f10915a = new v0(null, 0, false, 0.0f, aVar, 0.0f, false, kotlinx.coroutines.s0.a(EmptyCoroutineContext.f108033a), androidx.compose.ui.unit.g.b(1.0f, 0.0f, 2, null), 0, new d2(), new e2(), emptyList, 0, 0, 0, false, u3Var, 0, 0);
    }

    public static y1 a(androidx.compose.foundation.lazy.layout.b0 b0Var, int i10, int i11) {
        return new y1(b0Var, i10, i11);
    }

    public static /* synthetic */ int b(int i10) {
        return -1;
    }

    public static y1 c(int i10, int i11, e1 e1Var) {
        return new y1(i10, i11, e1Var);
    }

    public static List d(int i10) {
        return EmptyList.f107855a;
    }

    public static y1 e(int i10, int i11) {
        return new y1(i10, i11);
    }

    private static final List f(int i10) {
        return EmptyList.f107855a;
    }

    private static final int g(int i10) {
        return -1;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5035, key = -20335728, startOffset = 4550)
    @qd.l
    @w2
    @androidx.compose.runtime.q
    public static final y1 i(final int i10, final int i11, @qd.m final e1 e1Var, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i10 = 0;
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        boolean z10 = true;
        if ((i13 & 4) != 0) {
            Object objR0 = h0Var.r0();
            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = f1.b(0, 1, null);
                h0Var.h0(objR0);
            }
            e1Var = (e1) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-20335728, i12, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:103)");
        }
        Object[] objArr = {e1Var};
        androidx.compose.runtime.saveable.d0<y1, ?> d0VarF = y1.f11180z.f(e1Var);
        boolean z11 = ((((i12 & 14) ^ 6) > 4 && h0Var.T(i10)) || (i12 & 6) == 4) | ((((i12 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(i11)) || (i12 & 48) == 32);
        if ((((i12 & 896) ^ i5.R0) <= 256 || !h0Var.t0(e1Var)) && (i12 & i5.R0) != 256) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.foundation.lazy.grid.c2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f2.c(i10, i11, e1Var);
                }
            };
            h0Var.h0(objR02);
        }
        y1 y1Var = (y1) androidx.compose.runtime.saveable.j.l(objArr, d0VarF, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return y1Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3954, key = 29186956, startOffset = 3660)
    @qd.l
    @androidx.compose.runtime.q
    public static final y1 j(final int i10, final int i11, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i10 = 0;
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(29186956, i12, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:79)");
        }
        Object[] objArr = new Object[0];
        y1.f11180z.getClass();
        androidx.compose.runtime.saveable.d0 d0Var = y1.B;
        boolean z10 = true;
        boolean z11 = (((i12 & 14) ^ 6) > 4 && h0Var.T(i10)) || (i12 & 6) == 4;
        if ((((i12 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.T(i11)) && (i12 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.foundation.lazy.grid.b2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f2.e(i10, i11);
                }
            };
            h0Var.h0(objR0);
        }
        y1 y1Var = (y1) androidx.compose.runtime.saveable.j.l(objArr, d0Var, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return y1Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 6064, key = -1537306572, startOffset = 5644)
    @qd.l
    @w2
    @androidx.compose.runtime.q
    public static final y1 k(@qd.l final androidx.compose.foundation.lazy.layout.b0 b0Var, final int i10, final int i11, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1537306572, i12, -1, "androidx.compose.foundation.lazy.grid.rememberLazyGridState (LazyGridState.kt:131)");
        }
        Object[] objArr = {b0Var};
        androidx.compose.runtime.saveable.d0<y1, ?> d0VarG = y1.f11180z.g(b0Var);
        boolean z10 = true;
        boolean z11 = ((((i12 & 14) ^ 6) > 4 && h0Var.M(b0Var)) || (i12 & 6) == 4) | ((((i12 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(i10)) || (i12 & 48) == 32);
        if ((((i12 & 896) ^ i5.R0) <= 256 || !h0Var.T(i11)) && (i12 & i5.R0) != 256) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.foundation.lazy.grid.a2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f2.a(b0Var, i10, i11);
                }
            };
            h0Var.h0(objR0);
        }
        y1 y1Var = (y1) androidx.compose.runtime.saveable.j.l(objArr, d0VarG, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return y1Var;
    }

    private static final y1 l(int i10, int i11) {
        return new y1(i10, i11);
    }

    private static final y1 m(int i10, int i11, e1 e1Var) {
        return new y1(i10, i11, e1Var);
    }

    private static final y1 n(androidx.compose.foundation.lazy.layout.b0 b0Var, int i10, int i11) {
        return new y1(b0Var, i10, i11);
    }
}