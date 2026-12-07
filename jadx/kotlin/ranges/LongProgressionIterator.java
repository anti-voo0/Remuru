package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.LongIterator;

/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0014"}, d2 = {"Lkotlin/ranges/LongProgressionIterator;", "Lkotlin/collections/LongIterator;", "", "first", "last", "step", "<init>", "(JJJ)V", "", "hasNext", "()Z", "b", "()J", "a", "J", "c", "finalElement", "Z", "d", "next", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class LongProgressionIterator extends LongIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f108446a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f108447b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f108448c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f108449d;

    public LongProgressionIterator(long j10, long j11, long j12) {
        this.f108446a = j12;
        this.f108447b = j11;
        boolean z10 = false;
        if (j12 <= 0 ? j10 >= j11 : j10 <= j11) {
            z10 = true;
        }
        this.f108448c = z10;
        this.f108449d = z10 ? j10 : j11;
    }

    @Override // kotlin.collections.LongIterator
    public long b() {
        long j10 = this.f108449d;
        if (j10 != this.f108447b) {
            this.f108449d = this.f108446a + j10;
            return j10;
        }
        if (!this.f108448c) {
            throw new NoSuchElementException();
        }
        this.f108448c = false;
        return j10;
    }

    public final long c() {
        return this.f108446a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f108448c;
    }
}