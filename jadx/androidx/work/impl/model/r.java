package androidx.work.impl.model;

import androidx.room.f1;
import androidx.room.n0;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkNameDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\f\u001a\u00020\u0007H'¢\u0006\u0004\b\r\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/work/impl/model/r;", "", "Landroidx/work/impl/model/q;", "workName", "", "a", "(Landroidx/work/impl/model/q;)V", "", "name", "", "c", "(Ljava/lang/String;)Ljava/util/List;", "workSpecId", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.room.n
public interface r {
    @n0(onConflict = 5)
    void a(@qd.l q qVar);

    @qd.l
    @f1("SELECT name FROM workname WHERE work_spec_id=:workSpecId")
    List<String> b(@qd.l String str);

    @qd.l
    @f1("SELECT work_spec_id FROM workname WHERE name=:name")
    List<String> c(@qd.l String str);
}