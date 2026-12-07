package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.persistentOrderedMap;

import androidx.compose.runtime.internal.y0;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: PersistentOrderedMapBuilderContentIterators.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\t\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00040\u0003B%\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0010\u0010\u0011\u001a\u00020\u0010H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\f\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R$\u0010\u001e\u001a\u0004\u0018\u00010\u00058\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0016\u0010 \u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\"\u0010)\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b%\u0010#\u001a\u0004\b\"\u0010&\"\u0004\b'\u0010(¨\u0006*"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/i;", "K", "V", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "", "nextKey", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/d;", "builder", "<init>", "(Ljava/lang/Object;Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/d;)V", "", "b", "()V", "c", "a", "", "hasNext", "()Z", "h", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/a;", "remove", "Ljava/lang/Object;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/d;", "d", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/persistentOrderedMap/d;", "g", "()Ljava/lang/Object;", "j", "(Ljava/lang/Object;)V", "lastIteratedKey", "Z", "nextWasInvoked", "", "e", "I", "expectedModCount", "f", "()I", "i", "(I)V", "index", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public class i<K, V> implements Iterator<a<V>>, KMutableIterator {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f30384g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private Object f30385a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final d<K, V> f30386b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Object f30387c = i0.c.f98396a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f30388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30390f;

    public i(@qd.m Object obj, @qd.l d<K, V> dVar) {
        this.f30385a = obj;
        this.f30386b = dVar;
        this.f30389e = dVar.g().g();
    }

    private final void a() {
        if (this.f30386b.g().g() != this.f30389e) {
            throw new ConcurrentModificationException();
        }
    }

    private final void b() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    private final void c() {
        if (!this.f30388d) {
            throw new IllegalStateException();
        }
    }

    @qd.l
    public final d<K, V> d() {
        return this.f30386b;
    }

    public final int e() {
        return this.f30390f;
    }

    @qd.m
    public final Object g() {
        return this.f30387c;
    }

    @Override // java.util.Iterator
    @qd.l
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public a<V> next() {
        a();
        b();
        this.f30387c = this.f30385a;
        this.f30388d = true;
        this.f30390f++;
        V v10 = this.f30386b.g().get(this.f30385a);
        if (v10 == null) {
            throw new ConcurrentModificationException(androidx.camera.core.impl.d.a(new StringBuilder("Hash code of a key ("), this.f30385a, ") has changed after it was added to the persistent map."));
        }
        a<V> aVar = (a) v10;
        this.f30385a = aVar.c();
        return aVar;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f30390f < this.f30386b.c();
    }

    public final void i(int i10) {
        this.f30390f = i10;
    }

    public final void j(@qd.m Object obj) {
        this.f30387c = obj;
    }

    @Override // java.util.Iterator
    public void remove() {
        c();
        TypeIntrinsics.k(this.f30386b).remove(this.f30387c);
        this.f30387c = null;
        this.f30388d = false;
        this.f30389e = this.f30386b.g().g();
        this.f30390f--;
    }
}