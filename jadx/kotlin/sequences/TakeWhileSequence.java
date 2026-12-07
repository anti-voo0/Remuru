package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0007\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B)\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lkotlin/sequences/TakeWhileSequence;", "T", "Lkotlin/sequences/Sequence;", "sequence", "Lkotlin/Function1;", "", "predicate", "<init>", "(Lkotlin/sequences/Sequence;Lkotlin/jvm/functions/Function1;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "Lkotlin/sequences/Sequence;", "b", "Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TakeWhileSequence<T> implements Sequence<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Sequence<T> f108646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<T, Boolean> f108647b;

    /* JADX INFO: renamed from: kotlin.sequences.TakeWhileSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006¢\u0006\f\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\fR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"kotlin/sequences/TakeWhileSequence$iterator$1", "", "", "a", "()V", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "Ljava/util/Iterator;", "b", "()Ljava/util/Iterator;", "iterator", "", "I", "d", "()I", "g", "(I)V", "nextState", "c", "Ljava/lang/Object;", "e", "(Ljava/lang/Object;)V", "nextItem", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator<T> f108648a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f108649b = -1;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private T f108650c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TakeWhileSequence<T> f108651d;

        AnonymousClass1(TakeWhileSequence<T> takeWhileSequence) {
            this.f108651d = takeWhileSequence;
            this.f108648a = ((TakeWhileSequence) takeWhileSequence).f108646a.iterator();
        }

        private final void a() {
            if (this.f108648a.hasNext()) {
                T next = this.f108648a.next();
                if (((Boolean) ((TakeWhileSequence) this.f108651d).f108647b.invoke(next)).booleanValue()) {
                    this.f108649b = 1;
                    this.f108650c = next;
                    return;
                }
            }
            this.f108649b = 0;
        }

        public final Iterator<T> b() {
            return this.f108648a;
        }

        public final T c() {
            return this.f108650c;
        }

        public final int d() {
            return this.f108649b;
        }

        public final void e(T t10) {
            this.f108650c = t10;
        }

        public final void g(int i10) {
            this.f108649b = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f108649b == -1) {
                a();
            }
            return this.f108649b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f108649b == -1) {
                a();
            }
            if (this.f108649b == 0) {
                throw new NoSuchElementException();
            }
            T t10 = this.f108650c;
            this.f108650c = null;
            this.f108649b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TakeWhileSequence(@qd.l Sequence<? extends T> sequence, @qd.l Function1<? super T, Boolean> predicate) {
        Intrinsics.p(sequence, "sequence");
        Intrinsics.p(predicate, "predicate");
        this.f108646a = sequence;
        this.f108647b = predicate;
    }

    @Override // kotlin.sequences.Sequence
    @qd.l
    public Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }
}