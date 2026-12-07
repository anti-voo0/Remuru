package androidx.compose.ui;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: FrameRateCategory.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00122\u00020\u0001:\u0001\u0010B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0013"}, d2 = {"Landroidx/compose/ui/t;", "", "", "value", "e", "(F)F", "", "i", "(F)Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f36138b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f36139c = Float.NaN;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f36140d = -3.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f36141e = -4.0f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f36142a;

    /* JADX INFO: compiled from: FrameRateCategory.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/t$a;", "", "<init>", "()V", "Landroidx/compose/ui/t;", "Default", "F", "a", "()F", "Normal", "c", "High", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final float a() {
            return t.f36139c;
        }

        public final float b() {
            return t.f36141e;
        }

        public final float c() {
            return t.f36140d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ t(float f10) {
        this.f36142a = f10;
    }

    public static final /* synthetic */ t d(float f10) {
        return new t(f10);
    }

    private static float e(float f10) {
        return f10;
    }

    public static boolean f(float f10, Object obj) {
        return (obj instanceof t) && Float.compare(f10, ((t) obj).f36142a) == 0;
    }

    public static final boolean g(float f10, float f11) {
        return Float.compare(f10, f11) == 0;
    }

    public static int h(float f10) {
        return Float.hashCode(f10);
    }

    @qd.l
    public static String i(float f10) {
        return f10 == -3.0f ? "Normal" : f10 == -4.0f ? "High" : "Default";
    }

    public boolean equals(Object obj) {
        return f(this.f36142a, obj);
    }

    public int hashCode() {
        return Float.hashCode(this.f36142a);
    }

    public final /* synthetic */ float j() {
        return this.f36142a;
    }

    @qd.l
    public String toString() {
        return i(this.f36142a);
    }
}