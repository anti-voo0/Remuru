package androidx.compose.ui.text.font;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FontStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u000fB\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\n\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/text/font/q0;", "", "", "value", "d", "(I)I", "", "i", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "g", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class q0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f36507b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f36508c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f36509d = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f36510a;

    /* JADX INFO: compiled from: FontStyle.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\b\u001a\u00020\u00058\u0006¢\u0006\u0012\n\u0004\b\b\u0010\t\u0012\u0004\b\f\u0010\u0003\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\r\u001a\u00020\u00058\u0006¢\u0006\u0012\n\u0004\b\r\u0010\t\u0012\u0004\b\u000f\u0010\u0003\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/text/font/q0$a;", "", "<init>", "()V", "", "Landroidx/compose/ui/text/font/q0;", "e", "()Ljava/util/List;", "Normal", "I", "c", "()I", "d", "Italic", "a", "b", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public static /* synthetic */ void b() {
        }

        public static /* synthetic */ void d() {
        }

        public final int a() {
            return q0.f36509d;
        }

        public final int c() {
            return q0.f36508c;
        }

        @qd.l
        public final List<q0> e() {
            return CollectionsKt.Q(q0.c(q0.f36508c), q0.c(q0.f36509d));
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    @Deprecated(message = "Please use FontStyle.Normal or FontStyle.Italic", replaceWith = @ReplaceWith(expression = "FontStyle.", imports = {}))
    private /* synthetic */ q0(int i10) {
        this.f36510a = i10;
    }

    public static final /* synthetic */ q0 c(int i10) {
        return new q0(i10);
    }

    @Deprecated(message = "Please use FontStyle.Normal or FontStyle.Italic", replaceWith = @ReplaceWith(expression = "FontStyle.", imports = {}))
    public static int d(int i10) {
        return i10;
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof q0) && i10 == ((q0) obj).f36510a;
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String i(int i10) {
        return i10 == f36508c ? "Normal" : i10 == f36509d ? "Italic" : "Invalid";
    }

    public boolean equals(Object obj) {
        return e(this.f36510a, obj);
    }

    public final int g() {
        return this.f36510a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f36510a);
    }

    public final /* synthetic */ int j() {
        return this.f36510a;
    }

    @qd.l
    public String toString() {
        return i(this.f36510a);
    }
}