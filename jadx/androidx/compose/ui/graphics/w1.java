package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AndroidRenderEffect.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0015¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0096\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Landroidx/compose/ui/graphics/w1;", "Landroidx/compose/ui/graphics/x4;", "renderEffect", "", "radiusX", "radiusY", "Landroidx/compose/ui/graphics/q5;", "edgeTreatment", "<init>", "(Landroidx/compose/ui/graphics/x4;FFILkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroid/graphics/RenderEffect;", "b", "()Landroid/graphics/RenderEffect;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "c", "Landroidx/compose/ui/graphics/x4;", "d", "F", "e", "f", "I", "ui-graphics"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class w1 extends x4 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f33446g = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private final x4 f33447c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f33448d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f33449e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f33450f;

    public /* synthetic */ w1(x4 x4Var, float f10, float f11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(x4Var, f10, f11, i10);
    }

    @Override // androidx.compose.ui.graphics.x4
    @qd.l
    @androidx.annotation.x0(31)
    protected RenderEffect b() {
        return d5.f32390a.a(this.f33447c, this.f33448d, this.f33449e, this.f33450f);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) obj;
        return this.f33448d == w1Var.f33448d && this.f33449e == w1Var.f33449e && this.f33450f == w1Var.f33450f && Intrinsics.g(this.f33447c, w1Var.f33447c);
    }

    public int hashCode() {
        x4 x4Var = this.f33447c;
        return Integer.hashCode(this.f33450f) + androidx.compose.animation.v0.a(this.f33449e, androidx.compose.animation.v0.a(this.f33448d, (x4Var != null ? x4Var.hashCode() : 0) * 31, 31), 31);
    }

    @qd.l
    public String toString() {
        return "BlurEffect(renderEffect=" + this.f33447c + ", radiusX=" + this.f33448d + ", radiusY=" + this.f33449e + ", edgeTreatment=" + ((Object) q5.j(this.f33450f)) + ')';
    }

    private w1(x4 x4Var, float f10, float f11, int i10) {
        super(null);
        this.f33447c = x4Var;
        this.f33448d = f10;
        this.f33449e = f11;
        this.f33450f = i10;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public w1(x4 x4Var, float f10, float f11, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        f11 = (i11 & 4) != 0 ? f10 : f11;
        if ((i11 & 8) != 0) {
            q5.f32866b.getClass();
            i10 = q5.f32867c;
        }
        this(x4Var, f10, f11, i10);
    }
}