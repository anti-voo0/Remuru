package androidx.compose.foundation.draganddrop;

import androidx.activity.compose.q0;
import androidx.compose.foundation.draganddrop.k;
import androidx.compose.foundation.gestures.j5;
import androidx.compose.foundation.gestures.v3;
import androidx.compose.foundation.gestures.w3;
import androidx.compose.runtime.z2;
import androidx.compose.ui.input.pointer.f0;
import androidx.compose.ui.input.pointer.t0;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: AndroidDragAndDropSource.android.kt */
/* JADX INFO: loaded from: classes.dex */
@z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R<\u0010\u000e\u001a'\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004j\u0002`\b¢\u0006\u0002\b\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/draganddrop/k;", "", "<init>", "()V", "Lkotlin/Function2;", "Landroidx/compose/foundation/draganddrop/t;", "Lkotlin/coroutines/Continuation;", "", "Landroidx/compose/foundation/draganddrop/DragAndDropStartDetector;", "Lkotlin/ExtensionFunctionType;", "b", "Lkotlin/jvm/functions/Function2;", "a", "()Lkotlin/jvm/functions/Function2;", "DefaultStartDetector", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final k f8099a = new k();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final Function2<t, Continuation<? super Unit>, Object> f8100b = new a(2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f8101c = 0;

    /* JADX INFO: compiled from: AndroidDragAndDropSource.android.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/foundation/draganddrop/t;", "", "<anonymous>", "(Landroidx/compose/foundation/draganddrop/t;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.foundation.draganddrop.DragAndDropSourceDefaults$DefaultStartDetector$1", f = "AndroidDragAndDropSource.android.kt", i = {}, l = {45}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<t, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f8102a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f8103b;

        /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidDragAndDropSource.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.foundation.draganddrop.DragAndDropSourceDefaults$DefaultStartDetector$1$1", f = "AndroidDragAndDropSource.android.kt", i = {}, l = {46}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0051a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f8104a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f8105b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ t f8106c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ w3 f8107d;

            /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.k$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AndroidDragAndDropSource.android.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "", "<anonymous>", "(Landroidx/compose/ui/input/pointer/c;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "androidx.compose.foundation.draganddrop.DragAndDropSourceDefaults$DefaultStartDetector$1$1$1", f = "AndroidDragAndDropSource.android.kt", i = {0}, l = {48, 50, 62}, m = "invokeSuspend", n = {"$this$awaitEachGesture"}, s = {"L$0"}, v = 1)
            static final class C0052a extends RestrictedSuspendLambda implements Function2<androidx.compose.ui.input.pointer.c, Continuation<? super Unit>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f8108b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                private /* synthetic */ Object f8109c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ r0 f8110d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ w3 f8111e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                final /* synthetic */ t f8112f;

                /* JADX INFO: renamed from: androidx.compose.foundation.draganddrop.k$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AndroidDragAndDropSource.android.kt */
                @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/foundation/gestures/v3;", "Lo0/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/v3;Lo0/g;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.compose.foundation.draganddrop.DragAndDropSourceDefaults$DefaultStartDetector$1$1$1$7", f = "AndroidDragAndDropSource.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0053a extends SuspendLambda implements Function3<v3, o0.g, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f8113a;

                    C0053a(Continuation<? super C0053a> continuation) {
                        super(3, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        if (this.f8113a != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        return Unit.f107790a;
                    }

                    public final Object j(v3 v3Var, long j10, Continuation<? super Unit> continuation) {
                        return new C0053a(3, continuation).invokeSuspend(Unit.f107790a);
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Object r(v3 v3Var, o0.g gVar, Continuation<? super Unit> continuation) {
                        return j(v3Var, gVar.B(), continuation);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0052a(r0 r0Var, w3 w3Var, t tVar, Continuation<? super C0052a> continuation) {
                    super(2, continuation);
                    this.f8110d = r0Var;
                    this.f8111e = w3Var;
                    this.f8112f = tVar;
                }

                public static Unit A(f0 f0Var) {
                    return Unit.f107790a;
                }

                private static final boolean C() {
                    return true;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit D(t tVar, f0 f0Var, f0 f0Var2, o0.g gVar) {
                    tVar.J(f0Var.x());
                    return Unit.f107790a;
                }

                private static final Unit E(f0 f0Var, o0.g gVar) {
                    return Unit.f107790a;
                }

                private static final Unit F() {
                    return Unit.f107790a;
                }

                private static final Unit U(f0 f0Var) {
                    return Unit.f107790a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit V(t tVar, o0.g gVar) {
                    tVar.J(gVar.B());
                    return Unit.f107790a;
                }

                public static Unit j() {
                    return Unit.f107790a;
                }

                public static Unit q(f0 f0Var, o0.g gVar) {
                    return Unit.f107790a;
                }

                public static /* synthetic */ boolean z() {
                    return true;
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
                public final Object invoke(androidx.compose.ui.input.pointer.c cVar, Continuation<? super Unit> continuation) {
                    return ((C0052a) create(cVar, continuation)).invokeSuspend(Unit.f107790a);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C0052a c0052a = new C0052a(this.f8110d, this.f8111e, this.f8112f, continuation);
                    c0052a.f8109c = obj;
                    return c0052a;
                }

                /* JADX WARN: Code restructure failed: missing block: B:19:0x007a, code lost:
                
                    if (androidx.compose.foundation.gestures.x1.s0(r5, r6, r7, null, r9, r10, r11, r12, r14) == r0) goto L23;
                 */
                /* JADX WARN: Code restructure failed: missing block: B:22:0x0098, code lost:
                
                    if (androidx.compose.foundation.gestures.j5.t(r5, r6, r7, null, r9, r10, null, r14) == r0) goto L23;
                 */
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invokeSuspend(Object obj) {
                    androidx.compose.ui.input.pointer.c cVar;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f8108b;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        cVar = (androidx.compose.ui.input.pointer.c) this.f8109c;
                        androidx.compose.ui.input.pointer.u uVar = androidx.compose.ui.input.pointer.u.Initial;
                        this.f8109c = cVar;
                        this.f8108b = 1;
                        obj = j5.d(cVar, false, uVar, this);
                        if (obj != coroutineSingletons) {
                        }
                        return coroutineSingletons;
                    }
                    if (i10 != 1) {
                        if (i10 != 2 && i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                        return Unit.f107790a;
                    }
                    cVar = (androidx.compose.ui.input.pointer.c) this.f8109c;
                    ResultKt.n(obj);
                    androidx.compose.ui.input.pointer.c cVar2 = cVar;
                    f0 f0Var = (f0) obj;
                    int iG = f0Var.G();
                    t0.f33964b.getClass();
                    if (iG == t0.f33967e) {
                        q0 q0Var = new q0();
                        final t tVar = this.f8112f;
                        Function3 function3 = new Function3() { // from class: androidx.compose.foundation.draganddrop.f
                            @Override // kotlin.jvm.functions.Function3
                            public final Object r(Object obj2, Object obj3, Object obj4) {
                                return k.a.C0051a.C0052a.D(tVar, (f0) obj2, (f0) obj3, (o0.g) obj4);
                            }
                        };
                        g gVar = new g();
                        h hVar = new h();
                        i iVar = new i();
                        this.f8109c = null;
                        this.f8108b = 2;
                    } else {
                        r0 r0Var = this.f8110d;
                        w3 w3Var = this.f8111e;
                        final t tVar2 = this.f8112f;
                        Function1 function1 = new Function1() { // from class: androidx.compose.foundation.draganddrop.j
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return k.a.C0051a.C0052a.V(tVar2, (o0.g) obj2);
                            }
                        };
                        C0053a c0053a = new C0053a(3, null);
                        this.f8109c = null;
                        this.f8108b = 3;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0051a(t tVar, w3 w3Var, Continuation<? super C0051a> continuation) {
                super(2, continuation);
                this.f8106c = tVar;
                this.f8107d = w3Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0051a c0051a = new C0051a(this.f8106c, this.f8107d, continuation);
                c0051a.f8105b = obj;
                return c0051a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f8104a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    r0 r0Var = (r0) this.f8105b;
                    t tVar = this.f8106c;
                    C0052a c0052a = new C0052a(r0Var, this.f8107d, tVar, null);
                    this.f8104a = 1;
                    if (androidx.compose.foundation.gestures.z2.e(tVar, c0052a, this) == coroutineSingletons) {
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
                return ((C0051a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(2, continuation);
            aVar.f8103b = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f8102a;
            if (i10 == 0) {
                ResultKt.n(obj);
                t tVar = (t) this.f8103b;
                C0051a c0051a = new C0051a(tVar, new w3(tVar), null);
                this.f8102a = 1;
                if (s0.g(c0051a, this) == coroutineSingletons) {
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
        public final Object invoke(t tVar, Continuation<? super Unit> continuation) {
            return ((a) create(tVar, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    private k() {
    }

    @qd.l
    public final Function2<t, Continuation<? super Unit>, Object> a() {
        return f8100b;
    }
}