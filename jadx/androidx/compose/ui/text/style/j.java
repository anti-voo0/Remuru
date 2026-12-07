package androidx.compose.ui.text.style;

import androidx.compose.animation.core.r1;
import androidx.compose.runtime.internal.y0;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LineHeightStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0004\u000b\u0019\u0017\u001dB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\nJ+\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001e\u0010\u0013¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/text/style/j;", "", "Landroidx/compose/ui/text/style/j$a;", "alignment", "Landroidx/compose/ui/text/style/j$d;", "trim", "Landroidx/compose/ui/text/style/j$c;", "mode", "<init>", "(FIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "(FILkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(FII)Landroidx/compose/ui/text/style/j;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "F", "d", "()F", "I", "f", "c", "e", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 1)
public final class j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final b f37022d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f37023e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final j f37024f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37027c;

    /* JADX INFO: compiled from: LineHeightStyle.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/style/j$a;", "", "", "topRatio", "f", "(F)F", "", "j", "(F)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    @SourceDebugExtension({"SMAP\nLineHeightStyle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LineHeightStyle.kt\nandroidx/compose/ui/text/style/LineHeightStyle$Alignment\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,369:1\n81#2,4:370\n*S KotlinDebug\n*F\n+ 1 LineHeightStyle.kt\nandroidx/compose/ui/text/style/LineHeightStyle$Alignment\n*L\n228#1:370,4\n*E\n"})
    public static final class a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0287a f37028b = new C0287a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final float f37029c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final float f37030d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final float f37031e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final float f37032f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final float f37033a;

        /* JADX INFO: renamed from: androidx.compose.ui.text.style.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LineHeightStyle.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/style/j$a$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/j$a;", "Top", "F", "d", "()F", "Center", "b", "Proportional", "c", "Bottom", "a", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0287a {
            private C0287a() {
            }

            public final float a() {
                return a.f37032f;
            }

            public final float b() {
                return a.f37030d;
            }

            public final float c() {
                return a.f37031e;
            }

            public final float d() {
                return a.f37029c;
            }

            public C0287a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        static {
            f(0.0f);
            f37029c = 0.0f;
            f(0.5f);
            f37030d = 0.5f;
            f(-1.0f);
            f37031e = -1.0f;
            f(1.0f);
            f37032f = 1.0f;
        }

        private /* synthetic */ a(float f10) {
            this.f37033a = f10;
        }

        public static final /* synthetic */ a e(float f10) {
            return new a(f10);
        }

        public static float f(float f10) {
            if (!((0.0f <= f10 && f10 <= 1.0f) || f10 == -1.0f)) {
                z0.a.g("topRatio should be in [0..1] range or -1");
            }
            return f10;
        }

        public static boolean g(float f10, Object obj) {
            return (obj instanceof a) && Float.compare(f10, ((a) obj).f37033a) == 0;
        }

        public static final boolean h(float f10, float f11) {
            return Float.compare(f10, f11) == 0;
        }

        public static int i(float f10) {
            return Float.hashCode(f10);
        }

        @qd.l
        public static String j(float f10) {
            if (f10 == f37029c) {
                return "LineHeightStyle.Alignment.Top";
            }
            if (f10 == f37030d) {
                return "LineHeightStyle.Alignment.Center";
            }
            if (f10 == f37031e) {
                return "LineHeightStyle.Alignment.Proportional";
            }
            if (f10 == f37032f) {
                return "LineHeightStyle.Alignment.Bottom";
            }
            return "LineHeightStyle.Alignment(topPercentage = " + f10 + ')';
        }

        public boolean equals(Object obj) {
            return g(this.f37033a, obj);
        }

        public int hashCode() {
            return Float.hashCode(this.f37033a);
        }

        public final /* synthetic */ float k() {
            return this.f37033a;
        }

        @qd.l
        public String toString() {
            return j(this.f37033a);
        }
    }

    /* JADX INFO: compiled from: LineHeightStyle.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/ui/text/style/j$b;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/j;", "Default", "Landroidx/compose/ui/text/style/j;", "a", "()Landroidx/compose/ui/text/style/j;", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b {
        private b() {
        }

        @qd.l
        public final j a() {
            return j.f37024f;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LineHeightStyle.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/j$c;", "", "", "value", "e", "(I)I", "", "i", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f37034b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f37035c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f37036d = 1;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f37037e = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37038a;

        /* JADX INFO: compiled from: LineHeightStyle.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/style/j$c$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/j$c;", "Fixed", "I", "a", "()I", "Minimum", "b", "Tight", "c", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public final int a() {
                return c.f37035c;
            }

            public final int b() {
                return c.f37036d;
            }

            public final int c() {
                return c.f37037e;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ c(int i10) {
            this.f37038a = i10;
        }

        public static final /* synthetic */ c d(int i10) {
            return new c(i10);
        }

        public static int e(int i10) {
            return i10;
        }

        public static boolean f(int i10, Object obj) {
            return (obj instanceof c) && i10 == ((c) obj).f37038a;
        }

        public static final boolean g(int i10, int i11) {
            return i10 == i11;
        }

        public static int h(int i10) {
            return Integer.hashCode(i10);
        }

        @qd.l
        public static String i(int i10) {
            return i10 == f37035c ? "LineHeightStyle.Mode.Fixed" : i10 == f37036d ? "LineHeightStyle.Mode.Minimum" : i10 == f37037e ? "LineHeightStyle.Mode.Tight" : "Invalid";
        }

        public boolean equals(Object obj) {
            return f(this.f37038a, obj);
        }

        public int hashCode() {
            return Integer.hashCode(this.f37038a);
        }

        public final /* synthetic */ int j() {
            return this.f37038a;
        }

        @qd.l
        public String toString() {
            return i(this.f37038a);
        }
    }

    /* JADX INFO: compiled from: LineHeightStyle.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087@\u0018\u0000 \u00142\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0000¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\t2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0015"}, d2 = {"Landroidx/compose/ui/text/style/j$d;", "", "", "value", "f", "(I)I", "", "l", "(I)Ljava/lang/String;", "", "j", "(I)Z", "k", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f37039b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f37040c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f37041d = 16;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f37042e = 1;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f37043f = 16;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f37044g = 17;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final int f37045h = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37046a;

        /* JADX INFO: compiled from: LineHeightStyle.kt */
        @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0006R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0006¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/style/j$d$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/j$d;", "FirstLineTop", "I", "b", "()I", "LastLineBottom", "c", "Both", "a", "None", "d", "", "FlagTrimTop", "FlagTrimBottom", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public final int a() {
                return d.f37044g;
            }

            public final int b() {
                return d.f37042e;
            }

            public final int c() {
                return d.f37043f;
            }

            public final int d() {
                return d.f37045h;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ d(int i10) {
            this.f37046a = i10;
        }

        public static final /* synthetic */ d e(int i10) {
            return new d(i10);
        }

        public static int f(int i10) {
            return i10;
        }

        public static boolean g(int i10, Object obj) {
            return (obj instanceof d) && i10 == ((d) obj).f37046a;
        }

        public static final boolean h(int i10, int i11) {
            return i10 == i11;
        }

        public static int i(int i10) {
            return Integer.hashCode(i10);
        }

        public static final boolean j(int i10) {
            return (i10 & 1) > 0;
        }

        public static final boolean k(int i10) {
            return (i10 & 16) > 0;
        }

        @qd.l
        public static String l(int i10) {
            return i10 == f37042e ? "LineHeightStyle.Trim.FirstLineTop" : i10 == f37043f ? "LineHeightStyle.Trim.LastLineBottom" : i10 == f37044g ? "LineHeightStyle.Trim.Both" : i10 == f37045h ? "LineHeightStyle.Trim.None" : "Invalid";
        }

        public boolean equals(Object obj) {
            return g(this.f37046a, obj);
        }

        public int hashCode() {
            return Integer.hashCode(this.f37046a);
        }

        public final /* synthetic */ int m() {
            return this.f37046a;
        }

        @qd.l
        public String toString() {
            return l(this.f37046a);
        }
    }

    static {
        a.f37028b.getClass();
        float f10 = a.f37031e;
        d.f37039b.getClass();
        int i10 = d.f37044g;
        c.f37034b.getClass();
        f37024f = new j(f10, i10, c.f37035c);
    }

    public /* synthetic */ j(float f10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, i10, i11);
    }

    public static j c(j jVar, float f10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            f10 = jVar.f37025a;
        }
        if ((i12 & 2) != 0) {
            i10 = jVar.f37026b;
        }
        if ((i12 & 4) != 0) {
            i11 = jVar.f37027c;
        }
        jVar.getClass();
        return new j(f10, i10, i11);
    }

    @qd.l
    public final j b(float f10, int i10, int i11) {
        return new j(f10, i10, i11);
    }

    public final float d() {
        return this.f37025a;
    }

    public final int e() {
        return this.f37027c;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return a.h(this.f37025a, jVar.f37025a) && this.f37026b == jVar.f37026b && this.f37027c == jVar.f37027c;
    }

    public final int f() {
        return this.f37026b;
    }

    public int hashCode() {
        return Integer.hashCode(this.f37027c) + r1.a(this.f37026b, a.i(this.f37025a) * 31, 31);
    }

    @qd.l
    public String toString() {
        return "LineHeightStyle(alignment=" + ((Object) a.j(this.f37025a)) + ", trim=" + ((Object) d.l(this.f37026b)) + ",mode=" + ((Object) c.i(this.f37027c)) + ')';
    }

    public /* synthetic */ j(float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, i10);
    }

    private j(float f10, int i10, int i11) {
        this.f37025a = f10;
        this.f37026b = i10;
        this.f37027c = i11;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private j(float f10, int i10) {
        this(f10, i10, c.f37035c);
        c.f37034b.getClass();
    }
}