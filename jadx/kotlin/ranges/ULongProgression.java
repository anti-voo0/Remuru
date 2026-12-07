package kotlin.ranges;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.ULong;
import kotlin.UnsignedKt;
import kotlin.internal.UProgressionUtilKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.markers.KMappedMarker;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: ULongRange.kt */
/* JADX INFO: loaded from: classes7.dex */
@SinceKotlin(version = "1.5")
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0017\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001$B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\tH\u0086\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001d\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010 \u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001a\u001a\u0004\b\"\u0010\u001c¨\u0006%"}, d2 = {"Lkotlin/ranges/ULongProgression;", "", "Lkotlin/ULong;", "start", "endInclusive", "", "step", "<init>", "(JJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "iterator", "()Ljava/util/Iterator;", "", "isEmpty", "()Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "J", "j", "()J", "first", "b", "l", "last", "c", "m", "d", "Companion", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
public class ULongProgression implements Iterable<ULong>, KMappedMarker {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    public static final Companion f108458d = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f108459a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f108460b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f108461c;

    /* JADX INFO: compiled from: ULongRange.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lkotlin/ranges/ULongProgression$Companion;", "", "<init>", "()V", "Lkotlin/ULong;", "rangeStart", "rangeEnd", "", "step", "Lkotlin/ranges/ULongProgression;", "a", "(JJJ)Lkotlin/ranges/ULongProgression;", "kotlin-stdlib"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @l
        public final ULongProgression a(long j10, long j11, long j12) {
            return new ULongProgression(j10, j11, j12, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ ULongProgression(long j10, long j11, long j12, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12);
    }

    public boolean equals(@m Object obj) {
        if (!(obj instanceof ULongProgression)) {
            return false;
        }
        if (isEmpty() && ((ULongProgression) obj).isEmpty()) {
            return true;
        }
        ULongProgression uLongProgression = (ULongProgression) obj;
        return this.f108459a == uLongProgression.f108459a && this.f108460b == uLongProgression.f108460b && this.f108461c == uLongProgression.f108461c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j10 = this.f108459a;
        long j11 = j10 >>> 32;
        ULong.h(j11);
        int i10 = ((int) (j10 ^ j11)) * 31;
        long j12 = this.f108460b;
        int i11 = (i10 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
        long j13 = this.f108461c;
        return i11 + ((int) ((j13 >>> 32) ^ j13));
    }

    public boolean isEmpty() {
        long j10 = this.f108461c;
        long j11 = this.f108459a;
        long j12 = this.f108460b;
        return j10 > 0 ? Long.compareUnsigned(j11, j12) > 0 : Long.compareUnsigned(j11, j12) < 0;
    }

    @Override // java.lang.Iterable
    @l
    public final Iterator<ULong> iterator() {
        return new j(this.f108459a, this.f108460b, this.f108461c, null);
    }

    public final long j() {
        return this.f108459a;
    }

    public final long l() {
        return this.f108460b;
    }

    public final long m() {
        return this.f108461c;
    }

    @l
    public String toString() {
        StringBuilder sb2;
        long j10;
        if (this.f108461c > 0) {
            sb2 = new StringBuilder();
            sb2.append((Object) ULong.d0(this.f108459a));
            sb2.append("..");
            sb2.append((Object) UnsignedKt.t(this.f108460b, 10));
            sb2.append(" step ");
            j10 = this.f108461c;
        } else {
            sb2 = new StringBuilder();
            sb2.append((Object) ULong.d0(this.f108459a));
            sb2.append(" downTo ");
            sb2.append((Object) UnsignedKt.t(this.f108460b, 10));
            sb2.append(" step ");
            j10 = -this.f108461c;
        }
        sb2.append(j10);
        return sb2.toString();
    }

    private ULongProgression(long j10, long j11, long j12) {
        if (j12 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (j12 == Long.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Long.MIN_VALUE to avoid overflow on negation.");
        }
        this.f108459a = j10;
        this.f108460b = UProgressionUtilKt.c(j10, j11, j12);
        this.f108461c = j12;
    }
}