package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SelectionHandles.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\f\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\f\u0010\r\"\u001a\u0010\u0012\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u001a\u0010\u0014\u001a\u00020\u000e8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011\" \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, d2 = {"Lo0/g;", "position", "a", "(J)J", "", "isStartHandle", "Landroidx/compose/ui/text/style/k;", "direction", "handlesCrossed", "f", "(ZLandroidx/compose/ui/text/style/k;Z)Z", "areHandlesCrossed", "e", "(Landroidx/compose/ui/text/style/k;Z)Z", "Landroidx/compose/ui/unit/i;", "F", "c", "()F", "HandleWidth", "b", "HandleHeight", "Landroidx/compose/ui/semantics/j0;", "Landroidx/compose/foundation/text/selection/c2;", "Landroidx/compose/ui/semantics/j0;", "d", "()Landroidx/compose/ui/semantics/j0;", "SelectionHandleInfoKey", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSelectionHandles.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/SelectionHandlesKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,164:1\n65#2:165\n69#2:168\n60#3:166\n70#3:169\n53#3,3:171\n23#4:167\n30#5:170\n118#6:174\n118#6:175\n*S KotlinDebug\n*F\n+ 1 SelectionHandles.kt\nandroidx/compose/foundation/text/selection/SelectionHandlesKt\n*L\n99#1:165\n99#1:168\n99#1:166\n99#1:169\n99#1:171,3\n99#1:167\n99#1:170\n36#1:174\n37#1:175\n*E\n"})
public final class d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f15337a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f15338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.semantics.j0<c2> f15339c = new androidx.compose.ui.semantics.j0<>("SelectionHandleInfo", (Function2) null, 2, (DefaultConstructorMarker) (0 == true ? 1 : 0));

    /* JADX WARN: Multi-variable type inference failed */
    static {
        float f10 = 25;
        f15337a = f10;
        f15338b = f10;
    }

    public static final long a(long j10) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j10 & 4294967295L)) - 1.0f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
    }

    public static final float b() {
        return f15338b;
    }

    public static final float c() {
        return f15337a;
    }

    @qd.l
    public static final androidx.compose.ui.semantics.j0<c2> d() {
        return f15339c;
    }

    public static final boolean e(@qd.l androidx.compose.ui.text.style.k kVar, boolean z10) {
        if (kVar != androidx.compose.ui.text.style.k.Ltr || z10) {
            return kVar == androidx.compose.ui.text.style.k.Rtl && z10;
        }
        return true;
    }

    public static final boolean f(boolean z10, @qd.l androidx.compose.ui.text.style.k kVar, boolean z11) {
        return z10 ? e(kVar, z11) : !e(kVar, z11);
    }
}