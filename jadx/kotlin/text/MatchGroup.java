package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: Regex.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lkotlin/text/MatchGroup;", "", "", "value", "Lkotlin/ranges/IntRange;", "range", "<init>", "(Ljava/lang/String;Lkotlin/ranges/IntRange;)V", "a", "()Ljava/lang/String;", "b", "()Lkotlin/ranges/IntRange;", "c", "(Ljava/lang/String;Lkotlin/ranges/IntRange;)Lkotlin/text/MatchGroup;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "f", "Lkotlin/ranges/IntRange;", "e", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class MatchGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final String f108752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final IntRange f108753b;

    public MatchGroup(@qd.l String value, @qd.l IntRange range) {
        Intrinsics.p(value, "value");
        Intrinsics.p(range, "range");
        this.f108752a = value;
        this.f108753b = range;
    }

    public static /* synthetic */ MatchGroup d(MatchGroup matchGroup, String str, IntRange intRange, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = matchGroup.f108752a;
        }
        if ((i10 & 2) != 0) {
            intRange = matchGroup.f108753b;
        }
        return matchGroup.c(str, intRange);
    }

    @qd.l
    public final String a() {
        return this.f108752a;
    }

    @qd.l
    public final IntRange b() {
        return this.f108753b;
    }

    @qd.l
    public final MatchGroup c(@qd.l String value, @qd.l IntRange range) {
        Intrinsics.p(value, "value");
        Intrinsics.p(range, "range");
        return new MatchGroup(value, range);
    }

    @qd.l
    public final IntRange e() {
        return this.f108753b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchGroup)) {
            return false;
        }
        MatchGroup matchGroup = (MatchGroup) obj;
        return Intrinsics.g(this.f108752a, matchGroup.f108752a) && Intrinsics.g(this.f108753b, matchGroup.f108753b);
    }

    @qd.l
    public final String f() {
        return this.f108752a;
    }

    public int hashCode() {
        return this.f108753b.hashCode() + (this.f108752a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "MatchGroup(value=" + this.f108752a + ", range=" + this.f108753b + ')';
    }
}