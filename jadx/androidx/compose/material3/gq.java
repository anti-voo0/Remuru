package androidx.compose.material3;

import androidx.compose.material3.gq;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: NavigationRail.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u001aw\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022 \b\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\u0002\b\b¢\u0006\u0002\b\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0083\u0001\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u00122\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\u0002\b\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0015\u001a\u00020\u00102\u0015\b\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012¢\u0006\u0002\b\b2\b\b\u0002\u0010\u0017\u001a\u00020\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0081\u0001\u0010#\u001a\u00020\u00072\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\u0002\b\b2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\u0002\b\b2\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012¢\u0006\u0002\b\b2\u0013\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012¢\u0006\u0002\b\b2\u0006\u0010\u0017\u001a\u00020\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00122\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020 0\u0012H\u0003¢\u0006\u0004\b#\u0010$\u001a5\u0010-\u001a\u00020,*\u00020%2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010&2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b-\u0010.\u001aM\u00101\u001a\u00020,*\u00020%2\u0006\u0010/\u001a\u00020&2\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\b\u0010)\u001a\u0004\u0018\u00010&2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u00100\u001a\u00020 H\u0002¢\u0006\u0004\b1\u00102\"\u0014\u00106\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b4\u00105\"\u0014\u00108\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b7\u00105\"\u0014\u0010:\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b9\u00105\"\u0014\u0010<\u001a\u0002038\u0002X\u0082T¢\u0006\u0006\n\u0004\b;\u00105\"\u001a\u0010B\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0014\u0010D\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u0010?\"\u001a\u0010G\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010?\u001a\u0004\bF\u0010A\"\u001a\u0010J\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bH\u0010?\u001a\u0004\bI\u0010A\"\u001a\u0010M\u001a\u00020=8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bK\u0010?\u001a\u0004\bL\u0010A\"\u0014\u0010O\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010?\"\u0014\u0010P\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010?\"\u0014\u0010Q\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010?\" \u0010X\u001a\b\u0012\u0004\u0012\u00020S0R8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W¨\u0006[²\u0006\f\u0010Y\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010Z\u001a\u00020\u00028\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/s0;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "header", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "content", "k", "(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "selected", "Lkotlin/Function0;", "onClick", "icon", "enabled", "label", "alwaysShowLabel", "Landroidx/compose/material3/up;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "l", "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/up;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "indicatorRipple", "indicator", "", "alphaAnimationProgress", "sizeAnimationProgress", "p", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/t2;", "iconPlaceable", "indicatorRipplePlaceable", "indicatorPlaceable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "E", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;", "labelPlaceable", "animationProgress", "G", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JZF)Landroidx/compose/ui/layout/g1;", "", "a", "Ljava/lang/String;", "IndicatorRippleLayoutIdTag", "b", "IndicatorLayoutIdTag", "c", "IconLayoutIdTag", "d", "LabelLayoutIdTag", "Landroidx/compose/ui/unit/i;", "e", "F", "D", "()F", "NavigationRailVerticalPadding", "f", "NavigationRailHeaderPadding", "g", "C", "NavigationRailItemWidth", "h", "A", "NavigationRailItemHeight", "i", "B", "NavigationRailItemVerticalPadding", "j", "IndicatorHorizontalPadding", "IndicatorVerticalPaddingWithLabel", "IndicatorVerticalPaddingNoLabel", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material3/iq;", "m", "Landroidx/compose/runtime/g6;", "z", "()Landroidx/compose/runtime/g6;", "LocalNavigationRailOverride", "iconColor", "textColor", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,838:1\n75#2:839\n75#2:879\n1282#3,6:840\n1282#3,6:884\n1282#3,6:890\n1282#3,6:896\n1282#3,6:906\n1282#3,6:980\n70#4,6:846\n77#4:905\n70#4:939\n67#4,9:940\n77#4:979\n70#4:986\n67#4,9:987\n77#4:1026\n79#5,6:852\n86#5,3:867\n89#5,2:876\n93#5:904\n79#5,6:912\n86#5,3:927\n89#5,2:936\n79#5,6:949\n86#5,3:964\n89#5,2:973\n93#5:978\n79#5,6:996\n86#5,3:1011\n89#5,2:1020\n93#5:1025\n93#5:1029\n347#6,9:858\n356#6:878\n357#6,2:902\n347#6,9:918\n356#6:938\n347#6,9:955\n356#6,3:975\n347#6,9:1002\n356#6,3:1022\n357#6,2:1027\n4206#7,6:870\n4206#7,6:930\n4206#7,6:967\n4206#7,6:1014\n30#8:880\n53#9,3:881\n113#10:1030\n113#10:1031\n113#10:1032\n52#11,9:1033\n52#11,9:1042\n52#11,9:1051\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt\n*L\n128#1:839\n278#1:879\n212#1:840,6\n284#1:884,6\n320#1:890,6\n321#1:896,6\n577#1:906,6\n569#1:980,6\n246#1:846,6\n246#1:905\n565#1:939\n565#1:940,9\n565#1:979\n568#1:986\n568#1:987,9\n568#1:1026\n246#1:852,6\n246#1:867,3\n246#1:876,2\n246#1:904\n559#1:912,6\n559#1:927,3\n559#1:936,2\n565#1:949,6\n565#1:964,3\n565#1:973,2\n565#1:978\n568#1:996,6\n568#1:1011,3\n568#1:1020,2\n568#1:1025\n559#1:1029\n246#1:858,9\n246#1:878\n246#1:902,2\n559#1:918,9\n559#1:938\n565#1:955,9\n565#1:975,3\n568#1:1002,9\n568#1:1022,3\n559#1:1027,2\n246#1:870,6\n559#1:930,6\n565#1:967,6\n568#1:1014,6\n281#1:880\n281#1:881,3\n767#1:1030\n773#1:1031\n785#1:1032\n788#1:1033,9\n792#1:1042,9\n796#1:1051,9\n*E\n"})
public final class gq {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f22278e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f22281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f22282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f22283j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f22284k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f22285l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<iq> f22286m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f22274a = "indicatorRipple";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f22275b = "indicator";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f22276c = "icon";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f22277d = "label";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f22279f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f22280g = c0.o1.f67612a.f();

