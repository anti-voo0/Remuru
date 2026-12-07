package androidx.compose.runtime.composer.gapbuffer;

import androidx.collection.j0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0001HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ$\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0010\u0010\nJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0002\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0015\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\u0017\u001a\u0004\b\u0018\u0010\n¨\u0006\u0019"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/v;", "", "parentIdentity", "", "index", "<init>", "(Ljava/lang/Object;I)V", "a", "()Ljava/lang/Object;", "b", "()I", "c", "(Ljava/lang/Object;I)Landroidx/compose/runtime/composer/gapbuffer/v;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "f", "I", "e", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f29872a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29873b;

    public v(@qd.l Object obj, int i10) {
        this.f29872a = obj;
        this.f29873b = i10;
    }

    public static v d(v vVar, Object obj, int i10, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = vVar.f29872a;
        }
        if ((i11 & 2) != 0) {
            i10 = vVar.f29873b;
        }
        vVar.getClass();
        return new v(obj, i10);
    }

    @qd.l
    public final Object a() {
        return this.f29872a;
    }

    public final int b() {
        return this.f29873b;
    }

    @qd.l
    public final v c(@qd.l Object obj, int i10) {
        return new v(obj, i10);
    }

    public final int e() {
        return this.f29873b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return Intrinsics.g(this.f29872a, vVar.f29872a) && this.f29873b == vVar.f29873b;
    }

    @qd.l
    public final Object f() {
        return this.f29872a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f29873b) + (this.f29872a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SourceInformationSlotTableGroupIdentity(parentIdentity=");
        sb2.append(this.f29872a);
        sb2.append(", index=");
        return j0.a(sb2, this.f29873b, ')');
    }
}