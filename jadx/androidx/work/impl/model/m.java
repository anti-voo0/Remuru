package androidx.work.impl.model;

import androidx.room.f1;
import androidx.room.n0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemIdInfoDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0017H'¢\u0006\u0004\b\u0018\u0010\u0019ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001aÀ\u0006\u0003"}, d2 = {"Landroidx/work/impl/model/m;", "", "Landroidx/work/impl/model/l;", "systemIdInfo", "", "d", "(Landroidx/work/impl/model/l;)V", "", "workSpecId", "", "generation", "b", "(Ljava/lang/String;I)Landroidx/work/impl/model/l;", "Landroidx/work/impl/model/p;", "id", "e", "(Landroidx/work/impl/model/p;)Landroidx/work/impl/model/l;", "g", "(Ljava/lang/String;I)V", "i", "(Ljava/lang/String;)V", "c", "(Landroidx/work/impl/model/p;)V", "", "f", "()Ljava/util/List;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.room.n
public interface m {

    /* JADX INFO: compiled from: SystemIdInfoDao.kt */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        @qd.m
        @Deprecated
        public static l a(@qd.l m mVar, @qd.l p id2) {
            Intrinsics.p(id2, "id");
            return m.super.e(id2);
        }

        @Deprecated
        public static void b(@qd.l m mVar, @qd.l p id2) {
            Intrinsics.p(id2, "id");
            m.super.c(id2);
        }
    }

    @qd.m
    @f1("SELECT * FROM SystemIdInfo WHERE work_spec_id=:workSpecId AND generation=:generation")
    l b(@qd.l String str, int i10);

    default void c(@qd.l p id2) {
        Intrinsics.p(id2, "id");
        g(id2.f(), id2.e());
    }

    @n0(onConflict = 1)
    void d(@qd.l l lVar);

    @qd.m
    default l e(@qd.l p id2) {
        Intrinsics.p(id2, "id");
        return b(id2.f(), id2.e());
    }

    @qd.l
    @f1("SELECT DISTINCT work_spec_id FROM SystemIdInfo")
    List<String> f();

    @f1("DELETE FROM SystemIdInfo where work_spec_id=:workSpecId AND generation=:generation")
    void g(@qd.l String str, int i10);

    @f1("DELETE FROM SystemIdInfo where work_spec_id=:workSpecId")
    void i(@qd.l String str);
}