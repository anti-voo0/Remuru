package androidx.compose.ui.input.pointer;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: PointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/input/pointer/w;", "", "", "value", "o", "(I)I", "", "s", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f33972b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f33973c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f33974d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f33975e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f33976f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f33977g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f33978h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f33979i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f33980j = 7;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f33981k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f33982l = 9;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f33983m = 10;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f33984n = 11;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f33985o = 12;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33986a;

    /* JADX INFO: compiled from: PointerEvent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\b¨\u0006!"}, d2 = {"Landroidx/compose/ui/input/pointer/w$a;", "", "<init>", "()V", "Landroidx/compose/ui/input/pointer/w;", "Unknown", "I", "m", "()I", "Press", "g", "Release", "h", "Move", "c", "Enter", "a", "Exit", "b", "Scroll", "l", "ScaleStart", "k", "ScaleChange", "i", "ScaleEnd", "j", "PanStart", "f", "PanMove", "e", "PanEnd", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return w.f33977g;
        }

        public final int b() {
            return w.f33978h;
        }

        public final int c() {
            return w.f33976f;
        }

        public final int d() {
            return w.f33985o;
        }

        public final int e() {
            return w.f33984n;
        }

        public final int f() {
            return w.f33983m;
        }

        public final int g() {
            return w.f33974d;
        }

        public final int h() {
            return w.f33975e;
        }

        public final int i() {
            return w.f33981k;
        }

        public final int j() {
            return w.f33982l;
        }

        public final int k() {
            return w.f33980j;
        }

        public final int l() {
            return w.f33979i;
        }

        public final int m() {
            return w.f33973c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ w(int i10) {
        this.f33986a = i10;
    }

    public static final /* synthetic */ w n(int i10) {
        return new w(i10);
    }

    private static int o(int i10) {
        return i10;
    }

    public static boolean p(int i10, Object obj) {
        return (obj instanceof w) && i10 == ((w) obj).f33986a;
    }

    public static final boolean q(int i10, int i11) {
        return i10 == i11;
    }

    public static int r(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String s(int i10) {
        return i10 == f33974d ? "Press" : i10 == f33975e ? "Release" : i10 == f33976f ? "Move" : i10 == f33977g ? "Enter" : i10 == f33978h ? "Exit" : i10 == f33979i ? "Scroll" : i10 == f33980j ? "ScaleStart" : i10 == f33981k ? "ScaleChange" : i10 == f33982l ? "ScaleFinish" : i10 == f33983m ? "PanStart" : i10 == f33984n ? "Pan" : i10 == f33985o ? "PanEnd" : "Unknown";
    }

    public boolean equals(Object obj) {
        return p(this.f33986a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f33986a);
    }

    public final /* synthetic */ int t() {
        return this.f33986a;
    }

    @qd.l
    public String toString() {
        return s(this.f33986a);
    }
}