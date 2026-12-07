package androidx.work.impl.model;

import androidx.room.f1;
import androidx.room.n0;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DependencyDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00070\f2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u0010\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/work/impl/model/b;", "", "Landroidx/work/impl/model/a;", "dependency", "", "a", "(Landroidx/work/impl/model/a;)V", "", "id", "", "c", "(Ljava/lang/String;)Z", "", "d", "(Ljava/lang/String;)Ljava/util/List;", "b", "e", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.room.n
public interface b {
    @n0(onConflict = 5)
    void a(@qd.l a aVar);

    @qd.l
    @f1("SELECT work_spec_id FROM dependency WHERE prerequisite_id=:id")
    List<String> b(@qd.l String str);

    @f1("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=:id AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)")
    boolean c(@qd.l String str);

    @qd.l
    @f1("SELECT prerequisite_id FROM dependency WHERE work_spec_id=:id")
    List<String> d(@qd.l String str);

    @f1("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=:id")
    boolean e(@qd.l String str);
}