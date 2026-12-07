package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import androidx.work.impl.c1;
import androidx.work.impl.utils.d;
import androidx.work.z0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: CancelWorkRunnable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0016\u0010\u0014\u001a\u001d\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/work/impl/c1;", "workManagerImpl", "", "workSpecId", "", "d", "(Landroidx/work/impl/c1;Ljava/lang/String;)V", "l", "(Landroidx/work/impl/c1;)V", "Landroidx/work/impl/WorkDatabase;", "workDatabase", "k", "(Landroidx/work/impl/WorkDatabase;Ljava/lang/String;)V", "Ljava/util/UUID;", "id", "Landroidx/work/j0;", "f", "(Ljava/util/UUID;Landroidx/work/impl/c1;)Landroidx/work/j0;", "tag", "j", "(Ljava/lang/String;Landroidx/work/impl/c1;)Landroidx/work/j0;", "name", "g", "h", "(Ljava/lang/String;Landroidx/work/impl/c1;)V", "e", "(Landroidx/work/impl/c1;)Landroidx/work/j0;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "CancelWorkRunnable")
public final class d {

    /* JADX INFO: compiled from: CancelWorkRunnable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "e", "()V"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1 f65722b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(c1 c1Var) {
            super(0);
            this.f65722b = c1Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(WorkDatabase workDatabase, c1 c1Var) {
            ArrayList arrayList = (ArrayList) workDatabase.y0().v();
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                d.d(c1Var, (String) obj);
            }
            new h0(workDatabase).g(c1Var.o().a().currentTimeMillis());
        }

        public final void e() {
            final WorkDatabase workDatabaseU = this.f65722b.U();
            Intrinsics.o(workDatabaseU, "workManagerImpl.workDatabase");
            final c1 c1Var = this.f65722b;
            workDatabaseU.j0(new Runnable() { // from class: androidx.work.impl.utils.c
                @Override // java.lang.Runnable
                public final void run() {
                    d.a.h(workDatabaseU, c1Var);
                }
            });
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            e();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: CancelWorkRunnable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "e", "()V"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1 f65723b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ UUID f65724c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(c1 c1Var, UUID uuid) {
            super(0);
            this.f65723b = c1Var;
            this.f65724c = uuid;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(c1 c1Var, UUID uuid) {
            String string = uuid.toString();
            Intrinsics.o(string, "id.toString()");
            d.d(c1Var, string);
        }

        public final void e() {
            WorkDatabase workDatabaseU = this.f65723b.U();
            Intrinsics.o(workDatabaseU, "workManagerImpl.workDatabase");
            final c1 c1Var = this.f65723b;
            final UUID uuid = this.f65724c;
            workDatabaseU.j0(new Runnable() { // from class: androidx.work.impl.utils.e
                @Override // java.lang.Runnable
                public final void run() {
                    d.b.h(c1Var, uuid);
                }
            });
            d.l(this.f65723b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            e();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: CancelWorkRunnable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "d", "()V"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65725b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ c1 f65726c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, c1 c1Var) {
            super(0);
            this.f65725b = str;
            this.f65726c = c1Var;
        }

        public final void d() {
            d.h(this.f65725b, this.f65726c);
            d.l(this.f65726c);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            d();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.utils.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CancelWorkRunnable.kt */
    @Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"", "e", "()V"}, k = 3, mv = {1, 8, 0})
    static final class C0659d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ c1 f65727b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f65728c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0659d(c1 c1Var, String str) {
            super(0);
            this.f65727b = c1Var;
            this.f65728c = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void h(WorkDatabase workDatabase, String str, c1 c1Var) {
            ArrayList arrayList = (ArrayList) workDatabase.y0().l(str);
            int size = arrayList.size();
            int i10 = 0;
            while (i10 < size) {
                Object obj = arrayList.get(i10);
                i10++;
                d.d(c1Var, (String) obj);
            }
        }

        public final void e() {
            final WorkDatabase workDatabaseU = this.f65727b.U();
            Intrinsics.o(workDatabaseU, "workManagerImpl.workDatabase");
            final String str = this.f65728c;
            final c1 c1Var = this.f65727b;
            workDatabaseU.j0(new Runnable() { // from class: androidx.work.impl.utils.f
                @Override // java.lang.Runnable
                public final void run() {
                    d.C0659d.h(workDatabaseU, str, c1Var);
                }
            });
            d.l(this.f65727b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            e();
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d(c1 c1Var, String str) {
        WorkDatabase workDatabaseU = c1Var.U();
        Intrinsics.o(workDatabaseU, "workManagerImpl.workDatabase");
        k(workDatabaseU, str);
        androidx.work.impl.t tVarQ = c1Var.Q();
        Intrinsics.o(tVarQ, "workManagerImpl.processor");
        tVarQ.r(str, 1);
        Iterator<androidx.work.impl.v> it = c1Var.S().iterator();
        while (it.hasNext()) {
            it.next().b(str);
        }
    }

    @qd.l
    public static final androidx.work.j0 e(@qd.l c1 workManagerImpl) {
        Intrinsics.p(workManagerImpl, "workManagerImpl");
        androidx.work.w0 w0VarN = workManagerImpl.o().n();
        androidx.work.impl.utils.taskexecutor.a aVarD = workManagerImpl.X().d();
        Intrinsics.o(aVarD, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return androidx.work.n0.e(w0VarN, "CancelAllWork", aVarD, new a(workManagerImpl));
    }

    @qd.l
    public static final androidx.work.j0 f(@qd.l UUID id2, @qd.l c1 workManagerImpl) {
        Intrinsics.p(id2, "id");
        Intrinsics.p(workManagerImpl, "workManagerImpl");
        androidx.work.w0 w0VarN = workManagerImpl.o().n();
        androidx.work.impl.utils.taskexecutor.a aVarD = workManagerImpl.X().d();
        Intrinsics.o(aVarD, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return androidx.work.n0.e(w0VarN, "CancelWorkById", aVarD, new b(workManagerImpl, id2));
    }

    @qd.l
    public static final androidx.work.j0 g(@qd.l String name, @qd.l c1 workManagerImpl) {
        Intrinsics.p(name, "name");
        Intrinsics.p(workManagerImpl, "workManagerImpl");
        androidx.work.w0 w0VarN = workManagerImpl.o().n();
        String strConcat = "CancelWorkByName_".concat(name);
        androidx.work.impl.utils.taskexecutor.a aVarD = workManagerImpl.X().d();
        Intrinsics.o(aVarD, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return androidx.work.n0.e(w0VarN, strConcat, aVarD, new c(name, workManagerImpl));
    }

    public static final void h(@qd.l final String name, @qd.l final c1 workManagerImpl) {
        Intrinsics.p(name, "name");
        Intrinsics.p(workManagerImpl, "workManagerImpl");
        final WorkDatabase workDatabaseU = workManagerImpl.U();
        Intrinsics.o(workDatabaseU, "workManagerImpl.workDatabase");
        workDatabaseU.j0(new Runnable() { // from class: androidx.work.impl.utils.b
            @Override // java.lang.Runnable
            public final void run() {
                d.i(workDatabaseU, name, workManagerImpl);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(WorkDatabase workDatabase, String str, c1 c1Var) {
        ArrayList arrayList = (ArrayList) workDatabase.y0().h(str);
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            d(c1Var, (String) obj);
        }
    }

    @qd.l
    public static final androidx.work.j0 j(@qd.l String tag, @qd.l c1 workManagerImpl) {
        Intrinsics.p(tag, "tag");
        Intrinsics.p(workManagerImpl, "workManagerImpl");
        androidx.work.w0 w0VarN = workManagerImpl.o().n();
        String strConcat = "CancelWorkByTag_".concat(tag);
        androidx.work.impl.utils.taskexecutor.a aVarD = workManagerImpl.X().d();
        Intrinsics.o(aVarD, "workManagerImpl.workTask…ecutor.serialTaskExecutor");
        return androidx.work.n0.e(w0VarN, strConcat, aVarD, new C0659d(workManagerImpl, tag));
    }

    private static final void k(WorkDatabase workDatabase, String str) {
        androidx.work.impl.model.y yVarY0 = workDatabase.y0();
        androidx.work.impl.model.b bVarS0 = workDatabase.s0();
        List listU = CollectionsKt.U(str);
        while (true) {
            ArrayList arrayList = (ArrayList) listU;
            if (arrayList.isEmpty()) {
                return;
            }
            String str2 = (String) CollectionsKt.Q0(listU);
            z0.c cVarJ = yVarY0.j(str2);
            if (cVarJ != z0.c.SUCCEEDED && cVarJ != z0.c.FAILED) {
                yVarY0.k(str2);
            }
            arrayList.addAll(bVarS0.b(str2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l(c1 c1Var) {
        androidx.work.impl.y.f(c1Var.o(), c1Var.U(), c1Var.S());
    }
}