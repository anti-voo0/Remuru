package kotlinx.coroutines.debug.internal;

import com.google.common.util.concurrent.x2;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.collections.AbstractMutableMap;
import kotlin.collections.AbstractMutableSet;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableMap;

/* JADX INFO: compiled from: ConcurrentWeakMap.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0003\u001b\"\u001eB\u0011\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ#\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\b\u0010\r\u001a\u0004\u0018\u00018\u0001H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0012\u001a\u00020\t2\n\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0014\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0016\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u0019\u0010\u0017\u001a\u0004\u0018\u00018\u00012\u0006\u0010\f\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u000bJ\r\u0010\u0019\u001a\u00020\t¢\u0006\u0004\b\u0019\u0010\u000bR\u001c\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00028\u00000!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#R&\u0010&\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010%0!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010#R\u000b\u0010(\u001a\u00020'8\u0002X\u0082\u0004R!\u0010+\u001a\u0018\u0012\u0014\u0012\u00120*R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00000)8\u0002X\u0082\u0004¨\u0006,"}, d2 = {"Lkotlinx/coroutines/debug/internal/d;", "", "K", "V", "Lkotlin/collections/AbstractMutableMap;", "", "weakRefQueue", "<init>", "(Z)V", "", "o", "()V", "key", "value", "t", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "Lkotlinx/coroutines/debug/internal/o;", "w", "n", "(Lkotlinx/coroutines/debug/internal/o;)V", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", "put", "remove", "clear", "u", "Ljava/lang/ref/ReferenceQueue;", "a", "Ljava/lang/ref/ReferenceQueue;", "", "c", "()I", "size", "", "b", "()Ljava/util/Set;", "keys", "", "entries", "Lkotlinx/atomicfu/AtomicInt;", "_size", "Lkotlinx/atomicfu/AtomicRef;", "Lkotlinx/coroutines/debug/internal/d$a;", "core", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nConcurrentWeakMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentWeakMap.kt\nkotlinx/coroutines/debug/internal/ConcurrentWeakMap\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n1#2:281\n*E\n"})
public final class d<K, V> extends AbstractMutableMap<K, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f109326b = AtomicIntegerFieldUpdater.newUpdater(d.class, "_size$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f109327c = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "core$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final ReferenceQueue<K> f109328a;
    private volatile /* synthetic */ Object core$volatile;

    /* JADX INFO: compiled from: ConcurrentWeakMap.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u0004\u0018\u00018\u00012\u0006\u0010\r\u001a\u00028\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ3\u0010\u0013\u001a\u0004\u0018\u00010\u00012\u0006\u0010\r\u001a\u00028\u00002\b\u0010\u0010\u001a\u0004\u0018\u00018\u00012\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0016\u001a\u00120\u0000R\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u00020\n2\n\u0010\u0018\u001a\u0006\u0012\u0002\b\u00030\u0011¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00020\u001e\"\u0004\b\u0002\u0010\u001b2\u0018\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u001c¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010$\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010\"R\u0014\u0010&\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\"R\u000b\u0010(\u001a\u00020'8\u0002X\u0082\u0004R\u0019\u0010*\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00110)8\u0002X\u0082\u0004R\u0013\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010)8\u0002X\u0082\u0004¨\u0006,"}, d2 = {"Lkotlinx/coroutines/debug/internal/d$a;", "", "", "allocated", "<init>", "(Lkotlinx/coroutines/debug/internal/d;I)V", "hash", "j", "(I)I", "index", "", "o", "(I)V", "key", "e", "(Ljava/lang/Object;)Ljava/lang/Object;", "value", "Lkotlinx/coroutines/debug/internal/o;", "weakKey0", "l", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlinx/coroutines/debug/internal/o;)Ljava/lang/Object;", "Lkotlinx/coroutines/debug/internal/d;", "n", "()Lkotlinx/coroutines/debug/internal/d$a;", "weakRef", "d", "(Lkotlinx/coroutines/debug/internal/o;)V", "E", "Lkotlin/Function2;", "factory", "", "k", "(Lkotlin/jvm/functions/Function2;)Ljava/util/Iterator;", "a", "I", "b", "shift", "c", "threshold", "Lkotlinx/atomicfu/AtomicInt;", "load", "Lkotlinx/atomicfu/AtomicArray;", "keys", "values", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private final class a {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final /* synthetic */ AtomicIntegerFieldUpdater f109329g = AtomicIntegerFieldUpdater.newUpdater(a.class, "load$volatile");

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f109330a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f109331b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f109332c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final /* synthetic */ AtomicReferenceArray f109333d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final /* synthetic */ AtomicReferenceArray f109334e;
        private volatile /* synthetic */ int load$volatile;

        /* JADX INFO: renamed from: kotlinx.coroutines.debug.internal.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ConcurrentWeakMap.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B!\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00028\u0002H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0016\u0010\u0018\u001a\u00028\u00008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u00028\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017¨\u0006\u001b"}, d2 = {"Lkotlinx/coroutines/debug/internal/d$a$a;", "E", "", "Lkotlin/Function2;", "factory", "<init>", "(Lkotlinx/coroutines/debug/internal/d$a;Lkotlin/jvm/functions/Function2;)V", "", "a", "()V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "b", "()Ljava/lang/Void;", "Lkotlin/jvm/functions/Function2;", "", "I", "index", "c", "Ljava/lang/Object;", "key", "d", "value", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nConcurrentWeakMap.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConcurrentWeakMap.kt\nkotlinx/coroutines/debug/internal/ConcurrentWeakMap$Core$KeyValueIterator\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,280:1\n1#2:281\n*E\n"})
        private final class C1163a<E> implements Iterator<E>, KMutableIterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final Function2<K, V, E> f109336a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f109337b = -1;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private K f109338c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private V f109339d;

            /* JADX WARN: Multi-variable type inference failed */
            public C1163a(@qd.l Function2<? super K, ? super V, ? extends E> function2) {
                this.f109336a = function2;
                a();
            }

            private final void a() {
                K k10;
                while (true) {
                    int i10 = this.f109337b + 1;
                    this.f109337b = i10;
                    if (i10 >= ((a) a.this).f109330a) {
                        return;
                    }
                    o oVar = (o) ((a) a.this).f109333d.get(this.f109337b);
                    if (oVar != null && (k10 = (K) oVar.get()) != null) {
                        this.f109338c = k10;
                        Object obj = (V) ((a) a.this).f109334e.get(this.f109337b);
                        if (obj instanceof p) {
                            obj = (V) ((p) obj).f109400a;
                        }
                        if (obj != null) {
                            this.f109339d = (V) obj;
                            return;
                        }
                    }
                }
            }

            @qd.l
            public Void b() {
                e.c();
                throw null;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.f109337b < ((a) a.this).f109330a;
            }

            @Override // java.util.Iterator
            public E next() {
                if (this.f109337b >= ((a) a.this).f109330a) {
                    throw new NoSuchElementException();
                }
                Function2<K, V, E> function2 = this.f109336a;
                K k10 = this.f109338c;
                if (k10 == null) {
                    Intrinsics.S("key");
                    throw null;
                }
                V v10 = this.f109339d;
                if (v10 == null) {
                    Intrinsics.S("value");
                    throw null;
                }
                E e10 = (E) function2.invoke(k10, v10);
                a();
                return e10;
            }

            @Override // java.util.Iterator
            public void remove() {
                e.c();
                throw null;
            }
        }

        public a(int i10) {
            this.f109330a = i10;
            this.f109331b = Integer.numberOfLeadingZeros(i10) + 1;
            this.f109332c = (i10 * 2) / 3;
            this.f109333d = new AtomicReferenceArray(i10);
            this.f109334e = new AtomicReferenceArray(i10);
        }

        private final /* synthetic */ AtomicReferenceArray f() {
            return this.f109333d;
        }

        private final /* synthetic */ int g() {
            return this.load$volatile;
        }

        private final /* synthetic */ AtomicReferenceArray i() {
            return this.f109334e;
        }

        private final int j(int i10) {
            return (i10 * (-1640531527)) >>> this.f109331b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object m(a aVar, Object obj, Object obj2, o oVar, int i10, Object obj3) {
            if ((i10 & 4) != 0) {
                oVar = null;
            }
            return aVar.l(obj, obj2, oVar);
        }

        private final void o(int i10) {
            Object obj;
            do {
                obj = this.f109334e.get(i10);
                if (obj == null || (obj instanceof p)) {
                    return;
                }
            } while (!x2.a(this.f109334e, i10, obj, null));
            d.this.o();
        }

        private final /* synthetic */ void p(int i10) {
            this.load$volatile = i10;
        }

        private final /* synthetic */ void q(Object obj, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater, Function1<? super Integer, Integer> function1) {
            int i10;
            do {
                i10 = atomicIntegerFieldUpdater.get(obj);
            } while (!atomicIntegerFieldUpdater.compareAndSet(obj, i10, ((Number) function1.invoke(Integer.valueOf(i10))).intValue()));
        }

        public final void d(@qd.l o<?> oVar) {
            int iJ = j(oVar.f109399a);
            while (true) {
                o<?> oVar2 = (o) this.f109333d.get(iJ);
                if (oVar2 == null) {
                    return;
                }
                if (oVar2 == oVar) {
                    o(iJ);
                    return;
                } else {
                    if (iJ == 0) {
                        iJ = this.f109330a;
                    }
                    iJ--;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @qd.m
        public final V e(@qd.l K k10) {
            int iJ = j(k10.hashCode());
            while (true) {
                o oVar = (o) this.f109333d.get(iJ);
                if (oVar == null) {
                    return null;
                }
                Object obj = oVar.get();
                if (k10.equals(obj)) {
                    V v10 = (V) this.f109334e.get(iJ);
                    return v10 instanceof p ? (V) ((p) v10).f109400a : v10;
                }
                if (obj == null) {
                    o(iJ);
                }
                if (iJ == 0) {
                    iJ = this.f109330a;
                }
                iJ--;
            }
        }

        @qd.l
        public final <E> Iterator<E> k(@qd.l Function2<? super K, ? super V, ? extends E> function2) {
            return new C1163a(function2);
        }

        @qd.m
        public final Object l(@qd.l K k10, @qd.m V v10, @qd.m o<K> oVar) {
            int i10;
            Object obj;
            int iJ = j(k10.hashCode());
            boolean z10 = false;
            while (true) {
                o oVar2 = (o) this.f109333d.get(iJ);
                if (oVar2 != null) {
                    Object obj2 = oVar2.get();
                    if (!k10.equals(obj2)) {
                        if (obj2 == null) {
                            o(iJ);
                        }
                        if (iJ == 0) {
                            iJ = this.f109330a;
                        }
                        iJ--;
                    } else if (z10) {
                        f109329g.decrementAndGet(this);
                    }
                } else if (v10 != null) {
                    if (!z10) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f109329g;
                        do {
                            i10 = atomicIntegerFieldUpdater.get(this);
                            if (i10 >= this.f109332c) {
                                return e.f109347c;
                            }
                        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, i10 + 1));
                        z10 = true;
                    }
                    if (oVar == null) {
                        oVar = new o<>(k10, ((d) d.this).f109328a);
                    }
                    if (x2.a(this.f109333d, iJ, null, oVar)) {
                        break;
                    }
                } else {
                    return null;
                }
            }
            do {
                obj = this.f109334e.get(iJ);
                if (obj instanceof p) {
                    return e.f109347c;
                }
            } while (!x2.a(this.f109334e, iJ, obj, v10));
            return obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @qd.l
        public final d<K, V>.a n() {
            int i10;
            Object obj;
            while (true) {
                int iC = d.this.c();
                if (iC < 4) {
                    iC = 4;
                }
                d<K, V>.a aVar = (d<K, V>.a) d.this.new a(Integer.highestOneBit(iC) * 4);
                int i11 = this.f109330a;
                while (i10 < i11) {
                    o oVar = (o) this.f109333d.get(i10);
                    Object obj2 = oVar != null ? oVar.get() : null;
                    if (oVar != null && obj2 == null) {
                        o(i10);
                    }
                    while (true) {
                        obj = this.f109334e.get(i10);
                        if (obj instanceof p) {
                            obj = ((p) obj).f109400a;
                            break;
                        }
                        if (x2.a(this.f109334e, i10, obj, e.d(obj))) {
                            break;
                        }
                    }
                    i10 = (obj2 == null || obj == null || aVar.l(obj2, obj, oVar) != e.f109347c) ? i10 + 1 : 0;
                }
                return aVar;
            }
        }
    }

    /* JADX INFO: compiled from: ConcurrentWeakMap.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010'\n\u0002\b\u000e\b\u0002\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00028\u0002\u0012\u0006\u0010\u0005\u001a\u00028\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00028\u00032\u0006\u0010\b\u001a\u00028\u0003H\u0016¢\u0006\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00028\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0005\u001a\u00028\u00038\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, d2 = {"Lkotlinx/coroutines/debug/internal/d$b;", "K", "V", "", "key", "value", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "newValue", "setValue", "(Ljava/lang/Object;)Ljava/lang/Object;", "a", "Ljava/lang/Object;", "getKey", "()Ljava/lang/Object;", "b", "getValue", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b<K, V> implements Map.Entry<K, V>, KMutableMap.Entry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final K f109341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final V f109342b;

        public b(K k10, V v10) {
            this.f109341a = k10;
            this.f109342b = v10;
        }

        @Override // java.util.Map.Entry
        public K getKey() {
            return this.f109341a;
        }

        @Override // java.util.Map.Entry
        public V getValue() {
            return this.f109342b;
        }

        @Override // java.util.Map.Entry
        public V setValue(V v10) {
            e.c();
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ConcurrentWeakMap.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\b\u0082\u0004\u0018\u0000*\u0004\b\u0002\u0010\u00012\b\u0012\u0004\u0012\u00028\u00020\u0002B!\u0012\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00020\u000bH\u0096\u0002¢\u0006\u0004\b\f\u0010\rR&\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lkotlinx/coroutines/debug/internal/d$c;", "E", "Lkotlin/collections/AbstractMutableSet;", "Lkotlin/Function2;", "factory", "<init>", "(Lkotlinx/coroutines/debug/internal/d;Lkotlin/jvm/functions/Function2;)V", "element", "", "add", "(Ljava/lang/Object;)Z", "", "iterator", "()Ljava/util/Iterator;", "a", "Lkotlin/jvm/functions/Function2;", "", "b", "()I", "size", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class c<E> extends AbstractMutableSet<E> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Function2<K, V, E> f109343a;

        /* JADX WARN: Multi-variable type inference failed */
        public c(@qd.l Function2<? super K, ? super V, ? extends E> function2) {
            this.f109343a = function2;
        }

        @Override // kotlin.collections.AbstractMutableSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
        public boolean add(E e10) {
            e.c();
            throw null;
        }

        @Override // kotlin.collections.AbstractMutableSet
        public int b() {
            return d.this.c();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        @qd.l
        public Iterator<E> iterator() {
            a aVar = (a) d.f109327c.get(d.this);
            Function2<K, V, E> function2 = this.f109343a;
            aVar.getClass();
            return aVar.new C1163a(function2);
        }
    }

    public d() {
        this(false, 1, null);
    }

    public static Object e(Object obj, Object obj2) {
        return obj;
    }

    public static Map.Entry g(Object obj, Object obj2) {
        return new b(obj, obj2);
    }

    private static final Map.Entry h(Object obj, Object obj2) {
        return new b(obj, obj2);
    }

    private static final Object i(Object obj, Object obj2) {
        return obj;
    }

    private final void n(o<?> oVar) {
        ((a) f109327c.get(this)).d(oVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        f109326b.decrementAndGet(this);
    }

    private final /* synthetic */ Object p() {
        return this.core$volatile;
    }

    private final /* synthetic */ int r() {
        return this._size$volatile;
    }

    private final synchronized V t(K k10, V v10) {
        V v11;
        a aVarN = (a) f109327c.get(this);
        while (true) {
            K k11 = k10;
            V v12 = v10;
            v11 = (V) a.m(aVarN, k11, v12, null, 4, null);
            if (v11 == e.f109347c) {
                aVarN = aVarN.n();
                f109327c.set(this, aVarN);
                k10 = k11;
                v10 = v12;
            }
        }
        return v11;
    }

    private final /* synthetic */ void v(Object obj) {
        this.core$volatile = obj;
    }

    private final /* synthetic */ void w(int i10) {
        this._size$volatile = i10;
    }

    @Override // kotlin.collections.AbstractMutableMap
    @qd.l
    public Set<Map.Entry<K, V>> a() {
        return new c(new kotlinx.coroutines.debug.internal.c());
    }

    @Override // kotlin.collections.AbstractMutableMap
    @qd.l
    public Set<K> b() {
        return new c(new kotlinx.coroutines.debug.internal.b());
    }

    @Override // kotlin.collections.AbstractMutableMap
    public int c() {
        return f109326b.get(this);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public void clear() {
        Iterator it = ((c) b()).iterator();
        while (it.hasNext()) {
            remove(it.next());
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    @qd.m
    public V get(@qd.m Object obj) {
        if (obj == null) {
            return null;
        }
        return (V) ((a) f109327c.get(this)).e(obj);
    }

    @Override // kotlin.collections.AbstractMutableMap, java.util.AbstractMap, java.util.Map
    @qd.m
    public V put(@qd.l K k10, @qd.l V v10) {
        V vT = (V) a.m((a) f109327c.get(this), k10, v10, null, 4, null);
        if (vT == e.f109347c) {
            vT = t(k10, v10);
        }
        if (vT == null) {
            f109326b.incrementAndGet(this);
        }
        return vT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractMap, java.util.Map
    @qd.m
    public V remove(@qd.m Object obj) {
        if (obj == 0) {
            return null;
        }
        V vT = (V) a.m((a) f109327c.get(this), obj, null, null, 4, null);
        if (vT == e.f109347c) {
            vT = t(obj, null);
        }
        if (vT != null) {
            f109326b.decrementAndGet(this);
        }
        return vT;
    }

    public final void u() {
        if (this.f109328a == null) {
            throw new IllegalStateException("Must be created with weakRefQueue = true");
        }
        while (true) {
            try {
                Reference<? extends K> referenceRemove = this.f109328a.remove();
                Intrinsics.n(referenceRemove, "null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
                n((o) referenceRemove);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }

    public /* synthetic */ d(boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? false : z10);
    }

    public d(boolean z10) {
        this.core$volatile = new a(16);
        this.f109328a = z10 ? new ReferenceQueue<>() : null;
    }
}