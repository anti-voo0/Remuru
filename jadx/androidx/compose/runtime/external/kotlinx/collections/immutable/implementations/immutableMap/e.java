package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.internal.y0;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: PersistentHashMapContentIterators.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b!\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u0004B;\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005\u0012\u001e\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00028\u0000H\u0004¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u0015R2\u0010\t\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\b0\u00078\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\"\u0010\"\u001a\u00020\f8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/e;", "K", "V", "T", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "node", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/v;", "path", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/v;)V", "", "pathIndex", "g", "(I)I", "", "c", "()V", "a", "b", "()Ljava/lang/Object;", "", "hasNext", "()Z", "next", "[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/v;", "d", "()[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/v;", "I", "e", "()I", "h", "(I)V", "pathLastIndex", "Z", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public abstract class e<K, V, T> implements Iterator<T>, KMappedMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f30266d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final v<K, V, T>[] f30267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f30269c = true;

    public e(@qd.l u<K, V> uVar, @qd.l v<K, V, T>[] vVarArr) {
        this.f30267a = vVarArr;
        vVarArr[0].l(uVar.s(), uVar.p() * 2, 0);
        this.f30268b = 0;
        c();
    }

    private final void a() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
    }

    private final void c() {
        if (this.f30267a[this.f30268b].e()) {
            return;
        }
        for (int i10 = this.f30268b; -1 < i10; i10--) {
            int iG = g(i10);
            if (iG == -1 && this.f30267a[i10].g()) {
                this.f30267a[i10].i();
                iG = g(i10);
            }
            if (iG != -1) {
                this.f30268b = iG;
                return;
            }
            if (i10 > 0) {
                this.f30267a[i10 - 1].i();
            }
            v<K, V, T> vVar = this.f30267a[i10];
            u.f30302e.getClass();
            vVar.l(u.f30304g.s(), 0, 0);
        }
        this.f30269c = false;
    }

    private final int g(int i10) {
        if (this.f30267a[i10].e()) {
            return i10;
        }
        if (!this.f30267a[i10].g()) {
            return -1;
        }
        u<? extends K, ? extends V> uVarB = this.f30267a[i10].b();
        if (i10 == 6) {
            this.f30267a[i10 + 1].l(uVarB.s(), uVarB.s().length, 0);
        } else {
            this.f30267a[i10 + 1].l(uVarB.s(), uVarB.p() * 2, 0);
        }
        return g(i10 + 1);
    }

    protected final K b() {
        a();
        return this.f30267a[this.f30268b].a();
    }

    @qd.l
    protected final v<K, V, T>[] d() {
        return this.f30267a;
    }

    protected final int e() {
        return this.f30268b;
    }

    protected final void h(int i10) {
        this.f30268b = i10;
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f30269c;
    }

    @Override // java.util.Iterator
    public T next() {
        a();
        T next = this.f30267a[this.f30268b].next();
        c();
        return next;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}