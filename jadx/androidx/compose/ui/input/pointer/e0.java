package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;

/* JADX INFO: compiled from: PointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/input/pointer/e0;", "", "", "value", "b", "(J)J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "e", "()J", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class e0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f33833a;

    private /* synthetic */ e0(long j10) {
        this.f33833a = j10;
    }

    public static final /* synthetic */ e0 a(long j10) {
        return new e0(j10);
    }

    public static long b(long j10) {
        return j10;
    }

    public static boolean c(long j10, Object obj) {
        return (obj instanceof e0) && j10 == ((e0) obj).f33833a;
    }

    public static final boolean d(long j10, long j11) {
        return j10 == j11;
    }

    public static int f(long j10) {
        return Long.hashCode(j10);
    }

    public static String g(long j10) {
        return "PointerId(value=" + j10 + ')';
    }

    public final long e() {
        return this.f33833a;
    }

    public boolean equals(Object obj) {
        return c(this.f33833a, obj);
    }

    public final /* synthetic */ long h() {
        return this.f33833a;
    }

    public int hashCode() {
        return Long.hashCode(this.f33833a);
    }

    public String toString() {
        return g(this.f33833a);
    }
}