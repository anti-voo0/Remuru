package androidx.work.impl.model;

import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkProgress.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@androidx.room.w(foreignKeys = {@androidx.room.f0(childColumns = {"work_spec_id"}, entity = x.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})})
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/work/impl/model/t;", "", "", "workSpecId", "Landroidx/work/g;", "progress", "<init>", "(Ljava/lang/String;Landroidx/work/g;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Landroidx/work/g;", "()Landroidx/work/g;", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @androidx.room.c1
    @androidx.room.j(name = "work_spec_id")
    private final String f65606a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    @androidx.room.j(name = "progress")
    private final androidx.work.g f65607b;

    public t(@qd.l String workSpecId, @qd.l androidx.work.g progress) {
        Intrinsics.p(workSpecId, "workSpecId");
        Intrinsics.p(progress, "progress");
        this.f65606a = workSpecId;
        this.f65607b = progress;
    }

    @qd.l
    public final androidx.work.g a() {
        return this.f65607b;
    }

    @qd.l
    public final String b() {
        return this.f65606a;
    }
}