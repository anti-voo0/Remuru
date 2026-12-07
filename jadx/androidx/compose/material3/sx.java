package androidx.compose.material3;

import androidx.compose.material3.sx;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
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

/* JADX INFO: compiled from: SheetDefaults.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\"\b\u0007\u0018\u0000 W2\u00020\u0001:\u0001$BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eBC\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0005¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0017\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0018\u0010\u0016J\u0010\u0010\u0019\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u0019\u0010\u0016J0\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\bH\u0080@¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R&\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u001a\u0010\f\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b,\u0010%\u001a\u0004\b-\u0010'R(\u00105\u001a\b\u0012\u0004\u0012\u00020\u00050.8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R(\u0010=\u001a\b\u0012\u0004\u0012\u00020\b068\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR(\u0010H\u001a\b\u0012\u0004\u0012\u00020\u00050\u001b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bE\u0010?\u001a\u0004\bF\u0010A\"\u0004\bG\u0010CR\u0011\u0010K\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bI\u0010JR\u0011\u0010\u001a\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\bL\u0010JR\u0011\u0010N\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bM\u0010'R\u0011\u0010P\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bO\u0010'R\u0011\u0010R\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bQ\u0010'R\u0011\u0010T\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bS\u0010'R\u0014\u0010V\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bU\u0010\u0013¨\u0006X"}, d2 = {"Landroidx/compose/material3/sx;", "", "", "skipPartiallyExpanded", "Lkotlin/Function0;", "", "positionalThreshold", "velocityThreshold", "Landroidx/compose/material3/ux;", "initialValue", "Lkotlin/Function1;", "confirmValueChange", "skipHiddenState", "<init>", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/ux;Lkotlin/jvm/functions/Function1;Z)V", "Landroidx/compose/ui/unit/e;", "density", "(ZLandroidx/compose/ui/unit/e;Landroidx/compose/material3/ux;Lkotlin/jvm/functions/Function1;Z)V", "F", "()F", "", "o", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "E", "L", "B", "targetValue", "Landroidx/compose/animation/core/z0;", "animationSpec", "velocity", "m", "(Landroidx/compose/material3/ux;Landroidx/compose/animation/core/z0;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M", "(Landroidx/compose/material3/ux;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "K", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Z", "z", "()Z", "b", "Lkotlin/jvm/functions/Function1;", "r", "()Lkotlin/jvm/functions/Function1;", "c", "y", "Landroidx/compose/animation/core/n;", "d", "Landroidx/compose/animation/core/n;", "p", "()Landroidx/compose/animation/core/n;", "G", "(Landroidx/compose/animation/core/n;)V", "anchoredDraggableMotionSpec", "Landroidx/compose/material3/internal/a0;", "e", "Landroidx/compose/material3/internal/a0;", "q", "()Landroidx/compose/material3/internal/a0;", "H", "(Landroidx/compose/material3/internal/a0;)V", "anchoredDraggableState", "f", "Landroidx/compose/animation/core/z0;", "x", "()Landroidx/compose/animation/core/z0;", "J", "(Landroidx/compose/animation/core/z0;)V", "showMotionSpec", "g", "v", "I", "hideMotionSpec", "s", "()Landroidx/compose/material3/ux;", "currentValue", "A", "D", "isVisible", "C", "isAnimationRunning", "t", "hasExpandedState", "u", "hasPartiallyExpandedState", "w", "offset", "h", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@af
@SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetState\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,548:1\n1#2:549\n*E\n"})
public final class sx {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f27273h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f27274i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f27275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<ux, Boolean> f27276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f27277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.n<Float> f27278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private androidx.compose.material3.internal.a0<ux> f27279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.z0<Float> f27280f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private androidx.compose.animation.core.z0<Float> f27281g;

    /* JADX INFO: compiled from: SheetDefaults.kt */
    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011JG\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroidx/compose/material3/sx$a;", "", "<init>", "()V", "", "skipPartiallyExpanded", "Lkotlin/Function0;", "", "positionalThreshold", "velocityThreshold", "Lkotlin/Function1;", "Landroidx/compose/material3/ux;", "confirmValueChange", "skipHiddenState", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/material3/sx;", "e", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Z)Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/ui/unit/e;", "density", "f", "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/unit/e;Z)Landroidx/compose/runtime/saveable/d0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSheetDefaults.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SheetDefaults.kt\nandroidx/compose/material3/SheetState$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,548:1\n1#2:549\n*E\n"})
    public static final class a {
        private a() {
        }

        public static sx a(boolean z10, Function0 function0, Function0 function02, Function1 function1, boolean z11, ux uxVar) {
            return new sx(z10, function0, function02, uxVar, function1, z11);
        }

        public static ux c(androidx.compose.runtime.saveable.h0 h0Var, sx sxVar) {
            return sxVar.s();
        }

        private static final ux g(androidx.compose.runtime.saveable.h0 h0Var, sx sxVar) {
            return sxVar.s();
        }

        private static final sx h(boolean z10, Function0 function0, Function0 function02, Function1 function1, boolean z11, ux uxVar) {
            return new sx(z10, function0, function02, uxVar, function1, z11);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float i(androidx.compose.ui.unit.e eVar) {
            return eVar.va(y2.f29020a.j());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final float j(androidx.compose.ui.unit.e eVar) {
            return eVar.va(y2.f29020a.n());
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<sx, ux> e(final boolean z10, @qd.l final Function0<Float> function0, @qd.l final Function0<Float> function02, @qd.l final Function1<? super ux, Boolean> function1, final boolean z11) {
            return androidx.compose.runtime.saveable.g0.e(new ox(), new Function1() { // from class: androidx.compose.material3.px
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return new sx(z10, function0, function02, (ux) obj, function1, z11);
                }
            });
        }

        @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility.")
        public final /* synthetic */ androidx.compose.runtime.saveable.d0 f(boolean z10, Function1 function1, final androidx.compose.ui.unit.e eVar, boolean z11) {
            return e(z10, new Function0() { // from class: androidx.compose.material3.qx
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(sx.a.i(eVar));
                }
            }, new Function0() { // from class: androidx.compose.material3.rx
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(sx.a.j(eVar));
                }
            }, function1, z11);
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SheetDefaults.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/material3/internal/q;", "Landroidx/compose/material3/internal/z1;", "Landroidx/compose/material3/ux;", "anchors", "latestTarget", "", "<anonymous>", "(Landroidx/compose/material3/internal/q;Landroidx/compose/material3/internal/z1;Landroidx/compose/material3/ux;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.SheetState$animateTo$2", f = "SheetDefaults.kt", i = {}, l = {245}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function4<androidx.compose.material3.internal.q, androidx.compose.material3.internal.z1<ux>, ux, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f27282a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f27283b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f27284c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f27285d;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ float f27287f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f27288g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(float f10, androidx.compose.animation.core.z0<Float> z0Var, Continuation<? super b> continuation) {
            super(4, continuation);
            this.f27287f = f10;
            this.f27288g = z0Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit n(androidx.compose.material3.internal.q qVar, Ref.FloatRef floatRef, float f10, float f11) {
            qVar.a(f10, f11);
            floatRef.f108333a = f10;
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f27282a;
            if (i10 == 0) {
                ResultKt.n(obj);
                final androidx.compose.material3.internal.q qVar = (androidx.compose.material3.internal.q) this.f27283b;
                float fC = ((androidx.compose.material3.internal.z1) this.f27284c).c((ux) this.f27285d);
                if (!Float.isNaN(fC)) {
                    final Ref.FloatRef floatRef = new Ref.FloatRef();
                    float fW = Float.isNaN(sx.this.w()) ? 0.0f : sx.this.w();
                    floatRef.f108333a = fW;
                    float f10 = this.f27287f;
                    androidx.compose.animation.core.z0<Float> z0Var = this.f27288g;
                    Function2 function2 = new Function2() { // from class: androidx.compose.material3.tx
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return sx.b.n(qVar, floatRef, ((Float) obj2).floatValue(), ((Float) obj3).floatValue());
                        }
                    };
                    this.f27283b = null;
                    this.f27284c = null;
                    this.f27282a = 1;
                    if (androidx.compose.animation.core.h3.l(fW, fC, f10, z0Var, function2, this) == coroutineSingletons) {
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
        public final Object H(androidx.compose.material3.internal.q qVar, androidx.compose.material3.internal.z1<ux> z1Var, ux uxVar, Continuation<? super Unit> continuation) {
            b bVar = sx.this.new b(this.f27287f, this.f27288g, continuation);
            bVar.f27283b = qVar;
            bVar.f27284c = z1Var;
            bVar.f27285d = uxVar;
            return bVar.invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public sx(boolean z10, @qd.l final Function0<Float> function0, @qd.l Function0<Float> function02, @qd.l ux uxVar, @qd.l Function1<? super ux, Boolean> function1, boolean z11) {
        this.f27275a = z10;
        this.f27276b = function1;
        this.f27277c = z11;
        if (z10 && uxVar == ux.PartiallyExpanded) {
            throw new IllegalArgumentException("The initial value must not be set to PartiallyExpanded if skipPartiallyExpanded is set to true.");
        }
        if (z11 && uxVar == ux.Hidden) {
            throw new IllegalArgumentException("The initial value must not be set to Hidden if skipHiddenState is set to true.");
        }
        this.f27278d = jx.f23992b;
        this.f27279e = new androidx.compose.material3.internal.a0<>(uxVar, new Function1() { // from class: androidx.compose.material3.kx
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Float.valueOf(sx.k(function0, ((Float) obj).floatValue()));
            }
        }, function02, new Function0() { // from class: androidx.compose.material3.lx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return sx.b(this.f24789a);
            }
        }, function1);
        this.f27280f = androidx.compose.animation.core.o.p(0, 1, null);
        this.f27281g = androidx.compose.animation.core.o.p(0, 1, null);
    }

    public static /* synthetic */ boolean a(ux uxVar) {
        return true;
    }

    public static androidx.compose.animation.core.n b(sx sxVar) {
        return sxVar.f27278d;
    }

    public static /* synthetic */ boolean e(ux uxVar) {
        return true;
    }

    private static final boolean g(ux uxVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float h(androidx.compose.ui.unit.e eVar) {
        return eVar.va(y2.f29020a.n());
    }

    private static final boolean i(ux uxVar) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float j(androidx.compose.ui.unit.e eVar) {
        return eVar.va(y2.f29020a.j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float k(Function0 function0, float f10) {
        return ((Number) function0.invoke()).floatValue();
    }

    private static final androidx.compose.animation.core.n l(sx sxVar) {
        return sxVar.f27278d;
    }

    public static /* synthetic */ Object n(sx sxVar, ux uxVar, androidx.compose.animation.core.z0 z0Var, float f10, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f10 = sxVar.f27279e.B();
        }
        return sxVar.m(uxVar, z0Var, f10, continuation);
    }

    @qd.l
    public final ux A() {
        return this.f27279e.F();
    }

    @qd.m
    public final Object B(@qd.l Continuation<? super Unit> continuation) {
        if (this.f27277c) {
            throw new IllegalStateException("Attempted to animate to hidden when skipHiddenState was enabled. Set skipHiddenState to false to use this function.");
        }
        Function1<ux, Boolean> function1 = this.f27276b;
        ux uxVar = ux.Hidden;
        if (!function1.invoke(uxVar).booleanValue()) {
            return Unit.f107790a;
        }
        Object objN = n(this, uxVar, this.f27281g, 0.0f, continuation, 4, null);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    public final boolean C() {
        return this.f27279e.H();
    }

    public final boolean D() {
        return this.f27279e.y() != ux.Hidden;
    }

    @qd.m
    public final Object E(@qd.l Continuation<? super Unit> continuation) {
        if (this.f27275a) {
            throw new IllegalStateException("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
        }
        Function1<ux, Boolean> function1 = this.f27276b;
        ux uxVar = ux.PartiallyExpanded;
        if (!function1.invoke(uxVar).booleanValue()) {
            return Unit.f107790a;
        }
        Object objN = n(this, uxVar, this.f27281g, 0.0f, continuation, 4, null);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    public final float F() {
        return this.f27279e.K();
    }

    public final void G(@qd.l androidx.compose.animation.core.n<Float> nVar) {
        this.f27278d = nVar;
    }

    public final void H(@qd.l androidx.compose.material3.internal.a0<ux> a0Var) {
        this.f27279e = a0Var;
    }

    public final void I(@qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f27281g = z0Var;
    }

    public final void J(@qd.l androidx.compose.animation.core.z0<Float> z0Var) {
        this.f27280f = z0Var;
    }

    @qd.m
    public final Object K(float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objQ = this.f27279e.Q(f10, continuation);
        return objQ == CoroutineSingletons.COROUTINE_SUSPENDED ? objQ : Unit.f107790a;
    }

    @qd.m
    public final Object L(@qd.l Continuation<? super Unit> continuation) {
        ux uxVar = u() ? ux.PartiallyExpanded : ux.Expanded;
        if (!this.f27276b.invoke(uxVar).booleanValue()) {
            return Unit.f107790a;
        }
        Object objN = n(this, uxVar, this.f27280f, 0.0f, continuation, 4, null);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    @qd.m
    public final Object M(@qd.l ux uxVar, @qd.l Continuation<? super Unit> continuation) {
        Object objK = androidx.compose.material3.internal.s.k(this.f27279e, uxVar, continuation);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f107790a;
    }

    @qd.m
    public final Object m(@qd.l ux uxVar, @qd.l androidx.compose.animation.core.z0<Float> z0Var, float f10, @qd.l Continuation<? super Unit> continuation) {
        Object objP = androidx.compose.material3.internal.a0.p(this.f27279e, uxVar, null, new b(f10, z0Var, null), continuation, 2, null);
        return objP == CoroutineSingletons.COROUTINE_SUSPENDED ? objP : Unit.f107790a;
    }

    @qd.m
    public final Object o(@qd.l Continuation<? super Unit> continuation) {
        Function1<ux, Boolean> function1 = this.f27276b;
        ux uxVar = ux.Expanded;
        if (!function1.invoke(uxVar).booleanValue()) {
            return Unit.f107790a;
        }
        Object objN = n(this, uxVar, this.f27280f, 0.0f, continuation, 4, null);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : Unit.f107790a;
    }

    @qd.l
    public final androidx.compose.animation.core.n<Float> p() {
        return this.f27278d;
    }

    @qd.l
    public final androidx.compose.material3.internal.a0<ux> q() {
        return this.f27279e;
    }

    @qd.l
    public final Function1<ux, Boolean> r() {
        return this.f27276b;
    }

    @qd.l
    public final ux s() {
        return this.f27279e.y();
    }

    public final boolean t() {
        return this.f27279e.u().d(ux.Expanded);
    }

    public final boolean u() {
        return this.f27279e.u().d(ux.PartiallyExpanded);
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> v() {
        return this.f27281g;
    }

    public final float w() {
        return this.f27279e.C();
    }

    @qd.l
    public final androidx.compose.animation.core.z0<Float> x() {
        return this.f27280f;
    }

    public final boolean y() {
        return this.f27277c;
    }

    public final boolean z() {
        return this.f27275a;
    }

    public /* synthetic */ sx(boolean z10, Function0 function0, Function0 function02, ux uxVar, Function1 function1, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, function0, function02, (i10 & 8) != 0 ? ux.Hidden : uxVar, (i10 & 16) != 0 ? new f3() : function1, (i10 & 32) != 0 ? false : z11);
    }

    public /* synthetic */ sx(boolean z10, androidx.compose.ui.unit.e eVar, ux uxVar, Function1 function1, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, eVar, (i10 & 4) != 0 ? ux.Hidden : uxVar, (i10 & 8) != 0 ? new f3() : function1, (i10 & 16) != 0 ? false : z11);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility.")
    public /* synthetic */ sx(boolean z10, final androidx.compose.ui.unit.e eVar, ux uxVar, Function1 function1, boolean z11) {
        this(z10, new Function0() { // from class: androidx.compose.material3.mx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(sx.j(eVar));
            }
        }, new Function0() { // from class: androidx.compose.material3.nx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(sx.h(eVar));
            }
        }, uxVar, function1, z11);
    }
}