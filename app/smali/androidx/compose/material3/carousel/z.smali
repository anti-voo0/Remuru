.class public final Landroidx/compose/material3/carousel/z;
.super Ljava/lang/Object;
.source "Carousel.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,865:1\n113#2:866\n113#2:867\n113#2:875\n113#2:876\n113#2:877\n113#2:878\n113#2:886\n113#2:887\n113#2:888\n113#2:889\n113#2:897\n113#2:923\n97#2:924\n75#3:868\n75#3:879\n75#3:890\n75#3:910\n75#3:911\n75#3:918\n75#3:919\n75#3:921\n75#3:922\n1282#4,6:869\n1282#4,6:880\n1282#4,6:891\n1282#4,6:898\n1282#4,6:904\n1282#4,6:912\n1#5:920\n61#6:925\n61#6:928\n57#6:931\n61#6:934\n57#6:951\n61#6:954\n70#7:926\n70#7:929\n60#7:932\n70#7:935\n60#7:952\n70#7:955\n53#7,3:958\n53#7,3:962\n22#8:927\n22#8:930\n22#8:933\n22#8:936\n22#8:953\n2318#9,14:937\n1863#9:956\n1864#9:965\n30#10:957\n30#10:961\n*S KotlinDebug\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt\n*L\n113#1:866\n119#1:867\n158#1:875\n163#1:876\n213#1:877\n216#1:878\n252#1:886\n254#1:887\n297#1:888\n303#1:889\n370#1:897\n707#1:923\n315#1:924\n122#1:868\n219#1:879\n306#1:890\n435#1:910\n436#1:911\n482#1:918\n485#1:919\n494#1:921\n497#1:922\n126#1:869,6\n223#1:880,6\n310#1:891,6\n379#1:898,6\n400#1:904,6\n444#1:912,6\n654#1:925\n656#1:928\n658#1:931\n660#1:934\n676#1:951\n676#1:954\n654#1:926\n656#1:929\n658#1:932\n660#1:935\n676#1:952\n676#1:955\n718#1:958,3\n719#1:962,3\n654#1:927\n656#1:930\n658#1:933\n660#1:936\n676#1:953\n671#1:937,14\n715#1:956\n715#1:965\n718#1:957\n719#1:961\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u0098\u0001\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\u000c\u0008\u0012\u0012\u0008\u0008\u0013\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00150\u000f\u00a2\u0006\u0002\u0008\u0016\u00a2\u0006\u0002\u0008\u0017H\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u008e\u0001\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\u000c\u0008\u0012\u0012\u0008\u0008\u0013\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00150\u000f\u00a2\u0006\u0002\u0008\u0016\u00a2\u0006\u0002\u0008\u0017H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u0084\u0001\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\u000c\u0008\u0012\u0012\u0008\u0008\u0013\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00150\u000f\u00a2\u0006\u0002\u0008\u0016\u00a2\u0006\u0002\u0008\u0017H\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u001f\u001az\u0010 \u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\u000c\u0008\u0012\u0012\u0008\u0008\u0013\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00150\u000f\u00a2\u0006\u0002\u0008\u0016\u00a2\u0006\u0002\u0008\u0017H\u0007\u00a2\u0006\u0004\u0008 \u0010!\u001a\u009a\u0001\u0010#\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\"\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\u000c\u0008\u0012\u0012\u0008\u0008\u0013\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00150\u000f\u00a2\u0006\u0002\u0008\u0016\u00a2\u0006\u0002\u0008\u0017H\u0007\u00a2\u0006\u0004\u0008#\u0010$\u001a\u00c2\u0001\u0010,\u001a\u00020\u00152\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010&\u001a\u00020%26\u0010*\u001a2\u0012\u0013\u0012\u00110\'\u00a2\u0006\u000c\u0008\u0012\u0012\u0008\u0008\u0013\u0012\u0004\u0008\u0008((\u0012\u0013\u0012\u00110\'\u00a2\u0006\u000c\u0008\u0012\u0012\u0008\u0008\u0013\u0012\u0004\u0008\u0008(\u0006\u0012\u0004\u0012\u00020)0\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010+\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t21\u0010\u0018\u001a-\u0012\u0004\u0012\u00020\u0010\u0012\u0013\u0012\u00110\u0011\u00a2\u0006\u000c\u0008\u0012\u0012\u0008\u0008\u0013\u0012\u0004\u0008\u0008(\u0014\u0012\u0004\u0012\u00020\u00150\u000f\u00a2\u0006\u0002\u0008\u0016\u00a2\u0006\u0002\u0008\u0017H\u0001\u00a2\u0006\u0004\u0008,\u0010-\u001a\u001b\u0010.\u001a\u00020\'*\u00020\r2\u0006\u0010&\u001a\u00020%H\u0003\u00a2\u0006\u0004\u0008.\u0010/\u001a\u001b\u00100\u001a\u00020\'*\u00020\r2\u0006\u0010&\u001a\u00020%H\u0003\u00a2\u0006\u0004\u00080\u0010/\u001aA\u00109\u001a\u00020\u0004*\u00020\u00042\u0006\u00101\u001a\u00020\u00112\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u00104\u001a\u0008\u0012\u0004\u0012\u000203022\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207H\u0000\u00a2\u0006\u0004\u00089\u0010:\u001a7\u0010@\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010<\u001a\u00020;2\u0008\u0008\u0002\u0010>\u001a\u00020=2\u0008\u0008\u0002\u0010?\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008@\u0010A\u001a\u001f\u0010B\u001a\u00020\'2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00104\u001a\u000203H\u0000\u00a2\u0006\u0004\u0008B\u0010C\u001a\u001f\u0010D\u001a\u00020\'2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00104\u001a\u000203H\u0001\u00a2\u0006\u0004\u0008D\u0010C\u001a\'\u0010I\u001a\u00020\'2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020E2\u0006\u0010H\u001a\u00020\'H\u0002\u00a2\u0006\u0004\u0008I\u0010J\u00a8\u0006K"
    }
    d2 = {
        "Landroidx/compose/material3/carousel/j0;",
        "state",
        "Landroidx/compose/ui/unit/i;",
        "preferredItemWidth",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "itemSpacing",
        "Landroidx/compose/foundation/gestures/l5;",
        "flingBehavior",
        "",
        "userScrollEnabled",
        "minSmallItemWidth",
        "maxSmallItemWidth",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "Lkotlin/Function2;",
        "Landroidx/compose/material3/carousel/f;",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "itemIndex",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "x",
        "(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V",
        "y",
        "(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;FFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V",
        "itemWidth",
        "D",
        "(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V",
        "C",
        "(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V",
        "maxItemWidth",
        "u",
        "(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "",
        "availableSpace",
        "Landroidx/compose/material3/carousel/p0;",
        "keylineList",
        "maxNonFocalVisibleItemCount",
        "q",
        "(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V",
        "I",
        "(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)F",
        "H",
        "index",
        "Lkotlin/Function0;",
        "Landroidx/compose/material3/carousel/y0;",
        "strategy",
        "Landroidx/compose/material3/carousel/e;",
        "carouselItemDrawInfo",
        "Landroidx/compose/ui/graphics/j5;",
        "clipShape",
        "L",
        "(Landroidx/compose/ui/g0;ILandroidx/compose/material3/carousel/j0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/material3/carousel/b0;",
        "pageSize",
        "Landroidx/compose/ui/graphics/h2;",
        "strokeColor",
        "strokeWidth",
        "Q",
        "(Landroidx/compose/ui/g0;Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/b0;JF)Landroidx/compose/ui/g0;",
        "J",
        "(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;)F",
        "K",
        "Landroidx/compose/material3/carousel/o0;",
        "before",
        "after",
        "unadjustedOffset",
        "T",
        "(Landroidx/compose/material3/carousel/o0;Landroidx/compose/material3/carousel/o0;F)F",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nCarousel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 7 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 8 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 10 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n*L\n1#1,865:1\n113#2:866\n113#2:867\n113#2:875\n113#2:876\n113#2:877\n113#2:878\n113#2:886\n113#2:887\n113#2:888\n113#2:889\n113#2:897\n113#2:923\n97#2:924\n75#3:868\n75#3:879\n75#3:890\n75#3:910\n75#3:911\n75#3:918\n75#3:919\n75#3:921\n75#3:922\n1282#4,6:869\n1282#4,6:880\n1282#4,6:891\n1282#4,6:898\n1282#4,6:904\n1282#4,6:912\n1#5:920\n61#6:925\n61#6:928\n57#6:931\n61#6:934\n57#6:951\n61#6:954\n70#7:926\n70#7:929\n60#7:932\n70#7:935\n60#7:952\n70#7:955\n53#7,3:958\n53#7,3:962\n22#8:927\n22#8:930\n22#8:933\n22#8:936\n22#8:953\n2318#9,14:937\n1863#9:956\n1864#9:965\n30#10:957\n30#10:961\n*S KotlinDebug\n*F\n+ 1 Carousel.kt\nandroidx/compose/material3/carousel/CarouselKt\n*L\n113#1:866\n119#1:867\n158#1:875\n163#1:876\n213#1:877\n216#1:878\n252#1:886\n254#1:887\n297#1:888\n303#1:889\n370#1:897\n707#1:923\n315#1:924\n122#1:868\n219#1:879\n306#1:890\n435#1:910\n436#1:911\n482#1:918\n485#1:919\n494#1:921\n497#1:922\n126#1:869,6\n223#1:880,6\n310#1:891,6\n379#1:898,6\n400#1:904,6\n444#1:912,6\n654#1:925\n656#1:928\n658#1:931\n660#1:934\n676#1:951\n676#1:954\n654#1:926\n656#1:929\n658#1:932\n660#1:935\n676#1:952\n676#1:955\n718#1:958,3\n719#1:962,3\n654#1:927\n656#1:930\n658#1:933\n660#1:936\n676#1:953\n671#1:937,14\n715#1:956\n715#1:965\n718#1:957\n719#1:961\n*E\n"
    }
.end annotation


