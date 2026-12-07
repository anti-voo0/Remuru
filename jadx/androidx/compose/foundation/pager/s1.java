package androidx.compose.foundation.pager;

import androidx.compose.animation.core.h3;
import androidx.compose.foundation.gestures.d4;
import androidx.compose.foundation.gestures.snapping.o;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.lazy.layout.x1;
import androidx.media3.exoplayer.i5;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: PagerState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000k\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\n*\u00011\u001a1\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a/\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00002\b\b\u0003\u0010\n\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\u000e\u001a\u00020\r*\u00020\u0006H\u0080@¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\r*\u00020\u0006H\u0080@¢\u0006\u0004\b\u0010\u0010\u000f\u001a\u001e\u0010\u0013\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0004H\u0082\b¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\u0016*\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001aQ\u0010%\u001a\u00020\r*\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00022\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001f2\u001d\u0010$\u001a\u0019\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\r0!¢\u0006\u0002\b#H\u0082@¢\u0006\u0004\b%\u0010&\"\u001a\u0010,\u001a\u00020'8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0014\u0010/\u001a\u00020\u00008\u0002X\u0082T¢\u0006\u0006\n\u0004\b-\u0010.\"\u0014\u00100\u001a\u00020\u00008\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010.\"\u0014\u00104\u001a\u0002018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103\"\u001a\u00109\u001a\u00020\u00198\u0000X\u0080\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108¨\u0006:"}, d2 = {"", "initialPage", "", "initialPageOffsetFraction", "Lkotlin/Function0;", "pageCount", "Landroidx/compose/foundation/pager/o1;", "q", "(IFLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/pager/o1;", "currentPage", "currentPageOffsetFraction", "c", "(IFLkotlin/jvm/functions/Function0;)Landroidx/compose/foundation/pager/o1;", "", "j", "(Landroidx/compose/foundation/pager/o1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "", "generateMsg", "n", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/foundation/pager/l0;", "", "l", "(Landroidx/compose/foundation/pager/l0;I)J", "Landroidx/compose/foundation/pager/z0;", "m", "(Landroidx/compose/foundation/pager/z0;I)J", "Landroidx/compose/foundation/lazy/layout/x1;", "targetPage", "targetPageOffsetToSnappedPosition", "Landroidx/compose/animation/core/n;", "animationSpec", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d4;", "Lkotlin/ExtensionFunctionType;", "updateTargetPage", "h", "(Landroidx/compose/foundation/lazy/layout/x1;IFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/i;", "a", "F", "o", "()F", "DefaultPositionThreshold", "b", "I", "MaxPagesForAnimateScroll", "PagesToPrefetch", "androidx/compose/foundation/pager/s1$b", "d", "Landroidx/compose/foundation/pager/s1$b;", "UnitDensity", "e", "Landroidx/compose/foundation/pager/z0;", "p", "()Landroidx/compose/foundation/pager/z0;", "EmptyLayoutInfo", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPagerState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 5 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,1069:1\n972#1,4:1081\n972#1,4:1089\n972#1,4:1093\n972#1,4:1097\n1047#2,6:1070\n1#3:1076\n54#4:1077\n59#4:1079\n54#4:1085\n59#4:1087\n85#5:1078\n90#5:1080\n85#5:1086\n90#5:1088\n118#6:1101\n*S KotlinDebug\n*F\n+ 1 PagerState.kt\nandroidx/compose/foundation/pager/PagerStateKt\n*L\n1003#1:1081,4\n1049#1:1089,4\n1060#1:1093,4\n1065#1:1097,4\n95#1:1070,6\n983#1:1077\n983#1:1079\n1013#1:1085\n1013#1:1087\n983#1:1078\n983#1:1080\n1013#1:1086\n1013#1:1088\n927#1:1101\n*E\n"})
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f12586a = 56;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f12587b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f12588c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final b f12589d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final z0 f12590e;

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u001a\u0010\r\u001a\u00020\u00058\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u0007\u001a\u0004\b\f\u0010\tR,\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000e8\u0016X\u0096\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0006\u0010\u0004\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"androidx/compose/foundation/pager/s1$a", "Landroidx/compose/ui/layout/g1;", "", "y", "()V", "", "a", "I", "getWidth", "()I", "width", "b", "getHeight", "height", "", "Landroidx/compose/ui/layout/a;", "c", "Ljava/util/Map;", "w", "()Ljava/util/Map;", "alignmentLines", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements androidx.compose.ui.layout.g1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f12591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f12592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<androidx.compose.ui.layout.a, Integer> f12593c = MapsKt.z();

        a() {
        }

        public static /* synthetic */ void a() {
        }

        @Override // androidx.compose.ui.layout.g1
        public int getHeight() {
            return this.f12592b;
        }

        @Override // androidx.compose.ui.layout.g1
        public int getWidth() {
            return this.f12591a;
        }

        @Override // androidx.compose.ui.layout.g1
        public Map<androidx.compose.ui.layout.a, Integer> w() {
            return this.f12593c;
        }

        @Override // androidx.compose.ui.layout.g1
        public void y() {
        }
    }

    /* JADX INFO: compiled from: PagerState.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005R\u001a\u0010\t\u001a\u00020\u00028\u0016X\u0096D¢\u0006\f\n\u0004\b\u0007\u0010\u0004\u001a\u0004\b\b\u0010\u0005¨\u0006\n"}, d2 = {"androidx/compose/foundation/pager/s1$b", "Landroidx/compose/ui/unit/e;", "", "a", "F", "()F", "density", "b", "s0", "fontScale", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements androidx.compose.ui.unit.e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f12594a = 1.0f;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f12595b = 1.0f;

        b() {
        }

        @Override // androidx.compose.ui.unit.e
        public float a() {
            return this.f12594a;
        }

        @Override // androidx.compose.ui.unit.o
        public float s0() {
            return this.f12595b;
        }
    }

    static {
        b bVar = new b();
        f12589d = bVar;
        f12590e = new z0(EmptyList.f107855a, 0, 0, 0, u3.Horizontal, 0, 0, false, 0, null, null, 0.0f, 0, false, o.c.f9118a, new a(), false, null, null, kotlinx.coroutines.s0.a(EmptyCoroutineContext.f108033a), bVar, androidx.compose.ui.unit.d.b(0, 0, 0, 0, 15, null), org.objectweb.asm.w.f117647c, null);
    }

    public static e a(int i10, float f10, Function0 function0) {
        return new e(i10, f10, function0);
    }

    @qd.l
    public static final o1 c(int i10, @androidx.annotation.x(from = -0.5d, to = androidx.media3.exoplayer.upstream.experimental.i.f54232h) float f10, @qd.l Function0<Integer> function0) {
        return new e(i10, f10, function0);
    }

    public static o1 d(int i10, float f10, Function0 function0, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 0;
        }
        if ((i11 & 2) != 0) {
            f10 = 0.0f;
        }
        return new e(i10, f10, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(final x1 x1Var, int i10, float f10, androidx.compose.animation.core.n<Float> nVar, Function2<? super d4, ? super Integer, Unit> function2, Continuation<? super Unit> continuation) {
        int iC;
        function2.invoke(x1Var, new Integer(i10));
        boolean z10 = i10 > x1Var.c();
        int iD = (x1Var.d() - x1Var.c()) + 1;
        if (((z10 && i10 > x1Var.d()) || (!z10 && i10 < x1Var.c())) && Math.abs(i10 - x1Var.c()) >= 3) {
            if (z10) {
                iC = i10 - iD;
                int iC2 = x1Var.c();
                if (iC < iC2) {
                    iC = iC2;
                }
            } else {
                int i11 = iD + i10;
                iC = x1Var.c();
                if (i11 <= iC) {
                    iC = i11;
                }
            }
            x1Var.e(iC, 0);
        }
        float fB = x1.b(x1Var, i10, 0, 2, null) + f10;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        Object objO = h3.o(0.0f, fB, 0.0f, nVar, new Function2() { // from class: androidx.compose.foundation.pager.r1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return s1.i(floatRef, x1Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
            }
        }, continuation, 4, null);
        return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(Ref.FloatRef floatRef, x1 x1Var, float f10, float f11) {
        floatRef.f108333a += x1Var.f(f10 - floatRef.f108333a);
        return Unit.f107790a;
    }

    @qd.m
    public static final Object j(@qd.l o1 o1Var, @qd.l Continuation<? super Unit> continuation) {
        if (o1Var.L() + 1 >= o1Var.d0()) {
            return Unit.f107790a;
        }
        Object objY = o1.y(o1Var, o1Var.L() + 1, 0.0f, null, continuation, 6, null);
        return objY == CoroutineSingletons.COROUTINE_SUSPENDED ? objY : Unit.f107790a;
    }

    @qd.m
    public static final Object k(@qd.l o1 o1Var, @qd.l Continuation<? super Unit> continuation) {
        if (o1Var.L() - 1 < 0) {
            return Unit.f107790a;
        }
        Object objY = o1.y(o1Var, o1Var.L() - 1, 0.0f, null, continuation, 6, null);
        return objY == CoroutineSingletons.COROUTINE_SUSPENDED ? objY : Unit.f107790a;
    }

    public static final long l(@qd.l l0 l0Var, int i10) {
        long jU = (((((long) i10) * ((long) (l0Var.U() + l0Var.Y()))) + ((long) l0Var.g())) + ((long) l0Var.c())) - ((long) l0Var.Y());
        int iB = (int) (l0Var.a() == u3.Horizontal ? l0Var.b() >> 32 : l0Var.b() & 4294967295L);
        long jI = jU - ((long) (iB - RangesKt.I(l0Var.V().a(iB, l0Var.U(), l0Var.g(), l0Var.c(), i10 - 1, i10), 0, iB)));
        if (jI < 0) {
            return 0L;
        }
        return jI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long m(z0 z0Var, int i10) {
        int iB = (int) (z0Var.a() == u3.Horizontal ? z0Var.b() >> 32 : z0Var.b() & 4294967295L);
        return RangesKt.I(z0Var.V().a(iB, z0Var.U(), z0Var.g(), z0Var.c(), 0, i10), 0, iB);
    }

    private static final void n(Function0<String> function0) {
    }

    public static final float o() {
        return f12586a;
    }

    @qd.l
    public static final z0 p() {
        return f12590e;
    }

    @androidx.compose.runtime.internal.k0(endOffset = 4514, key = -1210768637, startOffset = 4137)
    @qd.l
    @androidx.compose.runtime.q
    public static final o1 q(final int i10, @androidx.annotation.x(from = -0.5d, to = androidx.media3.exoplayer.upstream.experimental.i.f54232h) final float f10, @qd.l final Function0<Integer> function0, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            f10 = 0.0f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1210768637, i11, -1, "androidx.compose.foundation.pager.rememberPagerState (PagerState.kt:93)");
        }
        Object[] objArr = new Object[0];
        e.R.getClass();
        androidx.compose.runtime.saveable.d0 d0Var = e.S;
        boolean z10 = true;
        boolean z11 = ((((i11 & 14) ^ 6) > 4 && h0Var.T(i10)) || (i11 & 6) == 4) | ((((i11 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.R(f10)) || (i11 & 48) == 32);
        if ((((i11 & 896) ^ i5.R0) <= 256 || !h0Var.M(function0)) && (i11 & i5.R0) != 256) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.foundation.pager.q1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return s1.a(i10, f10, function0);
                }
            };
            h0Var.h0(objR0);
        }
        e eVar = (e) androidx.compose.runtime.saveable.j.l(objArr, d0Var, (Function0) objR0, h0Var, 0);
        eVar.h1().setValue(function0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return eVar;
    }

    private static final e r(int i10, float f10, Function0 function0) {
        return new e(i10, f10, function0);
    }
}