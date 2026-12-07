package androidx.window.embedding;

import android.content.res.Configuration;
import androidx.annotation.c1;
import androidx.compose.foundation.layout.bc;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SplitAttributesCalculatorParams.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\n8G¢\u0006\f\n\u0004\b\u0014\u0010\u001f\u001a\u0004\b\u0012\u0010 R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u0011¨\u0006#"}, d2 = {"Landroidx/window/embedding/b4;", "", "Landroidx/window/layout/w;", "parentWindowMetrics", "Landroid/content/res/Configuration;", "parentConfiguration", "Landroidx/window/layout/v;", "parentWindowLayoutInfo", "Landroidx/window/embedding/z3;", "defaultSplitAttributes", "", "areDefaultConstraintsSatisfied", "", "splitRuleTag", "<init>", "(Landroidx/window/layout/w;Landroid/content/res/Configuration;Landroidx/window/layout/v;Landroidx/window/embedding/z3;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "a", "Landroidx/window/layout/w;", "e", "()Landroidx/window/layout/w;", "b", "Landroid/content/res/Configuration;", "c", "()Landroid/content/res/Configuration;", "Landroidx/window/layout/v;", "d", "()Landroidx/window/layout/v;", "Landroidx/window/embedding/z3;", "()Landroidx/window/embedding/z3;", "Z", "()Z", "f", "Ljava/lang/String;", "window_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class b4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.window.layout.w f64350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final Configuration f64351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.window.layout.v f64352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final z3 f64353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f64354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    private final String f64355f;

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public b4(@qd.l androidx.window.layout.w parentWindowMetrics, @qd.l Configuration parentConfiguration, @qd.l androidx.window.layout.v parentWindowLayoutInfo, @qd.l z3 defaultSplitAttributes, boolean z10, @qd.m String str) {
        Intrinsics.p(parentWindowMetrics, "parentWindowMetrics");
        Intrinsics.p(parentConfiguration, "parentConfiguration");
        Intrinsics.p(parentWindowLayoutInfo, "parentWindowLayoutInfo");
        Intrinsics.p(defaultSplitAttributes, "defaultSplitAttributes");
        this.f64350a = parentWindowMetrics;
        this.f64351b = parentConfiguration;
        this.f64352c = parentWindowLayoutInfo;
        this.f64353d = defaultSplitAttributes;
        this.f64354e = z10;
        this.f64355f = str;
    }

    @JvmName(name = "areDefaultConstraintsSatisfied")
    public final boolean a() {
        return this.f64354e;
    }

    @qd.l
    public final z3 b() {
        return this.f64353d;
    }

    @qd.l
    public final Configuration c() {
        return this.f64351b;
    }

    @qd.l
    public final androidx.window.layout.v d() {
        return this.f64352c;
    }

    @qd.l
    public final androidx.window.layout.w e() {
        return this.f64350a;
    }

    @qd.m
    public final String f() {
        return this.f64355f;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(b4.class.getSimpleName());
        sb2.append(":{windowMetrics=");
        sb2.append(this.f64350a);
        sb2.append(", configuration=");
        sb2.append(this.f64351b);
        sb2.append(", windowLayoutInfo=");
        sb2.append(this.f64352c);
        sb2.append(", defaultSplitAttributes=");
        sb2.append(this.f64353d);
        sb2.append(", areDefaultConstraintsSatisfied=");
        sb2.append(this.f64354e);
        sb2.append(", tag=");
        return bc.a(sb2, this.f64355f, '}');
    }
}