package g0;

import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;

/* JADX INFO: compiled from: PersistentVectorIterator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B=\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eR\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lg0/j;", "T", "Lg0/a;", "", "", "root", "tail", "", "index", "size", "trieHeight", "<init>", "([Ljava/lang/Object;[Ljava/lang/Object;III)V", "next", "()Ljava/lang/Object;", "previous", "d", "[Ljava/lang/Object;", "Lg0/n;", "e", "Lg0/n;", "trieIterator", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class j<T> extends a<T> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f96763f = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final T[] f96764d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final n<T> f96765e;

    public j(@qd.l Object[] objArr, @qd.l T[] tArr, int i10, int i11, int i12) {
        super(i10, i11);
        this.f96764d = tArr;
        int iD = o.d(i11);
        this.f96765e = new n<>(objArr, i10 > iD ? iD : i10, iD, i12);
    }

    @Override // g0.a, java.util.ListIterator, java.util.Iterator
    public T next() {
        a();
        if (this.f96765e.hasNext()) {
            e(c() + 1);
            return this.f96765e.next();
        }
        T[] tArr = this.f96764d;
        int iC = c();
        e(iC + 1);
        return tArr[iC - this.f96765e.d()];
    }

    @Override // java.util.ListIterator
    public T previous() {
        b();
        if (c() <= this.f96765e.d()) {
            e(c() - 1);
            return this.f96765e.previous();
        }
        T[] tArr = this.f96764d;
        e(c() - 1);
        return tArr[c() - this.f96765e.d()];
    }
}