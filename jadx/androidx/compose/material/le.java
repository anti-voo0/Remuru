package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ModalBottomSheet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u0000 <2\u00020\u0001:\u0001!BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b\u0017\u0010\u0015J\u0010\u0010\u0018\u001a\u00020\u0013H\u0080@¢\u0006\u0004\b\u0018\u0010\u0015J\"\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00022\b\b\u0002\u0010\u001a\u001a\u00020\nH\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0002H\u0080@¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\nH\u0000¢\u0006\u0004\b\u001f\u0010 R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001a\u0010\f\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R \u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020)8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001a\u00102\u001a\u00020\n8GX\u0087\u0004¢\u0006\f\u0012\u0004\b0\u00101\u001a\u0004\b/\u0010 R\u0011\u00105\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b3\u00104R\u0011\u00107\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b6\u00104R\u0011\u00109\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b8\u0010(R\u0014\u0010;\u001a\u00020\u00078@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b:\u0010(¨\u0006="}, d2 = {"Landroidx/compose/material/le;", "", "Landroidx/compose/material/me;", "initialValue", "Landroidx/compose/ui/unit/e;", "density", "Lkotlin/Function1;", "", "confirmValueChange", "Landroidx/compose/animation/core/n;", "", "animationSpec", "isSkipHalfExpanded", "<init>", "(Landroidx/compose/material/me;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;Z)V", "from", "to", "u", "(Landroidx/compose/material/me;Landroidx/compose/material/me;)F", "", "w", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "q", "r", "i", "target", "velocity", "g", "(Landroidx/compose/material/me;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x", "(Landroidx/compose/material/me;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "v", "()F", "a", "Landroidx/compose/animation/core/n;", "k", "()Landroidx/compose/animation/core/n;", "b", "Z", "s", "()Z", "Landroidx/compose/material/z;", "c", "Landroidx/compose/material/z;", "j", "()Landroidx/compose/material/z;", "anchoredDraggableState", "n", "o", "()V", "progress", "l", "()Landroidx/compose/material/me;", "currentValue", "p", "targetValue", "t", "isVisible", "m", "hasHalfExpandedState", "d", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nModalBottomSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ModalBottomSheet.kt\nandroidx/compose/material/ModalBottomSheetState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,590:1\n1#2:591\n*E\n"})
public final class le {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final a f18054d = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f18055e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.animation.core.n<Float> f18056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f18057b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final z<me> f18058c;

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0010\u001a\f\u0012\u0004\u0012\u00020\u000f\u0012\u0002\b\u00030\u000e2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/material/le$a;", "", "<init>", "()V", "Landroidx/compose/animation/core/n;", "", "animationSpec", "Lkotlin/Function1;", "Landroidx/compose/material/me;", "", "confirmValueChange", "skipHalfExpanded", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material/le;", "c", "(Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/ui/unit/e;)Landroidx/compose/runtime/saveable/d0;", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static le a(androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar, boolean z10, me meVar) {
            return new le(meVar, eVar, function1, nVar, z10);
        }

        public static me b(androidx.compose.runtime.saveable.h0 h0Var, le leVar) {
            return leVar.l();
        }

        private static final me d(androidx.compose.runtime.saveable.h0 h0Var, le leVar) {
            return leVar.l();
        }

