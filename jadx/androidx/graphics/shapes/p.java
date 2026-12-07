package androidx.graphics.shapes;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Cubic.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0011\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroidx/graphics/shapes/p;", "Landroidx/graphics/shapes/d;", "<init>", "()V", "Landroidx/graphics/shapes/s;", "f", "", "ix", "", "A", "(Landroidx/graphics/shapes/s;I)V", "z", "(Landroidx/graphics/shapes/s;)V", "c1", "c2", "", "progress", "y", "(Landroidx/graphics/shapes/d;Landroidx/graphics/shapes/d;F)V", "graphics-shapes_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCubic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cubic.kt\nandroidx/graphics/shapes/MutableCubic\n+ 2 FloatFloatPair.kt\nandroidx/collection/FloatFloatPair\n+ 3 PackingHelpers.jvm.kt\nandroidx/collection/internal/PackingHelpers_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,448:1\n48#2:449\n54#2:451\n22#3:450\n22#3:452\n1#4:453\n*S KotlinDebug\n*F\n+ 1 Cubic.kt\nandroidx/graphics/shapes/MutableCubic\n*L\n433#1:449\n434#1:451\n433#1:450\n434#1:452\n*E\n"})
public final class p extends d {
    public p() {
        super(null, 1, null);
    }

    private final void A(s sVar, int i10) {
        int i11 = i10 + 1;
        long jA = sVar.a(n()[i10], n()[i11]);
        n()[i10] = Float.intBitsToFloat((int) (jA >> 32));
        n()[i11] = Float.intBitsToFloat((int) (jA & 4294967295L));
    }

    public final void y(@qd.l d c12, @qd.l d c22, float f10) {
        Intrinsics.p(c12, "c1");
        Intrinsics.p(c22, "c2");
        for (int i10 = 0; i10 < 8; i10++) {
            n()[i10] = b0.l(c12.n()[i10], c22.n()[i10], f10);
        }
    }

    public final void z(@qd.l s f10) {
        Intrinsics.p(f10, "f");
        A(f10, 0);
        A(f10, 2);
        A(f10, 4);
        A(f10, 6);
    }
}