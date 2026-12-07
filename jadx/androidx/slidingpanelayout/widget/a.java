package androidx.slidingpanelayout.widget;

import android.app.Activity;
import androidx.window.layout.c;
import androidx.window.layout.o;
import androidx.window.layout.v;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.z1;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FoldingFeatureObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0018B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u000f¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010 ¨\u0006!"}, d2 = {"Landroidx/slidingpanelayout/widget/a;", "", "Landroidx/window/layout/o;", "windowInfoTracker", "Ljava/util/concurrent/Executor;", "executor", "<init>", "(Landroidx/window/layout/o;Ljava/util/concurrent/Executor;)V", "Landroidx/window/layout/v;", "windowLayoutInfo", "Landroidx/window/layout/c;", "d", "(Landroidx/window/layout/v;)Landroidx/window/layout/c;", "Landroidx/slidingpanelayout/widget/a$a;", "onFoldingFeatureChangeListener", "", "f", "(Landroidx/slidingpanelayout/widget/a$a;)V", "Landroid/app/Activity;", "activity", "e", "(Landroid/app/Activity;)V", "g", "()V", "a", "Landroidx/window/layout/o;", "b", "Ljava/util/concurrent/Executor;", "Lkotlinx/coroutines/m2;", "c", "Lkotlinx/coroutines/m2;", "job", "Landroidx/slidingpanelayout/widget/a$a;", "slidingpanelayout_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final o f63190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final Executor f63191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private m2 f63192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @m
    private InterfaceC0603a f63193d;

    /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: FoldingFeatureObserver.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/slidingpanelayout/widget/a$a;", "", "Landroidx/window/layout/c;", "foldingFeature", "", "a", "(Landroidx/window/layout/c;)V", "slidingpanelayout_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public interface InterfaceC0603a {
        void a(@l c cVar);
    }

    /* JADX INFO: compiled from: FoldingFeatureObserver.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 6, 0})
    @DebugMetadata(c = "androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1", f = "FoldingFeatureObserver.kt", i = {}, l = {w.J1}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f63194a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Activity f63196c;

        /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Collect.kt */
        @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0006¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/flow/n$a", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class C0604a implements j<c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f63197a;

            public C0604a(a aVar) {
                this.f63197a = aVar;
            }

            @Override // kotlinx.coroutines.flow.j
            @m
            public Object emit(c cVar, @l Continuation<? super Unit> continuation) {
                Unit unit;
                c cVar2 = cVar;
                InterfaceC0603a interfaceC0603a = this.f63197a.f63193d;
                if (interfaceC0603a == null) {
                    unit = null;
                } else {
                    interfaceC0603a.a(cVar2);
                    unit = Unit.f107790a;
                }
                return unit == CoroutineSingletons.COROUTINE_SUSPENDED ? unit : Unit.f107790a;
            }
        }

        /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J!\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b¸\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lkotlinx/coroutines/flow/i;", "Lkotlinx/coroutines/flow/j;", "collector", "", "collect", "(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$i", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
        public static final class C0605b implements i<c> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ i f63198a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f63199b;

            /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.a$b$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Collect.kt */
            @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001b\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007¸\u0006\u0006"}, d2 = {"kotlinx/coroutines/flow/FlowKt__CollectKt$collect$3", "Lkotlinx/coroutines/flow/j;", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx/coroutines/flow/e0$i$b", "kotlinx-coroutines-core"}, k = 1, mv = {1, 6, 0}, xi = 48)
            public static final class C0606a implements j<v> {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ j f63200a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ a f63201b;

                /* JADX INFO: renamed from: androidx.slidingpanelayout.widget.a$b$b$a$a, reason: collision with other inner class name */
                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "androidx.slidingpanelayout.widget.FoldingFeatureObserver$registerLayoutStateChangeCallback$1$invokeSuspend$$inlined$mapNotNull$1$2", f = "FoldingFeatureObserver.kt", i = {}, l = {138}, m = "emit", n = {}, s = {})
                public static final class C0607a extends ContinuationImpl {

                    /* JADX INFO: renamed from: a, reason: collision with root package name */
                    /* synthetic */ Object f63202a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f63203b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    Object f63204c;

                    public C0607a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @m
                    public final Object invokeSuspend(@l Object obj) {
                        this.f63202a = obj;
                        this.f63203b |= Integer.MIN_VALUE;
                        return C0606a.this.emit(null, this);
                    }
                }

                public C0606a(j jVar, a aVar) {
                    this.f63200a = jVar;
                    this.f63201b = aVar;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.j
                @m
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public Object emit(v vVar, @l Continuation continuation) {
                    C0607a c0607a;
                    if (continuation instanceof C0607a) {
                        c0607a = (C0607a) continuation;
                        int i10 = c0607a.f63203b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c0607a.f63203b = i10 - Integer.MIN_VALUE;
                        } else {
                            c0607a = new C0607a(continuation);
                        }
                    }
                    Object obj = c0607a.f63202a;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                    int i11 = c0607a.f63203b;
                    if (i11 == 0) {
                        ResultKt.n(obj);
                        j jVar = this.f63200a;
                        c cVarD = this.f63201b.d(vVar);
                        if (cVarD != null) {
                            c0607a.f63203b = 1;
                            if (jVar.emit(cVarD, c0607a) == coroutineSingletons) {
                                return coroutineSingletons;
                            }
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.n(obj);
                    }
                    return Unit.f107790a;
                }
            }

            public C0605b(i iVar, a aVar) {
                this.f63198a = iVar;
                this.f63199b = aVar;
            }

            @Override // kotlinx.coroutines.flow.i
            @m
            public Object collect(@l j<? super c> jVar, @l Continuation continuation) {
                Object objCollect = this.f63198a.collect(new C0606a(jVar, this.f63199b), continuation);
                return objCollect == CoroutineSingletons.COROUTINE_SUSPENDED ? objCollect : Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(Activity activity, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f63196c = activity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @l
        public final Continuation<Unit> create(@m Object obj, @l Continuation<?> continuation) {
            return a.this.new b(this.f63196c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f63194a;
            if (i10 == 0) {
                ResultKt.n(obj);
                i iVarG0 = k.g0(new C0605b(a.this.f63190a.f(this.f63196c), a.this));
                C0604a c0604a = new C0604a(a.this);
                this.f63194a = 1;
                if (iVarG0.collect(c0604a, this) == coroutineSingletons) {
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
        @m
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@l r0 r0Var, @m Continuation<? super Unit> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public a(@l o windowInfoTracker, @l Executor executor) {
        Intrinsics.p(windowInfoTracker, "windowInfoTracker");
        Intrinsics.p(executor, "executor");
        this.f63190a = windowInfoTracker;
        this.f63191b = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c d(v vVar) {
        Object next;
        Iterator<T> it = vVar.a().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((androidx.window.layout.a) next) instanceof c) {
                break;
            }
        }
        if (next instanceof c) {
            return (c) next;
        }
        return null;
    }

    public final void e(@l Activity activity) {
        Intrinsics.p(activity, "activity");
        m2 m2Var = this.f63192c;
        if (m2Var != null) {
            m2.a.b(m2Var, null, 1, null);
        }
        this.f63192c = kotlinx.coroutines.k.f(s0.a(z1.c(this.f63191b)), null, null, new b(activity, null), 3, null);
    }

    public final void f(@l InterfaceC0603a onFoldingFeatureChangeListener) {
        Intrinsics.p(onFoldingFeatureChangeListener, "onFoldingFeatureChangeListener");
        this.f63193d = onFoldingFeatureChangeListener;
    }

    public final void g() {
        m2 m2Var = this.f63192c;
        if (m2Var == null) {
            return;
        }
        m2.a.b(m2Var, null, 1, null);
    }
}