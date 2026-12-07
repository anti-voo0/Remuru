package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap;

import androidx.compose.runtime.internal.y0;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;

/* JADX INFO: compiled from: PersistentHashMapBuilderContentIterators.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\b\u0012\u0004\u0012\u00028\u00020\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005B;\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006\u0012\u001e\u0010\n\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\u000e\u0010\u0010\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f2\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u001b\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u0001¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010*\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006+"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/g;", "K", "V", "T", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/e;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "builder", "", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/v;", "path", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;[Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/v;)V", "", "keyHash", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;", "node", "key", "pathIndex", "", "l", "(ILandroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/u;Ljava/lang/Object;I)V", "j", "()V", "i", "next", "()Ljava/lang/Object;", "remove", "newValue", "m", "(Ljava/lang/Object;Ljava/lang/Object;)V", "e", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "f", "Ljava/lang/Object;", "lastIteratedKey", "", "g", "Z", "nextWasInvoked", "h", "I", "expectedModCount", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public class g<K, V, T> extends e<K, V, T> implements Iterator<T>, KMutableIterator {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f30277i = 8;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final f<K, V> f30278e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private K f30279f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f30280g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30281h;

    public g(@qd.l f<K, V> fVar, @qd.l v<K, V, T>[] vVarArr) {
        super(fVar.h(), vVarArr);
        this.f30278e = fVar;
        this.f30281h = fVar.g();
    }

    private final void i() {
        if (this.f30278e.g() != this.f30281h) {
            throw new ConcurrentModificationException();
        }
    }

    private final void j() {
        if (!this.f30280g) {
            throw new IllegalStateException();
        }
    }

    private final void l(int i10, u<?, ?> uVar, K k10, int i11) {
        int i12 = i11 * 5;
        if (i12 > 30) {
            d()[i11].l(uVar.s(), uVar.s().length, 0);
            while (!Intrinsics.g(d()[i11].a(), k10)) {
                d()[i11].h();
            }
            h(i11);
            return;
        }
        int iF = 1 << y.f(i10, i12);
        if (uVar.t(iF)) {
            d()[i11].l(uVar.s(), uVar.p() * 2, uVar.q(iF));
            h(i11);
        } else {
            int iR = uVar.R(iF);
            u<?, ?> uVarQ = uVar.Q(iR);
            d()[i11].l(uVar.s(), uVar.p() * 2, iR);
            l(i10, uVarQ, k10, i11 + 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void m(K k10, V v10) {
        if (this.f30278e.containsKey(k10)) {
            if (hasNext()) {
                Object objB = b();
                this.f30278e.put(k10, v10);
                l(objB != null ? objB.hashCode() : 0, this.f30278e.h(), objB, 0);
            } else {
                this.f30278e.put(k10, v10);
            }
            this.f30281h = this.f30278e.g();
        }
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e, java.util.Iterator
    public T next() {
        i();
        this.f30279f = (K) b();
        this.f30280g = true;
        return (T) super.next();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.e, java.util.Iterator
    public void remove() {
        j();
        if (hasNext()) {
            Object objB = b();
            TypeIntrinsics.k(this.f30278e).remove(this.f30279f);
            l(objB != null ? objB.hashCode() : 0, this.f30278e.h(), objB, 0);
        } else {
            TypeIntrinsics.k(this.f30278e).remove(this.f30279f);
        }
        this.f30279f = null;
        this.f30280g = false;
        this.f30281h = this.f30278e.g();
    }
}