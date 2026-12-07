package androidx.compose.ui.graphics;

import androidx.compose.runtime.a9;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RenderEffect.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "radiusX", "radiusY", "Landroidx/compose/ui/graphics/q5;", "edgeTreatment", "Landroidx/compose/ui/graphics/w1;", "a", "(FFI)Landroidx/compose/ui/graphics/w1;", "offsetX", "offsetY", "Landroidx/compose/ui/graphics/x3;", "c", "(FF)Landroidx/compose/ui/graphics/x3;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRenderEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderEffect.kt\nandroidx/compose/ui/graphics/RenderEffectKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,78:1\n30#2:79\n53#3,3:80\n*S KotlinDebug\n*F\n+ 1 RenderEffect.kt\nandroidx/compose/ui/graphics/RenderEffectKt\n*L\n71#1:79\n71#1:80,3\n*E\n"})
public final class y4 {
    @a9
    @qd.l
    public static final w1 a(float f10, float f11, int i10) {
        return new w1(null, f10, f11, i10, null);
    }

    public static w1 b(float f10, float f11, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            q5.f32866b.getClass();
            i10 = q5.f32867c;
        }
        return a(f10, f11, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @a9
    @qd.l
    public static final x3 c(float f10, float f11) {
        return new x3(null, (((long) Float.floatToRawIntBits(f11)) & 4294967295L) | (Float.floatToRawIntBits(f10) << 32), 0 == true ? 1 : 0);
    }
}