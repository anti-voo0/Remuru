package w9;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.u9;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.q;
import androidx.compose.ui.g0;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.unit.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: TabletUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u000f\u0010\u0003\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0002\u001a\u000f\u0010\u0004\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0002\u001a\u001d\u0010\b\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u001d\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000e\u0010\t\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0010\"\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0001\u0010\u0010¨\u0006\u0013"}, d2 = {"", "b", "(Landroidx/compose/runtime/h0;I)Z", "c", "a", "Landroidx/compose/ui/g0;", "", "marginPercentage", "d", "(Landroidx/compose/ui/g0;FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "e", "(Landroidx/compose/runtime/h0;I)F", "maxWidthDp", "f", "", "I", "TABLET_MIN_WIDTH_DP", "SMALL_SCREEN_MAX_WIDTH_DP", "common_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTabletUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabletUtils.kt\ncom/sand/airdroidkid/common/ui/chatui/util/TabletUtilsKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,61:1\n75#2:62\n75#2:63\n75#2:64\n75#2:65\n118#3:66\n118#3:68\n118#3:69\n66#4:67\n*S KotlinDebug\n*F\n+ 1 TabletUtils.kt\ncom/sand/airdroidkid/common/ui/chatui/util/TabletUtilsKt\n*L\n18#1:62\n24#1:63\n30#1:64\n37#1:65\n38#1:66\n50#1:68\n54#1:69\n39#1:67\n*E\n"})
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f119503a = 600;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f119504b = 368;

    @k0(endOffset = 1074, key = -1873375832, startOffset = 923)
    @q
    public static final boolean a(@m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1873375832, i10, -1, "com.sand.airdroidkid.common.ui.chatui.util.isSmallScreen (TabletUtils.kt:28)");
        }
        boolean z10 = ((Configuration) h0Var.f0(AndroidCompositionLocals_androidKt.b())).screenWidthDp <= f119504b;
        if (j0.G()) {
            j0.P();
        }
        return z10;
    }

    @k0(endOffset = 718, key = -59728661, startOffset = 570)
    @q
    public static final boolean b(@m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-59728661, i10, -1, "com.sand.airdroidkid.common.ui.chatui.util.isTablet (TabletUtils.kt:16)");
        }
        boolean z10 = ((Configuration) h0Var.f0(AndroidCompositionLocals_androidKt.b())).smallestScreenWidthDp >= 600;
        if (j0.G()) {
            j0.P();
        }
        return z10;
    }

    @k0(endOffset = 909, key = -1107391158, startOffset = 732)
    @q
    public static final boolean c(@m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-1107391158, i10, -1, "com.sand.airdroidkid.common.ui.chatui.util.isTabletLandscape (TabletUtils.kt:22)");
        }
        Configuration configuration = (Configuration) h0Var.f0(AndroidCompositionLocals_androidKt.b());
        boolean z10 = false;
        if (b(h0Var, 0) && configuration.orientation == 2) {
            z10 = true;
        }
        if (j0.G()) {
            j0.P();
        }
        return z10;
    }

    @k0(endOffset = 1517, key = -920400465, startOffset = 1088)
    @l
    @q
    public static final g0 d(@l g0 g0Var, float f10, @m h0 h0Var, int i10, int i11) {
        g0 g0VarH;
        Intrinsics.p(g0Var, "<this>");
        if ((i11 & 1) != 0) {
            f10 = 0.05f;
        }
        if (j0.G()) {
            j0.Q(-920400465, i10, -1, "com.sand.airdroidkid.common.ui.chatui.util.screenHorizontalMargin (TabletUtils.kt:34)");
        }
        if (b(h0Var, 0)) {
            h0Var.N(-578919395);
            g0VarH = d8.u(u9.h(g0Var, 0.0f, 1, null), ((Configuration) h0Var.f0(AndroidCompositionLocals_androidKt.b())).screenWidthDp * f10, 0.0f, 2, null);
            h0Var.J();
        } else {
            h0Var.N(-578645200);
            h0Var.J();
            g0VarH = u9.h(g0Var, 0.0f, 1, null);
        }
        if (j0.G()) {
            j0.P();
        }
        return g0VarH;
    }

    @k0(endOffset = 1613, key = -504764463, startOffset = 1531)
    @q
    public static final float e(@m h0 h0Var, int i10) {
        float f10;
        if (j0.G()) {
            j0.Q(-504764463, i10, -1, "com.sand.airdroidkid.common.ui.chatui.util.tabletMaxWidth (TabletUtils.kt:48)");
        }
        if (b(h0Var, 0)) {
            f10 = 720;
        } else {
            i.f37235b.getClass();
            f10 = i.f37238e;
        }
        if (j0.G()) {
            j0.P();
        }
        return f10;
    }

    @k0(endOffset = 1793, key = 711007287, startOffset = 1627)
    @l
    @q
    public static final g0 f(@l g0 tabletMaxWidth, float f10, @m h0 h0Var, int i10, int i11) {
        Intrinsics.p(tabletMaxWidth, "$this$tabletMaxWidth");
        if ((i11 & 1) != 0) {
            f10 = 660;
        }
        if (j0.G()) {
            j0.Q(711007287, i10, -1, "com.sand.airdroidkid.common.ui.chatui.util.tabletMaxWidth (TabletUtils.kt:53)");
        }
        if (b(h0Var, 0)) {
            tabletMaxWidth = u9.D(tabletMaxWidth, 0.0f, f10, 1, null);
        }
        if (j0.G()) {
            j0.P();
        }
        return tabletMaxWidth;
    }
}