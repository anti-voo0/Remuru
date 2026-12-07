package androidx.compose.ui.platform;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidUiDispatcher.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u00016\b\u0007\u0018\u0000 @2\u00020\u0001:\u0001\u001cB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0016\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001c\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00120*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001c\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00120*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010,R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00105\u001a\u0002008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00102R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0017\u0010?\u001a\u00020:8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>¨\u0006A"}, d2 = {"Landroidx/compose/ui/platform/k0;", "Lkotlinx/coroutines/m0;", "Landroid/view/Choreographer;", "choreographer", "Landroid/os/Handler;", "handler", "<init>", "(Landroid/view/Choreographer;Landroid/os/Handler;)V", "Ljava/lang/Runnable;", "F1", "()Ljava/lang/Runnable;", "", "J1", "()V", "", "frameTimeNanos", "I1", "(J)V", "Landroid/view/Choreographer$FrameCallback;", "callback", "K1", "(Landroid/view/Choreographer$FrameCallback;)V", "N1", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "q0", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "c", "Landroid/view/Choreographer;", "y1", "()Landroid/view/Choreographer;", "d", "Landroid/os/Handler;", "", "e", "Ljava/lang/Object;", "lock", "Lkotlin/collections/ArrayDeque;", "f", "Lkotlin/collections/ArrayDeque;", "toRunTrampolined", "", "g", "Ljava/util/List;", "toRunOnFrame", "h", "spareToRunOnFrame", "", "i", "Z", "scheduledTrampolineDispatch", "j", "scheduledFrameDispatch", "androidx/compose/ui/platform/k0$d", "k", "Landroidx/compose/ui/platform/k0$d;", "dispatchCallback", "Landroidx/compose/runtime/a4;", "l", "Landroidx/compose/runtime/a4;", "B1", "()Landroidx/compose/runtime/a4;", "frameClock", "m", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nAndroidUiDispatcher.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n*L\n1#1,193:1\n32#2:194\n32#2:195\n32#2:196\n32#2:197\n32#2:198\n32#2:199\n*S KotlinDebug\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher\n*L\n73#1:194\n87#1:195\n98#1:196\n114#1:197\n124#1:198\n134#1:199\n*E\n"})
public final class k0 extends kotlinx.coroutines.m0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f35398n = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Choreographer f35401c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Handler f35402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final Object f35403e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final ArrayDeque<Runnable> f35404f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private List<Choreographer.FrameCallback> f35405g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private List<Choreographer.FrameCallback> f35406h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f35407i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f35408j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final d f35409k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.a4 f35410l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    public static final c f35397m = new c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private static final Lazy<CoroutineContext> f35399o = LazyKt.c(a.f35411b);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private static final ThreadLocal<CoroutineContext> f35400p = new b();

    /* JADX INFO: compiled from: AndroidUiDispatcher.android.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/coroutines/CoroutineContext;", "d", "()Lkotlin/coroutines/CoroutineContext;"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function0<CoroutineContext> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f35411b = new a(0);

        /* JADX INFO: renamed from: androidx.compose.ui.platform.k0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AndroidUiDispatcher.android.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroid/view/Choreographer;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroid/view/Choreographer;"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "androidx.compose.ui.platform.AndroidUiDispatcher$Companion$Main$2$dispatcher$1", f = "AndroidUiDispatcher.android.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
        static final class C0270a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Choreographer>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f35412a;

            C0270a(Continuation<? super C0270a> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0270a(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                if (this.f35412a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return Choreographer.getInstance();
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Choreographer> continuation) {
                return ((C0270a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final CoroutineContext invoke() {
            k0 k0Var = new k0(l0.b() ? Choreographer.getInstance() : (Choreographer) kotlinx.coroutines.i.f(kotlinx.coroutines.j1.e(), new C0270a(2, null)), androidx.core.os.k.a(Looper.getMainLooper()), null);
            return CoroutineContext.Element.DefaultImpls.d(k0Var, k0Var.B1());
        }
    }

    /* JADX INFO: compiled from: AndroidUiDispatcher.android.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/platform/k0$b", "Ljava/lang/ThreadLocal;", "Lkotlin/coroutines/CoroutineContext;", "a", "()Lkotlin/coroutines/CoroutineContext;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidUiDispatcher.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher$Companion$currentThread$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,193:1\n1#2:194\n*E\n"})
    public static final class b extends ThreadLocal<CoroutineContext> {
        b() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public CoroutineContext initialValue() {
            Choreographer choreographer = Choreographer.getInstance();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                throw new IllegalStateException("no Looper on this thread");
            }
            k0 k0Var = new k0(choreographer, androidx.core.os.k.a(looperMyLooper), null);
            return CoroutineContext.Element.DefaultImpls.d(k0Var, k0Var.B1());
        }
    }

    /* JADX INFO: compiled from: AndroidUiDispatcher.android.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/platform/k0$c;", "", "<init>", "()V", "Lkotlin/coroutines/CoroutineContext;", "Main$delegate", "Lkotlin/Lazy;", "b", "()Lkotlin/coroutines/CoroutineContext;", "Main", "a", "CurrentThread", "Ljava/lang/ThreadLocal;", "currentThread", "Ljava/lang/ThreadLocal;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        @qd.l
        public final CoroutineContext a() {
            if (l0.b()) {
                return b();
            }
            CoroutineContext coroutineContext = (CoroutineContext) k0.f35400p.get();
            if (coroutineContext != null) {
                return coroutineContext;
            }
            throw new IllegalStateException("no AndroidUiDispatcher for this thread");
        }

        @qd.l
        public final CoroutineContext b() {
            return (CoroutineContext) k0.f35399o.getValue();
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AndroidUiDispatcher.android.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"androidx/compose/ui/platform/k0$d", "Landroid/view/Choreographer$FrameCallback;", "Ljava/lang/Runnable;", "", "run", "()V", "", "frameTimeNanos", "doFrame", "(J)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAndroidUiDispatcher.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1\n+ 2 Synchronization.android.kt\nandroidx/compose/ui/platform/Synchronization_androidKt\n*L\n1#1,193:1\n32#2:194\n*S KotlinDebug\n*F\n+ 1 AndroidUiDispatcher.android.kt\nandroidx/compose/ui/platform/AndroidUiDispatcher$dispatchCallback$1\n*L\n58#1:194\n*E\n"})
    public static final class d implements Choreographer.FrameCallback, Runnable {
        d() {
        }

        @Override // android.view.Choreographer.FrameCallback
        public void doFrame(long j10) {
            k0.this.f35402d.removeCallbacks(this);
            k0.this.J1();
            k0.this.I1(j10);
        }

        @Override // java.lang.Runnable
        public void run() {
            k0.this.J1();
            Object obj = k0.this.f35403e;
            k0 k0Var = k0.this;
            synchronized (obj) {
                try {
                    if (k0Var.f35405g.isEmpty()) {
                        k0Var.y1().removeFrameCallback(this);
                        k0Var.f35408j = false;
                    }
                    Unit unit = Unit.f107790a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public /* synthetic */ k0(Choreographer choreographer, Handler handler, DefaultConstructorMarker defaultConstructorMarker) {
        this(choreographer, handler);
    }

    private final Runnable F1() {
        Runnable runnableF;
        synchronized (this.f35403e) {
            runnableF = this.f35404f.F();
        }
        return runnableF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I1(long j10) {
        synchronized (this.f35403e) {
            if (this.f35408j) {
                this.f35408j = false;
                List<Choreographer.FrameCallback> list = this.f35405g;
                this.f35405g = this.f35406h;
                this.f35406h = list;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    list.get(i10).doFrame(j10);
                }
                list.clear();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J1() {
        boolean z10;
        do {
            Runnable runnableF1 = F1();
            while (runnableF1 != null) {
                runnableF1.run();
                runnableF1 = F1();
            }
            synchronized (this.f35403e) {
                if (this.f35404f.isEmpty()) {
                    z10 = false;
                    this.f35407i = false;
                } else {
                    z10 = true;
                }
            }
        } while (z10);
    }

    @qd.l
    public final androidx.compose.runtime.a4 B1() {
        return this.f35410l;
    }

    public final void K1(@qd.l Choreographer.FrameCallback frameCallback) {
        synchronized (this.f35403e) {
            try {
                this.f35405g.add(frameCallback);
                if (!this.f35408j) {
                    this.f35408j = true;
                    this.f35401c.postFrameCallback(this.f35409k);
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void N1(@qd.l Choreographer.FrameCallback frameCallback) {
        synchronized (this.f35403e) {
            this.f35405g.remove(frameCallback);
        }
    }

    @Override // kotlinx.coroutines.m0
    public void q0(@qd.l CoroutineContext coroutineContext, @qd.l Runnable runnable) {
        synchronized (this.f35403e) {
            try {
                this.f35404f.addLast(runnable);
                if (!this.f35407i) {
                    this.f35407i = true;
                    this.f35402d.post(this.f35409k);
                    if (!this.f35408j) {
                        this.f35408j = true;
                        this.f35401c.postFrameCallback(this.f35409k);
                    }
                }
                Unit unit = Unit.f107790a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @qd.l
    public final Choreographer y1() {
        return this.f35401c;
    }

    private k0(Choreographer choreographer, Handler handler) {
        this.f35401c = choreographer;
        this.f35402d = handler;
        this.f35403e = new Object();
        this.f35404f = new ArrayDeque<>();
        this.f35405g = new ArrayList();
        this.f35406h = new ArrayList();
        this.f35409k = new d();
        this.f35410l = new m0(choreographer, this);
    }
}