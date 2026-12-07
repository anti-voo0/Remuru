.class public final Landroidx/media3/extractor/mp4/b;
.super Ljava/lang/Object;
.source "BoxParser.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/mp4/b$k;,
        Landroidx/media3/extractor/mp4/b$e;,
        Landroidx/media3/extractor/mp4/b$h;,
        Landroidx/media3/extractor/mp4/b$i;,
        Landroidx/media3/extractor/mp4/b$j;,
        Landroidx/media3/extractor/mp4/b$f;,
        Landroidx/media3/extractor/mp4/b$b;,
        Landroidx/media3/extractor/mp4/b$c;,
        Landroidx/media3/extractor/mp4/b$l;,
        Landroidx/media3/extractor/mp4/b$d;,
        Landroidx/media3/extractor/mp4/b$g;,
        Landroidx/media3/extractor/mp4/b$a;
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:I = 0x636c6370

.field private static final c:I = 0x6d647461

.field private static final d:I = 0x6d657461

.field private static final e:I = 0x6e636c63

.field private static final f:I = 0x6e636c78

.field private static final g:I = 0x7362746c

.field private static final h:I = 0x736f756e

.field private static final i:I = 0x73756274

.field private static final j:I = 0x73756270

.field private static final k:I = 0x74657874

.field private static final l:I = 0x76696465

.field private static final m:I = 0x1f40

.field private static final n:I = 0x3e80

.field private static final o:I = 0x4

.field private static final p:I = 0x2

