package androidx.constraintlayout.compose;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: MotionLayout.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0087@\u0018\u0000 \u00192\u00020\u0001:\u0001\u0013B'\b\u0016\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0000\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u000bJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0003\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0016\u0088\u0001\t\u0092\u0001\u00020\b¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/h0;", "", "", "showBounds", "showPaths", "showKeyPositions", "e", "(ZZZ)I", "", "flags", "d", "(I)I", "", "m", "(I)Ljava/lang/String;", "l", "other", "g", "(ILjava/lang/Object;)Z", "a", "I", "i", "(I)Z", "k", "j", "b", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@JvmInline
public final class h0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f38025b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f38026c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f38027d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f38028e = 4;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f38029f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f38030g = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f38031a;

    /* JADX INFO: compiled from: MotionLayout.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001d\u0010\u0005\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001d\u0010\t\u001a\u00020\u00048\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0006R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u0006R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, d2 = {"Landroidx/constraintlayout/compose/h0$a;", "", "<init>", "()V", "Landroidx/constraintlayout/compose/h0;", "None", "I", "b", "()I", "All", "a", "", "BOUNDS_FLAG", "KEY_POSITIONS_FLAG", "PATHS_FLAG", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return h0.f38030g;
        }

        public final int b() {
            return h0.f38029f;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ h0(int i10) {
        this.f38031a = i10;
    }

    public static final /* synthetic */ h0 c(int i10) {
        return new h0(i10);
    }

    public static int d(int i10) {
        return i10;
    }

    public static int e(boolean z10, boolean z11, boolean z12) {
        return (z10 ? 1 : 0) | (z11 ? 2 : 0) | (z12 ? 4 : 0);
    }

    public static /* synthetic */ int f(boolean z10, boolean z11, boolean z12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 4) != 0) {
            z12 = false;
        }
        return e(z10, z11, z12);
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof h0) && i10 == ((h0) obj).f38031a;
    }

    public static final boolean h(int i10, int i11) {
        return i10 == i11;
    }

    public static final boolean i(int i10) {
        return (i10 & 1) > 0;
    }

    public static final boolean j(int i10) {
        return (i10 & 4) > 0;
    }

    public static final boolean k(int i10) {
        return (i10 & 2) > 0;
    }

    public static int l(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String m(int i10) {
        return "DebugFlags(showBounds = " + i(i10) + ", showPaths = " + k(i10) + ", showKeyPositions = " + j(i10) + ')';
    }

    public boolean equals(Object obj) {
        return g(this.f38031a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f38031a);
    }

    public final /* synthetic */ int n() {
        return this.f38031a;
    }

    @qd.l
    public String toString() {
        return m(this.f38031a);
    }
}