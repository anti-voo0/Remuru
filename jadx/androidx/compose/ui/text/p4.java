package androidx.compose.ui.text;

import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextMeasurerHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, d2 = {"", "cacheSize", "Landroidx/compose/ui/text/o4;", "a", "(ILandroidx/compose/runtime/h0;II)Landroidx/compose/ui/text/o4;", "I", "DefaultCacheSize", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextMeasurerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextMeasurerHelper.kt\nandroidx/compose/ui/text/TextMeasurerHelperKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,51:1\n75#2:52\n75#2:53\n75#2:54\n1047#3,6:55\n*S KotlinDebug\n*F\n+ 1 TextMeasurerHelper.kt\nandroidx/compose/ui/text/TextMeasurerHelperKt\n*L\n43#1:52\n44#1:53\n45#1:54\n47#1:55,6\n*E\n"})
public final class p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f36905a = 8;

    @androidx.compose.runtime.internal.k0(endOffset = 2262, key = 1538166871, startOffset = 1866)
    @qd.l
    @androidx.compose.runtime.q
    public static final o4 a(int i10, @qd.m androidx.compose.runtime.h0 h0Var, int i11, int i12) {
        boolean z10 = true;
        if ((i12 & 1) != 0) {
            i10 = f36905a;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1538166871, i11, -1, "androidx.compose.ui.text.rememberTextMeasurer (TextMeasurerHelper.kt:41)");
        }
        y.b bVar = (y.b) h0Var.f0(androidx.compose.ui.platform.o1.o());
        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m());
        androidx.compose.ui.unit.x xVar = (androidx.compose.ui.unit.x) h0Var.f0(androidx.compose.ui.platform.o1.u());
        boolean zM = h0Var.M(bVar) | h0Var.M(eVar) | h0Var.T(xVar.ordinal());
        if ((((i11 & 14) ^ 6) <= 4 || !h0Var.T(i10)) && (i11 & 6) != 4) {
            z10 = false;
        }
        boolean z11 = zM | z10;
        Object objR0 = h0Var.r0();
        if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new o4(bVar, eVar, xVar, i10);
            h0Var.h0(objR0);
        }
        o4 o4Var = (o4) objR0;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return o4Var;
    }
}