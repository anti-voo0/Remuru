package androidx.compose.material;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Swipeable.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/material/jl;", "T", "", "from", "to", "", "fraction", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;F)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "c", "F", "()F", "material"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Deprecated(message = "Material's Swipeable has been replaced by Foundation's AnchoredDraggable APIs. Please see developer.android.com for an overview of the changes and a migration guide.")
@ga
public final class jl<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f17858d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f17859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f17860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f17861c;

    public jl(T t10, T t11, float f10) {
        this.f17859a = t10;
        this.f17860b = t11;
        this.f17861c = f10;
    }

    public final float a() {
        return this.f17861c;
    }

    public final T b() {
        return this.f17859a;
    }

    public final T c() {
        return this.f17860b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jl)) {
            return false;
        }
        jl jlVar = (jl) obj;
        return Intrinsics.g(this.f17859a, jlVar.f17859a) && Intrinsics.g(this.f17860b, jlVar.f17860b) && this.f17861c == jlVar.f17861c;
    }

    public int hashCode() {
        T t10 = this.f17859a;
        int iHashCode = (t10 != null ? t10.hashCode() : 0) * 31;
        T t11 = this.f17860b;
        return Float.hashCode(this.f17861c) + ((iHashCode + (t11 != null ? t11.hashCode() : 0)) * 31);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SwipeProgress(from=");
        sb2.append(this.f17859a);
        sb2.append(", to=");
        sb2.append(this.f17860b);
        sb2.append(", fraction=");
        return androidx.compose.animation.e.a(sb2, this.f17861c, ')');
    }
}