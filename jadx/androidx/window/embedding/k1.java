package androidx.window.embedding;

import android.content.res.Configuration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ParentContainerInfo.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0080\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J8\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010 \u001a\u0004\b!\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010$\u001a\u0004\b%\u0010\u0011R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010&\u001a\u0004\b'\u0010\u0013¨\u0006("}, d2 = {"Landroidx/window/embedding/k1;", "", "Landroidx/window/core/c;", "windowBounds", "Landroidx/window/layout/v;", "windowLayoutInfo", "Landroid/content/res/Configuration;", "configuration", "", "density", "<init>", "(Landroidx/window/core/c;Landroidx/window/layout/v;Landroid/content/res/Configuration;F)V", "a", "()Landroidx/window/core/c;", "b", "()Landroidx/window/layout/v;", "c", "()Landroid/content/res/Configuration;", "d", "()F", "e", "(Landroidx/window/core/c;Landroidx/window/layout/v;Landroid/content/res/Configuration;F)Landroidx/window/embedding/k1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/window/core/c;", "i", "Landroidx/window/layout/v;", "j", "Landroid/content/res/Configuration;", "g", "F", "h", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.window.core.c f64507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.window.layout.v f64508b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final Configuration f64509c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f64510d;

    public k1(@qd.l androidx.window.core.c windowBounds, @qd.l androidx.window.layout.v windowLayoutInfo, @qd.l Configuration configuration, float f10) {
        Intrinsics.p(windowBounds, "windowBounds");
        Intrinsics.p(windowLayoutInfo, "windowLayoutInfo");
        Intrinsics.p(configuration, "configuration");
        this.f64507a = windowBounds;
        this.f64508b = windowLayoutInfo;
        this.f64509c = configuration;
        this.f64510d = f10;
    }

    public static /* synthetic */ k1 f(k1 k1Var, androidx.window.core.c cVar, androidx.window.layout.v vVar, Configuration configuration, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cVar = k1Var.f64507a;
        }
        if ((i10 & 2) != 0) {
            vVar = k1Var.f64508b;
        }
        if ((i10 & 4) != 0) {
            configuration = k1Var.f64509c;
        }
        if ((i10 & 8) != 0) {
            f10 = k1Var.f64510d;
        }
        return k1Var.e(cVar, vVar, configuration, f10);
    }

    @qd.l
    public final androidx.window.core.c a() {
        return this.f64507a;
    }

    @qd.l
    public final androidx.window.layout.v b() {
        return this.f64508b;
    }

    @qd.l
    public final Configuration c() {
        return this.f64509c;
    }

    public final float d() {
        return this.f64510d;
    }

    @qd.l
    public final k1 e(@qd.l androidx.window.core.c windowBounds, @qd.l androidx.window.layout.v windowLayoutInfo, @qd.l Configuration configuration, float f10) {
        Intrinsics.p(windowBounds, "windowBounds");
        Intrinsics.p(windowLayoutInfo, "windowLayoutInfo");
        Intrinsics.p(configuration, "configuration");
        return new k1(windowBounds, windowLayoutInfo, configuration, f10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1)) {
            return false;
        }
        k1 k1Var = (k1) obj;
        return Intrinsics.g(this.f64507a, k1Var.f64507a) && Intrinsics.g(this.f64508b, k1Var.f64508b) && Intrinsics.g(this.f64509c, k1Var.f64509c) && Float.compare(this.f64510d, k1Var.f64510d) == 0;
    }

    @qd.l
    public final Configuration g() {
        return this.f64509c;
    }

    public final float h() {
        return this.f64510d;
    }

    public int hashCode() {
        return Float.hashCode(this.f64510d) + ((this.f64509c.hashCode() + ((this.f64508b.hashCode() + (this.f64507a.hashCode() * 31)) * 31)) * 31);
    }

    @qd.l
    public final androidx.window.core.c i() {
        return this.f64507a;
    }

    @qd.l
    public final androidx.window.layout.v j() {
        return this.f64508b;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ParentContainerInfo(windowBounds=");
        sb2.append(this.f64507a);
        sb2.append(", windowLayoutInfo=");
        sb2.append(this.f64508b);
        sb2.append(", configuration=");
        sb2.append(this.f64509c);
        sb2.append(", density=");
        return androidx.compose.animation.e.a(sb2, this.f64510d, ')');
    }
}