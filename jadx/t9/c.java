package t9;

import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.s0;
import androidx.compose.material3.q50;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.ui.g0;
import com.amap.api.services.core.AMapException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ItemBlock.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nItemBlock.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ItemBlock.kt\ncom/sand/airdroidkid/common/ui/base/composeUI/components/ComposableSingletons$ItemBlockKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,79:1\n118#2:80\n118#2:81\n118#2:82\n118#2:83\n118#2:84\n118#2:85\n*S KotlinDebug\n*F\n+ 1 ItemBlock.kt\ncom/sand/airdroidkid/common/ui/base/composeUI/components/ComposableSingletons$ItemBlockKt\n*L\n46#1:80\n50#1:81\n54#1:82\n68#1:83\n72#1:84\n76#1:85\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final c f118788a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static Function3<s0, h0, Integer, Unit> f118789b = new androidx.compose.runtime.internal.z(-1720417183, false, new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static Function3<s0, h0, Integer, Unit> f118790c = new androidx.compose.runtime.internal.z(451742554, false, new b());

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = 2323, key = 451742554, startOffset = 1989)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit e(s0 ItemsSection, h0 h0Var, int i10) {
        Intrinsics.p(ItemsSection, "$this$ItemsSection");
        if (h0Var.r((i10 & 17) != 16, i10 & 1)) {
            if (j0.G()) {
                j0.Q(451742554, i10, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ComposableSingletons$ItemBlockKt.lambda$451742554.<anonymous> (ItemBlock.kt:65)");
            }
            g0.a aVar = g0.O;
            float f10 = 16;
            q50.t("Disabled Item 1", d8.s(aVar, f10), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 54, 0, 262140);
            q50.t("Disabled Item 2", d8.s(aVar, f10), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 54, 0, 262140);
            q50.t("Disabled Item 3", d8.s(aVar, f10), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 54, 0, 262140);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @k0(endOffset = AMapException.f71895q3, key = -1720417183, startOffset = 1483)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    public static final Unit f(s0 ItemsSection, h0 h0Var, int i10) {
        Intrinsics.p(ItemsSection, "$this$ItemsSection");
        if (h0Var.r((i10 & 17) != 16, i10 & 1)) {
            if (j0.G()) {
                j0.Q(-1720417183, i10, -1, "com.sand.airdroidkid.common.ui.base.composeUI.components.ComposableSingletons$ItemBlockKt.lambda$-1720417183.<anonymous> (ItemBlock.kt:43)");
            }
            g0.a aVar = g0.O;
            float f10 = 16;
            q50.t("Sample Item 1", d8.s(aVar, f10), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 54, 0, 262140);
            q50.t("Sample Item 2", d8.s(aVar, f10), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 54, 0, 262140);
            q50.t("Sample Item 3", d8.s(aVar, f10), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, h0Var, 54, 0, 262140);
            if (j0.G()) {
                j0.P();
            }
        } else {
            h0Var.E();
        }
        return Unit.f107790a;
    }

    @qd.l
    public final Function3<s0, h0, Integer, Unit> c() {
        return f118789b;
    }

    @qd.l
    public final Function3<s0, h0, Integer, Unit> d() {
        return f118790c;
    }
}