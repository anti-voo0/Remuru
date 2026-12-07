package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ValueInsets.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0081@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0015\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u000bR\u0012\u0010\u0017\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u000bR\u0012\u0010\u0019\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u000bR\u0012\u0010\u001b\u001a\u00020\t8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u000b\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/layout/r3;", "", "", "packedValue", "b", "(J)J", "", "k", "(J)Ljava/lang/String;", "", "j", "(J)I", "other", "", "c", "(JLjava/lang/Object;)Z", "a", "J", "g", "()J", "f", "left", "i", "top", "h", "right", "e", "bottom", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
@SourceDebugExtension({"SMAP\nValueInsets.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValueInsets.android.kt\nandroidx/compose/ui/layout/ValueInsets\n*L\n1#1,67:1\n28#1,10:68\n*S KotlinDebug\n*F\n+ 1 ValueInsets.android.kt\nandroidx/compose/ui/layout/ValueInsets\n*L\n40#1:68,10\n*E\n"})
public final class r3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f34278a;

    private /* synthetic */ r3(long j10) {
        this.f34278a = j10;
    }

    public static final /* synthetic */ r3 a(long j10) {
        return new r3(j10);
    }

    public static long b(long j10) {
        return j10;
    }

    public static boolean c(long j10, Object obj) {
        return (obj instanceof r3) && j10 == ((r3) obj).f34278a;
    }

    public static final boolean d(long j10, long j11) {
        return j10 == j11;
    }

    public static final int e(long j10) {
        return (int) (j10 & okhttp3.internal.ws.g.f115525t);
    }

    public static final int f(long j10) {
        return (int) ((j10 >>> 48) & okhttp3.internal.ws.g.f115525t);
    }

    public static final int h(long j10) {
        return (int) ((j10 >>> 16) & okhttp3.internal.ws.g.f115525t);
    }

    public static final int i(long j10) {
        return (int) ((j10 >>> 32) & okhttp3.internal.ws.g.f115525t);
    }

    public static int j(long j10) {
        return Long.hashCode(j10);
    }

    @qd.l
    public static String k(long j10) {
        StringBuilder sb2 = new StringBuilder("ValueInsets(");
        sb2.append((int) ((j10 >>> 48) & okhttp3.internal.ws.g.f115525t));
        sb2.append(", ");
        sb2.append((int) ((j10 >>> 32) & okhttp3.internal.ws.g.f115525t));
        sb2.append(", ");
        sb2.append((int) ((j10 >>> 16) & okhttp3.internal.ws.g.f115525t));
        sb2.append(", ");
        return androidx.collection.j0.a(sb2, (int) (j10 & okhttp3.internal.ws.g.f115525t), ')');
    }

    public boolean equals(Object obj) {
        return c(this.f34278a, obj);
    }

    public final long g() {
        return this.f34278a;
    }

    public int hashCode() {
        return Long.hashCode(this.f34278a);
    }

    public final /* synthetic */ long l() {
        return this.f34278a;
    }

    @qd.l
    public String toString() {
        return k(this.f34278a);
    }
}