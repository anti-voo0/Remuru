package androidx.graphics.shapes;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FeatureMapping.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0018\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Landroidx/graphics/shapes/u;", "", "", "progress", "Landroidx/graphics/shapes/g;", "feature", "<init>", "(FLandroidx/graphics/shapes/g;)V", "a", "()F", "b", "()Landroidx/graphics/shapes/g;", "c", "(FLandroidx/graphics/shapes/g;)Landroidx/graphics/shapes/u;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "f", "Landroidx/graphics/shapes/g;", "e", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f46533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final g f46534b;

    public u(float f10, @qd.l g feature) {
        Intrinsics.p(feature, "feature");
        this.f46533a = f10;
        this.f46534b = feature;
    }

    public static /* synthetic */ u d(u uVar, float f10, g gVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = uVar.f46533a;
        }
        if ((i10 & 2) != 0) {
            gVar = uVar.f46534b;
        }
        return uVar.c(f10, gVar);
    }

    public final float a() {
        return this.f46533a;
    }

    @qd.l
    public final g b() {
        return this.f46534b;
    }

    @qd.l
    public final u c(float f10, @qd.l g feature) {
        Intrinsics.p(feature, "feature");
        return new u(f10, feature);
    }

    @qd.l
    public final g e() {
        return this.f46534b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return Float.compare(this.f46533a, uVar.f46533a) == 0 && Intrinsics.g(this.f46534b, uVar.f46534b);
    }

    public final float f() {
        return this.f46533a;
    }

    public int hashCode() {
        return this.f46534b.hashCode() + (Float.hashCode(this.f46533a) * 31);
    }

    @qd.l
    public String toString() {
        return "ProgressableFeature(progress=" + this.f46533a + ", feature=" + this.f46534b + ')';
    }
}