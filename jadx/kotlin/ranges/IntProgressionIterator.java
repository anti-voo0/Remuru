package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.IntIterator;

/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0011R\u0016\u0010\u0013\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u000e¨\u0006\u0014"}, d2 = {"Lkotlin/ranges/IntProgressionIterator;", "Lkotlin/collections/IntIterator;", "", "first", "last", "step", "<init>", "(III)V", "", "hasNext", "()Z", "b", "()I", "a", "I", "c", "finalElement", "Z", "d", "next", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class IntProgressionIterator extends IntIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f108436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f108437b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f108438c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f108439d;

    public IntProgressionIterator(int i10, int i11, int i12) {
        this.f108436a = i12;
        this.f108437b = i11;
        boolean z10 = false;
        if (i12 <= 0 ? i10 >= i11 : i10 <= i11) {
            z10 = true;
        }
        this.f108438c = z10;
        this.f108439d = z10 ? i10 : i11;
    }

    @Override // kotlin.collections.IntIterator
    public int b() {
        int i10 = this.f108439d;
        if (i10 != this.f108437b) {
            this.f108439d = this.f108436a + i10;
            return i10;
        }
        if (!this.f108438c) {
            throw new NoSuchElementException();
        }
        this.f108438c = false;
        return i10;
    }

    public final int c() {
        return this.f108436a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f108438c;
    }
}