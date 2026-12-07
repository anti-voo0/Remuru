package androidx.compose.ui.graphics.colorspace;

import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: RenderIntent.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/r;", "", "", "value", "f", "(I)I", "", "j", "(I)Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f32358b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f32359c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f32360d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f32361e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f32362f = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f32363a;

    /* JADX INFO: compiled from: RenderIntent.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\b¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/r$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/colorspace/r;", "Perceptual", "I", "b", "()I", "Relative", "c", "Saturation", "d", "Absolute", "a", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return r.f32362f;
        }

        public final int b() {
            return r.f32359c;
        }

        public final int c() {
            return r.f32360d;
        }

        public final int d() {
            return r.f32361e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ r(int i10) {
        this.f32363a = i10;
    }

    public static final /* synthetic */ r e(int i10) {
        return new r(i10);
    }

    public static int f(int i10) {
        return i10;
    }

    public static boolean g(int i10, Object obj) {
        return (obj instanceof r) && i10 == ((r) obj).f32363a;
    }

    public static final boolean h(int i10, int i11) {
        return i10 == i11;
    }

    public static int i(int i10) {
        return Integer.hashCode(i10);
    }

    @qd.l
    public static String j(int i10) {
        return i10 == f32359c ? "Perceptual" : i10 == f32360d ? "Relative" : i10 == f32361e ? "Saturation" : i10 == f32362f ? "Absolute" : "Unknown";
    }

    public boolean equals(Object obj) {
        return g(this.f32363a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f32363a);
    }

    public final /* synthetic */ int k() {
        return this.f32363a;
    }

    @qd.l
    public String toString() {
        return j(this.f32363a);
    }
}