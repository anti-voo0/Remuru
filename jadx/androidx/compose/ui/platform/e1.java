package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.t8;
import androidx.compose.ui.m0;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@a9
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0003\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJA\u0010\u0013\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2'\u0010\u0012\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\r¢\u0006\u0002\b\u0011H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R+\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00028B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\n¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/platform/e1;", "", "Landroidx/compose/ui/platform/d3;", "initialInterceptor", "parent", "<init>", "(Landroidx/compose/ui/platform/d3;Landroidx/compose/ui/platform/e1;)V", "interceptor", "", "e", "(Landroidx/compose/ui/platform/d3;)V", "Landroidx/compose/ui/node/z1;", "owner", "Lkotlin/Function2;", "Landroidx/compose/ui/platform/i3;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "session", "d", "(Landroidx/compose/ui/node/z1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/ui/platform/e1;", "<set-?>", "b", "Landroidx/compose/runtime/e5;", "()Landroidx/compose/ui/platform/d3;", "c", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatformTextInputModifierNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/ChainedPlatformTextInputInterceptor\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,252:1\n85#2:253\n117#2,2:254\n*S KotlinDebug\n*F\n+ 1 PlatformTextInputModifierNode.kt\nandroidx/compose/ui/platform/ChainedPlatformTextInputInterceptor\n*L\n200#1:253\n200#1:254,2\n*E\n"})
final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final e1 f35231a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f35232b;

    /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor", f = "PlatformTextInputModifierNode.kt", i = {}, l = {219}, m = "textInputSession", n = {}, s = {}, v = 1)
    static final class a extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f35233a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f35235c;

        a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f35233a = obj;
            this.f35235c |= Integer.MIN_VALUE;
            return e1.this.d(null, null, this);
        }
    }

    /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/platform/i3;", "", "<anonymous>", "(Landroidx/compose/ui/platform/i3;)Ljava/lang/Void;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2", f = "PlatformTextInputModifierNode.kt", i = {}, l = {248}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class b extends SuspendLambda implements Function2<i3, Continuation<?>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f35236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private /* synthetic */ Object f35237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<i3, Continuation<?>, Object> f35238c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e1 f35239d;

        /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"androidx/compose/ui/platform/e1$b$a", "Landroidx/compose/ui/platform/i3;", "Landroidx/compose/ui/platform/e3;", "request", "", "a", "(Landroidx/compose/ui/platform/e3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/View;", "getView", "()Landroid/view/View;", "view", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a implements i3 {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final /* synthetic */ i3 f35240a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i3 f35241b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ AtomicReference<m0.a<Unit>> f35242c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ e1 f35243d;

            /* JADX INFO: renamed from: androidx.compose.ui.platform.e1$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1", f = "PlatformTextInputModifierNode.kt", i = {}, l = {230}, m = "startInputMethod", n = {}, s = {}, v = 1)
            static final class C0265a extends ContinuationImpl {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                /* synthetic */ Object f35244a;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                int f35246c;

                C0265a(Continuation<? super C0265a> continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.f35244a = obj;
                    this.f35246c |= Integer.MIN_VALUE;
                    return a.this.a(null, this);
                }
            }

            /* JADX INFO: renamed from: androidx.compose.ui.platform.e1$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/r0;", "it", "", "d", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 1, 0})
            static final class C0266b extends Lambda implements Function1<kotlinx.coroutines.r0, Unit> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static final C0266b f35247b = new C0266b(1);

                C0266b() {
                    super(1);
                }

                public final void d(kotlinx.coroutines.r0 r0Var) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(kotlinx.coroutines.r0 r0Var) {
                    return Unit.f107790a;
                }
            }

            /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
            @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", ""}, k = 3, mv = {2, 1, 0}, xi = 48)
            @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3", f = "PlatformTextInputModifierNode.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            static final class c extends SuspendLambda implements Function2<Unit, Continuation<?>, Object> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                int f35248a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ e1 f35249b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                final /* synthetic */ e3 f35250c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ i3 f35251d;

                /* JADX INFO: renamed from: androidx.compose.ui.platform.e1$b$a$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
                @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/compose/ui/platform/d3;", "d", "()Landroidx/compose/ui/platform/d3;"}, k = 3, mv = {2, 1, 0})
                static final class C0267a extends Lambda implements Function0<d3> {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ e1 f35252b;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0267a(e1 e1Var) {
                        super(0);
                        this.f35252b = e1Var;
                    }

                    public final d3 d() {
                        return this.f35252b.b();
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public d3 invoke() {
                        return this.f35252b.b();
                    }
                }

                /* JADX INFO: renamed from: androidx.compose.ui.platform.e1$b$a$c$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PlatformTextInputModifierNode.kt */
                @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/platform/d3;", "interceptor", "", "<anonymous>", "(Landroidx/compose/ui/platform/d3;)V"}, k = 3, mv = {2, 1, 0})
                @DebugMetadata(c = "androidx.compose.ui.platform.ChainedPlatformTextInputInterceptor$textInputSession$2$scope$1$startInputMethod$3$2", f = "PlatformTextInputModifierNode.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {}, v = 1)
                static final class C0268b extends SuspendLambda implements Function2<d3, Continuation<? super Unit>, Object> {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    int f35253a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    /* synthetic */ Object f35254b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ e3 f35255c;

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    final /* synthetic */ i3 f35256d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0268b(e3 e3Var, i3 i3Var, Continuation<? super C0268b> continuation) {
                        super(2, continuation);
                        this.f35255c = e3Var;
                        this.f35256d = i3Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        C0268b c0268b = new C0268b(this.f35255c, this.f35256d, continuation);
                        c0268b.f35254b = obj;
                        return c0268b;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        int i10 = this.f35253a;
                        if (i10 == 0) {
                            ResultKt.n(obj);
                            d3 d3Var = (d3) this.f35254b;
                            e3 e3Var = this.f35255c;
                            i3 i3Var = this.f35256d;
                            this.f35253a = 1;
                            if (d3Var.a(e3Var, i3Var, this) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.n(obj);
                        }
                        throw new KotlinNothingValueException();
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                    public final Object invoke(d3 d3Var, Continuation<? super Unit> continuation) {
                        return ((C0268b) create(d3Var, continuation)).invokeSuspend(Unit.f107790a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(e1 e1Var, e3 e3Var, i3 i3Var, Continuation<? super c> continuation) {
                    super(2, continuation);
                    this.f35249b = e1Var;
                    this.f35250c = e3Var;
                    this.f35251d = i3Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new c(this.f35249b, this.f35250c, this.f35251d, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i10 = this.f35248a;
                    if (i10 == 0) {
                        ResultKt.n(obj);
                        kotlinx.coroutines.flow.i iVarZ = t8.z(new C0267a(this.f35249b));
                        C0268b c0268b = new C0268b(this.f35250c, this.f35251d, null);
                        this.f35248a = 1;
                        if (kotlinx.coroutines.flow.k.A(iVarZ, c0268b, this) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i10 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    throw new IllegalStateException("Interceptors flow should never terminate.");
                }

                @Override // kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
                public final Object invoke(Unit unit, Continuation<?> continuation) {
                    return ((c) create(unit, continuation)).invokeSuspend(Unit.f107790a);
                }
            }

            a(i3 i3Var, AtomicReference<m0.a<Unit>> atomicReference, e1 e1Var) {
                this.f35241b = i3Var;
                this.f35242c = atomicReference;
                this.f35243d = e1Var;
                this.f35240a = i3Var;
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
            @Override // androidx.compose.ui.platform.h3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public Object a(e3 e3Var, Continuation<?> continuation) {
                C0265a c0265a;
                if (continuation instanceof C0265a) {
                    c0265a = (C0265a) continuation;
                    int i10 = c0265a.f35246c;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0265a.f35246c = i10 - Integer.MIN_VALUE;
                    } else {
                        c0265a = new C0265a(continuation);
                    }
                }
                Object obj = c0265a.f35244a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = c0265a.f35246c;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    AtomicReference<m0.a<Unit>> atomicReference = this.f35242c;
                    C0266b c0266b = C0266b.f35247b;
                    c cVar = new c(this.f35243d, e3Var, this.f35241b, null);
                    c0265a.f35246c = 1;
                    if (androidx.compose.ui.m0.j(atomicReference, c0266b, cVar, c0265a) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                throw new KotlinNothingValueException();
            }

            @Override // kotlinx.coroutines.r0
            public CoroutineContext getCoroutineContext() {
                return this.f35240a.getCoroutineContext();
            }

            @Override // androidx.compose.ui.platform.h3
            public View getView() {
                return this.f35240a.getView();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super i3, ? super Continuation<?>, ? extends Object> function2, e1 e1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f35238c = function2;
            this.f35239d = e1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f35238c, this.f35239d, continuation);
            bVar.f35237b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f35236a;
            if (i10 == 0) {
                ResultKt.n(obj);
                a aVar = new a((i3) this.f35237b, androidx.compose.ui.m0.b(), this.f35239d);
                Function2<i3, Continuation<?>, Object> function2 = this.f35238c;
                this.f35236a = 1;
                if (function2.invoke(aVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(i3 i3Var, Continuation<?> continuation) {
            return ((b) create(i3Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public e1(@qd.l d3 d3Var, @qd.m e1 e1Var) {
        this.f35231a = e1Var;
        this.f35232b = t8.l(d3Var, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final d3 b() {
        return (d3) this.f35232b.getValue();
    }

    private final void c(d3 d3Var) {
        this.f35232b.setValue(d3Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @qd.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(@qd.l androidx.compose.ui.node.z1 z1Var, @qd.l Function2<? super i3, ? super Continuation<?>, ? extends Object> function2, @qd.l Continuation<?> continuation) {
        a aVar;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i10 = aVar.f35235c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f35235c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(continuation);
            }
        }
        Object obj = aVar.f35233a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = aVar.f35235c;
        if (i11 == 0) {
            ResultKt.n(obj);
            e1 e1Var = this.f35231a;
            b bVar = new b(function2, this, null);
            aVar.f35235c = 1;
            if (g3.d(z1Var, e1Var, bVar, aVar) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
        }
        throw new KotlinNothingValueException();
    }

    public final void e(@qd.l d3 d3Var) {
        c(d3Var);
    }
}