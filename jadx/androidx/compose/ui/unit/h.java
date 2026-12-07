package androidx.compose.ui.unit;

import androidx.compose.animation.v0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidDensity.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0013\u0010\r\u001a\u00020\f*\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u000b*\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J.\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b$\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006'"}, d2 = {"Landroidx/compose/ui/unit/h;", "Landroidx/compose/ui/unit/e;", "", "density", "fontScale", "Lg1/a;", "converter", "<init>", "(FFLg1/a;)V", "w", "()Lg1/a;", "Landroidx/compose/ui/unit/i;", "Landroidx/compose/ui/unit/a0;", "i0", "(F)J", "H", "(J)F", "i", "()F", "o", "z", "(FFLg1/a;)Landroidx/compose/ui/unit/h;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "F", "b", "s0", "c", "Lg1/a;", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidDensity.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDensity.android.kt\nandroidx/compose/ui/unit/DensityWithConverter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,58:1\n1#2:59\n*E\n"})
final class h implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f37232a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f37233b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final g1.a f37234c;

    public h(float f10, float f11, @qd.l g1.a aVar) {
        this.f37232a = f10;
        this.f37233b = f11;
        this.f37234c = aVar;
    }

    public static h G(h hVar, float f10, float f11, g1.a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = hVar.f37232a;
        }
        if ((i10 & 2) != 0) {
            f11 = hVar.f37233b;
        }
        if ((i10 & 4) != 0) {
            aVar = hVar.f37234c;
        }
        hVar.getClass();
        return new h(f10, f11, aVar);
    }

    private final g1.a w() {
        return this.f37234c;
    }

    @Override // androidx.compose.ui.unit.o
    public float H(long j10) {
        if (androidx.compose.foundation.internal.d.a(c0.f37207b, a0.m(j10))) {
            return this.f37234c.b(a0.n(j10));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // androidx.compose.ui.unit.e
    public float a() {
        return this.f37232a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return Float.compare(this.f37232a, hVar.f37232a) == 0 && Float.compare(this.f37233b, hVar.f37233b) == 0 && Intrinsics.g(this.f37234c, hVar.f37234c);
    }

    public int hashCode() {
        return this.f37234c.hashCode() + v0.a(this.f37233b, Float.hashCode(this.f37232a) * 31, 31);
    }

    public final float i() {
        return this.f37232a;
    }

    @Override // androidx.compose.ui.unit.o
    public long i0(float f10) {
        return b0.v(4294967296L, this.f37234c.a(f10));
    }

    public final float o() {
        return this.f37233b;
    }

    @Override // androidx.compose.ui.unit.o
    public float s0() {
        return this.f37233b;
    }

    @qd.l
    public String toString() {
        return "DensityWithConverter(density=" + this.f37232a + ", fontScale=" + this.f37233b + ", converter=" + this.f37234c + ')';
    }

    @qd.l
    public final h z(float f10, float f11, @qd.l g1.a aVar) {
        return new h(f10, f11, aVar);
    }
}