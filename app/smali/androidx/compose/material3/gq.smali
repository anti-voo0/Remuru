.class public final Landroidx/compose/material3/gq;
.super Ljava/lang/Object;
.source "NavigationRail.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,838:1\n75#2:839\n75#2:879\n1282#3,6:840\n1282#3,6:884\n1282#3,6:890\n1282#3,6:896\n1282#3,6:906\n1282#3,6:980\n70#4,6:846\n77#4:905\n70#4:939\n67#4,9:940\n77#4:979\n70#4:986\n67#4,9:987\n77#4:1026\n79#5,6:852\n86#5,3:867\n89#5,2:876\n93#5:904\n79#5,6:912\n86#5,3:927\n89#5,2:936\n79#5,6:949\n86#5,3:964\n89#5,2:973\n93#5:978\n79#5,6:996\n86#5,3:1011\n89#5,2:1020\n93#5:1025\n93#5:1029\n347#6,9:858\n356#6:878\n357#6,2:902\n347#6,9:918\n356#6:938\n347#6,9:955\n356#6,3:975\n347#6,9:1002\n356#6,3:1022\n357#6,2:1027\n4206#7,6:870\n4206#7,6:930\n4206#7,6:967\n4206#7,6:1014\n30#8:880\n53#9,3:881\n113#10:1030\n113#10:1031\n113#10:1032\n52#11,9:1033\n52#11,9:1042\n52#11,9:1051\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt\n*L\n128#1:839\n278#1:879\n212#1:840,6\n284#1:884,6\n320#1:890,6\n321#1:896,6\n577#1:906,6\n569#1:980,6\n246#1:846,6\n246#1:905\n565#1:939\n565#1:940,9\n565#1:979\n568#1:986\n568#1:987,9\n568#1:1026\n246#1:852,6\n246#1:867,3\n246#1:876,2\n246#1:904\n559#1:912,6\n559#1:927,3\n559#1:936,2\n565#1:949,6\n565#1:964,3\n565#1:973,2\n565#1:978\n568#1:996,6\n568#1:1011,3\n568#1:1020,2\n568#1:1025\n559#1:1029\n246#1:858,9\n246#1:878\n246#1:902,2\n559#1:918,9\n559#1:938\n565#1:955,9\n565#1:975,3\n568#1:1002,9\n568#1:1022,3\n559#1:1027,2\n246#1:870,6\n559#1:930,6\n565#1:967,6\n568#1:1014,6\n281#1:880\n281#1:881,3\n767#1:1030\n773#1:1031\n785#1:1032\n788#1:1033,9\n792#1:1042,9\n796#1:1051,9\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001aw\u0010\u000e\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022 \u0008\u0002\u0010\n\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u00a2\u0006\u0002\u0008\u0008\u00a2\u0006\u0002\u0008\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\u001c\u0010\r\u001a\u0018\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0002\u0008\u0008\u00a2\u0006\u0002\u0008\tH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u0083\u0001\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u000c\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00122\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012\u00a2\u0006\u0002\u0008\u00082\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00102\u0015\u0008\u0002\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012\u00a2\u0006\u0002\u0008\u00082\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u00182\n\u0008\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0007\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a\u0081\u0001\u0010#\u001a\u00020\u00072\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012\u00a2\u0006\u0002\u0008\u00082\u0011\u0010\u001f\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012\u00a2\u0006\u0002\u0008\u00082\u0011\u0010\u0014\u001a\r\u0012\u0004\u0012\u00020\u00070\u0012\u00a2\u0006\u0002\u0008\u00082\u0013\u0010\u0016\u001a\u000f\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0012\u00a2\u0006\u0002\u0008\u00082\u0006\u0010\u0017\u001a\u00020\u00102\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00020 0\u00122\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020 0\u0012H\u0003\u00a2\u0006\u0004\u0008#\u0010$\u001a5\u0010-\u001a\u00020,*\u00020%2\u0006\u0010\'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0008\u0010)\u001a\u0004\u0018\u00010&2\u0006\u0010+\u001a\u00020*H\u0002\u00a2\u0006\u0004\u0008-\u0010.\u001aM\u00101\u001a\u00020,*\u00020%2\u0006\u0010/\u001a\u00020&2\u0006\u0010\'\u001a\u00020&2\u0006\u0010(\u001a\u00020&2\u0008\u0010)\u001a\u0004\u0018\u00010&2\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0017\u001a\u00020\u00102\u0006\u00100\u001a\u00020 H\u0002\u00a2\u0006\u0004\u00081\u00102\"\u0014\u00106\u001a\u0002038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00084\u00105\"\u0014\u00108\u001a\u0002038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00087\u00105\"\u0014\u0010:\u001a\u0002038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00089\u00105\"\u0014\u0010<\u001a\u0002038\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008;\u00105\"\u001a\u0010B\u001a\u00020=8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008>\u0010?\u001a\u0004\u0008@\u0010A\"\u0014\u0010D\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010?\"\u001a\u0010G\u001a\u00020=8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008E\u0010?\u001a\u0004\u0008F\u0010A\"\u001a\u0010J\u001a\u00020=8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008H\u0010?\u001a\u0004\u0008I\u0010A\"\u001a\u0010M\u001a\u00020=8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008K\u0010?\u001a\u0004\u0008L\u0010A\"\u0014\u0010O\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008N\u0010?\"\u0014\u0010P\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010?\"\u0014\u0010Q\u001a\u00020=8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010?\" \u0010X\u001a\u0008\u0012\u0004\u0012\u00020S0R8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008T\u0010U\u001a\u0004\u0008V\u0010W\u00a8\u0006[\u00b2\u0006\u000c\u0010Y\u001a\u00020\u00028\nX\u008a\u0084\u0002\u00b2\u0006\u000c\u0010Z\u001a\u00020\u00028\nX\u008a\u0084\u0002"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "contentColor",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/s0;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "header",
        "Landroidx/compose/foundation/layout/qa;",
        "windowInsets",
        "content",
        "k",
        "(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "",
        "selected",
        "Lkotlin/Function0;",
        "onClick",
        "icon",
        "enabled",
        "label",
        "alwaysShowLabel",
        "Landroidx/compose/material3/up;",
        "colors",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "l",
        "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/up;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "indicatorRipple",
        "indicator",
        "",
        "alphaAnimationProgress",
        "sizeAnimationProgress",
        "p",
        "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/t2;",
        "iconPlaceable",
        "indicatorRipplePlaceable",
        "indicatorPlaceable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "E",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;",
        "labelPlaceable",
        "animationProgress",
        "G",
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
        "Landroidx/compose/ui/unit/i;",
        "e",
        "F",
        "D",
        "()F",
        "NavigationRailVerticalPadding",
        "f",
        "NavigationRailHeaderPadding",
        "g",
        "C",
        "NavigationRailItemWidth",
        "h",
        "A",
        "NavigationRailItemHeight",
        "i",
        "B",
        "NavigationRailItemVerticalPadding",
        "j",
        "IndicatorHorizontalPadding",
        "IndicatorVerticalPaddingWithLabel",
        "IndicatorVerticalPaddingNoLabel",
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/material3/iq;",
        "m",
        "Landroidx/compose/runtime/g6;",
        "z",
        "()Landroidx/compose/runtime/g6;",
        "LocalNavigationRailOverride",
        "iconColor",
        "textColor",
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
        "SMAP\nNavigationRail.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,838:1\n75#2:839\n75#2:879\n1282#3,6:840\n1282#3,6:884\n1282#3,6:890\n1282#3,6:896\n1282#3,6:906\n1282#3,6:980\n70#4,6:846\n77#4:905\n70#4:939\n67#4,9:940\n77#4:979\n70#4:986\n67#4,9:987\n77#4:1026\n79#5,6:852\n86#5,3:867\n89#5,2:876\n93#5:904\n79#5,6:912\n86#5,3:927\n89#5,2:936\n79#5,6:949\n86#5,3:964\n89#5,2:973\n93#5:978\n79#5,6:996\n86#5,3:1011\n89#5,2:1020\n93#5:1025\n93#5:1029\n347#6,9:858\n356#6:878\n357#6,2:902\n347#6,9:918\n356#6:938\n347#6,9:955\n356#6,3:975\n347#6,9:1002\n356#6,3:1022\n357#6,2:1027\n4206#7,6:870\n4206#7,6:930\n4206#7,6:967\n4206#7,6:1014\n30#8:880\n53#9,3:881\n113#10:1030\n113#10:1031\n113#10:1032\n52#11,9:1033\n52#11,9:1042\n52#11,9:1051\n*S KotlinDebug\n*F\n+ 1 NavigationRail.kt\nandroidx/compose/material3/NavigationRailKt\n*L\n128#1:839\n278#1:879\n212#1:840,6\n284#1:884,6\n320#1:890,6\n321#1:896,6\n577#1:906,6\n569#1:980,6\n246#1:846,6\n246#1:905\n565#1:939\n565#1:940,9\n565#1:979\n568#1:986\n568#1:987,9\n568#1:1026\n246#1:852,6\n246#1:867,3\n246#1:876,2\n246#1:904\n559#1:912,6\n559#1:927,3\n559#1:936,2\n565#1:949,6\n565#1:964,3\n565#1:973,2\n565#1:978\n568#1:996,6\n568#1:1011,3\n568#1:1020,2\n568#1:1025\n559#1:1029\n246#1:858,9\n246#1:878\n246#1:902,2\n559#1:918,9\n559#1:938\n565#1:955,9\n565#1:975,3\n568#1:1002,9\n568#1:1022,3\n559#1:1027,2\n246#1:870,6\n559#1:930,6\n565#1:967,6\n568#1:1014,6\n281#1:880\n281#1:881,3\n767#1:1030\n773#1:1031\n785#1:1032\n788#1:1033,9\n792#1:1042,9\n796#1:1051,9\n*E\n"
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

