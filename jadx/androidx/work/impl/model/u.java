package androidx.work.impl.model;

import androidx.annotation.c1;
import androidx.room.f1;
import androidx.room.n0;
import kotlin.Metadata;

/* JADX INFO: compiled from: WorkProgressDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0004H'¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0001"}, d2 = {"Landroidx/work/impl/model/u;", "", "Landroidx/work/impl/model/t;", "progress", "", "l", "(Landroidx/work/impl/model/t;)V", "", "workSpecId", "b", "(Ljava/lang/String;)V", "j", "()V", "Landroidx/work/g;", "k", "(Ljava/lang/String;)Landroidx/work/g;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.room.n
public interface u {
    @f1("DELETE from WorkProgress where work_spec_id=:workSpecId")
    void b(@qd.l String str);

    @f1("DELETE FROM WorkProgress")
    void j();

    @qd.m
    @f1("SELECT progress FROM WorkProgress WHERE work_spec_id=:workSpecId")
    androidx.work.g k(@qd.l String str);

    @n0(onConflict = 1)
    void l(@qd.l t tVar);
}