    /* JADX INFO: compiled from: NavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$1$indicator$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,838:1\n1282#2,6:839\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$1$indicator$1\n*L\n309#1:839,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Float> f22287a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ up f22288b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f22289c;

        a(androidx.compose.runtime.d9<Float> d9Var, up upVar, androidx.compose.ui.graphics.j5 j5Var) {
            this.f22287a = d9Var;
            this.f22288b = upVar;
            this.f22289c = j5Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(androidx.compose.runtime.d9 d9Var, androidx.compose.ui.graphics.j3 j3Var) {
            j3Var.setAlpha(((Number) d9Var.getValue()).floatValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2137606782, i10, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:306)");
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "indicator");
            boolean zM = h0Var.M(this.f22287a);
            final androidx.compose.runtime.d9<Float> d9Var = this.f22287a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.fq
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return gq.a.h(d9Var, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.c(androidx.compose.ui.graphics.i3.c(g0VarB, (Function1) objR0), this.f22288b.e(), this.f22289c), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.graphics.j5 f22290a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.z2 f22291b;

        b(androidx.compose.ui.graphics.j5 j5Var, androidx.compose.material3.internal.z2 z2Var) {
            this.f22290a = j5Var;
            this.f22291b = z2Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(455696046, i10, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:298)");
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.a4.e(androidx.compose.ui.draw.l.a(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "indicatorRipple"), this.f22290a), this.f22291b, ht.e(false, 0.0f, 0L, 7, null)), h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$styledIcon$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,838:1\n1282#2,6:839\n70#3:845\n67#3,9:846\n77#3:885\n79#4,6:855\n86#4,3:870\n89#4,2:879\n93#4:884\n347#5,9:861\n356#5,3:881\n4206#6,6:873\n85#7:886\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$styledIcon$1\n*L\n224#1:839,6\n224#1:845\n224#1:846,9\n224#1:885\n224#1:855,6\n224#1:870,3\n224#1:879,2\n224#1:884\n224#1:861,9\n224#1:881,3\n224#1:873,6\n218#1:886\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ up f22292a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f22293b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22294c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> f22295d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22296e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f22297f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22298g;

        /* JADX WARN: Multi-variable type inference failed */
        c(up upVar, boolean z10, boolean z11, androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z12, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f22292a = upVar;
            this.f22293b = z10;
            this.f22294c = z11;
            this.f22295d = z0Var;
            this.f22296e = function2;
            this.f22297f = z12;
            this.f22298g = function22;
        }

