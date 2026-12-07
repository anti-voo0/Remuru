package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\f\b\u0087@\u0018\u0000 \u00192\u00020\u0001:\u0001\u0014B\u001d\b\u0012\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\u0000H\u0086\u0004ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0011\u0010\nJ\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00078\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0017\u0088\u0001\b\u0092\u0001\u00020\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/w0;", "", "", "isPlaceLayoutsOnSpansFirst", "isSubGridByColRow", "f", "(ZZ)I", "", "value", "e", "(I)I", "other", "m", "(II)I", "", "n", "(I)Ljava/lang/String;", "j", "h", "(ILjava/lang/Object;)Z", "a", "I", "k", "(I)Z", "l", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class w0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f38485b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f38486c = g(false, false, 3, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f38487d = g(true, false, 2, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.p
    private static final int f38488e = g(false, true, 1, null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38489a;

    /* JADX INFO: compiled from: ConstraintLayoutBaseScope.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR \u0010\u000b\u001a\u00020\u00048\u0000X\u0081\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\r"}, d2 = {"Landroidx/constraintlayout/compose/w0$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/w0;", "None", "I", "a", "()I", "PlaceLayoutsOnSpansFirst", "b", "SubGridByColRow", "c", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return w0.f38486c;
        }

        public final int b() {
            return w0.f38487d;
        }

        public final int c() {
            return w0.f38488e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ w0(int i10) {
        this.f38489a = i10;
    }

    public static final /* synthetic */ w0 d(int i10) {
        return new w0(i10);
    }

    private static int e(int i10) {
        return i10;
    }

    private static int f(boolean z10, boolean z11) {
        return (z10 ? 0 : 2) | (z11 ? 1 : 0);
    }

    static /* synthetic */ int g(boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        return f(z10, z11);
    }

    public static boolean h(int i10, Object obj) {
        return (obj instanceof w0) && i10 == ((w0) obj).f38489a;
    }

    public static final boolean i(int i10, int i11) {
        return i10 == i11;
    }

    public static int j(int i10) {
        return Integer.hashCode(i10);
    }

    public static final boolean k(int i10) {
        return (i10 & 2) == 0;
    }

    public static final boolean l(int i10) {
        return (i10 & 1) > 0;
    }

    public static final int m(int i10, int i11) {
        return f(k(i10) | k(i11), l(i10) | l(i11));
    }

    @qd.l
    public static String n(int i10) {
        return "GridFlag(isPlaceLayoutsOnSpansFirst = " + k(i10) + ')';
    }

    public boolean equals(Object obj) {
        return h(this.f38489a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f38489a);
    }

    public final /* synthetic */ int o() {
        return this.f38489a;
    }

    @qd.l
    public String toString() {
        return n(this.f38489a);
    }
}