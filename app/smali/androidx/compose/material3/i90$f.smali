.class final Landroidx/compose/material3/i90$f;
.super Ljava/lang/Object;
.source "Tooltip.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i90;->F(Landroidx/compose/ui/g0;Landroidx/compose/animation/core/n3;)Landroidx/compose/ui/g0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/runtime/h0;",
        "Ljava/lang/Integer;",
        "Landroidx/compose/ui/g0;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1654:1\n1925#2:1655\n1832#2,7:1656\n1925#2:1663\n1832#2,7:1664\n85#3:1671\n85#3:1672\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n*L\n1272#1:1655\n1272#1:1656,7\n1280#1:1663\n1280#1:1664,7\n1272#1:1671\n1280#1:1672\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n+ 2 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1654:1\n1925#2:1655\n1832#2,7:1656\n1925#2:1663\n1832#2,7:1664\n85#3:1671\n85#3:1672\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipKt$animateTooltip$2\n*L\n1272#1:1655\n1272#1:1656,7\n1280#1:1663\n1280#1:1664,7\n1272#1:1671\n1280#1:1672\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Landroidx/compose/animation/core/n3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/n3;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/i90$f;->a:Landroidx/compose/animation/core/n3;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method

.method private static final e(Landroidx/compose/runtime/d9;)F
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

.method private static final h(Landroidx/compose/runtime/d9;)F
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


