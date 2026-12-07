package androidx.compose.ui.unit;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TextUnit.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/unit/c0;", "", "", "type", "e", "(J)J", "", "i", "(J)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "b", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37207b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final long f37208c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f37209d = 4294967296L;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f37210e = 8589934592L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f37211a;

    /* JADX INFO: compiled from: TextUnit.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/unit/c0$a;", "", "<init>", "()V", "Landroidx/compose/ui/unit/c0;", "Unspecified", "J", "c", "()J", "Sp", "b", "Em", "a", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final long a() {
            return c0.f37210e;
        }

        public final long b() {
            return c0.f37209d;
        }

        public final long c() {
            return c0.f37208c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ c0(long j10) {
        this.f37211a = j10;
    }

    public static final /* synthetic */ c0 d(long j10) {
        return new c0(j10);
    }

    public static long e(long j10) {
        return j10;
    }

    public static boolean f(long j10, Object obj) {
        return (obj instanceof c0) && j10 == ((c0) obj).f37211a;
    }

    public static final boolean g(long j10, long j11) {
        return j10 == j11;
    }

    public static int h(long j10) {
        return Long.hashCode(j10);
    }

    @qd.l
    public static String i(long j10) {
        return g(j10, f37208c) ? "Unspecified" : g(j10, f37209d) ? "Sp" : g(j10, f37210e) ? "Em" : "Invalid";
    }

    public boolean equals(Object obj) {
        return f(this.f37211a, obj);
    }

    public int hashCode() {
        return Long.hashCode(this.f37211a);
    }

    public final /* synthetic */ long j() {
        return this.f37211a;
    }

    @qd.l
    public String toString() {
        return i(this.f37211a);
    }
}