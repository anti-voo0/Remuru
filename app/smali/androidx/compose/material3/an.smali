.class public final Landroidx/compose/material3/an;
.super Ljava/lang/Object;
.source "NavigationBar.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,815:1\n75#2:816\n75#2:868\n1282#3,6:817\n1282#3,6:823\n1282#3,6:829\n1282#3,6:873\n1282#3,6:879\n1282#3,6:885\n1282#3,6:895\n1282#3,6:969\n70#4,6:835\n77#4:894\n70#4:928\n67#4,9:929\n77#4:968\n70#4:975\n67#4,9:976\n77#4:1015\n79#5,6:841\n86#5,3:856\n89#5,2:865\n93#5:893\n79#5,6:901\n86#5,3:916\n89#5,2:925\n79#5,6:938\n86#5,3:953\n89#5,2:962\n93#5:967\n79#5,6:985\n86#5,3:1000\n89#5,2:1009\n93#5:1014\n93#5:1018\n347#6,9:847\n356#6:867\n357#6,2:891\n347#6,9:907\n356#6:927\n347#6,9:944\n356#6,3:964\n347#6,9:991\n356#6,3:1011\n357#6,2:1016\n4206#7,6:859\n4206#7,6:919\n4206#7,6:956\n4206#7,6:1003\n30#8:869\n53#9,3:870\n85#9:1023\n78#10:1019\n111#10,2:1020\n54#11:1022\n113#12:1024\n113#12:1025\n113#12:1044\n113#12:1045\n52#13,9:1026\n52#13,9:1035\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt\n*L\n120#1:816\n276#1:868\n208#1:817,6\n242#1:823,6\n256#1:829,6\n282#1:873,6\n314#1:879,6\n315#1:885,6\n573#1:895,6\n565#1:969,6\n244#1:835,6\n244#1:894\n561#1:928\n561#1:929,9\n561#1:968\n564#1:975\n564#1:976,9\n564#1:1015\n244#1:841,6\n244#1:856,3\n244#1:865,2\n244#1:893\n555#1:901,6\n555#1:916,3\n555#1:925,2\n561#1:938,6\n561#1:953,3\n561#1:962,2\n561#1:967\n564#1:985,6\n564#1:1000,3\n564#1:1009,2\n564#1:1014\n555#1:1018\n244#1:847,9\n244#1:867\n244#1:891,2\n555#1:907,9\n555#1:927\n561#1:944,9\n561#1:964,3\n564#1:991,9\n564#1:1011,3\n555#1:1016,2\n244#1:859,6\n555#1:919,6\n561#1:956,6\n564#1:1003,6\n279#1:869\n279#1:870,3\n256#1:1023\n242#1:1019\n242#1:1020,2\n256#1:1022\n755#1:1024\n758#1:1025\n769#1:1044\n772#1:1045\n761#1:1026,9\n766#1:1035,9\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0002\u001a_\u0010\u000f\u001a\u00020\u000b2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u001c\u0010\u000e\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t\u00a2\u0006\u0002\u0008\u000c\u00a2\u0006\u0002\u0008\rH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u0087\u0001\u0010\u001d\u001a\u00020\u000b*\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u000c\u0010\u0014\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u00132\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013\u00a2\u0006\u0002\u0008\u000c2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00112\u0015\u0008\u0002\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013\u00a2\u0006\u0002\u0008\u000c2\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00112\u0008\u0008\u0002\u0010\u001a\u001a\u00020\u00192\n\u0008\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007\u00a2\u0006\u0004\u0008\u001d\u0010\u001e\u001a\u0081\u0001\u0010$\u001a\u00020\u000b2\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013\u00a2\u0006\u0002\u0008\u000c2\u0011\u0010 \u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013\u00a2\u0006\u0002\u0008\u000c2\u0011\u0010\u0015\u001a\r\u0012\u0004\u0012\u00020\u000b0\u0013\u00a2\u0006\u0002\u0008\u000c2\u0013\u0010\u0017\u001a\u000f\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0013\u00a2\u0006\u0002\u0008\u000c2\u0006\u0010\u0018\u001a\u00020\u00112\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020!0\u00132\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00020!0\u0013H\u0003\u00a2\u0006\u0004\u0008$\u0010%\u001a5\u0010.\u001a\u00020-*\u00020&2\u0006\u0010(\u001a\u00020\'2\u0006\u0010)\u001a\u00020\'2\u0008\u0010*\u001a\u0004\u0018\u00010\'2\u0006\u0010,\u001a\u00020+H\u0002\u00a2\u0006\u0004\u0008.\u0010/\u001aM\u00102\u001a\u00020-*\u00020&2\u0006\u00100\u001a\u00020\'2\u0006\u0010(\u001a\u00020\'2\u0006\u0010)\u001a\u00020\'2\u0008\u0010*\u001a\u0004\u0018\u00010\'2\u0006\u0010,\u001a\u00020+2\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u00101\u001a\u00020!H\u0002\u00a2\u0006\u0004\u00082\u00103\"\u0014\u00107\u001a\u0002048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00085\u00106\"\u0014\u00109\u001a\u0002048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00088\u00106\"\u0014\u0010;\u001a\u0002048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008:\u00106\"\u0014\u0010=\u001a\u0002048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008<\u00106\"\u0014\u0010@\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u0010?\"\u001a\u0010D\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008A\u0010?\u001a\u0004\u0008B\u0010C\"\u001a\u0010G\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008E\u0010?\u001a\u0004\u0008F\u0010C\"\u0014\u0010I\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008H\u0010?\"\u001a\u0010L\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008J\u0010?\u001a\u0004\u0008K\u0010C\"\u0014\u0010N\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008M\u0010?\"\u001a\u0010P\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008O\u0010?\u001a\u0004\u0008?\u0010C\" \u0010V\u001a\u0008\u0012\u0004\u0012\u00020R0Q8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010S\u001a\u0004\u0008T\u0010U\u00a8\u0006[\u00b2\u0006\u000c\u0010W\u001a\u00020\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010X\u001a\u00020\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000e\u0010Z\u001a\u00020Y8\n@\nX\u008a\u008e\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "contentColor",
        "Landroidx/compose/ui/unit/i;",
        "tonalElevation",
        "Landroidx/compose/foundation/layout/qa;",
        "windowInsets",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/f9;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "l",
        "(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "",
        "selected",
        "Lkotlin/Function0;",
        "onClick",
        "icon",
        "enabled",
        "label",
        "alwaysShowLabel",
        "Landroidx/compose/material3/nm;",
        "colors",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "m",
        "(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "indicatorRipple",
        "indicator",
        "",
        "alphaAnimationProgress",
        "sizeAnimationProgress",
        "t",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/t2;",
        "iconPlaceable",
        "indicatorRipplePlaceable",
        "indicatorPlaceable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "G",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;",
        "labelPlaceable",
        "animationProgress",
        "I",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JZF)Landroidx/compose/ui/layout/g1;",
        "",
        "a",
        "Ljava/lang/String;",
        "IndicatorRippleLayoutIdTag",
        "b",
        "IndicatorLayoutIdTag",
        "c",
        "IconLayoutIdTag",
        "d",
        "LabelLayoutIdTag",
        "e",
        "F",
        "NavigationBarHeight",
        "f",
        "E",
        "()F",
        "NavigationBarItemHorizontalPadding",
        "g",
        "D",
        "NavigationBarIndicatorToLabelPadding",
        "h",
        "IndicatorHorizontalPadding",
        "i",
        "B",
        "IndicatorVerticalPadding",
        "j",
        "IndicatorVerticalOffset",
        "k",
        "NavigationBarItemToIconMinimumPadding",
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/material3/cn;",
        "Landroidx/compose/runtime/g6;",
        "C",
        "()Landroidx/compose/runtime/g6;",
        "LocalNavigationBarOverride",
        "iconColor",
        "textColor",
        "",
        "itemWidth",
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
        "SMAP\nNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 11 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 12 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 13 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,815:1\n75#2:816\n75#2:868\n1282#3,6:817\n1282#3,6:823\n1282#3,6:829\n1282#3,6:873\n1282#3,6:879\n1282#3,6:885\n1282#3,6:895\n1282#3,6:969\n70#4,6:835\n77#4:894\n70#4:928\n67#4,9:929\n77#4:968\n70#4:975\n67#4,9:976\n77#4:1015\n79#5,6:841\n86#5,3:856\n89#5,2:865\n93#5:893\n79#5,6:901\n86#5,3:916\n89#5,2:925\n79#5,6:938\n86#5,3:953\n89#5,2:962\n93#5:967\n79#5,6:985\n86#5,3:1000\n89#5,2:1009\n93#5:1014\n93#5:1018\n347#6,9:847\n356#6:867\n357#6,2:891\n347#6,9:907\n356#6:927\n347#6,9:944\n356#6,3:964\n347#6,9:991\n356#6,3:1011\n357#6,2:1016\n4206#7,6:859\n4206#7,6:919\n4206#7,6:956\n4206#7,6:1003\n30#8:869\n53#9,3:870\n85#9:1023\n78#10:1019\n111#10,2:1020\n54#11:1022\n113#12:1024\n113#12:1025\n113#12:1044\n113#12:1045\n52#13,9:1026\n52#13,9:1035\n*S KotlinDebug\n*F\n+ 1 NavigationBar.kt\nandroidx/compose/material3/NavigationBarKt\n*L\n120#1:816\n276#1:868\n208#1:817,6\n242#1:823,6\n256#1:829,6\n282#1:873,6\n314#1:879,6\n315#1:885,6\n573#1:895,6\n565#1:969,6\n244#1:835,6\n244#1:894\n561#1:928\n561#1:929,9\n561#1:968\n564#1:975\n564#1:976,9\n564#1:1015\n244#1:841,6\n244#1:856,3\n244#1:865,2\n244#1:893\n555#1:901,6\n555#1:916,3\n555#1:925,2\n561#1:938,6\n561#1:953,3\n561#1:962,2\n561#1:967\n564#1:985,6\n564#1:1000,3\n564#1:1009,2\n564#1:1014\n555#1:1018\n244#1:847,9\n244#1:867\n244#1:891,2\n555#1:907,9\n555#1:927\n561#1:944,9\n561#1:964,3\n564#1:991,9\n564#1:1011,3\n555#1:1016,2\n244#1:859,6\n555#1:919,6\n561#1:956,6\n564#1:1003,6\n279#1:869\n279#1:870,3\n256#1:1023\n242#1:1019\n242#1:1020,2\n256#1:1022\n755#1:1024\n758#1:1025\n769#1:1044\n772#1:1045\n761#1:1026,9\n766#1:1035,9\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field private static final h:F