        private static final le e(androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar, boolean z10, me meVar) {
            return new le(meVar, eVar, function1, nVar, z10);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<le, ?> c(@qd.l final androidx.compose.animation.core.n<Float> nVar, @qd.l final Function1<? super me, Boolean> function1, final boolean z10, @qd.l final androidx.compose.ui.unit.e eVar) {
            return androidx.compose.runtime.saveable.g0.e(new je(), new Function1() { // from class: androidx.compose.material.ke
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new le((me) obj, eVar, function1, nVar, z10);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ModalBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f18059a;

        static {
            int[] iArr = new int[me.values().length];
            try {
                iArr[me.Hidden.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f18059a = iArr;
        }
    }

    public le(@qd.l me meVar, @qd.l final androidx.compose.ui.unit.e eVar, @qd.l Function1<? super me, Boolean> function1, @qd.l androidx.compose.animation.core.n<Float> nVar, boolean z10) {
        this.f18056a = nVar;
        this.f18057b = z10;
        this.f18058c = new z<>(meVar, new Function1() { // from class: androidx.compose.material.ge
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(le.e(eVar, ((Float) obj).floatValue()));
            }
        }, new Function0() { // from class: androidx.compose.material.he
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(le.f(eVar));
            }
        }, nVar, function1);
        if (z10 && meVar == me.HalfExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to HalfExpanded if skipHalfExpanded is set to true.");
        }
    }

    public static /* synthetic */ boolean c(me meVar) {
        return true;
    }

    private static final boolean d(me meVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float e(androidx.compose.ui.unit.e eVar, float f10) {
        return eVar.va(ee.E());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float f(androidx.compose.ui.unit.e eVar) {
        return eVar.va(ee.F());
    }

    public static /* synthetic */ Object h(le leVar, me meVar, float f10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = leVar.f18058c.B();
        }
        return leVar.g(meVar, f10, continuation);
    }

    @Deprecated(message = "Please use the progress function to query progress explicitly between targets.", replaceWith = @ReplaceWith(expression = "progress(from = , to = )", imports = {}))
    @ga
    public static /* synthetic */ void o() {
    }

    @qd.m
    public final Object g(@qd.l me meVar, float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objF = r.f(this.f18058c, meVar, f10, continuation);
        return objF == CoroutineSingletons.COROUTINE_SUSPENDED ? objF : Unit.f107790a;
    }

    @qd.m
    public final Object i(@qd.l Continuation<? super Unit> continuation) {
        d8<me> d8VarU = this.f18058c.u();
        me meVar = me.Expanded;
        if (!d8VarU.d(meVar)) {
            return Unit.f107790a;
        }
        Object objH = h(this, meVar, 0.0f, continuation, 2, null);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }

    @qd.l
    public final z<me> j() {
        return this.f18058c;
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> k() {
        return this.f18056a;
    }

    @qd.l
    public final me l() {
        return this.f18058c.y();
    }

    public final boolean m() {
        return this.f18058c.u().d(me.HalfExpanded);
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float n() {
        return this.f18058c.E();
    }

    @qd.l
    public final me p() {
        return this.f18058c.F();
    }

    @qd.m
    public final Object q(@qd.l Continuation<? super Unit> continuation) {
        if (!m()) {
            return Unit.f107790a;
        }
        Object objH = h(this, me.HalfExpanded, 0.0f, continuation, 2, null);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }

    @qd.m
    public final Object r(@qd.l Continuation<? super Unit> continuation) {
        Object objH = h(this, me.Hidden, 0.0f, continuation, 2, null);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }

    public final boolean s() {
        return this.f18057b;
    }

    public final boolean t() {
        return this.f18058c.y() != me.Hidden;
    }

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    public final float u(@qd.l me meVar, @qd.l me meVar2) {
        float fC = this.f18058c.u().c(meVar);
        float fC2 = this.f18058c.u().c(meVar2);
        float fH = (RangesKt.H(this.f18058c.C(), Math.min(fC, fC2), Math.max(fC, fC2)) - fC) / (fC2 - fC);
        if (Float.isNaN(fH)) {
            return 1.0f;
        }
        return Math.abs(fH);
    }

    public final float v() {
        return this.f18058c.K();
    }

    @qd.m
    public final Object w(@qd.l Continuation<? super Unit> continuation) {
        d8<me> d8VarU = this.f18058c.u();
        me meVar = me.Expanded;
        boolean zD = d8VarU.d(meVar);
        if (b.f18059a[l().ordinal()] == 1) {
            if (m()) {
                meVar = me.HalfExpanded;
            }
        } else if (!zD) {
            meVar = me.Hidden;
        }
        Object objH = h(this, meVar, 0.0f, continuation, 2, null);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }

    @qd.m
    public final Object x(@qd.l me meVar, @qd.l Continuation<? super Unit> continuation) {
        Object objK = r.k(this.f18058c, meVar, continuation);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f107790a;
    }

    public /* synthetic */ le(me meVar, androidx.compose.ui.unit.e eVar, Function1 function1, androidx.compose.animation.core.n nVar, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(meVar, eVar, (i10 & 4) != 0 ? new ie() : function1, (i10 & 8) != 0 ? od.f18408a.a() : nVar, (i10 & 16) != 0 ? false : z10);
    }
}