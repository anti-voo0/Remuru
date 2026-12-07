package kotlin.sequences;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0007\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B-\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0006¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lkotlin/sequences/GeneratorSequence;", "", "T", "Lkotlin/sequences/Sequence;", "Lkotlin/Function0;", "getInitialValue", "Lkotlin/Function1;", "getNextValue", "<init>", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "Lkotlin/jvm/functions/Function0;", "b", "Lkotlin/jvm/functions/Function1;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class GeneratorSequence<T> implements Sequence<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function0<T> f108532a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Function1<T, T> f108533b;

    /* JADX INFO: renamed from: kotlin.sequences.GeneratorSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR$\u0010\u000e\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\n\u001a\u0004\b\u000b\u0010\u0006\"\u0004\b\f\u0010\rR\"\u0010\u0015\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"kotlin/sequences/GeneratorSequence$iterator$1", "", "", "a", "()V", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "Ljava/lang/Object;", "b", "d", "(Ljava/lang/Object;)V", "nextItem", "", "I", "c", "()I", "e", "(I)V", "nextState", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<T>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private T f108534a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f108535b = -2;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ GeneratorSequence<T> f108536c;

        AnonymousClass1(GeneratorSequence<T> generatorSequence) {
            this.f108536c = generatorSequence;
        }

        private final void a() {
            T t10;
            if (this.f108535b == -2) {
                t10 = (T) ((GeneratorSequence) this.f108536c).f108532a.invoke();
            } else {
                Function1 function1 = ((GeneratorSequence) this.f108536c).f108533b;
                T t11 = this.f108534a;
                Intrinsics.m(t11);
                t10 = (T) function1.invoke(t11);
            }
            this.f108534a = t10;
            this.f108535b = t10 == null ? 0 : 1;
        }

        public final T b() {
            return this.f108534a;
        }

        public final int c() {
            return this.f108535b;
        }

        public final void d(T t10) {
            this.f108534a = t10;
        }

        public final void e(int i10) {
            this.f108535b = i10;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f108535b < 0) {
                a();
            }
            return this.f108535b == 1;
        }

        @Override // java.util.Iterator
        public T next() {
            if (this.f108535b < 0) {
                a();
            }
            if (this.f108535b == 0) {
                throw new NoSuchElementException();
            }
            T t10 = this.f108534a;
            Intrinsics.n(t10, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
            this.f108535b = -1;
            return t10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public GeneratorSequence(@qd.l Function0<? extends T> getInitialValue, @qd.l Function1<? super T, ? extends T> getNextValue) {
        Intrinsics.p(getInitialValue, "getInitialValue");
        Intrinsics.p(getNextValue, "getNextValue");
        this.f108532a = getInitialValue;
        this.f108533b = getNextValue;
    }

    @Override // kotlin.sequences.Sequence
    @qd.l
    public Iterator<T> iterator() {
        return new AnonymousClass1(this);
    }
}