        public static Unit d(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        private static final long h(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
            return d9Var.getValue().M();
        }

        private static final Unit i(androidx.compose.ui.semantics.k0 k0Var) {
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            androidx.compose.ui.g0 g0VarC;
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(206057749, i10, -1, "androidx.compose.material3.NavigationRailItem.<anonymous> (NavigationRail.kt:216)");
            }
            androidx.compose.runtime.d9 d9VarC = androidx.compose.animation.i2.c(this.f22292a.k(this.f22293b, this.f22294c), this.f22295d, null, null, h0Var, 0, 12);
            if (this.f22296e == null || !(this.f22297f || this.f22293b)) {
                h0Var.N(453016797);
                h0Var.J();
                g0VarC = androidx.compose.ui.g0.O;
            } else {
                h0Var.N(453015884);
                g0.a aVar = androidx.compose.ui.g0.O;
                Object objR0 = h0Var.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new hq();
                    h0Var.h0(objR0);
                }
                g0VarC = androidx.compose.ui.semantics.y.c(aVar, (Function1) objR0);
                h0Var.J();
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f22298g;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar2.g());
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(h(d9VarC))), function2, h0Var, androidx.compose.runtime.h6.f30453i);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$styledLabel$1$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,838:1\n85#2:839\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItem$styledLabel$1$1\n*L\n234#1:839\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ up f22299a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f22300b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22301c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> f22302d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22303e;

        /* JADX WARN: Multi-variable type inference failed */
        d(up upVar, boolean z10, boolean z11, androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f22299a = upVar;
            this.f22300b = z10;
            this.f22301c = z11;
            this.f22302d = z0Var;
            this.f22303e = function2;
        }

        private static final long e(androidx.compose.runtime.d9<androidx.compose.ui.graphics.h2> d9Var) {
            return d9Var.getValue().M();
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2056532825, i10, -1, "androidx.compose.material3.NavigationRailItem.<anonymous>.<anonymous> (NavigationRail.kt:231)");
            }
            androidx.compose.material3.internal.k3.b(e(androidx.compose.animation.i2.c(this.f22299a.l(this.f22300b, this.f22301c), this.f22302d, null, null, h0Var, 0, 12)), ma0.e(c0.s1.f67873a.d(), h0Var, 6), this.f22303e, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: NavigationRail.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItemLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,838:1\n563#2,2:839\n34#2,6:841\n565#2:847\n563#2,2:850\n34#2,6:852\n565#2:858\n117#2,2:859\n34#2,6:861\n119#2:867\n563#2,2:868\n34#2,6:870\n565#2:876\n68#3:848\n68#3:849\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt$NavigationRailItemLayout$1$1\n*L\n583#1:839,2\n583#1:841,6\n583#1:847\n597#1:850,2\n597#1:852,6\n597#1:858\n601#1:859,2\n601#1:861,6\n601#1:867\n608#1:868,2\n608#1:870,6\n608#1:876\n585#1:848\n593#1:849\n*E\n"})
    static final class e implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f22304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f22305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f22306c;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function0<Float> function0, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10) {
            this.f22304a = function0;
            this.f22305b = function2;
            this.f22306c = z10;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            androidx.compose.ui.layout.e1 e1Var;
            androidx.compose.ui.layout.t2 t2VarZ0;
            androidx.compose.ui.layout.h1 h1Var2 = h1Var;
            float fFloatValue = this.f22304a.invoke().floatValue();
            float f10 = fFloatValue < 0.0f ? 0.0f : fFloatValue;
            long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                androidx.compose.ui.layout.e1 e1Var2 = list.get(i10);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "icon")) {
                    androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(jD);
                    float f11 = 2;
                    int iF8 = h1Var2.f8(gq.f22283j * f11) + t2VarZ02.w1();
                    int iL0 = MathKt.L0(iF8 * f10);
                    int iF82 = h1Var2.f8((this.f22305b == null ? gq.f22285l : gq.f22284k) * f11) + t2VarZ02.t1();
                    List<? extends androidx.compose.ui.layout.e1> list2 = list;
                    int size2 = list2.size();
                    for (int i11 = 0; i11 < size2; i11++) {
                        androidx.compose.ui.layout.e1 e1Var3 = list.get(i11);
                        if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var3), "indicatorRipple")) {
                            androidx.compose.ui.layout.t2 t2VarZ03 = e1Var3.Z0(androidx.compose.ui.unit.c.f37204b.c(iF8, iF82));
                            int size3 = list2.size();
                            int i12 = 0;
                            while (true) {
                                if (i12 >= size3) {
                                    e1Var = null;
                                    break;
                                }
                                e1Var = list.get(i12);
                                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var), "indicator")) {
                                    break;
                                }
                                i12++;
                            }
                            androidx.compose.ui.layout.e1 e1Var4 = e1Var;
                            androidx.compose.ui.layout.t2 t2VarZ04 = e1Var4 != null ? e1Var4.Z0(androidx.compose.ui.unit.c.f37204b.c(iL0, iF82)) : null;
                            if (this.f22305b != null) {
                                int size4 = list2.size();
                                for (int i13 = 0; i13 < size4; i13++) {
                                    androidx.compose.ui.layout.e1 e1Var5 = list.get(i13);
                                    if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var5), "label")) {
                                        t2VarZ0 = e1Var5.Z0(jD);
                                    }
                                }
                                throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                            }
                            t2VarZ0 = null;
                            if (this.f22305b == null) {
                                return gq.E(h1Var, t2VarZ02, t2VarZ03, t2VarZ04, j10);
                            }
                            Intrinsics.m(t2VarZ0);
                            return gq.G(h1Var, t2VarZ0, t2VarZ02, t2VarZ03, t2VarZ04, j10, this.f22306c, f10);
                        }
                    }
                    throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
                }
                i10++;
                h1Var2 = h1Var;
            }
            throw androidx.compose.material.s2.a("Collection contains no element matching the predicate.");
        }
    }

    static {
        float f10 = 4;
        f22278e = f10;
        c0.s1 s1Var = c0.s1.f67873a;
        f22281h = s1Var.b();
        f22282i = f10;
        float fB = s1Var.b();
        c0.n1 n1Var = c0.n1.f67561a;
        float f11 = 2;
        f22283j = (fB - n1Var.i()) / f11;
        f22284k = (s1Var.a() - n1Var.i()) / f11;
        f22285l = (s1Var.b() - n1Var.i()) / f11;
        f22286m = androidx.compose.runtime.y0.l(null, new aq(), 1, null);
    }

    public static final float A() {
        return f22281h;
    }

    public static final float B() {
        return f22282i;
    }

    public static final float C() {
        return f22280g;
    }

    public static final float D() {
        return f22278e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 E(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, long j10) {
        final int i10 = androidx.compose.ui.unit.d.i(j10, Math.max(t2Var.w1(), Math.max(t2Var2.w1(), t2Var3 != null ? t2Var3.w1() : 0)));
        final int iH = androidx.compose.ui.unit.d.h(j10, h1Var.f8(f22281h));
        final int iA = androidx.compose.material.o3.a(t2Var, i10, 2);
        final int iA2 = androidx.compose.material.p3.a(t2Var, iH, 2);
        final int iA3 = androidx.compose.material.o3.a(t2Var2, i10, 2);
        final int iA4 = androidx.compose.material.p3.a(t2Var2, iH, 2);
        return androidx.compose.ui.layout.h1.h8(h1Var, i10, iH, null, new Function1() { // from class: androidx.compose.material3.bq
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gq.F(t2Var3, t2Var, iA, iA2, t2Var2, iA3, iA4, i10, iH, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, int i10, int i11, androidx.compose.ui.layout.t2 t2Var3, int i12, int i13, int i14, int i15, t2.a aVar) {
        if (t2Var != null) {
            t2.a.e0(aVar, t2Var, androidx.compose.material.o3.a(t2Var, i14, 2), androidx.compose.material.p3.a(t2Var, i15, 2), 0.0f, 4, null);
        }
        t2.a.e0(aVar, t2Var2, i10, i11, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var3, i12, i13, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 G(final androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, final androidx.compose.ui.layout.t2 t2Var4, long j10, final boolean z10, final float f10) {
        float fT1 = t2Var2.t1();
        float f11 = f22284k;
        float fVa = h1Var.va(f11) + fT1;
        float f12 = f22282i;
        float fVa2 = h1Var.va(f12) + fVa + t2Var.t1();
        float f13 = 2;
        float fQ = (androidx.compose.ui.unit.c.q(j10) - fVa2) / f13;
        float fVa3 = h1Var.va(f11);
        final float f14 = fQ < fVa3 ? fVa3 : fQ;
        float f15 = (f14 * f13) + fVa2;
        final float fT12 = (1 - f10) * ((z10 ? f14 : (f15 - t2Var2.t1()) / f13) - f14);
        final float fVa4 = h1Var.va(f12) + h1Var.va(f11) + t2Var2.t1() + f14;
        final int i10 = androidx.compose.ui.unit.d.i(j10, Math.max(t2Var2.w1(), Math.max(t2Var.w1(), t2Var4 != null ? t2Var4.w1() : 0)));
        final int iA = androidx.compose.material.o3.a(t2Var, i10, 2);
        final int iA2 = androidx.compose.material.o3.a(t2Var2, i10, 2);
        final int iA3 = androidx.compose.material.o3.a(t2Var3, i10, 2);
        final float fVa5 = f14 - h1Var.va(f11);
        return androidx.compose.ui.layout.h1.h8(h1Var, i10, MathKt.L0(f15), null, new Function1() { // from class: androidx.compose.material3.wp
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return gq.H(t2Var4, z10, f10, t2Var, iA, fVa4, fT12, t2Var2, iA2, f14, t2Var3, iA3, fVa5, i10, h1Var, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(androidx.compose.ui.layout.t2 t2Var, boolean z10, float f10, androidx.compose.ui.layout.t2 t2Var2, int i10, float f11, float f12, androidx.compose.ui.layout.t2 t2Var3, int i11, float f13, androidx.compose.ui.layout.t2 t2Var4, int i12, float f14, int i13, androidx.compose.ui.layout.h1 h1Var, t2.a aVar) {
        if (t2Var != null) {
            t2.a.e0(aVar, t2Var, androidx.compose.material.o3.a(t2Var, i13, 2), MathKt.L0((f13 - h1Var.va(f22284k)) + f12), 0.0f, 4, null);
        }
        if (z10 || f10 != 0.0f) {
            t2.a.e0(aVar, t2Var2, i10, MathKt.L0(f11 + f12), 0.0f, 4, null);
        }
        t2.a.e0(aVar, t2Var3, i11, MathKt.L0(f13 + f12), 0.0f, 4, null);
        t2.a.e0(aVar, t2Var4, i12, MathKt.L0(f14 + f12), 0.0f, 4, null);
        return Unit.f107790a;
    }

    public static iq d() {
        return gc.f22204a;
    }

    private static final iq j() {
        return gc.f22204a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00c6  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jA;
        long jG;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        androidx.compose.foundation.layout.qa qaVar2;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35;
        final androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.layout.qa qaVarB;
        long j14;
        long j15;
        Function3<? super androidx.compose.foundation.layout.s0, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function36;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(331386280);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                jA = j10;
                int i14 = h0VarA0.U(jA) ? 32 : 16;
                i12 |= i14;
            } else {
                jA = j10;
            }
            i12 |= i14;
        } else {
            jA = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                jG = j11;
                int i15 = h0VarA0.U(jG) ? 256 : 128;
                i12 |= i15;
            } else {
                jG = j11;
            }
            i12 |= i15;
        } else {
            jG = j11;
        }
        int i16 = i11 & 8;
        if (i16 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                function33 = function3;
                i12 |= h0VarA0.t0(function33) ? 2048 : 1024;
            }
            if ((i10 & 24576) != 0) {
                if ((i11 & 16) == 0) {
                    qaVar2 = qaVar;
                    int i17 = h0VarA0.M(qaVar2) ? 16384 : 8192;
                    i12 |= i17;
                } else {
                    qaVar2 = qaVar;
                }
                i12 |= i17;
            } else {
                qaVar2 = qaVar;
            }
            if ((i11 & 32) != 0) {
                if ((i10 & n.c.f61245m) == 0) {
                    function34 = function32;
                    i12 |= h0VarA0.t0(function34) ? 131072 : 65536;
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 2) != 0) {
                            jA = tp.f27627a.a(h0VarA0, 6);
                            i12 &= -113;
                        }
                        if ((i11 & 4) != 0) {
                            jG = r6.g(jA, h0VarA0, (i12 >> 3) & 14);
                            i12 &= -897;
                        }
                        if (i16 != 0) {
                            function33 = null;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            g0Var3 = g0Var4;
                            qaVarB = tp.f27627a.b(h0VarA0, 6);
                            j14 = jA;
                            j15 = jG;
                            function36 = function33;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(331386280, i12, -1, "androidx.compose.material3.NavigationRail (NavigationRail.kt:126)");
                            }
                            ((iq) h0VarA0.f0(f22286m)).a(new jq(g0Var3, j14, j15, function36, qaVarB, function34, null), h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j12 = j14;
                            j13 = j15;
                            function35 = function36;
                            qaVar3 = qaVarB;
                        } else {
                            g0Var3 = g0Var4;
                        }
                    } else {
                        h0VarA0.E();
                        if ((i11 & 2) != 0) {
                            i12 &= -113;
                        }
                        if ((i11 & 4) != 0) {
                            i12 &= -897;
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                        }
                        g0Var3 = g0Var2;
                    }
                    j14 = jA;
                    j15 = jG;
                    function36 = function33;
                    qaVarB = qaVar2;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    ((iq) h0VarA0.f0(f22286m)).a(new jq(g0Var3, j14, j15, function36, qaVarB, function34, null), h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    j12 = j14;
                    j13 = j15;
                    function35 = function36;
                    qaVar3 = qaVarB;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    j12 = jA;
                    j13 = jG;
                    function35 = function33;
                    qaVar3 = qaVar2;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    final androidx.compose.ui.g0 g0Var5 = g0Var3;
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.cq
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return gq.s(g0Var5, j12, j13, function35, qaVar3, function32, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= n.c.f61245m;
            function34 = function32;
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        function33 = function3;
        if ((i10 & 24576) != 0) {
        }
        if ((i11 & 32) != 0) {
        }
        function34 = function32;
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x03d0  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:194:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, boolean z12, @qd.m up upVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function0<Unit> function02;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i15;
        boolean z14;
        char c10;
        int i16;
        int i17;
        final androidx.compose.foundation.interaction.j jVar2;
        final boolean z15;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z16;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        final up upVar2;
        androidx.compose.runtime.o7 o7VarC0;
        up upVarA;
        androidx.compose.foundation.interaction.j jVar3;
        up upVar3;
        boolean z17;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        androidx.compose.foundation.interaction.j jVar4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        androidx.compose.runtime.internal.g gVar;
        androidx.compose.ui.graphics.j5 j5VarI;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1620317701);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.P(z10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.t0(function02) ? 32 : 16;
            }
        }
        if ((i11 & 4) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function23) ? 256 : 128;
            }
        }
        int i18 = i11 & 8;
        if (i18 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    z13 = z11;
                    i12 |= h0VarA0.P(z13) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        function24 = function22;
                        i12 |= h0VarA0.t0(function24) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                        z14 = z12;
                    } else {
                        z14 = z12;
                        if ((i10 & 1572864) == 0) {
                            c10 = StringUtil.SPACE;
                            i12 |= h0VarA0.P(z14) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            i12 |= ((i11 & 128) == 0 && h0VarA0.M(upVar)) ? 8388608 : 4194304;
                        }
                        i16 = i11 & 256;
                        if (i16 == 0) {
                            if ((i10 & 100663296) == 0) {
                                i17 = i16;
                                i12 |= h0VarA0.M(jVar) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                                h0VarA0.E();
                                jVar2 = jVar;
                                z15 = z13;
                                h0Var2 = h0VarA0;
                                z16 = z14;
                                function25 = function24;
                                upVar2 = upVar;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    if (i18 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i13 != 0) {
                                        z13 = true;
                                    }
                                    if (i14 != 0) {
                                        function24 = null;
                                    }
                                    if (i15 != 0) {
                                        z14 = true;
                                    }
                                    if ((i11 & 128) != 0) {
                                        upVarA = vp.f28259a.a(h0VarA0, 6);
                                        i12 &= -29360129;
                                    } else {
                                        upVarA = upVar;
                                    }
                                    if (i17 != 0) {
                                        upVar3 = upVarA;
                                        z17 = z13;
                                        jVar3 = null;
                                        boolean z18 = z14;
                                        function26 = function24;
                                        int i19 = i12;
                                        androidx.compose.ui.g0 g0Var3 = g0Var2;
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(-1620317701, i19, -1, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)");
                                        }
                                        if (jVar3 != null) {
                                            h0VarA0.N(253288608);
                                            Object objR0 = h0VarA0.r0();
                                            if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                objR0 = androidx.compose.foundation.interaction.i.a();
                                                h0VarA0.h0(objR0);
                                            }
                                            h0VarA0.J();
                                            jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                                        } else {
                                            h0VarA0.N(1947832599);
                                            h0VarA0.J();
                                            jVar4 = jVar3;
                                        }
                                        c0.h1 h1Var = c0.h1.DefaultEffects;
                                        androidx.compose.animation.core.z0 z0VarB = jm.b(h1Var, h0VarA0, 6);
                                        androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(206057749, true, new c(upVar3, z10, z17, z0VarB, function26, z18, function23), h0VarA0, 54);
                                        if (function26 != null) {
                                            h0VarA0.N(254215848);
                                            h0VarA0.J();
                                            function27 = function26;
                                            gVar = null;
                                        } else {
                                            h0VarA0.N(254215849);
                                            function27 = function26;
                                            androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(-2056532825, true, new d(upVar3, z10, z17, z0VarB, function26), h0VarA0, 54);
                                            h0VarA0.J();
                                            gVar = gVarE2;
                                        }
                                        androidx.compose.ui.semantics.n.f35988b.getClass();
                                        boolean z19 = z17;
                                        androidx.compose.foundation.interaction.j jVar5 = jVar4;
                                        androidx.compose.ui.g0 g0VarD = androidx.compose.foundation.layout.u9.D(androidx.compose.foundation.layout.u9.b(androidx.compose.foundation.selection.e.b(g0Var3, z10, jVar5, null, z19, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), function02), 0.0f, f22281h, 1, null), f22280g, 0.0f, 2, null);
                                        androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), true);
                                        int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                                        androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                                        androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarD);
                                        g.a aVar = androidx.compose.ui.node.g.S;
                                        Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                                        if (h0VarA0.b0() != null) {
                                            androidx.compose.runtime.a0.r();
                                            throw null;
                                        }
                                        h0VarA0.A();
                                        if (h0VarA0.Y()) {
                                            h0VarA0.z0(function0B);
                                        } else {
                                            h0VarA0.v();
                                        }
                                        Function2 function2A = androidx.compose.material.n.a(aVar, h0VarA0, f1VarK, h0VarA0, z0VarU);
                                        if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                                            androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                                        }
                                        androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                                        up upVar4 = upVar3;
                                        final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, jm.b(h1Var, h0VarA0, 6), 0.0f, null, null, h0VarA0, 0, 28);
                                        final androidx.compose.runtime.d9 d9VarF2 = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, jm.b(c0.h1.FastSpatial, h0VarA0, 6), 0.0f, null, null, h0VarA0, 0, 28);
                                        androidx.compose.ui.unit.e eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m());
                                        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((eVar.f8(r4) - eVar.f8(c0.s1.f67873a.b())) / 2)) << c10) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L);
                                        Unit unit = Unit.f107790a;
                                        boolean zM = h0VarA0.M(jVar5) | h0VarA0.U(jFloatToRawIntBits);
                                        Object objR02 = h0VarA0.r0();
                                        if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR02 = new androidx.compose.material3.internal.z2(jVar5, jFloatToRawIntBits, null);
                                            h0VarA0.h0(objR02);
                                        }
                                        androidx.compose.material3.internal.z2 z2Var = (androidx.compose.material3.internal.z2) objR02;
                                        if (function27 != null) {
                                            h0VarA0.N(-1825624334);
                                            j5VarI = dx.i(c0.n1.f67561a.c(), h0VarA0, 6);
                                            h0VarA0.J();
                                        } else {
                                            h0VarA0.N(-1825528978);
                                            j5VarI = dx.i(c0.j2.CornerFull, h0VarA0, 6);
                                            h0VarA0.J();
                                        }
                                        androidx.compose.runtime.internal.g gVarE3 = androidx.compose.runtime.internal.a0.e(455696046, true, new b(j5VarI, z2Var), h0VarA0, 54);
                                        androidx.compose.runtime.internal.g gVarE4 = androidx.compose.runtime.internal.a0.e(2137606782, true, new a(d9VarF, upVar4, j5VarI), h0VarA0, 54);
                                        boolean zM2 = h0VarA0.M(d9VarF);
                                        Object objR03 = h0VarA0.r0();
                                        if (zM2 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR03 = new Function0() { // from class: androidx.compose.material3.xp
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Float.valueOf(gq.m(d9VarF));
                                                }
                                            };
                                            h0VarA0.h0(objR03);
                                        }
                                        Function0 function03 = (Function0) objR03;
                                        boolean zM3 = h0VarA0.M(d9VarF2);
                                        Object objR04 = h0VarA0.r0();
                                        if (zM3 || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR04 = new Function0() { // from class: androidx.compose.material3.yp
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Float.valueOf(gq.n(d9VarF2));
                                                }
                                            };
                                            h0VarA0.h0(objR04);
                                        }
                                        p(gVarE3, gVarE4, gVarE, gVar, z18, function03, (Function0) objR04, h0VarA0, (57344 & (i19 >> 6)) | 438);
                                        h0VarA0.y();
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        upVar2 = upVar4;
                                        h0Var2 = h0VarA0;
                                        z16 = z18;
                                        z15 = z19;
                                        g0Var2 = g0Var3;
                                        jVar2 = jVar3;
                                        function25 = function27;
                                    } else {
                                        jVar3 = jVar;
                                        upVar3 = upVarA;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 128) != 0) {
                                        i12 &= -29360129;
                                    }
                                    upVar3 = upVar;
                                    jVar3 = jVar;
                                }
                                z17 = z13;
                                boolean z182 = z14;
                                function26 = function24;
                                int i192 = i12;
                                androidx.compose.ui.g0 g0Var32 = g0Var2;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                if (jVar3 != null) {
                                }
                                c0.h1 h1Var2 = c0.h1.DefaultEffects;
                                androidx.compose.animation.core.z0 z0VarB2 = jm.b(h1Var2, h0VarA0, 6);
                                androidx.compose.runtime.internal.g gVarE5 = androidx.compose.runtime.internal.a0.e(206057749, true, new c(upVar3, z10, z17, z0VarB2, function26, z182, function23), h0VarA0, 54);
                                if (function26 != null) {
                                }
                                androidx.compose.ui.semantics.n.f35988b.getClass();
                                boolean z192 = z17;
                                androidx.compose.foundation.interaction.j jVar52 = jVar4;
                                androidx.compose.ui.g0 g0VarD2 = androidx.compose.foundation.layout.u9.D(androidx.compose.foundation.layout.u9.b(androidx.compose.foundation.selection.e.b(g0Var32, z10, jVar52, null, z192, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), function02), 0.0f, f22281h, 1, null), f22280g, 0.0f, 2, null);
                                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), true);
                                int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                                androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
                                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarD2);
                                g.a aVar2 = androidx.compose.ui.node.g.S;
                                Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
                                if (h0VarA0.b0() != null) {
                                }
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.zp
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return gq.o(z10, function0, function2, g0Var2, z15, function25, z16, upVar2, jVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 100663296;
                        i17 = i16;
                        if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    c10 = StringUtil.SPACE;
                    if ((i10 & 12582912) == 0) {
                    }
                    i16 = i11 & 256;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function24 = function22;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                c10 = StringUtil.SPACE;
                if ((i10 & 12582912) == 0) {
                }
                i16 = i11 & 256;
                if (i16 == 0) {
                }
                i17 = i16;
                if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            z13 = z11;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            function24 = function22;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            c10 = StringUtil.SPACE;
            if ((i10 & 12582912) == 0) {
            }
            i16 = i11 & 256;
            if (i16 == 0) {
            }
            i17 = i16;
            if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        z13 = z11;
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        function24 = function22;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        c10 = StringUtil.SPACE;
        if ((i10 & 12582912) == 0) {
        }
        i16 = i11 & 256;
        if (i16 == 0) {
        }
        i17 = i16;
        if (h0VarA0.r((i12 & 38347923) == 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float m(androidx.compose.runtime.d9 d9Var) {
        return ((Number) d9Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float n(androidx.compose.runtime.d9 d9Var) {
        return ((Number) d9Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(boolean z10, Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function22, boolean z12, up upVar, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(z10, function0, function2, g0Var, z11, function22, z12, upVar, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void p(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final boolean z10, final Function0<Float> function0, final Function0<Float> function02, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-759267492);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function22) ? 32 : 16;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            i11 |= h0VarA0.t0(function23) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= h0VarA0.t0(function24) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= h0VarA0.P(z10) ? 16384 : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= h0VarA0.t0(function0) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= h0VarA0.t0(function02) ? 1048576 : 524288;
        }
        if (h0VarA0.r((599187 & i11) != 599186, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-759267492, i11, -1, "androidx.compose.material3.NavigationRailItemLayout (NavigationRail.kt:557)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarJ = k2.j(aVar);
            int i12 = 57344 & i11;
            boolean z11 = ((i11 & 7168) == 2048) | ((3670016 & i11) == 1048576) | (i12 == 16384);
            Object objR0 = h0VarA0.r0();
            if (z11 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new e(function02, function24, z10);
                h0VarA0.h0(objR0);
            }
            androidx.compose.ui.layout.f1 f1Var = (androidx.compose.ui.layout.f1) objR0;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarJ);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1Var, h0VarA0, z0VarU);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
            function2.invoke(h0VarA0, Integer.valueOf(i11 & 14));
            function22.invoke(h0VarA0, Integer.valueOf((i11 >> 3) & 14));
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar, "icon");
            e.a aVar3 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarB);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar2.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B2);
            } else {
                h0VarA0.v();
            }
            Function2 function2A2 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A2);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar2.g());
            function23.invoke(h0VarA0, Integer.valueOf((i11 >> 6) & 14));
            h0VarA0.y();
            if (function24 != null) {
                h0VarA0.N(773116085);
                androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar, "label");
                boolean z12 = (i12 == 16384) | ((458752 & i11) == 131072);
                Object objR02 = h0VarA0.r0();
                if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new Function1() { // from class: androidx.compose.material3.dq
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return gq.q(z10, function0, (androidx.compose.ui.graphics.j3) obj);
                        }
                    };
                    h0VarA0.h0(objR02);
                }
                androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(g0VarB2, (Function1) objR02);
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar3.C(), false);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarC);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar2.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B3);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A3 = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK2, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A3);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar2.g());
                androidx.compose.foundation.text.contextmenu.internal.s0.a((i11 >> 9) & 14, function24, h0VarA0);
            } else {
                h0VarA0.N(773387087);
                h0VarA0.J();
            }
            h0VarA0.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.eq
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return gq.r(function2, function22, function23, function24, z10, function0, function02, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(boolean z10, Function0 function0, androidx.compose.ui.graphics.j3 j3Var) {
        j3Var.setAlpha(z10 ? 1.0f : ((Number) function0.invoke()).floatValue());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z10, Function0 function0, Function0 function02, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        p(function2, function22, function23, function24, z10, function0, function02, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.ui.g0 g0Var, long j10, long j11, Function3 function3, androidx.compose.foundation.layout.qa qaVar, Function3 function32, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k(g0Var, j10, j11, function3, qaVar, function32, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<iq> z() {
        return f22286m;
    }
}