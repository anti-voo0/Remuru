package kotlin.text;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: Strings.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B[\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012:\u0010\u000e\u001a6\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f0\b¢\u0006\u0002\b\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0007\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017RH\u0010\u000e\u001a6\u0012\u0004\u0012\u00020\u0003\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\f0\b¢\u0006\u0002\b\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lkotlin/text/DelimitedRangesSequence;", "Lkotlin/sequences/Sequence;", "Lkotlin/ranges/IntRange;", "", "input", "", "startIndex", "limit", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "currentIndex", "Lkotlin/Pair;", "Lkotlin/ExtensionFunctionType;", "getNextMatch", "<init>", "(Ljava/lang/CharSequence;IILkotlin/jvm/functions/Function2;)V", "", "iterator", "()Ljava/util/Iterator;", "a", "Ljava/lang/CharSequence;", "b", "I", "c", "d", "Lkotlin/jvm/functions/Function2;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class DelimitedRangesSequence implements Sequence<IntRange> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CharSequence f108697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f108698b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f108699c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final Function2<CharSequence, Integer, Pair<Integer, Integer>> f108700d;

    /* JADX INFO: renamed from: kotlin.text.DelimitedRangesSequence$iterator$1, reason: invalid class name */
    /* JADX INFO: compiled from: Strings.kt */
    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0015*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0016\u0010\u000e\"\u0004\b\u0017\u0010\u0010R$\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001f\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0012\u0010\u000e\"\u0004\b\u001e\u0010\u0010¨\u0006 "}, d2 = {"kotlin/text/DelimitedRangesSequence$iterator$1", "", "Lkotlin/ranges/IntRange;", "", "a", "()V", "h", "()Lkotlin/ranges/IntRange;", "", "hasNext", "()Z", "", "I", "g", "()I", "n", "(I)V", "nextState", "b", "c", "j", "currentStartIndex", "e", "m", "nextSearchIndex", "d", "Lkotlin/ranges/IntRange;", "l", "(Lkotlin/ranges/IntRange;)V", "nextItem", "i", "counter", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class AnonymousClass1 implements Iterator<IntRange>, KMappedMarker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f108701a = -1;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f108702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f108703c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private IntRange f108704d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f108705e;

        AnonymousClass1() {
            int I = RangesKt.I(DelimitedRangesSequence.this.f108698b, 0, DelimitedRangesSequence.this.f108697a.length());
            this.f108702b = I;
            this.f108703c = I;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final void a() {
            Pair pair;
            if (this.f108703c < 0) {
                this.f108701a = 0;
                this.f108704d = null;
                return;
            }
            if (DelimitedRangesSequence.this.f108699c > 0) {
                int i10 = this.f108705e + 1;
                this.f108705e = i10;
                if (i10 >= DelimitedRangesSequence.this.f108699c) {
                    this.f108704d = new IntRange(this.f108702b, StringsKt__StringsKt.A3(DelimitedRangesSequence.this.f108697a), 1);
                    this.f108703c = -1;
                } else if (this.f108703c <= DelimitedRangesSequence.this.f108697a.length() && (pair = (Pair) DelimitedRangesSequence.this.f108700d.invoke(DelimitedRangesSequence.this.f108697a, Integer.valueOf(this.f108703c))) != null) {
                    int iIntValue = ((Number) pair.a()).intValue();
                    int iIntValue2 = ((Number) pair.b()).intValue();
                    this.f108704d = RangesKt.W1(this.f108702b, iIntValue);
                    int i11 = iIntValue + iIntValue2;
                    this.f108702b = i11;
                    this.f108703c = i11 + (iIntValue2 == 0 ? 1 : 0);
                } else {
                    this.f108704d = new IntRange(this.f108702b, StringsKt__StringsKt.A3(DelimitedRangesSequence.this.f108697a), 1);
                    this.f108703c = -1;
                }
            }
            this.f108701a = 1;
        }

        public final int b() {
            return this.f108705e;
        }

        public final int c() {
            return this.f108702b;
        }

        public final IntRange d() {
            return this.f108704d;
        }

        public final int e() {
            return this.f108703c;
        }

        public final int g() {
            return this.f108701a;
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public IntRange next() {
            if (this.f108701a == -1) {
                a();
            }
            if (this.f108701a == 0) {
                throw new NoSuchElementException();
            }
            IntRange intRange = this.f108704d;
            Intrinsics.n(intRange, "null cannot be cast to non-null type kotlin.ranges.IntRange");
            this.f108704d = null;
            this.f108701a = -1;
            return intRange;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.f108701a == -1) {
                a();
            }
            return this.f108701a == 1;
        }

        public final void i(int i10) {
            this.f108705e = i10;
        }

        public final void j(int i10) {
            this.f108702b = i10;
        }

        public final void l(IntRange intRange) {
            this.f108704d = intRange;
        }

        public final void m(int i10) {
            this.f108703c = i10;
        }

        public final void n(int i10) {
            this.f108701a = i10;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DelimitedRangesSequence(@qd.l CharSequence input, int i10, int i11, @qd.l Function2<? super CharSequence, ? super Integer, Pair<Integer, Integer>> getNextMatch) {
        Intrinsics.p(input, "input");
        Intrinsics.p(getNextMatch, "getNextMatch");
        this.f108697a = input;
        this.f108698b = i10;
        this.f108699c = i11;
        this.f108700d = getNextMatch;
    }

    @Override // kotlin.sequences.Sequence
    @qd.l
    public Iterator<IntRange> iterator() {
        return new AnonymousClass1();
    }
}