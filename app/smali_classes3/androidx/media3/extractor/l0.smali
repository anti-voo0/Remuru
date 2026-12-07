.class public final Landroidx/media3/extractor/l0;
.super Ljava/lang/Object;
.source "HevcConfig.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "[B>;"
        }
    .end annotation
.end field

.field public final b:I

.field public final c:I

.field public final d:I

.field public final e:I

.field public final f:I

.field public final g:I

.field public final h:I

.field public final i:I

.field public final j:I

.field public final k:I

.field public final l:I

.field public final m:I

.field public final n:F

.field public final o:I

.field public final p:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final q:Landroidx/media3/container/h$k;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/util/List;IIIIIIIIIIIIFILjava/lang/String;Landroidx/media3/container/h$k;)V
    .locals 0
    .param p16    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p17    # Landroidx/media3/container/h$k;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "[B>;IIIIIIIIIIIIFI",
            "Ljava/lang/String;",
            "Landroidx/media3/container/h$k;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/l0;->a:Ljava/util/List;

    .line 6
    iput p2, p0, Landroidx/media3/extractor/l0;->b:I

    .line 8
    iput p3, p0, Landroidx/media3/extractor/l0;->c:I

    .line 10
    iput p4, p0, Landroidx/media3/extractor/l0;->d:I

    .line 12
    iput p5, p0, Landroidx/media3/extractor/l0;->e:I

    .line 14
    iput p6, p0, Landroidx/media3/extractor/l0;->f:I

    .line 16
    iput p7, p0, Landroidx/media3/extractor/l0;->g:I

    .line 18
    iput p8, p0, Landroidx/media3/extractor/l0;->h:I

    .line 20
    iput p9, p0, Landroidx/media3/extractor/l0;->i:I

    .line 22
    iput p10, p0, Landroidx/media3/extractor/l0;->j:I

    .line 24
    iput p11, p0, Landroidx/media3/extractor/l0;->k:I

    .line 26
    iput p12, p0, Landroidx/media3/extractor/l0;->l:I

    .line 28
    iput p13, p0, Landroidx/media3/extractor/l0;->m:I

    .line 30
    iput p14, p0, Landroidx/media3/extractor/l0;->n:F

    .line 32
    iput p15, p0, Landroidx/media3/extractor/l0;->o:I

    .line 34
    move-object/from16 p1, p16

    .line 36
    iput-object p1, p0, Landroidx/media3/extractor/l0;->p:Ljava/lang/String;

    .line 38
    move-object/from16 p1, p17

    .line 40
    iput-object p1, p0, Landroidx/media3/extractor/l0;->q:Landroidx/media3/container/h$k;

    .line 42
    return-void
.end method

