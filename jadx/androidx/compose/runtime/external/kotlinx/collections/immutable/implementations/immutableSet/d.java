package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.internal.y0;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PersistentHashSetMutableIterator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J3\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\n2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001e\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010!\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010#\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\"¨\u0006$"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/d;", "E", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/c;", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/b;", "builder", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/b;)V", "", "hashCode", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "node", "element", "pathIndex", "", "l", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;Ljava/lang/Object;I)V", "", "j", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;)Z", "i", "()V", "h", "next", "()Ljava/lang/Object;", "remove", "e", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/b;", "f", "Ljava/lang/Object;", "lastIteratedElement", "g", "Z", "nextWasInvoked", "I", "expectedModCount", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class d<E> extends c<E> implements Iterator<E>, KMutableIterator {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f30340i = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final b<E> f30341e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private E f30342f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f30343g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30344h;

    public d(@l b<E> bVar) {
        super(bVar.i());
        this.f30341e = bVar;
        this.f30344h = bVar.e();
    }

    private final void h() {
        if (this.f30341e.e() != this.f30344h) {
            throw new ConcurrentModificationException();
        }
    }

    private final void i() {
        if (!this.f30343g) {
            throw new IllegalStateException();
        }
    }

    private final boolean j(e<?> eVar) {
        return eVar.m() == 0;
    }

    private final void l(int i10, e<?> eVar, E e10, int i11) {
        if (j(eVar)) {
            c().get(i11).h(eVar.n(), ArraysKt.ag(eVar.n(), e10));
            g(i11);
            return;
        }
        int iQ = eVar.q(1 << g.f(i10, i11 * 5));
        c().get(i11).h(eVar.n(), iQ);
        Object obj = eVar.n()[iQ];
        if (obj instanceof e) {
            l(i10, (e) obj, e10, i11 + 1);
        } else {
            g(i11);
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.c, java.util.Iterator
    public E next() {
        h();
        E e10 = (E) super.next();
        this.f30342f = e10;
        this.f30343g = true;
        return e10;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.c, java.util.Iterator
    public void remove() {
        i();
        if (hasNext()) {
            E eA = a();
            TypeIntrinsics.a(this.f30341e).remove(this.f30342f);
            l(eA != null ? eA.hashCode() : 0, this.f30341e.i(), eA, 0);
        } else {
            TypeIntrinsics.a(this.f30341e).remove(this.f30342f);
        }
        this.f30342f = null;
        this.f30343g = false;
        this.f30344h = this.f30341e.e();
    }
}