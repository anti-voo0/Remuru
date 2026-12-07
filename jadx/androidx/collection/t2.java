package androidx.collection;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.markers.KMutableIterator;
import kotlin.jvm.internal.markers.KMutableSet;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt;

/* JADX INFO: compiled from: ScatterSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u001d\u0010\u0017\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u001d\u0010\u0018\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/collection/t2;", "E", "Landroidx/collection/l3;", "", "Landroidx/collection/s2;", "parent", "<init>", "(Landroidx/collection/s2;)V", "element", "", "add", "(Ljava/lang/Object;)Z", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "", "iterator", "()Ljava/util/Iterator;", "remove", "retainAll", "removeAll", "b", "Landroidx/collection/s2;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class t2<E> extends l3<E> implements Set<E>, KMutableSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final s2<E> f6200b;

    /* JADX INFO: compiled from: ScatterSet.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010)\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/collection/t2$a", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "remove", "()V", "", "a", "I", "()I", "c", "(I)V", "current", "", "b", "Ljava/util/Iterator;", "()Ljava/util/Iterator;", "iterator", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a implements Iterator<E>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6201a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<E> f6202b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ t2<E> f6203c;

        /* JADX INFO: renamed from: androidx.collection.t2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ScatterSet.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "E", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "androidx.collection.MutableSetWrapper$iterator$1$iterator$1", f = "ScatterSet.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {1188}, m = "invokeSuspend", n = {"$this$iterator", "m$iv", "lastIndex$iv", "i$iv", "slot$iv", "bitCount$iv", "j$iv"}, s = {"L$0", "L$3", "I$0", "I$1", "J$0", "I$2", "I$3"})
        @SourceDebugExtension({"SMAP\nScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableSetWrapper$iterator$1$iterator$1\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,1210:1\n200#2,7:1211\n211#2,3:1219\n214#2,9:1223\n1399#3:1218\n1270#3:1222\n*S KotlinDebug\n*F\n+ 1 ScatterSet.kt\nandroidx/collection/MutableSetWrapper$iterator$1$iterator$1\n*L\n1186#1:1211,7\n1186#1:1219,3\n1186#1:1223,9\n1186#1:1218\n1186#1:1222\n*E\n"})
        static final class C0030a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f6204b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f6205c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f6206d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f6207e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f6208f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            int f6209g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            int f6210h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            long f6211i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            int f6212j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            private /* synthetic */ Object f6213k;

            /* JADX INFO: renamed from: l, reason: collision with root package name */
            final /* synthetic */ t2<E> f6214l;

            /* JADX INFO: renamed from: m, reason: collision with root package name */
            final /* synthetic */ a f6215m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0030a(t2<E> t2Var, a aVar, Continuation<? super C0030a> continuation) {
                super(2, continuation);
                this.f6214l = t2Var;
                this.f6215m = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0030a c0030a = new C0030a(this.f6214l, this.f6215m, continuation);
                c0030a.f6213k = obj;
                return c0030a;
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
            /* JADX WARN: Removed duplicated region for block: B:15:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x00a8  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x00b3  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005b -> B:23:0x00b1). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x005d -> B:14:0x0071). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x007a -> B:20:0x00a5). Please report as a decompilation issue!!! */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x00a2 -> B:20:0x00a5). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invokeSuspend(Object obj) {
                SequenceScope sequenceScope;
                a aVar;
                t2<E> t2Var;
                long[] jArr;
                int length;
                int i10;
                long j10;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = this.f6212j;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    sequenceScope = (SequenceScope) this.f6213k;
                    s2 s2Var = ((t2) this.f6214l).f6200b;
                    aVar = this.f6215m;
                    t2Var = this.f6214l;
                    jArr = s2Var.f6032a;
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
                int i12 = this.f6210h;
                int i13 = this.f6209g;
                long j11 = this.f6211i;
                int i14 = this.f6208f;
                int i15 = this.f6207e;
                long[] jArr2 = (long[]) this.f6206d;
                t2<E> t2Var2 = (t2) this.f6205c;
                a aVar2 = (a) this.f6204b;
                SequenceScope sequenceScope2 = (SequenceScope) this.f6213k;
                ResultKt.n(obj);
                j11 >>= 8;
                i12++;
                if (i12 < i13) {
                    if (i13 == 8) {
                        int i16 = i15;
                        i10 = i14;
                        length = i16;
                        jArr = jArr2;
                        t2Var = t2Var2;
                        aVar = aVar2;
                        sequenceScope = sequenceScope2;
                        if (i10 != length) {
                            i10++;
                            j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i17 = 8 - ((~(i10 - length)) >>> 31);
                                int i18 = i10;
                                i15 = length;
                                i14 = i18;
                                sequenceScope2 = sequenceScope;
                                i12 = 0;
                                jArr2 = jArr;
                                t2Var2 = t2Var;
                                i13 = i17;
                                aVar2 = aVar;
                                j11 = j10;
                                if (i12 < i13) {
                                    if ((255 & j11) < 128) {
                                        int i19 = (i14 << 3) + i12;
                                        aVar2.c(i19);
                                        Object obj2 = ((t2) t2Var2).f6200b.f6033b[i19];
                                        this.f6213k = sequenceScope2;
                                        this.f6204b = aVar2;
                                        this.f6205c = t2Var2;
                                        this.f6206d = jArr2;
                                        this.f6207e = i15;
                                        this.f6208f = i14;
                                        this.f6211i = j11;
                                        this.f6209g = i13;
                                        this.f6210h = i12;
                                        this.f6212j = 1;
                                        if (sequenceScope2.a(obj2, this) == coroutineSingletons) {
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
            public final Object invoke(SequenceScope<? super E> sequenceScope, Continuation<? super Unit> continuation) {
                return ((C0030a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(t2<E> t2Var) {
            this.f6203c = t2Var;
            this.f6202b = SequencesKt.a(new C0030a(t2Var, this, null));
        }

        public final int a() {
            return this.f6201a;
        }

        public final Iterator<E> b() {
            return this.f6202b;
        }

        public final void c(int i10) {
            this.f6201a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6202b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            return this.f6202b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f6201a != -1) {
                ((t2) this.f6203c).f6200b.n0(this.f6201a);
                this.f6201a = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(@qd.l s2<E> parent) {
        super(parent);
        Intrinsics.p(parent, "parent");
        this.f6200b = parent;
    }

    @Override // androidx.collection.l3, java.util.Set, java.util.Collection
    public boolean add(E e10) {
        return this.f6200b.C(e10);
    }

    @Override // androidx.collection.l3, java.util.Set, java.util.Collection
    public boolean addAll(@qd.l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        return this.f6200b.G(elements);
    }

    @Override // androidx.collection.l3, java.util.Set, java.util.Collection
    public void clear() {
        this.f6200b.L();
    }

    @Override // androidx.collection.l3, java.util.Set, java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<E> iterator() {
        return new a(this);
    }

    @Override // androidx.collection.l3, java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.f6200b.g0(obj);
    }

    @Override // androidx.collection.l3, java.util.Set, java.util.Collection
    public boolean removeAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        return this.f6200b.k0(elements);
    }

    @Override // androidx.collection.l3, java.util.Set, java.util.Collection
    public boolean retainAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        return this.f6200b.s0(elements);
    }
}