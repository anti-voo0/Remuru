package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: HitTestResult.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u001e\n\u0002\b\t\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010*\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002E\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0004J\u001d\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0086\b¢\u0006\u0004\b\u001d\u0010\u001eJ6\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0086\b¢\u0006\u0004\b\u001f\u0010 J>\u0010\"\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\u0006\u0010!\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0086\b¢\u0006\u0004\b\"\u0010#J+\u0010$\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001b¢\u0006\u0004\b$\u0010\u001eJ3\u0010%\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00112\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001b¢\u0006\u0004\b%\u0010 J\u001e\u0010'\u001a\u00020\n2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0\u001bH\u0086\b¢\u0006\u0004\b'\u0010(J\u0018\u0010*\u001a\u00020\u00112\u0006\u0010)\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010.\u001a\u00020\u00112\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0018\u00101\u001a\u00020\u00022\u0006\u00100\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0002H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0011H\u0016¢\u0006\u0004\b5\u0010\u0013J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020\u000206H\u0096\u0002¢\u0006\u0004\b7\u00108J\u0017\u00109\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0002H\u0016¢\u0006\u0004\b9\u00104J\u0015\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u001d\u0010;\u001a\b\u0012\u0004\u0012\u00020\u00020:2\u0006\u00100\u001a\u00020\bH\u0016¢\u0006\u0004\b;\u0010=J%\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010>\u001a\u00020\b2\u0006\u0010?\u001a\u00020\bH\u0016¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\n¢\u0006\u0004\bB\u0010\u0004R\u001c\u0010G\u001a\b\u0012\u0004\u0012\u00020D0C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010J\u001a\u00020H8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010IR\u0016\u0010L\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u00103R\u0014\u0010O\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bM\u0010N¨\u0006P"}, d2 = {"Landroidx/compose/ui/node/w;", "", "Landroidx/compose/ui/g0$d;", "<init>", "()V", "Landroidx/compose/ui/node/r;", "t", "()J", "", "depth", "", "U", "(I)V", "startDepth", "endDepth", "X", "(II)V", "", "z", "()Z", "b", "", "distanceFromEdge", "isInLayer", "J", "(FZ)Z", "node", "Lkotlin/Function0;", "childHitTest", "B", "(Landroidx/compose/ui/g0$d;ZLkotlin/jvm/functions/Function0;)V", "F", "(Landroidx/compose/ui/g0$d;FZLkotlin/jvm/functions/Function0;)V", "isInExpandedBounds", "G", "(Landroidx/compose/ui/g0$d;FZZLkotlin/jvm/functions/Function0;)V", "E", "c0", "block", "a0", "(Lkotlin/jvm/functions/Function0;)V", "element", "s", "(Landroidx/compose/ui/g0$d;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "index", "w", "(I)Landroidx/compose/ui/g0$d;", "I", "(Landroidx/compose/ui/g0$d;)I", "isEmpty", "", "iterator", "()Ljava/util/Iterator;", "M", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "clear", "Landroidx/collection/n2;", "", "a", "Landroidx/collection/n2;", "values", "Landroidx/collection/f2;", "Landroidx/collection/f2;", "distanceFromEdgeAndFlags", "c", "hitDepth", "x", "()I", "size", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nHitTestResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n100#1:408\n113#1,10:409\n113#1,10:419\n113#1,10:429\n113#1,10:439\n113#1,10:449\n100#1:459\n113#1,10:460\n100#1:470\n113#1,10:471\n1869#2,2:481\n*S KotlinDebug\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult\n*L\n92#1:408\n92#1:409,10\n100#1:419,10\n131#1:429,10\n144#1:439,10\n156#1:449,10\n176#1:459\n176#1:460,10\n194#1:470\n194#1:471,10\n246#1:481,2\n*E\n"})
public final class w implements List<g0.d>, KMappedMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f34846d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.collection.n2<Object> f34847a = new androidx.collection.n2<>(16, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.collection.f2 f34848b = new androidx.collection.f2(16, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f34849c = -1;

    /* JADX INFO: compiled from: HitTestResult.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\n\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010*\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u0014J\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u001c\u0010\u001eJ%\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u0003H\u0016¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R\u0014\u0010*\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b)\u0010&¨\u0006+"}, d2 = {"Landroidx/compose/ui/node/w$b;", "", "Landroidx/compose/ui/g0$d;", "", "minIndex", "maxIndex", "<init>", "(Landroidx/compose/ui/node/w;II)V", "element", "", "j", "(Landroidx/compose/ui/g0$d;)Z", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "index", "l", "(I)Landroidx/compose/ui/g0$d;", "q", "(Landroidx/compose/ui/g0$d;)I", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "s", "", "listIterator", "()Ljava/util/ListIterator;", "(I)Ljava/util/ListIterator;", "fromIndex", "toIndex", "subList", "(II)Ljava/util/List;", "a", "I", "n", "()I", "b", "m", "o", "size", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nHitTestResult.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult$SubList\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,407:1\n1869#2,2:408\n*S KotlinDebug\n*F\n+ 1 HitTestResult.kt\nandroidx/compose/ui/node/HitTestResult$SubList\n*L\n320#1:408,2\n*E\n"})
    private final class b implements List<g0.d>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f34854a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f34855b;

        public b(int i10, int i11) {
            this.f34854a = i10;
            this.f34855b = i11;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ void add(int i10, g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public boolean addAll(int i10, Collection<? extends g0.d> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addFirst(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* bridge */ /* synthetic */ void addLast(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public void b(int i10, g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public boolean c(g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public void clear() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ boolean contains(Object obj) {
            if (obj instanceof g0.d) {
                return j((g0.d) obj);
            }
            return false;
        }

        @Override // java.util.List, java.util.Collection
        public boolean containsAll(@qd.l Collection<?> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!contains((g0.d) it.next())) {
                    return false;
                }
            }
            return true;
        }

        public void e(g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public void i(g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        public final /* bridge */ int indexOf(Object obj) {
            if (obj instanceof g0.d) {
                return q((g0.d) obj);
            }
            return -1;
        }

        @Override // java.util.List, java.util.Collection
        public boolean isEmpty() {
            return o() == 0;
        }

        @Override // java.util.List, java.util.Collection, java.lang.Iterable
        @qd.l
        public Iterator<g0.d> iterator() {
            w wVar = w.this;
            int i10 = this.f34854a;
            return wVar.new a(i10, i10, this.f34855b);
        }

        public boolean j(@qd.l g0.d dVar) {
            return indexOf(dVar) != -1;
        }

        @Override // java.util.List
        @qd.l
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public g0.d get(int i10) {
            Object objY = w.this.f34847a.y(i10 + this.f34854a);
            Intrinsics.n(objY, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (g0.d) objY;
        }

        @Override // java.util.List
        public final /* bridge */ int lastIndexOf(Object obj) {
            if (obj instanceof g0.d) {
                return s((g0.d) obj);
            }
            return -1;
        }

        @Override // java.util.List
        @qd.l
        public ListIterator<g0.d> listIterator() {
            w wVar = w.this;
            int i10 = this.f34854a;
            return wVar.new a(i10, i10, this.f34855b);
        }

        public final int m() {
            return this.f34855b;
        }

        public final int n() {
            return this.f34854a;
        }

        public int o() {
            return this.f34855b - this.f34854a;
        }

        public int q(@qd.l g0.d dVar) {
            int i10 = this.f34854a;
            int i11 = this.f34855b;
            if (i10 > i11) {
                return -1;
            }
            while (!Intrinsics.g(w.this.f34847a.y(i10), dVar)) {
                if (i10 == i11) {
                    return -1;
                }
                i10++;
            }
            return i10 - this.f34854a;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ g0.d remove(int i10) {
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
        public void replaceAll(UnaryOperator<g0.d> unaryOperator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean retainAll(Collection<?> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public int s(@qd.l g0.d dVar) {
            int i10 = this.f34855b;
            int i11 = this.f34854a;
            if (i11 > i10) {
                return -1;
            }
            while (!Intrinsics.g(w.this.f34847a.y(i10), dVar)) {
                if (i10 == i11) {
                    return -1;
                }
                i10--;
            }
            return i10 - this.f34854a;
        }

        @Override // java.util.List
        public /* bridge */ /* synthetic */ g0.d set(int i10, g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public final /* bridge */ int size() {
            return o();
        }

        @Override // java.util.List
        public void sort(Comparator<? super g0.d> comparator) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @qd.l
        public List<g0.d> subList(int i10, int i11) {
            w wVar = w.this;
            int i12 = this.f34854a;
            return wVar.new b(i10 + i12, i12 + i11);
        }

        public g0.d t(int i10) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.a(this);
        }

        public g0.d w() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public g0.d x() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public g0.d z(int i10, g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public /* bridge */ /* synthetic */ boolean add(Object obj) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List, java.util.Collection
        public boolean addAll(Collection<? extends g0.d> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.List
        @qd.l
        public ListIterator<g0.d> listIterator(int i10) {
            w wVar = w.this;
            int i11 = this.f34854a;
            return wVar.new a(i10 + i11, i11, this.f34855b);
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

    private final void U(int i10) {
        this.f34847a.J0(i10);
        this.f34848b.s0(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X(int i10, int i11) {
        if (i10 >= i11) {
            return;
        }
        this.f34847a.L0(i10, i11);
        this.f34848b.t0(i10, i11);
    }

    private final long t() {
        long jB = x.b(Float.POSITIVE_INFINITY, false, false, 4, null);
        int i10 = this.f34849c + 1;
        int iL = CollectionsKt.L(this);
        if (i10 <= iL) {
            while (true) {
                long jW = this.f34848b.w(i10);
                if (r.b(jW, jB) < 0) {
                    jB = jW;
                }
                if ((r.f(jB) < 0.0f && r.j(jB)) || i10 == iL) {
                    break;
                }
                i10++;
            }
        }
        return jB;
    }

    public final void B(@qd.l g0.d dVar, boolean z10, @qd.l Function0<Unit> function0) {
        int i10 = this.f34849c;
        X(i10 + 1, this.f34847a.f6298b);
        this.f34849c++;
        this.f34847a.a0(dVar);
        this.f34848b.b0(x.a(-1.0f, z10, false));
        function0.invoke();
        this.f34849c = i10;
    }

    public final void E(@qd.l g0.d dVar, boolean z10, @qd.l Function0<Unit> function0) {
        if (this.f34849c == CollectionsKt.L(this)) {
            int i10 = this.f34849c;
            X(i10 + 1, this.f34847a.f6298b);
            this.f34849c++;
            this.f34847a.a0(dVar);
            this.f34848b.b0(x.a(0.0f, z10, true));
            function0.invoke();
            this.f34849c = i10;
            return;
        }
        long jT = t();
        int i11 = this.f34849c;
        if (!r.i(jT)) {
            if (r.f(jT) > 0.0f) {
                int i12 = this.f34849c;
                X(i12 + 1, this.f34847a.f6298b);
                this.f34849c++;
                this.f34847a.a0(dVar);
                this.f34848b.b0(x.a(0.0f, z10, true));
                function0.invoke();
                this.f34849c = i12;
                return;
            }
            return;
        }
        int iL = CollectionsKt.L(this);
        this.f34849c = iL;
        X(iL + 1, this.f34847a.f6298b);
        this.f34849c++;
        this.f34847a.a0(dVar);
        this.f34848b.b0(x.a(0.0f, z10, true));
        function0.invoke();
        this.f34849c = iL;
        if (r.f(t()) < 0.0f) {
            X(i11 + 1, this.f34849c + 1);
        }
        this.f34849c = i11;
    }

    public final void F(@qd.l g0.d dVar, float f10, boolean z10, @qd.l Function0<Unit> function0) {
        int i10 = this.f34849c;
        X(i10 + 1, this.f34847a.f6298b);
        this.f34849c++;
        this.f34847a.a0(dVar);
        this.f34848b.b0(x.a(f10, z10, false));
        function0.invoke();
        this.f34849c = i10;
    }

    public final void G(@qd.l g0.d dVar, float f10, boolean z10, boolean z11, @qd.l Function0<Unit> function0) {
        int i10 = this.f34849c;
        X(i10 + 1, this.f34847a.f6298b);
        this.f34849c++;
        this.f34847a.a0(dVar);
        this.f34848b.b0(x.a(f10, z10, z11));
        function0.invoke();
        this.f34849c = i10;
    }

    public int I(@qd.l g0.d dVar) {
        int iL = CollectionsKt.L(this);
        if (iL < 0) {
            return -1;
        }
        int i10 = 0;
        while (!Intrinsics.g(this.f34847a.y(i10), dVar)) {
            if (i10 == iL) {
                return -1;
            }
            i10++;
        }
        return i10;
    }

    public final boolean J(float f10, boolean z10) {
        if (this.f34849c == CollectionsKt.L(this)) {
            return true;
        }
        return r.b(t(), x.b(f10, z10, false, 4, null)) > 0;
    }

    public int M(@qd.l g0.d dVar) {
        for (int iL = CollectionsKt.L(this); -1 < iL; iL--) {
            if (Intrinsics.g(this.f34847a.y(iL), dVar)) {
                return iL;
            }
        }
        return -1;
    }

    public g0.d O(int i10) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public g0.d Q() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public g0.d S() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public g0.d Y(int i10, g0.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void a0(@qd.l Function0<Unit> function0) {
        int i10 = this.f34849c;
        function0.invoke();
        this.f34849c = i10;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ void add(int i10, g0.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public boolean addAll(int i10, Collection<? extends g0.d> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addFirst(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public /* bridge */ /* synthetic */ void addLast(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b() {
        this.f34849c = this.f34847a.f6298b - 1;
    }

    public final void c0(@qd.l g0.d dVar, float f10, boolean z10, @qd.l Function0<Unit> function0) {
        if (this.f34849c == CollectionsKt.L(this)) {
            int i10 = this.f34849c;
            X(i10 + 1, this.f34847a.f6298b);
            this.f34849c++;
            this.f34847a.a0(dVar);
            this.f34848b.b0(x.a(f10, z10, false));
            function0.invoke();
            this.f34849c = i10;
            if (i10 + 1 == CollectionsKt.L(this) || r.i(t())) {
                U(this.f34849c + 1);
                return;
            }
            return;
        }
        long jT = t();
        int i11 = this.f34849c;
        int iL = CollectionsKt.L(this);
        this.f34849c = iL;
        X(iL + 1, this.f34847a.f6298b);
        this.f34849c++;
        this.f34847a.a0(dVar);
        this.f34848b.b0(x.a(f10, z10, false));
        function0.invoke();
        this.f34849c = iL;
        long jT2 = t();
        if (this.f34849c + 1 >= CollectionsKt.L(this) || r.b(jT, jT2) <= 0) {
            X(this.f34849c + 1, this.f34847a.f6298b);
        } else {
            X(i11 + 1, r.i(jT2) ? this.f34849c + 2 : this.f34849c + 1);
        }
        this.f34849c = i11;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f34849c = -1;
        this.f34847a.l0();
        this.f34848b.f6295b = 0;
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof g0.d) {
            return s((g0.d) obj);
        }
        return false;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(@qd.l Collection<?> collection) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((g0.d) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof g0.d) {
            return I((g0.d) obj);
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.f34847a.H();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<g0.d> iterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    @Override // java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof g0.d) {
            return M((g0.d) obj);
        }
        return -1;
    }

    @Override // java.util.List
    @qd.l
    public ListIterator<g0.d> listIterator() {
        return new a(this, 0, 0, 0, 7, null);
    }

    public void m(int i10, g0.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean n(g0.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void o(g0.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public void q(g0.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ g0.d remove(int i10) {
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
    public void replaceAll(UnaryOperator<g0.d> unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection<?> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean s(@qd.l g0.d dVar) {
        return indexOf(dVar) != -1;
    }

    @Override // java.util.List
    public /* bridge */ /* synthetic */ g0.d set(int i10, g0.d dVar) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f34847a.f6298b;
    }

    @Override // java.util.List
    public void sort(Comparator<? super g0.d> comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @qd.l
    public List<g0.d> subList(int i10, int i11) {
        return new b(i10, i11);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    @Override // java.util.List
    @qd.l
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public g0.d get(int i10) {
        Object objY = this.f34847a.y(i10);
        Intrinsics.n(objY, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (g0.d) objY;
    }

    public int x() {
        return this.f34847a.f6298b;
    }

    public final boolean z() {
        long jT = t();
        return r.f(jT) < 0.0f && r.j(jT) && !r.i(jT);
    }

    @Override // java.util.List, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection<? extends g0.d> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    @qd.l
    public ListIterator<g0.d> listIterator(int i10) {
        return new a(this, i10, 0, 0, 6, null);
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        return (T[]) CollectionToArray.b(this, tArr);
    }

    /* JADX INFO: compiled from: HitTestResult.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u0010R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0010\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0018\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0019\u0010\u0010¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/node/w$a;", "", "Landroidx/compose/ui/g0$d;", "", "index", "minIndex", "maxIndex", "<init>", "(Landroidx/compose/ui/node/w;III)V", "", "hasNext", "()Z", "hasPrevious", "e", "()Landroidx/compose/ui/g0$d;", "nextIndex", "()I", "g", "previousIndex", "a", "I", "b", "i", "(I)V", "d", "c", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private final class a implements ListIterator<g0.d>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f34850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f34851b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f34852c;

        public a(int i10, int i11, int i12) {
            this.f34850a = i10;
            this.f34851b = i11;
            this.f34852c = i12;
        }

        public void a(g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void add(g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final int b() {
            return this.f34850a;
        }

        public final int c() {
            return this.f34852c;
        }

        public final int d() {
            return this.f34851b;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        @qd.l
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public g0.d next() {
            androidx.collection.n2 n2Var = w.this.f34847a;
            int i10 = this.f34850a;
            this.f34850a = i10 + 1;
            Object objY = n2Var.y(i10);
            Intrinsics.n(objY, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (g0.d) objY;
        }

        @Override // java.util.ListIterator
        @qd.l
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public g0.d previous() {
            androidx.collection.n2 n2Var = w.this.f34847a;
            int i10 = this.f34850a - 1;
            this.f34850a = i10;
            Object objY = n2Var.y(i10);
            Intrinsics.n(objY, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
            return (g0.d) objY;
        }

        public void h(g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f34850a < this.f34852c;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f34850a > this.f34851b;
        }

        public final void i(int i10) {
            this.f34850a = i10;
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f34850a - this.f34851b;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return (this.f34850a - this.f34851b) - 1;
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.ListIterator
        public /* bridge */ /* synthetic */ void set(g0.d dVar) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public /* synthetic */ a(w wVar, int i10, int i11, int i12, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? 0 : i10, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? wVar.size() : i12);
        }
    }
}