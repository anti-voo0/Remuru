package androidx.compose.material3;

import androidx.compose.material3.he;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NavigationDrawer.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u001eB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ0\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0011H\u0086@¢\u0006\u0004\b\u0016\u0010\u0015J&\u0010\u0018\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0087@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000eH\u0000¢\u0006\u0004\b\u001c\u0010\u001dR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00050\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R&\u00101\u001a\b\u0012\u0004\u0012\u00020\u00020*8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b+\u0010,\u0012\u0004\b/\u00100\u001a\u0004\b-\u0010.R&\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b7\u00100\u001a\u0004\b5\u00106R/\u0010?\u001a\u0004\u0018\u00010\t2\b\u00109\u001a\u0004\u0018\u00010\t8@@@X\u0080\u008e\u0002¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010\u000b\"\u0004\b=\u0010>R(\u0010C\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b@\u0010$\u001a\u0004\bA\u0010&\"\u0004\bB\u0010(R(\u0010G\u001a\b\u0012\u0004\u0012\u00020\u000e0\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bD\u0010$\u001a\u0004\bE\u0010&\"\u0004\bF\u0010(R\u0011\u0010J\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0011\u0010L\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bK\u0010IR\u0011\u0010O\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bM\u0010NR\u0011\u0010Q\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bP\u0010IR\u0011\u0010\f\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bR\u0010NR\u0011\u0010T\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\bS\u0010\u001d¨\u0006U"}, d2 = {"Landroidx/compose/material3/he;", "", "Landroidx/compose/material3/je;", "initialValue", "Lkotlin/Function1;", "", "confirmStateChange", "<init>", "(Landroidx/compose/material3/je;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/e;", "B", "()Landroidx/compose/ui/unit/e;", "targetValue", "Landroidx/compose/animation/core/n;", "", "animationSpec", "velocity", "", "h", "(Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k", "anim", "i", "(Landroidx/compose/material3/je;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "H", "(Landroidx/compose/material3/je;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "()F", "a", "Lkotlin/jvm/functions/Function1;", "p", "()Lkotlin/jvm/functions/Function1;", "Landroidx/compose/animation/core/z0;", "b", "Landroidx/compose/animation/core/z0;", "l", "()Landroidx/compose/animation/core/z0;", "D", "(Landroidx/compose/animation/core/z0;)V", "anchoredDraggableMotionSpec", "Landroidx/compose/foundation/gestures/y;", "c", "Landroidx/compose/foundation/gestures/y;", "m", "()Landroidx/compose/foundation/gestures/y;", "n", "()V", "anchoredDraggableState", "Landroidx/compose/runtime/d9;", "d", "Landroidx/compose/runtime/d9;", "t", "()Landroidx/compose/runtime/d9;", "u", "offset", "<set-?>", "e", "Landroidx/compose/runtime/e5;", "s", "F", "(Landroidx/compose/ui/unit/e;)V", "density", "f", "v", "G", "openDrawerMotionSpec", "g", "o", "E", "closeDrawerMotionSpec", "z", "()Z", "isOpen", "y", "isClosed", "r", "()Landroidx/compose/material3/je;", "currentValue", "x", "isAnimationRunning", "w", "q", "currentOffset", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationDrawer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/DrawerState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1315:1\n85#2:1316\n117#2,2:1317\n1#3:1319\n*S KotlinDebug\n*F\n+ 1 NavigationDrawer.kt\nandroidx/compose/material3/DrawerState\n*L\n251#1:1316\n251#1:1317,2\n*E\n"})
public final class he {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f22494h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f22495i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<je, Boolean> f22496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.z0<Float> f22497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.foundation.gestures.y<je> f22498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.d9<Float> f22499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f22500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.z0<Float> f22501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.z0<Float> f22502g;

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00050\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Landroidx/compose/material3/he$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Landroidx/compose/material3/je;", "", "confirmStateChange", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/he;", "c", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static he a(Function1 function1, je jeVar) {
            return new he(jeVar, function1);
        }

        public static je b(androidx.compose.runtime.saveable.h0 h0Var, he heVar) {
            return heVar.r();
        }

        private static final je d(androidx.compose.runtime.saveable.h0 h0Var, he heVar) {
            return heVar.r();
        }

        private static final he e(Function1 function1, je jeVar) {
            return new he(jeVar, function1);
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<he, je> c(@qd.l final Function1<? super je, Boolean> function1) {
            return androidx.compose.runtime.saveable.g0.e(new fe(), new Function1() { // from class: androidx.compose.material3.ge
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new he((je) obj, function1);
                }
            });
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/gestures/a;", "Landroidx/compose/foundation/gestures/p2;", "Landroidx/compose/material3/je;", "anchors", "latestTarget", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/a;Landroidx/compose/foundation/gestures/p2;Landroidx/compose/material3/je;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.DrawerState$animateTo$3", f = "NavigationDrawer.kt", i = {}, l = {274}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function4<androidx.compose.foundation.gestures.a, androidx.compose.foundation.gestures.p2<je>, je, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f22503a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f22504b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f22505c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f22506d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f22508f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.n<Float> f22509g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f10, androidx.compose.animation.core.n<Float> nVar, Continuation<? super b> continuation) {
            super(4, continuation);
            this.f22508f = f10;
            this.f22509g = nVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(androidx.compose.foundation.gestures.a aVar, Ref.FloatRef floatRef, float f10, float f11) {
            aVar.a(f10, f11);
            floatRef.f108333a = f10;
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f22503a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final androidx.compose.foundation.gestures.a aVar = (androidx.compose.foundation.gestures.a) this.f22504b;
                float fC = ((androidx.compose.foundation.gestures.p2) this.f22505c).c((je) this.f22506d);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fQ = Float.isNaN(he.this.q()) ? 0.0f : he.this.q();
                    floatRef.f108333a = fQ;
                    float f10 = this.f22508f;
                    androidx.compose.animation.core.n<Float> nVar = this.f22509g;
                    Function2 function2 = new Function2() { // from class: androidx.compose.material3.ie
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return he.b.n(aVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f22504b = null;
                    this.f22505c = null;
                    this.f22503a = 1;
                    if (androidx.compose.animation.core.h3.l(fQ, fC, f10, nVar, function2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function4
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object H(androidx.compose.foundation.gestures.a aVar, androidx.compose.foundation.gestures.p2<je> p2Var, je jeVar, Continuation<? super Unit> continuation) {
            b bVar = he.this.new b(this.f22508f, this.f22509g, continuation);
            bVar.f22504b = aVar;
            bVar.f22505c = p2Var;
            bVar.f22506d = jeVar;
            return bVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: NavigationDrawer.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"androidx/compose/material3/he$c", "Landroidx/compose/runtime/d9;", "", "getValue", "()Ljava/lang/Float;", "value", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c implements androidx.compose.runtime.d9<Float> {
        c() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // androidx.compose.runtime.d9
        public Float getValue() {
            return Float.valueOf(he.this.m().A());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public he(@qd.l je jeVar, @qd.l Function1<? super je, Boolean> function1) {
        this.f22496a = function1;
        androidx.compose.animation.core.a4 a4Var = po.f25961g;
        this.f22497b = a4Var;
        this.f22498c = androidx.compose.foundation.gestures.k.j(jeVar, new de(), new Function0() { // from class: androidx.compose.material3.ee
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(he.g(this.f21692a));
            }
        }, a4Var, androidx.compose.foundation.gestures.c.f8354a.d(), function1);
        this.f22499d = new c();
        this.f22500e = androidx.compose.runtime.y8.g(null, null, 2, null);
        this.f22501f = androidx.compose.animation.core.o.p(0, 1, null);
        this.f22502g = androidx.compose.animation.core.o.p(0, 1, null);
    }

    private final androidx.compose.ui.unit.e B() {
        androidx.compose.ui.unit.e eVarS = s();
        if (eVarS != null) {
            return eVarS;
        }
        throw new IllegalArgumentException(("The density on DrawerState (" + this + ") was not set. Did you use DrawerState with the ModalNavigationDrawer or DismissibleNavigationDrawer composables?").toString());
    }

    public static float a(float f10) {
        return po.f25955a * f10;
    }

    public static /* synthetic */ boolean b(je jeVar) {
        return true;
    }

    private static final boolean d(je jeVar) {
        return true;
    }

    private static final float f(float f10) {
        return po.f25955a * f10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float g(he heVar) {
        return heVar.B().va(po.f25956b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object h(je jeVar, androidx.compose.animation.core.n<Float> nVar, float f10, Continuation<? super Unit> continuation) {
        Object objO = androidx.compose.foundation.gestures.y.o(this.f22498c, jeVar, null, new b(f10, nVar, null), continuation, 2, null);
        return objO == CoroutineSingletons.COROUTINE_SUSPENDED ? objO : Unit.f107790a;
    }

    static /* synthetic */ Object j(he heVar, je jeVar, androidx.compose.animation.core.n nVar, float f10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = heVar.f22498c.z();
        }
        return heVar.h(jeVar, nVar, f10, continuation);
    }

    public static /* synthetic */ void n() {
    }

    @Deprecated(message = "Please access the offset through currentOffset, which returns the value directly instead of wrapping it in a state object.", replaceWith = @ReplaceWith(expression = "currentOffset", imports = {}))
    public static /* synthetic */ void u() {
    }

    @qd.m
    public final Object A(@qd.l Continuation<? super Unit> continuation) {
        Object objJ = j(this, je.Open, this.f22501f, 0.0f, continuation, 4, null);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
    }

    public final float C() {
        return this.f22498c.P();
    }

    public final void D(@qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f22497b = z0Var;
    }

    public final void E(@qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f22502g = z0Var;
    }

    public final void F(@qd.m androidx.compose.ui.unit.e eVar) {
        this.f22500e.setValue(eVar);
    }

    public final void G(@qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f22501f = z0Var;
    }

    @qd.m
    public final Object H(@qd.l je jeVar, @qd.l Continuation<? super Unit> continuation) {
        Object objU = androidx.compose.foundation.gestures.k.U(this.f22498c, jeVar, continuation);
        return objU == CoroutineSingletons.COROUTINE_SUSPENDED ? objU : Unit.f107790a;
    }

    @Deprecated(message = "This method has been replaced by the open and close methods. The animation spec is now an implementation detail of ModalDrawer.")
    @qd.m
    public final Object i(@qd.l je jeVar, @qd.l androidx.compose.animation.core.n<Float> nVar, @qd.l Continuation<? super Unit> continuation) {
        Object objJ = j(this, jeVar, nVar, 0.0f, continuation, 4, null);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
    }

    @qd.m
    public final Object k(@qd.l Continuation<? super Unit> continuation) {
        Object objJ = j(this, je.Closed, this.f22502g, 0.0f, continuation, 4, null);
        return objJ == CoroutineSingletons.COROUTINE_SUSPENDED ? objJ : Unit.f107790a;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> l() {
        return this.f22497b;
    }

    @qd.l
    public final androidx.compose.foundation.gestures.y<je> m() {
        return this.f22498c;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> o() {
        return this.f22502g;
    }

    @qd.l
    public final Function1<je, Boolean> p() {
        return this.f22496a;
    }

    public final float q() {
        return this.f22498c.A();
    }

    @qd.l
    public final je r() {
        return (je) this.f22498c.E();
    }

    @qd.m
    public final androidx.compose.ui.unit.e s() {
        return (androidx.compose.ui.unit.e) this.f22500e.getValue();
    }

    @qd.l
    public final androidx.compose.runtime.d9<Float> t() {
        return this.f22499d;
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> v() {
        return this.f22501f;
    }

    @qd.l
    public final je w() {
        return (je) this.f22498c.H();
    }

    public final boolean x() {
        return this.f22498c.L();
    }

    public final boolean y() {
        return r() == je.Closed;
    }

    public final boolean z() {
        return r() == je.Open;
    }

    public /* synthetic */ he(je jeVar, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(jeVar, (i10 & 2) != 0 ? new ce() : function1);
    }
}