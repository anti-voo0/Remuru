package androidx.compose.ui.text.style;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextAlign.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\n\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/style/l;", "", "", "value", "i", "(I)I", "", "n", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "l", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f37047b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f37048c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f37049d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f37050e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f37051f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f37052g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f37053h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f37054i = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f37055a;

    /* JADX INFO: compiled from: TextAlign.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0017\u0010\u000fR\u0017\u0010\u0018\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u001a\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001c"}, d2 = {"Landroidx/compose/ui/text/style/l$a;", "", "<init>", "()V", "", "Landroidx/compose/ui/text/style/l;", "i", "()Ljava/util/List;", "", "value", "h", "(I)I", "Left", "I", "d", "()I", "Right", "e", "Center", "a", "Justify", "c", "Start", "f", "End", "b", "Unspecified", "g", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextAlign.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAlign.kt\nandroidx/compose/ui/text/style/TextAlign$Companion\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,122:1\n118#2,4:123\n*S KotlinDebug\n*F\n+ 1 TextAlign.kt\nandroidx/compose/ui/text/style/TextAlign$Companion\n*L\n99#1:123,4\n*E\n"})
    public static final class a {
        private a() {
        }

        public final int a() {
            return l.f37050e;
        }

        public final int b() {
            return l.f37053h;
        }

        public final int c() {
            return l.f37051f;
        }

        public final int d() {
            return l.f37048c;
        }

        public final int e() {
            return l.f37049d;
        }

        public final int f() {
            return l.f37052g;
        }

        public final int g() {
            return l.f37054i;
        }

        public final int h(int i10) {
            boolean z10 = false;
            if (i10 >= 0 && i10 < 7) {
                z10 = true;
            }
            if (!z10) {
                z0.a.e("The given value=" + i10 + " is not recognized by TextAlign.");
            }
            return i10;
        }

        @qd.l
        public final List<l> i() {
            return CollectionsKt.Q(l.h(l.f37048c), l.h(l.f37049d), l.h(l.f37050e), l.h(l.f37051f), l.h(l.f37052g), l.h(l.f37053h));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ l(int i10) {
        this.f37055a = i10;
    }

    public static final /* synthetic */ int g() {
        return f37054i;
    }

    public static final /* synthetic */ l h(int i10) {
        return new l(i10);
    }

    public static int i(int i10) {
        return i10;
    }

    public static boolean j(int i10, Object obj) {
        return (obj instanceof l) && i10 == ((l) obj).f37055a;
    }

    public static final boolean k(int i10, int i11) {
        return i10 == i11;
    }

    public static int m(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String n(int i10) {
        return i10 == f37048c ? "Left" : i10 == f37049d ? "Right" : i10 == f37050e ? "Center" : i10 == f37051f ? "Justify" : i10 == f37052g ? "Start" : i10 == f37053h ? "End" : i10 == f37054i ? "Unspecified" : "Invalid";
    }

    public boolean equals(Object obj) {
        return j(this.f37055a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f37055a);
    }

    public final int l() {
        return this.f37055a;
    }

    public final /* synthetic */ int o() {
        return this.f37055a;
    }

    @qd.l
    public String toString() {
        return n(this.f37055a);
    }
}