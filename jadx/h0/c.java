package h0;

import androidx.compose.runtime.external.kotlinx.collections.immutable.i;
import androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.f;
import androidx.compose.runtime.internal.y0;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PersistentOrderedSetBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR&\u0010(\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020#0\"8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0014\u0010+\u001a\u00020)8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010*¨\u0006,"}, d2 = {"Lh0/c;", "E", "Lkotlin/collections/AbstractMutableSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i$a;", "Lh0/b;", "set", "<init>", "(Lh0/b;)V", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;", "build", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/i;", "element", "", "contains", "(Ljava/lang/Object;)Z", "add", "remove", "", "clear", "()V", "", "iterator", "()Ljava/util/Iterator;", "a", "Lh0/b;", "", "b", "Ljava/lang/Object;", "c", "()Ljava/lang/Object;", "i", "(Ljava/lang/Object;)V", "firstElement", "lastElement", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "Lh0/a;", "d", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "e", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableMap/f;", "hashMapBuilder", "", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class c<E> extends AbstractMutableSet<E> implements i.a<E> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f98173e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private b<E> f98174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @m
    private Object f98175b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @m
    private Object f98176c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    private final f<E, a> f98177d;

    public c(@l b<E> bVar) {
        this.f98174a = bVar;
        this.f98175b = bVar.j();
        this.f98176c = this.f98174a.m();
        this.f98177d = this.f98174a.l().builder();
    }

    @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e10) {
        if (this.f98177d.containsKey(e10)) {
            return false;
        }
        if (isEmpty()) {
            this.f98175b = e10;
            this.f98176c = e10;
            this.f98177d.put(e10, new a());
            return true;
        }
        a aVar = this.f98177d.get(this.f98176c);
        Intrinsics.m(aVar);
        this.f98177d.put((E) this.f98176c, aVar.e(e10));
        this.f98177d.put(e10, new a(this.f98176c));
        this.f98176c = e10;
        return true;
    }

    @Override // kotlin.collections.AbstractMutableSet
    public int b() {
        return this.f98177d.c();
    }

    @m
    public final Object c() {
        return this.f98175b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        this.f98177d.clear();
        i0.c cVar = i0.c.f98396a;
        this.f98175b = cVar;
        this.f98176c = cVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f98177d.containsKey(obj);
    }

    @l
    public final f<E, a> e() {
        return this.f98177d;
    }

    public final void i(@m Object obj) {
        this.f98175b = obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @l
    public Iterator<E> iterator() {
        return new e(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        a aVarRemove = this.f98177d.remove(obj);
        if (aVarRemove == null) {
            return false;
        }
        if (aVarRemove.b()) {
            a aVar = this.f98177d.get(aVarRemove.d());
            Intrinsics.m(aVar);
            this.f98177d.put((E) aVarRemove.d(), aVar.e(aVarRemove.c()));
        } else {
            this.f98175b = aVarRemove.c();
        }
        if (!aVarRemove.a()) {
            this.f98176c = aVarRemove.d();
            return true;
        }
        a aVar2 = this.f98177d.get(aVarRemove.c());
        Intrinsics.m(aVar2);
        this.f98177d.put((E) aVarRemove.c(), aVar2.f(aVarRemove.d()));
        return true;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.f.a
    @l
    public i<E> build() {
        b<E> bVar;
        androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.d<E, a> dVarE = this.f98177d.build();
        if (dVarE == this.f98174a.l()) {
            this.f98174a.j();
            this.f98174a.m();
            bVar = this.f98174a;
        } else {
            bVar = new b<>(this.f98175b, this.f98176c, dVarE);
        }
        this.f98174a = bVar;
        return bVar;
    }
}