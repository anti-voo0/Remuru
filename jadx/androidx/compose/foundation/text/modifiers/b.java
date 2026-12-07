package androidx.compose.foundation.text.modifiers;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ParagraphLayoutCache.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0081@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, d2 = {"Landroidx/compose/foundation/text/modifiers/b;", "", "", "flag", "f", "(J)J", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "i", "()J", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f14814b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f14815c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f14816d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f14817e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f14818f = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f14819a;

    /* JADX INFO: compiled from: ParagraphLayoutCache.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/compose/foundation/text/modifiers/b$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/modifiers/b;", "MarkDirtyStyle", "J", "d", "()J", "MarkDirtyDensity", "b", "MarkDirtyNode", "c", "LayoutWithConstraints", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final long a() {
            return b.f14818f;
        }

        public final long b() {
            return b.f14816d;
        }

        public final long c() {
            return b.f14817e;
        }

        public final long d() {
            return b.f14815c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ b(long j10) {
        this.f14819a = j10;
    }

    public static final /* synthetic */ b e(long j10) {
        return new b(j10);
    }

    private static long f(long j10) {
        return j10;
    }

    public static boolean g(long j10, Object obj) {
        return (obj instanceof b) && j10 == ((b) obj).f14819a;
    }

    public static final boolean h(long j10, long j11) {
        return j10 == j11;
    }

    public static int j(long j10) {
        return Long.hashCode(j10);
    }

    public static String k(long j10) {
        return "LayoutCacheOperation(flag=" + j10 + ')';
    }

    public boolean equals(Object obj) {
        return g(this.f14819a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f14819a);
    }

    public final long i() {
        return this.f14819a;
    }

    public final /* synthetic */ long l() {
        return this.f14819a;
    }

    public String toString() {
        return k(this.f14819a);
    }
}