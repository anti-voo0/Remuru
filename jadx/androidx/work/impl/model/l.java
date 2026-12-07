package androidx.work.impl.model;

import androidx.annotation.c1;
import androidx.collection.j0;
import androidx.compose.animation.core.r1;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SystemIdInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP})
@androidx.room.w(foreignKeys = {@androidx.room.f0(childColumns = {"work_spec_id"}, entity = x.class, onDelete = 5, onUpdate = 5, parentColumns = {"id"})}, primaryKeys = {"work_spec_id", "generation"})
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0017\u001a\u0004\b\u0018\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/work/impl/model/l;", "", "", "workSpecId", "", "generation", "systemId", "<init>", "(Ljava/lang/String;II)V", "a", "()Ljava/lang/String;", "b", "()I", "c", "d", "(Ljava/lang/String;II)Landroidx/work/impl/model/l;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "I", "f", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    @androidx.room.j(name = "work_spec_id")
    public final String f65589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.room.j(defaultValue = "0")
    private final int f65590b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    @androidx.room.j(name = "system_id")
    public final int f65591c;

    public l(@qd.l String workSpecId, int i10, int i11) {
        Intrinsics.p(workSpecId, "workSpecId");
        this.f65589a = workSpecId;
        this.f65590b = i10;
        this.f65591c = i11;
    }

    public static /* synthetic */ l e(l lVar, String str, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = lVar.f65589a;
        }
        if ((i12 & 2) != 0) {
            i10 = lVar.f65590b;
        }
        if ((i12 & 4) != 0) {
            i11 = lVar.f65591c;
        }
        return lVar.d(str, i10, i11);
    }

    @qd.l
    public final String a() {
        return this.f65589a;
    }

    public final int b() {
        return this.f65590b;
    }

    public final int c() {
        return this.f65591c;
    }

    @qd.l
    public final l d(@qd.l String workSpecId, int i10, int i11) {
        Intrinsics.p(workSpecId, "workSpecId");
        return new l(workSpecId, i10, i11);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return Intrinsics.g(this.f65589a, lVar.f65589a) && this.f65590b == lVar.f65590b && this.f65591c == lVar.f65591c;
    }

    public final int f() {
        return this.f65590b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f65591c) + r1.a(this.f65590b, this.f65589a.hashCode() * 31, 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SystemIdInfo(workSpecId=");
        sb2.append(this.f65589a);
        sb2.append(", generation=");
        sb2.append(this.f65590b);
        sb2.append(", systemId=");
        return j0.a(sb2, this.f65591c, ')');
    }
}