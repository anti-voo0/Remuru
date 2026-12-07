package androidx.collection;

import kotlin.Metadata;

/* JADX INFO: compiled from: LongLongPair.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002H\u0086\n¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002H\u0086\n¢\u0006\u0004\b\t\u0010\bJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0014\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0014\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Landroidx/collection/d1;", "", "", "first", "second", "<init>", "(JJ)V", "a", "()J", "b", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "J", "c", "d", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class d1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f5943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f5944b;

    public d1(long j10, long j11) {
        this.f5943a = j10;
        this.f5944b = j11;
    }

    public final long a() {
        return this.f5943a;
    }

    public final long b() {
        return this.f5944b;
    }

    public final long c() {
        return this.f5943a;
    }

    public final long d() {
        return this.f5944b;
    }

    public boolean equals(@qd.m Object obj) {
        if (!(obj instanceof d1)) {
            return false;
        }
        d1 d1Var = (d1) obj;
        return d1Var.f5943a == this.f5943a && d1Var.f5944b == this.f5944b;
    }

    public int hashCode() {
        return Long.hashCode(this.f5943a) ^ Long.hashCode(this.f5944b);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("(");
        sb2.append(this.f5943a);
        sb2.append(", ");
        return androidx.activity.l.a(sb2, this.f5944b, ')');
    }
}