# virtual methods
.method public final d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 39
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v7, p2

    .line 5
    const v1, -0x59518a75

    .line 8
    invoke-interface {v7, v1}, Landroidx/compose/runtime/h0;->N(I)V

    .line 11
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 14
    move-result v2

    .line 15
    const/4 v9, -0x1

    .line 16
    if-eqz v2, :cond_0

    .line 18
    const-string v2, "androidx.compose.material3.animateTooltip.<anonymous> (Tooltip.kt:1268)"

    .line 20
    move/from16 v3, p3

    .line 22
    invoke-static {v1, v3, v9, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 25
    :cond_0
    sget-object v1, Lc0/h1;->FastSpatial:Lc0/h1;

    .line 27
    const/4 v2, 0x6

    .line 28
    invoke-static {v1, v7, v2}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 31
    move-result-object v1

    .line 32
    sget-object v3, Lc0/h1;->FastEffects:Lc0/h1;

    .line 34
    invoke-static {v3, v7, v2}, Landroidx/compose/material3/jm;->b(Lc0/h1;Landroidx/compose/runtime/h0;I)Landroidx/compose/animation/core/z0;

    .line 37
    move-result-object v10

    .line 38
    iget-object v2, v0, Landroidx/compose/material3/i90$f;->a:Landroidx/compose/animation/core/n3;

    .line 40
    new-instance v3, Landroidx/compose/material3/i90$f$b;

    .line 42
    invoke-direct {v3, v1}, Landroidx/compose/material3/i90$f$b;-><init>(Landroidx/compose/animation/core/z0;)V

    .line 45
    sget-object v11, Lkotlin/jvm/internal/FloatCompanionObject;->a:Lkotlin/jvm/internal/FloatCompanionObject;

    .line 47
    invoke-static {v11}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v2}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 54
    move-result-object v1

    .line 55
    check-cast v1, Ljava/lang/Boolean;

    .line 57
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 60
    move-result v1

    .line 61
    const v4, -0x5c966d11

    .line 64
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 67
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 70
    move-result v6

    .line 71
    const-string v8, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1275)"

    .line 73
    const/4 v12, 0x0

    .line 74
    if-eqz v6, :cond_1

    .line 76
    invoke-static {v4, v12, v9, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 79
    :cond_1
    const v6, 0x3f4ccccd    # 0.8f

    .line 82
    const/high16 v13, 0x3f800000    # 1.0f

    .line 84
    if-eqz v1, :cond_2

    .line 86
    move v1, v13

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    move v1, v6

    .line 89
    :goto_0
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 92
    move-result v14

    .line 93
    if-eqz v14, :cond_3

    .line 95
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 98
    :cond_3
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 101
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 104
    move-result-object v1

    .line 105
    invoke-virtual {v2}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 108
    move-result-object v14

    .line 109
    check-cast v14, Ljava/lang/Boolean;

    .line 111
    invoke-virtual {v14}, Ljava/lang/Boolean;->booleanValue()Z

    .line 114
    move-result v14

    .line 115
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 118
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 121
    move-result v15

    .line 122
    if-eqz v15, :cond_4

    .line 124
    invoke-static {v4, v12, v9, v8}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 127
    :cond_4
    if-eqz v14, :cond_5

    .line 129
    move v6, v13

    .line 130
    :cond_5
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 133
    move-result v4

    .line 134
    if-eqz v4, :cond_6

    .line 136
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 139
    :cond_6
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 142
    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 145
    move-result-object v4

    .line 146
    invoke-virtual {v2}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    .line 149
    move-result-object v6

    .line 150
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 153
    move-result-object v8

    .line 154
    invoke-virtual {v3, v6, v7, v8}, Landroidx/compose/material3/i90$f$b;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    move-result-object v3

    .line 158
    check-cast v3, Landroidx/compose/animation/core/z0;

    .line 160
    const-string v6, "tooltip transition: scaling"

    .line 162
    const/high16 v8, 0x30000

    .line 164
    move-object/from16 v38, v2

    .line 166
    move-object v2, v1

    .line 167
    move-object/from16 v1, v38

    .line 169
    move-object/from16 v38, v4

    .line 171
    move-object v4, v3

    .line 172
    move-object/from16 v3, v38

    .line 174
    invoke-static/range {v1 .. v8}, Landroidx/compose/animation/core/y3;->B(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 177
    move-result-object v14

    .line 178
    iget-object v1, v0, Landroidx/compose/material3/i90$f;->a:Landroidx/compose/animation/core/n3;

    .line 180
    new-instance v2, Landroidx/compose/material3/i90$f$a;

    .line 182
    invoke-direct {v2, v10}, Landroidx/compose/material3/i90$f$a;-><init>(Landroidx/compose/animation/core/z0;)V

    .line 185
    invoke-static {v11}, Landroidx/compose/animation/core/v4;->P(Lkotlin/jvm/internal/FloatCompanionObject;)Landroidx/compose/animation/core/b4;

    .line 188
    move-result-object v5

    .line 189
    invoke-virtual {v1}, Landroidx/compose/animation/core/n3;->p()Ljava/lang/Object;

    .line 192
    move-result-object v3

    .line 193
    check-cast v3, Ljava/lang/Boolean;

    .line 195
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 198
    move-result v3

    .line 199
    const v4, 0x7b90285b

    .line 202
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 205
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 208
    move-result v6

    .line 209
    const-string v10, "androidx.compose.material3.animateTooltip.<anonymous>.<anonymous> (Tooltip.kt:1283)"

    .line 211
    if-eqz v6, :cond_7

    .line 213
    invoke-static {v4, v12, v9, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 216
    :cond_7
    const/4 v6, 0x0

    .line 217
    if-eqz v3, :cond_8

    .line 219
    move v3, v13

    .line 220
    goto :goto_1

    .line 221
    :cond_8
    move v3, v6

    .line 222
    :goto_1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 225
    move-result v11

    .line 226
    if-eqz v11, :cond_9

    .line 228
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 231
    :cond_9
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 234
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 237
    move-result-object v3

    .line 238
    invoke-virtual {v1}, Landroidx/compose/animation/core/n3;->y()Ljava/lang/Object;

    .line 241
    move-result-object v11

    .line 242
    check-cast v11, Ljava/lang/Boolean;

    .line 244
    invoke-virtual {v11}, Ljava/lang/Boolean;->booleanValue()Z

    .line 247
    move-result v11

    .line 248
    invoke-interface {v7, v4}, Landroidx/compose/runtime/h0;->N(I)V

    .line 251
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 254
    move-result v15

    .line 255
    if-eqz v15, :cond_a

    .line 257
    invoke-static {v4, v12, v9, v10}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 260
    :cond_a
    if-eqz v11, :cond_b

    .line 262
    goto :goto_2

    .line 263
    :cond_b
    move v13, v6

    .line 264
    :goto_2
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 267
    move-result v4

    .line 268
    if-eqz v4, :cond_c

    .line 270
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 273
    :cond_c
    invoke-interface {v7}, Landroidx/compose/runtime/h0;->J()V

    .line 276
    invoke-static {v13}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 279
    move-result-object v4

    .line 280
    invoke-virtual {v1}, Landroidx/compose/animation/core/n3;->w()Landroidx/compose/animation/core/n3$b;

    .line 283
    move-result-object v6

    .line 284
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 287
    move-result-object v9

    .line 288
    invoke-virtual {v2, v6, v7, v9}, Landroidx/compose/material3/i90$f$a;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    move-result-object v2

    .line 292
    check-cast v2, Landroidx/compose/animation/core/z0;

    .line 294
    const-string v6, "tooltip transition: alpha"

    .line 296
    move-object/from16 v38, v4

    .line 298
    move-object v4, v2

    .line 299
    move-object v2, v3

    .line 300
    move-object/from16 v3, v38

    .line 302
    invoke-static/range {v1 .. v8}, Landroidx/compose/animation/core/y3;->B(Landroidx/compose/animation/core/n3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/b4;Ljava/lang/String;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;

    .line 305
    move-result-object v1

    .line 306
    invoke-static {v14}, Landroidx/compose/material3/i90$f;->e(Landroidx/compose/runtime/d9;)F

    .line 309
    move-result v16

    .line 310
    check-cast v14, Landroidx/compose/animation/core/n3$d;

    .line 312
    invoke-virtual {v14}, Landroidx/compose/animation/core/n3$d;->getValue()Ljava/lang/Object;

    .line 315
    move-result-object v2

    .line 316
    check-cast v2, Ljava/lang/Number;

    .line 318
    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    .line 321
    move-result v17

    .line 322
    invoke-static {v1}, Landroidx/compose/material3/i90$f;->h(Landroidx/compose/runtime/d9;)F

    .line 325
    move-result v18

    .line 326
    const-wide/16 v33, 0x0

    .line 328
    const/16 v35, 0x0

    .line 330
    const/16 v19, 0x0

    .line 332
    const/16 v20, 0x0

    .line 334
    const/16 v21, 0x0

    .line 336
    const/16 v22, 0x0

    .line 338
    const/16 v23, 0x0

    .line 340
    const/16 v24, 0x0

    .line 342
    const/16 v25, 0x0

    .line 344
    const-wide/16 v26, 0x0

    .line 346
    const/16 v28, 0x0

    .line 348
    const/16 v29, 0x0

    .line 350
    const/16 v30, 0x0

    .line 352
    const-wide/16 v31, 0x0

    .line 354
    const v36, 0x1fff8

    .line 357
    const/16 v37, 0x0

    .line 359
    move-object/from16 v15, p1

    .line 361
    invoke-static/range {v15 .. v37}, Landroidx/compose/ui/graphics/i3;->g(Landroidx/compose/ui/g0;FFFFFFFFFFJLandroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/x4;JJIILjava/lang/Object;)Landroidx/compose/ui/g0;

    .line 364
    move-result-object v1

    .line 365
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 368
    move-result v2

    .line 369
    if-eqz v2, :cond_d

    .line 371
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 374
    :cond_d
    invoke-interface/range {p2 .. p2}, Landroidx/compose/runtime/h0;->J()V

    .line 377
    return-object v1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/g0;

    .line 3
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 5
    check-cast p3, Ljava/lang/Number;

    .line 7
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 10
    move-result p3

    .line 11
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/material3/i90$f;->d(Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
