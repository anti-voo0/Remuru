package androidx.compose.foundation.layout;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: WindowInsets.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087@\u0018\u0000 \u00172\u00020\u0001:\u0001\u0015B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/layout/cc;", "", "", "value", "n", "(I)I", "sides", "s", "(II)I", "", "q", "(II)Z", "", "t", "(I)Ljava/lang/String;", "v", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class cc {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f9824c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f9825d = 4;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f9826e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f9827f = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f9830i = 16;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f9831j = 32;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f9832k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f9833l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f9834m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f9823b = new a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f9828g = 8 | 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f9829h = 4 | 2;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f9835n = 16 | 32;

    /* JADX INFO: compiled from: WindowInsets.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u001a\u0010\u000b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u001a\u0010\r\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\b¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/layout/cc$a;", "", "<init>", "()V", "Landroidx/compose/foundation/layout/cc;", "AllowLeftInLtr", "I", "a", "()I", "AllowRightInLtr", "c", "AllowLeftInRtl", "b", "AllowRightInRtl", "d", "Start", "j", "End", "f", "Top", "k", "Bottom", "e", "Left", "h", "Right", "i", "Horizontal", "g", "Vertical", "l", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return cc.f9824c;
        }

        public final int b() {
            return cc.f9826e;
        }

        public final int c() {
            return cc.f9825d;
        }

        public final int d() {
            return cc.f9827f;
        }

        public final int e() {
            return cc.f9831j;
        }

        public final int f() {
            return cc.f9829h;
        }

        public final int g() {
            return cc.f9834m;
        }

        public final int h() {
            return cc.f9832k;
        }

        public final int i() {
            return cc.f9833l;
        }

        public final int j() {
            return cc.f9828g;
        }

        public final int k() {
            return cc.f9830i;
        }

        public final int l() {
            return cc.f9835n;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        int i10 = 8 | 2;
        f9832k = i10;
        int i11 = 4 | 1;
        f9833l = i11;
        f9834m = i10 | i11;
    }

    private /* synthetic */ cc(int i10) {
        this.f9836a = i10;
    }

    public static final /* synthetic */ cc m(int i10) {
        return new cc(i10);
    }

    private static int n(int i10) {
        return i10;
    }

    public static boolean o(int i10, Object obj) {
        return (obj instanceof cc) && i10 == ((cc) obj).f9836a;
    }

    public static final boolean p(int i10, int i11) {
        return i10 == i11;
    }

    public static final boolean q(int i10, int i11) {
        return (i10 & i11) != 0;
    }

    public static int r(int i10) {
        return Integer.hashCode(i10);
    }

    public static final int s(int i10, int i11) {
        return i10 | i11;
    }

    @qd.l
    public static String t(int i10) {
        return bc.a(new StringBuilder("WindowInsetsSides("), v(i10), ')');
    }

    private static final String v(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = f9828g;
        if ((i10 & i11) == i11) {
            w(sb2, "Start");
        }
        int i12 = f9832k;
        if ((i10 & i12) == i12) {
            w(sb2, "Left");
        }
        int i13 = f9830i;
        if ((i10 & i13) == i13) {
            w(sb2, "Top");
        }
        int i14 = f9829h;
        if ((i10 & i14) == i14) {
            w(sb2, "End");
        }
        int i15 = f9833l;
        if ((i10 & i15) == i15) {
            w(sb2, "Right");
        }
        int i16 = f9831j;
        if ((i10 & i16) == i16) {
            w(sb2, "Bottom");
        }
        return sb2.toString();
    }

    private static final void w(StringBuilder sb2, String str) {
        if (sb2.length() > 0) {
            sb2.append('+');
        }
        sb2.append(str);
    }

    public boolean equals(Object obj) {
        return o(this.f9836a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f9836a);
    }

    @qd.l
    public String toString() {
        return t(this.f9836a);
    }

    public final /* synthetic */ int u() {
        return this.f9836a;
    }
}