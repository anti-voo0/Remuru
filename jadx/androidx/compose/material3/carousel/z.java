package androidx.compose.material3.carousel;

import androidx.annotation.m1;
import androidx.compose.foundation.gestures.l5;
import androidx.compose.foundation.gestures.u3;
import androidx.compose.foundation.layout.d8;
import androidx.compose.foundation.layout.g8;
import androidx.compose.material3.af;
import androidx.compose.material3.carousel.t0;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.y3;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.f1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.compose.ui.platform.o1;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Carousel.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0098\u0001\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000f¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u008e\u0001\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000f¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0084\u0001\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000f¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001az\u0010 \u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000f¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0004\b \u0010!\u001a\u009a\u0001\u0010#\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\"\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00022\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000f¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0007¢\u0006\u0004\b#\u0010$\u001aÂ\u0001\u0010,\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%26\u0010*\u001a2\u0012\u0013\u0012\u00110'¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b((\u0012\u0013\u0012\u00110'¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020)0\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00112\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u00150\u000f¢\u0006\u0002\b\u0016¢\u0006\u0002\b\u0017H\u0001¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010.\u001a\u00020'*\u00020\r2\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b.\u0010/\u001a\u001b\u00100\u001a\u00020'*\u00020\r2\u0006\u0010&\u001a\u00020%H\u0003¢\u0006\u0004\b0\u0010/\u001aA\u00109\u001a\u00020\u0004*\u00020\u00042\u0006\u00101\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\f\u00104\u001a\b\u0012\u0004\u0012\u000203022\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0000¢\u0006\u0004\b9\u0010:\u001a7\u0010@\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\b\b\u0002\u0010>\u001a\u00020=2\b\b\u0002\u0010?\u001a\u00020\u0002H\u0002¢\u0006\u0004\b@\u0010A\u001a\u001f\u0010B\u001a\u00020'2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00104\u001a\u000203H\u0000¢\u0006\u0004\bB\u0010C\u001a\u001f\u0010D\u001a\u00020'2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00104\u001a\u000203H\u0001¢\u0006\u0004\bD\u0010C\u001a'\u0010I\u001a\u00020'2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020E2\u0006\u0010H\u001a\u00020'H\u0002¢\u0006\u0004\bI\u0010J¨\u0006K"}, d2 = {"Landroidx/compose/material3/carousel/j0;", "state", "Landroidx/compose/ui/unit/i;", "preferredItemWidth", "Landroidx/compose/ui/g0;", "modifier", "itemSpacing", "Landroidx/compose/foundation/gestures/l5;", "flingBehavior", "", "userScrollEnabled", "minSmallItemWidth", "maxSmallItemWidth", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Lkotlin/Function2;", "Landroidx/compose/material3/carousel/f;", "", "Lkotlin/ParameterName;", "name", "itemIndex", "", "Landroidx/compose/runtime/q;", "Lkotlin/ExtensionFunctionType;", "content", "x", "(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "y", "(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;FFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "itemWidth", "D", "(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "C", "(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "maxItemWidth", "u", "(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/gestures/u3;", "orientation", "", "availableSpace", "Landroidx/compose/material3/carousel/p0;", "keylineList", "maxNonFocalVisibleItemCount", "q", "(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V", "I", "(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)F", "H", "index", "Lkotlin/Function0;", "Landroidx/compose/material3/carousel/y0;", "strategy", "Landroidx/compose/material3/carousel/e;", "carouselItemDrawInfo", "Landroidx/compose/ui/graphics/j5;", "clipShape", "L", "(Landroidx/compose/ui/g0;ILandroidx/compose/material3/carousel/j0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;", "Landroidx/compose/material3/carousel/b0;", "pageSize", "Landroidx/compose/ui/graphics/h2;", "strokeColor", "strokeWidth", "Q", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/b0;JF)Landroidx/compose/ui/g0;", "J", "(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;)F", "K", "Landroidx/compose/material3/carousel/o0;", "before", "after", "unadjustedOffset", "T", "(Landroidx/compose/material3/carousel/o0;Landroidx/compose/material3/carousel/o0;F)F", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,865:1\n113#2:866\n113#2:867\n113#2:875\n113#2:876\n113#2:877\n113#2:878\n113#2:886\n113#2:887\n113#2:888\n113#2:889\n113#2:897\n113#2:923\n97#2:924\n75#3:868\n75#3:879\n75#3:890\n75#3:910\n75#3:911\n75#3:918\n75#3:919\n75#3:921\n75#3:922\n1282#4,6:869\n1282#4,6:880\n1282#4,6:891\n1282#4,6:898\n1282#4,6:904\n1282#4,6:912\n1#5:920\n61#6:925\n61#6:928\n57#6:931\n61#6:934\n57#6:951\n61#6:954\n70#7:926\n70#7:929\n60#7:932\n70#7:935\n60#7:952\n70#7:955\n53#7,3:958\n53#7,3:962\n22#8:927\n22#8:930\n22#8:933\n22#8:936\n22#8:953\n2318#9,14:937\n1863#9:956\n1864#9:965\n30#10:957\n30#10:961\n*S KotlinDebug\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt\n*L\n113#1:866\n119#1:867\n158#1:875\n163#1:876\n213#1:877\n216#1:878\n252#1:886\n254#1:887\n297#1:888\n303#1:889\n370#1:897\n707#1:923\n315#1:924\n122#1:868\n219#1:879\n306#1:890\n435#1:910\n436#1:911\n482#1:918\n485#1:919\n494#1:921\n497#1:922\n126#1:869,6\n223#1:880,6\n310#1:891,6\n379#1:898,6\n400#1:904,6\n444#1:912,6\n654#1:925\n656#1:928\n658#1:931\n660#1:934\n676#1:951\n676#1:954\n654#1:926\n656#1:929\n658#1:932\n660#1:935\n676#1:952\n676#1:955\n718#1:958,3\n719#1:962,3\n654#1:927\n656#1:930\n658#1:933\n660#1:936\n676#1:953\n671#1:937,14\n715#1:956\n715#1:965\n718#1:957\n719#1:961\n*E\n"})
public final class z {

    /* JADX INFO: compiled from: Carousel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt$Carousel$2\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,865:1\n1282#2,6:866\n1282#2,6:872\n1282#2,6:878\n1282#2,6:884\n70#3:890\n67#3,9:891\n77#3:930\n79#4,6:900\n86#4,3:915\n89#4,2:924\n93#4:929\n347#5,9:906\n356#5,3:926\n4206#6,6:918\n*S KotlinDebug\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt$Carousel$2\n*L\n402#1:866,6\n403#1:872,6\n404#1:878,6\n421#1:884,6\n416#1:890\n416#1:891,9\n416#1:930\n416#1:900,6\n416#1:915,3\n416#1:924,2\n416#1:929\n416#1:906,9\n416#1:926,3\n416#1:918,6\n*E\n"})
    static final class a implements Function4<androidx.compose.foundation.pager.a1, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j0 f21031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f21032b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function4<f, Integer, androidx.compose.runtime.h0, Integer, Unit> f21033c;

        /* JADX INFO: renamed from: androidx.compose.material3.carousel.z$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Carousel.kt */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/material3/carousel/z$a$a", "Landroidx/compose/ui/graphics/j5;", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/y3;", "a", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class C0157a implements j5 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f21034b;

            C0157a(e eVar) {
                this.f21034b = eVar;
            }

