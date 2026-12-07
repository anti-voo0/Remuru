package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FilterQuality.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\n\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/graphics/c3;", "", "", "value", "f", "(I)I", "", "k", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "i", "b", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class c3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f32223b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f32224c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f32225d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f32226e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f32227f = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32228a;

    /* JADX INFO: compiled from: FilterQuality.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/c3$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/c3;", "None", "I", "d", "()I", "Low", "b", "Medium", "c", "High", "a", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return c3.f32227f;
        }

        public final int b() {
            return c3.f32225d;
        }

        public final int c() {
            return c3.f32226e;
        }

        public final int d() {
            return c3.f32224c;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ c3(int i10) {
        this.f32228a = i10;
    }

    public static final /* synthetic */ c3 e(int i10) {
        return new c3(i10);
    }

    public static int f(int i10) {
        return i10;
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof c3) && i10 == ((c3) obj).f32228a;
    }

    public static final boolean h(int i10, int i11) {
        return i10 == i11;
    }

    public static int j(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String k(int i10) {
        return i10 == f32224c ? "None" : i10 == f32225d ? "Low" : i10 == f32226e ? "Medium" : i10 == f32227f ? "High" : "Unknown";
    }

    public boolean equals(Object obj) {
        return g(this.f32228a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f32228a);
    }

    public final int i() {
        return this.f32228a;
    }

    public final /* synthetic */ int l() {
        return this.f32228a;
    }

    @qd.l
    public String toString() {
        return k(this.f32228a);
    }
}