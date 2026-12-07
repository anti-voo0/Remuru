package g0;

import androidx.compose.runtime.internal.y0;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMutableListIterator;

/* JADX INFO: compiled from: PersistentVectorMutableIterator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010+\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u001d\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\fJ\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0016\u0010\"\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\u001b¨\u0006#"}, d2 = {"Lg0/k;", "T", "", "Lg0/a;", "Lg0/i;", "builder", "", "index", "<init>", "(Lg0/i;I)V", "", "j", "()V", "l", "h", "i", "previous", "()Ljava/lang/Object;", "next", "element", "add", "(Ljava/lang/Object;)V", "remove", "set", "d", "Lg0/i;", "e", "I", "expectedModCount", "Lg0/n;", "f", "Lg0/n;", "trieIterator", "g", "lastIteratedIndex", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class k<T> extends a<T> implements ListIterator<T>, KMutableListIterator {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f96766h = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final i<T> f96767d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f96768e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private n<? extends T> f96769f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f96770g;

    public k(@qd.l i<T> iVar, int i10) {
        super(i10, iVar.b());
        this.f96767d = iVar;
        this.f96768e = iVar.l();
        this.f96770g = -1;
        l();
    }

    private final void h() {
        if (this.f96768e != this.f96767d.l()) {
            throw new ConcurrentModificationException();
        }
    }

    private final void i() {
        if (this.f96770g == -1) {
            throw new IllegalStateException();
        }
    }

    private final void j() {
        g(this.f96767d.b());
        this.f96768e = this.f96767d.l();
        this.f96770g = -1;
        l();
    }

    private final void l() {
        Object[] objArrM = this.f96767d.m();
        if (objArrM == null) {
            this.f96769f = null;
            return;
        }
        int iD = o.d(this.f96767d.b());
        int iC = c();
        if (iC > iD) {
            iC = iD;
        }
        int iN = (this.f96767d.n() / 5) + 1;
        n<? extends T> nVar = this.f96769f;
        if (nVar == null) {
            this.f96769f = new n<>(objArrM, iC, iD, iN);
        } else {
            Intrinsics.m(nVar);
            nVar.l(objArrM, iC, iD, iN);
        }
    }

    @Override // g0.a, java.util.ListIterator
    public void add(T t10) {
        h();
        this.f96767d.add(c(), t10);
        e(c() + 1);
        j();
    }

    @Override // g0.a, java.util.ListIterator, java.util.Iterator
    public T next() {
        h();
        a();
        this.f96770g = c();
        n<? extends T> nVar = this.f96769f;
        if (nVar == null) {
            Object[] objArrO = this.f96767d.o();
            int iC = c();
            e(iC + 1);
            return (T) objArrO[iC];
        }
        if (nVar.hasNext()) {
            e(c() + 1);
            return nVar.next();
        }
        Object[] objArrO2 = this.f96767d.o();
        int iC2 = c();
        e(iC2 + 1);
        return (T) objArrO2[iC2 - nVar.d()];
    }

    @Override // java.util.ListIterator
    public T previous() {
        h();
        b();
        this.f96770g = c() - 1;
        n<? extends T> nVar = this.f96769f;
        if (nVar == null) {
            Object[] objArrO = this.f96767d.o();
            e(c() - 1);
            return (T) objArrO[c()];
        }
        if (c() <= nVar.d()) {
            e(c() - 1);
            return nVar.previous();
        }
        Object[] objArrO2 = this.f96767d.o();
        e(c() - 1);
        return (T) objArrO2[c() - nVar.d()];
    }

    @Override // g0.a, java.util.ListIterator, java.util.Iterator
    public void remove() {
        h();
        i();
        this.f96767d.c(this.f96770g);
        if (this.f96770g < c()) {
            e(this.f96770g);
        }
        j();
    }

    @Override // g0.a, java.util.ListIterator
    public void set(T t10) {
        h();
        i();
        this.f96767d.set(this.f96770g, t10);
        this.f96768e = this.f96767d.l();
        l();
    }
}