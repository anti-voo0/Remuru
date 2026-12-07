package androidx.compose.foundation.layout;

import kotlin.Metadata;

/* JADX INFO: compiled from: FlowLayout.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007\"\u0004\b\u0016\u0010\u0005¨\u0006\u0017"}, d2 = {"Landroidx/compose/foundation/layout/e4;", "", "", "fillCrossAxisFraction", "<init>", "(F)V", "a", "()F", "b", "(F)Landroidx/compose/foundation/layout/e4;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "d", "e", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class e4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f9906b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private float f9907a;

    public e4(float f10) {
        this.f9907a = f10;
    }

    public static e4 c(e4 e4Var, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = e4Var.f9907a;
        }
        e4Var.getClass();
        return new e4(f10);
    }

    public final float a() {
        return this.f9907a;
    }

    @qd.l
    public final e4 b(float f10) {
        return new e4(f10);
    }

    public final float d() {
        return this.f9907a;
    }

    public final void e(float f10) {
        this.f9907a = f10;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e4) && Float.compare(this.f9907a, ((e4) obj).f9907a) == 0;
    }

    public int hashCode() {
        return Float.hashCode(this.f9907a);
    }

    @qd.l
    public String toString() {
        return androidx.compose.animation.e.a(new StringBuilder("FlowLayoutData(fillCrossAxisFraction="), this.f9907a, ')');
    }
}