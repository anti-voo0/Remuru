package u;

import androidx.compose.ui.graphics.c1;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.m4;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.l;

/* JADX INFO: compiled from: BorderLogic.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000f\u001a\u00020\r*\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/graphics/d4;", "targetPath", "Lo0/l;", "roundedRect", "", "strokeWidth", "", "fillArea", "d", "(Landroidx/compose/ui/graphics/d4;Lo0/l;FZ)Landroidx/compose/ui/graphics/d4;", "widthPx", "c", "(FLo0/l;)Lo0/l;", "Lo0/a;", "value", "e", "(JF)J", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBorderLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BorderLogic.kt\nandroidx/compose/foundation/border/BorderLogicKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadius\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 6 CornerRadius.kt\nandroidx/compose/ui/geometry/CornerRadiusKt\n*L\n1#1,337:1\n1#2:338\n48#3:339\n53#3:342\n60#4:340\n70#4:343\n53#4,3:345\n23#5:341\n33#6:344\n*S KotlinDebug\n*F\n+ 1 BorderLogic.kt\nandroidx/compose/foundation/border/BorderLogicKt\n*L\n336#1:339\n336#1:342\n336#1:340\n336#1:343\n336#1:345,3\n336#1:341\n336#1:344\n*E\n"})
public final class g {
    public static final /* synthetic */ d4 a(d4 d4Var, l lVar, float f10, boolean z10) {
        d(d4Var, lVar, f10, z10);
        return d4Var;
    }

    private static final l c(float f10, l lVar) {
        return new l(lVar.q() + f10, lVar.s() + f10, lVar.r() - f10, lVar.m() - f10, e(lVar.t(), f10), e(lVar.u(), f10), e(lVar.o(), f10), e(lVar.n(), f10), null);
    }

    private static final d4 d(d4 d4Var, l lVar, float f10, boolean z10) {
        d4Var.reset();
        d4.A(d4Var, lVar, null, 2, null);
        if (!z10) {
            d4 d4VarA = c1.a();
            d4.A(d4VarA, c(f10, lVar), null, 2, null);
            m4.f32758b.getClass();
            d4Var.V(d4Var, d4VarA, m4.f32759c);
        }
        return d4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final long e(long j10, float f10) {
        float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (j10 >> 32)) - f10);
        float fMax2 = Math.max(0.0f, Float.intBitsToFloat((int) (j10 & 4294967295L)) - f10);
        return (((long) Float.floatToRawIntBits(fMax)) << 32) | (((long) Float.floatToRawIntBits(fMax2)) & 4294967295L);
    }
}