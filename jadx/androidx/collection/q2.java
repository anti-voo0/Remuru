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

/* JADX INFO: compiled from: OrderedScatterSet.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0096\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u001d\u0010\u0017\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u001d\u0010\u0018\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0018\u0010\u000fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Landroidx/collection/q2;", "E", "Landroidx/collection/f3;", "", "Landroidx/collection/p2;", "parent", "<init>", "(Landroidx/collection/p2;)V", "element", "", "add", "(Ljava/lang/Object;)Z", "", "elements", "addAll", "(Ljava/util/Collection;)Z", "", "clear", "()V", "", "iterator", "()Ljava/util/Iterator;", "remove", "retainAll", "removeAll", "b", "Landroidx/collection/p2;", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class q2<E> extends f3<E> implements Set<E>, KMutableSet {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p2<E> f6161b;

    /* JADX INFO: compiled from: OrderedScatterSet.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0010)\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010(\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0003\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0016"}, d2 = {"androidx/collection/q2$a", "", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "", "remove", "()V", "", "a", "I", "()I", "c", "(I)V", "current", "", "b", "Ljava/util/Iterator;", "()Ljava/util/Iterator;", "iterator", "collection"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a implements Iterator<E>, KMutableIterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f6162a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Iterator<E> f6163b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ q2<E> f6164c;

        /* JADX INFO: renamed from: androidx.collection.q2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: OrderedScatterSet.kt */
        @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "E", "Lkotlin/sequences/SequenceScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
        @DebugMetadata(c = "androidx.collection.MutableOrderedSetWrapper$iterator$1$iterator$1", f = "OrderedScatterSet.kt", i = {0, 0, 0}, l = {1489}, m = "invokeSuspend", n = {"$this$iterator", "nodes$iv", "previousNode$iv"}, s = {"L$0", "L$3", "I$0"})
        @SourceDebugExtension({"SMAP\nOrderedScatterSet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedSetWrapper$iterator$1$iterator$1\n+ 2 OrderedScatterSet.kt\nandroidx/collection/OrderedScatterSet\n+ 3 SieveCache.kt\nandroidx/collection/SieveCacheKt\n*L\n1#1,1511:1\n255#2,6:1512\n261#2,4:1519\n1123#3:1518\n*S KotlinDebug\n*F\n+ 1 OrderedScatterSet.kt\nandroidx/collection/MutableOrderedSetWrapper$iterator$1$iterator$1\n*L\n1487#1:1512,6\n1487#1:1519,4\n1487#1:1518\n*E\n"})
        static final class C0029a extends RestrictedSuspendLambda implements Function2<SequenceScope<? super E>, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f6165b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            Object f6166c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            Object f6167d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f6168e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            int f6169f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            private /* synthetic */ Object f6170g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            final /* synthetic */ q2<E> f6171h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            final /* synthetic */ a f6172i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0029a(q2<E> q2Var, a aVar, Continuation<? super C0029a> continuation) {
                super(2, continuation);
                this.f6171h = q2Var;
                this.f6172i = aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                C0029a c0029a = new C0029a(this.f6171h, this.f6172i, continuation);
                c0029a.f6170g = obj;
                return c0029a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                q2<E> q2Var;
                int i10;
                a aVar;
                long[] jArr;
                SequenceScope sequenceScope;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i11 = this.f6169f;
                if (i11 == 0) {
                    ResultKt.n(obj);
                    SequenceScope sequenceScope2 = (SequenceScope) this.f6170g;
                    p2 p2Var = ((q2) this.f6171h).f6161b;
                    a aVar2 = this.f6172i;
                    q2Var = this.f6171h;
                    long[] jArr2 = p2Var.f5948c;
                    i10 = p2Var.f5950e;
                    aVar = aVar2;
                    jArr = jArr2;
                    sequenceScope = sequenceScope2;
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f6168e;
                    jArr = (long[]) this.f6167d;
                    q2Var = (q2) this.f6166c;
                    aVar = (a) this.f6165b;
                    sequenceScope = (SequenceScope) this.f6170g;
                    ResultKt.n(obj);
                }
                while (i10 != Integer.MAX_VALUE) {
                    int i12 = (int) ((jArr[i10] >> 31) & 2147483647L);
                    aVar.c(i10);
                    Object obj2 = ((q2) q2Var).f6161b.f5947b[i10];
                    this.f6170g = sequenceScope;
                    this.f6165b = aVar;
                    this.f6166c = q2Var;
                    this.f6167d = jArr;
                    this.f6168e = i12;
                    this.f6169f = 1;
                    if (sequenceScope.a(obj2, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    i10 = i12;
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(SequenceScope<? super E> sequenceScope, Continuation<? super Unit> continuation) {
                return ((C0029a) create(sequenceScope, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        a(q2<E> q2Var) {
            this.f6164c = q2Var;
            this.f6163b = SequencesKt.a(new C0029a(q2Var, this, null));
        }

        public final int a() {
            return this.f6162a;
        }

        public final Iterator<E> b() {
            return this.f6163b;
        }

        public final void c(int i10) {
            this.f6162a = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f6163b.hasNext();
        }

        @Override // java.util.Iterator
        public E next() {
            return this.f6163b.next();
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.f6162a != -1) {
                ((q2) this.f6164c).f6161b.A0(this.f6162a);
                this.f6162a = -1;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(@qd.l p2<E> parent) {
        super(parent);
        Intrinsics.p(parent, "parent");
        this.f6161b = parent;
    }

    @Override // androidx.collection.f3, java.util.Set, java.util.Collection
    public boolean add(E e10) {
        return this.f6161b.M(e10);
    }

    @Override // androidx.collection.f3, java.util.Set, java.util.Collection
    public boolean addAll(@qd.l Collection<? extends E> elements) {
        Intrinsics.p(elements, "elements");
        return this.f6161b.Q(elements);
    }

    @Override // androidx.collection.f3, java.util.Set, java.util.Collection
    public void clear() {
        this.f6161b.V();
    }

    @Override // androidx.collection.f3, java.util.Set, java.util.Collection, java.lang.Iterable
    @qd.l
    public Iterator<E> iterator() {
        return new a(this);
    }

    @Override // androidx.collection.f3, java.util.Set, java.util.Collection
    public boolean remove(Object obj) {
        return this.f6161b.t0(obj);
    }

    @Override // androidx.collection.f3, java.util.Set, java.util.Collection
    public boolean removeAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        return this.f6161b.x0(elements);
    }

    @Override // androidx.collection.f3, java.util.Set, java.util.Collection
    public boolean retainAll(@qd.l Collection<? extends Object> elements) {
        Intrinsics.p(elements, "elements");
        return this.f6161b.G0(elements);
    }
}