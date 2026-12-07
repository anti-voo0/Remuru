.class public final Landroidx/compose/material3/s20;
.super Ljava/lang/Object;
.source "Switch.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,631:1\n1282#2,6:632\n70#3:638\n67#3,9:639\n70#3:676\n68#3,8:677\n77#3:715\n77#3:719\n79#4,6:648\n86#4,3:663\n89#4,2:672\n79#4,6:685\n86#4,3:700\n89#4,2:709\n93#4:714\n93#4:718\n347#5,9:654\n356#5:674\n347#5,9:691\n356#5,3:711\n357#5,2:716\n4206#6,6:666\n4206#6,6:703\n60#7:675\n52#7,9:720\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchKt\n*L\n101#1:632,6\n149#1:638\n149#1:639,9\n154#1:676\n154#1:677,8\n154#1:715\n149#1:719\n149#1:648,6\n149#1:663,3\n149#1:672,2\n154#1:685,6\n154#1:700,3\n154#1:709,2\n154#1:714\n149#1:718\n149#1:654,9\n149#1:674\n154#1:691,9\n154#1:711,3\n149#1:716,2\n149#1:666,6\n154#1:703,6\n168#1:675\n629#1:720,9\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u001an\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0015\u0008\u0002\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u00a2\u0006\u0002\u0008\u00082\u0008\u0008\u0002\u0010\n\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001aT\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00002\u0006\u0010\u000c\u001a\u00020\u000b2\u0013\u0010\t\u001a\u000f\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u00a2\u0006\u0002\u0008\u00082\u0006\u0010\u000e\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0012H\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\"\u001a\u0010\u001b\u001a\u00020\u00168\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\"\u001a\u0010\u001e\u001a\u00020\u00168\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u0018\u001a\u0004\u0008\u001d\u0010\u001a\"\u0014\u0010\u001f\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0018\"\u0014\u0010!\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008 \u0010\u0018\"\u0014\u0010\"\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0018\"\u001a\u0010\'\u001a\u0008\u0012\u0004\u0012\u00020$0#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&\u00a8\u0006("
    }
    d2 = {
        "",
        "checked",
        "Lkotlin/Function1;",
        "",
        "onCheckedChange",
        "Landroidx/compose/ui/g0;",
        "modifier",
        "Lkotlin/Function0;",
        "Landroidx/compose/runtime/q;",
        "thumbContent",
        "enabled",
        "Landroidx/compose/material3/o20;",
        "colors",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "c",
        "(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V",
        "Landroidx/compose/foundation/interaction/h;",
        "Landroidx/compose/ui/graphics/j5;",
        "thumbShape",
        "e",
        "(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/o20;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)V",
        "Landroidx/compose/ui/unit/i;",
        "a",
        "F",
        "k",
        "()F",
        "ThumbDiameter",
        "b",
        "l",
        "UncheckedThumbDiameter",
        "SwitchWidth",
        "d",
        "SwitchHeight",
        "ThumbPadding",
        "Landroidx/compose/animation/core/m2;",
        "",
        "f",
        "Landroidx/compose/animation/core/m2;",
        "SnapSpec",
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
        "SMAP\nSwitch.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,631:1\n1282#2,6:632\n70#3:638\n67#3,9:639\n70#3:676\n68#3,8:677\n77#3:715\n77#3:719\n79#4,6:648\n86#4,3:663\n89#4,2:672\n79#4,6:685\n86#4,3:700\n89#4,2:709\n93#4:714\n93#4:718\n347#5,9:654\n356#5:674\n347#5,9:691\n356#5,3:711\n357#5,2:716\n4206#6,6:666\n4206#6,6:703\n60#7:675\n52#7,9:720\n*S KotlinDebug\n*F\n+ 1 Switch.kt\nandroidx/compose/material3/SwitchKt\n*L\n101#1:632,6\n149#1:638\n149#1:639,9\n154#1:676\n154#1:677,8\n154#1:715\n149#1:719\n149#1:648,6\n149#1:663,3\n149#1:672,2\n154#1:685,6\n154#1:700,3\n154#1:709,2\n154#1:714\n149#1:718\n149#1:654,9\n149#1:674\n154#1:691,9\n154#1:711,3\n149#1:716,2\n149#1:666,6\n154#1:703,6\n168#1:675\n629#1:720,9\n*E\n"
    }
.end annotation


# static fields
.field private static final a:F

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field private static final e:F

