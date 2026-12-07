package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\t\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B3\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lkotlin/sequences/FilteringSequence;", "T", "Lkotlin/sequences/Sequence;", "sequence", "", "sendWhen", "Lkotlin/Function1;", "predicate", "<init>", "(Lkotlin/sequences/Sequence;ZLkotlin/jvm/functions/Function1;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "Lkotlin/sequences/Sequence;", "b", "Z", "c", "Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class FilteringSequence<T> implements Sequence<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Sequence<T> f108514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f108515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Function1<T, Boolean> f108516c;

    /* JADX INFO: renamed from: kotlin.sequences.FilteringSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"kotlin/sequences/FilteringSequence$iterator$1", "", "", "a", "()V", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "Ljava/util/Iterator;", "b", "()Ljava/util/Iterator;", "iterator", "", "I", "d", "()I", "g", "(I)V", "nextState", "c", "Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "nextItem", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f108517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f108518b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f108519c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ FilteringSequence<T> f108520d;

        AnonymousClass1(FilteringSequence<T> filteringSequence) {
            this.f108520d = filteringSequence;
            this.f108517a = ((FilteringSequence) filteringSequence).f108514a.iterator();
        }

        private final void a() {
            while (this.f108517a.hasNext()) {
                T next = this.f108517a.next();
                if (((Boolean) ((FilteringSequence) this.f108520d).f108516c.invoke(next)).booleanValue() == ((FilteringSequence) this.f108520d).f108515b) {
                    this.f108519c = next;
                    this.f108518b = 1;
                    return;
                }
            }
            this.f108518b = 0;
        }

        public final Iterator<T> b() {
            return this.f108517a;
        }

        public final T c() {
            return this.f108519c;
        }

        public final int d() {
            return this.f108518b;
        }

        public final void e(T t10) {
            this.f108519c = t10;
        }

        public final void g(int i10) {
            this.f108518b = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f108518b == -1) {
                a();
            }
            return this.f108518b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f108518b == -1) {
                a();
            }
            if (this.f108518b == 0) {
                throw new NoSuchElementException();
            }
            T t10 = this.f108519c;
            this.f108519c = null;
            this.f108518b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilteringSequence(@qd.l Sequence<? extends T> sequence, boolean z10, @qd.l Function1<? super T, Boolean> predicate) {
        Intrinsics.p(sequence, "sequence");
        Intrinsics.p(predicate, "predicate");
        this.f108514a = sequence;
        this.f108515b = z10;
        this.f108516c = predicate;
    }

    @Override // kotlin.sequences.Sequence
    @qd.l
    public Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }

    public /* synthetic */ FilteringSequence(Sequence sequence, boolean z10, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(sequence, (i10 & 2) != 0 ? true : z10, function1);
    }
}