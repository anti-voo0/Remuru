package androidx.activity.compose;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PredictiveBackHandler.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Landroidx/activity/compose/b0;", "Landroidx/navigationevent/g;", "", "owner", "", "compositeKey", "<init>", "(Ljava/lang/Object;J)V", "a", "()Ljava/lang/Object;", "b", "()J", "c", "(Ljava/lang/Object;J)Landroidx/activity/compose/b0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "f", "J", "e", "activity-compose"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class b0 extends androidx.navigationevent.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Object f1252a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f1253b;

    public b0(@qd.l Object obj, long j10) {
        this.f1252a = obj;
        this.f1253b = j10;
    }

    public static b0 d(b0 b0Var, Object obj, long j10, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = b0Var.f1252a;
        }
        if ((i10 & 2) != 0) {
            j10 = b0Var.f1253b;
        }
        b0Var.getClass();
        return new b0(obj, j10);
    }

    @qd.l
    public final Object a() {
        return this.f1252a;
    }

    public final long b() {
        return this.f1253b;
    }

    @qd.l
    public final b0 c(@qd.l Object obj, long j10) {
        return new b0(obj, j10);
    }

    public final long e() {
        return this.f1253b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        return Intrinsics.g(this.f1252a, b0Var.f1252a) && this.f1253b == b0Var.f1253b;
    }

    @qd.l
    public final Object f() {
        return this.f1252a;
    }

    public int hashCode() {
        return Long.hashCode(this.f1253b) + (this.f1252a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PredictiveBackHandlerInfo(owner=");
        sb2.append(this.f1252a);
        sb2.append(", compositeKey=");
        return androidx.activity.l.a(sb2, this.f1253b, ')');
    }
}