.field private static final f:Landroidx/compose/animation/core/m2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/m2<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lc0/y2;->a:Lc0/y2;

    .line 3
    invoke-virtual {v0}, Lc0/y2;->x()F

    .line 6
    move-result v1

    .line 7
    sput v1, Landroidx/compose/material3/s20;->a:F

    .line 9
    invoke-virtual {v0}, Lc0/y2;->T()F

    .line 12
    move-result v2

    .line 13
    sput v2, Landroidx/compose/material3/s20;->b:F

    .line 15
    invoke-virtual {v0}, Lc0/y2;->M()F

    .line 18
    move-result v2

    .line 19
    sput v2, Landroidx/compose/material3/s20;->c:F

    .line 21
    invoke-virtual {v0}, Lc0/y2;->J()F

    .line 24
    move-result v0

    .line 25
    sput v0, Landroidx/compose/material3/s20;->d:F

    .line 27
    sub-float/2addr v0, v1

    .line 28
    const/4 v1, 0x2

    .line 29
    int-to-float v1, v1

    .line 30
    div-float/2addr v0, v1

    .line 31
    sput v0, Landroidx/compose/material3/s20;->e:F

    .line 33
    new-instance v0, Landroidx/compose/animation/core/m2;

    .line 35
    const/4 v1, 0x1

    .line 36
    const/4 v2, 0x0

    .line 37
    const/4 v3, 0x0

    .line 38
    invoke-direct {v0, v3, v1, v2}, Landroidx/compose/animation/core/m2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 41
    sput-object v0, Landroidx/compose/material3/s20;->f:Landroidx/compose/animation/core/m2;

    .line 43
    return-void
.end method

