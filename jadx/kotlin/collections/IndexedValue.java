package kotlin.collections;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: IndexedValue.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00028\u0000HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0011\u0010\tJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\b\u0010\u0016\u001a\u0004\b\u0017\u0010\tR\u0017\u0010\u0005\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\n\u0010\u0018\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001a"}, d2 = {"Lkotlin/collections/IndexedValue;", "T", "", "", "index", "value", "<init>", "(ILjava/lang/Object;)V", "a", "()I", "b", "()Ljava/lang/Object;", "c", "(ILjava/lang/Object;)Lkotlin/collections/IndexedValue;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "e", "Ljava/lang/Object;", "f", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IndexedValue<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f107859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f107860b;

    public IndexedValue(int i10, T t10) {
        this.f107859a = i10;
        this.f107860b = t10;
    }

    public static IndexedValue d(IndexedValue indexedValue, int i10, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            i10 = indexedValue.f107859a;
        }
        if ((i11 & 2) != 0) {
            obj = indexedValue.f107860b;
        }
        indexedValue.getClass();
        return new IndexedValue(i10, obj);
    }

    public final int a() {
        return this.f107859a;
    }

    public final T b() {
        return this.f107860b;
    }

    @qd.l
    public final IndexedValue<T> c(int i10, T t10) {
        return new IndexedValue<>(i10, t10);
    }

    public final int e() {
        return this.f107859a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndexedValue)) {
            return false;
        }
        IndexedValue indexedValue = (IndexedValue) obj;
        return this.f107859a == indexedValue.f107859a && Intrinsics.g(this.f107860b, indexedValue.f107860b);
    }

    public final T f() {
        return this.f107860b;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f107859a) * 31;
        T t10 = this.f107860b;
        return iHashCode + (t10 == null ? 0 : t10.hashCode());
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("IndexedValue(index=");
        sb2.append(this.f107859a);
        sb2.append(", value=");
        return androidx.compose.foundation.text.modifiers.g.a(sb2, this.f107860b, ')');
    }
}