.method public static a(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/l0;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p0, v0, v1}, Landroidx/media3/extractor/l0;->b(Landroidx/media3/common/util/s0;ZLandroidx/media3/container/h$k;)Landroidx/media3/extractor/l0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static b(Landroidx/media3/common/util/s0;ZLandroidx/media3/container/h$k;)Landroidx/media3/extractor/l0;
    .locals 38
    .param p2    # Landroidx/media3/container/h$k;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v1, 0x4

    .line 4
    if-eqz p1, :cond_0

    .line 6
    :try_start_0
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 9
    goto :goto_0

    .line 10
    :catch_0
    move-exception v0

    .line 11
    goto/16 :goto_9

    .line 13
    :cond_0
    const/16 v2, 0x15

    .line 15
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 18
    :goto_0
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 21
    move-result v2

    .line 22
    and-int/lit8 v2, v2, 0x3

    .line 24
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 27
    move-result v3

    .line 28
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 31
    move-result v4

    .line 32
    const/4 v5, 0x0

    .line 33
    move v6, v5

    .line 34
    move v7, v6

    .line 35
    :goto_1
    const/4 v8, 0x1

    .line 36
    if-ge v6, v3, :cond_2

    .line 38
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 41
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 44
    move-result v8

    .line 45
    move v9, v5

    .line 46
    :goto_2
    if-ge v9, v8, :cond_1

    .line 48
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 51
    move-result v10

    .line 52
    add-int/lit8 v11, v10, 0x4

    .line 54
    add-int/2addr v7, v11

    .line 55
    invoke-virtual {v0, v10}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 58
    add-int/lit8 v9, v9, 0x1

    .line 60
    goto :goto_2

    .line 61
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    invoke-virtual {v0, v4}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 67
    new-array v4, v7, [B

    .line 69
    const/4 v6, -0x1

    .line 70
    const/high16 v9, 0x3f800000    # 1.0f

    .line 72
    const/4 v10, 0x0

    .line 73
    move-object/from16 v28, p2

    .line 75
    move v14, v6

    .line 76
    move v15, v14

    .line 77
    move/from16 v16, v15

    .line 79
    move/from16 v17, v16

    .line 81
    move/from16 v18, v17

    .line 83
    move/from16 v19, v18

    .line 85
    move/from16 v20, v19

    .line 87
    move/from16 v21, v20

    .line 89
    move/from16 v22, v21

    .line 91
    move/from16 v23, v22

    .line 93
    move/from16 v24, v23

    .line 95
    move/from16 v26, v24

    .line 97
    move/from16 v25, v9

    .line 99
    move-object/from16 v27, v10

    .line 101
    move v6, v5

    .line 102
    move v9, v6

    .line 103
    :goto_3
    if-ge v6, v3, :cond_9

    .line 105
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    .line 108
    move-result v10

    .line 109
    and-int/lit8 v10, v10, 0x3f

    .line 111
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 114
    move-result v11

    .line 115
    move v13, v5

    .line 116
    move-object/from16 v12, v28

    .line 118
    :goto_4
    if-ge v13, v11, :cond_8

    .line 120
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    .line 123
    move-result v1

    .line 124
    move/from16 v29, v8

    .line 126
    sget-object v8, Landroidx/media3/container/h;->F:[B

    .line 128
    move/from16 v30, v2

    .line 130
    array-length v2, v8

    .line 131
    invoke-static {v8, v5, v4, v9, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 134
    array-length v2, v8

    .line 135
    add-int/2addr v9, v2

    .line 136
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->f()[B

    .line 139
    move-result-object v2

    .line 140
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    .line 143
    move-result v8

    .line 144
    invoke-static {v2, v8, v4, v9, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 147
    const/16 v2, 0x20

    .line 149
    if-ne v10, v2, :cond_3

    .line 151
    if-nez v13, :cond_3

    .line 153
    add-int v2, v9, v1

    .line 155
    invoke-static {v4, v9, v2}, Landroidx/media3/container/h;->C([BII)Landroidx/media3/container/h$k;

    .line 158
    move-result-object v12

    .line 159
    move/from16 v31, v3

    .line 161
    goto/16 :goto_6

    .line 163
    :cond_3
    const/16 v2, 0x21

    .line 165
    if-ne v10, v2, :cond_6

    .line 167
    if-nez v13, :cond_6

    .line 169
    add-int v2, v9, v1

    .line 171
    invoke-static {v4, v9, v2, v12}, Landroidx/media3/container/h;->y([BIILandroidx/media3/container/h$k;)Landroidx/media3/container/h$h;

    .line 174
    move-result-object v2

    .line 175
    iget v8, v2, Landroidx/media3/container/h$h;->b:I

    .line 177
    add-int/lit8 v14, v8, 0x1

    .line 179
    iget v15, v2, Landroidx/media3/container/h$h;->h:I

    .line 181
    iget v8, v2, Landroidx/media3/container/h$h;->i:I

    .line 183
    iget v5, v2, Landroidx/media3/container/h$h;->j:I

    .line 185
    move/from16 v31, v3

    .line 187
    iget v3, v2, Landroidx/media3/container/h$h;->k:I

    .line 189
    move/from16 v16, v3

    .line 191
    iget v3, v2, Landroidx/media3/container/h$h;->e:I

    .line 193
    add-int/lit8 v19, v3, 0x8

    .line 195
    iget v3, v2, Landroidx/media3/container/h$h;->f:I

    .line 197
    add-int/lit8 v20, v3, 0x8

    .line 199
    iget v3, v2, Landroidx/media3/container/h$h;->n:I

    .line 201
    move/from16 v17, v3

    .line 203
    iget v3, v2, Landroidx/media3/container/h$h;->o:I

    .line 205
    move/from16 v18, v3

    .line 207
    iget v3, v2, Landroidx/media3/container/h$h;->p:I

    .line 209
    move/from16 v21, v3

    .line 211
    iget v3, v2, Landroidx/media3/container/h$h;->l:F

    .line 213
    move/from16 v22, v3

    .line 215
    iget v3, v2, Landroidx/media3/container/h$h;->m:I

    .line 217
    iget-object v2, v2, Landroidx/media3/container/h$h;->c:Landroidx/media3/container/h$c;

    .line 219
    if-eqz v2, :cond_4

    .line 221
    move/from16 v23, v3

    .line 223
    iget v3, v2, Landroidx/media3/container/h$c;->a:I

    .line 225
    move/from16 v32, v3

    .line 227
    iget-boolean v3, v2, Landroidx/media3/container/h$c;->b:Z

    .line 229
    move/from16 v33, v3

    .line 231
    iget v3, v2, Landroidx/media3/container/h$c;->c:I

    .line 233
    move/from16 v34, v3

    .line 235
    iget v3, v2, Landroidx/media3/container/h$c;->d:I

    .line 237
    move/from16 v35, v3

    .line 239
    iget-object v3, v2, Landroidx/media3/container/h$c;->e:[I

    .line 241
    iget v2, v2, Landroidx/media3/container/h$c;->f:I

    .line 243
    move/from16 v37, v2

    .line 245
    move-object/from16 v36, v3

    .line 247
    invoke-static/range {v32 .. v37}, Landroidx/media3/common/util/m;->l(IZII[II)Ljava/lang/String;

    .line 250
    move-result-object v27

    .line 251
    goto :goto_5

    .line 252
    :cond_4
    move/from16 v23, v3

    .line 254
    :goto_5
    move/from16 v25, v22

    .line 256
    move/from16 v26, v23

    .line 258
    move/from16 v22, v18

    .line 260
    move/from16 v23, v21

    .line 262
    move/from16 v18, v16

    .line 264
    move/from16 v21, v17

    .line 266
    move/from16 v17, v5

    .line 268
    move/from16 v16, v8

    .line 270
    :cond_5
    const/4 v5, 0x0

    .line 271
    goto :goto_6

    .line 272
    :cond_6
    move/from16 v31, v3

    .line 274
    const/16 v2, 0x27

    .line 276
    if-ne v10, v2, :cond_5

    .line 278
    if-nez v13, :cond_5

    .line 280
    add-int v2, v9, v1

    .line 282
    invoke-static {v4, v9, v2}, Landroidx/media3/container/h;->x([BII)Landroidx/media3/container/h$g;

    .line 285
    move-result-object v2

    .line 286
    if-eqz v2, :cond_5

    .line 288
    if-eqz v12, :cond_5

    .line 290
    iget v2, v2, Landroidx/media3/container/h$g;->d:I

    .line 292
    iget-object v3, v12, Landroidx/media3/container/h$k;->b:Lcom/google/common/collect/k6;

    .line 294
    const/4 v5, 0x0

    .line 295
    invoke-interface {v3, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 298
    move-result-object v3

    .line 299
    check-cast v3, Landroidx/media3/container/h$a;

    .line 301
    iget v3, v3, Landroidx/media3/container/h$a;->b:I

    .line 303
    if-ne v2, v3, :cond_7

    .line 305
    const/16 v24, 0x4

    .line 307
    goto :goto_6

    .line 308
    :cond_7
    const/4 v2, 0x5

    .line 309
    move/from16 v24, v2

    .line 311
    :goto_6
    add-int/2addr v9, v1

    .line 312
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 315
    add-int/lit8 v13, v13, 0x1

    .line 317
    move/from16 v8, v29

    .line 319
    move/from16 v2, v30

    .line 321
    move/from16 v3, v31

    .line 323
    const/4 v1, 0x4

    .line 324
    goto/16 :goto_4

    .line 326
    :cond_8
    move/from16 v30, v2

    .line 328
    move/from16 v31, v3

    .line 330
    move/from16 v29, v8

    .line 332
    add-int/lit8 v6, v6, 0x1

    .line 334
    move-object/from16 v28, v12

    .line 336
    const/4 v1, 0x4

    .line 337
    goto/16 :goto_3

    .line 339
    :cond_9
    move/from16 v30, v2

    .line 341
    move/from16 v29, v8

    .line 343
    if-nez v7, :cond_a

    .line 345
    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 347
    :goto_7
    move-object v12, v0

    .line 348
    goto :goto_8

    .line 349
    :cond_a
    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 352
    move-result-object v0

    .line 353
    goto :goto_7

    .line 354
    :goto_8
    new-instance v11, Landroidx/media3/extractor/l0;

    .line 356
    add-int/lit8 v13, v30, 0x1

    .line 358
    invoke-direct/range {v11 .. v28}, Landroidx/media3/extractor/l0;-><init>(Ljava/util/List;IIIIIIIIIIIIFILjava/lang/String;Landroidx/media3/container/h$k;)V
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 361
    return-object v11

    .line 362
    :goto_9
    if-eqz p1, :cond_b

    .line 364
    const-string v1, "L-HEVC config"

    .line 366
    goto :goto_a

    .line 367
    :cond_b
    const-string v1, "HEVC config"

    .line 369
    :goto_a
    const-string v2, "Error parsing"

    .line 371
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 374
    move-result-object v1

    .line 375
    invoke-static {v1, v0}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 378
    move-result-object v0

    .line 379
    throw v0
.end method

.method public static c(Landroidx/media3/common/util/s0;Landroidx/media3/container/h$k;)Landroidx/media3/extractor/l0;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0, p1}, Landroidx/media3/extractor/l0;->b(Landroidx/media3/common/util/s0;ZLandroidx/media3/container/h$k;)Landroidx/media3/extractor/l0;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method
