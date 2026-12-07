.class public final Landroidx/compose/material3/cy;
.super Ljava/lang/Object;
.source "ShortNavigationBar.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/ShortNavigationBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,541:1\n75#2:542\n1282#3,6:543\n52#4,9:549\n52#4,9:558\n52#4,9:567\n113#5:576\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/ShortNavigationBarKt\n*L\n103#1:542\n222#1:543,6\n524#1:549,9\n528#1:558,9\n532#1:567,9\n535#1:576\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0016\u001aT\u0010\r\u001a\u00020\n2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00072\u0011\u0010\u000c\u001a\r\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0002\u0008\u000bH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u0081\u0001\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u000c\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\n0\t2\u0011\u0010\u0012\u001a\r\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u0002\u0008\u000b2\u0013\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u00a2\u0006\u0002\u0008\u000b2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u000f2\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152\u0008\u0008\u0002\u0010\u0018\u001a\u00020\u00172\n\u0008\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u001a\u001f\u0010 \u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001dH\u0002\u00a2\u0006\u0004\u0008 \u0010!\" \u0010(\u001a\u0008\u0012\u0004\u0012\u00020#0\"8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'\"\u001a\u0010.\u001a\u00020)8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-\"\u001a\u00101\u001a\u00020)8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008/\u0010+\u001a\u0004\u00080\u0010-\"\u001a\u00104\u001a\u00020)8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00082\u0010+\u001a\u0004\u00083\u0010-\"\u001a\u00106\u001a\u00020)8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\r\u0010+\u001a\u0004\u00085\u0010-\"\u001a\u00108\u001a\u00020)8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010+\u001a\u0004\u00087\u0010-\"\u001a\u0010;\u001a\u00020)8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u00089\u0010+\u001a\u0004\u0008:\u0010-\"\u001a\u0010>\u001a\u00020)8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008<\u0010+\u001a\u0004\u0008=\u0010-\u00a8\u0006?"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Landroidx/compose/ui/graphics/h2;",
        "containerColor",
        "contentColor",
        "Landroidx/compose/foundation/layout/qa;",
        "windowInsets",
        "Landroidx/compose/material3/vx;",
        "arrangement",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "e",
        "(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "",
        "selected",
        "onClick",
        "icon",
        "label",
        "enabled",
        "Landroidx/compose/material3/yo;",
        "iconPosition",
        "Landroidx/compose/material3/xo;",
        "colors",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "f",
        "(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "",
        "itemsCount",
        "barWidth",
        "j",
        "(II)I",
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/material3/dy;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "k",
        "()Landroidx/compose/runtime/g6;",
        "LocalShortNavigationBarOverride",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "r",
        "()F",
        "TopIconItemVerticalPadding",
        "c",
        "q",
        "TopIconIndicatorVerticalPadding",
        "d",
        "o",
        "TopIconIndicatorHorizontalPadding",
        "m",
        "StartIconIndicatorVerticalPadding",
        "p",
        "TopIconIndicatorToLabelPadding",
        "g",
        "l",
        "StartIconIndicatorHorizontalPadding",
        "h",
        "n",
        "StartIconToLabelPadding",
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
        "SMAP\nShortNavigationBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/ShortNavigationBarKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,541:1\n75#2:542\n1282#3,6:543\n52#4,9:549\n52#4,9:558\n52#4,9:567\n113#5:576\n*S KotlinDebug\n*F\n+ 1 ShortNavigationBar.kt\nandroidx/compose/material3/ShortNavigationBarKt\n*L\n103#1:542\n222#1:543,6\n524#1:549,9\n528#1:558,9\n532#1:567,9\n535#1:576\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/dy;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:F

.field private static final g:F