.field private static final q:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "BoxParsers"

    sput-object v0, Landroidx/media3/extractor/mp4/b;->a:Ljava/lang/String;

    .line 1
    const-string v0, "OpusHead"

    .line 3
    invoke-static {v0}, Landroidx/media3/common/util/r1;->Y0(Ljava/lang/String;)[B

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/media3/extractor/mp4/b;->q:[B

    .line 9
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

.method private static A(Landroidx/media3/common/util/s0;IILjava/lang/String;)Landroidx/media3/extractor/mp4/z;
    .locals 11
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x8

    .line 3
    :goto_0
    sub-int v1, v0, p1

    .line 5
    const/4 v2, 0x0

    .line 6
    if-ge v1, p2, :cond_4

    .line 8
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 11
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 18
    move-result v3

    .line 19
    const v4, 0x74656e63

    .line 22
    if-ne v3, v4, :cond_3

    .line 24
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 27
    move-result p1

    .line 28
    invoke-static {p1}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 31
    move-result p1

    .line 32
    const/4 p2, 0x1

    .line 33
    invoke-virtual {p0, p2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 36
    const/4 v0, 0x0

    .line 37
    if-nez p1, :cond_0

    .line 39
    invoke-virtual {p0, p2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 42
    move v8, v0

    .line 43
    move v9, v8

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 48
    move-result p1

    .line 49
    and-int/lit16 v1, p1, 0xf0

    .line 51
    shr-int/lit8 v1, v1, 0x4

    .line 53
    and-int/lit8 p1, p1, 0xf

    .line 55
    move v9, p1

    .line 56
    move v8, v1

    .line 57
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 60
    move-result p1

    .line 61
    if-ne p1, p2, :cond_1

    .line 63
    move v4, p2

    .line 64
    goto :goto_2

    .line 65
    :cond_1
    move v4, v0

    .line 66
    :goto_2
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 69
    move-result v6

    .line 70
    const/16 p1, 0x10

    .line 72
    new-array v7, p1, [B

    .line 74
    invoke-virtual {p0, v7, v0, p1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 77
    if-eqz v4, :cond_2

    .line 79
    if-nez v6, :cond_2

    .line 81
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 84
    move-result p1

    .line 85
    new-array v2, p1, [B

    .line 87
    invoke-virtual {p0, v2, v0, p1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 90
    :cond_2
    move-object v10, v2

    .line 91
    new-instance v3, Landroidx/media3/extractor/mp4/z;

    .line 93
    move-object v5, p3

    .line 94
    invoke-direct/range {v3 .. v10}, Landroidx/media3/extractor/mp4/z;-><init>(ZLjava/lang/String;I[BII[B)V

    .line 97
    return-object v3

    .line 98
    :cond_3
    move-object v5, p3

    .line 99
    add-int/2addr v0, v1

    .line 100
    goto :goto_0

    .line 101
    :cond_4
    return-object v2
.end method

.method public static B(Landroidx/media3/extractor/mp4/y;Landroidx/media3/container/d$b;Landroidx/media3/extractor/k0;Z)Landroidx/media3/extractor/mp4/b0;
    .locals 42
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    move-object/from16 v0, p1

    .line 5
    const v3, 0x7374737a

    .line 8
    invoke-virtual {v0, v3}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 11
    move-result-object v3

    .line 12
    if-eqz v3, :cond_0

    .line 14
    new-instance v5, Landroidx/media3/extractor/mp4/b$i;

    .line 16
    iget-object v6, v1, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 18
    invoke-direct {v5, v3, v6}, Landroidx/media3/extractor/mp4/b$i;-><init>(Landroidx/media3/container/d$c;Landroidx/media3/common/m0;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    const v3, 0x73747a32

    .line 25
    invoke-virtual {v0, v3}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 28
    move-result-object v3

    .line 29
    if-eqz v3, :cond_4a

    .line 31
    new-instance v5, Landroidx/media3/extractor/mp4/b$j;

    .line 33
    invoke-direct {v5, v3}, Landroidx/media3/extractor/mp4/b$j;-><init>(Landroidx/media3/container/d$c;)V

    .line 36
    :goto_0
    invoke-interface {v5}, Landroidx/media3/extractor/mp4/b$f;->b()I

    .line 39
    move-result v3

    .line 40
    const/4 v6, 0x0

    .line 41
    if-nez v3, :cond_1

    .line 43
    new-instance v0, Landroidx/media3/extractor/mp4/b0;

    .line 45
    new-array v2, v6, [J

    .line 47
    new-array v3, v6, [I

    .line 49
    new-array v5, v6, [J

    .line 51
    new-array v4, v6, [I

    .line 53
    new-array v7, v6, [I

    .line 55
    move-object v6, v4

    .line 56
    const/4 v4, 0x0

    .line 57
    const/4 v8, 0x0

    .line 58
    const-wide/16 v9, 0x0

    .line 60
    const/4 v11, 0x0

    .line 61
    invoke-direct/range {v0 .. v11}, Landroidx/media3/extractor/mp4/b0;-><init>(Landroidx/media3/extractor/mp4/y;[J[II[J[I[IZJI)V

    .line 64
    return-object v0

    .line 65
    :cond_1
    iget v7, v1, Landroidx/media3/extractor/mp4/y;->b:I

    .line 67
    const/4 v8, 0x2

    .line 68
    const-wide/16 v9, 0x0

    .line 70
    if-ne v7, v8, :cond_2

    .line 72
    iget-wide v11, v1, Landroidx/media3/extractor/mp4/y;->f:J

    .line 74
    cmp-long v7, v11, v9

    .line 76
    if-lez v7, :cond_2

    .line 78
    int-to-float v7, v3

    .line 79
    long-to-float v11, v11

    .line 80
    const v12, 0x49742400    # 1000000.0f

    .line 83
    div-float/2addr v11, v12

    .line 84
    div-float/2addr v7, v11

    .line 85
    iget-object v11, v1, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 87
    invoke-virtual {v11}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 90
    move-result-object v11

    .line 91
    invoke-virtual {v11, v7}, Landroidx/media3/common/m0$b;->g0(F)Landroidx/media3/common/m0$b;

    .line 94
    invoke-virtual {v11}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 97
    move-result-object v7

    .line 98
    invoke-virtual {v1, v7}, Landroidx/media3/extractor/mp4/y;->a(Landroidx/media3/common/m0;)Landroidx/media3/extractor/mp4/y;

    .line 101
    move-result-object v1

    .line 102
    :cond_2
    const v7, 0x7374636f

    .line 105
    invoke-virtual {v0, v7}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 108
    move-result-object v7

    .line 109
    const/4 v11, 0x1

    .line 110
    if-nez v7, :cond_3

    .line 112
    const v7, 0x636f3634

    .line 115
    invoke-virtual {v0, v7}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 118
    move-result-object v7

    .line 119
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    move v12, v11

    .line 123
    goto :goto_1

    .line 124
    :cond_3
    move v12, v6

    .line 125
    :goto_1
    iget-object v7, v7, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 127
    const v13, 0x73747363

    .line 130
    invoke-virtual {v0, v13}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 133
    move-result-object v13

    .line 134
    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 137
    iget-object v13, v13, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 139
    const v14, 0x73747473

    .line 142
    invoke-virtual {v0, v14}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 145
    move-result-object v14

    .line 146
    invoke-virtual {v14}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 149
    iget-object v14, v14, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 151
    const v15, 0x73747373

    .line 154
    invoke-virtual {v0, v15}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 157
    move-result-object v15

    .line 158
    if-eqz v15, :cond_4

    .line 160
    iget-object v15, v15, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 162
    goto :goto_2

    .line 163
    :cond_4
    const/4 v15, 0x0

    .line 164
    :goto_2
    const v4, 0x63747473

    .line 167
    invoke-virtual {v0, v4}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 170
    move-result-object v0

    .line 171
    if-eqz v0, :cond_5

    .line 173
    iget-object v0, v0, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 175
    goto :goto_3

    .line 176
    :cond_5
    const/4 v0, 0x0

    .line 177
    :goto_3
    new-instance v4, Landroidx/media3/extractor/mp4/b$b;

    .line 179
    invoke-direct {v4, v13, v7, v12}, Landroidx/media3/extractor/mp4/b$b;-><init>(Landroidx/media3/common/util/s0;Landroidx/media3/common/util/s0;Z)V

    .line 182
    const/16 v7, 0xc

    .line 184
    invoke-virtual {v14, v7}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 187
    invoke-virtual {v14}, Landroidx/media3/common/util/s0;->Y()I

    .line 190
    move-result v12

    .line 191
    sub-int/2addr v12, v11

    .line 192
    invoke-virtual {v14}, Landroidx/media3/common/util/s0;->Y()I

    .line 195
    move-result v13

    .line 196
    move-wide/from16 v17, v9

    .line 198
    invoke-virtual {v14}, Landroidx/media3/common/util/s0;->Y()I

    .line 201
    move-result v9

    .line 202
    if-eqz v0, :cond_6

    .line 204
    invoke-virtual {v0, v7}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 207
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Y()I

    .line 210
    move-result v10

    .line 211
    goto :goto_4

    .line 212
    :cond_6
    move v10, v6

    .line 213
    :goto_4
    const/4 v8, -0x1

    .line 214
    if-eqz v15, :cond_8

    .line 216
    invoke-virtual {v15, v7}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 219
    invoke-virtual {v15}, Landroidx/media3/common/util/s0;->Y()I

    .line 222
    move-result v7

    .line 223
    if-lez v7, :cond_7

    .line 225
    invoke-virtual {v15}, Landroidx/media3/common/util/s0;->Y()I

    .line 228
    move-result v16

    .line 229
    add-int/lit8 v16, v16, -0x1

    .line 231
    :goto_5
    move/from16 p0, v11

    .line 233
    goto :goto_6

    .line 234
    :cond_7
    move/from16 v16, v8

    .line 236
    move/from16 p0, v11

    .line 238
    const/4 v15, 0x0

    .line 239
    goto :goto_6

    .line 240
    :cond_8
    move v7, v6

    .line 241
    move/from16 v16, v8

    .line 243
    goto :goto_5

    .line 244
    :goto_6
    invoke-interface {v5}, Landroidx/media3/extractor/mp4/b$f;->c()I

    .line 247
    move-result v11

    .line 248
    iget-object v6, v1, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 250
    iget-object v6, v6, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 252
    if-eq v11, v8, :cond_a

    .line 254
    const-string v8, "audio/raw"

    .line 256
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 259
    move-result v8

    .line 260
    if-nez v8, :cond_9

    .line 262
    const-string v8, "audio/g711-mlaw"

    .line 264
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 267
    move-result v8

    .line 268
    if-nez v8, :cond_9

    .line 270
    const-string v8, "audio/g711-alaw"

    .line 272
    invoke-virtual {v8, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 275
    move-result v6

    .line 276
    if-eqz v6, :cond_a

    .line 278
    :cond_9
    if-nez v12, :cond_a

    .line 280
    if-nez v10, :cond_a

    .line 282
    if-nez v7, :cond_a

    .line 284
    move/from16 v6, p0

    .line 286
    goto :goto_7

    .line 287
    :cond_a
    const/4 v6, 0x0

    .line 288
    :goto_7
    new-instance v8, Ljava/util/ArrayList;

    .line 290
    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    .line 293
    if-nez v15, :cond_b

    .line 295
    move/from16 v29, p0

    .line 297
    goto :goto_8

    .line 298
    :cond_b
    const/16 v29, 0x0

    .line 300
    :goto_8
    if-eqz v6, :cond_11

    .line 302
    iget v0, v4, Landroidx/media3/extractor/mp4/b$b;->a:I

    .line 304
    new-array v3, v0, [J

    .line 306
    new-array v0, v0, [I

    .line 308
    :goto_9
    invoke-virtual {v4}, Landroidx/media3/extractor/mp4/b$b;->a()Z

    .line 311
    move-result v5

    .line 312
    if-eqz v5, :cond_c

    .line 314
    iget v5, v4, Landroidx/media3/extractor/mp4/b$b;->b:I

    .line 316
    iget-wide v6, v4, Landroidx/media3/extractor/mp4/b$b;->d:J

    .line 318
    aput-wide v6, v3, v5

    .line 320
    iget v6, v4, Landroidx/media3/extractor/mp4/b$b;->c:I

    .line 322
    aput v6, v0, v5

    .line 324
    goto :goto_9

    .line 325
    :cond_c
    int-to-long v4, v9

    .line 326
    invoke-static {v11, v3, v0, v4, v5}, Landroidx/media3/extractor/mp4/d;->a(I[J[IJ)Landroidx/media3/extractor/mp4/d$b;

    .line 329
    move-result-object v0

    .line 330
    const/4 v6, 0x0

    .line 331
    if-eqz p3, :cond_d

    .line 333
    new-array v3, v6, [J

    .line 335
    goto :goto_a

    .line 336
    :cond_d
    iget-object v3, v0, Landroidx/media3/extractor/mp4/d$b;->a:[J

    .line 338
    :goto_a
    if-eqz p3, :cond_e

    .line 340
    new-array v4, v6, [I

    .line 342
    goto :goto_b

    .line 343
    :cond_e
    iget-object v4, v0, Landroidx/media3/extractor/mp4/d$b;->b:[I

    .line 345
    :goto_b
    if-eqz p3, :cond_f

    .line 347
    new-array v5, v6, [J

    .line 349
    goto :goto_c

    .line 350
    :cond_f
    iget-object v5, v0, Landroidx/media3/extractor/mp4/d$b;->d:[J

    .line 352
    :goto_c
    if-eqz p3, :cond_10

    .line 354
    new-array v7, v6, [I

    .line 356
    goto :goto_d

    .line 357
    :cond_10
    iget-object v7, v0, Landroidx/media3/extractor/mp4/d$b;->e:[I

    .line 359
    :goto_d
    iget v9, v0, Landroidx/media3/extractor/mp4/d$b;->c:I

    .line 361
    iget-wide v10, v0, Landroidx/media3/extractor/mp4/d$b;->f:J

    .line 363
    iget-wide v12, v0, Landroidx/media3/extractor/mp4/d$b;->g:J

    .line 365
    iget-object v0, v0, Landroidx/media3/extractor/mp4/d$b;->a:[J

    .line 367
    array-length v0, v0

    .line 368
    move/from16 v32, v0

    .line 370
    move-object/from16 v23, v3

    .line 372
    move-object/from16 v24, v4

    .line 374
    move-object/from16 v27, v8

    .line 376
    move/from16 v25, v9

    .line 378
    move-wide v3, v10

    .line 379
    :goto_e
    move-object v2, v5

    .line 380
    goto/16 :goto_21

    .line 382
    :cond_11
    const/4 v6, 0x0

    .line 383
    if-eqz p3, :cond_12

    .line 385
    new-array v11, v6, [J

    .line 387
    goto :goto_f

    .line 388
    :cond_12
    new-array v11, v3, [J

    .line 390
    :goto_f
    move-object/from16 p1, v0

    .line 392
    if-eqz p3, :cond_13

    .line 394
    new-array v0, v6, [I

    .line 396
    goto :goto_10

    .line 397
    :cond_13
    new-array v0, v3, [I

    .line 399
    :goto_10
    move-object/from16 v21, v5

    .line 401
    if-eqz p3, :cond_14

    .line 403
    new-array v5, v6, [J

    .line 405
    goto :goto_11

    .line 406
    :cond_14
    new-array v5, v3, [J

    .line 408
    :goto_11
    move/from16 v22, v7

    .line 410
    if-eqz p3, :cond_15

    .line 412
    new-array v7, v6, [I

    .line 414
    goto :goto_12

    .line 415
    :cond_15
    new-array v7, v3, [I

    .line 417
    :goto_12
    move/from16 v2, v16

    .line 419
    move/from16 v16, v10

    .line 421
    move v10, v2

    .line 422
    move/from16 v33, v12

    .line 424
    move-object/from16 v28, v14

    .line 426
    move-object/from16 v31, v15

    .line 428
    move-wide/from16 v24, v17

    .line 430
    move-wide/from16 v26, v24

    .line 432
    move/from16 v6, v22

    .line 434
    const/4 v2, 0x0

    .line 435
    const/4 v14, 0x0

    .line 436
    const/4 v15, 0x0

    .line 437
    const/16 v30, 0x0

    .line 439
    const/16 v32, 0x0

    .line 441
    move-wide/from16 v22, v26

    .line 443
    :goto_13
    const-string v12, "BoxParsers"

    .line 445
    if-ge v14, v3, :cond_21

    .line 447
    move-wide/from16 v34, v26

    .line 449
    move/from16 v26, p0

    .line 451
    :goto_14
    if-nez v30, :cond_16

    .line 453
    invoke-virtual {v4}, Landroidx/media3/extractor/mp4/b$b;->a()Z

    .line 456
    move-result v26

    .line 457
    if-eqz v26, :cond_16

    .line 459
    move-object/from16 v27, v8

    .line 461
    move/from16 v36, v9

    .line 463
    iget-wide v8, v4, Landroidx/media3/extractor/mp4/b$b;->d:J

    .line 465
    move/from16 v37, v3

    .line 467
    iget v3, v4, Landroidx/media3/extractor/mp4/b$b;->c:I

    .line 469
    move/from16 v30, v3

    .line 471
    move-wide/from16 v34, v8

    .line 473
    move-object/from16 v8, v27

    .line 475
    move/from16 v9, v36

    .line 477
    move/from16 v3, v37

    .line 479
    goto :goto_14

    .line 480
    :cond_16
    move/from16 v37, v3

    .line 482
    move-object/from16 v27, v8

    .line 484
    move/from16 v36, v9

    .line 486
    if-nez v26, :cond_18

    .line 488
    const-string v3, "Unexpected end of chunk data"

    .line 490
    invoke-static {v12, v3}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 493
    if-nez p3, :cond_17

    .line 495
    invoke-static {v11, v14}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 498
    move-result-object v3

    .line 499
    invoke-static {v0, v14}, Ljava/util/Arrays;->copyOf([II)[I

    .line 502
    move-result-object v0

    .line 503
    invoke-static {v5, v14}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 506
    move-result-object v4

    .line 507
    invoke-static {v7, v14}, Ljava/util/Arrays;->copyOf([II)[I

    .line 510
    move-result-object v5

    .line 511
    move-object v11, v3

    .line 512
    move-object v7, v5

    .line 513
    move v3, v14

    .line 514
    move-object v5, v4

    .line 515
    :goto_15
    move-object v4, v0

    .line 516
    :goto_16
    move/from16 v0, v30

    .line 518
    goto/16 :goto_1b

    .line 520
    :cond_17
    move-object v4, v0

    .line 521
    move v3, v14

    .line 522
    goto :goto_16

    .line 523
    :cond_18
    if-eqz p1, :cond_1a

    .line 525
    :goto_17
    if-nez v32, :cond_19

    .line 527
    if-lez v16, :cond_19

    .line 529
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->Y()I

    .line 532
    move-result v32

    .line 533
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->B()I

    .line 536
    move-result v15

    .line 537
    add-int/lit8 v16, v16, -0x1

    .line 539
    goto :goto_17

    .line 540
    :cond_19
    add-int/lit8 v32, v32, -0x1

    .line 542
    :cond_1a
    invoke-interface/range {v21 .. v21}, Landroidx/media3/extractor/mp4/b$f;->a()I

    .line 545
    move-result v3

    .line 546
    int-to-long v8, v3

    .line 547
    add-long v24, v24, v8

    .line 549
    if-le v3, v2, :cond_1b

    .line 551
    move v2, v3

    .line 552
    :cond_1b
    if-nez p3, :cond_1e

    .line 554
    aput-wide v34, v11, v14

    .line 556
    aput v3, v0, v14

    .line 558
    move v12, v2

    .line 559
    int-to-long v2, v15

    .line 560
    add-long v2, v22, v2

    .line 562
    aput-wide v2, v5, v14

    .line 564
    if-nez v31, :cond_1c

    .line 566
    move/from16 v2, p0

    .line 568
    goto :goto_18

    .line 569
    :cond_1c
    const/4 v2, 0x0

    .line 570
    :goto_18
    aput v2, v7, v14

    .line 572
    if-ne v14, v10, :cond_1d

    .line 574
    aput p0, v7, v14

    .line 576
    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 579
    move-result-object v2

    .line 580
    move-object/from16 v3, v27

    .line 582
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 585
    goto :goto_1a

    .line 586
    :cond_1d
    :goto_19
    move-object/from16 v3, v27

    .line 588
    goto :goto_1a

    .line 589
    :cond_1e
    move v12, v2

    .line 590
    goto :goto_19

    .line 591
    :goto_1a
    if-eqz v31, :cond_1f

    .line 593
    if-ne v14, v10, :cond_1f

    .line 595
    add-int/lit8 v6, v6, -0x1

    .line 597
    if-lez v6, :cond_1f

    .line 599
    invoke-virtual/range {v31 .. v31}, Landroidx/media3/common/util/s0;->Y()I

    .line 602
    move-result v2

    .line 603
    add-int/lit8 v2, v2, -0x1

    .line 605
    move v10, v2

    .line 606
    :cond_1f
    move-object/from16 v27, v3

    .line 608
    move-object/from16 v26, v4

    .line 610
    move/from16 v2, v36

    .line 612
    int-to-long v3, v2

    .line 613
    add-long v22, v22, v3

    .line 615
    add-int/lit8 v13, v13, -0x1

    .line 617
    if-nez v13, :cond_20

    .line 619
    if-lez v33, :cond_20

    .line 621
    invoke-virtual/range {v28 .. v28}, Landroidx/media3/common/util/s0;->Y()I

    .line 624
    move-result v2

    .line 625
    invoke-virtual/range {v28 .. v28}, Landroidx/media3/common/util/s0;->B()I

    .line 628
    move-result v3

    .line 629
    add-int/lit8 v33, v33, -0x1

    .line 631
    move v13, v2

    .line 632
    move v2, v3

    .line 633
    :cond_20
    add-long v3, v34, v8

    .line 635
    add-int/lit8 v30, v30, -0x1

    .line 637
    add-int/lit8 v14, v14, 0x1

    .line 639
    move v9, v2

    .line 640
    move v2, v12

    .line 641
    move-object/from16 v8, v27

    .line 643
    move-wide/from16 v40, v3

    .line 645
    move-object/from16 v4, v26

    .line 647
    move-wide/from16 v26, v40

    .line 649
    move/from16 v3, v37

    .line 651
    goto/16 :goto_13

    .line 653
    :cond_21
    move/from16 v37, v3

    .line 655
    move-object/from16 v27, v8

    .line 657
    goto/16 :goto_15

    .line 659
    :goto_1b
    int-to-long v8, v15

    .line 660
    add-long v8, v22, v8

    .line 662
    if-eqz p1, :cond_23

    .line 664
    move/from16 v10, v16

    .line 666
    :goto_1c
    if-lez v10, :cond_23

    .line 668
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->Y()I

    .line 671
    move-result v14

    .line 672
    if-eqz v14, :cond_22

    .line 674
    const/4 v10, 0x0

    .line 675
    goto :goto_1d

    .line 676
    :cond_22
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/s0;->B()I

    .line 679
    add-int/lit8 v10, v10, -0x1

    .line 681
    goto :goto_1c

    .line 682
    :cond_23
    move/from16 v10, p0

    .line 684
    :goto_1d
    if-nez v6, :cond_25

    .line 686
    if-nez v13, :cond_25

    .line 688
    if-nez v0, :cond_25

    .line 690
    if-nez v33, :cond_25

    .line 692
    if-nez v32, :cond_25

    .line 694
    if-nez v10, :cond_24

    .line 696
    goto :goto_1e

    .line 697
    :cond_24
    move/from16 v16, v2

    .line 699
    move/from16 p1, v3

    .line 701
    goto :goto_20

    .line 702
    :cond_25
    :goto_1e
    new-instance v14, Ljava/lang/StringBuilder;

    .line 704
    const-string v15, "Inconsistent stbl box for track "

    .line 706
    invoke-direct {v14, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 709
    iget v15, v1, Landroidx/media3/extractor/mp4/y;->a:I

    .line 711
    move/from16 v16, v2

    .line 713
    const-string v2, ": remainingSynchronizationSamples "

    .line 715
    move/from16 p1, v3

    .line 717
    const-string v3, ", remainingSamplesAtTimestampDelta "

    .line 719
    invoke-static {v14, v15, v2, v6, v3}, Landroidx/compose/ui/spatial/d;->a(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 722
    const-string v2, ", remainingSamplesInChunk "

    .line 724
    const-string v3, ", remainingTimestampDeltaChanges "

    .line 726
    invoke-static {v14, v13, v2, v0, v3}, Landroidx/compose/ui/spatial/d;->a(Ljava/lang/StringBuilder;ILjava/lang/String;ILjava/lang/String;)V

    .line 729
    move/from16 v0, v33

    .line 731
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 734
    const-string v0, ", remainingSamplesAtTimestampOffset "

    .line 736
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 739
    move/from16 v0, v32

    .line 741
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 744
    if-nez v10, :cond_26

    .line 746
    const-string v0, ", ctts invalid"

    .line 748
    goto :goto_1f

    .line 749
    :cond_26
    const-string v0, ""

    .line 751
    :goto_1f
    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 754
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 757
    move-result-object v0

    .line 758
    invoke-static {v12, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 761
    :goto_20
    move/from16 v32, p1

    .line 763
    move-object/from16 v23, v11

    .line 765
    move-wide/from16 v12, v24

    .line 767
    move-object/from16 v24, v4

    .line 769
    move-wide v3, v8

    .line 770
    move/from16 v25, v16

    .line 772
    goto/16 :goto_e

    .line 774
    :goto_21
    iget-wide v5, v1, Landroidx/media3/extractor/mp4/y;->f:J

    .line 776
    cmp-long v0, v5, v17

    .line 778
    const-wide/32 v15, 0x7fffffff

    .line 781
    if-lez v0, :cond_27

    .line 783
    const-wide/16 v8, 0x8

    .line 785
    mul-long v33, v12, v8

    .line 787
    const-wide/32 v35, 0xf4240

    .line 790
    sget-object v39, Ljava/math/RoundingMode;->HALF_DOWN:Ljava/math/RoundingMode;

    .line 792
    move-wide/from16 v37, v5

    .line 794
    invoke-static/range {v33 .. v39}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 797
    move-result-wide v5

    .line 798
    cmp-long v0, v5, v17

    .line 800
    if-lez v0, :cond_27

    .line 802
    cmp-long v0, v5, v15

    .line 804
    if-gez v0, :cond_27

    .line 806
    iget-object v0, v1, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 808
    invoke-virtual {v0}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 811
    move-result-object v0

    .line 812
    long-to-int v5, v5

    .line 813
    invoke-virtual {v0, v5}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 816
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 819
    move-result-object v0

    .line 820
    invoke-virtual {v1, v0}, Landroidx/media3/extractor/mp4/y;->a(Landroidx/media3/common/m0;)Landroidx/media3/extractor/mp4/y;

    .line 823
    move-result-object v1

    .line 824
    :cond_27
    iget-wide v12, v1, Landroidx/media3/extractor/mp4/y;->c:J

    .line 826
    sget-object v39, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 828
    const-wide/32 v10, 0xf4240

    .line 831
    move-wide v8, v3

    .line 832
    move-object/from16 v14, v39

    .line 834
    invoke-static/range {v8 .. v14}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 837
    move-result-wide v30

    .line 838
    invoke-static/range {v27 .. v27}, Lcom/google/common/primitives/l;->E(Ljava/util/Collection;)[I

    .line 841
    move-result-object v28

    .line 842
    iget-object v0, v1, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 844
    const-wide/32 v9, 0xf4240

    .line 847
    if-nez v0, :cond_29

    .line 849
    if-nez p3, :cond_28

    .line 851
    iget-wide v3, v1, Landroidx/media3/extractor/mp4/y;->c:J

    .line 853
    invoke-static {v2, v9, v10, v3, v4}, Landroidx/media3/common/util/r1;->n2([JJJ)V

    .line 856
    :cond_28
    new-instance v21, Landroidx/media3/extractor/mp4/b0;

    .line 858
    move-object/from16 v22, v1

    .line 860
    move-object/from16 v26, v2

    .line 862
    move-object/from16 v27, v7

    .line 864
    invoke-direct/range {v21 .. v32}, Landroidx/media3/extractor/mp4/b0;-><init>(Landroidx/media3/extractor/mp4/y;[J[II[J[I[IZJI)V

    .line 867
    return-object v21

    .line 868
    :cond_29
    move-object/from16 v26, v2

    .line 870
    move-object v2, v1

    .line 871
    move-object/from16 v1, v27

    .line 873
    move-object/from16 v27, v7

    .line 875
    const-wide/16 v11, -0x1

    .line 877
    if-eqz p3, :cond_2d

    .line 879
    iget-object v0, v2, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 881
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 884
    iget-object v1, v2, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 886
    array-length v5, v1

    .line 887
    move/from16 v6, p0

    .line 889
    if-ne v5, v6, :cond_2a

    .line 891
    const/16 v20, 0x0

    .line 893
    aget-wide v5, v1, v20

    .line 895
    cmp-long v1, v5, v17

    .line 897
    if-nez v1, :cond_2a

    .line 899
    aget-wide v5, v0, v20

    .line 901
    sub-long v33, v3, v5

    .line 903
    iget-wide v0, v2, Landroidx/media3/extractor/mp4/y;->c:J

    .line 905
    const-wide/32 v35, 0xf4240

    .line 908
    move-wide/from16 v37, v0

    .line 910
    invoke-static/range {v33 .. v39}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 913
    move-result-wide v0

    .line 914
    :goto_22
    move-wide/from16 v30, v0

    .line 916
    goto :goto_24

    .line 917
    :cond_2a
    move-wide/from16 v13, v17

    .line 919
    const/4 v6, 0x0

    .line 920
    :goto_23
    iget-object v1, v2, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 922
    array-length v3, v1

    .line 923
    if-ge v6, v3, :cond_2c

    .line 925
    aget-wide v3, v0, v6

    .line 927
    cmp-long v3, v3, v11

    .line 929
    if-eqz v3, :cond_2b

    .line 931
    aget-wide v3, v1, v6

    .line 933
    add-long/2addr v13, v3

    .line 934
    :cond_2b
    add-int/lit8 v6, v6, 0x1

    .line 936
    goto :goto_23

    .line 937
    :cond_2c
    iget-wide v0, v2, Landroidx/media3/extractor/mp4/y;->d:J

    .line 939
    sget-object v19, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 941
    const-wide/32 v15, 0xf4240

    .line 944
    move-wide/from16 v17, v0

    .line 946
    invoke-static/range {v13 .. v19}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 949
    move-result-wide v0

    .line 950
    goto :goto_22

    .line 951
    :goto_24
    new-instance v21, Landroidx/media3/extractor/mp4/b0;

    .line 953
    move-object/from16 v22, v2

    .line 955
    invoke-direct/range {v21 .. v32}, Landroidx/media3/extractor/mp4/b0;-><init>(Landroidx/media3/extractor/mp4/y;[J[II[J[I[IZJI)V

    .line 958
    return-object v21

    .line 959
    :cond_2d
    move-object v13, v2

    .line 960
    move-object/from16 v2, v26

    .line 962
    array-length v0, v0

    .line 963
    const/4 v6, 0x1

    .line 964
    if-ne v0, v6, :cond_2f

    .line 966
    iget v0, v13, Landroidx/media3/extractor/mp4/y;->b:I

    .line 968
    if-ne v0, v6, :cond_2f

    .line 970
    array-length v0, v2

    .line 971
    const/4 v5, 0x2

    .line 972
    if-lt v0, v5, :cond_2f

    .line 974
    iget-object v0, v13, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 976
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 979
    const/16 v20, 0x0

    .line 981
    aget-wide v5, v0, v20

    .line 983
    iget-object v0, v13, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 985
    aget-wide v33, v0, v20

    .line 987
    iget-wide v7, v13, Landroidx/media3/extractor/mp4/y;->c:J

    .line 989
    move-wide/from16 v21, v11

    .line 991
    iget-wide v11, v13, Landroidx/media3/extractor/mp4/y;->d:J

    .line 993
    move-wide/from16 v35, v7

    .line 995
    move-wide/from16 v37, v11

    .line 997
    invoke-static/range {v33 .. v39}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1000
    move-result-wide v7

    .line 1001
    add-long/2addr v7, v5

    .line 1002
    invoke-static/range {v2 .. v8}, Landroidx/media3/extractor/mp4/b;->b([JJJJ)Z

    .line 1005
    move-result v0

    .line 1006
    if-eqz v0, :cond_30

    .line 1008
    sub-long v7, v3, v7

    .line 1010
    move-wide/from16 v11, v17

    .line 1012
    invoke-static {v11, v12, v7, v8}, Ljava/lang/Math;->max(JJ)J

    .line 1015
    move-result-wide v7

    .line 1016
    aget-wide v11, v2, v20

    .line 1018
    sub-long v33, v5, v11

    .line 1020
    iget-object v0, v13, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 1022
    iget v0, v0, Landroidx/media3/common/m0;->I:I

    .line 1024
    int-to-long v5, v0

    .line 1025
    iget-wide v11, v13, Landroidx/media3/extractor/mp4/y;->c:J

    .line 1027
    move-wide/from16 v35, v5

    .line 1029
    move-wide/from16 v37, v11

    .line 1031
    invoke-static/range {v33 .. v39}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1034
    move-result-wide v5

    .line 1035
    iget-object v0, v13, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 1037
    iget v0, v0, Landroidx/media3/common/m0;->I:I

    .line 1039
    int-to-long v11, v0

    .line 1040
    iget-wide v9, v13, Landroidx/media3/extractor/mp4/y;->c:J

    .line 1042
    move-wide/from16 v33, v7

    .line 1044
    move-wide/from16 v37, v9

    .line 1046
    move-wide/from16 v35, v11

    .line 1048
    invoke-static/range {v33 .. v39}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1051
    move-result-wide v7

    .line 1052
    const-wide/16 v17, 0x0

    .line 1054
    cmp-long v0, v5, v17

    .line 1056
    if-nez v0, :cond_2e

    .line 1058
    cmp-long v0, v7, v17

    .line 1060
    if-eqz v0, :cond_30

    .line 1062
    :cond_2e
    cmp-long v0, v5, v15

    .line 1064
    if-gtz v0, :cond_30

    .line 1066
    cmp-long v0, v7, v15

    .line 1068
    if-gtz v0, :cond_30

    .line 1070
    long-to-int v0, v5

    .line 1071
    move-object/from16 v1, p2

    .line 1073
    iput v0, v1, Landroidx/media3/extractor/k0;->a:I

    .line 1075
    long-to-int v0, v7

    .line 1076
    iput v0, v1, Landroidx/media3/extractor/k0;->b:I

    .line 1078
    iget-wide v0, v13, Landroidx/media3/extractor/mp4/y;->c:J

    .line 1080
    const-wide/32 v3, 0xf4240

    .line 1083
    invoke-static {v2, v3, v4, v0, v1}, Landroidx/media3/common/util/r1;->n2([JJJ)V

    .line 1086
    iget-object v0, v13, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 1088
    const/16 v20, 0x0

    .line 1090
    aget-wide v33, v0, v20

    .line 1092
    iget-wide v0, v13, Landroidx/media3/extractor/mp4/y;->d:J

    .line 1094
    const-wide/32 v35, 0xf4240

    .line 1097
    move-wide/from16 v37, v0

    .line 1099
    invoke-static/range {v33 .. v39}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1102
    move-result-wide v30

    .line 1103
    new-instance v21, Landroidx/media3/extractor/mp4/b0;

    .line 1105
    move-object/from16 v26, v2

    .line 1107
    move-object/from16 v22, v13

    .line 1109
    invoke-direct/range {v21 .. v32}, Landroidx/media3/extractor/mp4/b0;-><init>(Landroidx/media3/extractor/mp4/y;[J[II[J[I[IZJI)V

    .line 1112
    return-object v21

    .line 1113
    :cond_2f
    move-wide/from16 v21, v11

    .line 1115
    :cond_30
    iget-object v0, v13, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 1117
    array-length v5, v0

    .line 1118
    const/4 v6, 0x1

    .line 1119
    if-ne v5, v6, :cond_32

    .line 1121
    const/16 v20, 0x0

    .line 1123
    aget-wide v5, v0, v20

    .line 1125
    const-wide/16 v17, 0x0

    .line 1127
    cmp-long v5, v5, v17

    .line 1129
    if-nez v5, :cond_32

    .line 1131
    iget-object v0, v13, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 1133
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1136
    aget-wide v5, v0, v20

    .line 1138
    const/4 v0, 0x0

    .line 1139
    :goto_25
    array-length v1, v2

    .line 1140
    if-ge v0, v1, :cond_31

    .line 1142
    aget-wide v7, v2, v0

    .line 1144
    sub-long v14, v7, v5

    .line 1146
    iget-wide v7, v13, Landroidx/media3/extractor/mp4/y;->c:J

    .line 1148
    sget-object v20, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1150
    const-wide/32 v16, 0xf4240

    .line 1153
    move-wide/from16 v18, v7

    .line 1155
    invoke-static/range {v14 .. v20}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1158
    move-result-wide v7

    .line 1159
    aput-wide v7, v2, v0

    .line 1161
    add-int/lit8 v0, v0, 0x1

    .line 1163
    goto :goto_25

    .line 1164
    :cond_31
    sub-long v14, v3, v5

    .line 1166
    iget-wide v0, v13, Landroidx/media3/extractor/mp4/y;->c:J

    .line 1168
    sget-object v20, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1170
    const-wide/32 v16, 0xf4240

    .line 1173
    move-wide/from16 v18, v0

    .line 1175
    invoke-static/range {v14 .. v20}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1178
    move-result-wide v30

    .line 1179
    new-instance v21, Landroidx/media3/extractor/mp4/b0;

    .line 1181
    move-object/from16 v26, v2

    .line 1183
    move-object/from16 v22, v13

    .line 1185
    invoke-direct/range {v21 .. v32}, Landroidx/media3/extractor/mp4/b0;-><init>(Landroidx/media3/extractor/mp4/y;[J[II[J[I[IZJI)V

    .line 1188
    return-object v21

    .line 1189
    :cond_32
    move-object v5, v2

    .line 1190
    move-object/from16 v3, v23

    .line 1192
    move-object/from16 v4, v24

    .line 1194
    move-object/from16 v7, v27

    .line 1196
    move/from16 v2, v32

    .line 1198
    iget v6, v13, Landroidx/media3/extractor/mp4/y;->b:I

    .line 1200
    const/4 v8, 0x1

    .line 1201
    if-ne v6, v8, :cond_33

    .line 1203
    const/4 v6, 0x1

    .line 1204
    goto :goto_26

    .line 1205
    :cond_33
    const/4 v6, 0x0

    .line 1206
    :goto_26
    array-length v8, v0

    .line 1207
    new-array v8, v8, [I

    .line 1209
    array-length v0, v0

    .line 1210
    new-array v0, v0, [I

    .line 1212
    iget-object v9, v13, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 1214
    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 1217
    const/4 v10, 0x0

    .line 1218
    const/4 v11, 0x0

    .line 1219
    const/4 v12, 0x0

    .line 1220
    const/4 v14, 0x0

    .line 1221
    :goto_27
    iget-object v15, v13, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 1223
    move-object/from16 v16, v0

    .line 1225
    array-length v0, v15

    .line 1226
    if-ge v10, v0, :cond_3c

    .line 1228
    move-object/from16 v27, v1

    .line 1230
    aget-wide v0, v9, v10

    .line 1232
    cmp-long v19, v0, v21

    .line 1234
    if-eqz v19, :cond_3b

    .line 1236
    aget-wide v30, v15, v10

    .line 1238
    move-object v15, v8

    .line 1239
    move-object/from16 v19, v9

    .line 1241
    iget-wide v8, v13, Landroidx/media3/extractor/mp4/y;->c:J

    .line 1243
    move-wide/from16 v32, v8

    .line 1245
    iget-wide v8, v13, Landroidx/media3/extractor/mp4/y;->d:J

    .line 1247
    sget-object v36, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1249
    move-wide/from16 v34, v8

    .line 1251
    invoke-static/range {v30 .. v36}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1254
    move-result-wide v8

    .line 1255
    add-long/2addr v8, v0

    .line 1256
    move/from16 v23, v10

    .line 1258
    const/4 v10, 0x1

    .line 1259
    invoke-static {v5, v0, v1, v10, v10}, Landroidx/media3/common/util/r1;->n([JJZZ)I

    .line 1262
    move-result v0

    .line 1263
    aput v0, v15, v23

    .line 1265
    const/4 v0, 0x0

    .line 1266
    invoke-static {v5, v8, v9, v6, v0}, Landroidx/media3/common/util/r1;->j([JJZZ)I

    .line 1269
    move-result v1

    .line 1270
    add-int/lit8 v0, v1, -0x1

    .line 1272
    const/4 v10, 0x0

    .line 1273
    :goto_28
    move/from16 p1, v0

    .line 1275
    array-length v0, v5

    .line 1276
    if-ge v1, v0, :cond_36

    .line 1278
    aget-wide v30, v5, v1

    .line 1280
    cmp-long v0, v30, v8

    .line 1282
    if-gez v0, :cond_34

    .line 1284
    move v0, v1

    .line 1285
    goto :goto_29

    .line 1286
    :cond_34
    add-int/lit8 v10, v10, 0x1

    .line 1288
    iget-object v0, v13, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 1290
    iget v0, v0, Landroidx/media3/common/m0;->r:I

    .line 1292
    if-le v10, v0, :cond_35

    .line 1294
    goto :goto_2a

    .line 1295
    :cond_35
    move/from16 v0, p1

    .line 1297
    :goto_29
    add-int/lit8 v1, v1, 0x1

    .line 1299
    goto :goto_28

    .line 1300
    :cond_36
    :goto_2a
    add-int/lit8 v0, p1, 0x1

    .line 1302
    aput v0, v16, v23

    .line 1304
    aget v0, v15, v23

    .line 1306
    :goto_2b
    aget v1, v15, v23

    .line 1308
    if-lez v1, :cond_37

    .line 1310
    aget v8, v7, v1

    .line 1312
    const/4 v10, 0x1

    .line 1313
    and-int/2addr v8, v10

    .line 1314
    if-nez v8, :cond_38

    .line 1316
    add-int/lit8 v1, v1, -0x1

    .line 1318
    aput v1, v15, v23

    .line 1320
    goto :goto_2b

    .line 1321
    :cond_37
    const/4 v10, 0x1

    .line 1322
    :cond_38
    const/16 v20, 0x0

    .line 1324
    if-nez v1, :cond_39

    .line 1326
    aget v1, v7, v20

    .line 1328
    and-int/2addr v1, v10

    .line 1329
    if-nez v1, :cond_39

    .line 1331
    aput v0, v15, v23

    .line 1333
    :goto_2c
    aget v0, v15, v23

    .line 1335
    aget v1, v16, v23

    .line 1337
    if-ge v0, v1, :cond_39

    .line 1339
    aget v1, v7, v0

    .line 1341
    and-int/2addr v1, v10

    .line 1342
    if-nez v1, :cond_39

    .line 1344
    add-int/lit8 v0, v0, 0x1

    .line 1346
    aput v0, v15, v23

    .line 1348
    const/4 v10, 0x1

    .line 1349
    goto :goto_2c

    .line 1350
    :cond_39
    aget v0, v16, v23

    .line 1352
    aget v1, v15, v23

    .line 1354
    sub-int v8, v0, v1

    .line 1356
    add-int/2addr v8, v12

    .line 1357
    if-eq v14, v1, :cond_3a

    .line 1359
    const/4 v1, 0x1

    .line 1360
    goto :goto_2d

    .line 1361
    :cond_3a
    move/from16 v1, v20

    .line 1363
    :goto_2d
    or-int/2addr v1, v11

    .line 1364
    move v14, v0

    .line 1365
    move v11, v1

    .line 1366
    move v12, v8

    .line 1367
    goto :goto_2e

    .line 1368
    :cond_3b
    move-object v15, v8

    .line 1369
    move-object/from16 v19, v9

    .line 1371
    move/from16 v23, v10

    .line 1373
    const/16 v20, 0x0

    .line 1375
    :goto_2e
    add-int/lit8 v10, v23, 0x1

    .line 1377
    move-object v8, v15

    .line 1378
    move-object/from16 v0, v16

    .line 1380
    move-object/from16 v9, v19

    .line 1382
    move-object/from16 v1, v27

    .line 1384
    goto/16 :goto_27

    .line 1386
    :cond_3c
    move-object/from16 v27, v1

    .line 1388
    move-object v15, v8

    .line 1389
    const/16 v20, 0x0

    .line 1391
    if-eq v12, v2, :cond_3d

    .line 1393
    const/4 v0, 0x1

    .line 1394
    goto :goto_2f

    .line 1395
    :cond_3d
    move/from16 v0, v20

    .line 1397
    :goto_2f
    or-int/2addr v0, v11

    .line 1398
    if-eqz v0, :cond_3e

    .line 1400
    new-array v1, v12, [J

    .line 1402
    goto :goto_30

    .line 1403
    :cond_3e
    move-object v1, v3

    .line 1404
    :goto_30
    if-eqz v0, :cond_3f

    .line 1406
    new-array v2, v12, [I

    .line 1408
    goto :goto_31

    .line 1409
    :cond_3f
    move-object v2, v4

    .line 1410
    :goto_31
    if-eqz v0, :cond_40

    .line 1412
    move/from16 v6, v20

    .line 1414
    goto :goto_32

    .line 1415
    :cond_40
    move/from16 v6, v25

    .line 1417
    :goto_32
    if-eqz v0, :cond_41

    .line 1419
    new-array v8, v12, [I

    .line 1421
    goto :goto_33

    .line 1422
    :cond_41
    move-object v8, v7

    .line 1423
    :goto_33
    if-eqz v0, :cond_42

    .line 1425
    new-instance v9, Ljava/util/ArrayList;

    .line 1427
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 1430
    goto :goto_34

    .line 1431
    :cond_42
    move-object/from16 v9, v27

    .line 1433
    :goto_34
    new-array v10, v12, [J

    .line 1435
    move/from16 v25, v6

    .line 1437
    move/from16 v6, v20

    .line 1439
    move v11, v6

    .line 1440
    const-wide/16 v30, 0x0

    .line 1442
    :goto_35
    iget-object v12, v13, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 1444
    array-length v12, v12

    .line 1445
    if-ge v6, v12, :cond_48

    .line 1447
    iget-object v12, v13, Landroidx/media3/extractor/mp4/y;->j:[J

    .line 1449
    aget-wide v21, v12, v6

    .line 1451
    aget v12, v15, v6

    .line 1453
    aget v14, v16, v6

    .line 1455
    move/from16 p1, v0

    .line 1457
    if-eqz v0, :cond_43

    .line 1459
    sub-int v0, v14, v12

    .line 1461
    invoke-static {v3, v12, v1, v11, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1464
    invoke-static {v4, v12, v2, v11, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1467
    invoke-static {v7, v12, v8, v11, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 1470
    :cond_43
    move/from16 v0, v25

    .line 1472
    :goto_36
    if-ge v12, v14, :cond_47

    .line 1474
    move-object/from16 v24, v2

    .line 1476
    move-object/from16 v23, v3

    .line 1478
    iget-wide v2, v13, Landroidx/media3/extractor/mp4/y;->d:J

    .line 1480
    sget-object v36, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1482
    const-wide/32 v32, 0xf4240

    .line 1485
    move-wide/from16 v34, v2

    .line 1487
    invoke-static/range {v30 .. v36}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1490
    move-result-wide v2

    .line 1491
    aget-wide v25, v5, v12

    .line 1493
    sub-long v32, v25, v21

    .line 1495
    move-wide/from16 p2, v2

    .line 1497
    iget-wide v2, v13, Landroidx/media3/extractor/mp4/y;->c:J

    .line 1499
    const-wide/32 v34, 0xf4240

    .line 1502
    move-object/from16 v38, v36

    .line 1504
    move-wide/from16 v36, v2

    .line 1506
    invoke-static/range {v32 .. v38}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1509
    move-result-wide v2

    .line 1510
    const-wide/16 v17, 0x0

    .line 1512
    cmp-long v19, v2, v17

    .line 1514
    if-gez v19, :cond_44

    .line 1516
    const/16 v20, 0x1

    .line 1518
    :cond_44
    add-long v2, p2, v2

    .line 1520
    aput-wide v2, v10, v11

    .line 1522
    if-eqz p1, :cond_45

    .line 1524
    aget v2, v24, v11

    .line 1526
    if-le v2, v0, :cond_45

    .line 1528
    aget v0, v4, v12

    .line 1530
    :cond_45
    if-eqz p1, :cond_46

    .line 1532
    if-nez v29, :cond_46

    .line 1534
    aget v2, v8, v11

    .line 1536
    const/4 v3, 0x1

    .line 1537
    and-int/2addr v2, v3

    .line 1538
    if-eqz v2, :cond_46

    .line 1540
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 1543
    move-result-object v2

    .line 1544
    invoke-interface {v9, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 1547
    :cond_46
    add-int/lit8 v11, v11, 0x1

    .line 1549
    add-int/lit8 v12, v12, 0x1

    .line 1551
    move-object/from16 v3, v23

    .line 1553
    move-object/from16 v2, v24

    .line 1555
    goto :goto_36

    .line 1556
    :cond_47
    move-object/from16 v24, v2

    .line 1558
    move-object/from16 v23, v3

    .line 1560
    const-wide/16 v17, 0x0

    .line 1562
    iget-object v2, v13, Landroidx/media3/extractor/mp4/y;->i:[J

    .line 1564
    aget-wide v21, v2, v6

    .line 1566
    add-long v30, v30, v21

    .line 1568
    add-int/lit8 v6, v6, 0x1

    .line 1570
    move/from16 v25, v0

    .line 1572
    move-object/from16 v2, v24

    .line 1574
    move/from16 v0, p1

    .line 1576
    goto/16 :goto_35

    .line 1578
    :cond_48
    move-object/from16 v24, v2

    .line 1580
    iget-wide v2, v13, Landroidx/media3/extractor/mp4/y;->d:J

    .line 1582
    sget-object v36, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 1584
    const-wide/32 v32, 0xf4240

    .line 1587
    move-wide/from16 v34, v2

    .line 1589
    invoke-static/range {v30 .. v36}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 1592
    move-result-wide v30

    .line 1593
    if-eqz v20, :cond_49

    .line 1595
    iget-object v0, v13, Landroidx/media3/extractor/mp4/y;->g:Landroidx/media3/common/m0;

    .line 1597
    invoke-virtual {v0}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 1600
    move-result-object v0

    .line 1601
    const/4 v6, 0x1

    .line 1602
    invoke-virtual {v0, v6}, Landroidx/media3/common/m0$b;->h0(Z)Landroidx/media3/common/m0$b;

    .line 1605
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 1608
    move-result-object v0

    .line 1609
    invoke-virtual {v13, v0}, Landroidx/media3/extractor/mp4/y;->a(Landroidx/media3/common/m0;)Landroidx/media3/extractor/mp4/y;

    .line 1612
    move-result-object v0

    .line 1613
    move-object/from16 v22, v0

    .line 1615
    goto :goto_37

    .line 1616
    :cond_49
    move-object/from16 v22, v13

    .line 1618
    :goto_37
    new-instance v21, Landroidx/media3/extractor/mp4/b0;

    .line 1620
    invoke-static {v9}, Lcom/google/common/primitives/l;->E(Ljava/util/Collection;)[I

    .line 1623
    move-result-object v28

    .line 1624
    array-length v0, v1

    .line 1625
    move/from16 v32, v0

    .line 1627
    move-object/from16 v23, v1

    .line 1629
    move-object/from16 v27, v8

    .line 1631
    move-object/from16 v26, v10

    .line 1633
    invoke-direct/range {v21 .. v32}, Landroidx/media3/extractor/mp4/b0;-><init>(Landroidx/media3/extractor/mp4/y;[J[II[J[I[IZJI)V

    .line 1636
    return-object v21

    .line 1637
    :cond_4a
    const-string v0, "Track has no sample table size information"

    .line 1639
    const/4 v1, 0x0

    .line 1640
    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    .line 1643
    move-result-object v0

    .line 1644
    throw v0
.end method

.method private static C(Landroidx/media3/common/util/s0;II)Landroidx/media3/extractor/mp4/b$d;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 9
    move-result v0

    .line 10
    :goto_0
    sub-int v1, v0, p1

    .line 12
    if-ge v1, p2, :cond_5

    .line 14
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 17
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x0

    .line 22
    const/4 v3, 0x1

    .line 23
    if-lez v1, :cond_0

    .line 25
    move v4, v3

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    move v4, v2

    .line 28
    :goto_1
    const-string v5, "childAtomSize must be positive"

    .line 30
    invoke-static {v4, v5}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 33
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 36
    move-result v4

    .line 37
    const v5, 0x73747269

    .line 40
    if-ne v4, v5, :cond_4

    .line 42
    const/4 p1, 0x4

    .line 43
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 46
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 49
    move-result p0

    .line 50
    new-instance p1, Landroidx/media3/extractor/mp4/b$d;

    .line 52
    new-instance p2, Landroidx/media3/extractor/mp4/b$g;

    .line 54
    and-int/lit8 v0, p0, 0x1

    .line 56
    if-ne v0, v3, :cond_1

    .line 58
    move v0, v3

    .line 59
    goto :goto_2

    .line 60
    :cond_1
    move v0, v2

    .line 61
    :goto_2
    and-int/lit8 v1, p0, 0x2

    .line 63
    const/4 v4, 0x2

    .line 64
    if-ne v1, v4, :cond_2

    .line 66
    move v1, v3

    .line 67
    goto :goto_3

    .line 68
    :cond_2
    move v1, v2

    .line 69
    :goto_3
    const/16 v4, 0x8

    .line 71
    and-int/2addr p0, v4

    .line 72
    if-ne p0, v4, :cond_3

    .line 74
    move v2, v3

    .line 75
    :cond_3
    invoke-direct {p2, v0, v1, v2}, Landroidx/media3/extractor/mp4/b$g;-><init>(ZZZ)V

    .line 78
    invoke-direct {p1, p2}, Landroidx/media3/extractor/mp4/b$d;-><init>(Landroidx/media3/extractor/mp4/b$g;)V

    .line 81
    return-object p1

    .line 82
    :cond_4
    add-int/2addr v0, v1

    .line 83
    goto :goto_0

    .line 84
    :cond_5
    const/4 p0, 0x0

    .line 85
    return-object p0
.end method

.method private static D(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/mp4/b$k;Ljava/lang/String;Landroidx/media3/common/DrmInitData;Z)Landroidx/media3/extractor/mp4/b$h;
    .locals 12
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroidx/media3/common/DrmInitData;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    const/16 v0, 0xc

    .line 1
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 2
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    move-result v0

    .line 3
    new-instance v9, Landroidx/media3/extractor/mp4/b$h;

    invoke-direct {v9, v0}, Landroidx/media3/extractor/mp4/b$h;-><init>(I)V

    const/4 v11, 0x0

    move v10, v11

    :goto_0
    if-ge v10, v0, :cond_9

    .line 4
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    move-result v3

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    move-result v4

    if-lez v4, :cond_0

    const/4 v1, 0x1

    goto :goto_1

    :cond_0
    move v1, v11

    .line 6
    :goto_1
    const-string v2, "childAtomSize must be positive"

    invoke-static {v1, v2}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 7
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    move-result v2

    const v1, 0x61766331

    if-eq v2, v1, :cond_7

    const v1, 0x61766333

    if-eq v2, v1, :cond_7

    const v1, 0x656e6376

    if-eq v2, v1, :cond_7

    const v1, 0x6d317620

    if-eq v2, v1, :cond_7

    const v1, 0x6d703476

    if-eq v2, v1, :cond_7

    const v1, 0x68766331

    if-eq v2, v1, :cond_7

    const v1, 0x68657631

    if-eq v2, v1, :cond_7

    const v1, 0x76766331

    if-eq v2, v1, :cond_7

    const v1, 0x76766931

    if-eq v2, v1, :cond_7

    const v1, 0x73323633

    if-eq v2, v1, :cond_7

    const v1, 0x48323633

    if-eq v2, v1, :cond_7

    const v1, 0x68323633

    if-eq v2, v1, :cond_7

    const v1, 0x76703038

    if-eq v2, v1, :cond_7

    const v1, 0x76703039

    if-eq v2, v1, :cond_7

    const v1, 0x61763031

    if-eq v2, v1, :cond_7

    const v1, 0x64766176

    if-eq v2, v1, :cond_7

    const v1, 0x64766131

    if-eq v2, v1, :cond_7

    const v1, 0x64766865

    if-eq v2, v1, :cond_7

    const v1, 0x64766831

    if-eq v2, v1, :cond_7

    const v1, 0x61707631

    if-eq v2, v1, :cond_7

    const v1, 0x64617631

    if-ne v2, v1, :cond_1

    goto/16 :goto_4

    :cond_1
    const v1, 0x6d703461

    if-eq v2, v1, :cond_6

    const v1, 0x656e6361

    if-eq v2, v1, :cond_6

    const v1, 0x61632d33

    if-eq v2, v1, :cond_6

    const v1, 0x65632d33

    if-eq v2, v1, :cond_6

    const v1, 0x61632d34

    if-eq v2, v1, :cond_6

    const v1, 0x6d6c7061

    if-eq v2, v1, :cond_6

    const v1, 0x64747363

    if-eq v2, v1, :cond_6

    const v1, 0x64747365

    if-eq v2, v1, :cond_6

    const v1, 0x64747368

    if-eq v2, v1, :cond_6

    const v1, 0x6474736c

    if-eq v2, v1, :cond_6

    const v1, 0x64747378

    if-eq v2, v1, :cond_6

    const v1, 0x73616d72

    if-eq v2, v1, :cond_6

    const v1, 0x73617762

    if-eq v2, v1, :cond_6

    const v1, 0x6c70636d

    if-eq v2, v1, :cond_6

    const v1, 0x736f7774

    if-eq v2, v1, :cond_6

    const v1, 0x74776f73

    if-eq v2, v1, :cond_6

    const v1, 0x2e6d7032

    if-eq v2, v1, :cond_6

    const v1, 0x2e6d7033

    if-eq v2, v1, :cond_6

    const v1, 0x6d686131

    if-eq v2, v1, :cond_6

    const v1, 0x6d686d31

    if-eq v2, v1, :cond_6

    const v1, 0x616c6163

    if-eq v2, v1, :cond_6

    const v1, 0x616c6177

    if-eq v2, v1, :cond_6

    const v1, 0x756c6177

    if-eq v2, v1, :cond_6

    const v1, 0x4f707573

    if-eq v2, v1, :cond_6

    const v1, 0x664c6143

    if-eq v2, v1, :cond_6

    const v1, 0x69616d66

    if-eq v2, v1, :cond_6

    const v1, 0x6970636d

    if-eq v2, v1, :cond_6

    const v1, 0x6670636d

    if-ne v2, v1, :cond_2

    goto :goto_3

    :cond_2
    const v1, 0x54544d4c

    if-eq v2, v1, :cond_3

    const v1, 0x74783367

    if-eq v2, v1, :cond_3

    const v1, 0x77767474

    if-eq v2, v1, :cond_3

    const v1, 0x73747070

    if-eq v2, v1, :cond_3

    const v1, 0x63363038

    if-eq v2, v1, :cond_3

    const v1, 0x6d703473

    if-ne v2, v1, :cond_4

    :cond_3
    move-object v1, p0

    move-object v5, p1

    move-object v6, p2

    move-object v7, v9

    goto :goto_2

    :cond_4
    const v1, 0x6d657474

    if-ne v2, v1, :cond_5

    .line 8
    invoke-static {p1}, Landroidx/media3/extractor/mp4/b$k;->c(Landroidx/media3/extractor/mp4/b$k;)I

    move-result v1

    invoke-static {p0, v2, v3, v1, v9}, Landroidx/media3/extractor/mp4/b;->v(Landroidx/media3/common/util/s0;IIILandroidx/media3/extractor/mp4/b$h;)V

    goto :goto_5

    :cond_5
    const v1, 0x63616d6d

    if-ne v2, v1, :cond_8

    .line 9
    new-instance v1, Landroidx/media3/common/m0$b;

    invoke-direct {v1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 10
    invoke-static {p1}, Landroidx/media3/extractor/mp4/b$k;->c(Landroidx/media3/extractor/mp4/b$k;)I

    move-result v2

    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->j0(I)Landroidx/media3/common/m0$b;

    const-string v2, "application/x-camera-motion"

    .line 11
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 12
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    move-result-object v1

    iput-object v1, v9, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    goto :goto_5

    .line 13
    :goto_2
    invoke-static/range {v1 .. v7}, Landroidx/media3/extractor/mp4/b;->E(Landroidx/media3/common/util/s0;IIILandroidx/media3/extractor/mp4/b$k;Ljava/lang/String;Landroidx/media3/extractor/mp4/b$h;)V

    move-object v9, v7

    goto :goto_5

    .line 14
    :cond_6
    :goto_3
    invoke-static {p1}, Landroidx/media3/extractor/mp4/b$k;->c(Landroidx/media3/extractor/mp4/b$k;)I

    move-result v5

    move-object v1, p0

    move-object v6, p2

    move-object v8, p3

    move/from16 v7, p4

    .line 15
    invoke-static/range {v1 .. v10}, Landroidx/media3/extractor/mp4/b;->i(Landroidx/media3/common/util/s0;IIIILjava/lang/String;ZLandroidx/media3/common/DrmInitData;Landroidx/media3/extractor/mp4/b$h;I)V

    goto :goto_5

    .line 16
    :cond_7
    :goto_4
    invoke-static {p1}, Landroidx/media3/extractor/mp4/b$k;->c(Landroidx/media3/extractor/mp4/b$k;)I

    move-result v5

    .line 17
    invoke-static {p1}, Landroidx/media3/extractor/mp4/b$k;->d(Landroidx/media3/extractor/mp4/b$k;)I

    move-result v7

    move-object v1, p0

    move-object v6, p2

    move-object v8, p3

    .line 18
    invoke-static/range {v1 .. v10}, Landroidx/media3/extractor/mp4/b;->L(Landroidx/media3/common/util/s0;IIIILjava/lang/String;ILandroidx/media3/common/DrmInitData;Landroidx/media3/extractor/mp4/b$h;I)V

    :cond_8
    :goto_5
    add-int/2addr v3, v4

    .line 19
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    add-int/lit8 v10, v10, 0x1

    goto/16 :goto_0

    :cond_9
    return-object v9
.end method

.method private static E(Landroidx/media3/common/util/s0;IIILandroidx/media3/extractor/mp4/b$k;Ljava/lang/String;Landroidx/media3/extractor/mp4/b$h;)V
    .locals 4
    .param p5    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    add-int/lit8 p2, p2, 0x10

    .line 3
    invoke-virtual {p0, p2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    const p2, 0x54544d4c

    .line 9
    const-string v0, "application/ttml+xml"

    .line 11
    const/4 v1, 0x0

    .line 12
    const-wide v2, 0x7fffffffffffffffL

    .line 17
    if-ne p1, p2, :cond_0

    .line 19
    goto/16 :goto_0

    .line 21
    :cond_0
    const p2, 0x74783367

    .line 24
    if-ne p1, p2, :cond_1

    .line 26
    add-int/lit8 p3, p3, -0x10

    .line 28
    new-array p1, p3, [B

    .line 30
    const/4 p2, 0x0

    .line 31
    invoke-virtual {p0, p1, p2, p3}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 34
    invoke-static {p1}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 37
    move-result-object v1

    .line 38
    const-string v0, "application/x-quicktime-tx3g"

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const p2, 0x77767474

    .line 44
    if-ne p1, p2, :cond_2

    .line 46
    const-string v0, "application/x-mp4-vtt"

    .line 48
    goto :goto_0

    .line 49
    :cond_2
    const p2, 0x73747070

    .line 52
    if-ne p1, p2, :cond_3

    .line 54
    const-wide/16 v2, 0x0

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    const p2, 0x63363038

    .line 60
    if-ne p1, p2, :cond_4

    .line 62
    const/4 p0, 0x1

    .line 63
    iput p0, p6, Landroidx/media3/extractor/mp4/b$h;->d:I

    .line 65
    const-string v0, "application/x-mp4-cea-608"

    .line 67
    goto :goto_0

    .line 68
    :cond_4
    const p2, 0x6d703473

    .line 71
    if-ne p1, p2, :cond_8

    .line 73
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 76
    move-result p1

    .line 77
    const/4 p2, 0x4

    .line 78
    invoke-virtual {p0, p2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 81
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 84
    move-result p2

    .line 85
    const p3, 0x65736473

    .line 88
    if-ne p2, p3, :cond_6

    .line 90
    invoke-static {p0, p1}, Landroidx/media3/extractor/mp4/b;->n(Landroidx/media3/common/util/s0;I)Landroidx/media3/extractor/mp4/b$c;

    .line 93
    move-result-object p0

    .line 94
    invoke-static {p0}, Landroidx/media3/extractor/mp4/b$c;->d(Landroidx/media3/extractor/mp4/b$c;)[B

    .line 97
    move-result-object p1

    .line 98
    if-eqz p1, :cond_7

    .line 100
    invoke-static {p0}, Landroidx/media3/extractor/mp4/b$c;->d(Landroidx/media3/extractor/mp4/b$c;)[B

    .line 103
    move-result-object p1

    .line 104
    array-length p1, p1

    .line 105
    const/16 p2, 0x40

    .line 107
    if-eq p1, p2, :cond_5

    .line 109
    goto :goto_1

    .line 110
    :cond_5
    invoke-static {p0}, Landroidx/media3/extractor/mp4/b$c;->d(Landroidx/media3/extractor/mp4/b$c;)[B

    .line 113
    move-result-object p0

    .line 114
    invoke-static {p4}, Landroidx/media3/extractor/mp4/b$k;->e(Landroidx/media3/extractor/mp4/b$k;)I

    .line 117
    move-result p1

    .line 118
    invoke-static {p4}, Landroidx/media3/extractor/mp4/b$k;->f(Landroidx/media3/extractor/mp4/b$k;)I

    .line 121
    move-result p2

    .line 122
    invoke-static {p0, p1, p2}, Landroidx/media3/extractor/mp4/b;->d([BII)Ljava/lang/String;

    .line 125
    move-result-object p0

    .line 126
    sget-object p1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 128
    invoke-virtual {p0, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 131
    move-result-object p0

    .line 132
    invoke-static {p0}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    .line 135
    move-result-object v1

    .line 136
    const-string p0, "application/vobsub"

    .line 138
    move-object v0, p0

    .line 139
    goto :goto_0

    .line 140
    :cond_6
    move-object v0, v1

    .line 141
    :goto_0
    if-eqz v0, :cond_7

    .line 143
    new-instance p0, Landroidx/media3/common/m0$b;

    .line 145
    invoke-direct {p0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 148
    invoke-static {p4}, Landroidx/media3/extractor/mp4/b$k;->c(Landroidx/media3/extractor/mp4/b$k;)I

    .line 151
    move-result p1

    .line 152
    invoke-virtual {p0, p1}, Landroidx/media3/common/m0$b;->j0(I)Landroidx/media3/common/m0$b;

    .line 155
    invoke-virtual {p0, v0}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 158
    invoke-virtual {p0, p5}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 161
    invoke-virtual {p0, v2, v3}, Landroidx/media3/common/m0$b;->E0(J)Landroidx/media3/common/m0$b;

    .line 164
    invoke-virtual {p0, v1}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 167
    invoke-virtual {p0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 170
    move-result-object p0

    .line 171
    iput-object p0, p6, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    .line 173
    :cond_7
    :goto_1
    return-void

    .line 174
    :cond_8
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 176
    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 179
    throw p0
.end method

.method private static F(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/mp4/b$k;
    .locals 12

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 9
    move-result v1

    .line 10
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 13
    move-result v1

    .line 14
    const/16 v2, 0x10

    .line 16
    if-nez v1, :cond_0

    .line 18
    move v3, v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move v3, v2

    .line 21
    :goto_0
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 24
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 27
    move-result v5

    .line 28
    const/4 v3, 0x4

    .line 29
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 32
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 35
    move-result v4

    .line 36
    if-nez v1, :cond_1

    .line 38
    move v0, v3

    .line 39
    :cond_1
    const/4 v6, 0x0

    .line 40
    move v7, v6

    .line 41
    :goto_1
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 46
    if-ge v7, v0, :cond_5

    .line 48
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 51
    move-result-object v10

    .line 52
    add-int v11, v4, v7

    .line 54
    aget-byte v10, v10, v11

    .line 56
    const/4 v11, -0x1

    .line 57
    if-eq v10, v11, :cond_4

    .line 59
    if-nez v1, :cond_2

    .line 61
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 64
    move-result-wide v0

    .line 65
    goto :goto_2

    .line 66
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->b0()J

    .line 69
    move-result-wide v0

    .line 70
    :goto_2
    const-wide/16 v10, 0x0

    .line 72
    cmp-long v4, v0, v10

    .line 74
    if-nez v4, :cond_3

    .line 76
    goto :goto_3

    .line 77
    :cond_3
    move-wide v8, v0

    .line 78
    goto :goto_3

    .line 79
    :cond_4
    add-int/lit8 v7, v7, 0x1

    .line 81
    goto :goto_1

    .line 82
    :cond_5
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 85
    :goto_3
    const/16 v0, 0xa

    .line 87
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 90
    move v0, v6

    .line 91
    move-wide v6, v8

    .line 92
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->c0()I

    .line 95
    move-result v8

    .line 96
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 99
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 102
    move-result v1

    .line 103
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 106
    move-result v4

    .line 107
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 110
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 113
    move-result v3

    .line 114
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 117
    move-result v9

    .line 118
    const/high16 v10, -0x10000

    .line 120
    const/high16 v11, 0x10000

    .line 122
    if-nez v1, :cond_8

    .line 124
    if-ne v4, v11, :cond_8

    .line 126
    if-eq v3, v10, :cond_6

    .line 128
    if-ne v3, v11, :cond_8

    .line 130
    :cond_6
    if-nez v9, :cond_8

    .line 132
    const/16 v0, 0x5a

    .line 134
    :cond_7
    :goto_4
    move v9, v0

    .line 135
    goto :goto_5

    .line 136
    :cond_8
    if-nez v1, :cond_a

    .line 138
    if-ne v4, v10, :cond_a

    .line 140
    if-eq v3, v11, :cond_9

    .line 142
    if-ne v3, v10, :cond_a

    .line 144
    :cond_9
    if-nez v9, :cond_a

    .line 146
    const/16 v0, 0x10e

    .line 148
    goto :goto_4

    .line 149
    :cond_a
    if-eq v1, v10, :cond_b

    .line 151
    if-ne v1, v11, :cond_7

    .line 153
    :cond_b
    if-nez v4, :cond_7

    .line 155
    if-nez v3, :cond_7

    .line 157
    if-ne v9, v10, :cond_7

    .line 159
    const/16 v0, 0xb4

    .line 161
    goto :goto_4

    .line 162
    :goto_5
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 165
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->Q()S

    .line 168
    move-result v10

    .line 169
    const/4 v0, 0x2

    .line 170
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 173
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->Q()S

    .line 176
    move-result v11

    .line 177
    new-instance v4, Landroidx/media3/extractor/mp4/b$k;

    .line 179
    invoke-direct/range {v4 .. v11}, Landroidx/media3/extractor/mp4/b$k;-><init>(IJIIII)V

    .line 182
    return-object v4
.end method

.method public static G(Landroidx/media3/container/d$b;Landroidx/media3/container/d$c;JLandroidx/media3/common/DrmInitData;ZZ)Landroidx/media3/extractor/mp4/y;
    .locals 22
    .param p4    # Landroidx/media3/common/DrmInitData;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    const v3, 0x6d646961

    .line 8
    invoke-virtual {v0, v3}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    const v4, 0x68646c72    # 4.3148E24f

    .line 18
    invoke-virtual {v3, v4}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 21
    move-result-object v4

    .line 22
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    iget-object v4, v4, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 27
    invoke-static {v4}, Landroidx/media3/extractor/mp4/b;->r(Landroidx/media3/common/util/s0;)I

    .line 30
    move-result v4

    .line 31
    invoke-static {v4}, Landroidx/media3/extractor/mp4/b;->f(I)I

    .line 34
    move-result v7

    .line 35
    const/4 v4, -0x1

    .line 36
    const/4 v5, 0x0

    .line 37
    if-ne v7, v4, :cond_0

    .line 39
    return-object v5

    .line 40
    :cond_0
    const v4, 0x746b6864

    .line 43
    invoke-virtual {v0, v4}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 46
    move-result-object v4

    .line 47
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    iget-object v4, v4, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 52
    invoke-static {v4}, Landroidx/media3/extractor/mp4/b;->F(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/mp4/b$k;

    .line 55
    move-result-object v4

    .line 56
    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    .line 61
    cmp-long v6, p2, v8

    .line 63
    if-nez v6, :cond_1

    .line 65
    invoke-static {v4}, Landroidx/media3/extractor/mp4/b$k;->a(Landroidx/media3/extractor/mp4/b$k;)J

    .line 68
    move-result-wide v10

    .line 69
    move-wide v12, v10

    .line 70
    :goto_0
    move-object/from16 v6, p1

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    move-wide/from16 v12, p2

    .line 75
    goto :goto_0

    .line 76
    :goto_1
    iget-object v6, v6, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 78
    invoke-static {v6}, Landroidx/media3/extractor/mp4/b;->w(Landroidx/media3/common/util/s0;)Landroidx/media3/container/g;

    .line 81
    move-result-object v6

    .line 82
    iget-wide v10, v6, Landroidx/media3/container/g;->c:J

    .line 84
    cmp-long v6, v12, v8

    .line 86
    if-nez v6, :cond_2

    .line 88
    :goto_2
    move-wide v12, v8

    .line 89
    goto :goto_3

    .line 90
    :cond_2
    sget-object v18, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 92
    const-wide/32 v14, 0xf4240

    .line 95
    move-wide/from16 v16, v10

    .line 97
    invoke-static/range {v12 .. v18}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 100
    move-result-wide v8

    .line 101
    goto :goto_2

    .line 102
    :goto_3
    const v6, 0x6d696e66

    .line 105
    invoke-virtual {v3, v6}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 108
    move-result-object v6

    .line 109
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    const v8, 0x7374626c

    .line 115
    invoke-virtual {v6, v8}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 118
    move-result-object v6

    .line 119
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 122
    const v8, 0x6d646864

    .line 125
    invoke-virtual {v3, v8}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 128
    move-result-object v3

    .line 129
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    iget-object v3, v3, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 134
    invoke-static {v3}, Landroidx/media3/extractor/mp4/b;->t(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/mp4/b$e;

    .line 137
    move-result-object v3

    .line 138
    const v8, 0x73747364

    .line 141
    invoke-virtual {v6, v8}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 144
    move-result-object v6

    .line 145
    if-nez v6, :cond_3

    .line 147
    const-string v0, "BoxParsers"

    .line 149
    const-string v1, "Ignoring track where sample table (stbl) box is missing a sample description (stsd)."

    .line 151
    invoke-static {v0, v1}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 154
    return-object v5

    .line 155
    :cond_3
    iget-object v6, v6, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 157
    invoke-static {v3}, Landroidx/media3/extractor/mp4/b$e;->a(Landroidx/media3/extractor/mp4/b$e;)Ljava/lang/String;

    .line 160
    move-result-object v8

    .line 161
    move-object/from16 v9, p4

    .line 163
    move/from16 v14, p6

    .line 165
    invoke-static {v6, v4, v8, v9, v14}, Landroidx/media3/extractor/mp4/b;->D(Landroidx/media3/common/util/s0;Landroidx/media3/extractor/mp4/b$k;Ljava/lang/String;Landroidx/media3/common/DrmInitData;Z)Landroidx/media3/extractor/mp4/b$h;

    .line 168
    move-result-object v6

    .line 169
    if-nez p5, :cond_4

    .line 171
    const v8, 0x65647473

    .line 174
    invoke-virtual {v0, v8}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 177
    move-result-object v0

    .line 178
    if-eqz v0, :cond_4

    .line 180
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->m(Landroidx/media3/container/d$b;)Landroid/util/Pair;

    .line 183
    move-result-object v0

    .line 184
    if-eqz v0, :cond_4

    .line 186
    iget-object v8, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    .line 188
    check-cast v8, [J

    .line 190
    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    .line 192
    check-cast v0, [J

    .line 194
    move-object/from16 v21, v0

    .line 196
    move-object/from16 v20, v8

    .line 198
    goto :goto_4

    .line 199
    :cond_4
    move-object/from16 v20, v5

    .line 201
    move-object/from16 v21, v20

    .line 203
    :goto_4
    iget-object v0, v6, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    .line 205
    if-nez v0, :cond_5

    .line 207
    return-object v5

    .line 208
    :cond_5
    invoke-static {v4}, Landroidx/media3/extractor/mp4/b$k;->b(Landroidx/media3/extractor/mp4/b$k;)I

    .line 211
    move-result v0

    .line 212
    if-eqz v0, :cond_7

    .line 214
    new-instance v0, Landroidx/media3/container/c;

    .line 216
    invoke-static {v4}, Landroidx/media3/extractor/mp4/b$k;->b(Landroidx/media3/extractor/mp4/b$k;)I

    .line 219
    move-result v5

    .line 220
    invoke-direct {v0, v5}, Landroidx/media3/container/c;-><init>(I)V

    .line 223
    iget-object v5, v6, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    .line 225
    invoke-virtual {v5}, Landroidx/media3/common/m0;->b()Landroidx/media3/common/m0$b;

    .line 228
    move-result-object v5

    .line 229
    iget-object v8, v6, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    .line 231
    iget-object v8, v8, Landroidx/media3/common/m0;->l:Landroidx/media3/common/g1;

    .line 233
    if-eqz v8, :cond_6

    .line 235
    new-array v2, v2, [Landroidx/media3/common/g1$a;

    .line 237
    aput-object v0, v2, v1

    .line 239
    invoke-virtual {v8, v2}, Landroidx/media3/common/g1;->a([Landroidx/media3/common/g1$a;)Landroidx/media3/common/g1;

    .line 242
    move-result-object v0

    .line 243
    goto :goto_5

    .line 244
    :cond_6
    new-instance v8, Landroidx/media3/common/g1;

    .line 246
    new-array v2, v2, [Landroidx/media3/common/g1$a;

    .line 248
    aput-object v0, v2, v1

    .line 250
    invoke-direct {v8, v2}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 253
    move-object v0, v8

    .line 254
    :goto_5
    invoke-virtual {v5, v0}, Landroidx/media3/common/m0$b;->s0(Landroidx/media3/common/g1;)Landroidx/media3/common/m0$b;

    .line 257
    invoke-virtual {v5}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 260
    move-result-object v0

    .line 261
    :goto_6
    move-object/from16 v16, v0

    .line 263
    goto :goto_7

    .line 264
    :cond_7
    iget-object v0, v6, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    .line 266
    goto :goto_6

    .line 267
    :goto_7
    new-instance v5, Landroidx/media3/extractor/mp4/y;

    .line 269
    invoke-static {v4}, Landroidx/media3/extractor/mp4/b$k;->c(Landroidx/media3/extractor/mp4/b$k;)I

    .line 272
    move-result v0

    .line 273
    invoke-static {v3}, Landroidx/media3/extractor/mp4/b$e;->b(Landroidx/media3/extractor/mp4/b$e;)J

    .line 276
    move-result-wide v8

    .line 277
    invoke-static {v3}, Landroidx/media3/extractor/mp4/b$e;->c(Landroidx/media3/extractor/mp4/b$e;)J

    .line 280
    move-result-wide v14

    .line 281
    iget v1, v6, Landroidx/media3/extractor/mp4/b$h;->d:I

    .line 283
    iget-object v2, v6, Landroidx/media3/extractor/mp4/b$h;->a:[Landroidx/media3/extractor/mp4/z;

    .line 285
    iget v3, v6, Landroidx/media3/extractor/mp4/b$h;->c:I

    .line 287
    move v6, v0

    .line 288
    move/from16 v17, v1

    .line 290
    move-object/from16 v18, v2

    .line 292
    move/from16 v19, v3

    .line 294
    invoke-direct/range {v5 .. v21}, Landroidx/media3/extractor/mp4/y;-><init>(IIJJJJLandroidx/media3/common/m0;I[Landroidx/media3/extractor/mp4/z;I[J[J)V

    .line 297
    return-object v5
.end method

.method public static H(Landroidx/media3/container/d$b;Landroidx/media3/extractor/k0;JLandroidx/media3/common/DrmInitData;ZZLcom/google/common/base/t;Z)Ljava/util/List;
    .locals 10
    .param p4    # Landroidx/media3/common/DrmInitData;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/container/d$b;",
            "Landroidx/media3/extractor/k0;",
            "J",
            "Landroidx/media3/common/DrmInitData;",
            "ZZ",
            "Lcom/google/common/base/t<",
            "Landroidx/media3/extractor/mp4/y;",
            "Landroidx/media3/extractor/mp4/y;",
            ">;Z)",
            "Ljava/util/List<",
            "Landroidx/media3/extractor/mp4/b0;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    const/4 v1, 0x0

    .line 7
    :goto_0
    iget-object v2, p0, Landroidx/media3/container/d$b;->d2:Ljava/util/List;

    .line 9
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 12
    move-result v2

    .line 13
    if-ge v1, v2, :cond_2

    .line 15
    iget-object v2, p0, Landroidx/media3/container/d$b;->d2:Ljava/util/List;

    .line 17
    invoke-interface {v2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 20
    move-result-object v2

    .line 21
    move-object v3, v2

    .line 22
    check-cast v3, Landroidx/media3/container/d$b;

    .line 24
    iget v2, v3, Landroidx/media3/container/d;->a:I

    .line 26
    const v4, 0x7472616b

    .line 29
    if-eq v2, v4, :cond_0

    .line 31
    move-object/from16 v3, p7

    .line 33
    :goto_1
    move/from16 v5, p8

    .line 35
    goto :goto_2

    .line 36
    :cond_0
    const v2, 0x6d766864

    .line 39
    invoke-virtual {p0, v2}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 42
    move-result-object v4

    .line 43
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    move-wide v5, p2

    .line 47
    move-object v7, p4

    .line 48
    move v8, p5

    .line 49
    move/from16 v9, p6

    .line 51
    invoke-static/range {v3 .. v9}, Landroidx/media3/extractor/mp4/b;->G(Landroidx/media3/container/d$b;Landroidx/media3/container/d$c;JLandroidx/media3/common/DrmInitData;ZZ)Landroidx/media3/extractor/mp4/y;

    .line 54
    move-result-object v2

    .line 55
    move-object v4, v3

    .line 56
    move-object/from16 v3, p7

    .line 58
    invoke-interface {v3, v2}, Lcom/google/common/base/t;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    move-result-object v2

    .line 62
    check-cast v2, Landroidx/media3/extractor/mp4/y;

    .line 64
    if-nez v2, :cond_1

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    const v5, 0x6d646961

    .line 70
    invoke-virtual {v4, v5}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    const v5, 0x6d696e66

    .line 80
    invoke-virtual {v4, v5}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 83
    move-result-object v4

    .line 84
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 87
    const v5, 0x7374626c

    .line 90
    invoke-virtual {v4, v5}, Landroidx/media3/container/d$b;->d(I)Landroidx/media3/container/d$b;

    .line 93
    move-result-object v4

    .line 94
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 97
    move/from16 v5, p8

    .line 99
    invoke-static {v2, v4, p1, v5}, Landroidx/media3/extractor/mp4/b;->B(Landroidx/media3/extractor/mp4/y;Landroidx/media3/container/d$b;Landroidx/media3/extractor/k0;Z)Landroidx/media3/extractor/mp4/b0;

    .line 102
    move-result-object v2

    .line 103
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 106
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 108
    goto :goto_0

    .line 109
    :cond_2
    return-object v0
.end method

.method public static I(Landroidx/media3/container/d$c;)Landroidx/media3/common/g1;
    .locals 6

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 3
    const/16 v0, 0x8

    .line 5
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 8
    new-instance v1, Landroidx/media3/common/g1;

    .line 10
    const/4 v2, 0x0

    .line 11
    new-array v2, v2, [Landroidx/media3/common/g1$a;

    .line 13
    invoke-direct {v1, v2}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V

    .line 16
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 19
    move-result v2

    .line 20
    if-lt v2, v0, :cond_3

    .line 22
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 25
    move-result v2

    .line 26
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 29
    move-result v3

    .line 30
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 33
    move-result v4

    .line 34
    const v5, 0x6d657461

    .line 37
    if-ne v4, v5, :cond_0

    .line 39
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 42
    add-int v4, v2, v3

    .line 44
    invoke-static {p0, v4}, Landroidx/media3/extractor/mp4/b;->J(Landroidx/media3/common/util/s0;I)Landroidx/media3/common/g1;

    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v1, v4}, Landroidx/media3/common/g1;->b(Landroidx/media3/common/g1;)Landroidx/media3/common/g1;

    .line 51
    move-result-object v1

    .line 52
    goto :goto_1

    .line 53
    :cond_0
    const v5, 0x736d7461

    .line 56
    if-ne v4, v5, :cond_1

    .line 58
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 61
    add-int v4, v2, v3

    .line 63
    invoke-static {p0, v4}, Landroidx/media3/extractor/mp4/w;->b(Landroidx/media3/common/util/s0;I)Landroidx/media3/common/g1;

    .line 66
    move-result-object v4

    .line 67
    invoke-virtual {v1, v4}, Landroidx/media3/common/g1;->b(Landroidx/media3/common/g1;)Landroidx/media3/common/g1;

    .line 70
    move-result-object v1

    .line 71
    goto :goto_1

    .line 72
    :cond_1
    const v5, -0x56878686

    .line 75
    if-ne v4, v5, :cond_2

    .line 77
    invoke-static {p0}, Landroidx/media3/extractor/mp4/b;->M(Landroidx/media3/common/util/s0;)Landroidx/media3/common/g1;

    .line 80
    move-result-object v4

    .line 81
    invoke-virtual {v1, v4}, Landroidx/media3/common/g1;->b(Landroidx/media3/common/g1;)Landroidx/media3/common/g1;

    .line 84
    move-result-object v1

    .line 85
    :cond_2
    :goto_1
    add-int/2addr v2, v3

    .line 86
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 89
    goto :goto_0

    .line 90
    :cond_3
    return-object v1
.end method

.method private static J(Landroidx/media3/common/util/s0;I)Landroidx/media3/common/g1;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 6
    invoke-static {p0}, Landroidx/media3/extractor/mp4/b;->g(Landroidx/media3/common/util/s0;)V

    .line 9
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 12
    move-result v0

    .line 13
    if-ge v0, p1, :cond_1

    .line 15
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 18
    move-result v0

    .line 19
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 22
    move-result v1

    .line 23
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 26
    move-result v2

    .line 27
    const v3, 0x696c7374

    .line 30
    if-ne v2, v3, :cond_0

    .line 32
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 35
    add-int/2addr v0, v1

    .line 36
    invoke-static {p0, v0}, Landroidx/media3/extractor/mp4/b;->s(Landroidx/media3/common/util/s0;I)Landroidx/media3/common/g1;

    .line 39
    move-result-object p0

    .line 40
    return-object p0

    .line 41
    :cond_0
    add-int/2addr v0, v1

    .line 42
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    const/4 p0, 0x0

    .line 47
    return-object p0
.end method

.method static K(Landroidx/media3/common/util/s0;II)Landroidx/media3/extractor/mp4/b$l;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    move-object v2, v1

    .line 12
    :goto_0
    sub-int v3, v0, p1

    .line 14
    if-ge v3, p2, :cond_2

    .line 16
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 19
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 22
    move-result v3

    .line 23
    if-lez v3, :cond_0

    .line 25
    const/4 v4, 0x1

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    const/4 v4, 0x0

    .line 28
    :goto_1
    const-string v5, "childAtomSize must be positive"

    .line 30
    invoke-static {v4, v5}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 33
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 36
    move-result v4

    .line 37
    const v5, 0x65796573

    .line 40
    if-ne v4, v5, :cond_1

    .line 42
    invoke-static {p0, v0, v3}, Landroidx/media3/extractor/mp4/b;->C(Landroidx/media3/common/util/s0;II)Landroidx/media3/extractor/mp4/b$d;

    .line 45
    move-result-object v2

    .line 46
    :cond_1
    add-int/2addr v0, v3

    .line 47
    goto :goto_0

    .line 48
    :cond_2
    if-nez v2, :cond_3

    .line 50
    return-object v1

    .line 51
    :cond_3
    new-instance p0, Landroidx/media3/extractor/mp4/b$l;

    .line 53
    invoke-direct {p0, v2}, Landroidx/media3/extractor/mp4/b$l;-><init>(Landroidx/media3/extractor/mp4/b$d;)V

    .line 56
    return-object p0
.end method

.method private static L(Landroidx/media3/common/util/s0;IIIILjava/lang/String;ILandroidx/media3/common/DrmInitData;Landroidx/media3/extractor/mp4/b$h;I)V
    .locals 45
    .param p5    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/common/DrmInitData;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v3, p7

    move-object/from16 v4, p8

    add-int/lit8 v5, v1, 0x10

    .line 1
    invoke-virtual {v0, v5}, Landroidx/media3/common/util/s0;->j0(I)V

    const/16 v5, 0x10

    .line 2
    invoke-virtual {v0, v5}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 3
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    move-result v6

    .line 4
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    move-result v7

    const/16 v8, 0x32

    .line 5
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 6
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    move-result v8

    const v9, 0x656e6376

    move/from16 v11, p1

    if-ne v11, v9, :cond_2

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/extractor/mp4/b;->z(Landroidx/media3/common/util/s0;II)Landroid/util/Pair;

    move-result-object v9

    if-eqz v9, :cond_1

    .line 8
    iget-object v11, v9, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v11, Ljava/lang/Integer;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    if-nez v3, :cond_0

    const/4 v3, 0x0

    goto :goto_0

    .line 9
    :cond_0
    iget-object v12, v9, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v12, Landroidx/media3/extractor/mp4/z;

    iget-object v12, v12, Landroidx/media3/extractor/mp4/z;->b:Ljava/lang/String;

    invoke-virtual {v3, v12}, Landroidx/media3/common/DrmInitData;->g(Ljava/lang/String;)Landroidx/media3/common/DrmInitData;

    move-result-object v3

    .line 10
    :goto_0
    iget-object v12, v4, Landroidx/media3/extractor/mp4/b$h;->a:[Landroidx/media3/extractor/mp4/z;

    iget-object v9, v9, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v9, Landroidx/media3/extractor/mp4/z;

    aput-object v9, v12, p9

    .line 11
    :cond_1
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->j0(I)V

    :cond_2
    const v9, 0x6d317620

    .line 12
    const-string v12, "video/3gpp"

    if-ne v11, v9, :cond_3

    .line 13
    const-string v9, "video/mpeg"

    goto :goto_1

    :cond_3
    const v9, 0x48323633

    if-ne v11, v9, :cond_4

    move-object v9, v12

    goto :goto_1

    :cond_4
    const/4 v9, 0x0

    :goto_1
    const/16 v13, 0x8

    const/high16 v16, 0x3f800000    # 1.0f

    move v5, v13

    move/from16 v17, v16

    const/4 v15, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, -0x1

    const/16 v23, -0x1

    const/16 v24, -0x1

    const/16 v25, -0x1

    const/16 v26, -0x1

    const/16 v27, -0x1

    const/16 v28, -0x1

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    :goto_2
    sub-int v14, v8, v1

    if-ge v14, v2, :cond_43

    .line 14
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 15
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    move-result v14

    .line 16
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    move-result v10

    if-nez v10, :cond_5

    .line 17
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    move-result v34

    sub-int v1, v34, p2

    if-ne v1, v2, :cond_5

    move-object/from16 v39, v3

    move/from16 v32, v5

    move/from16 v38, v13

    move-object/from16 v44, v15

    move-object/from16 v10, v19

    move/from16 v12, v22

    move/from16 v8, v27

    move/from16 v36, v28

    move/from16 v1, v29

    const/4 v2, 0x0

    move-object/from16 v28, v9

    goto/16 :goto_30

    :cond_5
    if-lez v10, :cond_6

    const/4 v1, 0x1

    :goto_3
    const/16 p9, 0x1

    goto :goto_4

    :cond_6
    const/4 v1, 0x0

    goto :goto_3

    .line 18
    :goto_4
    const-string v2, "childAtomSize must be positive"

    invoke-static {v1, v2}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 19
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    move-result v1

    const v2, 0x61766343

    if-ne v1, v2, :cond_9

    if-nez v9, :cond_7

    move/from16 v1, p9

    :goto_5
    const/4 v2, 0x0

    goto :goto_6

    :cond_7
    const/4 v1, 0x0

    goto :goto_5

    .line 20
    :goto_6
    invoke-static {v1, v2}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    add-int/lit8 v14, v14, 0x8

    .line 21
    invoke-virtual {v0, v14}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 22
    invoke-static {v0}, Landroidx/media3/extractor/d;->b(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/d;

    move-result-object v1

    .line 23
    iget-object v15, v1, Landroidx/media3/extractor/d;->a:Ljava/util/List;

    .line 24
    iget v2, v1, Landroidx/media3/extractor/d;->b:I

    iput v2, v4, Landroidx/media3/extractor/mp4/b$h;->c:I

    if-nez v33, :cond_8

    .line 25
    iget v2, v1, Landroidx/media3/extractor/d;->k:F

    move/from16 v17, v2

    .line 26
    :cond_8
    iget-object v2, v1, Landroidx/media3/extractor/d;->l:Ljava/lang/String;

    .line 27
    iget v5, v1, Landroidx/media3/extractor/d;->j:I

    .line 28
    iget v9, v1, Landroidx/media3/extractor/d;->g:I

    .line 29
    iget v13, v1, Landroidx/media3/extractor/d;->h:I

    .line 30
    iget v14, v1, Landroidx/media3/extractor/d;->i:I

    move-object/from16 v20, v2

    .line 31
    iget v2, v1, Landroidx/media3/extractor/d;->e:I

    .line 32
    iget v1, v1, Landroidx/media3/extractor/d;->f:I

    .line 33
    const-string v23, "video/avc"

    move-object/from16 v39, v3

    move/from16 v34, v8

    move/from16 v27, v9

    move/from16 v29, v11

    move-object/from16 v35, v12

    move/from16 v36, v13

    move/from16 v37, v14

    move-object/from16 v28, v23

    const/4 v9, 0x0

    const/4 v14, -0x1

    move v13, v2

    move/from16 v23, v5

    const/4 v2, 0x0

    move v5, v1

    goto/16 :goto_2f

    :cond_9
    const v2, 0x68766343

    move/from16 v34, v8

    const-string v8, "video/hevc"

    if-ne v1, v2, :cond_d

    if-nez v9, :cond_a

    move/from16 v1, p9

    :goto_7
    const/4 v2, 0x0

    goto :goto_8

    :cond_a
    const/4 v1, 0x0

    goto :goto_7

    .line 34
    :goto_8
    invoke-static {v1, v2}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    add-int/lit8 v14, v14, 0x8

    .line 35
    invoke-virtual {v0, v14}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 36
    invoke-static {v0}, Landroidx/media3/extractor/l0;->a(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/l0;

    move-result-object v1

    .line 37
    iget-object v15, v1, Landroidx/media3/extractor/l0;->a:Ljava/util/List;

    .line 38
    iget v2, v1, Landroidx/media3/extractor/l0;->b:I

    iput v2, v4, Landroidx/media3/extractor/mp4/b$h;->c:I

    if-nez v33, :cond_b

    .line 39
    iget v2, v1, Landroidx/media3/extractor/l0;->n:F

    move/from16 v17, v2

    .line 40
    :cond_b
    iget v2, v1, Landroidx/media3/extractor/l0;->o:I

    .line 41
    iget v5, v1, Landroidx/media3/extractor/l0;->c:I

    .line 42
    iget-object v9, v1, Landroidx/media3/extractor/l0;->p:Ljava/lang/String;

    .line 43
    iget v13, v1, Landroidx/media3/extractor/l0;->m:I

    const/4 v14, -0x1

    if-eq v13, v14, :cond_c

    move/from16 v22, v13

    .line 44
    :cond_c
    iget v13, v1, Landroidx/media3/extractor/l0;->f:I

    .line 45
    iget v14, v1, Landroidx/media3/extractor/l0;->g:I

    move/from16 v20, v2

    .line 46
    iget v2, v1, Landroidx/media3/extractor/l0;->j:I

    move/from16 v23, v2

    .line 47
    iget v2, v1, Landroidx/media3/extractor/l0;->k:I

    move/from16 v24, v2

    .line 48
    iget v2, v1, Landroidx/media3/extractor/l0;->l:I

    move/from16 v25, v2

    .line 49
    iget v2, v1, Landroidx/media3/extractor/l0;->h:I

    move/from16 v26, v2

    .line 50
    iget v2, v1, Landroidx/media3/extractor/l0;->i:I

    .line 51
    iget-object v1, v1, Landroidx/media3/extractor/l0;->q:Landroidx/media3/container/h$k;

    move-object/from16 v32, v1

    move-object/from16 v39, v3

    move-object/from16 v28, v8

    move/from16 v29, v11

    move-object/from16 v35, v12

    move/from16 v27, v23

    move/from16 v36, v24

    move/from16 v37, v25

    move/from16 v24, v5

    move/from16 v25, v13

    move/from16 v23, v20

    move/from16 v13, v26

    move v5, v2

    move-object/from16 v20, v9

    move/from16 v26, v14

    :goto_9
    const/4 v2, 0x0

    const/4 v9, 0x0

    const/4 v14, -0x1

    goto/16 :goto_2f

    :cond_d
    const v2, 0x6c687643

    move-object/from16 v35, v12

    const/4 v12, 0x2

    if-ne v1, v2, :cond_19

    .line 52
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const-string v2, "lhvC must follow hvcC atom"

    .line 53
    invoke-static {v1, v2}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    move-object/from16 v2, v32

    if-eqz v2, :cond_e

    .line 54
    iget-object v1, v2, Landroidx/media3/container/h$k;->b:Lcom/google/common/collect/k6;

    .line 55
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    move-result v1

    if-lt v1, v12, :cond_e

    move/from16 v1, p9

    goto :goto_a

    :cond_e
    const/4 v1, 0x0

    :goto_a
    const-string v8, "must have at least two layers"

    .line 56
    invoke-static {v1, v8}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    add-int/lit8 v14, v14, 0x8

    .line 57
    invoke-virtual {v0, v14}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 58
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 59
    invoke-static {v0, v2}, Landroidx/media3/extractor/l0;->c(Landroidx/media3/common/util/s0;Landroidx/media3/container/h$k;)Landroidx/media3/extractor/l0;

    move-result-object v1

    .line 60
    iget v8, v4, Landroidx/media3/extractor/mp4/b$h;->c:I

    iget v9, v1, Landroidx/media3/extractor/l0;->b:I

    if-ne v8, v9, :cond_f

    move/from16 v8, p9

    goto :goto_b

    :cond_f
    const/4 v8, 0x0

    :goto_b
    const-string v9, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms"

    invoke-static {v8, v9}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 61
    iget v8, v1, Landroidx/media3/extractor/l0;->j:I

    const/4 v14, -0x1

    move/from16 v9, v27

    if-eq v8, v14, :cond_11

    if-ne v9, v8, :cond_10

    move/from16 v8, p9

    goto :goto_c

    :cond_10
    const/4 v8, 0x0

    .line 62
    :goto_c
    const-string v12, "colorSpace must be the same for both views"

    invoke-static {v8, v12}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 63
    :cond_11
    iget v8, v1, Landroidx/media3/extractor/l0;->k:I

    move/from16 v12, v28

    if-eq v8, v14, :cond_13

    if-ne v12, v8, :cond_12

    move/from16 v8, p9

    goto :goto_d

    :cond_12
    const/4 v8, 0x0

    .line 64
    :goto_d
    const-string v14, "colorRange must be the same for both views"

    invoke-static {v8, v14}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 65
    :cond_13
    iget v8, v1, Landroidx/media3/extractor/l0;->l:I

    const/4 v14, -0x1

    if-eq v8, v14, :cond_15

    move/from16 v14, v29

    if-ne v14, v8, :cond_14

    move/from16 v8, p9

    :goto_e
    move/from16 v20, v9

    goto :goto_f

    :cond_14
    const/4 v8, 0x0

    goto :goto_e

    .line 66
    :goto_f
    const-string v9, "colorTransfer must be the same for both views"

    invoke-static {v8, v9}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    goto :goto_10

    :cond_15
    move/from16 v20, v9

    move/from16 v14, v29

    .line 67
    :goto_10
    iget v8, v1, Landroidx/media3/extractor/l0;->h:I

    if-ne v13, v8, :cond_16

    move/from16 v8, p9

    goto :goto_11

    :cond_16
    const/4 v8, 0x0

    :goto_11
    const-string v9, "bitdepthLuma must be the same for both views"

    invoke-static {v8, v9}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 68
    iget v8, v1, Landroidx/media3/extractor/l0;->i:I

    if-ne v5, v8, :cond_17

    move/from16 v8, p9

    goto :goto_12

    :cond_17
    const/4 v8, 0x0

    :goto_12
    const-string v9, "bitdepthChroma must be the same for both views"

    invoke-static {v8, v9}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    if-eqz v15, :cond_18

    .line 69
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    move-result-object v8

    .line 70
    invoke-virtual {v8, v15}, Lcom/google/common/collect/k6$a;->l(Ljava/lang/Iterable;)Lcom/google/common/collect/k6$a;

    iget-object v9, v1, Landroidx/media3/extractor/l0;->a:Ljava/util/List;

    .line 71
    invoke-virtual {v8, v9}, Lcom/google/common/collect/k6$a;->l(Ljava/lang/Iterable;)Lcom/google/common/collect/k6$a;

    .line 72
    invoke-virtual {v8}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    move-result-object v15

    goto :goto_13

    .line 73
    :cond_18
    const-string v8, "initializationData must be already set from hvcC atom"

    const/4 v9, 0x0

    invoke-static {v9, v8}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 74
    :goto_13
    iget-object v1, v1, Landroidx/media3/extractor/l0;->p:Ljava/lang/String;

    .line 75
    const-string v8, "video/mv-hevc"

    move-object/from16 v32, v2

    move-object/from16 v39, v3

    move-object/from16 v28, v8

    move/from16 v29, v11

    move/from16 v36, v12

    move/from16 v37, v14

    move/from16 v27, v20

    const/4 v2, 0x0

    const/4 v9, 0x0

    const/4 v14, -0x1

    move-object/from16 v20, v1

    goto/16 :goto_2f

    :cond_19
    move/from16 v8, v27

    move/from16 v36, v28

    move/from16 v37, v29

    move-object/from16 v2, v32

    const v12, 0x76766343

    if-ne v1, v12, :cond_1b

    if-nez v9, :cond_1a

    move/from16 v1, p9

    :goto_14
    const/4 v5, 0x0

    goto :goto_15

    :cond_1a
    const/4 v1, 0x0

    goto :goto_14

    .line 76
    :goto_15
    invoke-static {v1, v5}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    add-int/lit8 v14, v14, 0x8

    .line 77
    invoke-virtual {v0, v14}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 78
    invoke-static {v0}, Landroidx/media3/extractor/e1;->a(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/e1;

    move-result-object v1

    .line 79
    iget-object v15, v1, Landroidx/media3/extractor/e1;->a:Ljava/util/List;

    .line 80
    iget v5, v1, Landroidx/media3/extractor/e1;->b:I

    iput v5, v4, Landroidx/media3/extractor/mp4/b$h;->c:I

    .line 81
    iget-object v5, v1, Landroidx/media3/extractor/e1;->c:Ljava/lang/String;

    .line 82
    iget v1, v1, Landroidx/media3/extractor/e1;->d:I

    .line 83
    const-string v9, "video/vvc"

    move v13, v1

    move-object/from16 v32, v2

    move-object/from16 v39, v3

    move-object/from16 v20, v5

    move/from16 v27, v8

    move-object/from16 v28, v9

    move/from16 v29, v11

    const/4 v2, 0x0

    const/4 v9, 0x0

    const/4 v14, -0x1

    const/16 v23, 0x10

    move v5, v13

    goto/16 :goto_2f

    :cond_1b
    const v12, 0x76657875

    if-ne v1, v12, :cond_20

    .line 84
    invoke-static {v0, v14, v10}, Landroidx/media3/extractor/mp4/b;->K(Landroidx/media3/common/util/s0;II)Landroidx/media3/extractor/mp4/b$l;

    move-result-object v1

    if-eqz v1, :cond_1c

    .line 85
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b$l;->a(Landroidx/media3/extractor/mp4/b$l;)Landroidx/media3/extractor/mp4/b$d;

    move-result-object v12

    if-eqz v12, :cond_1c

    if-eqz v2, :cond_1d

    .line 86
    iget-object v12, v2, Landroidx/media3/container/h$k;->b:Lcom/google/common/collect/k6;

    invoke-virtual {v12}, Ljava/util/AbstractCollection;->size()I

    move-result v12

    const/4 v14, 0x2

    if-lt v12, v14, :cond_1d

    .line 87
    invoke-virtual {v1}, Landroidx/media3/extractor/mp4/b$l;->b()Z

    move-result v12

    const-string v14, "both eye views must be marked as available"

    .line 88
    invoke-static {v12, v14}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 89
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b$l;->a(Landroidx/media3/extractor/mp4/b$l;)Landroidx/media3/extractor/mp4/b$d;

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/extractor/mp4/b$d;->a(Landroidx/media3/extractor/mp4/b$d;)Landroidx/media3/extractor/mp4/b$g;

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/extractor/mp4/b$g;->a(Landroidx/media3/extractor/mp4/b$g;)Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    const-string v12, "for MV-HEVC, eye_views_reversed must be set to false"

    .line 90
    invoke-static {v1, v12}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    :cond_1c
    move/from16 v12, v22

    goto :goto_17

    :cond_1d
    move/from16 v12, v22

    const/4 v14, -0x1

    if-ne v12, v14, :cond_1f

    .line 91
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b$l;->a(Landroidx/media3/extractor/mp4/b$l;)Landroidx/media3/extractor/mp4/b$d;

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/extractor/mp4/b$d;->a(Landroidx/media3/extractor/mp4/b$d;)Landroidx/media3/extractor/mp4/b$g;

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/extractor/mp4/b$g;->a(Landroidx/media3/extractor/mp4/b$g;)Z

    move-result v1

    if-eqz v1, :cond_1e

    const/4 v1, 0x5

    :goto_16
    move/from16 v22, v1

    goto :goto_18

    :cond_1e
    const/4 v1, 0x4

    goto :goto_16

    :cond_1f
    :goto_17
    move/from16 v22, v12

    :goto_18
    move-object/from16 v32, v2

    move-object/from16 v39, v3

    move/from16 v27, v8

    move-object/from16 v28, v9

    move/from16 v29, v11

    goto/16 :goto_9

    :cond_20
    move/from16 v12, v22

    move-object/from16 v22, v2

    const v2, 0x64766343

    if-eq v1, v2, :cond_21

    const v2, 0x64767643

    if-eq v1, v2, :cond_21

    const v2, 0x64767743

    if-ne v1, v2, :cond_22

    :cond_21
    move-object/from16 v39, v3

    move/from16 v32, v5

    move-object/from16 v28, v9

    move/from16 v29, v11

    move/from16 v38, v13

    move-object/from16 v44, v15

    move/from16 v1, v37

    const/4 v2, 0x0

    const/4 v9, 0x0

    const/4 v14, -0x1

    goto/16 :goto_2e

    :cond_22
    const v2, 0x76706343

    if-ne v1, v2, :cond_28

    if-nez v9, :cond_23

    move/from16 v1, p9

    :goto_19
    const/4 v2, 0x0

    goto :goto_1a

    :cond_23
    const/4 v1, 0x0

    goto :goto_19

    .line 92
    :goto_1a
    invoke-static {v1, v2}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    const v1, 0x76703038

    .line 93
    const-string v2, "video/x-vnd.on2.vp9"

    if-ne v11, v1, :cond_24

    const-string v1, "video/x-vnd.on2.vp8"

    goto :goto_1b

    :cond_24
    move-object v1, v2

    :goto_1b
    add-int/lit8 v14, v14, 0xc

    .line 94
    invoke-virtual {v0, v14}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 95
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v5

    int-to-byte v5, v5

    .line 96
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v8

    int-to-byte v8, v8

    .line 97
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v9

    shr-int/lit8 v13, v9, 0x4

    shr-int/lit8 v14, v9, 0x1

    and-int/lit8 v14, v14, 0x7

    int-to-byte v14, v14

    .line 98
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_25

    int-to-byte v2, v13

    .line 99
    invoke-static {v5, v8, v2, v14}, Landroidx/media3/common/util/m;->o(BBBB)Lcom/google/common/collect/k6;

    move-result-object v15

    :cond_25
    and-int/lit8 v2, v9, 0x1

    if-eqz v2, :cond_26

    move/from16 v2, p9

    goto :goto_1c

    :cond_26
    const/4 v2, 0x0

    .line 100
    :goto_1c
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v5

    .line 101
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v8

    .line 102
    invoke-static {v5}, Landroidx/media3/common/a0;->o(I)I

    move-result v5

    if-eqz v2, :cond_27

    move/from16 v28, p9

    goto :goto_1d

    :cond_27
    const/16 v28, 0x2

    .line 103
    :goto_1d
    invoke-static {v8}, Landroidx/media3/common/a0;->p(I)I

    move-result v29

    move-object/from16 v39, v3

    move/from16 v27, v5

    move v5, v13

    move-object/from16 v32, v22

    move/from16 v36, v28

    move/from16 v37, v29

    const/4 v2, 0x0

    const/4 v9, 0x0

    const/4 v14, -0x1

    move-object/from16 v28, v1

    move/from16 v29, v11

    :goto_1e
    move/from16 v22, v12

    goto/16 :goto_2f

    :cond_28
    const v2, 0x61763143

    if-ne v1, v2, :cond_29

    add-int/lit8 v1, v10, -0x8

    .line 104
    new-array v2, v1, [B

    const/4 v9, 0x0

    .line 105
    invoke-virtual {v0, v2, v9, v1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 106
    invoke-static {v2}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v15

    add-int/lit8 v14, v14, 0x8

    .line 107
    invoke-virtual {v0, v14}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 108
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->j(Landroidx/media3/common/util/s0;)Landroidx/media3/common/a0;

    move-result-object v1

    .line 109
    iget v2, v1, Landroidx/media3/common/a0;->e:I

    .line 110
    iget v5, v1, Landroidx/media3/common/a0;->f:I

    .line 111
    iget v8, v1, Landroidx/media3/common/a0;->a:I

    .line 112
    iget v9, v1, Landroidx/media3/common/a0;->b:I

    .line 113
    iget v1, v1, Landroidx/media3/common/a0;->c:I

    .line 114
    const-string v13, "video/av01"

    move/from16 v37, v1

    move-object/from16 v39, v3

    move/from16 v27, v8

    move/from16 v36, v9

    move/from16 v29, v11

    move-object/from16 v28, v13

    move-object/from16 v32, v22

    const/4 v9, 0x0

    const/4 v14, -0x1

    move v13, v2

    move/from16 v22, v12

    const/4 v2, 0x0

    goto/16 :goto_2f

    :cond_29
    const v2, 0x636c6c69

    if-ne v1, v2, :cond_2b

    if-nez v18, :cond_2a

    .line 115
    invoke-static {}, Landroidx/media3/extractor/mp4/b;->a()Ljava/nio/ByteBuffer;

    move-result-object v18

    :cond_2a
    move-object/from16 v1, v18

    const/16 v2, 0x15

    .line 116
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 117
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v2

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 118
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v2

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v18, v1

    move-object/from16 v39, v3

    move/from16 v27, v8

    move-object/from16 v28, v9

    move/from16 v29, v11

    move-object/from16 v32, v22

    const/4 v2, 0x0

    const/4 v9, 0x0

    const/4 v14, -0x1

    goto :goto_1e

    :cond_2b
    const v2, 0x6d646376

    if-ne v1, v2, :cond_2d

    if-nez v18, :cond_2c

    .line 119
    invoke-static {}, Landroidx/media3/extractor/mp4/b;->a()Ljava/nio/ByteBuffer;

    move-result-object v18

    :cond_2c
    move-object/from16 v1, v18

    .line 120
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v2

    .line 121
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v14

    move-object/from16 v28, v9

    .line 122
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v9

    move/from16 v29, v11

    .line 123
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v11

    .line 124
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v4

    move/from16 v32, v5

    .line 125
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v5

    move/from16 v38, v13

    .line 126
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v13

    move-object/from16 v39, v3

    .line 127
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Q()S

    move-result v3

    .line 128
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    move-result-wide v40

    .line 129
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->W()J

    move-result-wide v42

    move-object/from16 v44, v15

    move/from16 v15, p9

    .line 130
    invoke-virtual {v1, v15}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 131
    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 132
    invoke-virtual {v1, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 133
    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 134
    invoke-virtual {v1, v14}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 135
    invoke-virtual {v1, v9}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 136
    invoke-virtual {v1, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 137
    invoke-virtual {v1, v13}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 138
    invoke-virtual {v1, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const-wide/16 v2, 0x2710

    .line 139
    div-long v4, v40, v2

    long-to-int v4, v4

    int-to-short v4, v4

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    .line 140
    div-long v2, v42, v2

    long-to-int v2, v2

    int-to-short v2, v2

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v18, v1

    move/from16 v27, v8

    move/from16 v5, v32

    move/from16 v13, v38

    move-object/from16 v15, v44

    const/4 v2, 0x0

    :goto_1f
    const/4 v9, 0x0

    const/4 v14, -0x1

    :goto_20
    move-object/from16 v32, v22

    goto/16 :goto_1e

    :cond_2d
    move-object/from16 v39, v3

    move/from16 v32, v5

    move-object/from16 v28, v9

    move/from16 v29, v11

    move/from16 v38, v13

    move-object/from16 v44, v15

    const v2, 0x64323633

    if-ne v1, v2, :cond_2f

    if-nez v28, :cond_2e

    const/4 v1, 0x1

    :goto_21
    const/4 v2, 0x0

    goto :goto_22

    :cond_2e
    const/4 v1, 0x0

    goto :goto_21

    .line 141
    :goto_22
    invoke-static {v1, v2}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    move/from16 v27, v8

    move/from16 v5, v32

    move-object/from16 v28, v35

    :goto_23
    move/from16 v13, v38

    move-object/from16 v15, v44

    goto :goto_1f

    :cond_2f
    const/4 v2, 0x0

    const v3, 0x65736473

    if-ne v1, v3, :cond_32

    if-nez v28, :cond_30

    const/4 v1, 0x1

    goto :goto_24

    :cond_30
    const/4 v1, 0x0

    .line 142
    :goto_24
    invoke-static {v1, v2}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 143
    invoke-static {v0, v14}, Landroidx/media3/extractor/mp4/b;->n(Landroidx/media3/common/util/s0;I)Landroidx/media3/extractor/mp4/b$c;

    move-result-object v31

    .line 144
    invoke-static/range {v31 .. v31}, Landroidx/media3/extractor/mp4/b$c;->a(Landroidx/media3/extractor/mp4/b$c;)Ljava/lang/String;

    move-result-object v1

    .line 145
    invoke-static/range {v31 .. v31}, Landroidx/media3/extractor/mp4/b$c;->d(Landroidx/media3/extractor/mp4/b$c;)[B

    move-result-object v3

    if-eqz v3, :cond_31

    .line 146
    invoke-static {v3}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v15

    goto :goto_25

    :cond_31
    move-object/from16 v15, v44

    :goto_25
    move-object/from16 v28, v1

    move/from16 v27, v8

    move/from16 v5, v32

    move/from16 v13, v38

    goto :goto_1f

    :cond_32
    const v3, 0x62747274

    if-ne v1, v3, :cond_33

    .line 147
    invoke-static {v0, v14}, Landroidx/media3/extractor/mp4/b;->k(Landroidx/media3/common/util/s0;I)Landroidx/media3/extractor/mp4/b$a;

    move-result-object v30

    :goto_26
    move/from16 v27, v8

    move/from16 v5, v32

    goto :goto_23

    :cond_33
    const v3, 0x70617370

    if-ne v1, v3, :cond_34

    .line 148
    invoke-static {v0, v14}, Landroidx/media3/extractor/mp4/b;->x(Landroidx/media3/common/util/s0;I)F

    move-result v1

    move/from16 v17, v1

    move/from16 v27, v8

    move/from16 v5, v32

    move/from16 v13, v38

    move-object/from16 v15, v44

    const/4 v9, 0x0

    const/4 v14, -0x1

    const/16 v33, 0x1

    goto :goto_20

    :cond_34
    const v3, 0x73763364

    if-ne v1, v3, :cond_35

    .line 149
    invoke-static {v0, v14, v10}, Landroidx/media3/extractor/mp4/b;->y(Landroidx/media3/common/util/s0;II)[B

    move-result-object v21

    goto :goto_26

    :cond_35
    const v3, 0x73743364

    if-ne v1, v3, :cond_3b

    .line 150
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v1

    const/4 v3, 0x3

    .line 151
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->l0(I)V

    if-nez v1, :cond_3a

    .line 152
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v1

    if-eqz v1, :cond_39

    const/4 v15, 0x1

    if-eq v1, v15, :cond_38

    const/4 v14, 0x2

    if-eq v1, v14, :cond_37

    if-eq v1, v3, :cond_36

    goto :goto_27

    :cond_36
    move/from16 v27, v3

    goto :goto_28

    :cond_37
    const/16 v27, 0x2

    goto :goto_28

    :cond_38
    move/from16 v27, v15

    goto :goto_28

    :cond_39
    const/16 v27, 0x0

    goto :goto_28

    :cond_3a
    :goto_27
    move/from16 v27, v12

    :goto_28
    move/from16 v5, v32

    move/from16 v13, v38

    move-object/from16 v15, v44

    const/4 v9, 0x0

    const/4 v14, -0x1

    move-object/from16 v32, v22

    move/from16 v22, v27

    move/from16 v27, v8

    goto/16 :goto_2f

    :cond_3b
    const/4 v15, 0x1

    const v3, 0x61707643

    if-ne v1, v3, :cond_3c

    add-int/lit8 v1, v10, -0xc

    .line 153
    new-array v3, v1, [B

    add-int/lit8 v14, v14, 0xc

    .line 154
    invoke-virtual {v0, v14}, Landroidx/media3/common/util/s0;->j0(I)V

    const/4 v9, 0x0

    .line 155
    invoke-virtual {v0, v3, v9, v1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 156
    invoke-static {v3}, Landroidx/media3/common/util/m;->f([B)Ljava/lang/String;

    move-result-object v20

    .line 157
    invoke-static {v3}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v15

    .line 158
    new-instance v1, Landroidx/media3/common/util/s0;

    invoke-direct {v1, v3}, Landroidx/media3/common/util/s0;-><init>([B)V

    invoke-static {v1}, Landroidx/media3/extractor/mp4/b;->h(Landroidx/media3/common/util/s0;)Landroidx/media3/common/a0;

    move-result-object v1

    .line 159
    iget v3, v1, Landroidx/media3/common/a0;->e:I

    .line 160
    iget v4, v1, Landroidx/media3/common/a0;->f:I

    .line 161
    iget v5, v1, Landroidx/media3/common/a0;->a:I

    .line 162
    iget v8, v1, Landroidx/media3/common/a0;->b:I

    .line 163
    iget v1, v1, Landroidx/media3/common/a0;->c:I

    .line 164
    const-string v11, "video/apv"

    move/from16 v37, v1

    move v13, v3

    move/from16 v27, v5

    move/from16 v36, v8

    move-object/from16 v28, v11

    move-object/from16 v32, v22

    const/4 v14, -0x1

    move v5, v4

    goto/16 :goto_1e

    :cond_3c
    const/4 v9, 0x0

    const v3, 0x636f6c72

    if-ne v1, v3, :cond_41

    const/4 v14, -0x1

    move/from16 v1, v37

    if-ne v8, v14, :cond_42

    if-ne v1, v14, :cond_42

    .line 165
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    move-result v3

    const v4, 0x6e636c78

    if-eq v3, v4, :cond_3e

    const v4, 0x6e636c63

    if-ne v3, v4, :cond_3d

    goto :goto_29

    .line 166
    :cond_3d
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Unsupported color type: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v3}, Landroidx/media3/container/d;->a(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "BoxParsers"

    invoke-static {v4, v3}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2d

    .line 167
    :cond_3e
    :goto_29
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    move-result v1

    .line 168
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    move-result v3

    const/4 v4, 0x2

    .line 169
    invoke-virtual {v0, v4}, Landroidx/media3/common/util/s0;->l0(I)V

    const/16 v5, 0x13

    if-ne v10, v5, :cond_3f

    .line 170
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v5

    and-int/lit16 v5, v5, 0x80

    if-eqz v5, :cond_3f

    move v5, v15

    goto :goto_2a

    :cond_3f
    move v5, v9

    .line 171
    :goto_2a
    invoke-static {v1}, Landroidx/media3/common/a0;->o(I)I

    move-result v27

    if-eqz v5, :cond_40

    goto :goto_2b

    :cond_40
    move v15, v4

    .line 172
    :goto_2b
    invoke-static {v3}, Landroidx/media3/common/a0;->p(I)I

    move-result v1

    move/from16 v37, v1

    move/from16 v36, v15

    :goto_2c
    move/from16 v5, v32

    move/from16 v13, v38

    move-object/from16 v15, v44

    goto/16 :goto_20

    :cond_41
    move/from16 v1, v37

    const/4 v14, -0x1

    :cond_42
    :goto_2d
    move/from16 v37, v1

    move/from16 v27, v8

    goto :goto_2c

    .line 173
    :goto_2e
    invoke-static {v0}, Landroidx/media3/container/a;->a(Landroidx/media3/common/util/s0;)Landroidx/media3/container/a;

    move-result-object v19

    goto :goto_2d

    :goto_2f
    add-int v8, v34, v10

    move/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v4, p8

    move-object/from16 v9, v28

    move/from16 v11, v29

    move-object/from16 v12, v35

    move/from16 v28, v36

    move/from16 v29, v37

    move-object/from16 v3, v39

    goto/16 :goto_2

    :cond_43
    move-object/from16 v39, v3

    move/from16 v32, v5

    move/from16 v38, v13

    move-object/from16 v44, v15

    move/from16 v12, v22

    move/from16 v8, v27

    move/from16 v36, v28

    move/from16 v1, v29

    const/4 v2, 0x0

    move-object/from16 v28, v9

    move-object/from16 v10, v19

    :goto_30
    if-eqz v10, :cond_44

    .line 174
    iget-object v0, v10, Landroidx/media3/container/a;->c:Ljava/lang/String;

    const-string v9, "video/dolby-vision"

    goto :goto_31

    :cond_44
    move-object/from16 v0, v20

    move-object/from16 v9, v28

    :goto_31
    if-nez v9, :cond_45

    return-void

    .line 175
    :cond_45
    new-instance v3, Landroidx/media3/common/m0$b;

    invoke-direct {v3}, Landroidx/media3/common/m0$b;-><init>()V

    move/from16 v4, p4

    .line 176
    invoke-virtual {v3, v4}, Landroidx/media3/common/m0$b;->j0(I)Landroidx/media3/common/m0$b;

    .line 177
    invoke-virtual {v3, v9}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 178
    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 179
    invoke-virtual {v3, v6}, Landroidx/media3/common/m0$b;->H0(I)Landroidx/media3/common/m0$b;

    .line 180
    invoke-virtual {v3, v7}, Landroidx/media3/common/m0$b;->i0(I)Landroidx/media3/common/m0$b;

    move/from16 v14, v25

    .line 181
    invoke-virtual {v3, v14}, Landroidx/media3/common/m0$b;->c0(I)Landroidx/media3/common/m0$b;

    move/from16 v14, v26

    .line 182
    invoke-virtual {v3, v14}, Landroidx/media3/common/m0$b;->b0(I)Landroidx/media3/common/m0$b;

    move/from16 v0, v17

    .line 183
    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->v0(F)Landroidx/media3/common/m0$b;

    move/from16 v0, p6

    .line 184
    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->z0(I)Landroidx/media3/common/m0$b;

    move-object/from16 v10, v21

    .line 185
    invoke-virtual {v3, v10}, Landroidx/media3/common/m0$b;->x0([B)Landroidx/media3/common/m0$b;

    .line 186
    invoke-virtual {v3, v12}, Landroidx/media3/common/m0$b;->D0(I)Landroidx/media3/common/m0$b;

    move-object/from16 v10, v44

    .line 187
    invoke-virtual {v3, v10}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    move/from16 v14, v23

    .line 188
    invoke-virtual {v3, v14}, Landroidx/media3/common/m0$b;->q0(I)Landroidx/media3/common/m0$b;

    move/from16 v14, v24

    .line 189
    invoke-virtual {v3, v14}, Landroidx/media3/common/m0$b;->r0(I)Landroidx/media3/common/m0$b;

    move-object/from16 v0, v39

    .line 190
    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->d0(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0$b;

    move-object/from16 v0, p5

    .line 191
    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    new-instance v0, Landroidx/media3/common/a0$b;

    invoke-direct {v0}, Landroidx/media3/common/a0$b;-><init>()V

    .line 192
    invoke-virtual {v0, v8}, Landroidx/media3/common/a0$b;->d(I)Landroidx/media3/common/a0$b;

    move/from16 v12, v36

    .line 193
    invoke-virtual {v0, v12}, Landroidx/media3/common/a0$b;->c(I)Landroidx/media3/common/a0$b;

    .line 194
    invoke-virtual {v0, v1}, Landroidx/media3/common/a0$b;->e(I)Landroidx/media3/common/a0$b;

    if-eqz v18, :cond_46

    .line 195
    invoke-virtual/range {v18 .. v18}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v10

    goto :goto_32

    :cond_46
    move-object v10, v2

    :goto_32
    invoke-virtual {v0, v10}, Landroidx/media3/common/a0$b;->f([B)Landroidx/media3/common/a0$b;

    move/from16 v13, v38

    .line 196
    invoke-virtual {v0, v13}, Landroidx/media3/common/a0$b;->g(I)Landroidx/media3/common/a0$b;

    move/from16 v13, v32

    .line 197
    invoke-virtual {v0, v13}, Landroidx/media3/common/a0$b;->b(I)Landroidx/media3/common/a0$b;

    .line 198
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    move-result-object v0

    .line 199
    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->W(Landroidx/media3/common/a0;)Landroidx/media3/common/m0$b;

    if-eqz v30, :cond_47

    .line 200
    invoke-static/range {v30 .. v30}, Landroidx/media3/extractor/mp4/b$a;->b(Landroidx/media3/extractor/mp4/b$a;)J

    move-result-wide v0

    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->A(J)I

    move-result v0

    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 201
    invoke-static/range {v30 .. v30}, Landroidx/media3/extractor/mp4/b$a;->a(Landroidx/media3/extractor/mp4/b$a;)J

    move-result-wide v0

    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->A(J)I

    move-result v0

    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->u0(I)Landroidx/media3/common/m0$b;

    goto :goto_33

    :cond_47
    if-eqz v31, :cond_48

    .line 202
    invoke-static/range {v31 .. v31}, Landroidx/media3/extractor/mp4/b$c;->c(Landroidx/media3/extractor/mp4/b$c;)J

    move-result-wide v0

    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->A(J)I

    move-result v0

    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 203
    invoke-static/range {v31 .. v31}, Landroidx/media3/extractor/mp4/b$c;->b(Landroidx/media3/extractor/mp4/b$c;)J

    move-result-wide v0

    invoke-static {v0, v1}, Lcom/google/common/primitives/l;->A(J)I

    move-result v0

    invoke-virtual {v3, v0}, Landroidx/media3/common/m0$b;->u0(I)Landroidx/media3/common/m0$b;

    .line 204
    :cond_48
    :goto_33
    invoke-virtual {v3}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    move-result-object v0

    move-object/from16 v4, p8

    iput-object v0, v4, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    return-void
.end method

.method private static M(Landroidx/media3/common/util/s0;)Landroidx/media3/common/g1;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->Q()S

    .line 6
    move-result v2

    .line 7
    const/4 v3, 0x2

    .line 8
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 11
    sget-object v3, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 13
    invoke-virtual {p0, v2, v3}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 16
    move-result-object p0

    .line 17
    const/16 v2, 0x2b

    .line 19
    invoke-virtual {p0, v2}, Ljava/lang/String;->lastIndexOf(I)I

    .line 22
    move-result v2

    .line 23
    const/16 v3, 0x2d

    .line 25
    invoke-virtual {p0, v3}, Ljava/lang/String;->lastIndexOf(I)I

    .line 28
    move-result v3

    .line 29
    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    .line 32
    move-result v2

    .line 33
    :try_start_0
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 36
    move-result-object v3

    .line 37
    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 40
    move-result v3

    .line 41
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 44
    move-result v4

    .line 45
    sub-int/2addr v4, v0

    .line 46
    invoke-virtual {p0, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 49
    move-result-object p0

    .line 50
    invoke-static {p0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    .line 53
    move-result p0

    .line 54
    new-instance v2, Landroidx/media3/common/g1;

    .line 56
    new-instance v4, Landroidx/media3/container/e;

    .line 58
    invoke-direct {v4, v3, p0}, Landroidx/media3/container/e;-><init>(FF)V

    .line 61
    new-array p0, v0, [Landroidx/media3/common/g1$a;

    .line 63
    aput-object v4, p0, v1

    .line 65
    invoke-direct {v2, p0}, Landroidx/media3/common/g1;-><init>([Landroidx/media3/common/g1$a;)V
    :try_end_0
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 68
    return-object v2

    .line 69
    :catch_0
    const/4 p0, 0x0

    .line 70
    return-object p0
.end method

.method private static N(I)I
    .locals 6

    .prologue
    .line 1
    shr-int/lit8 v0, p0, 0x10

    .line 3
    const/16 v1, 0xff

    .line 5
    and-int/2addr v0, v1

    .line 6
    shr-int/lit8 v2, p0, 0x8

    .line 8
    and-int/2addr v2, v1

    .line 9
    and-int/2addr p0, v1

    .line 10
    add-int/lit8 v2, v2, -0x80

    .line 12
    const/16 v3, 0x36fb

    .line 14
    const/16 v4, 0x2710

    .line 16
    invoke-static {v2, v3, v4, v0}, Landroidx/datastore/preferences/protobuf/r;->a(IIII)I

    .line 19
    move-result v3

    .line 20
    add-int/lit8 p0, p0, -0x80

    .line 22
    mul-int/lit16 v5, p0, 0xd7f

    .line 24
    div-int/2addr v5, v4

    .line 25
    sub-int v5, v0, v5

    .line 27
    mul-int/lit16 v2, v2, 0x1c01

    .line 29
    div-int/2addr v2, v4

    .line 30
    sub-int/2addr v5, v2

    .line 31
    const/16 v2, 0x457e

    .line 33
    invoke-static {p0, v2, v4, v0}, Landroidx/datastore/preferences/protobuf/r;->a(IIII)I

    .line 36
    move-result p0

    .line 37
    const/4 v0, 0x0

    .line 38
    invoke-static {v3, v0, v1}, Landroidx/media3/common/util/r1;->x(III)I

    .line 41
    move-result v2

    .line 42
    shl-int/lit8 v2, v2, 0x10

    .line 44
    invoke-static {v5, v0, v1}, Landroidx/media3/common/util/r1;->x(III)I

    .line 47
    move-result v3

    .line 48
    shl-int/lit8 v3, v3, 0x8

    .line 50
    or-int/2addr v2, v3

    .line 51
    invoke-static {p0, v0, v1}, Landroidx/media3/common/util/r1;->x(III)I

    .line 54
    move-result p0

    .line 55
    or-int/2addr p0, v2

    .line 56
    return p0
.end method

.method private static a()Ljava/nio/ByteBuffer;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x19

    .line 3
    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 9
    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method private static b([JJJJ)Z
    .locals 7

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x1

    .line 3
    sub-int/2addr v0, v1

    .line 4
    const/4 v2, 0x4

    .line 5
    const/4 v3, 0x0

    .line 6
    invoke-static {v2, v3, v0}, Landroidx/media3/common/util/r1;->x(III)I

    .line 9
    move-result v4

    .line 10
    array-length v5, p0

    .line 11
    sub-int/2addr v5, v2

    .line 12
    invoke-static {v5, v3, v0}, Landroidx/media3/common/util/r1;->x(III)I

    .line 15
    move-result v0

    .line 16
    aget-wide v5, p0, v3

    .line 18
    cmp-long v2, v5, p3

    .line 20
    if-gtz v2, :cond_0

    .line 22
    aget-wide v4, p0, v4

    .line 24
    cmp-long p3, p3, v4

    .line 26
    if-gez p3, :cond_0

    .line 28
    aget-wide p3, p0, v0

    .line 30
    cmp-long p0, p3, p5

    .line 32
    if-gez p0, :cond_0

    .line 34
    const-wide/16 p3, 0x2

    .line 36
    add-long/2addr p1, p3

    .line 37
    cmp-long p0, p5, p1

    .line 39
    if-gtz p0, :cond_0

    .line 41
    return v1

    .line 42
    :cond_0
    return v3
.end method

.method private static c(Landroidx/media3/common/util/s0;III)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-lt v0, p2, :cond_0

    .line 9
    move v3, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v3, v1

    .line 12
    :goto_0
    const/4 v4, 0x0

    .line 13
    invoke-static {v3, v4}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 16
    :goto_1
    sub-int v3, v0, p2

    .line 18
    if-ge v3, p3, :cond_3

    .line 20
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 23
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 26
    move-result v3

    .line 27
    if-lez v3, :cond_1

    .line 29
    move v4, v2

    .line 30
    goto :goto_2

    .line 31
    :cond_1
    move v4, v1

    .line 32
    :goto_2
    const-string v5, "childAtomSize must be positive"

    .line 34
    invoke-static {v4, v5}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 37
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 40
    move-result v4

    .line 41
    if-ne v4, p1, :cond_2

    .line 43
    return v0

    .line 44
    :cond_2
    add-int/2addr v0, v3

    .line 45
    goto :goto_1

    .line 46
    :cond_3
    const/4 p0, -0x1

    .line 47
    return p0
.end method

.method private static d([BII)Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/16 v1, 0x40

    .line 4
    const/4 v2, 0x0

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v0, v2

    .line 10
    :goto_0
    invoke-static {v0}, Lcom/google/common/base/j0;->g0(Z)V

    .line 13
    new-instance v0, Ljava/util/ArrayList;

    .line 15
    const/16 v1, 0x10

    .line 17
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    :goto_1
    array-length v1, p0

    .line 21
    add-int/lit8 v1, v1, -0x3

    .line 23
    if-ge v2, v1, :cond_1

    .line 25
    aget-byte v1, p0, v2

    .line 27
    add-int/lit8 v3, v2, 0x1

    .line 29
    aget-byte v3, p0, v3

    .line 31
    add-int/lit8 v4, v2, 0x2

    .line 33
    aget-byte v4, p0, v4

    .line 35
    add-int/lit8 v5, v2, 0x3

    .line 37
    aget-byte v5, p0, v5

    .line 39
    invoke-static {v1, v3, v4, v5}, Lcom/google/common/primitives/l;->l(BBBB)I

    .line 42
    move-result v1

    .line 43
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b;->N(I)I

    .line 46
    move-result v1

    .line 47
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 50
    move-result-object v1

    .line 51
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 54
    move-result-object v1

    .line 55
    const-string v3, "%06x"

    .line 57
    invoke-static {v3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    move-result-object v1

    .line 61
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 64
    add-int/lit8 v2, v2, 0x4

    .line 66
    goto :goto_1

    .line 67
    :cond_1
    const-string p0, "size: "

    .line 69
    const-string v1, "x"

    .line 71
    const-string v2, "\npalette: "

    .line 73
    invoke-static {p0, p1, v1, p2, v2}, Landroidx/camera/camera2/internal/i1;->a(Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    move-result-object p0

    .line 77
    const-string p1, ", "

    .line 79
    invoke-static {p1}, Lcom/google/common/base/a0;->p(Ljava/lang/String;)Lcom/google/common/base/a0;

    .line 82
    move-result-object p1

    .line 83
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    .line 86
    move-result-object p2

    .line 87
    invoke-virtual {p1, p2}, Lcom/google/common/base/a0;->m(Ljava/util/Iterator;)Ljava/lang/String;

    .line 90
    move-result-object p1

    .line 91
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    const-string p1, "\n"

    .line 96
    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 99
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 102
    move-result-object p0

    .line 103
    return-object p0
.end method

.method private static e(I)Ljava/lang/String;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    shr-int/lit8 v0, p0, 0xa

    .line 3
    and-int/lit8 v0, v0, 0x1f

    .line 5
    add-int/lit8 v0, v0, 0x60

    .line 7
    int-to-char v0, v0

    .line 8
    shr-int/lit8 v1, p0, 0x5

    .line 10
    and-int/lit8 v1, v1, 0x1f

    .line 12
    add-int/lit8 v1, v1, 0x60

    .line 14
    int-to-char v1, v1

    .line 15
    and-int/lit8 p0, p0, 0x1f

    .line 17
    add-int/lit8 p0, p0, 0x60

    .line 19
    int-to-char p0, p0

    .line 20
    const/4 v2, 0x3

    .line 21
    new-array v3, v2, [C

    .line 23
    const/4 v4, 0x0

    .line 24
    aput-char v0, v3, v4

    .line 26
    const/4 v0, 0x1

    .line 27
    aput-char v1, v3, v0

    .line 29
    const/4 v1, 0x2

    .line 30
    aput-char p0, v3, v1

    .line 32
    :goto_0
    if-ge v4, v2, :cond_2

    .line 34
    aget-char p0, v3, v4

    .line 36
    const/16 v1, 0x61

    .line 38
    if-lt p0, v1, :cond_1

    .line 40
    const/16 v1, 0x7a

    .line 42
    if-le p0, v1, :cond_0

    .line 44
    goto :goto_1

    .line 45
    :cond_0
    add-int/2addr v4, v0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    :goto_1
    const/4 p0, 0x0

    .line 48
    return-object p0

    .line 49
    :cond_2
    new-instance p0, Ljava/lang/String;

    .line 51
    invoke-direct {p0, v3}, Ljava/lang/String;-><init>([C)V

    .line 54
    return-object p0
.end method

.method private static f(I)I
    .locals 1

    .prologue
    .line 1
    const v0, 0x736f756e

    .line 4
    if-ne p0, v0, :cond_0

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const v0, 0x76696465

    .line 11
    if-ne p0, v0, :cond_1

    .line 13
    const/4 p0, 0x2

    .line 14
    return p0

    .line 15
    :cond_1
    const v0, 0x74657874

    .line 18
    if-eq p0, v0, :cond_4

    .line 20
    const v0, 0x7362746c

    .line 23
    if-eq p0, v0, :cond_4

    .line 25
    const v0, 0x73756274

    .line 28
    if-eq p0, v0, :cond_4

    .line 30
    const v0, 0x636c6370

    .line 33
    if-eq p0, v0, :cond_4

    .line 35
    const v0, 0x73756270

    .line 38
    if-ne p0, v0, :cond_2

    .line 40
    goto :goto_0

    .line 41
    :cond_2
    const v0, 0x6d657461

    .line 44
    if-ne p0, v0, :cond_3

    .line 46
    const/4 p0, 0x5

    .line 47
    return p0

    .line 48
    :cond_3
    const/4 p0, -0x1

    .line 49
    return p0

    .line 50
    :cond_4
    :goto_0
    const/4 p0, 0x3

    .line 51
    return p0
.end method

.method public static g(Landroidx/media3/common/util/s0;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x4

    .line 6
    invoke-virtual {p0, v1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 9
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 12
    move-result v1

    .line 13
    const v2, 0x68646c72    # 4.3148E24f

    .line 16
    if-eq v1, v2, :cond_0

    .line 18
    add-int/lit8 v0, v0, 0x4

    .line 20
    :cond_0
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 23
    return-void
.end method

.method private static h(Landroidx/media3/common/util/s0;)Landroidx/media3/common/a0;
    .locals 11

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/a0$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/a0$b;-><init>()V

    .line 6
    new-instance v1, Landroidx/media3/common/util/r0;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 11
    move-result-object v2

    .line 12
    array-length v3, v2

    .line 13
    invoke-direct {v1, v2, v3}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 16
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 19
    move-result p0

    .line 20
    const/16 v2, 0x8

    .line 22
    mul-int/2addr p0, v2

    .line 23
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->q(I)V

    .line 26
    const/4 p0, 0x1

    .line 27
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->t(I)V

    .line 30
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 33
    move-result v3

    .line 34
    const/4 v4, 0x0

    .line 35
    move v5, v4

    .line 36
    :goto_0
    if-ge v5, v3, :cond_3

    .line 38
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->t(I)V

    .line 41
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 44
    move-result v6

    .line 45
    move v7, v4

    .line 46
    :goto_1
    if-ge v7, v6, :cond_2

    .line 48
    const/4 v8, 0x6

    .line 49
    invoke-virtual {v1, v8}, Landroidx/media3/common/util/r0;->s(I)V

    .line 52
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 55
    move-result v8

    .line 56
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->r()V

    .line 59
    const/16 v9, 0xb

    .line 61
    invoke-virtual {v1, v9}, Landroidx/media3/common/util/r0;->t(I)V

    .line 64
    const/4 v9, 0x4

    .line 65
    invoke-virtual {v1, v9}, Landroidx/media3/common/util/r0;->s(I)V

    .line 68
    invoke-virtual {v1, v9}, Landroidx/media3/common/util/r0;->h(I)I

    .line 71
    move-result v9

    .line 72
    add-int/2addr v9, v2

    .line 73
    invoke-virtual {v0, v9}, Landroidx/media3/common/a0$b;->g(I)Landroidx/media3/common/a0$b;

    .line 76
    invoke-virtual {v0, v9}, Landroidx/media3/common/a0$b;->b(I)Landroidx/media3/common/a0$b;

    .line 79
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->t(I)V

    .line 82
    if-eqz v8, :cond_1

    .line 84
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 87
    move-result v8

    .line 88
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 91
    move-result v9

    .line 92
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->t(I)V

    .line 95
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 98
    move-result v10

    .line 99
    invoke-static {v8}, Landroidx/media3/common/a0;->o(I)I

    .line 102
    move-result v8

    .line 103
    invoke-virtual {v0, v8}, Landroidx/media3/common/a0$b;->d(I)Landroidx/media3/common/a0$b;

    .line 106
    if-eqz v10, :cond_0

    .line 108
    move v8, p0

    .line 109
    goto :goto_2

    .line 110
    :cond_0
    const/4 v8, 0x2

    .line 111
    :goto_2
    invoke-virtual {v0, v8}, Landroidx/media3/common/a0$b;->c(I)Landroidx/media3/common/a0$b;

    .line 114
    invoke-static {v9}, Landroidx/media3/common/a0;->p(I)I

    .line 117
    move-result v8

    .line 118
    invoke-virtual {v0, v8}, Landroidx/media3/common/a0$b;->e(I)Landroidx/media3/common/a0$b;

    .line 121
    :cond_1
    add-int/lit8 v7, v7, 0x1

    .line 123
    goto :goto_1

    .line 124
    :cond_2
    add-int/lit8 v5, v5, 0x1

    .line 126
    goto :goto_0

    .line 127
    :cond_3
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 130
    move-result-object p0

    .line 131
    return-object p0
.end method

.method private static i(Landroidx/media3/common/util/s0;IIIILjava/lang/String;ZLandroidx/media3/common/DrmInitData;Landroidx/media3/extractor/mp4/b$h;I)V
    .locals 26
    .param p5    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p7    # Landroidx/media3/common/DrmInitData;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p7

    move-object/from16 v7, p8

    add-int/lit8 v8, v2, 0x10

    .line 1
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->j0(I)V

    const/4 v8, 0x6

    const/16 v9, 0x8

    if-eqz p6, :cond_0

    .line 2
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    move-result v11

    .line 3
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->l0(I)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0, v9}, Landroidx/media3/common/util/s0;->l0(I)V

    const/4 v11, 0x0

    :goto_0
    const/16 v14, 0x20

    const/4 v15, 0x4

    const/16 v17, 0x3

    const/4 v13, 0x2

    const/4 v10, 0x1

    const/16 v12, 0x10

    if-eqz v11, :cond_c

    if-ne v11, v10, :cond_1

    goto/16 :goto_4

    :cond_1
    if-ne v11, v13, :cond_4f

    .line 5
    invoke-virtual {v0, v12}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 6
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->z()D

    move-result-wide v19

    invoke-static/range {v19 .. v20}, Ljava/lang/Math;->round(D)J

    move-result-wide v10

    long-to-int v8, v10

    .line 7
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Y()I

    move-result v10

    .line 8
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 9
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Y()I

    move-result v11

    .line 10
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Y()I

    move-result v19

    and-int/lit8 v20, v19, 0x1

    if-eqz v20, :cond_2

    const/16 v20, 0x1

    goto :goto_1

    :cond_2
    const/16 v20, 0x0

    :goto_1
    and-int/lit8 v19, v19, 0x2

    if-eqz v19, :cond_3

    const/16 v19, 0x1

    goto :goto_2

    :cond_3
    const/16 v19, 0x0

    :goto_2
    if-nez v20, :cond_a

    if-ne v11, v9, :cond_4

    move/from16 v11, v17

    goto :goto_3

    :cond_4
    if-ne v11, v12, :cond_6

    if-eqz v19, :cond_5

    const/high16 v11, 0x10000000

    goto :goto_3

    :cond_5
    move v11, v13

    goto :goto_3

    :cond_6
    const/16 v12, 0x18

    if-ne v11, v12, :cond_8

    if-eqz v19, :cond_7

    const/high16 v11, 0x50000000

    goto :goto_3

    :cond_7
    const/16 v11, 0x15

    goto :goto_3

    :cond_8
    if-ne v11, v14, :cond_b

    if-eqz v19, :cond_9

    const/high16 v11, 0x60000000

    goto :goto_3

    :cond_9
    const/16 v11, 0x16

    goto :goto_3

    :cond_a
    if-nez v19, :cond_b

    if-ne v11, v14, :cond_b

    move v11, v15

    goto :goto_3

    :cond_b
    const/4 v11, -0x1

    .line 11
    :goto_3
    invoke-virtual {v0, v9}, Landroidx/media3/common/util/s0;->l0(I)V

    move v9, v10

    move/from16 v19, v13

    const/4 v10, 0x0

    goto :goto_5

    .line 12
    :cond_c
    :goto_4
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    move-result v9

    .line 13
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 14
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->V()I

    move-result v8

    .line 15
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    move-result v10

    sub-int/2addr v10, v15

    invoke-virtual {v0, v10}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 16
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    move-result v10

    move/from16 v19, v13

    const/4 v13, 0x1

    if-ne v11, v13, :cond_d

    .line 17
    invoke-virtual {v0, v12}, Landroidx/media3/common/util/s0;->l0(I)V

    :cond_d
    const/4 v11, -0x1

    :goto_5
    const v12, 0x73617762

    const v13, 0x73616d72

    const v14, 0x69616d66

    if-ne v1, v14, :cond_e

    const/4 v8, -0x1

    const/4 v9, -0x1

    goto :goto_7

    :cond_e
    if-ne v1, v13, :cond_f

    const/16 v8, 0x1f40

    :goto_6
    const/4 v9, 0x1

    goto :goto_7

    :cond_f
    if-ne v1, v12, :cond_10

    const/16 v8, 0x3e80

    goto :goto_6

    .line 18
    :cond_10
    :goto_7
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->g()I

    move-result v15

    const v14, 0x656e6361

    if-ne v1, v14, :cond_13

    .line 19
    invoke-static {v0, v2, v3}, Landroidx/media3/extractor/mp4/b;->z(Landroidx/media3/common/util/s0;II)Landroid/util/Pair;

    move-result-object v14

    if-eqz v14, :cond_12

    .line 20
    iget-object v1, v14, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-nez v6, :cond_11

    const/4 v6, 0x0

    goto :goto_8

    .line 21
    :cond_11
    iget-object v12, v14, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v12, Landroidx/media3/extractor/mp4/z;

    iget-object v12, v12, Landroidx/media3/extractor/mp4/z;->b:Ljava/lang/String;

    invoke-virtual {v6, v12}, Landroidx/media3/common/DrmInitData;->g(Ljava/lang/String;)Landroidx/media3/common/DrmInitData;

    move-result-object v6

    .line 22
    :goto_8
    iget-object v12, v7, Landroidx/media3/extractor/mp4/b$h;->a:[Landroidx/media3/extractor/mp4/z;

    iget-object v14, v14, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v14, Landroidx/media3/extractor/mp4/z;

    aput-object v14, v12, p9

    .line 23
    :cond_12
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/s0;->j0(I)V

    :cond_13
    const v12, 0x61632d33

    .line 24
    const-string v14, "audio/mhm1"

    const-string v24, "audio/raw"

    if-ne v1, v12, :cond_14

    .line 25
    const-string v12, "audio/ac3"

    :goto_9
    move-object/from16 v25, v12

    move v12, v11

    move-object/from16 v11, v25

    goto/16 :goto_e

    :cond_14
    const v12, 0x65632d33

    if-ne v1, v12, :cond_15

    .line 26
    const-string v12, "audio/eac3"

    goto :goto_9

    :cond_15
    const v12, 0x61632d34

    if-ne v1, v12, :cond_16

    .line 27
    const-string v12, "audio/ac4"

    goto :goto_9

    :cond_16
    const v12, 0x64747363

    if-ne v1, v12, :cond_17

    .line 28
    const-string v12, "audio/vnd.dts"

    goto :goto_9

    :cond_17
    const v12, 0x64747368

    if-eq v1, v12, :cond_2c

    const v12, 0x6474736c

    if-ne v1, v12, :cond_18

    goto/16 :goto_d

    :cond_18
    const v12, 0x64747365

    if-ne v1, v12, :cond_19

    .line 29
    const-string v12, "audio/vnd.dts.hd;profile=lbr"

    goto :goto_9

    :cond_19
    const v12, 0x64747378

    if-ne v1, v12, :cond_1a

    .line 30
    const-string v12, "audio/vnd.dts.uhd;profile=p2"

    goto :goto_9

    :cond_1a
    if-ne v1, v13, :cond_1b

    .line 31
    const-string v12, "audio/3gpp"

    goto :goto_9

    :cond_1b
    const v12, 0x73617762

    if-ne v1, v12, :cond_1c

    .line 32
    const-string v12, "audio/amr-wb"

    goto :goto_9

    :cond_1c
    const v12, 0x736f7774

    if-ne v1, v12, :cond_1d

    :goto_a
    move/from16 v12, v19

    :goto_b
    move-object/from16 v11, v24

    goto/16 :goto_e

    :cond_1d
    const v12, 0x74776f73

    if-ne v1, v12, :cond_1e

    move-object/from16 v11, v24

    const/high16 v12, 0x10000000

    goto/16 :goto_e

    :cond_1e
    const v12, 0x6c70636d

    if-ne v1, v12, :cond_20

    const/4 v12, -0x1

    if-ne v11, v12, :cond_1f

    goto :goto_a

    :cond_1f
    move v12, v11

    goto :goto_b

    :cond_20
    const v12, 0x2e6d7032

    if-eq v1, v12, :cond_2b

    const v12, 0x2e6d7033

    if-ne v1, v12, :cond_21

    goto :goto_c

    :cond_21
    const v12, 0x6d686131

    if-ne v1, v12, :cond_22

    .line 33
    const-string v12, "audio/mha1"

    goto :goto_9

    :cond_22
    const v12, 0x6d686d31

    if-ne v1, v12, :cond_23

    move v12, v11

    move-object v11, v14

    goto :goto_e

    :cond_23
    const v12, 0x616c6163

    if-ne v1, v12, :cond_24

    .line 34
    const-string v12, "audio/alac"

    goto/16 :goto_9

    :cond_24
    const v12, 0x616c6177

    if-ne v1, v12, :cond_25

    .line 35
    const-string v12, "audio/g711-alaw"

    goto/16 :goto_9

    :cond_25
    const v12, 0x756c6177

    if-ne v1, v12, :cond_26

    .line 36
    const-string v12, "audio/g711-mlaw"

    goto/16 :goto_9

    :cond_26
    const v12, 0x4f707573

    if-ne v1, v12, :cond_27

    .line 37
    const-string v12, "audio/opus"

    goto/16 :goto_9

    :cond_27
    const v12, 0x664c6143

    if-ne v1, v12, :cond_28

    .line 38
    const-string v12, "audio/flac"

    goto/16 :goto_9

    :cond_28
    const v12, 0x6d6c7061

    if-ne v1, v12, :cond_29

    .line 39
    const-string v12, "audio/true-hd"

    goto/16 :goto_9

    :cond_29
    const v12, 0x69616d66

    if-ne v1, v12, :cond_2a

    .line 40
    const-string v12, "audio/iamf"

    goto/16 :goto_9

    :cond_2a
    move v12, v11

    const/4 v11, 0x0

    goto :goto_e

    .line 41
    :cond_2b
    :goto_c
    const-string v12, "audio/mpeg"

    goto/16 :goto_9

    .line 42
    :cond_2c
    :goto_d
    const-string v12, "audio/vnd.dts.hd"

    goto/16 :goto_9

    :goto_e
    move/from16 v23, v12

    const/4 v2, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/16 v22, 0x0

    :goto_f
    sub-int v12, v15, p2

    if-ge v12, v3, :cond_4c

    .line 43
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 44
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    move-result v12

    if-lez v12, :cond_2d

    const/4 v3, 0x1

    :goto_10
    move-object/from16 p7, v13

    goto :goto_11

    :cond_2d
    const/4 v3, 0x0

    goto :goto_10

    .line 45
    :goto_11
    const-string v13, "childAtomSize must be positive"

    invoke-static {v3, v13}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 46
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    move-result v3

    const v13, 0x6d686143

    if-ne v3, v13, :cond_31

    add-int/lit8 v3, v15, 0x8

    .line 47
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    const/4 v13, 0x1

    .line 48
    invoke-virtual {v0, v13}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 49
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v3

    .line 50
    invoke-virtual {v0, v13}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 51
    invoke-static {v11, v14}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_2e

    .line 52
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v13, "mhm1.%02X"

    invoke-static {v13, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    :goto_12
    move-object v13, v3

    goto :goto_13

    .line 53
    :cond_2e
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v13, "mha1.%02X"

    invoke-static {v13, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    goto :goto_12

    .line 54
    :goto_13
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->c0()I

    move-result v3

    move-object/from16 p7, v13

    .line 55
    new-array v13, v3, [B

    move-object/from16 p9, v14

    const/4 v14, 0x0

    .line 56
    invoke-virtual {v0, v13, v14, v3}, Landroidx/media3/common/util/s0;->w([BII)V

    if-nez v2, :cond_2f

    .line 57
    invoke-static {v13}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v2

    goto :goto_14

    .line 58
    :cond_2f
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    invoke-static {v13, v2}, Lcom/google/common/collect/k6;->M(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v2

    :cond_30
    :goto_14
    move-object/from16 v3, p7

    :goto_15
    const/4 v13, -0x1

    const/16 v14, 0x20

    const/16 v18, 0x0

    :goto_16
    const v20, 0x616c6163

    const/16 v21, 0x1

    goto/16 :goto_22

    :cond_31
    move-object/from16 p9, v14

    const v13, 0x6d686150

    if-ne v3, v13, :cond_33

    add-int/lit8 v3, v15, 0x8

    .line 59
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 60
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v3

    if-lez v3, :cond_30

    .line 61
    new-array v13, v3, [B

    const/4 v14, 0x0

    .line 62
    invoke-virtual {v0, v13, v14, v3}, Landroidx/media3/common/util/s0;->w([BII)V

    if-nez v2, :cond_32

    .line 63
    invoke-static {v13}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v2

    goto :goto_14

    .line 64
    :cond_32
    invoke-interface {v2, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    invoke-static {v2, v13}, Lcom/google/common/collect/k6;->M(Ljava/lang/Object;Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v2

    goto :goto_14

    :cond_33
    const v13, 0x65736473

    if-eq v3, v13, :cond_34

    if-eqz p6, :cond_35

    const v14, 0x77617665

    if-ne v3, v14, :cond_35

    :cond_34
    const/16 v14, 0x20

    const/16 v18, 0x0

    const v20, 0x616c6163

    const/16 v21, 0x1

    goto/16 :goto_1e

    :cond_35
    const v13, 0x62747274

    if-ne v3, v13, :cond_36

    .line 65
    invoke-static {v0, v15}, Landroidx/media3/extractor/mp4/b;->k(Landroidx/media3/common/util/s0;I)Landroidx/media3/extractor/mp4/b$a;

    move-result-object v22

    goto :goto_14

    :cond_36
    const v13, 0x64616333

    if-ne v3, v13, :cond_38

    add-int/lit8 v3, v15, 0x8

    .line 66
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 67
    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3, v5, v6}, Landroidx/media3/extractor/b;->d(Landroidx/media3/common/util/s0;Ljava/lang/String;Ljava/lang/String;Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0;

    move-result-object v3

    iput-object v3, v7, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    :cond_37
    :goto_17
    const/16 v14, 0x20

    const/16 v21, 0x1

    goto/16 :goto_1d

    :cond_38
    const v13, 0x64656333

    if-ne v3, v13, :cond_39

    add-int/lit8 v3, v15, 0x8

    .line 68
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 69
    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3, v5, v6}, Landroidx/media3/extractor/b;->h(Landroidx/media3/common/util/s0;Ljava/lang/String;Ljava/lang/String;Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0;

    move-result-object v3

    iput-object v3, v7, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    goto :goto_17

    :cond_39
    const v13, 0x64616334

    if-ne v3, v13, :cond_3a

    add-int/lit8 v3, v15, 0x8

    .line 70
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 71
    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3, v5, v6}, Landroidx/media3/extractor/c;->e(Landroidx/media3/common/util/s0;Ljava/lang/String;Ljava/lang/String;Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0;

    move-result-object v3

    iput-object v3, v7, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    goto :goto_17

    :cond_3a
    const v13, 0x646d6c70

    if-ne v3, v13, :cond_3c

    if-lez v10, :cond_3b

    move-object/from16 v3, p7

    move v8, v10

    move/from16 v9, v19

    goto/16 :goto_15

    .line 72
    :cond_3b
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid sample rate for Dolby TrueHD MLP stream: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v14, 0x0

    invoke-static {v0, v14}, Landroidx/media3/common/ParserException;->a(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_3c
    const/4 v14, 0x0

    const v13, 0x64647473

    if-eq v3, v13, :cond_3d

    const v13, 0x75647473

    if-ne v3, v13, :cond_3e

    :cond_3d
    const/16 v14, 0x20

    const/16 v21, 0x1

    goto/16 :goto_1c

    :cond_3e
    const v13, 0x644f7073

    if-ne v3, v13, :cond_3f

    add-int/lit8 v2, v12, -0x8

    .line 73
    sget-object v3, Landroidx/media3/extractor/mp4/b;->q:[B

    array-length v13, v3

    add-int/2addr v13, v2

    invoke-static {v3, v13}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v13

    add-int/lit8 v14, v15, 0x8

    .line 74
    invoke-virtual {v0, v14}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 75
    array-length v3, v3

    invoke-virtual {v0, v13, v3, v2}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 76
    invoke-static {v13}, Landroidx/media3/container/j;->a([B)Ljava/util/List;

    move-result-object v2

    goto/16 :goto_14

    :cond_3f
    const v13, 0x64664c61

    if-ne v3, v13, :cond_40

    add-int/lit8 v2, v12, -0xc

    add-int/lit8 v3, v12, -0x8

    .line 77
    new-array v3, v3, [B

    const/16 v13, 0x66

    const/16 v18, 0x0

    .line 78
    aput-byte v13, v3, v18

    const/16 v13, 0x4c

    const/16 v21, 0x1

    .line 79
    aput-byte v13, v3, v21

    const/16 v13, 0x61

    .line 80
    aput-byte v13, v3, v19

    const/16 v13, 0x43

    .line 81
    aput-byte v13, v3, v17

    add-int/lit8 v13, v15, 0xc

    .line 82
    invoke-virtual {v0, v13}, Landroidx/media3/common/util/s0;->j0(I)V

    const/4 v14, 0x4

    .line 83
    invoke-virtual {v0, v3, v14, v2}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 84
    invoke-static {v3}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v2

    goto/16 :goto_14

    :cond_40
    const v13, 0x616c6163

    const/4 v14, 0x4

    if-ne v3, v13, :cond_42

    add-int/lit8 v2, v12, -0xc

    .line 85
    new-array v3, v2, [B

    add-int/lit8 v8, v15, 0xc

    .line 86
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/s0;->j0(I)V

    const/4 v8, 0x0

    .line 87
    invoke-virtual {v0, v3, v8, v2}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 88
    invoke-static {v3}, Landroidx/media3/common/util/m;->N([B)[I

    move-result-object v2

    .line 89
    aget v9, v2, v8

    const/16 v21, 0x1

    .line 90
    aget v8, v2, v21

    .line 91
    aget v2, v2, v19

    .line 92
    invoke-static {v2}, Landroidx/media3/common/util/r1;->H0(I)I

    move-result v2

    .line 93
    invoke-static {v3}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v3

    move v14, v9

    move v9, v8

    move v8, v14

    move/from16 v23, v2

    move-object v2, v3

    move/from16 v20, v13

    const/4 v13, -0x1

    const/16 v14, 0x20

    const/16 v18, 0x0

    const/16 v21, 0x1

    :cond_41
    :goto_18
    move-object/from16 v3, p7

    goto/16 :goto_22

    :cond_42
    const v13, 0x69616362

    if-ne v3, v13, :cond_43

    add-int/lit8 v2, v15, 0x9

    .line 94
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 95
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->Z()I

    move-result v2

    .line 96
    new-array v3, v2, [B

    const/4 v13, 0x0

    .line 97
    invoke-virtual {v0, v3, v13, v2}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 98
    invoke-static {v3}, Landroidx/media3/common/util/m;->m([B)Ljava/lang/String;

    move-result-object v2

    .line 99
    invoke-static {v3}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v3

    move-object v14, v3

    move-object v3, v2

    move-object v2, v14

    move/from16 v18, v13

    const/4 v13, -0x1

    const/16 v14, 0x20

    goto/16 :goto_16

    :cond_43
    const v13, 0x70636d43

    if-ne v3, v13, :cond_37

    add-int/lit8 v3, v15, 0xc

    .line 100
    invoke-virtual {v0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 101
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v3

    const/16 v21, 0x1

    and-int/lit8 v3, v3, 0x1

    if-eqz v3, :cond_44

    .line 102
    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    goto :goto_19

    :cond_44
    sget-object v3, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    .line 103
    :goto_19
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->U()I

    move-result v13

    const v14, 0x6970636d

    if-ne v1, v14, :cond_45

    .line 104
    invoke-static {v13, v3}, Landroidx/media3/common/util/r1;->I0(ILjava/nio/ByteOrder;)I

    move-result v3

    const/4 v13, -0x1

    const/16 v14, 0x20

    goto :goto_1b

    :cond_45
    const v14, 0x6670636d

    if-ne v1, v14, :cond_46

    const/16 v14, 0x20

    if-ne v13, v14, :cond_47

    .line 105
    sget-object v13, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    .line 106
    invoke-virtual {v3, v13}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_47

    const/4 v3, 0x4

    :goto_1a
    const/4 v13, -0x1

    goto :goto_1b

    :cond_46
    const/16 v14, 0x20

    :cond_47
    move/from16 v3, v23

    goto :goto_1a

    :goto_1b
    move/from16 v23, v3

    if-eq v3, v13, :cond_48

    move-object/from16 v11, v24

    :cond_48
    const/16 v18, 0x0

    const v20, 0x616c6163

    goto :goto_18

    .line 107
    :goto_1c
    new-instance v3, Landroidx/media3/common/m0$b;

    invoke-direct {v3}, Landroidx/media3/common/m0$b;-><init>()V

    .line 108
    invoke-virtual {v3, v4}, Landroidx/media3/common/m0$b;->j0(I)Landroidx/media3/common/m0$b;

    .line 109
    invoke-virtual {v3, v11}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 110
    invoke-virtual {v3, v9}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 111
    invoke-virtual {v3, v8}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 112
    invoke-virtual {v3, v6}, Landroidx/media3/common/m0$b;->d0(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0$b;

    .line 113
    invoke-virtual {v3, v5}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 114
    invoke-virtual {v3}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    move-result-object v3

    iput-object v3, v7, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    :goto_1d
    move-object/from16 v3, p7

    const/4 v13, -0x1

    const/16 v18, 0x0

    const v20, 0x616c6163

    goto :goto_22

    :goto_1e
    if-ne v3, v13, :cond_49

    move v3, v15

    :goto_1f
    const/4 v13, -0x1

    goto :goto_20

    .line 115
    :cond_49
    invoke-static {v0, v13, v15, v12}, Landroidx/media3/extractor/mp4/b;->c(Landroidx/media3/common/util/s0;III)I

    move-result v3

    goto :goto_1f

    :goto_20
    if-eq v3, v13, :cond_41

    .line 116
    invoke-static {v0, v3}, Landroidx/media3/extractor/mp4/b;->n(Landroidx/media3/common/util/s0;I)Landroidx/media3/extractor/mp4/b$c;

    move-result-object v16

    .line 117
    invoke-static/range {v16 .. v16}, Landroidx/media3/extractor/mp4/b$c;->a(Landroidx/media3/extractor/mp4/b$c;)Ljava/lang/String;

    move-result-object v11

    .line 118
    invoke-static/range {v16 .. v16}, Landroidx/media3/extractor/mp4/b$c;->d(Landroidx/media3/extractor/mp4/b$c;)[B

    move-result-object v3

    if-eqz v3, :cond_41

    .line 119
    const-string v2, "audio/vorbis"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4a

    .line 120
    invoke-static {v3}, Landroidx/media3/extractor/d1;->e([B)Lcom/google/common/collect/k6;

    move-result-object v2

    goto/16 :goto_18

    .line 121
    :cond_4a
    const-string v2, "audio/mp4a-latm"

    invoke-virtual {v2, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4b

    .line 122
    invoke-static {v3}, Landroidx/media3/extractor/a;->f([B)Landroidx/media3/extractor/a$c;

    move-result-object v2

    .line 123
    iget v8, v2, Landroidx/media3/extractor/a$c;->a:I

    .line 124
    iget v9, v2, Landroidx/media3/extractor/a$c;->b:I

    .line 125
    iget-object v2, v2, Landroidx/media3/extractor/a$c;->c:Ljava/lang/String;

    goto :goto_21

    :cond_4b
    move-object/from16 v2, p7

    .line 126
    :goto_21
    invoke-static {v3}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object v3

    move-object/from16 v25, v3

    move-object v3, v2

    move-object/from16 v2, v25

    :goto_22
    add-int/2addr v15, v12

    move-object/from16 v14, p9

    move-object v13, v3

    move/from16 v3, p3

    goto/16 :goto_f

    :cond_4c
    move-object/from16 p7, v13

    .line 127
    iget-object v0, v7, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    if-nez v0, :cond_4f

    if-eqz v11, :cond_4f

    .line 128
    new-instance v0, Landroidx/media3/common/m0$b;

    invoke-direct {v0}, Landroidx/media3/common/m0$b;-><init>()V

    .line 129
    invoke-virtual {v0, v4}, Landroidx/media3/common/m0$b;->j0(I)Landroidx/media3/common/m0$b;

    .line 130
    invoke-virtual {v0, v11}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    move-object/from16 v3, p7

    .line 131
    invoke-virtual {v0, v3}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 132
    invoke-virtual {v0, v9}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 133
    invoke-virtual {v0, v8}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    move/from16 v12, v23

    .line 134
    invoke-virtual {v0, v12}, Landroidx/media3/common/m0$b;->t0(I)Landroidx/media3/common/m0$b;

    .line 135
    invoke-virtual {v0, v2}, Landroidx/media3/common/m0$b;->l0(Ljava/util/List;)Landroidx/media3/common/m0$b;

    .line 136
    invoke-virtual {v0, v6}, Landroidx/media3/common/m0$b;->d0(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0$b;

    .line 137
    invoke-virtual {v0, v5}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    if-eqz v16, :cond_4d

    .line 138
    invoke-static/range {v16 .. v16}, Landroidx/media3/extractor/mp4/b$c;->c(Landroidx/media3/extractor/mp4/b$c;)J

    move-result-wide v1

    invoke-static {v1, v2}, Lcom/google/common/primitives/l;->A(J)I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 139
    invoke-static/range {v16 .. v16}, Landroidx/media3/extractor/mp4/b$c;->b(Landroidx/media3/extractor/mp4/b$c;)J

    move-result-wide v1

    invoke-static {v1, v2}, Lcom/google/common/primitives/l;->A(J)I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->u0(I)Landroidx/media3/common/m0$b;

    goto :goto_23

    :cond_4d
    if-eqz v22, :cond_4e

    .line 140
    invoke-static/range {v22 .. v22}, Landroidx/media3/extractor/mp4/b$a;->b(Landroidx/media3/extractor/mp4/b$a;)J

    move-result-wide v1

    invoke-static {v1, v2}, Lcom/google/common/primitives/l;->A(J)I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->T(I)Landroidx/media3/common/m0$b;

    .line 141
    invoke-static/range {v22 .. v22}, Landroidx/media3/extractor/mp4/b$a;->a(Landroidx/media3/extractor/mp4/b$a;)J

    move-result-wide v1

    invoke-static {v1, v2}, Lcom/google/common/primitives/l;->A(J)I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/common/m0$b;->u0(I)Landroidx/media3/common/m0$b;

    .line 142
    :cond_4e
    :goto_23
    invoke-virtual {v0}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    move-result-object v0

    iput-object v0, v7, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    :cond_4f
    return-void
.end method

.method private static j(Landroidx/media3/common/util/s0;)Landroidx/media3/common/a0;
    .locals 15

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/a0$b;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/a0$b;-><init>()V

    .line 6
    new-instance v1, Landroidx/media3/common/util/r0;

    .line 8
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 11
    move-result-object v2

    .line 12
    array-length v3, v2

    .line 13
    invoke-direct {v1, v2, v3}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 16
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 19
    move-result p0

    .line 20
    const/16 v2, 0x8

    .line 22
    mul-int/2addr p0, v2

    .line 23
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->q(I)V

    .line 26
    const/4 p0, 0x1

    .line 27
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->t(I)V

    .line 30
    const/4 v3, 0x3

    .line 31
    invoke-virtual {v1, v3}, Landroidx/media3/common/util/r0;->h(I)I

    .line 34
    move-result v4

    .line 35
    const/4 v5, 0x6

    .line 36
    invoke-virtual {v1, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 39
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 42
    move-result v5

    .line 43
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 46
    move-result v6

    .line 47
    const/16 v7, 0xc

    .line 49
    const/16 v8, 0xa

    .line 51
    const/4 v9, 0x2

    .line 52
    if-ne v4, v9, :cond_2

    .line 54
    if-eqz v5, :cond_2

    .line 56
    if-eqz v6, :cond_0

    .line 58
    move v4, v7

    .line 59
    goto :goto_0

    .line 60
    :cond_0
    move v4, v8

    .line 61
    :goto_0
    invoke-virtual {v0, v4}, Landroidx/media3/common/a0$b;->g(I)Landroidx/media3/common/a0$b;

    .line 64
    if-eqz v6, :cond_1

    .line 66
    move v8, v7

    .line 67
    :cond_1
    invoke-virtual {v0, v8}, Landroidx/media3/common/a0$b;->b(I)Landroidx/media3/common/a0$b;

    .line 70
    goto :goto_3

    .line 71
    :cond_2
    if-gt v4, v9, :cond_5

    .line 73
    if-eqz v5, :cond_3

    .line 75
    move v4, v8

    .line 76
    goto :goto_1

    .line 77
    :cond_3
    move v4, v2

    .line 78
    :goto_1
    invoke-virtual {v0, v4}, Landroidx/media3/common/a0$b;->g(I)Landroidx/media3/common/a0$b;

    .line 81
    if-eqz v5, :cond_4

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    move v8, v2

    .line 85
    :goto_2
    invoke-virtual {v0, v8}, Landroidx/media3/common/a0$b;->b(I)Landroidx/media3/common/a0$b;

    .line 88
    :cond_5
    :goto_3
    const/16 v4, 0xd

    .line 90
    invoke-virtual {v1, v4}, Landroidx/media3/common/util/r0;->s(I)V

    .line 93
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->r()V

    .line 96
    const/4 v5, 0x4

    .line 97
    invoke-virtual {v1, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 100
    move-result v6

    .line 101
    const-string v8, "BoxParsers"

    .line 103
    if-eq v6, p0, :cond_6

    .line 105
    new-instance p0, Ljava/lang/StringBuilder;

    .line 107
    const-string v1, "Unsupported obu_type: "

    .line 109
    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 112
    invoke-virtual {p0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 115
    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 118
    move-result-object p0

    .line 119
    invoke-static {v8, p0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 125
    move-result-object p0

    .line 126
    return-object p0

    .line 127
    :cond_6
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 130
    move-result v6

    .line 131
    if-eqz v6, :cond_7

    .line 133
    const-string p0, "Unsupported obu_extension_flag"

    .line 135
    invoke-static {v8, p0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 138
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 141
    move-result-object p0

    .line 142
    return-object p0

    .line 143
    :cond_7
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 146
    move-result v6

    .line 147
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->r()V

    .line 150
    if-eqz v6, :cond_8

    .line 152
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 155
    move-result v6

    .line 156
    const/16 v10, 0x7f

    .line 158
    if-le v6, v10, :cond_8

    .line 160
    const-string p0, "Excessive obu_size"

    .line 162
    invoke-static {v8, p0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 168
    move-result-object p0

    .line 169
    return-object p0

    .line 170
    :cond_8
    invoke-virtual {v1, v3}, Landroidx/media3/common/util/r0;->h(I)I

    .line 173
    move-result v6

    .line 174
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->r()V

    .line 177
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 180
    move-result v10

    .line 181
    if-eqz v10, :cond_9

    .line 183
    const-string p0, "Unsupported reduced_still_picture_header"

    .line 185
    invoke-static {v8, p0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 188
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 191
    move-result-object p0

    .line 192
    return-object p0

    .line 193
    :cond_9
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 196
    move-result v10

    .line 197
    if-eqz v10, :cond_a

    .line 199
    const-string p0, "Unsupported timing_info_present_flag"

    .line 201
    invoke-static {v8, p0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 204
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 207
    move-result-object p0

    .line 208
    return-object p0

    .line 209
    :cond_a
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 212
    move-result v10

    .line 213
    if-eqz v10, :cond_b

    .line 215
    const-string p0, "Unsupported initial_display_delay_present_flag"

    .line 217
    invoke-static {v8, p0}, Landroidx/media3/common/util/c0;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 220
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 223
    move-result-object p0

    .line 224
    return-object p0

    .line 225
    :cond_b
    const/4 v8, 0x5

    .line 226
    invoke-virtual {v1, v8}, Landroidx/media3/common/util/r0;->h(I)I

    .line 229
    move-result v10

    .line 230
    const/4 v11, 0x0

    .line 231
    move v12, v11

    .line 232
    :goto_4
    const/4 v13, 0x7

    .line 233
    if-gt v12, v10, :cond_d

    .line 235
    invoke-virtual {v1, v7}, Landroidx/media3/common/util/r0;->s(I)V

    .line 238
    invoke-virtual {v1, v8}, Landroidx/media3/common/util/r0;->h(I)I

    .line 241
    move-result v14

    .line 242
    if-le v14, v13, :cond_c

    .line 244
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->r()V

    .line 247
    :cond_c
    add-int/lit8 v12, v12, 0x1

    .line 249
    goto :goto_4

    .line 250
    :cond_d
    invoke-virtual {v1, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 253
    move-result v7

    .line 254
    invoke-virtual {v1, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 257
    move-result v5

    .line 258
    add-int/2addr v7, p0

    .line 259
    invoke-virtual {v1, v7}, Landroidx/media3/common/util/r0;->s(I)V

    .line 262
    add-int/2addr v5, p0

    .line 263
    invoke-virtual {v1, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 266
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 269
    move-result v5

    .line 270
    if-eqz v5, :cond_e

    .line 272
    invoke-virtual {v1, v13}, Landroidx/media3/common/util/r0;->s(I)V

    .line 275
    :cond_e
    invoke-virtual {v1, v13}, Landroidx/media3/common/util/r0;->s(I)V

    .line 278
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 281
    move-result v5

    .line 282
    if-eqz v5, :cond_f

    .line 284
    invoke-virtual {v1, v9}, Landroidx/media3/common/util/r0;->s(I)V

    .line 287
    :cond_f
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 290
    move-result v7

    .line 291
    if-eqz v7, :cond_10

    .line 293
    move v7, v9

    .line 294
    goto :goto_5

    .line 295
    :cond_10
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 298
    move-result v7

    .line 299
    :goto_5
    if-lez v7, :cond_11

    .line 301
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 304
    move-result v7

    .line 305
    if-nez v7, :cond_11

    .line 307
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 310
    :cond_11
    if-eqz v5, :cond_12

    .line 312
    invoke-virtual {v1, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 315
    :cond_12
    invoke-virtual {v1, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 318
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 321
    move-result v3

    .line 322
    if-ne v6, v9, :cond_13

    .line 324
    if-eqz v3, :cond_13

    .line 326
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->r()V

    .line 329
    :cond_13
    if-eq v6, p0, :cond_14

    .line 331
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 334
    move-result v3

    .line 335
    if-eqz v3, :cond_14

    .line 337
    move v11, p0

    .line 338
    :cond_14
    invoke-virtual {v1}, Landroidx/media3/common/util/r0;->g()Z

    .line 341
    move-result v3

    .line 342
    if-eqz v3, :cond_17

    .line 344
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 347
    move-result v3

    .line 348
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 351
    move-result v5

    .line 352
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 355
    move-result v2

    .line 356
    if-nez v11, :cond_15

    .line 358
    if-ne v3, p0, :cond_15

    .line 360
    if-ne v5, v4, :cond_15

    .line 362
    if-nez v2, :cond_15

    .line 364
    move v1, p0

    .line 365
    goto :goto_6

    .line 366
    :cond_15
    invoke-virtual {v1, p0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 369
    move-result v1

    .line 370
    :goto_6
    invoke-static {v3}, Landroidx/media3/common/a0;->o(I)I

    .line 373
    move-result v2

    .line 374
    invoke-virtual {v0, v2}, Landroidx/media3/common/a0$b;->d(I)Landroidx/media3/common/a0$b;

    .line 377
    if-ne v1, p0, :cond_16

    .line 379
    goto :goto_7

    .line 380
    :cond_16
    move p0, v9

    .line 381
    :goto_7
    invoke-virtual {v0, p0}, Landroidx/media3/common/a0$b;->c(I)Landroidx/media3/common/a0$b;

    .line 384
    invoke-static {v5}, Landroidx/media3/common/a0;->p(I)I

    .line 387
    move-result p0

    .line 388
    invoke-virtual {v0, p0}, Landroidx/media3/common/a0$b;->e(I)Landroidx/media3/common/a0$b;

    .line 391
    :cond_17
    invoke-virtual {v0}, Landroidx/media3/common/a0$b;->a()Landroidx/media3/common/a0;

    .line 394
    move-result-object p0

    .line 395
    return-object p0
.end method

.method private static k(Landroidx/media3/common/util/s0;I)Landroidx/media3/extractor/mp4/b$a;
    .locals 3

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x8

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    const/4 p1, 0x4

    .line 7
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 10
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 13
    move-result-wide v0

    .line 14
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 17
    move-result-wide p0

    .line 18
    new-instance v2, Landroidx/media3/extractor/mp4/b$a;

    .line 20
    invoke-direct {v2, p0, p1, v0, v1}, Landroidx/media3/extractor/mp4/b$a;-><init>(JJ)V

    .line 23
    return-object v2
.end method

.method static l(Landroidx/media3/common/util/s0;II)Landroid/util/Pair;
    .locals 11
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            "II)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Landroidx/media3/extractor/mp4/z;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x8

    .line 3
    const/4 v1, -0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const/4 v3, 0x0

    .line 6
    move v5, v1

    .line 7
    move v7, v2

    .line 8
    move-object v4, v3

    .line 9
    move-object v6, v4

    .line 10
    :goto_0
    sub-int v8, v0, p1

    .line 12
    if-ge v8, p2, :cond_3

    .line 14
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 17
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 20
    move-result v8

    .line 21
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 24
    move-result v9

    .line 25
    const v10, 0x66726d61

    .line 28
    if-ne v9, v10, :cond_0

    .line 30
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 33
    move-result v6

    .line 34
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object v6

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    const v10, 0x7363686d

    .line 42
    if-ne v9, v10, :cond_1

    .line 44
    const/4 v4, 0x4

    .line 45
    invoke-virtual {p0, v4}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 48
    sget-object v9, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 50
    invoke-virtual {p0, v4, v9}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 53
    move-result-object v4

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    const v10, 0x73636869

    .line 58
    if-ne v9, v10, :cond_2

    .line 60
    move v5, v0

    .line 61
    move v7, v8

    .line 62
    :cond_2
    :goto_1
    add-int/2addr v0, v8

    .line 63
    goto :goto_0

    .line 64
    :cond_3
    const-string p1, "cenc"

    .line 66
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 69
    move-result p1

    .line 70
    if-nez p1, :cond_5

    .line 72
    const-string p1, "cbc1"

    .line 74
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 77
    move-result p1

    .line 78
    if-nez p1, :cond_5

    .line 80
    const-string p1, "cens"

    .line 82
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 85
    move-result p1

    .line 86
    if-nez p1, :cond_5

    .line 88
    const-string p1, "cbcs"

    .line 90
    invoke-virtual {p1, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 93
    move-result p1

    .line 94
    if-eqz p1, :cond_4

    .line 96
    goto :goto_2

    .line 97
    :cond_4
    return-object v3

    .line 98
    :cond_5
    :goto_2
    const/4 p1, 0x1

    .line 99
    if-eqz v6, :cond_6

    .line 101
    move p2, p1

    .line 102
    goto :goto_3

    .line 103
    :cond_6
    move p2, v2

    .line 104
    :goto_3
    const-string v0, "frma atom is mandatory"

    .line 106
    invoke-static {p2, v0}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 109
    if-eq v5, v1, :cond_7

    .line 111
    move p2, p1

    .line 112
    goto :goto_4

    .line 113
    :cond_7
    move p2, v2

    .line 114
    :goto_4
    const-string v0, "schi atom is mandatory"

    .line 116
    invoke-static {p2, v0}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 119
    invoke-static {p0, v5, v7, v4}, Landroidx/media3/extractor/mp4/b;->A(Landroidx/media3/common/util/s0;IILjava/lang/String;)Landroidx/media3/extractor/mp4/z;

    .line 122
    move-result-object p0

    .line 123
    if-eqz p0, :cond_8

    .line 125
    move v2, p1

    .line 126
    :cond_8
    const-string p1, "tenc atom is mandatory"

    .line 128
    invoke-static {v2, p1}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 131
    invoke-static {v6, p0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 134
    move-result-object p0

    .line 135
    return-object p0
.end method

.method private static m(Landroidx/media3/container/d$b;)Landroid/util/Pair;
    .locals 8
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/container/d$b;",
            ")",
            "Landroid/util/Pair<",
            "[J[J>;"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x656c7374

    .line 4
    invoke-virtual {p0, v0}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 7
    move-result-object p0

    .line 8
    if-nez p0, :cond_0

    .line 10
    const/4 p0, 0x0

    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 14
    const/16 v0, 0x8

    .line 16
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 19
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 22
    move-result v0

    .line 23
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 26
    move-result v0

    .line 27
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->Y()I

    .line 30
    move-result v1

    .line 31
    new-array v2, v1, [J

    .line 33
    new-array v3, v1, [J

    .line 35
    const/4 v4, 0x0

    .line 36
    :goto_0
    if-ge v4, v1, :cond_4

    .line 38
    const/4 v5, 0x1

    .line 39
    if-ne v0, v5, :cond_1

    .line 41
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->b0()J

    .line 44
    move-result-wide v6

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 49
    move-result-wide v6

    .line 50
    :goto_1
    aput-wide v6, v2, v4

    .line 52
    if-ne v0, v5, :cond_2

    .line 54
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->N()J

    .line 57
    move-result-wide v6

    .line 58
    goto :goto_2

    .line 59
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 62
    move-result v6

    .line 63
    int-to-long v6, v6

    .line 64
    :goto_2
    aput-wide v6, v3, v4

    .line 66
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->Q()S

    .line 69
    move-result v6

    .line 70
    if-ne v6, v5, :cond_3

    .line 72
    const/4 v5, 0x2

    .line 73
    invoke-virtual {p0, v5}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 76
    add-int/lit8 v4, v4, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 81
    const-string v0, "Unsupported media rate."

    .line 83
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 86
    throw p0

    .line 87
    :cond_4
    invoke-static {v2, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    .line 90
    move-result-object p0

    .line 91
    return-object p0
.end method

.method private static n(Landroidx/media3/common/util/s0;I)Landroidx/media3/extractor/mp4/b$c;
    .locals 10

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0xc

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    const/4 p1, 0x1

    .line 7
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 10
    invoke-static {p0}, Landroidx/media3/extractor/mp4/b;->o(Landroidx/media3/common/util/s0;)I

    .line 13
    const/4 v0, 0x2

    .line 14
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 17
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 20
    move-result v1

    .line 21
    and-int/lit16 v2, v1, 0x80

    .line 23
    if-eqz v2, :cond_0

    .line 25
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 28
    :cond_0
    and-int/lit8 v2, v1, 0x40

    .line 30
    if-eqz v2, :cond_1

    .line 32
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 35
    move-result v2

    .line 36
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 39
    :cond_1
    and-int/lit8 v1, v1, 0x20

    .line 41
    if-eqz v1, :cond_2

    .line 43
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 46
    :cond_2
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 49
    invoke-static {p0}, Landroidx/media3/extractor/mp4/b;->o(Landroidx/media3/common/util/s0;)I

    .line 52
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 55
    move-result v0

    .line 56
    invoke-static {v0}, Landroidx/media3/common/h1;->i(I)Ljava/lang/String;

    .line 59
    move-result-object v2

    .line 60
    const-string v0, "audio/mpeg"

    .line 62
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result v0

    .line 66
    if-nez v0, :cond_6

    .line 68
    const-string v0, "audio/vnd.dts"

    .line 70
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 73
    move-result v0

    .line 74
    if-nez v0, :cond_6

    .line 76
    const-string v0, "audio/vnd.dts.hd"

    .line 78
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_3

    .line 84
    goto :goto_2

    .line 85
    :cond_3
    const/4 v0, 0x4

    .line 86
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 89
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 92
    move-result-wide v0

    .line 93
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 96
    move-result-wide v3

    .line 97
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 100
    invoke-static {p0}, Landroidx/media3/extractor/mp4/b;->o(Landroidx/media3/common/util/s0;)I

    .line 103
    move-result p1

    .line 104
    move-wide v4, v3

    .line 105
    new-array v3, p1, [B

    .line 107
    const/4 v6, 0x0

    .line 108
    invoke-virtual {p0, v3, v6, p1}, Landroidx/media3/common/util/s0;->w([BII)V

    .line 111
    move-wide p0, v0

    .line 112
    new-instance v1, Landroidx/media3/extractor/mp4/b$c;

    .line 114
    const-wide/16 v6, 0x0

    .line 116
    cmp-long v0, v4, v6

    .line 118
    const-wide/16 v8, -0x1

    .line 120
    if-lez v0, :cond_4

    .line 122
    goto :goto_0

    .line 123
    :cond_4
    move-wide v4, v8

    .line 124
    :goto_0
    cmp-long v0, p0, v6

    .line 126
    if-lez v0, :cond_5

    .line 128
    move-wide v6, p0

    .line 129
    goto :goto_1

    .line 130
    :cond_5
    move-wide v6, v8

    .line 131
    :goto_1
    invoke-direct/range {v1 .. v7}, Landroidx/media3/extractor/mp4/b$c;-><init>(Ljava/lang/String;[BJJ)V

    .line 134
    return-object v1

    .line 135
    :cond_6
    :goto_2
    new-instance v1, Landroidx/media3/extractor/mp4/b$c;

    .line 137
    const-wide/16 v4, -0x1

    .line 139
    const-wide/16 v6, -0x1

    .line 141
    const/4 v3, 0x0

    .line 142
    invoke-direct/range {v1 .. v7}, Landroidx/media3/extractor/mp4/b$c;-><init>(Ljava/lang/String;[BJJ)V

    .line 145
    return-object v1
.end method

.method private static o(Landroidx/media3/common/util/s0;)I
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 4
    move-result v0

    .line 5
    and-int/lit8 v1, v0, 0x7f

    .line 7
    :goto_0
    const/16 v2, 0x80

    .line 9
    and-int/2addr v0, v2

    .line 10
    if-ne v0, v2, :cond_0

    .line 12
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 15
    move-result v0

    .line 16
    shl-int/lit8 v1, v1, 0x7

    .line 18
    and-int/lit8 v2, v0, 0x7f

    .line 20
    or-int/2addr v1, v2

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return v1
.end method

.method public static p(I)I
    .locals 1

    .prologue
    .line 1
    const v0, 0xffffff

    .line 4
    and-int/2addr p0, v0

    .line 5
    return p0
.end method

.method public static q(I)I
    .locals 0

    .prologue
    .line 1
    shr-int/lit8 p0, p0, 0x18

    .line 3
    and-int/lit16 p0, p0, 0xff

    .line 5
    return p0
.end method

.method private static r(Landroidx/media3/common/util/s0;)I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static s(Landroidx/media3/common/util/s0;I)Landroidx/media3/common/g1;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 11
    :cond_0
    :goto_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 14
    move-result v1

    .line 15
    if-ge v1, p1, :cond_1

    .line 17
    invoke-static {p0}, Landroidx/media3/extractor/mp4/k;->d(Landroidx/media3/common/util/s0;)Landroidx/media3/common/g1$a;

    .line 20
    move-result-object v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 26
    goto :goto_0

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_2

    .line 33
    const/4 p0, 0x0

    .line 34
    return-object p0

    .line 35
    :cond_2
    new-instance p0, Landroidx/media3/common/g1;

    .line 37
    invoke-direct {p0, v0}, Landroidx/media3/common/g1;-><init>(Ljava/util/List;)V

    .line 40
    return-object p0
.end method

.method private static t(Landroidx/media3/common/util/s0;)Landroidx/media3/extractor/mp4/b$e;
    .locals 10

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 9
    move-result v1

    .line 10
    invoke-static {v1}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 13
    move-result v1

    .line 14
    if-nez v1, :cond_0

    .line 16
    move v2, v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/16 v2, 0x10

    .line 20
    :goto_0
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 23
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 26
    move-result-wide v4

    .line 27
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 30
    move-result v2

    .line 31
    if-nez v1, :cond_1

    .line 33
    const/4 v0, 0x4

    .line 34
    :cond_1
    const/4 v3, 0x0

    .line 35
    :goto_1
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    .line 40
    if-ge v3, v0, :cond_5

    .line 42
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 45
    move-result-object v8

    .line 46
    add-int v9, v2, v3

    .line 48
    aget-byte v8, v8, v9

    .line 50
    const/4 v9, -0x1

    .line 51
    if-eq v8, v9, :cond_4

    .line 53
    if-nez v1, :cond_2

    .line 55
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 58
    move-result-wide v0

    .line 59
    goto :goto_2

    .line 60
    :cond_2
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->b0()J

    .line 63
    move-result-wide v0

    .line 64
    :goto_2
    const-wide/16 v2, 0x0

    .line 66
    cmp-long v2, v0, v2

    .line 68
    if-nez v2, :cond_3

    .line 70
    goto :goto_3

    .line 71
    :cond_3
    sget-object v9, Ljava/math/RoundingMode;->DOWN:Ljava/math/RoundingMode;

    .line 73
    move-wide v7, v4

    .line 74
    const-wide/32 v5, 0xf4240

    .line 77
    move-wide v3, v0

    .line 78
    invoke-static/range {v3 .. v9}, Landroidx/media3/common/util/r1;->o2(JJJLjava/math/RoundingMode;)J

    .line 81
    move-result-wide v0

    .line 82
    move-wide v4, v7

    .line 83
    move-wide v6, v0

    .line 84
    goto :goto_3

    .line 85
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 87
    goto :goto_1

    .line 88
    :cond_5
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 91
    :goto_3
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->c0()I

    .line 94
    move-result p0

    .line 95
    invoke-static {p0}, Landroidx/media3/extractor/mp4/b;->e(I)Ljava/lang/String;

    .line 98
    move-result-object v8

    .line 99
    new-instance v3, Landroidx/media3/extractor/mp4/b$e;

    .line 101
    invoke-direct/range {v3 .. v8}, Landroidx/media3/extractor/mp4/b$e;-><init>(JJLjava/lang/String;)V

    .line 104
    return-object v3
.end method

.method public static u(Landroidx/media3/container/d$b;)Landroidx/media3/common/g1;
    .locals 10
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    const v0, 0x68646c72    # 4.3148E24f

    .line 4
    invoke-virtual {p0, v0}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 7
    move-result-object v0

    .line 8
    const v1, 0x6b657973

    .line 11
    invoke-virtual {p0, v1}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 14
    move-result-object v1

    .line 15
    const v2, 0x696c7374

    .line 18
    invoke-virtual {p0, v2}, Landroidx/media3/container/d$b;->e(I)Landroidx/media3/container/d$c;

    .line 21
    move-result-object p0

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v0, :cond_6

    .line 25
    if-eqz v1, :cond_6

    .line 27
    if-eqz p0, :cond_6

    .line 29
    iget-object v0, v0, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 31
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->r(Landroidx/media3/common/util/s0;)I

    .line 34
    move-result v0

    .line 35
    const v3, 0x6d647461

    .line 38
    if-eq v0, v3, :cond_0

    .line 40
    goto :goto_3

    .line 41
    :cond_0
    iget-object v0, v1, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 43
    const/16 v1, 0xc

    .line 45
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 48
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 51
    move-result v1

    .line 52
    new-array v3, v1, [Ljava/lang/String;

    .line 54
    const/4 v4, 0x0

    .line 55
    :goto_0
    const/16 v5, 0x8

    .line 57
    if-ge v4, v1, :cond_1

    .line 59
    invoke-virtual {v0}, Landroidx/media3/common/util/s0;->B()I

    .line 62
    move-result v6

    .line 63
    const/4 v7, 0x4

    .line 64
    invoke-virtual {v0, v7}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 67
    sub-int/2addr v6, v5

    .line 68
    sget-object v5, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    .line 70
    invoke-virtual {v0, v6, v5}, Landroidx/media3/common/util/s0;->S(ILjava/nio/charset/Charset;)Ljava/lang/String;

    .line 73
    move-result-object v5

    .line 74
    aput-object v5, v3, v4

    .line 76
    add-int/lit8 v4, v4, 0x1

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    iget-object p0, p0, Landroidx/media3/container/d$c;->b2:Landroidx/media3/common/util/s0;

    .line 81
    invoke-virtual {p0, v5}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 84
    new-instance v0, Ljava/util/ArrayList;

    .line 86
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 89
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->a()I

    .line 92
    move-result v4

    .line 93
    if-le v4, v5, :cond_4

    .line 95
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 98
    move-result v4

    .line 99
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 102
    move-result v6

    .line 103
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 106
    move-result v7

    .line 107
    add-int/lit8 v7, v7, -0x1

    .line 109
    if-ltz v7, :cond_2

    .line 111
    if-ge v7, v1, :cond_2

    .line 113
    aget-object v7, v3, v7

    .line 115
    add-int v8, v4, v6

    .line 117
    invoke-static {p0, v8, v7}, Landroidx/media3/extractor/mp4/k;->i(Landroidx/media3/common/util/s0;ILjava/lang/String;)Landroidx/media3/container/b;

    .line 120
    move-result-object v7

    .line 121
    if-eqz v7, :cond_3

    .line 123
    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 126
    goto :goto_2

    .line 127
    :cond_2
    const-string v8, "Skipped metadata with unknown key index: "

    .line 129
    const-string v9, "BoxParsers"

    .line 131
    invoke-static {v8, v7, v9}, Landroidx/media3/common/audio/g;->a(Ljava/lang/String;ILjava/lang/String;)V

    .line 134
    :cond_3
    :goto_2
    add-int/2addr v4, v6

    .line 135
    invoke-virtual {p0, v4}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 138
    goto :goto_1

    .line 139
    :cond_4
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 142
    move-result p0

    .line 143
    if-eqz p0, :cond_5

    .line 145
    return-object v2

    .line 146
    :cond_5
    new-instance p0, Landroidx/media3/common/g1;

    .line 148
    invoke-direct {p0, v0}, Landroidx/media3/common/g1;-><init>(Ljava/util/List;)V

    .line 151
    return-object p0

    .line 152
    :cond_6
    :goto_3
    return-object v2
.end method

.method private static v(Landroidx/media3/common/util/s0;IIILandroidx/media3/extractor/mp4/b$h;)V
    .locals 0

    .prologue
    .line 1
    add-int/lit8 p2, p2, 0x10

    .line 3
    invoke-virtual {p0, p2}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    const p2, 0x6d657474

    .line 9
    if-ne p1, p2, :cond_0

    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->y(C)Ljava/lang/String;

    .line 15
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->y(C)Ljava/lang/String;

    .line 18
    move-result-object p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    new-instance p1, Landroidx/media3/common/m0$b;

    .line 23
    invoke-direct {p1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 26
    invoke-virtual {p1, p3}, Landroidx/media3/common/m0$b;->j0(I)Landroidx/media3/common/m0$b;

    .line 29
    invoke-virtual {p1, p0}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 32
    invoke-virtual {p1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 35
    move-result-object p0

    .line 36
    iput-object p0, p4, Landroidx/media3/extractor/mp4/b$h;->b:Landroidx/media3/common/m0;

    .line 38
    :cond_0
    return-void
.end method

.method public static w(Landroidx/media3/common/util/s0;)Landroidx/media3/container/g;
    .locals 11

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Landroidx/media3/extractor/mp4/b;->q(I)I

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 19
    move-result-wide v0

    .line 20
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 23
    move-result-wide v2

    .line 24
    :goto_0
    move-wide v5, v0

    .line 25
    move-wide v7, v2

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->N()J

    .line 30
    move-result-wide v0

    .line 31
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->N()J

    .line 34
    move-result-wide v2

    .line 35
    goto :goto_0

    .line 36
    :goto_1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->W()J

    .line 39
    move-result-wide v9

    .line 40
    new-instance v4, Landroidx/media3/container/g;

    .line 42
    invoke-direct/range {v4 .. v10}, Landroidx/media3/container/g;-><init>(JJJ)V

    .line 45
    return-object v4
.end method

.method private static x(Landroidx/media3/common/util/s0;I)F
    .locals 0

    .prologue
    .line 1
    add-int/lit8 p1, p1, 0x8

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->Y()I

    .line 9
    move-result p1

    .line 10
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->Y()I

    .line 13
    move-result p0

    .line 14
    int-to-float p1, p1

    .line 15
    int-to-float p0, p0

    .line 16
    div-float/2addr p1, p0

    .line 17
    return p1
.end method

.method private static y(Landroidx/media3/common/util/s0;II)[B
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    add-int/lit8 v0, p1, 0x8

    .line 3
    :goto_0
    sub-int v1, v0, p1

    .line 5
    if-ge v1, p2, :cond_1

    .line 7
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 10
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 13
    move-result v1

    .line 14
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 17
    move-result v2

    .line 18
    const v3, 0x70726f6a

    .line 21
    if-ne v2, v3, :cond_0

    .line 23
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 26
    move-result-object p0

    .line 27
    add-int/2addr v1, v0

    .line 28
    invoke-static {p0, v0, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    .line 31
    move-result-object p0

    .line 32
    return-object p0

    .line 33
    :cond_0
    add-int/2addr v0, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    const/4 p0, 0x0

    .line 36
    return-object p0
.end method

.method private static z(Landroidx/media3/common/util/s0;II)Landroid/util/Pair;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            "II)",
            "Landroid/util/Pair<",
            "Ljava/lang/Integer;",
            "Landroidx/media3/extractor/mp4/z;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 4
    move-result v0

    .line 5
    :goto_0
    sub-int v1, v0, p1

    .line 7
    if-ge v1, p2, :cond_2

    .line 9
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 12
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 15
    move-result v1

    .line 16
    if-lez v1, :cond_0

    .line 18
    const/4 v2, 0x1

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    const/4 v2, 0x0

    .line 21
    :goto_1
    const-string v3, "childAtomSize must be positive"

    .line 23
    invoke-static {v2, v3}, Landroidx/media3/extractor/v;->a(ZLjava/lang/String;)V

    .line 26
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 29
    move-result v2

    .line 30
    const v3, 0x73696e66

    .line 33
    if-ne v2, v3, :cond_1

    .line 35
    invoke-static {p0, v0, v1}, Landroidx/media3/extractor/mp4/b;->l(Landroidx/media3/common/util/s0;II)Landroid/util/Pair;

    .line 38
    move-result-object v2

    .line 39
    if-eqz v2, :cond_1

    .line 41
    return-object v2

    .line 42
    :cond_1
    add-int/2addr v0, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    const/4 p0, 0x0

    .line 45
    return-object p0
.end method
