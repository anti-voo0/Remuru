package androidx.work.impl.model;

import androidx.collection.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WorkSpec.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u000f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0014\u001a\u0004\b\u0015\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0018"}, d2 = {"Landroidx/work/impl/model/p;", "", "", "workSpecId", "", "generation", "<init>", "(Ljava/lang/String;I)V", "a", "()Ljava/lang/String;", "b", "()I", "c", "(Ljava/lang/String;I)Landroidx/work/impl/model/p;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "I", "e", "work-runtime_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f65599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f65600b;

    public p(@qd.l String workSpecId, int i10) {
        Intrinsics.p(workSpecId, "workSpecId");
        this.f65599a = workSpecId;
        this.f65600b = i10;
    }

    public static /* synthetic */ p d(p pVar, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = pVar.f65599a;
        }
        if ((i11 & 2) != 0) {
            i10 = pVar.f65600b;
        }
        return pVar.c(str, i10);
    }

    @qd.l
    public final String a() {
        return this.f65599a;
    }

    public final int b() {
        return this.f65600b;
    }

    @qd.l
    public final p c(@qd.l String workSpecId, int i10) {
        Intrinsics.p(workSpecId, "workSpecId");
        return new p(workSpecId, i10);
    }

    public final int e() {
        return this.f65600b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return Intrinsics.g(this.f65599a, pVar.f65599a) && this.f65600b == pVar.f65600b;
    }

    @qd.l
    public final String f() {
        return this.f65599a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f65600b) + (this.f65599a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("WorkGenerationalId(workSpecId=");
        sb2.append(this.f65599a);
        sb2.append(", generation=");
        return j0.a(sb2, this.f65600b, ')');
    }
}