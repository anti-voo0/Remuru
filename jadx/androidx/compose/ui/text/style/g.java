package androidx.compose.ui.text.style;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: LineBreak.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087@\u0018\u0000 \u001d2\u00020\u0001:\u0004\u0018\u001d\u001e\u001fB!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB\u0011\b\u0000\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0013\u0010\rJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\rR\u0011\u0010\u0005\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\rR\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\r\u0088\u0001\u000b\u0092\u0001\u00020\n¨\u0006 "}, d2 = {"Landroidx/compose/ui/text/style/g;", "", "Landroidx/compose/ui/text/style/g$b;", "strategy", "Landroidx/compose/ui/text/style/g$c;", "strictness", "Landroidx/compose/ui/text/style/g$d;", "wordBreak", "g", "(III)I", "", "mask", "f", "(I)I", "h", "(IIII)I", "", "p", "(I)Ljava/lang/String;", "o", "other", "", "j", "(ILjava/lang/Object;)Z", "a", "I", "l", "m", "n", "b", "c", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f36998b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f36999c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f37000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f37001e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f37002f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37003a;

    /* JADX INFO: compiled from: LineBreak.android.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\b¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/style/g$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/g;", "Simple", "I", "e", "()I", "f", "Heading", "a", "b", "Paragraph", "c", "d", "Unspecified", "g", "h", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @a9
        public static /* synthetic */ void b() {
        }

        @a9
        public static /* synthetic */ void d() {
        }

        @a9
        public static /* synthetic */ void f() {
        }

        @a9
        public static /* synthetic */ void h() {
        }

        public final int a() {
            return g.f37000d;
        }

        public final int c() {
            return g.f37001e;
        }

        public final int e() {
            return g.f36999c;
        }

        public final int g() {
            return g.f37002f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: LineBreak.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/style/g$b;", "", "", "value", "f", "(I)I", "", "j", "(I)Ljava/lang/String;", "i", "other", "", "g", "(ILjava/lang/Object;)Z", "a", "I", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f37004b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f37005c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f37006d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f37007e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f37008f = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37009a;

        /* JADX INFO: compiled from: LineBreak.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/style/g$b$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/g$b;", "Simple", "I", "c", "()I", "HighQuality", "b", "Balanced", "a", "Unspecified", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public final int a() {
                return b.f37007e;
            }

            public final int b() {
                return b.f37006d;
            }

            public final int c() {
                return b.f37005c;
            }

            public final int d() {
                return b.f37008f;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ b(int i10) {
            this.f37009a = i10;
        }

        public static final /* synthetic */ b e(int i10) {
            return new b(i10);
        }

        public static int f(int i10) {
            return i10;
        }

        public static boolean g(int i10, Object obj) {
            return (obj instanceof b) && i10 == ((b) obj).f37009a;
        }

        public static final boolean h(int i10, int i11) {
            return i10 == i11;
        }

        public static int i(int i10) {
            return Integer.hashCode(i10);
        }

        @qd.l
        public static String j(int i10) {
            return i10 == f37005c ? "Strategy.Simple" : i10 == f37006d ? "Strategy.HighQuality" : i10 == f37007e ? "Strategy.Balanced" : i10 == f37008f ? "Strategy.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return g(this.f37009a, obj);
        }

        public int hashCode() {
            return Integer.hashCode(this.f37009a);
        }

        public final /* synthetic */ int k() {
            return this.f37009a;
        }

        @qd.l
        public String toString() {
            return j(this.f37009a);
        }
    }

    /* JADX INFO: compiled from: LineBreak.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/style/g$c;", "", "", "value", "g", "(I)I", "", "k", "(I)Ljava/lang/String;", "j", "other", "", "h", "(ILjava/lang/Object;)Z", "a", "I", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f37010b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f37011c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f37012d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f37013e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final int f37014f = 4;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final int f37015g = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37016a;

        /* JADX INFO: compiled from: LineBreak.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/style/g$c$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/g$c;", "Default", "I", "a", "()I", "Loose", "b", "Normal", "c", "Strict", "d", "Unspecified", "e", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public final int a() {
                return c.f37011c;
            }

            public final int b() {
                return c.f37012d;
            }

            public final int c() {
                return c.f37013e;
            }

            public final int d() {
                return c.f37014f;
            }

            public final int e() {
                return c.f37015g;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ c(int i10) {
            this.f37016a = i10;
        }

        public static final /* synthetic */ c f(int i10) {
            return new c(i10);
        }

        public static int g(int i10) {
            return i10;
        }

        public static boolean h(int i10, Object obj) {
            return (obj instanceof c) && i10 == ((c) obj).f37016a;
        }

        public static final boolean i(int i10, int i11) {
            return i10 == i11;
        }

        public static int j(int i10) {
            return Integer.hashCode(i10);
        }

        @qd.l
        public static String k(int i10) {
            return i10 == f37011c ? "Strictness.None" : i10 == f37012d ? "Strictness.Loose" : i10 == f37013e ? "Strictness.Normal" : i10 == f37014f ? "Strictness.Strict" : i10 == f37015g ? "Strictness.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return h(this.f37016a, obj);
        }

        public int hashCode() {
            return Integer.hashCode(this.f37016a);
        }

        public final /* synthetic */ int l() {
            return this.f37016a;
        }

        @qd.l
        public String toString() {
            return k(this.f37016a);
        }
    }

    /* JADX INFO: compiled from: LineBreak.android.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/style/g$d;", "", "", "value", "e", "(I)I", "", "i", "(I)Ljava/lang/String;", "h", "other", "", "f", "(ILjava/lang/Object;)Z", "a", "I", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @JvmInline
    public static final class d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f37017b = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f37018c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f37019d = 2;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final int f37020e = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f37021a;

        /* JADX INFO: compiled from: LineBreak.android.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/style/g$d$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/style/g$d;", "Default", "I", "a", "()I", "Phrase", "b", "Unspecified", "c", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            public final int a() {
                return d.f37018c;
            }

            public final int b() {
                return d.f37019d;
            }

            public final int c() {
                return d.f37020e;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ d(int i10) {
            this.f37021a = i10;
        }

        public static final /* synthetic */ d d(int i10) {
            return new d(i10);
        }

        public static int e(int i10) {
            return i10;
        }

        public static boolean f(int i10, Object obj) {
            return (obj instanceof d) && i10 == ((d) obj).f37021a;
        }

        public static final boolean g(int i10, int i11) {
            return i10 == i11;
        }

        public static int h(int i10) {
            return Integer.hashCode(i10);
        }

        @qd.l
        public static String i(int i10) {
            return i10 == f37018c ? "WordBreak.None" : i10 == f37019d ? "WordBreak.Phrase" : i10 == f37020e ? "WordBreak.Unspecified" : "Invalid";
        }

        public boolean equals(Object obj) {
            return f(this.f37021a, obj);
        }

        public int hashCode() {
            return Integer.hashCode(this.f37021a);
        }

        public final /* synthetic */ int j() {
            return this.f37021a;
        }

        @qd.l
        public String toString() {
            return i(this.f37021a);
        }
    }

    static {
        b.a aVar = b.f37004b;
        aVar.getClass();
        int i10 = b.f37005c;
        c.a aVar2 = c.f37010b;
        aVar2.getClass();
        int i11 = c.f37013e;
        d.a aVar3 = d.f37017b;
        aVar3.getClass();
        f36999c = i.e(i10, i11, d.f37018c);
        aVar.getClass();
        int i12 = b.f37007e;
        aVar2.getClass();
        int i13 = c.f37012d;
        aVar3.getClass();
        f37000d = i.e(i12, i13, d.f37019d);
        aVar.getClass();
        int i14 = b.f37006d;
        aVar2.getClass();
        int i15 = c.f37014f;
        aVar3.getClass();
        f37001e = i.e(i14, i15, d.f37018c);
        f37002f = 0;
    }

    private /* synthetic */ g(int i10) {
        this.f37003a = i10;
    }

    public static final /* synthetic */ int d() {
        return f37002f;
    }

    public static final /* synthetic */ g e(int i10) {
        return new g(i10);
    }

    public static int f(int i10) {
        return i10;
    }

    public static int g(int i10, int i11, int i12) {
        return i.e(i10, i11, i12);
    }

    public static final int h(int i10, int i11, int i12, int i13) {
        return i.e(i11, i12, i13);
    }

    public static int i(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = i10 & 255;
        }
        if ((i14 & 2) != 0) {
            i12 = i.g(i10);
        }
        if ((i14 & 4) != 0) {
            i13 = i.h(i10);
        }
        return i.e(i11, i12, i13);
    }

    public static boolean j(int i10, Object obj) {
        return (obj instanceof g) && i10 == ((g) obj).f37003a;
    }

    public static final boolean k(int i10, int i11) {
        return i10 == i11;
    }

    public static final int l(int i10) {
        return i10 & 255;
    }

    public static final int m(int i10) {
        return i.g(i10);
    }

    public static final int n(int i10) {
        return i.h(i10);
    }

    public static int o(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String p(int i10) {
        return "LineBreak(strategy=" + ((Object) b.j(i10 & 255)) + ", strictness=" + ((Object) c.k(i.g(i10))) + ", wordBreak=" + ((Object) d.i(i.h(i10))) + ')';
    }

    public boolean equals(Object obj) {
        return j(this.f37003a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f37003a);
    }

    public final /* synthetic */ int q() {
        return this.f37003a;
    }

    @qd.l
    public String toString() {
        return p(this.f37003a);
    }
}