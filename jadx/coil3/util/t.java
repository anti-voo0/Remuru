package coil3.util;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: collections.kt */
/* JADX INFO: loaded from: classes3.dex */
@j4.b
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0017\u0088\u0001\b\u0092\u0001\u00020\u0007¨\u0006\u0019"}, d2 = {"Lcoil3/util/t;", "", "", "first", "second", "b", "(II)J", "", "value", "c", "(J)J", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "f", "(J)I", "g", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f69659a;

    private /* synthetic */ t(long j10) {
        this.f69659a = j10;
    }

    public static final /* synthetic */ t a(long j10) {
        return new t(j10);
    }

    public static long b(int i10, int i11) {
        return (((long) i11) & 4294967295L) | (((long) i10) << 32);
    }

    private static long c(long j10) {
        return j10;
    }

    public static boolean d(long j10, Object obj) {
        return (obj instanceof t) && j10 == ((t) obj).f69659a;
    }

    public static final boolean e(long j10, long j11) {
        return j10 == j11;
    }

    public static final int f(long j10) {
        return (int) (j10 >> 32);
    }

    public static final int g(long j10) {
        return (int) (j10 & 4294967295L);
    }

    public static int h(long j10) {
        return Long.hashCode(j10);
    }

    public static String i(long j10) {
        return "IntPair(value=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f69659a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f69659a);
    }

    public final /* synthetic */ long j() {
        return this.f69659a;
    }

    public String toString() {
        return i(this.f69659a);
    }
}