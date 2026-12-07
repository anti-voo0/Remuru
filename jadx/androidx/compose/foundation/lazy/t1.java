package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.w2;
import androidx.media3.exoplayer.i5;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LazyListState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a-\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\f\u0010\r\"\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"", "initialFirstVisibleItemIndex", "initialFirstVisibleItemScrollOffset", "Landroidx/compose/foundation/lazy/o1;", "f", "(IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/o1;", "Landroidx/compose/foundation/lazy/w0;", "prefetchStrategy", "e", "(IILandroidx/compose/foundation/lazy/w0;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/o1;", "Landroidx/compose/foundation/lazy/layout/b0;", "cacheWindow", "g", "(Landroidx/compose/foundation/lazy/layout/b0;IILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/lazy/o1;", "Landroidx/compose/foundation/lazy/p0;", "a", "Landroidx/compose/foundation/lazy/p0;", "EmptyLazyListMeasureResult", "b", "I", "NumberOfItemsToTeleport", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLazyListState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,749:1\n1047#2,6:750\n1047#2,6:756\n1047#2,6:762\n1047#2,6:768\n*S KotlinDebug\n*F\n+ 1 LazyListState.kt\nandroidx/compose/foundation/lazy/LazyListStateKt\n*L\n80#1:750,6\n102#1:756,6\n104#1:762,6\n132#1:768,6\n*E\n"})
public final class t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final p0 f12187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f12188b = 100;

    /* JADX INFO: compiled from: LazyListState.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0006\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"androidx/compose/foundation/lazy/t1$a", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "c", "Ljava/util/Map;", "w", "()Ljava/util/Map;", "alignmentLines", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.compose.ui.layout.g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<androidx.compose.ui.layout.a, Integer> f12191c = MapsKt.z();

        a() {
        }

        public static /* synthetic */ void a() {
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f12190b;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f12189a;
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f12191c;
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
        }
    }

    static {
        a aVar = new a();
        EmptyList emptyList = EmptyList.f107855a;
        u3 u3Var = u3.Vertical;
        int i10 = 0;
        boolean z10 = false;
        float f10 = 0.0f;
        float f11 = 0.0f;
        boolean z11 = false;
        f12187a = new p0(null, i10, z10, f10, aVar, f11, z11, kotlinx.coroutines.s0.a(EmptyCoroutineContext.f108033a), androidx.compose.ui.unit.g.b(1.0f, 0.0f, 2, null), androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null), emptyList, 0, 0, 0, false, u3Var, 0, 0, null);
    }

    public static o1 a(int i10, int i11) {
        return new o1(i10, i11);
    }

    public static o1 b(androidx.compose.foundation.lazy.layout.b0 b0Var, int i10, int i11) {
        return new o1(b0Var, i10, i11);
    }

    public static o1 c(int i10, int i11, w0 w0Var) {
        return new o1(i10, i11, w0Var);
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4967, key = 1287535208, startOffset = 4482)
    @qd.l
    @w2
    @androidx.compose.runtime.q
    public static final o1 e(final int i10, final int i11, @qd.m final w0 w0Var, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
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
                objR0 = x0.b(0, 1, null);
                h0Var.h0(objR0);
            }
            w0Var = (w0) objR0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1287535208, i12, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:102)");
        }
        Object[] objArr = {w0Var};
        androidx.compose.runtime.saveable.d0<o1, ?> d0VarF = o1.A.f(w0Var);
        boolean z11 = ((((i12 & 14) ^ 6) > 4 && h0Var.T(i10)) || (i12 & 6) == 4) | ((((i12 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(i11)) || (i12 & 48) == 32);
        if ((((i12 & 896) ^ i5.R0) <= 256 || !h0Var.t0(w0Var)) && (i12 & i5.R0) != 256) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR02 = h0Var.r0();
        if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = new Function0() { // from class: androidx.compose.foundation.lazy.r1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return t1.c(i10, i11, w0Var);
                }
            };
            h0Var.h0(objR02);
        }
        o1 o1Var = (o1) androidx.compose.runtime.saveable.j.l(objArr, d0VarF, (Function0) objR02, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return o1Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 3886, key = 1470655220, startOffset = 3592)
    @qd.l
    @androidx.compose.runtime.q
    public static final o1 f(final int i10, final int i11, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        if ((i13 & 1) != 0) {
            i10 = 0;
        }
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1470655220, i12, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:78)");
        }
        Object[] objArr = new Object[0];
        o1.A.getClass();
        androidx.compose.runtime.saveable.d0 d0Var = o1.C;
        boolean z10 = true;
        boolean z11 = (((i12 & 14) ^ 6) > 4 && h0Var.T(i10)) || (i12 & 6) == 4;
        if ((((i12 & org.objectweb.asm.w.Y1) ^ 48) <= 32 || !h0Var.T(i11)) && (i12 & 48) != 32) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.foundation.lazy.q1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return t1.a(i10, i11);
                }
            };
            h0Var.h0(objR0);
        }
        o1 o1Var = (o1) androidx.compose.runtime.saveable.j.l(objArr, d0Var, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return o1Var;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 5996, key = 1588550476, startOffset = 5576)
    @qd.l
    @w2
    @androidx.compose.runtime.q
    public static final o1 g(@qd.l final androidx.compose.foundation.lazy.layout.b0 b0Var, final int i10, final int i11, @qd.m androidx.compose.runtime.h0 h0Var, int i12, int i13) {
        if ((i13 & 2) != 0) {
            i10 = 0;
        }
        if ((i13 & 4) != 0) {
            i11 = 0;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1588550476, i12, -1, "androidx.compose.foundation.lazy.rememberLazyListState (LazyListState.kt:130)");
        }
        Object[] objArr = {b0Var};
        androidx.compose.runtime.saveable.d0<o1, ?> d0VarG = o1.A.g(b0Var);
        boolean z10 = true;
        boolean z11 = ((((i12 & 14) ^ 6) > 4 && h0Var.M(b0Var)) || (i12 & 6) == 4) | ((((i12 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.T(i10)) || (i12 & 48) == 32);
        if ((((i12 & 896) ^ i5.R0) <= 256 || !h0Var.T(i11)) && (i12 & i5.R0) != 256) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.foundation.lazy.s1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return t1.b(b0Var, i10, i11);
                }
            };
            h0Var.h0(objR0);
        }
        o1 o1Var = (o1) androidx.compose.runtime.saveable.j.l(objArr, d0VarG, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return o1Var;
    }

    private static final o1 h(int i10, int i11) {
        return new o1(i10, i11);
    }

    private static final o1 i(int i10, int i11, w0 w0Var) {
        return new o1(i10, i11, w0Var);
    }

    private static final o1 j(androidx.compose.foundation.lazy.layout.b0 b0Var, int i10, int i11) {
        return new o1(b0Var, i10, i11);
    }
}