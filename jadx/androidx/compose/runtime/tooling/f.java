package androidx.compose.runtime.tooling;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ComposeStackTrace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/tooling/f;", "", "", "value", "f", "(I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f31390b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f31391c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f31392d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f31393e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f31394f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f31395a;

    /* JADX INFO: compiled from: ComposeStackTrace.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0011\u0010\u000e\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\r\u0010\bR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroidx/compose/runtime/tooling/f$a;", "", "<init>", "()V", "Landroidx/compose/runtime/tooling/f;", "None", "I", "c", "()I", "GroupKeys", "b", "SourceInformation", "d", "a", "Auto", "", "isMinified", "Z", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return f.f31392d;
        }

        public final int b() {
            return f.f31392d;
        }

        public final int c() {
            return f.f31391c;
        }

        public final int d() {
            return f.f31393e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ f(int i10) {
        this.f31395a = i10;
    }

    public static final /* synthetic */ boolean d() {
        return true;
    }

    public static final /* synthetic */ f e(int i10) {
        return new f(i10);
    }

    private static int f(int i10) {
        return i10;
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof f) && i10 == ((f) obj).f31395a;
    }

    public static final boolean h(int i10, int i11) {
        return i10 == i11;
    }

    public static int i(int i10) {
        return Integer.hashCode(i10);
    }

    public static String j(int i10) {
        return androidx.compose.animation.core.z.a("ComposeStackTraceMode(value=", i10, ')');
    }

    public boolean equals(Object obj) {
        return g(this.f31395a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f31395a);
    }

    public final /* synthetic */ int k() {
        return this.f31395a;
    }

    public String toString() {
        return j(this.f31395a);
    }
}