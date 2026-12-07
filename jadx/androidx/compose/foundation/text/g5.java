package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KeyModifiers.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\b\u0081@\u0018\u0000 \u00192\u00020\u0001:\u0001\u0017B1\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bB\u0011\b\u0002\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018\u0088\u0001\n\u0092\u0001\u00020\t¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/text/g5;", "", "", "isAltPressed", "isCtrlPressed", "isMetaPressed", "isShiftPressed", "n", "(ZZZZ)I", "", "flags", "m", "(I)I", "other", "D", "(II)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class g5 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f13611c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f13612d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f13613e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f13614f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f13615g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f13616h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f13617i = 2;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f13618j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f13619k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f13626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f13610b = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f13620l = 1 | 8;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f13621m = 2 | 8;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f13622n = 4 | 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f13623o = 2 | 1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f13624p = 2 | 4;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f13625q = 4 | 8;

    /* JADX INFO: compiled from: KeyModifiers.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR \u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR \u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\bR \u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\bR \u0010\"\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u0012\u0004\b$\u0010\u0003\u001a\u0004\b#\u0010\bR \u0010%\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b%\u0010\u0006\u0012\u0004\b'\u0010\u0003\u001a\u0004\b&\u0010\bR\u0014\u0010)\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b)\u0010\u0006R\u0014\u0010*\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b*\u0010\u0006R\u0014\u0010+\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b+\u0010\u0006R\u0014\u0010,\u001a\u00020(8\u0002X\u0082T¢\u0006\u0006\n\u0004\b,\u0010\u0006¨\u0006-"}, d2 = {"Landroidx/compose/foundation/text/g5$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/g5;", "None", "I", "q", "()I", "r", "Alt", "a", "b", "Ctrl", "g", "h", "Meta", "o", "p", "Shift", "s", "t", "AltShift", "e", "f", "CtrlShift", "m", "n", "ShiftMeta", "u", "v", "CtrlAlt", "i", "j", "CtrlMeta", "k", "l", "AltMeta", "c", "d", "", "ALT_FLAG", "CTRL_FLAG", "META_FLAG", "SHIFT_FLAG", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @JvmStatic
        public static /* synthetic */ void b() {
        }

        @JvmStatic
        public static /* synthetic */ void d() {
        }

        @JvmStatic
        public static /* synthetic */ void f() {
        }

        @JvmStatic
        public static /* synthetic */ void h() {
        }

        @JvmStatic
        public static /* synthetic */ void j() {
        }

        @JvmStatic
        public static /* synthetic */ void l() {
        }

        @JvmStatic
        public static /* synthetic */ void n() {
        }

        @JvmStatic
        public static /* synthetic */ void p() {
        }

        @JvmStatic
        public static /* synthetic */ void r() {
        }

        @JvmStatic
        public static /* synthetic */ void t() {
        }

        @JvmStatic
        public static /* synthetic */ void v() {
        }

        public final int a() {
            return g5.f13616h;
        }

        public final int c() {
            return g5.f13625q;
        }

        public final int e() {
            return g5.f13620l;
        }

        public final int g() {
            return g5.f13617i;
        }

        public final int i() {
            return g5.f13623o;
        }

        public final int k() {
            return g5.f13624p;
        }

        public final int m() {
            return g5.f13621m;
        }

        public final int o() {
            return g5.f13618j;
        }

        public final int q() {
            return g5.f13615g;
        }

        public final int s() {
            return g5.f13619k;
        }

        public final int u() {
            return g5.f13622n;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ g5(int i10) {
        this.f13626a = i10;
    }

    public static final int A() {
        f13610b.getClass();
        return f13619k;
    }

    public static final int B() {
        f13610b.getClass();
        return f13622n;
    }

    public static int C(int i10) {
        return Integer.hashCode(i10);
    }

    public static final int D(int i10, int i11) {
        return i10 | i11;
    }

    public static String E(int i10) {
        return androidx.compose.animation.core.z.a("KeyModifiers(flags=", i10, ')');
    }

    public static final /* synthetic */ g5 l(int i10) {
        return new g5(i10);
    }

    private static int m(int i10) {
        return i10;
    }

    public static int n(boolean z10, boolean z11, boolean z12, boolean z13) {
        return (z10 ? 1 : 0) | (z11 ? 2 : 0) | (z12 ? 4 : 0) | (z13 ? 8 : 0);
    }

    public static /* synthetic */ int o(boolean z10, boolean z11, boolean z12, boolean z13, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        if ((i10 & 8) != 0) {
            z13 = false;
        }
        return n(z10, z11, z12, z13);
    }

    public static boolean p(int i10, Object obj) {
        return (obj instanceof g5) && i10 == ((g5) obj).f13626a;
    }

    public static final boolean q(int i10, int i11) {
        return i10 == i11;
    }

    public static final int r() {
        f13610b.getClass();
        return f13616h;
    }

    public static final int s() {
        f13610b.getClass();
        return f13625q;
    }

    public static final int t() {
        f13610b.getClass();
        return f13620l;
    }

    public static final int u() {
        f13610b.getClass();
        return f13617i;
    }

    public static final int v() {
        f13610b.getClass();
        return f13623o;
    }

    public static final int w() {
        f13610b.getClass();
        return f13624p;
    }

    public static final int x() {
        f13610b.getClass();
        return f13621m;
    }

    public static final int y() {
        f13610b.getClass();
        return f13618j;
    }

    public static final int z() {
        f13610b.getClass();
        return f13615g;
    }

    public final /* synthetic */ int F() {
        return this.f13626a;
    }

    public boolean equals(Object obj) {
        return p(this.f13626a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f13626a);
    }

    public String toString() {
        return E(this.f13626a);
    }
}