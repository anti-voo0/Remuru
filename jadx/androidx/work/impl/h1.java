package androidx.work.impl;

import androidx.annotation.c1;
import androidx.work.a1;
import androidx.work.impl.model.x;
import androidx.work.z0;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WorkerUpdater.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0014*\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a#\u0010\u0019\u001a\u00020\u0018*\u00020\u00112\u0006\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/work/impl/t;", "processor", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "Landroidx/work/c;", "configuration", "", "Landroidx/work/impl/v;", "schedulers", "Landroidx/work/impl/model/x;", "newWorkSpec", "", "", "tags", "Landroidx/work/a1$b;", "d", "(Landroidx/work/impl/t;Landroidx/work/impl/WorkDatabase;Landroidx/work/c;Ljava/util/List;Landroidx/work/impl/model/x;Ljava/util/Set;)Landroidx/work/a1$b;", "Landroidx/work/impl/c1;", "Landroidx/work/c1;", "workRequest", "Lcom/google/common/util/concurrent/t1;", "e", "(Landroidx/work/impl/c1;Landroidx/work/c1;)Lcom/google/common/util/concurrent/t1;", "name", "Landroidx/work/j0;", "c", "(Landroidx/work/impl/c1;Ljava/lang/String;Landroidx/work/c1;)Landroidx/work/j0;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "WorkerUpdater")
@SourceDebugExtension({"SMAP\nWorkerUpdater.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerUpdater.kt\nandroidx/work/impl/WorkerUpdater\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,165:1\n1855#2,2:166\n*S KotlinDebug\n*F\n+ 1 WorkerUpdater.kt\nandroidx/work/impl/WorkerUpdater\n*L\n56#1:166,2\n*E\n"})
public final class h1 {

    /* JADX INFO: compiled from: WorkerUpdater.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1 f65373b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65374c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.work.c1 f65375d;

        /* JADX INFO: renamed from: androidx.work.impl.h1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: WorkerUpdater.kt */
        @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
        static final class C0654a extends Lambda implements Function0<Unit> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ androidx.work.c1 f65376b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ c1 f65377c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ String f65378d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0654a(androidx.work.c1 c1Var, c1 c1Var2, String str) {
                super(0);
                this.f65376b = c1Var;
                this.f65377c = c1Var2;
                this.f65378d = str;
            }

            public final void d() {
                androidx.work.impl.utils.h.b(new g0(this.f65377c, this.f65378d, androidx.work.o.KEEP, CollectionsKt.l(this.f65376b), null));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                d();
                return Unit.f107790a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c1 c1Var, String str, androidx.work.c1 c1Var2) {
            super(0);
            this.f65373b = c1Var;
            this.f65374c = str;
            this.f65375d = c1Var2;
        }

        public final void d() {
            androidx.work.c1 c1Var = this.f65375d;
            c1 c1Var2 = this.f65373b;
            C0654a c0654a = new C0654a(c1Var, c1Var2, this.f65374c);
            androidx.work.impl.model.y yVarY0 = c1Var2.U().y0();
            List<x.b> listK = yVarY0.K(this.f65374c);
            if (((ArrayList) listK).size() > 1) {
                throw new UnsupportedOperationException("Can't apply UPDATE policy to the chains of work.");
            }
            x.b bVar = (x.b) CollectionsKt.L2(listK);
            if (bVar == null) {
                c0654a.invoke();
                return;
            }
            androidx.work.impl.model.x xVarG = yVarY0.G(bVar.f65641a);
            if (xVarG == null) {
                StringBuilder sb2 = new StringBuilder("WorkSpec with ");
                sb2.append(bVar.f65641a);
                sb2.append(", that matches a name \"");
                throw new IllegalStateException(android.support.v4.media.c.a(sb2, this.f65374c, "\", wasn't found"));
            }
            if (!xVarG.L()) {
                throw new UnsupportedOperationException("Can't update OneTimeWorker to Periodic Worker. Update operation must preserve worker's type.");
            }
            if (bVar.f65642b == z0.c.CANCELLED) {
                yVarY0.b(bVar.f65641a);
                c0654a.invoke();
                return;
            }
            androidx.work.impl.model.x xVarC = androidx.work.impl.model.x.C(this.f65375d.d(), bVar.f65641a, null, null, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, null, 16777214, null);
            t processor = this.f65373b.Q();
            Intrinsics.o(processor, "processor");
            WorkDatabase workDatabase = this.f65373b.U();
            Intrinsics.o(workDatabase, "workDatabase");
            androidx.work.c configuration = this.f65373b.o();
            Intrinsics.o(configuration, "configuration");
            List<v> schedulers = this.f65373b.S();
            Intrinsics.o(schedulers, "schedulers");
            h1.d(processor, workDatabase, configuration, schedulers, xVarC, this.f65375d.c());
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: WorkerUpdater.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Landroidx/work/a1$b;", "d", "()Landroidx/work/a1$b;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function0<a1.b> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1 f65379b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.work.c1 f65380c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c1 c1Var, androidx.work.c1 c1Var2) {
            super(0);
            this.f65379b = c1Var;
            this.f65380c = c1Var2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final a1.b invoke() {
            t processor = this.f65379b.Q();
            Intrinsics.o(processor, "processor");
            WorkDatabase workDatabase = this.f65379b.U();
            Intrinsics.o(workDatabase, "workDatabase");
            androidx.work.c configuration = this.f65379b.o();
            Intrinsics.o(configuration, "configuration");
            List<v> schedulers = this.f65379b.S();
            Intrinsics.o(schedulers, "schedulers");
            return h1.d(processor, workDatabase, configuration, schedulers, this.f65380c.d(), this.f65380c.c());
        }
    }

