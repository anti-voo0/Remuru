package androidx.compose.material3;

import androidx.compose.material3.an;
import androidx.compose.runtime.h0;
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

/* JADX INFO: compiled from: NavigationBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\u001a_\u0010\u000f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f¢\u0006\u0002\b\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0087\u0001\u0010\u001d\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00132\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u00112\u0015\b\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013¢\u0006\u0002\b\f2\b\b\u0002\u0010\u0018\u001a\u00020\u00112\b\b\u0002\u0010\u001a\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0081\u0001\u0010$\u001a\u00020\u000b2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\f2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\f2\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013¢\u0006\u0002\b\f2\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013¢\u0006\u0002\b\f2\u0006\u0010\u0018\u001a\u00020\u00112\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u00132\f\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u0013H\u0003¢\u0006\u0004\b$\u0010%\u001a5\u0010.\u001a\u00020-*\u00020&2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010'2\u0006\u0010,\u001a\u00020+H\u0002¢\u0006\u0004\b.\u0010/\u001aM\u00102\u001a\u00020-*\u00020&2\u0006\u00100\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010'2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00101\u001a\u00020!H\u0002¢\u0006\u0004\b2\u00103\"\u0014\u00107\u001a\u0002048\u0002X\u0082T¢\u0006\u0006\n\u0004\b5\u00106\"\u0014\u00109\u001a\u0002048\u0002X\u0082T¢\u0006\u0006\n\u0004\b8\u00106\"\u0014\u0010;\u001a\u0002048\u0002X\u0082T¢\u0006\u0006\n\u0004\b:\u00106\"\u0014\u0010=\u001a\u0002048\u0002X\u0082T¢\u0006\u0006\n\u0004\b<\u00106\"\u0014\u0010@\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?\"\u001a\u0010D\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bA\u0010?\u001a\u0004\bB\u0010C\"\u001a\u0010G\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bE\u0010?\u001a\u0004\bF\u0010C\"\u0014\u0010I\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010?\"\u001a\u0010L\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bJ\u0010?\u001a\u0004\bK\u0010C\"\u0014\u0010N\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010?\"\u001a\u0010P\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bO\u0010?\u001a\u0004\b?\u0010C\" \u0010V\u001a\b\u0012\u0004\u0012\u00020R0Q8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000f\u0010S\u001a\u0004\bT\u0010U¨\u0006[²\u0006\f\u0010W\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\f\u0010X\u001a\u00020\u00028\nX\u008a\u0084\u0002²\u0006\u000e\u0010Z\u001a\u00020Y8\n@\nX\u008a\u008e\u0002"}, d2 = {"Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "Landroidx/compose/ui/unit/i;", "tonalElevation", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "l", "(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "selected", "Lkotlin/Function0;", "onClick", "icon", "enabled", "label", "alwaysShowLabel", "Landroidx/compose/material3/nm;", "colors", "Landroidx/compose/foundation/interaction/j;", "interactionSource", "m", "(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V", "indicatorRipple", "indicator", "", "alphaAnimationProgress", "sizeAnimationProgress", "t", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/t2;", "iconPlaceable", "indicatorRipplePlaceable", "indicatorPlaceable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "G", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;", "labelPlaceable", "animationProgress", "I", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JZF)Landroidx/compose/ui/layout/g1;", "", "a", "Ljava/lang/String;", "IndicatorRippleLayoutIdTag", "b", "IndicatorLayoutIdTag", "c", "IconLayoutIdTag", "d", "LabelLayoutIdTag", "e", "F", "NavigationBarHeight", "f", "E", "()F", "NavigationBarItemHorizontalPadding", "g", "D", "NavigationBarIndicatorToLabelPadding", "h", "IndicatorHorizontalPadding", "i", "B", "IndicatorVerticalPadding", "j", "IndicatorVerticalOffset", "k", "NavigationBarItemToIconMinimumPadding", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material3/cn;", "Landroidx/compose/runtime/g6;", "C", "()Landroidx/compose/runtime/g6;", "LocalNavigationBarOverride", "iconColor", "textColor", "", "itemWidth", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,815:1\n75#2:816\n75#2:868\n1282#3,6:817\n1282#3,6:823\n1282#3,6:829\n1282#3,6:873\n1282#3,6:879\n1282#3,6:885\n1282#3,6:895\n1282#3,6:969\n70#4,6:835\n77#4:894\n70#4:928\n67#4,9:929\n77#4:968\n70#4:975\n67#4,9:976\n77#4:1015\n79#5,6:841\n86#5,3:856\n89#5,2:865\n93#5:893\n79#5,6:901\n86#5,3:916\n89#5,2:925\n79#5,6:938\n86#5,3:953\n89#5,2:962\n93#5:967\n79#5,6:985\n86#5,3:1000\n89#5,2:1009\n93#5:1014\n93#5:1018\n347#6,9:847\n356#6:867\n357#6,2:891\n347#6,9:907\n356#6:927\n347#6,9:944\n356#6,3:964\n347#6,9:991\n356#6,3:1011\n357#6,2:1016\n4206#7,6:859\n4206#7,6:919\n4206#7,6:956\n4206#7,6:1003\n30#8:869\n53#9,3:870\n85#9:1023\n78#10:1019\n111#10,2:1020\n54#11:1022\n113#12:1024\n113#12:1025\n113#12:1044\n113#12:1045\n52#13,9:1026\n52#13,9:1035\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt\n*L\n120#1:816\n276#1:868\n208#1:817,6\n242#1:823,6\n256#1:829,6\n282#1:873,6\n314#1:879,6\n315#1:885,6\n573#1:895,6\n565#1:969,6\n244#1:835,6\n244#1:894\n561#1:928\n561#1:929,9\n561#1:968\n564#1:975\n564#1:976,9\n564#1:1015\n244#1:841,6\n244#1:856,3\n244#1:865,2\n244#1:893\n555#1:901,6\n555#1:916,3\n555#1:925,2\n561#1:938,6\n561#1:953,3\n561#1:962,2\n561#1:967\n564#1:985,6\n564#1:1000,3\n564#1:1009,2\n564#1:1014\n555#1:1018\n244#1:847,9\n244#1:867\n244#1:891,2\n555#1:907,9\n555#1:927\n561#1:944,9\n561#1:964,3\n564#1:991,9\n564#1:1011,3\n555#1:1016,2\n244#1:859,6\n555#1:919,6\n561#1:956,6\n564#1:1003,6\n279#1:869\n279#1:870,3\n256#1:1023\n242#1:1019\n242#1:1020,2\n256#1:1022\n755#1:1024\n758#1:1025\n769#1:1044\n772#1:1045\n761#1:1026,9\n766#1:1035,9\n*E\n"})
public final class an {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f20298a = "indicatorRipple";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private static final String f20299b = "indicator";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private static final String f20300c = "icon";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final String f20301d = "label";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f20302e = c0.k1.f67383a.n();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final float f20303f = 8;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final float f20304g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f20305h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f20306i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f20307j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f20308k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<cn> f20309l;

    /* JADX INFO: compiled from: NavigationBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$2$indicator$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,815:1\n1282#2,6:816\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$2$indicator$1\n*L\n300#1:816,6\n*E\n"})
    static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.runtime.d9<Float> f20310a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nm f20311b;

        a(androidx.compose.runtime.d9<Float> d9Var, nm nmVar) {
            this.f20310a = d9Var;
            this.f20311b = nmVar;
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
                androidx.compose.runtime.j0.Q(-799524251, i10, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:297)");
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "indicator");
            boolean zM = h0Var.M(this.f20310a);
            final androidx.compose.runtime.d9<Float> d9Var = this.f20310a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.zm
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return an.a.h(d9Var, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.y.c(androidx.compose.ui.graphics.i3.c(g0VarB, (Function1) objR0), this.f20311b.e(), dx.i(c0.k1.f67383a.g(), h0Var, 6)), h0Var, 0);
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

    /* JADX INFO: compiled from: NavigationBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.material3.internal.z2 f20312a;

        b(androidx.compose.material3.internal.z2 z2Var) {
            this.f20312a = z2Var;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-2082182507, i10, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:289)");
            }
            androidx.compose.foundation.layout.c0.b(androidx.compose.foundation.a4.e(androidx.compose.ui.draw.l.a(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "indicatorRipple"), dx.i(c0.k1.f67383a.g(), h0Var, 6)), this.f20312a, ht.e(false, 0.0f, 0L, 7, null)), h0Var, 0);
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

    /* JADX INFO: compiled from: NavigationBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$styledIcon$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,815:1\n1282#2,6:816\n70#3:822\n67#3,9:823\n77#3:862\n79#4,6:832\n86#4,3:847\n89#4,2:856\n93#4:861\n347#5,9:838\n356#5,3:858\n4206#6,6:850\n85#7:863\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$styledIcon$1\n*L\n220#1:816,6\n220#1:822\n220#1:823,9\n220#1:862\n220#1:832,6\n220#1:847,3\n220#1:856,2\n220#1:861\n220#1:838,9\n220#1:858,3\n220#1:850,6\n214#1:863\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ nm f20313a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f20314b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f20315c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> f20316d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20317e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f20318f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20319g;

        /* JADX WARN: Multi-variable type inference failed */
        c(nm nmVar, boolean z10, boolean z11, androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z12, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22) {
            this.f20313a = nmVar;
            this.f20314b = z10;
            this.f20315c = z11;
            this.f20316d = z0Var;
            this.f20317e = function2;
            this.f20318f = z12;
            this.f20319g = function22;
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
                androidx.compose.runtime.j0.Q(-876637252, i10, -1, "androidx.compose.material3.NavigationBarItem.<anonymous> (NavigationBar.kt:212)");
            }
            androidx.compose.runtime.d9 d9VarC = androidx.compose.animation.i2.c(this.f20313a.k(this.f20314b, this.f20315c), this.f20316d, null, null, h0Var, 0, 12);
            if (this.f20317e == null || !(this.f20318f || this.f20314b)) {
                h0Var.N(-634793532);
                h0Var.J();
                g0VarC = androidx.compose.ui.g0.O;
            } else {
                h0Var.N(-634794445);
                g0.a aVar = androidx.compose.ui.g0.O;
                Object objR0 = h0Var.r0();
                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR0 = new bn();
                    h0Var.h0(objR0);
                }
                g0VarC = androidx.compose.ui.semantics.y.c(aVar, (Function1) objR0);
                h0Var.J();
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f20319g;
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

    /* JADX INFO: compiled from: NavigationBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$styledLabel$1$1\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,815:1\n85#2:816\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItem$styledLabel$1$1\n*L\n230#1:816\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ nm f20320a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f20321b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f20322c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> f20323d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20324e;

        /* JADX WARN: Multi-variable type inference failed */
        d(nm nmVar, boolean z10, boolean z11, androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f20320a = nmVar;
            this.f20321b = z10;
            this.f20322c = z11;
            this.f20323d = z0Var;
            this.f20324e = function2;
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
                androidx.compose.runtime.j0.Q(802208206, i10, -1, "androidx.compose.material3.NavigationBarItem.<anonymous>.<anonymous> (NavigationBar.kt:227)");
            }
            androidx.compose.material3.internal.k3.b(e(androidx.compose.animation.i2.c(this.f20320a.l(this.f20321b, this.f20322c), this.f20323d, null, null, h0Var, 0, 12)), ma0.e(c0.k1.f67383a.l(), h0Var, 6), this.f20324e, h0Var, 0);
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

    /* JADX INFO: compiled from: NavigationBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItemLayout$1$1\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,815:1\n563#2,2:816\n34#2,6:818\n565#2:824\n563#2,2:827\n34#2,6:829\n565#2:835\n117#2,2:836\n34#2,6:838\n119#2:844\n563#2,2:845\n34#2,6:847\n565#2:853\n68#3:825\n68#3:826\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt$NavigationBarItemLayout$1$1\n*L\n579#1:816,2\n579#1:818,6\n579#1:824\n586#1:827,2\n586#1:829,6\n586#1:835\n590#1:836,2\n590#1:838,6\n590#1:844\n597#1:845,2\n597#1:847,6\n597#1:853\n581#1:825\n583#1:826\n*E\n"})
    static final class e implements androidx.compose.ui.layout.f1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0<Float> f20325a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f20326b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f20327c;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function0<Float> function0, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, boolean z10) {
            this.f20325a = function0;
            this.f20326b = function2;
            this.f20327c = z10;
        }

        @Override // androidx.compose.ui.layout.f1
        public final androidx.compose.ui.layout.g1 a(androidx.compose.ui.layout.h1 h1Var, List<? extends androidx.compose.ui.layout.e1> list, long j10) {
            androidx.compose.ui.layout.e1 e1Var;
            androidx.compose.ui.layout.t2 t2VarZ0;
            androidx.compose.ui.layout.h1 h1Var2 = h1Var;
            float fFloatValue = this.f20325a.invoke().floatValue();
            float f10 = fFloatValue < 0.0f ? 0.0f : fFloatValue;
            long jD = androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 10, null);
            int size = list.size();
            int i10 = 0;
            while (i10 < size) {
                androidx.compose.ui.layout.e1 e1Var2 = list.get(i10);
                if (Intrinsics.g(androidx.compose.ui.layout.n0.a(e1Var2), "icon")) {
                    androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(jD);
                    float f11 = 2;
                    int iF8 = h1Var2.f8(an.f20305h * f11) + t2VarZ02.w1();
                    int iL0 = MathKt.L0(iF8 * f10);
                    int iF82 = h1Var2.f8(an.B() * f11) + t2VarZ02.t1();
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
                            if (this.f20326b != null) {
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
                            if (this.f20326b == null) {
                                return an.G(h1Var, t2VarZ02, t2VarZ03, t2VarZ04, j10);
                            }
                            Intrinsics.m(t2VarZ0);
                            return an.I(h1Var, t2VarZ0, t2VarZ02, t2VarZ03, t2VarZ04, j10, this.f20327c, f10);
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
        c0.l1 l1Var = c0.l1.f67444a;
        float f10 = 2;
        f20305h = (l1Var.b() - l1Var.d()) / f10;
        f20306i = (l1Var.a() - l1Var.d()) / f10;
        f20307j = 12;
        f20308k = 44;
        f20309l = androidx.compose.runtime.y0.l(null, new pm(), 1, null);
    }

    public static final float B() {
        return f20306i;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<cn> C() {
        return f20309l;
    }

    public static final float D() {
        return f20304g;
    }

    public static final float E() {
        return f20303f;
    }

    public static final float F() {
        return f20308k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 G(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, long j10) {
        int iP;
        if (androidx.compose.ui.unit.c.p(j10) == Integer.MAX_VALUE) {
            iP = (h1Var.f8(f20308k) * 2) + t2Var.w1();
        } else {
            iP = androidx.compose.ui.unit.c.p(j10);
        }
        final int i10 = iP;
        final int iH = androidx.compose.ui.unit.d.h(j10, h1Var.f8(f20302e));
        final int iA = androidx.compose.material.o3.a(t2Var, i10, 2);
        final int iA2 = androidx.compose.material.p3.a(t2Var, iH, 2);
        final int iA3 = androidx.compose.material.o3.a(t2Var2, i10, 2);
        final int iA4 = androidx.compose.material.p3.a(t2Var2, iH, 2);
        return androidx.compose.ui.layout.h1.h8(h1Var, i10, iH, null, new Function1() { // from class: androidx.compose.material3.wm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return an.H(t2Var3, t2Var, iA, iA2, t2Var2, iA3, iA4, i10, iH, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.t2 t2Var2, int i10, int i11, androidx.compose.ui.layout.t2 t2Var3, int i12, int i13, int i14, int i15, t2.a aVar) {
        if (t2Var != null) {
            t2.a.e0(aVar, t2Var, androidx.compose.material.o3.a(t2Var, i14, 2), androidx.compose.material.p3.a(t2Var, i15, 2), 0.0f, 4, null);
        }
        t2.a.e0(aVar, t2Var2, i10, i11, 0.0f, 4, null);
        t2.a.e0(aVar, t2Var3, i12, i13, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 I(final androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.t2 t2Var, final androidx.compose.ui.layout.t2 t2Var2, final androidx.compose.ui.layout.t2 t2Var3, final androidx.compose.ui.layout.t2 t2Var4, long j10, final boolean z10, final float f10) {
        float fT1 = t2Var2.t1();
        float f11 = f20306i;
        float fVa = h1Var.va(f11) + fT1;
        float f12 = f20304g;
        float fVa2 = h1Var.va(f12) + fVa + t2Var.t1();
        float f13 = 2;
        float fQ = (androidx.compose.ui.unit.c.q(j10) - fVa2) / f13;
        float fVa3 = h1Var.va(f11);
        final float f14 = fQ < fVa3 ? fVa3 : fQ;
        float f15 = (f14 * f13) + fVa2;
        final float fT12 = (1 - f10) * ((z10 ? f14 : (f15 - t2Var2.t1()) / f13) - f14);
        final float fVa4 = h1Var.va(f12) + h1Var.va(f11) + t2Var2.t1() + f14;
        final int iF8 = androidx.compose.ui.unit.c.p(j10) == Integer.MAX_VALUE ? (h1Var.f8(f20308k) * 2) + t2Var2.w1() : androidx.compose.ui.unit.c.p(j10);
        final int iA = androidx.compose.material.o3.a(t2Var, iF8, 2);
        final int iA2 = androidx.compose.material.o3.a(t2Var2, iF8, 2);
        final int iA3 = androidx.compose.material.o3.a(t2Var3, iF8, 2);
        final float fVa5 = f14 - h1Var.va(f11);
        return androidx.compose.ui.layout.h1.h8(h1Var, iF8, MathKt.L0(f15), null, new Function1() { // from class: androidx.compose.material3.qm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return an.J(t2Var4, z10, f10, t2Var, iA, fVa4, fT12, t2Var2, iA2, f14, t2Var3, iA3, fVa5, iF8, h1Var, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(androidx.compose.ui.layout.t2 t2Var, boolean z10, float f10, androidx.compose.ui.layout.t2 t2Var2, int i10, float f11, float f12, androidx.compose.ui.layout.t2 t2Var3, int i11, float f13, androidx.compose.ui.layout.t2 t2Var4, int i12, float f14, int i13, androidx.compose.ui.layout.h1 h1Var, t2.a aVar) {
        if (t2Var != null) {
            t2.a.e0(aVar, t2Var, androidx.compose.material.o3.a(t2Var, i13, 2), MathKt.L0((f13 - h1Var.f8(f20306i)) + f12), 0.0f, 4, null);
        }
        if (z10 || f10 != 0.0f) {
            t2.a.e0(aVar, t2Var2, i10, MathKt.L0(f11 + f12), 0.0f, 4, null);
        }
        t2.a.e0(aVar, t2Var3, i11, MathKt.L0(f13 + f12), 0.0f, 4, null);
        t2.a.e0(aVar, t2Var4, i12, MathKt.L0(f14 + f12), 0.0f, 4, null);
        return Unit.f107790a;
    }

    public static cn j() {
        return dc.f21417a;
    }

    private static final cn k() {
        return dc.f21417a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x017f  */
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
    public static final void l(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jA;
        long jF;
        float fB;
        androidx.compose.foundation.layout.qa qaVar2;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final float f11;
        final androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.layout.qa qaVarC;
        long j14;
        long j15;
        float f12;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1054099326);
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
                jF = j11;
                int i15 = h0VarA0.U(jF) ? 256 : 128;
                i12 |= i15;
            } else {
                jF = j11;
            }
            i12 |= i15;
        } else {
            jF = j11;
        }
        int i16 = i11 & 8;
        if (i16 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                fB = f10;
                i12 |= h0VarA0.R(fB) ? 2048 : 1024;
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
                    function32 = function3;
                    i12 |= h0VarA0.t0(function32) ? 131072 : 65536;
                }
                if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
                    h0VarA0.u0();
                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                        androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                        if ((i11 & 2) != 0) {
                            jA = mm.f24981a.a(h0VarA0, 6);
                            i12 &= -113;
                        }
                        if ((i11 & 4) != 0) {
                            jF = r6.f(qj.f26453a.a(h0VarA0, 6), jA);
                            i12 &= -897;
                        }
                        if (i16 != 0) {
                            fB = mm.f24981a.b();
                        }
                        if ((i11 & 16) != 0) {
                            i12 &= -57345;
                            g0Var3 = g0Var4;
                            qaVarC = mm.f24981a.c(h0VarA0, 6);
                            j14 = jA;
                            j15 = jF;
                            f12 = fB;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1054099326, i12, -1, "androidx.compose.material3.NavigationBar (NavigationBar.kt:118)");
                            }
                            ((cn) h0VarA0.f0(f20309l)).a(new dn(g0Var3, j14, j15, f12, qaVarC, function32, null), h0VarA0, 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            j12 = j14;
                            j13 = j15;
                            f11 = f12;
                            qaVar3 = qaVarC;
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
                    j15 = jF;
                    f12 = fB;
                    qaVarC = qaVar2;
                    h0VarA0.i0();
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    ((cn) h0VarA0.f0(f20309l)).a(new dn(g0Var3, j14, j15, f12, qaVarC, function32, null), h0VarA0, 0);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    j12 = j14;
                    j13 = j15;
                    f11 = f12;
                    qaVar3 = qaVarC;
                } else {
                    h0VarA0.E();
                    g0Var3 = g0Var2;
                    j12 = jA;
                    j13 = jF;
                    f11 = fB;
                    qaVar3 = qaVar2;
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                    final androidx.compose.ui.g0 g0Var5 = g0Var3;
                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.rm
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return an.w(g0Var5, j12, j13, f11, qaVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            i12 |= n.c.f61245m;
            function32 = function3;
            if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        fB = f10;
        if ((i10 & 24576) != 0) {
        }
        if ((i11 & 32) != 0) {
        }
        function32 = function3;
        if (h0VarA0.r((74899 & i12) != 74898, i12 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x040d  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:205:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0112  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m(@qd.l final androidx.compose.foundation.layout.f9 f9Var, final boolean z10, @qd.l final Function0<Unit> function0, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, boolean z11, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, boolean z12, @qd.m nm nmVar, @qd.m androidx.compose.foundation.interaction.j jVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        Function0<Unit> function02;
        final androidx.compose.ui.g0 g0Var2;
        int i13;
        boolean z13;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        char c10;
        int i15;
        int i16;
        int i17;
        final boolean z14;
        final nm nmVar2;
        final androidx.compose.foundation.interaction.j jVar2;
        androidx.compose.runtime.h0 h0Var2;
        final boolean z15;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.runtime.o7 o7VarC0;
        nm nmVarA;
        androidx.compose.ui.g0 g0Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        androidx.compose.foundation.interaction.j jVar3;
        boolean z16;
        int i18;
        nm nmVar3;
        boolean z17;
        androidx.compose.foundation.interaction.j jVar4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        androidx.compose.runtime.internal.g gVar;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(974293026);
        if ((Integer.MIN_VALUE & i11) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(f9Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 1) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i11 & 2) != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
            function02 = function0;
        } else {
            function02 = function0;
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                i12 |= h0VarA0.t0(function02) ? 256 : 128;
            }
        }
        if ((i11 & 4) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= h0VarA0.t0(function2) ? 2048 : 1024;
        }
        int i19 = i11 & 8;
        if (i19 != 0) {
            i12 |= 24576;
        } else {
            if ((i10 & 24576) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 16384 : 8192;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= n.c.f61245m;
            } else {
                if ((196608 & i10) == 0) {
                    z13 = z11;
                    i12 |= h0VarA0.P(z13) ? 131072 : 65536;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= 1572864;
                    function23 = function22;
                } else {
                    function23 = function22;
                    if ((i10 & 1572864) == 0) {
                        c10 = StringUtil.SPACE;
                        i12 |= h0VarA0.t0(function23) ? 1048576 : 524288;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.P(z12) ? 8388608 : 4194304;
                    }
                    if ((i10 & 100663296) == 0) {
                        i12 |= ((i11 & 128) == 0 && h0VarA0.M(nmVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i16 = i11 & 256;
                    if (i16 != 0) {
                        if ((i10 & 805306368) == 0) {
                            i17 = i16;
                            i12 |= h0VarA0.M(jVar) ? 536870912 : 268435456;
                        }
                        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i19 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i13 != 0) {
                                    z13 = true;
                                }
                                if (i14 != 0) {
                                    function23 = null;
                                }
                                boolean z18 = i15 != 0 ? true : z12;
                                if ((i11 & 128) != 0) {
                                    nmVarA = om.f25680a.a(h0VarA0, 6);
                                    i12 &= -234881025;
                                } else {
                                    nmVarA = nmVar;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27 = function23;
                                g0Var3 = g0Var2;
                                function25 = function27;
                                if (i17 != 0) {
                                    z16 = z18;
                                    i18 = i12;
                                    nmVar3 = nmVarA;
                                    z17 = z13;
                                    jVar3 = null;
                                } else {
                                    jVar3 = jVar;
                                    z16 = z18;
                                    i18 = i12;
                                    nmVar3 = nmVarA;
                                    z17 = z13;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 128) != 0) {
                                    i12 &= -234881025;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28 = function23;
                                g0Var3 = g0Var2;
                                function25 = function28;
                                z16 = z12;
                                jVar3 = jVar;
                                i18 = i12;
                                z17 = z13;
                                nmVar3 = nmVar;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(974293026, i18, -1, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)");
                            }
                            if (jVar3 == null) {
                                h0VarA0.N(-224963495);
                                Object objR0 = h0VarA0.r0();
                                if (objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = androidx.compose.foundation.interaction.i.a();
                                    h0VarA0.h0(objR0);
                                }
                                h0VarA0.J();
                                jVar4 = (androidx.compose.foundation.interaction.j) objR0;
                            } else {
                                h0VarA0.N(-7257538);
                                h0VarA0.J();
                                jVar4 = jVar3;
                            }
                            c0.h1 h1Var = c0.h1.DefaultEffects;
                            androidx.compose.animation.core.z0 z0VarB = jm.b(h1Var, h0VarA0, 6);
                            int i20 = i18;
                            boolean z19 = z16;
                            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-876637252, true, new c(nmVar3, z10, z17, z0VarB, function25, z16, function2), h0VarA0, 54);
                            if (function25 == null) {
                                h0VarA0.N(-224036658);
                                h0VarA0.J();
                                function26 = function25;
                                gVar = null;
                            } else {
                                h0VarA0.N(-224036657);
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function29 = function25;
                                function26 = function29;
                                androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(802208206, true, new d(nmVar3, z10, z17, z0VarB, function29), h0VarA0, 54);
                                h0VarA0.J();
                                gVar = gVarE2;
                            }
                            Object objR02 = h0VarA0.r0();
                            h0.a aVar = androidx.compose.runtime.h0.f30440a;
                            if (objR02 == aVar.a()) {
                                objR02 = androidx.compose.runtime.b8.b(0);
                                h0VarA0.h0(objR02);
                            }
                            final androidx.compose.runtime.c5 c5Var = (androidx.compose.runtime.c5) objR02;
                            androidx.compose.ui.semantics.n.f35988b.getClass();
                            boolean z20 = z17;
                            androidx.compose.ui.g0 g0Var4 = g0Var3;
                            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.f9.q(f9Var, androidx.compose.foundation.layout.u9.b(androidx.compose.foundation.selection.e.b(g0Var4, z10, jVar4, null, z20, androidx.compose.ui.semantics.n.j(androidx.compose.ui.semantics.n.f35993g), function02), 0.0f, f20302e, 1, null), 1.0f, false, 2, null);
                            Object objR03 = h0VarA0.r0();
                            if (objR03 == aVar.a()) {
                                objR03 = new Function1() { // from class: androidx.compose.material3.sm
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return an.s(c5Var, (androidx.compose.ui.unit.v) obj);
                                    }
                                };
                                h0VarA0.h0(objR03);
                            }
                            androidx.compose.ui.g0 g0VarA = androidx.compose.ui.layout.h2.a(g0VarQ, (Function1) objR03);
                            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.i(), true);
                            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
                            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarA);
                            g.a aVar2 = androidx.compose.ui.node.g.S;
                            androidx.compose.runtime.internal.g gVar2 = gVar;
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
                            Function2 function2A = androidx.compose.material.n.a(aVar2, h0VarA0, f1VarK, h0VarA0, z0VarU);
                            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2A);
                            }
                            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar2.g());
                            nm nmVar4 = nmVar3;
                            final androidx.compose.runtime.d9 d9VarF = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, jm.b(h1Var, h0VarA0, 6), 0.0f, null, null, h0VarA0, 0, 28);
                            final androidx.compose.runtime.d9 d9VarF2 = androidx.compose.animation.core.f.f(z10 ? 1.0f : 0.0f, jm.b(c0.h1.FastSpatial, h0VarA0, 6), 0.0f, null, null, h0VarA0, 0, 28);
                            long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((c5Var.h() - r2.f8(c0.l1.f67444a.b())) / 2)) << c10) | (4294967295L & ((long) Float.floatToRawIntBits(((androidx.compose.ui.unit.e) h0VarA0.f0(androidx.compose.ui.platform.o1.m())).va(f20307j))));
                            Unit unit = Unit.f107790a;
                            boolean zM = h0VarA0.M(jVar4) | h0VarA0.U(jFloatToRawIntBits);
                            Object objR04 = h0VarA0.r0();
                            if (zM || objR04 == aVar.a()) {
                                objR04 = new androidx.compose.material3.internal.z2(jVar4, jFloatToRawIntBits, null);
                                h0VarA0.h0(objR04);
                            }
                            androidx.compose.runtime.internal.g gVarE3 = androidx.compose.runtime.internal.a0.e(-2082182507, true, new b((androidx.compose.material3.internal.z2) objR04), h0VarA0, 54);
                            androidx.compose.runtime.internal.g gVarE4 = androidx.compose.runtime.internal.a0.e(-799524251, true, new a(d9VarF, nmVar4), h0VarA0, 54);
                            boolean zM2 = h0VarA0.M(d9VarF);
                            Object objR05 = h0VarA0.r0();
                            if (zM2 || objR05 == aVar.a()) {
                                objR05 = new Function0() { // from class: androidx.compose.material3.tm
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(an.n(d9VarF));
                                    }
                                };
                                h0VarA0.h0(objR05);
                            }
                            Function0 function03 = (Function0) objR05;
                            boolean zM3 = h0VarA0.M(d9VarF2);
                            Object objR06 = h0VarA0.r0();
                            if (zM3 || objR06 == aVar.a()) {
                                objR06 = new Function0() { // from class: androidx.compose.material3.um
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(an.o(d9VarF2));
                                    }
                                };
                                h0VarA0.h0(objR06);
                            }
                            t(gVarE3, gVarE4, gVarE, gVar2, z19, function03, (Function0) objR06, h0VarA0, ((i20 >> 9) & 57344) | 438);
                            h0VarA0.y();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            z14 = z19;
                            h0Var2 = h0VarA0;
                            nmVar2 = nmVar4;
                            z15 = z20;
                            g0Var2 = g0Var4;
                            jVar2 = jVar3;
                            function24 = function26;
                        } else {
                            h0VarA0.E();
                            z14 = z12;
                            nmVar2 = nmVar;
                            jVar2 = jVar;
                            h0Var2 = h0VarA0;
                            z15 = z13;
                            function24 = function23;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.vm
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return an.p(f9Var, z10, function0, function2, g0Var2, z15, function24, z14, nmVar2, jVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 805306368;
                    i17 = i16;
                    if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                c10 = StringUtil.SPACE;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                i16 = i11 & 256;
                if (i16 != 0) {
                }
                i17 = i16;
                if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            z13 = z11;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            c10 = StringUtil.SPACE;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i16 = i11 & 256;
            if (i16 != 0) {
            }
            i17 = i16;
            if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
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
        c10 = StringUtil.SPACE;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i16 = i11 & 256;
        if (i16 != 0) {
        }
        i17 = i16;
        if (h0VarA0.r((i12 & 306783379) != 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float n(androidx.compose.runtime.d9 d9Var) {
        return ((Number) d9Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float o(androidx.compose.runtime.d9 d9Var) {
        return ((Number) d9Var.getValue()).floatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.foundation.layout.f9 f9Var, boolean z10, Function0 function0, Function2 function2, androidx.compose.ui.g0 g0Var, boolean z11, Function2 function22, boolean z12, nm nmVar, androidx.compose.foundation.interaction.j jVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        m(f9Var, z10, function0, function2, g0Var, z11, function22, z12, nmVar, jVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final int q(androidx.compose.runtime.c5 c5Var) {
        return c5Var.h();
    }

    private static final void r(androidx.compose.runtime.c5 c5Var, int i10) {
        c5Var.o(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.runtime.c5 c5Var, androidx.compose.ui.unit.v vVar) {
        c5Var.o((int) (vVar.q() >> 32));
        return Unit.f107790a;
    }

    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    private static final void t(final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final boolean z10, final Function0<Float> function0, final Function0<Float> function02, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1019541078);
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
                androidx.compose.runtime.j0.Q(-1019541078, i11, -1, "androidx.compose.material3.NavigationBarItemLayout (NavigationBar.kt:553)");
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
                h0VarA0.N(-660471321);
                androidx.compose.ui.g0 g0VarB2 = androidx.compose.ui.layout.n0.b(aVar, "label");
                boolean z12 = (i12 == 16384) | ((458752 & i11) == 131072);
                Object objR02 = h0VarA0.r0();
                if (z12 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR02 = new Function1() { // from class: androidx.compose.material3.xm
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return an.u(z10, function0, (androidx.compose.ui.graphics.j3) obj);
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
                h0VarA0.N(-660200319);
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
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.ym
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return an.v(function2, function22, function23, function24, z10, function0, function02, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(boolean z10, Function0 function0, androidx.compose.ui.graphics.j3 j3Var) {
        j3Var.setAlpha(z10 ? 1.0f : ((Number) function0.invoke()).floatValue());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z10, Function0 function0, Function0 function02, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        t(function2, function22, function23, function24, z10, function0, function02, h0Var, androidx.compose.runtime.n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        l(g0Var, j10, j11, f10, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }
}