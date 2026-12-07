package androidx.compose.foundation.shape;

import androidx.compose.ui.platform.k2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: CornerSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00038VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\b¨\u0006 "}, d2 = {"Landroidx/compose/foundation/shape/j;", "Landroidx/compose/foundation/shape/f;", "Landroidx/compose/ui/platform/k2;", "Landroidx/compose/ui/unit/i;", "size", "<init>", "(FLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "()F", "Lo0/n;", "shapeSize", "Landroidx/compose/ui/unit/e;", "density", "", "a", "(JLandroidx/compose/ui/unit/e;)F", "", "toString", "()Ljava/lang/String;", "c", "(F)Landroidx/compose/foundation/shape/j;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "F", "e", "valueOverride", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCornerSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CornerSize.kt\nandroidx/compose/foundation/shape/DpCornerSize\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,118:1\n1#2:119\n*E\n"})
final class j implements f, k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f12858a;

    public /* synthetic */ j(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    private final float b() {
        return this.f12858a;
    }

    public static j d(j jVar, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = jVar.f12858a;
        }
        jVar.getClass();
        return new j(f10);
    }

    @Override // androidx.compose.foundation.shape.f
    public float a(long j10, @qd.l androidx.compose.ui.unit.e eVar) {
        return eVar.va(this.f12858a);
    }

    @qd.l
    public final j c(float f10) {
        return new j(f10);
    }

    public float e() {
        return this.f12858a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j) && androidx.compose.ui.unit.i.l(this.f12858a, ((j) obj).f12858a);
    }

    public int hashCode() {
        return Float.hashCode(this.f12858a);
    }

    @Override // androidx.compose.ui.platform.k2
    public Object o() {
        return androidx.compose.ui.unit.i.d(this.f12858a);
    }

    @qd.l
    public String toString() {
        return "CornerSize(size = " + this.f12858a + ".dp)";
    }

    private j(float f10) {
        this.f12858a = f10;
    }
}