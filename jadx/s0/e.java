package s0;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;
import qd.l;

/* JADX INFO: compiled from: IndirectPointerEvent.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Ls0/e;", "", "", "value", "f", "(I)I", "", "j", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    public static final a f118516b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f118517c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f118518d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f118519e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f118520f = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f118521a;

    /* JADX INFO: compiled from: IndirectPointerEvent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Ls0/e$a;", "", "<init>", "()V", "Ls0/e;", "Unknown", "I", "d", "()I", "Press", "b", "Release", "c", "Move", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return e.f118520f;
        }

        public final int b() {
            return e.f118518d;
        }

        public final int c() {
            return e.f118519e;
        }

        public final int d() {
            return e.f118517c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ e(int i10) {
        this.f118521a = i10;
    }

    public static final /* synthetic */ e e(int i10) {
        return new e(i10);
    }

    private static int f(int i10) {
        return i10;
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof e) && i10 == ((e) obj).f118521a;
    }

    public static final boolean h(int i10, int i11) {
        return i10 == i11;
    }

    public static int i(int i10) {
        return Integer.hashCode(i10);
    }

    @l
    public static String j(int i10) {
        return i10 == f118518d ? "Press" : i10 == f118519e ? "Release" : i10 == f118520f ? "Move" : "Unknown";
    }

    public boolean equals(Object obj) {
        return g(this.f118521a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f118521a);
    }

    public final /* synthetic */ int k() {
        return this.f118521a;
    }

    @l
    public String toString() {
        return j(this.f118521a);
    }
}