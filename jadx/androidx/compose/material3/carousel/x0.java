package androidx.compose.material3.carousel;

import androidx.compose.animation.core.r1;
import kotlin.Metadata;

/* JADX INFO: compiled from: Strategy.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001a\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\f\u0010\u001b\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, d2 = {"Landroidx/compose/material3/carousel/x0;", "", "", "fromStepIndex", "toStepIndex", "", "steppedInterpolation", "<init>", "(IIF)V", "a", "()I", "b", "c", "()F", "d", "(IIF)Landroidx/compose/material3/carousel/x0;", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "f", "h", "F", "g", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f21011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21012b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f21013c;

    public x0(int i10, int i11, float f10) {
        this.f21011a = i10;
        this.f21012b = i11;
        this.f21013c = f10;
    }

    public static x0 e(x0 x0Var, int i10, int i11, float f10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = x0Var.f21011a;
        }
        if ((i12 & 2) != 0) {
            i11 = x0Var.f21012b;
        }
        if ((i12 & 4) != 0) {
            f10 = x0Var.f21013c;
        }
        x0Var.getClass();
        return new x0(i10, i11, f10);
    }

    public final int a() {
        return this.f21011a;
    }

    public final int b() {
        return this.f21012b;
    }

    public final float c() {
        return this.f21013c;
    }

    @qd.l
    public final x0 d(int i10, int i11, float f10) {
        return new x0(i10, i11, f10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return this.f21011a == x0Var.f21011a && this.f21012b == x0Var.f21012b && Float.compare(this.f21013c, x0Var.f21013c) == 0;
    }

    public final int f() {
        return this.f21011a;
    }

    public final float g() {
        return this.f21013c;
    }

    public final int h() {
        return this.f21012b;
    }

    public int hashCode() {
        return Float.hashCode(this.f21013c) + r1.a(this.f21012b, Integer.hashCode(this.f21011a) * 31, 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ShiftPointRange(fromStepIndex=");
        sb2.append(this.f21011a);
        sb2.append(", toStepIndex=");
        sb2.append(this.f21012b);
        sb2.append(", steppedInterpolation=");
        return androidx.compose.animation.e.a(sb2, this.f21013c, ')');
    }
}