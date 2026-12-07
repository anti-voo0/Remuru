package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: GraphicsLayerModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u000fB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0088\u0001\u0003\u0092\u0001\u00020\u0002¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/graphics/y2;", "", "", "value", "e", "(I)I", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class y2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f33479b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f33480c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f33481d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f33482e = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f33483a;

    /* JADX INFO: compiled from: GraphicsLayerModifier.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b¨\u0006\r"}, d2 = {"Landroidx/compose/ui/graphics/y2$a;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/y2;", "Auto", "I", "a", "()I", "Offscreen", "c", "ModulateAlpha", "b", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public final int a() {
            return y2.f33480c;
        }

        public final int b() {
            return y2.f33482e;
        }

        public final int c() {
            return y2.f33481d;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private /* synthetic */ y2(int i10) {
        this.f33483a = i10;
    }

    public static final /* synthetic */ y2 d(int i10) {
        return new y2(i10);
    }

    public static int e(int i10) {
        return i10;
    }

    public static boolean f(int i10, Object obj) {
        return (obj instanceof y2) && i10 == ((y2) obj).f33483a;
    }

    public static final boolean g(int i10, int i11) {
        return i10 == i11;
    }

    public static int h(int i10) {
        return Integer.hashCode(i10);
    }

    public static String i(int i10) {
        return androidx.compose.animation.core.z.a("CompositingStrategy(value=", i10, ')');
    }

    public boolean equals(Object obj) {
        return f(this.f33483a, obj);
    }

    public int hashCode() {
        return Integer.hashCode(this.f33483a);
    }

    public final /* synthetic */ int j() {
        return this.f33483a;
    }

    public String toString() {
        return i(this.f33483a);
    }
}