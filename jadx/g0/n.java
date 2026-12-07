package g0;

import androidx.compose.runtime.internal.y0;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TrieIterator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0001\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B/\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0015\u001a\u00020\r2\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u0015\u0010\u000bJ\u0010\u0010\u0016\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u000f\u0010\u0017\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0014R\u0016\u0010\t\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lg0/n;", "E", "Lg0/a;", "", "", "root", "", "index", "size", "height", "<init>", "([Ljava/lang/Object;III)V", "startLevel", "", "i", "(II)V", "indexPredicate", "j", "(I)V", "h", "()Ljava/lang/Object;", "l", "next", "previous", "d", "I", "e", "[Ljava/lang/Object;", "path", "", "f", "Z", "isInRightEdge", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class n<E> extends a<E> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f96777g = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f96778d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Object[] f96779e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f96780f;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public n(@qd.l Object[] objArr, int i10, int i11, int i12) {
        super(i10, i11);
        this.f96778d = i12;
        Object[] objArr2 = new Object[i12];
        this.f96779e = objArr2;
        ?? r52 = i10 == i11 ? 1 : 0;
        this.f96780f = r52;
        objArr2[0] = objArr;
        i(i10 - r52, 1);
    }

    private final E h() {
        int iC = c() & 31;
        Object obj = this.f96779e[this.f96778d - 1];
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return (E) ((Object[]) obj)[iC];
    }

    private final void i(int i10, int i11) {
        int i12 = (this.f96778d - i11) * 5;
        while (i11 < this.f96778d) {
            Object[] objArr = this.f96779e;
            Object obj = objArr[i11 - 1];
            Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i11] = ((Object[]) obj)[o.a(i10, i12)];
            i12 -= 5;
            i11++;
        }
    }

    private final void j(int i10) {
        int i11 = 0;
        while (o.a(c(), i11) == i10) {
            i11 += 5;
        }
        if (i11 > 0) {
            i(c(), ((this.f96778d - 1) - (i11 / 5)) + 1);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    public final void l(@qd.l Object[] objArr, int i10, int i11, int i12) {
        e(i10);
        g(i11);
        this.f96778d = i12;
        if (this.f96779e.length < i12) {
            this.f96779e = new Object[i12];
        }
        this.f96779e[0] = objArr;
        ?? r02 = i10 == i11 ? 1 : 0;
        this.f96780f = r02;
        i(i10 - r02, 1);
    }

    @Override // g0.a, java.util.ListIterator, java.util.Iterator
    public E next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        E eH = h();
        e(c() + 1);
        if (c() == d()) {
            this.f96780f = true;
            return eH;
        }
        j(0);
        return eH;
    }

    @Override // java.util.ListIterator
    public E previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        e(c() - 1);
        if (this.f96780f) {
            this.f96780f = false;
            return h();
        }
        j(31);
        return h();
    }
}