.field private static final l:F

.field private static final m:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/iq;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    const-string v0, "indicatorRipple"

    sput-object v0, Landroidx/compose/material3/gq;->a:Ljava/lang/String;

    const-string v0, "indicator"

    sput-object v0, Landroidx/compose/material3/gq;->b:Ljava/lang/String;

    const-string v0, "icon"

    sput-object v0, Landroidx/compose/material3/gq;->c:Ljava/lang/String;

    const-string v0, "label"

    sput-object v0, Landroidx/compose/material3/gq;->d:Ljava/lang/String;

    .line 1
    const/4 v0, 0x4

    .line 2
    int-to-float v0, v0

    .line 3
    sput v0, Landroidx/compose/material3/gq;->e:F

    .line 5
    const/16 v1, 0x8

    .line 7
    int-to-float v1, v1

    .line 8
    sput v1, Landroidx/compose/material3/gq;->f:F

    .line 10
    sget-object v1, Lc0/o1;->a:Lc0/o1;

    .line 12
    invoke-virtual {v1}, Lc0/o1;->f()F

    .line 15
    move-result v1

    .line 16
    sput v1, Landroidx/compose/material3/gq;->g:F

    .line 18
    sget-object v1, Lc0/s1;->a:Lc0/s1;

    .line 20
    invoke-virtual {v1}, Lc0/s1;->b()F

    .line 23
    move-result v2

    .line 24
    sput v2, Landroidx/compose/material3/gq;->h:F

    .line 26
    sput v0, Landroidx/compose/material3/gq;->i:F

    .line 28
    invoke-virtual {v1}, Lc0/s1;->b()F

    .line 31
    move-result v0

    .line 32
    sget-object v2, Lc0/n1;->a:Lc0/n1;

    .line 34
    invoke-virtual {v2}, Lc0/n1;->i()F

    .line 37
    move-result v3

    .line 38
    sub-float/2addr v0, v3

    .line 39
    const/4 v3, 0x2

    .line 40
    int-to-float v3, v3

    .line 41
    div-float/2addr v0, v3

    .line 42
    sput v0, Landroidx/compose/material3/gq;->j:F

    .line 44
    invoke-virtual {v1}, Lc0/s1;->a()F

    .line 47
    move-result v0

    .line 48
    invoke-virtual {v2}, Lc0/n1;->i()F

    .line 51
    move-result v4

    .line 52
    sub-float/2addr v0, v4

    .line 53
    div-float/2addr v0, v3

    .line 54
    sput v0, Landroidx/compose/material3/gq;->k:F

    .line 56
    invoke-virtual {v1}, Lc0/s1;->b()F

    .line 59
    move-result v0

    .line 60
    invoke-virtual {v2}, Lc0/n1;->i()F

    .line 63
    move-result v1

    .line 64
    sub-float/2addr v0, v1

    .line 65
    div-float/2addr v0, v3

    .line 66
    sput v0, Landroidx/compose/material3/gq;->l:F

    .line 68
    new-instance v0, Landroidx/compose/material3/aq;

    .line 70
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 73
    const/4 v1, 0x1

    .line 74
    const/4 v2, 0x0

    .line 75
    invoke-static {v2, v0, v1, v2}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 78
    move-result-object v0

    .line 79
    sput-object v0, Landroidx/compose/material3/gq;->m:Landroidx/compose/runtime/g6;

    .line 81
    return-void