.method public static synthetic a(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/o20;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p9}, Landroidx/compose/material3/s20;->f(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/o20;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic b(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p10}, Landroidx/compose/material3/s20;->d(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V
    .locals 20
    .param p1    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/m;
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
    .param p5    # Landroidx/compose/material3/o20;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p7    # Landroidx/compose/runtime/h0;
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
            "(Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Boolean;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/g0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;Z",
            "Landroidx/compose/material3/o20;",
            "Landroidx/compose/foundation/interaction/j;",
            "Landroidx/compose/runtime/h0;",
            "II)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v6, p1

    .line 3
    move/from16 v8, p8

    .line 5
    const v0, -0xfb23c9f

    .line 8
    move-object/from16 v1, p7

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v7

    .line 14
    and-int/lit8 v1, p9, 0x1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    or-int/lit8 v1, v8, 0x6

    .line 20
    move v2, v1

    .line 21
    move/from16 v1, p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v1, v8, 0x6

    .line 26
    if-nez v1, :cond_2

    .line 28
    move/from16 v1, p0

    .line 30
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 33
    move-result v2

    .line 34
    if-eqz v2, :cond_1

    .line 36
    const/4 v2, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v2, 0x2

    .line 39
    :goto_0
    or-int/2addr v2, v8

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move/from16 v1, p0

    .line 43
    move v2, v8

    .line 44
    :goto_1
    and-int/lit8 v3, p9, 0x2

    .line 46
    if-eqz v3, :cond_3

    .line 48
    or-int/lit8 v2, v2, 0x30

    .line 50
    goto :goto_3

    .line 51
    :cond_3
    and-int/lit8 v3, v8, 0x30

    .line 53
    if-nez v3, :cond_5

    .line 55
    invoke-interface {v7, v6}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 58
    move-result v3

    .line 59
    if-eqz v3, :cond_4

    .line 61
    const/16 v3, 0x20

    .line 63
    goto :goto_2

    .line 64
    :cond_4
    const/16 v3, 0x10

    .line 66
    :goto_2
    or-int/2addr v2, v3

    .line 67
    :cond_5
    :goto_3
    and-int/lit8 v3, p9, 0x4

    .line 69
    if-eqz v3, :cond_7

    .line 71
    or-int/lit16 v2, v2, 0x180

    .line 73
    :cond_6
    move-object/from16 v4, p2

    .line 75
    goto :goto_5

    .line 76
    :cond_7
    and-int/lit16 v4, v8, 0x180

    .line 78
    if-nez v4, :cond_6

    .line 80
    move-object/from16 v4, p2

    .line 82
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 85
    move-result v5

    .line 86
    if-eqz v5, :cond_8

    .line 88
    const/16 v5, 0x100

    .line 90
    goto :goto_4

    .line 91
    :cond_8
    const/16 v5, 0x80

    .line 93
    :goto_4
    or-int/2addr v2, v5

    .line 94
    :goto_5
    and-int/lit8 v5, p9, 0x8

    .line 96
    if-eqz v5, :cond_a

    .line 98
    or-int/lit16 v2, v2, 0xc00

    .line 100
    :cond_9
    move-object/from16 v10, p3

    .line 102
    goto :goto_7

    .line 103
    :cond_a
    and-int/lit16 v10, v8, 0xc00

    .line 105
    if-nez v10, :cond_9

    .line 107
    move-object/from16 v10, p3

    .line 109
    invoke-interface {v7, v10}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 112
    move-result v11

    .line 113
    if-eqz v11, :cond_b

    .line 115
    const/16 v11, 0x800

    .line 117
    goto :goto_6

    .line 118
    :cond_b
    const/16 v11, 0x400

    .line 120
    :goto_6
    or-int/2addr v2, v11

    .line 121
    :goto_7
    and-int/lit8 v11, p9, 0x10

    .line 123
    if-eqz v11, :cond_d

    .line 125
    or-int/lit16 v2, v2, 0x6000

    .line 127
    :cond_c
    move/from16 v12, p4

    .line 129
    goto :goto_9

    .line 130
    :cond_d
    and-int/lit16 v12, v8, 0x6000

    .line 132
    if-nez v12, :cond_c

    .line 134
    move/from16 v12, p4

    .line 136
    invoke-interface {v7, v12}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 139
    move-result v13

    .line 140
    if-eqz v13, :cond_e

    .line 142
    const/16 v13, 0x4000

    .line 144
    goto :goto_8

    .line 145
    :cond_e
    const/16 v13, 0x2000

    .line 147
    :goto_8
    or-int/2addr v2, v13

    .line 148
    :goto_9
    const/high16 v13, 0x30000

    .line 150
    and-int/2addr v13, v8

    .line 151
    if-nez v13, :cond_11

    .line 153
    and-int/lit8 v13, p9, 0x20

    .line 155
    if-nez v13, :cond_f

    .line 157
    move-object/from16 v13, p5

    .line 159
    invoke-interface {v7, v13}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 162
    move-result v14

    .line 163
    if-eqz v14, :cond_10

    .line 165
    const/high16 v14, 0x20000

    .line 167
    goto :goto_a

    .line 168
    :cond_f
    move-object/from16 v13, p5

    .line 170
    :cond_10
    const/high16 v14, 0x10000

    .line 172
    :goto_a
    or-int/2addr v2, v14

    .line 173
    goto :goto_b

    .line 174
    :cond_11
    move-object/from16 v13, p5

    .line 176
    :goto_b
    and-int/lit8 v14, p9, 0x40

    .line 178
    const/high16 v15, 0x180000

    .line 180
    if-eqz v14, :cond_13

    .line 182
    or-int/2addr v2, v15

    .line 183
    :cond_12
    move-object/from16 v15, p6

    .line 185
    goto :goto_d

    .line 186
    :cond_13
    and-int/2addr v15, v8

    .line 187
    if-nez v15, :cond_12

    .line 189
    move-object/from16 v15, p6

    .line 191
    invoke-interface {v7, v15}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 194
    move-result v16

    .line 195
    if-eqz v16, :cond_14

    .line 197
    const/high16 v16, 0x100000

    .line 199
    goto :goto_c

    .line 200
    :cond_14
    const/high16 v16, 0x80000

    .line 202
    :goto_c
    or-int v2, v2, v16

    .line 204
    :goto_d
    const v16, 0x92493

    .line 207
    and-int v9, v2, v16

    .line 209
    const/16 v16, 0x1

    .line 211
    const v0, 0x92492

    .line 214
    move/from16 v18, v3

    .line 216
    if-eq v9, v0, :cond_15

    .line 218
    move/from16 v0, v16

    .line 220
    goto :goto_e

    .line 221
    :cond_15
    const/4 v0, 0x0

    .line 222
    :goto_e
    and-int/lit8 v9, v2, 0x1

    .line 224
    invoke-interface {v7, v0, v9}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_23

    .line 230
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->u0()V

    .line 233
    and-int/lit8 v0, v8, 0x1

    .line 235
    const/4 v9, 0x6

    .line 236
    const v19, -0x70001

    .line 239
    const/4 v3, 0x0

    .line 240
    if-eqz v0, :cond_18

    .line 242
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->H()Z

    .line 245
    move-result v0

    .line 246
    if-eqz v0, :cond_16

    .line 248
    goto :goto_f

    .line 249
    :cond_16
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->E()V

    .line 252
    and-int/lit8 v0, p9, 0x20

    .line 254
    if-eqz v0, :cond_17

    .line 256
    and-int v2, v2, v19

    .line 258
    :cond_17
    move v14, v2

    .line 259
    move v11, v12

    .line 260
    move-object v12, v13

    .line 261
    move-object/from16 v18, v15

    .line 263
    move-object v13, v10

    .line 264
    move-object v10, v4

    .line 265
    goto :goto_12

    .line 266
    :cond_18
    :goto_f
    if-eqz v18, :cond_19

    .line 268
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 270
    goto :goto_10

    .line 271
    :cond_19
    move-object v0, v4

    .line 272
    :goto_10
    if-eqz v5, :cond_1a

    .line 274
    move-object v10, v3

    .line 275
    :cond_1a
    if-eqz v11, :cond_1b

    .line 277
    move/from16 v12, v16

    .line 279
    :cond_1b
    and-int/lit8 v4, p9, 0x20

    .line 281
    if-eqz v4, :cond_1c

    .line 283
    sget-object v4, Landroidx/compose/material3/p20;->a:Landroidx/compose/material3/p20;

    .line 285
    invoke-virtual {v4, v7, v9}, Landroidx/compose/material3/p20;->a(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/o20;

    .line 288
    move-result-object v4

    .line 289
    and-int v2, v2, v19

    .line 291
    move-object v13, v4

    .line 292
    :cond_1c
    if-eqz v14, :cond_1d

    .line 294
    move v14, v2

    .line 295
    move-object/from16 v18, v3

    .line 297
    move v11, v12

    .line 298
    move-object v12, v13

    .line 299
    :goto_11
    move-object v13, v10

    .line 300
    move-object v10, v0

    .line 301
    goto :goto_12

    .line 302
    :cond_1d
    move v14, v2

    .line 303
    move v11, v12

    .line 304
    move-object v12, v13

    .line 305
    move-object/from16 v18, v15

    .line 307
    goto :goto_11

    .line 308
    :goto_12
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->i0()V

    .line 311
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 314
    move-result v0

    .line 315
    if-eqz v0, :cond_1e

    .line 317
    const/4 v0, -0x1

    .line 318
    const-string v2, "androidx.compose.material3.Switch (Switch.kt:98)"

    .line 320
    const v4, -0xfb23c9f

    .line 323
    invoke-static {v4, v14, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 326
    :cond_1e
    if-nez v18, :cond_20

    .line 328
    const v0, 0x696ac19a

    .line 331
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 334
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 337
    move-result-object v0

    .line 338
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 340
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 343
    move-result-object v2

    .line 344
    if-ne v0, v2, :cond_1f

    .line 346
    invoke-static {}, Landroidx/compose/foundation/interaction/i;->a()Landroidx/compose/foundation/interaction/j;

    .line 349
    move-result-object v0

    .line 350
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 353
    :cond_1f
    check-cast v0, Landroidx/compose/foundation/interaction/j;

    .line 355
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 358
    move-object v2, v0

    .line 359
    goto :goto_13

    .line 360
    :cond_20
    const v0, 0x13eaa8dd

    .line 363
    invoke-interface {v7, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 366
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 369
    move-object/from16 v2, v18

    .line 371
    :goto_13
    if-eqz v6, :cond_21

    .line 373
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 375
    invoke-static {v0}, Landroidx/compose/material3/xi;->j(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 378
    move-result-object v0

    .line 379
    sget-object v4, Landroidx/compose/ui/semantics/n;->b:Landroidx/compose/ui/semantics/n$a;

    .line 381
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 384
    invoke-static {}, Landroidx/compose/ui/semantics/n;->g()I

    .line 387
    move-result v4

    .line 388
    invoke-static {v4}, Landroidx/compose/ui/semantics/n;->j(I)Landroidx/compose/ui/semantics/n;

    .line 391
    move-result-object v5

    .line 392
    move-object v4, v3

    .line 393
    const/4 v3, 0x0

    .line 394
    move-object v15, v4

    .line 395
    move v4, v11

    .line 396
    const/4 v11, 0x0

    .line 397
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/selection/j;->c(Landroidx/compose/ui/g0;ZLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/w3;ZLandroidx/compose/ui/semantics/n;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 400
    move-result-object v0

    .line 401
    goto :goto_14

    .line 402
    :cond_21
    move-object v15, v3

    .line 403
    move v4, v11

    .line 404
    const/4 v11, 0x0

    .line 405
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 407
    :goto_14
    invoke-interface {v10, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 410
    move-result-object v0

    .line 411
    sget-object v1, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 413
    invoke-virtual {v1}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 416
    move-result-object v1

    .line 417
    const/4 v3, 0x2

    .line 418
    invoke-static {v0, v1, v11, v3, v15}, Landroidx/compose/foundation/layout/u9;->H(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 421
    move-result-object v0

    .line 422
    sget v1, Landroidx/compose/material3/s20;->c:F

    .line 424
    sget v3, Landroidx/compose/material3/s20;->d:F

    .line 426
    invoke-static {v0, v1, v3}, Landroidx/compose/foundation/layout/u9;->q(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;

    .line 429
    move-result-object v0

    .line 430
    sget-object v1, Lc0/y2;->a:Lc0/y2;

    .line 432
    invoke-virtual {v1}, Lc0/y2;->n()Lc0/j2;

    .line 435
    move-result-object v1

    .line 436
    invoke-static {v1, v7, v9}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 439
    move-result-object v15

    .line 440
    shl-int/lit8 v1, v14, 0x3

    .line 442
    and-int/lit8 v3, v1, 0x70

    .line 444
    shr-int/lit8 v5, v14, 0x6

    .line 446
    and-int/lit16 v6, v5, 0x380

    .line 448
    or-int/2addr v3, v6

    .line 449
    and-int/lit16 v5, v5, 0x1c00

    .line 451
    or-int/2addr v3, v5

    .line 452
    const v5, 0xe000

    .line 455
    and-int/2addr v1, v5

    .line 456
    or-int v17, v3, v1

    .line 458
    move-object v9, v0

    .line 459
    move-object v14, v2

    .line 460
    move v11, v4

    .line 461
    move-object/from16 v16, v7

    .line 463
    move-object v0, v10

    .line 464
    move/from16 v10, p0

    .line 466
    invoke-static/range {v9 .. v17}, Landroidx/compose/material3/s20;->e(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/o20;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)V

    .line 469
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 472
    move-result v1

    .line 473
    if-eqz v1, :cond_22

    .line 475
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 478
    :cond_22
    move-object v3, v0

    .line 479
    move v5, v4

    .line 480
    move-object v6, v12

    .line 481
    move-object v4, v13

    .line 482
    move-object/from16 v7, v18

    .line 484
    goto :goto_15

    .line 485
    :cond_23
    move-object/from16 v16, v7

    .line 487
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->E()V

    .line 490
    move-object v3, v4

    .line 491
    move-object v4, v10

    .line 492
    move v5, v12

    .line 493
    move-object v6, v13

    .line 494
    move-object v7, v15

    .line 495
    :goto_15
    invoke-interface/range {v16 .. v16}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 498
    move-result-object v10

    .line 499
    if-eqz v10, :cond_24

    .line 501
    new-instance v0, Landroidx/compose/material3/q20;

    .line 503
    move/from16 v1, p0

    .line 505
    move-object/from16 v2, p1

    .line 507
    move/from16 v9, p9

    .line 509
    invoke-direct/range {v0 .. v9}, Landroidx/compose/material3/q20;-><init>(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;II)V

    .line 512
    check-cast v10, Landroidx/compose/runtime/m6;

    .line 514
    invoke-virtual {v10, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 517
    :cond_24
    return-void
.end method

.method private static final d(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v5, p4

    .line 12
    move-object/from16 v6, p5

    .line 14
    move-object/from16 v7, p6

    .line 16
    move/from16 v10, p8

    .line 18
    move-object/from16 v8, p9

    .line 20
    invoke-static/range {v1 .. v10}, Landroidx/compose/material3/s20;->c(ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/o20;Landroidx/compose/foundation/interaction/j;Landroidx/compose/runtime/h0;II)V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final e(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/o20;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)V
    .locals 25
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/g0;",
            "ZZ",
            "Landroidx/compose/material3/o20;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/interaction/h;",
            "Landroidx/compose/ui/graphics/j5;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move/from16 v2, p1

    .line 5
    move/from16 v3, p2

    .line 7
    move-object/from16 v4, p3

    .line 9
    move-object/from16 v5, p4

    .line 11
    move-object/from16 v6, p5

    .line 13
    move-object/from16 v7, p6

    .line 15
    move/from16 v8, p8

    .line 17
    const v0, -0x27fd625d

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
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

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
    and-int/lit8 v12, v8, 0x30

    .line 44
    if-nez v12, :cond_3

    .line 46
    invoke-interface {v9, v2}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 49
    move-result v12

    .line 50
    if-eqz v12, :cond_2

    .line 52
    const/16 v12, 0x20

    .line 54
    goto :goto_2

    .line 55
    :cond_2
    const/16 v12, 0x10

    .line 57
    :goto_2
    or-int/2addr v10, v12

    .line 58
    :cond_3
    and-int/lit16 v12, v8, 0x180

    .line 60
    if-nez v12, :cond_5

    .line 62
    invoke-interface {v9, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 65
    move-result v12

    .line 66
    if-eqz v12, :cond_4

    .line 68
    const/16 v12, 0x100

    .line 70
    goto :goto_3

    .line 71
    :cond_4
    const/16 v12, 0x80

    .line 73
    :goto_3
    or-int/2addr v10, v12

    .line 74
    :cond_5
    and-int/lit16 v12, v8, 0xc00

    .line 76
    if-nez v12, :cond_7

    .line 78
    invoke-interface {v9, v4}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 81
    move-result v12

    .line 82
    if-eqz v12, :cond_6

    .line 84
    const/16 v12, 0x800

    .line 86
    goto :goto_4

    .line 87
    :cond_6
    const/16 v12, 0x400

    .line 89
    :goto_4
    or-int/2addr v10, v12

    .line 90
    :cond_7
    and-int/lit16 v12, v8, 0x6000

    .line 92
    if-nez v12, :cond_9

    .line 94
    invoke-interface {v9, v5}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 97
    move-result v12

    .line 98
    if-eqz v12, :cond_8

    .line 100
    const/16 v12, 0x4000

    .line 102
    goto :goto_5

    .line 103
    :cond_8
    const/16 v12, 0x2000

    .line 105
    :goto_5
    or-int/2addr v10, v12

    .line 106
    :cond_9
    const/high16 v12, 0x30000

    .line 108
    and-int/2addr v12, v8

    .line 109
    if-nez v12, :cond_b

    .line 111
    invoke-interface {v9, v6}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 114
    move-result v12

    .line 115
    if-eqz v12, :cond_a

    .line 117
    const/high16 v12, 0x20000

    .line 119
    goto :goto_6

    .line 120
    :cond_a
    const/high16 v12, 0x10000

    .line 122
    :goto_6
    or-int/2addr v10, v12

    .line 123
    :cond_b
    const/high16 v12, 0x180000

    .line 125
    and-int/2addr v12, v8

    .line 126
    if-nez v12, :cond_d

    .line 128
    invoke-interface {v9, v7}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 131
    move-result v12

    .line 132
    if-eqz v12, :cond_c

    .line 134
    const/high16 v12, 0x100000

    .line 136
    goto :goto_7

    .line 137
    :cond_c
    const/high16 v12, 0x80000

    .line 139
    :goto_7
    or-int/2addr v10, v12

    .line 140
    :cond_d
    const v12, 0x92493

    .line 143
    and-int/2addr v12, v10

    .line 144
    const v13, 0x92492

    .line 147
    if-eq v12, v13, :cond_e

    .line 149
    const/4 v12, 0x1

    .line 150
    goto :goto_8

    .line 151
    :cond_e
    const/4 v12, 0x0

    .line 152
    :goto_8
    and-int/lit8 v13, v10, 0x1

    .line 154
    invoke-interface {v9, v12, v13}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 157
    move-result v12

    .line 158
    if-eqz v12, :cond_19

    .line 160
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 163
    move-result v12

    .line 164
    if-eqz v12, :cond_f

    .line 166
    const/4 v12, -0x1

    .line 167
    const-string v13, "androidx.compose.material3.SwitchImpl (Switch.kt:143)"

    .line 169
    invoke-static {v0, v10, v12, v13}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 172
    :cond_f
    invoke-virtual {v4, v3, v2}, Landroidx/compose/material3/o20;->v(ZZ)J

    .line 175
    move-result-wide v12

    .line 176
    invoke-virtual {v4, v3, v2}, Landroidx/compose/material3/o20;->u(ZZ)J

    .line 179
    move-result-wide v14

    .line 180
    sget-object v0, Lc0/y2;->a:Lc0/y2;

    .line 182
    invoke-virtual {v0}, Lc0/y2;->L()Lc0/j2;

    .line 185
    move-result-object v11

    .line 186
    move-object/from16 v16, v0

    .line 188
    const/4 v0, 0x6

    .line 189
    invoke-static {v11, v9, v0}, Landroidx/compose/material3/dx;->i(Lc0/j2;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/graphics/j5;

    .line 192
    move-result-object v11

    .line 193
    invoke-virtual/range {v16 .. v16}, Lc0/y2;->K()F

    .line 196
    move-result v0

    .line 197
    invoke-virtual {v4, v3, v2}, Landroidx/compose/material3/o20;->a(ZZ)J

    .line 200
    move-result-wide v7

    .line 201
    invoke-static {v1, v0, v7, v8, v11}, Landroidx/compose/foundation/c1;->i(Landroidx/compose/ui/g0;FJLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 204
    move-result-object v0

    .line 205
    invoke-static {v0, v12, v13, v11}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 208
    move-result-object v0

    .line 209
    sget-object v7, Landroidx/compose/ui/e;->a:Landroidx/compose/ui/e$a;

    .line 211
    invoke-virtual {v7}, Landroidx/compose/ui/e$a;->C()Landroidx/compose/ui/e;

    .line 214
    move-result-object v8

    .line 215
    const/4 v11, 0x0

    .line 216
    invoke-static {v8, v11}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 219
    move-result-object v8

    .line 220
    invoke-static {v9, v11}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 223
    move-result v12

    .line 224
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 227
    move-result-object v11

    .line 228
    invoke-static {v9, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 231
    move-result-object v0

    .line 232
    sget-object v13, Landroidx/compose/ui/node/g;->S:Landroidx/compose/ui/node/g$a;

    .line 234
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 237
    move-result-object v1

    .line 238
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 241
    move-result-object v17

    .line 242
    const/16 v18, 0x0

    .line 244
    if-eqz v17, :cond_18

    .line 246
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->A()V

    .line 249
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 252
    move-result v17

    .line 253
    if-eqz v17, :cond_10

    .line 255
    invoke-interface {v9, v1}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 258
    goto :goto_9

    .line 259
    :cond_10
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->v()V

    .line 262
    :goto_9
    invoke-static {v13, v9, v8, v9, v11}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 265
    move-result-object v1

    .line 266
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 269
    move-result v8

    .line 270
    if-nez v8, :cond_11

    .line 272
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 275
    move-result-object v8

    .line 276
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 279
    move-result-object v11

    .line 280
    invoke-static {v8, v11}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 283
    move-result v8

    .line 284
    if-nez v8, :cond_12

    .line 286
    :cond_11
    invoke-static {v12, v9, v12, v1}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 289
    :cond_12
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 292
    move-result-object v1

    .line 293
    invoke-static {v9, v0, v1}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 296
    sget-object v0, Landroidx/compose/foundation/layout/i0;->a:Landroidx/compose/foundation/layout/i0;

    .line 298
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 300
    invoke-virtual {v7}, Landroidx/compose/ui/e$a;->o()Landroidx/compose/ui/e;

    .line 303
    move-result-object v8

    .line 304
    invoke-virtual {v0, v1, v8}, Landroidx/compose/foundation/layout/i0;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;)Landroidx/compose/ui/g0;

    .line 307
    move-result-object v0

    .line 308
    new-instance v1, Landroidx/compose/material3/r50;

    .line 310
    sget-object v8, Lc0/h1;->FastSpatial:Lc0/h1;

    .line 312
    const/4 v11, 0x6

    .line 313
    invoke-static {v8, v9, v11}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 316
    move-result-object v8

    .line 317
    invoke-direct {v1, v6, v2, v8}, Landroidx/compose/material3/r50;-><init>(Landroidx/compose/foundation/interaction/h;ZLandroidx/compose/animation/core/z0;)V

    .line 320
    invoke-interface {v0, v1}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 323
    move-result-object v0

    .line 324
    invoke-virtual/range {v16 .. v16}, Lc0/y2;->I()F

    .line 327
    move-result v1

    .line 328
    const/4 v8, 0x2

    .line 329
    int-to-float v8, v8

    .line 330
    div-float v20, v1, v8

    .line 332
    const/16 v19, 0x0

    .line 334
    const-wide/16 v21, 0x0

    .line 336
    const/16 v23, 0x4

    .line 338
    const/16 v24, 0x0

    .line 340
    invoke-static/range {v19 .. v24}, Landroidx/compose/material3/ht;->e(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;

    .line 343
    move-result-object v1

    .line 344
    invoke-static {v0, v6, v1}, Landroidx/compose/foundation/a4;->e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;

    .line 347
    move-result-object v0

    .line 348
    move-object/from16 v1, p6

    .line 350
    invoke-static {v0, v14, v15, v1}, Landroidx/compose/foundation/y;->c(Landroidx/compose/ui/g0;JLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;

    .line 353
    move-result-object v0

    .line 354
    invoke-virtual {v7}, Landroidx/compose/ui/e$a;->i()Landroidx/compose/ui/e;

    .line 357
    move-result-object v7

    .line 358
    const/4 v11, 0x0

    .line 359
    invoke-static {v7, v11}, Landroidx/compose/foundation/layout/c0;->k(Landroidx/compose/ui/e;Z)Landroidx/compose/ui/layout/f1;

    .line 362
    move-result-object v7

    .line 363
    invoke-static {v9, v11}, Landroidx/compose/runtime/a0;->j(Landroidx/compose/runtime/h0;I)I

    .line 366
    move-result v8

    .line 367
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->u()Landroidx/compose/runtime/z0;

    .line 370
    move-result-object v11

    .line 371
    invoke-static {v9, v0}, Landroidx/compose/ui/n;->n(Landroidx/compose/runtime/h0;Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 374
    move-result-object v0

    .line 375
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->b()Lkotlin/jvm/functions/Function0;

    .line 378
    move-result-object v12

    .line 379
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->b0()Landroidx/compose/runtime/h;

    .line 382
    move-result-object v14

    .line 383
    if-eqz v14, :cond_17

    .line 385
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->A()V

    .line 388
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 391
    move-result v14

    .line 392
    if-eqz v14, :cond_13

    .line 394
    invoke-interface {v9, v12}, Landroidx/compose/runtime/h0;->z0(Lkotlin/jvm/functions/Function0;)V

    .line 397
    goto :goto_a

    .line 398
    :cond_13
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->v()V

    .line 401
    :goto_a
    invoke-static {v13, v9, v7, v9, v11}, Landroidx/compose/material/n;->a(Landroidx/compose/ui/node/g$a;Landroidx/compose/runtime/h0;Landroidx/compose/ui/layout/f1;Landroidx/compose/runtime/h0;Landroidx/compose/runtime/z0;)Lkotlin/jvm/functions/Function2;

    .line 404
    move-result-object v7

    .line 405
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->Y()Z

    .line 408
    move-result v11

    .line 409
    if-nez v11, :cond_14

    .line 411
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 414
    move-result-object v11

    .line 415
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 418
    move-result-object v12

    .line 419
    invoke-static {v11, v12}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 422
    move-result v11

    .line 423
    if-nez v11, :cond_15

    .line 425
    :cond_14
    invoke-static {v8, v9, v8, v7}, Landroidx/compose/material/o;->a(ILandroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V

    .line 428
    :cond_15
    invoke-virtual {v13}, Landroidx/compose/ui/node/g$a;->g()Lkotlin/jvm/functions/Function2;

    .line 431
    move-result-object v7

    .line 432
    invoke-static {v9, v0, v7}, Landroidx/compose/runtime/q9;->o(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 435
    if-eqz v5, :cond_16

    .line 437
    const v0, 0x49a95fff

    .line 440
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 443
    invoke-virtual {v4, v3, v2}, Landroidx/compose/material3/o20;->t(ZZ)J

    .line 446
    move-result-wide v7

    .line 447
    invoke-static {}, Landroidx/compose/material3/f7;->a()Landroidx/compose/runtime/g6;

    .line 450
    move-result-object v0

    .line 451
    invoke-static {v7, v8}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 454
    move-result-object v7

    .line 455
    invoke-virtual {v0, v7}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 458
    move-result-object v0

    .line 459
    sget v7, Landroidx/compose/runtime/h6;->i:I

    .line 461
    shr-int/lit8 v8, v10, 0x9

    .line 463
    and-int/lit8 v8, v8, 0x70

    .line 465
    or-int/2addr v7, v8

    .line 466
    invoke-static {v0, v5, v9, v7}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 469
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 472
    goto :goto_b

    .line 473
    :cond_16
    const v0, 0x49acf3f3

    .line 476
    invoke-interface {v9, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 479
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->J()V

    .line 482
    :goto_b
    invoke-static {v9}, Landroidx/compose/material3/h;->a(Landroidx/compose/runtime/h0;)Z

    .line 485
    move-result v0

    .line 486
    if-eqz v0, :cond_1a

    .line 488
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 491
    goto :goto_c

    .line 492
    :cond_17
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 495
    throw v18

    .line 496
    :cond_18
    invoke-static {}, Landroidx/compose/runtime/a0;->r()V

    .line 499
    throw v18

    .line 500
    :cond_19
    move-object v1, v7

    .line 501
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->E()V

    .line 504
    :cond_1a
    :goto_c
    invoke-interface {v9}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 507
    move-result-object v9

    .line 508
    if-eqz v9, :cond_1b

    .line 510
    new-instance v0, Landroidx/compose/material3/r20;

    .line 512
    move/from16 v8, p8

    .line 514
    move-object v7, v1

    .line 515
    move-object/from16 v1, p0

    .line 517
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/r20;-><init>(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/o20;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;I)V

    .line 520
    check-cast v9, Landroidx/compose/runtime/m6;

    .line 522
    invoke-virtual {v9, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 525
    :cond_1b
    return-void
.end method

.method private static final f(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/o20;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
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
    move v2, p1

    .line 9
    move v3, p2

    .line 10
    move-object v4, p3

    .line 11
    move-object v5, p4

    .line 12
    move-object v6, p5

    .line 13
    move-object/from16 v7, p6

    .line 15
    move-object/from16 v8, p8

    .line 17
    invoke-static/range {v1 .. v9}, Landroidx/compose/material3/s20;->e(Landroidx/compose/ui/g0;ZZLandroidx/compose/material3/o20;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/graphics/j5;Landroidx/compose/runtime/h0;I)V

    .line 20
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p0
.end method

.method public static final synthetic g()Landroidx/compose/animation/core/m2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/s20;->f:Landroidx/compose/animation/core/m2;

    .line 3
    return-object v0
.end method

.method public static final synthetic h()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/s20;->d:F

    .line 3
    return v0
.end method

.method public static final synthetic i()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/s20;->c:F

    .line 3
    return v0
.end method

.method public static final synthetic j()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/s20;->e:F

    .line 3
    return v0
.end method

.method public static final k()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/s20;->a:F

    .line 3
    return v0
.end method

.method public static final l()F
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/material3/s20;->b:F

    .line 3
    return v0
.end method
