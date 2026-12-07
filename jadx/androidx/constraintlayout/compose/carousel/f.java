package androidx.constraintlayout.compose.carousel;

import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CarouselSwipeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\b\u0001\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0096\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/carousel/f;", "T", "", "from", "to", "", "fraction", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;F)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "a", "Ljava/lang/Object;", "b", "()Ljava/lang/Object;", "c", "F", "()F", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class f<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f37804d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f37805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f37806b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f37807c;

    public f(T t10, T t11, float f10) {
        this.f37805a = t10;
        this.f37806b = t11;
        this.f37807c = f10;
    }

    public final float a() {
        return this.f37807c;
    }

    public final T b() {
        return this.f37805a;
    }

    public final T c() {
        return this.f37806b;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Intrinsics.g(this.f37805a, fVar.f37805a) && Intrinsics.g(this.f37806b, fVar.f37806b) && this.f37807c == fVar.f37807c;
    }

    public int hashCode() {
        T t10 = this.f37805a;
        int iHashCode = (t10 != null ? t10.hashCode() : 0) * 31;
        T t11 = this.f37806b;
        return Float.hashCode(this.f37807c) + ((iHashCode + (t11 != null ? t11.hashCode() : 0)) * 31);
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SwipeProgress(from=");
        sb2.append(this.f37805a);
        sb2.append(", to=");
        sb2.append(this.f37806b);
        sb2.append(", fraction=");
        return androidx.compose.animation.e.a(sb2, this.f37807c, ')');
    }
}