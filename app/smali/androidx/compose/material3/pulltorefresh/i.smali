.class public final Landroidx/compose/material3/pulltorefresh/i;
.super Ljava/lang/Object;
.source "PullToRefresh.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,755:1\n1282#2,6:756\n1282#2,6:762\n70#3:768\n68#3,8:769\n77#3:807\n79#4,6:777\n86#4,3:792\n89#4,2:801\n93#4:806\n347#5,9:783\n356#5,3:803\n4206#6,6:795\n202#7,8:808\n249#7,14:816\n61#8:830\n70#9:831\n22#10:832\n113#11:833\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults\n*L\n462#1:756,6\n472#1:762,6\n458#1:768\n458#1:769,8\n458#1:807\n458#1:777,6\n458#1:792,3\n458#1:801,2\n458#1:806\n458#1:783,9\n458#1:803,3\n458#1:795,6\n463#1:808,8\n463#1:816,14\n482#1:830\n482#1:831\n482#1:832\n417#1:833\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008#\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Jo\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n2\u0008\u0008\u0002\u0010\r\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\n2\u001c\u0010\u0016\u001a\u0018\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011\u00a2\u0006\u0002\u0008\u0014\u00a2\u0006\u0002\u0008\u0015H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018JG\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u000f\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u0019\u001a\u00020\u000e2\u0008\u0008\u0002\u0010\u000b\u001a\u00020\nH\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR \u0010\r\u001a\u00020\u000c8\u0006X\u0087\u0004\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010\u001d\u0012\u0004\u0008 \u0010\u0003\u001a\u0004\u0008\u001e\u0010\u001fR\u0017\u0010#\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\u001d\u001a\u0004\u0008\"\u0010\u001fR\u0017\u0010(\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u0017\u0010+\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008)\u0010%\u001a\u0004\u0008*\u0010\'R\u0017\u0010.\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010%\u001a\u0004\u0008-\u0010\'R\u0017\u00100\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010%\u001a\u0004\u0008/\u0010\'R\u001a\u0010\u000f\u001a\u00020\u000e8GX\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u00083\u0010\u0003\u001a\u0004\u00081\u00102R\u0011\u00105\u001a\u00020\u000e8G\u00a2\u0006\u0006\u001a\u0004\u00084\u00102R\u0011\u00107\u001a\u00020\u000e8G\u00a2\u0006\u0006\u001a\u0004\u00086\u00102\u00a8\u00068"
    }
    d2 = {
        "Landroidx/compose/material3/pulltorefresh/i;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material3/pulltorefresh/s;",
        "state",
        "",
        "isRefreshing",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/unit/i;",
        "maxDistance",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "elevation",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/h0;",
        "",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "content",
        "h",
        "(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "color",
        "g",
        "(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFLandroidx/compose/runtime/h0;II)V",
        "b",
        "Landroidx/compose/ui/graphics/j5;",
        "x",
        "()Landroidx/compose/ui/graphics/j5;",
        "y",
        "c",
        "u",
        "indicatorShape",
        "d",
        "F",
        "w",
        "()F",
        "PositionalThreshold",
        "e",
        "t",
        "IndicatorMaxDistance",
        "f",
        "q",
        "Elevation",
        "v",
        "LoadingIndicatorElevation",
        "o",
        "(Landroidx/compose/runtime/h0;I)J",
        "p",
        "s",
        "indicatorContainerColor",
        "r",
        "indicatorColor",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 9 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 10 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 11 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,755:1\n1282#2,6:756\n1282#2,6:762\n70#3:768\n68#3,8:769\n77#3:807\n79#4,6:777\n86#4,3:792\n89#4,2:801\n93#4:806\n347#5,9:783\n356#5,3:803\n4206#6,6:795\n202#7,8:808\n249#7,14:816\n61#8:830\n70#9:831\n22#10:832\n113#11:833\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshDefaults\n*L\n462#1:756,6\n472#1:762,6\n458#1:768\n458#1:769,8\n458#1:807\n458#1:777,6\n458#1:792,3\n458#1:801,2\n458#1:806\n458#1:783,9\n458#1:803,3\n458#1:795,6\n463#1:808,8\n463#1:816,14\n482#1:830\n482#1:831\n482#1:832\n417#1:833\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/compose/material3/pulltorefresh/i;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/ui/graphics/j5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:F

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field public static final h:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/pulltorefresh/i;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/pulltorefresh/i;->a:Landroidx/compose/material3/pulltorefresh/i;

    .line 8
    invoke-static {}, Landroidx/compose/foundation/shape/o;->k()Landroidx/compose/foundation/shape/n;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/compose/material3/pulltorefresh/i;->b:Landroidx/compose/ui/graphics/j5;

    .line 14
    invoke-static {}, Landroidx/compose/foundation/shape/o;->k()Landroidx/compose/foundation/shape/n;

    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Landroidx/compose/material3/pulltorefresh/i;->c:Landroidx/compose/ui/graphics/j5;

    .line 20
    const/16 v0, 0x50

    .line 22
    int-to-float v0, v0

    .line 23
    sput v0, Landroidx/compose/material3/pulltorefresh/i;->d:F

    .line 25
    sput v0, Landroidx/compose/material3/pulltorefresh/i;->e:F

    .line 27
    sget-object v0, Lc0/e0;->a:Lc0/e0;

    .line 29
    invoke-virtual {v0}, Lc0/e0;->c()F

    .line 32
    move-result v1

    .line 33
    sput v1, Landroidx/compose/material3/pulltorefresh/i;->f:F

    .line 35
    invoke-virtual {v0}, Lc0/e0;->a()F

    .line 38
    move-result v0

    .line 39
    sput v0, Landroidx/compose/material3/pulltorefresh/i;->g:F

    .line 41
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material3/pulltorefresh/i;->m(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material3/pulltorefresh/i;->j(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/pulltorefresh/i;->i(Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/layout/t2;Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material3/pulltorefresh/i;->k(Landroidx/compose/ui/layout/t2;Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/pulltorefresh/i;->l(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/pulltorefresh/i;->n(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final i(Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/g2;->b:Landroidx/compose/ui/graphics/g2$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/graphics/g2;->b()I

    .line 9
    move-result v6

    .line 10
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 13
    move-result-object v7

    .line 14
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 17
    move-result-wide v8

    .line 18
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 21
    move-result-object v0

    .line 22
    invoke-interface {v0}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 25
    :try_start_0
    invoke-interface {v7}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 28
    move-result-object v1

    .line 29
    const v4, 0x7f7fffff    # Float.MAX_VALUE

    .line 32
    const v5, 0x7f7fffff    # Float.MAX_VALUE

    .line 35
    const v2, -0x800001

    .line 38
    const/4 v3, 0x0

    .line 39
    invoke-interface/range {v1 .. v6}, Landroidx/compose/ui/graphics/drawscope/j;->b(FFFFI)V

    .line 42
    invoke-interface {p0}, Landroidx/compose/ui/graphics/drawscope/c;->d6()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    invoke-static {v7, v8, v9}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 48
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 50
    return-object p0

    .line 51
    :catchall_0
    move-exception v0

    .line 52
    move-object p0, v0

    .line 53
    invoke-static {v7, v8, v9}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 56
    throw p0
.end method

.method private static final j(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 11

    .prologue
    .line 1
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/ui/unit/c;->x()J

    .line 4
    move-result-wide v0

    .line 5
    move-object/from16 v2, p6

    .line 7
    invoke-interface {v2, v0, v1}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 10
    move-result-object v3

    .line 11
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 14
    move-result v0

    .line 15
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 18
    move-result v1

    .line 19
    new-instance v8, Landroidx/compose/material3/pulltorefresh/g;

    .line 21
    move-object v4, p0

    .line 22
    move v5, p1

    .line 23
    move v6, p2

    .line 24
    move v7, p3

    .line 25
    move-object v2, v8

    .line 26
    move-object v8, p4

    .line 27
    invoke-direct/range {v2 .. v8}, Landroidx/compose/material3/pulltorefresh/g;-><init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;)V

    .line 30
    move-object v8, v2

    .line 31
    const/4 v10, 0x0

    .line 32
    const/4 v7, 0x0

    .line 33
    const/4 v9, 0x4

    .line 34
    move-object/from16 v4, p5

    .line 36
    move v5, v0

    .line 37
    move v6, v1

    .line 38
    invoke-static/range {v4 .. v10}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 41
    move-result-object p0

    .line 42
    return-object p0
.end method

.method private static final k(Landroidx/compose/ui/layout/t2;Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/pulltorefresh/c;

    .line 3
    move-object v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/pulltorefresh/c;-><init>(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;)V

    .line 11
    const/4 v6, 0x4

    .line 12
    const/4 v7, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    const/4 v4, 0x0

    .line 16
    move-object v1, p0

    .line 17
    move-object v5, v0

    .line 18
    move-object v0, p6

    .line 19
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/layout/t2$a;->F0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V

    .line 22
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 24
    return-object p0
.end method

.method private static final l(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;
    .locals 7

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material3/pulltorefresh/s;->a()F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 8
    const/4 v2, 0x1

    .line 9
    if-gtz v0, :cond_1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 p1, 0x0

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    :goto_0
    move p1, v2

    .line 17
    :goto_1
    invoke-interface {p0}, Landroidx/compose/material3/pulltorefresh/s;->a()F

    .line 20
    move-result p0

    .line 21
    invoke-interface {p5, p2}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 24
    move-result p2

    .line 25
    int-to-float p2, p2

    .line 26
    mul-float/2addr p0, p2

    .line 27
    invoke-interface {p5}, Landroidx/compose/ui/graphics/j3;->e()J

    .line 30
    move-result-wide v3

    .line 31
    const-wide v5, 0xffffffffL

    .line 36
    and-long/2addr v3, v5

    .line 37
    long-to-int p2, v3

    .line 38
    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 41
    move-result p2

    .line 42
    sub-float/2addr p0, p2

    .line 43
    invoke-interface {p5, p0}, Landroidx/compose/ui/graphics/j3;->n(F)V

    .line 46
    if-eqz p1, :cond_2

    .line 48
    invoke-interface {p5, p3}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 51
    move-result v1

    .line 52
    :cond_2
    invoke-interface {p5, v1}, Landroidx/compose/ui/graphics/j3;->U(F)V

    .line 55
    invoke-interface {p5, p4}, Landroidx/compose/ui/graphics/j3;->Y4(Landroidx/compose/ui/graphics/j5;)V

    .line 58
    invoke-interface {p5, v2}, Landroidx/compose/ui/graphics/j3;->Q(Z)V

    .line 61
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 63
    return-object p0
.end method

.method private static final m(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-object/from16 v4, p3

    .line 13
    move/from16 v5, p4

    .line 15
    move-object/from16 v6, p5

    .line 17
    move-wide/from16 v7, p6

    .line 19
    move/from16 v9, p8

    .line 21
    move-object/from16 v10, p9

    .line 23
    move/from16 v13, p11

    .line 25
    move-object/from16 v11, p12

    .line 27
    invoke-virtual/range {v1 .. v13}, Landroidx/compose/material3/pulltorefresh/i;->h(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 30
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 32
    return-object p0
.end method

.method private static final n(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v3, p2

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
    invoke-virtual/range {v1 .. v12}, Landroidx/compose/material3/pulltorefresh/i;->g(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFLandroidx/compose/runtime/h0;II)V

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method

.method public static synthetic p()V
    .locals 0
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use indicatorContainerColor instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "indicatorContainerColor"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static synthetic y()V
    .locals 0
    .annotation build Landroidx/compose/material3/af;
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use indicatorShape instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "indicatorShape"
            imports = {}
        .end subannotation
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public final g(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFLandroidx/compose/runtime/h0;II)V
    .locals 17
    .param p1    # Landroidx/compose/material3/pulltorefresh/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p2

    .line 7
    move/from16 v13, p10

    .line 9
    const v3, -0x402fbc70

    .line 12
    move-object/from16 v4, p9

    .line 14
    invoke-interface {v4, v3}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 17
    move-result-object v10

    .line 18
    and-int/lit8 v4, p11, 0x1

    .line 20
    if-eqz v4, :cond_0

    .line 22
    or-int/lit8 v4, v13, 0x6

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    and-int/lit8 v4, v13, 0x6

    .line 27
    if-nez v4, :cond_2

    .line 29
    invoke-interface {v10, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_1

    .line 35
    const/4 v4, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v4, 0x2

    .line 38
    :goto_0
    or-int/2addr v4, v13

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v4, v13

    .line 41
    :goto_1
    and-int/lit8 v5, p11, 0x2

    .line 43
    if-eqz v5, :cond_3

    .line 45
    or-int/lit8 v4, v4, 0x30

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v5, v13, 0x30

    .line 50
    if-nez v5, :cond_5

    .line 52
    invoke-interface {v10, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 55
    move-result v5

    .line 56
    if-eqz v5, :cond_4

    .line 58
    const/16 v5, 0x20

    .line 60
    goto :goto_2

    .line 61
    :cond_4
    const/16 v5, 0x10

    .line 63
    :goto_2
    or-int/2addr v4, v5

    .line 64
    :cond_5
    :goto_3
    and-int/lit8 v5, p11, 0x4

    .line 66
    if-eqz v5, :cond_7

    .line 68
    or-int/lit16 v4, v4, 0x180

    .line 70
    :cond_6
    move-object/from16 v6, p3

    .line 72
    goto :goto_5

    .line 73
    :cond_7
    and-int/lit16 v6, v13, 0x180

    .line 75
    if-nez v6, :cond_6

    .line 77
    move-object/from16 v6, p3

    .line 79
    invoke-interface {v10, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 82
    move-result v7

    .line 83
    if-eqz v7, :cond_8

    .line 85
    const/16 v7, 0x100

    .line 87
    goto :goto_4

    .line 88
    :cond_8
    const/16 v7, 0x80

    .line 90
    :goto_4
    or-int/2addr v4, v7

    .line 91
    :goto_5
    and-int/lit16 v7, v13, 0xc00

    .line 93
    if-nez v7, :cond_b

    .line 95
    and-int/lit8 v7, p11, 0x8

    .line 97
    if-nez v7, :cond_9

    .line 99
    move-wide/from16 v7, p4

    .line 101
    invoke-interface {v10, v7, v8}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 104
    move-result v9

    .line 105
    if-eqz v9, :cond_a

    .line 107
    const/16 v9, 0x800

    .line 109
    goto :goto_6

    .line 110
    :cond_9
    move-wide/from16 v7, p4

    .line 112
    :cond_a
    const/16 v9, 0x400

    .line 114
    :goto_6
    or-int/2addr v4, v9

    .line 115
    goto :goto_7

    .line 116
    :cond_b
    move-wide/from16 v7, p4

    .line 118
    :goto_7
    and-int/lit16 v9, v13, 0x6000

    .line 120
    if-nez v9, :cond_d

    .line 122
    and-int/lit8 v9, p11, 0x10

    .line 124
    move-wide/from16 v11, p6

    .line 126
    if-nez v9, :cond_c

    .line 128
    invoke-interface {v10, v11, v12}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 131
    move-result v9

    .line 132
    if-eqz v9, :cond_c

    .line 134
    const/16 v9, 0x4000

    .line 136
    goto :goto_8

    .line 137
    :cond_c
    const/16 v9, 0x2000

    .line 139
    :goto_8
    or-int/2addr v4, v9

    .line 140
    goto :goto_9

    .line 141
    :cond_d
    move-wide/from16 v11, p6

    .line 143
    :goto_9
    const/high16 v9, 0x30000

    .line 145
    and-int/2addr v9, v13

    .line 146
    if-nez v9, :cond_10

    .line 148
    and-int/lit8 v9, p11, 0x20

    .line 150
    if-nez v9, :cond_e

    .line 152
    move/from16 v9, p8

    .line 154
    invoke-interface {v10, v9}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 157
    move-result v14

    .line 158
    if-eqz v14, :cond_f

    .line 160
    const/high16 v14, 0x20000

    .line 162
    goto :goto_a

    .line 163
    :cond_e
    move/from16 v9, p8

    .line 165
    :cond_f
    const/high16 v14, 0x10000

    .line 167
    :goto_a
    or-int/2addr v4, v14

    .line 168
    goto :goto_b

    .line 169
    :cond_10
    move/from16 v9, p8

    .line 171
    :goto_b
    and-int/lit8 v14, p11, 0x40

    .line 173
    const/high16 v15, 0x180000

    .line 175
    if-eqz v14, :cond_11

    .line 177
    or-int/2addr v4, v15

    .line 178
    goto :goto_d

    .line 179
    :cond_11
    and-int v14, v13, v15

    .line 181
    if-nez v14, :cond_13

    .line 183
    invoke-interface {v10, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 186
    move-result v14

    .line 187
    if-eqz v14, :cond_12

    .line 189
    const/high16 v14, 0x100000

    .line 191
    goto :goto_c

    .line 192
    :cond_12
    const/high16 v14, 0x80000

    .line 194
    :goto_c
    or-int/2addr v4, v14

    .line 195
    :cond_13
    :goto_d
    const v14, 0x92493

    .line 198
    and-int/2addr v14, v4

    .line 199
    const v15, 0x92492

    .line 202
    const/4 v3, 0x1

    .line 203
    if-eq v14, v15, :cond_14

    .line 205
    move v14, v3

    .line 206
    goto :goto_e

    .line 207
    :cond_14
    const/4 v14, 0x0

    .line 208
    :goto_e
    and-int/lit8 v15, v4, 0x1

    .line 210
    invoke-interface {v10, v14, v15}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 213
    move-result v14

    .line 214
    if-eqz v14, :cond_20

    .line 216
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->u0()V

    .line 219
    and-int/lit8 v14, v13, 0x1

    .line 221
    const v15, -0x70001

    .line 224
    const v16, -0xe001

    .line 227
    if-eqz v14, :cond_19

    .line 229
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->H()Z

    .line 232
    move-result v14

    .line 233
    if-eqz v14, :cond_15

    .line 235
    goto :goto_f

    .line 236
    :cond_15
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 239
    and-int/lit8 v5, p11, 0x8

    .line 241
    if-eqz v5, :cond_16

    .line 243
    and-int/lit16 v4, v4, -0x1c01

    .line 245
    :cond_16
    and-int/lit8 v5, p11, 0x10

    .line 247
    if-eqz v5, :cond_17

    .line 249
    and-int v4, v4, v16

    .line 251
    :cond_17
    and-int/lit8 v5, p11, 0x20

    .line 253
    if-eqz v5, :cond_18

    .line 255
    and-int/2addr v4, v15

    .line 256
    :cond_18
    move-object v5, v6

    .line 257
    move-wide v6, v7

    .line 258
    move-wide v14, v11

    .line 259
    move v8, v4

    .line 260
    move v4, v9

    .line 261
    goto :goto_13

    .line 262
    :cond_19
    :goto_f
    if-eqz v5, :cond_1a

    .line 264
    sget-object v5, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 266
    goto :goto_10

    .line 267
    :cond_1a
    move-object v5, v6

    .line 268
    :goto_10
    and-int/lit8 v6, p11, 0x8

    .line 270
    if-eqz v6, :cond_1b

    .line 272
    shr-int/lit8 v6, v4, 0x12

    .line 274
    and-int/lit8 v6, v6, 0xe

    .line 276
    invoke-virtual {v0, v10, v6}, Landroidx/compose/material3/pulltorefresh/i;->s(Landroidx/compose/runtime/h0;I)J

    .line 279
    move-result-wide v6

    .line 280
    and-int/lit16 v4, v4, -0x1c01

    .line 282
    goto :goto_11

    .line 283
    :cond_1b
    move-wide v6, v7

    .line 284
    :goto_11
    and-int/lit8 v8, p11, 0x10

    .line 286
    if-eqz v8, :cond_1c

    .line 288
    shr-int/lit8 v8, v4, 0x12

    .line 290
    and-int/lit8 v8, v8, 0xe

    .line 292
    invoke-virtual {v0, v10, v8}, Landroidx/compose/material3/pulltorefresh/i;->r(Landroidx/compose/runtime/h0;I)J

    .line 295
    move-result-wide v11

    .line 296
    and-int v4, v4, v16

    .line 298
    :cond_1c
    and-int/lit8 v8, p11, 0x20

    .line 300
    if-eqz v8, :cond_1d

    .line 302
    sget v8, Landroidx/compose/material3/pulltorefresh/i;->e:F

    .line 304
    and-int/2addr v4, v15

    .line 305
    move v14, v8

    .line 306
    move v8, v4

    .line 307
    move v4, v14

    .line 308
    :goto_12
    move-wide v14, v11

    .line 309
    goto :goto_13

    .line 310
    :cond_1d
    move v8, v4

    .line 311
    move v4, v9

    .line 312
    goto :goto_12

    .line 313
    :goto_13
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->i0()V

    .line 316
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 319
    move-result v9

    .line 320
    if-eqz v9, :cond_1e

    .line 322
    const/4 v9, -0x1

    .line 323
    const-string v11, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.Indicator (PullToRefresh.kt:515)"

    .line 325
    const v12, -0x402fbc70

    .line 328
    invoke-static {v12, v8, v9, v11}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 331
    :cond_1e
    new-instance v9, Landroidx/compose/material3/pulltorefresh/i$a;

    .line 333
    invoke-direct {v9, v2, v14, v15, v1}, Landroidx/compose/material3/pulltorefresh/i$a;-><init>(ZJLandroidx/compose/material3/pulltorefresh/s;)V

    .line 336
    const/16 v11, 0x36

    .line 338
    const v12, 0x11c6ab49

    .line 341
    invoke-static {v12, v3, v9, v10, v11}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 344
    move-result-object v9

    .line 345
    and-int/lit8 v3, v8, 0xe

    .line 347
    const/high16 v11, 0xc00000

    .line 349
    or-int/2addr v3, v11

    .line 350
    and-int/lit8 v11, v8, 0x70

    .line 352
    or-int/2addr v3, v11

    .line 353
    and-int/lit16 v11, v8, 0x380

    .line 355
    or-int/2addr v3, v11

    .line 356
    shr-int/lit8 v11, v8, 0x6

    .line 358
    and-int/lit16 v11, v11, 0x1c00

    .line 360
    or-int/2addr v3, v11

    .line 361
    shl-int/lit8 v8, v8, 0x6

    .line 363
    const/high16 v11, 0x70000

    .line 365
    and-int/2addr v11, v8

    .line 366
    or-int/2addr v3, v11

    .line 367
    const/high16 v11, 0xe000000

    .line 369
    and-int/2addr v8, v11

    .line 370
    or-int v11, v3, v8

    .line 372
    move-object v3, v5

    .line 373
    const/4 v5, 0x0

    .line 374
    const/4 v8, 0x0

    .line 375
    const/16 v12, 0x50

    .line 377
    invoke-virtual/range {v0 .. v12}, Landroidx/compose/material3/pulltorefresh/i;->h(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 380
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 383
    move-result v0

    .line 384
    if-eqz v0, :cond_1f

    .line 386
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 389
    :cond_1f
    move v9, v4

    .line 390
    move-wide v5, v6

    .line 391
    move-wide v7, v14

    .line 392
    move-object v4, v3

    .line 393
    goto :goto_14

    .line 394
    :cond_20
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 397
    move-object v4, v6

    .line 398
    move-wide v5, v7

    .line 399
    move-wide v7, v11

    .line 400
    :goto_14
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 403
    move-result-object v12

    .line 404
    if-eqz v12, :cond_21

    .line 406
    new-instance v0, Landroidx/compose/material3/pulltorefresh/b;

    .line 408
    move-object/from16 v1, p0

    .line 410
    move-object/from16 v2, p1

    .line 412
    move/from16 v3, p2

    .line 414
    move/from16 v11, p11

    .line 416
    move v10, v13

    .line 417
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/pulltorefresh/b;-><init>(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;JJFII)V

    .line 420
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 422
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 425
    :cond_21
    return-void
.end method

.method public final h(Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 22
    .param p1    # Landroidx/compose/material3/pulltorefresh/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/graphics/j5;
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
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/pulltorefresh/s;",
            "Z",
            "Landroidx/compose/ui/g0;",
            "F",
            "Landroidx/compose/ui/graphics/j5;",
            "JF",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/h0;",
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
    move-object/from16 v10, p9

    .line 3
    move/from16 v11, p11

    .line 5
    move/from16 v12, p12

    .line 7
    const v0, -0x4ff03da9

    .line 10
    move-object/from16 v1, p10

    .line 12
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v1

    .line 16
    and-int/lit8 v2, v12, 0x1

    .line 18
    if-eqz v2, :cond_0

    .line 20
    or-int/lit8 v2, v11, 0x6

    .line 22
    move v4, v2

    .line 23
    move-object/from16 v2, p1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    and-int/lit8 v2, v11, 0x6

    .line 28
    if-nez v2, :cond_2

    .line 30
    move-object/from16 v2, p1

    .line 32
    invoke-interface {v1, v2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 35
    move-result v4

    .line 36
    if-eqz v4, :cond_1

    .line 38
    const/4 v4, 0x4

    .line 39
    goto :goto_0

    .line 40
    :cond_1
    const/4 v4, 0x2

    .line 41
    :goto_0
    or-int/2addr v4, v11

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    move-object/from16 v2, p1

    .line 45
    move v4, v11

    .line 46
    :goto_1
    and-int/lit8 v5, v12, 0x2

    .line 48
    if-eqz v5, :cond_4

    .line 50
    or-int/lit8 v4, v4, 0x30

    .line 52
    :cond_3
    move/from16 v5, p2

    .line 54
    goto :goto_3

    .line 55
    :cond_4
    and-int/lit8 v5, v11, 0x30

    .line 57
    if-nez v5, :cond_3

    .line 59
    move/from16 v5, p2

    .line 61
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 64
    move-result v7

    .line 65
    if-eqz v7, :cond_5

    .line 67
    const/16 v7, 0x20

    .line 69
    goto :goto_2

    .line 70
    :cond_5
    const/16 v7, 0x10

    .line 72
    :goto_2
    or-int/2addr v4, v7

    .line 73
    :goto_3
    and-int/lit8 v7, v12, 0x4

    .line 75
    if-eqz v7, :cond_7

    .line 77
    or-int/lit16 v4, v4, 0x180

    .line 79
    :cond_6
    move-object/from16 v8, p3

    .line 81
    goto :goto_5

    .line 82
    :cond_7
    and-int/lit16 v8, v11, 0x180

    .line 84
    if-nez v8, :cond_6

    .line 86
    move-object/from16 v8, p3

    .line 88
    invoke-interface {v1, v8}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 91
    move-result v9

    .line 92
    if-eqz v9, :cond_8

    .line 94
    const/16 v9, 0x100

    .line 96
    goto :goto_4

    .line 97
    :cond_8
    const/16 v9, 0x80

    .line 99
    :goto_4
    or-int/2addr v4, v9

    .line 100
    :goto_5
    and-int/lit16 v9, v11, 0xc00

    .line 102
    if-nez v9, :cond_b

    .line 104
    and-int/lit8 v9, v12, 0x8

    .line 106
    if-nez v9, :cond_9

    .line 108
    move/from16 v9, p4

    .line 110
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 113
    move-result v14

    .line 114
    if-eqz v14, :cond_a

    .line 116
    const/16 v14, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_9
    move/from16 v9, p4

    .line 121
    :cond_a
    const/16 v14, 0x400

    .line 123
    :goto_6
    or-int/2addr v4, v14

    .line 124
    goto :goto_7

    .line 125
    :cond_b
    move/from16 v9, p4

    .line 127
    :goto_7
    and-int/lit16 v14, v11, 0x6000

    .line 129
    if-nez v14, :cond_e

    .line 131
    and-int/lit8 v14, v12, 0x10

    .line 133
    if-nez v14, :cond_c

    .line 135
    move-object/from16 v14, p5

    .line 137
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 140
    move-result v16

    .line 141
    if-eqz v16, :cond_d

    .line 143
    const/16 v16, 0x4000

    .line 145
    goto :goto_8

    .line 146
    :cond_c
    move-object/from16 v14, p5

    .line 148
    :cond_d
    const/16 v16, 0x2000

    .line 150
    :goto_8
    or-int v4, v4, v16

    .line 152
    goto :goto_9

    .line 153
    :cond_e
    move-object/from16 v14, p5

    .line 155
    :goto_9
    and-int/lit8 v16, v12, 0x20

    .line 157
    const/high16 v17, 0x30000

    .line 159
    if-eqz v16, :cond_f

    .line 161
    or-int v4, v4, v17

    .line 163
    move-wide/from16 v13, p6

    .line 165
    goto :goto_b

    .line 166
    :cond_f
    and-int v17, v11, v17

    .line 168
    move-wide/from16 v13, p6

    .line 170
    if-nez v17, :cond_11

    .line 172
    invoke-interface {v1, v13, v14}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 175
    move-result v17

    .line 176
    if-eqz v17, :cond_10

    .line 178
    const/high16 v17, 0x20000

    .line 180
    goto :goto_a

    .line 181
    :cond_10
    const/high16 v17, 0x10000

    .line 183
    :goto_a
    or-int v4, v4, v17

    .line 185
    :cond_11
    :goto_b
    const/high16 v17, 0x180000

    .line 187
    and-int v18, v11, v17

    .line 189
    if-nez v18, :cond_13

    .line 191
    and-int/lit8 v18, v12, 0x40

    .line 193
    move/from16 v15, p8

    .line 195
    if-nez v18, :cond_12

    .line 197
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 200
    move-result v19

    .line 201
    if-eqz v19, :cond_12

    .line 203
    const/high16 v19, 0x100000

    .line 205
    goto :goto_c

    .line 206
    :cond_12
    const/high16 v19, 0x80000

    .line 208
    :goto_c
    or-int v4, v4, v19

    .line 210
    goto :goto_d

    .line 211
    :cond_13
    move/from16 v15, p8

    .line 213
    :goto_d
    and-int/lit16 v6, v12, 0x80

    .line 215
    const/high16 v20, 0xc00000

    .line 217
    if-eqz v6, :cond_14

    .line 219
    or-int v4, v4, v20

    .line 221
    goto :goto_f

    .line 222
    :cond_14
    and-int v6, v11, v20

    .line 224
    if-nez v6, :cond_16

    .line 226
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 229
    move-result v6

    .line 230
    if-eqz v6, :cond_15

    .line 232
    const/high16 v6, 0x800000

    .line 234
    goto :goto_e

    .line 235
    :cond_15
    const/high16 v6, 0x400000

    .line 237
    :goto_e
    or-int/2addr v4, v6

    .line 238
    :cond_16
    :goto_f
    and-int/lit16 v6, v12, 0x100

    .line 240
    const/high16 v20, 0x6000000

    .line 242
    if-eqz v6, :cond_18

    .line 244
    or-int v4, v4, v20

    .line 246
    :cond_17
    move-object/from16 v6, p0

    .line 248
    goto :goto_11

    .line 249
    :cond_18
    and-int v6, v11, v20

    .line 251
    if-nez v6, :cond_17

    .line 253
    move-object/from16 v6, p0

    .line 255
    invoke-interface {v1, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 258
    move-result v20

    .line 259
    if-eqz v20, :cond_19

    .line 261
    const/high16 v20, 0x4000000

    .line 263
    goto :goto_10

    .line 264
    :cond_19
    const/high16 v20, 0x2000000

    .line 266
    :goto_10
    or-int v4, v4, v20

    .line 268
    :goto_11
    const v20, 0x2492493

    .line 271
    and-int v3, v4, v20

    .line 273
    const/16 v20, 0x1

    .line 275
    const v0, 0x2492492

    .line 278
    if-eq v3, v0, :cond_1a

    .line 280
    move/from16 v0, v20

    .line 282
    goto :goto_12

    .line 283
    :cond_1a
    const/4 v0, 0x0

    .line 284
    :goto_12
    and-int/lit8 v3, v4, 0x1

    .line 286
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 289
    move-result v0

    .line 290
    if-eqz v0, :cond_39

    .line 292
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 295
    and-int/lit8 v0, v11, 0x1

    .line 297
    const v3, -0x380001

    .line 300
    const v21, -0xe001

    .line 303
    if-eqz v0, :cond_1f

    .line 305
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 308
    move-result v0

    .line 309
    if-eqz v0, :cond_1b

    .line 311
    goto :goto_13

    .line 312
    :cond_1b
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 315
    and-int/lit8 v0, v12, 0x8

    .line 317
    if-eqz v0, :cond_1c

    .line 319
    and-int/lit16 v4, v4, -0x1c01

    .line 321
    :cond_1c
    and-int/lit8 v0, v12, 0x10

    .line 323
    if-eqz v0, :cond_1d

    .line 325
    and-int v4, v4, v21

    .line 327
    :cond_1d
    and-int/lit8 v0, v12, 0x40

    .line 329
    if-eqz v0, :cond_1e

    .line 331
    and-int/2addr v4, v3

    .line 332
    :cond_1e
    move-object/from16 v0, p5

    .line 334
    goto :goto_15

    .line 335
    :cond_1f
    :goto_13
    if-eqz v7, :cond_20

    .line 337
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 339
    move-object v8, v0

    .line 340
    :cond_20
    and-int/lit8 v0, v12, 0x8

    .line 342
    if-eqz v0, :cond_21

    .line 344
    sget v0, Landroidx/compose/material3/pulltorefresh/i;->e:F

    .line 346
    and-int/lit16 v4, v4, -0x1c01

    .line 348
    move v9, v0

    .line 349
    :cond_21
    and-int/lit8 v0, v12, 0x10

    .line 351
    if-eqz v0, :cond_22

    .line 353
    sget-object v0, Landroidx/compose/material3/pulltorefresh/i;->c:Landroidx/compose/ui/graphics/j5;

    .line 355
    and-int v4, v4, v21

    .line 357
    goto :goto_14

    .line 358
    :cond_22
    move-object/from16 v0, p5

    .line 360
    :goto_14
    if-eqz v16, :cond_23

    .line 362
    sget-object v7, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 364
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 367
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 370
    move-result-wide v13

    .line 371
    :cond_23
    and-int/lit8 v7, v12, 0x40

    .line 373
    if-eqz v7, :cond_24

    .line 375
    sget v7, Landroidx/compose/material3/pulltorefresh/i;->f:F

    .line 377
    and-int/2addr v4, v3

    .line 378
    move v15, v7

    .line 379
    :cond_24
    :goto_15
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 382
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 385
    move-result v3

    .line 386
    if-eqz v3, :cond_25

    .line 388
    const/4 v3, -0x1

    .line 389
    const-string v7, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.IndicatorBox (PullToRefresh.kt:456)"

    .line 391
    const v2, -0x4ff03da9

    .line 394
    invoke-static {v2, v4, v3, v7}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 397
    :cond_25
    invoke-static {}, Landroidx/compose/material3/pulltorefresh/q;->u()F

    .line 400
    move-result v2

    .line 401
    invoke-static {v8, v2}, Landroidx/compose/foundation/layout/u9;->w(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 404
    move-result-object v2

    .line 405
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 408
    move-result-object v3

    .line 409
    sget-object v7, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 411
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 414
    move-result-object v5

    .line 415
    if-ne v3, v5, :cond_26

    .line 417
    new-instance v3, Landroidx/compose/material3/pulltorefresh/d;

    .line 419
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 422
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 425
    :cond_26
    check-cast v3, Lkotlin/jvm/functions/Function1;

    .line 427
    invoke-static {v2, v3}, Landroidx/compose/ui/draw/q;->d(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 430
    move-result-object v2

    .line 431
    and-int/lit8 v3, v4, 0xe

    .line 433
    const/4 v5, 0x4

    .line 434
    if-ne v3, v5, :cond_27

    .line 436
    move/from16 v3, v20

    .line 438
    goto :goto_16

    .line 439
    :cond_27
    const/4 v3, 0x0

    .line 440
    :goto_16
    and-int/lit8 v5, v4, 0x70

    .line 442
    move/from16 p3, v3

    .line 444
    const/16 v3, 0x20

    .line 446
    if-ne v5, v3, :cond_28

    .line 448
    move/from16 v3, v20

    .line 450
    goto :goto_17

    .line 451
    :cond_28
    const/4 v3, 0x0

    .line 452
    :goto_17
    or-int v3, p3, v3

    .line 454
    and-int/lit16 v5, v4, 0x1c00

    .line 456
    xor-int/lit16 v5, v5, 0xc00

    .line 458
    move/from16 p3, v3

    .line 460
    const/16 v3, 0x800

    .line 462
    if-le v5, v3, :cond_29

    .line 464
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 467
    move-result v5

    .line 468
    if-nez v5, :cond_2a

    .line 470
    :cond_29
    and-int/lit16 v5, v4, 0xc00

    .line 472
    if-ne v5, v3, :cond_2b

    .line 474
    :cond_2a
    move/from16 v3, v20

    .line 476
    goto :goto_18

    .line 477
    :cond_2b
    const/4 v3, 0x0

    .line 478
    :goto_18
    or-int v3, p3, v3

    .line 480
    const/high16 v5, 0x380000

    .line 482
    and-int/2addr v5, v4

    .line 483
    xor-int v5, v5, v17

    .line 485
    move/from16 p3, v3

    .line 487
    const/high16 v3, 0x100000

    .line 489
    if-le v5, v3, :cond_2c

    .line 491
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 494
    move-result v5

    .line 495
    if-nez v5, :cond_2d

    .line 497
    :cond_2c
    and-int v5, v4, v17

    .line 499
    if-ne v5, v3, :cond_2e

    .line 501
    :cond_2d
    move/from16 v3, v20

    .line 503
    goto :goto_19

    .line 504
    :cond_2e
    const/4 v3, 0x0

    .line 505
    :goto_19
    or-int v3, p3, v3

    .line 507
    const v5, 0xe000

    .line 510
    and-int/2addr v5, v4

    .line 511
    xor-int/lit16 v5, v5, 0x6000

    .line 513
    move/from16 p3, v3

    .line 515
    const/16 v3, 0x4000

    .line 517
    if-le v5, v3, :cond_2f

    .line 519
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 522
    move-result v5

    .line 523
    if-nez v5, :cond_31

    .line 525
    :cond_2f
    and-int/lit16 v5, v4, 0x6000

    .line 527
    if-ne v5, v3, :cond_30

    .line 529
    goto :goto_1a

    .line 530
    :cond_30
    const/16 v20, 0x0

    .line 532
    :cond_31
    :goto_1a
    or-int v3, p3, v20

    .line 534
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 537
    move-result-object v5

    .line 538
    if-nez v3, :cond_32

    .line 540
    invoke-virtual {v7}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 543
    move-result-object v3

    .line 544
    if-ne v5, v3, :cond_33

    .line 546
    :cond_32
    new-instance v3, Landroidx/compose/material3/pulltorefresh/e;

    .line 548
    move-object/from16 p4, p1

    .line 550
    move/from16 p5, p2

    .line 552
    move-object/from16 p8, v0

    .line 554
    move-object/from16 p3, v3

    .line 556
    move/from16 p6, v9

    .line 558
    move/from16 p7, v15

    .line 560
    invoke-direct/range {p3 .. p8}, Landroidx/compose/material3/pulltorefresh/e;-><init>(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;)V

    .line 563
    move-object/from16 v5, p3

    .line 565
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 568
    :cond_33
    check-cast v5, Lkotlin/jvm/functions/Function3;

    .line 570
    invoke-static {v2, v5}, Landroidx/compose/ui/layout/v0;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 573
    move-result-object v2

    .line 574
    invoke-static {v2, v13, v14, v0}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 577
    move-result-object v2

    .line 578
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 580
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 583
    move-result-object v3

    .line 584
    shr-int/lit8 v4, v4, 0xc

    .line 586
    and-int/lit16 v4, v4, 0x1c00

    .line 588
    or-int/lit8 v4, v4, 0x30

    .line 590
    const/4 v5, 0x0

    .line 591
    invoke-static {v3, v5}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 594
    move-result-object v3

    .line 595
    invoke-static {v1, v5}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 598
    move-result v5

    .line 599
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 602
    move-result-object v7

    .line 603
    invoke-static {v1, v2}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 606
    move-result-object v2

    .line 607
    move-object/from16 p8, v0

    .line 609
    sget-object v0, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 611
    move/from16 p3, v4

    .line 613
    invoke-virtual {v0}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 616
    move-result-object v4

    .line 617
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 620
    move-result-object v16

    .line 621
    if-eqz v16, :cond_38

    .line 623
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->A()V

    .line 626
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 629
    move-result v16

    .line 630
    if-eqz v16, :cond_34

    .line 632
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 635
    goto :goto_1b

    .line 636
    :cond_34
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->v()V

    .line 639
    :goto_1b
    invoke-static {v0, v1, v3, v1, v7}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 642
    move-result-object v3

    .line 643
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->Y()Z

    .line 646
    move-result v4

    .line 647
    if-nez v4, :cond_35

    .line 649
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 652
    move-result-object v4

    .line 653
    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 656
    move-result-object v7

    .line 657
    invoke-static {v4, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 660
    move-result v4

    .line 661
    if-nez v4, :cond_36

    .line 663
    :cond_35
    invoke-static {v5, v1, v5, v3}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 666
    :cond_36
    invoke-virtual {v0}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 669
    move-result-object v0

    .line 670
    invoke-static {v1, v2, v0}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 673
    sget-object v0, Landroidx/compose/foundation/layout/i0;->a:Landroidx/compose/foundation/layout/i0;

    .line 675
    shr-int/lit8 v2, p3, 0x6

    .line 677
    and-int/lit8 v2, v2, 0x70

    .line 679
    or-int/lit8 v2, v2, 0x6

    .line 681
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 684
    move-result-object v2

    .line 685
    invoke-interface {v10, v0, v1, v2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 688
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->y()V

    .line 691
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 694
    move-result v0

    .line 695
    if-eqz v0, :cond_37

    .line 697
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 700
    :cond_37
    move-object/from16 v6, p8

    .line 702
    :goto_1c
    move-object v4, v8

    .line 703
    move v5, v9

    .line 704
    move-wide v7, v13

    .line 705
    move v9, v15

    .line 706
    goto :goto_1d

    .line 707
    :cond_38
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 710
    const/4 v0, 0x0

    .line 711
    throw v0

    .line 712
    :cond_39
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 715
    move-object/from16 v6, p5

    .line 717
    goto :goto_1c

    .line 718
    :goto_1d
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 721
    move-result-object v13

    .line 722
    if-eqz v13, :cond_3a

    .line 724
    new-instance v0, Landroidx/compose/material3/pulltorefresh/f;

    .line 726
    move-object/from16 v1, p0

    .line 728
    move-object/from16 v2, p1

    .line 730
    move/from16 v3, p2

    .line 732
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material3/pulltorefresh/f;-><init>(Landroidx/compose/material3/pulltorefresh/i;Landroidx/compose/material3/pulltorefresh/s;ZLandroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;JFLkotlin/jvm/functions/Function3;II)V

    .line 735
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 737
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 740
    :cond_3a
    return-void
.end method

.method public final o(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getContainerColor"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-containerColor> (PullToRefresh.kt:405)"

    .line 10
    const v2, 0x3f8dce34

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/material3/o6;->P0()J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final q()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/pulltorefresh/i;->f:F

    .line 3
    return v0
.end method

.method public final r(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getIndicatorColor"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorColor> (PullToRefresh.kt:413)"

    .line 10
    const v2, -0x55e9038c

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/material3/o6;->w0()J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final s(Landroidx/compose/runtime/h0;I)J
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getIndicatorContainerColor"
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, -0x1

    .line 8
    const-string v1, "androidx.compose.material3.pulltorefresh.PullToRefreshDefaults.<get-indicatorContainerColor> (PullToRefresh.kt:409)"

    .line 10
    const v2, -0x4cc7f82

    .line 13
    invoke-static {v2, p2, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/compose/material3/qj;->a:Landroidx/compose/material3/qj;

    .line 18
    const/4 v0, 0x6

    .line 19
    invoke-virtual {p2, p1, v0}, Landroidx/compose/material3/qj;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o6;

    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Landroidx/compose/material3/o6;->P0()J

    .line 26
    move-result-wide p1

    .line 27
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_1

    .line 33
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 36
    :cond_1
    return-wide p1
.end method

.method public final t()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/pulltorefresh/i;->e:F

    .line 3
    return v0
.end method

.method public final u()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/pulltorefresh/i;->c:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method

.method public final v()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/pulltorefresh/i;->g:F

    .line 3
    return v0
.end method

.method public final w()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/pulltorefresh/i;->d:F

    .line 3
    return v0
.end method

.method public final x()Landroidx/compose/ui/graphics/j5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/pulltorefresh/i;->b:Landroidx/compose/ui/graphics/j5;

    .line 3
    return-object v0
.end method
