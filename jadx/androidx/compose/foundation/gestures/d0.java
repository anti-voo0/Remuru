package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: TransformableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\nJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001e\u0010\n¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/gestures/d0;", "", "", "zoom", "Lo0/g;", "offset", "degrees", "<init>", "(FJFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "a", "()F", "b", "()J", "c", "d", "(FJF)Landroidx/compose/foundation/gestures/d0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "h", "J", "g", "f", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f8383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f8384b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f8385c;

    public /* synthetic */ d0(float f10, long j10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, j10, f11);
    }

    public static d0 e(d0 d0Var, float f10, long j10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = d0Var.f8383a;
        }
        if ((i10 & 2) != 0) {
            j10 = d0Var.f8384b;
        }
        if ((i10 & 4) != 0) {
            f11 = d0Var.f8385c;
        }
        d0Var.getClass();
        return new d0(f10, j10, f11);
    }

    public final float a() {
        return this.f8383a;
    }

    public final long b() {
        return this.f8384b;
    }

    public final float c() {
        return this.f8385c;
    }

    @qd.l
    public final d0 d(float f10, long j10, float f11) {
        return new d0(f10, j10, f11);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return Float.compare(this.f8383a, d0Var.f8383a) == 0 && o0.g.l(this.f8384b, d0Var.f8384b) && Float.compare(this.f8385c, d0Var.f8385c) == 0;
    }

    public final float f() {
        return this.f8385c;
    }

    public final long g() {
        return this.f8384b;
    }

    public final float h() {
        return this.f8383a;
    }

    public int hashCode() {
        return Float.hashCode(this.f8385c) + androidx.compose.foundation.h4.a(this.f8384b, Float.hashCode(this.f8383a) * 31, 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AnimationData(zoom=");
        sb2.append(this.f8383a);
        sb2.append(", offset=");
        sb2.append((Object) o0.g.z(this.f8384b));
        sb2.append(", degrees=");
        return androidx.compose.animation.e.a(sb2, this.f8385c, ')');
    }

    private d0(float f10, long j10, float f11) {
        this.f8383a = f10;
        this.f8384b = j10;
        this.f8385c = f11;
    }
}