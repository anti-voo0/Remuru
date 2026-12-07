package kotlin.ranges;

import kotlin.Metadata;
import kotlin.collections.CharIterator;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Progressions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0016\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u001c\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0014¨\u0006%"}, d2 = {"Lkotlin/ranges/CharProgression;", "", "", "start", "endInclusive", "", "step", "<init>", "(CCI)V", "Lkotlin/collections/CharIterator;", "n", "()Lkotlin/collections/CharIterator;", "", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "C", "j", "()C", "first", "b", "l", "last", "c", "I", "m", "d", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class CharProgression implements Iterable<Character>, KMappedMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    public static final Companion f108422d = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f108423a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f108424b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f108425c;

    /* JADX INFO: compiled from: Progressions.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkotlin/ranges/CharProgression$Companion;", "", "<init>", "()V", "", "rangeStart", "rangeEnd", "", "step", "Lkotlin/ranges/CharProgression;", "a", "(CCI)Lkotlin/ranges/CharProgression;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @l
        public final CharProgression a(char c10, char c11, int i10) {
            return new CharProgression(c10, c11, i10);
        }

        private Companion() {
        }
    }

    public CharProgression(char c10, char c11, int i10) {
        if (i10 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i10 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f108423a = c10;
        this.f108424b = (char) ProgressionUtilKt.c(c10, c11, i10);
        this.f108425c = i10;
    }

    public boolean equals(@m Object obj) {
        if (!(obj instanceof CharProgression)) {
            return false;
        }
        if (isEmpty() && ((CharProgression) obj).isEmpty()) {
            return true;
        }
        CharProgression charProgression = (CharProgression) obj;
        return this.f108423a == charProgression.f108423a && this.f108424b == charProgression.f108424b && this.f108425c == charProgression.f108425c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f108423a * 31) + this.f108424b) * 31) + this.f108425c;
    }

    public boolean isEmpty() {
        return this.f108425c > 0 ? Intrinsics.t(this.f108423a, this.f108424b) > 0 : Intrinsics.t(this.f108423a, this.f108424b) < 0;
    }

    public final char j() {
        return this.f108423a;
    }

    public final char l() {
        return this.f108424b;
    }

    public final int m() {
        return this.f108425c;
    }

    @Override // java.lang.Iterable
    @l
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public CharIterator iterator() {
        return new CharProgressionIterator(this.f108423a, this.f108424b, this.f108425c);
    }

    @l
    public String toString() {
        StringBuilder sb2;
        int i10;
        if (this.f108425c > 0) {
            sb2 = new StringBuilder();
            sb2.append(this.f108423a);
            sb2.append("..");
            sb2.append(this.f108424b);
            sb2.append(" step ");
            i10 = this.f108425c;
        } else {
            sb2 = new StringBuilder();
            sb2.append(this.f108423a);
            sb2.append(" downTo ");
            sb2.append(this.f108424b);
            sb2.append(" step ");
            i10 = -this.f108425c;
        }
        sb2.append(i10);
        return sb2.toString();
    }
}