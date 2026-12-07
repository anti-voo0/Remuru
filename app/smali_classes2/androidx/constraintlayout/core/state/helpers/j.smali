.class public Landroidx/constraintlayout/core/state/helpers/j;
.super Landroidx/constraintlayout/core/state/helpers/d;
.source "VerticalChainReference.java"


# direct methods
.method public constructor <init>(Landroidx/constraintlayout/core/state/k;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/constraintlayout/core/state/k$d;->VERTICAL_CHAIN:Landroidx/constraintlayout/core/state/k$d;

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/core/state/helpers/d;-><init>(Landroidx/constraintlayout/core/state/k;Landroidx/constraintlayout/core/state/k$d;)V

    .line 6
    return-void
.end method


# virtual methods
.method public apply()V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/state/f;->o0:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 6
    move-result v1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v3, v1, :cond_0

    .line 11
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v4

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    iget-object v5, p0, Landroidx/constraintlayout/core/state/f;->m0:Landroidx/constraintlayout/core/state/k;

    .line 19
    invoke-virtual {v5, v4}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 22
    move-result-object v4

    .line 23
    invoke-virtual {v4}, Landroidx/constraintlayout/core/state/a;->y()Landroidx/constraintlayout/core/state/a;

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/constraintlayout/core/state/f;->o0:Ljava/util/ArrayList;

    .line 29
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 32
    move-result v1

    .line 33
    const/4 v3, 0x0

    .line 34
    move v5, v2

    .line 35
    move-object v4, v3

    .line 36
    :goto_1
    if-ge v5, v1, :cond_6

    .line 38
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 41
    move-result-object v6

    .line 42
    add-int/lit8 v5, v5, 0x1

    .line 44
    iget-object v7, p0, Landroidx/constraintlayout/core/state/f;->m0:Landroidx/constraintlayout/core/state/k;

    .line 46
    invoke-virtual {v7, v6}, Landroidx/constraintlayout/core/state/k;->f(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 49
    move-result-object v7

    .line 50
    if-nez v4, :cond_3

    .line 52
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->S:Ljava/lang/Object;

    .line 54
    if-eqz v4, :cond_1

    .line 56
    invoke-virtual {v7, v4}, Landroidx/constraintlayout/core/state/a;->H0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 59
    move-result-object v4

    .line 60
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 62
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 65
    move-result-object v4

    .line 66
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 68
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 71
    goto :goto_2

    .line 72
    :cond_1
    iget-object v4, p0, Landroidx/constraintlayout/core/state/a;->T:Ljava/lang/Object;

    .line 74
    if-eqz v4, :cond_2

    .line 76
    invoke-virtual {v7, v4}, Landroidx/constraintlayout/core/state/a;->G0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 79
    move-result-object v4

    .line 80
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->o:I

    .line 82
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 85
    move-result-object v4

    .line 86
    iget v8, p0, Landroidx/constraintlayout/core/state/a;->u:I

    .line 88
    invoke-virtual {v4, v8}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    invoke-virtual {v7}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 95
    move-result-object v4

    .line 96
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 99
    move-result-object v4

    .line 100
    sget-object v8, Landroidx/constraintlayout/core/state/k;->o:Ljava/lang/Integer;

    .line 102
    invoke-virtual {v7, v8}, Landroidx/constraintlayout/core/state/a;->H0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 105
    move-result-object v8

    .line 106
    invoke-virtual {p0, v4}, Landroidx/constraintlayout/core/state/helpers/d;->b1(Ljava/lang/String;)F

    .line 109
    move-result v9

    .line 110
    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 113
    move-result-object v9

    .line 114
    invoke-virtual {v8, v9}, Landroidx/constraintlayout/core/state/a;->f0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 117
    move-result-object v8

    .line 118
    invoke-virtual {p0, v4}, Landroidx/constraintlayout/core/state/helpers/d;->a1(Ljava/lang/String;)F

    .line 121
    move-result v4

    .line 122
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 125
    move-result-object v4

    .line 126
    invoke-virtual {v8, v4}, Landroidx/constraintlayout/core/state/a;->h0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 129
    :goto_2
    move-object v4, v7

    .line 130
    :cond_3
    if-eqz v3, :cond_4

    .line 132
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 135
    move-result-object v8

    .line 136
    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    move-result-object v8

    .line 140
    invoke-virtual {v7}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 143
    move-result-object v9

    .line 144
    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 147
    move-result-object v9

    .line 148
    invoke-virtual {v7}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 151
    move-result-object v10

    .line 152
    invoke-virtual {v3, v10}, Landroidx/constraintlayout/core/state/a;->r(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 155
    move-result-object v10

    .line 156
    invoke-virtual {p0, v8}, Landroidx/constraintlayout/core/state/helpers/d;->Z0(Ljava/lang/String;)F

    .line 159
    move-result v11

    .line 160
    invoke-static {v11}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 163
    move-result-object v11

    .line 164
    invoke-virtual {v10, v11}, Landroidx/constraintlayout/core/state/a;->f0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 167
    move-result-object v10

    .line 168
    invoke-virtual {p0, v8}, Landroidx/constraintlayout/core/state/helpers/d;->Y0(Ljava/lang/String;)F

    .line 171
    move-result v8

    .line 172
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 175
    move-result-object v8

    .line 176
    invoke-virtual {v10, v8}, Landroidx/constraintlayout/core/state/a;->h0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 179
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 182
    move-result-object v3

    .line 183
    invoke-virtual {v7, v3}, Landroidx/constraintlayout/core/state/a;->G0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 186
    move-result-object v3

    .line 187
    invoke-virtual {p0, v9}, Landroidx/constraintlayout/core/state/helpers/d;->b1(Ljava/lang/String;)F

    .line 190
    move-result v8

    .line 191
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 194
    move-result-object v8

    .line 195
    invoke-virtual {v3, v8}, Landroidx/constraintlayout/core/state/a;->f0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 198
    move-result-object v3

    .line 199
    invoke-virtual {p0, v9}, Landroidx/constraintlayout/core/state/helpers/d;->a1(Ljava/lang/String;)F

    .line 202
    move-result v8

    .line 203
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 206
    move-result-object v8

    .line 207
    invoke-virtual {v3, v8}, Landroidx/constraintlayout/core/state/a;->h0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 210
    :cond_4
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 213
    move-result-object v3

    .line 214
    invoke-virtual {p0, v3}, Landroidx/constraintlayout/core/state/helpers/d;->d1(Ljava/lang/String;)F

    .line 217
    move-result v3

    .line 218
    const/high16 v6, -0x40800000    # -1.0f

    .line 220
    cmpl-float v6, v3, v6

    .line 222
    if-eqz v6, :cond_5

    .line 224
    invoke-virtual {v7, v3}, Landroidx/constraintlayout/core/state/a;->y0(F)V

    .line 227
    :cond_5
    move-object v3, v7

    .line 228
    goto/16 :goto_1

    .line 230
    :cond_6
    if-eqz v3, :cond_9

    .line 232
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->V:Ljava/lang/Object;

    .line 234
    if-eqz v0, :cond_7

    .line 236
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/core/state/a;->r(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 239
    move-result-object v0

    .line 240
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 242
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 245
    move-result-object v0

    .line 246
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 248
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 251
    goto :goto_3

    .line 252
    :cond_7
    iget-object v0, p0, Landroidx/constraintlayout/core/state/a;->W:Ljava/lang/Object;

    .line 254
    if-eqz v0, :cond_8

    .line 256
    invoke-virtual {v3, v0}, Landroidx/constraintlayout/core/state/a;->q(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 259
    move-result-object v0

    .line 260
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->p:I

    .line 262
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->e0(I)Landroidx/constraintlayout/core/state/a;

    .line 265
    move-result-object v0

    .line 266
    iget v1, p0, Landroidx/constraintlayout/core/state/a;->v:I

    .line 268
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/state/a;->g0(I)Landroidx/constraintlayout/core/state/a;

    .line 271
    goto :goto_3

    .line 272
    :cond_8
    invoke-virtual {v3}, Landroidx/constraintlayout/core/state/a;->getKey()Ljava/lang/Object;

    .line 275
    move-result-object v0

    .line 276
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 279
    move-result-object v0

    .line 280
    sget-object v1, Landroidx/constraintlayout/core/state/k;->o:Ljava/lang/Integer;

    .line 282
    invoke-virtual {v3, v1}, Landroidx/constraintlayout/core/state/a;->q(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 285
    move-result-object v1

    .line 286
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/state/helpers/d;->Z0(Ljava/lang/String;)F

    .line 289
    move-result v3

    .line 290
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 293
    move-result-object v3

    .line 294
    invoke-virtual {v1, v3}, Landroidx/constraintlayout/core/state/a;->f0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 297
    move-result-object v1

    .line 298
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/state/helpers/d;->Y0(Ljava/lang/String;)F

    .line 301
    move-result v0

    .line 302
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v1, v0}, Landroidx/constraintlayout/core/state/a;->h0(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/a;

    .line 309
    :cond_9
    :goto_3
    if-nez v4, :cond_a

    .line 311
    goto :goto_4

    .line 312
    :cond_a
    iget v0, p0, Landroidx/constraintlayout/core/state/helpers/d;->q0:F

    .line 314
    const/high16 v1, 0x3f000000    # 0.5f

    .line 316
    cmpl-float v1, v0, v1

    .line 318
    if-eqz v1, :cond_b

    .line 320
    invoke-virtual {v4, v0}, Landroidx/constraintlayout/core/state/a;->M0(F)Landroidx/constraintlayout/core/state/a;

    .line 323
    :cond_b
    sget-object v0, Landroidx/constraintlayout/core/state/helpers/j$a;->a:[I

    .line 325
    iget-object v1, p0, Landroidx/constraintlayout/core/state/helpers/d;->w0:Landroidx/constraintlayout/core/state/k$a;

    .line 327
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 330
    move-result v1

    .line 331
    aget v0, v0, v1

    .line 333
    const/4 v1, 0x1

    .line 334
    if-eq v0, v1, :cond_e

    .line 336
    const/4 v2, 0x2

    .line 337
    if-eq v0, v2, :cond_d

    .line 339
    const/4 v1, 0x3

    .line 340
    if-eq v0, v1, :cond_c

    .line 342
    :goto_4
    return-void

    .line 343
    :cond_c
    invoke-virtual {v4, v2}, Landroidx/constraintlayout/core/state/a;->x0(I)V

    .line 346
    return-void

    .line 347
    :cond_d
    invoke-virtual {v4, v1}, Landroidx/constraintlayout/core/state/a;->x0(I)V

    .line 350
    return-void

    .line 351
    :cond_e
    invoke-virtual {v4, v2}, Landroidx/constraintlayout/core/state/a;->x0(I)V

    .line 354
    return-void
.end method
