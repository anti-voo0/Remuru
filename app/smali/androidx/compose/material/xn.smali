.class public final Landroidx/compose/material/xn;
.super Ljava/lang/Object;
.source "TabRow.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,491:1\n70#2,6:492\n34#2,6:498\n34#2,6:504\n150#2,3:510\n34#2,6:513\n153#2:519\n168#2,13:520\n34#2,6:541\n34#2,6:547\n34#2,6:553\n150#2,3:559\n34#2,6:562\n153#2:568\n34#2,6:569\n1#3:533\n68#4:534\n1047#5,6:535\n1047#5,3:582\n1050#5,3:586\n1047#5,6:589\n1047#5,6:595\n615#6:575\n612#6,6:576\n613#7:585\n113#8:601\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n*L\n168#1:492,6\n172#1:498,6\n178#1:504,6\n158#1:510,3\n158#1:513,6\n158#1:519\n162#1:520,13\n271#1:541,6\n279#1:547,6\n294#1:553,6\n257#1:559,3\n257#1:562,6\n257#1:568\n261#1:569,6\n165#1:534\n152#1:535,6\n240#1:582,3\n240#1:586,3\n242#1:589,6\n251#1:595,6\n240#1:575\n240#1:576,6\n240#1:585\n486#1:601\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000R\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u001a\u009c\u0001\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u000423\u0008\u0002\u0010\u0010\u001a-\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u000c\u0012\u0004\u0012\u00020\r0\u0007\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008\u000f2\u0018\u0008\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008\u000f2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008\u000fH\u0007\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\u00a6\u0001\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0017\u001a\u00020\u001623\u0008\u0002\u0010\u0010\u001a-\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\t0\u0008\u00a2\u0006\u000c\u0008\n\u0012\u0008\u0008\u000b\u0012\u0004\u0008\u0008(\u000c\u0012\u0004\u0012\u00020\r0\u0007\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008\u000f2\u0018\u0008\u0002\u0010\u0012\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008\u000f2\u0016\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\r0\u0011\u00a2\u0006\u0002\u0008\u000e\u00a2\u0006\u0002\u0008\u000fH\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\"\u001a\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010 \u00a8\u0006\""
    }
    d2 = {
        "",
        "selectedTabIndex",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/graphics/h2;",
        "backgroundColor",
        "contentColor",
        "Lkotlin/Function1;",
        "",
        "Landroidx/compose/material/fn;",
        "Lkotlin/ParameterName;",
        "name",
        "tabPositions",
        "",
        "Landroidx/compose/runtime/q;",
        "Landroidx/compose/ui/n0;",
        "indicator",
        "Lkotlin/Function0;",
        "divider",
        "tabs",
        "t",
        "(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/ui/unit/i;",
        "edgePadding",
        "m",
        "(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "a",
        "F",
        "ScrollableTabRowMinimumTabWidth",
        "Landroidx/compose/animation/core/n;",
        "",
        "b",
        "Landroidx/compose/animation/core/n;",
        "ScrollableTabRowScrollSpec",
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
        "SMAP\nTabRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 7 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 8 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,491:1\n70#2,6:492\n34#2,6:498\n34#2,6:504\n150#2,3:510\n34#2,6:513\n153#2:519\n168#2,13:520\n34#2,6:541\n34#2,6:547\n34#2,6:553\n150#2,3:559\n34#2,6:562\n153#2:568\n34#2,6:569\n1#3:533\n68#4:534\n1047#5,6:535\n1047#5,3:582\n1050#5,3:586\n1047#5,6:589\n1047#5,6:595\n615#6:575\n612#6,6:576\n613#7:585\n113#8:601\n*S KotlinDebug\n*F\n+ 1 TabRow.kt\nandroidx/compose/material/TabRowKt\n*L\n168#1:492,6\n172#1:498,6\n178#1:504,6\n158#1:510,3\n158#1:513,6\n158#1:519\n162#1:520,13\n271#1:541,6\n279#1:547,6\n294#1:553,6\n257#1:559,3\n257#1:562,6\n257#1:568\n261#1:569,6\n165#1:534\n152#1:535,6\n240#1:582,3\n240#1:586,3\n242#1:589,6\n251#1:595,6\n240#1:575\n240#1:576,6\n240#1:585\n486#1:601\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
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
    .line 1
    const/16 v0, 0x5a

    .line 3
    int-to-float v0, v0

    .line 4
    sput v0, Landroidx/compose/material/xn;->a:F

    .line 6
    invoke-static {}, Landroidx/compose/animation/core/v0;->d()Landroidx/compose/animation/core/l0;

    .line 9
    move-result-object v0

    .line 10
    const/4 v1, 0x2

    .line 11
    const/4 v2, 0x0

    .line 12
    const/16 v3, 0xfa

    .line 14
    const/4 v4, 0x0

    .line 15
    invoke-static {v3, v4, v0, v1, v2}, Landroidx/compose/animation/core/o;->t(IILandroidx/compose/animation/core/l0;ILjava/lang/Object;)Landroidx/compose/animation/core/a4;

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Landroidx/compose/material/xn;->b:Landroidx/compose/animation/core/n;

    .line 21
    return-void
.end method

.method public static final synthetic A()Landroidx/compose/animation/core/n;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/xn;->b:Landroidx/compose/animation/core/n;

    .line 3
    return-object v0
.end method

.method public static synthetic a(ILjava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/xn;->u(ILjava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ci;ILkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/material/xn;->p(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ci;ILkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/xn;->v(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic d(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material/xn;->z(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic e(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p13}, Landroidx/compose/material/xn;->s(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic f(Ljava/util/List;Landroidx/compose/ui/layout/n3;Lkotlin/jvm/functions/Function2;ILandroidx/compose/ui/unit/c;ILkotlin/jvm/functions/Function3;Ljava/util/List;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material/xn;->x(Ljava/util/List;Landroidx/compose/ui/layout/n3;Lkotlin/jvm/functions/Function2;ILandroidx/compose/ui/unit/c;ILkotlin/jvm/functions/Function3;Ljava/util/List;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic g(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p6}, Landroidx/compose/material/xn;->o(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic h(Lkotlin/jvm/functions/Function3;Ljava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/xn;->r(Lkotlin/jvm/functions/Function3;Ljava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic i(Lkotlin/jvm/functions/Function3;Ljava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/xn;->y(Lkotlin/jvm/functions/Function3;Ljava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(ILjava/util/List;Landroidx/compose/ui/layout/n3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ci;ILandroidx/compose/ui/unit/c;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material/xn;->q(ILjava/util/List;Landroidx/compose/ui/layout/n3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ci;ILandroidx/compose/ui/unit/c;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic k(ILjava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/xn;->n(ILjava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/material/xn;->w(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final m(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 24
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p9    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p10    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3a3a
        key = -0x4cfb6fcf
        startOffset = 0x2be6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/ui/n0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/ui/g0;",
            "JJF",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/util/List<",
            "Landroidx/compose/material/fn;",
            ">;-",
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
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move/from16 v11, p11

    .line 5
    const v0, -0x4cfb6fcf

    .line 8
    move-object/from16 v2, p10

    .line 10
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v2

    .line 14
    and-int/lit8 v3, v11, 0x6

    .line 16
    if-nez v3, :cond_1

    .line 18
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->T(I)Z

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
    move v3, v11

    .line 30
    :goto_1
    and-int/lit8 v4, p12, 0x2

    .line 32
    if-eqz v4, :cond_3

    .line 34
    or-int/lit8 v3, v3, 0x30

    .line 36
    :cond_2
    move-object/from16 v5, p1

    .line 38
    goto :goto_3

    .line 39
    :cond_3
    and-int/lit8 v5, v11, 0x30

    .line 41
    if-nez v5, :cond_2

    .line 43
    move-object/from16 v5, p1

    .line 45
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 48
    move-result v6

    .line 49
    if-eqz v6, :cond_4

    .line 51
    const/16 v6, 0x20

    .line 53
    goto :goto_2

    .line 54
    :cond_4
    const/16 v6, 0x10

    .line 56
    :goto_2
    or-int/2addr v3, v6

    .line 57
    :goto_3
    and-int/lit16 v6, v11, 0x180

    .line 59
    if-nez v6, :cond_7

    .line 61
    and-int/lit8 v6, p12, 0x4

    .line 63
    if-nez v6, :cond_5

    .line 65
    move-wide/from16 v6, p2

    .line 67
    invoke-interface {v2, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 70
    move-result v8

    .line 71
    if-eqz v8, :cond_6

    .line 73
    const/16 v8, 0x100

    .line 75
    goto :goto_4

    .line 76
    :cond_5
    move-wide/from16 v6, p2

    .line 78
    :cond_6
    const/16 v8, 0x80

    .line 80
    :goto_4
    or-int/2addr v3, v8

    .line 81
    goto :goto_5

    .line 82
    :cond_7
    move-wide/from16 v6, p2

    .line 84
    :goto_5
    and-int/lit16 v8, v11, 0xc00

    .line 86
    if-nez v8, :cond_a

    .line 88
    and-int/lit8 v8, p12, 0x8

    .line 90
    if-nez v8, :cond_8

    .line 92
    move-wide/from16 v8, p4

    .line 94
    invoke-interface {v2, v8, v9}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 97
    move-result v10

    .line 98
    if-eqz v10, :cond_9

    .line 100
    const/16 v10, 0x800

    .line 102
    goto :goto_6

    .line 103
    :cond_8
    move-wide/from16 v8, p4

    .line 105
    :cond_9
    const/16 v10, 0x400

    .line 107
    :goto_6
    or-int/2addr v3, v10

    .line 108
    goto :goto_7

    .line 109
    :cond_a
    move-wide/from16 v8, p4

    .line 111
    :goto_7
    and-int/lit8 v10, p12, 0x10

    .line 113
    if-eqz v10, :cond_c

    .line 115
    or-int/lit16 v3, v3, 0x6000

    .line 117
    :cond_b
    move/from16 v12, p6

    .line 119
    goto :goto_9

    .line 120
    :cond_c
    and-int/lit16 v12, v11, 0x6000

    .line 122
    if-nez v12, :cond_b

    .line 124
    move/from16 v12, p6

    .line 126
    invoke-interface {v2, v12}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 129
    move-result v13

    .line 130
    if-eqz v13, :cond_d

    .line 132
    const/16 v13, 0x4000

    .line 134
    goto :goto_8

    .line 135
    :cond_d
    const/16 v13, 0x2000

    .line 137
    :goto_8
    or-int/2addr v3, v13

    .line 138
    :goto_9
    and-int/lit8 v13, p12, 0x20

    .line 140
    const/high16 v14, 0x30000

    .line 142
    if-eqz v13, :cond_f

    .line 144
    or-int/2addr v3, v14

    .line 145
    :cond_e
    move-object/from16 v14, p7

    .line 147
    goto :goto_b

    .line 148
    :cond_f
    and-int/2addr v14, v11

    .line 149
    if-nez v14, :cond_e

    .line 151
    move-object/from16 v14, p7

    .line 153
    invoke-interface {v2, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 156
    move-result v15

    .line 157
    if-eqz v15, :cond_10

    .line 159
    const/high16 v15, 0x20000

    .line 161
    goto :goto_a

    .line 162
    :cond_10
    const/high16 v15, 0x10000

    .line 164
    :goto_a
    or-int/2addr v3, v15

    .line 165
    :goto_b
    and-int/lit8 v15, p12, 0x40

    .line 167
    const/high16 v16, 0x180000

    .line 169
    if-eqz v15, :cond_11

    .line 171
    or-int v3, v3, v16

    .line 173
    move-object/from16 v0, p8

    .line 175
    goto :goto_d

    .line 176
    :cond_11
    and-int v17, v11, v16

    .line 178
    move-object/from16 v0, p8

    .line 180
    if-nez v17, :cond_13

    .line 182
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 185
    move-result v18

    .line 186
    if-eqz v18, :cond_12

    .line 188
    const/high16 v18, 0x100000

    .line 190
    goto :goto_c

    .line 191
    :cond_12
    const/high16 v18, 0x80000

    .line 193
    :goto_c
    or-int v3, v3, v18

    .line 195
    :cond_13
    :goto_d
    const/high16 v18, 0xc00000

    .line 197
    and-int v18, v11, v18

    .line 199
    move-object/from16 v0, p9

    .line 201
    if-nez v18, :cond_15

    .line 203
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 206
    move-result v18

    .line 207
    if-eqz v18, :cond_14

    .line 209
    const/high16 v18, 0x800000

    .line 211
    goto :goto_e

    .line 212
    :cond_14
    const/high16 v18, 0x400000

    .line 214
    :goto_e
    or-int v3, v3, v18

    .line 216
    :cond_15
    const v18, 0x492493

    .line 219
    and-int v0, v3, v18

    .line 221
    move/from16 p10, v4

    .line 223
    const v4, 0x492492

    .line 226
    const/4 v5, 0x1

    .line 227
    if-eq v0, v4, :cond_16

    .line 229
    move v0, v5

    .line 230
    goto :goto_f

    .line 231
    :cond_16
    const/4 v0, 0x0

    .line 232
    :goto_f
    and-int/lit8 v4, v3, 0x1

    .line 234
    invoke-interface {v2, v0, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 237
    move-result v0

    .line 238
    if-eqz v0, :cond_23

    .line 240
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 243
    and-int/lit8 v0, v11, 0x1

    .line 245
    const/16 v4, 0x36

    .line 247
    if-eqz v0, :cond_1a

    .line 249
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 252
    move-result v0

    .line 253
    if-eqz v0, :cond_17

    .line 255
    goto :goto_11

    .line 256
    :cond_17
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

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
    move-object/from16 v13, p8

    .line 273
    move v10, v12

    .line 274
    move-object v0, v14

    .line 275
    move-object/from16 v12, p1

    .line 277
    :goto_10
    move-wide v14, v6

    .line 278
    move/from16 v7, v16

    .line 280
    const v6, -0x4cfb6fcf

    .line 283
    move-wide/from16 v16, v8

    .line 285
    goto :goto_15

    .line 286
    :cond_1a
    :goto_11
    if-eqz p10, :cond_1b

    .line 288
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 290
    goto :goto_12

    .line 291
    :cond_1b
    move-object/from16 v0, p1

    .line 293
    :goto_12
    and-int/lit8 v18, p12, 0x4

    .line 295
    if-eqz v18, :cond_1c

    .line 297
    sget-object v6, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 299
    const/4 v7, 0x6

    .line 300
    invoke-virtual {v6, v2, v7}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 303
    move-result-object v6

    .line 304
    invoke-static {v6}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 307
    move-result-wide v6

    .line 308
    and-int/lit16 v3, v3, -0x381

    .line 310
    :cond_1c
    and-int/lit8 v18, p12, 0x8

    .line 312
    if-eqz v18, :cond_1d

    .line 314
    shr-int/lit8 v8, v3, 0x6

    .line 316
    and-int/lit8 v8, v8, 0xe

    .line 318
    invoke-static {v6, v7, v2, v8}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 321
    move-result-wide v8

    .line 322
    and-int/lit16 v3, v3, -0x1c01

    .line 324
    :cond_1d
    if-eqz v10, :cond_1e

    .line 326
    sget-object v10, Landroidx/compose/material/kn;->a:Landroidx/compose/material/kn;

    .line 328
    invoke-virtual {v10}, Landroidx/compose/material/kn;->k()F

    .line 331
    move-result v10

    .line 332
    goto :goto_13

    .line 333
    :cond_1e
    move v10, v12

    .line 334
    :goto_13
    if-eqz v13, :cond_1f

    .line 336
    new-instance v12, Landroidx/compose/material/ln;

    .line 338
    invoke-direct {v12, v1}, Landroidx/compose/material/ln;-><init>(I)V

    .line 341
    const v13, -0xdee7834

    .line 344
    invoke-static {v13, v5, v12, v2, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 347
    move-result-object v12

    .line 348
    goto :goto_14

    .line 349
    :cond_1f
    move-object v12, v14

    .line 350
    :goto_14
    if-eqz v15, :cond_20

    .line 352
    sget-object v13, Landroidx/compose/material/z6;->a:Landroidx/compose/material/z6;

    .line 354
    invoke-virtual {v13}, Landroidx/compose/material/z6;->d()Lkotlin/jvm/functions/Function2;

    .line 357
    move-result-object v13

    .line 358
    move-object v14, v12

    .line 359
    move-object v12, v0

    .line 360
    move-object v0, v14

    .line 361
    goto :goto_10

    .line 362
    :cond_20
    move-object v13, v12

    .line 363
    move-object v12, v0

    .line 364
    move-object v0, v13

    .line 365
    move-object/from16 v13, p8

    .line 367
    goto :goto_10

    .line 368
    :goto_15
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 371
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 374
    move-result v8

    .line 375
    if-eqz v8, :cond_21

    .line 377
    const/4 v8, -0x1

    .line 378
    const-string v9, "androidx.compose.material.ScrollableTabRow (TabRow.kt:236)"

    .line 380
    invoke-static {v6, v3, v8, v9}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 383
    :cond_21
    new-instance v6, Landroidx/compose/material/on;

    .line 385
    move-object/from16 p3, p9

    .line 387
    move-object/from16 p5, v0

    .line 389
    move/from16 p6, v1

    .line 391
    move-object/from16 p1, v6

    .line 393
    move/from16 p2, v10

    .line 395
    move-object/from16 p4, v13

    .line 397
    invoke-direct/range {p1 .. p6}, Landroidx/compose/material/on;-><init>(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;I)V

    .line 400
    move-object/from16 v1, p4

    .line 402
    const v8, -0x5de31a8b

    .line 405
    invoke-static {v8, v5, v6, v2, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 408
    move-result-object v20

    .line 409
    shr-int/lit8 v4, v3, 0x3

    .line 411
    and-int/lit8 v4, v4, 0xe

    .line 413
    or-int/2addr v4, v7

    .line 414
    and-int/lit16 v5, v3, 0x380

    .line 416
    or-int/2addr v4, v5

    .line 417
    and-int/lit16 v3, v3, 0x1c00

    .line 419
    or-int v22, v4, v3

    .line 421
    const/16 v18, 0x0

    .line 423
    const/16 v19, 0x0

    .line 425
    const/4 v13, 0x0

    .line 426
    const/16 v23, 0x32

    .line 428
    move-object/from16 v21, v2

    .line 430
    invoke-static/range {v12 .. v23}, Landroidx/compose/material/il;->j(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 433
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 436
    move-result v2

    .line 437
    if-eqz v2, :cond_22

    .line 439
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 442
    :cond_22
    move-object v8, v0

    .line 443
    move-object v9, v1

    .line 444
    move v7, v10

    .line 445
    move-object v2, v12

    .line 446
    move-wide v3, v14

    .line 447
    move-wide/from16 v5, v16

    .line 449
    goto :goto_16

    .line 450
    :cond_23
    move-object/from16 v21, v2

    .line 452
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->E()V

    .line 455
    move-object/from16 v2, p1

    .line 457
    move-wide v3, v6

    .line 458
    move-wide v5, v8

    .line 459
    move v7, v12

    .line 460
    move-object v8, v14

    .line 461
    move-object/from16 v9, p8

    .line 463
    :goto_16
    invoke-interface/range {v21 .. v21}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 466
    move-result-object v13

    .line 467
    if-eqz v13, :cond_24

    .line 469
    new-instance v0, Landroidx/compose/material/pn;

    .line 471
    move/from16 v1, p0

    .line 473
    move-object/from16 v10, p9

    .line 475
    move/from16 v12, p12

    .line 477
    invoke-direct/range {v0 .. v12}, Landroidx/compose/material/pn;-><init>(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;II)V

    .line 480
    check-cast v13, Landroidx/compose/runtime/m6;

    .line 482
    invoke-virtual {v13, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 485
    :cond_24
    return-void
.end method

.method private static final n(ILjava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2ddc
        key = -0xdee7834
        startOffset = 0x2d5f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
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
    const-string v1, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:232)"

    .line 10
    const v2, -0xdee7834

    .line 13
    invoke-static {v2, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object v3, Landroidx/compose/material/kn;->a:Landroidx/compose/material/kn;

    .line 18
    sget-object p3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 20
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Landroidx/compose/material/fn;

    .line 26
    invoke-virtual {v3, p3, p0}, Landroidx/compose/material/kn;->l(Landroidx/compose/ui/g0;Landroidx/compose/material/fn;)Landroidx/compose/ui/g0;

    .line 29
    move-result-object v4

    .line 30
    const/16 v9, 0xc00

    .line 32
    const/4 v10, 0x6

    .line 33
    const/4 v5, 0x0

    .line 34
    const-wide/16 v6, 0x0

    .line 36
    move-object v8, p2

    .line 37
    invoke-virtual/range {v3 .. v10}, Landroidx/compose/material/kn;->g(Landroidx/compose/ui/g0;FJLandroidx/compose/runtime/h0;II)V

    .line 40
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_1

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 49
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    return-object p0
.end method

.method private static final o(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 17
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3a38
        key = -0x5de31a8b
        startOffset = 0x2ec7
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p5

    .line 3
    move/from16 v1, p6

    .line 5
    and-int/lit8 v2, v1, 0x3

    .line 7
    const/4 v3, 0x1

    .line 8
    const/4 v4, 0x0

    .line 9
    const/4 v5, 0x2

    .line 10
    if-eq v2, v5, :cond_0

    .line 12
    move v2, v3

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    move v2, v4

    .line 15
    :goto_0
    and-int/lit8 v6, v1, 0x1

    .line 17
    invoke-interface {v0, v2, v6}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_7

    .line 23
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_1

    .line 29
    const-string v2, "androidx.compose.material.ScrollableTabRow.<anonymous> (TabRow.kt:238)"

    .line 31
    const v6, -0x5de31a8b

    .line 34
    const/4 v7, -0x1

    .line 35
    invoke-static {v6, v1, v7, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 38
    :cond_1
    invoke-static {v4, v0, v4, v3}, Landroidx/compose/foundation/b6;->f(ILandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/m6;

    .line 41
    move-result-object v9

    .line 42
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 45
    move-result-object v1

    .line 46
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 48
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 51
    move-result-object v6

    .line 52
    if-ne v1, v6, :cond_2

    .line 54
    sget-object v1, Lkotlin/coroutines/EmptyCoroutineContext;->a:Lkotlin/coroutines/EmptyCoroutineContext;

    .line 56
    invoke-static {v1, v0}, Landroidx/compose/runtime/y1;->o(Lkotlin/coroutines/CoroutineContext;Landroidx/compose/runtime/h0;)Lkotlinx/coroutines/r0;

    .line 59
    move-result-object v1

    .line 60
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 63
    :cond_2
    check-cast v1, Lkotlinx/coroutines/r0;

    .line 65
    invoke-interface {v0, v9}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 68
    move-result v6

    .line 69
    invoke-interface {v0, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 72
    move-result v7

    .line 73
    or-int/2addr v6, v7

    .line 74
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 77
    move-result-object v7

    .line 78
    if-nez v6, :cond_3

    .line 80
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 83
    move-result-object v6

    .line 84
    if-ne v7, v6, :cond_4

    .line 86
    :cond_3
    new-instance v7, Landroidx/compose/material/ci;

    .line 88
    invoke-direct {v7, v9, v1}, Landroidx/compose/material/ci;-><init>(Landroidx/compose/foundation/m6;Lkotlinx/coroutines/r0;)V

    .line 91
    invoke-interface {v0, v7}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 94
    :cond_4
    check-cast v7, Landroidx/compose/material/ci;

    .line 96
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 98
    const/4 v6, 0x0

    .line 99
    const/4 v8, 0x0

    .line 100
    invoke-static {v1, v6, v3, v8}, Landroidx/compose/foundation/layout/u9;->h(Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 103
    move-result-object v1

    .line 104
    sget-object v3, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 106
    invoke-virtual {v3}, Landroidx/compose/ui/e$a;->o()Landroidx/compose/ui/e;

    .line 109
    move-result-object v3

    .line 110
    invoke-static {v1, v3, v4, v5, v8}, Landroidx/compose/foundation/layout/u9;->H(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 113
    move-result-object v8

    .line 114
    const/4 v11, 0x0

    .line 115
    const/4 v12, 0x0

    .line 116
    const/4 v10, 0x0

    .line 117
    const/16 v13, 0xe

    .line 119
    const/4 v14, 0x0

    .line 120
    invoke-static/range {v8 .. v14}, Landroidx/compose/foundation/b6;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/m6;ZLandroidx/compose/foundation/gestures/y2;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 123
    move-result-object v1

    .line 124
    invoke-static {v1}, Landroidx/compose/foundation/selection/c;->b(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 127
    move-result-object v1

    .line 128
    invoke-static {v1}, Landroidx/compose/ui/draw/l;->b(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 131
    move-result-object v1

    .line 132
    move/from16 v11, p0

    .line 134
    invoke-interface {v0, v11}, Landroidx/compose/runtime/h0;->R(F)Z

    .line 137
    move-result v3

    .line 138
    move-object/from16 v12, p1

    .line 140
    invoke-interface {v0, v12}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 143
    move-result v5

    .line 144
    or-int/2addr v3, v5

    .line 145
    move-object/from16 v13, p2

    .line 147
    invoke-interface {v0, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 150
    move-result v5

    .line 151
    or-int/2addr v3, v5

    .line 152
    move-object/from16 v5, p3

    .line 154
    invoke-interface {v0, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 157
    move-result v6

    .line 158
    or-int/2addr v3, v6

    .line 159
    invoke-interface {v0, v7}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 162
    move-result v6

    .line 163
    or-int/2addr v3, v6

    .line 164
    move/from16 v15, p4

    .line 166
    invoke-interface {v0, v15}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 169
    move-result v6

    .line 170
    or-int/2addr v3, v6

    .line 171
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 174
    move-result-object v6

    .line 175
    if-nez v3, :cond_5

    .line 177
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 180
    move-result-object v2

    .line 181
    if-ne v6, v2, :cond_6

    .line 183
    :cond_5
    new-instance v10, Landroidx/compose/material/tn;

    .line 185
    move-object/from16 v16, v5

    .line 187
    move-object v14, v7

    .line 188
    invoke-direct/range {v10 .. v16}, Landroidx/compose/material/tn;-><init>(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ci;ILkotlin/jvm/functions/Function3;)V

    .line 191
    invoke-interface {v0, v10}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 194
    move-object v6, v10

    .line 195
    :cond_6
    check-cast v6, Lkotlin/jvm/functions/Function2;

    .line 197
    invoke-static {v1, v6, v0, v4, v4}, Landroidx/compose/ui/layout/k3;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 200
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 203
    move-result v0

    .line 204
    if-eqz v0, :cond_8

    .line 206
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 209
    goto :goto_1

    .line 210
    :cond_7
    invoke-interface {v0}, Landroidx/compose/runtime/h0;->E()V

    .line 213
    :cond_8
    :goto_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 215
    return-object v0
.end method

.method private static final p(FLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ci;ILkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p6

    .line 3
    sget v1, Landroidx/compose/material/xn;->a:F

    .line 5
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 8
    move-result v4

    .line 9
    move/from16 v1, p0

    .line 11
    invoke-interface {v0, v1}, Landroidx/compose/ui/unit/e;->f8(F)I

    .line 14
    move-result v1

    .line 15
    invoke-virtual/range {p7 .. p7}, Landroidx/compose/ui/unit/c;->x()J

    .line 18
    move-result-wide v2

    .line 19
    const/4 v6, 0x0

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v5, 0x0

    .line 22
    const/16 v8, 0xe

    .line 24
    const/4 v9, 0x0

    .line 25
    invoke-static/range {v2 .. v9}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 28
    move-result-wide v11

    .line 29
    sget-object v2, Landroidx/compose/material/yn;->Tabs:Landroidx/compose/material/yn;

    .line 31
    move-object/from16 v3, p1

    .line 33
    invoke-interface {v0, v2, v3}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 36
    move-result-object v2

    .line 37
    new-instance v13, Ljava/util/ArrayList;

    .line 39
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 42
    move-result v3

    .line 43
    invoke-direct {v13, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 46
    move-object v3, v2

    .line 47
    check-cast v3, Ljava/util/Collection;

    .line 49
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 52
    move-result v3

    .line 53
    const/4 v4, 0x0

    .line 54
    move v14, v4

    .line 55
    :goto_0
    if-ge v14, v3, :cond_0

    .line 57
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    move-result-object v5

    .line 61
    move-object v10, v5

    .line 62
    check-cast v10, Landroidx/compose/ui/layout/e1;

    .line 64
    const/4 v15, 0x1

    .line 65
    invoke-static/range {v10 .. v15}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 68
    move-result v14

    .line 69
    goto :goto_0

    .line 70
    :cond_0
    new-instance v8, Lkotlin/jvm/internal/Ref$IntRef;

    .line 72
    invoke-direct {v8}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 75
    mul-int/lit8 v2, v1, 0x2

    .line 77
    iput v2, v8, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 79
    new-instance v9, Lkotlin/jvm/internal/Ref$IntRef;

    .line 81
    invoke-direct {v9}, Lkotlin/jvm/internal/Ref$IntRef;-><init>()V

    .line 84
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 87
    move-result v2

    .line 88
    :goto_1
    if-ge v4, v2, :cond_1

    .line 90
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object v3

    .line 94
    check-cast v3, Landroidx/compose/ui/layout/t2;

    .line 96
    iget v5, v8, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 98
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 101
    move-result v6

    .line 102
    add-int/2addr v6, v5

    .line 103
    iput v6, v8, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 105
    iget v5, v9, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 107
    invoke-virtual {v3}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 110
    move-result v3

    .line 111
    invoke-static {v5, v3}, Ljava/lang/Math;->max(II)I

    .line 114
    move-result v3

    .line 115
    iput v3, v9, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 117
    add-int/lit8 v4, v4, 0x1

    .line 119
    goto :goto_1

    .line 120
    :cond_1
    iget v11, v8, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 122
    iget v12, v9, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 124
    new-instance v4, Landroidx/compose/material/un;

    .line 126
    move-object/from16 v5, p3

    .line 128
    move/from16 v6, p4

    .line 130
    move-object/from16 v10, p5

    .line 132
    move-object/from16 v7, p7

    .line 134
    move-object v3, v0

    .line 135
    move-object v0, v4

    .line 136
    move-object v2, v13

    .line 137
    move-object/from16 v4, p2

    .line 139
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material/un;-><init>(ILjava/util/List;Landroidx/compose/ui/layout/n3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ci;ILandroidx/compose/ui/unit/c;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/functions/Function3;)V

    .line 142
    const/4 v6, 0x0

    .line 143
    const/4 v3, 0x0

    .line 144
    const/4 v5, 0x4

    .line 145
    move-object v4, v0

    .line 146
    move v1, v11

    .line 147
    move v2, v12

    .line 148
    move-object/from16 v0, p6

    .line 150
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 153
    move-result-object v0

    .line 154
    return-object v0
.end method

.method private static final q(ILjava/util/List;Landroidx/compose/ui/layout/n3;Lkotlin/jvm/functions/Function2;Landroidx/compose/material/ci;ILandroidx/compose/ui/unit/c;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/internal/Ref$IntRef;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 22

    .prologue
    .line 1
    move-object/from16 v0, p1

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object/from16 v2, p7

    .line 7
    move-object/from16 v3, p8

    .line 9
    new-instance v4, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 14
    move-object v5, v0

    .line 15
    check-cast v5, Ljava/util/Collection;

    .line 17
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 20
    move-result v5

    .line 21
    const/4 v6, 0x0

    .line 22
    move/from16 v10, p0

    .line 24
    move v7, v6

    .line 25
    :goto_0
    if-ge v7, v5, :cond_0

    .line 27
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 30
    move-result-object v8

    .line 31
    move-object v9, v8

    .line 32
    check-cast v9, Landroidx/compose/ui/layout/t2;

    .line 34
    const/4 v11, 0x0

    .line 35
    const/4 v12, 0x0

    .line 36
    const/4 v13, 0x4

    .line 37
    const/4 v14, 0x0

    .line 38
    move-object/from16 v8, p10

    .line 40
    invoke-static/range {v8 .. v14}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 43
    new-instance v8, Landroidx/compose/material/fn;

    .line 45
    invoke-interface {v1, v10}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 48
    move-result v11

    .line 49
    invoke-virtual {v9}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 52
    move-result v12

    .line 53
    invoke-interface {v1, v12}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 56
    move-result v12

    .line 57
    const/4 v13, 0x0

    .line 58
    invoke-direct {v8, v11, v12, v13}, Landroidx/compose/material/fn;-><init>(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 61
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    invoke-virtual {v9}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 67
    move-result v8

    .line 68
    add-int/2addr v10, v8

    .line 69
    add-int/lit8 v7, v7, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    sget-object v0, Landroidx/compose/material/yn;->Divider:Landroidx/compose/material/yn;

    .line 74
    move-object/from16 v5, p3

    .line 76
    invoke-interface {v1, v0, v5}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 79
    move-result-object v0

    .line 80
    move-object v5, v0

    .line 81
    check-cast v5, Ljava/util/Collection;

    .line 83
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 86
    move-result v5

    .line 87
    move v7, v6

    .line 88
    :goto_1
    if-ge v7, v5, :cond_1

    .line 90
    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 93
    move-result-object v8

    .line 94
    check-cast v8, Landroidx/compose/ui/layout/e1;

    .line 96
    invoke-virtual/range {p6 .. p6}, Landroidx/compose/ui/unit/c;->x()J

    .line 99
    move-result-wide v9

    .line 100
    iget v11, v2, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 102
    const/4 v13, 0x0

    .line 103
    const/4 v14, 0x0

    .line 104
    const/16 v15, 0x8

    .line 106
    const/16 v16, 0x0

    .line 108
    move v12, v11

    .line 109
    invoke-static/range {v9 .. v16}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 112
    move-result-wide v9

    .line 113
    invoke-interface {v8, v9, v10}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 116
    move-result-object v16

    .line 117
    iget v8, v3, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 119
    invoke-virtual/range {v16 .. v16}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 122
    move-result v9

    .line 123
    sub-int v18, v8, v9

    .line 125
    const/16 v17, 0x0

    .line 127
    const/16 v19, 0x0

    .line 129
    const/16 v20, 0x4

    .line 131
    const/16 v21, 0x0

    .line 133
    move-object/from16 v15, p10

    .line 135
    invoke-static/range {v15 .. v21}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 138
    add-int/lit8 v7, v7, 0x1

    .line 140
    goto :goto_1

    .line 141
    :cond_1
    sget-object v0, Landroidx/compose/material/yn;->Indicator:Landroidx/compose/material/yn;

    .line 143
    new-instance v5, Landroidx/compose/material/nn;

    .line 145
    move-object/from16 v7, p9

    .line 147
    invoke-direct {v5, v7, v4}, Landroidx/compose/material/nn;-><init>(Lkotlin/jvm/functions/Function3;Ljava/util/List;)V

    .line 150
    new-instance v7, Landroidx/compose/runtime/internal/z;

    .line 152
    const v8, -0x2933d4e

    .line 155
    const/4 v9, 0x1

    .line 156
    invoke-direct {v7, v8, v9, v5}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 159
    invoke-interface {v1, v0, v7}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 162
    move-result-object v0

    .line 163
    move-object v5, v0

    .line 164
    check-cast v5, Ljava/util/Collection;

    .line 166
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 169
    move-result v5

    .line 170
    :goto_2
    if-ge v6, v5, :cond_2

    .line 172
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 175
    move-result-object v7

    .line 176
    check-cast v7, Landroidx/compose/ui/layout/e1;

    .line 178
    sget-object v8, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 180
    iget v9, v2, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 182
    iget v10, v3, Lkotlin/jvm/internal/Ref$IntRef;->a:I

    .line 184
    invoke-virtual {v8, v9, v10}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 187
    move-result-wide v8

    .line 188
    invoke-interface {v7, v8, v9}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 191
    move-result-object v16

    .line 192
    const/16 v18, 0x0

    .line 194
    const/16 v19, 0x0

    .line 196
    const/16 v17, 0x0

    .line 198
    const/16 v20, 0x4

    .line 200
    const/16 v21, 0x0

    .line 202
    move-object/from16 v15, p10

    .line 204
    invoke-static/range {v15 .. v21}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 207
    add-int/lit8 v6, v6, 0x1

    .line 209
    goto :goto_2

    .line 210
    :cond_2
    move/from16 v6, p0

    .line 212
    move-object/from16 v7, p4

    .line 214
    move/from16 v8, p5

    .line 216
    invoke-virtual {v7, v1, v6, v4, v8}, Landroidx/compose/material/ci;->c(Landroidx/compose/ui/unit/e;ILjava/util/List;I)V

    .line 219
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 221
    return-object v0
.end method

.method private static final r(Lkotlin/jvm/functions/Function3;Ljava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3878
        key = -0x2933d4e
        startOffset = 0x385d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p3, 0x1

    .line 12
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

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
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.material.ScrollableTabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:292)"

    .line 27
    const v3, -0x2933d4e

    .line 30
    invoke-static {v3, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object p3

    .line 37
    invoke-interface {p0, p1, p2, p3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_3

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 53
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    return-object p0
.end method

.method private static final s(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 14

    .prologue
    .line 1
    or-int/lit8 v0, p10, 0x1

    .line 3
    invoke-static {v0}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result v12

    .line 7
    move v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-wide/from16 v3, p2

    .line 11
    move-wide/from16 v5, p4

    .line 13
    move/from16 v7, p6

    .line 15
    move-object/from16 v8, p7

    .line 17
    move-object/from16 v9, p8

    .line 19
    move-object/from16 v10, p9

    .line 21
    move/from16 v13, p11

    .line 23
    move-object/from16 v11, p12

    .line 25
    invoke-static/range {v1 .. v13}, Landroidx/compose/material/xn;->m(ILandroidx/compose/ui/g0;JJFLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 28
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p0
.end method

.method public static final t(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 25
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x221a
        key = 0x6bf9fe0
        startOffset = 0x19de
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/ui/n0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/compose/ui/g0;",
            "JJ",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/util/List<",
            "Landroidx/compose/material/fn;",
            ">;-",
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
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v1, p0

    .line 3
    move-object/from16 v9, p8

    .line 5
    move/from16 v10, p10

    .line 7
    const v0, 0x6bf9fe0

    .line 10
    move-object/from16 v2, p9

    .line 12
    invoke-interface {v2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 15
    move-result-object v2

    .line 16
    and-int/lit8 v3, v10, 0x6

    .line 18
    if-nez v3, :cond_1

    .line 20
    invoke-interface {v2, v1}, Landroidx/compose/runtime/h0;->T(I)Z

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
    or-int/2addr v3, v10

    .line 30
    goto :goto_1

    .line 31
    :cond_1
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
    invoke-interface {v2, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    invoke-interface {v2, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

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
    if-nez v8, :cond_9

    .line 90
    and-int/lit8 v8, p11, 0x8

    .line 92
    move-wide/from16 v11, p4

    .line 94
    if-nez v8, :cond_8

    .line 96
    invoke-interface {v2, v11, v12}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 99
    move-result v8

    .line 100
    if-eqz v8, :cond_8

    .line 102
    const/16 v8, 0x800

    .line 104
    goto :goto_6

    .line 105
    :cond_8
    const/16 v8, 0x400

    .line 107
    :goto_6
    or-int/2addr v3, v8

    .line 108
    goto :goto_7

    .line 109
    :cond_9
    move-wide/from16 v11, p4

    .line 111
    :goto_7
    and-int/lit8 v8, p11, 0x10

    .line 113
    if-eqz v8, :cond_b

    .line 115
    or-int/lit16 v3, v3, 0x6000

    .line 117
    :cond_a
    move-object/from16 v13, p6

    .line 119
    goto :goto_9

    .line 120
    :cond_b
    and-int/lit16 v13, v10, 0x6000

    .line 122
    if-nez v13, :cond_a

    .line 124
    move-object/from16 v13, p6

    .line 126
    invoke-interface {v2, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 129
    move-result v14

    .line 130
    if-eqz v14, :cond_c

    .line 132
    const/16 v14, 0x4000

    .line 134
    goto :goto_8

    .line 135
    :cond_c
    const/16 v14, 0x2000

    .line 137
    :goto_8
    or-int/2addr v3, v14

    .line 138
    :goto_9
    and-int/lit8 v14, p11, 0x20

    .line 140
    const/high16 v15, 0x30000

    .line 142
    if-eqz v14, :cond_e

    .line 144
    or-int/2addr v3, v15

    .line 145
    :cond_d
    move-object/from16 v15, p7

    .line 147
    goto :goto_b

    .line 148
    :cond_e
    and-int/2addr v15, v10

    .line 149
    if-nez v15, :cond_d

    .line 151
    move-object/from16 v15, p7

    .line 153
    invoke-interface {v2, v15}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 156
    move-result v16

    .line 157
    if-eqz v16, :cond_f

    .line 159
    const/high16 v16, 0x20000

    .line 161
    goto :goto_a

    .line 162
    :cond_f
    const/high16 v16, 0x10000

    .line 164
    :goto_a
    or-int v3, v3, v16

    .line 166
    :goto_b
    const/high16 v16, 0x180000

    .line 168
    and-int v17, v10, v16

    .line 170
    if-nez v17, :cond_11

    .line 172
    invoke-interface {v2, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 175
    move-result v17

    .line 176
    if-eqz v17, :cond_10

    .line 178
    const/high16 v17, 0x100000

    .line 180
    goto :goto_c

    .line 181
    :cond_10
    const/high16 v17, 0x80000

    .line 183
    :goto_c
    or-int v3, v3, v17

    .line 185
    :cond_11
    const v17, 0x92493

    .line 188
    and-int v0, v3, v17

    .line 190
    move/from16 p9, v4

    .line 192
    const v4, 0x92492

    .line 195
    const/4 v5, 0x1

    .line 196
    if-eq v0, v4, :cond_12

    .line 198
    move v0, v5

    .line 199
    goto :goto_d

    .line 200
    :cond_12
    const/4 v0, 0x0

    .line 201
    :goto_d
    and-int/lit8 v4, v3, 0x1

    .line 203
    invoke-interface {v2, v0, v4}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 206
    move-result v0

    .line 207
    if-eqz v0, :cond_1e

    .line 209
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->u0()V

    .line 212
    and-int/lit8 v0, v10, 0x1

    .line 214
    const/16 v4, 0x36

    .line 216
    if-eqz v0, :cond_17

    .line 218
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->H()Z

    .line 221
    move-result v0

    .line 222
    if-eqz v0, :cond_13

    .line 224
    goto :goto_f

    .line 225
    :cond_13
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->E()V

    .line 228
    and-int/lit8 v0, p11, 0x4

    .line 230
    if-eqz v0, :cond_14

    .line 232
    and-int/lit16 v3, v3, -0x381

    .line 234
    :cond_14
    and-int/lit8 v0, p11, 0x8

    .line 236
    if-eqz v0, :cond_15

    .line 238
    and-int/lit16 v3, v3, -0x1c01

    .line 240
    :cond_15
    move-object/from16 v0, p1

    .line 242
    move-object v8, v13

    .line 243
    :cond_16
    move-wide v13, v6

    .line 244
    move/from16 v7, v16

    .line 246
    move v6, v3

    .line 247
    move-object v3, v15

    .line 248
    :goto_e
    move-wide v15, v11

    .line 249
    goto :goto_12

    .line 250
    :cond_17
    :goto_f
    if-eqz p9, :cond_18

    .line 252
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 254
    goto :goto_10

    .line 255
    :cond_18
    move-object/from16 v0, p1

    .line 257
    :goto_10
    and-int/lit8 v17, p11, 0x4

    .line 259
    if-eqz v17, :cond_19

    .line 261
    sget-object v6, Landroidx/compose/material/sc;->a:Landroidx/compose/material/sc;

    .line 263
    const/4 v7, 0x6

    .line 264
    invoke-virtual {v6, v2, v7}, Landroidx/compose/material/sc;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material/a6;

    .line 267
    move-result-object v6

    .line 268
    invoke-static {v6}, Landroidx/compose/material/c6;->h(Landroidx/compose/material/a6;)J

    .line 271
    move-result-wide v6

    .line 272
    and-int/lit16 v3, v3, -0x381

    .line 274
    :cond_19
    and-int/lit8 v17, p11, 0x8

    .line 276
    if-eqz v17, :cond_1a

    .line 278
    shr-int/lit8 v11, v3, 0x6

    .line 280
    and-int/lit8 v11, v11, 0xe

    .line 282
    invoke-static {v6, v7, v2, v11}, Landroidx/compose/material/c6;->d(JLandroidx/compose/runtime/h0;I)J

    .line 285
    move-result-wide v11

    .line 286
    and-int/lit16 v3, v3, -0x1c01

    .line 288
    :cond_1a
    if-eqz v8, :cond_1b

    .line 290
    new-instance v8, Landroidx/compose/material/vn;

    .line 292
    invoke-direct {v8, v1}, Landroidx/compose/material/vn;-><init>(I)V

    .line 295
    const v13, 0x71116865

    .line 298
    invoke-static {v13, v5, v8, v2, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 301
    move-result-object v8

    .line 302
    goto :goto_11

    .line 303
    :cond_1b
    move-object v8, v13

    .line 304
    :goto_11
    if-eqz v14, :cond_16

    .line 306
    sget-object v13, Landroidx/compose/material/z6;->a:Landroidx/compose/material/z6;

    .line 308
    invoke-virtual {v13}, Landroidx/compose/material/z6;->c()Lkotlin/jvm/functions/Function2;

    .line 311
    move-result-object v13

    .line 312
    move-wide/from16 v23, v6

    .line 314
    move v6, v3

    .line 315
    move-object v3, v13

    .line 316
    move-wide/from16 v13, v23

    .line 318
    move/from16 v7, v16

    .line 320
    goto :goto_e

    .line 321
    :goto_12
    invoke-interface {v2}, Landroidx/compose/runtime/h0;->i0()V

    .line 324
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 327
    move-result v11

    .line 328
    if-eqz v11, :cond_1c

    .line 330
    const/4 v11, -0x1

    .line 331
    const-string v12, "androidx.compose.material.TabRow (TabRow.kt:145)"

    .line 333
    move/from16 p1, v7

    .line 335
    const v7, 0x6bf9fe0

    .line 338
    invoke-static {v7, v6, v11, v12}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 341
    goto :goto_13

    .line 342
    :cond_1c
    move/from16 p1, v7

    .line 344
    :goto_13
    invoke-static {v0}, Landroidx/compose/foundation/selection/c;->b(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 347
    move-result-object v11

    .line 348
    new-instance v7, Landroidx/compose/material/wn;

    .line 350
    invoke-direct {v7, v9, v3, v8}, Landroidx/compose/material/wn;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V

    .line 353
    const v12, -0x260df3e4

    .line 356
    invoke-static {v12, v5, v7, v2, v4}, Landroidx/compose/runtime/internal/a0;->e(IZLjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/g;

    .line 359
    move-result-object v19

    .line 360
    and-int/lit16 v4, v6, 0x380

    .line 362
    or-int v4, v4, p1

    .line 364
    and-int/lit16 v5, v6, 0x1c00

    .line 366
    or-int v21, v4, v5

    .line 368
    const/16 v17, 0x0

    .line 370
    const/16 v18, 0x0

    .line 372
    const/4 v12, 0x0

    .line 373
    const/16 v22, 0x32

    .line 375
    move-object/from16 v20, v2

    .line 377
    invoke-static/range {v11 .. v22}, Landroidx/compose/material/il;->j(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;JJLandroidx/compose/foundation/l1;FLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 380
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 383
    move-result v2

    .line 384
    if-eqz v2, :cond_1d

    .line 386
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 389
    :cond_1d
    move-object v2, v0

    .line 390
    move-object v7, v8

    .line 391
    move-wide v5, v15

    .line 392
    move-object v8, v3

    .line 393
    move-wide v3, v13

    .line 394
    goto :goto_14

    .line 395
    :cond_1e
    move-object/from16 v20, v2

    .line 397
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->E()V

    .line 400
    move-object/from16 v2, p1

    .line 402
    move-wide v3, v6

    .line 403
    move-wide v5, v11

    .line 404
    move-object v7, v13

    .line 405
    move-object v8, v15

    .line 406
    :goto_14
    invoke-interface/range {v20 .. v20}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 409
    move-result-object v12

    .line 410
    if-eqz v12, :cond_1f

    .line 412
    new-instance v0, Landroidx/compose/material/mn;

    .line 414
    move/from16 v11, p11

    .line 416
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material/mn;-><init>(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;II)V

    .line 419
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 421
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 424
    :cond_1f
    return-void
.end method

.method private static final u(ILjava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 11
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1b8c
        key = 0x71116865
        startOffset = 0x1b0f
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/y;
        applier = "androidx.compose.ui.UiComposable"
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
    const-string v1, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:141)"

    .line 10
    const v2, 0x71116865

    .line 13
    invoke-static {v2, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object v3, Landroidx/compose/material/kn;->a:Landroidx/compose/material/kn;

    .line 18
    sget-object p3, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 20
    invoke-interface {p1, p0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Landroidx/compose/material/fn;

    .line 26
    invoke-virtual {v3, p3, p0}, Landroidx/compose/material/kn;->l(Landroidx/compose/ui/g0;Landroidx/compose/material/fn;)Landroidx/compose/ui/g0;

    .line 29
    move-result-object v4

    .line 30
    const/16 v9, 0xc00

    .line 32
    const/4 v10, 0x6

    .line 33
    const/4 v5, 0x0

    .line 34
    const-wide/16 v6, 0x0

    .line 36
    move-object v8, p2

    .line 37
    invoke-virtual/range {v3 .. v10}, Landroidx/compose/material/kn;->g(Landroidx/compose/ui/g0;FJLandroidx/compose/runtime/h0;II)V

    .line 40
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_1

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 49
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 51
    return-object p0
.end method

.method private static final v(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 5
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x2218
        key = -0x260df3e4
        startOffset = 0x1ca8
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
    if-eqz v0, :cond_4

    .line 19
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    const-string v0, "androidx.compose.material.TabRow.<anonymous> (TabRow.kt:151)"

    .line 27
    const v1, -0x260df3e4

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
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 45
    move-result v0

    .line 46
    invoke-interface {p3, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    or-int/2addr v0, v1

    .line 51
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 54
    move-result v1

    .line 55
    or-int/2addr v0, v1

    .line 56
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 59
    move-result-object v1

    .line 60
    if-nez v0, :cond_2

    .line 62
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 64
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 67
    move-result-object v0

    .line 68
    if-ne v1, v0, :cond_3

    .line 70
    :cond_2
    new-instance v1, Landroidx/compose/material/qn;

    .line 72
    invoke-direct {v1, p0, p1, p2}, Landroidx/compose/material/qn;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;)V

    .line 75
    invoke-interface {p3, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 78
    :cond_3
    check-cast v1, Lkotlin/jvm/functions/Function2;

    .line 80
    const/4 p0, 0x6

    .line 81
    invoke-static {p4, v1, p3, p0, v2}, Landroidx/compose/ui/layout/k3;->a(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 84
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 87
    move-result p0

    .line 88
    if-eqz p0, :cond_5

    .line 90
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 93
    goto :goto_1

    .line 94
    :cond_4
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 97
    :cond_5
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 99
    return-object p0
.end method

.method private static final w(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/layout/n3;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/unit/c;->x()J

    .line 6
    move-result-wide v1

    .line 7
    invoke-static {v1, v2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 10
    move-result v1

    .line 11
    sget-object v2, Landroidx/compose/material/yn;->Tabs:Landroidx/compose/material/yn;

    .line 13
    move-object/from16 v3, p0

    .line 15
    invoke-interface {v0, v2, v3}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 22
    move-result v3

    .line 23
    div-int v4, v1, v3

    .line 25
    new-instance v12, Ljava/util/ArrayList;

    .line 27
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 30
    move-result v5

    .line 31
    invoke-direct {v12, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 34
    move-object v5, v2

    .line 35
    check-cast v5, Ljava/util/Collection;

    .line 37
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 40
    move-result v13

    .line 41
    const/4 v14, 0x0

    .line 42
    move v15, v14

    .line 43
    :goto_0
    if-ge v15, v13, :cond_0

    .line 45
    invoke-interface {v2, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 48
    move-result-object v5

    .line 49
    move-object/from16 v16, v5

    .line 51
    check-cast v16, Landroidx/compose/ui/layout/e1;

    .line 53
    move v6, v4

    .line 54
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/unit/c;->x()J

    .line 57
    move-result-wide v4

    .line 58
    const/4 v8, 0x0

    .line 59
    const/4 v9, 0x0

    .line 60
    const/16 v10, 0xc

    .line 62
    const/4 v11, 0x0

    .line 63
    move v7, v6

    .line 64
    invoke-static/range {v4 .. v11}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 67
    move-result-wide v4

    .line 68
    move v11, v6

    .line 69
    const/4 v10, 0x1

    .line 70
    move-wide v6, v4

    .line 71
    move-object v8, v12

    .line 72
    move v9, v15

    .line 73
    move-object/from16 v5, v16

    .line 75
    invoke-static/range {v5 .. v10}, Landroidx/compose/foundation/lazy/layout/h1;->a(Landroidx/compose/ui/layout/e1;JLjava/util/ArrayList;II)I

    .line 78
    move-result v15

    .line 79
    move v4, v11

    .line 80
    goto :goto_0

    .line 81
    :cond_0
    move v11, v4

    .line 82
    move-object v8, v12

    .line 83
    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    .line 86
    move-result v2

    .line 87
    const/4 v4, 0x0

    .line 88
    if-eqz v2, :cond_1

    .line 90
    move-object v2, v4

    .line 91
    goto :goto_2

    .line 92
    :cond_1
    invoke-virtual {v8, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 95
    move-result-object v2

    .line 96
    move-object v5, v2

    .line 97
    check-cast v5, Landroidx/compose/ui/layout/t2;

    .line 99
    invoke-virtual {v5}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 102
    move-result v5

    .line 103
    invoke-static {v8}, Lkotlin/collections/CollectionsKt;->L(Ljava/util/List;)I

    .line 106
    move-result v6

    .line 107
    const/4 v7, 0x1

    .line 108
    if-gt v7, v6, :cond_3

    .line 110
    :goto_1
    invoke-virtual {v8, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 113
    move-result-object v9

    .line 114
    move-object v10, v9

    .line 115
    check-cast v10, Landroidx/compose/ui/layout/t2;

    .line 117
    invoke-virtual {v10}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 120
    move-result v10

    .line 121
    if-ge v5, v10, :cond_2

    .line 123
    move-object v2, v9

    .line 124
    move v5, v10

    .line 125
    :cond_2
    if-eq v7, v6, :cond_3

    .line 127
    add-int/lit8 v7, v7, 0x1

    .line 129
    goto :goto_1

    .line 130
    :cond_3
    :goto_2
    check-cast v2, Landroidx/compose/ui/layout/t2;

    .line 132
    if-eqz v2, :cond_4

    .line 134
    invoke-virtual {v2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 137
    move-result v2

    .line 138
    :goto_3
    move v9, v1

    .line 139
    move-object v1, v8

    .line 140
    goto :goto_4

    .line 141
    :cond_4
    move v2, v14

    .line 142
    goto :goto_3

    .line 143
    :goto_4
    new-instance v8, Ljava/util/ArrayList;

    .line 145
    invoke-direct {v8, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 148
    :goto_5
    if-ge v14, v3, :cond_5

    .line 150
    new-instance v5, Landroidx/compose/material/fn;

    .line 152
    invoke-interface {v0, v11}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 155
    move-result v6

    .line 156
    int-to-float v7, v14

    .line 157
    mul-float/2addr v6, v7

    .line 158
    invoke-interface {v0, v11}, Landroidx/compose/ui/unit/e;->I4(I)F

    .line 161
    move-result v7

    .line 162
    invoke-direct {v5, v6, v7, v4}, Landroidx/compose/material/fn;-><init>(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 165
    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    add-int/lit8 v14, v14, 0x1

    .line 170
    goto :goto_5

    .line 171
    :cond_5
    new-instance v4, Landroidx/compose/material/rn;

    .line 173
    move-object/from16 v3, p1

    .line 175
    move-object/from16 v7, p2

    .line 177
    move-object/from16 v5, p4

    .line 179
    move v6, v2

    .line 180
    move-object v2, v0

    .line 181
    move-object v0, v4

    .line 182
    move v4, v11

    .line 183
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material/rn;-><init>(Ljava/util/List;Landroidx/compose/ui/layout/n3;Lkotlin/jvm/functions/Function2;ILandroidx/compose/ui/unit/c;ILkotlin/jvm/functions/Function3;Ljava/util/List;I)V

    .line 186
    move v2, v6

    .line 187
    const/4 v6, 0x0

    .line 188
    const/4 v3, 0x0

    .line 189
    const/4 v5, 0x4

    .line 190
    move-object v4, v0

    .line 191
    move v1, v9

    .line 192
    move-object/from16 v0, p3

    .line 194
    invoke-static/range {v0 .. v6}, Landroidx/compose/ui/layout/h1;->h8(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 197
    move-result-object v0

    .line 198
    return-object v0
.end method

.method private static final x(Ljava/util/List;Landroidx/compose/ui/layout/n3;Lkotlin/jvm/functions/Function2;ILandroidx/compose/ui/unit/c;ILkotlin/jvm/functions/Function3;Ljava/util/List;ILandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;
    .locals 21

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move/from16 v2, p5

    .line 7
    move-object v3, v0

    .line 8
    check-cast v3, Ljava/util/Collection;

    .line 10
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 13
    move-result v3

    .line 14
    const/4 v4, 0x0

    .line 15
    move v5, v4

    .line 16
    :goto_0
    if-ge v5, v3, :cond_0

    .line 18
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v6

    .line 22
    move-object v8, v6

    .line 23
    check-cast v8, Landroidx/compose/ui/layout/t2;

    .line 25
    mul-int v9, v5, p3

    .line 27
    const/4 v10, 0x0

    .line 28
    const/4 v11, 0x0

    .line 29
    const/4 v12, 0x4

    .line 30
    const/4 v13, 0x0

    .line 31
    move-object/from16 v7, p9

    .line 33
    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 36
    add-int/lit8 v5, v5, 0x1

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    sget-object v0, Landroidx/compose/material/yn;->Divider:Landroidx/compose/material/yn;

    .line 41
    move-object/from16 v3, p2

    .line 43
    invoke-interface {v1, v0, v3}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 46
    move-result-object v0

    .line 47
    move-object v3, v0

    .line 48
    check-cast v3, Ljava/util/Collection;

    .line 50
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 53
    move-result v3

    .line 54
    move v5, v4

    .line 55
    :goto_1
    if-ge v5, v3, :cond_1

    .line 57
    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    move-result-object v6

    .line 61
    check-cast v6, Landroidx/compose/ui/layout/e1;

    .line 63
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/unit/c;->x()J

    .line 66
    move-result-wide v7

    .line 67
    const/4 v11, 0x0

    .line 68
    const/4 v12, 0x0

    .line 69
    const/4 v9, 0x0

    .line 70
    const/4 v10, 0x0

    .line 71
    const/16 v13, 0xb

    .line 73
    const/4 v14, 0x0

    .line 74
    invoke-static/range {v7 .. v14}, Landroidx/compose/ui/unit/c;->d(JIIIIILjava/lang/Object;)J

    .line 77
    move-result-wide v7

    .line 78
    invoke-interface {v6, v7, v8}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 81
    move-result-object v15

    .line 82
    invoke-virtual {v15}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 85
    move-result v6

    .line 86
    sub-int v17, v2, v6

    .line 88
    const/16 v16, 0x0

    .line 90
    const/16 v18, 0x0

    .line 92
    const/16 v19, 0x4

    .line 94
    const/16 v20, 0x0

    .line 96
    move-object/from16 v14, p9

    .line 98
    invoke-static/range {v14 .. v20}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 101
    add-int/lit8 v5, v5, 0x1

    .line 103
    goto :goto_1

    .line 104
    :cond_1
    sget-object v0, Landroidx/compose/material/yn;->Indicator:Landroidx/compose/material/yn;

    .line 106
    new-instance v3, Landroidx/compose/material/sn;

    .line 108
    move-object/from16 v5, p6

    .line 110
    move-object/from16 v6, p7

    .line 112
    invoke-direct {v3, v5, v6}, Landroidx/compose/material/sn;-><init>(Lkotlin/jvm/functions/Function3;Ljava/util/List;)V

    .line 115
    new-instance v5, Landroidx/compose/runtime/internal/z;

    .line 117
    const v6, -0xd271620

    .line 120
    const/4 v7, 0x1

    .line 121
    invoke-direct {v5, v6, v7, v3}, Landroidx/compose/runtime/internal/z;-><init>(IZLjava/lang/Object;)V

    .line 124
    invoke-interface {v1, v0, v5}, Landroidx/compose/ui/layout/n3;->w6(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    .line 127
    move-result-object v0

    .line 128
    move-object v1, v0

    .line 129
    check-cast v1, Ljava/util/Collection;

    .line 131
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 134
    move-result v1

    .line 135
    :goto_2
    if-ge v4, v1, :cond_2

    .line 137
    invoke-interface {v0, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 140
    move-result-object v3

    .line 141
    check-cast v3, Landroidx/compose/ui/layout/e1;

    .line 143
    sget-object v5, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 145
    move/from16 v6, p8

    .line 147
    invoke-virtual {v5, v6, v2}, Landroidx/compose/ui/unit/c$a;->c(II)J

    .line 150
    move-result-wide v7

    .line 151
    invoke-interface {v3, v7, v8}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 154
    move-result-object v15

    .line 155
    const/16 v17, 0x0

    .line 157
    const/16 v18, 0x0

    .line 159
    const/16 v16, 0x0

    .line 161
    const/16 v19, 0x4

    .line 163
    const/16 v20, 0x0

    .line 165
    move-object/from16 v14, p9

    .line 167
    invoke-static/range {v14 .. v20}, Landroidx/compose/ui/layout/t2$a;->e0(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/ui/layout/t2;IIFILjava/lang/Object;)V

    .line 170
    add-int/lit8 v4, v4, 0x1

    .line 172
    goto :goto_2

    .line 173
    :cond_2
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    return-object v0
.end method

.method private static final y(Lkotlin/jvm/functions/Function3;Ljava/util/List;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 4
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x215c
        key = -0xd271620
        startOffset = 0x2141
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p3, 0x3

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, 0x0

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    and-int/lit8 v1, p3, 0x1

    .line 12
    invoke-interface {p2, v0, v1}, Landroidx/compose/runtime/h0;->r(ZI)Z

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
    const/4 v0, -0x1

    .line 25
    const-string v1, "androidx.compose.material.TabRow.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TabRow.kt:176)"

    .line 27
    const v3, -0xd271620

    .line 30
    invoke-static {v3, p3, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 33
    :cond_1
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object p3

    .line 37
    invoke-interface {p0, p1, p2, p3}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 43
    move-result p0

    .line 44
    if-eqz p0, :cond_3

    .line 46
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 49
    goto :goto_1

    .line 50
    :cond_2
    invoke-interface {p2}, Landroidx/compose/runtime/h0;->E()V

    .line 53
    :cond_3
    :goto_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    return-object p0
.end method

.method private static final z(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move-wide v3, p2

    .line 10
    move-wide/from16 v5, p4

    .line 12
    move-object/from16 v7, p6

    .line 14
    move-object/from16 v8, p7

    .line 16
    move-object/from16 v9, p8

    .line 18
    move/from16 v12, p10

    .line 20
    move-object/from16 v10, p11

    .line 22
    invoke-static/range {v1 .. v12}, Landroidx/compose/material/xn;->t(ILandroidx/compose/ui/g0;JJLkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method
