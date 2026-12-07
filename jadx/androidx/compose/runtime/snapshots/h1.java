package androidx.compose.runtime.snapshots;

import androidx.compose.runtime.z5;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableList;
import kotlin.jvm.internal.markers.KMutableListIterator;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: SnapshotStateList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0010)\n\u0002\b\b\n\u0002\u0010+\n\u0002\b\u0018\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0018\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0096\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001f\u0010\u0019J\u0017\u0010 \u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010\u0010J\u001f\u0010 \u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00052\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\"\u0010#J\u001d\u0010\"\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b\"\u0010\u0014J\u000f\u0010$\u001a\u00020\nH\u0016¢\u0006\u0004\b$\u0010\fJ\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%H\u0016¢\u0006\u0004\b&\u0010'J\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000%2\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b&\u0010(J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00028\u0000H\u0016¢\u0006\u0004\b)\u0010\u0010J\u001d\u0010*\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b*\u0010\u0014J\u0017\u0010+\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0017J\u001d\u0010,\u001a\u00020\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0016¢\u0006\u0004\b,\u0010\u0014J \u0010-\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\r\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b-\u0010.J%\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b/\u00100R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u00106\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00105R\u0016\u00108\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00105R$\u0010<\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u00058\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b:\u00105\u001a\u0004\b7\u0010;¨\u0006="}, d2 = {"Landroidx/compose/runtime/snapshots/h1;", "T", "", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "parentList", "", "fromIndex", "toIndex", "<init>", "(Landroidx/compose/runtime/snapshots/SnapshotStateList;II)V", "", "i", "()V", "element", "", "contains", "(Ljava/lang/Object;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "index", "get", "(I)Ljava/lang/Object;", "indexOf", "(Ljava/lang/Object;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "lastIndexOf", "add", "(ILjava/lang/Object;)V", "addAll", "(ILjava/util/Collection;)Z", "clear", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "remove", "removeAll", "e", "retainAll", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "subList", "(II)Ljava/util/List;", "a", "Landroidx/compose/runtime/snapshots/SnapshotStateList;", "b", "()Landroidx/compose/runtime/snapshots/SnapshotStateList;", "I", "offset", "c", "structure", "value", "d", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSnapshotStateList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,511:1\n1740#2,3:512\n1869#2,2:515\n34#3,4:517\n*S KotlinDebug\n*F\n+ 1 SnapshotStateList.kt\nandroidx/compose/runtime/snapshots/SubList\n*L\n355#1:512,3\n365#1:515,2\n498#1:517,4\n*E\n"})
public final class h1<T> implements List<T>, KMutableList {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f31221e = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final SnapshotStateList<T> f31222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f31223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f31224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f31225d;

    /* JADX INFO: compiled from: SnapshotStateList.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0001\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\u0007J\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u0010\u0010\u0010\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0010\u0010\tJ\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0013\u0010\u000e¨\u0006\u0014"}, d2 = {"androidx/compose/runtime/snapshots/h1$a", "", "", "hasPrevious", "()Z", "", "nextIndex", "()I", "previous", "()Ljava/lang/Object;", "previousIndex", "element", "", "a", "(Ljava/lang/Object;)Ljava/lang/Void;", "hasNext", "next", "b", "()Ljava/lang/Void;", "c", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements ListIterator<T>, KMutableListIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref.IntRef f31226a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ h1<T> f31227b;

        a(Ref.IntRef intRef, h1<T> h1Var) {
            this.f31226a = intRef;
            this.f31227b = h1Var;
        }

        public Void a(T t10) {
            j0.d();
            throw null;
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            j0.d();
            throw null;
        }

        public Void b() {
            j0.d();
            throw null;
        }

        public Void c(T t10) {
            j0.d();
            throw null;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f31226a.f108334a < this.f31227b.size() - 1;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f31226a.f108334a >= 0;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public T next() {
            int i10 = this.f31226a.f108334a + 1;
            j0.t(i10, this.f31227b.size());
            this.f31226a.f108334a = i10;
            return this.f31227b.get(i10);
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f31226a.f108334a + 1;
        }

        @Override // java.util.ListIterator
        public T previous() {
            int i10 = this.f31226a.f108334a;
            j0.t(i10, this.f31227b.size());
            this.f31226a.f108334a = i10 - 1;
            return this.f31227b.get(i10);
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f31226a.f108334a;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            j0.d();
            throw null;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            j0.d();
            throw null;
        }
    }

    public h1(@qd.l SnapshotStateList<T> snapshotStateList, int i10, int i11) {
        this.f31222a = snapshotStateList;
        this.f31223b = i10;
        this.f31224c = j0.l(snapshotStateList);
        this.f31225d = i11 - i10;
    }

    private final void i() {
        if (j0.l(this.f31222a) != this.f31224c) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(T t10) {
        i();
        this.f31222a.add(this.f31223b + this.f31225d, t10);
        this.f31225d++;
        this.f31224c = j0.l(this.f31222a);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(@qd.l Collection<? extends T> collection) {
        return addAll(this.f31225d, collection);
    }

    @qd.l
    public final SnapshotStateList<T> b() {
        return this.f31222a;
    }

    public int c() {
        return this.f31225d;
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        if (this.f31225d > 0) {
            i();
            SnapshotStateList<T> snapshotStateList = this.f31222a;
            int i10 = this.f31223b;
            snapshotStateList.o(i10, this.f31225d + i10);
            this.f31225d = 0;
            this.f31224c = j0.l(this.f31222a);
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@qd.l Collection<?> collection) {
        Collection<?> collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public T e(int i10) {
        i();
        T tN = this.f31222a.n(this.f31223b + i10);
        this.f31225d--;
        this.f31224c = j0.l(this.f31222a);
        return tN;
    }

    @Override // java.util.List
    public T get(int i10) {
        i();
        j0.t(i10, this.f31225d);
        return this.f31222a.get(this.f31223b + i10);
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        i();
        int i10 = this.f31223b;
        Iterator<Integer> it = RangesKt.W1(i10, this.f31225d + i10).iterator();
        while (it.hasNext()) {
            int iB = ((IntIterator) it).b();
            if (Intrinsics.g(obj, this.f31222a.get(iB))) {
                return iB - this.f31223b;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f31225d == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<T> iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        i();
        int i10 = this.f31223b + this.f31225d;
        do {
            i10--;
            if (i10 < this.f31223b) {
                return -1;
            }
        } while (!Intrinsics.g(obj, this.f31222a.get(i10)));
        return i10 - this.f31223b;
    }

    @Override // java.util.List
    @qd.l
    public ListIterator<T> listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final /* bridge */ T remove(int i10) {
        return e(i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(@qd.l Collection<?> collection) {
        Iterator<?> it = collection.iterator();
        while (true) {
            boolean z10 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z10) {
                    z10 = true;
                }
            }
            return z10;
        }
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(@qd.l Collection<?> collection) {
        i();
        SnapshotStateList<T> snapshotStateList = this.f31222a;
        int i10 = this.f31223b;
        int iS = snapshotStateList.s(collection, i10, this.f31225d + i10);
        if (iS > 0) {
            this.f31224c = j0.l(this.f31222a);
            this.f31225d -= iS;
        }
        return iS > 0;
    }

    @Override // java.util.List
    public T set(int i10, T t10) {
        j0.t(i10, this.f31225d);
        i();
        T t11 = this.f31222a.set(i10 + this.f31223b, t10);
        this.f31224c = j0.l(this.f31222a);
        return t11;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f31225d;
    }

    @Override // java.util.List
    @qd.l
    public List<T> subList(int i10, int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= this.f31225d)) {
            z5.d("fromIndex or toIndex are out of bounds");
        }
        i();
        SnapshotStateList<T> snapshotStateList = this.f31222a;
        int i12 = this.f31223b;
        return new h1(snapshotStateList, i10 + i12, i11 + i12);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    @Override // java.util.List
    @qd.l
    public ListIterator<T> listIterator(int i10) {
        i();
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.f108334a = i10 - 1;
        return new a(intRef, this);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        e(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.b(this, tArr);
    }

    @Override // java.util.List
    public boolean addAll(int i10, @qd.l Collection<? extends T> collection) {
        i();
        boolean zAddAll = this.f31222a.addAll(i10 + this.f31223b, collection);
        if (zAddAll) {
            this.f31225d = collection.size() + this.f31225d;
            this.f31224c = j0.l(this.f31222a);
        }
        return zAddAll;
    }

    @Override // java.util.List
    public void add(int i10, T t10) {
        i();
        this.f31222a.add(this.f31223b + i10, t10);
        this.f31225d++;
        this.f31224c = j0.l(this.f31222a);
    }
}