package androidx.work.impl.utils;

import androidx.work.b1;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.x;
import androidx.work.z0;
import com.google.common.util.concurrent.t1;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: StatusRunnable.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a5\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a/\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a/\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0012\u0010\u0010\u001a/\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00030\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a;\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00028\u00000\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "Landroidx/work/impl/utils/taskexecutor/b;", "executor", "", "", "ids", "Lcom/google/common/util/concurrent/t1;", "Landroidx/work/z0;", "a", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/util/List;)Lcom/google/common/util/concurrent/t1;", "Ljava/util/UUID;", "id", "c", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/util/UUID;)Lcom/google/common/util/concurrent/t1;", "tag", "b", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Ljava/lang/String;)Lcom/google/common/util/concurrent/t1;", "name", "d", "Landroidx/work/b1;", "querySpec", "e", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Landroidx/work/b1;)Lcom/google/common/util/concurrent/t1;", "T", "Lkotlin/Function1;", "block", "f", "(Landroidx/work/impl/WorkDatabase;Landroidx/work/impl/utils/taskexecutor/b;Lkotlin/jvm/functions/Function1;)Lcom/google/common/util/concurrent/t1;", "work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
@JvmName(name = "StatusRunnable")
public final class m0 {

    /* JADX INFO: compiled from: StatusRunnable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "db", "", "Landroidx/work/z0;", "d", "(Landroidx/work/impl/WorkDatabase;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class a extends Lambda implements Function1<WorkDatabase, List<? extends z0>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List<String> f65787b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<String> list) {
            super(1);
            this.f65787b = list;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<z0> invoke(WorkDatabase db2) {
            Intrinsics.p(db2, "db");
            List<z0> listApply = androidx.work.impl.model.x.B.apply(db2.y0().S(this.f65787b));
            Intrinsics.o(listApply, "WORK_INFO_MAPPER.apply(d…orkStatusPojoForIds(ids))");
            return listApply;
        }
    }

    /* JADX INFO: compiled from: StatusRunnable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "db", "", "Landroidx/work/z0;", "d", "(Landroidx/work/impl/WorkDatabase;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class b extends Lambda implements Function1<WorkDatabase, List<? extends z0>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65788b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str) {
            super(1);
            this.f65788b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<z0> invoke(WorkDatabase db2) {
            Intrinsics.p(db2, "db");
            List<z0> listApply = androidx.work.impl.model.x.B.apply(db2.y0().Q(this.f65788b));
            Intrinsics.o(listApply, "WORK_INFO_MAPPER.apply(d…orkStatusPojoForTag(tag))");
            return listApply;
        }
    }

    /* JADX INFO: compiled from: StatusRunnable.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "db", "Landroidx/work/z0;", "d", "(Landroidx/work/impl/WorkDatabase;)Landroidx/work/z0;"}, k = 3, mv = {1, 8, 0})
    static final class c extends Lambda implements Function1<WorkDatabase, z0> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ UUID f65789b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(UUID uuid) {
            super(1);
            this.f65789b = uuid;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final z0 invoke(WorkDatabase db2) {
            Intrinsics.p(db2, "db");
            androidx.work.impl.model.y yVarY0 = db2.y0();
            String string = this.f65789b.toString();
            Intrinsics.o(string, "id.toString()");
            x.c cVarF = yVarY0.F(string);
            if (cVarF != null) {
                return cVarF.S();
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: StatusRunnable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "db", "", "Landroidx/work/z0;", "d", "(Landroidx/work/impl/WorkDatabase;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class d extends Lambda implements Function1<WorkDatabase, List<? extends z0>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f65790b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str) {
            super(1);
            this.f65790b = str;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<z0> invoke(WorkDatabase db2) {
            Intrinsics.p(db2, "db");
            List<z0> listApply = androidx.work.impl.model.x.B.apply(db2.y0().n(this.f65790b));
            Intrinsics.o(listApply, "WORK_INFO_MAPPER.apply(d…kStatusPojoForName(name))");
            return listApply;
        }
    }

    /* JADX INFO: compiled from: StatusRunnable.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/work/impl/WorkDatabase;", "db", "", "Landroidx/work/z0;", "d", "(Landroidx/work/impl/WorkDatabase;)Ljava/util/List;"}, k = 3, mv = {1, 8, 0})
    static final class e extends Lambda implements Function1<WorkDatabase, List<? extends z0>> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b1 f65791b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(b1 b1Var) {
            super(1);
            this.f65791b = b1Var;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final List<z0> invoke(WorkDatabase db2) {
            Intrinsics.p(db2, "db");
            List<z0> listApply = androidx.work.impl.model.x.B.apply(db2.u0().c(k0.b(this.f65791b)));
            Intrinsics.o(listApply, "WORK_INFO_MAPPER.apply(d…(querySpec.toRawQuery()))");
            return listApply;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: StatusRunnable.kt */
    @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;"}, k = 3, mv = {1, 8, 0}, xi = 48)
    static final class f<T> extends Lambda implements Function0<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function1<WorkDatabase, T> f65792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ WorkDatabase f65793c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        f(Function1<? super WorkDatabase, ? extends T> function1, WorkDatabase workDatabase) {
            super(0);
            this.f65792b = function1;
            this.f65793c = workDatabase;
        }

        @Override // kotlin.jvm.functions.Function0
        public final T invoke() {
            return this.f65792b.invoke(this.f65793c);
        }
    }

    @qd.l
    public static final t1<List<z0>> a(@qd.l WorkDatabase workDatabase, @qd.l androidx.work.impl.utils.taskexecutor.b executor, @qd.l List<String> ids) {
        Intrinsics.p(workDatabase, "<this>");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(ids, "ids");
        return f(workDatabase, executor, new a(ids));
    }

    @qd.l
    public static final t1<List<z0>> b(@qd.l WorkDatabase workDatabase, @qd.l androidx.work.impl.utils.taskexecutor.b executor, @qd.l String tag) {
        Intrinsics.p(workDatabase, "<this>");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(tag, "tag");
        return f(workDatabase, executor, new b(tag));
    }

    @qd.l
    public static final t1<z0> c(@qd.l WorkDatabase workDatabase, @qd.l androidx.work.impl.utils.taskexecutor.b executor, @qd.l UUID id2) {
        Intrinsics.p(workDatabase, "<this>");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(id2, "id");
        return f(workDatabase, executor, new c(id2));
    }

    @qd.l
    public static final t1<List<z0>> d(@qd.l WorkDatabase workDatabase, @qd.l androidx.work.impl.utils.taskexecutor.b executor, @qd.l String name) {
        Intrinsics.p(workDatabase, "<this>");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(name, "name");
        return f(workDatabase, executor, new d(name));
    }

    @qd.l
    public static final t1<List<z0>> e(@qd.l WorkDatabase workDatabase, @qd.l androidx.work.impl.utils.taskexecutor.b executor, @qd.l b1 querySpec) {
        Intrinsics.p(workDatabase, "<this>");
        Intrinsics.p(executor, "executor");
        Intrinsics.p(querySpec, "querySpec");
        return f(workDatabase, executor, new e(querySpec));
    }

    private static final <T> t1<T> f(WorkDatabase workDatabase, androidx.work.impl.utils.taskexecutor.b bVar, Function1<? super WorkDatabase, ? extends T> function1) {
        androidx.work.impl.utils.taskexecutor.a aVarD = bVar.d();
        Intrinsics.o(aVarD, "executor.serialTaskExecutor");
        return androidx.work.a0.f(aVarD, "loadStatusFuture", new f(function1, workDatabase));
    }
}