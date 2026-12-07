package androidx.constraintlayout.compose.carousel;

import androidx.compose.animation.v0;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.ranges.RangesKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: CarouselSwipeable.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0001\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017¨\u0006\u001a"}, d2 = {"Landroidx/constraintlayout/compose/carousel/e;", "", "", "basis", "factorAtMin", "factorAtMax", "<init>", "(FFF)V", "overflow", "a", "(F)F", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "F", "b", "()F", "d", "c", "constraintlayout-compose_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f37800d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f37802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f37803c;

    public e(float f10, float f11, float f12) {
        this.f37801a = f10;
        this.f37802b = f11;
        this.f37803c = f12;
    }

    public final float a(float f10) {
        float f11 = f10 < 0.0f ? this.f37802b : this.f37803c;
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return (this.f37801a / f11) * ((float) Math.sin((RangesKt.H(f10 / this.f37801a, -1.0f, 1.0f) * 3.1415927f) / 2));
    }

    public final float b() {
        return this.f37801a;
    }

    public final float c() {
        return this.f37803c;
    }

    public final float d() {
        return this.f37802b;
    }

    public boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f37801a == eVar.f37801a && this.f37802b == eVar.f37802b && this.f37803c == eVar.f37803c;
    }

    public int hashCode() {
        return Float.hashCode(this.f37803c) + v0.a(this.f37802b, Float.hashCode(this.f37801a) * 31, 31);
    }

    @l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ResistanceConfig(basis=");
        sb2.append(this.f37801a);
        sb2.append(", factorAtMin=");
        sb2.append(this.f37802b);
        sb2.append(", factorAtMax=");
        return androidx.compose.animation.e.a(sb2, this.f37803c, ')');
    }

    public /* synthetic */ e(float f10, float f11, float f12, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, (i10 & 2) != 0 ? 10.0f : f11, (i10 & 4) != 0 ? 10.0f : f12);
    }
}