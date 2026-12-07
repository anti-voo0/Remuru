package androidx.compose.foundation;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/foundation/l;", "", "", "zOrder", "e", "(I)I", "", "j", "(I)Ljava/lang/String;", "i", "other", "", "f", "(ILjava/lang/Object;)Z", "a", "I", "h", "()I", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f9710b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f9711c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f9712d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f9713e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9714a;

    /* JADX INFO: compiled from: AndroidExternalSurface.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/foundation/l$a;", "", "<init>", "()V", "Landroidx/compose/foundation/l;", "Behind", "I", "a", "()I", "MediaOverlay", "b", "OnTop", "c", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return l.f9711c;
        }

        public final int b() {
            return l.f9712d;
        }

        public final int c() {
            return l.f9713e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ l(int i10) {
        this.f9714a = i10;
    }

    public static final /* synthetic */ l d(int i10) {
        return new l(i10);
    }

    private static int e(int i10) {
        return i10;
    }

    public static boolean f(int i10, Object obj) {
        return (obj instanceof l) && i10 == ((l) obj).f9714a;
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int i(int i10) {
        return Integer.hashCode(i10);
    }

    public static String j(int i10) {
        return androidx.compose.animation.core.z.a("AndroidExternalSurfaceZOrder(zOrder=", i10, ')');
    }

    public boolean equals(Object obj) {
        return f(this.f9714a, obj);
    }

    public final int h() {
        return this.f9714a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f9714a);
    }

    public final /* synthetic */ int k() {
        return this.f9714a;
    }

    public String toString() {
        return j(this.f9714a);
    }
}