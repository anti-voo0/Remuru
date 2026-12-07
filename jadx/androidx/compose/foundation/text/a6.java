package androidx.compose.foundation.text;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LongPressTextDragObserver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0080@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001c\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0082@¢\u0006\u0004\b\u0007\u0010\u0005¨\u0006\b"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "Landroidx/compose/foundation/text/r6;", "observer", "", "g", "(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "m", "h", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class a6 {

    /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Lkotlinx/coroutines/m2;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Lkotlinx/coroutines/m2;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super kotlinx.coroutines.m2>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f13102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f13103b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.input.pointer.n0 f13104c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ r6 f13105d;

        /* JADX INFO: renamed from: androidx.compose.foundation.text.a6$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$1", f = "LongPressTextDragObserver.kt", i = {}, l = {67}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0100a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13106a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f13107b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r6 f13108c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0100a(androidx.compose.ui.input.pointer.n0 n0Var, r6 r6Var, Continuation<? super C0100a> continuation) {
                super(2, continuation);
                this.f13107b = n0Var;
                this.f13108c = r6Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0100a(this.f13107b, this.f13108c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13106a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f13107b;
                    r6 r6Var = this.f13108c;
                    this.f13106a = 1;
                    if (a6.m(n0Var, r6Var, this) == coroutineSingletons) {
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
                return ((C0100a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectDownAndDragGesturesWithObserver$2$2", f = "LongPressTextDragObserver.kt", i = {}, l = {org.objectweb.asm.d0.f117360p}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f13109a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.compose.ui.input.pointer.n0 f13110b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ r6 f13111c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(androidx.compose.ui.input.pointer.n0 n0Var, r6 r6Var, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f13110b = n0Var;
                this.f13111c = r6Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f13110b, this.f13111c, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f13109a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.n0 n0Var = this.f13110b;
                    r6 r6Var = this.f13111c;
                    this.f13109a = 1;
                    if (a6.h(n0Var, r6Var, this) == coroutineSingletons) {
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
                return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.compose.ui.input.pointer.n0 n0Var, r6 r6Var, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f13104c = n0Var;
            this.f13105d = r6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f13104c, this.f13105d, continuation);
            aVar.f13103b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.f13102a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            kotlinx.coroutines.r0 r0Var = (kotlinx.coroutines.r0) this.f13103b;
            kotlinx.coroutines.t0 t0Var = kotlinx.coroutines.t0.UNDISPATCHED;
            kotlinx.coroutines.k.f(r0Var, null, t0Var, new C0100a(this.f13104c, this.f13105d, null), 1, null);
            return kotlinx.coroutines.k.f(r0Var, null, t0Var, new b(this.f13104c, this.f13105d, null), 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super kotlinx.coroutines.m2> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: LongPressTextDragObserver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2", f = "LongPressTextDragObserver.kt", i = {0, 1, 1}, l = {77, org.objectweb.asm.w.f117734t1}, m = "invokeSuspend", n = {"$this$awaitEachGesture", "$this$awaitEachGesture", "down"}, s = {"L$0", "L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nLongPressTextDragObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,96:1\n103#2:97\n35#2,5:98\n104#2:103\n*S KotlinDebug\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n*L\n82#1:97\n82#1:98,5\n82#1:103\n*E\n"})
    static final class b extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f13112b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f13113c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f13114d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ r6 f13115e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(r6 r6Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f13115e = r6Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f13115e, continuation);
            bVar.f13114d = obj;
            return bVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x005b, code lost:
        
            if (r14 != r0) goto L18;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005b -> B:18:0x005e). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            b bVar;
            androidx.compose.ui.input.pointer.c cVar;
            androidx.compose.ui.input.pointer.c cVar2;
            androidx.compose.ui.input.pointer.f0 f0Var;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f13113c;
            if (i10 == 0) {
                ResultKt.n(obj);
                androidx.compose.ui.input.pointer.c cVar3 = (androidx.compose.ui.input.pointer.c) this.f13114d;
                this.f13114d = cVar3;
                this.f13113c = 1;
                bVar = this;
                obj = androidx.compose.foundation.gestures.j5.f(cVar3, false, null, bVar, 2, null);
                if (obj != coroutineSingletons) {
                    cVar = cVar3;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f0Var = (androidx.compose.ui.input.pointer.f0) this.f13112b;
                cVar2 = (androidx.compose.ui.input.pointer.c) this.f13114d;
                ResultKt.n(obj);
                bVar = this;
                List<androidx.compose.ui.input.pointer.f0> listE = ((androidx.compose.ui.input.pointer.s) obj).e();
                int size = listE.size();
                for (int i11 = 0; i11 < size; i11++) {
                    androidx.compose.ui.input.pointer.f0 f0Var2 = listE.get(i11);
                    if (androidx.compose.ui.input.pointer.e0.d(f0Var2.u(), f0Var.u()) && f0Var2.z()) {
                        bVar.f13114d = cVar2;
                        bVar.f13112b = f0Var;
                        bVar.f13113c = 2;
                        obj = androidx.compose.ui.input.pointer.c.x1(cVar2, null, this, 1, null);
                    }
                }
                bVar.f13115e.d();
                return Unit.f107790a;
            }
            cVar = (androidx.compose.ui.input.pointer.c) this.f13114d;
            ResultKt.n(obj);
            bVar = this;
            androidx.compose.ui.input.pointer.f0 f0Var3 = (androidx.compose.ui.input.pointer.f0) obj;
            bVar.f13115e.a(f0Var3.x());
            cVar2 = cVar;
            f0Var = f0Var3;
            bVar.f13114d = cVar2;
            bVar.f13112b = f0Var;
            bVar.f13113c = 2;
            obj = androidx.compose.ui.input.pointer.c.x1(cVar2, null, this, 1, null);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
            return ((b) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public static Unit b(r6 r6Var) {
        r6Var.onCancel();
        return Unit.f107790a;
    }

    public static Unit d(r6 r6Var) {
        r6Var.onStop();
        return Unit.f107790a;
    }

    @qd.m
    public static final Object g(@qd.l androidx.compose.ui.input.pointer.n0 n0Var, @qd.l r6 r6Var, @qd.l Continuation<? super Unit> continuation) {
        Object objG = kotlinx.coroutines.s0.g(new a(n0Var, r6Var, null), continuation);
        return objG == CoroutineSingletons.COROUTINE_SUSPENDED ? objG : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object h(androidx.compose.ui.input.pointer.n0 n0Var, final r6 r6Var, Continuation<? super Unit> continuation) {
        Object objK = androidx.compose.foundation.gestures.x1.K(n0Var, new Function1() { // from class: androidx.compose.foundation.text.w5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return a6.i(r6Var, (o0.g) obj);
            }
        }, new Function0() { // from class: androidx.compose.foundation.text.x5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r6Var.onStop();
                return Unit.f107790a;
            }
        }, new Function0() { // from class: androidx.compose.foundation.text.y5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                r6Var.onCancel();
                return Unit.f107790a;
            }
        }, new Function2() { // from class: androidx.compose.foundation.text.z5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return a6.l(r6Var, (androidx.compose.ui.input.pointer.f0) obj, (o0.g) obj2);
            }
        }, continuation);
        return objK == CoroutineSingletons.COROUTINE_SUSPENDED ? objK : Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i(r6 r6Var, o0.g gVar) {
        r6Var.c(gVar.B(), androidx.compose.foundation.text.selection.c1.f15314a.m());
        return Unit.f107790a;
    }

    private static final Unit j(r6 r6Var) {
        r6Var.onStop();
        return Unit.f107790a;
    }

    private static final Unit k(r6 r6Var) {
        r6Var.onCancel();
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l(r6 r6Var, androidx.compose.ui.input.pointer.f0 f0Var, o0.g gVar) {
        r6Var.b(gVar.B());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object m(androidx.compose.ui.input.pointer.n0 n0Var, r6 r6Var, Continuation<? super Unit> continuation) {
        Object objE = androidx.compose.foundation.gestures.z2.e(n0Var, new b(r6Var, null), continuation);
        return objE == CoroutineSingletons.COROUTINE_SUSPENDED ? objE : Unit.f107790a;
    }
}