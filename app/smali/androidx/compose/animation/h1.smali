.class public final Landroidx/compose/animation/h1;
.super Ljava/lang/Object;
.source "LookaheadAnimationVisualDebugHelper.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0003\u001aT\u0010\u000b\u001a\u00020\u00082\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00002\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0008\tH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a*\u0010\u000e\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u00022\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00080\u0007\u00a2\u0006\u0002\u0008\tH\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\"\u0016\u0010\u0012\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u0011\" \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0015\u00a8\u0006\u0017"
    }
    d2 = {
        "",
        "isEnabled",
        "Landroidx/compose/ui/graphics/h2;",
        "overlayColor",
        "multipleMatchesColor",
        "unmatchedElementColor",
        "isShowKeyLabelEnabled",
        "Lkotlin/Function0;",
        "",
        "Landroidx/compose/runtime/q;",
        "content",
        "b",
        "(ZJJJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V",
        "debugColor",
        "a",
        "(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V",
        "",
        "I",
        "colorIndex",
        "Landroidx/collection/r2;",
        "",
        "Landroidx/collection/r2;",
        "keyToColor",
        "animation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static a:I

.field private static final b:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Ljava/lang/Object;",
            "Landroidx/compose/ui/graphics/h2;",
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
    new-instance v0, Landroidx/collection/r2;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-direct {v0, v3, v1, v2}, Landroidx/collection/r2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 9
    sput-object v0, Landroidx/compose/animation/h1;->b:Landroidx/collection/r2;

    .line 11
    return-void
.end method

.method public static final a(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V
    .locals 4
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/animation/s0;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x56de
        key = 0x62c5c3b7
        startOffset = 0x55e6
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x62c5c3b7

    .line 4
    invoke-interface {p3, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object p3

    .line 8
    and-int/lit8 v1, p4, 0x6

    .line 10
    if-nez v1, :cond_1

    .line 12
    invoke-interface {p3, p0, p1}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x2

    .line 21
    :goto_0
    or-int/2addr v1, p4

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move v1, p4

    .line 24
    :goto_1
    and-int/lit8 v2, p4, 0x30

    .line 26
    if-nez v2, :cond_3

    .line 28
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 31
    move-result v2

    .line 32
    if-eqz v2, :cond_2

    .line 34
    const/16 v2, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v2, 0x10

    .line 39
    :goto_2
    or-int/2addr v1, v2

    .line 40
    :cond_3
    and-int/lit8 v2, v1, 0x13

    .line 42
    const/16 v3, 0x12

    .line 44
    if-eq v2, v3, :cond_4

    .line 46
    const/4 v2, 0x1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    const/4 v2, 0x0

    .line 49
    :goto_3
    and-int/lit8 v3, v1, 0x1

    .line 51
    invoke-interface {p3, v2, v3}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 54
    move-result v2

    .line 55
    if-eqz v2, :cond_6

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 60
    move-result v2

    .line 61
    if-eqz v2, :cond_5

    .line 63
    const/4 v2, -0x1

    .line 64
    const-string v3, "androidx.compose.animation.CustomizedLookaheadAnimationVisualDebugging (LookaheadAnimationVisualDebugHelper.kt:591)"

    .line 66
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 69
    :cond_5
    invoke-static {}, Landroidx/compose/animation/d0;->a()Landroidx/compose/runtime/g6;

    .line 72
    move-result-object v0

    .line 73
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->n(J)Landroidx/compose/ui/graphics/h2;

    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 80
    move-result-object v0

    .line 81
    sget v2, Landroidx/compose/runtime/h6;->i:I

    .line 83
    and-int/lit8 v1, v1, 0x70

    .line 85
    or-int/2addr v1, v2

    .line 86
    invoke-static {v0, p2, p3, v1}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 89
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 92
    move-result v0

    .line 93
    if-eqz v0, :cond_7

    .line 95
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 98
    goto :goto_4

    .line 99
    :cond_6
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->E()V

    .line 102
    :cond_7
    :goto_4
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 105
    move-result-object p3

    .line 106
    if-eqz p3, :cond_8

    .line 108
    new-instance v0, Landroidx/compose/animation/h1$a;

    .line 110
    invoke-direct {v0, p0, p1, p2, p4}, Landroidx/compose/animation/h1$a;-><init>(JLkotlin/jvm/functions/Function2;I)V

    .line 113
    check-cast p3, Landroidx/compose/runtime/m6;

    .line 115
    invoke-virtual {p3, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 118
    :cond_8
    return-void
.end method

.method public static final b(ZJJJZLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
    .locals 29
    .param p8    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p9    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/animation/s0;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x52c5
        key = 0x66afb19e
        startOffset = 0x502b
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Landroidx/compose/runtime/r;
        scheme = "[0[0]]"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZJJJZ",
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
    move-object/from16 v9, p8

    .line 3
    move/from16 v10, p10

    .line 5
    const v0, 0x66afb19e

    .line 8
    move-object/from16 v1, p9

    .line 10
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 13
    move-result-object v1

    .line 14
    and-int/lit8 v2, p11, 0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    or-int/lit8 v3, v10, 0x6

    .line 20
    move v4, v3

    .line 21
    move/from16 v3, p0

    .line 23
    goto :goto_1

    .line 24
    :cond_0
    and-int/lit8 v3, v10, 0x6

    .line 26
    if-nez v3, :cond_2

    .line 28
    move/from16 v3, p0

    .line 30
    invoke-interface {v1, v3}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 33
    move-result v4

    .line 34
    if-eqz v4, :cond_1

    .line 36
    const/4 v4, 0x4

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    const/4 v4, 0x2

    .line 39
    :goto_0
    or-int/2addr v4, v10

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    move/from16 v3, p0

    .line 43
    move v4, v10

    .line 44
    :goto_1
    and-int/lit8 v5, p11, 0x2

    .line 46
    if-eqz v5, :cond_4

    .line 48
    or-int/lit8 v4, v4, 0x30

    .line 50
    :cond_3
    move-wide/from16 v6, p1

    .line 52
    goto :goto_3

    .line 53
    :cond_4
    and-int/lit8 v6, v10, 0x30

    .line 55
    if-nez v6, :cond_3

    .line 57
    move-wide/from16 v6, p1

    .line 59
    invoke-interface {v1, v6, v7}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 62
    move-result v8

    .line 63
    if-eqz v8, :cond_5

    .line 65
    const/16 v8, 0x20

    .line 67
    goto :goto_2

    .line 68
    :cond_5
    const/16 v8, 0x10

    .line 70
    :goto_2
    or-int/2addr v4, v8

    .line 71
    :goto_3
    and-int/lit8 v8, p11, 0x4

    .line 73
    if-eqz v8, :cond_7

    .line 75
    or-int/lit16 v4, v4, 0x180

    .line 77
    :cond_6
    move-wide/from16 v11, p3

    .line 79
    goto :goto_5

    .line 80
    :cond_7
    and-int/lit16 v11, v10, 0x180

    .line 82
    if-nez v11, :cond_6

    .line 84
    move-wide/from16 v11, p3

    .line 86
    invoke-interface {v1, v11, v12}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 89
    move-result v13

    .line 90
    if-eqz v13, :cond_8

    .line 92
    const/16 v13, 0x100

    .line 94
    goto :goto_4

    .line 95
    :cond_8
    const/16 v13, 0x80

    .line 97
    :goto_4
    or-int/2addr v4, v13

    .line 98
    :goto_5
    and-int/lit8 v13, p11, 0x8

    .line 100
    if-eqz v13, :cond_a

    .line 102
    or-int/lit16 v4, v4, 0xc00

    .line 104
    :cond_9
    move-wide/from16 v14, p5

    .line 106
    goto :goto_7

    .line 107
    :cond_a
    and-int/lit16 v14, v10, 0xc00

    .line 109
    if-nez v14, :cond_9

    .line 111
    move-wide/from16 v14, p5

    .line 113
    invoke-interface {v1, v14, v15}, Landroidx/compose/runtime/h0;->U(J)Z

    .line 116
    move-result v16

    .line 117
    if-eqz v16, :cond_b

    .line 119
    const/16 v16, 0x800

    .line 121
    goto :goto_6

    .line 122
    :cond_b
    const/16 v16, 0x400

    .line 124
    :goto_6
    or-int v4, v4, v16

    .line 126
    :goto_7
    and-int/lit8 v16, p11, 0x10

    .line 128
    if-eqz v16, :cond_d

    .line 130
    or-int/lit16 v4, v4, 0x6000

    .line 132
    :cond_c
    move/from16 v0, p7

    .line 134
    goto :goto_9

    .line 135
    :cond_d
    and-int/lit16 v0, v10, 0x6000

    .line 137
    if-nez v0, :cond_c

    .line 139
    move/from16 v0, p7

    .line 141
    invoke-interface {v1, v0}, Landroidx/compose/runtime/h0;->P(Z)Z

    .line 144
    move-result v17

    .line 145
    if-eqz v17, :cond_e

    .line 147
    const/16 v17, 0x4000

    .line 149
    goto :goto_8

    .line 150
    :cond_e
    const/16 v17, 0x2000

    .line 152
    :goto_8
    or-int v4, v4, v17

    .line 154
    :goto_9
    const/high16 v17, 0x30000

    .line 156
    and-int v17, v10, v17

    .line 158
    if-nez v17, :cond_10

    .line 160
    invoke-interface {v1, v9}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 163
    move-result v17

    .line 164
    if-eqz v17, :cond_f

    .line 166
    const/high16 v17, 0x20000

    .line 168
    goto :goto_a

    .line 169
    :cond_f
    const/high16 v17, 0x10000

    .line 171
    :goto_a
    or-int v4, v4, v17

    .line 173
    :cond_10
    const v17, 0x12493

    .line 176
    and-int v0, v4, v17

    .line 178
    const/16 v17, 0x1

    .line 180
    move/from16 p9, v2

    .line 182
    const v2, 0x12492

    .line 185
    const/16 v18, 0x0

    .line 187
    if-eq v0, v2, :cond_11

    .line 189
    move/from16 v0, v17

    .line 191
    goto :goto_b

    .line 192
    :cond_11
    move/from16 v0, v18

    .line 194
    :goto_b
    and-int/lit8 v2, v4, 0x1

    .line 196
    invoke-interface {v1, v0, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 199
    move-result v0

    .line 200
    if-eqz v0, :cond_19

    .line 202
    if-eqz p9, :cond_12

    .line 204
    move/from16 v20, v17

    .line 206
    goto :goto_c

    .line 207
    :cond_12
    move/from16 v20, v3

    .line 209
    :goto_c
    if-eqz v5, :cond_13

    .line 211
    const-wide v2, 0x8034a853L

    .line 216
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/j2;->d(J)J

    .line 219
    move-result-wide v2

    .line 220
    move-wide/from16 v21, v2

    .line 222
    goto :goto_d

    .line 223
    :cond_13
    move-wide/from16 v21, v6

    .line 225
    :goto_d
    if-eqz v8, :cond_14

    .line 227
    const-wide v2, 0xffea4335L

    .line 232
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/j2;->d(J)J

    .line 235
    move-result-wide v2

    .line 236
    move-wide/from16 v23, v2

    .line 238
    goto :goto_e

    .line 239
    :cond_14
    move-wide/from16 v23, v11

    .line 241
    :goto_e
    if-eqz v13, :cond_15

    .line 243
    const-wide v2, 0xff9aa0a6L

    .line 248
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/j2;->d(J)J

    .line 251
    move-result-wide v2

    .line 252
    move-wide/from16 v25, v2

    .line 254
    goto :goto_f

    .line 255
    :cond_15
    move-wide/from16 v25, v14

    .line 257
    :goto_f
    if-eqz v16, :cond_16

    .line 259
    move/from16 v27, v18

    .line 261
    goto :goto_10

    .line 262
    :cond_16
    move/from16 v27, p7

    .line 264
    :goto_10
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 267
    move-result v0

    .line 268
    if-eqz v0, :cond_17

    .line 270
    const/4 v0, -0x1

    .line 271
    const-string v2, "androidx.compose.animation.LookaheadAnimationVisualDebugging (LookaheadAnimationVisualDebugHelper.kt:558)"

    .line 273
    const v3, 0x66afb19e

    .line 276
    invoke-static {v3, v4, v0, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 279
    :cond_17
    invoke-static {}, Landroidx/compose/animation/d0;->c()Landroidx/compose/runtime/g6;

    .line 282
    move-result-object v0

    .line 283
    new-instance v19, Landroidx/compose/animation/e1;

    .line 285
    const/16 v28, 0x0

    .line 287
    invoke-direct/range {v19 .. v28}, Landroidx/compose/animation/e1;-><init>(ZJJJZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 290
    move-object/from16 v2, v19

    .line 292
    invoke-virtual {v0, v2}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 295
    move-result-object v0

    .line 296
    sget v2, Landroidx/compose/runtime/h6;->i:I

    .line 298
    shr-int/lit8 v3, v4, 0xc

    .line 300
    and-int/lit8 v3, v3, 0x70

    .line 302
    or-int/2addr v2, v3

    .line 303
    invoke-static {v0, v9, v1, v2}, Landroidx/compose/runtime/y0;->f(Landroidx/compose/runtime/h6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V

    .line 306
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 309
    move-result v0

    .line 310
    if-eqz v0, :cond_18

    .line 312
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 315
    :cond_18
    move-wide/from16 v2, v21

    .line 317
    move-wide/from16 v4, v23

    .line 319
    move-wide/from16 v6, v25

    .line 321
    move/from16 v8, v27

    .line 323
    goto :goto_11

    .line 324
    :cond_19
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->E()V

    .line 327
    move/from16 v8, p7

    .line 329
    move/from16 v20, v3

    .line 331
    move-wide v2, v6

    .line 332
    move-wide v4, v11

    .line 333
    move-wide v6, v14

    .line 334
    :goto_11
    invoke-interface {v1}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 337
    move-result-object v12

    .line 338
    if-eqz v12, :cond_1a

    .line 340
    new-instance v0, Landroidx/compose/animation/h1$b;

    .line 342
    move/from16 v11, p11

    .line 344
    move/from16 v1, v20

    .line 346
    invoke-direct/range {v0 .. v11}, Landroidx/compose/animation/h1$b;-><init>(ZJJJZLkotlin/jvm/functions/Function2;II)V

    .line 349
    check-cast v12, Landroidx/compose/runtime/m6;

    .line 351
    invoke-virtual {v12, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 354
    :cond_1a
    return-void
.end method

.method public static final synthetic c()I
    .locals 1

    .prologue
    .line 1
    sget v0, Landroidx/compose/animation/h1;->a:I

    .line 3
    return v0
.end method

.method public static final synthetic d()Landroidx/collection/r2;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/h1;->b:Landroidx/collection/r2;

    .line 3
    return-object v0
.end method

.method public static final synthetic e(I)V
    .locals 0

    .prologue
    .line 1
    sput p0, Landroidx/compose/animation/h1;->a:I

    .line 3
    return-void
.end method
