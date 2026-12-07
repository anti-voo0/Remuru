package androidx.work.impl;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.s0;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.o2;

/* JADX INFO: compiled from: WorkManagerImplExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aá\u0001\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0097\u0001\b\u0002\u0010\u0012\u001a\u0090\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\fj\u0002`\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a°\u0001\u0010\u001a\u001a\u0090\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\fj\u0002`\u00112\u0012\u0010\u0019\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00100\u0018\"\u00020\u0010¢\u0006\u0004\b\u001a\u0010\u001b\u001aE\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u0004H\u0001¢\u0006\u0004\b \u0010!\u001a\u0011\u0010#\u001a\u00020\"*\u00020\u0013¢\u0006\u0004\b#\u0010$* \u0002\u0010%\"\u008c\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\f2\u008c\u0001\u0012\u0013\u0012\u00110\u0000¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0001\u0012\u0013\u0012\u00110\u0002¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\b¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\f¨\u0006&"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/work/c;", "configuration", "Landroidx/work/impl/utils/taskexecutor/b;", "workTaskExecutor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/impl/constraints/trackers/n;", "trackers", "Landroidx/work/impl/t;", "processor", "Lkotlin/Function6;", "Lkotlin/ParameterName;", "name", "", "Landroidx/work/impl/v;", "Landroidx/work/impl/SchedulersCreator;", "schedulersCreator", "Landroidx/work/impl/c1;", "j", "(Landroid/content/Context;Landroidx/work/c;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/n;Landroidx/work/impl/t;Lkotlin/jvm/functions/Function6;)Landroidx/work/impl/c1;", "d", "(Landroid/content/Context;Landroidx/work/c;Landroidx/work/impl/utils/taskexecutor/b;)Landroidx/work/impl/c1;", "", "schedulers", "m", "([Landroidx/work/impl/v;)Lkotlin/jvm/functions/Function6;", "c", "(Landroid/content/Context;Landroidx/work/c;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/n;Landroidx/work/impl/t;)Ljava/util/List;", "taskExecutor", "Lkotlinx/coroutines/r0;", "l", "(Landroidx/work/impl/utils/taskexecutor/b;)Lkotlinx/coroutines/r0;", "", "b", "(Landroidx/work/impl/c1;)V", "SchedulersCreator", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class d1 {

    /* JADX INFO: compiled from: WorkManagerImplExt.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* synthetic */ class a extends FunctionReferenceImpl implements Function6<Context, androidx.work.c, androidx.work.impl.utils.taskexecutor.b, WorkDatabase, androidx.work.impl.constraints.trackers.n, t, List<? extends v>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f65309a = new a();

        a() {
            super(6, d1.class, "createSchedulers", "createSchedulers(Landroid/content/Context;Landroidx/work/Configuration;Landroidx/work/impl/utils/taskexecutor/TaskExecutor;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/Trackers;Landroidx/work/impl/Processor;)Ljava/util/List;", 1);
        }

        @Override // kotlin.jvm.functions.Function6
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public final List<v> K(Context p02, androidx.work.c p12, androidx.work.impl.utils.taskexecutor.b p22, WorkDatabase p32, androidx.work.impl.constraints.trackers.n p42, t p52) {
            Intrinsics.p(p02, "p0");
            Intrinsics.p(p12, "p1");
            Intrinsics.p(p22, "p2");
            Intrinsics.p(p32, "p3");
            Intrinsics.p(p42, "p4");
            Intrinsics.p(p52, "p5");
            return d1.c(p02, p12, p22, p32, p42, p52);
        }
    }

    /* JADX INFO: compiled from: WorkManagerImplExt.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.WorkManagerImplExtKt$close$1", f = "WorkManagerImplExt.kt", i = {}, l = {org.objectweb.asm.w.f117675h2}, m = "invokeSuspend", n = {}, s = {})
    static final class b extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1 f65311b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c1 c1Var, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f65311b = c1Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f65311b, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f65310a;
            if (i10 == 0) {
                ResultKt.n(obj);
                CoroutineContext.Element elementE = this.f65311b.W().getCoroutineContext().e(m2.Z1);
                Intrinsics.m(elementE);
                this.f65310a = 1;
                if (o2.l((m2) elementE, this) == coroutineSingletons) {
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

    /* JADX INFO: compiled from: WorkManagerImplExt.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\n¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroid/content/Context;", "<anonymous parameter 0>", "Landroidx/work/c;", "<anonymous parameter 1>", "Landroidx/work/impl/utils/taskexecutor/b;", "<anonymous parameter 2>", "Landroidx/work/impl/WorkDatabase;", "<anonymous parameter 3>", "Landroidx/work/impl/constraints/trackers/n;", "<anonymous parameter 4>", "Landroidx/work/impl/t;", "<anonymous parameter 5>", "", "Landroidx/work/impl/v;", "d", "(Landroid/content/Context;Landroidx/work/c;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/constraints/trackers/n;Landroidx/work/impl/t;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function6<Context, androidx.work.c, androidx.work.impl.utils.taskexecutor.b, WorkDatabase, androidx.work.impl.constraints.trackers.n, t, List<? extends v>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v[] f65312b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(v[] vVarArr) {
            super(6);
            this.f65312b = vVarArr;
        }

        @Override // kotlin.jvm.functions.Function6
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<v> K(Context context, androidx.work.c cVar, androidx.work.impl.utils.taskexecutor.b bVar, WorkDatabase workDatabase, androidx.work.impl.constraints.trackers.n nVar, t tVar) {
            Intrinsics.p(context, "<anonymous parameter 0>");
            Intrinsics.p(cVar, "<anonymous parameter 1>");
            Intrinsics.p(bVar, "<anonymous parameter 2>");
            Intrinsics.p(workDatabase, "<anonymous parameter 3>");
            Intrinsics.p(nVar, "<anonymous parameter 4>");
            Intrinsics.p(tVar, "<anonymous parameter 5>");
            return ArraysKt.cz(this.f65312b);
        }
    }

    public static final void b(@qd.l c1 c1Var) {
        Intrinsics.p(c1Var, "<this>");
        kotlinx.coroutines.j.b(null, new b(c1Var, null), 1, null);
        c1Var.U().l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<v> c(Context context, androidx.work.c cVar, androidx.work.impl.utils.taskexecutor.b bVar, WorkDatabase workDatabase, androidx.work.impl.constraints.trackers.n nVar, t tVar) {
        return CollectionsKt.Q(y.c(context, workDatabase, cVar), new androidx.work.impl.background.greedy.b(context, cVar, nVar, tVar, new z0(tVar, bVar), bVar));
    }

    @qd.l
    @JvmName(name = "createTestWorkManager")
    public static final c1 d(@qd.l Context context, @qd.l androidx.work.c configuration, @qd.l androidx.work.impl.utils.taskexecutor.b workTaskExecutor) {
        Intrinsics.p(context, "context");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(workTaskExecutor, "workTaskExecutor");
        WorkDatabase.a aVar = WorkDatabase.f65043r;
        androidx.work.impl.utils.taskexecutor.a aVarD = workTaskExecutor.d();
        Intrinsics.o(aVarD, "workTaskExecutor.serialTaskExecutor");
        return k(context, configuration, workTaskExecutor, aVar.b(context, aVarD, configuration.a(), true), null, null, null, org.objectweb.asm.w.Y1, null);
    }

    @JvmOverloads
    @qd.l
    @JvmName(name = "createWorkManager")
    public static final c1 e(@qd.l Context context, @qd.l androidx.work.c configuration) {
        Intrinsics.p(context, "context");
        Intrinsics.p(configuration, "configuration");
        return k(context, configuration, null, null, null, null, null, org.objectweb.asm.w.f117690k2, null);
    }

    @JvmOverloads
    @qd.l
    @JvmName(name = "createWorkManager")
    public static final c1 f(@qd.l Context context, @qd.l androidx.work.c configuration, @qd.l androidx.work.impl.utils.taskexecutor.b workTaskExecutor) {
        Intrinsics.p(context, "context");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(workTaskExecutor, "workTaskExecutor");
        return k(context, configuration, workTaskExecutor, null, null, null, null, 120, null);
    }

    @JvmOverloads
    @qd.l
    @JvmName(name = "createWorkManager")
    public static final c1 g(@qd.l Context context, @qd.l androidx.work.c configuration, @qd.l androidx.work.impl.utils.taskexecutor.b workTaskExecutor, @qd.l WorkDatabase workDatabase) {
        Intrinsics.p(context, "context");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(workTaskExecutor, "workTaskExecutor");
        Intrinsics.p(workDatabase, "workDatabase");
        return k(context, configuration, workTaskExecutor, workDatabase, null, null, null, org.objectweb.asm.w.Y1, null);
    }

    @JvmOverloads
    @qd.l
    @JvmName(name = "createWorkManager")
    public static final c1 h(@qd.l Context context, @qd.l androidx.work.c configuration, @qd.l androidx.work.impl.utils.taskexecutor.b workTaskExecutor, @qd.l WorkDatabase workDatabase, @qd.l androidx.work.impl.constraints.trackers.n trackers) {
        Intrinsics.p(context, "context");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(workTaskExecutor, "workTaskExecutor");
        Intrinsics.p(workDatabase, "workDatabase");
        Intrinsics.p(trackers, "trackers");
        return k(context, configuration, workTaskExecutor, workDatabase, trackers, null, null, 96, null);
    }

    @JvmOverloads
    @qd.l
    @JvmName(name = "createWorkManager")
    public static final c1 i(@qd.l Context context, @qd.l androidx.work.c configuration, @qd.l androidx.work.impl.utils.taskexecutor.b workTaskExecutor, @qd.l WorkDatabase workDatabase, @qd.l androidx.work.impl.constraints.trackers.n trackers, @qd.l t processor) {
        Intrinsics.p(context, "context");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(workTaskExecutor, "workTaskExecutor");
        Intrinsics.p(workDatabase, "workDatabase");
        Intrinsics.p(trackers, "trackers");
        Intrinsics.p(processor, "processor");
        return k(context, configuration, workTaskExecutor, workDatabase, trackers, processor, null, 64, null);
    }

    @JvmOverloads
    @qd.l
    @JvmName(name = "createWorkManager")
    public static final c1 j(@qd.l Context context, @qd.l androidx.work.c configuration, @qd.l androidx.work.impl.utils.taskexecutor.b workTaskExecutor, @qd.l WorkDatabase workDatabase, @qd.l androidx.work.impl.constraints.trackers.n trackers, @qd.l t processor, @qd.l Function6<? super Context, ? super androidx.work.c, ? super androidx.work.impl.utils.taskexecutor.b, ? super WorkDatabase, ? super androidx.work.impl.constraints.trackers.n, ? super t, ? extends List<? extends v>> schedulersCreator) {
        Intrinsics.p(context, "context");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(workTaskExecutor, "workTaskExecutor");
        Intrinsics.p(workDatabase, "workDatabase");
        Intrinsics.p(trackers, "trackers");
        Intrinsics.p(processor, "processor");
        Intrinsics.p(schedulersCreator, "schedulersCreator");
        return new c1(context.getApplicationContext(), configuration, workTaskExecutor, workDatabase, schedulersCreator.K(context, configuration, workTaskExecutor, workDatabase, trackers, processor), processor, trackers);
    }

    public static /* synthetic */ c1 k(Context context, androidx.work.c cVar, androidx.work.impl.utils.taskexecutor.b bVar, WorkDatabase workDatabase, androidx.work.impl.constraints.trackers.n nVar, t tVar, Function6 function6, int i10, Object obj) {
        androidx.work.impl.constraints.trackers.n nVar2;
        if ((i10 & 4) != 0) {
            bVar = new androidx.work.impl.utils.taskexecutor.c(cVar.m());
        }
        androidx.work.impl.utils.taskexecutor.b bVar2 = bVar;
        if ((i10 & 8) != 0) {
            WorkDatabase.a aVar = WorkDatabase.f65043r;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.o(applicationContext, "context.applicationContext");
            androidx.work.impl.utils.taskexecutor.a aVarD = bVar2.d();
            Intrinsics.o(aVarD, "workTaskExecutor.serialTaskExecutor");
            workDatabase = aVar.b(applicationContext, aVarD, cVar.a(), context.getResources().getBoolean(s0.a.f65962d));
        }
        if ((i10 & 16) != 0) {
            Context applicationContext2 = context.getApplicationContext();
            Intrinsics.o(applicationContext2, "context.applicationContext");
            nVar2 = new androidx.work.impl.constraints.trackers.n(applicationContext2, bVar2, null, null, null, null, 60, null);
        } else {
            nVar2 = nVar;
        }
        return j(context, cVar, bVar2, workDatabase, nVar2, (i10 & 32) != 0 ? new t(context.getApplicationContext(), cVar, bVar2, workDatabase) : tVar, (i10 & 64) != 0 ? a.f65309a : function6);
    }

    @qd.l
    @JvmName(name = "createWorkManagerScope")
    public static final kotlinx.coroutines.r0 l(@qd.l androidx.work.impl.utils.taskexecutor.b taskExecutor) {
        Intrinsics.p(taskExecutor, "taskExecutor");
        kotlinx.coroutines.m0 m0VarA = taskExecutor.a();
        Intrinsics.o(m0VarA, "taskExecutor.taskCoroutineDispatcher");
        return kotlinx.coroutines.s0.a(m0VarA);
    }

    @qd.l
    public static final Function6<Context, androidx.work.c, androidx.work.impl.utils.taskexecutor.b, WorkDatabase, androidx.work.impl.constraints.trackers.n, t, List<v>> m(@qd.l v... schedulers) {
        Intrinsics.p(schedulers, "schedulers");
        return new c(schedulers);
    }
}