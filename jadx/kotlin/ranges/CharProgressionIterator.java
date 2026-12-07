package kotlin.ranges;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CharIterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ProgressionIterators.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000fR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f¨\u0006\u0016"}, d2 = {"Lkotlin/ranges/CharProgressionIterator;", "Lkotlin/collections/CharIterator;", "", "first", "last", "", "step", "<init>", "(CCI)V", "", "hasNext", "()Z", "b", "()C", "a", "I", "c", "()I", "finalElement", "Z", "d", "next", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CharProgressionIterator extends CharIterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f108426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f108427b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f108428c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f108429d;

    public CharProgressionIterator(char c10, char c11, int i10) {
        this.f108426a = i10;
        this.f108427b = c11;
        boolean z10 = false;
        if (i10 <= 0 ? Intrinsics.t(c10, c11) >= 0 : Intrinsics.t(c10, c11) <= 0) {
            z10 = true;
        }
        this.f108428c = z10;
        this.f108429d = z10 ? c10 : c11;
    }

    @Override // kotlin.collections.CharIterator
    public char b() {
        int i10 = this.f108429d;
        if (i10 != this.f108427b) {
            this.f108429d = this.f108426a + i10;
        } else {
            if (!this.f108428c) {
                throw new NoSuchElementException();
            }
            this.f108428c = false;
        }
        return (char) i10;
    }

    public final int c() {
        return this.f108426a;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f108428c;
    }
}