package w0;

import android.content.res.Resources;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j6;
import androidx.compose.runtime.q;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.o1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: PrimitiveResources.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0002\u001a\u00020\u00002\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0019\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"", "id", "d", "(ILandroidx/compose/runtime/h0;I)I", "", "c", "(ILandroidx/compose/runtime/h0;I)[I", "", "a", "(ILandroidx/compose/runtime/h0;I)Z", "Landroidx/compose/ui/unit/i;", "b", "(ILandroidx/compose/runtime/h0;I)F", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPrimitiveResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PrimitiveResources.android.kt\nandroidx/compose/ui/res/PrimitiveResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n*L\n1#1,78:1\n75#2:79\n75#2:80\n75#2:81\n75#2:82\n75#2:83\n*S KotlinDebug\n*F\n+ 1 PrimitiveResources.android.kt\nandroidx/compose/ui/res/PrimitiveResources_androidKt\n*L\n38#1:79\n50#1:80\n62#1:81\n74#1:82\n75#1:83\n*E\n"})
public final class f {
    @k0(endOffset = 1830, key = -432394447, startOffset = 1731)
    @j6
    @q
    public static final boolean a(@androidx.annotation.h int i10, @m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(-432394447, i11, -1, "androidx.compose.ui.res.booleanResource (PrimitiveResources.android.kt:60)");
        }
        boolean z10 = ((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g())).getBoolean(i10);
        if (j0.G()) {
            j0.P();
        }
        return z10;
    }

    @k0(endOffset = 2188, key = 804324951, startOffset = 2002)
    @j6
    @q
    public static final float b(@androidx.annotation.q int i10, @m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(804324951, i11, -1, "androidx.compose.ui.res.dimensionResource (PrimitiveResources.android.kt:72)");
        }
        float dimension = ((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g())).getDimension(i10) / ((androidx.compose.ui.unit.e) h0Var.f0(o1.m())).a();
        if (j0.G()) {
            j0.P();
        }
        return dimension;
    }

    @k0(endOffset = 1569, key = -93991766, startOffset = 1462)
    @l
    @j6
    @q
    public static final int[] c(@androidx.annotation.e int i10, @m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(-93991766, i11, -1, "androidx.compose.ui.res.integerArrayResource (PrimitiveResources.android.kt:48)");
        }
        int[] intArray = ((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g())).getIntArray(i10);
        if (j0.G()) {
            j0.P();
        }
        return intArray;
    }

    @k0(endOffset = 1284, key = 916701108, startOffset = 1186)
    @j6
    @q
    public static final int d(@androidx.annotation.h0 int i10, @m h0 h0Var, int i11) {
        if (j0.G()) {
            j0.Q(916701108, i11, -1, "androidx.compose.ui.res.integerResource (PrimitiveResources.android.kt:36)");
        }
        int integer = ((Resources) h0Var.f0(AndroidCompositionLocals_androidKt.g())).getInteger(i10);
        if (j0.G()) {
            j0.P();
        }
        return integer;
    }
}