package kotlin.ranges;

import java.lang.Comparable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Ranges.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0012\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0004\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0005\u001a\u00028\u00008\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, d2 = {"Lkotlin/ranges/d;", "", "T", "Lkotlin/ranges/ClosedRange;", "start", "endInclusive", "<init>", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Comparable;", "B", "()Ljava/lang/Comparable;", "b", "e", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
class d<T extends Comparable<? super T>> implements ClosedRange<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final T f108470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private final T f108471b;

    public d(@l T start, @l T endInclusive) {
        Intrinsics.p(start, "start");
        Intrinsics.p(endInclusive, "endInclusive");
        this.f108470a = start;
        this.f108471b = endInclusive;
    }

    @Override // kotlin.ranges.ClosedRange
    @l
    public T B() {
        return this.f108470a;
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ boolean b(@l T t10) {
        return ClosedRange.DefaultImpls.a(this, t10);
    }

    @Override // kotlin.ranges.ClosedRange
    @l
    public T e() {
        return this.f108471b;
    }

    public boolean equals(@m Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        if (isEmpty() && ((d) obj).isEmpty()) {
            return true;
        }
        d dVar = (d) obj;
        return Intrinsics.g(B(), dVar.B()) && Intrinsics.g(e(), dVar.e());
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return e().hashCode() + (B().hashCode() * 31);
    }

    @Override // kotlin.ranges.ClosedRange
    public /* bridge */ boolean isEmpty() {
        return ClosedRange.DefaultImpls.b(this);
    }

    @l
    public String toString() {
        return B() + ".." + e();
    }
}