.field private static final h:F


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ay;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v2, v0, v1, v2}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/compose/material3/cy;->a:Landroidx/compose/runtime/g6;

    .line 14
    sget-object v0, Lc0/l1;->a:Lc0/l1;

    .line 16
    invoke-virtual {v0}, Lc0/l1;->c()F

    .line 19
    move-result v1

    .line 20
    sput v1, Landroidx/compose/material3/cy;->b:F

    .line 22
    invoke-virtual {v0}, Lc0/l1;->a()F

    .line 25
    move-result v1

    .line 26
    invoke-virtual {v0}, Lc0/l1;->d()F

    .line 29
    move-result v2

    .line 30
    sub-float/2addr v1, v2

    .line 31
    const/4 v2, 0x2

    .line 32
    int-to-float v2, v2

    .line 33
    div-float/2addr v1, v2

    .line 34
    sput v1, Landroidx/compose/material3/cy;->c:F

    .line 36
    invoke-virtual {v0}, Lc0/l1;->b()F

    .line 39
    move-result v1

    .line 40
    invoke-virtual {v0}, Lc0/l1;->d()F

    .line 43
    move-result v0

    .line 44
    sub-float/2addr v1, v0

    .line 45
    div-float/2addr v1, v2

    .line 46
    sput v1, Landroidx/compose/material3/cy;->d:F

    .line 48
    sget-object v0, Lc0/j1;->a:Lc0/j1;

    .line 50
    invoke-virtual {v0}, Lc0/j1;->a()F

    .line 53
    move-result v1

    .line 54
    invoke-virtual {v0}, Lc0/j1;->d()F

    .line 57
    move-result v3

    .line 58
    sub-float/2addr v1, v3

    .line 59
    div-float/2addr v1, v2

    .line 60
    sput v1, Landroidx/compose/material3/cy;->e:F

    .line 62
    const/4 v1, 0x4

    .line 63
    int-to-float v1, v1

    .line 64
    sput v1, Landroidx/compose/material3/cy;->f:F

    .line 66
    invoke-virtual {v0}, Lc0/j1;->b()F

    .line 69
    move-result v0

    .line 70
    sput v0, Landroidx/compose/material3/cy;->g:F

    .line 72
    sget-object v0, Lc0/k1;->a:Lc0/k1;

    .line 74
    invoke-virtual {v0}, Lc0/k1;->f()F

    .line 77
    move-result v0

    .line 78
    sput v0, Landroidx/compose/material3/cy;->h:F

    .line 80
    return-void
.end method

.method public static a()Landroidx/compose/material3/dy;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/ic;->a:Landroidx/compose/material3/ic;

    .line 3
    return-object v0
.end method