.field private static final i:F

.field private static final j:F

.field private static final k:F

.field private static final l:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/cn;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "indicatorRipple"

    sput-object v0, Landroidx/compose/material3/an;->a:Ljava/lang/String;

    const-string v0, "indicator"

    sput-object v0, Landroidx/compose/material3/an;->b:Ljava/lang/String;

    const-string v0, "icon"

    sput-object v0, Landroidx/compose/material3/an;->c:Ljava/lang/String;

    const-string v0, "label"

    sput-object v0, Landroidx/compose/material3/an;->d:Ljava/lang/String;

    .line 1
    sget-object v0, Lc0/k1;->a:Lc0/k1;

    .line 3
    invoke-virtual {v0}, Lc0/k1;->n()F

    .line 6
    move-result v0

    .line 7
    sput v0, Landroidx/compose/material3/an;->e:F

    .line 9
    const/16 v0, 0x8

    .line 11
    int-to-float v0, v0

    .line 12
    sput v0, Landroidx/compose/material3/an;->f:F

    .line 14
    const/4 v0, 0x4

    .line 15
    int-to-float v0, v0

    .line 16
    sput v0, Landroidx/compose/material3/an;->g:F

    .line 18
    sget-object v0, Lc0/l1;->a:Lc0/l1;

    .line 20
    invoke-virtual {v0}, Lc0/l1;->b()F

    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0}, Lc0/l1;->d()F

    .line 27
    move-result v2

    .line 28
    sub-float/2addr v1, v2

    .line 29
    const/4 v2, 0x2

    .line 30
    int-to-float v2, v2

    .line 31
    div-float/2addr v1, v2

    .line 32
    sput v1, Landroidx/compose/material3/an;->h:F

    .line 34
    invoke-virtual {v0}, Lc0/l1;->a()F

    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0}, Lc0/l1;->d()F

    .line 41
    move-result v0

    .line 42
    sub-float/2addr v1, v0

    .line 43
    div-float/2addr v1, v2

    .line 44
    sput v1, Landroidx/compose/material3/an;->i:F

    .line 46
    const/16 v0, 0xc

    .line 48
    int-to-float v0, v0

    .line 49
    sput v0, Landroidx/compose/material3/an;->j:F

    .line 51
    const/16 v0, 0x2c

    .line 53
    int-to-float v0, v0

    .line 54
    sput v0, Landroidx/compose/material3/an;->k:F

    .line 56
    new-instance v0, Landroidx/compose/material3/pm;

    .line 58
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 61
    const/4 v1, 0x1

    .line 62
    const/4 v2, 0x0

    .line 63
    invoke-static {v2, v0, v1, v2}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 66
    move-result-object v0

    .line 67
    sput-object v0, Landroidx/compose/material3/an;->l:Landroidx/compose/runtime/g6;

    .line 69
    return-void
.end method

.method public static final synthetic A(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JZF)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/an;->I(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JZF)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final B()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/an;->i:F

    .line 3
    return v0
.end method

.method public static final C()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/cn;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/an;->l:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final D()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/an;->g:F

    .line 3
    return v0
.end method

.method public static final E()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/an;->f:F

    .line 3
    return v0
.end method

.method public static final F()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/an;->k:F

    .line 3
    return v0
.end method

