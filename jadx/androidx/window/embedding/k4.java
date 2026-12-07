package androidx.window.embedding;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowMetrics;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SplitRule.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0016\u0018\u0000 )2\u00020\u0001:\u0004\u0019\u00122\u001dBO\b\u0000\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0001\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020\u00182\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0096\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u0004H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0002H\u0016¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010'\u001a\u0004\b(\u0010$R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010'\u001a\u0004\b)\u0010$R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b*\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b/\u0010,\u001a\u0004\b/\u0010.R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b-\u00100\u001a\u0004\b+\u00101¨\u00063"}, d2 = {"Landroidx/window/embedding/k4;", "Landroidx/window/embedding/t0;", "", "tag", "", "minWidthDp", "minHeightDp", "minSmallestWidthDp", "Landroidx/window/embedding/g0;", "maxAspectRatioInPortrait", "maxAspectRatioInLandscape", "Landroidx/window/embedding/z3;", "defaultSplitAttributes", "<init>", "(Ljava/lang/String;IIILandroidx/window/embedding/g0;Landroidx/window/embedding/g0;Landroidx/window/embedding/z3;)V", "", "density", "dimensionDp", "d", "(FI)I", "Landroid/content/Context;", "context", "Landroid/view/WindowMetrics;", "parentMetrics", "", "c", "(Landroid/content/Context;Landroid/view/WindowMetrics;)Z", "Landroid/graphics/Rect;", "bounds", "b", "(FLandroid/graphics/Rect;)Z", "", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "toString", "()Ljava/lang/String;", "I", "j", "h", "i", "e", "Landroidx/window/embedding/g0;", "g", "()Landroidx/window/embedding/g0;", "f", "Landroidx/window/embedding/z3;", "()Landroidx/window/embedding/z3;", "a", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class k4 extends t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f64513i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f64514j = 600;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f64517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f64518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f64519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final g0 f64520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final g0 f64521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final z3 f64522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final c f64512h = new c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g0 f64515k = g0.f64421c.b(1.4f);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    @JvmField
    public static final g0 f64516l = g0.f64422d;

    /* JADX INFO: compiled from: SplitRule.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/window/embedding/k4$a;", "", "<init>", "()V", "Landroid/view/WindowMetrics;", "windowMetrics", "Landroid/graphics/Rect;", "a", "(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.annotation.x0(30)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final a f64523a = new a();

        private a() {
        }

        @qd.l
        public final Rect a(@qd.l WindowMetrics windowMetrics) {
            Intrinsics.p(windowMetrics, "windowMetrics");
            Rect bounds = windowMetrics.getBounds();
            Intrinsics.o(bounds, "getBounds(...)");
            return bounds;
        }
    }

    /* JADX INFO: compiled from: SplitRule.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/window/embedding/k4$b;", "", "<init>", "()V", "Landroid/view/WindowMetrics;", "windowMetrics", "Landroid/content/Context;", "context", "", "a", "(Landroid/view/WindowMetrics;Landroid/content/Context;)F", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @androidx.annotation.x0(34)
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        public static final b f64524a = new b();

        private b() {
        }

        public final float a(@qd.l WindowMetrics windowMetrics, @qd.l Context context) {
            Intrinsics.p(windowMetrics, "windowMetrics");
            Intrinsics.p(context, "context");
            try {
                return windowMetrics.getDensity();
            } catch (NoSuchMethodError unused) {
                return context.getResources().getDisplayMetrics().density;
            }
        }
    }

    /* JADX INFO: compiled from: SplitRule.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\n¨\u0006\f"}, d2 = {"Landroidx/window/embedding/k4$c;", "", "<init>", "()V", "", "SPLIT_MIN_DIMENSION_ALWAYS_ALLOW", "I", "SPLIT_MIN_DIMENSION_DP_DEFAULT", "Landroidx/window/embedding/g0;", "SPLIT_MAX_ASPECT_RATIO_PORTRAIT_DEFAULT", "Landroidx/window/embedding/g0;", "SPLIT_MAX_ASPECT_RATIO_LANDSCAPE_DEFAULT", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {
        private c() {
        }

        public c(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: SplitRule.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u00102\u00020\u0001:\u0001\fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0011"}, d2 = {"Landroidx/window/embedding/k4$d;", "", "", "description", "", "value", "<init>", "(Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "a", "Ljava/lang/String;", "b", "I", "c", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class d {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        public static final a f64525c = new a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final d f64526d = new d("NEVER", 0);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final d f64527e = new d("ALWAYS", 1);

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.l
        @JvmField
        public static final d f64528f = new d("ADJACENT", 2);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final String f64529a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f64530b;

        /* JADX INFO: compiled from: SplitRule.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"Landroidx/window/embedding/k4$d$a;", "", "<init>", "()V", "", "value", "Landroidx/window/embedding/k4$d;", "a", "(I)Landroidx/window/embedding/k4$d;", "NEVER", "Landroidx/window/embedding/k4$d;", "ALWAYS", "ADJACENT", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a {
            private a() {
            }

            @JvmStatic
            @qd.l
            public final d a(@androidx.annotation.g0(from = 0, to = 2) int i10) {
                d dVar = d.f64526d;
                if (i10 == dVar.b()) {
                    return dVar;
                }
                d dVar2 = d.f64527e;
                if (i10 == dVar2.b()) {
                    return dVar2;
                }
                d dVar3 = d.f64528f;
                if (i10 == dVar3.b()) {
                    return dVar3;
                }
                throw new IllegalArgumentException(android.support.v4.media.a.a("Unknown finish behavior:", i10));
            }

            public a(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        private d(String str, int i10) {
            this.f64529a = str;
            this.f64530b = i10;
        }

        @JvmStatic
        @qd.l
        public static final d a(@androidx.annotation.g0(from = 0, to = 2) int i10) {
            return f64525c.a(i10);
        }

        public final int b() {
            return this.f64530b;
        }

        public int hashCode() {
            return (this.f64529a.hashCode() * 31) + this.f64530b;
        }

        @qd.l
        public String toString() {
            return this.f64529a;
        }
    }

    public /* synthetic */ k4(String str, int i10, int i11, int i12, g0 g0Var, g0 g0Var2, z3 z3Var, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this((i13 & 1) != 0 ? null : str, (i13 & 2) != 0 ? 600 : i10, (i13 & 4) != 0 ? 600 : i11, (i13 & 8) != 0 ? 600 : i12, (i13 & 16) != 0 ? f64515k : g0Var, (i13 & 32) != 0 ? f64516l : g0Var2, z3Var);
    }

    private final int d(float f10, @androidx.annotation.g0(from = 0) int i10) {
        return (int) ((i10 * f10) + 0.5f);
    }

    public final boolean b(float f10, @qd.l Rect bounds) {
        Intrinsics.p(bounds, "bounds");
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth != 0 && iHeight != 0) {
            int iD = d(f10, this.f64517b);
            int iD2 = d(f10, this.f64518c);
            int iD3 = d(f10, this.f64519d);
            boolean z10 = this.f64517b == 0 || iWidth >= iD;
            boolean z11 = this.f64518c == 0 || iHeight >= iD2;
            boolean z12 = this.f64519d == 0 || Math.min(iWidth, iHeight) >= iD3;
            boolean z13 = iHeight < iWidth ? Intrinsics.g(this.f64521f, g0.f64422d) || (((float) iWidth) * 1.0f) / ((float) iHeight) <= this.f64521f.b() : Intrinsics.g(this.f64520e, g0.f64422d) || (((float) iHeight) * 1.0f) / ((float) iWidth) <= this.f64520e.b();
            if (z10 && z11 && z12 && z13) {
                return true;
            }
        }
        return false;
    }

    public final boolean c(@qd.l Context context, @qd.l WindowMetrics parentMetrics) {
        Intrinsics.p(context, "context");
        Intrinsics.p(parentMetrics, "parentMetrics");
        int i10 = Build.VERSION.SDK_INT;
        if (i10 <= 30) {
            return false;
        }
        return b(i10 <= 33 ? context.getResources().getDisplayMetrics().density : b.f64524a.a(parentMetrics, context), a.f64523a.a(parentMetrics));
    }

    @qd.l
    public final z3 e() {
        return this.f64522g;
    }

    @Override // androidx.window.embedding.t0
    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k4) || !super.equals(obj)) {
            return false;
        }
        k4 k4Var = (k4) obj;
        return this.f64517b == k4Var.f64517b && this.f64518c == k4Var.f64518c && this.f64519d == k4Var.f64519d && Intrinsics.g(this.f64520e, k4Var.f64520e) && Intrinsics.g(this.f64521f, k4Var.f64521f) && Intrinsics.g(this.f64522g, k4Var.f64522g);
    }

    @qd.l
    public final g0 f() {
        return this.f64521f;
    }

    @qd.l
    public final g0 g() {
        return this.f64520e;
    }

    public final int h() {
        return this.f64518c;
    }

    @Override // androidx.window.embedding.t0
    public int hashCode() {
        return this.f64522g.hashCode() + ((this.f64521f.hashCode() + ((this.f64520e.hashCode() + (((((((super.hashCode() * 31) + this.f64517b) * 31) + this.f64518c) * 31) + this.f64519d) * 31)) * 31)) * 31);
    }

    public final int i() {
        return this.f64519d;
    }

    public final int j() {
        return this.f64517b;
    }

    @qd.l
    public String toString() {
        return k4.class.getSimpleName() + "{ tag=" + a() + ", defaultSplitAttributes=" + this.f64522g + ", minWidthDp=" + this.f64517b + ", minHeightDp=" + this.f64518c + ", minSmallestWidthDp=" + this.f64519d + ", maxAspectRatioInPortrait=" + this.f64520e + ", maxAspectRatioInLandscape=" + this.f64521f + '}';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(@qd.m String str, @androidx.annotation.g0(from = 0) int i10, @androidx.annotation.g0(from = 0) int i11, @androidx.annotation.g0(from = 0) int i12, @qd.l g0 maxAspectRatioInPortrait, @qd.l g0 maxAspectRatioInLandscape, @qd.l z3 defaultSplitAttributes) {
        super(str);
        Intrinsics.p(maxAspectRatioInPortrait, "maxAspectRatioInPortrait");
        Intrinsics.p(maxAspectRatioInLandscape, "maxAspectRatioInLandscape");
        Intrinsics.p(defaultSplitAttributes, "defaultSplitAttributes");
        this.f64517b = i10;
        this.f64518c = i11;
        this.f64519d = i12;
        this.f64520e = maxAspectRatioInPortrait;
        this.f64521f = maxAspectRatioInLandscape;
        this.f64522g = defaultSplitAttributes;
        androidx.core.util.t.j(i10, "minWidthDp must be non-negative");
        androidx.core.util.t.j(i11, "minHeightDp must be non-negative");
        androidx.core.util.t.j(i12, "minSmallestWidthDp must be non-negative");
    }
}