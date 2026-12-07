package androidx.graphics.shapes;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PolygonMeasure.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/graphics/shapes/b;", "Landroidx/graphics/shapes/m;", "", "centerX", "centerY", "<init>", "(FF)V", "Landroidx/graphics/shapes/d;", "c", "b", "(Landroidx/graphics/shapes/d;)F", "m", "a", "(Landroidx/graphics/shapes/d;F)F", "F", "e", "()F", "f", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class b implements m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f46490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f46491b;

    public b(float f10, float f11) {
        this.f46490a = f10;
        this.f46491b = f11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(d c10, b this$0, float f10, float f11, float f12) {
        Intrinsics.p(c10, "$c");
        Intrinsics.p(this$0, "this$0");
        long jP = c10.p(f12);
        return Math.abs(b0.m(b0.a(r.j(jP) - this$0.f46490a, r.k(jP) - this$0.f46491b) - f10, b0.j()) - f11);
    }

    @Override // androidx.graphics.shapes.m
    public float a(@qd.l final d c10, final float f10) {
        Intrinsics.p(c10, "c");
        final float fA = b0.a(c10.f() - this.f46490a, c10.g() - this.f46491b);
        return b0.g(0.0f, 1.0f, 1.0E-5f, new i() { // from class: androidx.graphics.shapes.a
            @Override // androidx.graphics.shapes.i
            public final float a(float f11) {
                return b.d(c10, this, fA, f10, f11);
            }
        });
    }

    @Override // androidx.graphics.shapes.m
    public float b(@qd.l d c10) {
        Intrinsics.p(c10, "c");
        float fM = b0.m(b0.a(c10.h() - this.f46490a, c10.i() - this.f46491b) - b0.a(c10.f() - this.f46490a, c10.g() - this.f46491b), b0.j());
        if (fM > b0.j() - 1.0E-4f) {
            return 0.0f;
        }
        return fM;
    }

    public final float e() {
        return this.f46490a;
    }

    public final float f() {
        return this.f46491b;
    }
}