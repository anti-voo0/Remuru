package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableCollection;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ScatterMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0018\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0016¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u001a\u0010\u0017J\u001d\u0010\u001b\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00010\u0011H\u0016¢\u0006\u0004\b\u001b\u0010\u0014J\u0018\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u0017R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\"\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Landroidx/collection/u2;", "K", "V", "", "Landroidx/collection/r2;", "parent", "<init>", "(Landroidx/collection/r2;)V", "", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "", "clear", "()V", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "element", "add", "(Ljava/lang/Object;)Z", "retainAll", "removeAll", "remove", "containsAll", "contains", "a", "Landroidx/collection/r2;", "", "c", "()I", "size", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableValues\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1787:1\n329#2,6:1788\n339#2,3:1795\n342#2,9:1799\n329#2,6:1808\n339#2,3:1815\n342#2,9:1819\n329#2,6:1828\n339#2,3:1835\n342#2,9:1839\n1399#3:1794\n1270#3:1798\n1399#3:1814\n1270#3:1818\n1399#3:1834\n1270#3:1838\n1726#4,3:1848\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableValues\n*L\n1726#1:1788,6\n1726#1:1795,3\n1726#1:1799,9\n1737#1:1808,6\n1737#1:1815,3\n1737#1:1819,9\n1747#1:1828,6\n1747#1:1835,3\n1747#1:1839,9\n1726#1:1794\n1726#1:1798\n1737#1:1814\n1737#1:1818\n1747#1:1834\n1747#1:1838\n1757#1:1848,3\n*E\n"})
final class u2<K, V> implements Collection<V>, KMutableCollection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r2<K, V> f6244a;

    /* JADX INFO: compiled from: ScatterMap.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\u0010\b\n\u0002\b\u000b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\"\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\f\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/collection/u2$a", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "remove", "()V", "", "", "a", "Ljava/util/Iterator;", "b", "()Ljava/util/Iterator;", "iterator", "I", "()I", "c", "(I)V", "current", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a implements Iterator<V>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<Integer> f6245a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6246b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ u2<K, V> f6247c;

        /* JADX INFO: renamed from: androidx.collection.u2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScatterMap.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "K", "V", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "androidx.collection.MutableValues$iterator$1$iterator$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1696}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$1", "I$0", "I$1", "J$0", "I$2", "I$3"})
        @SourceDebugExtension({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableValues$iterator$1$iterator$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1787:1\n329#2,6:1788\n339#2,3:1795\n342#2,9:1799\n1399#3:1794\n1270#3:1798\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableValues$iterator$1$iterator$1\n*L\n1696#1:1788,6\n1696#1:1795,3\n1696#1:1799,9\n1696#1:1794\n1696#1:1798\n*E\n"})
        static final class C0031a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Integer>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f6248b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            int f6249c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            int f6250d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f6251e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f6252f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            long f6253g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f6254h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            private /* synthetic */ Object f6255i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            final /* synthetic */ u2<K, V> f6256j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0031a(u2<K, V> u2Var, Continuation<? super C0031a> continuation) {
                super(2, continuation);
                this.f6256j = u2Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0031a c0031a = new C0031a(this.f6256j, continuation);
                c0031a.f6255i = obj;
                return c0031a;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0091  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0050 -> B:23:0x0097). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0052 -> B:14:0x0064). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006d -> B:20:0x008e). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x008b -> B:20:0x008e). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                SequenceScope sequenceScope;
                long[] jArr;
                int length;
                int i10;
                long j10;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = this.f6254h;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    sequenceScope = (SequenceScope) this.f6255i;
                    jArr = ((u2) this.f6256j).f6244a.f6000a;
                    length = jArr.length - 2;
                    if (length >= 0) {
                        i10 = 0;
                        j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                        }
                        if (i10 != length) {
                        }
                    }
                    return Unit.f107790a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i12 = this.f6252f;
                int i13 = this.f6251e;
                long j11 = this.f6253g;
                int i14 = this.f6250d;
                int i15 = this.f6249c;
                long[] jArr2 = (long[]) this.f6248b;
                SequenceScope sequenceScope2 = (SequenceScope) this.f6255i;
                ResultKt.n(obj);
                j11 >>= 8;
                i12++;
                if (i12 < i13) {
                    if (i13 == 8) {
                        i10 = i14;
                        length = i15;
                        jArr = jArr2;
                        sequenceScope = sequenceScope2;
                        if (i10 != length) {
                            i10++;
                            j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                jArr2 = jArr;
                                i13 = 8 - ((~(i10 - length)) >>> 31);
                                sequenceScope2 = sequenceScope;
                                i12 = 0;
                                i15 = length;
                                i14 = i10;
                                j11 = j10;
                                if (i12 < i13) {
                                    if ((255 & j11) < 128) {
                                        Integer num = new Integer((i14 << 3) + i12);
                                        this.f6255i = sequenceScope2;
                                        this.f6248b = jArr2;
                                        this.f6249c = i15;
                                        this.f6250d = i14;
                                        this.f6253g = j11;
                                        this.f6251e = i13;
                                        this.f6252f = i12;
                                        this.f6254h = 1;
                                        if (sequenceScope2.a(num, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    }
                                    j11 >>= 8;
                                    i12++;
                                    if (i12 < i13) {
                                    }
                                }
                            }
                            if (i10 != length) {
                            }
                        }
                    }
                    return Unit.f107790a;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SequenceScope<? super Integer> sequenceScope, Continuation<? super Unit> continuation) {
                return ((C0031a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(u2<K, V> u2Var) {
            this.f6247c = u2Var;
            this.f6245a = SequencesKt.a(new C0031a(u2Var, null));
        }

        public final int a() {
            return this.f6246b;
        }

        public final Iterator<Integer> b() {
            return this.f6245a;
        }

        public final void c(int i10) {
            this.f6246b = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6245a.hasNext();
        }

        @Override // java.util.Iterator
        public V next() {
            this.f6246b = this.f6245a.next().intValue();
            return (V) ((u2) this.f6247c).f6244a.f6002c[this.f6246b];
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f6246b >= 0) {
                ((u2) this.f6247c).f6244a.o0(this.f6246b);
                this.f6246b = -1;
            }
        }
    }

    public u2(@qd.l r2<K, V> parent) {
        Intrinsics.p(parent, "parent");
        this.f6244a = parent;
    }

    @Override // java.util.Collection
    public boolean add(V v10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Collection
    public boolean addAll(@qd.l Collection<? extends V> elements) {
        Intrinsics.p(elements, "elements");
        throw new UnsupportedOperationException();
    }

    public int c() {
        return this.f6244a.f6004e;
    }

    @Override // java.util.Collection
    public void clear() {
        this.f6244a.K();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f6244a.h(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        Collection<? extends Object> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f6244a.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f6244a.x();
    }

    @Override // java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<V> iterator() {
        return new a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    @Override // java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean remove(Object obj) {
        long[] jArr = this.f6244a.f6000a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i10 = 0;
            while (true) {
                long j10 = jArr[i10];
                if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length)) >>> 31);
                    for (int i12 = 0; i12 < i11; i12++) {
                        if ((255 & j10) < 128) {
                            int i13 = (i10 << 3) + i12;
                            if (Intrinsics.g(this.f6244a.f6002c[i13], obj)) {
                                this.f6244a.o0(i13);
                                return true;
                            }
                        }
                        j10 >>= 8;
                    }
                    if (i11 != 8) {
                        break;
                    }
                    if (i10 == length) {
                        break;
                    }
                    i10++;
                }
            }
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean removeAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        long[] jArr = this.f6244a.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        if (CollectionsKt.a2(elements, this.f6244a.f6002c[i13])) {
                            this.f6244a.o0(i13);
                            z10 = true;
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return z10;
                }
            }
            if (i10 == length) {
                return z10;
            }
            i10++;
        }
    }

    @Override // java.util.Collection
    public boolean retainAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        long[] jArr = this.f6244a.f6000a;
        int length = jArr.length - 2;
        if (length < 0) {
            return false;
        }
        int i10 = 0;
        boolean z10 = false;
        while (true) {
            long j10 = jArr[i10];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i11 = 8 - ((~(i10 - length)) >>> 31);
                for (int i12 = 0; i12 < i11; i12++) {
                    if ((255 & j10) < 128) {
                        int i13 = (i10 << 3) + i12;
                        if (!CollectionsKt.a2(elements, this.f6244a.f6002c[i13])) {
                            this.f6244a.o0(i13);
                            z10 = true;
                        }
                    }
                    j10 >>= 8;
                }
                if (i11 != 8) {
                    return z10;
                }
            }
            if (i10 == length) {
                return z10;
            }
            i10++;
        }
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f6244a.f6004e;
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.p(array, "array");
        return (T[]) CollectionToArray.b(this, array);
    }
}