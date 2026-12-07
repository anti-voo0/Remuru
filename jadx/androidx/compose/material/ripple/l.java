package androidx.compose.material.ripple;

import androidx.compose.animation.v0;
import androidx.compose.runtime.z2;
import kotlin.Metadata;

/* JADX INFO: compiled from: RippleTheme.kt */
/* JADX INFO: loaded from: classes.dex */
@z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, d2 = {"Landroidx/compose/material/ripple/l;", "", "", "draggedAlpha", "focusedAlpha", "hoveredAlpha", "pressedAlpha", "<init>", "(FFFF)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "F", "()F", "b", "c", "d", "material-ripple"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f19124e = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f19125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f19126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f19127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f19128d;

    public l(float f10, float f11, float f12, float f13) {
        this.f19125a = f10;
        this.f19126b = f11;
        this.f19127c = f12;
        this.f19128d = f13;
    }

    public final float a() {
        return this.f19125a;
    }

    public final float b() {
        return this.f19126b;
    }

    public final float c() {
        return this.f19127c;
    }

    public final float d() {
        return this.f19128d;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f19125a == lVar.f19125a && this.f19126b == lVar.f19126b && this.f19127c == lVar.f19127c && this.f19128d == lVar.f19128d;
    }

    public int hashCode() {
        return Float.hashCode(this.f19128d) + v0.a(this.f19127c, v0.a(this.f19126b, Float.hashCode(this.f19125a) * 31, 31), 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("RippleAlpha(draggedAlpha=");
        sb2.append(this.f19125a);
        sb2.append(", focusedAlpha=");
        sb2.append(this.f19126b);
        sb2.append(", hoveredAlpha=");
        sb2.append(this.f19127c);
        sb2.append(", pressedAlpha=");
        return androidx.compose.animation.e.a(sb2, this.f19128d, ')');
    }
}