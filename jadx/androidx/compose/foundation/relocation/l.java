package androidx.compose.foundation.relocation;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.node.f0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import org.objectweb.asm.w;
import qd.m;

/* JADX INFO: compiled from: BringIntoViewResponder.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ(\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u000e\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0007R\u001a\u0010\u001d\u001a\u00020\u00188\u0016X\u0096D¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u001f\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Landroidx/compose/foundation/relocation/l;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/relocation/a;", "Landroidx/compose/ui/node/f0;", "Landroidx/compose/foundation/relocation/i;", "responder", "<init>", "(Landroidx/compose/foundation/relocation/i;)V", "Landroidx/compose/ui/layout/j0;", "coordinates", "", "G", "(Landroidx/compose/ui/layout/j0;)V", "childCoordinates", "Lkotlin/Function0;", "Lo0/j;", "boundsProvider", "n8", "(Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "p", "Landroidx/compose/foundation/relocation/i;", "kc", "()Landroidx/compose/foundation/relocation/i;", "lc", "", "q", "Z", "Ib", "()Z", "shouldAutoInvalidate", "r", "hasBeenPlaced", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nBringIntoViewResponder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BringIntoViewResponder.kt\nandroidx/compose/foundation/relocation/BringIntoViewResponderNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,204:1\n1#2:205\n*E\n"})
public final class l extends g0.d implements androidx.compose.ui.relocation.a, f0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f12752s = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private i f12753p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final boolean f12754q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f12755r;

    /* JADX INFO: compiled from: BringIntoViewResponder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/m2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2", f = "BringIntoViewResponder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<r0, Continuation<? super m2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f12756a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f12757b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ j0 f12759d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<o0.j> f12760e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ Function0<o0.j> f12761f;

        /* JADX INFO: renamed from: androidx.compose.foundation.relocation.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BringIntoViewResponder.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$1", f = "BringIntoViewResponder.kt", i = {}, l = {w.f117726r3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0092a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12762a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f12763b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ j0 f12764c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ Function0<o0.j> f12765d;

            /* JADX INFO: renamed from: androidx.compose.foundation.relocation.l$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: BringIntoViewResponder.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            static final /* synthetic */ class C0093a extends FunctionReferenceImpl implements Function0<o0.j> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ l f12766a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ j0 f12767b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ Function0<o0.j> f12768c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0093a(l lVar, j0 j0Var, Function0<o0.j> function0) {
                    super(0, Intrinsics.Kotlin.class, "localRect", "bringIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
                    this.f12766a = lVar;
                    this.f12767b = j0Var;
                    this.f12768c = function0;
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
                public final o0.j invoke() {
                    return l.jc(this.f12766a, this.f12767b, this.f12768c);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0092a(l lVar, j0 j0Var, Function0<o0.j> function0, Continuation<? super C0092a> continuation) {
                super(2, continuation);
                this.f12763b = lVar;
                this.f12764c = j0Var;
                this.f12765d = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0092a(this.f12763b, this.f12764c, this.f12765d, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12762a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    i iVarKc = this.f12763b.kc();
                    C0093a c0093a = new C0093a(this.f12763b, this.f12764c, this.f12765d);
                    this.f12762a = 1;
                    if (iVarKc.wa(c0093a, this) == coroutineSingletons) {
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
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((C0092a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: BringIntoViewResponder.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringIntoView$2$2", f = "BringIntoViewResponder.kt", i = {}, l = {w.f117766z3}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f12769a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f12770b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ Function0<o0.j> f12771c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(l lVar, Function0<o0.j> function0, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f12770b = lVar;
                this.f12771c = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f12770b, this.f12771c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f12769a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    l lVar = this.f12770b;
                    Function0<o0.j> function0 = this.f12771c;
                    this.f12769a = 1;
                    if (androidx.compose.ui.relocation.b.a(lVar, function0, this) == coroutineSingletons) {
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
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(j0 j0Var, Function0<o0.j> function0, Function0<o0.j> function02, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f12759d = j0Var;
            this.f12760e = function0;
            this.f12761f = function02;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = l.this.new a(this.f12759d, this.f12760e, this.f12761f, continuation);
            aVar.f12757b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f12756a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            r0 r0Var = (r0) this.f12757b;
            kotlinx.coroutines.k.f(r0Var, null, null, new C0092a(l.this, this.f12759d, this.f12760e, null), 3, null);
            return kotlinx.coroutines.k.f(r0Var, null, null, new b(l.this, this.f12761f, null), 3, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super m2> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public l(@qd.l i iVar) {
        this.f12753p = iVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j ic(l lVar, j0 j0Var, Function0 function0) {
        o0.j jVarJc = jc(lVar, j0Var, function0);
        if (jVarJc != null) {
            return lVar.f12753p.B8(jVarJc);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final o0.j jc(l lVar, j0 j0Var, Function0<o0.j> function0) {
        o0.j jVarInvoke;
        if (lVar.Lb() && lVar.f12755r) {
            j0 j0VarX = androidx.compose.ui.node.k.x(lVar);
            if (!j0Var.z()) {
                j0Var = null;
            }
            if (j0Var != null && (jVarInvoke = function0.invoke()) != null) {
                return g.c(j0VarX, j0Var, jVarInvoke);
            }
        }
        return null;
    }

    @Override // androidx.compose.ui.node.f0
    public void G(@qd.l j0 j0Var) {
        this.f12755r = true;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return this.f12754q;
    }

    @qd.l
    public final i kc() {
        return this.f12753p;
    }

    public final void lc(@qd.l i iVar) {
        this.f12753p = iVar;
    }

    @Override // androidx.compose.ui.relocation.a
    @m
    public Object n8(@qd.l final j0 j0Var, @qd.l final Function0<o0.j> function0, @qd.l Continuation<? super Unit> continuation) {
        Object objG = s0.g(new a(j0Var, function0, new Function0() { // from class: androidx.compose.foundation.relocation.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return l.ic(this.f12749a, j0Var, function0);
            }
        }, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }
}