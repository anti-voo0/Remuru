package androidx.compose.ui.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SubcomposeLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0083@\u0018\u0000 \u00122\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\n\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/layout/g3;", "", "", "value", "t", "(I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "w", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
final class g3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f34115b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f34116c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f34117d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f34118e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f34119f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f34120g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f34121h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f34122i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f34123j = 7;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f34124k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f34125l = 9;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f34126m = 10;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f34127n = 11;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f34128o = 12;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f34129p = 13;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f34130q = 14;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f34131r = 15;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f34132s = 16;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f34133t = 17;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f34134a;

    /* JADX INFO: compiled from: SubcomposeLayout.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\b¨\u0006+"}, d2 = {"Landroidx/compose/ui/layout/g3$a;", "", "<init>", "()V", "Landroidx/compose/ui/layout/g3;", "CancelPausedPrecomposition", "I", "b", "()I", "ReuseForceSyncDeactivation", "h", "ReuseScheduleOutOfFrameDeactivation", "i", "ReuseSyncDeactivation", "j", "ReuseDeactivationViaHost", "g", "TookFromPrecomposeMap", "r", "Subcompose", "n", "SubcomposeNew", "p", "SubcomposePausable", "q", "SubcomposeForceReuse", "o", "DeactivateOutOfFrame", "c", "DeactivateOutOfFrameCancelled", "d", "SlotToReusedFromOnDeactivate", "l", "SlotToReusedFromOnReuse", "m", "Reused", "k", "ResumePaused", "f", "PausePaused", "e", "ApplyPaused", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return g3.f34133t;
        }

        public final int b() {
            return g3.f34116c;
        }

        public final int c() {
            return g3.f34126m;
        }

        public final int d() {
            return g3.f34127n;
        }

        public final int e() {
            return g3.f34132s;
        }

        public final int f() {
            return g3.f34131r;
        }

        public final int g() {
            return g3.f34120g;
        }

        public final int h() {
            return g3.f34117d;
        }

        public final int i() {
            return g3.f34118e;
        }

        public final int j() {
            return g3.f34119f;
        }

        public final int k() {
            return g3.f34130q;
        }

        public final int l() {
            return g3.f34128o;
        }

        public final int m() {
            return g3.f34129p;
        }

        public final int n() {
            return g3.f34122i;
        }

        public final int o() {
            return g3.f34125l;
        }

        public final int p() {
            return g3.f34123j;
        }

        public final int q() {
            return g3.f34124k;
        }

        public final int r() {
            return g3.f34121h;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ g3(int i10) {
        this.f34134a = i10;
    }

    public static final /* synthetic */ g3 s(int i10) {
        return new g3(i10);
    }

    public static int t(int i10) {
        return i10;
    }

    public static boolean u(int i10, Object obj) {
        return (obj instanceof g3) && i10 == ((g3) obj).f34134a;
    }

    public static final boolean v(int i10, int i11) {
        return i10 == i11;
    }

    public static int x(int i10) {
        return Integer.hashCode(i10);
    }

    public static String y(int i10) {
        return androidx.compose.animation.core.z.a("SLOperation(value=", i10, ')');
    }

    public boolean equals(Object obj) {
        return u(this.f34134a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f34134a);
    }

    public String toString() {
        return y(this.f34134a);
    }

    public final int w() {
        return this.f34134a;
    }

    public final /* synthetic */ int z() {
        return this.f34134a;
    }
}