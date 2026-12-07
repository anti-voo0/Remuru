package r0;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;

/* JADX INFO: compiled from: InputModeManager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Lr0/a;", "", "", "value", "d", "(I)I", "", "h", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final C1301a f118246b = new C1301a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f118247c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f118248d = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f118249a;

    /* JADX INFO: renamed from: r0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: InputModeManager.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\b¨\u0006\u000b"}, d2 = {"Lr0/a$a;", "", "<init>", "()V", "Lr0/a;", "Touch", "I", "b", "()I", "Keyboard", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class C1301a {
        private C1301a() {
        }

        public final int a() {
            return a.f118248d;
        }

        public final int b() {
            return a.f118247c;
        }

        public C1301a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ a(int i10) {
        this.f118249a = i10;
    }

    public static final /* synthetic */ a c(int i10) {
        return new a(i10);
    }

    public static int d(int i10) {
        return i10;
    }

    public static boolean e(int i10, Object obj) {
        return (obj instanceof a) && i10 == ((a) obj).f118249a;
    }

    public static final boolean f(int i10, int i11) {
        return i10 == i11;
    }

    public static int g(int i10) {
        return Integer.hashCode(i10);
    }

    @l
    public static String h(int i10) {
        return i10 == f118247c ? "Touch" : i10 == f118248d ? "Keyboard" : "Error";
    }

    public boolean equals(Object obj) {
        return e(this.f118249a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f118249a);
    }

    public final /* synthetic */ int i() {
        return this.f118249a;
    }

    @l
    public String toString() {
        return h(this.f118249a);
    }
}