.class public final Landroidx/compose/material/y0;
.super Ljava/lang/Object;
.source "AppBar.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,736:1\n584#1:739\n584#1:740\n584#1:741\n584#1:742\n584#1:743\n584#1:744\n75#2:737\n75#2:738\n99#3,6:745\n106#3:781\n99#3:782\n96#3,9:783\n106#3:822\n99#3:823\n96#3,9:824\n106#3:863\n99#3,6:864\n106#3:900\n79#4,6:751\n86#4,3:766\n89#4,2:775\n93#4:780\n79#4,6:792\n86#4,3:807\n89#4,2:816\n93#4:821\n79#4,6:833\n86#4,3:848\n89#4,2:857\n93#4:862\n79#4,6:870\n86#4,3:885\n89#4,2:894\n93#4:899\n347#5,9:757\n356#5,3:777\n347#5,9:798\n356#5,3:818\n347#5,9:839\n356#5,3:859\n347#5,9:876\n356#5,3:896\n4206#6,6:769\n4206#6,6:810\n4206#6,6:851\n4206#6,6:888\n113#7:901\n113#7:902\n113#7:903\n113#7:905\n113#7:907\n113#7:908\n113#7:909\n52#8:904\n52#8:906\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarKt\n*L\n609#1:739\n642#1:740\n643#1:741\n645#1:742\n652#1:743\n653#1:744\n338#1:737\n407#1:738\n124#1:745,6\n124#1:781\n106#1:782\n106#1:783,9\n106#1:822\n114#1:823\n114#1:824,9\n114#1:863\n709#1:864,6\n709#1:900\n124#1:751,6\n124#1:766,3\n124#1:775,2\n124#1:780\n106#1:792,6\n106#1:807,3\n106#1:816,2\n106#1:821\n114#1:833,6\n114#1:848,3\n114#1:857,2\n114#1:862\n709#1:870,6\n709#1:885,3\n709#1:894,2\n709#1:899\n124#1:757,9\n124#1:777,3\n106#1:798,9\n106#1:818,3\n114#1:839,9\n114#1:859,3\n709#1:876,9\n709#1:896,3\n124#1:769,6\n106#1:810,6\n114#1:851,6\n709#1:888,6\n722#1:901\n724#1:902\n726#1:903\n728#1:905\n731#1:907\n733#1:908\n735#1:909\n726#1:904\n728#1:906\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0017\u001a\u0089\u0001\u0010\u0012\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0015\u0008\u0002\u0010\u0008\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u001e\u0008\u0002\u0010\u000c\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u00a2\u0006\u0002\u0008\u0002\u00a2\u0006\u0002\u0008\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a\u0081\u0001\u0010\u0014\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0015\u0008\u0002\u0010\u0008\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000\u00a2\u0006\u0002\u0008\u00022\u001e\u0008\u0002\u0010\u000c\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u00a2\u0006\u0002\u0008\u0002\u00a2\u0006\u0002\u0008\u000b2\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u0010H\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001ag\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u00a2\u0006\u0002\u0008\u0002\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a_\u0010\u001b\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u00a2\u0006\u0002\u0008\u0002\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001as\u0010\u001f\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\n\u0008\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u00a2\u0006\u0002\u0008\u0002\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\u001f\u0010 \u001ak\u0010!\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\r2\n\u0008\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0008\u0008\u0002\u0010\u0011\u001a\u00020\u00102\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u00162\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u00a2\u0006\u0002\u0008\u0002\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008!\u0010\"\u001a\u0018\u0010$\u001a\u00020#2\u0006\u0010\u0014\u001a\u00020#H\u0082\u0008\u00a2\u0006\u0004\u0008$\u0010%\u001a \u0010(\u001a\u00020#2\u0006\u0010&\u001a\u00020#2\u0006\u0010\'\u001a\u00020#H\u0080\u0008\u00a2\u0006\u0004\u0008(\u0010)\u001a3\u0010-\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020#0,2\u0006\u0010*\u001a\u00020#2\u0006\u0010\'\u001a\u00020#2\u0006\u0010+\u001a\u00020#H\u0000\u00a2\u0006\u0004\u0008-\u0010.\u001ag\u00100\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010/\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u0018\u001a\u0018\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00010\t\u00a2\u0006\u0002\u0008\u0002\u00a2\u0006\u0002\u0008\u000bH\u0003\u00a2\u0006\u0004\u00080\u00101\"\u0014\u00104\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00082\u00103\"\u0014\u00106\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00085\u00103\"\u0014\u00109\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00087\u00108\"\u0014\u0010;\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u00108\"\u0014\u0010=\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008<\u00103\"\u0014\u0010?\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008>\u00103\"\u0014\u0010B\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010A\u00a8\u0006C"
    }
    d2 = {
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "title",
        "Landroidx/compose/foundation/layout/qa;",
        "windowInsets",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "navigationIcon",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/f9;",
        "Lkotlin/ExtensionFunctionType;",
        "actions",
        "Landroidx/compose/ui/graphics/h2;",
        "backgroundColor",
        "contentColor",
        "Landroidx/compose/ui/unit/i;",
        "elevation",
        "v",
        "(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/h0;II)V",
        "x",
        "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/layout/g8;",
        "contentPadding",
        "content",
        "w",
        "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "u",
        "(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/graphics/j5;",
        "cutoutShape",
        "q",
        "(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "r",
        "(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "",
        "K",
        "(F)F",
        "cutoutRadius",
        "verticalOffset",
        "I",
        "(FF)F",
        "controlPointX",
        "radius",
        "Lkotlin/Pair;",
        "J",
        "(FFF)Lkotlin/Pair;",
        "shape",
        "m",
        "(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "a",
        "F",
        "AppBarHeight",
        "b",
        "AppBarHorizontalPadding",
        "c",
        "Landroidx/compose/ui/g0;",
        "TitleInsetWithoutIcon",
        "d",
        "TitleIconModifier",
        "e",
        "BottomAppBarCutoutOffset",
        "f",
        "BottomAppBarRoundedEdgeRadius",
        "g",
        "Landroidx/compose/foundation/layout/qa;",
        "ZeroInsets",
        "material"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,736:1\n584#1:739\n584#1:740\n584#1:741\n584#1:742\n584#1:743\n584#1:744\n75#2:737\n75#2:738\n99#3,6:745\n106#3:781\n99#3:782\n96#3,9:783\n106#3:822\n99#3:823\n96#3,9:824\n106#3:863\n99#3,6:864\n106#3:900\n79#4,6:751\n86#4,3:766\n89#4,2:775\n93#4:780\n79#4,6:792\n86#4,3:807\n89#4,2:816\n93#4:821\n79#4,6:833\n86#4,3:848\n89#4,2:857\n93#4:862\n79#4,6:870\n86#4,3:885\n89#4,2:894\n93#4:899\n347#5,9:757\n356#5,3:777\n347#5,9:798\n356#5,3:818\n347#5,9:839\n356#5,3:859\n347#5,9:876\n356#5,3:896\n4206#6,6:769\n4206#6,6:810\n4206#6,6:851\n4206#6,6:888\n113#7:901\n113#7:902\n113#7:903\n113#7:905\n113#7:907\n113#7:908\n113#7:909\n52#8:904\n52#8:906\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material/AppBarKt\n*L\n609#1:739\n642#1:740\n643#1:741\n645#1:742\n652#1:743\n653#1:744\n338#1:737\n407#1:738\n124#1:745,6\n124#1:781\n106#1:782\n106#1:783,9\n106#1:822\n114#1:823\n114#1:824,9\n114#1:863\n709#1:864,6\n709#1:900\n124#1:751,6\n124#1:766,3\n124#1:775,2\n124#1:780\n106#1:792,6\n106#1:807,3\n106#1:816,2\n106#1:821\n114#1:833,6\n114#1:848,3\n114#1:857,2\n114#1:862\n709#1:870,6\n709#1:885,3\n709#1:894,2\n709#1:899\n124#1:757,9\n124#1:777,3\n106#1:798,9\n106#1:818,3\n114#1:839,9\n114#1:859,3\n709#1:876,9\n709#1:896,3\n124#1:769,6\n106#1:810,6\n114#1:851,6\n709#1:888,6\n722#1:901\n724#1:902\n726#1:903\n728#1:905\n731#1:907\n733#1:908\n735#1:909\n726#1:904\n728#1:906\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:Landroidx/compose/ui/g0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/ui/g0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:F

.field private static final f:F

.field private static final g:Landroidx/compose/foundation/layout/qa;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    const/16 v0, 0x38

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material/y0;->a:F

    .line 6
    const/4 v0, 0x4

    .line 7
    int-to-float v0, v0

    .line 8
    sput v0, Landroidx/compose/material/y0;->b:F

    .line 10
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 12
    const/16 v2, 0x10

    .line 14
    int-to-float v2, v2

    .line 15
    sub-float/2addr v2, v0

    .line 16
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/u9;->B(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 19
    move-result-object v2

    .line 20
    sput-object v2, Landroidx/compose/material/y0;->c:Landroidx/compose/ui/g0;

    .line 22
    const/4 v2, 0x1

    .line 23
    const/4 v3, 0x0

    .line 24
    const/4 v4, 0x0

    .line 25
    invoke-static {v1, v4, v2, v3}, Landroidx/compose/foundation/layout/u9;->d(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 28
    move-result-object v1

    .line 29
    const/16 v2, 0x48

    .line 31
    int-to-float v2, v2

    .line 32
    sub-float/2addr v2, v0

    .line 33
    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/u9;->B(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 36
    move-result-object v1

    .line 37
    sput-object v1, Landroidx/compose/material/y0;->d:Landroidx/compose/ui/g0;

    .line 39
    const/16 v1, 0x8

    .line 41
    int-to-float v1, v1

    .line 42
    sput v1, Landroidx/compose/material/y0;->e:F

    .line 44
    sput v0, Landroidx/compose/material/y0;->f:F

    .line 46
    const/4 v0, 0x0

    .line 47
    int-to-float v1, v0

    .line 48
    const/16 v5, 0xe

    .line 50
    const/4 v6, 0x0

    .line 51
    const/4 v2, 0x0

    .line 52
    const/4 v3, 0x0

    .line 53
    const/4 v4, 0x0

    .line 54
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/layout/ya;->e(FFFFILjava/lang/Object;)Landroidx/compose/foundation/layout/qa;

    .line 57
    move-result-object v0

    .line 58
    sput-object v0, Landroidx/compose/material/y0;->g:Landroidx/compose/foundation/layout/qa;

    .line 60
    return-void
.end method

.method private static final A(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 3
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x150f
        key = 0x47f11ae3
        startOffset = 0x145d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 11
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_2

    .line 17
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    const-string v0, "androidx.compose.material.TopAppBar.<anonymous>.<anonymous>.<anonymous> (AppBar.kt:115)"

    .line 25
    const v1, 0x47f11ae3

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 32
    :cond_1
    invoke-static {}, Landroidx/compose/material/c7;->c()Landroidx/compose/runtime/g6;

    .line 35
    move-result-object p2

    .line 36
    sget-object v0, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 38
    const/4 v1, 0x6

    .line 39
    invoke-virtual {v0, p1, v1}, Landroidx/compose/material/a7;->c(Landroidx/compose/runtime/h0;I)F

    .line 42
    move-result v0

    .line 43
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 50
    move-result-object p2

    .line 51
    sget v0, Landroidx/compose/runtime/h6;->i:I

    .line 53
    invoke-static {p2, p0, p1, v0}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 56
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 59
    move-result p0

    .line 60
    if-eqz p0, :cond_3

    .line 62
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 69
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    return-object p0
.end method

.method private static final B(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 7
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x165c
        key = -0x3d9c0872
        startOffset = 0x156c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p2, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    and-int/lit8 v1, p2, 0x1

    .line 13
    invoke-interface {p1, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_6

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material.TopAppBar.<anonymous>.<anonymous> (AppBar.kt:123)"

    .line 27
    const v1, -0x3d9c0872

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p2, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    const/4 v0, 0x0

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-static {p2, v0, v3, v1}, Landroidx/compose/foundation/layout/u9;->d(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object p2

    .line 42
    sget-object v0, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 44
    invoke-virtual {v0}, Landroidx/compose/foundation/layout/t;->o()Landroidx/compose/foundation/layout/t$e;

    .line 47
    move-result-object v0

    .line 48
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 50
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 53
    move-result-object v3

    .line 54
    const/16 v4, 0x36

    .line 56
    invoke-static {v0, v3, p1, v4}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 59
    move-result-object v0

    .line 60
    invoke-static {p1, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 63
    move-result v2

    .line 64
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 67
    move-result-object v3

    .line 68
    invoke-static {p1, p2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 71
    move-result-object p2

    .line 72
    sget-object v4, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 74
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 77
    move-result-object v5

    .line 78
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 81
    move-result-object v6

    .line 82
    if-eqz v6, :cond_5

    .line 84
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->A()V

    .line 87
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 90
    move-result v1

    .line 91
    if-eqz v1, :cond_2

    .line 93
    invoke-interface {p1, v5}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 96
    goto :goto_1

    .line 97
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->v()V

    .line 100
    :goto_1
    invoke-static {v4, p1, v0, p1, v3}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 103
    move-result-object v0

    .line 104
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 107
    move-result v1

    .line 108
    if-nez v1, :cond_3

    .line 110
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 113
    move-result-object v1

    .line 114
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 117
    move-result-object v3

    .line 118
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 121
    move-result v1

    .line 122
    if-nez v1, :cond_4

    .line 124
    :cond_3
    invoke-static {v2, p1, v2, v0}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 127
    :cond_4
    invoke-virtual {v4}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 130
    move-result-object v0

    .line 131
    invoke-static {p1, p2, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 134
    sget-object p2, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 136
    const/4 v0, 0x6

    .line 137
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 140
    move-result-object v0

    .line 141
    invoke-interface {p0, p2, p1, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 144
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->y()V

    .line 147
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 150
    move-result p0

    .line 151
    if-eqz p0, :cond_7

    .line 153
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 156
    goto :goto_2

    .line 157
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 160
    throw v1

    .line 161
    :cond_6
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->E()V

    .line 164
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    return-object p0
.end method

.method private static final C(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object/from16 v5, p4

    .line 15
    move-wide/from16 v6, p5

    .line 17
    move-wide/from16 v8, p7

    .line 19
    move/from16 v10, p9

    .line 21
    move/from16 v13, p11

    .line 23
    move-object/from16 v11, p12

    .line 25
    invoke-static/range {v1 .. v13}, Landroidx/compose/material/y0;->v(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/h0;II)V

    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method

.method private static final D(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object v2, p1

    .line 9
    move-wide v3, p2

    .line 10
    move-wide/from16 v5, p4

    .line 12
    move/from16 v7, p6

    .line 14
    move-object/from16 v8, p7

    .line 16
    move-object/from16 v9, p8

    .line 18
    move/from16 v12, p10

    .line 20
    move-object/from16 v10, p11

    .line 22
    invoke-static/range {v1 .. v12}, Landroidx/compose/material/y0;->w(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method

.method private static final E(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object/from16 v4, p3

    .line 12
    move-wide/from16 v5, p4

    .line 14
    move-wide/from16 v7, p6

    .line 16
    move/from16 v9, p8

    .line 18
    move/from16 v12, p10

    .line 20
    move-object/from16 v10, p11

    .line 22
    invoke-static/range {v1 .. v12}, Landroidx/compose/material/y0;->x(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/h0;II)V

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method

.method public static final synthetic F()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/y0;->b:F

    .line 3
    return v0
.end method

.method public static final synthetic G()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/y0;->e:F

    .line 3
    return v0
.end method

.method public static final synthetic H()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material/y0;->f:F

    .line 3
    return v0
.end method

.method public static final I(FF)F
    .locals 0

    .prologue
    .line 1
    mul-float/2addr p0, p0

    .line 2
    mul-float/2addr p1, p1

    .line 3
    sub-float/2addr p0, p1

    .line 4
    float-to-double p0, p0

    .line 5
    invoke-static {p0, p1}, Ljava/lang/Math;->sqrt(D)D

    .line 8
    move-result-wide p0

    .line 9
    double-to-float p0, p0

    .line 10
    neg-float p0, p0

    .line 11
    return p0
.end method

.method public static final J(FFF)Lkotlin/Pair;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FFF)",
            "Lkotlin/Pair<",
            "Ljava/lang/Float;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    mul-float v0, p1, p1

    .line 3
    mul-float/2addr p2, p2

    .line 4
    mul-float v1, v0, p2

    .line 6
    mul-float v2, p0, p0

    .line 8
    add-float/2addr v2, v0

    .line 9
    sub-float v0, v2, p2

    .line 11
    mul-float/2addr v0, v1

    .line 12
    mul-float v1, p0, p2

    .line 14
    float-to-double v3, v0

    .line 15
    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    .line 18
    move-result-wide v5

    .line 19
    double-to-float v0, v5

    .line 20
    sub-float v0, v1, v0

    .line 22
    div-float/2addr v0, v2

    .line 23
    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    .line 26
    move-result-wide v3

    .line 27
    double-to-float v3, v3

    .line 28
    add-float/2addr v1, v3

    .line 29
    div-float/2addr v1, v2

    .line 30
    mul-float v2, v0, v0

    .line 32
    sub-float v2, p2, v2

    .line 34
    float-to-double v2, v2

    .line 35
    invoke-static {v2, v3}, Ljava/lang/Math;->sqrt(D)D

    .line 38
    move-result-wide v2

    .line 39
    double-to-float v2, v2

    .line 40
    mul-float v3, v1, v1

    .line 42
    sub-float/2addr p2, v3

    .line 43
    float-to-double v3, p2

    .line 44
    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    .line 47
    move-result-wide v3

    .line 48
    double-to-float p2, v3

    .line 49
    const/4 v3, 0x0

    .line 50
    cmpl-float p1, p1, v3

    .line 52
    if-lez p1, :cond_1

    .line 54
    cmpl-float p1, v2, p2

    .line 56
    if-lez p1, :cond_0

    .line 58
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 61
    move-result-object p1

    .line 62
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 65
    move-result-object p2

    .line 66
    new-instance v0, Lkotlin/Pair;

    .line 68
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 75
    move-result-object p1

    .line 76
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 79
    move-result-object p2

    .line 80
    new-instance v0, Lkotlin/Pair;

    .line 82
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 85
    goto :goto_0

    .line 86
    :cond_1
    cmpg-float p1, v2, p2

    .line 88
    if-gez p1, :cond_2

    .line 90
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 93
    move-result-object p1

    .line 94
    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 97
    move-result-object p2

    .line 98
    new-instance v0, Lkotlin/Pair;

    .line 100
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 103
    goto :goto_0

    .line 104
    :cond_2
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 107
    move-result-object p1

    .line 108
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 111
    move-result-object p2

    .line 112
    new-instance v0, Lkotlin/Pair;

    .line 114
    invoke-direct {v0, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 117
    :goto_0
    invoke-virtual {v0}, Lkotlin/Pair;->a()Ljava/lang/Object;

    .line 120
    move-result-object p1

    .line 121
    check-cast p1, Ljava/lang/Number;

    .line 123
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 126
    move-result p1

    .line 127
    invoke-virtual {v0}, Lkotlin/Pair;->b()Ljava/lang/Object;

    .line 130
    move-result-object p2

    .line 131
    check-cast p2, Ljava/lang/Number;

    .line 133
    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    .line 136
    move-result p2

    .line 137
    cmpg-float p0, p1, p0

    .line 139
    if-gez p0, :cond_3

    .line 141
    neg-float p2, p2

    .line 142
    :cond_3
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 145
    move-result-object p0

    .line 146
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 149
    move-result-object p1

    .line 150
    new-instance p2, Lkotlin/Pair;

    .line 152
    invoke-direct {p2, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 155
    return-object p2
.end method

.method private static final K(F)F
    .locals 0

    .prologue
    .line 1
    mul-float/2addr p0, p0

    .line 2
    return p0
.end method

.method public static synthetic a(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material/y0;->p(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material/y0;->z(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/y0;->n(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material/y0;->D(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/y0;->B(Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material/y0;->t(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/y0;->o(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material/y0;->C(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/y0;->A(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material/y0;->E(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material/y0;->s(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material/y0;->y(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final m(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x7d46
        key = 0x48db14d1
        startOffset = 0x79c2
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JJF",
            "Landroidx/compose/foundation/layout/g8;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/foundation/layout/qa;",
            "Landroidx/compose/ui/g0;",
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
    move-object/from16 v6, p5

    .line 3
    move-object/from16 v8, p7

    .line 5
    move-object/from16 v10, p9

    .line 7
    move/from16 v11, p11

    .line 9
    const v0, 0x48db14d1

    .line 12
    move-object/from16 v1, p10

    .line 14
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v1

    .line 18
    and-int/lit8 v2, v11, 0x6

    .line 20
    move-wide/from16 v14, p0

    .line 22
    if-nez v2, :cond_1

    .line 24
    invoke-interface {v1, v14, v15}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 27
    move-result v2

    .line 28
    if-eqz v2, :cond_0

    .line 30
    const/4 v2, 0x4

    .line 31
    goto :goto_0

    .line 32
    :cond_0
    const/4 v2, 0x2

    .line 33
    :goto_0
    or-int/2addr v2, v11

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    move v2, v11

    .line 36
    :goto_1
    and-int/lit8 v3, v11, 0x30

    .line 38
    if-nez v3, :cond_3

    .line 40
    move-wide/from16 v3, p2

    .line 42
    invoke-interface {v1, v3, v4}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 45
    move-result v5

    .line 46
    if-eqz v5, :cond_2

    .line 48
    const/16 v5, 0x20

    .line 50
    goto :goto_2

    .line 51
    :cond_2
    const/16 v5, 0x10

    .line 53
    :goto_2
    or-int/2addr v2, v5

    .line 54
    goto :goto_3

    .line 55
    :cond_3
    move-wide/from16 v3, p2

    .line 57
    :goto_3
    and-int/lit16 v5, v11, 0x180

    .line 59
    if-nez v5, :cond_5

    .line 61
    move/from16 v5, p4

    .line 63
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 66
    move-result v7

    .line 67
    if-eqz v7, :cond_4

    .line 69
    const/16 v7, 0x100

    .line 71
    goto :goto_4

    .line 72
    :cond_4
    const/16 v7, 0x80

    .line 74
    :goto_4
    or-int/2addr v2, v7

    .line 75
    goto :goto_5

    .line 76
    :cond_5
    move/from16 v5, p4

    .line 78
    :goto_5
    and-int/lit16 v7, v11, 0xc00

    .line 80
    if-nez v7, :cond_7

    .line 82
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 85
    move-result v7

    .line 86
    if-eqz v7, :cond_6

    .line 88
    const/16 v7, 0x800

    .line 90
    goto :goto_6

    .line 91
    :cond_6
    const/16 v7, 0x400

    .line 93
    :goto_6
    or-int/2addr v2, v7

    .line 94
    :cond_7
    and-int/lit16 v7, v11, 0x6000

    .line 96
    if-nez v7, :cond_9

    .line 98
    move-object/from16 v7, p6

    .line 100
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 103
    move-result v9

    .line 104
    if-eqz v9, :cond_8

    .line 106
    const/16 v9, 0x4000

    .line 108
    goto :goto_7

    .line 109
    :cond_8
    const/16 v9, 0x2000

    .line 111
    :goto_7
    or-int/2addr v2, v9

    .line 112
    goto :goto_8

    .line 113
    :cond_9
    move-object/from16 v7, p6

    .line 115
    :goto_8
    const/high16 v9, 0x30000

    .line 117
    and-int/2addr v9, v11

    .line 118
    if-nez v9, :cond_b

    .line 120
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 123
    move-result v9

    .line 124
    if-eqz v9, :cond_a

    .line 126
    const/high16 v9, 0x20000

    .line 128
    goto :goto_9

    .line 129
    :cond_a
    const/high16 v9, 0x10000

    .line 131
    :goto_9
    or-int/2addr v2, v9

    .line 132
    :cond_b
    and-int/lit8 v9, p12, 0x40

    .line 134
    const/high16 v12, 0x180000

    .line 136
    if-eqz v9, :cond_d

    .line 138
    or-int/2addr v2, v12

    .line 139
    :cond_c
    move-object/from16 v13, p8

    .line 141
    goto :goto_b

    .line 142
    :cond_d
    and-int v13, v11, v12

    .line 144
    if-nez v13, :cond_c

    .line 146
    move-object/from16 v13, p8

    .line 148
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 151
    move-result v16

    .line 152
    if-eqz v16, :cond_e

    .line 154
    const/high16 v16, 0x100000

    .line 156
    goto :goto_a

    .line 157
    :cond_e
    const/high16 v16, 0x80000

    .line 159
    :goto_a
    or-int v2, v2, v16

    .line 161
    :goto_b
    const/high16 v16, 0xc00000

    .line 163
    and-int v16, v11, v16

    .line 165
    if-nez v16, :cond_10

    .line 167
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 170
    move-result v16

    .line 171
    if-eqz v16, :cond_f

    .line 173
    const/high16 v16, 0x800000

    .line 175
    goto :goto_c

    .line 176
    :cond_f
    const/high16 v16, 0x400000

    .line 178
    :goto_c
    or-int v2, v2, v16

    .line 180
    :cond_10
    const v16, 0x492493

    .line 183
    move/from16 p10, v12

    .line 185
    and-int v12, v2, v16

    .line 187
    const v0, 0x492492

    .line 190
    const/4 v3, 0x1

    .line 191
    if-eq v12, v0, :cond_11

    .line 193
    move v0, v3

    .line 194
    goto :goto_d

    .line 195
    :cond_11
    const/4 v0, 0x0

    .line 196
    :goto_d
    and-int/lit8 v4, v2, 0x1

    .line 198
    invoke-interface {v1, v0, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 201
    move-result v0

    .line 202
    if-eqz v0, :cond_15

    .line 204
    if-eqz v9, :cond_12

    .line 206
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 208
    move-object v12, v0

    .line 209
    goto :goto_e

    .line 210
    :cond_12
    move-object v12, v13

    .line 211
    :goto_e
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 214
    move-result v0

    .line 215
    if-eqz v0, :cond_13

    .line 217
    const/4 v0, -0x1

    .line 218
    const-string v4, "androidx.compose.material.AppBar (AppBar.kt:699)"

    .line 220
    const v9, 0x48db14d1

    .line 223
    invoke-static {v9, v2, v0, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 226
    :cond_13
    new-instance v0, Landroidx/compose/material/p0;

    .line 228
    invoke-direct {v0, v8, v6, v10}, Landroidx/compose/material/p0;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;)V

    .line 231
    const/16 v4, 0x36

    .line 233
    const v9, -0x611482f3

    .line 236
    invoke-static {v9, v3, v0, v1, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 239
    move-result-object v20

    .line 240
    shr-int/lit8 v0, v2, 0x12

    .line 242
    and-int/lit8 v0, v0, 0xe

    .line 244
    or-int v0, v0, p10

    .line 246
    shr-int/lit8 v3, v2, 0x9

    .line 248
    and-int/lit8 v3, v3, 0x70

    .line 250
    or-int/2addr v0, v3

    .line 251
    shl-int/lit8 v3, v2, 0x6

    .line 253
    and-int/lit16 v4, v3, 0x380

    .line 255
    or-int/2addr v0, v4

    .line 256
    and-int/lit16 v3, v3, 0x1c00

    .line 258
    or-int/2addr v0, v3

    .line 259
    const/high16 v3, 0x70000

    .line 261
    shl-int/lit8 v2, v2, 0x9

    .line 263
    and-int/2addr v2, v3

    .line 264
    or-int v22, v0, v2

    .line 266
    const/16 v23, 0x10

    .line 268
    const/16 v18, 0x0

    .line 270
    move-wide/from16 v16, p2

    .line 272
    move-object/from16 v21, v1

    .line 274
    move/from16 v19, v5

    .line 276
    move-object v13, v7

    .line 277
    invoke-static/range {v12 .. v23}, Landroidx/compose/material/il;->j(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 280
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 283
    move-result v0

    .line 284
    if-eqz v0, :cond_14

    .line 286
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 289
    :cond_14
    move-object v9, v12

    .line 290
    goto :goto_f

    .line 291
    :cond_15
    move-object/from16 v21, v1

    .line 293
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->E()V

    .line 296
    move-object v9, v13

    .line 297
    :goto_f
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 300
    move-result-object v13

    .line 301
    if-eqz v13, :cond_16

    .line 303
    new-instance v0, Landroidx/compose/material/q0;

    .line 305
    move-wide/from16 v1, p0

    .line 307
    move-wide/from16 v3, p2

    .line 309
    move/from16 v5, p4

    .line 311
    move-object/from16 v7, p6

    .line 313
    move/from16 v12, p12

    .line 315
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material/q0;-><init>(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;II)V

    .line 318
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 320
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 323
    :cond_16
    return-void
.end method

.method private static final n(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x7d44
        key = -0x611482f3
        startOffset = 0x7b6c
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    move v0, v2

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    :goto_0
    and-int/lit8 v1, p4, 0x1

    .line 12
    invoke-interface {p3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_2

    .line 18
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 21
    move-result v0

    .line 22
    if-eqz v0, :cond_1

    .line 24
    const-string v0, "androidx.compose.material.AppBar.<anonymous> (AppBar.kt:707)"

    .line 26
    const v1, -0x611482f3

    .line 29
    const/4 v3, -0x1

    .line 30
    invoke-static {v1, p4, v3, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {}, Landroidx/compose/material/c7;->c()Landroidx/compose/runtime/g6;

    .line 36
    move-result-object p4

    .line 37
    sget-object v0, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 39
    const/4 v1, 0x6

    .line 40
    invoke-virtual {v0, p3, v1}, Landroidx/compose/material/a7;->d(Landroidx/compose/runtime/h0;I)F

    .line 43
    move-result v0

    .line 44
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 47
    move-result-object v0

    .line 48
    invoke-virtual {p4, v0}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 51
    move-result-object p4

    .line 52
    new-instance v0, Landroidx/compose/material/w0;

    .line 54
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/material/w0;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;)V

    .line 57
    const/16 p0, 0x36

    .line 59
    const p1, 0x2396604d

    .line 62
    invoke-static {p1, v2, v0, p3, p0}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 65
    move-result-object p0

    .line 66
    sget p1, Landroidx/compose/runtime/h6;->i:I

    .line 68
    or-int/lit8 p1, p1, 0x30

    .line 70
    invoke-static {p4, p0, p3, p1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 73
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 76
    move-result p0

    .line 77
    if-eqz p0, :cond_3

    .line 79
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 82
    goto :goto_1

    .line 83
    :cond_2
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 86
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 88
    return-object p0
.end method

.method private static final o(Landroidx/compose/foundation/layout/qa;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 5
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x7d3e
        key = 0x2396604d
        startOffset = 0x7bbf
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p4, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 8
    move v0, v3

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    move v0, v2

    .line 11
    :goto_0
    and-int/lit8 v1, p4, 0x1

    .line 13
    invoke-interface {p3, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_6

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material.AppBar.<anonymous>.<anonymous> (AppBar.kt:708)"

    .line 27
    const v1, 0x2396604d

    .line 30
    const/4 v4, -0x1

    .line 31
    invoke-static {v1, p4, v4, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 34
    :cond_1
    sget-object p4, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 36
    const/4 v0, 0x0

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-static {p4, v0, v3, v1}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 41
    move-result-object p4

    .line 42
    invoke-static {p4, p0}, Landroidx/compose/foundation/layout/nb;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/qa;)Landroidx/compose/ui/g0;

    .line 45
    move-result-object p0

    .line 46
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/d8;->q(Landroidx/compose/ui/g0;Landroidx/compose/foundation/layout/g8;)Landroidx/compose/ui/g0;

    .line 49
    move-result-object p0

    .line 50
    sget p1, Landroidx/compose/material/y0;->a:F

    .line 52
    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/u9;->i(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 55
    move-result-object p0

    .line 56
    sget-object p1, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 58
    invoke-virtual {p1}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 61
    move-result-object p1

    .line 62
    sget-object p4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 64
    invoke-virtual {p4}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 67
    move-result-object p4

    .line 68
    const/16 v0, 0x36

    .line 70
    invoke-static {p1, p4, p3, v0}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 73
    move-result-object p1

    .line 74
    invoke-static {p3, v2}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 77
    move-result p4

    .line 78
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 81
    move-result-object v0

    .line 82
    invoke-static {p3, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 85
    move-result-object p0

    .line 86
    sget-object v2, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 88
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 91
    move-result-object v3

    .line 92
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 95
    move-result-object v4

    .line 96
    if-eqz v4, :cond_5

    .line 98
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->A()V

    .line 101
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_2

    .line 107
    invoke-interface {p3, v3}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 110
    goto :goto_1

    .line 111
    :cond_2
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->v()V

    .line 114
    :goto_1
    invoke-static {v2, p3, p1, p3, v0}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 117
    move-result-object p1

    .line 118
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->Y()Z

    .line 121
    move-result v0

    .line 122
    if-nez v0, :cond_3

    .line 124
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 127
    move-result-object v0

    .line 128
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 131
    move-result-object v1

    .line 132
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    move-result v0

    .line 136
    if-nez v0, :cond_4

    .line 138
    :cond_3
    invoke-static {p4, p3, p4, p1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 141
    :cond_4
    invoke-virtual {v2}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 144
    move-result-object p1

    .line 145
    invoke-static {p3, p0, p1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 148
    sget-object p0, Landroidx/compose/foundation/layout/h9;->a:Landroidx/compose/foundation/layout/h9;

    .line 150
    const/4 p1, 0x6

    .line 151
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 154
    move-result-object p1

    .line 155
    invoke-interface {p2, p0, p3, p1}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 158
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->y()V

    .line 161
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 164
    move-result p0

    .line 165
    if-eqz p0, :cond_7

    .line 167
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 170
    goto :goto_2

    .line 171
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 174
    throw v1

    .line 175
    :cond_6
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 178
    :cond_7
    :goto_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 180
    return-object p0
.end method

.method private static final p(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    or-int/lit8 v0, p10, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v12

    .line 7
    move-wide v1, p0

    .line 8
    move-wide/from16 v3, p2

    .line 10
    move/from16 v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move-object/from16 v8, p7

    .line 18
    move-object/from16 v9, p8

    .line 20
    move-object/from16 v10, p9

    .line 22
    move/from16 v13, p11

    .line 24
    move-object/from16 v11, p12

    .line 26
    invoke-static/range {v1 .. v13}, Landroidx/compose/material/y0;->m(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method public static final q(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 25
    .param p0    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3dad
        key = -0x43bf1226
        startOffset = 0x3a5b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/qa;",
            "Landroidx/compose/ui/g0;",
            "JJ",
            "Landroidx/compose/ui/graphics/j5;",
            "F",
            "Landroidx/compose/foundation/layout/g8;",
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
    move/from16 v11, p11

    .line 3
    const v0, -0x43bf1226

    .line 6
    move-object/from16 v1, p10

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, v11, 0x6

    .line 14
    if-nez v2, :cond_1

    .line 16
    move-object/from16 v2, p0

    .line 18
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 24
    const/4 v3, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v3, 0x2

    .line 27
    :goto_0
    or-int/2addr v3, v11

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object/from16 v2, p0

    .line 31
    move v3, v11

    .line 32
    :goto_1
    and-int/lit8 v4, p12, 0x2

    .line 34
    if-eqz v4, :cond_3

    .line 36
    or-int/lit8 v3, v3, 0x30

    .line 38
    :cond_2
    move-object/from16 v5, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v5, v11, 0x30

    .line 43
    if-nez v5, :cond_2

    .line 45
    move-object/from16 v5, p1

    .line 47
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_4

    .line 53
    const/16 v6, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v6, 0x10

    .line 58
    :goto_2
    or-int/2addr v3, v6

    .line 59
    :goto_3
    and-int/lit16 v6, v11, 0x180

    .line 61
    if-nez v6, :cond_7

    .line 63
    and-int/lit8 v6, p12, 0x4

    .line 65
    if-nez v6, :cond_5

    .line 67
    move-wide/from16 v6, p2

    .line 69
    invoke-interface {v1, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_6

    .line 75
    const/16 v8, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    move-wide/from16 v6, p2

    .line 80
    :cond_6
    const/16 v8, 0x80

    .line 82
    :goto_4
    or-int/2addr v3, v8

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    move-wide/from16 v6, p2

    .line 86
    :goto_5
    and-int/lit16 v8, v11, 0xc00

    .line 88
    if-nez v8, :cond_a

    .line 90
    and-int/lit8 v8, p12, 0x8

    .line 92
    if-nez v8, :cond_8

    .line 94
    move-wide/from16 v8, p4

    .line 96
    invoke-interface {v1, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 99
    move-result v10

    .line 100
    if-eqz v10, :cond_9

    .line 102
    const/16 v10, 0x800

    .line 104
    goto :goto_6

    .line 105
    :cond_8
    move-wide/from16 v8, p4

    .line 107
    :cond_9
    const/16 v10, 0x400

    .line 109
    :goto_6
    or-int/2addr v3, v10

    .line 110
    goto :goto_7

    .line 111
    :cond_a
    move-wide/from16 v8, p4

    .line 113
    :goto_7
    and-int/lit8 v10, p12, 0x10

    .line 115
    if-eqz v10, :cond_c

    .line 117
    or-int/lit16 v3, v3, 0x6000

    .line 119
    :cond_b
    move-object/from16 v12, p6

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v12, v11, 0x6000

    .line 124
    if-nez v12, :cond_b

    .line 126
    move-object/from16 v12, p6

    .line 128
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 131
    move-result v13

    .line 132
    if-eqz v13, :cond_d

    .line 134
    const/16 v13, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v13, 0x2000

    .line 139
    :goto_8
    or-int/2addr v3, v13

    .line 140
    :goto_9
    and-int/lit8 v13, p12, 0x20

    .line 142
    const/high16 v14, 0x30000

    .line 144
    if-eqz v13, :cond_f

    .line 146
    or-int/2addr v3, v14

    .line 147
    :cond_e
    move/from16 v14, p7

    .line 149
    goto :goto_b

    .line 150
    :cond_f
    and-int/2addr v14, v11

    .line 151
    if-nez v14, :cond_e

    .line 153
    move/from16 v14, p7

    .line 155
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 158
    move-result v15

    .line 159
    if-eqz v15, :cond_10

    .line 161
    const/high16 v15, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    const/high16 v15, 0x10000

    .line 166
    :goto_a
    or-int/2addr v3, v15

    .line 167
    :goto_b
    and-int/lit8 v15, p12, 0x40

    .line 169
    const/high16 v16, 0x180000

    .line 171
    if-eqz v15, :cond_11

    .line 173
    or-int v3, v3, v16

    .line 175
    move-object/from16 v0, p8

    .line 177
    goto :goto_d

    .line 178
    :cond_11
    and-int v16, v11, v16

    .line 180
    move-object/from16 v0, p8

    .line 182
    if-nez v16, :cond_13

    .line 184
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 187
    move-result v17

    .line 188
    if-eqz v17, :cond_12

    .line 190
    const/high16 v17, 0x100000

    .line 192
    goto :goto_c

    .line 193
    :cond_12
    const/high16 v17, 0x80000

    .line 195
    :goto_c
    or-int v3, v3, v17

    .line 197
    :cond_13
    :goto_d
    const/high16 v17, 0xc00000

    .line 199
    and-int v17, v11, v17

    .line 201
    move-object/from16 v0, p9

    .line 203
    if-nez v17, :cond_15

    .line 205
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 208
    move-result v17

    .line 209
    if-eqz v17, :cond_14

    .line 211
    const/high16 v17, 0x800000

    .line 213
    goto :goto_e

    .line 214
    :cond_14
    const/high16 v17, 0x400000

    .line 216
    :goto_e
    or-int v3, v3, v17

    .line 218
    :cond_15
    const v17, 0x492493

    .line 221
    and-int v0, v3, v17

    .line 223
    const v2, 0x492492

    .line 226
    move/from16 p10, v4

    .line 228
    const/4 v4, 0x1

    .line 229
    if-eq v0, v2, :cond_16

    .line 231
    move v0, v4

    .line 232
    goto :goto_f

    .line 233
    :cond_16
    const/4 v0, 0x0

    .line 234
    :goto_f
    and-int/lit8 v2, v3, 0x1

    .line 236
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 239
    move-result v0

    .line 240
    if-eqz v0, :cond_23

    .line 242
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 245
    and-int/lit8 v0, v11, 0x1

    .line 247
    if-eqz v0, :cond_1a

    .line 249
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_17

    .line 255
    goto :goto_11

    .line 256
    :cond_17
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 259
    and-int/lit8 v0, p12, 0x4

    .line 261
    if-eqz v0, :cond_18

    .line 263
    and-int/lit16 v3, v3, -0x381

    .line 265
    :cond_18
    and-int/lit8 v0, p12, 0x8

    .line 267
    if-eqz v0, :cond_19

    .line 269
    and-int/lit16 v3, v3, -0x1c01

    .line 271
    :cond_19
    move-object/from16 v17, p8

    .line 273
    :goto_10
    move-object/from16 v20, v5

    .line 275
    move-object v0, v12

    .line 276
    move/from16 v16, v14

    .line 278
    const v2, -0x43bf1226

    .line 281
    move-wide v12, v6

    .line 282
    move-wide v14, v8

    .line 283
    goto :goto_12

    .line 284
    :cond_1a
    :goto_11
    if-eqz p10, :cond_1b

    .line 286
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 288
    move-object v5, v0

    .line 289
    :cond_1b
    and-int/lit8 v0, p12, 0x4

    .line 291
    if-eqz v0, :cond_1c

    .line 293
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 295
    const/4 v2, 0x6

    .line 296
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 299
    move-result-object v0

    .line 300
    invoke-static {v0}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 303
    move-result-wide v6

    .line 304
    and-int/lit16 v3, v3, -0x381

    .line 306
    :cond_1c
    and-int/lit8 v0, p12, 0x8

    .line 308
    if-eqz v0, :cond_1d

    .line 310
    shr-int/lit8 v0, v3, 0x6

    .line 312
    and-int/lit8 v0, v0, 0xe

    .line 314
    invoke-static {v6, v7, v1, v0}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 317
    move-result-wide v8

    .line 318
    and-int/lit16 v0, v3, -0x1c01

    .line 320
    move v3, v0

    .line 321
    :cond_1d
    if-eqz v10, :cond_1e

    .line 323
    const/4 v0, 0x0

    .line 324
    move-object v12, v0

    .line 325
    :cond_1e
    if-eqz v13, :cond_1f

    .line 327
    sget-object v0, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 329
    invoke-virtual {v0}, Landroidx/compose/material/l0;->a()F

    .line 332
    move-result v0

    .line 333
    move v14, v0

    .line 334
    :cond_1f
    if-eqz v15, :cond_19

    .line 336
    sget-object v0, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 338
    invoke-virtual {v0}, Landroidx/compose/material/l0;->c()Landroidx/compose/foundation/layout/g8;

    .line 341
    move-result-object v0

    .line 342
    move-object/from16 v17, v0

    .line 344
    goto :goto_10

    .line 345
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 348
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 351
    move-result v5

    .line 352
    if-eqz v5, :cond_20

    .line 354
    const/4 v5, -0x1

    .line 355
    const-string v6, "androidx.compose.material.BottomAppBar (AppBar.kt:336)"

    .line 357
    invoke-static {v2, v3, v5, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 360
    :cond_20
    invoke-static {}, Landroidx/compose/material/zh;->D()Landroidx/compose/runtime/g6;

    .line 363
    move-result-object v2

    .line 364
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 367
    move-result-object v2

    .line 368
    check-cast v2, Landroidx/compose/material/db;

    .line 370
    if-eqz v0, :cond_21

    .line 372
    if-eqz v2, :cond_21

    .line 374
    invoke-virtual {v2}, Landroidx/compose/material/db;->d()Z

    .line 377
    move-result v5

    .line 378
    if-ne v5, v4, :cond_21

    .line 380
    new-instance v4, Landroidx/compose/material/u2;

    .line 382
    invoke-direct {v4, v0, v2}, Landroidx/compose/material/u2;-><init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)V

    .line 385
    :goto_13
    move-object/from16 v18, v4

    .line 387
    goto :goto_14

    .line 388
    :cond_21
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 391
    move-result-object v4

    .line 392
    goto :goto_13

    .line 393
    :goto_14
    shr-int/lit8 v2, v3, 0x6

    .line 395
    and-int/lit8 v2, v2, 0x7e

    .line 397
    shr-int/lit8 v4, v3, 0x9

    .line 399
    and-int/lit16 v5, v4, 0x380

    .line 401
    or-int/2addr v2, v5

    .line 402
    and-int/lit16 v4, v4, 0x1c00

    .line 404
    or-int/2addr v2, v4

    .line 405
    shl-int/lit8 v4, v3, 0xf

    .line 407
    const/high16 v5, 0x70000

    .line 409
    and-int/2addr v5, v4

    .line 410
    or-int/2addr v2, v5

    .line 411
    const/high16 v5, 0x380000

    .line 413
    and-int/2addr v4, v5

    .line 414
    or-int/2addr v2, v4

    .line 415
    const/high16 v4, 0x1c00000

    .line 417
    and-int/2addr v3, v4

    .line 418
    or-int v23, v2, v3

    .line 420
    const/16 v24, 0x0

    .line 422
    move-object/from16 v19, p0

    .line 424
    move-object/from16 v21, p9

    .line 426
    move-object/from16 v22, v1

    .line 428
    invoke-static/range {v12 .. v24}, Landroidx/compose/material/y0;->m(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 431
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 434
    move-result v1

    .line 435
    if-eqz v1, :cond_22

    .line 437
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 440
    :cond_22
    move-object v7, v0

    .line 441
    move-wide v3, v12

    .line 442
    move-wide v5, v14

    .line 443
    move/from16 v8, v16

    .line 445
    move-object/from16 v9, v17

    .line 447
    move-object/from16 v2, v20

    .line 449
    goto :goto_15

    .line 450
    :cond_23
    move-object/from16 v22, v1

    .line 452
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->E()V

    .line 455
    move-object v2, v5

    .line 456
    move-wide v3, v6

    .line 457
    move-wide v5, v8

    .line 458
    move-object v7, v12

    .line 459
    move v8, v14

    .line 460
    move-object/from16 v9, p8

    .line 462
    :goto_15
    invoke-interface/range {v22 .. v22}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 465
    move-result-object v13

    .line 466
    if-eqz v13, :cond_24

    .line 468
    new-instance v0, Landroidx/compose/material/u0;

    .line 470
    move-object/from16 v1, p0

    .line 472
    move-object/from16 v10, p9

    .line 474
    move/from16 v12, p12

    .line 476
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material/u0;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;II)V

    .line 479
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 481
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 484
    :cond_24
    return-void
.end method

.method public static final r(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x4a15
        key = -0x7aabbdfa
        startOffset = 0x46e5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "JJ",
            "Landroidx/compose/ui/graphics/j5;",
            "F",
            "Landroidx/compose/foundation/layout/g8;",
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
    move/from16 v10, p10

    .line 3
    const v0, -0x7aabbdfa

    .line 6
    move-object/from16 v1, p9

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, p11, 0x1

    .line 14
    if-eqz v2, :cond_0

    .line 16
    or-int/lit8 v3, v10, 0x6

    .line 18
    move v4, v3

    .line 19
    move-object/from16 v3, p0

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    and-int/lit8 v3, v10, 0x6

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
    or-int/2addr v4, v10

    .line 38
    goto :goto_1

    .line 39
    :cond_2
    move-object/from16 v3, p0

    .line 41
    move v4, v10

    .line 42
    :goto_1
    and-int/lit8 v5, v10, 0x30

    .line 44
    if-nez v5, :cond_5

    .line 46
    and-int/lit8 v5, p11, 0x2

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
    and-int/lit16 v7, v10, 0x180

    .line 71
    if-nez v7, :cond_8

    .line 73
    and-int/lit8 v7, p11, 0x4

    .line 75
    if-nez v7, :cond_6

    .line 77
    move-wide/from16 v7, p3

    .line 79
    invoke-interface {v1, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 82
    move-result v9

    .line 83
    if-eqz v9, :cond_7

    .line 85
    const/16 v9, 0x100

    .line 87
    goto :goto_4

    .line 88
    :cond_6
    move-wide/from16 v7, p3

    .line 90
    :cond_7
    const/16 v9, 0x80

    .line 92
    :goto_4
    or-int/2addr v4, v9

    .line 93
    goto :goto_5

    .line 94
    :cond_8
    move-wide/from16 v7, p3

    .line 96
    :goto_5
    and-int/lit8 v9, p11, 0x8

    .line 98
    if-eqz v9, :cond_a

    .line 100
    or-int/lit16 v4, v4, 0xc00

    .line 102
    :cond_9
    move-object/from16 v11, p5

    .line 104
    goto :goto_7

    .line 105
    :cond_a
    and-int/lit16 v11, v10, 0xc00

    .line 107
    if-nez v11, :cond_9

    .line 109
    move-object/from16 v11, p5

    .line 111
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    and-int/lit8 v12, p11, 0x10

    .line 125
    if-eqz v12, :cond_d

    .line 127
    or-int/lit16 v4, v4, 0x6000

    .line 129
    :cond_c
    move/from16 v13, p6

    .line 131
    goto :goto_9

    .line 132
    :cond_d
    and-int/lit16 v13, v10, 0x6000

    .line 134
    if-nez v13, :cond_c

    .line 136
    move/from16 v13, p6

    .line 138
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 141
    move-result v14

    .line 142
    if-eqz v14, :cond_e

    .line 144
    const/16 v14, 0x4000

    .line 146
    goto :goto_8

    .line 147
    :cond_e
    const/16 v14, 0x2000

    .line 149
    :goto_8
    or-int/2addr v4, v14

    .line 150
    :goto_9
    and-int/lit8 v14, p11, 0x20

    .line 152
    const/high16 v15, 0x30000

    .line 154
    if-eqz v14, :cond_f

    .line 156
    or-int/2addr v4, v15

    .line 157
    move/from16 p9, v15

    .line 159
    move-object/from16 v15, p7

    .line 161
    goto :goto_b

    .line 162
    :cond_f
    and-int v16, v10, v15

    .line 164
    move/from16 p9, v15

    .line 166
    move-object/from16 v15, p7

    .line 168
    if-nez v16, :cond_11

    .line 170
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 173
    move-result v16

    .line 174
    if-eqz v16, :cond_10

    .line 176
    const/high16 v16, 0x20000

    .line 178
    goto :goto_a

    .line 179
    :cond_10
    const/high16 v16, 0x10000

    .line 181
    :goto_a
    or-int v4, v4, v16

    .line 183
    :cond_11
    :goto_b
    const/high16 v16, 0x180000

    .line 185
    and-int v16, v10, v16

    .line 187
    move-object/from16 v0, p8

    .line 189
    if-nez v16, :cond_13

    .line 191
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 194
    move-result v17

    .line 195
    if-eqz v17, :cond_12

    .line 197
    const/high16 v17, 0x100000

    .line 199
    goto :goto_c

    .line 200
    :cond_12
    const/high16 v17, 0x80000

    .line 202
    :goto_c
    or-int v4, v4, v17

    .line 204
    :cond_13
    const v17, 0x92493

    .line 207
    and-int v0, v4, v17

    .line 209
    move/from16 v17, v2

    .line 211
    const v2, 0x92492

    .line 214
    const/4 v3, 0x1

    .line 215
    if-eq v0, v2, :cond_14

    .line 217
    move v0, v3

    .line 218
    goto :goto_d

    .line 219
    :cond_14
    const/4 v0, 0x0

    .line 220
    :goto_d
    and-int/lit8 v2, v4, 0x1

    .line 222
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 225
    move-result v0

    .line 226
    if-eqz v0, :cond_22

    .line 228
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 231
    and-int/lit8 v0, v10, 0x1

    .line 233
    if-eqz v0, :cond_18

    .line 235
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_15

    .line 241
    goto :goto_10

    .line 242
    :cond_15
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 245
    and-int/lit8 v0, p11, 0x2

    .line 247
    if-eqz v0, :cond_16

    .line 249
    and-int/lit8 v4, v4, -0x71

    .line 251
    :cond_16
    and-int/lit8 v0, p11, 0x4

    .line 253
    if-eqz v0, :cond_17

    .line 255
    and-int/lit16 v4, v4, -0x381

    .line 257
    :cond_17
    move-object/from16 v19, p0

    .line 259
    :goto_e
    move-object v0, v11

    .line 260
    move-object/from16 v16, v15

    .line 262
    const v2, -0x7aabbdfa

    .line 265
    move-wide v11, v5

    .line 266
    move v15, v13

    .line 267
    :goto_f
    move-wide v13, v7

    .line 268
    goto :goto_12

    .line 269
    :cond_18
    :goto_10
    if-eqz v17, :cond_19

    .line 271
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 273
    goto :goto_11

    .line 274
    :cond_19
    move-object/from16 v0, p0

    .line 276
    :goto_11
    and-int/lit8 v2, p11, 0x2

    .line 278
    if-eqz v2, :cond_1a

    .line 280
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 282
    const/4 v5, 0x6

    .line 283
    invoke-virtual {v2, v1, v5}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 286
    move-result-object v2

    .line 287
    invoke-static {v2}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 290
    move-result-wide v5

    .line 291
    and-int/lit8 v4, v4, -0x71

    .line 293
    :cond_1a
    and-int/lit8 v2, p11, 0x4

    .line 295
    if-eqz v2, :cond_1b

    .line 297
    shr-int/lit8 v2, v4, 0x3

    .line 299
    and-int/lit8 v2, v2, 0xe

    .line 301
    invoke-static {v5, v6, v1, v2}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 304
    move-result-wide v7

    .line 305
    and-int/lit16 v2, v4, -0x381

    .line 307
    move v4, v2

    .line 308
    :cond_1b
    if-eqz v9, :cond_1c

    .line 310
    const/4 v2, 0x0

    .line 311
    move-object v11, v2

    .line 312
    :cond_1c
    if-eqz v12, :cond_1d

    .line 314
    sget-object v2, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 316
    invoke-virtual {v2}, Landroidx/compose/material/l0;->a()F

    .line 319
    move-result v2

    .line 320
    move v13, v2

    .line 321
    :cond_1d
    if-eqz v14, :cond_1e

    .line 323
    sget-object v2, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 325
    invoke-virtual {v2}, Landroidx/compose/material/l0;->c()Landroidx/compose/foundation/layout/g8;

    .line 328
    move-result-object v2

    .line 329
    move-object/from16 v19, v0

    .line 331
    move-object/from16 v16, v2

    .line 333
    move-object v0, v11

    .line 334
    move v15, v13

    .line 335
    const v2, -0x7aabbdfa

    .line 338
    move-wide v11, v5

    .line 339
    goto :goto_f

    .line 340
    :cond_1e
    move-object/from16 v19, v0

    .line 342
    goto :goto_e

    .line 343
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 346
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 349
    move-result v5

    .line 350
    if-eqz v5, :cond_1f

    .line 352
    const/4 v5, -0x1

    .line 353
    const-string v6, "androidx.compose.material.BottomAppBar (AppBar.kt:405)"

    .line 355
    invoke-static {v2, v4, v5, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 358
    :cond_1f
    invoke-static {}, Landroidx/compose/material/zh;->D()Landroidx/compose/runtime/g6;

    .line 361
    move-result-object v2

    .line 362
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 365
    move-result-object v2

    .line 366
    check-cast v2, Landroidx/compose/material/db;

    .line 368
    if-eqz v0, :cond_20

    .line 370
    if-eqz v2, :cond_20

    .line 372
    invoke-virtual {v2}, Landroidx/compose/material/db;->d()Z

    .line 375
    move-result v5

    .line 376
    if-ne v5, v3, :cond_20

    .line 378
    new-instance v3, Landroidx/compose/material/u2;

    .line 380
    invoke-direct {v3, v0, v2}, Landroidx/compose/material/u2;-><init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/material/db;)V

    .line 383
    :goto_13
    move-object/from16 v17, v3

    .line 385
    goto :goto_14

    .line 386
    :cond_20
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 389
    move-result-object v3

    .line 390
    goto :goto_13

    .line 391
    :goto_14
    sget-object v18, Landroidx/compose/material/y0;->g:Landroidx/compose/foundation/layout/qa;

    .line 393
    shr-int/lit8 v2, v4, 0x3

    .line 395
    and-int/lit8 v3, v2, 0xe

    .line 397
    or-int v3, v3, p9

    .line 399
    and-int/lit8 v2, v2, 0x70

    .line 401
    or-int/2addr v2, v3

    .line 402
    shr-int/lit8 v3, v4, 0x6

    .line 404
    and-int/lit16 v5, v3, 0x380

    .line 406
    or-int/2addr v2, v5

    .line 407
    and-int/lit16 v3, v3, 0x1c00

    .line 409
    or-int/2addr v2, v3

    .line 410
    shl-int/lit8 v3, v4, 0x12

    .line 412
    const/high16 v5, 0x380000

    .line 414
    and-int/2addr v3, v5

    .line 415
    or-int/2addr v2, v3

    .line 416
    const/high16 v3, 0x1c00000

    .line 418
    shl-int/lit8 v4, v4, 0x3

    .line 420
    and-int/2addr v3, v4

    .line 421
    or-int v22, v2, v3

    .line 423
    const/16 v23, 0x0

    .line 425
    move-object/from16 v20, p8

    .line 427
    move-object/from16 v21, v1

    .line 429
    invoke-static/range {v11 .. v23}, Landroidx/compose/material/y0;->m(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 432
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 435
    move-result v1

    .line 436
    if-eqz v1, :cond_21

    .line 438
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 441
    :cond_21
    move-object v6, v0

    .line 442
    move-wide v2, v11

    .line 443
    move-wide v4, v13

    .line 444
    move v7, v15

    .line 445
    move-object/from16 v8, v16

    .line 447
    move-object/from16 v1, v19

    .line 449
    goto :goto_15

    .line 450
    :cond_22
    move-object/from16 v21, v1

    .line 452
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->E()V

    .line 455
    move-object/from16 v1, p0

    .line 457
    move-wide v2, v5

    .line 458
    move-wide v4, v7

    .line 459
    move-object v6, v11

    .line 460
    move v7, v13

    .line 461
    move-object v8, v15

    .line 462
    :goto_15
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 465
    move-result-object v12

    .line 466
    if-eqz v12, :cond_23

    .line 468
    new-instance v0, Landroidx/compose/material/r0;

    .line 470
    move-object/from16 v9, p8

    .line 472
    move/from16 v11, p11

    .line 474
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material/r0;-><init>(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;II)V

    .line 477
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 479
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 482
    :cond_23
    return-void
.end method

.method private static final s(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide/from16 v3, p2

    .line 11
    move-wide/from16 v5, p4

    .line 13
    move-object/from16 v7, p6

    .line 15
    move/from16 v8, p7

    .line 17
    move-object/from16 v9, p8

    .line 19
    move-object/from16 v10, p9

    .line 21
    move/from16 v13, p11

    .line 23
    move-object/from16 v11, p12

    .line 25
    invoke-static/range {v1 .. v13}, Landroidx/compose/material/y0;->q(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method

.method private static final t(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide v2, p1

    .line 9
    move-wide/from16 v4, p3

    .line 11
    move-object/from16 v6, p5

    .line 13
    move/from16 v7, p6

    .line 15
    move-object/from16 v8, p7

    .line 17
    move-object/from16 v9, p8

    .line 19
    move/from16 v12, p10

    .line 21
    move-object/from16 v10, p11

    .line 23
    invoke-static/range {v1 .. v12}, Landroidx/compose/material/y0;->r(Landroidx/compose/ui/g0;JJLandroidx/compose/ui/graphics/j5;FLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 26
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 28
    return-object p0
.end method

.method public static final u(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/layout/g8;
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
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3046
        key = -0x790786f7
        startOffset = 0x2e19
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "JJF",
            "Landroidx/compose/foundation/layout/g8;",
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
    const v0, -0x790786f7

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
    and-int/lit8 v12, p10, 0x10

    .line 125
    if-eqz v12, :cond_d

    .line 127
    or-int/lit16 v4, v4, 0x6000

    .line 129
    :cond_c
    move-object/from16 v13, p6

    .line 131
    goto :goto_9

    .line 132
    :cond_d
    and-int/lit16 v13, v9, 0x6000

    .line 134
    if-nez v13, :cond_c

    .line 136
    move-object/from16 v13, p6

    .line 138
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 141
    move-result v14

    .line 142
    if-eqz v14, :cond_e

    .line 144
    const/16 v14, 0x4000

    .line 146
    goto :goto_8

    .line 147
    :cond_e
    const/16 v14, 0x2000

    .line 149
    :goto_8
    or-int/2addr v4, v14

    .line 150
    :goto_9
    const/high16 v14, 0x30000

    .line 152
    and-int/2addr v14, v9

    .line 153
    if-nez v14, :cond_10

    .line 155
    move-object/from16 v14, p7

    .line 157
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 160
    move-result v15

    .line 161
    if-eqz v15, :cond_f

    .line 163
    const/high16 v15, 0x20000

    .line 165
    goto :goto_a

    .line 166
    :cond_f
    const/high16 v15, 0x10000

    .line 168
    :goto_a
    or-int/2addr v4, v15

    .line 169
    goto :goto_b

    .line 170
    :cond_10
    move-object/from16 v14, p7

    .line 172
    :goto_b
    const v15, 0x12493

    .line 175
    and-int/2addr v15, v4

    .line 176
    const v0, 0x12492

    .line 179
    if-eq v15, v0, :cond_11

    .line 181
    const/4 v0, 0x1

    .line 182
    goto :goto_c

    .line 183
    :cond_11
    const/4 v0, 0x0

    .line 184
    :goto_c
    and-int/lit8 v15, v4, 0x1

    .line 186
    invoke-interface {v1, v0, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 189
    move-result v0

    .line 190
    if-eqz v0, :cond_1d

    .line 192
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 195
    and-int/lit8 v0, v9, 0x1

    .line 197
    const/4 v15, 0x6

    .line 198
    if-eqz v0, :cond_15

    .line 200
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_12

    .line 206
    goto :goto_e

    .line 207
    :cond_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 210
    and-int/lit8 v0, p10, 0x2

    .line 212
    if-eqz v0, :cond_13

    .line 214
    and-int/lit8 v4, v4, -0x71

    .line 216
    :cond_13
    and-int/lit8 v0, p10, 0x4

    .line 218
    if-eqz v0, :cond_14

    .line 220
    and-int/lit16 v4, v4, -0x381

    .line 222
    :cond_14
    move-object/from16 v18, v3

    .line 224
    :goto_d
    move v14, v11

    .line 225
    move v0, v15

    .line 226
    move-wide v10, v5

    .line 227
    move-object v15, v13

    .line 228
    move-wide v12, v7

    .line 229
    goto :goto_10

    .line 230
    :cond_15
    :goto_e
    if-eqz v2, :cond_16

    .line 232
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 234
    goto :goto_f

    .line 235
    :cond_16
    move-object v0, v3

    .line 236
    :goto_f
    and-int/lit8 v2, p10, 0x2

    .line 238
    if-eqz v2, :cond_17

    .line 240
    sget-object v2, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 242
    invoke-virtual {v2, v1, v15}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 245
    move-result-object v2

    .line 246
    invoke-static {v2}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 249
    move-result-wide v2

    .line 250
    and-int/lit8 v4, v4, -0x71

    .line 252
    move-wide v5, v2

    .line 253
    :cond_17
    and-int/lit8 v2, p10, 0x4

    .line 255
    if-eqz v2, :cond_18

    .line 257
    shr-int/lit8 v2, v4, 0x3

    .line 259
    and-int/lit8 v2, v2, 0xe

    .line 261
    invoke-static {v5, v6, v1, v2}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 264
    move-result-wide v2

    .line 265
    and-int/lit16 v4, v4, -0x381

    .line 267
    move-wide v7, v2

    .line 268
    :cond_18
    if-eqz v10, :cond_19

    .line 270
    sget-object v2, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 272
    invoke-virtual {v2}, Landroidx/compose/material/l0;->d()F

    .line 275
    move-result v2

    .line 276
    move v11, v2

    .line 277
    :cond_19
    if-eqz v12, :cond_1a

    .line 279
    sget-object v2, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 281
    invoke-virtual {v2}, Landroidx/compose/material/l0;->c()Landroidx/compose/foundation/layout/g8;

    .line 284
    move-result-object v2

    .line 285
    move-object/from16 v18, v0

    .line 287
    move-wide v12, v7

    .line 288
    move v14, v11

    .line 289
    move v0, v15

    .line 290
    move-object v15, v2

    .line 291
    move-wide v10, v5

    .line 292
    goto :goto_10

    .line 293
    :cond_1a
    move-object/from16 v18, v0

    .line 295
    goto :goto_d

    .line 296
    :goto_10
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 299
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 302
    move-result v2

    .line 303
    if-eqz v2, :cond_1b

    .line 305
    const/4 v2, -0x1

    .line 306
    const-string v3, "androidx.compose.material.TopAppBar (AppBar.kt:269)"

    .line 308
    const v5, -0x790786f7

    .line 311
    invoke-static {v5, v4, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 314
    :cond_1b
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 317
    move-result-object v16

    .line 318
    sget-object v17, Landroidx/compose/material/y0;->g:Landroidx/compose/foundation/layout/qa;

    .line 320
    shr-int/lit8 v2, v4, 0x3

    .line 322
    and-int/lit8 v3, v2, 0xe

    .line 324
    const v5, 0x36000

    .line 327
    or-int/2addr v3, v5

    .line 328
    and-int/lit8 v5, v2, 0x70

    .line 330
    or-int/2addr v3, v5

    .line 331
    and-int/lit16 v5, v2, 0x380

    .line 333
    or-int/2addr v3, v5

    .line 334
    and-int/lit16 v2, v2, 0x1c00

    .line 336
    or-int/2addr v2, v3

    .line 337
    shl-int/lit8 v3, v4, 0x12

    .line 339
    const/high16 v5, 0x380000

    .line 341
    and-int/2addr v3, v5

    .line 342
    or-int/2addr v2, v3

    .line 343
    const/high16 v3, 0x1c00000

    .line 345
    shl-int/lit8 v0, v4, 0x6

    .line 347
    and-int/2addr v0, v3

    .line 348
    or-int v21, v2, v0

    .line 350
    const/16 v22, 0x0

    .line 352
    move-object/from16 v19, p7

    .line 354
    move-object/from16 v20, v1

    .line 356
    invoke-static/range {v10 .. v22}, Landroidx/compose/material/y0;->m(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 359
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 362
    move-result v0

    .line 363
    if-eqz v0, :cond_1c

    .line 365
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 368
    :cond_1c
    move-wide v2, v10

    .line 369
    move-wide v4, v12

    .line 370
    move v6, v14

    .line 371
    move-object v7, v15

    .line 372
    move-object/from16 v1, v18

    .line 374
    goto :goto_11

    .line 375
    :cond_1d
    move-object/from16 v20, v1

    .line 377
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->E()V

    .line 380
    move-object v1, v3

    .line 381
    move-wide v2, v5

    .line 382
    move-wide v4, v7

    .line 383
    move v6, v11

    .line 384
    move-object v7, v13

    .line 385
    :goto_11
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 388
    move-result-object v11

    .line 389
    if-eqz v11, :cond_1e

    .line 391
    new-instance v0, Landroidx/compose/material/x0;

    .line 393
    move-object/from16 v8, p7

    .line 395
    move/from16 v10, p10

    .line 397
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material/x0;-><init>(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;II)V

    .line 400
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 402
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 405
    :cond_1e
    return-void
.end method

.method public static final v(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/h0;II)V
    .locals 26
    .param p0    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1664
        key = 0x83b16fc
        startOffset = 0xfe9
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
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
            "Landroidx/compose/foundation/layout/qa;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;JJF",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v11, p11

    .line 5
    move/from16 v12, p12

    .line 7
    const v0, 0x83b16fc

    .line 10
    move-object/from16 v2, p10

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v3, v11, 0x6

    .line 18
    if-nez v3, :cond_1

    .line 20
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 23
    move-result v3

    .line 24
    if-eqz v3, :cond_0

    .line 26
    const/4 v3, 0x4

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 v3, 0x2

    .line 29
    :goto_0
    or-int/2addr v3, v11

    .line 30
    goto :goto_1

    .line 31
    :cond_1
    move v3, v11

    .line 32
    :goto_1
    and-int/lit8 v4, v11, 0x30

    .line 34
    if-nez v4, :cond_3

    .line 36
    move-object/from16 v4, p1

    .line 38
    invoke-interface {v2, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 41
    move-result v5

    .line 42
    if-eqz v5, :cond_2

    .line 44
    const/16 v5, 0x20

    .line 46
    goto :goto_2

    .line 47
    :cond_2
    const/16 v5, 0x10

    .line 49
    :goto_2
    or-int/2addr v3, v5

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    move-object/from16 v4, p1

    .line 53
    :goto_3
    and-int/lit8 v5, v12, 0x4

    .line 55
    if-eqz v5, :cond_5

    .line 57
    or-int/lit16 v3, v3, 0x180

    .line 59
    :cond_4
    move-object/from16 v6, p2

    .line 61
    goto :goto_5

    .line 62
    :cond_5
    and-int/lit16 v6, v11, 0x180

    .line 64
    if-nez v6, :cond_4

    .line 66
    move-object/from16 v6, p2

    .line 68
    invoke-interface {v2, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 71
    move-result v7

    .line 72
    if-eqz v7, :cond_6

    .line 74
    const/16 v7, 0x100

    .line 76
    goto :goto_4

    .line 77
    :cond_6
    const/16 v7, 0x80

    .line 79
    :goto_4
    or-int/2addr v3, v7

    .line 80
    :goto_5
    and-int/lit8 v7, v12, 0x8

    .line 82
    if-eqz v7, :cond_8

    .line 84
    or-int/lit16 v3, v3, 0xc00

    .line 86
    :cond_7
    move-object/from16 v8, p3

    .line 88
    goto :goto_7

    .line 89
    :cond_8
    and-int/lit16 v8, v11, 0xc00

    .line 91
    if-nez v8, :cond_7

    .line 93
    move-object/from16 v8, p3

    .line 95
    invoke-interface {v2, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 98
    move-result v9

    .line 99
    if-eqz v9, :cond_9

    .line 101
    const/16 v9, 0x800

    .line 103
    goto :goto_6

    .line 104
    :cond_9
    const/16 v9, 0x400

    .line 106
    :goto_6
    or-int/2addr v3, v9

    .line 107
    :goto_7
    and-int/lit8 v9, v12, 0x10

    .line 109
    if-eqz v9, :cond_b

    .line 111
    or-int/lit16 v3, v3, 0x6000

    .line 113
    :cond_a
    move-object/from16 v10, p4

    .line 115
    goto :goto_9

    .line 116
    :cond_b
    and-int/lit16 v10, v11, 0x6000

    .line 118
    if-nez v10, :cond_a

    .line 120
    move-object/from16 v10, p4

    .line 122
    invoke-interface {v2, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 125
    move-result v13

    .line 126
    if-eqz v13, :cond_c

    .line 128
    const/16 v13, 0x4000

    .line 130
    goto :goto_8

    .line 131
    :cond_c
    const/16 v13, 0x2000

    .line 133
    :goto_8
    or-int/2addr v3, v13

    .line 134
    :goto_9
    const/high16 v13, 0x30000

    .line 136
    and-int/2addr v13, v11

    .line 137
    if-nez v13, :cond_f

    .line 139
    and-int/lit8 v13, v12, 0x20

    .line 141
    if-nez v13, :cond_d

    .line 143
    move-wide/from16 v13, p5

    .line 145
    invoke-interface {v2, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 148
    move-result v15

    .line 149
    if-eqz v15, :cond_e

    .line 151
    const/high16 v15, 0x20000

    .line 153
    goto :goto_a

    .line 154
    :cond_d
    move-wide/from16 v13, p5

    .line 156
    :cond_e
    const/high16 v15, 0x10000

    .line 158
    :goto_a
    or-int/2addr v3, v15

    .line 159
    goto :goto_b

    .line 160
    :cond_f
    move-wide/from16 v13, p5

    .line 162
    :goto_b
    const/high16 v15, 0x180000

    .line 164
    and-int/2addr v15, v11

    .line 165
    if-nez v15, :cond_11

    .line 167
    and-int/lit8 v15, v12, 0x40

    .line 169
    move-wide/from16 v0, p7

    .line 171
    if-nez v15, :cond_10

    .line 173
    invoke-interface {v2, v0, v1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 176
    move-result v16

    .line 177
    if-eqz v16, :cond_10

    .line 179
    const/high16 v16, 0x100000

    .line 181
    goto :goto_c

    .line 182
    :cond_10
    const/high16 v16, 0x80000

    .line 184
    :goto_c
    or-int v3, v3, v16

    .line 186
    goto :goto_d

    .line 187
    :cond_11
    move-wide/from16 v0, p7

    .line 189
    :goto_d
    and-int/lit16 v15, v12, 0x80

    .line 191
    const/high16 v16, 0xc00000

    .line 193
    if-eqz v15, :cond_12

    .line 195
    or-int v3, v3, v16

    .line 197
    move/from16 v0, p9

    .line 199
    goto :goto_f

    .line 200
    :cond_12
    and-int v16, v11, v16

    .line 202
    move/from16 v0, p9

    .line 204
    if-nez v16, :cond_14

    .line 206
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 209
    move-result v1

    .line 210
    if-eqz v1, :cond_13

    .line 212
    const/high16 v1, 0x800000

    .line 214
    goto :goto_e

    .line 215
    :cond_13
    const/high16 v1, 0x400000

    .line 217
    :goto_e
    or-int/2addr v3, v1

    .line 218
    :cond_14
    :goto_f
    const v1, 0x492493

    .line 221
    and-int/2addr v1, v3

    .line 222
    const v0, 0x492492

    .line 225
    move/from16 v16, v3

    .line 227
    const/4 v3, 0x1

    .line 228
    if-eq v1, v0, :cond_15

    .line 230
    move v0, v3

    .line 231
    goto :goto_10

    .line 232
    :cond_15
    const/4 v0, 0x0

    .line 233
    :goto_10
    and-int/lit8 v1, v16, 0x1

    .line 235
    invoke-interface {v2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 238
    move-result v0

    .line 239
    if-eqz v0, :cond_22

    .line 241
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 244
    and-int/lit8 v0, v11, 0x1

    .line 246
    const v1, -0x380001

    .line 249
    const v17, -0x70001

    .line 252
    if-eqz v0, :cond_19

    .line 254
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 257
    move-result v0

    .line 258
    if-eqz v0, :cond_16

    .line 260
    goto :goto_12

    .line 261
    :cond_16
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 264
    and-int/lit8 v0, v12, 0x20

    .line 266
    if-eqz v0, :cond_17

    .line 268
    and-int v0, v16, v17

    .line 270
    goto :goto_11

    .line 271
    :cond_17
    move/from16 v0, v16

    .line 273
    :goto_11
    and-int/lit8 v5, v12, 0x40

    .line 275
    if-eqz v5, :cond_18

    .line 277
    and-int/2addr v0, v1

    .line 278
    :cond_18
    move-wide/from16 v15, p7

    .line 280
    move/from16 v17, p9

    .line 282
    move-object/from16 v21, v6

    .line 284
    goto :goto_15

    .line 285
    :cond_19
    :goto_12
    if-eqz v5, :cond_1a

    .line 287
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 289
    move-object v6, v0

    .line 290
    :cond_1a
    if-eqz v7, :cond_1b

    .line 292
    const/4 v0, 0x0

    .line 293
    move-object v8, v0

    .line 294
    :cond_1b
    if-eqz v9, :cond_1c

    .line 296
    sget-object v0, Landroidx/compose/material/f6;->a:Landroidx/compose/material/f6;

    .line 298
    invoke-virtual {v0}, Landroidx/compose/material/f6;->d()Lkotlin/jvm/functions/Function3;

    .line 301
    move-result-object v0

    .line 302
    move-object v10, v0

    .line 303
    :cond_1c
    and-int/lit8 v0, v12, 0x20

    .line 305
    if-eqz v0, :cond_1d

    .line 307
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 309
    const/4 v5, 0x6

    .line 310
    invoke-virtual {v0, v2, v5}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 313
    move-result-object v0

    .line 314
    invoke-static {v0}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 317
    move-result-wide v13

    .line 318
    and-int v0, v16, v17

    .line 320
    goto :goto_13

    .line 321
    :cond_1d
    move/from16 v0, v16

    .line 323
    :goto_13
    and-int/lit8 v5, v12, 0x40

    .line 325
    if-eqz v5, :cond_1e

    .line 327
    shr-int/lit8 v5, v0, 0xf

    .line 329
    and-int/lit8 v5, v5, 0xe

    .line 331
    invoke-static {v13, v14, v2, v5}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 334
    move-result-wide v16

    .line 335
    and-int/2addr v0, v1

    .line 336
    goto :goto_14

    .line 337
    :cond_1e
    move-wide/from16 v16, p7

    .line 339
    :goto_14
    if-eqz v15, :cond_1f

    .line 341
    sget-object v1, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 343
    invoke-virtual {v1}, Landroidx/compose/material/l0;->d()F

    .line 346
    move-result v1

    .line 347
    move-object/from16 v21, v6

    .line 349
    move-wide/from16 v15, v16

    .line 351
    move/from16 v17, v1

    .line 353
    goto :goto_15

    .line 354
    :cond_1f
    move-object/from16 v21, v6

    .line 356
    move-wide/from16 v15, v16

    .line 358
    move/from16 v17, p9

    .line 360
    :goto_15
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 363
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 366
    move-result v1

    .line 367
    if-eqz v1, :cond_20

    .line 369
    const/4 v1, -0x1

    .line 370
    const-string v5, "androidx.compose.material.TopAppBar (AppBar.kt:92)"

    .line 372
    const v6, 0x83b16fc

    .line 375
    invoke-static {v6, v0, v1, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 378
    :cond_20
    sget-object v1, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 380
    invoke-virtual {v1}, Landroidx/compose/material/l0;->c()Landroidx/compose/foundation/layout/g8;

    .line 383
    move-result-object v18

    .line 384
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 387
    move-result-object v19

    .line 388
    new-instance v1, Landroidx/compose/material/n0;

    .line 390
    move-object/from16 v5, p0

    .line 392
    invoke-direct {v1, v8, v5, v10}, Landroidx/compose/material/n0;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V

    .line 395
    const/16 v6, 0x36

    .line 397
    const v7, -0x7864bd32

    .line 400
    invoke-static {v7, v3, v1, v2, v6}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 403
    move-result-object v22

    .line 404
    shr-int/lit8 v1, v0, 0xf

    .line 406
    and-int/lit8 v3, v1, 0xe

    .line 408
    const v6, 0xc06c00

    .line 411
    or-int/2addr v3, v6

    .line 412
    and-int/lit8 v6, v1, 0x70

    .line 414
    or-int/2addr v3, v6

    .line 415
    and-int/lit16 v1, v1, 0x380

    .line 417
    or-int/2addr v1, v3

    .line 418
    shl-int/lit8 v0, v0, 0xc

    .line 420
    const/high16 v3, 0x70000

    .line 422
    and-int/2addr v3, v0

    .line 423
    or-int/2addr v1, v3

    .line 424
    const/high16 v3, 0x380000

    .line 426
    and-int/2addr v0, v3

    .line 427
    or-int v24, v1, v0

    .line 429
    const/16 v25, 0x0

    .line 431
    move-object/from16 v23, v2

    .line 433
    move-object/from16 v20, v4

    .line 435
    invoke-static/range {v13 .. v25}, Landroidx/compose/material/y0;->m(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 438
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 441
    move-result v0

    .line 442
    if-eqz v0, :cond_21

    .line 444
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 447
    :cond_21
    move-object v4, v8

    .line 448
    move-object v5, v10

    .line 449
    move-wide v8, v15

    .line 450
    move/from16 v10, v17

    .line 452
    move-object/from16 v3, v21

    .line 454
    :goto_16
    move-wide v6, v13

    .line 455
    goto :goto_17

    .line 456
    :cond_22
    move-object/from16 v5, p0

    .line 458
    move-object/from16 v23, v2

    .line 460
    invoke-interface/range {v23 .. v23}, Landroidx/compose/runtime/h0;->E()V

    .line 463
    move-object v3, v6

    .line 464
    move-object v4, v8

    .line 465
    move-object v5, v10

    .line 466
    move-wide/from16 v8, p7

    .line 468
    move/from16 v10, p9

    .line 470
    goto :goto_16

    .line 471
    :goto_17
    invoke-interface/range {v23 .. v23}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 474
    move-result-object v13

    .line 475
    if-eqz v13, :cond_23

    .line 477
    new-instance v0, Landroidx/compose/material/o0;

    .line 479
    move-object/from16 v1, p0

    .line 481
    move-object/from16 v2, p1

    .line 483
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material/o0;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFII)V

    .line 486
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 488
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 491
    :cond_23
    return-void
.end method

.method public static final w(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/foundation/layout/g8;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2812
        key = 0x28d0de81
        startOffset = 0x25c3
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/layout/qa;",
            "Landroidx/compose/ui/g0;",
            "JJF",
            "Landroidx/compose/foundation/layout/g8;",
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
    move/from16 v10, p10

    .line 3
    const v0, 0x28d0de81

    .line 6
    move-object/from16 v1, p9

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, v10, 0x6

    .line 14
    if-nez v2, :cond_1

    .line 16
    move-object/from16 v2, p0

    .line 18
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 21
    move-result v3

    .line 22
    if-eqz v3, :cond_0

    .line 24
    const/4 v3, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v3, 0x2

    .line 27
    :goto_0
    or-int/2addr v3, v10

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move-object/from16 v2, p0

    .line 31
    move v3, v10

    .line 32
    :goto_1
    and-int/lit8 v4, p11, 0x2

    .line 34
    if-eqz v4, :cond_3

    .line 36
    or-int/lit8 v3, v3, 0x30

    .line 38
    :cond_2
    move-object/from16 v5, p1

    .line 40
    goto :goto_3

    .line 41
    :cond_3
    and-int/lit8 v5, v10, 0x30

    .line 43
    if-nez v5, :cond_2

    .line 45
    move-object/from16 v5, p1

    .line 47
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 50
    move-result v6

    .line 51
    if-eqz v6, :cond_4

    .line 53
    const/16 v6, 0x20

    .line 55
    goto :goto_2

    .line 56
    :cond_4
    const/16 v6, 0x10

    .line 58
    :goto_2
    or-int/2addr v3, v6

    .line 59
    :goto_3
    and-int/lit16 v6, v10, 0x180

    .line 61
    if-nez v6, :cond_7

    .line 63
    and-int/lit8 v6, p11, 0x4

    .line 65
    if-nez v6, :cond_5

    .line 67
    move-wide/from16 v6, p2

    .line 69
    invoke-interface {v1, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 72
    move-result v8

    .line 73
    if-eqz v8, :cond_6

    .line 75
    const/16 v8, 0x100

    .line 77
    goto :goto_4

    .line 78
    :cond_5
    move-wide/from16 v6, p2

    .line 80
    :cond_6
    const/16 v8, 0x80

    .line 82
    :goto_4
    or-int/2addr v3, v8

    .line 83
    goto :goto_5

    .line 84
    :cond_7
    move-wide/from16 v6, p2

    .line 86
    :goto_5
    and-int/lit16 v8, v10, 0xc00

    .line 88
    if-nez v8, :cond_a

    .line 90
    and-int/lit8 v8, p11, 0x8

    .line 92
    if-nez v8, :cond_8

    .line 94
    move-wide/from16 v8, p4

    .line 96
    invoke-interface {v1, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 99
    move-result v11

    .line 100
    if-eqz v11, :cond_9

    .line 102
    const/16 v11, 0x800

    .line 104
    goto :goto_6

    .line 105
    :cond_8
    move-wide/from16 v8, p4

    .line 107
    :cond_9
    const/16 v11, 0x400

    .line 109
    :goto_6
    or-int/2addr v3, v11

    .line 110
    goto :goto_7

    .line 111
    :cond_a
    move-wide/from16 v8, p4

    .line 113
    :goto_7
    and-int/lit8 v11, p11, 0x10

    .line 115
    if-eqz v11, :cond_c

    .line 117
    or-int/lit16 v3, v3, 0x6000

    .line 119
    :cond_b
    move/from16 v12, p6

    .line 121
    goto :goto_9

    .line 122
    :cond_c
    and-int/lit16 v12, v10, 0x6000

    .line 124
    if-nez v12, :cond_b

    .line 126
    move/from16 v12, p6

    .line 128
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 131
    move-result v13

    .line 132
    if-eqz v13, :cond_d

    .line 134
    const/16 v13, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_d
    const/16 v13, 0x2000

    .line 139
    :goto_8
    or-int/2addr v3, v13

    .line 140
    :goto_9
    and-int/lit8 v13, p11, 0x20

    .line 142
    const/high16 v14, 0x30000

    .line 144
    if-eqz v13, :cond_f

    .line 146
    or-int/2addr v3, v14

    .line 147
    :cond_e
    move-object/from16 v14, p7

    .line 149
    goto :goto_b

    .line 150
    :cond_f
    and-int/2addr v14, v10

    .line 151
    if-nez v14, :cond_e

    .line 153
    move-object/from16 v14, p7

    .line 155
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 158
    move-result v15

    .line 159
    if-eqz v15, :cond_10

    .line 161
    const/high16 v15, 0x20000

    .line 163
    goto :goto_a

    .line 164
    :cond_10
    const/high16 v15, 0x10000

    .line 166
    :goto_a
    or-int/2addr v3, v15

    .line 167
    :goto_b
    const/high16 v15, 0x180000

    .line 169
    and-int/2addr v15, v10

    .line 170
    if-nez v15, :cond_12

    .line 172
    move-object/from16 v15, p8

    .line 174
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 177
    move-result v16

    .line 178
    if-eqz v16, :cond_11

    .line 180
    const/high16 v16, 0x100000

    .line 182
    goto :goto_c

    .line 183
    :cond_11
    const/high16 v16, 0x80000

    .line 185
    :goto_c
    or-int v3, v3, v16

    .line 187
    goto :goto_d

    .line 188
    :cond_12
    move-object/from16 v15, p8

    .line 190
    :goto_d
    const v16, 0x92493

    .line 193
    and-int v0, v3, v16

    .line 195
    const v2, 0x92492

    .line 198
    if-eq v0, v2, :cond_13

    .line 200
    const/4 v0, 0x1

    .line 201
    goto :goto_e

    .line 202
    :cond_13
    const/4 v0, 0x0

    .line 203
    :goto_e
    and-int/lit8 v2, v3, 0x1

    .line 205
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_1e

    .line 211
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 214
    and-int/lit8 v0, v10, 0x1

    .line 216
    if-eqz v0, :cond_17

    .line 218
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_14

    .line 224
    goto :goto_f

    .line 225
    :cond_14
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 228
    and-int/lit8 v0, p11, 0x4

    .line 230
    if-eqz v0, :cond_15

    .line 232
    and-int/lit16 v3, v3, -0x381

    .line 234
    :cond_15
    and-int/lit8 v0, p11, 0x8

    .line 236
    if-eqz v0, :cond_16

    .line 238
    and-int/lit16 v3, v3, -0x1c01

    .line 240
    :cond_16
    move-object/from16 v19, v5

    .line 242
    move v15, v12

    .line 243
    move-object/from16 v16, v14

    .line 245
    move-wide v11, v6

    .line 246
    move-wide v13, v8

    .line 247
    goto :goto_10

    .line 248
    :cond_17
    :goto_f
    if-eqz v4, :cond_18

    .line 250
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 252
    move-object v5, v0

    .line 253
    :cond_18
    and-int/lit8 v0, p11, 0x4

    .line 255
    if-eqz v0, :cond_19

    .line 257
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 259
    const/4 v2, 0x6

    .line 260
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 263
    move-result-object v0

    .line 264
    invoke-static {v0}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 267
    move-result-wide v6

    .line 268
    and-int/lit16 v3, v3, -0x381

    .line 270
    :cond_19
    and-int/lit8 v0, p11, 0x8

    .line 272
    if-eqz v0, :cond_1a

    .line 274
    shr-int/lit8 v0, v3, 0x6

    .line 276
    and-int/lit8 v0, v0, 0xe

    .line 278
    invoke-static {v6, v7, v1, v0}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 281
    move-result-wide v8

    .line 282
    and-int/lit16 v0, v3, -0x1c01

    .line 284
    move v3, v0

    .line 285
    :cond_1a
    if-eqz v11, :cond_1b

    .line 287
    sget-object v0, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 289
    invoke-virtual {v0}, Landroidx/compose/material/l0;->d()F

    .line 292
    move-result v0

    .line 293
    move v12, v0

    .line 294
    :cond_1b
    if-eqz v13, :cond_16

    .line 296
    sget-object v0, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 298
    invoke-virtual {v0}, Landroidx/compose/material/l0;->c()Landroidx/compose/foundation/layout/g8;

    .line 301
    move-result-object v0

    .line 302
    move-object/from16 v16, v0

    .line 304
    move-object/from16 v19, v5

    .line 306
    move-wide v13, v8

    .line 307
    move v15, v12

    .line 308
    move-wide v11, v6

    .line 309
    :goto_10
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 312
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 315
    move-result v0

    .line 316
    if-eqz v0, :cond_1c

    .line 318
    const/4 v0, -0x1

    .line 319
    const-string v2, "androidx.compose.material.TopAppBar (AppBar.kt:221)"

    .line 321
    const v4, 0x28d0de81

    .line 324
    invoke-static {v4, v3, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 327
    :cond_1c
    invoke-static {}, Landroidx/compose/ui/graphics/w4;->a()Landroidx/compose/ui/graphics/j5;

    .line 330
    move-result-object v17

    .line 331
    shr-int/lit8 v0, v3, 0x6

    .line 333
    and-int/lit8 v2, v0, 0xe

    .line 335
    or-int/lit16 v2, v2, 0x6000

    .line 337
    and-int/lit8 v4, v0, 0x70

    .line 339
    or-int/2addr v2, v4

    .line 340
    and-int/lit16 v4, v0, 0x380

    .line 342
    or-int/2addr v2, v4

    .line 343
    and-int/lit16 v0, v0, 0x1c00

    .line 345
    or-int/2addr v0, v2

    .line 346
    shl-int/lit8 v2, v3, 0xf

    .line 348
    const/high16 v4, 0x70000

    .line 350
    and-int/2addr v4, v2

    .line 351
    or-int/2addr v0, v4

    .line 352
    const/high16 v4, 0x380000

    .line 354
    and-int/2addr v2, v4

    .line 355
    or-int/2addr v0, v2

    .line 356
    shl-int/lit8 v2, v3, 0x3

    .line 358
    const/high16 v3, 0x1c00000

    .line 360
    and-int/2addr v2, v3

    .line 361
    or-int v22, v0, v2

    .line 363
    const/16 v23, 0x0

    .line 365
    move-object/from16 v18, p0

    .line 367
    move-object/from16 v20, p8

    .line 369
    move-object/from16 v21, v1

    .line 371
    invoke-static/range {v11 .. v23}, Landroidx/compose/material/y0;->m(JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/ui/graphics/j5;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 374
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 377
    move-result v0

    .line 378
    if-eqz v0, :cond_1d

    .line 380
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 383
    :cond_1d
    move-wide v3, v11

    .line 384
    move-wide v5, v13

    .line 385
    move v7, v15

    .line 386
    move-object/from16 v8, v16

    .line 388
    move-object/from16 v2, v19

    .line 390
    goto :goto_11

    .line 391
    :cond_1e
    move-object/from16 v21, v1

    .line 393
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->E()V

    .line 396
    move-object v2, v5

    .line 397
    move-wide v3, v6

    .line 398
    move-wide v5, v8

    .line 399
    move v7, v12

    .line 400
    move-object v8, v14

    .line 401
    :goto_11
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 404
    move-result-object v12

    .line 405
    if-eqz v12, :cond_1f

    .line 407
    new-instance v0, Landroidx/compose/material/v0;

    .line 409
    move-object/from16 v1, p0

    .line 411
    move-object/from16 v9, p8

    .line 413
    move/from16 v11, p11

    .line 415
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material/v0;-><init>(Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;II)V

    .line 418
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 420
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 423
    :cond_1f
    return-void
.end method

.method public static final x(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/h0;II)V
    .locals 24
    .param p0    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1ee2
        key = -0x14ddd55e
        startOffset = 0x1cb5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]"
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
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/f9;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;JJF",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v10, p10

    .line 3
    const v0, -0x14ddd55e

    .line 6
    move-object/from16 v1, p9

    .line 8
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 11
    move-result-object v1

    .line 12
    and-int/lit8 v2, v10, 0x6

    .line 14
    move-object/from16 v11, p0

    .line 16
    if-nez v2, :cond_1

    .line 18
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 21
    move-result v2

    .line 22
    if-eqz v2, :cond_0

    .line 24
    const/4 v2, 0x4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const/4 v2, 0x2

    .line 27
    :goto_0
    or-int/2addr v2, v10

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    move v2, v10

    .line 30
    :goto_1
    and-int/lit8 v3, p11, 0x2

    .line 32
    if-eqz v3, :cond_3

    .line 34
    or-int/lit8 v2, v2, 0x30

    .line 36
    :cond_2
    move-object/from16 v4, p1

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v4, v10, 0x30

    .line 41
    if-nez v4, :cond_2

    .line 43
    move-object/from16 v4, p1

    .line 45
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 48
    move-result v5

    .line 49
    if-eqz v5, :cond_4

    .line 51
    const/16 v5, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v5, 0x10

    .line 56
    :goto_2
    or-int/2addr v2, v5

    .line 57
    :goto_3
    and-int/lit8 v5, p11, 0x4

    .line 59
    if-eqz v5, :cond_6

    .line 61
    or-int/lit16 v2, v2, 0x180

    .line 63
    :cond_5
    move-object/from16 v6, p2

    .line 65
    goto :goto_5

    .line 66
    :cond_6
    and-int/lit16 v6, v10, 0x180

    .line 68
    if-nez v6, :cond_5

    .line 70
    move-object/from16 v6, p2

    .line 72
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 75
    move-result v7

    .line 76
    if-eqz v7, :cond_7

    .line 78
    const/16 v7, 0x100

    .line 80
    goto :goto_4

    .line 81
    :cond_7
    const/16 v7, 0x80

    .line 83
    :goto_4
    or-int/2addr v2, v7

    .line 84
    :goto_5
    and-int/lit8 v7, p11, 0x8

    .line 86
    if-eqz v7, :cond_9

    .line 88
    or-int/lit16 v2, v2, 0xc00

    .line 90
    :cond_8
    move-object/from16 v8, p3

    .line 92
    goto :goto_7

    .line 93
    :cond_9
    and-int/lit16 v8, v10, 0xc00

    .line 95
    if-nez v8, :cond_8

    .line 97
    move-object/from16 v8, p3

    .line 99
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 102
    move-result v9

    .line 103
    if-eqz v9, :cond_a

    .line 105
    const/16 v9, 0x800

    .line 107
    goto :goto_6

    .line 108
    :cond_a
    const/16 v9, 0x400

    .line 110
    :goto_6
    or-int/2addr v2, v9

    .line 111
    :goto_7
    and-int/lit16 v9, v10, 0x6000

    .line 113
    if-nez v9, :cond_c

    .line 115
    and-int/lit8 v9, p11, 0x10

    .line 117
    move-wide/from16 v12, p4

    .line 119
    if-nez v9, :cond_b

    .line 121
    invoke-interface {v1, v12, v13}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 124
    move-result v9

    .line 125
    if-eqz v9, :cond_b

    .line 127
    const/16 v9, 0x4000

    .line 129
    goto :goto_8

    .line 130
    :cond_b
    const/16 v9, 0x2000

    .line 132
    :goto_8
    or-int/2addr v2, v9

    .line 133
    goto :goto_9

    .line 134
    :cond_c
    move-wide/from16 v12, p4

    .line 136
    :goto_9
    const/high16 v9, 0x30000

    .line 138
    and-int/2addr v9, v10

    .line 139
    if-nez v9, :cond_e

    .line 141
    and-int/lit8 v9, p11, 0x20

    .line 143
    move-wide/from16 v14, p6

    .line 145
    if-nez v9, :cond_d

    .line 147
    invoke-interface {v1, v14, v15}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 150
    move-result v9

    .line 151
    if-eqz v9, :cond_d

    .line 153
    const/high16 v9, 0x20000

    .line 155
    goto :goto_a

    .line 156
    :cond_d
    const/high16 v9, 0x10000

    .line 158
    :goto_a
    or-int/2addr v2, v9

    .line 159
    goto :goto_b

    .line 160
    :cond_e
    move-wide/from16 v14, p6

    .line 162
    :goto_b
    and-int/lit8 v9, p11, 0x40

    .line 164
    const/high16 v16, 0x180000

    .line 166
    if-eqz v9, :cond_f

    .line 168
    or-int v2, v2, v16

    .line 170
    move/from16 v0, p8

    .line 172
    goto :goto_d

    .line 173
    :cond_f
    and-int v16, v10, v16

    .line 175
    move/from16 v0, p8

    .line 177
    if-nez v16, :cond_11

    .line 179
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 182
    move-result v17

    .line 183
    if-eqz v17, :cond_10

    .line 185
    const/high16 v17, 0x100000

    .line 187
    goto :goto_c

    .line 188
    :cond_10
    const/high16 v17, 0x80000

    .line 190
    :goto_c
    or-int v2, v2, v17

    .line 192
    :cond_11
    :goto_d
    const v17, 0x92493

    .line 195
    and-int v0, v2, v17

    .line 197
    move/from16 p9, v2

    .line 199
    const v2, 0x92492

    .line 202
    if-eq v0, v2, :cond_12

    .line 204
    const/4 v0, 0x1

    .line 205
    goto :goto_e

    .line 206
    :cond_12
    const/4 v0, 0x0

    .line 207
    :goto_e
    and-int/lit8 v2, p9, 0x1

    .line 209
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_1e

    .line 215
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 218
    and-int/lit8 v0, v10, 0x1

    .line 220
    const v2, -0x70001

    .line 223
    const v17, -0xe001

    .line 226
    if-eqz v0, :cond_16

    .line 228
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 231
    move-result v0

    .line 232
    if-eqz v0, :cond_13

    .line 234
    goto :goto_11

    .line 235
    :cond_13
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 238
    and-int/lit8 v0, p11, 0x10

    .line 240
    if-eqz v0, :cond_14

    .line 242
    and-int v0, p9, v17

    .line 244
    goto :goto_f

    .line 245
    :cond_14
    move/from16 v0, p9

    .line 247
    :goto_f
    and-int/lit8 v3, p11, 0x20

    .line 249
    if-eqz v3, :cond_15

    .line 251
    and-int/2addr v0, v2

    .line 252
    :cond_15
    move/from16 v20, p8

    .line 254
    :goto_10
    move-wide/from16 v16, v12

    .line 256
    move-wide/from16 v18, v14

    .line 258
    const v2, -0x14ddd55e

    .line 261
    move-object v13, v4

    .line 262
    move-object v14, v6

    .line 263
    move-object v15, v8

    .line 264
    goto :goto_13

    .line 265
    :cond_16
    :goto_11
    if-eqz v3, :cond_17

    .line 267
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 269
    move-object v4, v0

    .line 270
    :cond_17
    if-eqz v5, :cond_18

    .line 272
    const/4 v0, 0x0

    .line 273
    move-object v6, v0

    .line 274
    :cond_18
    if-eqz v7, :cond_19

    .line 276
    sget-object v0, Landroidx/compose/material/f6;->a:Landroidx/compose/material/f6;

    .line 278
    invoke-virtual {v0}, Landroidx/compose/material/f6;->c()Lkotlin/jvm/functions/Function3;

    .line 281
    move-result-object v0

    .line 282
    move-object v8, v0

    .line 283
    :cond_19
    and-int/lit8 v0, p11, 0x10

    .line 285
    if-eqz v0, :cond_1a

    .line 287
    sget-object v0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 289
    const/4 v3, 0x6

    .line 290
    invoke-virtual {v0, v1, v3}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 293
    move-result-object v0

    .line 294
    invoke-static {v0}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 297
    move-result-wide v12

    .line 298
    and-int v0, p9, v17

    .line 300
    goto :goto_12

    .line 301
    :cond_1a
    move/from16 v0, p9

    .line 303
    :goto_12
    and-int/lit8 v3, p11, 0x20

    .line 305
    if-eqz v3, :cond_1b

    .line 307
    shr-int/lit8 v3, v0, 0xc

    .line 309
    and-int/lit8 v3, v3, 0xe

    .line 311
    invoke-static {v12, v13, v1, v3}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 314
    move-result-wide v14

    .line 315
    and-int/2addr v0, v2

    .line 316
    :cond_1b
    if-eqz v9, :cond_15

    .line 318
    sget-object v2, Landroidx/compose/material/l0;->a:Landroidx/compose/material/l0;

    .line 320
    invoke-virtual {v2}, Landroidx/compose/material/l0;->d()F

    .line 323
    move-result v2

    .line 324
    move/from16 v20, v2

    .line 326
    goto :goto_10

    .line 327
    :goto_13
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 330
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 333
    move-result v3

    .line 334
    if-eqz v3, :cond_1c

    .line 336
    const/4 v3, -0x1

    .line 337
    const-string v4, "androidx.compose.material.TopAppBar (AppBar.kt:168)"

    .line 339
    invoke-static {v2, v0, v3, v4}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 342
    :cond_1c
    sget-object v12, Landroidx/compose/material/y0;->g:Landroidx/compose/foundation/layout/qa;

    .line 344
    and-int/lit8 v2, v0, 0xe

    .line 346
    or-int/lit8 v2, v2, 0x30

    .line 348
    shl-int/lit8 v0, v0, 0x3

    .line 350
    and-int/lit16 v3, v0, 0x380

    .line 352
    or-int/2addr v2, v3

    .line 353
    and-int/lit16 v3, v0, 0x1c00

    .line 355
    or-int/2addr v2, v3

    .line 356
    const v3, 0xe000

    .line 359
    and-int/2addr v3, v0

    .line 360
    or-int/2addr v2, v3

    .line 361
    const/high16 v3, 0x70000

    .line 363
    and-int/2addr v3, v0

    .line 364
    or-int/2addr v2, v3

    .line 365
    const/high16 v3, 0x380000

    .line 367
    and-int/2addr v3, v0

    .line 368
    or-int/2addr v2, v3

    .line 369
    const/high16 v3, 0x1c00000

    .line 371
    and-int/2addr v0, v3

    .line 372
    or-int v22, v2, v0

    .line 374
    const/16 v23, 0x0

    .line 376
    move-object/from16 v21, v1

    .line 378
    invoke-static/range {v11 .. v23}, Landroidx/compose/material/y0;->v(Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/layout/qa;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFLandroidx/compose/runtime/h0;II)V

    .line 381
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 384
    move-result v0

    .line 385
    if-eqz v0, :cond_1d

    .line 387
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 390
    :cond_1d
    move-object v2, v13

    .line 391
    move-object v3, v14

    .line 392
    move-object v4, v15

    .line 393
    move-wide/from16 v5, v16

    .line 395
    move-wide/from16 v7, v18

    .line 397
    move/from16 v9, v20

    .line 399
    goto :goto_14

    .line 400
    :cond_1e
    move-object/from16 v21, v1

    .line 402
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->E()V

    .line 405
    move/from16 v9, p8

    .line 407
    move-object v2, v4

    .line 408
    move-object v3, v6

    .line 409
    move-object v4, v8

    .line 410
    move-wide v5, v12

    .line 411
    move-wide v7, v14

    .line 412
    :goto_14
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 415
    move-result-object v12

    .line 416
    if-eqz v12, :cond_1f

    .line 418
    new-instance v0, Landroidx/compose/material/m0;

    .line 420
    move-object/from16 v1, p0

    .line 422
    move/from16 v11, p11

    .line 424
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material/m0;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;JJFII)V

    .line 427
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 429
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 432
    :cond_1f
    return-void
.end method

.method private static final y(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v11}, Landroidx/compose/material/y0;->u(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final z(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/f9;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1662
        key = -0x7864bd32
        startOffset = 0x123b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    and-int/lit8 v1, p5, 0x6

    .line 5
    move-object/from16 v2, p3

    .line 7
    if-nez v1, :cond_1

    .line 9
    invoke-interface {v0, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    const/4 v1, 0x4

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v1, 0x2

    .line 18
    :goto_0
    or-int v1, p5, v1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    move/from16 v1, p5

    .line 23
    :goto_1
    and-int/lit8 v3, v1, 0x13

    .line 25
    const/4 v8, 0x1

    .line 26
    const/16 v4, 0x12

    .line 28
    const/4 v9, 0x0

    .line 29
    if-eq v3, v4, :cond_2

    .line 31
    move v3, v8

    .line 32
    goto :goto_2

    .line 33
    :cond_2
    move v3, v9

    .line 34
    :goto_2
    and-int/lit8 v4, v1, 0x1

    .line 36
    invoke-interface {v0, v3, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_d

    .line 42
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_3

    .line 48
    const-string v3, "androidx.compose.material.TopAppBar.<anonymous> (AppBar.kt:102)"

    .line 50
    const v4, -0x7864bd32

    .line 53
    const/4 v5, -0x1

    .line 54
    invoke-static {v4, v1, v5, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 57
    :cond_3
    const/4 v1, 0x0

    .line 58
    const/4 v10, 0x6

    .line 59
    const/16 v11, 0x30

    .line 61
    if-nez p0, :cond_4

    .line 63
    const p0, -0x531c43e1

    .line 66
    invoke-interface {v0, p0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 69
    sget-object p0, Landroidx/compose/material/y0;->c:Landroidx/compose/ui/g0;

    .line 71
    invoke-static {p0, v0, v10}, Landroidx/compose/foundation/layout/x9;->a(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)V

    .line 74
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 77
    goto/16 :goto_4

    .line 79
    :cond_4
    const v3, -0x531b4386

    .line 82
    invoke-interface {v0, v3}, Landroidx/compose/runtime/h0;->N(I)V

    .line 85
    sget-object v3, Landroidx/compose/material/y0;->d:Landroidx/compose/ui/g0;

    .line 87
    sget-object v4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 89
    invoke-virtual {v4}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 92
    move-result-object v4

    .line 93
    sget-object v5, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 95
    invoke-virtual {v5}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 98
    move-result-object v5

    .line 99
    invoke-static {v5, v4, v0, v11}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 102
    move-result-object v4

    .line 103
    invoke-static {v0, v9}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 106
    move-result v5

    .line 107
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 110
    move-result-object v6

    .line 111
    invoke-static {v0, v3}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 114
    move-result-object v3

    .line 115
    sget-object v7, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 117
    invoke-virtual {v7}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 120
    move-result-object v12

    .line 121
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 124
    move-result-object v13

    .line 125
    if-eqz v13, :cond_c

    .line 127
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->A()V

    .line 130
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->Y()Z

    .line 133
    move-result v13

    .line 134
    if-eqz v13, :cond_5

    .line 136
    invoke-interface {v0, v12}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 139
    goto :goto_3

    .line 140
    :cond_5
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->v()V

    .line 143
    :goto_3
    invoke-static {v7, v0, v4, v0, v6}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 146
    move-result-object v4

    .line 147
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->Y()Z

    .line 150
    move-result v6

    .line 151
    if-nez v6, :cond_6

    .line 153
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 156
    move-result-object v6

    .line 157
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 160
    move-result-object v12

    .line 161
    invoke-static {v6, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 164
    move-result v6

    .line 165
    if-nez v6, :cond_7

    .line 167
    :cond_6
    invoke-static {v5, v0, v5, v4}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 170
    :cond_7
    invoke-virtual {v7}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 173
    move-result-object v4

    .line 174
    invoke-static {v0, v3, v4}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 177
    invoke-static {}, Landroidx/compose/material/c7;->c()Landroidx/compose/runtime/g6;

    .line 180
    move-result-object v3

    .line 181
    sget-object v4, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 183
    invoke-virtual {v4, v0, v10}, Landroidx/compose/material/a7;->c(Landroidx/compose/runtime/h0;I)F

    .line 186
    move-result v4

    .line 187
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 190
    move-result-object v4

    .line 191
    invoke-virtual {v3, v4}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 194
    move-result-object v3

    .line 195
    sget v4, Landroidx/compose/runtime/h6;->i:I

    .line 197
    invoke-static {v3, p0, v0, v4}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 200
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->y()V

    .line 203
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->J()V

    .line 206
    :goto_4
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 208
    const/4 v3, 0x0

    .line 209
    invoke-static {p0, v3, v8, v1}, Landroidx/compose/foundation/layout/u9;->d(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 212
    move-result-object v3

    .line 213
    const/high16 v4, 0x3f800000    # 1.0f

    .line 215
    const/4 v5, 0x0

    .line 216
    const/4 v6, 0x2

    .line 217
    const/4 v7, 0x0

    .line 218
    invoke-static/range {v2 .. v7}, Landroidx/compose/foundation/layout/f9;->q(Landroidx/compose/foundation/layout/f9;Landroidx/compose/ui/g0;FZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 221
    move-result-object p0

    .line 222
    sget-object v2, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 224
    invoke-virtual {v2}, Landroidx/compose/ui/e$a;->q()Landroidx/compose/ui/e$c;

    .line 227
    move-result-object v2

    .line 228
    sget-object v3, Landroidx/compose/foundation/layout/t;->a:Landroidx/compose/foundation/layout/t;

    .line 230
    invoke-virtual {v3}, Landroidx/compose/foundation/layout/t;->w()Landroidx/compose/foundation/layout/t$e;

    .line 233
    move-result-object v3

    .line 234
    invoke-static {v3, v2, v0, v11}, Landroidx/compose/foundation/layout/c9;->e(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/layout/f1;

    .line 237
    move-result-object v2

    .line 238
    invoke-static {v0, v9}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 241
    move-result v3

    .line 242
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 245
    move-result-object v4

    .line 246
    invoke-static {v0, p0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 249
    move-result-object p0

    .line 250
    sget-object v5, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 252
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 255
    move-result-object v6

    .line 256
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 259
    move-result-object v7

    .line 260
    if-eqz v7, :cond_b

    .line 262
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->A()V

    .line 265
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->Y()Z

    .line 268
    move-result v1

    .line 269
    if-eqz v1, :cond_8

    .line 271
    invoke-interface {v0, v6}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 274
    goto :goto_5

    .line 275
    :cond_8
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->v()V

    .line 278
    :goto_5
    invoke-static {v5, v0, v2, v0, v4}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 281
    move-result-object v1

    .line 282
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->Y()Z

    .line 285
    move-result v2

    .line 286
    if-nez v2, :cond_9

    .line 288
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 291
    move-result-object v2

    .line 292
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 295
    move-result-object v4

    .line 296
    invoke-static {v2, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 299
    move-result v2

    .line 300
    if-nez v2, :cond_a

    .line 302
    :cond_9
    invoke-static {v3, v0, v3, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 305
    :cond_a
    invoke-virtual {v5}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 308
    move-result-object v1

    .line 309
    invoke-static {v0, p0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 312
    sget-object p0, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 314
    invoke-virtual {p0, v0, v10}, Landroidx/compose/material/sc;->c(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/rq;

    .line 317
    move-result-object p0

    .line 318
    invoke-virtual {p0}, Landroidx/compose/material/rq;->l()Landroidx/compose/ui/text/v4;

    .line 321
    move-result-object p0

    .line 322
    new-instance v1, Landroidx/compose/material/s0;

    .line 324
    invoke-direct {v1, p1}, Landroidx/compose/material/s0;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 327
    const v2, 0x47f11ae3

    .line 330
    const/16 v3, 0x36

    .line 332
    invoke-static {v2, v8, v1, v0, v3}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 335
    move-result-object v1

    .line 336
    invoke-static {p0, v1, v0, v11}, Landroidx/compose/material/hq;->l(Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 339
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->y()V

    .line 342
    invoke-static {}, Landroidx/compose/material/c7;->c()Landroidx/compose/runtime/g6;

    .line 345
    move-result-object p0

    .line 346
    sget-object v1, Landroidx/compose/material/a7;->a:Landroidx/compose/material/a7;

    .line 348
    invoke-virtual {v1, v0, v10}, Landroidx/compose/material/a7;->d(Landroidx/compose/runtime/h0;I)F

    .line 351
    move-result v1

    .line 352
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 355
    move-result-object v1

    .line 356
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 359
    move-result-object p0

    .line 360
    new-instance v1, Landroidx/compose/material/t0;

    .line 362
    move-object/from16 v2, p2

    .line 364
    invoke-direct {v1, v2}, Landroidx/compose/material/t0;-><init>(Lkotlin/jvm/functions/Function3;)V

    .line 367
    const v2, -0x3d9c0872

    .line 370
    invoke-static {v2, v8, v1, v0, v3}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 373
    move-result-object v1

    .line 374
    sget v2, Landroidx/compose/runtime/h6;->i:I

    .line 376
    or-int/2addr v2, v11

    .line 377
    invoke-static {p0, v1, v0, v2}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 380
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 383
    move-result p0

    .line 384
    if-eqz p0, :cond_e

    .line 386
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 389
    goto :goto_6

    .line 390
    :cond_b
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 393
    throw v1

    .line 394
    :cond_c
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 397
    throw v1

    .line 398
    :cond_d
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 401
    :cond_e
    :goto_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 403
    return-object p0
.end method
