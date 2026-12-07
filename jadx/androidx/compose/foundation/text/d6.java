package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PointerMoveDetector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a2\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0080@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "Landroidx/compose/ui/input/pointer/u;", "pointerEventPass", "Lkotlin/Function1;", "Lo0/g;", "", "onMove", "a", "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/ui/input/pointer/u;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class d6 {

    /* JADX INFO: compiled from: PointerMoveDetector.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2", f = "PointerMoveDetector.kt", i = {}, l = {41}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nPointerMoveDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerMoveDetector.kt\nandroidx/compose/foundation/text/PointerMoveDetectorKt$detectMoves$2\n+ 2 CoroutineScope.kt\nkotlinx/coroutines/CoroutineScopeKt\n*L\n1#1,61:1\n326#2:62\n*S KotlinDebug\n*F\n+ 1 PointerMoveDetector.kt\nandroidx/compose/foundation/text/PointerMoveDetectorKt$detectMoves$2\n*L\n40#1:62\n*E\n"})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.n0 f13478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.u f13479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<o0.g, Unit> f13480d;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.d6$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PointerMoveDetector.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.PointerMoveDetectorKt$detectMoves$2$1", f = "PointerMoveDetector.kt", i = {0, 0}, l = {44}, m = "invokeSuspend", n = {"$this$awaitPointerEventScope", "previousPosition"}, s = {"L$0", "L$1"}, v = 1)
        @SourceDebugExtension({"SMAP\nPointerMoveDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PointerMoveDetector.kt\nandroidx/compose/foundation/text/PointerMoveDetectorKt$detectMoves$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n"})
        static final class C0104a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f13481b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f13482c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private /* synthetic */ Object f13483d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ CoroutineContext f13484e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.u f13485f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            final /* synthetic */ Function1<o0.g, Unit> f13486g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0104a(CoroutineContext coroutineContext, androidx.compose.ui.input.pointer.u uVar, Function1<? super o0.g, Unit> function1, Continuation<? super C0104a> continuation) {
                super(2, continuation);
                this.f13484e = coroutineContext;
                this.f13485f = uVar;
                this.f13486g = function1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0104a c0104a = new C0104a(this.f13484e, this.f13485f, this.f13486g, continuation);
                c0104a.f13483d = obj;
                return c0104a;
            }

            /* JADX WARN: Path cross not found for [B:17:0x0053, B:22:0x0060], limit reached: 27 */
            /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0096  */
            /* JADX WARN: Type inference failed for: r8v15, types: [T, o0.g] */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x003e -> B:14:0x0041). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                Ref.ObjectRef objectRef;
                androidx.compose.ui.input.pointer.c cVar;
                o0.g gVarD;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13482c;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.c cVar2 = (androidx.compose.ui.input.pointer.c) this.f13483d;
                    objectRef = new Ref.ObjectRef();
                    cVar = cVar2;
                    if (kotlinx.coroutines.o2.D(this.f13484e)) {
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    objectRef = (Ref.ObjectRef) this.f13481b;
                    cVar = (androidx.compose.ui.input.pointer.c) this.f13483d;
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.s sVar = (androidx.compose.ui.input.pointer.s) obj;
                    int iJ = sVar.j();
                    androidx.compose.ui.input.pointer.w.f33972b.getClass();
                    if (iJ != androidx.compose.ui.input.pointer.w.f33976f || iJ == androidx.compose.ui.input.pointer.w.f33977g || iJ == androidx.compose.ui.input.pointer.w.f33978h) {
                        gVarD = o0.g.d(((androidx.compose.ui.input.pointer.f0) CollectionsKt.G2(sVar.e())).x());
                        if (o0.g.k(gVarD.B(), objectRef.f108336a)) {
                            gVarD = null;
                        }
                        if (gVarD != null) {
                            Function1<o0.g, Unit> function1 = this.f13486g;
                            long jB = gVarD.B();
                            objectRef.f108336a = o0.g.d(jB);
                            function1.invoke(o0.g.d(jB));
                        }
                    }
                    if (kotlinx.coroutines.o2.D(this.f13484e)) {
                        androidx.compose.ui.input.pointer.u uVar = this.f13485f;
                        this.f13483d = cVar;
                        this.f13481b = objectRef;
                        this.f13482c = 1;
                        obj = cVar.W8(uVar, this);
                        if (obj == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        androidx.compose.ui.input.pointer.s sVar2 = (androidx.compose.ui.input.pointer.s) obj;
                        int iJ2 = sVar2.j();
                        androidx.compose.ui.input.pointer.w.f33972b.getClass();
                        if (iJ2 != androidx.compose.ui.input.pointer.w.f33976f) {
                        }
                        gVarD = o0.g.d(((androidx.compose.ui.input.pointer.f0) CollectionsKt.G2(sVar2.e())).x());
                        if (o0.g.k(gVarD.B(), objectRef.f108336a)) {
                        }
                        if (gVarD != null) {
                        }
                        if (kotlinx.coroutines.o2.D(this.f13484e)) {
                            return Unit.f107790a;
                        }
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                return ((C0104a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(androidx.compose.ui.input.pointer.n0 n0Var, androidx.compose.ui.input.pointer.u uVar, Function1<? super o0.g, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13478b = n0Var;
            this.f13479c = uVar;
            this.f13480d = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f13478b, this.f13479c, this.f13480d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13477a;
            if (i10 == 0) {
                ResultKt.n(obj);
                CoroutineContext context = getContext();
                androidx.compose.ui.input.pointer.n0 n0Var = this.f13478b;
                C0104a c0104a = new C0104a(context, this.f13479c, this.f13480d, null);
                this.f13477a = 1;
                if (n0Var.T6(c0104a, this) == coroutineSingletons) {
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
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    @qd.m
    public static final Object a(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l androidx.compose.ui.input.pointer.u uVar, @qd.l Function1<? super o0.g, Unit> function1, @qd.l Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.s0.g(new a(n0Var, uVar, function1, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    public static /* synthetic */ Object b(androidx.compose.ui.input.pointer.n0 n0Var, androidx.compose.ui.input.pointer.u uVar, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            uVar = androidx.compose.ui.input.pointer.u.Initial;
        }
        return a(n0Var, uVar, function1, continuation);
    }
}