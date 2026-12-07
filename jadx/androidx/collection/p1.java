package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CollectionToArray;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ScatterMap.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\"\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\fH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0014\u001a\u00020\t2\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J$\u0010\u0017\u001a\u00020\t2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u0019\u001a\u00020\t2\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J#\u0010\u001a\u001a\u00020\t2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J)\u0010\u001b\u001a\u00020\t2\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0012H\u0016¢\u0006\u0004\b\u001b\u0010\u0015J)\u0010\u001c\u001a\u00020\t2\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0012H\u0016¢\u0006\u0004\b\u001c\u0010\u0015J#\u0010\u001d\u001a\u00020\t2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0016¢\u0006\u0004\b\u001d\u0010\u0018R \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010#\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Landroidx/collection/p1;", "K", "V", "", "", "Landroidx/collection/r2;", "parent", "<init>", "(Landroidx/collection/r2;)V", "", "isEmpty", "()Z", "", "iterator", "()Ljava/util/Iterator;", "", "clear", "()V", "", "elements", "containsAll", "(Ljava/util/Collection;)Z", "element", "e", "(Ljava/util/Map$Entry;)Z", "addAll", "c", "retainAll", "removeAll", "j", "a", "Landroidx/collection/r2;", "", "i", "()I", "size", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableEntries\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 4 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1787:1\n1726#2,3:1788\n329#3,6:1791\n339#3,3:1798\n342#3,9:1802\n329#3,6:1811\n339#3,3:1818\n342#3,9:1822\n555#3:1831\n556#3:1835\n558#3,2:1837\n560#3,4:1840\n564#3:1847\n565#3:1851\n566#3:1853\n567#3,4:1856\n573#3:1861\n574#3,8:1863\n1399#4:1797\n1270#4:1801\n1399#4:1817\n1270#4:1821\n1165#4,3:1832\n1179#4:1836\n1175#4:1839\n1372#4,3:1844\n1386#4,3:1848\n1312#4:1852\n1303#4:1854\n1297#4:1855\n1309#4:1860\n1393#4:1862\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableEntries\n*L\n1558#1:1788,3\n1574#1:1791,6\n1574#1:1798,3\n1574#1:1802,9\n1592#1:1811,6\n1592#1:1818,3\n1592#1:1822,9\n1605#1:1831\n1605#1:1835\n1605#1:1837,2\n1605#1:1840,4\n1605#1:1847\n1605#1:1851\n1605#1:1853\n1605#1:1856,4\n1605#1:1861\n1605#1:1863,8\n1574#1:1797\n1574#1:1801\n1592#1:1817\n1592#1:1821\n1605#1:1832,3\n1605#1:1836\n1605#1:1839\n1605#1:1844,3\n1605#1:1848,3\n1605#1:1852\n1605#1:1854\n1605#1:1855\n1605#1:1860\n1605#1:1862\n*E\n"})
final class p1<K, V> implements Set<Map.Entry<K, V>>, KMutableSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r2<K, V> f6134a;

    /* JADX INFO: compiled from: ScatterMap.kt */
    @Metadata(d1 = {"\u0000-\n\u0000\n\u0002\u0010)\n\u0002\u0010'\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR4\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\"\u0010\u0018\u001a\u00020\u00138\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\f\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"androidx/collection/p1$a", "", "", "", "hasNext", "()Z", "c", "()Ljava/util/Map$Entry;", "", "remove", "()V", "", "a", "Ljava/util/Iterator;", "b", "()Ljava/util/Iterator;", "e", "(Ljava/util/Iterator;)V", "iterator", "", "I", "()I", "d", "(I)V", "current", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a implements Iterator<Map.Entry<K, V>>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Iterator<? extends Map.Entry<K, V>> f6135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6136b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ p1<K, V> f6137c;

        /* JADX INFO: renamed from: androidx.collection.p1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScatterMap.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "K", "V", "Lkotlin/sequences/SequenceScope;", ""}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "androidx.collection.MutableEntries$iterator$1$1", f = "ScatterMap.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1538}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
        @SourceDebugExtension({"SMAP\nScatterMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableEntries$iterator$1$1\n+ 2 ScatterMap.kt\nandroidx/collection/ScatterMap\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1787:1\n329#2,6:1788\n339#2,3:1795\n342#2,9:1799\n1399#3:1794\n1270#3:1798\n*S KotlinDebug\n*F\n+ 1 ScatterMap.kt\nandroidx/collection/MutableEntries$iterator$1$1\n*L\n1536#1:1788,6\n1536#1:1795,3\n1536#1:1799,9\n1536#1:1794\n1536#1:1798\n*E\n"})
        static final class C0028a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super Map.Entry<K, V>>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f6138b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f6139c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f6140d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f6141e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f6142f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f6143g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f6144h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            long f6145i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f6146j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f6147k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ p1<K, V> f6148l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ a f6149m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0028a(p1<K, V> p1Var, a aVar, Continuation<? super C0028a> continuation) {
                super(2, continuation);
                this.f6148l = p1Var;
                this.f6149m = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0028a c0028a = new C0028a(this.f6148l, this.f6149m, continuation);
                c0028a.f6147k = obj;
                return c0028a;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x00c8  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x00cb  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005d -> B:14:0x0071). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007a -> B:20:0x00b5). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00b2 -> B:21:0x00b7). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x00c8 -> B:26:0x00c9). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                SequenceScope sequenceScope;
                a aVar;
                p1<K, V> p1Var;
                long[] jArr;
                int length;
                int i10;
                long j10;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = this.f6146j;
                int i12 = 1;
                int i13 = 8;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    sequenceScope = (SequenceScope) this.f6147k;
                    r2 r2Var = ((p1) this.f6148l).f6134a;
                    aVar = this.f6149m;
                    p1Var = this.f6148l;
                    jArr = r2Var.f6000a;
                    length = jArr.length - 2;
                    if (length >= 0) {
                        i10 = 0;
                        j10 = jArr[i10];
                        if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                        }
                    }
                    return Unit.f107790a;
                }
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i14 = this.f6144h;
                int i15 = this.f6143g;
                long j11 = this.f6145i;
                int i16 = this.f6142f;
                int i17 = this.f6141e;
                long[] jArr2 = (long[]) this.f6140d;
                p1<K, V> p1Var2 = (p1) this.f6139c;
                a aVar2 = (a) this.f6138b;
                SequenceScope sequenceScope2 = (SequenceScope) this.f6147k;
                ResultKt.n(obj);
                int i18 = i13;
                j11 >>= i18;
                i14 += i12;
                i13 = i18;
                if (i14 < i15) {
                    int i19 = i13;
                    if (i15 == i19) {
                        int i20 = i17;
                        i10 = i16;
                        length = i20;
                        jArr = jArr2;
                        p1Var = p1Var2;
                        aVar = aVar2;
                        sequenceScope = sequenceScope2;
                        if (i10 != length) {
                            i10++;
                            i13 = i19;
                            j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) == -9187201950435737472L) {
                                int i21 = 8 - ((~(i10 - length)) >>> 31);
                                int i22 = i10;
                                i17 = length;
                                i16 = i22;
                                sequenceScope2 = sequenceScope;
                                i14 = 0;
                                jArr2 = jArr;
                                p1Var2 = p1Var;
                                i15 = i21;
                                aVar2 = aVar;
                                j11 = j10;
                                if (i14 < i15) {
                                    if ((255 & j11) < 128) {
                                        aVar2.d((i16 << 3) + i14);
                                        i18 = i13;
                                        j2 j2Var = new j2(((p1) p1Var2).f6134a.f6001b, ((p1) p1Var2).f6134a.f6002c, aVar2.a());
                                        this.f6147k = sequenceScope2;
                                        this.f6138b = aVar2;
                                        this.f6139c = p1Var2;
                                        this.f6140d = jArr2;
                                        this.f6141e = i17;
                                        this.f6142f = i16;
                                        this.f6145i = j11;
                                        this.f6143g = i15;
                                        this.f6144h = i14;
                                        i12 = 1;
                                        this.f6146j = 1;
                                        if (sequenceScope2.a(j2Var, this) == coroutineSingletons) {
                                            return coroutineSingletons;
                                        }
                                    } else {
                                        int i182 = i13;
                                    }
                                    j11 >>= i182;
                                    i14 += i12;
                                    i13 = i182;
                                    if (i14 < i15) {
                                    }
                                }
                            } else {
                                i19 = i13;
                                if (i10 != length) {
                                }
                            }
                        }
                    }
                    return Unit.f107790a;
                }
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SequenceScope<? super Map.Entry<K, V>> sequenceScope, Continuation<? super Unit> continuation) {
                return ((C0028a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(p1<K, V> p1Var) {
            this.f6137c = p1Var;
            this.f6135a = SequencesKt.a(new C0028a(p1Var, this, null));
        }

        public final int a() {
            return this.f6136b;
        }

        public final Iterator<Map.Entry<K, V>> b() {
            return this.f6135a;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Map.Entry<K, V> next() {
            return this.f6135a.next();
        }

        public final void d(int i10) {
            this.f6136b = i10;
        }

        public final void e(Iterator<? extends Map.Entry<K, V>> it) {
            Intrinsics.p(it, "<set-?>");
            this.f6135a = it;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6135a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f6136b != -1) {
                ((p1) this.f6137c).f6134a.o0(this.f6136b);
                this.f6136b = -1;
            }
        }
    }

    public p1(@qd.l r2<K, V> parent) {
        Intrinsics.p(parent, "parent");
        this.f6134a = parent;
    }

    @Override // java.util.Set, java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        c((Map.Entry) obj);
        throw null;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean addAll(@qd.l Collection<? extends Map.Entry<K, V>> elements) {
        Intrinsics.p(elements, "elements");
        throw new UnsupportedOperationException();
    }

    public boolean c(@qd.l Map.Entry<K, V> element) {
        Intrinsics.p(element, "element");
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Set, java.util.Collection
    public void clear() {
        this.f6134a.K();
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (TypeIntrinsics.I(obj)) {
            return e((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean containsAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        Collection<? extends Object> collection = elements;
        if (collection.isEmpty()) {
            return true;
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!Intrinsics.g(this.f6134a.p(entry.getKey()), entry.getValue())) {
                return false;
            }
        }
        return true;
    }

    public boolean e(@qd.l Map.Entry<K, V> element) {
        Intrinsics.p(element, "element");
        return Intrinsics.g(this.f6134a.p(element.getKey()), element.getValue());
    }

    public int i() {
        return this.f6134a.f6004e;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean isEmpty() {
        return this.f6134a.x();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<Map.Entry<K, V>> iterator() {
        return new a(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0083, code lost:
    
        if (((r4 & ((~r4) << 6)) & r11) == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0085, code lost:
    
        r13 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean j(@qd.l Map.Entry<K, V> element) {
        int iNumberOfTrailingZeros;
        Intrinsics.p(element, "element");
        r2<K, V> r2Var = this.f6134a;
        K key = element.getKey();
        int iHashCode = (key != null ? key.hashCode() : 0) * (-862048943);
        int i10 = iHashCode ^ (iHashCode << 16);
        int i11 = i10 & 127;
        int i12 = r2Var.f6003d;
        int i13 = (i10 >>> 7) & i12;
        int i14 = 0;
        loop0: while (true) {
            long[] jArr = r2Var.f6000a;
            int i15 = i13 >> 3;
            int i16 = (i13 & 7) << 3;
            int i17 = i13;
            long j10 = (((-i16) >> 63) & (jArr[i15 + 1] << (64 - i16))) | (jArr[i15] >>> i16);
            long j11 = (((long) i11) * 72340172838076673L) ^ j10;
            long j12 = -9187201950435737472L;
            long j13 = (~j11) & (j11 - 72340172838076673L) & (-9187201950435737472L);
            while (true) {
                if (j13 == 0) {
                    break;
                }
                iNumberOfTrailingZeros = (i17 + (Long.numberOfTrailingZeros(j13) >> 3)) & i12;
                long j14 = j12;
                if (Intrinsics.g(r2Var.f6001b[iNumberOfTrailingZeros], key)) {
                    break loop0;
                }
                j13 &= j13 - 1;
                j12 = j14;
            }
            i14 += 8;
            i13 = (i17 + i14) & i12;
        }
        if (iNumberOfTrailingZeros < 0 || !Intrinsics.g(this.f6134a.f6002c[iNumberOfTrailingZeros], element.getValue())) {
            return false;
        }
        this.f6134a.o0(iNumberOfTrailingZeros);
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final /* bridge */ boolean remove(Object obj) {
        if (TypeIntrinsics.I(obj)) {
            return j((Map.Entry) obj);
        }
        return false;
    }

    @Override // java.util.Set, java.util.Collection
    public boolean removeAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        long[] jArr = this.f6134a.f6000a;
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
                        Iterator<? extends Object> it = elements.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            if (Intrinsics.g(entry.getKey(), this.f6134a.f6001b[i13]) && Intrinsics.g(entry.getValue(), this.f6134a.f6002c[i13])) {
                                this.f6134a.o0(i13);
                                z10 = true;
                                break;
                            }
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

    @Override // java.util.Set, java.util.Collection
    public boolean retainAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        long[] jArr = this.f6134a.f6000a;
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
                        Iterator<? extends Object> it = elements.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                this.f6134a.o0(i13);
                                z10 = true;
                                break;
                            }
                            Map.Entry entry = (Map.Entry) it.next();
                            if (!Intrinsics.g(entry.getKey(), this.f6134a.f6001b[i13]) || !Intrinsics.g(entry.getValue(), this.f6134a.f6002c[i13])) {
                            }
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

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f6134a.f6004e;
    }

    @Override // java.util.Set, java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.p(array, "array");
        return (T[]) CollectionToArray.b(this, array);
    }
}