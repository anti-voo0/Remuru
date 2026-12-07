package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AnimationSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0018\u0088\u0001\t\u0092\u0001\u00020\b¨\u0006\u001a"}, d2 = {"Landroidx/compose/animation/core/v2;", "", "", "offsetMillis", "Landroidx/compose/animation/core/w2;", "offsetType", "b", "(II)J", "", "value", "c", "(J)J", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "g", "(J)I", "h", "animation-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class v2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f6980a;

    private /* synthetic */ v2(long j10) {
        this.f6980a = j10;
    }

    public static final /* synthetic */ v2 a(long j10) {
        return new v2(j10);
    }

    public static long b(int i10, int i11) {
        return i10 * i11;
    }

    private static long c(long j10) {
        return j10;
    }

    public static long d(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i12 & 2) != 0) {
            w2.f6993b.getClass();
            i11 = w2.f6994c;
        }
        return i10 * i11;
    }

    public static boolean e(long j10, Object obj) {
        return (obj instanceof v2) && j10 == ((v2) obj).f6980a;
    }

    public static final boolean f(long j10, long j11) {
        return j10 == j11;
    }

    public static final int g(long j10) {
        return Math.abs((int) j10);
    }

    public static final int h(long j10) {
        boolean z10 = j10 > 0;
        if (z10) {
            w2.f6993b.getClass();
            return w2.f6995d;
        }
        if (z10) {
            throw new NoWhenBranchMatchedException();
        }
        w2.f6993b.getClass();
        return w2.f6994c;
    }

    public static int i(long j10) {
        return Long.hashCode(j10);
    }

    public static String j(long j10) {
        return "StartOffset(value=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return e(this.f6980a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f6980a);
    }

    public final /* synthetic */ long k() {
        return this.f6980a;
    }

    public String toString() {
        return j(this.f6980a);
    }
}