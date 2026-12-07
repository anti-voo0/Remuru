package androidx.compose.foundation;

import androidx.compose.foundation.interaction.c;
import androidx.compose.ui.layout.r2;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Focusable.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\t\b\u0001\u0018\u0000 R2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001SB3\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u001b\u0010!\u001a\u00020\r*\u00020\u00072\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\f¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b%\u0010&J\u0013\u0010(\u001a\u00020\r*\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010\u001aJ\u000f\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010\u001aJ\u0017\u0010.\u001a\u00020\r2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101R\"\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001a\u00107\u001a\u00020\f8\u0016X\u0096D¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u0010$R\u0018\u0010;\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u0004\u0018\u00010G8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bL\u0010MR\u0011\u0010Q\u001a\u00020\u00118F¢\u0006\u0006\u001a\u0004\bO\u0010P¨\u0006T"}, d2 = {"Landroidx/compose/foundation/e3;", "Landroidx/compose/ui/node/m;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/node/v;", "Landroidx/compose/ui/node/h;", "Landroidx/compose/ui/node/s1;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "Landroidx/compose/ui/focus/d1;", "focusability", "Lkotlin/Function1;", "", "", "onFocusChange", "<init>", "(Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/focus/v0;", "previousState", "currentState", "Ac", "(Landroidx/compose/ui/focus/v0;Landroidx/compose/ui/focus/v0;)V", "Landroidx/compose/ui/layout/r2;", "Bc", "()Landroidx/compose/ui/layout/r2;", "zc", "()V", "isFocused", "vc", "(Z)V", "uc", "Landroidx/compose/foundation/interaction/g;", "interaction", "wc", "(Landroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/g;)V", "n4", "()Z", "Dc", "(Landroidx/compose/foundation/interaction/j;)V", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Rb", "X7", "Landroidx/compose/ui/layout/j0;", "coordinates", "t0", "(Landroidx/compose/ui/layout/j0;)V", "s", "Landroidx/compose/foundation/interaction/j;", "t", "Lkotlin/jvm/functions/Function1;", "u", "Z", "Ib", "shouldAutoInvalidate", "Landroidx/compose/foundation/interaction/c$a;", "v", "Landroidx/compose/foundation/interaction/c$a;", "focusedInteraction", "Landroidx/compose/ui/layout/r2$a;", "w", "Landroidx/compose/ui/layout/r2$a;", "pinnedHandle", "x", "Landroidx/compose/ui/layout/j0;", "globalLayoutCoordinates", "Landroidx/compose/ui/focus/x0;", "y", "Landroidx/compose/ui/focus/x0;", "focusTargetNode", "Landroidx/compose/foundation/h3;", "yc", "()Landroidx/compose/foundation/h3;", "focusedBoundsObserver", "", "v6", "()Ljava/lang/Object;", "traverseKey", "K6", "()Landroidx/compose/ui/focus/v0;", "focusState", "z", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class e3 extends androidx.compose.ui.node.m implements androidx.compose.ui.node.k2, androidx.compose.ui.node.v, androidx.compose.ui.node.h, androidx.compose.ui.node.s1, androidx.compose.ui.node.r2 {
    public static final int A = 8;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final a f8156z = new a();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private androidx.compose.foundation.interaction.j f8157s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private final Function1<Boolean, Unit> f8158t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final boolean f8159u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.m
    private c.a f8160v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.m
    private r2.a f8161w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private androidx.compose.ui.layout.j0 f8162x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.focus.x0 f8163y;

    /* JADX INFO: compiled from: Focusable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/e3$a;", "", "<init>", "()V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Focusable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Boolean> {
        b(Object obj) {
            super(0, obj, e3.class, "requestFocus", "requestFocus()Z", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke() {
            return Boolean.valueOf(((e3) this.receiver).n4());
        }
    }

    /* JADX INFO: compiled from: Focusable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.FocusableNode$emitWithFallback$1", f = "Focusable.kt", i = {}, l = {322}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.j f8165b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.interaction.g f8166c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.m1 f8167d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.g gVar, kotlinx.coroutines.m1 m1Var, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f8165b = jVar;
            this.f8166c = gVar;
            this.f8167d = m1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f8165b, this.f8166c, this.f8167d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8164a;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.foundation.interaction.j jVar = this.f8165b;
                androidx.compose.foundation.interaction.g gVar = this.f8166c;
                this.f8164a = 1;
                if (jVar.b(gVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            kotlinx.coroutines.m1 m1Var = this.f8167d;
            if (m1Var != null) {
                m1Var.dispose();
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: Focusable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    static final /* synthetic */ class d extends FunctionReferenceImpl implements Function2<androidx.compose.ui.focus.v0, androidx.compose.ui.focus.v0, Unit> {
        d(Object obj) {
            super(2, obj, e3.class, "onFocusStateChange", "onFocusStateChange(Landroidx/compose/ui/focus/FocusState;Landroidx/compose/ui/focus/FocusState;)V", 0);
        }

        public final void i(androidx.compose.ui.focus.v0 v0Var, androidx.compose.ui.focus.v0 v0Var2) throws Throwable {
            ((e3) this.receiver).Ac(v0Var, v0Var2);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.focus.v0 v0Var, androidx.compose.ui.focus.v0 v0Var2) throws Throwable {
            i(v0Var, v0Var2);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: Focusable.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.FocusableNode$onFocusStateChange$1", f = "Focusable.kt", i = {}, l = {225}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class e extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8168a;

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return e3.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8168a;
            if (i10 == 0) {
                ResultKt.n(obj);
                e3 e3Var = e3.this;
                this.f8168a = 1;
                if (androidx.compose.ui.relocation.b.b(e3Var, null, this, 1, null) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public /* synthetic */ e3(androidx.compose.foundation.interaction.j jVar, int i10, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(jVar, i10, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ac(androidx.compose.ui.focus.v0 v0Var, androidx.compose.ui.focus.v0 v0Var2) throws Throwable {
        boolean zA;
        if (Lb() && (zA = v0Var2.a()) != v0Var.a()) {
            Function1<Boolean, Unit> function1 = this.f8158t;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(zA));
            }
            if (zA) {
                kotlinx.coroutines.k.f(Bb(), null, null, new e(null), 3, null);
                androidx.compose.ui.layout.r2 r2VarBc = Bc();
                this.f8161w = r2VarBc != null ? r2VarBc.a() : null;
                zc();
            } else {
                r2.a aVar = this.f8161w;
                if (aVar != null) {
                    aVar.release();
                }
                this.f8161w = null;
                h3 h3VarYc = yc();
                if (h3VarYc != null) {
                    h3VarYc.hc(null);
                }
            }
            androidx.compose.ui.node.k.z(this).i1();
            vc(zA);
        }
    }

    private final androidx.compose.ui.layout.r2 Bc() {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        androidx.compose.ui.node.t1.a(this, new Function0() { // from class: androidx.compose.foundation.d3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return e3.Cc(objectRef, this);
            }
        });
        return (androidx.compose.ui.layout.r2) objectRef.f108336a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
    public static final Unit Cc(Ref.ObjectRef objectRef, e3 e3Var) {
        objectRef.f108336a = androidx.compose.ui.node.i.a(e3Var, androidx.compose.ui.layout.s2.a());
        return Unit.f107790a;
    }

    public static Unit rc(androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.g gVar, Throwable th) {
        jVar.a(gVar);
        return Unit.f107790a;
    }

    private final void uc() {
        c.a aVar;
        androidx.compose.foundation.interaction.j jVar = this.f8157s;
        if (jVar != null && (aVar = this.f8160v) != null) {
            jVar.a(new c.b(aVar));
        }
        this.f8160v = null;
    }

    private final void vc(boolean z10) {
        androidx.compose.foundation.interaction.j jVar = this.f8157s;
        if (jVar != null) {
            if (!z10) {
                c.a aVar = this.f8160v;
                if (aVar != null) {
                    wc(jVar, new c.b(aVar));
                    this.f8160v = null;
                    return;
                }
                return;
            }
            c.a aVar2 = this.f8160v;
            if (aVar2 != null) {
                wc(jVar, new c.b(aVar2));
                this.f8160v = null;
            }
            c.a aVar3 = new c.a();
            wc(jVar, aVar3);
            this.f8160v = aVar3;
        }
    }

    private final void wc(final androidx.compose.foundation.interaction.j jVar, final androidx.compose.foundation.interaction.g gVar) {
        if (!Lb()) {
            jVar.a(gVar);
        } else {
            kotlinx.coroutines.m2 m2Var = (kotlinx.coroutines.m2) Bb().getCoroutineContext().e(kotlinx.coroutines.m2.Z1);
            kotlinx.coroutines.k.f(Bb(), null, null, new c(jVar, gVar, m2Var != null ? m2Var.A(new Function1() { // from class: androidx.compose.foundation.c3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    jVar.a(gVar);
                    return Unit.f107790a;
                }
            }) : null, null), 3, null);
        }
    }

    private static final Unit xc(androidx.compose.foundation.interaction.j jVar, androidx.compose.foundation.interaction.g gVar, Throwable th) {
        jVar.a(gVar);
        return Unit.f107790a;
    }

    private final h3 yc() {
        if (Lb()) {
            androidx.compose.ui.node.r2 r2VarA = androidx.compose.ui.node.s2.a(this, h3.f9547r);
            if (r2VarA instanceof h3) {
                return (h3) r2VarA;
            }
        }
        return null;
    }

    private final void zc() {
        h3 h3VarYc;
        androidx.compose.ui.layout.j0 j0Var = this.f8162x;
        if (j0Var != null) {
            Intrinsics.m(j0Var);
            if (!j0Var.z() || (h3VarYc = yc()) == null) {
                return;
            }
            h3VarYc.hc(this.f8162x);
        }
    }

    public final void Dc(@qd.m androidx.compose.foundation.interaction.j jVar) {
        if (Intrinsics.g(this.f8157s, jVar)) {
            return;
        }
        uc();
        this.f8157s = jVar;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f8159u;
    }

    @qd.l
    public final androidx.compose.ui.focus.v0 K6() {
        return this.f8163y.K6();
    }

    @Override // androidx.compose.ui.g0.d
    public void Rb() {
        r2.a aVar = this.f8161w;
        if (aVar != null) {
            aVar.release();
        }
        this.f8161w = null;
    }

    @Override // androidx.compose.ui.node.s1
    public void X7() {
        androidx.compose.ui.layout.r2 r2VarBc = Bc();
        if (((androidx.compose.ui.focus.w0) this.f8163y.K6()).a()) {
            r2.a aVar = this.f8161w;
            if (aVar != null) {
                aVar.release();
            }
            this.f8161w = r2VarBc != null ? r2VarBc.a() : null;
        }
    }

    public final boolean n4() {
        return androidx.compose.ui.focus.x0.c2(this.f8163y, 0, 1, null);
    }

    @Override // androidx.compose.ui.node.v
    public void t0(@qd.l androidx.compose.ui.layout.j0 j0Var) {
        this.f8162x = j0Var;
        if (((androidx.compose.ui.focus.w0) this.f8163y.K6()).a()) {
            if (j0Var.z()) {
                zc();
                return;
            }
            h3 h3VarYc = yc();
            if (h3VarYc != null) {
                h3VarYc.hc(null);
            }
        }
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return f8156z;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.J1(k0Var, ((androidx.compose.ui.focus.w0) this.f8163y.K6()).a());
        androidx.compose.ui.semantics.h0.s1(k0Var, null, new b(this), 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private e3(androidx.compose.foundation.interaction.j jVar, int i10, Function1<? super Boolean, Unit> function1) {
        this.f8157s = jVar;
        this.f8158t = function1;
        androidx.compose.ui.focus.x0 x0VarB = androidx.compose.ui.focus.y0.b(i10, new d(this));
        gc(x0VarB);
        this.f8163y = x0VarB;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public e3(androidx.compose.foundation.interaction.j jVar, int i10, Function1 function1, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i11 & 2) != 0) {
            androidx.compose.ui.focus.d1.f32041b.getClass();
            i10 = androidx.compose.ui.focus.d1.f32042c;
        }
        this(jVar, i10, (i11 & 4) != 0 ? null : function1);
    }
}