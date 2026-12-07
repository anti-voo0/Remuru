package androidx.compose.ui.layout;

import java.util.Collection;
import java.util.Iterator;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\n\u001a\u00020\t2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\u0010\b\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\n\u0010\u000bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/o3;", "", "Landroidx/compose/ui/layout/o3$a;", "slotIds", "", "a", "(Landroidx/compose/ui/layout/o3$a;)V", "slotId", "reusableSlotId", "", "b", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface o3 {

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010)\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001B\u001b\b\u0000\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u00072\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00072\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0011\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u0018\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0012H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00072\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0015\u0010\u000fJ\u001d\u0010\u0017\u001a\u00020\u00072\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\u0004\b\u0017\u0010\fJ#\u0010\u001a\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00070\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001c\u001a\u00020\u00072\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¢\u0006\u0004\b\u001c\u0010\fJ#\u0010\u001d\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u00070\u0018¢\u0006\u0004\b\u001d\u0010\u001bJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010#\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J#\u0010&\u001a\u00020\u001e2\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u001e0\u0018¢\u0006\u0004\b&\u0010'J&\u0010(\u001a\u00020\u001e2\u0014\u0010%\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u00020\u001e0\u0018H\u0086\b¢\u0006\u0004\b(\u0010'R(\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00038\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010 \u001a\u0004\b+\u0010,R\u0014\u00100\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Landroidx/compose/ui/layout/o3$a;", "", "", "Landroidx/collection/p2;", "set", "<init>", "(Landroidx/collection/p2;)V", "", "isEmpty", "()Z", "elements", "containsAll", "(Ljava/util/Collection;)Z", "element", "contains", "(Ljava/lang/Object;)Z", "slotId", "b", "", "iterator", "()Ljava/util/Iterator;", "remove", "slotIds", "removeAll", "Lkotlin/Function1;", "predicate", "m", "(Lkotlin/jvm/functions/Function1;)Z", "retainAll", "n", "", "clear", "()V", "", "maxSlotsToRetainForReuse", "o", "(I)V", "block", "e", "(Lkotlin/jvm/functions/Function1;)V", "c", "a", "Landroidx/collection/p2;", "i", "()Landroidx/collection/p2;", "j", "l", "()I", "size", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @SourceDebugExtension({"SMAP\nSubcomposeLayout.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedScatterSet\n+ 4 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1577:1\n1869#2,2:1578\n938#3,2:1580\n941#3,4:1596\n945#3:1606\n1009#3,3:1607\n1013#3,4:1624\n1017#3:1634\n269#4,7:1582\n280#4,3:1590\n283#4,2:1594\n286#4,6:1600\n269#4,7:1610\n280#4,3:1618\n283#4,2:1622\n286#4,6:1628\n301#4,7:1635\n308#4,4:1643\n301#4,7:1647\n308#4,4:1655\n1399#5:1589\n1270#5:1593\n1399#5:1617\n1270#5:1621\n1123#6:1642\n1123#6:1654\n*S KotlinDebug\n*F\n+ 1 SubcomposeLayout.kt\nandroidx/compose/ui/layout/SubcomposeSlotReusePolicy$SlotIdsSet\n*L\n410#1:1578,2\n445#1:1580,2\n445#1:1596,4\n445#1:1606\n461#1:1607,3\n461#1:1624,4\n461#1:1634\n445#1:1582,7\n445#1:1590,3\n445#1:1594,2\n445#1:1600,6\n461#1:1610,7\n461#1:1618,3\n461#1:1622,2\n461#1:1628,6\n482#1:1635,7\n482#1:1643,4\n493#1:1647,7\n493#1:1655,4\n445#1:1589\n445#1:1593\n461#1:1617\n461#1:1621\n482#1:1642\n493#1:1654\n*E\n"})
    public static final class a implements Collection<Object>, KMappedMarker {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f34255b = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.collection.p2<Object> f34256a;

        /* JADX WARN: Multi-variable type inference failed */
        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @PublishedApi
        public static /* synthetic */ void j() {
        }

        @Override // java.util.Collection
        public boolean add(Object obj) {
            return this.f34256a.M(obj);
        }

        @Override // java.util.Collection
        public boolean addAll(Collection<? extends Object> collection) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final boolean b(@qd.m Object obj) {
            return this.f34256a.M(obj);
        }

        public final void c(@qd.l Function1<Object, Unit> function1) {
            androidx.collection.p2<Object> p2Var = this.f34256a;
            Object[] objArr = p2Var.f5947b;
            long[] jArr = p2Var.f5948c;
            int i10 = p2Var.f5950e;
            while (i10 != Integer.MAX_VALUE) {
                int i11 = (int) ((jArr[i10] >> 31) & 2147483647L);
                function1.invoke(objArr[i10]);
                i10 = i11;
            }
        }

        @Override // java.util.Collection
        public final void clear() {
            this.f34256a.V();
        }

        @Override // java.util.Collection
        public boolean contains(@qd.m Object obj) {
            return this.f34256a.e(obj);
        }

        @Override // java.util.Collection
        public boolean containsAll(@qd.l Collection<?> collection) {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                if (!this.f34256a.e(it.next())) {
                    return false;
                }
            }
            return true;
        }

        public final void e(@qd.l Function1<Object, Unit> function1) {
            androidx.collection.p2<Object> p2Var = this.f34256a;
            Object[] objArr = p2Var.f5947b;
            long[] jArr = p2Var.f5948c;
            int i10 = p2Var.f5950e;
            while (i10 != Integer.MAX_VALUE) {
                int i11 = (int) ((jArr[i10] >> 31) & 2147483647L);
                function1.invoke(objArr[i10]);
                i10 = i11;
            }
        }

        @qd.l
        public final androidx.collection.p2<Object> i() {
            return this.f34256a;
        }

        @Override // java.util.Collection
        public boolean isEmpty() {
            return this.f34256a.v();
        }

        @Override // java.util.Collection, java.lang.Iterable
        @qd.l
        public Iterator<Object> iterator() {
            return this.f34256a.U().iterator();
        }

        public int l() {
            return this.f34256a.f5952g;
        }

        public final boolean m(@qd.l Function1<Object, Boolean> function1) {
            androidx.collection.p2<Object> p2Var = this.f34256a;
            int i10 = p2Var.f5952g;
            Object[] objArr = p2Var.f5947b;
            long[] jArr = p2Var.f5946a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                int i14 = (i11 << 3) + i13;
                                if (function1.invoke(objArr[i14]).booleanValue()) {
                                    p2Var.A0(i14);
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        }
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            return i10 != this.f34256a.f5952g;
        }

        public final boolean n(@qd.l Function1<Object, Boolean> function1) {
            androidx.collection.p2<Object> p2Var = this.f34256a;
            Object[] objArr = p2Var.f5947b;
            int i10 = p2Var.f5952g;
            long[] jArr = p2Var.f5946a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i11 = 0;
                while (true) {
                    long j10 = jArr[i11];
                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        for (int i13 = 0; i13 < i12; i13++) {
                            if ((255 & j10) < 128) {
                                int i14 = (i11 << 3) + i13;
                                if (!function1.invoke(objArr[i14]).booleanValue()) {
                                    p2Var.A0(i14);
                                }
                            }
                            j10 >>= 8;
                        }
                        if (i12 != 8) {
                            break;
                        }
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                }
            }
            return i10 != p2Var.f5952g;
        }

        public final void o(int i10) {
            this.f34256a.J0(i10);
        }

        @Override // java.util.Collection
        public final boolean remove(@qd.m Object obj) {
            return this.f34256a.t0(obj);
        }

        @Override // java.util.Collection
        public final boolean removeAll(@qd.l Collection<?> collection) {
            return this.f34256a.t0(collection);
        }

        @Override // java.util.Collection
        public boolean removeIf(Predicate<? super Object> predicate) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        @Override // java.util.Collection
        public final boolean retainAll(@qd.l Collection<?> collection) {
            return this.f34256a.G0(collection);
        }

        @Override // java.util.Collection
        public final int size() {
            return this.f34256a.f5952g;
        }

        @Override // java.util.Collection
        public Object[] toArray() {
            return CollectionToArray.a(this);
        }

        public a(@qd.l androidx.collection.p2<Object> p2Var) {
            this.f34256a = p2Var;
        }

        @Override // java.util.Collection
        public <T> T[] toArray(T[] tArr) {
            return (T[]) CollectionToArray.b(this, tArr);
        }

        public /* synthetic */ a(androidx.collection.p2 p2Var, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this((i10 & 1) != 0 ? androidx.collection.e3.b() : p2Var);
        }
    }

    void a(@qd.l a aVar);

    boolean b(@qd.m Object obj, @qd.m Object obj2);
}