    /* JADX INFO: compiled from: WorkerUpdater.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/work/impl/model/x;", "spec", "", "d", "(Landroidx/work/impl/model/x;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function1<androidx.work.impl.model.x, String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f65381b = new c(1);

        c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final String invoke(androidx.work.impl.model.x spec) {
            Intrinsics.p(spec, "spec");
            return spec.L() ? "Periodic" : "OneTime";
        }
    }

    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public static final androidx.work.j0 c(@qd.l c1 c1Var, @qd.l String name, @qd.l androidx.work.c1 workRequest) {
        Intrinsics.p(c1Var, "<this>");
        Intrinsics.p(name, "name");
        Intrinsics.p(workRequest, "workRequest");
        androidx.work.w0 w0VarN = c1Var.o().n();
        String strConcat = "enqueueUniquePeriodic_".concat(name);
        androidx.work.impl.utils.taskexecutor.a aVarD = c1Var.X().d();
        Intrinsics.o(aVarD, "workTaskExecutor.serialTaskExecutor");
        return androidx.work.n0.e(w0VarN, strConcat, aVarD, new a(c1Var, name, workRequest));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a1.b d(t tVar, final WorkDatabase workDatabase, androidx.work.c cVar, final List<? extends v> list, final androidx.work.impl.model.x xVar, final Set<String> set) {
        final String str = xVar.f65617a;
        final androidx.work.impl.model.x xVarG = workDatabase.y0().G(str);
        if (xVarG == null) {
            throw new IllegalArgumentException(android.support.v4.media.d.a("Worker with ", str, " doesn't exist"));
        }
        if (xVarG.f65618b.b()) {
            return a1.b.NOT_APPLIED;
        }
        if (xVarG.L() ^ xVar.L()) {
            c cVar2 = c.f65381b;
            StringBuilder sb2 = new StringBuilder("Can't update ");
            cVar2.getClass();
            sb2.append(cVar2.invoke(xVarG));
            sb2.append(" Worker to ");
            throw new UnsupportedOperationException(android.support.v4.media.c.a(sb2, cVar2.invoke(xVar), " Worker. Update operation must preserve worker's type."));
        }
        final boolean zL = tVar.l(str);
        if (!zL) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((v) it.next()).b(str);
            }
        }
        workDatabase.j0(new Runnable() { // from class: androidx.work.impl.g1
            @Override // java.lang.Runnable
            public final void run() {
                h1.f(workDatabase, xVarG, xVar, list, str, set, zL);
            }
        });
        if (!zL) {
            y.f(cVar, workDatabase, list);
        }
        return zL ? a1.b.APPLIED_FOR_NEXT_RUN : a1.b.APPLIED_IMMEDIATELY;
    }

    @qd.l
    public static final t1<a1.b> e(@qd.l c1 c1Var, @qd.l androidx.work.c1 workRequest) {
        Intrinsics.p(c1Var, "<this>");
        Intrinsics.p(workRequest, "workRequest");
        androidx.work.impl.utils.taskexecutor.a aVarD = c1Var.X().d();
        Intrinsics.o(aVarD, "workTaskExecutor.serialTaskExecutor");
        return androidx.work.a0.f(aVarD, "updateWorkImpl", new b(c1Var, workRequest));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(WorkDatabase workDatabase, androidx.work.impl.model.x xVar, androidx.work.impl.model.x xVar2, List list, String str, Set set, boolean z10) {
        androidx.work.impl.model.y yVarY0 = workDatabase.y0();
        androidx.work.impl.model.f0 f0VarZ0 = workDatabase.z0();
        androidx.work.impl.model.x xVarC = androidx.work.impl.model.x.C(xVar2, null, xVar.f65618b, null, null, null, null, 0L, 0L, 0L, null, xVar.f65627k, null, 0L, xVar.f65630n, 0L, 0L, false, null, xVar.G(), xVar.D() + 1, xVar.E(), xVar.F(), 0, null, 12835837, null);
        if (xVar2.F() == 1) {
            xVarC.N(xVar2.E());
            xVarC.O(xVarC.F() + 1);
        }
        yVarY0.c(androidx.work.impl.utils.i.e(list, xVarC));
        f0VarZ0.a(str);
        f0VarZ0.c(str, set);
        if (z10) {
            return;
        }
        yVarY0.J(str, -1L);
        workDatabase.x0().b(str);
    }
}