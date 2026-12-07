package kotlin.ranges;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UInt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: UIntRange.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.3")
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000eR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u000eR\u0016\u0010\u0014\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u000e¨\u0006\u0015"}, d2 = {"Lkotlin/ranges/i;", "", "Lkotlin/UInt;", "first", "last", "", "step", "<init>", "(IIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "hasNext", "()Z", "a", "()I", "I", "finalElement", "b", "Z", "c", "d", "next", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class i implements Iterator<UInt>, KMappedMarker {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f108476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f108477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f108478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f108479d;

    public /* synthetic */ i(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, i11, i12);
    }

    public int a() {
        int i10 = this.f108479d;
        if (i10 == this.f108476a) {
            if (!this.f108477b) {
                throw new NoSuchElementException();
            }
            this.f108477b = false;
            return i10;
        }
        int i11 = this.f108478c + i10;
        UInt.h(i11);
        this.f108479d = i11;
        return i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f108477b;
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ UInt next() {
        return UInt.b(a());
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    private i(int i10, int i11, int i12) {
        this.f108476a = i11;
        boolean z10 = false;
        int iCompareUnsigned = Integer.compareUnsigned(i10, i11);
        if (i12 <= 0 ? iCompareUnsigned >= 0 : iCompareUnsigned <= 0) {
            z10 = true;
        }
        this.f108477b = z10;
        UInt.h(i12);
        this.f108478c = i12;
        this.f108479d = this.f108477b ? i10 : i11;
    }
}