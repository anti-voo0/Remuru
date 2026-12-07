package kotlin.ranges;

import java.lang.Comparable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.OpenEndRange;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Ranges.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0012\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lkotlin/ranges/c;", "", "T", "Lkotlin/ranges/OpenEndRange;", "start", "endExclusive", "<init>", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Comparable;", "B", "()Ljava/lang/Comparable;", "b", "i", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
class c<T extends Comparable<? super T>> implements OpenEndRange<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final T f108468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final T f108469b;

    public c(@l T start, @l T endExclusive) {
        Intrinsics.p(start, "start");
        Intrinsics.p(endExclusive, "endExclusive");
        this.f108468a = start;
        this.f108469b = endExclusive;
    }

    @Override // kotlin.ranges.OpenEndRange
    @l
    public T B() {
        return this.f108468a;
    }

    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ boolean b(@l T t10) {
        return OpenEndRange.DefaultImpls.a(this, t10);
    }

    public boolean equals(@m Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return Intrinsics.g(B(), cVar.B()) && Intrinsics.g(i(), cVar.i());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return i().hashCode() + (B().hashCode() * 31);
    }

    @Override // kotlin.ranges.OpenEndRange
    @l
    public T i() {
        return this.f108469b;
    }

    @Override // kotlin.ranges.OpenEndRange
    public /* bridge */ boolean isEmpty() {
        return OpenEndRange.DefaultImpls.b(this);
    }

    @l
    public String toString() {
        return B() + "..<" + i();
    }
}