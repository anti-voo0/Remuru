package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Tooltip.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/t80;", "", "", "value", "h", "(I)I", "", "l", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@JvmInline
@af
public final class t80 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f27559b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f27560c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f27561d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f27562e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f27563f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f27564g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f27565h = 6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27566a;

    /* JADX INFO: compiled from: Tooltip.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, d2 = {"Landroidx/compose/material3/t80$a;", "", "<init>", "()V", "Landroidx/compose/material3/t80;", "Above", "I", "a", "()I", "Below", "b", "Left", "d", "Right", "e", "Start", "f", "End", "c", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return t80.f27560c;
        }

        public final int b() {
            return t80.f27561d;
        }

        public final int c() {
            return t80.f27565h;
        }

        public final int d() {
            return t80.f27562e;
        }

        public final int e() {
            return t80.f27563f;
        }

        public final int f() {
            return t80.f27564g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ t80(int i10) {
        this.f27566a = i10;
    }

    public static final /* synthetic */ t80 g(int i10) {
        return new t80(i10);
    }

    private static int h(int i10) {
        return i10;
    }

    public static boolean i(int i10, Object obj) {
        return (obj instanceof t80) && i10 == ((t80) obj).f27566a;
    }

    public static final boolean j(int i10, int i11) {
        return i10 == i11;
    }

    public static int k(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String l(int i10) {
        return i10 == f27560c ? "Above" : i10 == f27561d ? "Below" : i10 == f27562e ? "Left" : i10 == f27563f ? "Right" : i10 == f27564g ? "Start" : i10 == f27565h ? "End" : "Invalid";
    }

    public boolean equals(Object obj) {
        return i(this.f27566a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f27566a);
    }

    public final /* synthetic */ int m() {
        return this.f27566a;
    }

    @qd.l
    public String toString() {
        return l(this.f27566a);
    }
}