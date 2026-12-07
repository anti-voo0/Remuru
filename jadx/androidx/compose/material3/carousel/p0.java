package androidx.compose.material3.carousel;

import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: KeylineList.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010*\n\u0002\b(\b\u0001\u0018\u0000 S2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001TB\u0017\b\u0000\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\t¢\u0006\u0004\b\u0015\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u0002H\u0096\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u001e\u0010!\u001a\u00020\u00062\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0096\u0001¢\u0006\u0004\b!\u0010\"J\u0018\u0010$\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u000eH\u0096\u0003¢\u0006\u0004\b$\u0010%J\u0018\u0010&\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0006H\u0096\u0001¢\u0006\u0004\b(\u0010\bJ\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020)H\u0096\u0003¢\u0006\u0004\b*\u0010+J\u0018\u0010,\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0002H\u0096\u0001¢\u0006\u0004\b,\u0010'J\u0016\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020-H\u0096\u0001¢\u0006\u0004\b.\u0010/J\u001e\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020-2\u0006\u0010#\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b.\u00100J&\u00103\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u00101\u001a\u00020\u000e2\u0006\u00102\u001a\u00020\u000eH\u0096\u0001¢\u0006\u0004\b3\u00104R\u0017\u00108\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001bR\u0017\u0010;\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\b:\u0010\u001bR\u0017\u0010>\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b=\u0010\u001bR\u0017\u0010A\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b?\u00106\u001a\u0004\b@\u0010\u001bR\u0017\u0010D\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bB\u00106\u001a\u0004\bC\u0010\u001bR\u0017\u0010G\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\bE\u00106\u001a\u0004\bF\u0010\u001bR\u0011\u0010I\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b6\u0010HR\u0011\u0010K\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bJ\u0010HR\u0011\u0010M\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bL\u0010HR\u0011\u0010O\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bN\u0010HR\u0011\u0010Q\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\bP\u0010HR\u0014\u0010\r\u001a\u00020\u000e8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\bR\u0010\u001b¨\u0006U"}, d2 = {"Landroidx/compose/material3/carousel/p0;", "", "Landroidx/compose/material3/carousel/o0;", "keylines", "<init>", "(Ljava/util/List;)V", "", "Q", "()Z", "", "carouselMainAxisSize", "S", "(F)Z", "size", "", "m", "(F)I", "U", "unadjustedOffset", "z", "(F)Landroidx/compose/material3/carousel/o0;", "x", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "element", "l", "(Landroidx/compose/material3/carousel/o0;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "index", "n", "(I)Landroidx/compose/material3/carousel/o0;", "O", "(Landroidx/compose/material3/carousel/o0;)I", "isEmpty", "", "iterator", "()Ljava/util/Iterator;", "X", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "b", "I", "J", "pivotIndex", "c", "t", "firstNonAnchorIndex", "d", "G", "lastNonAnchorIndex", "e", "q", "firstFocalIndex", "f", "E", "lastFocalIndex", "g", "w", "focalCount", "()Landroidx/compose/material3/carousel/o0;", "pivot", "s", "firstNonAnchor", "F", "lastNonAnchor", "o", "firstFocal", "B", "lastFocal", "M", "h", "a", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nKeylineList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeylineList.kt\nandroidx/compose/material3/carousel/KeylineList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,569:1\n360#2,7:570\n360#2,7:577\n388#2,7:584\n360#2,7:591\n388#2,7:598\n295#2,2:605\n295#2,2:607\n117#3,2:609\n34#3,6:611\n119#3:617\n70#3,6:618\n34#3,6:624\n*S KotlinDebug\n*F\n+ 1 KeylineList.kt\nandroidx/compose/material3/carousel/KeylineList\n*L\n72#1:570,7\n82#1:577,7\n96#1:584,7\n110#1:591,7\n128#1:598,7\n183#1:605,2\n197#1:607,2\n220#1:609,2\n220#1:611,6\n220#1:617\n228#1:618,6\n235#1:624,6\n*E\n"})
public final class p0 implements List<o0>, KMappedMarker {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f20940i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final /* synthetic */ List<o0> f20942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f20943b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20944c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f20945d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f20946e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f20947f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final int f20948g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f20939h = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private static final p0 f20941j = new p0(EmptyList.f107855a);

