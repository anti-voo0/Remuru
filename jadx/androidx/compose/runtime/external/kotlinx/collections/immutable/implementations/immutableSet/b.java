package androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet;

import androidx.compose.runtime.external.kotlinx.collections.immutable.i;
import androidx.compose.runtime.internal.y0;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: PersistentHashSetBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\t\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u001d\u0010\u0011\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001aH\u0096\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR$\u0010%\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R0\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000&2\f\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000&8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010)R$\u00100\u001a\u00020+2\u0006\u0010 \u001a\u00020+8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R*\u00103\u001a\u00020+2\u0006\u0010 \u001a\u00020+8\u0016@VX\u0096\u000e¢\u0006\u0012\n\u0004\b.\u0010-\u001a\u0004\b!\u0010/\"\u0004\b1\u00102¨\u00064"}, d2 = {"Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/b;", "E", "Lkotlin/collections/AbstractMutableSet;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/i$a;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/a;", "set", "<init>", "(Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/a;)V", "c", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/a;", "element", "", "contains", "(Ljava/lang/Object;)Z", "add", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "retainAll", "removeAll", "containsAll", "remove", "", "clear", "()V", "", "iterator", "()Ljava/util/Iterator;", "a", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/a;", "Li0/f;", "value", "b", "Li0/f;", "j", "()Li0/f;", "ownership", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "i", "()Landroidx/compose/runtime/external/kotlinx/collections/immutable/implementations/immutableSet/e;", "node", "", "d", "I", "e", "()I", "modCount", "l", "(I)V", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public final class b<E> extends AbstractMutableSet<E> implements i.a<E> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f30330f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private a<E> f30331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private i0.f f30332b = new i0.f();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private e<E> f30333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30335e;

    public b(@l a<E> aVar) {
        this.f30331a = aVar;
        this.f30333c = aVar.j();
        this.f30335e = this.f30331a.c();
    }

    @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean add(E e10) {
        int iB = b();
        this.f30333c = this.f30333c.u(e10 != null ? e10.hashCode() : 0, e10, 0, this);
        return iB != b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean addAll(@l Collection<? extends E> collection) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        a<E> aVarBuild = collection instanceof a ? (a) collection : null;
        if (aVarBuild == null) {
            b bVar = collection instanceof b ? (b) collection : null;
            aVarBuild = bVar != null ? bVar.build() : null;
        }
        if (aVarBuild == null) {
            return super.addAll(collection);
        }
        i0.b bVar2 = new i0.b(0, 1, defaultConstructorMarker);
        int iB = b();
        e<E> eVarV = this.f30333c.v(aVarBuild.j(), 0, bVar2, this);
        int size = (collection.size() + iB) - bVar2.d();
        if (iB != size) {
            this.f30333c = eVarV;
            l(size);
        }
        return iB != b();
    }

    @Override // kotlin.collections.AbstractMutableSet
    public int b() {
        return this.f30335e;
    }

    @Override // androidx.compose.runtime.external.kotlinx.collections.immutable.i.a, androidx.compose.runtime.external.kotlinx.collections.immutable.f.a
    @l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a<E> build() {
        a<E> aVar;
        if (this.f30333c == this.f30331a.j()) {
            aVar = this.f30331a;
        } else {
            this.f30332b = new i0.f();
            aVar = new a<>(this.f30333c, b());
        }
        this.f30331a = aVar;
        return aVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public void clear() {
        e.f30345d.getClass();
        e<E> eVar = e.f30347f;
        Intrinsics.n(eVar, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder>");
        this.f30333c = eVar;
        l(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean contains(Object obj) {
        return this.f30333c.i(obj != null ? obj.hashCode() : 0, obj, 0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean containsAll(@l Collection<?> collection) {
        return collection instanceof a ? this.f30333c.j(((a) collection).j(), 0) : collection instanceof b ? this.f30333c.j(((b) collection).f30333c, 0) : super.containsAll(collection);
    }

    public final int e() {
        return this.f30334d;
    }

    @l
    public final e<E> i() {
        return this.f30333c;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    @l
    public Iterator<E> iterator() {
        return new d(this);
    }

    @l
    public final i0.f j() {
        return this.f30332b;
    }

    public void l(int i10) {
        this.f30335e = i10;
        this.f30334d++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean remove(Object obj) {
        int iB = b();
        this.f30333c = this.f30333c.E(obj != null ? obj.hashCode() : 0, obj, 0, this);
        return iB != b();
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean removeAll(@l Collection<?> collection) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        a<E> aVarBuild = collection instanceof a ? (a) collection : null;
        if (aVarBuild == null) {
            b bVar = collection instanceof b ? (b) collection : null;
            aVarBuild = bVar != null ? bVar.build() : null;
        }
        if (aVarBuild == null) {
            return super.removeAll(collection);
        }
        i0.b bVar2 = new i0.b(0, 1, defaultConstructorMarker);
        int iB = b();
        Object objF = this.f30333c.F(aVarBuild.j(), 0, bVar2, this);
        int iD = iB - bVar2.d();
        if (iD == 0) {
            clear();
        } else if (iD != iB) {
            Intrinsics.n(objF, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder>");
            this.f30333c = (e) objF;
            l(iD);
        }
        return iB != b();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public boolean retainAll(@l Collection<?> collection) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        a<E> aVarBuild = collection instanceof a ? (a) collection : null;
        if (aVarBuild == null) {
            b bVar = collection instanceof b ? (b) collection : null;
            aVarBuild = bVar != null ? bVar.build() : null;
        }
        if (aVarBuild == null) {
            return super.retainAll(collection);
        }
        i0.b bVar2 = new i0.b(0, 1, defaultConstructorMarker);
        int iB = b();
        Object objH = this.f30333c.H(aVarBuild.j(), 0, bVar2, this);
        int iD = bVar2.d();
        if (iD == 0) {
            clear();
        } else if (iD != iB) {
            Intrinsics.n(objH, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.TrieNode<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableSet.PersistentHashSetBuilder>");
            this.f30333c = (e) objH;
            l(iD);
        }
        return iB != b();
    }
}