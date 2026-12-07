package androidx.work.impl.workers;

import android.content.Context;
import android.os.Build;
import androidx.annotation.c1;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import androidx.work.c0;
import androidx.work.d0;
import androidx.work.d1;
import androidx.work.e1;
import androidx.work.impl.constraints.i;
import androidx.work.impl.constraints.trackers.n;
import androidx.work.impl.model.x;
import androidx.work.impl.model.y;
import androidx.work.impl.utils.x0;
import androidx.work.z0;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.k;
import kotlinx.coroutines.m0;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;
import kotlinx.coroutines.z1;
import org.objectweb.asm.w;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0082@¢\u0006\u0004\b\t\u0010\nJ(\u0010\u0011\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\bH\u0096@¢\u0006\u0004\b\u0013\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParameters", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/c0$a;", "G", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/c0;", "delegate", "Landroidx/work/impl/constraints/i;", "workConstraintsTracker", "Landroidx/work/impl/model/x;", "workSpec", "F", "(Landroidx/work/c0;Landroidx/work/impl/constraints/i;Landroidx/work/impl/model/x;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "w", "g", "Landroidx/work/WorkerParameters;", "a", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@c1({c1.a.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nConstraintTrackingWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,168:1\n29#2:169\n19#2:170\n19#2:171\n19#2:172\n*S KotlinDebug\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker\n*L\n65#1:169\n75#1:170\n78#1:171\n87#1:172\n*E\n"})
public final class ConstraintTrackingWorker extends CoroutineWorker {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @l
    private final WorkerParameters f65858g;

    /* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Landroidx/work/impl/workers/ConstraintTrackingWorker$a;", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "", "stopReason", "<init>", "(I)V", "a", "I", "()I", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    private static final class a extends CancellationException {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f65859a;

        public a(int i10) {
            this.f65859a = i10;
        }

        public final int a() {
            return this.f65859a;
        }
    }

    /* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/work/c0$a;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/work/c0$a;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.workers.ConstraintTrackingWorker$doWork$2", f = "ConstraintTrackingWorker.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<r0, Continuation<? super c0.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65860a;

        b(Continuation<? super b> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConstraintTrackingWorker.this.new b(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f65860a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            this.f65860a = 1;
            Object objG = constraintTrackingWorker.G(this);
            return objG == coroutineSingletons ? coroutineSingletons : objG;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super c0.a> continuation) {
            return ((b) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.work.impl.workers.ConstraintTrackingWorker", f = "ConstraintTrackingWorker.kt", i = {}, l = {125}, m = "runWorker", n = {}, s = {})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f65862a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65864c;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f65862a = obj;
            this.f65864c |= Integer.MIN_VALUE;
            return ConstraintTrackingWorker.this.F(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/work/c0$a;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/work/c0$a;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.workers.ConstraintTrackingWorker$runWorker$2", f = "ConstraintTrackingWorker.kt", i = {0, 0, 0}, l = {134}, m = "invokeSuspend", n = {"atomicReason", "future", "constraintTrackingJob"}, s = {"L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nConstraintTrackingWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker$runWorker$2\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,168:1\n22#2:169\n22#2:170\n*S KotlinDebug\n*F\n+ 1 ConstraintTrackingWorker.kt\nandroidx/work/impl/workers/ConstraintTrackingWorker$runWorker$2\n*L\n137#1:169\n144#1:170\n*E\n"})
    static final class d extends SuspendLambda implements Function2<r0, Continuation<? super c0.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65865a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65866b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f65867c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private /* synthetic */ Object f65868d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ c0 f65869e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ i f65870f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ x f65871g;

        /* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.work.impl.workers.ConstraintTrackingWorker$runWorker$2$constraintTrackingJob$1", f = "ConstraintTrackingWorker.kt", i = {}, l = {129}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65872a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ i f65873b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ x f65874c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ AtomicInteger f65875d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ t1<c0.a> f65876e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(i iVar, x xVar, AtomicInteger atomicInteger, t1<c0.a> t1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f65873b = iVar;
                this.f65874c = xVar;
                this.f65875d = atomicInteger;
                this.f65876e = t1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f65873b, this.f65874c, this.f65875d, this.f65876e, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f65872a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    i iVar = this.f65873b;
                    x xVar = this.f65874c;
                    this.f65872a = 1;
                    obj = androidx.work.impl.workers.a.c(iVar, xVar, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                this.f65875d.set(((Number) obj).intValue());
                this.f65876e.cancel(true);
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(c0 c0Var, i iVar, x xVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f65869e = c0Var;
            this.f65870f = iVar;
            this.f65871g = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f65869e, this.f65870f, this.f65871g, continuation);
            dVar.f65868d = obj;
            return dVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00ab  */
        /* JADX WARN: Type inference failed for: r1v0, types: [int, kotlinx.coroutines.m2] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            AtomicInteger atomicInteger;
            t1 t1Var;
            m2 m2Var;
            CancellationException cancellationException;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            ?? r12 = this.f65867c;
            try {
                if (r12 == 0) {
                    ResultKt.n(obj);
                    r0 r0Var = (r0) this.f65868d;
                    AtomicInteger atomicInteger2 = new AtomicInteger(-256);
                    t1 t1VarU = this.f65869e.u();
                    m2 m2VarF = k.f(r0Var, null, null, new a(this.f65870f, this.f65871g, atomicInteger2, t1VarU, null), 3, null);
                    try {
                        this.f65868d = atomicInteger2;
                        this.f65865a = t1VarU;
                        this.f65866b = m2VarF;
                        this.f65867c = 1;
                        Object objB = androidx.concurrent.futures.f.b(t1VarU, this);
                        if (objB == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        t1Var = t1VarU;
                        obj = objB;
                        atomicInteger = atomicInteger2;
                        m2Var = m2VarF;
                    } catch (CancellationException e10) {
                        e = e10;
                        atomicInteger = atomicInteger2;
                        t1Var = t1VarU;
                        cancellationException = e;
                        String unused = androidx.work.impl.workers.a.f65887a;
                        c0 c0Var = this.f65869e;
                        d0 d0VarE = d0.e();
                        c0Var.getClass().toString();
                        d0VarE.getClass();
                        boolean z10 = atomicInteger.get() == -256;
                        if (t1Var.isCancelled() || !z10) {
                            throw cancellationException;
                        }
                        throw new a(atomicInteger.get());
                    } catch (Throwable th2) {
                        th = th2;
                        String unused2 = androidx.work.impl.workers.a.f65887a;
                        c0 c0Var2 = this.f65869e;
                        d0 d0VarE2 = d0.e();
                        c0Var2.getClass().toString();
                        d0VarE2.getClass();
                        throw th;
                    }
                } else {
                    if (r12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    m2Var = (m2) this.f65866b;
                    t1Var = (t1) this.f65865a;
                    atomicInteger = (AtomicInteger) this.f65868d;
                    try {
                        ResultKt.n(obj);
                    } catch (CancellationException e11) {
                        e = e11;
                        cancellationException = e;
                        String unused3 = androidx.work.impl.workers.a.f65887a;
                        c0 c0Var3 = this.f65869e;
                        d0 d0VarE3 = d0.e();
                        c0Var3.getClass().toString();
                        d0VarE3.getClass();
                        if (atomicInteger.get() == -256) {
                        }
                        if (t1Var.isCancelled()) {
                            throw cancellationException;
                        }
                        throw cancellationException;
                    } catch (Throwable th3) {
                        th = th3;
                        String unused22 = androidx.work.impl.workers.a.f65887a;
                        c0 c0Var22 = this.f65869e;
                        d0 d0VarE22 = d0.e();
                        c0Var22.getClass().toString();
                        d0VarE22.getClass();
                        throw th;
                    }
                }
                c0.a aVar = (c0.a) obj;
                m2.a.b(m2Var, null, 1, null);
                return aVar;
            } catch (Throwable th4) {
                m2.a.b(r12, null, 1, null);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super c0.a> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.work.impl.workers.ConstraintTrackingWorker", f = "ConstraintTrackingWorker.kt", i = {0, 0}, l = {w.J1}, m = "setupAndRunConstraintTrackingWork", n = {"this", "delegate"}, s = {"L$0", "L$1"})
    static final class e extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65877a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65878b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f65879c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f65881e;

        e(Continuation<? super e> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @m
        public final Object invokeSuspend(@l Object obj) {
            this.f65879c = obj;
            this.f65881e |= Integer.MIN_VALUE;
            return ConstraintTrackingWorker.this.G(this);
        }
    }

    /* JADX INFO: compiled from: ConstraintTrackingWorker.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/work/c0$a;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/work/c0$a;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.workers.ConstraintTrackingWorker$setupAndRunConstraintTrackingWork$5", f = "ConstraintTrackingWorker.kt", i = {}, l = {w.K1}, m = "invokeSuspend", n = {}, s = {})
    static final class f extends SuspendLambda implements Function2<r0, Continuation<? super c0.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65882a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c0 f65884c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f65885d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ x f65886e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(c0 c0Var, i iVar, x xVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f65884c = c0Var;
            this.f65885d = iVar;
            this.f65886e = xVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ConstraintTrackingWorker.this.new f(this.f65884c, this.f65885d, this.f65886e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f65882a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
            c0 c0Var = this.f65884c;
            i iVar = this.f65885d;
            x xVar = this.f65886e;
            this.f65882a = 1;
            Object objF = constraintTrackingWorker.F(c0Var, iVar, xVar, this);
            return objF == coroutineSingletons ? coroutineSingletons : objF;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super c0.a> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConstraintTrackingWorker(@l Context appContext, @l WorkerParameters workerParameters) {
        super(appContext, workerParameters);
        Intrinsics.p(appContext, "appContext");
        Intrinsics.p(workerParameters, "workerParameters");
        this.f65858g = workerParameters;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object F(c0 c0Var, i iVar, x xVar, Continuation<? super c0.a> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f65864c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f65864c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        }
        Object objG = cVar.f65862a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f65864c;
        if (i11 == 0) {
            ResultKt.n(objG);
            d dVar = new d(c0Var, iVar, xVar, null);
            cVar.f65864c = 1;
            objG = s0.g(dVar, cVar);
            if (objG == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(objG);
        }
        Intrinsics.o(objG, "delegate: ListenableWork….cancel()\n        }\n    }");
        return objG;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(Continuation<? super c0.a> continuation) {
        e eVar;
        ConstraintTrackingWorker constraintTrackingWorker;
        CancellationException cancellationException;
        ConstraintTrackingWorker constraintTrackingWorker2;
        c0 c0Var;
        m0 m0VarC;
        int iA;
        if (continuation instanceof e) {
            eVar = (e) continuation;
            int i10 = eVar.f65881e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f65881e = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(continuation);
            }
        }
        Object objH = eVar.f65879c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = eVar.f65881e;
        if (i11 == 0) {
            ResultKt.n(objH);
            String strQ = f().q("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
            if (strQ == null || strQ.length() == 0) {
                String unused = androidx.work.impl.workers.a.f65887a;
                d0.e().getClass();
                return new c0.a.C0642a();
            }
            androidx.work.impl.c1 c1VarO = androidx.work.impl.c1.O(b());
            Intrinsics.o(c1VarO, "getInstance(applicationContext)");
            y yVarY0 = c1VarO.U().y0();
            String string = e().toString();
            Intrinsics.o(string, "id.toString()");
            x xVarG = yVarY0.G(string);
            if (xVarG == null) {
                return new c0.a.C0642a();
            }
            n nVarT = c1VarO.T();
            Intrinsics.o(nVarT, "workManagerImpl.trackers");
            i iVar = new i(nVarT);
            if (!iVar.a(xVarG)) {
                String unused2 = androidx.work.impl.workers.a.f65887a;
                d0.e().getClass();
                return new c0.a.b();
            }
            String unused3 = androidx.work.impl.workers.a.f65887a;
            d0.e().getClass();
            try {
                e1 e1VarN = n();
                Context applicationContext = b();
                Intrinsics.o(applicationContext, "applicationContext");
                c0 c0VarB = e1VarN.b(applicationContext, strQ, this.f65858g);
                Executor executorC = this.f65858g.k().c();
                Intrinsics.o(executorC, "workerParameters.taskExecutor.mainThreadExecutor");
                try {
                    m0VarC = z1.c(executorC);
                    constraintTrackingWorker = this;
                } catch (CancellationException e10) {
                    e = e10;
                    constraintTrackingWorker = this;
                }
                try {
                    f fVar = constraintTrackingWorker.new f(c0VarB, iVar, xVarG, null);
                    eVar.f65877a = constraintTrackingWorker;
                    eVar.f65878b = c0VarB;
                    eVar.f65881e = 1;
                    objH = kotlinx.coroutines.i.h(m0VarC, fVar, eVar);
                    if (objH == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    constraintTrackingWorker2 = constraintTrackingWorker;
                    c0Var = c0VarB;
                    return (c0.a) objH;
                } catch (CancellationException e11) {
                    e = e11;
                    cancellationException = e;
                    constraintTrackingWorker2 = constraintTrackingWorker;
                    c0Var = c0VarB;
                }
            } catch (Throwable th) {
                String unused4 = androidx.work.impl.workers.a.f65887a;
                d0.e().getClass();
                androidx.core.util.e eVarR = c1VarO.o().r();
                if (eVarR != null) {
                    x0.a(eVarR, new d1(strQ, this.f65858g, th), androidx.work.impl.workers.a.f65887a);
                }
                return new c0.a.C0642a();
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c0Var = (c0) eVar.f65878b;
            constraintTrackingWorker2 = (ConstraintTrackingWorker) eVar.f65877a;
            try {
                ResultKt.n(objH);
                try {
                    return (c0.a) objH;
                } catch (CancellationException e12) {
                    cancellationException = e12;
                }
            } catch (CancellationException e13) {
                cancellationException = e13;
            }
        }
        if (constraintTrackingWorker2.o() || (cancellationException instanceof a)) {
            if (Build.VERSION.SDK_INT < 31) {
                iA = z0.f65978p;
            } else if (constraintTrackingWorker2.o()) {
                iA = constraintTrackingWorker2.i();
            } else {
                if (!(cancellationException instanceof a)) {
                    throw new IllegalStateException("Unreachable");
                }
                iA = ((a) cancellationException).a();
            }
            c0Var.v(iA);
        }
        if (cancellationException instanceof a) {
            return new c0.a.b();
        }
        throw cancellationException;
    }

    @Override // androidx.work.CoroutineWorker
    @m
    public Object w(@l Continuation<? super c0.a> continuation) {
        Executor backgroundExecutor = c();
        Intrinsics.o(backgroundExecutor, "backgroundExecutor");
        return kotlinx.coroutines.i.h(z1.c(backgroundExecutor), new b(null), continuation);
    }
}