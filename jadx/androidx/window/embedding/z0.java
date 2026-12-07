package androidx.window.embedding;

import android.content.res.Configuration;
import androidx.annotation.c1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: OverlayAttributesCalculatorParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0007\u0018\u00002\u00020\u0001B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001c\u001a\u0004\b\u0010\u0010\u001d¨\u0006\u001e"}, d2 = {"Landroidx/window/embedding/z0;", "", "Landroidx/window/layout/w;", "parentWindowMetrics", "Landroid/content/res/Configuration;", "parentConfiguration", "Landroidx/window/layout/v;", "parentWindowLayoutInfo", "", "overlayTag", "Landroidx/window/embedding/y0;", "defaultOverlayAttributes", "<init>", "(Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;Ljava/lang/String;Landroidx/window/embedding/y0;)V", "toString", "()Ljava/lang/String;", "a", "Landroidx/window/layout/w;", "e", "()Landroidx/window/layout/w;", "b", "Landroid/content/res/Configuration;", "c", "()Landroid/content/res/Configuration;", "Landroidx/window/layout/v;", "d", "()Landroidx/window/layout/v;", "Ljava/lang/String;", "Landroidx/window/embedding/y0;", "()Landroidx/window/embedding/y0;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.window.layout.w f64678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Configuration f64679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.window.layout.v f64680c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final String f64681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final y0 f64682e;

    public z0(@qd.l androidx.window.layout.w parentWindowMetrics, @qd.l Configuration parentConfiguration, @qd.l androidx.window.layout.v parentWindowLayoutInfo, @qd.l String overlayTag, @qd.l y0 defaultOverlayAttributes) {
        Intrinsics.p(parentWindowMetrics, "parentWindowMetrics");
        Intrinsics.p(parentConfiguration, "parentConfiguration");
        Intrinsics.p(parentWindowLayoutInfo, "parentWindowLayoutInfo");
        Intrinsics.p(overlayTag, "overlayTag");
        Intrinsics.p(defaultOverlayAttributes, "defaultOverlayAttributes");
        this.f64678a = parentWindowMetrics;
        this.f64679b = parentConfiguration;
        this.f64680c = parentWindowLayoutInfo;
        this.f64681d = overlayTag;
        this.f64682e = defaultOverlayAttributes;
    }

    @qd.l
    public final y0 a() {
        return this.f64682e;
    }

    @qd.l
    public final String b() {
        return this.f64681d;
    }

    @qd.l
    public final Configuration c() {
        return this.f64679b;
    }

    @qd.l
    public final androidx.window.layout.v d() {
        return this.f64680c;
    }

    @qd.l
    public final androidx.window.layout.w e() {
        return this.f64678a;
    }

    @qd.l
    public String toString() {
        return z0.class + ":{parentWindowMetrics=" + this.f64678a + "parentConfiguration=" + this.f64679b + "parentWindowLayoutInfo=" + this.f64680c + "overlayTag=" + this.f64681d + "defaultOverlayAttributes=" + this.f64682e;
    }
}