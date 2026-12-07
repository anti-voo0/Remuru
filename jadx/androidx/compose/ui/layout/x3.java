package androidx.compose.ui.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;

/* JADX INFO: compiled from: WindowInsetsRulers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\u00078&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t\u0082\u0001\u0002\r\u000eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000fÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/layout/x3;", "", "Landroidx/compose/ui/layout/t2$a;", "scope", "Landroidx/compose/ui/layout/v3;", "c", "(Landroidx/compose/ui/layout/t2$a;)Landroidx/compose/ui/layout/v3;", "Landroidx/compose/ui/layout/x2;", "a", "()Landroidx/compose/ui/layout/x2;", "current", "b", "maximum", "Landroidx/compose/ui/layout/y;", "Landroidx/compose/ui/layout/y3;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface x3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f34403a = a.f34404a;

    /* JADX INFO: compiled from: WindowInsetsRulers.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b \b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0004\"\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u000f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0011\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000e\u0010\fR\u0017\u0010\u0013\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0015\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\fR\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\n\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u001b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u001a\u0010\fR\u0017\u0010\u001d\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\n\u001a\u0004\b\u001c\u0010\fR\u0017\u0010\u001f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\n\u001a\u0004\b\u001e\u0010\fR\u0017\u0010!\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\n\u001a\u0004\b \u0010\fR\u0017\u0010\"\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u0016\u0010\fR\u0017\u0010#\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b \u0010\n\u001a\u0004\b\u0019\u0010\fR\u0017\u0010$\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\n\u001a\u0004\b\u0014\u0010\f¨\u0006%"}, d2 = {"Landroidx/compose/ui/layout/x3$a;", "", "<init>", "()V", "", "Landroidx/compose/ui/layout/x3;", "windowInsetsRulers", "n", "([Landroidx/compose/ui/layout/x3;)Landroidx/compose/ui/layout/x3;", "b", "Landroidx/compose/ui/layout/x3;", "a", "()Landroidx/compose/ui/layout/x3;", "CaptionBar", "c", "DisplayCutout", "d", "Ime", "e", "MandatorySystemGestures", "f", "NavigationBars", "g", "i", "StatusBars", "h", "j", "SystemBars", "k", "SystemGestures", "l", "TappableElement", "m", "Waterfall", "SafeDrawing", "SafeGestures", "SafeContent", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f34404a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final x3 f34405b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final x3 f34406c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final x3 f34407d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final x3 f34408e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private static final x3 f34409f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.l
        private static final x3 f34410g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @qd.l
        private static final x3 f34411h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @qd.l
        private static final x3 f34412i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @qd.l
        private static final x3 f34413j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.l
        private static final x3 f34414k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @qd.l
        private static final x3 f34415l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.l
        private static final x3 f34416m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @qd.l
        private static final x3 f34417n;

        static {
            y3 y3Var = new y3("caption bar");
            f34405b = y3Var;
            y3 y3Var2 = new y3("display cutout");
            f34406c = y3Var2;
            y3 y3Var3 = new y3("ime");
            f34407d = y3Var3;
            y3 y3Var4 = new y3("mandatory system gestures");
            f34408e = y3Var4;
            y3 y3Var5 = new y3("navigation bars");
            f34409f = y3Var5;
            y3 y3Var6 = new y3("status bars");
            f34410g = y3Var6;
            f34411h = new y("system bars", new x3[]{y3Var6, y3Var5, y3Var});
            y3 y3Var7 = new y3("system gestures");
            f34412i = y3Var7;
            y3 y3Var8 = new y3("tappable element");
            f34413j = y3Var8;
            y3 y3Var9 = new y3("waterfall");
            f34414k = y3Var9;
            f34415l = new y("safe drawing", new x3[]{y3Var6, y3Var5, y3Var, y3Var2, y3Var3, y3Var8});
            f34416m = new y("safe gestures", new x3[]{y3Var4, y3Var7, y3Var8, y3Var9});
            f34417n = new y("safe content", new x3[]{y3Var6, y3Var5, y3Var, y3Var3, y3Var7, y3Var4, y3Var8, y3Var2, y3Var9});
        }

        private a() {
        }

        @qd.l
        public final x3 a() {
            return f34405b;
        }

        @qd.l
        public final x3 b() {
            return f34406c;
        }

        @qd.l
        public final x3 c() {
            return f34407d;
        }

        @qd.l
        public final x3 d() {
            return f34408e;
        }

        @qd.l
        public final x3 e() {
            return f34409f;
        }

        @qd.l
        public final x3 f() {
            return f34417n;
        }

        @qd.l
        public final x3 g() {
            return f34415l;
        }

        @qd.l
        public final x3 h() {
            return f34416m;
        }

        @qd.l
        public final x3 i() {
            return f34410g;
        }

        @qd.l
        public final x3 j() {
            return f34411h;
        }

        @qd.l
        public final x3 k() {
            return f34412i;
        }

        @qd.l
        public final x3 l() {
            return f34413j;
        }

        @qd.l
        public final x3 m() {
            return f34414k;
        }

        @qd.l
        public final x3 n(@qd.l x3... x3VarArr) {
            return new y(null, x3VarArr);
        }
    }

    @qd.l
    x2 a();

    @qd.l
    x2 b();

    @qd.l
    v3 c(@qd.l t2.a aVar);
}