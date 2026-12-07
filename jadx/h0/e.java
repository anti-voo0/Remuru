package h0;

import androidx.compose.runtime.internal.y0;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PersistentOrderedSetMutableIterator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\nR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u000fR\u0018\u0010\u0012\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lh0/e;", "E", "Lh0/d;", "", "Lh0/c;", "builder", "<init>", "(Lh0/c;)V", "", "g", "()V", "e", "next", "()Ljava/lang/Object;", "remove", "Lh0/c;", "f", "Ljava/lang/Object;", "lastIteratedElement", "", "Z", "nextWasInvoked", "", "h", "I", "expectedModCount", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class e<E> extends d<E> implements Iterator<E>, KMutableIterator {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f98182i = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private final c<E> f98183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @m
    private E f98184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f98185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f98186h;

    public e(@l c<E> cVar) {
        super(cVar.c(), cVar.e());
        this.f98183e = cVar;
        this.f98186h = cVar.e().g();
    }

    private final void e() {
        if (this.f98183e.e().g() != this.f98186h) {
            throw new ConcurrentModificationException();
        }
    }

    private final void g() {
        if (!this.f98185g) {
            throw new IllegalStateException();
        }
    }

    @Override // h0.d, java.util.Iterator
    public E next() {
        e();
        E e10 = (E) super.next();
        this.f98184f = e10;
        this.f98185g = true;
        return e10;
    }

    @Override // h0.d, java.util.Iterator
    public void remove() {
        g();
        TypeIntrinsics.a(this.f98183e).remove(this.f98184f);
        this.f98184f = null;
        this.f98185g = false;
        this.f98186h = this.f98183e.e().g();
        d(b() - 1);
    }
}