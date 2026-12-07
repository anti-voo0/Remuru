package androidx.work.impl.model;

import androidx.lifecycle.v0;
import androidx.room.f1;
import androidx.room.n0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PreferenceDao.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\f2\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\r\u0010\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Landroidx/work/impl/model/e;", "", "Landroidx/work/impl/model/d;", "preference", "", "b", "(Landroidx/work/impl/model/d;)V", "", "key", "", "c", "(Ljava/lang/String;)Ljava/lang/Long;", "Landroidx/lifecycle/v0;", "a", "(Ljava/lang/String;)Landroidx/lifecycle/v0;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@androidx.room.n
public interface e {
    @qd.l
    @f1("SELECT long_value FROM Preference where `key`=:key")
    v0<Long> a(@qd.l String str);

    @n0(onConflict = 1)
    void b(@qd.l d dVar);

    @qd.m
    @f1("SELECT long_value FROM Preference where `key`=:key")
    Long c(@qd.l String str);
}