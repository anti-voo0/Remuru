.class final Landroidx/media3/extractor/ts/p$b;
.super Ljava/lang/Object;
.source "H264Reader.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/extractor/ts/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/ts/p$b$a;
    }
.end annotation


# static fields
.field private static final t:I = 0x80


# instance fields
.field private final a:Landroidx/media3/extractor/a1;

.field private final b:Z

.field private final c:Z

.field private final d:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/container/h$m;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Landroidx/media3/container/h$l;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Landroidx/media3/container/k;

.field private g:[B

.field private h:I

.field private i:I

.field private j:J

.field private k:Z

.field private l:J

.field private m:Landroidx/media3/extractor/ts/p$b$a;

.field private n:Landroidx/media3/extractor/ts/p$b$a;

.field private o:Z

.field private p:J

.field private q:J

.field private r:Z

.field private s:Z


# direct methods
.method public constructor <init>(Landroidx/media3/extractor/a1;ZZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/extractor/ts/p$b;->a:Landroidx/media3/extractor/a1;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/extractor/ts/p$b;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/media3/extractor/ts/p$b;->c:Z

    .line 10
    new-instance p1, Landroid/util/SparseArray;

    .line 12
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 15
    iput-object p1, p0, Landroidx/media3/extractor/ts/p$b;->d:Landroid/util/SparseArray;

    .line 17
    new-instance p1, Landroid/util/SparseArray;

    .line 19
    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    .line 22
    iput-object p1, p0, Landroidx/media3/extractor/ts/p$b;->e:Landroid/util/SparseArray;

    .line 24
    new-instance p1, Landroidx/media3/extractor/ts/p$b$a;

    .line 26
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 29
    iput-object p1, p0, Landroidx/media3/extractor/ts/p$b;->m:Landroidx/media3/extractor/ts/p$b$a;

    .line 31
    new-instance p1, Landroidx/media3/extractor/ts/p$b$a;

    .line 33
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 36
    iput-object p1, p0, Landroidx/media3/extractor/ts/p$b;->n:Landroidx/media3/extractor/ts/p$b$a;

    .line 38
    const/16 p1, 0x80

    .line 40
    new-array p1, p1, [B

    .line 42
    iput-object p1, p0, Landroidx/media3/extractor/ts/p$b;->g:[B

    .line 44
    new-instance p2, Landroidx/media3/container/k;

    .line 46
    const/4 p3, 0x0

    .line 47
    invoke-direct {p2, p1, p3, p3}, Landroidx/media3/container/k;-><init>([BII)V

    .line 50
    iput-object p2, p0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 52
    invoke-virtual {p0}, Landroidx/media3/extractor/ts/p$b;->g()V

    .line 55
    return-void
.end method

.method private d(I)V
    .locals 9

    .prologue
    .line 1
    iget-wide v1, p0, Landroidx/media3/extractor/ts/p$b;->q:J

    .line 3
    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    .line 8
    cmp-long v0, v1, v3

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-wide v3, p0, Landroidx/media3/extractor/ts/p$b;->j:J

    .line 14
    iget-wide v5, p0, Landroidx/media3/extractor/ts/p$b;->p:J

    .line 16
    cmp-long v0, v3, v5

    .line 18
    if-nez v0, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move-wide v7, v3

    .line 22
    iget-boolean v3, p0, Landroidx/media3/extractor/ts/p$b;->r:Z

    .line 24
    sub-long v4, v7, v5

    .line 26
    long-to-int v4, v4

    .line 27
    iget-object v0, p0, Landroidx/media3/extractor/ts/p$b;->a:Landroidx/media3/extractor/a1;

    .line 29
    const/4 v6, 0x0

    .line 30
    move v5, p1

    .line 31
    invoke-interface/range {v0 .. v6}, Landroidx/media3/extractor/a1;->g(JIIILandroidx/media3/extractor/a1$a;)V

    .line 34
    :cond_1
    :goto_0
    return-void
.end method

.method private h()V
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p$b;->b:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/extractor/ts/p$b;->n:Landroidx/media3/extractor/ts/p$b$a;

    .line 7
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/p$b$a;->d()Z

    .line 10
    move-result v0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p$b;->s:Z

    .line 14
    :goto_0
    iget-boolean v1, p0, Landroidx/media3/extractor/ts/p$b;->r:Z

    .line 16
    iget v2, p0, Landroidx/media3/extractor/ts/p$b;->i:I

    .line 18
    const/4 v3, 0x5

    .line 19
    const/4 v4, 0x1

    .line 20
    if-eq v2, v3, :cond_2

    .line 22
    if-eqz v0, :cond_1

    .line 24
    if-ne v2, v4, :cond_1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v4, 0x0

    .line 28
    :cond_2
    :goto_1
    or-int v0, v1, v4

    .line 30
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/p$b;->r:Z

    .line 32
    return-void
.end method


# virtual methods
.method public a([BII)V
    .locals 23

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move/from16 v1, p2

    .line 5
    iget-boolean v2, v0, Landroidx/media3/extractor/ts/p$b;->k:Z

    .line 7
    if-nez v2, :cond_0

    .line 9
    goto/16 :goto_6

    .line 11
    :cond_0
    sub-int v2, p3, v1

    .line 13
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->g:[B

    .line 15
    array-length v4, v3

    .line 16
    iget v5, v0, Landroidx/media3/extractor/ts/p$b;->h:I

    .line 18
    add-int v6, v5, v2

    .line 20
    const/4 v7, 0x2

    .line 21
    if-ge v4, v6, :cond_1

    .line 23
    add-int/2addr v5, v2

    .line 24
    mul-int/2addr v5, v7

    .line 25
    invoke-static {v3, v5}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 28
    move-result-object v3

    .line 29
    iput-object v3, v0, Landroidx/media3/extractor/ts/p$b;->g:[B

    .line 31
    :cond_1
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->g:[B

    .line 33
    iget v4, v0, Landroidx/media3/extractor/ts/p$b;->h:I

    .line 35
    move-object/from16 v5, p1

    .line 37
    invoke-static {v5, v1, v3, v4, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 40
    iget v1, v0, Landroidx/media3/extractor/ts/p$b;->h:I

    .line 42
    add-int/2addr v1, v2

    .line 43
    iput v1, v0, Landroidx/media3/extractor/ts/p$b;->h:I

    .line 45
    iget-object v2, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 47
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->g:[B

    .line 49
    const/4 v4, 0x0

    .line 50
    invoke-virtual {v2, v3, v4, v1}, Landroidx/media3/container/k;->j([BII)V

    .line 53
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 55
    const/16 v2, 0x8

    .line 57
    invoke-virtual {v1, v2}, Landroidx/media3/container/k;->c(I)Z

    .line 60
    move-result v1

    .line 61
    if-nez v1, :cond_2

    .line 63
    goto/16 :goto_6

    .line 65
    :cond_2
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 67
    invoke-virtual {v1}, Landroidx/media3/container/k;->l()V

    .line 70
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 72
    invoke-virtual {v1, v7}, Landroidx/media3/container/k;->f(I)I

    .line 75
    move-result v10

    .line 76
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 78
    const/4 v2, 0x5

    .line 79
    invoke-virtual {v1, v2}, Landroidx/media3/container/k;->m(I)V

    .line 82
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 84
    invoke-virtual {v1}, Landroidx/media3/container/k;->d()Z

    .line 87
    move-result v1

    .line 88
    if-nez v1, :cond_3

    .line 90
    goto/16 :goto_6

    .line 92
    :cond_3
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 94
    invoke-virtual {v1}, Landroidx/media3/container/k;->i()I

    .line 97
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 99
    invoke-virtual {v1}, Landroidx/media3/container/k;->d()Z

    .line 102
    move-result v1

    .line 103
    if-nez v1, :cond_4

    .line 105
    goto/16 :goto_6

    .line 107
    :cond_4
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 109
    invoke-virtual {v1}, Landroidx/media3/container/k;->i()I

    .line 112
    move-result v11

    .line 113
    iget-boolean v1, v0, Landroidx/media3/extractor/ts/p$b;->c:Z

    .line 115
    if-nez v1, :cond_5

    .line 117
    iput-boolean v4, v0, Landroidx/media3/extractor/ts/p$b;->k:Z

    .line 119
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->n:Landroidx/media3/extractor/ts/p$b$a;

    .line 121
    invoke-virtual {v1, v11}, Landroidx/media3/extractor/ts/p$b$a;->f(I)V

    .line 124
    return-void

    .line 125
    :cond_5
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 127
    invoke-virtual {v1}, Landroidx/media3/container/k;->d()Z

    .line 130
    move-result v1

    .line 131
    if-nez v1, :cond_6

    .line 133
    goto/16 :goto_6

    .line 135
    :cond_6
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 137
    invoke-virtual {v1}, Landroidx/media3/container/k;->i()I

    .line 140
    move-result v13

    .line 141
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->e:Landroid/util/SparseArray;

    .line 143
    invoke-virtual {v1, v13}, Landroid/util/SparseArray;->indexOfKey(I)I

    .line 146
    move-result v1

    .line 147
    if-gez v1, :cond_7

    .line 149
    iput-boolean v4, v0, Landroidx/media3/extractor/ts/p$b;->k:Z

    .line 151
    return-void

    .line 152
    :cond_7
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->e:Landroid/util/SparseArray;

    .line 154
    invoke-virtual {v1, v13}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 157
    move-result-object v1

    .line 158
    check-cast v1, Landroidx/media3/container/h$l;

    .line 160
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->d:Landroid/util/SparseArray;

    .line 162
    iget v5, v1, Landroidx/media3/container/h$l;->b:I

    .line 164
    invoke-virtual {v3, v5}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    .line 167
    move-result-object v3

    .line 168
    move-object v9, v3

    .line 169
    check-cast v9, Landroidx/media3/container/h$m;

    .line 171
    iget-boolean v3, v9, Landroidx/media3/container/h$m;->k:Z

    .line 173
    if-eqz v3, :cond_9

    .line 175
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 177
    invoke-virtual {v3, v7}, Landroidx/media3/container/k;->c(I)Z

    .line 180
    move-result v3

    .line 181
    if-nez v3, :cond_8

    .line 183
    goto/16 :goto_6

    .line 185
    :cond_8
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 187
    invoke-virtual {v3, v7}, Landroidx/media3/container/k;->m(I)V

    .line 190
    :cond_9
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 192
    iget v5, v9, Landroidx/media3/container/h$m;->m:I

    .line 194
    invoke-virtual {v3, v5}, Landroidx/media3/container/k;->c(I)Z

    .line 197
    move-result v3

    .line 198
    if-nez v3, :cond_a

    .line 200
    goto/16 :goto_6

    .line 202
    :cond_a
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 204
    iget v5, v9, Landroidx/media3/container/h$m;->m:I

    .line 206
    invoke-virtual {v3, v5}, Landroidx/media3/container/k;->f(I)I

    .line 209
    move-result v12

    .line 210
    iget-boolean v3, v9, Landroidx/media3/container/h$m;->l:Z

    .line 212
    const/4 v5, 0x1

    .line 213
    if-nez v3, :cond_e

    .line 215
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 217
    invoke-virtual {v3, v5}, Landroidx/media3/container/k;->c(I)Z

    .line 220
    move-result v3

    .line 221
    if-nez v3, :cond_b

    .line 223
    goto/16 :goto_6

    .line 225
    :cond_b
    iget-object v3, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 227
    invoke-virtual {v3}, Landroidx/media3/container/k;->e()Z

    .line 230
    move-result v3

    .line 231
    if-eqz v3, :cond_d

    .line 233
    iget-object v6, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 235
    invoke-virtual {v6, v5}, Landroidx/media3/container/k;->c(I)Z

    .line 238
    move-result v6

    .line 239
    if-nez v6, :cond_c

    .line 241
    goto/16 :goto_6

    .line 243
    :cond_c
    iget-object v6, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 245
    invoke-virtual {v6}, Landroidx/media3/container/k;->e()Z

    .line 248
    move-result v6

    .line 249
    move v14, v3

    .line 250
    move v15, v5

    .line 251
    move/from16 v16, v6

    .line 253
    goto :goto_1

    .line 254
    :cond_d
    move v14, v3

    .line 255
    move v15, v4

    .line 256
    :goto_0
    move/from16 v16, v15

    .line 258
    goto :goto_1

    .line 259
    :cond_e
    move v14, v4

    .line 260
    move v15, v14

    .line 261
    goto :goto_0

    .line 262
    :goto_1
    iget v3, v0, Landroidx/media3/extractor/ts/p$b;->i:I

    .line 264
    if-ne v3, v2, :cond_f

    .line 266
    move/from16 v17, v5

    .line 268
    goto :goto_2

    .line 269
    :cond_f
    move/from16 v17, v4

    .line 271
    :goto_2
    if-eqz v17, :cond_11

    .line 273
    iget-object v2, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 275
    invoke-virtual {v2}, Landroidx/media3/container/k;->d()Z

    .line 278
    move-result v2

    .line 279
    if-nez v2, :cond_10

    .line 281
    goto/16 :goto_6

    .line 283
    :cond_10
    iget-object v2, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 285
    invoke-virtual {v2}, Landroidx/media3/container/k;->i()I

    .line 288
    move-result v2

    .line 289
    move/from16 v18, v2

    .line 291
    goto :goto_3

    .line 292
    :cond_11
    move/from16 v18, v4

    .line 294
    :goto_3
    iget v2, v9, Landroidx/media3/container/h$m;->n:I

    .line 296
    if-nez v2, :cond_15

    .line 298
    iget-object v2, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 300
    iget v3, v9, Landroidx/media3/container/h$m;->o:I

    .line 302
    invoke-virtual {v2, v3}, Landroidx/media3/container/k;->c(I)Z

    .line 305
    move-result v2

    .line 306
    if-nez v2, :cond_12

    .line 308
    goto :goto_6

    .line 309
    :cond_12
    iget-object v2, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 311
    iget v3, v9, Landroidx/media3/container/h$m;->o:I

    .line 313
    invoke-virtual {v2, v3}, Landroidx/media3/container/k;->f(I)I

    .line 316
    move-result v2

    .line 317
    iget-boolean v1, v1, Landroidx/media3/container/h$l;->c:Z

    .line 319
    if-eqz v1, :cond_14

    .line 321
    if-nez v14, :cond_14

    .line 323
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 325
    invoke-virtual {v1}, Landroidx/media3/container/k;->d()Z

    .line 328
    move-result v1

    .line 329
    if-nez v1, :cond_13

    .line 331
    goto :goto_6

    .line 332
    :cond_13
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 334
    invoke-virtual {v1}, Landroidx/media3/container/k;->h()I

    .line 337
    move-result v1

    .line 338
    move/from16 v20, v1

    .line 340
    move/from16 v19, v2

    .line 342
    move/from16 v21, v4

    .line 344
    :goto_4
    move/from16 v22, v21

    .line 346
    goto :goto_7

    .line 347
    :cond_14
    move/from16 v19, v2

    .line 349
    move/from16 v20, v4

    .line 351
    :goto_5
    move/from16 v21, v20

    .line 353
    goto :goto_4

    .line 354
    :cond_15
    if-ne v2, v5, :cond_19

    .line 356
    iget-boolean v2, v9, Landroidx/media3/container/h$m;->p:Z

    .line 358
    if-nez v2, :cond_19

    .line 360
    iget-object v2, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 362
    invoke-virtual {v2}, Landroidx/media3/container/k;->d()Z

    .line 365
    move-result v2

    .line 366
    if-nez v2, :cond_16

    .line 368
    goto :goto_6

    .line 369
    :cond_16
    iget-object v2, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 371
    invoke-virtual {v2}, Landroidx/media3/container/k;->h()I

    .line 374
    move-result v2

    .line 375
    iget-boolean v1, v1, Landroidx/media3/container/h$l;->c:Z

    .line 377
    if-eqz v1, :cond_18

    .line 379
    if-nez v14, :cond_18

    .line 381
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 383
    invoke-virtual {v1}, Landroidx/media3/container/k;->d()Z

    .line 386
    move-result v1

    .line 387
    if-nez v1, :cond_17

    .line 389
    :goto_6
    return-void

    .line 390
    :cond_17
    iget-object v1, v0, Landroidx/media3/extractor/ts/p$b;->f:Landroidx/media3/container/k;

    .line 392
    invoke-virtual {v1}, Landroidx/media3/container/k;->h()I

    .line 395
    move-result v1

    .line 396
    move/from16 v22, v1

    .line 398
    move/from16 v21, v2

    .line 400
    move/from16 v19, v4

    .line 402
    move/from16 v20, v19

    .line 404
    goto :goto_7

    .line 405
    :cond_18
    move/from16 v21, v2

    .line 407
    move/from16 v19, v4

    .line 409
    move/from16 v20, v19

    .line 411
    move/from16 v22, v20

    .line 413
    goto :goto_7

    .line 414
    :cond_19
    move/from16 v19, v4

    .line 416
    move/from16 v20, v19

    .line 418
    goto :goto_5

    .line 419
    :goto_7
    iget-object v8, v0, Landroidx/media3/extractor/ts/p$b;->n:Landroidx/media3/extractor/ts/p$b$a;

    .line 421
    invoke-virtual/range {v8 .. v22}, Landroidx/media3/extractor/ts/p$b$a;->e(Landroidx/media3/container/h$m;IIIIZZZZIIIII)V

    .line 424
    iput-boolean v4, v0, Landroidx/media3/extractor/ts/p$b;->k:Z

    .line 426
    return-void
.end method

.method public b(JIZ)Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/extractor/ts/p$b;->i:I

    .line 3
    const/16 v1, 0x9

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p$b;->c:Z

    .line 9
    if-eqz v0, :cond_2

    .line 11
    iget-object v0, p0, Landroidx/media3/extractor/ts/p$b;->n:Landroidx/media3/extractor/ts/p$b$a;

    .line 13
    iget-object v1, p0, Landroidx/media3/extractor/ts/p$b;->m:Landroidx/media3/extractor/ts/p$b$a;

    .line 15
    invoke-static {v0, v1}, Landroidx/media3/extractor/ts/p$b$a;->a(Landroidx/media3/extractor/ts/p$b$a;Landroidx/media3/extractor/ts/p$b$a;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_2

    .line 21
    :cond_0
    if-eqz p4, :cond_1

    .line 23
    iget-boolean p4, p0, Landroidx/media3/extractor/ts/p$b;->o:Z

    .line 25
    if-eqz p4, :cond_1

    .line 27
    iget-wide v0, p0, Landroidx/media3/extractor/ts/p$b;->j:J

    .line 29
    sub-long/2addr p1, v0

    .line 30
    long-to-int p1, p1

    .line 31
    add-int/2addr p3, p1

    .line 32
    invoke-direct {p0, p3}, Landroidx/media3/extractor/ts/p$b;->d(I)V

    .line 35
    :cond_1
    iget-wide p1, p0, Landroidx/media3/extractor/ts/p$b;->j:J

    .line 37
    iput-wide p1, p0, Landroidx/media3/extractor/ts/p$b;->p:J

    .line 39
    iget-wide p1, p0, Landroidx/media3/extractor/ts/p$b;->l:J

    .line 41
    iput-wide p1, p0, Landroidx/media3/extractor/ts/p$b;->q:J

    .line 43
    const/4 p1, 0x0

    .line 44
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/p$b;->r:Z

    .line 46
    const/4 p1, 0x1

    .line 47
    iput-boolean p1, p0, Landroidx/media3/extractor/ts/p$b;->o:Z

    .line 49
    :cond_2
    invoke-direct {p0}, Landroidx/media3/extractor/ts/p$b;->h()V

    .line 52
    const/16 p1, 0x18

    .line 54
    iput p1, p0, Landroidx/media3/extractor/ts/p$b;->i:I

    .line 56
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/p$b;->r:Z

    .line 58
    return p1
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/extractor/ts/p$b;->c:Z

    .line 3
    return v0
.end method

.method public e(Landroidx/media3/container/h$l;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/p$b;->e:Landroid/util/SparseArray;

    .line 3
    iget v1, p1, Landroidx/media3/container/h$l;->a:I

    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 8
    return-void
.end method

.method public f(Landroidx/media3/container/h$m;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/ts/p$b;->d:Landroid/util/SparseArray;

    .line 3
    iget v1, p1, Landroidx/media3/container/h$m;->d:I

    .line 5
    invoke-virtual {v0, v1, p1}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    .line 8
    return-void
.end method

.method public g()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/p$b;->k:Z

    .line 4
    iput-boolean v0, p0, Landroidx/media3/extractor/ts/p$b;->o:Z

    .line 6
    iget-object v0, p0, Landroidx/media3/extractor/ts/p$b;->n:Landroidx/media3/extractor/ts/p$b$a;

    .line 8
    invoke-virtual {v0}, Landroidx/media3/extractor/ts/p$b$a;->b()V

    .line 11
    return-void
.end method

.method public i(JIJZ)V
    .locals 0

    .prologue
    .line 1
    iput p3, p0, Landroidx/media3/extractor/ts/p$b;->i:I

    .line 3
    iput-wide p4, p0, Landroidx/media3/extractor/ts/p$b;->l:J

    .line 5
    iput-wide p1, p0, Landroidx/media3/extractor/ts/p$b;->j:J

    .line 7
    iput-boolean p6, p0, Landroidx/media3/extractor/ts/p$b;->s:Z

    .line 9
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/p$b;->b:Z

    .line 11
    const/4 p2, 0x1

    .line 12
    if-eqz p1, :cond_0

    .line 14
    if-eq p3, p2, :cond_1

    .line 16
    :cond_0
    iget-boolean p1, p0, Landroidx/media3/extractor/ts/p$b;->c:Z

    .line 18
    if-eqz p1, :cond_2

    .line 20
    const/4 p1, 0x5

    .line 21
    if-eq p3, p1, :cond_1

    .line 23
    if-eq p3, p2, :cond_1

    .line 25
    const/4 p1, 0x2

    .line 26
    if-ne p3, p1, :cond_2

    .line 28
    :cond_1
    iget-object p1, p0, Landroidx/media3/extractor/ts/p$b;->m:Landroidx/media3/extractor/ts/p$b$a;

    .line 30
    iget-object p3, p0, Landroidx/media3/extractor/ts/p$b;->n:Landroidx/media3/extractor/ts/p$b$a;

    .line 32
    iput-object p3, p0, Landroidx/media3/extractor/ts/p$b;->m:Landroidx/media3/extractor/ts/p$b$a;

    .line 34
    iput-object p1, p0, Landroidx/media3/extractor/ts/p$b;->n:Landroidx/media3/extractor/ts/p$b$a;

    .line 36
    invoke-virtual {p1}, Landroidx/media3/extractor/ts/p$b$a;->b()V

    .line 39
    const/4 p1, 0x0

    .line 40
    iput p1, p0, Landroidx/media3/extractor/ts/p$b;->h:I

    .line 42
    iput-boolean p2, p0, Landroidx/media3/extractor/ts/p$b;->k:Z

    .line 44
    :cond_2
    return-void
.end method