.end method

.method public static final A()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/gq;->h:F

    .line 3
    return v0
.end method

.method public static final B()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/gq;->i:F

    .line 3
    return v0
.end method

.method public static final C()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/gq;->g:F

    .line 3
    return v0
.end method

.method public static final D()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/gq;->e:F

    .line 3
    return v0
.end method

.method private static final E(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;
    .locals 11

    .prologue
    .line 1
    move-wide v0, p4

    .line 2
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 5
    move-result v3

    .line 6
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 9
    move-result v4

    .line 10
    if-eqz p3, :cond_0

    .line 12
    invoke-virtual {p3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 15
    move-result v6

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v6, 0x0

    .line 18
    :goto_0
    invoke-static {v4, v6}, Ljava/lang/Math;->max(II)I

    .line 21
    move-result v4

    .line 22
    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    .line 25
    move-result v3

    .line 26
    invoke-static {v0, v1, v3}, Landroidx/compose/ui/unit/d;->i(JI)I

    .line 29
    move-result v8

    .line 30
    sget v3, Landroidx/compose/material3/gq;->h:F

    .line 32
    invoke-interface {p0, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 35
    move-result v3

    .line 36
    invoke-static {v0, v1, v3}, Landroidx/compose/ui/unit/d;->h(JI)I

    .line 39
    move-result v6

    .line 40
    const/4 v0, 0x2

    .line 41
    invoke-static {p1, v8, v0}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 44
    move-result v3

    .line 45
    invoke-static {p1, v6, v0}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 48
    move-result v4

    .line 49
    invoke-static {p2, v8, v0}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 52
    move-result v1

    .line 53
    invoke-static {p2, v6, v0}, Landroidx/compose/material/p3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 56
    move-result v7

    .line 57
    new-instance v0, Landroidx/compose/material3/bq;

    .line 59
    move-object v2, p1

    .line 60
    move-object v5, p2

    .line 61
    move v9, v6

    .line 62
    move v6, v1

    .line 63
    move-object v1, p3

    .line 64
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/bq;-><init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IIII)V

    .line 67
    move v5, v8

    .line 68
    move v6, v9

    .line 69
    const/4 v9, 0x4

    .line 70
    const/4 v10, 0x0

    .line 71
    const/4 v7, 0x0

    .line 72
    move-object v4, p0

    .line 73
    move-object v8, v0

    .line 74
    invoke-static/range {v4 .. v10}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 77
    move-result-object v0

    .line 78
    return-object v0
.end method

.method private static final F(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IIIILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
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

.method private static final G(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JZF)Landroidx/compose/ui/layout/g1;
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
    sget v1, Landroidx/compose/material3/gq;->k:F

    .line 10
    invoke-interface {v15, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 13
    move-result v2

    .line 14
    add-float/2addr v2, v0

    .line 15
    sget v0, Landroidx/compose/material3/gq;->i:F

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
    invoke-virtual/range {p2 .. p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 90
    move-result v0

    .line 91
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 94
    move-result v3

    .line 95
    if-eqz p4, :cond_2

    .line 97
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 100
    move-result v5

    .line 101
    goto :goto_2

    .line 102
    :cond_2
    const/4 v5, 0x0

    .line 103
    :goto_2
    invoke-static {v3, v5}, Ljava/lang/Math;->max(II)I

    .line 106
    move-result v3

    .line 107
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 110
    move-result v0

    .line 111
    move-wide/from16 v8, p5

    .line 113
    invoke-static {v8, v9, v0}, Landroidx/compose/ui/unit/d;->i(JI)I

    .line 116
    move-result v14

    .line 117
    move-object/from16 v0, p1

    .line 119
    invoke-static {v0, v14, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 122
    move-result v5

    .line 123
    move-object/from16 v8, p2

    .line 125
    invoke-static {v8, v14, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 128
    move-result v9

    .line 129
    move-object/from16 v11, p3

    .line 131
    invoke-static {v11, v14, v4}, Landroidx/compose/material/o3;->a(Landroidx/compose/ui/layout/t2;II)I

    .line 134
    move-result v12

    .line 135
    invoke-interface {v15, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 138
    move-result v1

    .line 139
    sub-float v13, v10, v1

    .line 141
    invoke-static {v2}, Lkotlin/math/MathKt;->L0(F)I

    .line 144
    move-result v16

    .line 145
    new-instance v0, Landroidx/compose/material3/wp;

    .line 147
    move-object/from16 v4, p1

    .line 149
    move-object/from16 v1, p4

    .line 151
    move/from16 v2, p7

    .line 153
    move/from16 v3, p8

    .line 155
    invoke-direct/range {v0 .. v15}, Landroidx/compose/material3/wp;-><init>(Landroidx/compose/ui/layout/t2;ZFLandroidx/compose/ui/layout/t2;IFFLandroidx/compose/ui/layout/t2;IFLandroidx/compose/ui/layout/t2;IFILandroidx/compose/ui/layout/h1;)V

    .line 158
    const/4 v1, 0x4

    .line 159
    const/4 v2, 0x0

    .line 160
    const/4 v3, 0x0

    .line 161
    move-object/from16 p1, p0

    .line 163
    move-object/from16 p5, v0

    .line 165
    move/from16 p6, v1

    .line 167
    move-object/from16 p7, v2

    .line 169
    move-object/from16 p4, v3

    .line 171
    move/from16 p2, v14

    .line 173
    move/from16 p3, v16

    .line 175
    invoke-static/range {p1 .. p7}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 178
    move-result-object v0

    .line 179
    return-object v0
.end method

.method private static final H(Landroidx/compose/ui/layout/t2;ZFLandroidx/compose/ui/layout/t2;IFFLandroidx/compose/ui/layout/t2;IFLandroidx/compose/ui/layout/t2;IFILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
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
    sget v0, Landroidx/compose/material3/gq;->k:F

    .line 12
    move-object/from16 v3, p14

    .line 14
    invoke-interface {v3, v0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 17
    move-result v0

    .line 18
    sub-float v0, p9, v0

    .line 20
    add-float v0, v0, p6

    .line 22
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 25
    move-result v3

    .line 26
    const/4 v5, 0x4

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v4, 0x0

    .line 29
    move-object v1, p0

    .line 30
    move-object/from16 v0, p15

    .line 32
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 35
    :cond_0
    if-nez p1, :cond_1

    .line 37
    const/4 v0, 0x0

    .line 38
    cmpg-float v0, p2, v0

    .line 40
    if-nez v0, :cond_1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    add-float v0, p5, p6

    .line 45
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 48
    move-result v10

    .line 49
    const/4 v12, 0x4

    .line 50
    const/4 v13, 0x0

    .line 51
    const/4 v11, 0x0

    .line 52
    move-object/from16 v8, p3

    .line 54
    move/from16 v9, p4

    .line 56
    move-object/from16 v7, p15

    .line 58
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 61
    :goto_0
    add-float v0, p9, p6

    .line 63
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 66
    move-result v10

    .line 67
    const/4 v12, 0x4

    .line 68
    const/4 v13, 0x0

    .line 69
    const/4 v11, 0x0

    .line 70
    move-object/from16 v8, p7

    .line 72
    move/from16 v9, p8

    .line 74
    move-object/from16 v7, p15

    .line 76
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 79
    add-float v0, p12, p6

    .line 81
    invoke-static {v0}, Lkotlin/math/MathKt;->L0(F)I

    .line 84
    move-result v0

    .line 85
    const/4 v1, 0x4

    .line 86
    const/4 v2, 0x0

    .line 87
    const/4 v3, 0x0

    .line 88
    move-object/from16 p1, p10

    .line 90
    move/from16 p2, p11

    .line 92
    move-object/from16 p0, p15

    .line 94
    move/from16 p3, v0

    .line 96
    move/from16 p5, v1

    .line 98
    move-object/from16 p6, v2

    .line 100
    move/from16 p4, v3

    .line 102
    invoke-static/range {p0 .. p6}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 105
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 107
    return-object v0
.end method

.method public static synthetic a(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/up;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/gq;->o(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/up;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/gq;->q(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/ui/layout/t2;ZFLandroidx/compose/ui/layout/t2;IFFLandroidx/compose/ui/layout/t2;IFLandroidx/compose/ui/layout/t2;IFILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p15}, Landroidx/compose/material3/gq;->H(Landroidx/compose/ui/layout/t2;ZFLandroidx/compose/ui/layout/t2;IFFLandroidx/compose/ui/layout/t2;IFLandroidx/compose/ui/layout/t2;IFILandroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static d()Landroidx/compose/material3/iq;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/gc;->a:Landroidx/compose/material3/gc;

    .line 3
    return-object v0
.end method

.method public static synthetic e(Landroidx/compose/runtime/d9;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/gq;->m(Landroidx/compose/runtime/d9;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic f(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IIIILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/gq;->F(Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;IIIILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/gq;->s(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/runtime/d9;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/gq;->n(Landroidx/compose/runtime/d9;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic i(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/gq;->r(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final j()Landroidx/compose/material3/iq;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/gc;->a:Landroidx/compose/material3/gc;

    .line 3
    return-object v0
.end method

.method public static final k(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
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
            "JJ",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/layout/qa;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/s0;",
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
    const v0, 0x13c08da8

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
    move-object/from16 v11, p5

    .line 104
    goto :goto_7

    .line 105
    :cond_a
    and-int/lit16 v11, v9, 0xc00

    .line 107
    if-nez v11, :cond_9

    .line 109
    move-object/from16 v11, p5

    .line 111
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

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
    move-object/from16 v20, v11

    .line 243
    move-object/from16 v21, v12

    .line 245
    :goto_e
    const v2, 0x13c08da8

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
    sget-object v3, Landroidx/compose/material3/tp;->a:Landroidx/compose/material3/tp;

    .line 262
    invoke-virtual {v3, v1, v14}, Landroidx/compose/material3/tp;->a(Landroidx/compose/runtime/h0;I)J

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
    shr-int/lit8 v3, v4, 0x3

    .line 274
    and-int/lit8 v3, v3, 0xe

    .line 276
    invoke-static {v5, v6, v1, v3}, Landroidx/compose/material3/r6;->g(JLandroidx/compose/runtime/h0;I)J

    .line 279
    move-result-wide v7

    .line 280
    and-int/lit16 v3, v4, -0x381

    .line 282
    move v4, v3

    .line 283
    :cond_1a
    if-eqz v10, :cond_1b

    .line 285
    const/4 v3, 0x0

    .line 286
    move-object v11, v3

    .line 287
    :cond_1b
    and-int/lit8 v3, p10, 0x10

    .line 289
    if-eqz v3, :cond_1c

    .line 291
    sget-object v3, Landroidx/compose/material3/tp;->a:Landroidx/compose/material3/tp;

    .line 293
    invoke-virtual {v3, v1, v14}, Landroidx/compose/material3/tp;->b(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 296
    move-result-object v3

    .line 297
    and-int/2addr v4, v15

    .line 298
    move-object v15, v2

    .line 299
    move-object/from16 v21, v3

    .line 301
    move-wide/from16 v16, v5

    .line 303
    move-wide/from16 v18, v7

    .line 305
    move-object/from16 v20, v11

    .line 307
    goto :goto_e

    .line 308
    :cond_1c
    move-object v15, v2

    .line 309
    goto :goto_d

    .line 310
    :goto_11
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 313
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 316
    move-result v3

    .line 317
    if-eqz v3, :cond_1d

    .line 319
    const/4 v3, -0x1

    .line 320
    const-string v5, "androidx.compose.material3.NavigationRail (NavigationRail.kt:126)"

    .line 322
    invoke-static {v2, v4, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 325
    :cond_1d
    sget-object v2, Landroidx/compose/material3/gq;->m:Landroidx/compose/runtime/g6;

    .line 327
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 330
    move-result-object v2

    .line 331
    check-cast v2, Landroidx/compose/material3/iq;

    .line 333
    new-instance v14, Landroidx/compose/material3/jq;

    .line 335
    const/16 v23, 0x0

    .line 337
    move-object/from16 v22, v13

    .line 339
    invoke-direct/range {v14 .. v23}, Landroidx/compose/material3/jq;-><init>(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 342
    invoke-interface {v2, v14, v1, v0}, Landroidx/compose/material3/iq;->a(Landroidx/compose/material3/jq;Landroidx/compose/runtime/h0;I)V

    .line 345
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 348
    move-result v0

    .line 349
    if-eqz v0, :cond_1e

    .line 351
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 354
    :cond_1e
    move-wide/from16 v2, v16

    .line 356
    move-wide/from16 v4, v18

    .line 358
    move-object/from16 v6, v20

    .line 360
    move-object/from16 v7, v21

    .line 362
    goto :goto_12

    .line 363
    :cond_1f
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 366
    move-object v15, v3

    .line 367
    move-wide v2, v5

    .line 368
    move-wide v4, v7

    .line 369
    move-object v6, v11

    .line 370
    move-object v7, v12

    .line 371
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 374
    move-result-object v11

    .line 375
    if-eqz v11, :cond_20

    .line 377
    new-instance v0, Landroidx/compose/material3/cq;

    .line 379
    move-object/from16 v8, p7

    .line 381
    move/from16 v10, p10

    .line 383
    move-object v1, v15

    .line 384
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/cq;-><init>(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;II)V

    .line 387
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 389
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 392
    :cond_20
    return-void
.end method

.method public static final l(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/up;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 27
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/material3/up;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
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
            "(Z",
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
            "Landroidx/compose/material3/up;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    move/from16 v1, p0

    move/from16 v10, p10

    move/from16 v11, p11

    const v0, -0x60941605

    move-object/from16 v2, p9

    .line 1
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    move-result-object v8

    and-int/lit8 v2, v11, 0x1

    if-eqz v2, :cond_0

    or-int/lit8 v2, v10, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v2, v10, 0x6

    if-nez v2, :cond_2

    invoke-interface {v8, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x4

    goto :goto_0

    :cond_1
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v10

    goto :goto_1

    :cond_2
    move v2, v10

    :goto_1
    and-int/lit8 v3, v11, 0x2

    if-eqz v3, :cond_3

    or-int/lit8 v2, v2, 0x30

    move-object/from16 v13, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v3, v10, 0x30

    move-object/from16 v13, p1

    if-nez v3, :cond_5

    invoke-interface {v8, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x20

    goto :goto_2

    :cond_4
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v2, v3

    :cond_5
    :goto_3
    and-int/lit8 v3, v11, 0x4

    if-eqz v3, :cond_6

    or-int/lit16 v2, v2, 0x180

    move-object/from16 v7, p2

    goto :goto_5

    :cond_6
    and-int/lit16 v3, v10, 0x180

    move-object/from16 v7, p2

    if-nez v3, :cond_8

    invoke-interface {v8, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_7

    const/16 v3, 0x100

    goto :goto_4

    :cond_7
    const/16 v3, 0x80

    :goto_4
    or-int/2addr v2, v3

    :cond_8
    :goto_5
    and-int/lit8 v3, v11, 0x8

    if-eqz v3, :cond_a

    or-int/lit16 v2, v2, 0xc00

    :cond_9
    move-object/from16 v4, p3

    goto :goto_7

    :cond_a
    and-int/lit16 v4, v10, 0xc00

    if-nez v4, :cond_9

    move-object/from16 v4, p3

    invoke-interface {v8, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    const/16 v5, 0x800

    goto :goto_6

    :cond_b
    const/16 v5, 0x400

    :goto_6
    or-int/2addr v2, v5

    :goto_7
    and-int/lit8 v5, v11, 0x10

    if-eqz v5, :cond_d

    or-int/lit16 v2, v2, 0x6000

    :cond_c
    move/from16 v6, p4

    goto :goto_9

    :cond_d
    and-int/lit16 v6, v10, 0x6000

    if-nez v6, :cond_c

    move/from16 v6, p4

    invoke-interface {v8, v6}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v14

    if-eqz v14, :cond_e

    const/16 v14, 0x4000

    goto :goto_8

    :cond_e
    const/16 v14, 0x2000

    :goto_8
    or-int/2addr v2, v14

    :goto_9
    and-int/lit8 v14, v11, 0x20

    const/high16 v15, 0x30000

    if-eqz v14, :cond_10

    or-int/2addr v2, v15

    :cond_f
    move-object/from16 v15, p5

    goto :goto_b

    :cond_10
    and-int/2addr v15, v10

    if-nez v15, :cond_f

    move-object/from16 v15, p5

    invoke-interface {v8, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    move-result v16

    if-eqz v16, :cond_11

    const/high16 v16, 0x20000

    goto :goto_a

    :cond_11
    const/high16 v16, 0x10000

    :goto_a
    or-int v2, v2, v16

    :goto_b
    and-int/lit8 v16, v11, 0x40

    const/high16 v17, 0x180000

    if-eqz v16, :cond_13

    or-int v2, v2, v17

    move/from16 v12, p6

    :cond_12
    const/16 v17, 0x20

    goto :goto_d

    :cond_13
    and-int v17, v10, v17

    move/from16 v12, p6

    if-nez v17, :cond_12

    const/16 v17, 0x20

    invoke-interface {v8, v12}, Landroidx/compose/runtime/h0;->P(Z)Z

    move-result v18

    if-eqz v18, :cond_14

    const/high16 v18, 0x100000

    goto :goto_c

    :cond_14
    const/high16 v18, 0x80000

    :goto_c
    or-int v2, v2, v18

    :goto_d
    const/high16 v18, 0xc00000

    and-int v18, v10, v18

    if-nez v18, :cond_17

    and-int/lit16 v9, v11, 0x80

    if-nez v9, :cond_15

    move-object/from16 v9, p7

    invoke-interface {v8, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v19

    if-eqz v19, :cond_16

    const/high16 v19, 0x800000

    goto :goto_e

    :cond_15
    move-object/from16 v9, p7

    :cond_16
    const/high16 v19, 0x400000

    :goto_e
    or-int v2, v2, v19

    goto :goto_f

    :cond_17
    move-object/from16 v9, p7

    :goto_f
    and-int/lit16 v0, v11, 0x100

    const/high16 v20, 0x6000000

    if-eqz v0, :cond_19

    or-int v2, v2, v20

    :cond_18
    move/from16 v20, v0

    move-object/from16 v0, p8

    goto :goto_11

    :cond_19
    and-int v20, v10, v20

    if-nez v20, :cond_18

    move/from16 v20, v0

    move-object/from16 v0, p8

    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v21

    if-eqz v21, :cond_1a

    const/high16 v21, 0x4000000

    goto :goto_10

    :cond_1a
    const/high16 v21, 0x2000000

    :goto_10
    or-int v2, v2, v21

    :goto_11
    const v21, 0x2492493

    and-int v0, v2, v21

    const v9, 0x2492492

    if-eq v0, v9, :cond_1b

    const/4 v0, 0x1

    goto :goto_12

    :cond_1b
    const/4 v0, 0x0

    :goto_12
    and-int/lit8 v9, v2, 0x1

    invoke-interface {v8, v0, v9}, Landroidx/compose/runtime/h0;->r(ZI)Z

    move-result v0

    if-eqz v0, :cond_37

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->u0()V

    and-int/lit8 v0, p10, 0x1

    const/4 v9, 0x0

    const/4 v10, 0x6

    const v23, -0x1c00001

    if-eqz v0, :cond_1e

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->H()Z

    move-result v0

    if-eqz v0, :cond_1c

    goto :goto_15

    .line 2
    :cond_1c
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    and-int/lit16 v0, v11, 0x80

    if-eqz v0, :cond_1d

    and-int v2, v2, v23

    :cond_1d
    move-object/from16 v1, p7

    move-object/from16 v14, p8

    :goto_13
    move v3, v6

    :goto_14
    move v6, v12

    move-object v5, v15

    move v15, v2

    move-object v12, v4

    goto :goto_17

    :cond_1e
    :goto_15
    if-eqz v3, :cond_1f

    .line 3
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    move-object v4, v0

    :cond_1f
    if-eqz v5, :cond_20

    const/4 v6, 0x1

    :cond_20
    if-eqz v14, :cond_21

    move-object v15, v9

    :cond_21
    if-eqz v16, :cond_22

    const/4 v12, 0x1

    :cond_22
    and-int/lit16 v0, v11, 0x80

    if-eqz v0, :cond_23

    .line 4
    sget-object v0, Landroidx/compose/material3/vp;->a:Landroidx/compose/material3/vp;

    invoke-virtual {v0, v8, v10}, Landroidx/compose/material3/vp;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/up;

    move-result-object v0

    and-int v2, v2, v23

    goto :goto_16

    :cond_23
    move-object/from16 v0, p7

    :goto_16
    if-eqz v20, :cond_24

    move-object v1, v0

    move v3, v6

    move-object v14, v9

    goto :goto_14

    :cond_24
    move-object/from16 v14, p8

    move-object v1, v0

    goto :goto_13

    .line 5
    :goto_17
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->i0()V

    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v0

    if-eqz v0, :cond_25

    const/4 v0, -0x1

    const-string v2, "androidx.compose.material3.NavigationRailItem (NavigationRail.kt:209)"

    const v4, -0x60941605

    invoke-static {v4, v15, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    :cond_25
    if-nez v14, :cond_27

    const v0, 0xf18e0a0

    .line 6
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v0

    .line 8
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v2

    if-ne v0, v2, :cond_26

    .line 9
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    move-result-object v0

    .line 10
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 11
    :cond_26
    check-cast v0, Landroidx/compose/foundation/interaction/j;

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 v16, v0

    goto :goto_18

    :cond_27
    const v0, 0x74199117

    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 v16, v14

    .line 12
    :goto_18
    sget-object v0, Lc0/h1;->DefaultEffects:Lc0/h1;

    invoke-static {v0, v8, v10}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    move-result-object v4

    move-object v2, v0

    .line 13
    new-instance v0, Landroidx/compose/material3/gq$c;

    move-object/from16 v24, v2

    move/from16 v2, p0

    invoke-direct/range {v0 .. v7}, Landroidx/compose/material3/gq$c;-><init>(Landroidx/compose/material3/up;ZZLandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function2;)V

    move-object v2, v0

    move v0, v6

    const v6, 0xc483115

    const/16 v7, 0x36

    const/4 v10, 0x1

    invoke-static {v6, v10, v2, v8, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v20

    if-nez v5, :cond_28

    const v2, 0xf2706a8

    .line 14
    invoke-interface {v8, v2}, Landroidx/compose/runtime/h0;->N(I)V

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    move-object/from16 v23, v5

    move-object v10, v9

    goto :goto_19

    :cond_28
    const v2, 0xf2706a9

    invoke-interface {v8, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 15
    new-instance v2, Landroidx/compose/material3/gq$d;

    move/from16 p5, p0

    move-object/from16 p4, v1

    move-object/from16 p3, v2

    move/from16 p6, v3

    move-object/from16 p7, v4

    move-object/from16 p8, v5

    invoke-direct/range {p3 .. p8}, Landroidx/compose/material3/gq$d;-><init>(Landroidx/compose/material3/up;ZZLandroidx/compose/animation/core/z0;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v23, p8

    const v4, -0x7a943359

    invoke-static {v4, v10, v2, v8, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v2

    .line 16
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->J()V

    move-object v10, v2

    .line 17
    :goto_19
    sget-object v2, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/semantics/n;->h()I

    move-result v2

    .line 19
    invoke-static {v2}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    move-result-object v2

    const/4 v4, 0x0

    move/from16 p4, p0

    move-object/from16 p8, v2

    move/from16 p7, v3

    move-object/from16 p6, v4

    move-object/from16 p3, v12

    move-object/from16 p9, v13

    move-object/from16 p5, v16

    .line 20
    invoke-static/range {p3 .. p9}, Landroidx/compose/foundation/selection/e;->b(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    move-result-object v2

    move-object/from16 v13, p3

    move-object/from16 v3, p5

    move/from16 v12, p7

    .line 21
    sget v4, Landroidx/compose/material3/gq;->h:F

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-static {v2, v5, v4, v6, v9}, Landroidx/compose/foundation/layout/u9;->b(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v2

    .line 22
    sget v4, Landroidx/compose/material3/gq;->g:F

    const/4 v7, 0x2

    invoke-static {v2, v4, v5, v7, v9}, Landroidx/compose/foundation/layout/u9;->D(Landroidx/compose/ui/g0;FFILjava/lang/Object;)Landroidx/compose/ui/g0;

    move-result-object v2

    .line 23
    sget-object v7, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    invoke-virtual {v7}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    move-result-object v7

    .line 24
    invoke-static {v7, v6}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    move-result-object v7

    const/4 v6, 0x0

    .line 25
    invoke-static {v8, v6}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    move-result v6

    .line 26
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    move-result-object v5

    .line 27
    invoke-static {v8, v2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    move-result-object v2

    .line 28
    sget-object v9, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    move/from16 p5, v0

    invoke-virtual {v9}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    move-result-object v0

    .line 29
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    move-result-object v16

    if-eqz v16, :cond_36

    .line 30
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->A()V

    .line 31
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v16

    if-eqz v16, :cond_29

    .line 32
    invoke-interface {v8, v0}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    goto :goto_1a

    .line 33
    :cond_29
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->v()V

    .line 34
    :goto_1a
    invoke-static {v9, v8, v7, v8, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    move-result-object v0

    .line 35
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->Y()Z

    move-result v5

    if-nez v5, :cond_2a

    invoke-interface {v8}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2b

    .line 36
    :cond_2a
    invoke-static {v6, v8, v6, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 37
    :cond_2b
    invoke-virtual {v9}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    move-result-object v0

    invoke-static {v8, v2, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object v5, v1

    if-eqz p0, :cond_2c

    const/high16 v1, 0x3f800000    # 1.0f

    :goto_1b
    move-object/from16 v2, v24

    const/4 v9, 0x6

    goto :goto_1c

    :cond_2c
    const/4 v1, 0x0

    goto :goto_1b

    .line 38
    :goto_1c
    invoke-static {v2, v8, v9}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    move-result-object v2

    move v6, v4

    const/4 v4, 0x0

    move-object v7, v5

    const/4 v5, 0x0

    move-object/from16 v16, v3

    const/4 v3, 0x0

    move-object/from16 v19, v7

    const/4 v7, 0x0

    move/from16 v22, v6

    move-object v6, v8

    const/16 v8, 0x1c

    move-object/from16 v25, v16

    move-object/from16 v0, v19

    move/from16 v26, v22

    const/16 v16, 0x0

    .line 39
    invoke-static/range {v1 .. v8}, Landroidx/compose/animation/core/f;->f(FLandroidx/compose/animation/core/n;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    move-result-object v1

    if-eqz p0, :cond_2d

    const/high16 v5, 0x3f800000    # 1.0f

    goto :goto_1d

    :cond_2d
    move/from16 v5, v16

    .line 40
    :goto_1d
    sget-object v2, Lc0/h1;->FastSpatial:Lc0/h1;

    invoke-static {v2, v6, v9}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    move-result-object v2

    const/4 v4, 0x0

    move-object v3, v1

    move v1, v5

    const/4 v5, 0x0

    move-object v7, v3

    const/4 v3, 0x0

    move-object v8, v7

    const/4 v7, 0x0

    move-object v9, v8

    const/16 v8, 0x1c

    .line 41
    invoke-static/range {v1 .. v8}, Landroidx/compose/animation/core/f;->f(FLandroidx/compose/animation/core/n;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    move-result-object v1

    .line 42
    invoke-static {}, Landroidx/compose/ui/platform/o1;->m()Landroidx/compose/runtime/g6;

    move-result-object v2

    .line 43
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    move-result-object v2

    .line 44
    check-cast v2, Landroidx/compose/ui/unit/e;

    move/from16 v3, v26

    .line 45
    invoke-interface {v2, v3}, Landroidx/compose/ui/unit/e;->f8(F)I

    move-result v3

    .line 46
    sget-object v4, Lc0/s1;->a:Lc0/s1;

    invoke-virtual {v4}, Lc0/s1;->b()F

    move-result v4

    invoke-interface {v2, v4}, Landroidx/compose/ui/unit/e;->f8(F)I

    move-result v2

    sub-int/2addr v3, v2

    int-to-float v2, v3

    const/4 v7, 0x2

    int-to-float v3, v7

    div-float/2addr v2, v3

    .line 47
    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v2

    int-to-long v2, v2

    .line 48
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v4

    int-to-long v4, v4

    shl-long v2, v2, v17

    const-wide v7, 0xffffffffL

    and-long/2addr v4, v7

    or-long/2addr v2, v4

    .line 49
    sget-object v4, Lkotlin/Unit;->a:Lkotlin/Unit;

    move-object/from16 v4, v25

    .line 50
    invoke-interface {v6, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v5

    invoke-interface {v6, v2, v3}, Landroidx/compose/runtime/h0;->U(J)Z

    move-result v7

    or-int/2addr v5, v7

    .line 51
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_2e

    .line 52
    sget-object v5, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v5}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v5

    if-ne v7, v5, :cond_2f

    .line 53
    :cond_2e
    new-instance v7, Landroidx/compose/material3/internal/z2;

    const/4 v5, 0x0

    invoke-direct {v7, v4, v2, v3, v5}, Landroidx/compose/material3/internal/z2;-><init>(Landroidx/compose/foundation/interaction/h;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 54
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 55
    :cond_2f
    check-cast v7, Landroidx/compose/material3/internal/z2;

    if-eqz v23, :cond_30

    const v2, -0x6cd0d10e

    .line 56
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 57
    sget-object v2, Lc0/n1;->a:Lc0/n1;

    invoke-virtual {v2}, Lc0/n1;->c()Lc0/j2;

    move-result-object v2

    const/4 v3, 0x6

    invoke-static {v2, v6, v3}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    move-result-object v2

    .line 58
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    goto :goto_1e

    :cond_30
    const/4 v3, 0x6

    const v2, -0x6ccf5c92

    .line 59
    invoke-interface {v6, v2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 60
    sget-object v2, Lc0/j2;->CornerFull:Lc0/j2;

    invoke-static {v2, v6, v3}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    move-result-object v2

    .line 61
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->J()V

    .line 62
    :goto_1e
    new-instance v3, Landroidx/compose/material3/gq$b;

    invoke-direct {v3, v2, v7}, Landroidx/compose/material3/gq$b;-><init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/internal/z2;)V

    const v4, 0x1b295eae

    const/4 v5, 0x1

    const/16 v7, 0x36

    invoke-static {v4, v5, v3, v6, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v3

    .line 63
    new-instance v4, Landroidx/compose/material3/gq$a;

    invoke-direct {v4, v9, v0, v2}, Landroidx/compose/material3/gq$a;-><init>(Landroidx/compose/runtime/d9;Landroidx/compose/material3/up;Landroidx/compose/ui/graphics/j5;)V

    const v2, 0x7f694a7e

    invoke-static {v2, v5, v4, v6, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    move-result-object v2

    .line 64
    invoke-interface {v6, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v4

    .line 65
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_31

    .line 66
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v4

    if-ne v5, v4, :cond_32

    .line 67
    :cond_31
    new-instance v5, Landroidx/compose/material3/xp;

    invoke-direct {v5, v9}, Landroidx/compose/material3/xp;-><init>(Landroidx/compose/runtime/d9;)V

    .line 68
    invoke-interface {v6, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 69
    :cond_32
    check-cast v5, Lkotlin/jvm/functions/Function0;

    .line 70
    invoke-interface {v6, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    move-result v4

    .line 71
    invoke-interface {v6}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_33

    .line 72
    sget-object v4, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    invoke-virtual {v4}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    move-result-object v4

    if-ne v7, v4, :cond_34

    .line 73
    :cond_33
    new-instance v7, Landroidx/compose/material3/yp;

    invoke-direct {v7, v1}, Landroidx/compose/material3/yp;-><init>(Landroidx/compose/runtime/d9;)V

    .line 74
    invoke-interface {v6, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 75
    :cond_34
    check-cast v7, Lkotlin/jvm/functions/Function0;

    const v1, 0xe000

    const/16 v19, 0x6

    shr-int/lit8 v4, v15, 0x6

    and-int/2addr v1, v4

    or-int/lit16 v9, v1, 0x1b6

    move-object v1, v3

    move-object v8, v6

    move-object v4, v10

    move-object/from16 v3, v20

    move-object v6, v5

    move/from16 v5, p5

    .line 76
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/gq;->p(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 77
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->y()V

    .line 78
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    move-result v1

    if-eqz v1, :cond_35

    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    :cond_35
    move-object v4, v8

    move-object v8, v0

    move-object v0, v4

    move v7, v5

    move v5, v12

    move-object v4, v13

    move-object v9, v14

    move-object/from16 v6, v23

    goto :goto_1f

    .line 79
    :cond_36
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    const/4 v5, 0x0

    throw v5

    .line 80
    :cond_37
    invoke-interface {v8}, Landroidx/compose/runtime/h0;->E()V

    move-object/from16 v9, p8

    move v5, v6

    move-object v0, v8

    move v7, v12

    move-object v6, v15

    move-object/from16 v8, p7

    .line 81
    :goto_1f
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    move-result-object v12

    if-eqz v12, :cond_38

    new-instance v0, Landroidx/compose/material3/zp;

    move/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v10, p10

    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/zp;-><init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/up;Landroidx/compose/foundation/interaction/j;II)V

    check-cast v12, Landroidx/compose/runtime/m6;

    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    :cond_38
    return-void
.end method

.method private static final m(Landroidx/compose/runtime/d9;)F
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

.method private static final o(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/up;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 13

    .prologue
    .line 1
    or-int/lit8 v0, p9, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v11

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object/from16 v4, p3

    .line 12
    move/from16 v5, p4

    .line 14
    move-object/from16 v6, p5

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
    invoke-static/range {v1 .. v12}, Landroidx/compose/material3/gq;->l(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/up;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method private static final p(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V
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
    const v0, -0x2d4180a4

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
    const-string v14, "androidx.compose.material3.NavigationRailItemLayout (NavigationRail.kt:557)"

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
    new-instance v15, Landroidx/compose/material3/gq$e;

    .line 231
    invoke-direct {v15, v7, v4, v5}, Landroidx/compose/material3/gq$e;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Z)V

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
    const v1, 0x2e14d0b5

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
    new-instance v8, Landroidx/compose/material3/dq;

    .line 488
    invoke-direct {v8, v5, v6}, Landroidx/compose/material3/dq;-><init>(ZLkotlin/jvm/functions/Function0;)V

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
    const v0, 0x2e18f34f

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
    new-instance v0, Landroidx/compose/material3/eq;

    .line 634
    move-object/from16 v1, p0

    .line 636
    move-object/from16 v7, p6

    .line 638
    move/from16 v8, p8

    .line 640
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/eq;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;I)V

    .line 643
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 645
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 648
    :cond_28
    return-void
.end method

.method private static final q(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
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

.method private static final r(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/gq;->p(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method private static final s(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object/from16 v6, p5

    .line 12
    move-object/from16 v7, p6

    .line 14
    move-object/from16 v8, p7

    .line 16
    move/from16 v11, p9

    .line 18
    move-object/from16 v9, p10

    .line 20
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/gq;->k(Landroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final synthetic t()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/gq;->j:F

    .line 3
    return v0
.end method

.method public static final synthetic u()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/gq;->l:F

    .line 3
    return v0
.end method

.method public static final synthetic v()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/gq;->k:F

    .line 3
    return v0
.end method

.method public static final synthetic w()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/gq;->f:F

    .line 3
    return v0
.end method

.method public static final synthetic x(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/gq;->E(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;J)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic y(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JZF)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p8}, Landroidx/compose/material3/gq;->G(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;JZF)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final z()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/iq;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/gq;->m:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method
