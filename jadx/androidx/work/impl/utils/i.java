package androidx.work.impl.utils;

import androidx.annotation.m1;
import androidx.camera.camera2.internal.i1;
import androidx.work.c1;
import androidx.work.g;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EnqueueUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001a'\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\u000b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\r\u0010\f\u001a%\u0010\u0011\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0016\u001a\u00020\u00152\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\"\u0014\u0010\u0019\u001a\u00020\u00138\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018\"\u0014\u0010\u001a\u001a\u00020\u00138\u0000X\u0080T¢\u0006\u0006\n\u0004\b\r\u0010\u0018\"\u0014\u0010\u001b\u001a\u00020\u00138\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0018\"\u0014\u0010\u001c\u001a\u00020\u00138\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0018¨\u0006\u001d"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/c;", "configuration", "Landroidx/work/impl/g0;", "continuation", "", "a", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Landroidx/work/impl/g0;)V", "Landroidx/work/impl/model/x;", "workSpec", "c", "(Landroidx/work/impl/model/x;)Landroidx/work/impl/model/x;", "b", "", "Landroidx/work/impl/v;", "schedulers", "e", "(Ljava/util/List;Landroidx/work/impl/model/x;)Landroidx/work/impl/model/x;", "", "className", "", "d", "(Ljava/util/List;Ljava/lang/String;)Z", "Ljava/lang/String;", "ARGUMENT_SERVICE_PACKAGE_NAME", "ARGUMENT_SERVICE_CLASS_NAME", "REMOTE_DELEGATING_LISTENABLE_WORKER_CLASS_NAME", "ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEnqueueUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EnqueueUtils.kt\nandroidx/work/impl/utils/EnqueueUtilsKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Data_.kt\nandroidx/work/Data\n*L\n1#1,168:1\n1774#2,4:169\n1747#2,3:177\n1#3:173\n229#4:174\n229#4:175\n229#4:176\n*S KotlinDebug\n*F\n+ 1 EnqueueUtils.kt\nandroidx/work/impl/utils/EnqueueUtilsKt\n*L\n45#1:169,4\n140#1:177,3\n71#1:174\n72#1:175\n73#1:176\n*E\n"})
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f65775a = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f65776b = "androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final String f65777c = "androidx.work.multiprocess.RemoteListenableDelegatingWorker";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final String f65778d = "androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME";

    public static final void a(@qd.l WorkDatabase workDatabase, @qd.l androidx.work.c configuration, @qd.l androidx.work.impl.g0 continuation) {
        int i10;
        Intrinsics.p(workDatabase, "workDatabase");
        Intrinsics.p(configuration, "configuration");
        Intrinsics.p(continuation, "continuation");
        List listU = CollectionsKt.U(continuation);
        int i11 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) listU;
            if (arrayList.isEmpty()) {
                if (i11 == 0) {
                    return;
                }
                int iZ = workDatabase.y0().z();
                int iB = configuration.b();
                if (iZ + i11 > iB) {
                    throw new IllegalArgumentException(android.support.v4.media.b.a(i1.a("Too many workers with contentUriTriggers are enqueued:\ncontentUriTrigger workers limit: ", iB, ";\nalready enqueued count: ", iZ, ";\ncurrent enqueue operation count: "), i11, ".\nTo address this issue you can: \n1. enqueue less workers or batch some of workers with content uri triggers together;\n2. increase limit via Configuration.Builder.setContentUriTriggerWorkersLimit;\nPlease beware that workers with content uri triggers immediately occupy slots in JobScheduler so no updates to content uris are missed."));
                }
                return;
            }
            androidx.work.impl.g0 g0Var = (androidx.work.impl.g0) CollectionsKt.Q0(listU);
            List listN = g0Var.n();
            Intrinsics.o(listN, "current.work");
            List list = listN;
            if ((list instanceof Collection) && list.isEmpty()) {
                i10 = 0;
            } else {
                Iterator it = list.iterator();
                i10 = 0;
                while (it.hasNext()) {
                    if (((c1) it.next()).d().f65626j.g() && (i10 = i10 + 1) < 0) {
                        CollectionsKt.a0();
                        throw null;
                    }
                }
            }
            i11 += i10;
            List listM = g0Var.m();
            if (listM != null) {
                arrayList.addAll(listM);
            }
        }
    }

    @qd.l
    public static final androidx.work.impl.model.x b(@qd.l androidx.work.impl.model.x workSpec) {
        Intrinsics.p(workSpec, "workSpec");
        androidx.work.e eVar = workSpec.f65626j;
        String str = workSpec.f65619c;
        if (Intrinsics.g(str, ConstraintTrackingWorker.class.getName()) || !(eVar.h() || eVar.k())) {
            return workSpec;
        }
        g.a aVar = new g.a();
        aVar.c(workSpec.f65621e);
        aVar.r("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME", str);
        return androidx.work.impl.model.x.C(workSpec, null, null, ConstraintTrackingWorker.class.getName(), null, aVar.a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
    }

    @qd.l
    @m1
    public static final androidx.work.impl.model.x c(@qd.l androidx.work.impl.model.x workSpec) {
        Intrinsics.p(workSpec, "workSpec");
        boolean zU = workSpec.f65621e.u("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", String.class);
        boolean zU2 = workSpec.f65621e.u("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_PACKAGE_NAME", String.class);
        boolean zU3 = workSpec.f65621e.u("androidx.work.impl.workers.RemoteListenableWorker.ARGUMENT_CLASS_NAME", String.class);
        if (zU || !zU2 || !zU3) {
            return workSpec;
        }
        String str = workSpec.f65619c;
        g.a aVar = new g.a();
        aVar.c(workSpec.f65621e);
        aVar.r("androidx.work.multiprocess.RemoteListenableDelegatingWorker.ARGUMENT_REMOTE_LISTENABLE_WORKER_NAME", str);
        return androidx.work.impl.model.x.C(workSpec, null, null, "androidx.work.multiprocess.RemoteListenableDelegatingWorker", null, aVar.a(), null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777195, null);
    }

    private static final boolean d(List<? extends androidx.work.impl.v> list, String str) {
        try {
            Class<?> cls = Class.forName(str);
            List<? extends androidx.work.impl.v> list2 = list;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                return false;
            }
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (cls.isAssignableFrom(((androidx.work.impl.v) it.next()).getClass())) {
                    return true;
                }
            }
        } catch (ClassNotFoundException unused) {
        }
        return false;
    }

    @qd.l
    public static final androidx.work.impl.model.x e(@qd.l List<? extends androidx.work.impl.v> schedulers, @qd.l androidx.work.impl.model.x workSpec) {
        Intrinsics.p(schedulers, "schedulers");
        Intrinsics.p(workSpec, "workSpec");
        return c(workSpec);
    }
}