            @Override // androidx.compose.ui.graphics.j5
            public y3 a(long j10, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar) {
                return new y3.b(this.f21034b.d());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(j0 j0Var, b0 b0Var, Function4<? super f, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
            this.f21031a = j0Var;
            this.f21032b = b0Var;
            this.f21033c = function4;
        }

        public static y0 d(b0 b0Var) {
            return b0Var.b();
        }

        private static final y0 h(b0 b0Var) {
            return b0Var.b();
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.foundation.pager.a1 a1Var, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            e(a1Var, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.foundation.pager.a1 a1Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1817116752, i11, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:401)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new e();
                h0Var.h0(objR0);
            }
            e eVar = (e) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = new h(eVar);
                h0Var.h0(objR02);
            }
            h hVar = (h) objR02;
            Object objR03 = h0Var.r0();
            if (objR03 == aVar.a()) {
                objR03 = new C0157a(eVar);
                h0Var.h0(objR03);
            }
            C0157a c0157a = (C0157a) objR03;
            g0.a aVar2 = androidx.compose.ui.g0.O;
            j0 j0Var = this.f21031a;
            boolean zM = h0Var.M(this.f21032b);
            final b0 b0Var = this.f21032b;
            Object objR04 = h0Var.r0();
            if (zM || objR04 == aVar.a()) {
                objR04 = new Function0() { // from class: androidx.compose.material3.carousel.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return b0Var.b();
                    }
                };
                h0Var.h0(objR04);
            }
            androidx.compose.ui.g0 g0VarL = z.L(aVar2, i10, j0Var, (Function0) objR04, eVar, c0157a);
            Function4<f, Integer, androidx.compose.runtime.h0, Integer, Unit> function4 = this.f21033c;
            f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarL);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            function4.H(hVar, androidx.compose.material.j.a(aVar3, h0Var, g0VarN, i10), h0Var, Integer.valueOf(i11 & org.objectweb.asm.w.Y1));
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: compiled from: Carousel.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt$Carousel$4\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,865:1\n1282#2,6:866\n1282#2,6:872\n1282#2,6:878\n1282#2,6:884\n70#3:890\n67#3,9:891\n77#3:930\n79#4,6:900\n86#4,3:915\n89#4,2:924\n93#4:929\n347#5,9:906\n356#5,3:926\n4206#6,6:918\n*S KotlinDebug\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt$Carousel$4\n*L\n446#1:866,6\n447#1:872,6\n448#1:878,6\n465#1:884,6\n460#1:890\n460#1:891,9\n460#1:930\n460#1:900,6\n460#1:915,3\n460#1:924,2\n460#1:929\n460#1:906,9\n460#1:926,3\n460#1:918,6\n*E\n"})
    static final class b implements Function4<androidx.compose.foundation.pager.a1, Integer, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ j0 f21035a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b0 f21036b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function4<f, Integer, androidx.compose.runtime.h0, Integer, Unit> f21037c;

        /* JADX INFO: compiled from: Carousel.kt */
        @Metadata(d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"androidx/compose/material3/carousel/z$b$a", "Landroidx/compose/ui/graphics/j5;", "Lo0/n;", "size", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/graphics/y3;", "a", "(JLandroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;)Landroidx/compose/ui/graphics/y3;", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
        public static final class a implements j5 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ e f21038b;

            a(e eVar) {
                this.f21038b = eVar;
            }

            @Override // androidx.compose.ui.graphics.j5
            public y3 a(long j10, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar) {
                return new y3.b(this.f21038b.d());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(j0 j0Var, b0 b0Var, Function4<? super f, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4) {
            this.f21035a = j0Var;
            this.f21036b = b0Var;
            this.f21037c = function4;
        }

        public static y0 d(b0 b0Var) {
            return b0Var.b();
        }

        private static final y0 h(b0 b0Var) {
            return b0Var.b();
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit H(androidx.compose.foundation.pager.a1 a1Var, Integer num, androidx.compose.runtime.h0 h0Var, Integer num2) {
            e(a1Var, num.intValue(), h0Var, num2.intValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.foundation.pager.a1 a1Var, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1042567175, i11, -1, "androidx.compose.material3.carousel.Carousel.<anonymous> (Carousel.kt:445)");
            }
            Object objR0 = h0Var.r0();
            h0.a aVar = androidx.compose.runtime.h0.f30440a;
            if (objR0 == aVar.a()) {
                objR0 = new e();
                h0Var.h0(objR0);
            }
            e eVar = (e) objR0;
            Object objR02 = h0Var.r0();
            if (objR02 == aVar.a()) {
                objR02 = new h(eVar);
                h0Var.h0(objR02);
            }
            h hVar = (h) objR02;
            Object objR03 = h0Var.r0();
            if (objR03 == aVar.a()) {
                objR03 = new a(eVar);
                h0Var.h0(objR03);
            }
            a aVar2 = (a) objR03;
            g0.a aVar3 = androidx.compose.ui.g0.O;
            j0 j0Var = this.f21035a;
            boolean zM = h0Var.M(this.f21036b);
            final b0 b0Var = this.f21036b;
            Object objR04 = h0Var.r0();
            if (zM || objR04 == aVar.a()) {
                objR04 = new Function0() { // from class: androidx.compose.material3.carousel.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return b0Var.b();
                    }
                };
                h0Var.h0(objR04);
            }
            androidx.compose.ui.g0 g0VarL = z.L(aVar3, i10, j0Var, (Function0) objR04, eVar, aVar2);
            Function4<f, Integer, androidx.compose.runtime.h0, Integer, Unit> function4 = this.f21037c;
            f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarL);
            g.a aVar4 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar4.b();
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
            Function2 function2A = androidx.compose.material.n.a(aVar4, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            function4.H(hVar, androidx.compose.material.j.a(aVar4, h0Var, g0VarN, i10), h0Var, Integer.valueOf(i11 & org.objectweb.asm.w.Y1));
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(j0 j0Var, float f10, androidx.compose.ui.g0 g0Var, float f11, l5 l5Var, boolean z10, float f12, float f13, g8 g8Var, Function4 function4, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        x(j0Var, f10, g0Var, f11, l5Var, z10, f12, f13, g8Var, function4, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(j0 j0Var, float f10, androidx.compose.ui.g0 g0Var, float f11, l5 l5Var, float f12, float f13, g8 g8Var, Function4 function4, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        y(j0Var, f10, g0Var, f11, l5Var, f12, f13, g8Var, function4, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e1  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Kept for binary compatibility")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void C(final j0 j0Var, final float f10, androidx.compose.ui.g0 g0Var, float f11, l5 l5Var, g8 g8Var, final Function4 function4, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        j0 j0Var2;
        int i12;
        float f12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        float f13;
        l5 l5VarE;
        int i14;
        g8 g8Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final float f14;
        final l5 l5Var2;
        final g8 g8Var3;
        o7 o7VarC0;
        androidx.compose.ui.g0 g0Var4;
        g8 g8VarF;
        float f15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2013916597);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            j0Var2 = j0Var;
        } else {
            j0Var2 = j0Var;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(j0Var2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            f12 = f10;
        } else {
            f12 = f10;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.R(f12) ? 32 : 16;
            }
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    f13 = f11;
                    i12 |= h0VarA0.R(f13) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        l5VarE = l5Var;
                        int i16 = h0VarA0.M(l5VarE) ? 16384 : 8192;
                        i12 |= i16;
                    } else {
                        l5VarE = l5Var;
                    }
                    i12 |= i16;
                } else {
                    l5VarE = l5Var;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((i10 & n.c.f61245m) == 0) {
                        g8Var2 = g8Var;
                        i12 |= h0VarA0.M(g8Var2) ? 131072 : 65536;
                    }
                    if ((i11 & 64) != 0) {
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.t0(function4) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i15 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    f13 = 0;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    l5VarE = c.f20841a.e(h0VarA0, 6);
                                }
                                if (i14 != 0) {
                                    g8VarF = d8.f(0);
                                    g0Var4 = g0Var5;
                                    f15 = f13;
                                    l5 l5Var3 = l5VarE;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-2013916597, i12, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:256)");
                                    }
                                    int i17 = (i12 & 14) | n.c.f61245m | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12);
                                    int i18 = i12 << 3;
                                    h0Var2 = h0VarA0;
                                    D(j0Var2, f12, g0Var4, f15, l5Var3, true, g8VarF, function4, h0Var2, i17 | (3670016 & i18) | (i18 & 29360128), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    f14 = f15;
                                    l5Var2 = l5Var3;
                                    g8Var3 = g8VarF;
                                } else {
                                    g0Var4 = g0Var5;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                g0Var4 = g0Var2;
                            }
                            f15 = f13;
                            g8VarF = g8Var2;
                            l5 l5Var32 = l5VarE;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            int i172 = (i12 & 14) | n.c.f61245m | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12);
                            int i182 = i12 << 3;
                            h0Var2 = h0VarA0;
                            D(j0Var2, f12, g0Var4, f15, l5Var32, true, g8VarF, function4, h0Var2, i172 | (3670016 & i182) | (i182 & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            g0Var3 = g0Var4;
                            f14 = f15;
                            l5Var2 = l5Var32;
                            g8Var3 = g8VarF;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            f14 = f13;
                            l5Var2 = l5VarE;
                            g8Var3 = g8Var2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.carousel.p
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return z.E(j0Var, f10, g0Var3, f14, l5Var2, g8Var3, function4, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                g8Var2 = g8Var;
                if ((i11 & 64) != 0) {
                }
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            f13 = f11;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            g8Var2 = g8Var;
            if ((i11 & 64) != 0) {
            }
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        f13 = f11;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        g8Var2 = g8Var;
        if ((i11 & 64) != 0) {
        }
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0106  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void D(@qd.l final j0 j0Var, final float f10, @qd.m androidx.compose.ui.g0 g0Var, float f11, @qd.m l5 l5Var, boolean z10, @qd.m g8 g8Var, @qd.l final Function4<? super f, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        j0 j0Var2;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        float f12;
        l5 l5VarE;
        int i14;
        boolean z11;
        int i15;
        g8 g8Var2;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final g8 g8Var3;
        final androidx.compose.ui.g0 g0Var3;
        final float f13;
        final l5 l5Var2;
        final boolean z12;
        o7 o7VarC0;
        int i17;
        l5 l5Var3;
        boolean z13;
        g8 g8VarF;
        boolean z14;
        float f14;
        final androidx.compose.ui.unit.e eVar;
        boolean z15;
        Object objR0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(534621863);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            j0Var2 = j0Var;
        } else {
            j0Var2 = j0Var;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(j0Var2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.R(f10) ? 32 : 16;
        }
        int i18 = i11 & 4;
        if (i18 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    f12 = f11;
                    i12 |= h0VarA0.R(f12) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        l5VarE = l5Var;
                        int i19 = h0VarA0.M(l5VarE) ? 16384 : 8192;
                        i12 |= i19;
                    } else {
                        l5VarE = l5Var;
                    }
                    i12 |= i19;
                } else {
                    l5VarE = l5Var;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                        g8Var2 = g8Var;
                    } else {
                        g8Var2 = g8Var;
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.M(g8Var2) ? 1048576 : 524288;
                        }
                    }
                    if ((i11 & 128) != 0) {
                        if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.t0(function4) ? 8388608 : 4194304;
                        }
                        i16 = i12;
                        if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                if (i18 != 0) {
                                    g0Var2 = androidx.compose.ui.g0.O;
                                }
                                if (i13 != 0) {
                                    f12 = 0;
                                }
                                if ((i11 & 16) != 0) {
                                    i17 = i16 & (-57345);
                                    l5VarE = c.f20841a.e(h0VarA0, 6);
                                } else {
                                    i17 = i16;
                                }
                                if (i14 != 0) {
                                    z11 = true;
                                }
                                if (i15 != 0) {
                                    l5Var3 = l5VarE;
                                    z13 = z11;
                                    g8VarF = d8.f(0);
                                    z14 = true;
                                }
                                f14 = f12;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(534621863, i17, -1, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:217)");
                                }
                                eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                                u3 u3Var = u3.Horizontal;
                                boolean zM = h0VarA0.M(eVar);
                                if ((i17 & org.objectweb.asm.w.Y1) != 32) {
                                    z14 = false;
                                }
                                z15 = z14 | zM;
                                objR0 = h0VarA0.r0();
                                if (z15 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR0 = new Function2() { // from class: androidx.compose.material3.carousel.q
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return z.F(eVar, f10, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                                        }
                                    };
                                    h0VarA0.h0(objR0);
                                }
                                int i20 = i17 << 9;
                                h0Var2 = h0VarA0;
                                androidx.compose.ui.g0 g0Var4 = g0Var2;
                                q(j0Var2, u3Var, (Function2) objR0, g8VarF, 0, g0Var4, f14, l5Var3, z13, function4, h0Var2, (i17 & 14) | 24624 | ((i17 >> 9) & 7168) | (458752 & i20) | (3670016 & i20) | (29360128 & i20) | (i20 & 234881024) | ((i17 << 6) & androidx.media3.common.z.J), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g8Var3 = g8VarF;
                                g0Var3 = g0Var4;
                                f13 = f14;
                                l5Var2 = l5Var3;
                                z12 = z13;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i17 = i16 & (-57345);
                                } else {
                                    z13 = z11;
                                    z14 = true;
                                    i17 = i16;
                                    g8VarF = g8Var2;
                                    f14 = f12;
                                    l5Var3 = l5VarE;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                                    u3 u3Var2 = u3.Horizontal;
                                    boolean zM2 = h0VarA0.M(eVar);
                                    if ((i17 & org.objectweb.asm.w.Y1) != 32) {
                                    }
                                    z15 = z14 | zM2;
                                    objR0 = h0VarA0.r0();
                                    if (z15) {
                                        objR0 = new Function2() { // from class: androidx.compose.material3.carousel.q
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return z.F(eVar, f10, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                                            }
                                        };
                                        h0VarA0.h0(objR0);
                                        int i202 = i17 << 9;
                                        h0Var2 = h0VarA0;
                                        androidx.compose.ui.g0 g0Var42 = g0Var2;
                                        q(j0Var2, u3Var2, (Function2) objR0, g8VarF, 0, g0Var42, f14, l5Var3, z13, function4, h0Var2, (i17 & 14) | 24624 | ((i17 >> 9) & 7168) | (458752 & i202) | (3670016 & i202) | (29360128 & i202) | (i202 & 234881024) | ((i17 << 6) & androidx.media3.common.z.J), 0);
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        g8Var3 = g8VarF;
                                        g0Var3 = g0Var42;
                                        f13 = f14;
                                        l5Var2 = l5Var3;
                                        z12 = z13;
                                    }
                                }
                            }
                            l5Var3 = l5VarE;
                            z13 = z11;
                            z14 = true;
                            g8VarF = g8Var2;
                            f14 = f12;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                            u3 u3Var22 = u3.Horizontal;
                            boolean zM22 = h0VarA0.M(eVar);
                            if ((i17 & org.objectweb.asm.w.Y1) != 32) {
                            }
                            z15 = z14 | zM22;
                            objR0 = h0VarA0.r0();
                            if (z15) {
                            }
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g8Var3 = g8Var2;
                            g0Var3 = g0Var2;
                            f13 = f12;
                            l5Var2 = l5VarE;
                            z12 = z11;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.carousel.r
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return z.G(j0Var, f10, g0Var3, f13, l5Var2, z12, g8Var3, function4, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 12582912;
                    i16 = i12;
                    if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                z11 = z10;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                if ((i11 & 128) != 0) {
                }
                i16 = i12;
                if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            f12 = f11;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            z11 = z10;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            if ((i11 & 128) != 0) {
            }
            i16 = i12;
            if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        f12 = f11;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        z11 = z10;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        if ((i11 & 128) != 0) {
        }
        i16 = i12;
        if (h0VarA0.r((i12 & 4793491) != 4793490, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(j0 j0Var, float f10, androidx.compose.ui.g0 g0Var, float f11, l5 l5Var, g8 g8Var, Function4 function4, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        C(j0Var, f10, g0Var, f11, l5Var, g8Var, function4, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p0 F(androidx.compose.ui.unit.e eVar, float f10, float f11, float f12) {
        return w0.l(eVar, f11, eVar.va(f10), f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(j0 j0Var, float f10, androidx.compose.ui.g0 g0Var, float f11, l5 l5Var, boolean z10, g8 g8Var, Function4 function4, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        D(j0Var, f10, g0Var, f11, l5Var, z10, g8Var, function4, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    private static final float H(g8 g8Var, u3 u3Var, androidx.compose.runtime.h0 h0Var, int i10) {
        float fN;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1018496720, i10, -1, "androidx.compose.material3.carousel.calculateAfterContentPadding (Carousel.kt:488)");
        }
        if (u3Var == u3.Vertical) {
            h0Var.N(-1907991582);
            h0Var.J();
            fN = g8Var.a();
        } else {
            h0Var.N(-1907937239);
            fN = d8.n(g8Var, (androidx.compose.ui.unit.x) h0Var.f0(o1.u()));
            h0Var.J();
        }
        float fVa = ((androidx.compose.ui.unit.e) h0Var.f0(o1.m())).va(fN);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fVa;
    }

    @androidx.compose.runtime.q
    private static final float I(g8 g8Var, u3 u3Var, androidx.compose.runtime.h0 h0Var, int i10) {
        float fO;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1896839347, i10, -1, "androidx.compose.material3.carousel.calculateBeforeContentPadding (Carousel.kt:476)");
        }
        if (u3Var == u3.Vertical) {
            h0Var.N(-143556958);
            h0Var.J();
            fO = g8Var.d();
        } else {
            h0Var.N(-143505436);
            fO = d8.o(g8Var, (androidx.compose.ui.unit.x) h0Var.f0(o1.u()));
            h0Var.J();
        }
        float fVa = ((androidx.compose.ui.unit.e) h0Var.f0(o1.m())).va(fO);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fVa;
    }

    public static final float J(@qd.l j0 j0Var, @qd.l y0 y0Var) {
        float fH = y0Var.h() + y0Var.g();
        return ((j0Var.y().M() * fH) + (j0Var.y().L() * fH)) - t0.b(y0Var, j0Var.y().L(), j0Var.y().d0());
    }

    @m1
    public static final float K(@qd.l j0 j0Var, @qd.l y0 y0Var) {
        float fD0 = j0Var.y().d0();
        float fA = androidx.appcompat.graphics.drawable.d.a(fD0, 1, y0Var.h(), y0Var.g() * fD0) - y0Var.c();
        if (fA < 0.0f) {
            return 0.0f;
        }
        return fA;
    }

    @qd.l
    public static final androidx.compose.ui.g0 L(@qd.l androidx.compose.ui.g0 g0Var, final int i10, @qd.l final j0 j0Var, @qd.l final Function0<y0> function0, @qd.l final e eVar, @qd.l final j5 j5Var) {
        return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material3.carousel.s
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return z.M(function0, j0Var, i10, eVar, j5Var, (h1) obj, (e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final g1 M(Function0 function0, final j0 j0Var, final int i10, final e eVar, final j5 j5Var, h1 h1Var, e1 e1Var, androidx.compose.ui.unit.c cVar) {
        final y0 y0Var = (y0) function0.invoke();
        if (!y0Var.l()) {
            return h1.h8(h1Var, 0, 0, null, new v(), 4, null);
        }
        final boolean z10 = j0Var.y().U().a() == u3.Vertical;
        final boolean z11 = h1Var.getLayoutDirection() == androidx.compose.ui.unit.x.Rtl;
        float fG = y0Var.g();
        final t2 t2VarZ0 = e1Var.Z0(z10 ? androidx.compose.ui.unit.c.c(cVar.x(), androidx.compose.ui.unit.c.r(cVar.x()), androidx.compose.ui.unit.c.p(cVar.x()), MathKt.L0(fG), MathKt.L0(fG)) : androidx.compose.ui.unit.c.c(cVar.x(), MathKt.L0(fG), MathKt.L0(fG), androidx.compose.ui.unit.c.q(cVar.x()), androidx.compose.ui.unit.c.o(cVar.x())));
        final float f10 = i10 != j0Var.y().L() ? i10 == 0 ? 0.0f : 1.0f / i10 : 1.0f;
        return h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.carousel.w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z.O(t2VarZ0, f10, j0Var, y0Var, i10, z10, eVar, j5Var, z11, (t2.a) obj);
            }
        }, 4, null);
    }

    private static final Unit N(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(t2 t2Var, float f10, final j0 j0Var, final y0 y0Var, final int i10, final boolean z10, final e eVar, final j5 j5Var, final boolean z11, t2.a aVar) {
        aVar.C0(t2Var, 0, 0, f10, new Function1() { // from class: androidx.compose.material3.carousel.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z.P(j0Var, y0Var, i10, z10, eVar, j5Var, z11, (j3) obj);
            }
        });
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(j0 j0Var, y0 y0Var, int i10, boolean z10, e eVar, j5 j5Var, boolean z11, j3 j3Var) {
        float fJ = J(j0Var, y0Var);
        float fK = K(j0Var, y0Var);
        p0 p0VarJ = y0.j(y0Var, fJ, fK, false, 4, null);
        p0 p0VarI = y0Var.i(fJ, fK, true);
        float fG = ((y0Var.g() / 2.0f) + (i10 * (y0Var.h() + y0Var.g()))) - fJ;
        o0 o0VarZ = p0VarJ.z(fG);
        o0 o0VarX = p0VarJ.x(fG);
        o0 o0VarD = q0.d(o0VarZ, o0VarX, T(o0VarZ, o0VarX, fG));
        boolean zEquals = o0VarZ.equals(o0VarX);
        float fIntBitsToFloat = (z10 ? Float.intBitsToFloat((int) (j3Var.e() & 4294967295L)) : y0Var.g()) / 2.0f;
        float fG2 = (z10 ? y0Var.g() : Float.intBitsToFloat((int) (j3Var.e() & 4294967295L))) / 2.0f;
        float fIntBitsToFloat2 = (z10 ? Float.intBitsToFloat((int) (j3Var.e() >> 32)) : o0VarD.l()) / 2.0f;
        float fL = (z10 ? o0VarD.l() : Float.intBitsToFloat((int) (j3Var.e() & 4294967295L))) / 2.0f;
        o0.j jVar = new o0.j(fIntBitsToFloat - fIntBitsToFloat2, fG2 - fL, fIntBitsToFloat + fIntBitsToFloat2, fG2 + fL);
        eVar.k(o0VarD.l());
        Iterator<o0> it = p0VarI.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        o0 next = it.next();
        if (it.hasNext()) {
            float fL2 = next.l();
            do {
                o0 next2 = it.next();
                float fL3 = next2.l();
                if (Float.compare(fL2, fL3) > 0) {
                    next = next2;
                    fL2 = fL3;
                }
            } while (it.hasNext());
        }
        eVar.j(next.l());
        eVar.i(p0VarI.o().l());
        eVar.h(jVar);
        j3Var.Q(!jVar.equals(new o0.j(0.0f, 0.0f, Float.intBitsToFloat((int) (j3Var.e() >> 32)), Float.intBitsToFloat((int) (j3Var.e() & 4294967295L)))));
        j3Var.Y4(j5Var);
        float fK2 = o0VarD.k() - fG;
        if (zEquals) {
            fK2 += (fG - o0VarD.m()) / o0VarD.l();
        }
        if (z10) {
            j3Var.n(fK2);
        } else {
            if (z11) {
                fK2 = -fK2;
            }
            j3Var.F(fK2);
        }
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.g0 Q(androidx.compose.ui.g0 g0Var, final j0 j0Var, final b0 b0Var, final long j10, final float f10) {
        return androidx.compose.ui.draw.q.d(g0Var, new Function1() { // from class: androidx.compose.material3.carousel.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return z.S(b0Var, j0Var, f10, j10, (androidx.compose.ui.graphics.drawscope.c) obj);
            }
        });
    }

    static androidx.compose.ui.g0 R(androidx.compose.ui.g0 g0Var, j0 j0Var, b0 b0Var, long j10, float f10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            h2.f32494b.getClass();
            j10 = h2.f32505m;
        }
        long j11 = j10;
        if ((i10 & 8) != 0) {
            f10 = 4;
        }
        return Q(g0Var, j0Var, b0Var, j11, f10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(b0 b0Var, j0 j0Var, float f10, long j10, androidx.compose.ui.graphics.drawscope.c cVar) {
        cVar.d6();
        y0 y0VarB = b0Var.b();
        p0 p0VarJ = y0.j(y0VarB, J(j0Var, y0VarB), K(j0Var, y0VarB), false, 4, null);
        androidx.compose.ui.graphics.drawscope.c cVar2 = cVar;
        float fVa = cVar2.va(f10);
        for (o0 o0Var : p0VarJ) {
            androidx.compose.ui.graphics.drawscope.f.Y2(cVar2, j10, (((long) Float.floatToRawIntBits(o0Var.k())) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(o0Var.k())) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(100.0f))), fVa, 0, null, 0.0f, null, 0, 496, null);
            cVar2 = cVar;
        }
        return Unit.f107790a;
    }

    private static final float T(o0 o0Var, o0 o0Var2, float f10) {
        if (Intrinsics.g(o0Var, o0Var2)) {
            return 1.0f;
        }
        return (f10 - o0Var.m()) / (o0Var2.m() - o0Var.m());
    }

    public static Unit f(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0111  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void q(@qd.l final j0 j0Var, @qd.l final u3 u3Var, @qd.l final Function2<? super Float, ? super Float, p0> function2, @qd.l final g8 g8Var, final int i10, @qd.m androidx.compose.ui.g0 g0Var, float f10, @qd.m l5 l5Var, boolean z10, @qd.l final Function4<? super f, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        float f11;
        l5 l5Var2;
        int i16;
        int i17;
        int i18;
        int i19;
        final boolean z11;
        final l5 l5Var3;
        final float f12;
        o7 o7VarC0;
        boolean z12;
        boolean z13;
        boolean z14;
        l5 l5Var4;
        int i20;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2077912500);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (h0VarA0.t0(j0Var) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= h0VarA0.T(u3Var.ordinal()) ? 32 : 16;
        }
        if ((i12 & 4) != 0) {
            i13 |= i5.R0;
        } else if ((i11 & i5.R0) == 0) {
            i13 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if ((i12 & 8) != 0) {
            i13 |= 3072;
        } else if ((i11 & 3072) == 0) {
            i13 |= h0VarA0.M(g8Var) ? 2048 : 1024;
        }
        if ((i12 & 16) != 0) {
            i13 |= 24576;
            i14 = i10;
        } else {
            i14 = i10;
            if ((i11 & 24576) == 0) {
                i13 |= h0VarA0.T(i14) ? 16384 : 8192;
            }
        }
        int i21 = i12 & 32;
        if (i21 != 0) {
            i13 |= n.c.f61245m;
        } else {
            if ((196608 & i11) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 131072 : 65536;
            }
            i15 = i12 & 64;
            if (i15 == 0) {
                i13 |= 1572864;
            } else {
                if ((1572864 & i11) == 0) {
                    f11 = f10;
                    i13 |= h0VarA0.R(f11) ? 1048576 : 524288;
                }
                if ((i11 & 12582912) == 0) {
                    if ((i12 & 128) == 0) {
                        l5Var2 = l5Var;
                        int i22 = h0VarA0.M(l5Var2) ? 8388608 : 4194304;
                        i13 |= i22;
                    } else {
                        l5Var2 = l5Var;
                    }
                    i13 |= i22;
                } else {
                    l5Var2 = l5Var;
                }
                i16 = i12 & 256;
                if (i16 != 0) {
                    i13 |= 100663296;
                } else {
                    if ((i11 & 100663296) == 0) {
                        i17 = i21;
                        i13 |= h0VarA0.P(z10) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                    }
                    i18 = i13;
                    if ((i12 & 512) != 0) {
                        if ((i11 & 805306368) == 0) {
                            i19 = i18 | (h0VarA0.t0(function4) ? 536870912 : 268435456);
                        }
                        if (h0VarA0.r((i18 & 306783379) != 306783378, i18 & 1)) {
                            h0VarA0.u0();
                            if ((i11 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var3 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i15 != 0) {
                                    f11 = 0;
                                }
                                if ((i12 & 128) != 0) {
                                    l5 l5VarF = c.f20841a.f(j0Var, null, h0VarA0, (i18 & 14) | i5.R0, 2);
                                    i18 &= -29360129;
                                    z12 = false;
                                    l5Var2 = l5VarF;
                                    z13 = true;
                                } else {
                                    z12 = false;
                                    z13 = true;
                                }
                                z14 = i16 != 0 ? z13 : z10;
                                l5Var4 = l5Var2;
                                g0Var2 = g0Var3;
                                i20 = i18;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 128) != 0) {
                                    i18 &= -29360129;
                                }
                                z14 = z10;
                                z12 = false;
                                l5Var4 = l5Var2;
                                i20 = i18;
                            }
                            float f13 = f11;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-2077912500, i20, -1, "androidx.compose.material3.carousel.Carousel (Carousel.kt:374)");
                            }
                            int i23 = ((i20 >> 9) & 14) | (i20 & org.objectweb.asm.w.Y1);
                            float fI = I(g8Var, u3Var, h0VarA0, i23);
                            float fH = H(g8Var, u3Var, h0VarA0, i23);
                            boolean z15 = (i20 & 896) == 256 ? true : z12;
                            Object objR0 = h0VarA0.r0();
                            if (z15 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                objR0 = new b0(function2, fI, fH);
                                h0VarA0.h0(objR0);
                            }
                            b0 b0Var = (b0) objR0;
                            t0.a aVar = new t0.a(b0Var);
                            if (u3Var == u3.Horizontal) {
                                h0VarA0.N(273387289);
                                f0 f0VarY = j0Var.y();
                                g8 g8VarJ = d8.j(0.0f, g8Var.d(), 0.0f, g8Var.a(), 5, null);
                                Object objR02 = h0VarA0.r0();
                                if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR02 = new l();
                                    h0VarA0.h0(objR02);
                                }
                                int i24 = i20;
                                androidx.compose.foundation.pager.k0.j(f0VarY, androidx.compose.ui.semantics.y.f(g0Var2, false, (Function1) objR02, 1, null), g8VarJ, b0Var, i14, f13, null, l5Var4, z14, false, null, null, aVar, null, androidx.compose.runtime.internal.a0.e(-1817116752, true, new a(j0Var, b0Var, function4), h0VarA0, 54), h0VarA0, (i24 & 57344) | ((i24 >> 3) & org.objectweb.asm.w.f117652d) | (i24 & 29360128) | (i24 & 234881024), 24576, 11840);
                                h0VarA0.J();
                            } else {
                                int i25 = i20;
                                if (u3Var == u3.Vertical) {
                                    h0VarA0.N(275178469);
                                    f0 f0VarY2 = j0Var.y();
                                    g8 g8VarJ2 = d8.j(d8.o(g8Var, (androidx.compose.ui.unit.x) h0VarA0.f0(o1.u())), 0.0f, d8.n(g8Var, (androidx.compose.ui.unit.x) h0VarA0.f0(o1.u())), 0.0f, 10, null);
                                    Object objR03 = h0VarA0.r0();
                                    if (objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR03 = new m();
                                        h0VarA0.h0(objR03);
                                    }
                                    androidx.compose.foundation.pager.k0.n(f0VarY2, androidx.compose.ui.semantics.y.f(g0Var2, false, (Function1) objR03, 1, null), g8VarJ2, b0Var, i10, f13, null, l5Var4, z14, false, null, null, aVar, null, androidx.compose.runtime.internal.a0.e(-1042567175, true, new b(j0Var, b0Var, function4), h0VarA0, 54), h0VarA0, (i25 & 57344) | ((i25 >> 3) & org.objectweb.asm.w.f117652d) | (i25 & 29360128) | (i25 & 234881024), 24576, 11840);
                                    h0VarA0.J();
                                } else {
                                    h0VarA0.N(276916918);
                                    h0VarA0.J();
                                }
                            }
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            f12 = f13;
                            l5Var3 = l5Var4;
                            z11 = z14;
                        } else {
                            h0VarA0.E();
                            z11 = z10;
                            l5Var3 = l5Var2;
                            f12 = f11;
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                            final androidx.compose.ui.g0 g0Var4 = g0Var2;
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.carousel.n
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return z.t(j0Var, u3Var, function2, g8Var, i10, g0Var4, f12, l5Var3, z11, function4, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i19 = i18 | 805306368;
                    i18 = i19;
                    if (h0VarA0.r((i18 & 306783379) != 306783378, i18 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i17 = i21;
                i18 = i13;
                if ((i12 & 512) != 0) {
                }
                i18 = i19;
                if (h0VarA0.r((i18 & 306783379) != 306783378, i18 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            f11 = f10;
            if ((i11 & 12582912) == 0) {
            }
            i16 = i12 & 256;
            if (i16 != 0) {
            }
            i17 = i21;
            i18 = i13;
            if ((i12 & 512) != 0) {
            }
            i18 = i19;
            if (h0VarA0.r((i18 & 306783379) != 306783378, i18 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i12 & 64;
        if (i15 == 0) {
        }
        f11 = f10;
        if ((i11 & 12582912) == 0) {
        }
        i16 = i12 & 256;
        if (i16 != 0) {
        }
        i17 = i21;
        i18 = i13;
        if ((i12 & 512) != 0) {
        }
        i18 = i19;
        if (h0VarA0.r((i18 & 306783379) != 306783378, i18 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35997k);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.n.f35988b.getClass();
        androidx.compose.ui.semantics.h0.U1(k0Var, androidx.compose.ui.semantics.n.f35997k);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t(j0 j0Var, u3 u3Var, Function2 function2, g8 g8Var, int i10, androidx.compose.ui.g0 g0Var, float f10, l5 l5Var, boolean z10, Function4 function4, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        q(j0Var, u3Var, function2, g8Var, i10, g0Var, f10, l5Var, z10, function4, h0Var, n6.a(i11 | 1), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f9  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void u(@qd.l final j0 j0Var, @qd.m androidx.compose.ui.g0 g0Var, float f10, float f11, @qd.m l5 l5Var, boolean z10, float f12, float f13, @qd.m g8 g8Var, @qd.l final Function4<? super f, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        float f14;
        int i14;
        float f15;
        l5 l5VarF;
        int i15;
        boolean z11;
        int i16;
        final float fC;
        int i17;
        int i18;
        int i19;
        int i20;
        final g8 g8Var2;
        final androidx.compose.ui.g0 g0Var3;
        final float f16;
        final l5 l5Var2;
        final boolean z12;
        androidx.compose.runtime.h0 h0Var2;
        final float f17;
        final float f18;
        o7 o7VarC0;
        j0 j0Var2;
        int i21;
        float f19;
        float f20;
        float f21;
        l5 l5Var3;
        androidx.compose.ui.g0 g0Var4;
        int i22;
        g8 g8VarF;
        final androidx.compose.ui.unit.e eVar;
        final float f22;
        boolean zM;
        Object objR0;
        float f23;
        float f24;
        float f25;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1493031269);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(j0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i23 = i11 & 2;
        if (i23 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= i5.R0;
            } else {
                if ((i10 & i5.R0) == 0) {
                    f14 = f10;
                    i12 |= h0VarA0.R(f14) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        f15 = f11;
                        i12 |= h0VarA0.R(f15) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            l5VarF = l5Var;
                            int i24 = h0VarA0.M(l5VarF) ? 16384 : 8192;
                            i12 |= i24;
                        } else {
                            l5VarF = l5Var;
                        }
                        i12 |= i24;
                    } else {
                        l5VarF = l5Var;
                    }
                    i15 = i11 & 32;
                    if (i15 == 0) {
                        i12 |= n.c.f61245m;
                    } else {
                        if ((196608 & i10) == 0) {
                            z11 = z10;
                            i12 |= h0VarA0.P(z11) ? 131072 : 65536;
                        }
                        i16 = i11 & 64;
                        if (i16 != 0) {
                            i12 |= 1572864;
                            fC = f12;
                        } else {
                            fC = f12;
                            if ((i10 & 1572864) == 0) {
                                i12 |= h0VarA0.R(fC) ? 1048576 : 524288;
                            }
                        }
                        i17 = i11 & 128;
                        if (i17 != 0) {
                            i12 |= 12582912;
                        } else if ((i10 & 12582912) == 0) {
                            i12 |= h0VarA0.R(f13) ? 8388608 : 4194304;
                        }
                        i18 = i11 & 256;
                        if (i18 != 0) {
                            i12 |= 100663296;
                        } else {
                            if ((i10 & 100663296) == 0) {
                                i19 = i18;
                                i12 |= h0VarA0.M(g8Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i20 = i12;
                            if ((i11 & 512) != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i20 |= h0VarA0.t0(function4) ? 536870912 : 268435456;
                                }
                                if (h0VarA0.r((i20 & 306783379) != 306783378, i20 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        androidx.compose.ui.g0 g0Var5 = i23 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        if (i13 != 0) {
                                            androidx.compose.ui.unit.i.f37235b.getClass();
                                            f14 = androidx.compose.ui.unit.i.f37238e;
                                        }
                                        if (i14 != 0) {
                                            f15 = 0;
                                        }
                                        if ((i11 & 16) != 0) {
                                            c cVar = c.f20841a;
                                            int i25 = (i20 & 14) | i5.R0;
                                            i21 = 0;
                                            j0Var2 = j0Var;
                                            i20 &= -57345;
                                            l5VarF = cVar.f(j0Var2, null, h0VarA0, i25, 2);
                                        } else {
                                            j0Var2 = j0Var;
                                            i21 = 0;
                                        }
                                        if (i15 != 0) {
                                            z11 = true;
                                        }
                                        if (i16 != 0) {
                                            fC = c.f20841a.c();
                                        }
                                        float fB = i17 != 0 ? c.f20841a.b() : f13;
                                        if (i19 != 0) {
                                            f21 = f15;
                                            g0Var4 = g0Var5;
                                            g8VarF = d8.f(i21);
                                            f19 = fB;
                                            f20 = fC;
                                            l5Var3 = l5VarF;
                                            i22 = i20;
                                            h0VarA0.i0();
                                            if (androidx.compose.runtime.j0.G()) {
                                                androidx.compose.runtime.j0.Q(1493031269, i22, -1, "androidx.compose.material3.carousel.HorizontalCenteredHeroCarousel (Carousel.kt:304)");
                                            }
                                            eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                                            u3 u3Var = u3.Horizontal;
                                            f22 = f20;
                                            zM = h0VarA0.M(eVar) | ((i22 & 896) != 256) | h0VarA0.t0(j0Var2) | ((i22 & 3670016) != 1048576) | ((i22 & 29360128) == 8388608);
                                            objR0 = h0VarA0.r0();
                                            if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                final j0 j0Var3 = j0Var2;
                                                final float f26 = f19;
                                                final float f27 = f14;
                                                objR0 = new Function2() { // from class: androidx.compose.material3.carousel.t
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj, Object obj2) {
                                                        return z.v(eVar, f27, j0Var3, f22, f26, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                                                    }
                                                };
                                                f23 = f27;
                                                f24 = f22;
                                                f25 = f26;
                                                h0VarA0.h0(objR0);
                                            } else {
                                                f24 = f22;
                                                f25 = f19;
                                                f23 = f14;
                                            }
                                            int i26 = i22 << 9;
                                            g8 g8Var3 = g8VarF;
                                            boolean z13 = z11;
                                            q(j0Var, u3Var, (Function2) objR0, g8Var3, 2, g0Var4, f21, l5Var3, z13, function4, h0VarA0, (i22 & 14) | 24624 | ((i22 >> 15) & 7168) | ((i22 << 12) & org.objectweb.asm.w.f117652d) | (i26 & 3670016) | (i26 & 29360128) | (i26 & 234881024) | (1879048192 & i22), 0);
                                            if (androidx.compose.runtime.j0.G()) {
                                                androidx.compose.runtime.j0.P();
                                            }
                                            h0Var2 = h0VarA0;
                                            g8Var2 = g8Var3;
                                            g0Var3 = g0Var4;
                                            f16 = f21;
                                            l5Var2 = l5Var3;
                                            z12 = z13;
                                            f17 = f23;
                                            fC = f24;
                                            f18 = f25;
                                        } else {
                                            f19 = fB;
                                            f20 = fC;
                                            f21 = f15;
                                            l5Var3 = l5VarF;
                                            g0Var4 = g0Var5;
                                            i22 = i20;
                                        }
                                    } else {
                                        h0VarA0.E();
                                        if ((i11 & 16) != 0) {
                                            i20 &= -57345;
                                        }
                                        j0Var2 = j0Var;
                                        g0Var4 = g0Var2;
                                        f20 = fC;
                                        f21 = f15;
                                        l5Var3 = l5VarF;
                                        i22 = i20;
                                        f19 = f13;
                                    }
                                    g8VarF = g8Var;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                                    u3 u3Var2 = u3.Horizontal;
                                    f22 = f20;
                                    zM = h0VarA0.M(eVar) | ((i22 & 896) != 256) | h0VarA0.t0(j0Var2) | ((i22 & 3670016) != 1048576) | ((i22 & 29360128) == 8388608);
                                    objR0 = h0VarA0.r0();
                                    if (zM) {
                                        final j0 j0Var32 = j0Var2;
                                        final float f262 = f19;
                                        final float f272 = f14;
                                        objR0 = new Function2() { // from class: androidx.compose.material3.carousel.t
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return z.v(eVar, f272, j0Var32, f22, f262, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                                            }
                                        };
                                        f23 = f272;
                                        f24 = f22;
                                        f25 = f262;
                                        h0VarA0.h0(objR0);
                                        int i262 = i22 << 9;
                                        g8 g8Var32 = g8VarF;
                                        boolean z132 = z11;
                                        q(j0Var, u3Var2, (Function2) objR0, g8Var32, 2, g0Var4, f21, l5Var3, z132, function4, h0VarA0, (i22 & 14) | 24624 | ((i22 >> 15) & 7168) | ((i22 << 12) & org.objectweb.asm.w.f117652d) | (i262 & 3670016) | (i262 & 29360128) | (i262 & 234881024) | (1879048192 & i22), 0);
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        h0Var2 = h0VarA0;
                                        g8Var2 = g8Var32;
                                        g0Var3 = g0Var4;
                                        f16 = f21;
                                        l5Var2 = l5Var3;
                                        z12 = z132;
                                        f17 = f23;
                                        fC = f24;
                                        f18 = f25;
                                    }
                                } else {
                                    h0VarA0.E();
                                    g8Var2 = g8Var;
                                    g0Var3 = g0Var2;
                                    f16 = f15;
                                    l5Var2 = l5VarF;
                                    z12 = z11;
                                    h0Var2 = h0VarA0;
                                    f17 = f14;
                                    f18 = f13;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.carousel.u
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return z.w(j0Var, g0Var3, f17, f16, l5Var2, z12, fC, f18, g8Var2, function4, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i20 |= 805306368;
                            if (h0VarA0.r((i20 & 306783379) != 306783378, i20 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i19 = i18;
                        i20 = i12;
                        if ((i11 & 512) != 0) {
                        }
                        if (h0VarA0.r((i20 & 306783379) != 306783378, i20 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    z11 = z10;
                    i16 = i11 & 64;
                    if (i16 != 0) {
                    }
                    i17 = i11 & 128;
                    if (i17 != 0) {
                    }
                    i18 = i11 & 256;
                    if (i18 != 0) {
                    }
                    i19 = i18;
                    i20 = i12;
                    if ((i11 & 512) != 0) {
                    }
                    if (h0VarA0.r((i20 & 306783379) != 306783378, i20 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                f15 = f11;
                if ((i10 & 24576) != 0) {
                }
                i15 = i11 & 32;
                if (i15 == 0) {
                }
                z11 = z10;
                i16 = i11 & 64;
                if (i16 != 0) {
                }
                i17 = i11 & 128;
                if (i17 != 0) {
                }
                i18 = i11 & 256;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i12;
                if ((i11 & 512) != 0) {
                }
                if (h0VarA0.r((i20 & 306783379) != 306783378, i20 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            f14 = f10;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            f15 = f11;
            if ((i10 & 24576) != 0) {
            }
            i15 = i11 & 32;
            if (i15 == 0) {
            }
            z11 = z10;
            i16 = i11 & 64;
            if (i16 != 0) {
            }
            i17 = i11 & 128;
            if (i17 != 0) {
            }
            i18 = i11 & 256;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i12;
            if ((i11 & 512) != 0) {
            }
            if (h0VarA0.r((i20 & 306783379) != 306783378, i20 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        f14 = f10;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        f15 = f11;
        if ((i10 & 24576) != 0) {
        }
        i15 = i11 & 32;
        if (i15 == 0) {
        }
        z11 = z10;
        i16 = i11 & 64;
        if (i16 != 0) {
        }
        i17 = i11 & 128;
        if (i17 != 0) {
        }
        i18 = i11 & 256;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i12;
        if ((i11 & 512) != 0) {
        }
        if (h0VarA0.r((i20 & 306783379) != 306783378, i20 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p0 v(androidx.compose.ui.unit.e eVar, float f10, j0 j0Var, float f11, float f12, float f13, float f14) {
        return w0.h(eVar, f13, !Float.isNaN(f10) ? Float.valueOf(eVar.va(f10)) : null, f14, ((Number) ((Function0) j0Var.y().h1().getValue()).invoke()).intValue(), true, eVar.va(f11), eVar.va(f12));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit w(j0 j0Var, androidx.compose.ui.g0 g0Var, float f10, float f11, l5 l5Var, boolean z10, float f12, float f13, g8 g8Var, Function4 function4, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        u(j0Var, g0Var, f10, f11, l5Var, z10, f12, f13, g8Var, function4, h0Var, n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void x(@qd.l final j0 j0Var, final float f10, @qd.m androidx.compose.ui.g0 g0Var, float f11, @qd.m l5 l5Var, boolean z10, float f12, float f13, @qd.m g8 g8Var, @qd.l final Function4<? super f, ? super Integer, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function4, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        float f14;
        l5 l5Var2;
        int i14;
        boolean z11;
        int i15;
        final float f15;
        int i16;
        int i17;
        int i18;
        int i19;
        final l5 l5Var3;
        float f16;
        float f17;
        boolean z12;
        final g8 g8Var2;
        o7 o7VarC0;
        j0 j0Var2;
        int i20;
        l5 l5VarF;
        float fC;
        l5 l5Var4;
        float f18;
        androidx.compose.ui.g0 g0Var3;
        int i21;
        g8 g8VarF;
        final androidx.compose.ui.unit.e eVar;
        boolean zM;
        Object objR0;
        float f19;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-221490402);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(j0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= h0VarA0.R(f10) ? 32 : 16;
        }
        int i22 = i11 & 4;
        if (i22 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    f14 = f11;
                    i12 |= h0VarA0.R(f14) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        l5Var2 = l5Var;
                        int i23 = h0VarA0.M(l5Var2) ? 16384 : 8192;
                        i12 |= i23;
                    } else {
                        l5Var2 = l5Var;
                    }
                    i12 |= i23;
                } else {
                    l5Var2 = l5Var;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        z11 = z10;
                        i12 |= h0VarA0.P(z11) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                        f15 = f12;
                    } else {
                        f15 = f12;
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.R(f15) ? 1048576 : 524288;
                        }
                    }
                    i16 = i11 & 128;
                    if (i16 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.R(f13) ? 8388608 : 4194304;
                    }
                    i17 = i11 & 256;
                    if (i17 == 0) {
                        i12 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i18 = i17;
                            i12 |= h0VarA0.M(g8Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i19 = i12;
                        if ((i11 & 512) == 0) {
                            if ((i10 & 805306368) == 0) {
                                i19 |= h0VarA0.t0(function4) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
                                h0VarA0.E();
                                l5Var3 = l5Var;
                                f16 = f13;
                                f17 = f14;
                                z12 = z11;
                                g8Var2 = g8Var;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var4 = i22 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (i13 != 0) {
                                        f14 = 0;
                                    }
                                    if ((i11 & 16) != 0) {
                                        c cVar = c.f20841a;
                                        int i24 = (i19 & 14) | i5.R0;
                                        j0Var2 = j0Var;
                                        i19 &= -57345;
                                        l5VarF = cVar.f(j0Var2, null, h0VarA0, i24, 2);
                                        i20 = 0;
                                    } else {
                                        j0Var2 = j0Var;
                                        i20 = 0;
                                        l5VarF = l5Var;
                                    }
                                    if (i14 != 0) {
                                        z11 = true;
                                    }
                                    fC = i15 != 0 ? c.f20841a.c() : f15;
                                    float fB = i16 != 0 ? c.f20841a.b() : f13;
                                    if (i18 != 0) {
                                        float f20 = f14;
                                        g8VarF = d8.f(i20);
                                        f17 = f20;
                                        l5Var4 = l5VarF;
                                        f18 = fB;
                                        z12 = z11;
                                        g0Var3 = g0Var4;
                                        i21 = i19;
                                        h0VarA0.i0();
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(-221490402, i21, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:120)");
                                        }
                                        eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                                        u3 u3Var = u3.Horizontal;
                                        zM = ((i21 & org.objectweb.asm.w.Y1) != 32) | h0VarA0.M(eVar) | h0VarA0.t0(j0Var2) | ((i21 & 3670016) != 1048576) | ((i21 & 29360128) == 8388608);
                                        objR0 = h0VarA0.r0();
                                        if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            final j0 j0Var3 = j0Var2;
                                            final float f21 = f18;
                                            final float f22 = fC;
                                            objR0 = new Function2() { // from class: androidx.compose.material3.carousel.x
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return z.z(eVar, f10, j0Var3, f22, f21, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                                                }
                                            };
                                            f19 = f22;
                                            f16 = f21;
                                            h0VarA0.h0(objR0);
                                        } else {
                                            f16 = f18;
                                            f19 = fC;
                                        }
                                        int i25 = i21 << 9;
                                        g8 g8Var3 = g8VarF;
                                        q(j0Var, u3Var, (Function2) objR0, g8Var3, 2, g0Var3, f17, l5Var4, z12, function4, h0VarA0, (i21 & 14) | 24624 | ((i21 >> 15) & 7168) | (458752 & i25) | (i25 & 3670016) | (i25 & 29360128) | (i25 & 234881024) | (1879048192 & i21), 0);
                                        h0VarA0 = h0VarA0;
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        g8Var2 = g8Var3;
                                        g0Var2 = g0Var3;
                                        l5Var3 = l5Var4;
                                        f15 = f19;
                                    } else {
                                        l5Var4 = l5VarF;
                                        f18 = fB;
                                        f17 = f14;
                                        z12 = z11;
                                        g0Var3 = g0Var4;
                                        i21 = i19;
                                    }
                                } else {
                                    h0VarA0.E();
                                    if ((i11 & 16) != 0) {
                                        i19 &= -57345;
                                    }
                                    j0Var2 = j0Var;
                                    g0Var3 = g0Var2;
                                    fC = f15;
                                    f17 = f14;
                                    l5Var4 = l5Var2;
                                    z12 = z11;
                                    i21 = i19;
                                    f18 = f13;
                                }
                                g8VarF = g8Var;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                eVar = (androidx.compose.ui.unit.e) h0VarA0.f0(o1.m());
                                u3 u3Var2 = u3.Horizontal;
                                zM = ((i21 & org.objectweb.asm.w.Y1) != 32) | h0VarA0.M(eVar) | h0VarA0.t0(j0Var2) | ((i21 & 3670016) != 1048576) | ((i21 & 29360128) == 8388608);
                                objR0 = h0VarA0.r0();
                                if (zM) {
                                    final j0 j0Var32 = j0Var2;
                                    final float f212 = f18;
                                    final float f222 = fC;
                                    objR0 = new Function2() { // from class: androidx.compose.material3.carousel.x
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return z.z(eVar, f10, j0Var32, f222, f212, ((Float) obj).floatValue(), ((Float) obj2).floatValue());
                                        }
                                    };
                                    f19 = f222;
                                    f16 = f212;
                                    h0VarA0.h0(objR0);
                                    int i252 = i21 << 9;
                                    g8 g8Var32 = g8VarF;
                                    q(j0Var, u3Var2, (Function2) objR0, g8Var32, 2, g0Var3, f17, l5Var4, z12, function4, h0VarA0, (i21 & 14) | 24624 | ((i21 >> 15) & 7168) | (458752 & i252) | (i252 & 3670016) | (i252 & 29360128) | (i252 & 234881024) | (1879048192 & i21), 0);
                                    h0VarA0 = h0VarA0;
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    g8Var2 = g8Var32;
                                    g0Var2 = g0Var3;
                                    l5Var3 = l5Var4;
                                    f15 = f19;
                                }
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                                final androidx.compose.ui.g0 g0Var5 = g0Var2;
                                final float f23 = f17;
                                final boolean z13 = z12;
                                final float f24 = f16;
                                ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.carousel.j
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return z.A(j0Var, f10, g0Var5, f23, l5Var3, z13, f15, f24, g8Var2, function4, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i19 |= 805306368;
                        if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i17;
                    i19 = i12;
                    if ((i11 & 512) == 0) {
                    }
                    if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                z11 = z10;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                i16 = i11 & 128;
                if (i16 == 0) {
                }
                i17 = i11 & 256;
                if (i17 == 0) {
                }
                i18 = i17;
                i19 = i12;
                if ((i11 & 512) == 0) {
                }
                if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            f14 = f11;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            z11 = z10;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            i16 = i11 & 128;
            if (i16 == 0) {
            }
            i17 = i11 & 256;
            if (i17 == 0) {
            }
            i18 = i17;
            i19 = i12;
            if ((i11 & 512) == 0) {
            }
            if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        f14 = f11;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        z11 = z10;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        i16 = i11 & 128;
        if (i16 == 0) {
        }
        i17 = i11 & 256;
        if (i17 == 0) {
        }
        i18 = i17;
        i19 = i12;
        if ((i11 & 512) == 0) {
        }
        if (h0VarA0.r((i19 & 306783379) == 306783378, i19 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00ff  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @af
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Kept for binary compatibility")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void y(final j0 j0Var, final float f10, androidx.compose.ui.g0 g0Var, float f11, l5 l5Var, float f12, float f13, g8 g8Var, final Function4 function4, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        j0 j0Var2;
        int i12;
        float f14;
        int i13;
        float f15;
        l5 l5Var2;
        int i14;
        float fC;
        int i15;
        int i16;
        float fB;
        int i17;
        int i18;
        final androidx.compose.ui.g0 g0Var2;
        final g8 g8Var2;
        androidx.compose.runtime.h0 h0Var2;
        final float f16;
        final l5 l5Var3;
        final float f17;
        final float f18;
        o7 o7VarC0;
        int i19;
        androidx.compose.ui.g0 g0Var3;
        int i20;
        float f19;
        l5 l5Var4;
        float f20;
        float f21;
        int i21;
        g8 g8VarF;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-118598974);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            j0Var2 = j0Var;
        } else {
            j0Var2 = j0Var;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(j0Var2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            f14 = f10;
        } else {
            f14 = f10;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.R(f14) ? 32 : 16;
            }
        }
        int i22 = i11 & 4;
        if (i22 != 0) {
            i12 |= i5.R0;
        } else {
            if ((i10 & i5.R0) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 == 0) {
                i12 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    f15 = f11;
                    i12 |= h0VarA0.R(f15) ? 2048 : 1024;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        l5Var2 = l5Var;
                        int i23 = h0VarA0.M(l5Var2) ? 16384 : 8192;
                        i12 |= i23;
                    } else {
                        l5Var2 = l5Var;
                    }
                    i12 |= i23;
                } else {
                    l5Var2 = l5Var;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((i10 & n.c.f61245m) == 0) {
                        fC = f12;
                        i12 |= h0VarA0.R(fC) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                        i16 = 196608;
                        fB = f13;
                    } else {
                        i16 = 196608;
                        fB = f13;
                        if ((i10 & 1572864) == 0) {
                            i12 |= h0VarA0.R(fB) ? 1048576 : 524288;
                        }
                    }
                    i17 = i11 & 128;
                    if (i17 == 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.M(g8Var) ? 8388608 : 4194304;
                    }
                    if ((i11 & 256) != 0) {
                        if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function4) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        i18 = i12;
                        if (h0VarA0.r((i18 & 38347923) != 38347922, i18 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i22 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                float f22 = i13 != 0 ? 0 : f15;
                                if ((i11 & 16) != 0) {
                                    j0 j0Var3 = j0Var2;
                                    i19 = 0;
                                    l5 l5VarF = c.f20841a.f(j0Var3, null, h0VarA0, (i18 & 14) | i5.R0, 2);
                                    i18 &= -57345;
                                    l5Var2 = l5VarF;
                                } else {
                                    i19 = 0;
                                }
                                if (i14 != 0) {
                                    fC = c.f20841a.c();
                                }
                                if (i15 != 0) {
                                    fB = c.f20841a.b();
                                }
                                if (i17 != 0) {
                                    float f23 = fC;
                                    g0Var3 = g0Var4;
                                    i20 = i18;
                                    f19 = f23;
                                    l5Var4 = l5Var2;
                                    f20 = fB;
                                    f21 = f22;
                                    g8VarF = d8.f(i19);
                                    i21 = -118598974;
                                } else {
                                    float f24 = fC;
                                    g0Var3 = g0Var4;
                                    i20 = i18;
                                    f19 = f24;
                                    l5Var4 = l5Var2;
                                    f20 = fB;
                                    f21 = f22;
                                    i21 = -118598974;
                                    g8VarF = g8Var;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i18 &= -57345;
                                }
                                g8VarF = g8Var;
                                f21 = f15;
                                l5Var4 = l5Var2;
                                f20 = fB;
                                i20 = i18;
                                i21 = -118598974;
                                f19 = fC;
                                g0Var3 = g0Var;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i21, i20, -1, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:165)");
                            }
                            int i24 = (i20 & 14) | i16 | (i20 & org.objectweb.asm.w.Y1) | (i20 & 896) | (i20 & 7168) | (57344 & i20);
                            int i25 = i20 << 3;
                            x(j0Var, f14, g0Var3, f21, l5Var4, true, f19, f20, g8VarF, function4, h0VarA0, i24 | (3670016 & i25) | (29360128 & i25) | (234881024 & i25) | (i25 & androidx.media3.common.z.J), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0Var2 = h0VarA0;
                            g0Var2 = g0Var3;
                            f16 = f21;
                            l5Var3 = l5Var4;
                            f18 = f19;
                            f17 = f20;
                            g8Var2 = g8VarF;
                        } else {
                            h0VarA0.E();
                            g0Var2 = g0Var;
                            g8Var2 = g8Var;
                            h0Var2 = h0VarA0;
                            f16 = f15;
                            l5Var3 = l5Var2;
                            f17 = fB;
                            f18 = fC;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.carousel.o
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return z.B(j0Var, f10, g0Var2, f16, l5Var3, f18, f17, g8Var2, function4, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    i18 = i12;
                    if (h0VarA0.r((i18 & 38347923) != 38347922, i18 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                fC = f12;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                i17 = i11 & 128;
                if (i17 == 0) {
                }
                if ((i11 & 256) != 0) {
                }
                i18 = i12;
                if (h0VarA0.r((i18 & 38347923) != 38347922, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            f15 = f11;
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            fC = f12;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            i17 = i11 & 128;
            if (i17 == 0) {
            }
            if ((i11 & 256) != 0) {
            }
            i18 = i12;
            if (h0VarA0.r((i18 & 38347923) != 38347922, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i13 = i11 & 8;
        if (i13 == 0) {
        }
        f15 = f11;
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        fC = f12;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        i17 = i11 & 128;
        if (i17 == 0) {
        }
        if ((i11 & 256) != 0) {
        }
        i18 = i12;
        if (h0VarA0.r((i18 & 38347923) != 38347922, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final p0 z(androidx.compose.ui.unit.e eVar, float f10, j0 j0Var, float f11, float f12, float f13, float f14) {
        return w0.j(eVar, f13, eVar.va(f10), f14, ((Number) ((Function0) j0Var.y().h1().getValue()).invoke()).intValue(), eVar.va(f11), eVar.va(f12));
    }
}