package androidx.work.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.c1;
import androidx.work.WorkerParameters;
import androidx.work.c0;
import androidx.work.impl.k1;
import androidx.work.z0;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: WorkerWrapper.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002(.B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001a\u0010\u0011J\u000f\u0010\u001b\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\rJ\u001d\u0010\u001f\u001a\u00020\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0013\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000b0!¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u00172\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b&\u0010\rR\u0017\u0010,\u001a\u00020'8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00106\u001a\u0002038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u0010:\u001a\u0004\u0018\u0001078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010J\u001a\u00020G8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010N\u001a\u00020K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010Q\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010TR\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00150\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010VR\u0014\u0010W\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00102R\u0014\u0010Z\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010YR\u0011\u0010]\u001a\u00020[8F¢\u0006\u0006\u001a\u0004\bS\u0010\\¨\u0006^"}, d2 = {"Landroidx/work/impl/k1;", "", "Landroidx/work/impl/k1$a;", "builder", "<init>", "(Landroidx/work/impl/k1$a;)V", "Landroidx/work/impl/k1$b;", "v", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/work/c0$a;", "result", "", "r", "(Landroidx/work/c0$a;)Z", "", "stopReason", "u", "(I)Z", "n", "z", "()Z", "", "workSpecId", "", "p", "(Ljava/lang/String;)V", "s", "t", "y", "", "tags", "k", "(Ljava/util/List;)Ljava/lang/String;", "Lcom/google/common/util/concurrent/t1;", "q", "()Lcom/google/common/util/concurrent/t1;", "o", "(I)V", "x", "Landroidx/work/impl/model/x;", "a", "Landroidx/work/impl/model/x;", "m", "()Landroidx/work/impl/model/x;", "workSpec", "Landroid/content/Context;", "b", "Landroid/content/Context;", "appContext", "c", "Ljava/lang/String;", "Landroidx/work/WorkerParameters$a;", "d", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "Landroidx/work/c0;", "e", "Landroidx/work/c0;", "builderWorker", "Landroidx/work/impl/utils/taskexecutor/b;", "f", "Landroidx/work/impl/utils/taskexecutor/b;", "workTaskExecutor", "Landroidx/work/c;", "g", "Landroidx/work/c;", "configuration", "Landroidx/work/b;", "h", "Landroidx/work/b;", "clock", "Landroidx/work/impl/foreground/a;", "i", "Landroidx/work/impl/foreground/a;", "foregroundProcessor", "Landroidx/work/impl/WorkDatabase;", "j", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/impl/model/y;", "Landroidx/work/impl/model/y;", "workSpecDao", "Landroidx/work/impl/model/b;", "l", "Landroidx/work/impl/model/b;", "dependencyDao", "Ljava/util/List;", "workDescription", "Lkotlinx/coroutines/a0;", "Lkotlinx/coroutines/a0;", "workerJob", "Landroidx/work/impl/model/p;", "()Landroidx/work/impl/model/p;", "workGenerationalId", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n29#2:608\n29#2:609\n27#2:610\n32#2:611\n19#2:612\n19#2:613\n24#2:614\n24#2:615\n24#2:616\n24#2:617\n19#2:618\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper\n*L\n206#1:608\n240#1:609\n315#1:610\n318#1:611\n354#1:612\n367#1:613\n374#1:614\n381#1:615\n384#1:616\n477#1:617\n151#1:618\n*E\n"})
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.model.x f65404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Context f65405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final String f65406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final WorkerParameters.a f65407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private final androidx.work.c0 f65408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.utils.taskexecutor.b f65409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final androidx.work.c f65410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final androidx.work.b f65411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.foreground.a f65412i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final WorkDatabase f65413j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.model.y f65414k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final androidx.work.impl.model.b f65415l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private final List<String> f65416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.l
    private final String f65417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.a0 f65418o;

    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u00002\u00020\u0001BG\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00002\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u0017\u00104\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u00102\u001a\u0004\b!\u00103R$\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b-\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010:\u001a\u0004\b+\u0010;\"\u0004\b<\u0010=¨\u0006>"}, d2 = {"Landroidx/work/impl/k1$a;", "", "Landroid/content/Context;", "context", "Landroidx/work/c;", "configuration", "Landroidx/work/impl/utils/taskexecutor/b;", "workTaskExecutor", "Landroidx/work/impl/foreground/a;", "foregroundProcessor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/impl/model/x;", "workSpec", "", "", "tags", "<init>", "(Landroid/content/Context;Landroidx/work/c;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/impl/foreground/a;Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/model/x;Ljava/util/List;)V", "Landroidx/work/WorkerParameters$a;", "runtimeExtras", "m", "(Landroidx/work/WorkerParameters$a;)Landroidx/work/impl/k1$a;", "Landroidx/work/c0;", "worker", "n", "(Landroidx/work/c0;)Landroidx/work/impl/k1$a;", "Landroidx/work/impl/k1;", "a", "()Landroidx/work/impl/k1;", "Landroidx/work/c;", "c", "()Landroidx/work/c;", "b", "Landroidx/work/impl/utils/taskexecutor/b;", "i", "()Landroidx/work/impl/utils/taskexecutor/b;", "Landroidx/work/impl/foreground/a;", "d", "()Landroidx/work/impl/foreground/a;", "Landroidx/work/impl/WorkDatabase;", "g", "()Landroidx/work/impl/WorkDatabase;", "e", "Landroidx/work/impl/model/x;", "h", "()Landroidx/work/impl/model/x;", "f", "Ljava/util/List;", "()Ljava/util/List;", "Landroid/content/Context;", "()Landroid/content/Context;", "appContext", "Landroidx/work/c0;", "j", "()Landroidx/work/c0;", "l", "(Landroidx/work/c0;)V", "Landroidx/work/WorkerParameters$a;", "()Landroidx/work/WorkerParameters$a;", "k", "(Landroidx/work/WorkerParameters$a;)V", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.work.c f65419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final androidx.work.impl.utils.taskexecutor.b f65420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final androidx.work.impl.foreground.a f65421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private final WorkDatabase f65422d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final androidx.work.impl.model.x f65423e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private final List<String> f65424f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private final Context f65425g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.m
        private androidx.work.c0 f65426h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private WorkerParameters.a f65427i;

        @SuppressLint({"LambdaLast"})
        public a(@qd.l Context context, @qd.l androidx.work.c configuration, @qd.l androidx.work.impl.utils.taskexecutor.b workTaskExecutor, @qd.l androidx.work.impl.foreground.a foregroundProcessor, @qd.l WorkDatabase workDatabase, @qd.l androidx.work.impl.model.x workSpec, @qd.l List<String> tags) {
            Intrinsics.p(context, "context");
            Intrinsics.p(configuration, "configuration");
            Intrinsics.p(workTaskExecutor, "workTaskExecutor");
            Intrinsics.p(foregroundProcessor, "foregroundProcessor");
            Intrinsics.p(workDatabase, "workDatabase");
            Intrinsics.p(workSpec, "workSpec");
            Intrinsics.p(tags, "tags");
            this.f65419a = configuration;
            this.f65420b = workTaskExecutor;
            this.f65421c = foregroundProcessor;
            this.f65422d = workDatabase;
            this.f65423e = workSpec;
            this.f65424f = tags;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.o(applicationContext, "context.applicationContext");
            this.f65425g = applicationContext;
            this.f65427i = new WorkerParameters.a();
        }

        @qd.l
        public final k1 a() {
            return new k1(this);
        }

        @qd.l
        public final Context b() {
            return this.f65425g;
        }

        @qd.l
        public final androidx.work.c c() {
            return this.f65419a;
        }

        @qd.l
        public final androidx.work.impl.foreground.a d() {
            return this.f65421c;
        }

        @qd.l
        public final WorkerParameters.a e() {
            return this.f65427i;
        }

        @qd.l
        public final List<String> f() {
            return this.f65424f;
        }

        @qd.l
        public final WorkDatabase g() {
            return this.f65422d;
        }

        @qd.l
        public final androidx.work.impl.model.x h() {
            return this.f65423e;
        }

        @qd.l
        public final androidx.work.impl.utils.taskexecutor.b i() {
            return this.f65420b;
        }

        @qd.m
        public final androidx.work.c0 j() {
            return this.f65426h;
        }

        public final void k(@qd.l WorkerParameters.a aVar) {
            Intrinsics.p(aVar, "<set-?>");
            this.f65427i = aVar;
        }

        public final void l(@qd.m androidx.work.c0 c0Var) {
            this.f65426h = c0Var;
        }

        @qd.l
        public final a m(@qd.m WorkerParameters.a aVar) {
            if (aVar != null) {
                this.f65427i = aVar;
            }
            return this;
        }

        @qd.l
        @androidx.annotation.m1
        public final a n(@qd.l androidx.work.c0 worker) {
            Intrinsics.p(worker, "worker");
            this.f65426h = worker;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, d2 = {"Landroidx/work/impl/k1$b;", "", "<init>", "()V", "a", "b", "c", "Landroidx/work/impl/k1$b$a;", "Landroidx/work/impl/k1$b$b;", "Landroidx/work/impl/k1$b$c;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    static abstract class b {

        /* JADX INFO: compiled from: WorkerWrapper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/k1$b$a;", "Landroidx/work/impl/k1$b;", "Landroidx/work/c0$a;", "result", "<init>", "(Landroidx/work/c0$a;)V", "a", "Landroidx/work/c0$a;", "()Landroidx/work/c0$a;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class a extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final c0.a f65428a;

            /* JADX WARN: Multi-variable type inference failed */
            public a() {
                this(null, 1, 0 == true ? 1 : 0);
            }

            @qd.l
            public final c0.a a() {
                return this.f65428a;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(@qd.l c0.a result) {
                super(null);
                Intrinsics.p(result, "result");
                this.f65428a = result;
            }

            public /* synthetic */ a(c0.a aVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
                this((i10 & 1) != 0 ? new c0.a.C0642a() : aVar);
            }
        }

        /* JADX INFO: renamed from: androidx.work.impl.k1$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WorkerWrapper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/k1$b$b;", "Landroidx/work/impl/k1$b;", "Landroidx/work/c0$a;", "result", "<init>", "(Landroidx/work/c0$a;)V", "a", "Landroidx/work/c0$a;", "()Landroidx/work/c0$a;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class C0655b extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final c0.a f65429a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0655b(@qd.l c0.a result) {
                super(null);
                Intrinsics.p(result, "result");
                this.f65429a = result;
            }

            @qd.l
            public final c0.a a() {
                return this.f65429a;
            }
        }

        /* JADX INFO: compiled from: WorkerWrapper.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, d2 = {"Landroidx/work/impl/k1$b$c;", "Landroidx/work/impl/k1$b;", "", "reason", "<init>", "(I)V", "a", "I", "()I", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        public static final class c extends b {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f65430a;

            public c() {
                this(0, 1, null);
            }

            public final int a() {
                return this.f65430a;
            }

            public c(int i10) {
                super(null);
                this.f65430a = i10;
            }

            public /* synthetic */ c(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? -256 : i10);
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)Z"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.WorkerWrapper$launch$1", f = "WorkerWrapper.kt", i = {}, l = {org.objectweb.asm.w.K1}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$launch$1\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n32#2:608\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$launch$1\n*L\n105#1:608\n*E\n"})
    static final class c extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Boolean>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65431a;

        /* JADX INFO: compiled from: WorkerWrapper.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/work/impl/k1$b;", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/work/impl/k1$b;"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "androidx.work.impl.WorkerWrapper$launch$1$resolution$1", f = "WorkerWrapper.kt", i = {}, l = {org.objectweb.asm.w.K1}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super b>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f65433a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ k1 f65434b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(k1 k1Var, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f65434b = k1Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f65434b, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f65433a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                k1 k1Var = this.f65434b;
                this.f65433a = 1;
                Object objV = k1Var.v(this);
                return objV == coroutineSingletons ? coroutineSingletons : objV;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super b> continuation) {
                return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        c(Continuation<? super c> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Boolean n(b bVar, k1 k1Var) {
            boolean zU;
            if (bVar instanceof b.C0655b) {
                zU = k1Var.r(((b.C0655b) bVar).a());
            } else if (bVar instanceof b.a) {
                k1Var.x(((b.a) bVar).a());
                zU = false;
            } else {
                if (!(bVar instanceof b.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                zU = k1Var.u(((b.c) bVar).a());
            }
            return Boolean.valueOf(zU);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k1.this.new c(continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            final b aVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f65431a;
            int i11 = 1;
            c0.a aVar2 = null;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            try {
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.a0 a0Var = k1.this.f65418o;
                    a aVar3 = new a(k1.this, null);
                    this.f65431a = 1;
                    obj = kotlinx.coroutines.i.h(a0Var, aVar3, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                aVar = (b) obj;
            } catch (WorkerStoppedException e10) {
                aVar = new b.c(e10.a());
            } catch (CancellationException unused) {
                aVar = new b.a(aVar2, i11, objArr3 == true ? 1 : 0);
            } catch (Throwable unused2) {
                String unused3 = m1.f65478a;
                androidx.work.d0.e().getClass();
                aVar = new b.a(objArr2 == true ? 1 : 0, i11, objArr == true ? 1 : 0);
            }
            WorkDatabase workDatabase = k1.this.f65413j;
            final k1 k1Var = k1.this;
            Object objH0 = workDatabase.h0(new Callable() { // from class: androidx.work.impl.l1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return k1.c.n(aVar, k1Var);
                }
            });
            Intrinsics.o(objH0, "workDatabase.runInTransa…          }\n            )");
            return objH0;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Boolean> continuation) {
            return ((c) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.work.impl.WorkerWrapper", f = "WorkerWrapper.kt", i = {0, 0}, l = {299}, m = "runWorker", n = {"this", "params"}, s = {"L$0", "L$1"})
    static final class d extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f65435a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f65436b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        /* synthetic */ Object f65437c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f65439e;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f65437c = obj;
            this.f65439e |= Integer.MIN_VALUE;
            return k1.this.v(this);
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "it", "", "d", "(Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function1<Throwable, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.c0 f65440b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f65441c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ String f65442d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k1 f65443e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(androidx.work.c0 c0Var, boolean z10, String str, k1 k1Var) {
            super(1);
            this.f65440b = c0Var;
            this.f65441c = z10;
            this.f65442d = str;
            this.f65443e = k1Var;
        }

        public final void d(Throwable th) {
            if (th instanceof WorkerStoppedException) {
                this.f65440b.v(((WorkerStoppedException) th).a());
            }
            if (!this.f65441c || this.f65442d == null) {
                return;
            }
            this.f65443e.f65410g.n().b(this.f65442d, this.f65443e.m().hashCode());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
            d(th);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: WorkerWrapper.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/r0;", "Landroidx/work/c0$a;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/r0;)Landroidx/work/c0$a;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", f = "WorkerWrapper.kt", i = {}, l = {300, 311}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWorkerWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$runWorker$result$1\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,607:1\n19#2:608\n*S KotlinDebug\n*F\n+ 1 WorkerWrapper.kt\nandroidx/work/impl/WorkerWrapper$runWorker$result$1\n*L\n307#1:608\n*E\n"})
    static final class f extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super c0.a>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65444a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.c0 f65446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.work.r f65447d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(androidx.work.c0 c0Var, androidx.work.r rVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f65446c = c0Var;
            this.f65447d = rVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return k1.this.new f(this.f65446c, this.f65447d, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            f fVar;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f65444a;
            if (i10 == 0) {
                ResultKt.n(obj);
                Context context = k1.this.f65405b;
                androidx.work.impl.model.x xVarM = k1.this.m();
                androidx.work.c0 c0Var = this.f65446c;
                androidx.work.r rVar = this.f65447d;
                androidx.work.impl.utils.taskexecutor.b bVar = k1.this.f65409f;
                this.f65444a = 1;
                fVar = this;
                if (androidx.work.impl.utils.r0.b(context, xVarM, c0Var, rVar, bVar, fVar) != coroutineSingletons) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
                return obj;
            }
            ResultKt.n(obj);
            fVar = this;
            String unused = m1.f65478a;
            k1 k1Var = k1.this;
            androidx.work.d0 d0VarE = androidx.work.d0.e();
            String str = k1Var.m().f65619c;
            d0VarE.getClass();
            t1 t1VarU = fVar.f65446c.u();
            androidx.work.c0 c0Var2 = fVar.f65446c;
            fVar.f65444a = 2;
            Object objD = m1.d(t1VarU, c0Var2, this);
            return objD == coroutineSingletons ? coroutineSingletons : objD;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super c0.a> continuation) {
            return ((f) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    public k1(@qd.l a builder) {
        Intrinsics.p(builder, "builder");
        androidx.work.impl.model.x xVarH = builder.h();
        this.f65404a = xVarH;
        this.f65405b = builder.b();
        this.f65406c = xVarH.f65617a;
        this.f65407d = builder.e();
        this.f65408e = builder.j();
        this.f65409f = builder.i();
        androidx.work.c cVarC = builder.c();
        this.f65410g = cVarC;
        this.f65411h = cVarC.a();
        this.f65412i = builder.d();
        WorkDatabase workDatabaseG = builder.g();
        this.f65413j = workDatabaseG;
        this.f65414k = workDatabaseG.y0();
        this.f65415l = workDatabaseG.s0();
        List<String> listF = builder.f();
        this.f65416m = listF;
        this.f65417n = k(listF);
        this.f65418o = q2.c(null, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean A(k1 k1Var) {
        boolean z10;
        if (k1Var.f65414k.j(k1Var.f65406c) == z0.c.ENQUEUED) {
            k1Var.f65414k.q(z0.c.RUNNING, k1Var.f65406c);
            k1Var.f65414k.R(k1Var.f65406c);
            k1Var.f65414k.a(k1Var.f65406c, -256);
            z10 = true;
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    private final String k(List<String> list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f65406c);
        sb2.append(", tags={ ");
        return android.support.v4.media.c.a(sb2, CollectionsKt.r3(list, ",", null, null, 0, null, null, 62, null), " } ]");
    }

    private final boolean n(c0.a aVar) {
        if (aVar instanceof c0.a.c) {
            String unused = m1.f65478a;
            androidx.work.d0.e().getClass();
            if (this.f65404a.L()) {
                t();
                return false;
            }
            y(aVar);
            return false;
        }
        if (aVar instanceof c0.a.b) {
            String unused2 = m1.f65478a;
            androidx.work.d0.e().getClass();
            s(-256);
            return true;
        }
        String unused3 = m1.f65478a;
        androidx.work.d0.e().getClass();
        if (this.f65404a.L()) {
            t();
            return false;
        }
        if (aVar == null) {
            aVar = new c0.a.C0642a();
        }
        x(aVar);
        return false;
    }

    private final void p(String str) {
        List listU = CollectionsKt.U(str);
        while (true) {
            ArrayList arrayList = (ArrayList) listU;
            if (arrayList.isEmpty()) {
                return;
            }
            String str2 = (String) CollectionsKt.Q0(listU);
            if (this.f65414k.j(str2) != z0.c.CANCELLED) {
                this.f65414k.q(z0.c.FAILED, str2);
            }
            arrayList.addAll(this.f65415l.b(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean r(c0.a aVar) {
        z0.c cVarJ = this.f65414k.j(this.f65406c);
        this.f65413j.x0().b(this.f65406c);
        if (cVarJ == null) {
            return false;
        }
        if (cVarJ == z0.c.RUNNING) {
            return n(aVar);
        }
        if (cVarJ.b()) {
            return false;
        }
        s(androidx.work.z0.f65978p);
        return true;
    }

    private final boolean s(int i10) {
        this.f65414k.q(z0.c.ENQUEUED, this.f65406c);
        this.f65414k.t(this.f65406c, this.f65411h.currentTimeMillis());
        this.f65414k.A(this.f65406c, this.f65404a.F());
        this.f65414k.J(this.f65406c, -1L);
        this.f65414k.a(this.f65406c, i10);
        return true;
    }

    private final boolean t() {
        this.f65414k.t(this.f65406c, this.f65411h.currentTimeMillis());
        this.f65414k.q(z0.c.ENQUEUED, this.f65406c);
        this.f65414k.x(this.f65406c);
        this.f65414k.A(this.f65406c, this.f65404a.F());
        this.f65414k.C(this.f65406c);
        this.f65414k.J(this.f65406c, -1L);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean u(int i10) {
        z0.c cVarJ = this.f65414k.j(this.f65406c);
        if (cVarJ == null || cVarJ.b()) {
            String unused = m1.f65478a;
            androidx.work.d0 d0VarE = androidx.work.d0.e();
            Objects.toString(cVarJ);
            d0VarE.getClass();
            return false;
        }
        String unused2 = m1.f65478a;
        androidx.work.d0 d0VarE2 = androidx.work.d0.e();
        cVarJ.toString();
        d0VarE2.getClass();
        this.f65414k.q(z0.c.ENQUEUED, this.f65406c);
        this.f65414k.a(this.f65406c, i10);
        this.f65414k.J(this.f65406c, -1L);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(Continuation<? super b> continuation) {
        d dVar;
        androidx.work.g gVarA;
        k1 k1Var;
        WorkerParameters workerParameters;
        androidx.core.util.e eVarP;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i10 = dVar.f65439e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                dVar.f65439e = i10 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        }
        Object objH = dVar.f65437c;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = dVar.f65439e;
        int i12 = 1;
        DefaultConstructorMarker defaultConstructorMarker = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i11 == 0) {
            ResultKt.n(objH);
            boolean zIsEnabled = this.f65410g.n().isEnabled();
            String strI = this.f65404a.I();
            if (zIsEnabled && strI != null) {
                this.f65410g.n().c(strI, this.f65404a.hashCode());
            }
            Boolean shouldExit = (Boolean) this.f65413j.h0(new Callable() { // from class: androidx.work.impl.i1
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return k1.w(this.f65386a);
                }
            });
            Intrinsics.o(shouldExit, "shouldExit");
            int i13 = 0;
            if (shouldExit.booleanValue()) {
                return new b.c(i13, i12, defaultConstructorMarker);
            }
            if (this.f65404a.L()) {
                gVarA = this.f65404a.f65621e;
            } else {
                androidx.work.s sVarB = this.f65410g.f().b(this.f65404a.f65620d);
                if (sVarB == null) {
                    String unused = m1.f65478a;
                    androidx.work.d0 d0VarE = androidx.work.d0.e();
                    String str = this.f65404a.f65620d;
                    d0VarE.getClass();
                    return new b.a(objArr2 == true ? 1 : 0, i12, objArr == true ? 1 : 0);
                }
                gVarA = sVarB.a(CollectionsKt.I4(CollectionsKt.l(this.f65404a.f65621e), this.f65414k.m(this.f65406c)));
            }
            androidx.work.g gVar = gVarA;
            UUID uuidFromString = UUID.fromString(this.f65406c);
            List<String> list = this.f65416m;
            WorkerParameters.a aVar = this.f65407d;
            androidx.work.impl.model.x xVar = this.f65404a;
            WorkerParameters workerParameters2 = new WorkerParameters(uuidFromString, gVar, list, aVar, xVar.f65627k, xVar.D(), this.f65410g.d(), this.f65410g.o(), this.f65409f, this.f65410g.q(), new androidx.work.impl.utils.v0(this.f65413j, this.f65409f), new androidx.work.impl.utils.t0(this.f65413j, this.f65412i, this.f65409f));
            androidx.work.c0 c0VarB = this.f65408e;
            if (c0VarB == null) {
                try {
                    c0VarB = this.f65410g.q().b(this.f65405b, this.f65404a.f65619c, workerParameters2);
                } catch (Throwable th) {
                    String unused2 = m1.f65478a;
                    androidx.work.d0 d0VarE2 = androidx.work.d0.e();
                    String str2 = this.f65404a.f65619c;
                    d0VarE2.getClass();
                    androidx.core.util.e eVarR = this.f65410g.r();
                    if (eVarR != null) {
                        androidx.work.impl.utils.x0.a(eVarR, new androidx.work.d1(this.f65404a.f65619c, workerParameters2, th), m1.f65478a);
                    }
                    return new b.a(null, 1, 0 == true ? 1 : 0);
                }
            }
            c0VarB.t();
            CoroutineContext.Element elementE = dVar.getContext().e(m2.Z1);
            Intrinsics.m(elementE);
            m2 m2Var = (m2) elementE;
            m2Var.A(new e(c0VarB, zIsEnabled, strI, this));
            if (!z()) {
                return new b.c(0, 1, null);
            }
            int i14 = 1;
            DefaultConstructorMarker defaultConstructorMarker2 = null;
            int i15 = 0;
            if (m2Var.isCancelled()) {
                return new b.c(i15, i14, defaultConstructorMarker2);
            }
            androidx.work.r rVarB = workerParameters2.b();
            Intrinsics.o(rVarB, "params.foregroundUpdater");
            Executor executorC = this.f65409f.c();
            Intrinsics.o(executorC, "workTaskExecutor.getMainThreadExecutor()");
            kotlinx.coroutines.m0 m0VarC = z1.c(executorC);
            try {
                f fVar = new f(c0VarB, rVarB, null);
                dVar.f65435a = this;
                dVar.f65436b = workerParameters2;
                dVar.f65439e = 1;
                objH = kotlinx.coroutines.i.h(m0VarC, fVar, dVar);
                if (objH == coroutineSingletons) {
                    return coroutineSingletons;
                }
                k1Var = this;
                workerParameters = workerParameters2;
            } catch (CancellationException e10) {
                e = e10;
                k1Var = this;
                String unused3 = m1.f65478a;
                androidx.work.d0 d0VarE3 = androidx.work.d0.e();
                String str3 = k1Var.f65417n;
                d0VarE3.getClass();
                throw e;
            } catch (Throwable th2) {
                th = th2;
                k1Var = this;
                workerParameters = workerParameters2;
                String unused4 = m1.f65478a;
                androidx.work.d0 d0VarE4 = androidx.work.d0.e();
                String str4 = k1Var.f65417n;
                d0VarE4.getClass();
                eVarP = k1Var.f65410g.p();
                if (eVarP != null) {
                    androidx.work.impl.utils.x0.a(eVarP, new androidx.work.d1(k1Var.f65404a.f65619c, workerParameters, th), m1.f65478a);
                }
                return new b.a(null, 1, 0 == true ? 1 : 0);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            workerParameters = (WorkerParameters) dVar.f65436b;
            k1Var = (k1) dVar.f65435a;
            try {
                ResultKt.n(objH);
            } catch (CancellationException e11) {
                e = e11;
                String unused32 = m1.f65478a;
                androidx.work.d0 d0VarE32 = androidx.work.d0.e();
                String str32 = k1Var.f65417n;
                d0VarE32.getClass();
                throw e;
            } catch (Throwable th3) {
                th = th3;
                String unused42 = m1.f65478a;
                androidx.work.d0 d0VarE42 = androidx.work.d0.e();
                String str42 = k1Var.f65417n;
                d0VarE42.getClass();
                eVarP = k1Var.f65410g.p();
                if (eVarP != null) {
                }
                return new b.a(null, 1, 0 == true ? 1 : 0);
            }
        }
        c0.a result = (c0.a) objH;
        Intrinsics.o(result, "result");
        return new b.C0655b(result);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean w(k1 k1Var) {
        androidx.work.impl.model.x xVar = k1Var.f65404a;
        if (xVar.f65618b != z0.c.ENQUEUED) {
            String unused = m1.f65478a;
            androidx.work.d0 d0VarE = androidx.work.d0.e();
            String str = k1Var.f65404a.f65619c;
            d0VarE.getClass();
            return Boolean.TRUE;
        }
        if ((!xVar.L() && !k1Var.f65404a.K()) || k1Var.f65411h.currentTimeMillis() >= k1Var.f65404a.c()) {
            return Boolean.FALSE;
        }
        androidx.work.d0 d0VarE2 = androidx.work.d0.e();
        String unused2 = m1.f65478a;
        String str2 = k1Var.f65404a.f65619c;
        d0VarE2.getClass();
        return Boolean.TRUE;
    }

    private final boolean y(c0.a aVar) {
        this.f65414k.q(z0.c.SUCCEEDED, this.f65406c);
        Intrinsics.n(aVar, "null cannot be cast to non-null type androidx.work.ListenableWorker.Result.Success");
        androidx.work.g gVarC = ((c0.a.c) aVar).c();
        Intrinsics.o(gVarC, "success.outputData");
        this.f65414k.N(this.f65406c, gVarC);
        long jCurrentTimeMillis = this.f65411h.currentTimeMillis();
        ArrayList arrayList = (ArrayList) this.f65415l.b(this.f65406c);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            String str = (String) obj;
            if (this.f65414k.j(str) == z0.c.BLOCKED && this.f65415l.c(str)) {
                String unused = m1.f65478a;
                androidx.work.d0.e().getClass();
                this.f65414k.q(z0.c.ENQUEUED, str);
                this.f65414k.t(str, jCurrentTimeMillis);
            }
        }
        return false;
    }

    private final boolean z() {
        Object objH0 = this.f65413j.h0(new Callable() { // from class: androidx.work.impl.j1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return k1.A(this.f65401a);
            }
        });
        Intrinsics.o(objH0, "workDatabase.runInTransa…e\n            }\n        )");
        return ((Boolean) objH0).booleanValue();
    }

    @qd.l
    public final androidx.work.impl.model.p l() {
        return androidx.work.impl.model.d0.a(this.f65404a);
    }

    @qd.l
    public final androidx.work.impl.model.x m() {
        return this.f65404a;
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public final void o(int i10) {
        this.f65418o.d(new WorkerStoppedException(i10));
    }

    @qd.l
    public final t1<Boolean> q() {
        return androidx.work.a0.k(this.f65409f.a().P(q2.c(null, 1, null)), null, new c(null), 2, null);
    }

    @androidx.annotation.m1
    public final boolean x(@qd.l c0.a result) {
        Intrinsics.p(result, "result");
        p(this.f65406c);
        androidx.work.g gVarC = ((c0.a.C0642a) result).c();
        Intrinsics.o(gVarC, "failure.outputData");
        this.f65414k.A(this.f65406c, this.f65404a.F());
        this.f65414k.N(this.f65406c, gVarC);
        return false;
    }
}