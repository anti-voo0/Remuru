.class public final Landroidx/compose/material3/pulltorefresh/q;
.super Ljava/lang/Object;
.source "PullToRefresh.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,755:1\n70#2:756\n68#2,8:757\n77#2:795\n79#3,6:765\n86#3,3:780\n89#3,2:789\n93#3:794\n347#4,9:771\n356#4,3:791\n4206#5,6:783\n1282#6,6:796\n1282#6,3:802\n1285#6,3:806\n1282#6,6:809\n1282#6,6:815\n1282#6,6:821\n1#7:805\n56#8,6:827\n65#9:833\n69#9:836\n60#10:834\n70#10:837\n53#10,3:839\n22#11:835\n30#12:838\n137#13,2:842\n249#13,14:844\n137#13,2:859\n249#13,14:861\n85#14:858\n118#15:875\n118#15:876\n113#15:877\n113#15:878\n113#15:879\n113#15:880\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshKt\n*L\n135#1:756\n135#1:757,8\n135#1:795\n135#1:765,6\n135#1:780,3\n135#1:789,2\n135#1:794\n135#1:771,9\n135#1:791,3\n135#1:783,6\n587#1:796,6\n633#1:802,3\n633#1:806,3\n635#1:809,6\n645#1:815,6\n651#1:821,6\n724#1:827,6\n727#1:833\n727#1:836\n727#1:834\n727#1:837\n727#1:839,3\n727#1:835\n727#1:838\n729#1:842,2\n729#1:844,14\n654#1:859,2\n654#1:861,14\n635#1:858\n737#1:875\n738#1:876\n739#1:877\n740#1:878\n741#1:879\n742#1:880\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u001c\u001a\u0081\u0001\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u001e\u0008\u0002\u0010\u000f\u001a\u0018\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00030\u000b\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000e2\u001c\u0010\u0010\u001a\u0018\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u00030\u000b\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0002\u0008\u000eH\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001aC\u0010\u0016\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0013\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0015\u001a\u00020\u00142\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017\u001a\u000f\u0010\u0018\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u001a\u000f\u0010\u001a\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a\u001f\u0010 \u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003\u00a2\u0006\u0004\u0008 \u0010!\u001a;\u0010*\u001a\u00020\u0003*\u00020\"2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020\'2\u0006\u0010)\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008*\u0010+\u001a\u0017\u0010,\u001a\u00020%2\u0006\u0010\u001d\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008,\u0010-\u001aC\u00101\u001a\u00020\u0003*\u00020\"2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\'2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010)\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u00081\u00102\"\u0014\u00105\u001a\u00020#8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u00083\u00104\"\u0014\u00107\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00104\"\u0014\u00109\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00088\u00104\"\u001a\u0010=\u001a\u00020\u00148\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008:\u00104\u001a\u0004\u0008;\u0010<\"\u001a\u0010@\u001a\u00020\u00148\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008>\u00104\u001a\u0004\u0008?\u0010<\"\u0014\u0010B\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008A\u00104\"\u0014\u0010C\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u00104\"\u0014\u0010D\u001a\u00020#8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008 \u00104\"\u0014\u0010F\u001a\u00020#8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008E\u00104\"\u0014\u0010H\u001a\u00020#8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008G\u00104\u00a8\u0006J\u00b2\u0006\u000c\u0010I\u001a\u00020#8\nX\u008a\u0084\u0002"
    }
    d2 = {
        "",
        "isRefreshing",
        "Lkotlin/Function0;",
        "",
        "onRefresh",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/material3/pulltorefresh/s;",
        "state",
        "Landroidx/compose/ui/e;",
        "contentAlignment",
        "Lkotlin/Function1;",
        "Landroidx/compose/foundation/layout/h0;",
        "Landroidx/compose/runtime/q;",
        "Lkotlin/ExtensionFunctionType;",
        "indicator",
        "content",
        "n",
        "(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V",
        "enabled",
        "Landroidx/compose/ui/unit/i;",
        "threshold",
        "w",
        "(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/pulltorefresh/s;ZFLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
        "y",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/pulltorefresh/s;",
        "p",
        "()Landroidx/compose/material3/pulltorefresh/s;",
        "Landroidx/compose/material3/internal/o2;",
        "progress",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "h",
        "(Landroidx/compose/material3/internal/o2;JLandroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/graphics/drawscope/f;",
        "",
        "alpha",
        "Landroidx/compose/material3/pulltorefresh/a;",
        "values",
        "Lo0/j;",
        "arcBounds",
        "strokeWidth",
        "t",
        "(Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/material3/pulltorefresh/a;Lo0/j;F)V",
        "g",
        "(F)Landroidx/compose/material3/pulltorefresh/a;",
        "Landroidx/compose/ui/graphics/d4;",
        "arrow",
        "bounds",
        "s",
        "(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Lo0/j;JFLandroidx/compose/material3/pulltorefresh/a;F)V",
        "a",
        "F",
        "MaxProgressArc",
        "b",
        "StrokeWidth",
        "c",
        "ArcRadius",
        "d",
        "v",
        "()F",
        "SpinnerSize",
        "e",
        "u",
        "SpinnerContainerSize",
        "f",
        "ArrowWidth",
        "ArrowHeight",
        "MinAlpha",
        "i",
        "MaxAlpha",
        "j",
        "DragMultiplier",
        "targetAlpha",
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
        "SMAP\nPullToRefresh.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshKt\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 Rect.kt\nandroidx/compose/ui/geometry/Rect\n+ 9 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 10 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 11 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 12 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 13 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 14 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,755:1\n70#2:756\n68#2,8:757\n77#2:795\n79#3,6:765\n86#3,3:780\n89#3,2:789\n93#3:794\n347#4,9:771\n356#4,3:791\n4206#5,6:783\n1282#6,6:796\n1282#6,3:802\n1285#6,3:806\n1282#6,6:809\n1282#6,6:815\n1282#6,6:821\n1#7:805\n56#8,6:827\n65#9:833\n69#9:836\n60#10:834\n70#10:837\n53#10,3:839\n22#11:835\n30#12:838\n137#13,2:842\n249#13,14:844\n137#13,2:859\n249#13,14:861\n85#14:858\n118#15:875\n118#15:876\n113#15:877\n113#15:878\n113#15:879\n113#15:880\n*S KotlinDebug\n*F\n+ 1 PullToRefresh.kt\nandroidx/compose/material3/pulltorefresh/PullToRefreshKt\n*L\n135#1:756\n135#1:757,8\n135#1:795\n135#1:765,6\n135#1:780,3\n135#1:789,2\n135#1:794\n135#1:771,9\n135#1:791,3\n135#1:783,6\n587#1:796,6\n633#1:802,3\n633#1:806,3\n635#1:809,6\n645#1:815,6\n651#1:821,6\n724#1:827,6\n727#1:833\n727#1:836\n727#1:834\n727#1:837\n727#1:839,3\n727#1:835\n727#1:838\n729#1:842,2\n729#1:844,14\n654#1:859,2\n654#1:861,14\n635#1:858\n737#1:875\n738#1:876\n739#1:877\n740#1:878\n741#1:879\n742#1:880\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F = 0.8f

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field private static final h:F = 0.3f

.field private static final i:F = 1.0f

.field private static final j:F = 0.5f


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-wide/high16 v0, 0x4004000000000000L    # 2.5

    .line 3
    double-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material3/pulltorefresh/q;->b:F

    .line 6
    const-wide/high16 v0, 0x4016000000000000L    # 5.5

    .line 8
    double-to-float v0, v0

    .line 9
    sput v0, Landroidx/compose/material3/pulltorefresh/q;->c:F

    .line 11
    const/16 v0, 0x10

    .line 13
    int-to-float v0, v0

    .line 14
    sput v0, Landroidx/compose/material3/pulltorefresh/q;->d:F

    .line 16
    const/16 v0, 0x28

    .line 18
    int-to-float v0, v0

    .line 19
    sput v0, Landroidx/compose/material3/pulltorefresh/q;->e:F

    .line 21
    const/16 v0, 0xa

    .line 23
    int-to-float v0, v0

    .line 24
    sput v0, Landroidx/compose/material3/pulltorefresh/q;->f:F

    .line 26
    const/4 v0, 0x5

    .line 27
    int-to-float v0, v0

    .line 28
    sput v0, Landroidx/compose/material3/pulltorefresh/q;->g:F

    .line 30
    return-void
.end method

.method public static synthetic a(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/pulltorefresh/q;->o(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b()Landroidx/compose/material3/pulltorefresh/v;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/pulltorefresh/v;

    .line 3
    invoke-direct {v0}, Landroidx/compose/material3/pulltorefresh/v;-><init>()V

    .line 6
    return-object v0
.end method

.method public static synthetic c(Landroidx/compose/material3/internal/o2;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/material3/pulltorefresh/q;->l(Landroidx/compose/material3/internal/o2;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Landroidx/compose/material3/internal/o2;JILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/pulltorefresh/q;->k(Landroidx/compose/material3/internal/o2;JILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(Landroidx/compose/material3/internal/o2;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/pulltorefresh/q;->i(Landroidx/compose/material3/internal/o2;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Landroidx/compose/material3/internal/o2;Landroidx/compose/runtime/d9;JLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/material3/pulltorefresh/q;->j(Landroidx/compose/material3/internal/o2;Landroidx/compose/runtime/d9;JLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final g(F)Landroidx/compose/material3/pulltorefresh/a;
    .locals 7

    .prologue
    .line 1
    const/high16 v0, 0x3f800000    # 1.0f

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Math;->min(FF)F

    .line 6
    move-result v1

    .line 7
    const v2, 0x3ecccccd    # 0.4f

    .line 10
    sub-float/2addr v1, v2

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-static {v1, v3}, Ljava/lang/Math;->max(FF)F

    .line 15
    move-result v1

    .line 16
    const/4 v4, 0x5

    .line 17
    int-to-float v4, v4

    .line 18
    mul-float/2addr v1, v4

    .line 19
    const/4 v4, 0x3

    .line 20
    int-to-float v4, v4

    .line 21
    div-float/2addr v1, v4

    .line 22
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 25
    move-result p0

    .line 26
    sub-float/2addr p0, v0

    .line 27
    const/high16 v4, 0x40000000    # 2.0f

    .line 29
    invoke-static {p0, v3, v4}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 32
    move-result p0

    .line 33
    float-to-double v3, p0

    .line 34
    const/4 v5, 0x2

    .line 35
    int-to-double v5, v5

    .line 36
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->pow(DD)D

    .line 39
    move-result-wide v3

    .line 40
    double-to-float v3, v3

    .line 41
    const/4 v4, 0x4

    .line 42
    int-to-float v4, v4

    .line 43
    div-float/2addr v3, v4

    .line 44
    sub-float/2addr p0, v3

    .line 45
    const v3, 0x3f4ccccd    # 0.8f

    .line 48
    mul-float/2addr v3, v1

    .line 49
    const/high16 v4, -0x41800000    # -0.25f

    .line 51
    mul-float/2addr v2, v1

    .line 52
    add-float/2addr v2, v4

    .line 53
    add-float/2addr v2, p0

    .line 54
    const/high16 p0, 0x3f000000    # 0.5f

    .line 56
    mul-float/2addr v2, p0

    .line 57
    const/16 p0, 0x168

    .line 59
    int-to-float p0, p0

    .line 60
    mul-float v4, v2, p0

    .line 62
    add-float/2addr v3, v2

    .line 63
    mul-float/2addr v3, p0

    .line 64
    invoke-static {v0, v1}, Ljava/lang/Math;->min(FF)F

    .line 67
    move-result p0

    .line 68
    new-instance v0, Landroidx/compose/material3/pulltorefresh/a;

    .line 70
    invoke-direct {v0, v2, v4, v3, p0}, Landroidx/compose/material3/pulltorefresh/a;-><init>(FFFF)V

    .line 73
    return-object v0
.end method

.method private static final h(Landroidx/compose/material3/internal/o2;JLandroidx/compose/runtime/h0;I)V
    .locals 19
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-wide/from16 v3, p1

    .line 5
    move/from16 v6, p4

    .line 7
    const v0, -0x50adbae4

    .line 10
    move-object/from16 v2, p3

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v12

    .line 16
    and-int/lit8 v2, v6, 0x6

    .line 18
    const/4 v5, 0x4

    .line 19
    if-nez v2, :cond_2

    .line 21
    and-int/lit8 v2, v6, 0x8

    .line 23
    if-nez v2, :cond_0

    .line 25
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 28
    move-result v2

    .line 29
    goto :goto_0

    .line 30
    :cond_0
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 33
    move-result v2

    .line 34
    :goto_0
    if-eqz v2, :cond_1

    .line 36
    move v2, v5

    .line 37
    goto :goto_1

    .line 38
    :cond_1
    const/4 v2, 0x2

    .line 39
    :goto_1
    or-int/2addr v2, v6

    .line 40
    goto :goto_2

    .line 41
    :cond_2
    move v2, v6

    .line 42
    :goto_2
    and-int/lit8 v7, v6, 0x30

    .line 44
    const/16 v15, 0x20

    .line 46
    if-nez v7, :cond_4

    .line 48
    invoke-interface {v12, v3, v4}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 51
    move-result v7

    .line 52
    if-eqz v7, :cond_3

    .line 54
    move v7, v15

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    const/16 v7, 0x10

    .line 58
    :goto_3
    or-int/2addr v2, v7

    .line 59
    :cond_4
    and-int/lit8 v7, v2, 0x13

    .line 61
    const/16 v16, 0x1

    .line 63
    const/16 v8, 0x12

    .line 65
    const/4 v9, 0x0

    .line 66
    if-eq v7, v8, :cond_5

    .line 68
    move/from16 v7, v16

    .line 70
    goto :goto_4

    .line 71
    :cond_5
    move v7, v9

    .line 72
    :goto_4
    and-int/lit8 v8, v2, 0x1

    .line 74
    invoke-interface {v12, v7, v8}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 77
    move-result v7

    .line 78
    if-eqz v7, :cond_12

    .line 80
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 83
    move-result v7

    .line 84
    if-eqz v7, :cond_6

    .line 86
    const/4 v7, -0x1

    .line 87
    const-string v8, "androidx.compose.material3.pulltorefresh.CircularArrowProgressIndicator (PullToRefresh.kt:631)"

    .line 89
    invoke-static {v0, v2, v7, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 92
    :cond_6
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 95
    move-result-object v0

    .line 96
    sget-object v17, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 98
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 101
    move-result-object v7

    .line 102
    if-ne v0, v7, :cond_7

    .line 104
    invoke-static {}, Landroidx/compose/ui/graphics/c1;->a()Landroidx/compose/ui/graphics/d4;

    .line 107
    move-result-object v0

    .line 108
    sget-object v7, Landroidx/compose/ui/graphics/f4;->b:Landroidx/compose/ui/graphics/f4$a;

    .line 110
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 113
    invoke-static {}, Landroidx/compose/ui/graphics/f4;->a()I

    .line 116
    move-result v7

    .line 117
    move-object v8, v0

    .line 118
    check-cast v8, Landroidx/compose/ui/graphics/v0;

    .line 120
    invoke-virtual {v8, v7}, Landroidx/compose/ui/graphics/v0;->N(I)V

    .line 123
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 126
    :cond_7
    check-cast v0, Landroidx/compose/ui/graphics/d4;

    .line 128
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 131
    move-result-object v7

    .line 132
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 135
    move-result-object v8

    .line 136
    if-ne v7, v8, :cond_8

    .line 138
    new-instance v7, Landroidx/compose/material3/pulltorefresh/k;

    .line 140
    invoke-direct {v7, v1}, Landroidx/compose/material3/pulltorefresh/k;-><init>(Landroidx/compose/material3/internal/o2;)V

    .line 143
    invoke-static {v7}, Landroidx/compose/runtime/t8;->e(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/d9;

    .line 146
    move-result-object v7

    .line 147
    invoke-interface {v12, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 150
    :cond_8
    check-cast v7, Landroidx/compose/runtime/d9;

    .line 152
    invoke-static {v7}, Landroidx/compose/material3/pulltorefresh/q;->m(Landroidx/compose/runtime/d9;)F

    .line 155
    move-result v7

    .line 156
    sget-object v8, Lc0/h1;->DefaultEffects:Lc0/h1;

    .line 158
    const/4 v10, 0x6

    .line 159
    invoke-static {v8, v12, v10}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 162
    move-result-object v8

    .line 163
    const/4 v10, 0x0

    .line 164
    const/4 v11, 0x0

    .line 165
    move v13, v9

    .line 166
    const/4 v9, 0x0

    .line 167
    move v14, v13

    .line 168
    const/4 v13, 0x0

    .line 169
    move/from16 v18, v14

    .line 171
    const/16 v14, 0x1c

    .line 173
    invoke-static/range {v7 .. v14}, Landroidx/compose/animation/core/f;->f(FLandroidx/compose/animation/core/n;FLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)Landroidx/compose/runtime/d9;

    .line 176
    move-result-object v7

    .line 177
    sget-object v8, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 179
    and-int/lit8 v9, v2, 0xe

    .line 181
    if-eq v9, v5, :cond_a

    .line 183
    and-int/lit8 v10, v2, 0x8

    .line 185
    if-eqz v10, :cond_9

    .line 187
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 190
    move-result v10

    .line 191
    if-eqz v10, :cond_9

    .line 193
    goto :goto_5

    .line 194
    :cond_9
    const/4 v10, 0x0

    .line 195
    goto :goto_6

    .line 196
    :cond_a
    :goto_5
    move/from16 v10, v16

    .line 198
    :goto_6
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 201
    move-result-object v11

    .line 202
    if-nez v10, :cond_b

    .line 204
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 207
    move-result-object v10

    .line 208
    if-ne v11, v10, :cond_c

    .line 210
    :cond_b
    new-instance v11, Landroidx/compose/material3/pulltorefresh/l;

    .line 212
    invoke-direct {v11, v1}, Landroidx/compose/material3/pulltorefresh/l;-><init>(Landroidx/compose/material3/internal/o2;)V

    .line 215
    invoke-interface {v12, v11}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 218
    :cond_c
    check-cast v11, Lkotlin/jvm/functions/Function1;

    .line 220
    invoke-static {v8, v11}, Landroidx/compose/ui/semantics/y;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 223
    move-result-object v8

    .line 224
    sget v10, Landroidx/compose/material3/pulltorefresh/q;->d:F

    .line 226
    invoke-static {v8, v10}, Landroidx/compose/foundation/layout/u9;->w(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 229
    move-result-object v8

    .line 230
    if-eq v9, v5, :cond_e

    .line 232
    and-int/lit8 v5, v2, 0x8

    .line 234
    if-eqz v5, :cond_d

    .line 236
    invoke-interface {v12, v1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 239
    move-result v5

    .line 240
    if-eqz v5, :cond_d

    .line 242
    goto :goto_7

    .line 243
    :cond_d
    const/4 v9, 0x0

    .line 244
    goto :goto_8

    .line 245
    :cond_e
    :goto_7
    move/from16 v9, v16

    .line 247
    :goto_8
    invoke-interface {v12, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 250
    move-result v5

    .line 251
    or-int/2addr v5, v9

    .line 252
    and-int/lit8 v2, v2, 0x70

    .line 254
    if-ne v2, v15, :cond_f

    .line 256
    goto :goto_9

    .line 257
    :cond_f
    const/16 v16, 0x0

    .line 259
    :goto_9
    or-int v2, v5, v16

    .line 261
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 264
    move-result v5

    .line 265
    or-int/2addr v2, v5

    .line 266
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 269
    move-result-object v5

    .line 270
    if-nez v2, :cond_10

    .line 272
    invoke-virtual/range {v17 .. v17}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 275
    move-result-object v2

    .line 276
    if-ne v5, v2, :cond_11

    .line 278
    :cond_10
    move-object v5, v0

    .line 279
    new-instance v0, Landroidx/compose/material3/pulltorefresh/m;

    .line 281
    move-object v2, v7

    .line 282
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/pulltorefresh/m;-><init>(Landroidx/compose/material3/internal/o2;Landroidx/compose/runtime/d9;JLandroidx/compose/ui/graphics/d4;)V

    .line 285
    invoke-interface {v12, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 288
    move-object v5, v0

    .line 289
    :cond_11
    check-cast v5, Lkotlin/jvm/functions/Function1;

    .line 291
    const/4 v13, 0x0

    .line 292
    invoke-static {v8, v5, v12, v13}, Landroidx/compose/foundation/q1;->e(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;I)V

    .line 295
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 298
    move-result v0

    .line 299
    if-eqz v0, :cond_13

    .line 301
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 304
    goto :goto_a

    .line 305
    :cond_12
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->E()V

    .line 308
    :cond_13
    :goto_a
    invoke-interface {v12}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 311
    move-result-object v0

    .line 312
    if-eqz v0, :cond_14

    .line 314
    new-instance v2, Landroidx/compose/material3/pulltorefresh/n;

    .line 316
    invoke-direct {v2, v1, v3, v4, v6}, Landroidx/compose/material3/pulltorefresh/n;-><init>(Landroidx/compose/material3/internal/o2;JI)V

    .line 319
    check-cast v0, Landroidx/compose/runtime/m6;

    .line 321
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 324
    :cond_14
    return-void
.end method

.method private static final i(Landroidx/compose/material3/internal/o2;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material3/internal/o2;->invoke()F

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    cmpl-float v0, v0, v1

    .line 8
    if-lez v0, :cond_0

    .line 10
    new-instance v0, Landroidx/compose/ui/semantics/m;

    .line 12
    invoke-interface {p0}, Landroidx/compose/material3/internal/o2;->invoke()F

    .line 15
    move-result p0

    .line 16
    const/high16 v2, 0x3f800000    # 1.0f

    .line 18
    invoke-static {v1, v2}, Lkotlin/ranges/RangesKt;->e(FF)Lkotlin/ranges/ClosedFloatingPointRange;

    .line 21
    move-result-object v1

    .line 22
    const/4 v2, 0x0

    .line 23
    invoke-direct {v0, p0, v1, v2}, Landroidx/compose/ui/semantics/m;-><init>(FLkotlin/ranges/ClosedFloatingPointRange;I)V

    .line 26
    invoke-static {p1, v0}, Landroidx/compose/ui/semantics/h0;->T1(Landroidx/compose/ui/semantics/k0;Landroidx/compose/ui/semantics/m;)V

    .line 29
    :cond_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method private static final j(Landroidx/compose/material3/internal/o2;Landroidx/compose/runtime/d9;JLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;
    .locals 12

    .prologue
    .line 1
    move-object/from16 v0, p5

    .line 3
    invoke-interface {p0}, Landroidx/compose/material3/internal/o2;->invoke()F

    .line 6
    move-result p0

    .line 7
    invoke-static {p0}, Landroidx/compose/material3/pulltorefresh/q;->g(F)Landroidx/compose/material3/pulltorefresh/a;

    .line 10
    move-result-object v4

    .line 11
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Ljava/lang/Number;

    .line 17
    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    .line 20
    move-result v3

    .line 21
    invoke-virtual {v4}, Landroidx/compose/material3/pulltorefresh/a;->b()F

    .line 24
    move-result p0

    .line 25
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 28
    move-result-wide v1

    .line 29
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 36
    move-result-wide v8

    .line 37
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 40
    move-result-object v5

    .line 41
    invoke-interface {v5}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 44
    :try_start_0
    invoke-interface {p1}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 47
    move-result-object v5

    .line 48
    invoke-interface {v5, p0, v1, v2}, Landroidx/compose/ui/graphics/drawscope/j;->h(FJ)V

    .line 51
    sget p0, Landroidx/compose/material3/pulltorefresh/q;->c:F

    .line 53
    invoke-interface {v0, p0}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 56
    move-result p0

    .line 57
    sget v6, Landroidx/compose/material3/pulltorefresh/q;->b:F

    .line 59
    invoke-interface {v0, v6}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 62
    move-result v1

    .line 63
    const/high16 v2, 0x40000000    # 2.0f

    .line 65
    div-float/2addr v1, v2

    .line 66
    add-float/2addr v1, p0

    .line 67
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/f;->e()J

    .line 70
    move-result-wide v10

    .line 71
    invoke-static {v10, v11}, Lo0/o;->b(J)J

    .line 74
    move-result-wide v10

    .line 75
    invoke-static {v10, v11, v1}, Lo0/k;->b(JF)Lo0/j;

    .line 78
    move-result-object v2

    .line 79
    move-object v5, v2

    .line 80
    move-wide v1, p2

    .line 81
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/pulltorefresh/q;->t(Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/material3/pulltorefresh/a;Lo0/j;F)V

    .line 84
    move-object/from16 v1, p4

    .line 86
    move-object/from16 v0, p5

    .line 88
    move-object v2, v5

    .line 89
    move v7, v6

    .line 90
    move v5, v3

    .line 91
    move-object v6, v4

    .line 92
    move-wide v3, p2

    .line 93
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/pulltorefresh/q;->s(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Lo0/j;JFLandroidx/compose/material3/pulltorefresh/a;F)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 96
    invoke-static {p1, v8, v9}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 99
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 101
    return-object p0

    .line 102
    :catchall_0
    move-exception v0

    .line 103
    move-object p0, v0

    .line 104
    invoke-static {p1, v8, v9}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 107
    throw p0
.end method

.method private static final k(Landroidx/compose/material3/internal/o2;JILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p3, p3, 0x1

    .line 3
    invoke-static {p3}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p3

    .line 7
    invoke-static {p0, p1, p2, p4, p3}, Landroidx/compose/material3/pulltorefresh/q;->h(Landroidx/compose/material3/internal/o2;JLandroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final l(Landroidx/compose/material3/internal/o2;)F
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/material3/internal/o2;->invoke()F

    .line 4
    move-result p0

    .line 5
    const/high16 v0, 0x3f800000    # 1.0f

    .line 7
    cmpl-float p0, p0, v0

    .line 9
    if-ltz p0, :cond_0

    .line 11
    return v0

    .line 12
    :cond_0
    const p0, 0x3e99999a    # 0.3f

    .line 15
    return p0
.end method

.method private static final m(Landroidx/compose/runtime/d9;)F
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Float;",
            ">;)F"
        }
    .end annotation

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

.method public static final n(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
    .locals 16
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/material3/pulltorefresh/s;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/e;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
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
            "Landroidx/compose/ui/g0;",
            "Landroidx/compose/material3/pulltorefresh/s;",
            "Landroidx/compose/ui/e;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/layout/h0;",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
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
    move/from16 v1, p0

    .line 3
    move-object/from16 v8, p6

    .line 5
    move/from16 v9, p8

    .line 7
    const v0, -0x1fbac127

    .line 10
    move-object/from16 v2, p7

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v10

    .line 16
    and-int/lit8 v2, p9, 0x1

    .line 18
    if-eqz v2, :cond_0

    .line 20
    or-int/lit8 v2, v9, 0x6

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v9, 0x6

    .line 25
    if-nez v2, :cond_2

    .line 27
    invoke-interface {v10, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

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
    or-int/2addr v2, v9

    .line 37
    goto :goto_1

    .line 38
    :cond_2
    move v2, v9

    .line 39
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 41
    if-eqz v3, :cond_3

    .line 43
    or-int/lit8 v2, v2, 0x30

    .line 45
    move-object/from16 v5, p1

    .line 47
    goto :goto_3

    .line 48
    :cond_3
    and-int/lit8 v3, v9, 0x30

    .line 50
    move-object/from16 v5, p1

    .line 52
    if-nez v3, :cond_5

    .line 54
    invoke-interface {v10, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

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
    and-int/lit16 v4, v9, 0x180

    .line 77
    if-nez v4, :cond_6

    .line 79
    move-object/from16 v4, p2

    .line 81
    invoke-interface {v10, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 84
    move-result v6

    .line 85
    if-eqz v6, :cond_8

    .line 87
    const/16 v6, 0x100

    .line 89
    goto :goto_4

    .line 90
    :cond_8
    const/16 v6, 0x80

    .line 92
    :goto_4
    or-int/2addr v2, v6

    .line 93
    :goto_5
    and-int/lit16 v6, v9, 0xc00

    .line 95
    if-nez v6, :cond_b

    .line 97
    and-int/lit8 v6, p9, 0x8

    .line 99
    if-nez v6, :cond_9

    .line 101
    move-object/from16 v6, p3

    .line 103
    invoke-interface {v10, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 106
    move-result v7

    .line 107
    if-eqz v7, :cond_a

    .line 109
    const/16 v7, 0x800

    .line 111
    goto :goto_6

    .line 112
    :cond_9
    move-object/from16 v6, p3

    .line 114
    :cond_a
    const/16 v7, 0x400

    .line 116
    :goto_6
    or-int/2addr v2, v7

    .line 117
    goto :goto_7

    .line 118
    :cond_b
    move-object/from16 v6, p3

    .line 120
    :goto_7
    and-int/lit8 v7, p9, 0x10

    .line 122
    if-eqz v7, :cond_d

    .line 124
    or-int/lit16 v2, v2, 0x6000

    .line 126
    :cond_c
    move-object/from16 v11, p4

    .line 128
    goto :goto_9

    .line 129
    :cond_d
    and-int/lit16 v11, v9, 0x6000

    .line 131
    if-nez v11, :cond_c

    .line 133
    move-object/from16 v11, p4

    .line 135
    invoke-interface {v10, v11}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 138
    move-result v12

    .line 139
    if-eqz v12, :cond_e

    .line 141
    const/16 v12, 0x4000

    .line 143
    goto :goto_8

    .line 144
    :cond_e
    const/16 v12, 0x2000

    .line 146
    :goto_8
    or-int/2addr v2, v12

    .line 147
    :goto_9
    and-int/lit8 v12, p9, 0x20

    .line 149
    const/high16 v13, 0x30000

    .line 151
    if-eqz v12, :cond_10

    .line 153
    or-int/2addr v2, v13

    .line 154
    :cond_f
    move-object/from16 v13, p5

    .line 156
    goto :goto_b

    .line 157
    :cond_10
    and-int/2addr v13, v9

    .line 158
    if-nez v13, :cond_f

    .line 160
    move-object/from16 v13, p5

    .line 162
    invoke-interface {v10, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 165
    move-result v14

    .line 166
    if-eqz v14, :cond_11

    .line 168
    const/high16 v14, 0x20000

    .line 170
    goto :goto_a

    .line 171
    :cond_11
    const/high16 v14, 0x10000

    .line 173
    :goto_a
    or-int/2addr v2, v14

    .line 174
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 176
    const/high16 v15, 0x180000

    .line 178
    if-eqz v14, :cond_12

    .line 180
    or-int/2addr v2, v15

    .line 181
    goto :goto_d

    .line 182
    :cond_12
    and-int v14, v9, v15

    .line 184
    if-nez v14, :cond_14

    .line 186
    invoke-interface {v10, v8}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 189
    move-result v14

    .line 190
    if-eqz v14, :cond_13

    .line 192
    const/high16 v14, 0x100000

    .line 194
    goto :goto_c

    .line 195
    :cond_13
    const/high16 v14, 0x80000

    .line 197
    :goto_c
    or-int/2addr v2, v14

    .line 198
    :cond_14
    :goto_d
    const v14, 0x92493

    .line 201
    and-int/2addr v14, v2

    .line 202
    const/4 v15, 0x1

    .line 203
    const v0, 0x92492

    .line 206
    move/from16 p7, v3

    .line 208
    const/4 v3, 0x0

    .line 209
    if-eq v14, v0, :cond_15

    .line 211
    move v0, v15

    .line 212
    goto :goto_e

    .line 213
    :cond_15
    move v0, v3

    .line 214
    :goto_e
    and-int/lit8 v14, v2, 0x1

    .line 216
    invoke-interface {v10, v0, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 219
    move-result v0

    .line 220
    if-eqz v0, :cond_23

    .line 222
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->u0()V

    .line 225
    and-int/lit8 v0, v9, 0x1

    .line 227
    if-eqz v0, :cond_18

    .line 229
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->H()Z

    .line 232
    move-result v0

    .line 233
    if-eqz v0, :cond_16

    .line 235
    goto :goto_10

    .line 236
    :cond_16
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 239
    and-int/lit8 v0, p9, 0x8

    .line 241
    if-eqz v0, :cond_17

    .line 243
    and-int/lit16 v2, v2, -0x1c01

    .line 245
    :cond_17
    move v12, v2

    .line 246
    move-object v0, v4

    .line 247
    :goto_f
    move-object v2, v6

    .line 248
    goto :goto_12

    .line 249
    :cond_18
    :goto_10
    if-eqz p7, :cond_19

    .line 251
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 253
    goto :goto_11

    .line 254
    :cond_19
    move-object v0, v4

    .line 255
    :goto_11
    and-int/lit8 v4, p9, 0x8

    .line 257
    if-eqz v4, :cond_1a

    .line 259
    invoke-static {v10, v3}, Landroidx/compose/material3/pulltorefresh/q;->y(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/pulltorefresh/s;

    .line 262
    move-result-object v4

    .line 263
    and-int/lit16 v2, v2, -0x1c01

    .line 265
    move-object v6, v4

    .line 266
    :cond_1a
    if-eqz v7, :cond_1b

    .line 268
    sget-object v4, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 270
    invoke-virtual {v4}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 273
    move-result-object v4

    .line 274
    move-object v11, v4

    .line 275
    :cond_1b
    if-eqz v12, :cond_1c

    .line 277
    new-instance v4, Landroidx/compose/material3/pulltorefresh/q$a;

    .line 279
    invoke-direct {v4, v6, v1}, Landroidx/compose/material3/pulltorefresh/q$a;-><init>(Landroidx/compose/material3/pulltorefresh/s;Z)V

    .line 282
    const/16 v7, 0x36

    .line 284
    const v12, 0x3d46983f

    .line 287
    invoke-static {v12, v15, v4, v10, v7}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 290
    move-result-object v4

    .line 291
    move v12, v2

    .line 292
    move-object v13, v4

    .line 293
    goto :goto_f

    .line 294
    :cond_1c
    move v12, v2

    .line 295
    goto :goto_f

    .line 296
    :goto_12
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->i0()V

    .line 299
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 302
    move-result v4

    .line 303
    if-eqz v4, :cond_1d

    .line 305
    const/4 v4, -0x1

    .line 306
    const-string v6, "androidx.compose.material3.pulltorefresh.PullToRefreshBox (PullToRefresh.kt:133)"

    .line 308
    const v7, -0x1fbac127

    .line 311
    invoke-static {v7, v12, v4, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 314
    :cond_1d
    move v4, v3

    .line 315
    const/4 v3, 0x0

    .line 316
    move v6, v4

    .line 317
    const/4 v4, 0x0

    .line 318
    move v7, v6

    .line 319
    const/16 v6, 0xc

    .line 321
    move v14, v7

    .line 322
    const/4 v7, 0x0

    .line 323
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/pulltorefresh/q;->x(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/pulltorefresh/s;ZFLkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 326
    move-result-object v3

    .line 327
    invoke-static {v11, v14}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 330
    move-result-object v1

    .line 331
    invoke-static {v10, v14}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 334
    move-result v4

    .line 335
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 338
    move-result-object v5

    .line 339
    invoke-static {v10, v3}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 342
    move-result-object v3

    .line 343
    sget-object v6, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 345
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 348
    move-result-object v7

    .line 349
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 352
    move-result-object v14

    .line 353
    if-eqz v14, :cond_22

    .line 355
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->A()V

    .line 358
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->Y()Z

    .line 361
    move-result v14

    .line 362
    if-eqz v14, :cond_1e

    .line 364
    invoke-interface {v10, v7}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 367
    goto :goto_13

    .line 368
    :cond_1e
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->v()V

    .line 371
    :goto_13
    invoke-static {v6, v10, v1, v10, v5}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 374
    move-result-object v1

    .line 375
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->Y()Z

    .line 378
    move-result v5

    .line 379
    if-nez v5, :cond_1f

    .line 381
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 384
    move-result-object v5

    .line 385
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 388
    move-result-object v7

    .line 389
    invoke-static {v5, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 392
    move-result v5

    .line 393
    if-nez v5, :cond_20

    .line 395
    :cond_1f
    invoke-static {v4, v10, v4, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 398
    :cond_20
    invoke-virtual {v6}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 401
    move-result-object v1

    .line 402
    invoke-static {v10, v3, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 405
    sget-object v1, Landroidx/compose/foundation/layout/i0;->a:Landroidx/compose/foundation/layout/i0;

    .line 407
    shr-int/lit8 v3, v12, 0xf

    .line 409
    and-int/lit8 v3, v3, 0x70

    .line 411
    const/4 v4, 0x6

    .line 412
    or-int/2addr v3, v4

    .line 413
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 416
    move-result-object v3

    .line 417
    invoke-interface {v8, v1, v10, v3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 420
    shr-int/lit8 v3, v12, 0xc

    .line 422
    and-int/lit8 v3, v3, 0x70

    .line 424
    or-int/2addr v3, v4

    .line 425
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 428
    move-result-object v3

    .line 429
    invoke-interface {v13, v1, v10, v3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 432
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->y()V

    .line 435
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 438
    move-result v1

    .line 439
    if-eqz v1, :cond_21

    .line 441
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 444
    :cond_21
    move-object v3, v0

    .line 445
    move-object v4, v2

    .line 446
    :goto_14
    move-object v5, v11

    .line 447
    move-object v6, v13

    .line 448
    goto :goto_15

    .line 449
    :cond_22
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 452
    const/4 v0, 0x0

    .line 453
    throw v0

    .line 454
    :cond_23
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->E()V

    .line 457
    move-object v3, v4

    .line 458
    move-object v4, v6

    .line 459
    goto :goto_14

    .line 460
    :goto_15
    invoke-interface {v10}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 463
    move-result-object v10

    .line 464
    if-eqz v10, :cond_24

    .line 466
    new-instance v0, Landroidx/compose/material3/pulltorefresh/o;

    .line 468
    move/from16 v1, p0

    .line 470
    move-object/from16 v2, p1

    .line 472
    move-object v7, v8

    .line 473
    move v8, v9

    .line 474
    move/from16 v9, p9

    .line 476
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/pulltorefresh/o;-><init>(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;II)V

    .line 479
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 481
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 484
    :cond_24
    return-void
.end method

.method private static final o(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    or-int/lit8 v0, p7, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v9

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v3, p2

    .line 10
    move-object v4, p3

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
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/pulltorefresh/q;->n(ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;Landroidx/compose/material3/pulltorefresh/s;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final p()Landroidx/compose/material3/pulltorefresh/s;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/pulltorefresh/v;

    .line 3
    invoke-direct {v0}, Landroidx/compose/material3/pulltorefresh/v;-><init>()V

    .line 6
    return-object v0
.end method

.method public static final synthetic q(Landroidx/compose/material3/internal/o2;JLandroidx/compose/runtime/h0;I)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material3/pulltorefresh/q;->h(Landroidx/compose/material3/internal/o2;JLandroidx/compose/runtime/h0;I)V

    .line 4
    return-void
.end method

.method public static final synthetic r()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/pulltorefresh/q;->b:F

    .line 3
    return v0
.end method

.method private static final s(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;Lo0/j;JFLandroidx/compose/material3/pulltorefresh/a;F)V
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p7

    .line 7
    invoke-interface {v1}, Landroidx/compose/ui/graphics/d4;->reset()V

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-interface {v1, v3, v3}, Landroidx/compose/ui/graphics/d4;->E(FF)V

    .line 14
    sget v4, Landroidx/compose/material3/pulltorefresh/q;->f:F

    .line 16
    invoke-interface {v0, v4}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 19
    move-result v5

    .line 20
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/pulltorefresh/a;->c()F

    .line 23
    move-result v6

    .line 24
    mul-float/2addr v5, v6

    .line 25
    const/4 v6, 0x2

    .line 26
    int-to-float v6, v6

    .line 27
    div-float/2addr v5, v6

    .line 28
    sget v6, Landroidx/compose/material3/pulltorefresh/q;->g:F

    .line 30
    invoke-interface {v0, v6}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 33
    move-result v6

    .line 34
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/pulltorefresh/a;->c()F

    .line 37
    move-result v7

    .line 38
    mul-float/2addr v6, v7

    .line 39
    invoke-interface {v1, v5, v6}, Landroidx/compose/ui/graphics/d4;->I(FF)V

    .line 42
    invoke-interface {v0, v4}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 45
    move-result v5

    .line 46
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/pulltorefresh/a;->c()F

    .line 49
    move-result v6

    .line 50
    mul-float/2addr v5, v6

    .line 51
    invoke-interface {v1, v5, v3}, Landroidx/compose/ui/graphics/d4;->I(FF)V

    .line 54
    invoke-virtual/range {p2 .. p2}, Lo0/j;->x()F

    .line 57
    move-result v3

    .line 58
    invoke-virtual/range {p2 .. p2}, Lo0/j;->t()F

    .line 61
    move-result v5

    .line 62
    sub-float/2addr v3, v5

    .line 63
    invoke-virtual/range {p2 .. p2}, Lo0/j;->j()F

    .line 66
    move-result v5

    .line 67
    invoke-virtual/range {p2 .. p2}, Lo0/j;->B()F

    .line 70
    move-result v6

    .line 71
    sub-float/2addr v5, v6

    .line 72
    invoke-static {v3, v5}, Ljava/lang/Math;->min(FF)F

    .line 75
    move-result v3

    .line 76
    const/high16 v5, 0x40000000    # 2.0f

    .line 78
    div-float/2addr v3, v5

    .line 79
    invoke-interface {v0, v4}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 82
    move-result v4

    .line 83
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/pulltorefresh/a;->c()F

    .line 86
    move-result v6

    .line 87
    mul-float/2addr v4, v6

    .line 88
    div-float/2addr v4, v5

    .line 89
    invoke-virtual/range {p2 .. p2}, Lo0/j;->o()J

    .line 92
    move-result-wide v5

    .line 93
    const/16 v7, 0x20

    .line 95
    shr-long/2addr v5, v7

    .line 96
    long-to-int v5, v5

    .line 97
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 100
    move-result v5

    .line 101
    add-float/2addr v5, v3

    .line 102
    sub-float/2addr v5, v4

    .line 103
    invoke-virtual/range {p2 .. p2}, Lo0/j;->o()J

    .line 106
    move-result-wide v3

    .line 107
    const-wide v8, 0xffffffffL

    .line 112
    and-long/2addr v3, v8

    .line 113
    long-to-int v3, v3

    .line 114
    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 117
    move-result v3

    .line 118
    invoke-interface {v0, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 121
    move-result v4

    .line 122
    sub-float/2addr v3, v4

    .line 123
    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 126
    move-result v4

    .line 127
    int-to-long v4, v4

    .line 128
    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 131
    move-result v3

    .line 132
    int-to-long v10, v3

    .line 133
    shl-long v3, v4, v7

    .line 135
    and-long v5, v10, v8

    .line 137
    or-long/2addr v3, v5

    .line 138
    invoke-interface {v1, v3, v4}, Landroidx/compose/ui/graphics/d4;->m(J)V

    .line 141
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/material3/pulltorefresh/a;->a()F

    .line 144
    move-result v3

    .line 145
    invoke-interface {v0, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 148
    move-result v4

    .line 149
    sub-float/2addr v3, v4

    .line 150
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/f;->d0()J

    .line 153
    move-result-wide v4

    .line 154
    invoke-interface {v0}, Landroidx/compose/ui/graphics/drawscope/f;->j5()Landroidx/compose/ui/graphics/drawscope/d;

    .line 157
    move-result-object v10

    .line 158
    invoke-interface {v10}, Landroidx/compose/ui/graphics/drawscope/d;->e()J

    .line 161
    move-result-wide v11

    .line 162
    invoke-interface {v10}, Landroidx/compose/ui/graphics/drawscope/d;->g()Landroidx/compose/ui/graphics/z1;

    .line 165
    move-result-object v6

    .line 166
    invoke-interface {v6}, Landroidx/compose/ui/graphics/z1;->I()V

    .line 169
    :try_start_0
    invoke-interface {v10}, Landroidx/compose/ui/graphics/drawscope/d;->j()Landroidx/compose/ui/graphics/drawscope/j;

    .line 172
    move-result-object v6

    .line 173
    invoke-interface {v6, v3, v4, v5}, Landroidx/compose/ui/graphics/drawscope/j;->h(FJ)V

    .line 176
    new-instance v13, Landroidx/compose/ui/graphics/drawscope/n;

    .line 178
    invoke-interface {v0, v2}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 181
    move-result v14

    .line 182
    const/16 v17, 0x0

    .line 184
    const/16 v18, 0x0

    .line 186
    const/16 v19, 0x1e

    .line 188
    const/16 v20, 0x0

    .line 190
    const/4 v15, 0x0

    .line 191
    const/16 v16, 0x0

    .line 193
    invoke-direct/range {v13 .. v20}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 196
    const/4 v6, 0x0

    .line 197
    const/4 v7, 0x0

    .line 198
    const/16 v8, 0x30

    .line 200
    const/4 v9, 0x0

    .line 201
    move-wide/from16 v2, p3

    .line 203
    move/from16 v4, p5

    .line 205
    move-object v5, v13

    .line 206
    invoke-static/range {v0 .. v9}, Landroidx/compose/ui/graphics/drawscope/f;->m2(Landroidx/compose/ui/graphics/drawscope/f;Landroidx/compose/ui/graphics/d4;JFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 209
    invoke-static {v10, v11, v12}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 212
    return-void

    .line 213
    :catchall_0
    move-exception v0

    .line 214
    invoke-static {v10, v11, v12}, Landroidx/compose/animation/f1;->a(Landroidx/compose/ui/graphics/drawscope/d;J)V

    .line 217
    throw v0
.end method

.method private static final t(Landroidx/compose/ui/graphics/drawscope/f;JFLandroidx/compose/material3/pulltorefresh/a;Lo0/j;F)V
    .locals 18

    .prologue
    .line 1
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/material3/pulltorefresh/a;->d()F

    .line 4
    move-result v3

    .line 5
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/material3/pulltorefresh/a;->a()F

    .line 8
    move-result v0

    .line 9
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/material3/pulltorefresh/a;->d()F

    .line 12
    move-result v1

    .line 13
    sub-float v4, v0, v1

    .line 15
    invoke-virtual/range {p5 .. p5}, Lo0/j;->E()J

    .line 18
    move-result-wide v6

    .line 19
    invoke-virtual/range {p5 .. p5}, Lo0/j;->z()J

    .line 22
    move-result-wide v8

    .line 23
    new-instance v10, Landroidx/compose/ui/graphics/drawscope/n;

    .line 25
    move-object/from16 v0, p0

    .line 27
    move/from16 v1, p6

    .line 29
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 32
    move-result v11

    .line 33
    sget-object v1, Landroidx/compose/ui/graphics/n5;->b:Landroidx/compose/ui/graphics/n5$a;

    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Landroidx/compose/ui/graphics/n5;->a()I

    .line 41
    move-result v13

    .line 42
    const/16 v16, 0x1a

    .line 44
    const/16 v17, 0x0

    .line 46
    const/4 v12, 0x0

    .line 47
    const/4 v14, 0x0

    .line 48
    const/4 v15, 0x0

    .line 49
    invoke-direct/range {v10 .. v17}, Landroidx/compose/ui/graphics/drawscope/n;-><init>(FFIILandroidx/compose/ui/graphics/e4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 52
    const/16 v14, 0x300

    .line 54
    const/4 v5, 0x0

    .line 55
    const/4 v12, 0x0

    .line 56
    const/4 v13, 0x0

    .line 57
    move-wide/from16 v1, p1

    .line 59
    move-object v11, v10

    .line 60
    move/from16 v10, p3

    .line 62
    invoke-static/range {v0 .. v15}, Landroidx/compose/ui/graphics/drawscope/f;->K2(Landroidx/compose/ui/graphics/drawscope/f;JFFZJJFLandroidx/compose/ui/graphics/drawscope/i;Landroidx/compose/ui/graphics/i2;IILjava/lang/Object;)V

    .line 65
    return-void
.end method

.method public static final u()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/pulltorefresh/q;->e:F

    .line 3
    return v0
.end method

.method public static final v()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/pulltorefresh/q;->d:F

    .line 3
    return v0
.end method

.method public static final w(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/pulltorefresh/s;ZFLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 7
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/material3/pulltorefresh/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "Z",
            "Landroidx/compose/material3/pulltorefresh/s;",
            "ZF",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/pulltorefresh/j;

    .line 3
    const/4 v6, 0x0

    .line 4
    move v1, p1

    .line 5
    move-object v4, p2

    .line 6
    move v3, p3

    .line 7
    move v5, p4

    .line 8
    move-object v2, p5

    .line 9
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/pulltorefresh/j;-><init>(ZLkotlin/jvm/functions/Function0;ZLandroidx/compose/material3/pulltorefresh/s;FLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic x(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/pulltorefresh/s;ZFLkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x4

    .line 3
    if-eqz p7, :cond_0

    .line 5
    const/4 p3, 0x1

    .line 6
    :cond_0
    move v3, p3

    .line 7
    and-int/lit8 p3, p6, 0x8

    .line 9
    if-eqz p3, :cond_1

    .line 11
    sget-object p3, Landroidx/compose/material3/pulltorefresh/i;->a:Landroidx/compose/material3/pulltorefresh/i;

    .line 13
    invoke-virtual {p3}, Landroidx/compose/material3/pulltorefresh/i;->w()F

    .line 16
    move-result p4

    .line 17
    :cond_1
    move-object v0, p0

    .line 18
    move v1, p1

    .line 19
    move-object v2, p2

    .line 20
    move v4, p4

    .line 21
    move-object v5, p5

    .line 22
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/pulltorefresh/q;->w(Landroidx/compose/ui/g0;ZLandroidx/compose/material3/pulltorefresh/s;ZFLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;

    .line 25
    move-result-object p0

    .line 26
    return-object p0
.end method

.method public static final y(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/pulltorefresh/s;
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.material3.pulltorefresh.rememberPullToRefreshState (PullToRefresh.kt:585)"

    .line 9
    const v1, 0x12fdcd5e

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    new-array p1, p1, [Ljava/lang/Object;

    .line 19
    sget-object v0, Landroidx/compose/material3/pulltorefresh/v;->b:Landroidx/compose/material3/pulltorefresh/v$a;

    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/material3/pulltorefresh/v;->j()Landroidx/compose/runtime/saveable/d0;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 34
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    if-ne v1, v2, :cond_1

    .line 40
    new-instance v1, Landroidx/compose/material3/pulltorefresh/p;

    .line 42
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 45
    invoke-interface {p0, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 48
    :cond_1
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 50
    const/16 v2, 0x180

    .line 52
    invoke-static {p1, v0, v1, p0, v2}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Landroidx/compose/material3/pulltorefresh/v;

    .line 58
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_2

    .line 64
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 67
    :cond_2
    return-object p0
.end method

.method private static final z()Landroidx/compose/material3/pulltorefresh/v;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/pulltorefresh/v;

    .line 3
    invoke-direct {v0}, Landroidx/compose/material3/pulltorefresh/v;-><init>()V

    .line 6
    return-object v0
.end method
