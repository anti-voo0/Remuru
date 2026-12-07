package androidx.compose.ui;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: MediaQuery.kt */
/* JADX INFO: loaded from: classes2.dex */
@s
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001:\u0004\u0019\r\u0010\nR\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00068'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068'X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000e\u001a\u00020\f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u000f8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0014R\u0014\u0010\u001a\u001a\u00020\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Landroidx/compose/ui/o0;", "", "Landroidx/compose/ui/o0$c;", "h", "()Ljava/lang/String;", "windowPosture", "Landroidx/compose/ui/unit/i;", "g", "()F", "windowWidth", "d", "windowHeight", "Landroidx/compose/ui/o0$b;", "b", "pointerPrecision", "Landroidx/compose/ui/o0$a;", "a", "keyboardKind", "", "e", "()Z", "hasMicrophone", "f", "hasCamera", "Landroidx/compose/ui/o0$d;", "c", "viewingDistance", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface o0 {

    /* JADX INFO: compiled from: MediaQuery.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/o0$a;", "", "", "description", "e", "(Ljava/lang/String;)Ljava/lang/String;", "i", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @s
    @JvmInline
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f34923a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final String f34920c = "Physical";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final String f34921d = "Virtual";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final String f34922e = "None";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final C0260a f34919b = new C0260a();

        /* JADX INFO: renamed from: androidx.compose.ui.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MediaQuery.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/o0$a$a;", "", "<init>", "()V", "Landroidx/compose/ui/o0$a;", "Physical", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Virtual", "c", "None", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0260a {
            private C0260a() {
            }

            @qd.l
            public final String a() {
                return a.f34922e;
            }

            @qd.l
            public final String b() {
                return a.f34920c;
            }

            @qd.l
            public final String c() {
                return a.f34921d;
            }

            public C0260a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ a(String str) {
            this.f34923a = str;
        }

        public static final /* synthetic */ a d(String str) {
            return new a(str);
        }

        private static String e(String str) {
            return str;
        }

        public static boolean f(String str, Object obj) {
            return (obj instanceof a) && Intrinsics.g(str, ((a) obj).f34923a);
        }

        public static final boolean g(String str, String str2) {
            return Intrinsics.g(str, str2);
        }

        public static int h(String str) {
            return str.hashCode();
        }

        @qd.l
        public static String i(String str) {
            return str;
        }

        public boolean equals(Object obj) {
            return f(this.f34923a, obj);
        }

        public int hashCode() {
            return this.f34923a.hashCode();
        }

        public final /* synthetic */ String j() {
            return this.f34923a;
        }

        @qd.l
        public String toString() {
            return this.f34923a;
        }
    }

    /* JADX INFO: compiled from: MediaQuery.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/o0$b;", "", "", "description", "f", "(Ljava/lang/String;)Ljava/lang/String;", "j", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @s
    @JvmInline
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f34929a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final String f34925c = "Fine";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final String f34926d = "Coarse";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final String f34927e = "Blunt";

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        private static final String f34928f = "None";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f34924b = new a();

        /* JADX INFO: compiled from: MediaQuery.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/o0$b$a;", "", "<init>", "()V", "Landroidx/compose/ui/o0$b;", "Fine", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Coarse", "b", "Blunt", "a", "None", "d", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final String a() {
                return b.f34927e;
            }

            @qd.l
            public final String b() {
                return b.f34926d;
            }

            @qd.l
            public final String c() {
                return b.f34925c;
            }

            @qd.l
            public final String d() {
                return b.f34928f;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ b(String str) {
            this.f34929a = str;
        }

        public static final /* synthetic */ b e(String str) {
            return new b(str);
        }

        private static String f(String str) {
            return str;
        }

        public static boolean g(String str, Object obj) {
            return (obj instanceof b) && Intrinsics.g(str, ((b) obj).f34929a);
        }

        public static final boolean h(String str, String str2) {
            return Intrinsics.g(str, str2);
        }

        public static int i(String str) {
            return str.hashCode();
        }

        @qd.l
        public static String j(String str) {
            return str;
        }

        public boolean equals(Object obj) {
            return g(this.f34929a, obj);
        }

        public int hashCode() {
            return this.f34929a.hashCode();
        }

        public final /* synthetic */ String k() {
            return this.f34929a;
        }

        @qd.l
        public String toString() {
            return this.f34929a;
        }
    }

    /* JADX INFO: compiled from: MediaQuery.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/o0$c;", "", "", "description", "e", "(Ljava/lang/String;)Ljava/lang/String;", "i", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @s
    @JvmInline
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f34934a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final String f34931c = "Flat";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final String f34932d = "Tabletop";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final String f34933e = "Book";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f34930b = new a();

        /* JADX INFO: compiled from: MediaQuery.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/o0$c$a;", "", "<init>", "()V", "Landroidx/compose/ui/o0$c;", "Flat", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "Tabletop", "c", "Book", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final String a() {
                return c.f34933e;
            }

            @qd.l
            public final String b() {
                return c.f34931c;
            }

            @qd.l
            public final String c() {
                return c.f34932d;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ c(String str) {
            this.f34934a = str;
        }

        public static final /* synthetic */ c d(String str) {
            return new c(str);
        }

        private static String e(String str) {
            return str;
        }

        public static boolean f(String str, Object obj) {
            return (obj instanceof c) && Intrinsics.g(str, ((c) obj).f34934a);
        }

        public static final boolean g(String str, String str2) {
            return Intrinsics.g(str, str2);
        }

        public static int h(String str) {
            return str.hashCode();
        }

        @qd.l
        public static String i(String str) {
            return str;
        }

        public boolean equals(Object obj) {
            return f(this.f34934a, obj);
        }

        public int hashCode() {
            return this.f34934a.hashCode();
        }

        public final /* synthetic */ String j() {
            return this.f34934a;
        }

        @qd.l
        public String toString() {
            return this.f34934a;
        }
    }

    /* JADX INFO: compiled from: MediaQuery.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/o0$d;", "", "", "description", "e", "(Ljava/lang/String;)Ljava/lang/String;", "i", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @s
    @JvmInline
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f34939a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final String f34936c = "Near";

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private static final String f34937d = "Medium";

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private static final String f34938e = "Far";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        public static final a f34935b = new a();

        /* JADX INFO: compiled from: MediaQuery.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/o0$d$a;", "", "<init>", "()V", "Landroidx/compose/ui/o0$d;", "Near", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "Medium", "b", "Far", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @qd.l
            public final String a() {
                return d.f34938e;
            }

            @qd.l
            public final String b() {
                return d.f34937d;
            }

            @qd.l
            public final String c() {
                return d.f34936c;
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private /* synthetic */ d(String str) {
            this.f34939a = str;
        }

        public static final /* synthetic */ d d(String str) {
            return new d(str);
        }

        private static String e(String str) {
            return str;
        }

        public static boolean f(String str, Object obj) {
            return (obj instanceof d) && Intrinsics.g(str, ((d) obj).f34939a);
        }

        public static final boolean g(String str, String str2) {
            return Intrinsics.g(str, str2);
        }

        public static int h(String str) {
            return str.hashCode();
        }

        @qd.l
        public static String i(String str) {
            return str;
        }

        public boolean equals(Object obj) {
            return f(this.f34939a, obj);
        }

        public int hashCode() {
            return this.f34939a.hashCode();
        }

        public final /* synthetic */ String j() {
            return this.f34939a;
        }

        @qd.l
        public String toString() {
            return this.f34939a;
        }
    }

    @qd.l
    String a();

    @qd.l
    String b();

    @qd.l
    String c();

    @d0.b
    float d();

    boolean e();

    boolean f();

    @d0.b
    float g();

    @qd.l
    String h();
}