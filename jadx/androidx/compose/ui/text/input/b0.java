package androidx.compose.ui.text.input;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: KeyboardType.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/text/input/b0;", "", "", "value", "l", "(I)I", "", "p", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class b0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f36631b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f36632c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f36633d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f36634e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f36635f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f36636g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f36637h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f36638i = 6;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f36639j = 7;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f36640k = 8;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f36641l = 9;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36642a;

    /* JADX INFO: compiled from: KeyboardType.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\bR \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u0006\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\u000b\u0010\bR \u0010\r\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u0006\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\bR \u0010\u0010\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0006\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0011\u0010\bR \u0010\u0013\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0006\u0012\u0004\b\u0015\u0010\u0003\u001a\u0004\b\u0014\u0010\bR \u0010\u0016\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0006\u0012\u0004\b\u0018\u0010\u0003\u001a\u0004\b\u0017\u0010\bR \u0010\u0019\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u0006\u0012\u0004\b\u001b\u0010\u0003\u001a\u0004\b\u001a\u0010\bR \u0010\u001c\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u0006\u0012\u0004\b\u001e\u0010\u0003\u001a\u0004\b\u001d\u0010\bR \u0010\u001f\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001f\u0010\u0006\u0012\u0004\b!\u0010\u0003\u001a\u0004\b \u0010\bR \u0010\"\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\"\u0010\u0006\u0012\u0004\b$\u0010\u0003\u001a\u0004\b#\u0010\b¨\u0006%"}, d2 = {"Landroidx/compose/ui/text/input/b0$a;", "", "<init>", "()V", "Landroidx/compose/ui/text/input/b0;", "Unspecified", "I", "q", "()I", "r", "Text", "o", "p", "Ascii", "a", "b", "Number", "g", "h", "Phone", "m", "n", "Uri", "s", "t", "Email", "e", "f", "Password", "k", "l", "NumberPassword", "i", "j", "Decimal", "c", "d", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        @a9
        public static /* synthetic */ void j() {
        }

        @a9
        public static /* synthetic */ void l() {
        }

        @a9
        public static /* synthetic */ void n() {
        }

        @a9
        public static /* synthetic */ void p() {
        }

        @a9
        public static /* synthetic */ void r() {
        }

        @a9
        public static /* synthetic */ void t() {
        }

        public final int a() {
            return b0.f36634e;
        }

        public final int c() {
            return b0.f36641l;
        }

        public final int e() {
            return b0.f36638i;
        }

        public final int g() {
            return b0.f36635f;
        }

        public final int i() {
            return b0.f36640k;
        }

        public final int k() {
            return b0.f36639j;
        }

        public final int m() {
            return b0.f36636g;
        }

        public final int o() {
            return b0.f36633d;
        }

        public final int q() {
            return b0.f36632c;
        }

        public final int s() {
            return b0.f36637h;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ b0(int i10) {
        this.f36642a = i10;
    }

    public static final /* synthetic */ int i() {
        return f36632c;
    }

    public static final /* synthetic */ b0 k(int i10) {
        return new b0(i10);
    }

    private static int l(int i10) {
        return i10;
    }

    public static boolean m(int i10, Object obj) {
        return (obj instanceof b0) && i10 == ((b0) obj).f36642a;
    }

    public static final boolean n(int i10, int i11) {
        return i10 == i11;
    }

    public static int o(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String p(int i10) {
        return i10 == f36632c ? "Unspecified" : i10 == f36633d ? "Text" : i10 == f36634e ? "Ascii" : i10 == f36635f ? "Number" : i10 == f36636g ? "Phone" : i10 == f36637h ? "Uri" : i10 == f36638i ? "Email" : i10 == f36639j ? "Password" : i10 == f36640k ? "NumberPassword" : i10 == f36641l ? "Decimal" : "Invalid";
    }

    public boolean equals(Object obj) {
        return m(this.f36642a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f36642a);
    }

    public final /* synthetic */ int q() {
        return this.f36642a;
    }

    @qd.l
    public String toString() {
        return p(this.f36642a);
    }
}