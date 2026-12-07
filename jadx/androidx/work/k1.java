package androidx.work;

import android.content.ComponentName;
import androidx.annotation.c1;
import androidx.work.g;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WorkerParameters.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a(\u0010\b\u001a\u00020\u0000\"\n\b\u0000\u0010\u0005\u0018\u0001*\u00020\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0086\b¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\f\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0013\u001a\u00020\u0001*\u00020\u000fH\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Landroidx/work/WorkerParameters;", "", "c", "(Landroidx/work/WorkerParameters;)Z", "Landroidx/work/c0;", "T", "Landroid/content/ComponentName;", "componentName", "d", "(Landroidx/work/WorkerParameters;Landroid/content/ComponentName;)Landroidx/work/WorkerParameters;", "", "workerClassName", "e", "(Landroidx/work/WorkerParameters;Ljava/lang/String;Landroid/content/ComponentName;)Landroidx/work/WorkerParameters;", "delegatedWorkerName", "Landroidx/work/g;", "inputData", "a", "(Ljava/lang/String;Landroid/content/ComponentName;Landroidx/work/g;)Landroidx/work/g;", "b", "(Landroidx/work/g;)Z", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "WorkerParametersExtensions")
@SourceDebugExtension({"SMAP\nWorkerParameters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerParameters.kt\nandroidx/work/WorkerParametersExtensions\n+ 2 Data_.kt\nandroidx/work/Data\n*L\n1#1,100:1\n229#2:101\n229#2:102\n229#2:103\n*S KotlinDebug\n*F\n+ 1 WorkerParameters.kt\nandroidx/work/WorkerParametersExtensions\n*L\n96#1:101\n97#1:102\n98#1:103\n*E\n"})
public final class k1 {
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final g a(@qd.l String delegatedWorkerName, @qd.l ComponentName componentName, @qd.l g inputData) {
        Intrinsics.p(delegatedWorkerName, "delegatedWorkerName");
        Intrinsics.p(componentName, "componentName");
        Intrinsics.p(inputData, "inputData");
        g.a aVar = new g.a();
        aVar.c(inputData);
        aVar.r("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", componentName.getPackageName());
        aVar.r("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", componentName.getClassName());
        aVar.r("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", delegatedWorkerName);
        return aVar.a();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final boolean b(@qd.l g gVar) {
        Intrinsics.p(gVar, "<this>");
        return gVar.u("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class) && gVar.u("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class) && gVar.u("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
    }

    public static final boolean c(@qd.l WorkerParameters workerParameters) {
        Intrinsics.p(workerParameters, "<this>");
        g inputData = workerParameters.e();
        Intrinsics.o(inputData, "inputData");
        return b(inputData);
    }

    public static final <T extends c0> WorkerParameters d(WorkerParameters workerParameters, ComponentName componentName) {
        Intrinsics.p(workerParameters, "<this>");
        Intrinsics.p(componentName, "componentName");
        Intrinsics.P();
        throw null;
    }

    @qd.l
    public static final WorkerParameters e(@qd.l WorkerParameters workerParameters, @qd.l String workerClassName, @qd.l ComponentName componentName) {
        Intrinsics.p(workerParameters, "<this>");
        Intrinsics.p(workerClassName, "workerClassName");
        Intrinsics.p(componentName, "componentName");
        UUID uuidD = workerParameters.d();
        g inputData = workerParameters.e();
        Intrinsics.o(inputData, "inputData");
        return new WorkerParameters(uuidD, a(workerClassName, componentName, inputData), workerParameters.j(), workerParameters.i(), workerParameters.h(), workerParameters.c(), workerParameters.a(), workerParameters.n(), workerParameters.k(), workerParameters.o(), workerParameters.g(), workerParameters.b());
    }
}