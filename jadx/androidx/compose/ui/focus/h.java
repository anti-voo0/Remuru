package androidx.compose.ui.focus;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FocusDirection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/focus/h;", "", "", "value", "j", "(I)I", "", "n", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f32076b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f32077c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f32078d = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f32079e = 3;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f32080f = 4;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f32081g = 5;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f32082h = 6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f32083i = 7;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f32084j = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32085a;

    /* JADX INFO: compiled from: FocusDirection.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\b¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/focus/h$a;", "", "<init>", "()V", "Landroidx/compose/ui/focus/h;", "Next", "I", "e", "()I", "Previous", "f", "Left", "d", "Right", "g", "Up", "h", "Down", "a", "Enter", "b", "Exit", "c", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return h.f32082h;
        }

        public final int b() {
            return h.f32083i;
        }

        public final int c() {
            return h.f32084j;
        }

        public final int d() {
            return h.f32079e;
        }

        public final int e() {
            return h.f32077c;
        }

        public final int f() {
            return h.f32078d;
        }

        public final int g() {
            return h.f32080f;
        }

        public final int h() {
            return h.f32081g;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ h(int i10) {
        this.f32085a = i10;
    }

    public static final /* synthetic */ h i(int i10) {
        return new h(i10);
    }

    public static int j(int i10) {
        return i10;
    }

    public static boolean k(int i10, Object obj) {
        return (obj instanceof h) && i10 == ((h) obj).f32085a;
    }

    public static final boolean l(int i10, int i11) {
        return i10 == i11;
    }

    public static int m(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String n(int i10) {
        return i10 == f32077c ? "Next" : i10 == f32078d ? "Previous" : i10 == f32079e ? "Left" : i10 == f32080f ? "Right" : i10 == f32081g ? "Up" : i10 == f32082h ? "Down" : i10 == f32083i ? "Enter" : i10 == f32084j ? "Exit" : "Invalid FocusDirection";
    }

    public boolean equals(Object obj) {
        return k(this.f32085a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f32085a);
    }

    public final /* synthetic */ int o() {
        return this.f32085a;
    }

    @qd.l
    public String toString() {
        return n(this.f32085a);
    }
}