.method public static synthetic b(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p12}, Landroidx/compose/material3/cy;->g(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p11}, Landroidx/compose/material3/cy;->h(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final d()Landroidx/compose/material3/dy;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/ic;->a:Landroidx/compose/material3/ic;

    .line 3
    return-object v0
.end method

.method public static final e(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 23
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/layout/qa;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Lkotlin/jvm/functions/Function2;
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
            "Landroidx/compose/foundation/layout/qa;",
            "I",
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
    move/from16 v9, p9

    .line 3
    const v0, 0x20e82f74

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
    and-int/lit16 v10, v9, 0xc00

    .line 98
    if-nez v10, :cond_b

    .line 100
    and-int/lit8 v10, p10, 0x8

    .line 102
    if-nez v10, :cond_9

    .line 104
    move-object/from16 v10, p5

    .line 106
    invoke-interface {v1, v10}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 109
    move-result v11

    .line 110
    if-eqz v11, :cond_a

    .line 112
    const/16 v11, 0x800

    .line 114
    goto :goto_6

    .line 115
    :cond_9
    move-object/from16 v10, p5

    .line 117
    :cond_a
    const/16 v11, 0x400

    .line 119
    :goto_6
    or-int/2addr v4, v11

    .line 120
    goto :goto_7

    .line 121
    :cond_b
    move-object/from16 v10, p5

    .line 123
    :goto_7
    and-int/lit16 v11, v9, 0x6000

    .line 125
    if-nez v11, :cond_e

    .line 127
    and-int/lit8 v11, p10, 0x10

    .line 129
    if-nez v11, :cond_c

    .line 131
    move/from16 v11, p6

    .line 133
    invoke-interface {v1, v11}, Landroidx/compose/runtime/h0;->T(I)Z

    .line 136
    move-result v12

    .line 137
    if-eqz v12, :cond_d

    .line 139
    const/16 v12, 0x4000

    .line 141
    goto :goto_8

    .line 142
    :cond_c
    move/from16 v11, p6

    .line 144
    :cond_d
    const/16 v12, 0x2000

    .line 146
    :goto_8
    or-int/2addr v4, v12

    .line 147
    goto :goto_9

    .line 148
    :cond_e
    move/from16 v11, p6

    .line 150
    :goto_9
    and-int/lit8 v12, p10, 0x20

    .line 152
    const/high16 v13, 0x30000

    .line 154
    if-eqz v12, :cond_10

    .line 156
    or-int/2addr v4, v13

    .line 157
    :cond_f
    move-object/from16 v12, p7

    .line 159
    goto :goto_b

    .line 160
    :cond_10
    and-int v12, v9, v13

    .line 162
    if-nez v12, :cond_f

    .line 164
    move-object/from16 v12, p7

    .line 166
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 169
    move-result v13

    .line 170
    if-eqz v13, :cond_11

    .line 172
    const/high16 v13, 0x20000

    .line 174
    goto :goto_a

    .line 175
    :cond_11
    const/high16 v13, 0x10000

    .line 177
    :goto_a
    or-int/2addr v4, v13

    .line 178
    :goto_b
    const v13, 0x12493

    .line 181
    and-int/2addr v13, v4

    .line 182
    const v14, 0x12492

    .line 185
    const/4 v15, 0x0

    .line 186
    if-eq v13, v14, :cond_12

    .line 188
    const/4 v13, 0x1

    .line 189
    goto :goto_c

    .line 190
    :cond_12
    move v13, v15

    .line 191
    :goto_c
    and-int/lit8 v14, v4, 0x1

    .line 193
    invoke-interface {v1, v13, v14}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 196
    move-result v13

    .line 197
    if-eqz v13, :cond_20

    .line 199
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 202
    and-int/lit8 v13, v9, 0x1

    .line 204
    const v14, -0xe001

    .line 207
    if-eqz v13, :cond_18

    .line 209
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 212
    move-result v13

    .line 213
    if-eqz v13, :cond_13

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
    and-int/lit8 v2, p10, 0x8

    .line 233
    if-eqz v2, :cond_16

    .line 235
    and-int/lit16 v4, v4, -0x1c01

    .line 237
    :cond_16
    and-int/lit8 v2, p10, 0x10

    .line 239
    if-eqz v2, :cond_17

    .line 241
    and-int/2addr v4, v14

    .line 242
    :cond_17
    move-object v14, v3

    .line 243
    :goto_d
    move-wide/from16 v17, v7

    .line 245
    move-object/from16 v19, v10

    .line 247
    move/from16 v20, v11

    .line 249
    :goto_e
    move v2, v15

    .line 250
    move-wide v15, v5

    .line 251
    goto :goto_11

    .line 252
    :cond_18
    :goto_f
    if-eqz v2, :cond_19

    .line 254
    sget-object v2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 256
    goto :goto_10

    .line 257
    :cond_19
    move-object v2, v3

    .line 258
    :goto_10
    and-int/lit8 v3, p10, 0x2

    .line 260
    const/4 v13, 0x6

    .line 261
    if-eqz v3, :cond_1a

    .line 263
    sget-object v3, Landroidx/compose/material3/wx;->a:Landroidx/compose/material3/wx;

    .line 265
    invoke-virtual {v3, v1, v13}, Landroidx/compose/material3/wx;->b(Landroidx/compose/runtime/h0;I)J

    .line 268
    move-result-wide v5

    .line 269
    and-int/lit8 v4, v4, -0x71

    .line 271
    :cond_1a
    and-int/lit8 v3, p10, 0x4

    .line 273
    if-eqz v3, :cond_1b

    .line 275
    sget-object v3, Landroidx/compose/material3/wx;->a:Landroidx/compose/material3/wx;

    .line 277
    invoke-virtual {v3, v1, v13}, Landroidx/compose/material3/wx;->c(Landroidx/compose/runtime/h0;I)J

    .line 280
    move-result-wide v7

    .line 281
    and-int/lit16 v4, v4, -0x381

    .line 283
    :cond_1b
    and-int/lit8 v3, p10, 0x8

    .line 285
    if-eqz v3, :cond_1c

    .line 287
    sget-object v3, Landroidx/compose/material3/wx;->a:Landroidx/compose/material3/wx;

    .line 289
    invoke-virtual {v3, v1, v13}, Landroidx/compose/material3/wx;->d(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/layout/qa;

    .line 292
    move-result-object v3

    .line 293
    and-int/lit16 v4, v4, -0x1c01

    .line 295
    move-object v10, v3

    .line 296
    :cond_1c
    and-int/lit8 v3, p10, 0x10

    .line 298
    if-eqz v3, :cond_1d

    .line 300
    sget-object v3, Landroidx/compose/material3/wx;->a:Landroidx/compose/material3/wx;

    .line 302
    invoke-virtual {v3}, Landroidx/compose/material3/wx;->a()I

    .line 305
    move-result v3

    .line 306
    and-int/2addr v4, v14

    .line 307
    move-object v14, v2

    .line 308
    move/from16 v20, v3

    .line 310
    move-wide/from16 v17, v7

    .line 312
    move-object/from16 v19, v10

    .line 314
    goto :goto_e

    .line 315
    :cond_1d
    move-object v14, v2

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
    if-eqz v3, :cond_1e

    .line 326
    const/4 v3, -0x1

    .line 327
    const-string v5, "androidx.compose.material3.ShortNavigationBar (ShortNavigationBar.kt:101)"

    .line 329
    invoke-static {v0, v4, v3, v5}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 332
    :cond_1e
    sget-object v0, Landroidx/compose/material3/cy;->a:Landroidx/compose/runtime/g6;

    .line 334
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 337
    move-result-object v0

    .line 338
    check-cast v0, Landroidx/compose/material3/dy;

    .line 340
    new-instance v13, Landroidx/compose/material3/ey;

    .line 342
    const/16 v22, 0x0

    .line 344
    move-object/from16 v21, v12

    .line 346
    invoke-direct/range {v13 .. v22}, Landroidx/compose/material3/ey;-><init>(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 349
    invoke-interface {v0, v13, v1, v2}, Landroidx/compose/material3/dy;->a(Landroidx/compose/material3/ey;Landroidx/compose/runtime/h0;I)V

    .line 352
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 355
    move-result v0

    .line 356
    if-eqz v0, :cond_1f

    .line 358
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 361
    :cond_1f
    move-wide v2, v15

    .line 362
    move-wide/from16 v4, v17

    .line 364
    move-object/from16 v6, v19

    .line 366
    move/from16 v7, v20

    .line 368
    goto :goto_12

    .line 369
    :cond_20
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 372
    move-object v14, v3

    .line 373
    move-wide v2, v5

    .line 374
    move-wide v4, v7

    .line 375
    move-object v6, v10

    .line 376
    move v7, v11

    .line 377
    :goto_12
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 380
    move-result-object v11

    .line 381
    if-eqz v11, :cond_21

    .line 383
    new-instance v0, Landroidx/compose/material3/yx;

    .line 385
    move-object/from16 v8, p7

    .line 387
    move/from16 v10, p10

    .line 389
    move-object v1, v14

    .line 390
    invoke-direct/range {v0 .. v10}, Landroidx/compose/material3/yx;-><init>(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;II)V

    .line 393
    check-cast v11, Landroidx/compose/runtime/m6;

    .line 395
    invoke-virtual {v11, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 398
    :cond_21
    return-void
.end method

.method public static final f(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 32
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/g0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/material3/xo;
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
        scheme = "[androidx.compose.ui.UiComposable[_][_]]"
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
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "ZI",
            "Landroidx/compose/material3/xo;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move/from16 v10, p10

    .line 3
    move/from16 v11, p11

    .line 5
    const v0, -0x45707030

    .line 8
    move-object/from16 v1, p9

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, v11, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v2, v10, 0x6

    .line 20
    move/from16 v12, p0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    and-int/lit8 v2, v10, 0x6

    .line 25
    move/from16 v12, p0

    .line 27
    if-nez v2, :cond_2

    .line 29
    invoke-interface {v1, v12}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    const/4 v2, 0x4

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    const/4 v2, 0x2

    .line 38
    :goto_0
    or-int/2addr v2, v10

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v2, v10

    .line 41
    :goto_1
    and-int/lit8 v3, v11, 0x2

    .line 43
    if-eqz v3, :cond_3

    .line 45
    or-int/lit8 v2, v2, 0x30

    .line 47
    move-object/from16 v13, p1

    .line 49
    goto :goto_3

    .line 50
    :cond_3
    and-int/lit8 v3, v10, 0x30

    .line 52
    move-object/from16 v13, p1

    .line 54
    if-nez v3, :cond_5

    .line 56
    invoke-interface {v1, v13}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 59
    move-result v3

    .line 60
    if-eqz v3, :cond_4

    .line 62
    const/16 v3, 0x20

    .line 64
    goto :goto_2

    .line 65
    :cond_4
    const/16 v3, 0x10

    .line 67
    :goto_2
    or-int/2addr v2, v3

    .line 68
    :cond_5
    :goto_3
    and-int/lit8 v3, v11, 0x4

    .line 70
    if-eqz v3, :cond_6

    .line 72
    or-int/lit16 v2, v2, 0x180

    .line 74
    move-object/from16 v14, p2

    .line 76
    goto :goto_5

    .line 77
    :cond_6
    and-int/lit16 v3, v10, 0x180

    .line 79
    move-object/from16 v14, p2

    .line 81
    if-nez v3, :cond_8

    .line 83
    invoke-interface {v1, v14}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 86
    move-result v3

    .line 87
    if-eqz v3, :cond_7

    .line 89
    const/16 v3, 0x100

    .line 91
    goto :goto_4

    .line 92
    :cond_7
    const/16 v3, 0x80

    .line 94
    :goto_4
    or-int/2addr v2, v3

    .line 95
    :cond_8
    :goto_5
    and-int/lit8 v3, v11, 0x8

    .line 97
    if-eqz v3, :cond_9

    .line 99
    or-int/lit16 v2, v2, 0xc00

    .line 101
    move-object/from16 v4, p3

    .line 103
    goto :goto_7

    .line 104
    :cond_9
    and-int/lit16 v3, v10, 0xc00

    .line 106
    move-object/from16 v4, p3

    .line 108
    if-nez v3, :cond_b

    .line 110
    invoke-interface {v1, v4}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 113
    move-result v3

    .line 114
    if-eqz v3, :cond_a

    .line 116
    const/16 v3, 0x800

    .line 118
    goto :goto_6

    .line 119
    :cond_a
    const/16 v3, 0x400

    .line 121
    :goto_6
    or-int/2addr v2, v3

    .line 122
    :cond_b
    :goto_7
    and-int/lit8 v3, v11, 0x10

    .line 124
    if-eqz v3, :cond_d

    .line 126
    or-int/lit16 v2, v2, 0x6000

    .line 128
    :cond_c
    move-object/from16 v5, p4

    .line 130
    goto :goto_9

    .line 131
    :cond_d
    and-int/lit16 v5, v10, 0x6000

    .line 133
    if-nez v5, :cond_c

    .line 135
    move-object/from16 v5, p4

    .line 137
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 140
    move-result v6

    .line 141
    if-eqz v6, :cond_e

    .line 143
    const/16 v6, 0x4000

    .line 145
    goto :goto_8

    .line 146
    :cond_e
    const/16 v6, 0x2000

    .line 148
    :goto_8
    or-int/2addr v2, v6

    .line 149
    :goto_9
    and-int/lit8 v6, v11, 0x20

    .line 151
    const/high16 v7, 0x30000

    .line 153
    if-eqz v6, :cond_10

    .line 155
    or-int/2addr v2, v7

    .line 156
    :cond_f
    move/from16 v7, p5

    .line 158
    goto :goto_b

    .line 159
    :cond_10
    and-int/2addr v7, v10

    .line 160
    if-nez v7, :cond_f

    .line 162
    move/from16 v7, p5

    .line 164
    invoke-interface {v1, v7}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 167
    move-result v8

    .line 168
    if-eqz v8, :cond_11

    .line 170
    const/high16 v8, 0x20000

    .line 172
    goto :goto_a

    .line 173
    :cond_11
    const/high16 v8, 0x10000

    .line 175
    :goto_a
    or-int/2addr v2, v8

    .line 176
    :goto_b
    and-int/lit8 v8, v11, 0x40

    .line 178
    const/high16 v9, 0x180000

    .line 180
    if-eqz v8, :cond_13

    .line 182
    or-int/2addr v2, v9

    .line 183
    :cond_12
    move/from16 v9, p6

    .line 185
    goto :goto_d

    .line 186
    :cond_13
    and-int/2addr v9, v10

    .line 187
    if-nez v9, :cond_12

    .line 189
    move/from16 v9, p6

    .line 191
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->T(I)Z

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
    const/high16 v15, 0xc00000

    .line 205
    and-int/2addr v15, v10

    .line 206
    if-nez v15, :cond_17

    .line 208
    and-int/lit16 v15, v11, 0x80

    .line 210
    if-nez v15, :cond_15

    .line 212
    move-object/from16 v15, p7

    .line 214
    invoke-interface {v1, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    move-object/from16 v15, p7

    .line 225
    :cond_16
    const/high16 v16, 0x400000

    .line 227
    :goto_e
    or-int v2, v2, v16

    .line 229
    goto :goto_f

    .line 230
    :cond_17
    move-object/from16 v15, p7

    .line 232
    :goto_f
    and-int/lit16 v0, v11, 0x100

    .line 234
    const/high16 v17, 0x6000000

    .line 236
    if-eqz v0, :cond_19

    .line 238
    or-int v2, v2, v17

    .line 240
    :cond_18
    move/from16 v17, v0

    .line 242
    move-object/from16 v0, p8

    .line 244
    goto :goto_11

    .line 245
    :cond_19
    and-int v17, v10, v17

    .line 247
    if-nez v17, :cond_18

    .line 249
    move/from16 v17, v0

    .line 251
    move-object/from16 v0, p8

    .line 253
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    or-int v2, v2, v18

    .line 266
    :goto_11
    const v18, 0x2492493

    .line 269
    and-int v0, v2, v18

    .line 271
    const/16 v18, 0x1

    .line 273
    move/from16 p9, v2

    .line 275
    const v2, 0x2492492

    .line 278
    const/16 v19, 0x0

    .line 280
    if-eq v0, v2, :cond_1b

    .line 282
    move/from16 v0, v18

    .line 284
    goto :goto_12

    .line 285
    :cond_1b
    move/from16 v0, v19

    .line 287
    :goto_12
    and-int/lit8 v2, p9, 0x1

    .line 289
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_2b

    .line 295
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->u0()V

    .line 298
    and-int/lit8 v0, v10, 0x1

    .line 300
    const/4 v2, 0x6

    .line 301
    const v20, -0x1c00001

    .line 304
    if-eqz v0, :cond_1e

    .line 306
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->H()Z

    .line 309
    move-result v0

    .line 310
    if-eqz v0, :cond_1c

    .line 312
    goto :goto_14

    .line 313
    :cond_1c
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 316
    and-int/lit16 v0, v11, 0x80

    .line 318
    if-eqz v0, :cond_1d

    .line 320
    and-int v0, p9, v20

    .line 322
    move v3, v0

    .line 323
    move-object/from16 v24, v5

    .line 325
    move/from16 v25, v7

    .line 327
    move-object/from16 v23, v15

    .line 329
    move-object/from16 v0, p8

    .line 331
    goto :goto_16

    .line 332
    :cond_1d
    move-object/from16 v0, p8

    .line 334
    move/from16 v3, p9

    .line 336
    :goto_13
    move-object/from16 v24, v5

    .line 338
    move/from16 v25, v7

    .line 340
    move-object/from16 v23, v15

    .line 342
    goto :goto_16

    .line 343
    :cond_1e
    :goto_14
    if-eqz v3, :cond_1f

    .line 345
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 347
    move-object v5, v0

    .line 348
    :cond_1f
    if-eqz v6, :cond_20

    .line 350
    move/from16 v7, v18

    .line 352
    :cond_20
    if-eqz v8, :cond_21

    .line 354
    sget-object v0, Landroidx/compose/material3/yo;->b:Landroidx/compose/material3/yo$a;

    .line 356
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 359
    invoke-static {}, Landroidx/compose/material3/yo;->b()I

    .line 362
    move-result v0

    .line 363
    move v9, v0

    .line 364
    :cond_21
    and-int/lit16 v0, v11, 0x80

    .line 366
    if-eqz v0, :cond_22

    .line 368
    sget-object v0, Landroidx/compose/material3/xx;->a:Landroidx/compose/material3/xx;

    .line 370
    invoke-virtual {v0, v1, v2}, Landroidx/compose/material3/xx;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/xo;

    .line 373
    move-result-object v0

    .line 374
    and-int v3, p9, v20

    .line 376
    move-object v15, v0

    .line 377
    goto :goto_15

    .line 378
    :cond_22
    move/from16 v3, p9

    .line 380
    :goto_15
    if-eqz v17, :cond_23

    .line 382
    const/4 v0, 0x0

    .line 383
    goto :goto_13

    .line 384
    :cond_23
    move-object/from16 v0, p8

    .line 386
    goto :goto_13

    .line 387
    :goto_16
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->i0()V

    .line 390
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 393
    move-result v5

    .line 394
    if-eqz v5, :cond_24

    .line 396
    const/4 v5, -0x1

    .line 397
    const-string v6, "androidx.compose.material3.ShortNavigationBarItem (ShortNavigationBar.kt:219)"

    .line 399
    const v7, -0x45707030

    .line 402
    invoke-static {v7, v3, v5, v6}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 405
    :cond_24
    if-nez v0, :cond_26

    .line 407
    const v5, 0x487885cb

    .line 410
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 413
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 416
    move-result-object v5

    .line 417
    sget-object v6, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 419
    invoke-virtual {v6}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 422
    move-result-object v6

    .line 423
    if-ne v5, v6, :cond_25

    .line 425
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 428
    move-result-object v5

    .line 429
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 432
    :cond_25
    check-cast v5, Landroidx/compose/foundation/interaction/j;

    .line 434
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 437
    move-object/from16 v28, v5

    .line 439
    goto :goto_17

    .line 440
    :cond_26
    const v5, 0x54eb1a8c

    .line 443
    invoke-interface {v1, v5}, Landroidx/compose/runtime/h0;->N(I)V

    .line 446
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->J()V

    .line 449
    move-object/from16 v28, v0

    .line 451
    :goto_17
    sget-object v5, Landroidx/compose/material3/yo;->b:Landroidx/compose/material3/yo$a;

    .line 453
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 456
    invoke-static {}, Landroidx/compose/material3/yo;->b()I

    .line 459
    move-result v5

    .line 460
    if-ne v9, v5, :cond_27

    .line 462
    goto :goto_18

    .line 463
    :cond_27
    move/from16 v18, v19

    .line 465
    :goto_18
    if-eqz v18, :cond_28

    .line 467
    sget v5, Landroidx/compose/material3/cy;->d:F

    .line 469
    goto :goto_19

    .line 470
    :cond_28
    sget v5, Landroidx/compose/material3/cy;->g:F

    .line 472
    :goto_19
    if-eqz v18, :cond_29

    .line 474
    sget v6, Landroidx/compose/material3/cy;->c:F

    .line 476
    :goto_1a
    move/from16 v19, v6

    .line 478
    goto :goto_1b

    .line 479
    :cond_29
    sget v6, Landroidx/compose/material3/cy;->e:F

    .line 481
    goto :goto_1a

    .line 482
    :goto_1b
    sget-object v6, Lc0/k1;->a:Lc0/k1;

    .line 484
    invoke-virtual {v6}, Lc0/k1;->l()Lc0/f3;

    .line 487
    move-result-object v7

    .line 488
    invoke-static {v7, v1, v2}, Landroidx/compose/material3/ma0;->e(Lc0/f3;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/v4;

    .line 491
    move-result-object v15

    .line 492
    invoke-virtual {v6}, Lc0/k1;->g()Lc0/j2;

    .line 495
    move-result-object v6

    .line 496
    invoke-static {v6, v1, v2}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 499
    move-result-object v16

    .line 500
    sget-object v6, Lc0/l1;->a:Lc0/l1;

    .line 502
    invoke-virtual {v6}, Lc0/l1;->b()F

    .line 505
    move-result v17

    .line 506
    sget v20, Landroidx/compose/material3/cy;->f:F

    .line 508
    sget v21, Landroidx/compose/material3/cy;->h:F

    .line 510
    sget v22, Landroidx/compose/material3/cy;->b:F

    .line 512
    and-int/lit8 v6, v3, 0xe

    .line 514
    const/high16 v7, 0x36030000

    .line 516
    or-int/2addr v6, v7

    .line 517
    and-int/lit8 v7, v3, 0x70

    .line 519
    or-int/2addr v6, v7

    .line 520
    and-int/lit16 v7, v3, 0x380

    .line 522
    or-int v30, v6, v7

    .line 524
    shr-int/lit8 v6, v3, 0x12

    .line 526
    and-int/lit8 v6, v6, 0x70

    .line 528
    or-int/2addr v2, v6

    .line 529
    shr-int/lit8 v6, v3, 0x6

    .line 531
    and-int/lit16 v7, v6, 0x380

    .line 533
    or-int/2addr v2, v7

    .line 534
    and-int/lit16 v6, v6, 0x1c00

    .line 536
    or-int/2addr v2, v6

    .line 537
    shl-int/lit8 v6, v3, 0x3

    .line 539
    const v7, 0xe000

    .line 542
    and-int/2addr v6, v7

    .line 543
    or-int/2addr v2, v6

    .line 544
    const/high16 v6, 0x70000

    .line 546
    shr-int/lit8 v3, v3, 0x3

    .line 548
    and-int/2addr v3, v6

    .line 549
    or-int v31, v2, v3

    .line 551
    move-object/from16 v29, v1

    .line 553
    move-object/from16 v26, v4

    .line 555
    move/from16 v18, v5

    .line 557
    move/from16 v27, v9

    .line 559
    invoke-static/range {v12 .. v31}, Landroidx/compose/material3/sp;->K(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/graphics/j5;FFFFFFLandroidx/compose/material3/xo;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function2;ILandroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 562
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 565
    move-result v1

    .line 566
    if-eqz v1, :cond_2a

    .line 568
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 571
    :cond_2a
    move-object v9, v0

    .line 572
    move-object/from16 v8, v23

    .line 574
    move-object/from16 v5, v24

    .line 576
    move/from16 v6, v25

    .line 578
    move/from16 v7, v27

    .line 580
    goto :goto_1c

    .line 581
    :cond_2b
    move-object/from16 v29, v1

    .line 583
    invoke-interface/range {v29 .. v29}, Landroidx/compose/runtime/h0;->E()V

    .line 586
    move v6, v7

    .line 587
    move v7, v9

    .line 588
    move-object v8, v15

    .line 589
    move-object/from16 v9, p8

    .line 591
    :goto_1c
    invoke-interface/range {v29 .. v29}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 594
    move-result-object v12

    .line 595
    if-eqz v12, :cond_2c

    .line 597
    new-instance v0, Landroidx/compose/material3/zx;

    .line 599
    move/from16 v1, p0

    .line 601
    move-object/from16 v2, p1

    .line 603
    move-object/from16 v3, p2

    .line 605
    move-object/from16 v4, p3

    .line 607
    invoke-direct/range {v0 .. v11}, Landroidx/compose/material3/zx;-><init>(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;II)V

    .line 610
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 612
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 615
    :cond_2c
    return-void
.end method

.method private static final g(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    invoke-static/range {v1 .. v12}, Landroidx/compose/material3/cy;->f(ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;ZILandroidx/compose/material3/xo;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 29
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 31
    return-object p0
.end method

.method private static final h(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move/from16 v7, p6

    .line 14
    move-object/from16 v8, p7

    .line 16
    move/from16 v11, p9

    .line 18
    move-object/from16 v9, p10

    .line 20
    invoke-static/range {v1 .. v11}, Landroidx/compose/material3/cy;->e(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method public static final synthetic i(II)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/material3/cy;->j(II)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final j(II)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x6

    .line 2
    if-le p0, v0, :cond_0

    .line 4
    const/4 p0, 0x0

    .line 5
    return p0

    .line 6
    :cond_0
    add-int/lit8 p0, p0, 0x3

    .line 8
    mul-int/lit8 p0, p0, 0xa

    .line 10
    const/16 v0, 0x64

    .line 12
    rsub-int/lit8 p0, p0, 0x64

    .line 14
    int-to-float p0, p0

    .line 15
    const/high16 v1, 0x40000000    # 2.0f

    .line 17
    div-float/2addr p0, v1

    .line 18
    int-to-float v0, v0

    .line 19
    div-float/2addr p0, v0

    .line 20
    int-to-float p1, p1

    .line 21
    mul-float/2addr p0, p1

    .line 22
    invoke-static {p0}, Lkotlin/math/MathKt;->L0(F)I

    .line 25
    move-result p0

    .line 26
    return p0
.end method

.method public static final k()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material3/dy;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/cy;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final l()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/cy;->g:F

    .line 3
    return v0
.end method

.method public static final m()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/cy;->e:F

    .line 3
    return v0
.end method

.method public static final n()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/cy;->h:F

    .line 3
    return v0
.end method

.method public static final o()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/cy;->d:F

    .line 3
    return v0
.end method

.method public static final p()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/cy;->f:F

    .line 3
    return v0
.end method

.method public static final q()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/cy;->c:F

    .line 3
    return v0
.end method

.method public static final r()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/cy;->b:F

    .line 3
    return v0
.end method
