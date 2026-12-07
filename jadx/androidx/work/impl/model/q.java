package androidx.work.impl.model;

import androidx.annotation.c1;
import androidx.room.m0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkName.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@androidx.room.w(foreignKeys = {@androidx.room.f0(childColumns = {"work_spec_id"}, entity = x.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, indices = {@m0({"work_spec_id"})}, primaryKeys = {"name", "work_spec_id"})
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\tR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\b\u001a\u0004\b\n\u0010\t¨\u0006\u000b"}, d2 = {"Landroidx/work/impl/model/q;", "", "", "name", "workSpecId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "name")
    private final String f65601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "work_spec_id")
    private final String f65602b;

    public q(@qd.l String name, @qd.l String workSpecId) {
        Intrinsics.p(name, "name");
        Intrinsics.p(workSpecId, "workSpecId");
        this.f65601a = name;
        this.f65602b = workSpecId;
    }

    @qd.l
    public final String a() {
        return this.f65601a;
    }

    @qd.l
    public final String b() {
        return this.f65602b;
    }
}