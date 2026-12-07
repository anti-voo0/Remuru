package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.internal.y0;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.markers.KMappedMarker;
import qd.l;

/* JADX INFO: compiled from: PersistentHashSetIterator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\f\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0013\u0010\u0012R&\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u00148\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u001f\u001a\u00020\u00078\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010 ¨\u0006!"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/c;", "E", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "node", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;)V", "", "pathIndex", "e", "(I)I", "", "b", "()V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "a", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/f;", "Ljava/util/List;", "c", "()Ljava/util/List;", "path", "I", "d", "()I", "g", "(I)V", "pathLastIndex", "Z", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public class c<E> implements Iterator<E>, KMappedMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f30336d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final List<f<E>> f30337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30339c;

    public c(@l e<E> eVar) {
        List<f<E>> listU = CollectionsKt.U(new f());
        this.f30337a = listU;
        this.f30339c = true;
        f.i(listU.get(0), eVar.n(), 0, 2, null);
        this.f30338b = 0;
        b();
    }

    private final void b() {
        if (this.f30337a.get(this.f30338b).d()) {
            return;
        }
        for (int i10 = this.f30338b; -1 < i10; i10--) {
            int iE = e(i10);
            if (iE == -1 && this.f30337a.get(i10).c()) {
                this.f30337a.get(i10).f();
                iE = e(i10);
            }
            if (iE != -1) {
                this.f30338b = iE;
                return;
            }
            if (i10 > 0) {
                this.f30337a.get(i10 - 1).f();
            }
            f<E> fVar = this.f30337a.get(i10);
            e.f30345d.getClass();
            fVar.h(e.f30347f.n(), 0);
        }
        this.f30339c = false;
    }

    private final int e(int i10) {
        if (this.f30337a.get(i10).d()) {
            return i10;
        }
        if (!this.f30337a.get(i10).e()) {
            return -1;
        }
        e<? extends E> eVarB = this.f30337a.get(i10).b();
        int i11 = i10 + 1;
        if (i11 == this.f30337a.size()) {
            this.f30337a.add(new f<>());
        }
        f.i(this.f30337a.get(i11), eVarB.n(), 0, 2, null);
        return e(i11);
    }

    protected final E a() {
        return this.f30337a.get(this.f30338b).a();
    }

    @l
    protected final List<f<E>> c() {
        return this.f30337a;
    }

    protected final int d() {
        return this.f30338b;
    }

    protected final void g(int i10) {
        this.f30338b = i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f30339c;
    }

    @Override // java.util.Iterator
    public E next() {
        if (!this.f30339c) {
            throw new NoSuchElementException();
        }
        E eG = this.f30337a.get(this.f30338b).g();
        b();
        return eG;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}