.method private static final G(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;
    .locals 11

    .prologue
    .line 1
    invoke-static/range {p4 .. p5}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 4
    move-result v1

    .line 5
    const v2, 0x7fffffff

    .line 8
    const/4 v4, 0x2

    .line 9
    if-ne v1, v2, :cond_0

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 14
    move-result v1

    .line 15
    sget v2, Landroidx/compose/material3/an;->k:F

    .line 17
    invoke-interface {p0, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 20
    move-result v2

    .line 21
    mul-int/2addr v2, v4

    .line 22
    add-int/2addr v2, v1

    .line 23
    :goto_0
    move v1, v2

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    invoke-static/range {p4 .. p5}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 28
    move-result v2

    .line 29
    goto :goto_0

    .line 30
    :goto_1
    sget v2, Landroidx/compose/material3/an;->e:F

    .line 32
    invoke-interface {p0, v2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 35
    move-result v2

    .line 36
    move-wide v7, p4

    .line 37
    invoke-static {v7, v8, v2}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 40
    move-result v10

    .line 41
    invoke-static {p1, v1, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 44
    move-result v2

    .line 45
    invoke-static {p1, v10, v4}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 48
    move-result v5

    .line 49
    invoke-static {p2, v1, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 52
    move-result v7

    .line 53
    invoke-static {p2, v10, v4}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 56
    move-result v8

    .line 57
    new-instance v4, Landroidx/compose/material3/wm;

    .line 59
    move-object v3, p1

    .line 60
    move-object v6, p2

    .line 61
    move v9, v1

    .line 62
    move-object v1, v4

    .line 63
    move v4, v2

    .line 64
    move-object v2, p3

    .line 65
    invoke-direct/range {v1 .. v10}, Landroidx/compose/material3/wm;-><init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IIII)V

    .line 68
    move-object v4, v1

    .line 69
    move v1, v9

    .line 70
    const/4 v5, 0x4

    .line 71
    const/4 v6, 0x0

    .line 72
    const/4 v3, 0x0

    .line 73
    move-object v0, p0

    .line 74
    move v2, v10

    .line 75
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 78
    move-result-object v0

    .line 79
    return-object v0
.end method

.method private static final H(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IIIILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const/4 v0, 0x2

    .line 4
    move/from16 v2, p7

    .line 6
    invoke-static {p0, v2, v0}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 9
    move-result v2

    .line 10
    move/from16 v3, p8

    .line 12
    invoke-static {p0, v3, v0}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 15
    move-result v3

    .line 16
    const/4 v5, 0x4

    .line 17
    const/4 v6, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    move-object v1, p0

    .line 20
    move-object/from16 v0, p9

    .line 22
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 25
    :cond_0
    const/4 v12, 0x4

    .line 26
    const/4 v13, 0x0

    .line 27
    const/4 v11, 0x0

    .line 28
    move-object v8, p1

    .line 29
    move/from16 v9, p2

    .line 31
    move/from16 v10, p3

    .line 33
    move-object/from16 v7, p9

    .line 35
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 38
    move-object/from16 v8, p4

    .line 40
    move/from16 v9, p5

    .line 42
    move/from16 v10, p6

    .line 44
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 47
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 49
    return-object v0
.end method

.method private static final I(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JZF)Landroidx/compose/ui/layout/g1;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v15, p0

    .line 3
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 6
    move-result v0

    .line 7
    int-to-float v0, v0

    .line 8
    sget v1, Landroidx/compose/material3/an;->i:F

    .line 10
    invoke-interface {v15, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 13
    move-result v2

    .line 14
    add-float/2addr v2, v0

    .line 15
    sget v0, Landroidx/compose/material3/an;->g:F

    .line 17
    invoke-interface {v15, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 20
    move-result v3

    .line 21
    add-float/2addr v3, v2

    .line 22
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 25
    move-result v2

    .line 26
    int-to-float v2, v2

    .line 27
    add-float/2addr v3, v2

    .line 28
    invoke-static/range {p5 .. p6}, Landroidx/compose/ui/unit/c;->q(J)I

    .line 31
    move-result v2

    .line 32
    int-to-float v2, v2

    .line 33
    sub-float/2addr v2, v3

    .line 34
    const/4 v4, 0x2

    .line 35
    int-to-float v5, v4

    .line 36
    div-float/2addr v2, v5

    .line 37
    invoke-interface {v15, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 40
    move-result v6

    .line 41
    cmpg-float v7, v2, v6

    .line 43
    if-gez v7, :cond_0

    .line 45
    move v10, v6

    .line 46
    goto :goto_0

    .line 47
    :cond_0
    move v10, v2

    .line 48
    :goto_0
    mul-float v2, v10, v5

    .line 50
    add-float/2addr v2, v3

    .line 51
    if-eqz p7, :cond_1

    .line 53
    move v3, v10

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 58
    move-result v3

    .line 59
    int-to-float v3, v3

    .line 60
    sub-float v3, v2, v3

    .line 62
    div-float/2addr v3, v5

    .line 63
    :goto_1
    sub-float/2addr v3, v10

    .line 64
    const/4 v5, 0x1

    .line 65
    int-to-float v5, v5

    .line 66
    sub-float v5, v5, p8

    .line 68
    mul-float v7, v5, v3

    .line 70
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 73
    move-result v3

    .line 74
    int-to-float v3, v3

    .line 75
    add-float/2addr v3, v10

    .line 76
    invoke-interface {v15, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 79
    move-result v5

    .line 80
    add-float/2addr v5, v3

    .line 81
    invoke-interface {v15, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 84
    move-result v0

    .line 85
    add-float v6, v0, v5

    .line 87
    invoke-static/range {p5 .. p6}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 90
    move-result v0

    .line 91
    const v3, 0x7fffffff

    .line 94
    if-ne v0, v3, :cond_2

    .line 96
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 99
    move-result v0

    .line 100
    sget v3, Landroidx/compose/material3/an;->k:F

    .line 102
    invoke-interface {v15, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 105
    move-result v3

    .line 106
    mul-int/2addr v3, v4

    .line 107
    add-int/2addr v3, v0

    .line 108
    :goto_2
    move-object/from16 v0, p1

    .line 110
    move v14, v3

    .line 111
    goto :goto_3

    .line 112
    :cond_2
    invoke-static/range {p5 .. p6}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 115
    move-result v3

    .line 116
    goto :goto_2

    .line 117
    :goto_3
    invoke-static {v0, v14, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 120
    move-result v5

    .line 121
    move-object/from16 v8, p2

    .line 123
    invoke-static {v8, v14, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 126
    move-result v9

    .line 127
    move-object/from16 v11, p3

    .line 129
    invoke-static {v11, v14, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 132
    move-result v12

    .line 133
    invoke-interface {v15, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 136
    move-result v1

    .line 137
    sub-float v13, v10, v1

    .line 139
    invoke-static {v2}, Lkotlin/math/MathKt;->L0(F)I

    .line 142
    move-result v16

    .line 143
    new-instance v0, Landroidx/compose/material3/qm;

    .line 145
    move-object/from16 v4, p1

    .line 147
    move-object/from16 v1, p4

    .line 149
    move/from16 v2, p7

    .line 151
    move/from16 v3, p8

    .line 153
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material3/qm;-><init>(Landroidx/compose/ui/layout/t2;ZFLandroidx/compose/ui/layout/t2;IFFLandroidx/compose/ui/layout/t2;IFLandroidx/compose/ui/layout/t2;IFILandroidx/compose/ui/layout/h1;)V

    .line 156
    const/4 v1, 0x4

    .line 157
    const/4 v2, 0x0

    .line 158
    const/4 v3, 0x0

    .line 159
    move-object/from16 p1, p0

    .line 161
    move-object/from16 p5, v0

    .line 163
    move/from16 p6, v1

    .line 165
    move-object/from16 p7, v2

    .line 167
    move-object/from16 p4, v3

    .line 169
    move/from16 p2, v14

    .line 171
    move/from16 p3, v16

    .line 173
    invoke-static/range {p1 .. p7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 176
    move-result-object v0

    .line 177
    return-object v0
.end method

.method private static final J(Landroidx/compose/ui/layout/t2;ZFLandroidx/compose/ui/layout/t2;IFFLandroidx/compose/ui/layout/t2;IFLandroidx/compose/ui/layout/t2;IFILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const/4 v0, 0x2

    .line 4
    move/from16 v2, p13

    .line 6
    invoke-static {p0, v2, v0}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 9
    move-result v2

    .line 10
    sget v0, Landroidx/compose/material3/an;->i:F

    .line 12
    move-object/from16 v3, p14

    .line 14
    invoke-interface {v3, v0}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 17
    move-result v0

    .line 18
    int-to-float v0, v0

    .line 19
    sub-float v0, p9, v0

    .line 21
    add-float v0, v0, p6

    .line 23
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 26
    move-result v3

    .line 27
    const/4 v5, 0x4

    .line 28
    const/4 v6, 0x0

    .line 29
    const/4 v4, 0x0

    .line 30
    move-object v1, p0

    .line 31
    move-object/from16 v0, p15

    .line 33
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 36
    :cond_0
    if-nez p1, :cond_1

    .line 38
    const/4 v0, 0x0

    .line 39
    cmpg-float v0, p2, v0

    .line 41
    if-nez v0, :cond_1

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    add-float v0, p5, p6

    .line 46
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 49
    move-result v10

    .line 50
    const/4 v12, 0x4

    .line 51
    const/4 v13, 0x0

    .line 52
    const/4 v11, 0x0

    .line 53
    move-object/from16 v8, p3

    .line 55
    move/from16 v9, p4

    .line 57
    move-object/from16 v7, p15

    .line 59
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 62
    :goto_0
    add-float v0, p9, p6

    .line 64
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 67
    move-result v10

    .line 68
    const/4 v12, 0x4

    .line 69
    const/4 v13, 0x0

    .line 70
    const/4 v11, 0x0

    .line 71
    move-object/from16 v8, p7

    .line 73
    move/from16 v9, p8

    .line 75
    move-object/from16 v7, p15

    .line 77
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 80
    add-float v0, p12, p6

    .line 82
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 85
    move-result v0

    .line 86
    const/4 v1, 0x4

    .line 87
    const/4 v2, 0x0

    .line 88
    const/4 v3, 0x0

    .line 89
    move-object/from16 p1, p10

    .line 91
    move/from16 p2, p11

    .line 93
    move-object/from16 p0, p15

    .line 95
    move/from16 p3, v0

    .line 97
    move/from16 p5, v1

    .line 99
    move-object/from16 p6, v2

    .line 101
    move/from16 p4, v3

    .line 103
    invoke-static/range {p0 .. p6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 106
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 108
    return-object v0
.end method

.method public static synthetic a(Landroidx/compose/runtime/c5;Landroidx/compose/ui/unit/v;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/an;->s(Landroidx/compose/runtime/c5;Landroidx/compose/ui/unit/v;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/runtime/d9;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/an;->n(Landroidx/compose/runtime/d9;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material3/an;->p(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/layout/t2;ZFLandroidx/compose/ui/layout/t2;IFFLandroidx/compose/ui/layout/t2;IFLandroidx/compose/ui/layout/t2;IFILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material3/an;->J(Landroidx/compose/ui/layout/t2;ZFLandroidx/compose/ui/layout/t2;IFFLandroidx/compose/ui/layout/t2;IFLandroidx/compose/ui/layout/t2;IFILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/an;->u(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/an;->v(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/an;->w(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IIIILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/an;->H(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IIIILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Landroidx/compose/runtime/d9;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/an;->o(Landroidx/compose/runtime/d9;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static j()Landroidx/compose/material3/cn;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/dc;->a:Landroidx/compose/material3/dc;

    .line 3
    return-object v0
.end method

.method private static final k()Landroidx/compose/material3/cn;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/dc;->a:Landroidx/compose/material3/dc;

    .line 3
    return-object v0
.end method

.method public static final l(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "JJF",
            "Landroidx/compose/foundation/layout/qa;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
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
    move/from16 v9, p9

    .line 3
    const v0, 0x3ed4477e

    .line 6
    move-object/from16 v1, p8

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p10, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v3, v9, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v9, 0x6

    .line 24
    if-nez v3, :cond_2

    .line 26
    move-object/from16 v3, p0

    .line 28
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v4

    .line 32
    if-eqz v4, :cond_1

    .line 34
    const/4 v4, 0x4

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    const/4 v4, 0x2

    .line 37
    :goto_0
    or-int/2addr v4, v9

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v9

    .line 42
    :goto_1
    and-int/lit8 v5, v9, 0x30

    .line 44
    if-nez v5, :cond_5

    .line 46
    and-int/lit8 v5, p10, 0x2

    .line 48
    if-nez v5, :cond_3

    .line 50
    move-wide/from16 v5, p1

    .line 52
    invoke-interface {v1, v5, v6}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 55
    move-result v7

    .line 56
    if-eqz v7, :cond_4

    .line 58
    const/16 v7, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    move-wide/from16 v5, p1

    .line 63
    :cond_4
    const/16 v7, 0x10

    .line 65
    :goto_2
    or-int/2addr v4, v7

    .line 66
    goto :goto_3

    .line 67
    :cond_5
    move-wide/from16 v5, p1

    .line 69
    :goto_3
    and-int/lit16 v7, v9, 0x180

    .line 71
    if-nez v7, :cond_8

    .line 73
    and-int/lit8 v7, p10, 0x4

    .line 75
    if-nez v7, :cond_6

    .line 77
    move-wide/from16 v7, p3

    .line 79
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 82
    move-result v10

    .line 83
    if-eqz v10, :cond_7

    .line 85
    const/16 v10, 0x100

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move-wide/from16 v7, p3

    .line 90
    :cond_7
    const/16 v10, 0x80

    .line 92
    :goto_4
    or-int/2addr v4, v10

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move-wide/from16 v7, p3

    .line 96
    :goto_5
    and-int/lit8 v10, p10, 0x8

    .line 98
    if-eqz v10, :cond_a

    .line 100
    or-int/lit16 v4, v4, 0xc00

    .line 102
    :cond_9
    move/from16 v11, p5

    .line 104
    goto :goto_7

    .line 105
    :cond_a
    and-int/lit16 v11, v9, 0xc00

    .line 107
    if-nez v11, :cond_9

    .line 109
    move/from16 v11, p5

    .line 111
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 114
    move-result v12

    .line 115
    if-eqz v12, :cond_b

    .line 117
    const/16 v12, 0x800

    .line 119
    goto :goto_6

    .line 120
    :cond_b
    const/16 v12, 0x400

    .line 122
    :goto_6
    or-int/2addr v4, v12

    .line 123
    :goto_7
    and-int/lit16 v12, v9, 0x6000

    .line 125
    if-nez v12, :cond_e

    .line 127
    and-int/lit8 v12, p10, 0x10

    .line 129
    if-nez v12, :cond_c

    .line 131
    move-object/from16 v12, p6

    .line 133
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 136
    move-result v13

    .line 137
    if-eqz v13, :cond_d

    .line 139
    const/16 v13, 0x4000

    .line 141
    goto :goto_8

    .line 142
    :cond_c
    move-object/from16 v12, p6

    .line 144
    :cond_d
    const/16 v13, 0x2000

    .line 146
    :goto_8
    or-int/2addr v4, v13

    .line 147
    goto :goto_9

    .line 148
    :cond_e
    move-object/from16 v12, p6

    .line 150
    :goto_9
    and-int/lit8 v13, p10, 0x20

    .line 152
    const/high16 v14, 0x30000

    .line 154
    if-eqz v13, :cond_10

    .line 156
    or-int/2addr v4, v14

    .line 157
    :cond_f
    move-object/from16 v13, p7

    .line 159
    goto :goto_b

    .line 160
    :cond_10
    and-int v13, v9, v14

    .line 162
    if-nez v13, :cond_f

    .line 164
    move-object/from16 v13, p7

    .line 166
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 169
    move-result v14

    .line 170
    if-eqz v14, :cond_11

    .line 172
    const/high16 v14, 0x20000

    .line 174
    goto :goto_a

    .line 175
    :cond_11
    const/high16 v14, 0x10000

    .line 177
    :goto_a
    or-int/2addr v4, v14

    .line 178
    :goto_b
    const v14, 0x12493

    .line 181
    and-int/2addr v14, v4

    .line 182
    const v15, 0x12492

    .line 185
    const/4 v0, 0x0

    .line 186
    if-eq v14, v15, :cond_12

    .line 188
    const/4 v14, 0x1

    .line 189
    goto :goto_c

    .line 190
    :cond_12
    move v14, v0

    .line 191
    :goto_c
    and-int/lit8 v15, v4, 0x1

    .line 193
    invoke-interface {v1, v14, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 196
    move-result v14

    .line 197
    if-eqz v14, :cond_1f

    .line 199
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 202
    and-int/lit8 v14, v9, 0x1

    .line 204
    const v15, -0xe001

    .line 207
    if-eqz v14, :cond_17

    .line 209
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 212
    move-result v14

    .line 213
    if-eqz v14, :cond_13

    .line 215
    goto :goto_f

    .line 216
    :cond_13
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 219
    and-int/lit8 v2, p10, 0x2

    .line 221
    if-eqz v2, :cond_14

    .line 223
    and-int/lit8 v4, v4, -0x71

    .line 225
    :cond_14
    and-int/lit8 v2, p10, 0x4

    .line 227
    if-eqz v2, :cond_15

    .line 229
    and-int/lit16 v4, v4, -0x381

    .line 231
    :cond_15
    and-int/lit8 v2, p10, 0x10

    .line 233
    if-eqz v2, :cond_16

    .line 235
    and-int/2addr v4, v15

    .line 236
    :cond_16
    move-object v15, v3

    .line 237
    :goto_d
    move-wide/from16 v16, v5

    .line 239
    move-wide/from16 v18, v7

    .line 241
    move/from16 v20, v11

    .line 243
    move-object/from16 v21, v12

    .line 245
    :goto_e
    const v2, 0x3ed4477e

    .line 248
    goto :goto_11

    .line 249
    :cond_17
    :goto_f
    if-eqz v2, :cond_18

    .line 251
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 253
    goto :goto_10

    .line 254
    :cond_18
    move-object v2, v3

    .line 255
    :goto_10
    and-int/lit8 v3, p10, 0x2

    .line 257
    const/4 v14, 0x6

    .line 258
    if-eqz v3, :cond_19

    .line 260
    sget-object v3, Landroidx/compose/material3/mm;->a:Landroidx/compose/material3/mm;

    .line 262
    invoke-virtual {v3, v1, v14}, Landroidx/compose/material3/mm;->a(Landroidx/compose/runtime/h0;I)J

    .line 265
    move-result-wide v5

    .line 266
    and-int/lit8 v4, v4, -0x71

    .line 268
    :cond_19
    and-int/lit8 v3, p10, 0x4

    .line 270
    if-eqz v3, :cond_1a

    .line 272
    sget-object v3, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 274
    invoke-virtual {v3, v1, v14}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 277
    move-result-object v3

    .line 278
    invoke-static {v3, v5, v6}, Landroidx/compose/material3/r6;->f(Landroidx/compose/material3/o6;J)J

    .line 281
    move-result-wide v7

    .line 282
    and-int/lit16 v3, v4, -0x381

    .line 284
    move v4, v3

    .line 285
    :cond_1a
    if-eqz v10, :cond_1b

    .line 287
    sget-object v3, Landroidx/compose/material3/mm;->a:Landroidx/compose/material3/mm;

    .line 289
    invoke-virtual {v3}, Landroidx/compose/material3/mm;->b()F

    .line 292
    move-result v3

    .line 293
    move v11, v3

    .line 294
    :cond_1b
    and-int/lit8 v3, p10, 0x10

    .line 296
    if-eqz v3, :cond_1c

    .line 298
    sget-object v3, Landroidx/compose/material3/mm;->a:Landroidx/compose/material3/mm;

    .line 300
    invoke-virtual {v3, v1, v14}, Landroidx/compose/material3/mm;->c(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 303
    move-result-object v3

    .line 304
    and-int/2addr v4, v15

    .line 305
    move-object v15, v2

    .line 306
    move-object/from16 v21, v3

    .line 308
    move-wide/from16 v16, v5

    .line 310
    move-wide/from16 v18, v7

    .line 312
    move/from16 v20, v11

    .line 314
    goto :goto_e

    .line 315
    :cond_1c
    move-object v15, v2

    .line 316
    goto :goto_d

    .line 317
    :goto_11
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 320
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 323
    move-result v3

    .line 324
    if-eqz v3, :cond_1d

    .line 326
    const/4 v3, -0x1

    .line 327
    const-string v5, "androidx.compose.material3.NavigationBar (NavigationBar.kt:118)"

    .line 329
    invoke-static {v2, v4, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 332
    :cond_1d
    sget-object v2, Landroidx/compose/material3/an;->l:Landroidx/compose/runtime/g6;

    .line 334
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 337
    move-result-object v2

    .line 338
    check-cast v2, Landroidx/compose/material3/cn;

    .line 340
    new-instance v14, Landroidx/compose/material3/dn;

    .line 342
    const/16 v23, 0x0

    .line 344
    move-object/from16 v22, v13

    .line 346
    invoke-direct/range {v14 .. v23}, Landroidx/compose/material3/dn;-><init>(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 349
    invoke-interface {v2, v14, v1, v0}, Landroidx/compose/material3/cn;->a(Landroidx/compose/material3/dn;Landroidx/compose/runtime/h0;I)V

    .line 352
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 355
    move-result v0

    .line 356
    if-eqz v0, :cond_1e

    .line 358
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 361
    :cond_1e
    move-wide/from16 v2, v16

    .line 363
    move-wide/from16 v4, v18

    .line 365
    move/from16 v6, v20

    .line 367
    move-object/from16 v7, v21

    .line 369
    goto :goto_12

    .line 370
    :cond_1f
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 373
    move-object v15, v3

    .line 374
    move-wide v2, v5

    .line 375
    move-wide v4, v7

    .line 376
    move v6, v11

    .line 377
    move-object v7, v12

    .line 378
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 381
    move-result-object v11

    .line 382
    if-eqz v11, :cond_20

    .line 384
    new-instance v0, Landroidx/compose/material3/rm;

    .line 386
    move-object/from16 v8, p7

    .line 388
    move/from16 v10, p10

    .line 390
    move-object v1, v15

    .line 391
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/rm;-><init>(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;II)V

    .line 394
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 396
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 399
    :cond_20
    return-void
.end method

.method public static final m(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 28
    .param p0    # Landroidx/compose/foundation/layout/f9;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/material3/nm;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/f9;",
            "Z",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/material3/nm;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    move/from16 v2, p1

    move/from16 v11, p11

    move/from16 v12, p12

    const v0, 0x3a128822

    move-object/from16 v1, p10

    .line 1
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v8

    const/high16 v1, -0x80000000

    and-int/2addr v1, v12

    if-eqz v1, :cond_0

    or-int/lit8 v1, v11, 0x6

    move-object/from16 v10, p0

    goto :goto_1

    :cond_0
    and-int/lit8 v1, v11, 0x6

    move-object/from16 v10, p0

    if-nez v1, :cond_2

    invoke-interface {v8, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x4

    goto :goto_0

    :cond_1
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v11

    goto :goto_1

    :cond_2
    move v1, v11

    :goto_1
    and-int/lit8 v3, v12, 0x1

    if-eqz v3, :cond_3

    or-int/lit8 v1, v1, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v3, v11, 0x30

    if-nez v3, :cond_5

    invoke-interface {v8, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x20

    goto :goto_2

    :cond_4
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v1, v3

    :cond_5
    :goto_3
    and-int/lit8 v3, v12, 0x2

    if-eqz v3, :cond_6

    or-int/lit16 v1, v1, 0x180

    move-object/from16 v14, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v3, v11, 0x180

    move-object/from16 v14, p2

    if-nez v3, :cond_8

    invoke-interface {v8, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    const/16 v3, 0x100

    goto :goto_4

    :cond_7
    const/16 v3, 0x80

    :goto_4
    or-int/2addr v1, v3

    :cond_8
    :goto_5
    and-int/lit8 v3, v12, 0x4

    if-eqz v3, :cond_9

    or-int/lit16 v1, v1, 0xc00

    move-object/from16 v4, p3

    goto :goto_7

    :cond_9
    and-int/lit16 v3, v11, 0xc00

    move-object/from16 v4, p3

    if-nez v3, :cond_b

    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_a

    const/16 v3, 0x800

    goto :goto_6

    :cond_a
    const/16 v3, 0x400

    :goto_6
    or-int/2addr v1, v3

    :cond_b
    :goto_7
    and-int/lit8 v3, v12, 0x8

    if-eqz v3, :cond_d

    or-int/lit16 v1, v1, 0x6000

    :cond_c
    move-object/from16 v5, p4

    goto :goto_9

    :cond_d
    and-int/lit16 v5, v11, 0x6000

    if-nez v5, :cond_c

    move-object/from16 v5, p4

    invoke-interface {v8, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_e

    const/16 v6, 0x4000

    goto :goto_8

    :cond_e
    const/16 v6, 0x2000

    :goto_8
    or-int/2addr v1, v6

    :goto_9
    and-int/lit8 v6, v12, 0x10

    const/high16 v7, 0x30000

    if-eqz v6, :cond_10

    or-int/2addr v1, v7

    :cond_f
    move/from16 v7, p5

    goto :goto_b

    :cond_10
    and-int/2addr v7, v11

    if-nez v7, :cond_f

    move/from16 v7, p5

    invoke-interface {v8, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v15

    if-eqz v15, :cond_11

    const/high16 v15, 0x20000

    goto :goto_a

    :cond_11
    const/high16 v15, 0x10000

    :goto_a
    or-int/2addr v1, v15

    :goto_b
    and-int/lit8 v15, v12, 0x20

    const/high16 v16, 0x180000

    if-eqz v15, :cond_13

    or-int v1, v1, v16

    move-object/from16 v13, p6

    :cond_12
    const/16 v16, 0x20

    goto :goto_d

    :cond_13
    and-int v16, v11, v16

    move-object/from16 v13, p6

    if-nez v16, :cond_12

    const/16 v16, 0x20

    invoke-interface {v8, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v17

    if-eqz v17, :cond_14

    const/high16 v17, 0x100000

    goto :goto_c

    :cond_14
    const/high16 v17, 0x80000

    :goto_c
    or-int v1, v1, v17

    :goto_d
    and-int/lit8 v17, v12, 0x40

    const/high16 v18, 0xc00000

    if-eqz v17, :cond_15

    or-int v1, v1, v18

    move/from16 v9, p7

    goto :goto_f

    :cond_15
    and-int v18, v11, v18

    move/from16 v9, p7

    if-nez v18, :cond_17

    invoke-interface {v8, v9}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v19

    if-eqz v19, :cond_16

    const/high16 v19, 0x800000

    goto :goto_e

    :cond_16
    const/high16 v19, 0x400000

    :goto_e
    or-int v1, v1, v19

    :cond_17
    :goto_f
    const/high16 v19, 0x6000000

    and-int v19, v11, v19

    if-nez v19, :cond_1a

    and-int/lit16 v0, v12, 0x80

    if-nez v0, :cond_18

    move-object/from16 v0, p8

    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v20

    if-eqz v20, :cond_19

    const/high16 v20, 0x4000000

    goto :goto_10

    :cond_18
    move-object/from16 v0, p8

    :cond_19
    const/high16 v20, 0x2000000

    :goto_10
    or-int v1, v1, v20

    goto :goto_11

    :cond_1a
    move-object/from16 v0, p8

    :goto_11
    and-int/lit16 v0, v12, 0x100

    const/high16 v20, 0x30000000

    if-eqz v0, :cond_1c

    or-int v1, v1, v20

    :cond_1b
    move/from16 v20, v0

    move-object/from16 v0, p9

    goto :goto_13

    :cond_1c
    and-int v20, v11, v20

    if-nez v20, :cond_1b

    move/from16 v20, v0

    move-object/from16 v0, p9

    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_1d

    const/high16 v21, 0x20000000

    goto :goto_12

    :cond_1d
    const/high16 v21, 0x10000000

    :goto_12
    or-int v1, v1, v21

    :goto_13
    const v21, 0x12492493

    and-int v0, v1, v21

    const v9, 0x12492492

    if-eq v0, v9, :cond_1e

    const/4 v0, 0x1

    goto :goto_14

    :cond_1e
    const/4 v0, 0x0

    :goto_14
    and-int/lit8 v9, v1, 0x1

    invoke-interface {v8, v0, v9}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v0

    if-eqz v0, :cond_3b

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->u0()V

    and-int/lit8 v0, v11, 0x1

    const/16 v22, 0x0

    const/4 v10, 0x6

    const v23, -0xe000001

    if-eqz v0, :cond_21

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->H()Z

    move-result v0

    if-eqz v0, :cond_1f

    goto :goto_15

    .line 2
    :cond_1f
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    and-int/lit16 v0, v12, 0x80

    if-eqz v0, :cond_20

    and-int v1, v1, v23

    :cond_20
    move-object v0, v13

    move-object v13, v5

    move-object v5, v0

    move/from16 v6, p7

    move-object/from16 v15, p9

    move v0, v1

    move v3, v7

    move-object/from16 v1, p8

    goto :goto_18

    :cond_21
    :goto_15
    if-eqz v3, :cond_22

    .line 3
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    move-object v5, v0

    :cond_22
    if-eqz v6, :cond_23

    const/4 v7, 0x1

    :cond_23
    if-eqz v15, :cond_24

    const/4 v13, 0x0

    :cond_24
    if-eqz v17, :cond_25

    const/4 v0, 0x1

    goto :goto_16

    :cond_25
    move/from16 v0, p7

    :goto_16
    and-int/lit16 v3, v12, 0x80

    if-eqz v3, :cond_26

    .line 4
    sget-object v3, Landroidx/compose/material3/om;->a:Landroidx/compose/material3/om;

    invoke-virtual {v3, v8, v10}, Landroidx/compose/material3/om;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/nm;

    move-result-object v3

    and-int v1, v1, v23

    goto :goto_17

    :cond_26
    move-object/from16 v3, p8

    :goto_17
    move-object v6, v13

    move-object v13, v5

    move-object v5, v6

    if-eqz v20, :cond_27

    move v6, v0

    move v0, v1

    move-object v1, v3

    move v3, v7

    const/4 v15, 0x0

    goto :goto_18

    :cond_27
    move-object/from16 v15, p9

    move v6, v0

    move v0, v1

    move-object v1, v3

    move v3, v7

    .line 5
    :goto_18
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->i0()V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v7

    if-eqz v7, :cond_28

    const/4 v7, -0x1

    const-string v9, "androidx.compose.material3.NavigationBarItem (NavigationBar.kt:205)"

    const v10, 0x3a128822

    invoke-static {v10, v0, v7, v9}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_28
    if-nez v15, :cond_2a

    const v7, -0xd68aba7

    .line 6
    invoke-interface {v8, v7}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v7

    .line 8
    sget-object v9, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v9}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v9

    if-ne v7, v9, :cond_29

    .line 9
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object v7

    .line 10
    invoke-interface {v8, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 11
    :cond_29
    check-cast v7, Landroidx/compose/foundation/interaction/j;

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    move-object v9, v7

    goto :goto_19

    :cond_2a
    const v7, -0x6ebdc2

    invoke-interface {v8, v7}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    move-object v9, v15

    .line 12
    :goto_19
    sget-object v10, Lc0/h1;->DefaultEffects:Lc0/h1;

    const/4 v7, 0x6

    invoke-static {v10, v8, v7}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    move-result-object v4

    move v7, v0

    .line 13
    new-instance v0, Landroidx/compose/material3/an$c;

    move/from16 v19, v7

    move-object/from16 v7, p3

    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/an$c;-><init>(Landroidx/compose/material3/nm;ZZLandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;)V

    move-object v2, v0

    move v0, v6

    const v6, -0x34406c44    # -2.5110392E7f

    const/16 v7, 0x36

    move/from16 v23, v0

    const/4 v0, 0x1

    invoke-static {v6, v0, v2, v8, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v24

    if-nez v5, :cond_2b

    const v2, -0xd5a8732

    .line 14
    invoke-interface {v8, v2}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 v25, v5

    const/4 v0, 0x0

    goto :goto_1a

    :cond_2b
    const v2, -0xd5a8731

    invoke-interface {v8, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 15
    new-instance v2, Landroidx/compose/material3/an$d;

    move/from16 p6, p1

    move-object/from16 p5, v1

    move-object/from16 p4, v2

    move/from16 p7, v3

    move-object/from16 p8, v4

    move-object/from16 p9, v5

    invoke-direct/range {p4 .. p9}, Landroidx/compose/material3/an$d;-><init>(Landroidx/compose/material3/nm;ZZLandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v25, p9

    const v4, 0x2fd0b9ce

    invoke-static {v4, v0, v2, v8, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v2

    .line 16
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    move-object v0, v2

    .line 17
    :goto_1a
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v2

    .line 18
    sget-object v26, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual/range {v26 .. v26}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v4

    if-ne v2, v4, :cond_2c

    .line 19
    invoke-static/range {v22 .. v22}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    move-result-object v2

    .line 20
    invoke-interface {v8, v2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 21
    :cond_2c
    check-cast v2, Landroidx/compose/runtime/c5;

    .line 22
    sget-object v4, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    move-result v4

    .line 24
    invoke-static {v4}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    move-result-object v4

    const/4 v5, 0x0

    move/from16 p5, p1

    move/from16 p8, v3

    move-object/from16 p9, v4

    move-object/from16 p7, v5

    move-object/from16 p6, v9

    move-object/from16 p4, v13

    move-object/from16 p10, v14

    .line 25
    invoke-static/range {p4 .. p10}, Landroidx/compose/foundation/selection/e;->b(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    move-result-object v3

    move-object/from16 v14, p4

    move/from16 v13, p8

    .line 26
    sget v4, Landroidx/compose/material3/an;->e:F

    const/4 v5, 0x0

    const/4 v6, 0x1

    const/4 v7, 0x0

    invoke-static {v3, v5, v4, v6, v7}, Landroidx/compose/foundation/layout/u9;->b(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v3

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v6, 0x0

    const/4 v7, 0x2

    const/16 v27, 0x0

    move-object/from16 p4, p0

    move-object/from16 p5, v3

    move/from16 p6, v4

    move/from16 p7, v6

    move/from16 p8, v7

    move-object/from16 p9, v27

    .line 27
    invoke-static/range {p4 .. p9}, Landroidx/compose/foundation/layout/f9;->q(Landroidx/compose/foundation/layout/f9;Landroidx/compose/ui/g0;FZILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v3

    .line 28
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v4

    .line 29
    invoke-virtual/range {v26 .. v26}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v6

    if-ne v4, v6, :cond_2d

    .line 30
    new-instance v4, Landroidx/compose/material3/sm;

    invoke-direct {v4, v2}, Landroidx/compose/material3/sm;-><init>(Landroidx/compose/runtime/c5;)V

    .line 31
    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 32
    :cond_2d
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-static {v3, v4}, Landroidx/compose/ui/layout/h2;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    move-result-object v3

    .line 33
    sget-object v4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    invoke-virtual {v4}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    move-result-object v4

    const/4 v6, 0x1

    .line 34
    invoke-static {v4, v6}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    move-result-object v4

    move/from16 v6, v22

    .line 35
    invoke-static {v8, v6}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    move-result v6

    .line 36
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    move-result-object v7

    .line 37
    invoke-static {v8, v3}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    move-result-object v3

    .line 38
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    move-object/from16 p5, v0

    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    move-result-object v0

    .line 39
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    move-result-object v22

    if-eqz v22, :cond_3a

    .line 40
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->A()V

    .line 41
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v22

    if-eqz v22, :cond_2e

    .line 42
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    goto :goto_1b

    .line 43
    :cond_2e
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->v()V

    .line 44
    :goto_1b
    invoke-static {v5, v8, v4, v8, v7}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    move-result-object v0

    .line 45
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v4

    if-nez v4, :cond_2f

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_30

    .line 46
    :cond_2f
    invoke-static {v6, v8, v6, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 47
    :cond_30
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v8, v3, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object v4, v1

    if-eqz p1, :cond_31

    const/high16 v1, 0x3f800000    # 1.0f

    :goto_1c
    const/4 v3, 0x6

    goto :goto_1d

    :cond_31
    const/4 v1, 0x0

    goto :goto_1c

    .line 48
    :goto_1d
    invoke-static {v10, v8, v3}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    move-result-object v5

    move-object v6, v4

    const/4 v4, 0x0

    move-object v7, v2

    move-object v2, v5

    const/4 v5, 0x0

    move/from16 v20, v3

    const/4 v3, 0x0

    move-object v10, v7

    const/4 v7, 0x0

    move-object/from16 v22, v6

    move-object v6, v8

    const/16 v8, 0x1c

    move/from16 v0, v20

    move-object/from16 v20, v10

    move-object/from16 v10, v22

    .line 49
    invoke-static/range {v1 .. v8}, Landroidx/compose/animation/core/f;->f(FLandroidx/compose/animation/core/n;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    move-result-object v1

    if-eqz p1, :cond_32

    const/high16 v5, 0x3f800000    # 1.0f

    goto :goto_1e

    :cond_32
    const/4 v5, 0x0

    .line 50
    :goto_1e
    sget-object v2, Lc0/h1;->FastSpatial:Lc0/h1;

    invoke-static {v2, v6, v0}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    move-result-object v2

    const/4 v4, 0x0

    move-object v0, v1

    move v1, v5

    const/4 v5, 0x0

    const/4 v3, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x1c

    .line 51
    invoke-static/range {v1 .. v8}, Landroidx/compose/animation/core/f;->f(FLandroidx/compose/animation/core/n;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    move-result-object v1

    .line 52
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    move-result-object v2

    .line 53
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v2

    .line 54
    check-cast v2, Landroidx/compose/ui/unit/e;

    .line 55
    sget-object v3, Lc0/l1;->a:Lc0/l1;

    invoke-virtual {v3}, Lc0/l1;->b()F

    move-result v3

    invoke-interface {v2, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    move-result v3

    .line 56
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/b3;->h()I

    move-result v4

    sub-int/2addr v4, v3

    int-to-float v3, v4

    const/4 v4, 0x2

    int-to-float v4, v4

    div-float/2addr v3, v4

    .line 57
    sget v4, Landroidx/compose/material3/an;->j:F

    invoke-interface {v2, v4}, Landroidx/compose/ui/unit/e;->va(F)F

    move-result v2

    .line 58
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v3, v3

    .line 59
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v7, v2

    shl-long v2, v3, v16

    const-wide v4, 0xffffffffL

    and-long/2addr v4, v7

    or-long/2addr v2, v4

    .line 60
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 61
    invoke-interface {v6, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v4

    invoke-interface {v6, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    move-result v5

    or-int/2addr v4, v5

    .line 62
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_33

    .line 63
    invoke-virtual/range {v26 .. v26}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v4

    if-ne v5, v4, :cond_34

    .line 64
    :cond_33
    new-instance v5, Landroidx/compose/material3/internal/z2;

    const/4 v7, 0x0

    invoke-direct {v5, v9, v2, v3, v7}, Landroidx/compose/material3/internal/z2;-><init>(Landroidx/compose/foundation/interaction/h;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 65
    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 66
    :cond_34
    check-cast v5, Landroidx/compose/material3/internal/z2;

    .line 67
    new-instance v2, Landroidx/compose/material3/an$b;

    invoke-direct {v2, v5}, Landroidx/compose/material3/an$b;-><init>(Landroidx/compose/material3/internal/z2;)V

    const v3, -0x7c1b956b

    const/4 v4, 0x1

    const/16 v5, 0x36

    invoke-static {v3, v4, v2, v6, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v2

    .line 68
    new-instance v3, Landroidx/compose/material3/an$a;

    invoke-direct {v3, v0, v10}, Landroidx/compose/material3/an$a;-><init>(Landroidx/compose/runtime/d9;Landroidx/compose/material3/nm;)V

    const v7, -0x2fa7c59b

    invoke-static {v7, v4, v3, v6, v5}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v3

    .line 69
    invoke-interface {v6, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v4

    .line 70
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_35

    .line 71
    invoke-virtual/range {v26 .. v26}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v4

    if-ne v5, v4, :cond_36

    .line 72
    :cond_35
    new-instance v5, Landroidx/compose/material3/tm;

    invoke-direct {v5, v0}, Landroidx/compose/material3/tm;-><init>(Landroidx/compose/runtime/d9;)V

    .line 73
    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 74
    :cond_36
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 75
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v0

    .line 76
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v4

    if-nez v0, :cond_37

    .line 77
    invoke-virtual/range {v26 .. v26}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v0

    if-ne v4, v0, :cond_38

    .line 78
    :cond_37
    new-instance v4, Landroidx/compose/material3/um;

    invoke-direct {v4, v1}, Landroidx/compose/material3/um;-><init>(Landroidx/compose/runtime/d9;)V

    .line 79
    invoke-interface {v6, v4}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 80
    :cond_38
    move-object v7, v4

    check-cast v7, Lkotlin/jvm/functions/Function0;

    shr-int/lit8 v0, v19, 0x9

    const v1, 0xe000

    and-int/2addr v0, v1

    or-int/lit16 v9, v0, 0x1b6

    move-object/from16 v4, p5

    move-object v1, v2

    move-object v2, v3

    move-object v8, v6

    move-object/from16 v3, v24

    move-object v6, v5

    move/from16 v5, v23

    .line 81
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/an;->t(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    move-object v6, v8

    .line 82
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->y()V

    .line 83
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v0

    if-eqz v0, :cond_39

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_39
    move v8, v5

    move-object v0, v6

    move-object v9, v10

    move v6, v13

    move-object v5, v14

    move-object v10, v15

    move-object/from16 v7, v25

    goto :goto_1f

    .line 84
    :cond_3a
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    const/16 v17, 0x0

    throw v17

    :cond_3b
    move-object v6, v8

    .line 85
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->E()V

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move-object v0, v6

    move v6, v7

    move-object v7, v13

    .line 86
    :goto_1f
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v13

    if-eqz v13, :cond_3c

    new-instance v0, Landroidx/compose/material3/vm;

    move-object/from16 v1, p0

    move/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/vm;-><init>(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;II)V

    check-cast v13, Landroidx/compose/runtime/m6;

    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_3c
    return-void
.end method

.method private static final n(Landroidx/compose/runtime/d9;)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final o(Landroidx/compose/runtime/d9;)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Ljava/lang/Number;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method private static final p(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object/from16 v4, p3

    .line 13
    move-object/from16 v5, p4

    .line 15
    move/from16 v6, p5

    .line 17
    move-object/from16 v7, p6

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
    invoke-static/range {v1 .. v13}, Landroidx/compose/material3/an;->m(Landroidx/compose/foundation/layout/f9;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/nm;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 32
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p0
.end method

.method private static final q(Landroidx/compose/runtime/c5;)I
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/b3;->h()I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final r(Landroidx/compose/runtime/c5;I)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 4
    return-void
.end method

.method private static final s(Landroidx/compose/runtime/c5;Landroidx/compose/ui/unit/v;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/v;->q()J

    .line 4
    move-result-wide v0

    .line 5
    const/16 p1, 0x20

    .line 7
    shr-long/2addr v0, p1

    .line 8
    long-to-int p1, v0

    .line 9
    invoke-interface {p0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 12
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object p0
.end method

.method private static final t(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V
    .locals 19
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Ljava/lang/Float;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v2, p1

    .line 5
    move-object/from16 v3, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    move/from16 v5, p4

    .line 11
    move-object/from16 v6, p5

    .line 13
    move-object/from16 v7, p6

    .line 15
    move/from16 v8, p8

    .line 17
    const v0, -0x3cc4f656

    .line 20
    move-object/from16 v9, p7

    .line 22
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 25
    move-result-object v9

    .line 26
    and-int/lit8 v10, v8, 0x6

    .line 28
    if-nez v10, :cond_1

    .line 30
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 33
    move-result v10

    .line 34
    if-eqz v10, :cond_0

    .line 36
    const/4 v10, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const/4 v10, 0x2

    .line 39
    :goto_0
    or-int/2addr v10, v8

    .line 40
    goto :goto_1

    .line 41
    :cond_1
    move v10, v8

    .line 42
    :goto_1
    and-int/lit8 v11, v8, 0x30

    .line 44
    if-nez v11, :cond_3

    .line 46
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 49
    move-result v11

    .line 50
    if-eqz v11, :cond_2

    .line 52
    const/16 v11, 0x20

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v11, 0x10

    .line 57
    :goto_2
    or-int/2addr v10, v11

    .line 58
    :cond_3
    and-int/lit16 v11, v8, 0x180

    .line 60
    if-nez v11, :cond_5

    .line 62
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 65
    move-result v11

    .line 66
    if-eqz v11, :cond_4

    .line 68
    const/16 v11, 0x100

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/16 v11, 0x80

    .line 73
    :goto_3
    or-int/2addr v10, v11

    .line 74
    :cond_5
    and-int/lit16 v11, v8, 0xc00

    .line 76
    const/16 v12, 0x800

    .line 78
    if-nez v11, :cond_7

    .line 80
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 83
    move-result v11

    .line 84
    if-eqz v11, :cond_6

    .line 86
    move v11, v12

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    const/16 v11, 0x400

    .line 90
    :goto_4
    or-int/2addr v10, v11

    .line 91
    :cond_7
    and-int/lit16 v11, v8, 0x6000

    .line 93
    if-nez v11, :cond_9

    .line 95
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 98
    move-result v11

    .line 99
    if-eqz v11, :cond_8

    .line 101
    const/16 v11, 0x4000

    .line 103
    goto :goto_5

    .line 104
    :cond_8
    const/16 v11, 0x2000

    .line 106
    :goto_5
    or-int/2addr v10, v11

    .line 107
    :cond_9
    const/high16 v11, 0x30000

    .line 109
    and-int/2addr v11, v8

    .line 110
    if-nez v11, :cond_b

    .line 112
    invoke-interface {v9, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 115
    move-result v11

    .line 116
    if-eqz v11, :cond_a

    .line 118
    const/high16 v11, 0x20000

    .line 120
    goto :goto_6

    .line 121
    :cond_a
    const/high16 v11, 0x10000

    .line 123
    :goto_6
    or-int/2addr v10, v11

    .line 124
    :cond_b
    const/high16 v11, 0x180000

    .line 126
    and-int/2addr v11, v8

    .line 127
    const/high16 v15, 0x100000

    .line 129
    if-nez v11, :cond_d

    .line 131
    invoke-interface {v9, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 134
    move-result v11

    .line 135
    if-eqz v11, :cond_c

    .line 137
    move v11, v15

    .line 138
    goto :goto_7

    .line 139
    :cond_c
    const/high16 v11, 0x80000

    .line 141
    :goto_7
    or-int/2addr v10, v11

    .line 142
    :cond_d
    const v11, 0x92493

    .line 145
    and-int/2addr v11, v10

    .line 146
    const/16 v16, 0x1

    .line 148
    const v14, 0x92492

    .line 151
    const/4 v13, 0x0

    .line 152
    if-eq v11, v14, :cond_e

    .line 154
    move/from16 v11, v16

    .line 156
    goto :goto_8

    .line 157
    :cond_e
    move v11, v13

    .line 158
    :goto_8
    and-int/lit8 v14, v10, 0x1

    .line 160
    invoke-interface {v9, v11, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 163
    move-result v11

    .line 164
    if-eqz v11, :cond_26

    .line 166
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 169
    move-result v11

    .line 170
    if-eqz v11, :cond_f

    .line 172
    const/4 v11, -0x1

    .line 173
    const-string v14, "androidx.compose.material3.NavigationBarItemLayout (NavigationBar.kt:553)"

    .line 175
    invoke-static {v0, v10, v11, v14}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 178
    :cond_f
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 180
    invoke-static {v0}, Landroidx/compose/material3/k2;->j(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 183
    move-result-object v11

    .line 184
    const/high16 v14, 0x380000

    .line 186
    and-int/2addr v14, v10

    .line 187
    if-ne v14, v15, :cond_10

    .line 189
    move/from16 v14, v16

    .line 191
    goto :goto_9

    .line 192
    :cond_10
    move v14, v13

    .line 193
    :goto_9
    and-int/lit16 v15, v10, 0x1c00

    .line 195
    if-ne v15, v12, :cond_11

    .line 197
    move/from16 v12, v16

    .line 199
    goto :goto_a

    .line 200
    :cond_11
    move v12, v13

    .line 201
    :goto_a
    or-int/2addr v12, v14

    .line 202
    const v14, 0xe000

    .line 205
    and-int/2addr v14, v10

    .line 206
    const/16 v15, 0x4000

    .line 208
    if-ne v14, v15, :cond_12

    .line 210
    move/from16 v15, v16

    .line 212
    goto :goto_b

    .line 213
    :cond_12
    move v15, v13

    .line 214
    :goto_b
    or-int/2addr v12, v15

    .line 215
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 218
    move-result-object v15

    .line 219
    if-nez v12, :cond_13

    .line 221
    sget-object v12, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 223
    invoke-virtual {v12}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 226
    move-result-object v12

    .line 227
    if-ne v15, v12, :cond_14

    .line 229
    :cond_13
    new-instance v15, Landroidx/compose/material3/an$e;

    .line 231
    invoke-direct {v15, v7, v4, v5}, Landroidx/compose/material3/an$e;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Z)V

    .line 234
    invoke-interface {v9, v15}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 237
    :cond_14
    check-cast v15, Landroidx/compose/ui/layout/f1;

    .line 239
    invoke-static {v9, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 242
    move-result v12

    .line 243
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 246
    move-result-object v13

    .line 247
    invoke-static {v9, v11}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 250
    move-result-object v11

    .line 251
    sget-object v7, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 253
    invoke-virtual {v7}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 256
    move-result-object v8

    .line 257
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 260
    move-result-object v17

    .line 261
    const/16 v18, 0x0

    .line 263
    if-eqz v17, :cond_25

    .line 265
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->A()V

    .line 268
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 271
    move-result v17

    .line 272
    if-eqz v17, :cond_15

    .line 274
    invoke-interface {v9, v8}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 277
    goto :goto_c

    .line 278
    :cond_15
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->v()V

    .line 281
    :goto_c
    invoke-static {v7, v9, v15, v9, v13}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 284
    move-result-object v8

    .line 285
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 288
    move-result v13

    .line 289
    if-nez v13, :cond_16

    .line 291
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 294
    move-result-object v13

    .line 295
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 298
    move-result-object v15

    .line 299
    invoke-static {v13, v15}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 302
    move-result v13

    .line 303
    if-nez v13, :cond_17

    .line 305
    :cond_16
    invoke-static {v12, v9, v12, v8}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 308
    :cond_17
    invoke-virtual {v7}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 311
    move-result-object v8

    .line 312
    invoke-static {v9, v11, v8}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 315
    and-int/lit8 v8, v10, 0xe

    .line 317
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 320
    move-result-object v8

    .line 321
    invoke-interface {v1, v9, v8}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 324
    shr-int/lit8 v8, v10, 0x3

    .line 326
    and-int/lit8 v8, v8, 0xe

    .line 328
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 331
    move-result-object v8

    .line 332
    invoke-interface {v2, v9, v8}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 335
    const-string v8, "icon"

    .line 337
    invoke-static {v0, v8}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 340
    move-result-object v8

    .line 341
    sget-object v11, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 343
    invoke-virtual {v11}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 346
    move-result-object v12

    .line 347
    const/4 v13, 0x0

    .line 348
    invoke-static {v12, v13}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 351
    move-result-object v12

    .line 352
    invoke-static {v9, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 355
    move-result v15

    .line 356
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 359
    move-result-object v13

    .line 360
    invoke-static {v9, v8}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 363
    move-result-object v8

    .line 364
    invoke-virtual {v7}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 367
    move-result-object v1

    .line 368
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 371
    move-result-object v17

    .line 372
    if-eqz v17, :cond_24

    .line 374
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->A()V

    .line 377
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 380
    move-result v17

    .line 381
    if-eqz v17, :cond_18

    .line 383
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 386
    goto :goto_d

    .line 387
    :cond_18
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->v()V

    .line 390
    :goto_d
    invoke-static {v7, v9, v12, v9, v13}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 393
    move-result-object v1

    .line 394
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 397
    move-result v12

    .line 398
    if-nez v12, :cond_19

    .line 400
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 403
    move-result-object v12

    .line 404
    invoke-static {v15}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 407
    move-result-object v13

    .line 408
    invoke-static {v12, v13}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 411
    move-result v12

    .line 412
    if-nez v12, :cond_1a

    .line 414
    :cond_19
    invoke-static {v15, v9, v15, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 417
    :cond_1a
    invoke-virtual {v7}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 420
    move-result-object v1

    .line 421
    invoke-static {v9, v8, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 424
    shr-int/lit8 v1, v10, 0x6

    .line 426
    and-int/lit8 v1, v1, 0xe

    .line 428
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 431
    move-result-object v1

    .line 432
    invoke-interface {v3, v9, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 435
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->y()V

    .line 438
    if-eqz v4, :cond_23

    .line 440
    const v1, -0x275dfe19

    .line 443
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 446
    const-string v1, "label"

    .line 448
    invoke-static {v0, v1}, Landroidx/compose/ui/layout/n0;->b(Landroidx/compose/ui/g0;Ljava/lang/Object;)Landroidx/compose/ui/g0;

    .line 451
    move-result-object v0

    .line 452
    const/16 v15, 0x4000

    .line 454
    if-ne v14, v15, :cond_1b

    .line 456
    move/from16 v13, v16

    .line 458
    goto :goto_e

    .line 459
    :cond_1b
    const/4 v13, 0x0

    .line 460
    :goto_e
    const/high16 v1, 0x70000

    .line 462
    and-int/2addr v1, v10

    .line 463
    const/high16 v8, 0x20000

    .line 465
    if-ne v1, v8, :cond_1c

    .line 467
    goto :goto_f

    .line 468
    :cond_1c
    const/16 v16, 0x0

    .line 470
    :goto_f
    or-int v1, v13, v16

    .line 472
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 475
    move-result-object v8

    .line 476
    if-nez v1, :cond_1d

    .line 478
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 480
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 483
    move-result-object v1

    .line 484
    if-ne v8, v1, :cond_1e

    .line 486
    :cond_1d
    new-instance v8, Landroidx/compose/material3/xm;

    .line 488
    invoke-direct {v8, v5, v6}, Landroidx/compose/material3/xm;-><init>(ZLkotlin/jvm/functions/Function0;)V

    .line 491
    invoke-interface {v9, v8}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 494
    :cond_1e
    check-cast v8, Lkotlin/jvm/functions/Function1;

    .line 496
    invoke-static {v0, v8}, Landroidx/compose/ui/graphics/i3;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 499
    move-result-object v0

    .line 500
    invoke-virtual {v11}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 503
    move-result-object v1

    .line 504
    const/4 v13, 0x0

    .line 505
    invoke-static {v1, v13}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 508
    move-result-object v1

    .line 509
    invoke-static {v9, v13}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 512
    move-result v8

    .line 513
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 516
    move-result-object v11

    .line 517
    invoke-static {v9, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 520
    move-result-object v0

    .line 521
    invoke-virtual {v7}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 524
    move-result-object v12

    .line 525
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 528
    move-result-object v13

    .line 529
    if-eqz v13, :cond_22

    .line 531
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->A()V

    .line 534
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 537
    move-result v13

    .line 538
    if-eqz v13, :cond_1f

    .line 540
    invoke-interface {v9, v12}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 543
    goto :goto_10

    .line 544
    :cond_1f
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->v()V

    .line 547
    :goto_10
    invoke-static {v7, v9, v1, v9, v11}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 550
    move-result-object v1

    .line 551
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 554
    move-result v11

    .line 555
    if-nez v11, :cond_20

    .line 557
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 560
    move-result-object v11

    .line 561
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 564
    move-result-object v12

    .line 565
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 568
    move-result v11

    .line 569
    if-nez v11, :cond_21

    .line 571
    :cond_20
    invoke-static {v8, v9, v8, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 574
    :cond_21
    invoke-virtual {v7}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 577
    move-result-object v1

    .line 578
    invoke-static {v9, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 581
    shr-int/lit8 v0, v10, 0x9

    .line 583
    and-int/lit8 v0, v0, 0xe

    .line 585
    invoke-static {v0, v4, v9}, Landroidx/compose/foundation/text/contextmenu/internal/s0;->a(ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;)V

    .line 588
    goto :goto_11

    .line 589
    :cond_22
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 592
    throw v18

    .line 593
    :cond_23
    const v0, -0x2759db7f

    .line 596
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 599
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 602
    :goto_11
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->y()V

    .line 605
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 608
    move-result v0

    .line 609
    if-eqz v0, :cond_27

    .line 611
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 614
    goto :goto_12

    .line 615
    :cond_24
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 618
    throw v18

    .line 619
    :cond_25
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 622
    throw v18

    .line 623
    :cond_26
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 626
    :cond_27
    :goto_12
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 629
    move-result-object v9

    .line 630
    if-eqz v9, :cond_28

    .line 632
    new-instance v0, Landroidx/compose/material3/ym;

    .line 634
    move-object/from16 v1, p0

    .line 636
    move-object/from16 v7, p6

    .line 638
    move/from16 v8, p8

    .line 640
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/ym;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V

    .line 643
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 645
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 648
    :cond_28
    return-void
.end method

.method private static final u(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    const/high16 p0, 0x3f800000    # 1.0f

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Ljava/lang/Number;

    .line 12
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 15
    move-result p0

    .line 16
    :goto_0
    invoke-interface {p2, p0}, Landroidx/compose/ui/graphics/j3;->setAlpha(F)V

    .line 19
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 21
    return-object p0
.end method

.method private static final v(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 10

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
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move-object/from16 v7, p6

    .line 15
    move-object/from16 v8, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/an;->t(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final w(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide v2, p1

    .line 9
    move-wide v4, p3

    .line 10
    move/from16 v6, p5

    .line 12
    move-object/from16 v7, p6

    .line 14
    move-object/from16 v8, p7

    .line 16
    move/from16 v11, p9

    .line 18
    move-object/from16 v9, p10

    .line 20
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/an;->l(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final synthetic x()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/an;->h:F

    .line 3
    return v0
.end method

.method public static final synthetic y()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/an;->e:F

    .line 3
    return v0
.end method

.method public static final synthetic z(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/an;->G(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