# direct methods
.method private static final A(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    or-int/lit8 v0, p10, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v12

    .line 7
    move-object v1, p0

    .line 8
    move v2, p1

    .line 9
    move-object/from16 v3, p2

    .line 11
    move/from16 v4, p3

    .line 13
    move-object/from16 v5, p4

    .line 15
    move/from16 v6, p5

    .line 17
    move/from16 v7, p6

    .line 19
    move/from16 v8, p7

    .line 21
    move-object/from16 v9, p8

    .line 23
    move-object/from16 v10, p9

    .line 25
    move/from16 v13, p11

    .line 27
    move-object/from16 v11, p12

    .line 29
    invoke-static/range {v1 .. v13}, Landroidx/compose/material3/carousel/z;->x(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method private static final B(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;FFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move-object v1, p0

    .line 8
    move v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move/from16 v4, p3

    .line 12
    move-object/from16 v5, p4

    .line 14
    move/from16 v6, p5

    .line 16
    move/from16 v7, p6

    .line 18
    move-object/from16 v8, p7

    .line 20
    move-object/from16 v9, p8

    .line 22
    move/from16 v12, p10

    .line 24
    move-object/from16 v10, p11

    .line 26
    invoke-static/range {v1 .. v12}, Landroidx/compose/material3/carousel/z;->y(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;FFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method public static final C(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V
    .locals 20
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Kept for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v8, p8

    .line 3
    const v0, -0x7809edb5

    .line 6
    move-object/from16 v1, p7

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p9, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v2, v8, 0x6

    .line 18
    move-object/from16 v9, p0

    .line 20
    goto :goto_1

    .line 21
    :cond_0
    and-int/lit8 v2, v8, 0x6

    .line 23
    move-object/from16 v9, p0

    .line 25
    if-nez v2, :cond_2

    .line 27
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v2

    .line 31
    if-eqz v2, :cond_1

    .line 33
    const/4 v2, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v2, 0x2

    .line 36
    :goto_0
    or-int/2addr v2, v8

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v8

    .line 39
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 41
    if-eqz v3, :cond_3

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    move/from16 v10, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v3, v8, 0x30

    .line 50
    move/from16 v10, p1

    .line 52
    if-nez v3, :cond_5

    .line 54
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 57
    move-result v3

    .line 58
    if-eqz v3, :cond_4

    .line 60
    const/16 v3, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v3, 0x10

    .line 65
    :goto_2
    or-int/2addr v2, v3

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v3, p9, 0x4

    .line 68
    if-eqz v3, :cond_7

    .line 70
    or-int/lit16 v2, v2, 0x180

    .line 72
    :cond_6
    move-object/from16 v4, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v4, v8, 0x180

    .line 77
    if-nez v4, :cond_6

    .line 79
    move-object/from16 v4, p2

    .line 81
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_8

    .line 87
    const/16 v5, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v5, 0x80

    .line 92
    :goto_4
    or-int/2addr v2, v5

    .line 93
    :goto_5
    and-int/lit8 v5, p9, 0x8

    .line 95
    if-eqz v5, :cond_a

    .line 97
    or-int/lit16 v2, v2, 0xc00

    .line 99
    :cond_9
    move/from16 v6, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v6, v8, 0xc00

    .line 104
    if-nez v6, :cond_9

    .line 106
    move/from16 v6, p3

    .line 108
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 111
    move-result v7

    .line 112
    if-eqz v7, :cond_b

    .line 114
    const/16 v7, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v7, 0x400

    .line 119
    :goto_6
    or-int/2addr v2, v7

    .line 120
    :goto_7
    and-int/lit16 v7, v8, 0x6000

    .line 122
    if-nez v7, :cond_e

    .line 124
    and-int/lit8 v7, p9, 0x10

    .line 126
    if-nez v7, :cond_c

    .line 128
    move-object/from16 v7, p4

    .line 130
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v11

    .line 134
    if-eqz v11, :cond_d

    .line 136
    const/16 v11, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v7, p4

    .line 141
    :cond_d
    const/16 v11, 0x2000

    .line 143
    :goto_8
    or-int/2addr v2, v11

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v7, p4

    .line 147
    :goto_9
    and-int/lit8 v11, p9, 0x20

    .line 149
    const/high16 v12, 0x30000

    .line 151
    if-eqz v11, :cond_10

    .line 153
    or-int/2addr v2, v12

    .line 154
    :cond_f
    move-object/from16 v13, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int v13, v8, v12

    .line 159
    if-nez v13, :cond_f

    .line 161
    move-object/from16 v13, p5

    .line 163
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 166
    move-result v14

    .line 167
    if-eqz v14, :cond_11

    .line 169
    const/high16 v14, 0x20000

    .line 171
    goto :goto_a

    .line 172
    :cond_11
    const/high16 v14, 0x10000

    .line 174
    :goto_a
    or-int/2addr v2, v14

    .line 175
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 177
    const/high16 v15, 0x180000

    .line 179
    if-eqz v14, :cond_13

    .line 181
    or-int/2addr v2, v15

    .line 182
    :cond_12
    move-object/from16 v14, p6

    .line 184
    goto :goto_d

    .line 185
    :cond_13
    and-int v14, v8, v15

    .line 187
    if-nez v14, :cond_12

    .line 189
    move-object/from16 v14, p6

    .line 191
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 194
    move-result v15

    .line 195
    if-eqz v15, :cond_14

    .line 197
    const/high16 v15, 0x100000

    .line 199
    goto :goto_c

    .line 200
    :cond_14
    const/high16 v15, 0x80000

    .line 202
    :goto_c
    or-int/2addr v2, v15

    .line 203
    :goto_d
    const v15, 0x92493

    .line 206
    and-int/2addr v15, v2

    .line 207
    move/from16 p7, v12

    .line 209
    const v12, 0x92492

    .line 212
    const/4 v0, 0x0

    .line 213
    if-eq v15, v12, :cond_15

    .line 215
    const/4 v12, 0x1

    .line 216
    goto :goto_e

    .line 217
    :cond_15
    move v12, v0

    .line 218
    :goto_e
    and-int/lit8 v15, v2, 0x1

    .line 220
    invoke-interface {v1, v12, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 223
    move-result v12

    .line 224
    if-eqz v12, :cond_1f

    .line 226
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 229
    and-int/lit8 v12, v8, 0x1

    .line 231
    const v15, -0xe001

    .line 234
    if-eqz v12, :cond_18

    .line 236
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 239
    move-result v12

    .line 240
    if-eqz v12, :cond_16

    .line 242
    goto :goto_11

    .line 243
    :cond_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 246
    and-int/lit8 v0, p9, 0x10

    .line 248
    if-eqz v0, :cond_17

    .line 250
    and-int/2addr v2, v15

    .line 251
    :cond_17
    move-object v11, v4

    .line 252
    :goto_f
    move v12, v6

    .line 253
    move-object v15, v13

    .line 254
    :goto_10
    move-object v13, v7

    .line 255
    goto :goto_13

    .line 256
    :cond_18
    :goto_11
    if-eqz v3, :cond_19

    .line 258
    sget-object v3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 260
    goto :goto_12

    .line 261
    :cond_19
    move-object v3, v4

    .line 262
    :goto_12
    if-eqz v5, :cond_1a

    .line 264
    int-to-float v4, v0

    .line 265
    move v6, v4

    .line 266
    :cond_1a
    and-int/lit8 v4, p9, 0x10

    .line 268
    if-eqz v4, :cond_1b

    .line 270
    sget-object v4, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 272
    const/4 v5, 0x6

    .line 273
    invoke-virtual {v4, v1, v5}, Landroidx/compose/material3/carousel/c;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/l5;

    .line 276
    move-result-object v4

    .line 277
    and-int/2addr v2, v15

    .line 278
    move-object v7, v4

    .line 279
    :cond_1b
    if-eqz v11, :cond_1c

    .line 281
    int-to-float v0, v0

    .line 282
    invoke-static {v0}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 285
    move-result-object v0

    .line 286
    move-object v15, v0

    .line 287
    move-object v11, v3

    .line 288
    move v12, v6

    .line 289
    goto :goto_10

    .line 290
    :cond_1c
    move-object v11, v3

    .line 291
    goto :goto_f

    .line 292
    :goto_13
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 295
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 298
    move-result v0

    .line 299
    if-eqz v0, :cond_1d

    .line 301
    const/4 v0, -0x1

    .line 302
    const-string v3, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:256)"

    .line 304
    const v4, -0x7809edb5

    .line 307
    invoke-static {v4, v2, v0, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 310
    :cond_1d
    and-int/lit8 v0, v2, 0xe

    .line 312
    or-int v0, v0, p7

    .line 314
    and-int/lit8 v3, v2, 0x70

    .line 316
    or-int/2addr v0, v3

    .line 317
    and-int/lit16 v3, v2, 0x380

    .line 319
    or-int/2addr v0, v3

    .line 320
    and-int/lit16 v3, v2, 0x1c00

    .line 322
    or-int/2addr v0, v3

    .line 323
    const v3, 0xe000

    .line 326
    and-int/2addr v3, v2

    .line 327
    or-int/2addr v0, v3

    .line 328
    shl-int/lit8 v2, v2, 0x3

    .line 330
    const/high16 v3, 0x380000

    .line 332
    and-int/2addr v3, v2

    .line 333
    or-int/2addr v0, v3

    .line 334
    const/high16 v3, 0x1c00000

    .line 336
    and-int/2addr v2, v3

    .line 337
    or-int v18, v0, v2

    .line 339
    const/16 v19, 0x0

    .line 341
    const/4 v14, 0x1

    .line 342
    move-object/from16 v16, p6

    .line 344
    move-object/from16 v17, v1

    .line 346
    invoke-static/range {v9 .. v19}, Landroidx/compose/material3/carousel/z;->D(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 349
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 352
    move-result v0

    .line 353
    if-eqz v0, :cond_1e

    .line 355
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 358
    :cond_1e
    move-object v3, v11

    .line 359
    move v4, v12

    .line 360
    move-object v5, v13

    .line 361
    move-object v6, v15

    .line 362
    goto :goto_14

    .line 363
    :cond_1f
    move-object/from16 v17, v1

    .line 365
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->E()V

    .line 368
    move-object v3, v4

    .line 369
    move v4, v6

    .line 370
    move-object v5, v7

    .line 371
    move-object v6, v13

    .line 372
    :goto_14
    invoke-interface/range {v17 .. v17}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 375
    move-result-object v10

    .line 376
    if-eqz v10, :cond_20

    .line 378
    new-instance v0, Landroidx/compose/material3/carousel/p;

    .line 380
    move-object/from16 v1, p0

    .line 382
    move/from16 v2, p1

    .line 384
    move-object/from16 v7, p6

    .line 386
    move/from16 v9, p9

    .line 388
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/carousel/p;-><init>(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;II)V

    .line 391
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 393
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 396
    :cond_20
    return-void
.end method

.method public static final D(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Landroidx/compose/material3/carousel/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/l5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/carousel/j0;",
            "F",
            "Landroidx/compose/ui/g0;",
            "F",
            "Landroidx/compose/foundation/gestures/l5;",
            "Z",
            "Landroidx/compose/foundation/layout/g8;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/material3/carousel/f;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v2, p1

    .line 3
    move/from16 v9, p9

    .line 5
    move/from16 v10, p10

    .line 7
    const v0, 0x1fddaea7

    .line 10
    move-object/from16 v1, p8

    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v1

    .line 16
    and-int/lit8 v3, v10, 0x1

    .line 18
    if-eqz v3, :cond_0

    .line 20
    or-int/lit8 v3, v9, 0x6

    .line 22
    move-object/from16 v11, p0

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v3, v9, 0x6

    .line 27
    move-object/from16 v11, p0

    .line 29
    if-nez v3, :cond_2

    .line 31
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 34
    move-result v3

    .line 35
    if-eqz v3, :cond_1

    .line 37
    const/4 v3, 0x4

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    const/4 v3, 0x2

    .line 40
    :goto_0
    or-int/2addr v3, v9

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    move v3, v9

    .line 43
    :goto_1
    and-int/lit8 v4, v10, 0x2

    .line 45
    if-eqz v4, :cond_3

    .line 47
    or-int/lit8 v3, v3, 0x30

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v4, v9, 0x30

    .line 52
    if-nez v4, :cond_5

    .line 54
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 57
    move-result v4

    .line 58
    if-eqz v4, :cond_4

    .line 60
    const/16 v4, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v4, 0x10

    .line 65
    :goto_2
    or-int/2addr v3, v4

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v4, v10, 0x4

    .line 68
    if-eqz v4, :cond_7

    .line 70
    or-int/lit16 v3, v3, 0x180

    .line 72
    :cond_6
    move-object/from16 v6, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v6, v9, 0x180

    .line 77
    if-nez v6, :cond_6

    .line 79
    move-object/from16 v6, p2

    .line 81
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v7

    .line 85
    if-eqz v7, :cond_8

    .line 87
    const/16 v7, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v7, 0x80

    .line 92
    :goto_4
    or-int/2addr v3, v7

    .line 93
    :goto_5
    and-int/lit8 v7, v10, 0x8

    .line 95
    if-eqz v7, :cond_a

    .line 97
    or-int/lit16 v3, v3, 0xc00

    .line 99
    :cond_9
    move/from16 v8, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v8, v9, 0xc00

    .line 104
    if-nez v8, :cond_9

    .line 106
    move/from16 v8, p3

    .line 108
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 111
    move-result v12

    .line 112
    if-eqz v12, :cond_b

    .line 114
    const/16 v12, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v12, 0x400

    .line 119
    :goto_6
    or-int/2addr v3, v12

    .line 120
    :goto_7
    and-int/lit16 v12, v9, 0x6000

    .line 122
    if-nez v12, :cond_e

    .line 124
    and-int/lit8 v12, v10, 0x10

    .line 126
    if-nez v12, :cond_c

    .line 128
    move-object/from16 v12, p4

    .line 130
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v13

    .line 134
    if-eqz v13, :cond_d

    .line 136
    const/16 v13, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v12, p4

    .line 141
    :cond_d
    const/16 v13, 0x2000

    .line 143
    :goto_8
    or-int/2addr v3, v13

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v12, p4

    .line 147
    :goto_9
    and-int/lit8 v13, v10, 0x20

    .line 149
    const/high16 v14, 0x30000

    .line 151
    if-eqz v13, :cond_10

    .line 153
    or-int/2addr v3, v14

    .line 154
    :cond_f
    move/from16 v14, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v14, v9

    .line 158
    if-nez v14, :cond_f

    .line 160
    move/from16 v14, p5

    .line 162
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 165
    move-result v15

    .line 166
    if-eqz v15, :cond_11

    .line 168
    const/high16 v15, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v15, 0x10000

    .line 173
    :goto_a
    or-int/2addr v3, v15

    .line 174
    :goto_b
    and-int/lit8 v15, v10, 0x40

    .line 176
    const/high16 v16, 0x180000

    .line 178
    if-eqz v15, :cond_12

    .line 180
    or-int v3, v3, v16

    .line 182
    move-object/from16 v5, p6

    .line 184
    goto :goto_d

    .line 185
    :cond_12
    and-int v16, v9, v16

    .line 187
    move-object/from16 v5, p6

    .line 189
    if-nez v16, :cond_14

    .line 191
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 194
    move-result v16

    .line 195
    if-eqz v16, :cond_13

    .line 197
    const/high16 v16, 0x100000

    .line 199
    goto :goto_c

    .line 200
    :cond_13
    const/high16 v16, 0x80000

    .line 202
    :goto_c
    or-int v3, v3, v16

    .line 204
    :cond_14
    :goto_d
    and-int/lit16 v0, v10, 0x80

    .line 206
    const/high16 v17, 0xc00000

    .line 208
    if-eqz v0, :cond_16

    .line 210
    or-int v3, v3, v17

    .line 212
    :cond_15
    move-object/from16 v0, p7

    .line 214
    goto :goto_f

    .line 215
    :cond_16
    and-int v0, v9, v17

    .line 217
    if-nez v0, :cond_15

    .line 219
    move-object/from16 v0, p7

    .line 221
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 224
    move-result v17

    .line 225
    if-eqz v17, :cond_17

    .line 227
    const/high16 v17, 0x800000

    .line 229
    goto :goto_e

    .line 230
    :cond_17
    const/high16 v17, 0x400000

    .line 232
    :goto_e
    or-int v3, v3, v17

    .line 234
    :goto_f
    const v17, 0x492493

    .line 237
    and-int v0, v3, v17

    .line 239
    const/16 v17, 0x1

    .line 241
    move/from16 v18, v3

    .line 243
    const v3, 0x492492

    .line 246
    move/from16 v19, v4

    .line 248
    const/4 v4, 0x0

    .line 249
    if-eq v0, v3, :cond_18

    .line 251
    move/from16 v0, v17

    .line 253
    goto :goto_10

    .line 254
    :cond_18
    move v0, v4

    .line 255
    :goto_10
    and-int/lit8 v3, v18, 0x1

    .line 257
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 260
    move-result v0

    .line 261
    if-eqz v0, :cond_26

    .line 263
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 266
    and-int/lit8 v0, v9, 0x1

    .line 268
    const/4 v3, 0x6

    .line 269
    const v20, -0xe001

    .line 272
    if-eqz v0, :cond_1c

    .line 274
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 277
    move-result v0

    .line 278
    if-eqz v0, :cond_19

    .line 280
    goto :goto_12

    .line 281
    :cond_19
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 284
    and-int/lit8 v0, v10, 0x10

    .line 286
    if-eqz v0, :cond_1b

    .line 288
    and-int v0, v18, v20

    .line 290
    move v7, v0

    .line 291
    :cond_1a
    move-object/from16 v18, v12

    .line 293
    move/from16 v19, v14

    .line 295
    move/from16 v0, v17

    .line 297
    move-object v14, v5

    .line 298
    :goto_11
    move/from16 v17, v8

    .line 300
    goto :goto_14

    .line 301
    :cond_1b
    move/from16 v19, v14

    .line 303
    move/from16 v0, v17

    .line 305
    move/from16 v7, v18

    .line 307
    move-object v14, v5

    .line 308
    move/from16 v17, v8

    .line 310
    move-object/from16 v18, v12

    .line 312
    goto :goto_14

    .line 313
    :cond_1c
    :goto_12
    if-eqz v19, :cond_1d

    .line 315
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 317
    move-object v6, v0

    .line 318
    :cond_1d
    if-eqz v7, :cond_1e

    .line 320
    int-to-float v0, v4

    .line 321
    move v8, v0

    .line 322
    :cond_1e
    and-int/lit8 v0, v10, 0x10

    .line 324
    if-eqz v0, :cond_1f

    .line 326
    sget-object v0, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 328
    invoke-virtual {v0, v1, v3}, Landroidx/compose/material3/carousel/c;->e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/gestures/l5;

    .line 331
    move-result-object v0

    .line 332
    and-int v7, v18, v20

    .line 334
    move-object v12, v0

    .line 335
    goto :goto_13

    .line 336
    :cond_1f
    move/from16 v7, v18

    .line 338
    :goto_13
    if-eqz v13, :cond_20

    .line 340
    move/from16 v14, v17

    .line 342
    :cond_20
    if-eqz v15, :cond_1a

    .line 344
    int-to-float v0, v4

    .line 345
    invoke-static {v0}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 348
    move-result-object v0

    .line 349
    move-object/from16 v18, v12

    .line 351
    move/from16 v19, v14

    .line 353
    move-object v14, v0

    .line 354
    move/from16 v0, v17

    .line 356
    goto :goto_11

    .line 357
    :goto_14
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 360
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 363
    move-result v5

    .line 364
    if-eqz v5, :cond_21

    .line 366
    const/4 v5, -0x1

    .line 367
    const-string v8, "androidx.compose.material3.carousel.HorizontalUncontainedCarousel (Carousel.kt:217)"

    .line 369
    const v12, 0x1fddaea7

    .line 372
    invoke-static {v12, v7, v5, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 375
    :cond_21
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 378
    move-result-object v5

    .line 379
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 382
    move-result-object v5

    .line 383
    check-cast v5, Landroidx/compose/ui/unit/e;

    .line 385
    sget-object v12, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 387
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 390
    move-result v8

    .line 391
    and-int/lit8 v13, v7, 0x70

    .line 393
    const/16 v15, 0x20

    .line 395
    if-ne v13, v15, :cond_22

    .line 397
    goto :goto_15

    .line 398
    :cond_22
    move v0, v4

    .line 399
    :goto_15
    or-int/2addr v0, v8

    .line 400
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 403
    move-result-object v4

    .line 404
    if-nez v0, :cond_23

    .line 406
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 408
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 411
    move-result-object v0

    .line 412
    if-ne v4, v0, :cond_24

    .line 414
    :cond_23
    new-instance v4, Landroidx/compose/material3/carousel/q;

    .line 416
    invoke-direct {v4, v5, v2}, Landroidx/compose/material3/carousel/q;-><init>(Landroidx/compose/ui/unit/e;F)V

    .line 419
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 422
    :cond_24
    move-object v13, v4

    .line 423
    check-cast v13, Lkotlin/jvm/functions/Function2;

    .line 425
    and-int/lit8 v0, v7, 0xe

    .line 427
    or-int/lit16 v0, v0, 0x6030

    .line 429
    shr-int/lit8 v4, v7, 0x9

    .line 431
    and-int/lit16 v4, v4, 0x1c00

    .line 433
    or-int/2addr v0, v4

    .line 434
    shl-int/lit8 v4, v7, 0x9

    .line 436
    const/high16 v5, 0x70000

    .line 438
    and-int/2addr v5, v4

    .line 439
    or-int/2addr v0, v5

    .line 440
    const/high16 v5, 0x380000

    .line 442
    and-int/2addr v5, v4

    .line 443
    or-int/2addr v0, v5

    .line 444
    const/high16 v5, 0x1c00000

    .line 446
    and-int/2addr v5, v4

    .line 447
    or-int/2addr v0, v5

    .line 448
    const/high16 v5, 0xe000000

    .line 450
    and-int/2addr v4, v5

    .line 451
    or-int/2addr v0, v4

    .line 452
    const/high16 v4, 0x70000000

    .line 454
    shl-int/lit8 v3, v7, 0x6

    .line 456
    and-int/2addr v3, v4

    .line 457
    or-int v22, v0, v3

    .line 459
    const/16 v23, 0x0

    .line 461
    const/4 v15, 0x0

    .line 462
    move-object/from16 v20, p7

    .line 464
    move-object/from16 v21, v1

    .line 466
    move-object/from16 v16, v6

    .line 468
    invoke-static/range {v11 .. v23}, Landroidx/compose/material3/carousel/z;->q(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 471
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 474
    move-result v0

    .line 475
    if-eqz v0, :cond_25

    .line 477
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 480
    :cond_25
    move-object v7, v14

    .line 481
    move-object/from16 v3, v16

    .line 483
    move/from16 v4, v17

    .line 485
    move-object/from16 v5, v18

    .line 487
    move/from16 v6, v19

    .line 489
    goto :goto_16

    .line 490
    :cond_26
    move-object/from16 v21, v1

    .line 492
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->E()V

    .line 495
    move-object v7, v5

    .line 496
    move-object v3, v6

    .line 497
    move v4, v8

    .line 498
    move-object v5, v12

    .line 499
    move v6, v14

    .line 500
    :goto_16
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 503
    move-result-object v11

    .line 504
    if-eqz v11, :cond_27

    .line 506
    new-instance v0, Landroidx/compose/material3/carousel/r;

    .line 508
    move-object/from16 v1, p0

    .line 510
    move-object/from16 v8, p7

    .line 512
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/carousel/r;-><init>(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;II)V

    .line 515
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 517
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 520
    :cond_27
    return-void
.end method

.method private static final E(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move-object v1, p0

    .line 8
    move v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/carousel/z;->C(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final F(Landroidx/compose/ui/unit/e;FFF)Landroidx/compose/material3/carousel/p0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 4
    move-result p1

    .line 5
    invoke-static {p0, p2, p1, p3}, Landroidx/compose/material3/carousel/w0;->l(Landroidx/compose/ui/unit/e;FFF)Landroidx/compose/material3/carousel/p0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private static final G(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    or-int/lit8 v0, p8, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v10

    .line 7
    move-object v1, p0

    .line 8
    move v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move v4, p3

    .line 11
    move-object/from16 v5, p4

    .line 13
    move/from16 v6, p5

    .line 15
    move-object/from16 v7, p6

    .line 17
    move-object/from16 v8, p7

    .line 19
    move/from16 v11, p9

    .line 21
    move-object/from16 v9, p10

    .line 23
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/carousel/z;->D(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method private static final H(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)F
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.carousel.calculateAfterContentPadding (Carousel.kt:488)"

    .line 9
    const v1, 0x3cb506d0

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p3, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 18
    if-ne p1, p3, :cond_1

    .line 20
    const p1, -0x71b9a41e

    .line 23
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 26
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 29
    invoke-interface {p0}, Landroidx/compose/foundation/layout/g8;->a()F

    .line 32
    move-result p0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const p1, -0x71b8cfd7

    .line 37
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 40
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroidx/compose/ui/unit/x;

    .line 50
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/d8;->n(Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/unit/x;)F

    .line 53
    move-result p0

    .line 54
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 57
    :goto_0
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 60
    move-result-object p1

    .line 61
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Landroidx/compose/ui/unit/e;

    .line 67
    invoke-interface {p1, p0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 70
    move-result p0

    .line 71
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_2

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 80
    :cond_2
    return p0
.end method

.method private static final I(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)F
    .locals 3
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.carousel.calculateBeforeContentPadding (Carousel.kt:476)"

    .line 9
    const v1, 0x710f78b3

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p3, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p3, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 18
    if-ne p1, p3, :cond_1

    .line 20
    const p1, -0x88e815e

    .line 23
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 26
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 29
    invoke-interface {p0}, Landroidx/compose/foundation/layout/g8;->d()F

    .line 32
    move-result p0

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const p1, -0x88db81c

    .line 37
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 40
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 43
    move-result-object p1

    .line 44
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Landroidx/compose/ui/unit/x;

    .line 50
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/d8;->o(Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/unit/x;)F

    .line 53
    move-result p0

    .line 54
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->J()V

    .line 57
    :goto_0
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 60
    move-result-object p1

    .line 61
    invoke-interface {p2, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 64
    move-result-object p1

    .line 65
    check-cast p1, Landroidx/compose/ui/unit/e;

    .line 67
    invoke-interface {p1, p0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 70
    move-result p0

    .line 71
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 74
    move-result p1

    .line 75
    if-eqz p1, :cond_2

    .line 77
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 80
    :cond_2
    return p0
.end method

.method public static final J(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;)F
    .locals 3
    .param p0    # Landroidx/compose/material3/carousel/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/material3/carousel/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/material3/carousel/y0;->h()F

    .line 8
    move-result v1

    .line 9
    add-float/2addr v1, v0

    .line 10
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 17
    move-result v0

    .line 18
    int-to-float v0, v0

    .line 19
    mul-float/2addr v0, v1

    .line 20
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 23
    move-result-object v2

    .line 24
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/o1;->M()F

    .line 27
    move-result v2

    .line 28
    mul-float/2addr v2, v1

    .line 29
    add-float/2addr v2, v0

    .line 30
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 37
    move-result v0

    .line 38
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/f0;->d0()I

    .line 45
    move-result p0

    .line 46
    invoke-static {p1, v0, p0}, Landroidx/compose/material3/carousel/t0;->b(Landroidx/compose/material3/carousel/y0;II)I

    .line 49
    move-result p0

    .line 50
    int-to-float p0, p0

    .line 51
    sub-float/2addr v2, p0

    .line 52
    return v2
.end method

.method public static final K(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;)F
    .locals 3
    .param p0    # Landroidx/compose/material3/carousel/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/material3/carousel/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/f0;->d0()I

    .line 8
    move-result p0

    .line 9
    int-to-float p0, p0

    .line 10
    invoke-virtual {p1}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 13
    move-result v0

    .line 14
    mul-float/2addr v0, p0

    .line 15
    invoke-virtual {p1}, Landroidx/compose/material3/carousel/y0;->h()F

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x1

    .line 20
    int-to-float v2, v2

    .line 21
    invoke-static {p0, v2, v1, v0}, Landroidx/appcompat/graphics/drawable/d;->a(FFFF)F

    .line 24
    move-result p0

    .line 25
    invoke-virtual {p1}, Landroidx/compose/material3/carousel/y0;->c()F

    .line 28
    move-result p1

    .line 29
    sub-float/2addr p0, p1

    .line 30
    const/4 p1, 0x0

    .line 31
    cmpg-float v0, p0, p1

    .line 33
    if-gez v0, :cond_0

    .line 35
    return p1

    .line 36
    :cond_0
    return p0
.end method

.method public static final L(Landroidx/compose/ui/g0;ILandroidx/compose/material3/carousel/j0;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;
    .locals 6
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material3/carousel/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/material3/carousel/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "I",
            "Landroidx/compose/material3/carousel/j0;",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/material3/carousel/y0;",
            ">;",
            "Landroidx/compose/material3/carousel/e;",
            "Landroidx/compose/ui/graphics/j5;",
            ")",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/carousel/s;

    .line 3
    move v3, p1

    .line 4
    move-object v2, p2

    .line 5
    move-object v1, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/carousel/s;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/j0;ILandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;)V

    .line 11
    invoke-static {p0, v0}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private static final M(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/j0;ILandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 16

    .prologue
    .line 1
    move/from16 v5, p2

    .line 3
    invoke-interface/range {p0 .. p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    move-object v4, v0

    .line 8
    check-cast v4, Landroidx/compose/material3/carousel/y0;

    .line 10
    invoke-virtual {v4}, Landroidx/compose/material3/carousel/y0;->l()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    new-instance v9, Landroidx/compose/material3/carousel/v;

    .line 18
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 21
    const/4 v7, 0x0

    .line 22
    const/4 v8, 0x0

    .line 23
    const/4 v6, 0x0

    .line 24
    const/4 v10, 0x4

    .line 25
    const/4 v11, 0x0

    .line 26
    move-object/from16 v5, p5

    .line 28
    invoke-static/range {v5 .. v11}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 31
    move-result-object v0

    .line 32
    return-object v0

    .line 33
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 40
    move-result-object v0

    .line 41
    invoke-interface {v0}, Landroidx/compose/foundation/pager/l0;->a()Landroidx/compose/foundation/gestures/u3;

    .line 44
    move-result-object v0

    .line 45
    sget-object v1, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 47
    const/4 v2, 0x0

    .line 48
    const/4 v3, 0x1

    .line 49
    if-ne v0, v1, :cond_1

    .line 51
    move v6, v3

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    move v6, v2

    .line 54
    :goto_0
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/layout/b0;->getLayoutDirection()Landroidx/compose/ui/unit/x;

    .line 57
    move-result-object v0

    .line 58
    sget-object v1, Landroidx/compose/ui/unit/x;->Rtl:Landroidx/compose/ui/unit/x;

    .line 60
    if-ne v0, v1, :cond_2

    .line 62
    move v9, v3

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    move v9, v2

    .line 65
    :goto_1
    invoke-virtual {v4}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 68
    move-result v0

    .line 69
    if-eqz v6, :cond_3

    .line 71
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/ui/unit/c;->x()J

    .line 74
    move-result-wide v10

    .line 75
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/ui/unit/c;->x()J

    .line 78
    move-result-wide v1

    .line 79
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 82
    move-result v12

    .line 83
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/ui/unit/c;->x()J

    .line 86
    move-result-wide v1

    .line 87
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 90
    move-result v13

    .line 91
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 94
    move-result v14

    .line 95
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 98
    move-result v15

    .line 99
    invoke-static/range {v10 .. v15}, Landroidx/compose/ui/unit/c;->c(JIIII)J

    .line 102
    move-result-wide v0

    .line 103
    :goto_2
    move-object/from16 v2, p6

    .line 105
    goto :goto_3

    .line 106
    :cond_3
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/ui/unit/c;->x()J

    .line 109
    move-result-wide v10

    .line 110
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 113
    move-result v12

    .line 114
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 117
    move-result v13

    .line 118
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/ui/unit/c;->x()J

    .line 121
    move-result-wide v0

    .line 122
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 125
    move-result v14

    .line 126
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/ui/unit/c;->x()J

    .line 129
    move-result-wide v0

    .line 130
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 133
    move-result v15

    .line 134
    invoke-static/range {v10 .. v15}, Landroidx/compose/ui/unit/c;->c(JIIII)J

    .line 137
    move-result-wide v0

    .line 138
    goto :goto_2

    .line 139
    :goto_3
    invoke-interface {v2, v0, v1}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 142
    move-result-object v1

    .line 143
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 146
    move-result-object v0

    .line 147
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->L()I

    .line 150
    move-result v0

    .line 151
    const/high16 v2, 0x3f800000    # 1.0f

    .line 153
    if-ne v5, v0, :cond_4

    .line 155
    goto :goto_4

    .line 156
    :cond_4
    if-nez v5, :cond_5

    .line 158
    const/4 v2, 0x0

    .line 159
    goto :goto_4

    .line 160
    :cond_5
    int-to-float v0, v5

    .line 161
    div-float/2addr v2, v0

    .line 162
    :goto_4
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 165
    move-result v10

    .line 166
    invoke-virtual {v1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 169
    move-result v11

    .line 170
    new-instance v0, Landroidx/compose/material3/carousel/w;

    .line 172
    move-object/from16 v3, p1

    .line 174
    move-object/from16 v7, p3

    .line 176
    move-object/from16 v8, p4

    .line 178
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/carousel/w;-><init>(Landroidx/compose/ui/layout/t2;FLandroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;Z)V

    .line 181
    const/4 v7, 0x0

    .line 182
    const/4 v4, 0x0

    .line 183
    const/4 v6, 0x4

    .line 184
    move-object/from16 v1, p5

    .line 186
    move-object v5, v0

    .line 187
    move v2, v10

    .line 188
    move v3, v11

    .line 189
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 192
    move-result-object v0

    .line 193
    return-object v0
.end method

.method private static final N(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final O(Landroidx/compose/ui/layout/t2;FLandroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/carousel/i;

    .line 3
    move-object v1, p2

    .line 4
    move-object v2, p3

    .line 5
    move v3, p4

    .line 6
    move v4, p5

    .line 7
    move-object v5, p6

    .line 8
    move-object v6, p7

    .line 9
    move/from16 v7, p8

    .line 11
    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/carousel/i;-><init>(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;Z)V

    .line 14
    move-object p7, v0

    .line 15
    const/4 p4, 0x0

    .line 16
    const/4 p5, 0x0

    .line 17
    move-object p3, p0

    .line 18
    move p6, p1

    .line 19
    move-object/from16 p2, p9

    .line 21
    invoke-virtual/range {p2 .. p7}, Landroidx/compose/ui/layout/t2$a;->C0(Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;)V

    .line 24
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 26
    return-object p0
.end method

.method private static final P(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    move-object/from16 v1, p7

    .line 5
    invoke-static/range {p0 .. p1}, Landroidx/compose/material3/carousel/z;->J(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;)F

    .line 8
    move-result v3

    .line 9
    invoke-static/range {p0 .. p1}, Landroidx/compose/material3/carousel/z;->K(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;)F

    .line 12
    move-result v4

    .line 13
    const/4 v6, 0x4

    .line 14
    const/4 v7, 0x0

    .line 15
    const/4 v5, 0x0

    .line 16
    move-object/from16 v2, p1

    .line 18
    invoke-static/range {v2 .. v7}, Landroidx/compose/material3/carousel/y0;->j(Landroidx/compose/material3/carousel/y0;FFZILjava/lang/Object;)Landroidx/compose/material3/carousel/p0;

    .line 21
    move-result-object v5

    .line 22
    const/4 v2, 0x1

    .line 23
    move-object/from16 v6, p1

    .line 25
    invoke-virtual {v6, v3, v4, v2}, Landroidx/compose/material3/carousel/y0;->i(FFZ)Landroidx/compose/material3/carousel/p0;

    .line 28
    move-result-object v4

    .line 29
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 32
    move-result v7

    .line 33
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/y0;->h()F

    .line 36
    move-result v8

    .line 37
    add-float/2addr v8, v7

    .line 38
    move/from16 v7, p2

    .line 40
    int-to-float v7, v7

    .line 41
    mul-float/2addr v7, v8

    .line 42
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 45
    move-result v8

    .line 46
    const/high16 v9, 0x40000000    # 2.0f

    .line 48
    div-float/2addr v8, v9

    .line 49
    add-float/2addr v8, v7

    .line 50
    sub-float/2addr v8, v3

    .line 51
    invoke-virtual {v5, v8}, Landroidx/compose/material3/carousel/p0;->z(F)Landroidx/compose/material3/carousel/o0;

    .line 54
    move-result-object v3

    .line 55
    invoke-virtual {v5, v8}, Landroidx/compose/material3/carousel/p0;->x(F)Landroidx/compose/material3/carousel/o0;

    .line 58
    move-result-object v5

    .line 59
    invoke-static {v3, v5, v8}, Landroidx/compose/material3/carousel/z;->T(Landroidx/compose/material3/carousel/o0;Landroidx/compose/material3/carousel/o0;F)F

    .line 62
    move-result v7

    .line 63
    invoke-static {v3, v5, v7}, Landroidx/compose/material3/carousel/q0;->d(Landroidx/compose/material3/carousel/o0;Landroidx/compose/material3/carousel/o0;F)Landroidx/compose/material3/carousel/o0;

    .line 66
    move-result-object v7

    .line 67
    invoke-virtual {v3, v5}, Landroidx/compose/material3/carousel/o0;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v3

    .line 71
    const-wide v10, 0xffffffffL

    .line 76
    if-eqz p3, :cond_0

    .line 78
    invoke-interface {v1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 81
    move-result-wide v12

    .line 82
    and-long/2addr v12, v10

    .line 83
    long-to-int v5, v12

    .line 84
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 87
    move-result v5

    .line 88
    :goto_0
    div-float/2addr v5, v9

    .line 89
    goto :goto_1

    .line 90
    :cond_0
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 93
    move-result v5

    .line 94
    goto :goto_0

    .line 95
    :goto_1
    if-eqz p3, :cond_1

    .line 97
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/y0;->g()F

    .line 100
    move-result v6

    .line 101
    :goto_2
    div-float/2addr v6, v9

    .line 102
    goto :goto_3

    .line 103
    :cond_1
    invoke-interface {v1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 106
    move-result-wide v12

    .line 107
    and-long/2addr v12, v10

    .line 108
    long-to-int v6, v12

    .line 109
    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 112
    move-result v6

    .line 113
    goto :goto_2

    .line 114
    :goto_3
    const/16 v12, 0x20

    .line 116
    if-eqz p3, :cond_2

    .line 118
    invoke-interface {v1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 121
    move-result-wide v13

    .line 122
    shr-long/2addr v13, v12

    .line 123
    long-to-int v13, v13

    .line 124
    invoke-static {v13}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 127
    move-result v13

    .line 128
    :goto_4
    div-float/2addr v13, v9

    .line 129
    goto :goto_5

    .line 130
    :cond_2
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 133
    move-result v13

    .line 134
    goto :goto_4

    .line 135
    :goto_5
    if-eqz p3, :cond_3

    .line 137
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 140
    move-result v14

    .line 141
    :goto_6
    div-float/2addr v14, v9

    .line 142
    goto :goto_7

    .line 143
    :cond_3
    invoke-interface {v1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 146
    move-result-wide v14

    .line 147
    and-long/2addr v14, v10

    .line 148
    long-to-int v14, v14

    .line 149
    invoke-static {v14}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 152
    move-result v14

    .line 153
    goto :goto_6

    .line 154
    :goto_7
    new-instance v9, Lo0/j;

    .line 156
    sub-float v15, v5, v13

    .line 158
    move/from16 p0, v2

    .line 160
    sub-float v2, v6, v14

    .line 162
    add-float/2addr v5, v13

    .line 163
    add-float/2addr v6, v14

    .line 164
    invoke-direct {v9, v15, v2, v5, v6}, Lo0/j;-><init>(FFFF)V

    .line 167
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 170
    move-result v2

    .line 171
    invoke-virtual {v0, v2}, Landroidx/compose/material3/carousel/e;->k(F)V

    .line 174
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 177
    move-result-object v2

    .line 178
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 181
    move-result v5

    .line 182
    if-eqz v5, :cond_a

    .line 184
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 187
    move-result-object v5

    .line 188
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 191
    move-result v6

    .line 192
    if-nez v6, :cond_4

    .line 194
    goto :goto_9

    .line 195
    :cond_4
    move-object v6, v5

    .line 196
    check-cast v6, Landroidx/compose/material3/carousel/o0;

    .line 198
    invoke-virtual {v6}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 201
    move-result v6

    .line 202
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 205
    move-result-object v13

    .line 206
    move-object v14, v13

    .line 207
    check-cast v14, Landroidx/compose/material3/carousel/o0;

    .line 209
    invoke-virtual {v14}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 212
    move-result v14

    .line 213
    invoke-static {v6, v14}, Ljava/lang/Float;->compare(FF)I

    .line 216
    move-result v15

    .line 217
    if-lez v15, :cond_5

    .line 219
    move-object v5, v13

    .line 220
    move v6, v14

    .line 221
    :cond_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 224
    move-result v13

    .line 225
    if-nez v13, :cond_9

    .line 227
    :goto_9
    check-cast v5, Landroidx/compose/material3/carousel/o0;

    .line 229
    invoke-virtual {v5}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 232
    move-result v2

    .line 233
    invoke-virtual {v0, v2}, Landroidx/compose/material3/carousel/e;->j(F)V

    .line 236
    invoke-virtual {v4}, Landroidx/compose/material3/carousel/p0;->o()Landroidx/compose/material3/carousel/o0;

    .line 239
    move-result-object v2

    .line 240
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 243
    move-result v2

    .line 244
    invoke-virtual {v0, v2}, Landroidx/compose/material3/carousel/e;->i(F)V

    .line 247
    invoke-virtual {v0, v9}, Landroidx/compose/material3/carousel/e;->h(Lo0/j;)V

    .line 250
    new-instance v0, Lo0/j;

    .line 252
    invoke-interface {v1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 255
    move-result-wide v4

    .line 256
    shr-long/2addr v4, v12

    .line 257
    long-to-int v2, v4

    .line 258
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 261
    move-result v2

    .line 262
    invoke-interface {v1}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 265
    move-result-wide v4

    .line 266
    and-long/2addr v4, v10

    .line 267
    long-to-int v4, v4

    .line 268
    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 271
    move-result v4

    .line 272
    const/4 v5, 0x0

    .line 273
    invoke-direct {v0, v5, v5, v2, v4}, Lo0/j;-><init>(FFFF)V

    .line 276
    invoke-virtual {v9, v0}, Lo0/j;->equals(Ljava/lang/Object;)Z

    .line 279
    move-result v0

    .line 280
    xor-int/lit8 v0, v0, 0x1

    .line 282
    invoke-interface {v1, v0}, Landroidx/compose/ui/graphics/j3;->Q(Z)V

    .line 285
    move-object/from16 v13, p5

    .line 287
    invoke-interface {v1, v13}, Landroidx/compose/ui/graphics/j3;->Y4(Landroidx/compose/ui/graphics/j5;)V

    .line 290
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/o0;->k()F

    .line 293
    move-result v0

    .line 294
    sub-float/2addr v0, v8

    .line 295
    if-eqz v3, :cond_6

    .line 297
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 300
    move-result v2

    .line 301
    sub-float/2addr v8, v2

    .line 302
    invoke-virtual {v7}, Landroidx/compose/material3/carousel/o0;->l()F

    .line 305
    move-result v2

    .line 306
    div-float/2addr v8, v2

    .line 307
    add-float/2addr v0, v8

    .line 308
    :cond_6
    if-eqz p3, :cond_7

    .line 310
    invoke-interface {v1, v0}, Landroidx/compose/ui/graphics/j3;->n(F)V

    .line 313
    goto :goto_a

    .line 314
    :cond_7
    if-eqz p6, :cond_8

    .line 316
    neg-float v0, v0

    .line 317
    :cond_8
    invoke-interface {v1, v0}, Landroidx/compose/ui/graphics/j3;->F(F)V

    .line 320
    :goto_a
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 322
    return-object v0

    .line 323
    :cond_9
    move-object/from16 v13, p5

    .line 325
    goto :goto_8

    .line 326
    :cond_a
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 328
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 331
    throw v0
.end method

.method private static final Q(Landroidx/compose/ui/g0;Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/b0;JF)Landroidx/compose/ui/g0;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/carousel/k;

    .line 3
    move-object v2, p1

    .line 4
    move-object v1, p2

    .line 5
    move-wide v4, p3

    .line 6
    move v3, p5

    .line 7
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/carousel/k;-><init>(Landroidx/compose/material3/carousel/b0;Landroidx/compose/material3/carousel/j0;FJ)V

    .line 10
    invoke-static {p0, v0}, Landroidx/compose/ui/draw/q;->d(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method static R(Landroidx/compose/ui/g0;Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/b0;JFILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 3
    if-eqz p7, :cond_0

    .line 5
    sget-object p3, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->h()J

    .line 13
    move-result-wide p3

    .line 14
    :cond_0
    move-wide v3, p3

    .line 15
    and-int/lit8 p3, p6, 0x8

    .line 17
    if-eqz p3, :cond_1

    .line 19
    const/4 p3, 0x4

    .line 20
    int-to-float p5, p3

    .line 21
    :cond_1
    move-object v0, p0

    .line 22
    move-object v1, p1

    .line 23
    move-object v2, p2

    .line 24
    move v5, p5

    .line 25
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/carousel/z;->Q(Landroidx/compose/ui/g0;Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/b0;JF)Landroidx/compose/ui/g0;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method

.method private static final S(Landroidx/compose/material3/carousel/b0;Landroidx/compose/material3/carousel/j0;FJLandroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    invoke-interface/range {p5 .. p5}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V

    .line 6
    invoke-virtual/range {p0 .. p0}, Landroidx/compose/material3/carousel/b0;->b()Landroidx/compose/material3/carousel/y0;

    .line 9
    move-result-object v1

    .line 10
    invoke-static {v0, v1}, Landroidx/compose/material3/carousel/z;->J(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;)F

    .line 13
    move-result v2

    .line 14
    invoke-static {v0, v1}, Landroidx/compose/material3/carousel/z;->K(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;)F

    .line 17
    move-result v0

    .line 18
    const/4 v4, 0x4

    .line 19
    const/4 v5, 0x0

    .line 20
    const/4 v3, 0x0

    .line 21
    move/from16 v16, v2

    .line 23
    move v2, v0

    .line 24
    move-object v0, v1

    .line 25
    move/from16 v1, v16

    .line 27
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/carousel/y0;->j(Landroidx/compose/material3/carousel/y0;FFZILjava/lang/Object;)Landroidx/compose/material3/carousel/p0;

    .line 30
    move-result-object v0

    .line 31
    move/from16 v1, p2

    .line 33
    move-object/from16 v2, p5

    .line 35
    invoke-interface {v2, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 38
    move-result v8

    .line 39
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 42
    move-result-object v0

    .line 43
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 46
    move-result v1

    .line 47
    if-eqz v1, :cond_0

    .line 49
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 52
    move-result-object v1

    .line 53
    check-cast v1, Landroidx/compose/material3/carousel/o0;

    .line 55
    invoke-virtual {v1}, Landroidx/compose/material3/carousel/o0;->k()F

    .line 58
    move-result v3

    .line 59
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 62
    move-result v3

    .line 63
    int-to-long v3, v3

    .line 64
    const/4 v5, 0x0

    .line 65
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 68
    move-result v5

    .line 69
    int-to-long v5, v5

    .line 70
    const/16 v7, 0x20

    .line 72
    shl-long/2addr v3, v7

    .line 73
    const-wide v9, 0xffffffffL

    .line 78
    and-long/2addr v5, v9

    .line 79
    or-long v4, v3, v5

    .line 81
    invoke-virtual {v1}, Landroidx/compose/material3/carousel/o0;->k()F

    .line 84
    move-result v1

    .line 85
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 88
    move-result v1

    .line 89
    int-to-long v11, v1

    .line 90
    const/high16 v1, 0x42c80000    # 100.0f

    .line 92
    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 95
    move-result v1

    .line 96
    int-to-long v13, v1

    .line 97
    shl-long v6, v11, v7

    .line 99
    and-long/2addr v9, v13

    .line 100
    or-long/2addr v6, v9

    .line 101
    const/16 v14, 0x1f0

    .line 103
    const/4 v15, 0x0

    .line 104
    const/4 v9, 0x0

    .line 105
    const/4 v10, 0x0

    .line 106
    const/4 v11, 0x0

    .line 107
    const/4 v12, 0x0

    .line 108
    const/4 v13, 0x0

    .line 109
    move-object v1, v2

    .line 110
    move-wide/from16 v2, p3

    .line 112
    invoke-static/range {v1 .. v15}, Landroidx/compose/ui/graphics/drawscope/f;->Y2(Landroidx/compose/ui/graphics/drawscope/f;JJJFILandroidx/compose/ui/graphics/e4;FLandroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 115
    move-object/from16 v2, p5

    .line 117
    goto :goto_0

    .line 118
    :cond_0
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 120
    return-object v0
.end method

.method private static final T(Landroidx/compose/material3/carousel/o0;Landroidx/compose/material3/carousel/o0;F)F
    .locals 1

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/high16 p0, 0x3f800000    # 1.0f

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 17
    move-result v0

    .line 18
    sub-float/2addr p1, v0

    .line 19
    invoke-virtual {p0}, Landroidx/compose/material3/carousel/o0;->m()F

    .line 22
    move-result p0

    .line 23
    sub-float/2addr p2, p0

    .line 24
    div-float/2addr p2, p1

    .line 25
    return p2
.end method

.method public static synthetic a(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/carousel/z;->G(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material3/carousel/z;->A(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material3/carousel/z;->t(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/j0;ILandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/carousel/z;->M(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/j0;ILandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;FFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/carousel/z;->B(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;FFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static f(Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/layout/t2;FLandroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/carousel/z;->O(Landroidx/compose/ui/layout/t2;FLandroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/carousel/z;->r(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FFFF)Landroidx/compose/material3/carousel/p0;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/carousel/z;->v(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FFFF)Landroidx/compose/material3/carousel/p0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/carousel/z;->E(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/carousel/z;->s(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/ui/unit/e;FFF)Landroidx/compose/material3/carousel/p0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material3/carousel/z;->F(Landroidx/compose/ui/unit/e;FFF)Landroidx/compose/material3/carousel/p0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic m(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/carousel/z;->P(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FFFF)Landroidx/compose/material3/carousel/p0;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/carousel/z;->z(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FFFF)Landroidx/compose/material3/carousel/p0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material3/carousel/z;->w(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic p(Landroidx/compose/material3/carousel/b0;Landroidx/compose/material3/carousel/j0;FJLandroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/carousel/z;->S(Landroidx/compose/material3/carousel/b0;Landroidx/compose/material3/carousel/j0;FJLandroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final q(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V
    .locals 33
    .param p0    # Landroidx/compose/material3/carousel/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/gestures/l5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/carousel/j0;",
            "Landroidx/compose/foundation/gestures/u3;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Float;",
            "-",
            "Ljava/lang/Float;",
            "Landroidx/compose/material3/carousel/p0;",
            ">;",
            "Landroidx/compose/foundation/layout/g8;",
            "I",
            "Landroidx/compose/ui/g0;",
            "F",
            "Landroidx/compose/foundation/gestures/l5;",
            "Z",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/material3/carousel/f;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v6, p1

    .line 5
    move-object/from16 v7, p2

    .line 7
    move-object/from16 v8, p3

    .line 9
    move-object/from16 v10, p9

    .line 11
    move/from16 v11, p11

    .line 13
    move/from16 v12, p12

    .line 15
    const v9, -0x7bda6db4

    .line 18
    move-object/from16 v0, p10

    .line 20
    invoke-interface {v0, v9}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 23
    move-result-object v3

    .line 24
    and-int/lit8 v0, v12, 0x1

    .line 26
    if-eqz v0, :cond_0

    .line 28
    or-int/lit8 v0, v11, 0x6

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    and-int/lit8 v0, v11, 0x6

    .line 33
    if-nez v0, :cond_2

    .line 35
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_1

    .line 41
    const/4 v0, 0x4

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    const/4 v0, 0x2

    .line 44
    :goto_0
    or-int/2addr v0, v11

    .line 45
    goto :goto_1

    .line 46
    :cond_2
    move v0, v11

    .line 47
    :goto_1
    and-int/lit8 v2, v12, 0x2

    .line 49
    if-eqz v2, :cond_3

    .line 51
    or-int/lit8 v0, v0, 0x30

    .line 53
    goto :goto_3

    .line 54
    :cond_3
    and-int/lit8 v2, v11, 0x30

    .line 56
    if-nez v2, :cond_5

    .line 58
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    .line 61
    move-result v2

    .line 62
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 65
    move-result v2

    .line 66
    if-eqz v2, :cond_4

    .line 68
    const/16 v2, 0x20

    .line 70
    goto :goto_2

    .line 71
    :cond_4
    const/16 v2, 0x10

    .line 73
    :goto_2
    or-int/2addr v0, v2

    .line 74
    :cond_5
    :goto_3
    and-int/lit8 v2, v12, 0x4

    .line 76
    if-eqz v2, :cond_6

    .line 78
    or-int/lit16 v0, v0, 0x180

    .line 80
    goto :goto_5

    .line 81
    :cond_6
    and-int/lit16 v2, v11, 0x180

    .line 83
    if-nez v2, :cond_8

    .line 85
    invoke-interface {v3, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_7

    .line 91
    const/16 v2, 0x100

    .line 93
    goto :goto_4

    .line 94
    :cond_7
    const/16 v2, 0x80

    .line 96
    :goto_4
    or-int/2addr v0, v2

    .line 97
    :cond_8
    :goto_5
    and-int/lit8 v2, v12, 0x8

    .line 99
    if-eqz v2, :cond_9

    .line 101
    or-int/lit16 v0, v0, 0xc00

    .line 103
    goto :goto_7

    .line 104
    :cond_9
    and-int/lit16 v2, v11, 0xc00

    .line 106
    if-nez v2, :cond_b

    .line 108
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 111
    move-result v2

    .line 112
    if-eqz v2, :cond_a

    .line 114
    const/16 v2, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_a
    const/16 v2, 0x400

    .line 119
    :goto_6
    or-int/2addr v0, v2

    .line 120
    :cond_b
    :goto_7
    and-int/lit8 v2, v12, 0x10

    .line 122
    if-eqz v2, :cond_c

    .line 124
    or-int/lit16 v0, v0, 0x6000

    .line 126
    move/from16 v14, p4

    .line 128
    goto :goto_9

    .line 129
    :cond_c
    and-int/lit16 v2, v11, 0x6000

    .line 131
    move/from16 v14, p4

    .line 133
    if-nez v2, :cond_e

    .line 135
    invoke-interface {v3, v14}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 138
    move-result v2

    .line 139
    if-eqz v2, :cond_d

    .line 141
    const/16 v2, 0x4000

    .line 143
    goto :goto_8

    .line 144
    :cond_d
    const/16 v2, 0x2000

    .line 146
    :goto_8
    or-int/2addr v0, v2

    .line 147
    :cond_e
    :goto_9
    and-int/lit8 v2, v12, 0x20

    .line 149
    const/high16 v4, 0x30000

    .line 151
    if-eqz v2, :cond_10

    .line 153
    or-int/2addr v0, v4

    .line 154
    :cond_f
    move-object/from16 v4, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v4, v11

    .line 158
    if-nez v4, :cond_f

    .line 160
    move-object/from16 v4, p5

    .line 162
    invoke-interface {v3, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 165
    move-result v5

    .line 166
    if-eqz v5, :cond_11

    .line 168
    const/high16 v5, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v5, 0x10000

    .line 173
    :goto_a
    or-int/2addr v0, v5

    .line 174
    :goto_b
    and-int/lit8 v5, v12, 0x40

    .line 176
    const/high16 v15, 0x180000

    .line 178
    if-eqz v5, :cond_13

    .line 180
    or-int/2addr v0, v15

    .line 181
    :cond_12
    move/from16 v15, p6

    .line 183
    goto :goto_d

    .line 184
    :cond_13
    and-int/2addr v15, v11

    .line 185
    if-nez v15, :cond_12

    .line 187
    move/from16 v15, p6

    .line 189
    invoke-interface {v3, v15}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 192
    move-result v16

    .line 193
    if-eqz v16, :cond_14

    .line 195
    const/high16 v16, 0x100000

    .line 197
    goto :goto_c

    .line 198
    :cond_14
    const/high16 v16, 0x80000

    .line 200
    :goto_c
    or-int v0, v0, v16

    .line 202
    :goto_d
    const/high16 v16, 0xc00000

    .line 204
    and-int v16, v11, v16

    .line 206
    if-nez v16, :cond_17

    .line 208
    and-int/lit16 v13, v12, 0x80

    .line 210
    if-nez v13, :cond_15

    .line 212
    move-object/from16 v13, p7

    .line 214
    invoke-interface {v3, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 217
    move-result v16

    .line 218
    if-eqz v16, :cond_16

    .line 220
    const/high16 v16, 0x800000

    .line 222
    goto :goto_e

    .line 223
    :cond_15
    move-object/from16 v13, p7

    .line 225
    :cond_16
    const/high16 v16, 0x400000

    .line 227
    :goto_e
    or-int v0, v0, v16

    .line 229
    goto :goto_f

    .line 230
    :cond_17
    move-object/from16 v13, p7

    .line 232
    :goto_f
    and-int/lit16 v9, v12, 0x100

    .line 234
    const/high16 v17, 0x6000000

    .line 236
    if-eqz v9, :cond_19

    .line 238
    or-int v0, v0, v17

    .line 240
    :cond_18
    move/from16 v17, v2

    .line 242
    move/from16 v2, p8

    .line 244
    goto :goto_11

    .line 245
    :cond_19
    and-int v17, v11, v17

    .line 247
    if-nez v17, :cond_18

    .line 249
    move/from16 v17, v2

    .line 251
    move/from16 v2, p8

    .line 253
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 256
    move-result v18

    .line 257
    if-eqz v18, :cond_1a

    .line 259
    const/high16 v18, 0x4000000

    .line 261
    goto :goto_10

    .line 262
    :cond_1a
    const/high16 v18, 0x2000000

    .line 264
    :goto_10
    or-int v0, v0, v18

    .line 266
    :goto_11
    move/from16 v18, v0

    .line 268
    and-int/lit16 v0, v12, 0x200

    .line 270
    const/high16 v19, 0x30000000

    .line 272
    if-eqz v0, :cond_1b

    .line 274
    or-int v0, v18, v19

    .line 276
    :goto_12
    move/from16 v18, v0

    .line 278
    goto :goto_14

    .line 279
    :cond_1b
    and-int v0, v11, v19

    .line 281
    if-nez v0, :cond_1d

    .line 283
    invoke-interface {v3, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_1c

    .line 289
    const/high16 v0, 0x20000000

    .line 291
    goto :goto_13

    .line 292
    :cond_1c
    const/high16 v0, 0x10000000

    .line 294
    :goto_13
    or-int v0, v18, v0

    .line 296
    goto :goto_12

    .line 297
    :cond_1d
    :goto_14
    const v0, 0x12492493

    .line 300
    and-int v0, v18, v0

    .line 302
    const v2, 0x12492492

    .line 305
    move/from16 v20, v5

    .line 307
    const/4 v5, 0x0

    .line 308
    if-eq v0, v2, :cond_1e

    .line 310
    const/4 v0, 0x1

    .line 311
    goto :goto_15

    .line 312
    :cond_1e
    move v0, v5

    .line 313
    :goto_15
    and-int/lit8 v2, v18, 0x1

    .line 315
    invoke-interface {v3, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 318
    move-result v0

    .line 319
    if-eqz v0, :cond_2f

    .line 321
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->u0()V

    .line 324
    and-int/lit8 v0, v11, 0x1

    .line 326
    const v21, -0x1c00001

    .line 329
    if-eqz v0, :cond_21

    .line 331
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->H()Z

    .line 334
    move-result v0

    .line 335
    if-eqz v0, :cond_1f

    .line 337
    goto :goto_17

    .line 338
    :cond_1f
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 341
    and-int/lit16 v0, v12, 0x80

    .line 343
    if-eqz v0, :cond_20

    .line 345
    and-int v18, v18, v21

    .line 347
    :cond_20
    move/from16 v21, p8

    .line 349
    move v2, v5

    .line 350
    move-object/from16 v20, v13

    .line 352
    move/from16 v5, v18

    .line 354
    const/4 v0, 0x1

    .line 355
    :goto_16
    move/from16 v18, v15

    .line 357
    goto :goto_1b

    .line 358
    :cond_21
    :goto_17
    if-eqz v17, :cond_22

    .line 360
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 362
    move-object/from16 v17, v0

    .line 364
    goto :goto_18

    .line 365
    :cond_22
    move-object/from16 v17, v4

    .line 367
    :goto_18
    if-eqz v20, :cond_23

    .line 369
    int-to-float v0, v5

    .line 370
    move v15, v0

    .line 371
    :cond_23
    and-int/lit16 v0, v12, 0x80

    .line 373
    if-eqz v0, :cond_24

    .line 375
    sget-object v0, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 377
    and-int/lit8 v2, v18, 0xe

    .line 379
    or-int/lit16 v4, v2, 0x180

    .line 381
    move v2, v5

    .line 382
    const/4 v5, 0x2

    .line 383
    move v13, v2

    .line 384
    const/4 v2, 0x0

    .line 385
    const/16 v19, 0x1

    .line 387
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/carousel/c;->f(Landroidx/compose/material3/carousel/j0;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;

    .line 390
    move-result-object v0

    .line 391
    and-int v18, v18, v21

    .line 393
    move v2, v13

    .line 394
    move-object v13, v0

    .line 395
    move/from16 v0, v19

    .line 397
    goto :goto_19

    .line 398
    :cond_24
    move v2, v5

    .line 399
    const/4 v0, 0x1

    .line 400
    :goto_19
    if-eqz v9, :cond_25

    .line 402
    move/from16 v21, v0

    .line 404
    :goto_1a
    move-object/from16 v20, v13

    .line 406
    move-object/from16 v4, v17

    .line 408
    move/from16 v5, v18

    .line 410
    goto :goto_16

    .line 411
    :cond_25
    move/from16 v21, p8

    .line 413
    goto :goto_1a

    .line 414
    :goto_1b
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->i0()V

    .line 417
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 420
    move-result v9

    .line 421
    if-eqz v9, :cond_26

    .line 423
    const/4 v9, -0x1

    .line 424
    const-string v13, "androidx.compose.material3.carousel.Carousel (Carousel.kt:374)"

    .line 426
    const v15, -0x7bda6db4

    .line 429
    invoke-static {v15, v5, v9, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 432
    :cond_26
    shr-int/lit8 v9, v5, 0x9

    .line 434
    and-int/lit8 v9, v9, 0xe

    .line 436
    and-int/lit8 v13, v5, 0x70

    .line 438
    or-int/2addr v9, v13

    .line 439
    invoke-static {v8, v6, v3, v9}, Landroidx/compose/material3/carousel/z;->I(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)F

    .line 442
    move-result v13

    .line 443
    invoke-static {v8, v6, v3, v9}, Landroidx/compose/material3/carousel/z;->H(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/gestures/u3;Landroidx/compose/runtime/h0;I)F

    .line 446
    move-result v9

    .line 447
    and-int/lit16 v15, v5, 0x380

    .line 449
    const/16 v0, 0x100

    .line 451
    if-ne v15, v0, :cond_27

    .line 453
    const/4 v0, 0x1

    .line 454
    goto :goto_1c

    .line 455
    :cond_27
    move v0, v2

    .line 456
    :goto_1c
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 459
    move-result-object v15

    .line 460
    if-nez v0, :cond_28

    .line 462
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 464
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 467
    move-result-object v0

    .line 468
    if-ne v15, v0, :cond_29

    .line 470
    :cond_28
    new-instance v15, Landroidx/compose/material3/carousel/b0;

    .line 472
    invoke-direct {v15, v7, v13, v9}, Landroidx/compose/material3/carousel/b0;-><init>(Lkotlin/jvm/functions/Function2;FF)V

    .line 475
    invoke-interface {v3, v15}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 478
    :cond_29
    check-cast v15, Landroidx/compose/material3/carousel/b0;

    .line 480
    new-instance v0, Landroidx/compose/material3/carousel/t0$a;

    .line 482
    invoke-direct {v0, v15}, Landroidx/compose/material3/carousel/t0$a;-><init>(Landroidx/compose/material3/carousel/b0;)V

    .line 485
    sget-object v9, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 487
    const/high16 v16, 0x1c00000

    .line 489
    const/high16 v17, 0x70000

    .line 491
    const v22, 0xe000

    .line 494
    const/high16 p5, 0xe000000

    .line 496
    if-ne v6, v9, :cond_2b

    .line 498
    const v9, 0x104b8f19

    .line 501
    invoke-interface {v3, v9}, Landroidx/compose/runtime/h0;->N(I)V

    .line 504
    invoke-virtual {v1}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 507
    move-result-object v9

    .line 508
    invoke-interface {v8}, Landroidx/compose/foundation/layout/g8;->d()F

    .line 511
    move-result v24

    .line 512
    invoke-interface {v8}, Landroidx/compose/foundation/layout/g8;->a()F

    .line 515
    move-result v26

    .line 516
    const/16 v23, 0x0

    .line 518
    const/16 v25, 0x0

    .line 520
    const/16 v27, 0x5

    .line 522
    const/16 v28, 0x0

    .line 524
    invoke-static/range {v23 .. v28}, Landroidx/compose/foundation/layout/d8;->j(FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    .line 527
    move-result-object v23

    .line 528
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 531
    move-result-object v2

    .line 532
    sget-object v25, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 534
    invoke-virtual/range {v25 .. v25}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 537
    move-result-object v13

    .line 538
    if-ne v2, v13, :cond_2a

    .line 540
    new-instance v2, Landroidx/compose/material3/carousel/l;

    .line 542
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 545
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 548
    :cond_2a
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 550
    move-object/from16 v25, v0

    .line 552
    move/from16 v26, v5

    .line 554
    const/4 v0, 0x0

    .line 555
    const/4 v5, 0x0

    .line 556
    const/4 v13, 0x1

    .line 557
    invoke-static {v4, v0, v2, v13, v5}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 560
    move-result-object v0

    .line 561
    new-instance v2, Landroidx/compose/material3/carousel/z$a;

    .line 563
    invoke-direct {v2, v1, v15, v10}, Landroidx/compose/material3/carousel/z$a;-><init>(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/b0;Lkotlin/jvm/functions/Function4;)V

    .line 566
    const v5, -0x6c4f0050

    .line 569
    move-object/from16 p7, v0

    .line 571
    const/16 v0, 0x36

    .line 573
    invoke-static {v5, v13, v2, v3, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 576
    move-result-object v27

    .line 577
    and-int v0, v26, v22

    .line 579
    shr-int/lit8 v2, v26, 0x3

    .line 581
    and-int v2, v2, v17

    .line 583
    or-int/2addr v0, v2

    .line 584
    and-int v2, v26, v16

    .line 586
    or-int/2addr v0, v2

    .line 587
    and-int v2, v26, p5

    .line 589
    or-int v29, v0, v2

    .line 591
    const/16 v24, 0x0

    .line 593
    const/16 v26, 0x0

    .line 595
    const/16 v19, 0x0

    .line 597
    const/16 v22, 0x0

    .line 599
    move-object/from16 v16, v15

    .line 601
    move-object/from16 v15, v23

    .line 603
    const/16 v23, 0x0

    .line 605
    const/16 v30, 0x6000

    .line 607
    const/16 v31, 0x2e40

    .line 609
    move-object/from16 v28, v3

    .line 611
    move-object v13, v9

    .line 612
    move/from16 v17, v14

    .line 614
    move-object/from16 v14, p7

    .line 616
    invoke-static/range {v13 .. v31}, Landroidx/compose/foundation/pager/k0;->j(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$c;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 619
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 622
    goto/16 :goto_1d

    .line 624
    :cond_2b
    move-object/from16 v25, v0

    .line 626
    move/from16 v26, v5

    .line 628
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 630
    if-ne v6, v0, :cond_2d

    .line 632
    const v0, 0x1066e3e5

    .line 635
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 638
    invoke-virtual {v1}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 641
    move-result-object v13

    .line 642
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 645
    move-result-object v0

    .line 646
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 649
    move-result-object v0

    .line 650
    check-cast v0, Landroidx/compose/ui/unit/x;

    .line 652
    invoke-static {v8, v0}, Landroidx/compose/foundation/layout/d8;->o(Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/unit/x;)F

    .line 655
    move-result v27

    .line 656
    invoke-static {}, Landroidx/compose/ui/platform/o1;->u()Landroidx/compose/runtime/g6;

    .line 659
    move-result-object v0

    .line 660
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 663
    move-result-object v0

    .line 664
    check-cast v0, Landroidx/compose/ui/unit/x;

    .line 666
    invoke-static {v8, v0}, Landroidx/compose/foundation/layout/d8;->n(Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/unit/x;)F

    .line 669
    move-result v29

    .line 670
    const/16 v28, 0x0

    .line 672
    const/16 v30, 0x0

    .line 674
    const/16 v31, 0xa

    .line 676
    const/16 v32, 0x0

    .line 678
    invoke-static/range {v27 .. v32}, Landroidx/compose/foundation/layout/d8;->j(FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/g8;

    .line 681
    move-result-object v0

    .line 682
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 685
    move-result-object v2

    .line 686
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 688
    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 691
    move-result-object v5

    .line 692
    if-ne v2, v5, :cond_2c

    .line 694
    new-instance v2, Landroidx/compose/material3/carousel/m;

    .line 696
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 699
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 702
    :cond_2c
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 704
    const/4 v5, 0x1

    .line 705
    const/4 v9, 0x0

    .line 706
    const/4 v14, 0x0

    .line 707
    invoke-static {v4, v9, v2, v5, v14}, Landroidx/compose/ui/semantics/y;->f(Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 710
    move-result-object v14

    .line 711
    new-instance v2, Landroidx/compose/material3/carousel/z$b;

    .line 713
    invoke-direct {v2, v1, v15, v10}, Landroidx/compose/material3/carousel/z$b;-><init>(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/b0;Lkotlin/jvm/functions/Function4;)V

    .line 716
    const v9, -0x3e245007

    .line 719
    move-object/from16 p7, v0

    .line 721
    const/16 v0, 0x36

    .line 723
    invoke-static {v9, v5, v2, v3, v0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 726
    move-result-object v27

    .line 727
    and-int v0, v26, v22

    .line 729
    shr-int/lit8 v2, v26, 0x3

    .line 731
    and-int v2, v2, v17

    .line 733
    or-int/2addr v0, v2

    .line 734
    and-int v2, v26, v16

    .line 736
    or-int/2addr v0, v2

    .line 737
    and-int v2, v26, p5

    .line 739
    or-int v29, v0, v2

    .line 741
    const/16 v24, 0x0

    .line 743
    const/16 v26, 0x0

    .line 745
    const/16 v19, 0x0

    .line 747
    const/16 v22, 0x0

    .line 749
    const/16 v23, 0x0

    .line 751
    const/16 v30, 0x6000

    .line 753
    const/16 v31, 0x2e40

    .line 755
    move/from16 v17, p4

    .line 757
    move-object/from16 v28, v3

    .line 759
    move-object/from16 v16, v15

    .line 761
    move-object/from16 v15, p7

    .line 763
    invoke-static/range {v13 .. v31}, Landroidx/compose/foundation/pager/k0;->n(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/pager/q;IFLandroidx/compose/ui/e$b;Landroidx/compose/foundation/gestures/l5;ZZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/foundation/gestures/snapping/o;Landroidx/compose/foundation/f5;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;III)V

    .line 766
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 769
    goto :goto_1d

    .line 770
    :cond_2d
    const v0, 0x10816ab6

    .line 773
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 776
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->J()V

    .line 779
    :goto_1d
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 782
    move-result v0

    .line 783
    if-eqz v0, :cond_2e

    .line 785
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 788
    :cond_2e
    move/from16 v7, v18

    .line 790
    move-object/from16 v8, v20

    .line 792
    move/from16 v9, v21

    .line 794
    goto :goto_1e

    .line 795
    :cond_2f
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 798
    move/from16 v9, p8

    .line 800
    move-object v8, v13

    .line 801
    move v7, v15

    .line 802
    :goto_1e
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 805
    move-result-object v13

    .line 806
    if-eqz v13, :cond_30

    .line 808
    new-instance v0, Landroidx/compose/material3/carousel/n;

    .line 810
    move-object/from16 v3, p2

    .line 812
    move/from16 v5, p4

    .line 814
    move-object v2, v6

    .line 815
    move-object v6, v4

    .line 816
    move-object/from16 v4, p3

    .line 818
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/carousel/n;-><init>(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;II)V

    .line 821
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 823
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 826
    :cond_30
    return-void
.end method

.method private static final r(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/semantics/n;->b()I

    .line 9
    move-result v0

    .line 10
    invoke-static {p0, v0}, Landroidx/compose/ui/semantics/h0;->U1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method private static final s(Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/semantics/n;->b()I

    .line 9
    move-result v0

    .line 10
    invoke-static {p0, v0}, Landroidx/compose/ui/semantics/h0;->U1(Landroidx/compose/ui/semantics/k0;I)V

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method

.method private static final t(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    or-int/lit8 v0, p10, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v12

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object/from16 v3, p2

    .line 11
    move-object/from16 v4, p3

    .line 13
    move/from16 v5, p4

    .line 15
    move-object/from16 v6, p5

    .line 17
    move/from16 v7, p6

    .line 19
    move-object/from16 v8, p7

    .line 21
    move/from16 v9, p8

    .line 23
    move-object/from16 v10, p9

    .line 25
    move/from16 v13, p11

    .line 27
    move-object/from16 v11, p12

    .line 29
    invoke-static/range {v1 .. v13}, Landroidx/compose/material3/carousel/z;->q(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method public static final u(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V
    .locals 25
    .param p0    # Landroidx/compose/material3/carousel/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/l5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/carousel/j0;",
            "Landroidx/compose/ui/g0;",
            "FF",
            "Landroidx/compose/foundation/gestures/l5;",
            "ZFF",
            "Landroidx/compose/foundation/layout/g8;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/material3/carousel/f;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v13, p11

    .line 5
    move/from16 v14, p12

    .line 7
    const v6, 0x58fdd965

    .line 10
    move-object/from16 v0, p10

    .line 12
    invoke-interface {v0, v6}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v3

    .line 16
    and-int/lit8 v0, v14, 0x1

    .line 18
    if-eqz v0, :cond_0

    .line 20
    or-int/lit8 v0, v13, 0x6

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v0, v13, 0x6

    .line 25
    if-nez v0, :cond_2

    .line 27
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    const/4 v0, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v0, 0x2

    .line 36
    :goto_0
    or-int/2addr v0, v13

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v0, v13

    .line 39
    :goto_1
    and-int/lit8 v2, v14, 0x2

    .line 41
    if-eqz v2, :cond_4

    .line 43
    or-int/lit8 v0, v0, 0x30

    .line 45
    :cond_3
    move-object/from16 v4, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    and-int/lit8 v4, v13, 0x30

    .line 50
    if-nez v4, :cond_3

    .line 52
    move-object/from16 v4, p1

    .line 54
    invoke-interface {v3, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 57
    move-result v5

    .line 58
    if-eqz v5, :cond_5

    .line 60
    const/16 v5, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_5
    const/16 v5, 0x10

    .line 65
    :goto_2
    or-int/2addr v0, v5

    .line 66
    :goto_3
    and-int/lit8 v5, v14, 0x4

    .line 68
    if-eqz v5, :cond_7

    .line 70
    or-int/lit16 v0, v0, 0x180

    .line 72
    :cond_6
    move/from16 v8, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v8, v13, 0x180

    .line 77
    if-nez v8, :cond_6

    .line 79
    move/from16 v8, p2

    .line 81
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 84
    move-result v9

    .line 85
    if-eqz v9, :cond_8

    .line 87
    const/16 v9, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v9, 0x80

    .line 92
    :goto_4
    or-int/2addr v0, v9

    .line 93
    :goto_5
    and-int/lit8 v9, v14, 0x8

    .line 95
    if-eqz v9, :cond_a

    .line 97
    or-int/lit16 v0, v0, 0xc00

    .line 99
    :cond_9
    move/from16 v10, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v10, v13, 0xc00

    .line 104
    if-nez v10, :cond_9

    .line 106
    move/from16 v10, p3

    .line 108
    invoke-interface {v3, v10}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 111
    move-result v11

    .line 112
    if-eqz v11, :cond_b

    .line 114
    const/16 v11, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v11, 0x400

    .line 119
    :goto_6
    or-int/2addr v0, v11

    .line 120
    :goto_7
    and-int/lit16 v11, v13, 0x6000

    .line 122
    if-nez v11, :cond_e

    .line 124
    and-int/lit8 v11, v14, 0x10

    .line 126
    if-nez v11, :cond_c

    .line 128
    move-object/from16 v11, p4

    .line 130
    invoke-interface {v3, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v12

    .line 134
    if-eqz v12, :cond_d

    .line 136
    const/16 v12, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v11, p4

    .line 141
    :cond_d
    const/16 v12, 0x2000

    .line 143
    :goto_8
    or-int/2addr v0, v12

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v11, p4

    .line 147
    :goto_9
    and-int/lit8 v12, v14, 0x20

    .line 149
    const/high16 v15, 0x30000

    .line 151
    if-eqz v12, :cond_10

    .line 153
    or-int/2addr v0, v15

    .line 154
    :cond_f
    move/from16 v15, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v15, v13

    .line 158
    if-nez v15, :cond_f

    .line 160
    move/from16 v15, p5

    .line 162
    invoke-interface {v3, v15}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 165
    move-result v16

    .line 166
    if-eqz v16, :cond_11

    .line 168
    const/high16 v16, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v16, 0x10000

    .line 173
    :goto_a
    or-int v0, v0, v16

    .line 175
    :goto_b
    and-int/lit8 v16, v14, 0x40

    .line 177
    const/high16 v17, 0x180000

    .line 179
    if-eqz v16, :cond_12

    .line 181
    or-int v0, v0, v17

    .line 183
    move/from16 v7, p6

    .line 185
    goto :goto_d

    .line 186
    :cond_12
    and-int v17, v13, v17

    .line 188
    move/from16 v7, p6

    .line 190
    if-nez v17, :cond_14

    .line 192
    invoke-interface {v3, v7}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 195
    move-result v18

    .line 196
    if-eqz v18, :cond_13

    .line 198
    const/high16 v18, 0x100000

    .line 200
    goto :goto_c

    .line 201
    :cond_13
    const/high16 v18, 0x80000

    .line 203
    :goto_c
    or-int v0, v0, v18

    .line 205
    :cond_14
    :goto_d
    and-int/lit16 v6, v14, 0x80

    .line 207
    move/from16 v19, v2

    .line 209
    const/high16 v20, 0xc00000

    .line 211
    if-eqz v6, :cond_15

    .line 213
    or-int v0, v0, v20

    .line 215
    move/from16 v2, p7

    .line 217
    goto :goto_f

    .line 218
    :cond_15
    and-int v20, v13, v20

    .line 220
    move/from16 v2, p7

    .line 222
    if-nez v20, :cond_17

    .line 224
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 227
    move-result v21

    .line 228
    if-eqz v21, :cond_16

    .line 230
    const/high16 v21, 0x800000

    .line 232
    goto :goto_e

    .line 233
    :cond_16
    const/high16 v21, 0x400000

    .line 235
    :goto_e
    or-int v0, v0, v21

    .line 237
    :cond_17
    :goto_f
    and-int/lit16 v2, v14, 0x100

    .line 239
    const/high16 v21, 0x6000000

    .line 241
    if-eqz v2, :cond_19

    .line 243
    or-int v0, v0, v21

    .line 245
    :cond_18
    move/from16 v21, v2

    .line 247
    move-object/from16 v2, p8

    .line 249
    goto :goto_11

    .line 250
    :cond_19
    and-int v21, v13, v21

    .line 252
    if-nez v21, :cond_18

    .line 254
    move/from16 v21, v2

    .line 256
    move-object/from16 v2, p8

    .line 258
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 261
    move-result v22

    .line 262
    if-eqz v22, :cond_1a

    .line 264
    const/high16 v22, 0x4000000

    .line 266
    goto :goto_10

    .line 267
    :cond_1a
    const/high16 v22, 0x2000000

    .line 269
    :goto_10
    or-int v0, v0, v22

    .line 271
    :goto_11
    move/from16 v22, v0

    .line 273
    and-int/lit16 v0, v14, 0x200

    .line 275
    const/high16 v23, 0x30000000

    .line 277
    if-eqz v0, :cond_1c

    .line 279
    or-int v0, v22, v23

    .line 281
    move/from16 v22, v0

    .line 283
    :cond_1b
    move-object/from16 v0, p9

    .line 285
    goto :goto_13

    .line 286
    :cond_1c
    and-int v0, v13, v23

    .line 288
    if-nez v0, :cond_1b

    .line 290
    move-object/from16 v0, p9

    .line 292
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 295
    move-result v23

    .line 296
    if-eqz v23, :cond_1d

    .line 298
    const/high16 v23, 0x20000000

    .line 300
    goto :goto_12

    .line 301
    :cond_1d
    const/high16 v23, 0x10000000

    .line 303
    :goto_12
    or-int v22, v22, v23

    .line 305
    :goto_13
    const v23, 0x12492493

    .line 308
    and-int v0, v22, v23

    .line 310
    const/16 v23, 0x1

    .line 312
    const v1, 0x12492492

    .line 315
    const/4 v2, 0x0

    .line 316
    if-eq v0, v1, :cond_1e

    .line 318
    move/from16 v0, v23

    .line 320
    goto :goto_14

    .line 321
    :cond_1e
    move v0, v2

    .line 322
    :goto_14
    and-int/lit8 v1, v22, 0x1

    .line 324
    invoke-interface {v3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 327
    move-result v0

    .line 328
    if-eqz v0, :cond_31

    .line 330
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->u0()V

    .line 333
    and-int/lit8 v0, v13, 0x1

    .line 335
    const v24, -0xe001

    .line 338
    if-eqz v0, :cond_21

    .line 340
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->H()Z

    .line 343
    move-result v0

    .line 344
    if-eqz v0, :cond_1f

    .line 346
    goto :goto_16

    .line 347
    :cond_1f
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 350
    and-int/lit8 v0, v14, 0x10

    .line 352
    if-eqz v0, :cond_20

    .line 354
    and-int v22, v22, v24

    .line 356
    :cond_20
    const/high16 v0, 0x800000

    .line 358
    move-object/from16 v1, p0

    .line 360
    move v9, v2

    .line 361
    move-object v5, v4

    .line 362
    move v2, v7

    .line 363
    move v6, v10

    .line 364
    move-object v7, v11

    .line 365
    move/from16 v11, v22

    .line 367
    move/from16 v4, p7

    .line 369
    :goto_15
    move-object/from16 v10, p8

    .line 371
    goto/16 :goto_1a

    .line 373
    :cond_21
    :goto_16
    if-eqz v19, :cond_22

    .line 375
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 377
    move-object/from16 v19, v0

    .line 379
    goto :goto_17

    .line 380
    :cond_22
    move-object/from16 v19, v4

    .line 382
    :goto_17
    if-eqz v5, :cond_23

    .line 384
    sget-object v0, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 386
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 389
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 392
    move-result v0

    .line 393
    move v8, v0

    .line 394
    :cond_23
    if-eqz v9, :cond_24

    .line 396
    int-to-float v0, v2

    .line 397
    move v10, v0

    .line 398
    :cond_24
    and-int/lit8 v0, v14, 0x10

    .line 400
    if-eqz v0, :cond_25

    .line 402
    sget-object v0, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 404
    and-int/lit8 v1, v22, 0xe

    .line 406
    or-int/lit16 v4, v1, 0x180

    .line 408
    const/4 v5, 0x2

    .line 409
    move v1, v2

    .line 410
    const/4 v2, 0x0

    .line 411
    const/high16 v20, 0x800000

    .line 413
    move v9, v1

    .line 414
    move-object/from16 v1, p0

    .line 416
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/carousel/c;->f(Landroidx/compose/material3/carousel/j0;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;

    .line 419
    move-result-object v0

    .line 420
    and-int v22, v22, v24

    .line 422
    move-object v11, v0

    .line 423
    move/from16 v0, v20

    .line 425
    goto :goto_18

    .line 426
    :cond_25
    const/high16 v0, 0x800000

    .line 428
    move-object/from16 v1, p0

    .line 430
    move v9, v2

    .line 431
    :goto_18
    if-eqz v12, :cond_26

    .line 433
    move/from16 v15, v23

    .line 435
    :cond_26
    if-eqz v16, :cond_27

    .line 437
    sget-object v2, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 439
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/c;->c()F

    .line 442
    move-result v2

    .line 443
    move v7, v2

    .line 444
    :cond_27
    if-eqz v6, :cond_28

    .line 446
    sget-object v2, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 448
    invoke-virtual {v2}, Landroidx/compose/material3/carousel/c;->b()F

    .line 451
    move-result v2

    .line 452
    goto :goto_19

    .line 453
    :cond_28
    move/from16 v2, p7

    .line 455
    :goto_19
    if-eqz v21, :cond_29

    .line 457
    int-to-float v4, v9

    .line 458
    invoke-static {v4}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 461
    move-result-object v4

    .line 462
    move v6, v10

    .line 463
    move-object/from16 v5, v19

    .line 465
    move-object v10, v4

    .line 466
    move v4, v2

    .line 467
    move v2, v7

    .line 468
    move-object v7, v11

    .line 469
    move/from16 v11, v22

    .line 471
    goto :goto_1a

    .line 472
    :cond_29
    move v4, v2

    .line 473
    move v2, v7

    .line 474
    move v6, v10

    .line 475
    move-object v7, v11

    .line 476
    move-object/from16 v5, v19

    .line 478
    move/from16 v11, v22

    .line 480
    goto :goto_15

    .line 481
    :goto_1a
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->i0()V

    .line 484
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 487
    move-result v12

    .line 488
    if-eqz v12, :cond_2a

    .line 490
    const/4 v12, -0x1

    .line 491
    const-string v9, "androidx.compose.material3.carousel.HorizontalCenteredHeroCarousel (Carousel.kt:304)"

    .line 493
    const v0, 0x58fdd965

    .line 496
    invoke-static {v0, v11, v12, v9}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 499
    :cond_2a
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 502
    move-result-object v0

    .line 503
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 506
    move-result-object v0

    .line 507
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 509
    sget-object v9, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 511
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 514
    move-result v12

    .line 515
    move-object/from16 p2, v0

    .line 517
    and-int/lit16 v0, v11, 0x380

    .line 519
    move/from16 p5, v2

    .line 521
    const/16 v2, 0x100

    .line 523
    if-ne v0, v2, :cond_2b

    .line 525
    move/from16 v2, v23

    .line 527
    goto :goto_1b

    .line 528
    :cond_2b
    const/4 v2, 0x0

    .line 529
    :goto_1b
    or-int v0, v12, v2

    .line 531
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 534
    move-result v2

    .line 535
    or-int/2addr v0, v2

    .line 536
    const/high16 v2, 0x380000

    .line 538
    and-int v12, v11, v2

    .line 540
    move/from16 p7, v2

    .line 542
    const/high16 v2, 0x100000

    .line 544
    if-ne v12, v2, :cond_2c

    .line 546
    move/from16 v2, v23

    .line 548
    goto :goto_1c

    .line 549
    :cond_2c
    const/4 v2, 0x0

    .line 550
    :goto_1c
    or-int/2addr v0, v2

    .line 551
    const/high16 v2, 0x1c00000

    .line 553
    and-int v12, v11, v2

    .line 555
    move/from16 p8, v2

    .line 557
    const/high16 v2, 0x800000

    .line 559
    if-ne v12, v2, :cond_2d

    .line 561
    goto :goto_1d

    .line 562
    :cond_2d
    const/16 v23, 0x0

    .line 564
    :goto_1d
    or-int v0, v0, v23

    .line 566
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 569
    move-result-object v2

    .line 570
    if-nez v0, :cond_2f

    .line 572
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 574
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 577
    move-result-object v0

    .line 578
    if-ne v2, v0, :cond_2e

    .line 580
    goto :goto_1e

    .line 581
    :cond_2e
    move/from16 v17, p5

    .line 583
    move/from16 v18, v4

    .line 585
    move/from16 v16, v8

    .line 587
    goto :goto_1f

    .line 588
    :cond_2f
    :goto_1e
    new-instance v0, Landroidx/compose/material3/carousel/t;

    .line 590
    move-object/from16 p1, v0

    .line 592
    move-object/from16 p4, v1

    .line 594
    move/from16 p6, v4

    .line 596
    move/from16 p3, v8

    .line 598
    invoke-direct/range {p1 .. p6}, Landroidx/compose/material3/carousel/t;-><init>(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FF)V

    .line 601
    move-object/from16 v2, p1

    .line 603
    move/from16 v16, p3

    .line 605
    move/from16 v17, p5

    .line 607
    move/from16 v18, p6

    .line 609
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 612
    :goto_1f
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 614
    and-int/lit8 v0, v11, 0xe

    .line 616
    or-int/lit16 v0, v0, 0x6030

    .line 618
    shr-int/lit8 v1, v11, 0xf

    .line 620
    and-int/lit16 v1, v1, 0x1c00

    .line 622
    or-int/2addr v0, v1

    .line 623
    shl-int/lit8 v1, v11, 0xc

    .line 625
    const/high16 v4, 0x70000

    .line 627
    and-int/2addr v1, v4

    .line 628
    or-int/2addr v0, v1

    .line 629
    shl-int/lit8 v1, v11, 0x9

    .line 631
    and-int v4, v1, p7

    .line 633
    or-int/2addr v0, v4

    .line 634
    and-int v4, v1, p8

    .line 636
    or-int/2addr v0, v4

    .line 637
    const/high16 v4, 0xe000000

    .line 639
    and-int/2addr v1, v4

    .line 640
    or-int/2addr v0, v1

    .line 641
    const/high16 v1, 0x70000000

    .line 643
    and-int/2addr v1, v11

    .line 644
    or-int v11, v0, v1

    .line 646
    const/4 v12, 0x0

    .line 647
    const/4 v4, 0x2

    .line 648
    move-object v0, v10

    .line 649
    move-object v10, v3

    .line 650
    move-object v3, v0

    .line 651
    move-object/from16 v0, p0

    .line 653
    move-object v1, v9

    .line 654
    move v8, v15

    .line 655
    move-object/from16 v9, p9

    .line 657
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/carousel/z;->q(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 660
    move-object v4, v3

    .line 661
    move-object v3, v10

    .line 662
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 665
    move-result v0

    .line 666
    if-eqz v0, :cond_30

    .line 668
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 671
    :cond_30
    move-object v10, v3

    .line 672
    move-object v9, v4

    .line 673
    move-object v2, v5

    .line 674
    move v4, v6

    .line 675
    move-object v5, v7

    .line 676
    move v6, v8

    .line 677
    move/from16 v3, v16

    .line 679
    move/from16 v7, v17

    .line 681
    move/from16 v8, v18

    .line 683
    goto :goto_20

    .line 684
    :cond_31
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 687
    move-object/from16 v9, p8

    .line 689
    move-object v2, v4

    .line 690
    move v4, v10

    .line 691
    move-object v5, v11

    .line 692
    move v6, v15

    .line 693
    move-object v10, v3

    .line 694
    move v3, v8

    .line 695
    move/from16 v8, p7

    .line 697
    :goto_20
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 700
    move-result-object v15

    .line 701
    if-eqz v15, :cond_32

    .line 703
    new-instance v0, Landroidx/compose/material3/carousel/u;

    .line 705
    move-object/from16 v1, p0

    .line 707
    move-object/from16 v10, p9

    .line 709
    move v11, v13

    .line 710
    move v12, v14

    .line 711
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/carousel/u;-><init>(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;II)V

    .line 714
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 716
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 719
    :cond_32
    return-void
.end method

.method private static final v(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FFFF)Landroidx/compose/material3/carousel/p0;
    .locals 8

    .prologue
    .line 1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    invoke-interface {p0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 14
    move-result-object p1

    .line 15
    :goto_0
    move-object v2, p1

    .line 16
    goto :goto_1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    goto :goto_0

    .line 19
    :goto_1
    invoke-virtual {p2}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/material3/carousel/f0;->h1()Landroidx/compose/runtime/e5;

    .line 26
    move-result-object p1

    .line 27
    invoke-interface {p1}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Lkotlin/jvm/functions/Function0;

    .line 33
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    check-cast p1, Ljava/lang/Number;

    .line 39
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 42
    move-result v4

    .line 43
    invoke-interface {p0, p3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 46
    move-result v6

    .line 47
    invoke-interface {p0, p4}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 50
    move-result v7

    .line 51
    const/4 v5, 0x1

    .line 52
    move-object v0, p0

    .line 53
    move v1, p5

    .line 54
    move v3, p6

    .line 55
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/carousel/w0;->h(Landroidx/compose/ui/unit/e;FLjava/lang/Float;FIZFF)Landroidx/compose/material3/carousel/p0;

    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method

.method private static final w(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    or-int/lit8 v0, p10, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v12

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move/from16 v3, p2

    .line 11
    move/from16 v4, p3

    .line 13
    move-object/from16 v5, p4

    .line 15
    move/from16 v6, p5

    .line 17
    move/from16 v7, p6

    .line 19
    move/from16 v8, p7

    .line 21
    move-object/from16 v9, p8

    .line 23
    move-object/from16 v10, p9

    .line 25
    move/from16 v13, p11

    .line 27
    move-object/from16 v11, p12

    .line 29
    invoke-static/range {v1 .. v13}, Landroidx/compose/material3/carousel/z;->u(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method public static final x(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Landroidx/compose/material3/carousel/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/l5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/carousel/j0;",
            "F",
            "Landroidx/compose/ui/g0;",
            "F",
            "Landroidx/compose/foundation/gestures/l5;",
            "ZFF",
            "Landroidx/compose/foundation/layout/g8;",
            "Lkotlin/jvm/functions/Function4<",
            "-",
            "Landroidx/compose/material3/carousel/f;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v13, p11

    .line 5
    move/from16 v14, p12

    .line 7
    const v6, -0xd33ace2

    .line 10
    move-object/from16 v0, p10

    .line 12
    invoke-interface {v0, v6}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v3

    .line 16
    and-int/lit8 v0, v14, 0x1

    .line 18
    if-eqz v0, :cond_0

    .line 20
    or-int/lit8 v0, v13, 0x6

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v0, v13, 0x6

    .line 25
    if-nez v0, :cond_2

    .line 27
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    const/4 v0, 0x4

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 v0, 0x2

    .line 36
    :goto_0
    or-int/2addr v0, v13

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v0, v13

    .line 39
    :goto_1
    and-int/lit8 v2, v14, 0x2

    .line 41
    if-eqz v2, :cond_3

    .line 43
    or-int/lit8 v0, v0, 0x30

    .line 45
    move/from16 v8, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v2, v13, 0x30

    .line 50
    move/from16 v8, p1

    .line 52
    if-nez v2, :cond_5

    .line 54
    invoke-interface {v3, v8}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 57
    move-result v2

    .line 58
    if-eqz v2, :cond_4

    .line 60
    const/16 v2, 0x20

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    const/16 v2, 0x10

    .line 65
    :goto_2
    or-int/2addr v0, v2

    .line 66
    :cond_5
    :goto_3
    and-int/lit8 v2, v14, 0x4

    .line 68
    if-eqz v2, :cond_7

    .line 70
    or-int/lit16 v0, v0, 0x180

    .line 72
    :cond_6
    move-object/from16 v4, p2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    and-int/lit16 v4, v13, 0x180

    .line 77
    if-nez v4, :cond_6

    .line 79
    move-object/from16 v4, p2

    .line 81
    invoke-interface {v3, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v5

    .line 85
    if-eqz v5, :cond_8

    .line 87
    const/16 v5, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v5, 0x80

    .line 92
    :goto_4
    or-int/2addr v0, v5

    .line 93
    :goto_5
    and-int/lit8 v5, v14, 0x8

    .line 95
    if-eqz v5, :cond_a

    .line 97
    or-int/lit16 v0, v0, 0xc00

    .line 99
    :cond_9
    move/from16 v9, p3

    .line 101
    goto :goto_7

    .line 102
    :cond_a
    and-int/lit16 v9, v13, 0xc00

    .line 104
    if-nez v9, :cond_9

    .line 106
    move/from16 v9, p3

    .line 108
    invoke-interface {v3, v9}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 111
    move-result v10

    .line 112
    if-eqz v10, :cond_b

    .line 114
    const/16 v10, 0x800

    .line 116
    goto :goto_6

    .line 117
    :cond_b
    const/16 v10, 0x400

    .line 119
    :goto_6
    or-int/2addr v0, v10

    .line 120
    :goto_7
    and-int/lit16 v10, v13, 0x6000

    .line 122
    if-nez v10, :cond_e

    .line 124
    and-int/lit8 v10, v14, 0x10

    .line 126
    if-nez v10, :cond_c

    .line 128
    move-object/from16 v10, p4

    .line 130
    invoke-interface {v3, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 133
    move-result v11

    .line 134
    if-eqz v11, :cond_d

    .line 136
    const/16 v11, 0x4000

    .line 138
    goto :goto_8

    .line 139
    :cond_c
    move-object/from16 v10, p4

    .line 141
    :cond_d
    const/16 v11, 0x2000

    .line 143
    :goto_8
    or-int/2addr v0, v11

    .line 144
    goto :goto_9

    .line 145
    :cond_e
    move-object/from16 v10, p4

    .line 147
    :goto_9
    and-int/lit8 v11, v14, 0x20

    .line 149
    const/high16 v12, 0x30000

    .line 151
    if-eqz v11, :cond_10

    .line 153
    or-int/2addr v0, v12

    .line 154
    :cond_f
    move/from16 v12, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v12, v13

    .line 158
    if-nez v12, :cond_f

    .line 160
    move/from16 v12, p5

    .line 162
    invoke-interface {v3, v12}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 165
    move-result v15

    .line 166
    if-eqz v15, :cond_11

    .line 168
    const/high16 v15, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v15, 0x10000

    .line 173
    :goto_a
    or-int/2addr v0, v15

    .line 174
    :goto_b
    and-int/lit8 v15, v14, 0x40

    .line 176
    const/high16 v16, 0x180000

    .line 178
    if-eqz v15, :cond_12

    .line 180
    or-int v0, v0, v16

    .line 182
    move/from16 v7, p6

    .line 184
    goto :goto_d

    .line 185
    :cond_12
    and-int v16, v13, v16

    .line 187
    move/from16 v7, p6

    .line 189
    if-nez v16, :cond_14

    .line 191
    invoke-interface {v3, v7}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 194
    move-result v17

    .line 195
    if-eqz v17, :cond_13

    .line 197
    const/high16 v17, 0x100000

    .line 199
    goto :goto_c

    .line 200
    :cond_13
    const/high16 v17, 0x80000

    .line 202
    :goto_c
    or-int v0, v0, v17

    .line 204
    :cond_14
    :goto_d
    and-int/lit16 v6, v14, 0x80

    .line 206
    move/from16 v18, v2

    .line 208
    const/high16 v19, 0xc00000

    .line 210
    if-eqz v6, :cond_15

    .line 212
    or-int v0, v0, v19

    .line 214
    move/from16 v2, p7

    .line 216
    goto :goto_f

    .line 217
    :cond_15
    and-int v19, v13, v19

    .line 219
    move/from16 v2, p7

    .line 221
    if-nez v19, :cond_17

    .line 223
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 226
    move-result v20

    .line 227
    if-eqz v20, :cond_16

    .line 229
    const/high16 v20, 0x800000

    .line 231
    goto :goto_e

    .line 232
    :cond_16
    const/high16 v20, 0x400000

    .line 234
    :goto_e
    or-int v0, v0, v20

    .line 236
    :cond_17
    :goto_f
    and-int/lit16 v2, v14, 0x100

    .line 238
    const/high16 v20, 0x6000000

    .line 240
    if-eqz v2, :cond_19

    .line 242
    or-int v0, v0, v20

    .line 244
    :cond_18
    move/from16 v20, v2

    .line 246
    move-object/from16 v2, p8

    .line 248
    goto :goto_11

    .line 249
    :cond_19
    and-int v20, v13, v20

    .line 251
    if-nez v20, :cond_18

    .line 253
    move/from16 v20, v2

    .line 255
    move-object/from16 v2, p8

    .line 257
    invoke-interface {v3, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 260
    move-result v21

    .line 261
    if-eqz v21, :cond_1a

    .line 263
    const/high16 v21, 0x4000000

    .line 265
    goto :goto_10

    .line 266
    :cond_1a
    const/high16 v21, 0x2000000

    .line 268
    :goto_10
    or-int v0, v0, v21

    .line 270
    :goto_11
    move/from16 v21, v0

    .line 272
    and-int/lit16 v0, v14, 0x200

    .line 274
    const/high16 v22, 0x30000000

    .line 276
    if-eqz v0, :cond_1c

    .line 278
    or-int v0, v21, v22

    .line 280
    move/from16 v21, v0

    .line 282
    :cond_1b
    move-object/from16 v0, p9

    .line 284
    goto :goto_13

    .line 285
    :cond_1c
    and-int v0, v13, v22

    .line 287
    if-nez v0, :cond_1b

    .line 289
    move-object/from16 v0, p9

    .line 291
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 294
    move-result v22

    .line 295
    if-eqz v22, :cond_1d

    .line 297
    const/high16 v22, 0x20000000

    .line 299
    goto :goto_12

    .line 300
    :cond_1d
    const/high16 v22, 0x10000000

    .line 302
    :goto_12
    or-int v21, v21, v22

    .line 304
    :goto_13
    const v22, 0x12492493

    .line 307
    and-int v0, v21, v22

    .line 309
    const/16 v22, 0x1

    .line 311
    const v1, 0x12492492

    .line 314
    const/4 v2, 0x0

    .line 315
    if-eq v0, v1, :cond_1e

    .line 317
    move/from16 v0, v22

    .line 319
    goto :goto_14

    .line 320
    :cond_1e
    move v0, v2

    .line 321
    :goto_14
    and-int/lit8 v1, v21, 0x1

    .line 323
    invoke-interface {v3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 326
    move-result v0

    .line 327
    if-eqz v0, :cond_30

    .line 329
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->u0()V

    .line 332
    and-int/lit8 v0, v13, 0x1

    .line 334
    const v23, -0xe001

    .line 337
    if-eqz v0, :cond_21

    .line 339
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->H()Z

    .line 342
    move-result v0

    .line 343
    if-eqz v0, :cond_1f

    .line 345
    goto :goto_16

    .line 346
    :cond_1f
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 349
    and-int/lit8 v0, v14, 0x10

    .line 351
    if-eqz v0, :cond_20

    .line 353
    and-int v21, v21, v23

    .line 355
    :cond_20
    move-object/from16 v1, p0

    .line 357
    move v0, v2

    .line 358
    move-object v5, v4

    .line 359
    move v4, v7

    .line 360
    move v6, v9

    .line 361
    move-object v7, v10

    .line 362
    move v8, v12

    .line 363
    move/from16 v11, v21

    .line 365
    const/high16 v10, 0x800000

    .line 367
    move/from16 v2, p7

    .line 369
    :goto_15
    move-object/from16 v9, p8

    .line 371
    goto/16 :goto_1b

    .line 373
    :cond_21
    :goto_16
    if-eqz v18, :cond_22

    .line 375
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 377
    move-object/from16 v18, v0

    .line 379
    goto :goto_17

    .line 380
    :cond_22
    move-object/from16 v18, v4

    .line 382
    :goto_17
    if-eqz v5, :cond_23

    .line 384
    int-to-float v0, v2

    .line 385
    move v9, v0

    .line 386
    :cond_23
    and-int/lit8 v0, v14, 0x10

    .line 388
    if-eqz v0, :cond_24

    .line 390
    sget-object v0, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 392
    and-int/lit8 v1, v21, 0xe

    .line 394
    or-int/lit16 v4, v1, 0x180

    .line 396
    const/4 v5, 0x2

    .line 397
    move v1, v2

    .line 398
    const/4 v2, 0x0

    .line 399
    const/high16 v10, 0x800000

    .line 401
    move-object/from16 v1, p0

    .line 403
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/carousel/c;->f(Landroidx/compose/material3/carousel/j0;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;

    .line 406
    move-result-object v0

    .line 407
    and-int v21, v21, v23

    .line 409
    move-object v2, v0

    .line 410
    const/4 v0, 0x0

    .line 411
    goto :goto_18

    .line 412
    :cond_24
    const/high16 v10, 0x800000

    .line 414
    move-object/from16 v1, p0

    .line 416
    move v0, v2

    .line 417
    move-object/from16 v2, p4

    .line 419
    :goto_18
    if-eqz v11, :cond_25

    .line 421
    move/from16 v12, v22

    .line 423
    :cond_25
    if-eqz v15, :cond_26

    .line 425
    sget-object v4, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 427
    invoke-virtual {v4}, Landroidx/compose/material3/carousel/c;->c()F

    .line 430
    move-result v4

    .line 431
    goto :goto_19

    .line 432
    :cond_26
    move v4, v7

    .line 433
    :goto_19
    if-eqz v6, :cond_27

    .line 435
    sget-object v5, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 437
    invoke-virtual {v5}, Landroidx/compose/material3/carousel/c;->b()F

    .line 440
    move-result v5

    .line 441
    goto :goto_1a

    .line 442
    :cond_27
    move/from16 v5, p7

    .line 444
    :goto_1a
    if-eqz v20, :cond_28

    .line 446
    int-to-float v6, v0

    .line 447
    invoke-static {v6}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 450
    move-result-object v6

    .line 451
    move v7, v9

    .line 452
    move-object v9, v6

    .line 453
    move v6, v7

    .line 454
    move-object v7, v2

    .line 455
    move v2, v5

    .line 456
    move v8, v12

    .line 457
    move-object/from16 v5, v18

    .line 459
    move/from16 v11, v21

    .line 461
    goto :goto_1b

    .line 462
    :cond_28
    move-object v7, v2

    .line 463
    move v2, v5

    .line 464
    move v6, v9

    .line 465
    move v8, v12

    .line 466
    move-object/from16 v5, v18

    .line 468
    move/from16 v11, v21

    .line 470
    goto :goto_15

    .line 471
    :goto_1b
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->i0()V

    .line 474
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 477
    move-result v12

    .line 478
    if-eqz v12, :cond_29

    .line 480
    const/4 v12, -0x1

    .line 481
    const-string v15, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:120)"

    .line 483
    const v0, -0xd33ace2

    .line 486
    invoke-static {v0, v11, v12, v15}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 489
    :cond_29
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    .line 492
    move-result-object v0

    .line 493
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 496
    move-result-object v0

    .line 497
    check-cast v0, Landroidx/compose/ui/unit/e;

    .line 499
    sget-object v12, Landroidx/compose/foundation/gestures/u3;->Horizontal:Landroidx/compose/foundation/gestures/u3;

    .line 501
    invoke-interface {v3, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 504
    move-result v15

    .line 505
    and-int/lit8 v10, v11, 0x70

    .line 507
    move-object/from16 p3, v0

    .line 509
    const/16 v0, 0x20

    .line 511
    if-ne v10, v0, :cond_2a

    .line 513
    move/from16 v0, v22

    .line 515
    goto :goto_1c

    .line 516
    :cond_2a
    const/4 v0, 0x0

    .line 517
    :goto_1c
    or-int/2addr v0, v15

    .line 518
    invoke-interface {v3, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 521
    move-result v10

    .line 522
    or-int/2addr v0, v10

    .line 523
    const/high16 v10, 0x380000

    .line 525
    and-int v15, v11, v10

    .line 527
    move/from16 p8, v10

    .line 529
    const/high16 v10, 0x100000

    .line 531
    if-ne v15, v10, :cond_2b

    .line 533
    move/from16 v10, v22

    .line 535
    goto :goto_1d

    .line 536
    :cond_2b
    const/4 v10, 0x0

    .line 537
    :goto_1d
    or-int/2addr v0, v10

    .line 538
    const/high16 v10, 0x1c00000

    .line 540
    and-int v15, v11, v10

    .line 542
    move/from16 p10, v10

    .line 544
    const/high16 v10, 0x800000

    .line 546
    if-ne v15, v10, :cond_2c

    .line 548
    goto :goto_1e

    .line 549
    :cond_2c
    const/16 v22, 0x0

    .line 551
    :goto_1e
    or-int v0, v0, v22

    .line 553
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 556
    move-result-object v10

    .line 557
    if-nez v0, :cond_2e

    .line 559
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 561
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 564
    move-result-object v0

    .line 565
    if-ne v10, v0, :cond_2d

    .line 567
    goto :goto_1f

    .line 568
    :cond_2d
    move/from16 v16, v2

    .line 570
    move v15, v4

    .line 571
    goto :goto_20

    .line 572
    :cond_2e
    :goto_1f
    new-instance v0, Landroidx/compose/material3/carousel/x;

    .line 574
    move/from16 p4, p1

    .line 576
    move-object/from16 p2, v0

    .line 578
    move-object/from16 p5, v1

    .line 580
    move/from16 p7, v2

    .line 582
    move/from16 p6, v4

    .line 584
    invoke-direct/range {p2 .. p7}, Landroidx/compose/material3/carousel/x;-><init>(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FF)V

    .line 587
    move-object/from16 v10, p2

    .line 589
    move/from16 v15, p6

    .line 591
    move/from16 v16, p7

    .line 593
    invoke-interface {v3, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 596
    :goto_20
    move-object v2, v10

    .line 597
    check-cast v2, Lkotlin/jvm/functions/Function2;

    .line 599
    and-int/lit8 v0, v11, 0xe

    .line 601
    or-int/lit16 v0, v0, 0x6030

    .line 603
    shr-int/lit8 v1, v11, 0xf

    .line 605
    and-int/lit16 v1, v1, 0x1c00

    .line 607
    or-int/2addr v0, v1

    .line 608
    shl-int/lit8 v1, v11, 0x9

    .line 610
    const/high16 v4, 0x70000

    .line 612
    and-int/2addr v4, v1

    .line 613
    or-int/2addr v0, v4

    .line 614
    and-int v4, v1, p8

    .line 616
    or-int/2addr v0, v4

    .line 617
    and-int v4, v1, p10

    .line 619
    or-int/2addr v0, v4

    .line 620
    const/high16 v4, 0xe000000

    .line 622
    and-int/2addr v1, v4

    .line 623
    or-int/2addr v0, v1

    .line 624
    const/high16 v1, 0x70000000

    .line 626
    and-int/2addr v1, v11

    .line 627
    or-int v11, v0, v1

    .line 629
    move-object v1, v12

    .line 630
    const/4 v12, 0x0

    .line 631
    const/4 v4, 0x2

    .line 632
    move-object/from16 v0, p0

    .line 634
    move-object v10, v3

    .line 635
    move-object v3, v9

    .line 636
    move-object/from16 v9, p9

    .line 638
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/carousel/z;->q(Landroidx/compose/material3/carousel/j0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/g8;ILandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZLkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 641
    move-object v0, v3

    .line 642
    move-object v3, v10

    .line 643
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 646
    move-result v1

    .line 647
    if-eqz v1, :cond_2f

    .line 649
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 652
    :cond_2f
    move-object v9, v0

    .line 653
    move-object v4, v5

    .line 654
    move-object v5, v7

    .line 655
    move v7, v15

    .line 656
    goto :goto_21

    .line 657
    :cond_30
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->E()V

    .line 660
    move-object/from16 v5, p4

    .line 662
    move/from16 v16, p7

    .line 664
    move v6, v9

    .line 665
    move v8, v12

    .line 666
    move-object/from16 v9, p8

    .line 668
    :goto_21
    invoke-interface {v3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 671
    move-result-object v15

    .line 672
    if-eqz v15, :cond_31

    .line 674
    new-instance v0, Landroidx/compose/material3/carousel/j;

    .line 676
    move-object/from16 v1, p0

    .line 678
    move/from16 v2, p1

    .line 680
    move-object/from16 v10, p9

    .line 682
    move-object v3, v4

    .line 683
    move v4, v6

    .line 684
    move v6, v8

    .line 685
    move v11, v13

    .line 686
    move v12, v14

    .line 687
    move/from16 v8, v16

    .line 689
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/carousel/j;-><init>(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;II)V

    .line 692
    check-cast v15, Landroidx/compose/runtime/m6;

    .line 694
    invoke-virtual {v15, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 697
    :cond_31
    return-void
.end method

.method public static final y(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;FFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V
    .locals 26
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Kept for binary compatibility"
    .end annotation

    .prologue
    .line 1
    move/from16 v10, p10

    .line 3
    move/from16 v11, p11

    .line 5
    const v0, -0x711ad3e

    .line 8
    move-object/from16 v1, p9

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v4

    .line 14
    and-int/lit8 v1, v11, 0x1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    or-int/lit8 v1, v10, 0x6

    .line 20
    move-object/from16 v12, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v1, v10, 0x6

    .line 25
    move-object/from16 v12, p0

    .line 27
    if-nez v1, :cond_2

    .line 29
    invoke-interface {v4, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 35
    const/4 v1, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v1, 0x2

    .line 38
    :goto_0
    or-int/2addr v1, v10

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v1, v10

    .line 41
    :goto_1
    and-int/lit8 v2, v11, 0x2

    .line 43
    if-eqz v2, :cond_3

    .line 45
    or-int/lit8 v1, v1, 0x30

    .line 47
    move/from16 v13, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v2, v10, 0x30

    .line 52
    move/from16 v13, p1

    .line 54
    if-nez v2, :cond_5

    .line 56
    invoke-interface {v4, v13}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_4

    .line 62
    const/16 v2, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v2, 0x10

    .line 67
    :goto_2
    or-int/2addr v1, v2

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v2, v11, 0x4

    .line 70
    if-eqz v2, :cond_7

    .line 72
    or-int/lit16 v1, v1, 0x180

    .line 74
    :cond_6
    move-object/from16 v3, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_7
    and-int/lit16 v3, v10, 0x180

    .line 79
    if-nez v3, :cond_6

    .line 81
    move-object/from16 v3, p2

    .line 83
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 86
    move-result v5

    .line 87
    if-eqz v5, :cond_8

    .line 89
    const/16 v5, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_8
    const/16 v5, 0x80

    .line 94
    :goto_4
    or-int/2addr v1, v5

    .line 95
    :goto_5
    and-int/lit8 v5, v11, 0x8

    .line 97
    if-eqz v5, :cond_a

    .line 99
    or-int/lit16 v1, v1, 0xc00

    .line 101
    :cond_9
    move/from16 v6, p3

    .line 103
    goto :goto_7

    .line 104
    :cond_a
    and-int/lit16 v6, v10, 0xc00

    .line 106
    if-nez v6, :cond_9

    .line 108
    move/from16 v6, p3

    .line 110
    invoke-interface {v4, v6}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 113
    move-result v7

    .line 114
    if-eqz v7, :cond_b

    .line 116
    const/16 v7, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_b
    const/16 v7, 0x400

    .line 121
    :goto_6
    or-int/2addr v1, v7

    .line 122
    :goto_7
    and-int/lit16 v7, v10, 0x6000

    .line 124
    if-nez v7, :cond_e

    .line 126
    and-int/lit8 v7, v11, 0x10

    .line 128
    if-nez v7, :cond_c

    .line 130
    move-object/from16 v7, p4

    .line 132
    invoke-interface {v4, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 135
    move-result v8

    .line 136
    if-eqz v8, :cond_d

    .line 138
    const/16 v8, 0x4000

    .line 140
    goto :goto_8

    .line 141
    :cond_c
    move-object/from16 v7, p4

    .line 143
    :cond_d
    const/16 v8, 0x2000

    .line 145
    :goto_8
    or-int/2addr v1, v8

    .line 146
    goto :goto_9

    .line 147
    :cond_e
    move-object/from16 v7, p4

    .line 149
    :goto_9
    and-int/lit8 v8, v11, 0x20

    .line 151
    const/high16 v9, 0x30000

    .line 153
    if-eqz v8, :cond_10

    .line 155
    or-int/2addr v1, v9

    .line 156
    :cond_f
    move/from16 v14, p5

    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int v14, v10, v9

    .line 161
    if-nez v14, :cond_f

    .line 163
    move/from16 v14, p5

    .line 165
    invoke-interface {v4, v14}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 168
    move-result v15

    .line 169
    if-eqz v15, :cond_11

    .line 171
    const/high16 v15, 0x20000

    .line 173
    goto :goto_a

    .line 174
    :cond_11
    const/high16 v15, 0x10000

    .line 176
    :goto_a
    or-int/2addr v1, v15

    .line 177
    :goto_b
    and-int/lit8 v15, v11, 0x40

    .line 179
    const/high16 v16, 0x180000

    .line 181
    if-eqz v15, :cond_12

    .line 183
    or-int v1, v1, v16

    .line 185
    move/from16 p9, v9

    .line 187
    move/from16 v9, p6

    .line 189
    goto :goto_d

    .line 190
    :cond_12
    and-int v16, v10, v16

    .line 192
    move/from16 p9, v9

    .line 194
    move/from16 v9, p6

    .line 196
    if-nez v16, :cond_14

    .line 198
    invoke-interface {v4, v9}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 201
    move-result v16

    .line 202
    if-eqz v16, :cond_13

    .line 204
    const/high16 v16, 0x100000

    .line 206
    goto :goto_c

    .line 207
    :cond_13
    const/high16 v16, 0x80000

    .line 209
    :goto_c
    or-int v1, v1, v16

    .line 211
    :cond_14
    :goto_d
    and-int/lit16 v0, v11, 0x80

    .line 213
    const/high16 v17, 0xc00000

    .line 215
    if-eqz v0, :cond_15

    .line 217
    or-int v1, v1, v17

    .line 219
    move-object/from16 v3, p7

    .line 221
    goto :goto_f

    .line 222
    :cond_15
    and-int v17, v10, v17

    .line 224
    move-object/from16 v3, p7

    .line 226
    if-nez v17, :cond_17

    .line 228
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 231
    move-result v17

    .line 232
    if-eqz v17, :cond_16

    .line 234
    const/high16 v17, 0x800000

    .line 236
    goto :goto_e

    .line 237
    :cond_16
    const/high16 v17, 0x400000

    .line 239
    :goto_e
    or-int v1, v1, v17

    .line 241
    :cond_17
    :goto_f
    move/from16 v17, v0

    .line 243
    and-int/lit16 v0, v11, 0x100

    .line 245
    const/high16 v18, 0x6000000

    .line 247
    if-eqz v0, :cond_19

    .line 249
    or-int v1, v1, v18

    .line 251
    :cond_18
    move-object/from16 v0, p8

    .line 253
    :goto_10
    move/from16 v18, v1

    .line 255
    goto :goto_12

    .line 256
    :cond_19
    and-int v0, v10, v18

    .line 258
    if-nez v0, :cond_18

    .line 260
    move-object/from16 v0, p8

    .line 262
    invoke-interface {v4, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 265
    move-result v18

    .line 266
    if-eqz v18, :cond_1a

    .line 268
    const/high16 v18, 0x4000000

    .line 270
    goto :goto_11

    .line 271
    :cond_1a
    const/high16 v18, 0x2000000

    .line 273
    :goto_11
    or-int v1, v1, v18

    .line 275
    goto :goto_10

    .line 276
    :goto_12
    const v1, 0x2492493

    .line 279
    and-int v1, v18, v1

    .line 281
    const v0, 0x2492492

    .line 284
    const/4 v3, 0x0

    .line 285
    if-eq v1, v0, :cond_1b

    .line 287
    const/4 v0, 0x1

    .line 288
    goto :goto_13

    .line 289
    :cond_1b
    move v0, v3

    .line 290
    :goto_13
    and-int/lit8 v1, v18, 0x1

    .line 292
    invoke-interface {v4, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_27

    .line 298
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->u0()V

    .line 301
    and-int/lit8 v0, v10, 0x1

    .line 303
    const v19, -0xe001

    .line 306
    if-eqz v0, :cond_1e

    .line 308
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->H()Z

    .line 311
    move-result v0

    .line 312
    if-eqz v0, :cond_1c

    .line 314
    goto :goto_14

    .line 315
    :cond_1c
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 318
    and-int/lit8 v0, v11, 0x10

    .line 320
    if-eqz v0, :cond_1d

    .line 322
    and-int v18, v18, v19

    .line 324
    :cond_1d
    move-object/from16 v20, p7

    .line 326
    move v15, v6

    .line 327
    move-object/from16 v16, v7

    .line 329
    move/from16 v19, v9

    .line 331
    move/from16 v0, v18

    .line 333
    const v1, -0x711ad3e

    .line 336
    move/from16 v18, v14

    .line 338
    move-object/from16 v14, p2

    .line 340
    goto/16 :goto_18

    .line 342
    :cond_1e
    :goto_14
    if-eqz v2, :cond_1f

    .line 344
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 346
    goto :goto_15

    .line 347
    :cond_1f
    move-object/from16 v0, p2

    .line 349
    :goto_15
    if-eqz v5, :cond_20

    .line 351
    int-to-float v1, v3

    .line 352
    move/from16 v20, v1

    .line 354
    goto :goto_16

    .line 355
    :cond_20
    move/from16 v20, v6

    .line 357
    :goto_16
    and-int/lit8 v1, v11, 0x10

    .line 359
    if-eqz v1, :cond_21

    .line 361
    sget-object v1, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 363
    and-int/lit8 v2, v18, 0xe

    .line 365
    or-int/lit16 v5, v2, 0x180

    .line 367
    const/4 v6, 0x2

    .line 368
    move v2, v3

    .line 369
    const/4 v3, 0x0

    .line 370
    move-object/from16 v25, v12

    .line 372
    move v12, v2

    .line 373
    move-object/from16 v2, v25

    .line 375
    invoke-virtual/range {v1 .. v6}, Landroidx/compose/material3/carousel/c;->f(Landroidx/compose/material3/carousel/j0;Landroidx/compose/animation/core/n;Landroidx/compose/runtime/h0;II)Landroidx/compose/foundation/gestures/l5;

    .line 378
    move-result-object v1

    .line 379
    and-int v18, v18, v19

    .line 381
    move-object v7, v1

    .line 382
    goto :goto_17

    .line 383
    :cond_21
    move v12, v3

    .line 384
    :goto_17
    if-eqz v8, :cond_22

    .line 386
    sget-object v1, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 388
    invoke-virtual {v1}, Landroidx/compose/material3/carousel/c;->c()F

    .line 391
    move-result v1

    .line 392
    move v14, v1

    .line 393
    :cond_22
    if-eqz v15, :cond_23

    .line 395
    sget-object v1, Landroidx/compose/material3/carousel/c;->a:Landroidx/compose/material3/carousel/c;

    .line 397
    invoke-virtual {v1}, Landroidx/compose/material3/carousel/c;->b()F

    .line 400
    move-result v1

    .line 401
    move v9, v1

    .line 402
    :cond_23
    if-eqz v17, :cond_24

    .line 404
    int-to-float v1, v12

    .line 405
    invoke-static {v1}, Landroidx/compose/foundation/layout/d8;->f(F)Landroidx/compose/foundation/layout/g8;

    .line 408
    move-result-object v1

    .line 409
    move v15, v14

    .line 410
    move-object v14, v0

    .line 411
    move/from16 v0, v18

    .line 413
    move/from16 v18, v15

    .line 415
    move-object/from16 v16, v7

    .line 417
    move/from16 v19, v9

    .line 419
    move/from16 v15, v20

    .line 421
    move-object/from16 v20, v1

    .line 423
    const v1, -0x711ad3e

    .line 426
    goto :goto_18

    .line 427
    :cond_24
    move v1, v14

    .line 428
    move-object v14, v0

    .line 429
    move/from16 v0, v18

    .line 431
    move/from16 v18, v1

    .line 433
    move-object/from16 v16, v7

    .line 435
    move/from16 v19, v9

    .line 437
    move/from16 v15, v20

    .line 439
    const v1, -0x711ad3e

    .line 442
    move-object/from16 v20, p7

    .line 444
    :goto_18
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->i0()V

    .line 447
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 450
    move-result v2

    .line 451
    if-eqz v2, :cond_25

    .line 453
    const/4 v2, -0x1

    .line 454
    const-string v3, "androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel (Carousel.kt:165)"

    .line 456
    invoke-static {v1, v0, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 459
    :cond_25
    and-int/lit8 v1, v0, 0xe

    .line 461
    or-int v1, v1, p9

    .line 463
    and-int/lit8 v2, v0, 0x70

    .line 465
    or-int/2addr v1, v2

    .line 466
    and-int/lit16 v2, v0, 0x380

    .line 468
    or-int/2addr v1, v2

    .line 469
    and-int/lit16 v2, v0, 0x1c00

    .line 471
    or-int/2addr v1, v2

    .line 472
    const v2, 0xe000

    .line 475
    and-int/2addr v2, v0

    .line 476
    or-int/2addr v1, v2

    .line 477
    shl-int/lit8 v0, v0, 0x3

    .line 479
    const/high16 v2, 0x380000

    .line 481
    and-int/2addr v2, v0

    .line 482
    or-int/2addr v1, v2

    .line 483
    const/high16 v2, 0x1c00000

    .line 485
    and-int/2addr v2, v0

    .line 486
    or-int/2addr v1, v2

    .line 487
    const/high16 v2, 0xe000000

    .line 489
    and-int/2addr v2, v0

    .line 490
    or-int/2addr v1, v2

    .line 491
    const/high16 v2, 0x70000000

    .line 493
    and-int/2addr v0, v2

    .line 494
    or-int v23, v1, v0

    .line 496
    const/16 v24, 0x0

    .line 498
    const/16 v17, 0x1

    .line 500
    move-object/from16 v12, p0

    .line 502
    move-object/from16 v21, p8

    .line 504
    move-object/from16 v22, v4

    .line 506
    invoke-static/range {v12 .. v24}, Landroidx/compose/material3/carousel/z;->x(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/h0;II)V

    .line 509
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 512
    move-result v0

    .line 513
    if-eqz v0, :cond_26

    .line 515
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 518
    :cond_26
    move-object/from16 v22, v4

    .line 520
    move-object v3, v14

    .line 521
    move v4, v15

    .line 522
    move-object/from16 v5, v16

    .line 524
    move/from16 v6, v18

    .line 526
    move/from16 v7, v19

    .line 528
    move-object/from16 v8, v20

    .line 530
    goto :goto_19

    .line 531
    :cond_27
    invoke-interface {v4}, Landroidx/compose/runtime/h0;->E()V

    .line 534
    move-object/from16 v3, p2

    .line 536
    move-object/from16 v8, p7

    .line 538
    move-object/from16 v22, v4

    .line 540
    move v4, v6

    .line 541
    move-object v5, v7

    .line 542
    move v7, v9

    .line 543
    move v6, v14

    .line 544
    :goto_19
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 547
    move-result-object v12

    .line 548
    if-eqz v12, :cond_28

    .line 550
    new-instance v0, Landroidx/compose/material3/carousel/o;

    .line 552
    move-object/from16 v1, p0

    .line 554
    move/from16 v2, p1

    .line 556
    move-object/from16 v9, p8

    .line 558
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/carousel/o;-><init>(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;FFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;II)V

    .line 561
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 563
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 566
    :cond_28
    return-void
.end method

.method private static final z(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FFFF)Landroidx/compose/material3/carousel/p0;
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 4
    move-result p1

    .line 5
    invoke-virtual {p2}, Landroidx/compose/material3/carousel/j0;->y()Landroidx/compose/material3/carousel/f0;

    .line 8
    move-result-object p2

    .line 9
    invoke-virtual {p2}, Landroidx/compose/material3/carousel/f0;->h1()Landroidx/compose/runtime/e5;

    .line 12
    move-result-object p2

    .line 13
    invoke-interface {p2}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 16
    move-result-object p2

    .line 17
    check-cast p2, Lkotlin/jvm/functions/Function0;

    .line 19
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 22
    move-result-object p2

    .line 23
    check-cast p2, Ljava/lang/Number;

    .line 25
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 28
    move-result p2

    .line 29
    invoke-interface {p0, p3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 32
    move-result p3

    .line 33
    invoke-interface {p0, p4}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 36
    move-result p4

    .line 37
    move v0, p2

    .line 38
    move p2, p1

    .line 39
    move p1, p5

    .line 40
    move p5, p3

    .line 41
    move p3, p6

    .line 42
    move p6, p4

    .line 43
    move p4, v0

    .line 44
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/carousel/w0;->j(Landroidx/compose/ui/unit/e;FFFIFF)Landroidx/compose/material3/carousel/p0;

    .line 47
    move-result-object p0

    .line 48
    return-object p0
.end method