    /* JADX INFO: compiled from: KeylineList.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/material3/carousel/p0$a;", "", "<init>", "()V", "Landroidx/compose/material3/carousel/p0;", "Empty", "Landroidx/compose/material3/carousel/p0;", "a", "()Landroidx/compose/material3/carousel/p0;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final p0 a() {
            return p0.f20941j;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public p0(@qd.l List<o0> list) {
        int iNextIndex;
        int iNextIndex2;
        this.f20942a = list;
        Iterator<o0> it = iterator();
        int i10 = 0;
        int i11 = 0;
        while (true) {
            iNextIndex = -1;
            if (!it.hasNext()) {
                i11 = -1;
                break;
            } else if (it.next().p()) {
                break;
            } else {
                i11++;
            }
        }
        this.f20943b = i11;
        Iterator<o0> it2 = iterator();
        int i12 = 0;
        while (true) {
            if (!it2.hasNext()) {
                i12 = -1;
                break;
            } else if (!it2.next().n()) {
                break;
            } else {
                i12++;
            }
        }
        this.f20944c = i12;
        ListIterator<o0> listIterator = listIterator(size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                iNextIndex2 = -1;
                break;
            } else if (!listIterator.previous().n()) {
                iNextIndex2 = listIterator.nextIndex();
                break;
            }
        }
        this.f20945d = iNextIndex2;
        Iterator<o0> it3 = iterator();
        while (true) {
            if (!it3.hasNext()) {
                i10 = -1;
                break;
            } else if (it3.next().o()) {
                break;
            } else {
                i10++;
            }
        }
        this.f20946e = i10;
        ListIterator<o0> listIterator2 = listIterator(size());
        while (true) {
            if (!listIterator2.hasPrevious()) {
                break;
            } else if (listIterator2.previous().o()) {
                iNextIndex = listIterator2.nextIndex();
                break;
            }
        }
        this.f20947f = iNextIndex;
        this.f20948g = (iNextIndex - this.f20946e) + 1;
    }

    @qd.l
    public final o0 B() {
        o0 o0Var = (o0) CollectionsKt.b3(this, this.f20947f);
        if (o0Var != null) {
            return o0Var;
        }
        throw new NoSuchElementException("All KeylineLists must have at least one focal keyline");
    }

    public final int E() {
        return this.f20947f;
    }

    @qd.l
    public final o0 F() {
        return get(this.f20945d);
    }

    public final int G() {
        return this.f20945d;
    }

    @qd.l
    public final o0 I() {
        return get(this.f20943b);
    }

    public final int J() {
        return this.f20943b;
    }

    public int M() {
        return this.f20942a.size();
    }

    public int O(@qd.l o0 o0Var) {
        return this.f20942a.indexOf(o0Var);
    }

    public final boolean Q() {
        return o().k() - (o().l() / ((float) 2)) >= 0.0f && o().equals(get(this.f20944c));
    }

    public final boolean S(float f10) {
        return (B().l() / ((float) 2)) + B().k() <= f10 && B().equals(get(this.f20945d));
    }

    public final int U(float f10) {
        Integer next;
        Iterator<Integer> it = RangesKt.k0(this.f20946e - 1, 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (get(next.intValue()).l() == f10) {
                break;
            }
        }
        Integer num = next;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public int X(@qd.l o0 o0Var) {
        return this.f20942a.lastIndexOf(o0Var);
    }

    public o0 Y(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public o0 a0() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i10, o0 o0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection<? extends o0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void c(int i10, o0 o0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public o0 c0() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof o0)) {
            return false;
        }
        return this.f20942a.contains((o0) obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@qd.l Collection<?> collection) {
        return this.f20942a.containsAll(collection);
    }

    public boolean e(o0 o0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public o0 e0(int i10, o0 o0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        if (this.f20942a.size() != p0Var.f20942a.size()) {
            return false;
        }
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!Intrinsics.g(get(i10), p0Var.get(i10))) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public int hashCode() {
        int size = size();
        int iHashCode = 0;
        for (int i10 = 0; i10 < size; i10++) {
            iHashCode += get(i10).hashCode() * 31;
        }
        return iHashCode;
    }

    public void i(o0 o0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof o0)) {
            return -1;
        }
        return this.f20942a.indexOf((o0) obj);
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f20942a.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<o0> iterator() {
        return this.f20942a.iterator();
    }

    public void j(o0 o0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean l(@qd.l o0 o0Var) {
        return this.f20942a.contains(o0Var);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof o0)) {
            return -1;
        }
        return this.f20942a.lastIndexOf((o0) obj);
    }

    @Override // java.util.List
    @qd.l
    public ListIterator<o0> listIterator() {
        return this.f20942a.listIterator();
    }

    public final int m(float f10) {
        Integer next;
        Iterator<Integer> it = new IntRange(this.f20947f, CollectionsKt.L(this), 1).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (get(next.intValue()).l() == f10) {
                break;
            }
        }
        Integer num = next;
        return num != null ? num.intValue() : CollectionsKt.L(this);
    }

    @Override // java.util.List
    @qd.l
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public o0 get(int i10) {
        return this.f20942a.get(i10);
    }

    @qd.l
    public final o0 o() {
        o0 o0Var = (o0) CollectionsKt.b3(this, this.f20946e);
        if (o0Var != null) {
            return o0Var;
        }
        throw new NoSuchElementException("All KeylineLists must have at least one focal keyline");
    }

    public final int q() {
        return this.f20946e;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ o0 remove(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeFirst() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ Object removeLast() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public void replaceAll(UnaryOperator<o0> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @qd.l
    public final o0 s() {
        return get(this.f20944c);
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ o0 set(int i10, o0 o0Var) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f20942a.size();
    }

    @Override // java.util.List
    public void sort(Comparator<? super o0> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @qd.l
    public List<o0> subList(int i10, int i11) {
        return this.f20942a.subList(i10, i11);
    }

    public final int t() {
        return this.f20944c;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    public final int w() {
        return this.f20948g;
    }

    @qd.l
    public final o0 x(float f10) {
        o0 o0Var;
        int size = size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                o0Var = null;
                break;
            }
            o0Var = get(i10);
            if (o0Var.m() >= f10) {
                break;
            }
            i10++;
        }
        o0 o0Var2 = o0Var;
        return o0Var2 == null ? (o0) CollectionsKt.u3(this) : o0Var2;
    }

    @qd.l
    public final o0 z(float f10) {
        int size = size() - 1;
        if (size >= 0) {
            while (true) {
                int i10 = size - 1;
                o0 o0Var = get(size);
                if (o0Var.m() < f10) {
                    return o0Var;
                }
                if (i10 < 0) {
                    break;
                }
                size = i10;
            }
        }
        return (o0) CollectionsKt.G2(this);
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends o0> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @qd.l
    public ListIterator<o0> listIterator(int i10) {
        return this.f20942a.listIterator(i10);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.b(this, tArr);
    }
}