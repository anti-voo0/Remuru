package androidx.work.impl.utils;

import android.content.Context;
import android.os.Build;
import androidx.work.impl.m1;
import com.google.common.util.concurrent.t1;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: WorkForeground.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a8\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\f\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/work/impl/model/x;", "spec", "Landroidx/work/c0;", "worker", "Landroidx/work/r;", "foregroundUpdater", "Landroidx/work/impl/utils/taskexecutor/b;", "taskExecutor", "", "b", "(Landroid/content/Context;Landroidx/work/impl/model/x;Landroidx/work/c0;Landroidx/work/r;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "a", "Ljava/lang/String;", "TAG", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f65817a;

    /* JADX INFO: compiled from: WorkForeground.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/r0;", "Ljava/lang/Void;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lkotlinx/coroutines/r0;)Ljava/lang/Void;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.work.impl.utils.WorkForegroundKt$workForeground$2", f = "WorkForeground.kt", i = {}, l = {42, 50}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nWorkForeground.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkForeground.kt\nandroidx/work/impl/utils/WorkForegroundKt$workForeground$2\n+ 2 LoggerExt.kt\nandroidx/work/LoggerExtKt\n*L\n1#1,55:1\n19#2:56\n*S KotlinDebug\n*F\n+ 1 WorkForeground.kt\nandroidx/work/impl/utils/WorkForegroundKt$workForeground$2\n*L\n49#1:56\n*E\n"})
    static final class a extends SuspendLambda implements Function2<kotlinx.coroutines.r0, Continuation<? super Void>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f65818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.work.c0 f65819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.impl.model.x f65820c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.work.r f65821d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Context f65822e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(androidx.work.c0 c0Var, androidx.work.impl.model.x xVar, androidx.work.r rVar, Context context, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f65819b = c0Var;
            this.f65820c = xVar;
            this.f65821d = rVar;
            this.f65822e = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f65819b, this.f65820c, this.f65821d, this.f65822e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f65818a;
            if (i10 == 0) {
                ResultKt.n(obj);
                t1 t1VarD = this.f65819b.d();
                androidx.work.c0 c0Var = this.f65819b;
                this.f65818a = 1;
                obj = m1.d(t1VarD, c0Var, this);
                if (obj != coroutineSingletons) {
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
            androidx.work.q qVar = (androidx.work.q) obj;
            if (qVar == null) {
                throw new IllegalStateException(android.support.v4.media.c.a(new StringBuilder("Worker was marked important ("), this.f65820c.f65619c, ") but did not provide ForegroundInfo"));
            }
            String unused = r0.f65817a;
            androidx.work.impl.model.x xVar = this.f65820c;
            androidx.work.d0 d0VarE = androidx.work.d0.e();
            String str = xVar.f65619c;
            d0VarE.getClass();
            t1<Void> t1VarA = this.f65821d.a(this.f65822e, this.f65819b.e(), qVar);
            this.f65818a = 2;
            Object objB = androidx.concurrent.futures.f.b(t1VarA, this);
            return objB == coroutineSingletons ? coroutineSingletons : objB;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public final Object invoke(kotlinx.coroutines.r0 r0Var, Continuation<? super Void> continuation) {
            return ((a) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    static {
        String strI = androidx.work.d0.i("WorkForegroundRunnable");
        Intrinsics.o(strI, "tagWithPrefix(\"WorkForegroundRunnable\")");
        f65817a = strI;
    }

    @qd.m
    public static final Object b(@qd.l Context context, @qd.l androidx.work.impl.model.x xVar, @qd.l androidx.work.c0 c0Var, @qd.l androidx.work.r rVar, @qd.l androidx.work.impl.utils.taskexecutor.b bVar, @qd.l Continuation<? super Unit> continuation) {
        if (!xVar.f65633q || Build.VERSION.SDK_INT >= 31) {
            return Unit.f107790a;
        }
        Executor executorC = bVar.c();
        Intrinsics.o(executorC, "taskExecutor.mainThreadExecutor");
        Object objH = kotlinx.coroutines.i.h(z1.c(executorC), new a(c0Var, xVar, rVar, context, null), continuation);
        return objH == CoroutineSingletons.COROUTINE_SUSPENDED ? objH : Unit.f107790a;
    }
}