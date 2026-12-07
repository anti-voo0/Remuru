package e0;

import androidx.compose.animation.core.z;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;

/* JADX INFO: compiled from: GroupKind.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081@\u0018\u0000 \u00172\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\nR\u0012\u0010\u0014\u001a\u00020\f8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0016\u001a\u00020\f8Æ\u0002¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0018"}, d2 = {"Le0/c;", "", "", "value", "e", "(I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "h", "j", "(I)Z", "isNode", "k", "isReusable", "b", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final a f96522b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f96523c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f96524d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f96525e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f96526a;

    /* JADX INFO: compiled from: GroupKind.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Le0/c$a;", "", "<init>", "()V", "Le0/c;", "Group", "I", "a", "()I", "Node", "b", "ReusableNode", "c", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return c.f96523c;
        }

        public final int b() {
            return c.f96524d;
        }

        public final int c() {
            return c.f96525e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ c(int i10) {
        this.f96526a = i10;
    }

    public static final /* synthetic */ c d(int i10) {
        return new c(i10);
    }

    private static int e(int i10) {
        return i10;
    }

    public static boolean f(int i10, Object obj) {
        return (obj instanceof c) && i10 == ((c) obj).f96526a;
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int i(int i10) {
        return Integer.hashCode(i10);
    }

    public static final boolean j(int i10) {
        f96522b.getClass();
        return i10 != f96523c;
    }

    public static final boolean k(int i10) {
        f96522b.getClass();
        return i10 != f96524d;
    }

    public static String l(int i10) {
        return z.a("GroupKind(value=", i10, ')');
    }

    public boolean equals(Object obj) {
        return f(this.f96526a, obj);
    }

    public final int h() {
        return this.f96526a;
    }

    public int hashCode() {
        return Integer.hashCode(this.f96526a);
    }

    public final /* synthetic */ int m() {
        return this.f96526a;
    }

    public String toString() {
        return l(this.f96526a);
    }
}