.class final Landroidx/media3/exoplayer/trackselection/o$j;
.super Landroidx/media3/exoplayer/trackselection/o$i;
.source "DefaultTrackSelector.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/trackselection/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "j"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/media3/exoplayer/trackselection/o$i<",
        "Landroidx/media3/exoplayer/trackselection/o$j;",
        ">;"
    }
.end annotation


# static fields
.field private static final A:F = 10.0f


# instance fields
.field private final e:Z

.field private final f:Landroidx/media3/exoplayer/trackselection/o$e;

.field private final g:Z

.field private final h:Z

.field private final i:Z

.field private final j:I

.field private final k:I

.field private final l:I

.field private final m:I

.field private final n:I

.field private final o:I

.field private final p:I

.field private final q:Z

.field private final r:I

.field private final s:Z

.field private final t:I

.field private final u:Z

.field private final v:Z

.field private final w:Z

.field private final x:I

.field private final y:Z

.field private final z:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(ILandroidx/media3/common/q4;ILandroidx/media3/exoplayer/trackselection/o$e;ILjava/lang/String;IZ)V
    .locals 4
    .param p6    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/exoplayer/trackselection/o$i;-><init>(ILandroidx/media3/common/q4;I)V

    .line 4
    iput-object p4, p0, Landroidx/media3/exoplayer/trackselection/o$j;->f:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 6
    iget-boolean p1, p4, Landroidx/media3/exoplayer/trackselection/o$e;->A0:Z

    .line 8
    if-eqz p1, :cond_0

    .line 10
    const/16 p1, 0x18

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    const/16 p1, 0x10

    .line 15
    :goto_0
    iget-boolean p2, p4, Landroidx/media3/exoplayer/trackselection/o$e;->z0:Z

    .line 17
    const/4 p3, 0x1

    .line 18
    const/4 v0, 0x0

    .line 19
    if-eqz p2, :cond_1

    .line 21
    and-int p2, p7, p1

    .line 23
    if-eqz p2, :cond_1

    .line 25
    move p2, p3

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    move p2, v0

    .line 28
    :goto_1
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->s:Z

    .line 30
    const/high16 p2, -0x40800000    # -1.0f

    .line 32
    const/4 p7, -0x1

    .line 33
    if-eqz p8, :cond_6

    .line 35
    iget-object v1, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 37
    iget v2, v1, Landroidx/media3/common/m0;->w:I

    .line 39
    if-eq v2, p7, :cond_2

    .line 41
    iget v3, p4, Landroidx/media3/common/t4;->a:I

    .line 43
    if-gt v2, v3, :cond_6

    .line 45
    :cond_2
    iget v2, v1, Landroidx/media3/common/m0;->x:I

    .line 47
    if-eq v2, p7, :cond_3

    .line 49
    iget v3, p4, Landroidx/media3/common/t4;->b:I

    .line 51
    if-gt v2, v3, :cond_6

    .line 53
    :cond_3
    iget v2, v1, Landroidx/media3/common/m0;->A:F

    .line 55
    cmpl-float v3, v2, p2

    .line 57
    if-eqz v3, :cond_4

    .line 59
    iget v3, p4, Landroidx/media3/common/t4;->c:I

    .line 61
    int-to-float v3, v3

    .line 62
    cmpg-float v2, v2, v3

    .line 64
    if-gtz v2, :cond_6

    .line 66
    :cond_4
    iget v1, v1, Landroidx/media3/common/m0;->j:I

    .line 68
    if-eq v1, p7, :cond_5

    .line 70
    iget v2, p4, Landroidx/media3/common/t4;->d:I

    .line 72
    if-gt v1, v2, :cond_6

    .line 74
    :cond_5
    move v1, p3

    .line 75
    goto :goto_2

    .line 76
    :cond_6
    move v1, v0

    .line 77
    :goto_2
    iput-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->e:Z

    .line 79
    if-eqz p8, :cond_b

    .line 81
    iget-object p8, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 83
    iget v1, p8, Landroidx/media3/common/m0;->w:I

    .line 85
    if-eq v1, p7, :cond_7

    .line 87
    iget v2, p4, Landroidx/media3/common/t4;->e:I

    .line 89
    if-lt v1, v2, :cond_b

    .line 91
    :cond_7
    iget v1, p8, Landroidx/media3/common/m0;->x:I

    .line 93
    if-eq v1, p7, :cond_8

    .line 95
    iget v2, p4, Landroidx/media3/common/t4;->f:I

    .line 97
    if-lt v1, v2, :cond_b

    .line 99
    :cond_8
    iget v1, p8, Landroidx/media3/common/m0;->A:F

    .line 101
    cmpl-float v2, v1, p2

    .line 103
    if-eqz v2, :cond_9

    .line 105
    iget v2, p4, Landroidx/media3/common/t4;->g:I

    .line 107
    int-to-float v2, v2

    .line 108
    cmpl-float v1, v1, v2

    .line 110
    if-ltz v1, :cond_b

    .line 112
    :cond_9
    iget p8, p8, Landroidx/media3/common/m0;->j:I

    .line 114
    if-eq p8, p7, :cond_a

    .line 116
    iget p7, p4, Landroidx/media3/common/t4;->h:I

    .line 118
    if-lt p8, p7, :cond_b

    .line 120
    :cond_a
    move p7, p3

    .line 121
    goto :goto_3

    .line 122
    :cond_b
    move p7, v0

    .line 123
    :goto_3
    iput-boolean p7, p0, Landroidx/media3/exoplayer/trackselection/o$j;->g:Z

    .line 125
    invoke-static {p5, v0}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 128
    move-result p7

    .line 129
    iput-boolean p7, p0, Landroidx/media3/exoplayer/trackselection/o$j;->h:Z

    .line 131
    iget-object p7, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 133
    iget p8, p7, Landroidx/media3/common/m0;->A:F

    .line 135
    cmpl-float p2, p8, p2

    .line 137
    if-eqz p2, :cond_c

    .line 139
    const/high16 p2, 0x41200000    # 10.0f

    .line 141
    cmpl-float p2, p8, p2

    .line 143
    if-ltz p2, :cond_c

    .line 145
    move p2, p3

    .line 146
    goto :goto_4

    .line 147
    :cond_c
    move p2, v0

    .line 148
    :goto_4
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->i:Z

    .line 150
    iget p2, p7, Landroidx/media3/common/m0;->j:I

    .line 152
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->j:I

    .line 154
    invoke-virtual {p7}, Landroidx/media3/common/m0;->g()I

    .line 157
    move-result p2

    .line 158
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->k:I

    .line 160
    move p2, v0

    .line 161
    :goto_5
    iget-object p7, p4, Landroidx/media3/common/t4;->o:Lcom/google/common/collect/k6;

    .line 163
    invoke-virtual {p7}, Ljava/util/AbstractCollection;->size()I

    .line 166
    move-result p7

    .line 167
    const p8, 0x7fffffff

    .line 170
    if-ge p2, p7, :cond_e

    .line 172
    iget-object p7, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 174
    iget-object v1, p4, Landroidx/media3/common/t4;->o:Lcom/google/common/collect/k6;

    .line 176
    invoke-interface {v1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 179
    move-result-object v1

    .line 180
    check-cast v1, Ljava/lang/String;

    .line 182
    invoke-static {p7, v1, v0}, Landroidx/media3/exoplayer/trackselection/o;->N(Landroidx/media3/common/m0;Ljava/lang/String;Z)I

    .line 185
    move-result p7

    .line 186
    if-lez p7, :cond_d

    .line 188
    goto :goto_6

    .line 189
    :cond_d
    add-int/lit8 p2, p2, 0x1

    .line 191
    goto :goto_5

    .line 192
    :cond_e
    move p2, p8

    .line 193
    move p7, v0

    .line 194
    :goto_6
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->m:I

    .line 196
    iput p7, p0, Landroidx/media3/exoplayer/trackselection/o$j;->n:I

    .line 198
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 200
    iget p2, p2, Landroidx/media3/common/m0;->f:I

    .line 202
    iget p7, p4, Landroidx/media3/common/t4;->p:I

    .line 204
    invoke-static {p2, p7}, Landroidx/media3/exoplayer/trackselection/o;->A(II)I

    .line 207
    move-result p2

    .line 208
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->o:I

    .line 210
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 212
    iget p2, p2, Landroidx/media3/common/m0;->f:I

    .line 214
    if-eqz p2, :cond_10

    .line 216
    and-int/2addr p2, p3

    .line 217
    if-eqz p2, :cond_f

    .line 219
    goto :goto_7

    .line 220
    :cond_f
    move p2, v0

    .line 221
    goto :goto_8

    .line 222
    :cond_10
    :goto_7
    move p2, p3

    .line 223
    :goto_8
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->q:Z

    .line 225
    invoke-static {p6}, Landroidx/media3/exoplayer/trackselection/o;->c0(Ljava/lang/String;)Ljava/lang/String;

    .line 228
    move-result-object p2

    .line 229
    if-nez p2, :cond_11

    .line 231
    move p2, p3

    .line 232
    goto :goto_9

    .line 233
    :cond_11
    move p2, v0

    .line 234
    :goto_9
    iget-object p7, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 236
    invoke-static {p7, p6, p2}, Landroidx/media3/exoplayer/trackselection/o;->N(Landroidx/media3/common/m0;Ljava/lang/String;Z)I

    .line 239
    move-result p2

    .line 240
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->r:I

    .line 242
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 244
    iget-object p6, p2, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 246
    and-int/lit16 p7, p5, 0x180

    .line 248
    const/16 v1, 0x100

    .line 250
    if-ne p7, v1, :cond_12

    .line 252
    invoke-static {p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil;->j(Landroidx/media3/common/m0;)Ljava/lang/String;

    .line 255
    move-result-object p2

    .line 256
    if-eqz p2, :cond_12

    .line 258
    move-object p6, p2

    .line 259
    :cond_12
    move p2, v0

    .line 260
    :goto_a
    iget-object v2, p4, Landroidx/media3/common/t4;->m:Lcom/google/common/collect/k6;

    .line 262
    invoke-virtual {v2}, Ljava/util/AbstractCollection;->size()I

    .line 265
    move-result v2

    .line 266
    if-ge p2, v2, :cond_14

    .line 268
    if-eqz p6, :cond_13

    .line 270
    iget-object v2, p4, Landroidx/media3/common/t4;->m:Lcom/google/common/collect/k6;

    .line 272
    invoke-interface {v2, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 275
    move-result-object v2

    .line 276
    invoke-virtual {p6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 279
    move-result v2

    .line 280
    if-eqz v2, :cond_13

    .line 282
    move p8, p2

    .line 283
    goto :goto_b

    .line 284
    :cond_13
    add-int/lit8 p2, p2, 0x1

    .line 286
    goto :goto_a

    .line 287
    :cond_14
    :goto_b
    iput p8, p0, Landroidx/media3/exoplayer/trackselection/o$j;->l:I

    .line 289
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 291
    iget-object p4, p4, Landroidx/media3/common/t4;->n:Lcom/google/common/collect/k6;

    .line 293
    invoke-static {p2, p4}, Landroidx/media3/exoplayer/trackselection/o;->B(Landroidx/media3/common/m0;Lcom/google/common/collect/k6;)I

    .line 296
    move-result p2

    .line 297
    iput p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->p:I

    .line 299
    const/16 p2, 0x80

    .line 301
    if-eq p7, p2, :cond_16

    .line 303
    if-ne p7, v1, :cond_15

    .line 305
    goto :goto_c

    .line 306
    :cond_15
    move p4, v0

    .line 307
    goto :goto_d

    .line 308
    :cond_16
    :goto_c
    move p4, p3

    .line 309
    :goto_d
    iput-boolean p4, p0, Landroidx/media3/exoplayer/trackselection/o$j;->u:Z

    .line 311
    if-ne p7, p2, :cond_17

    .line 313
    move p2, p3

    .line 314
    goto :goto_e

    .line 315
    :cond_17
    move p2, v0

    .line 316
    :goto_e
    iput-boolean p2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->v:Z

    .line 318
    and-int/lit8 p4, p5, 0x40

    .line 320
    const/16 p7, 0x40

    .line 322
    if-ne p4, p7, :cond_18

    .line 324
    move p4, p3

    .line 325
    goto :goto_f

    .line 326
    :cond_18
    move p4, v0

    .line 327
    :goto_f
    iput-boolean p4, p0, Landroidx/media3/exoplayer/trackselection/o$j;->w:Z

    .line 329
    iput-object p6, p0, Landroidx/media3/exoplayer/trackselection/o$j;->z:Ljava/lang/String;

    .line 331
    invoke-static {p6}, Landroidx/media3/exoplayer/trackselection/o;->C(Ljava/lang/String;)I

    .line 334
    move-result p4

    .line 335
    iput p4, p0, Landroidx/media3/exoplayer/trackselection/o$j;->x:I

    .line 337
    if-eqz p2, :cond_19

    .line 339
    iget-object p2, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 341
    iget-object p2, p2, Landroidx/media3/common/m0;->F:Landroidx/media3/common/a0;

    .line 343
    invoke-static {p2}, Landroidx/media3/common/a0;->m(Landroidx/media3/common/a0;)Z

    .line 346
    move-result p2

    .line 347
    if-eqz p2, :cond_19

    .line 349
    goto :goto_10

    .line 350
    :cond_19
    move p3, v0

    .line 351
    :goto_10
    iput-boolean p3, p0, Landroidx/media3/exoplayer/trackselection/o$j;->y:Z

    .line 353
    invoke-direct {p0, p5, p1}, Landroidx/media3/exoplayer/trackselection/o$j;->i(II)I

    .line 356
    move-result p1

    .line 357
    iput p1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->t:I

    .line 359
    return-void
.end method

.method public static synthetic c(Landroidx/media3/exoplayer/trackselection/o$j;Landroidx/media3/exoplayer/trackselection/o$j;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$j;->f(Landroidx/media3/exoplayer/trackselection/o$j;Landroidx/media3/exoplayer/trackselection/o$j;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static synthetic d(Landroidx/media3/exoplayer/trackselection/o$j;Landroidx/media3/exoplayer/trackselection/o$j;)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$j;->e(Landroidx/media3/exoplayer/trackselection/o$j;Landroidx/media3/exoplayer/trackselection/o$j;)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static e(Landroidx/media3/exoplayer/trackselection/o$j;Landroidx/media3/exoplayer/trackselection/o$j;)I
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/n3;->n()Lcom/google/common/collect/n3;

    .line 4
    move-result-object v0

    .line 5
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->h:Z

    .line 7
    iget-boolean v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->h:Z

    .line 9
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 12
    move-result-object v0

    .line 13
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->m:I

    .line 15
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 18
    move-result-object v1

    .line 19
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->m:I

    .line 21
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 24
    move-result-object v2

    .line 25
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 32
    move-result-object v3

    .line 33
    invoke-virtual {v0, v1, v2, v3}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 36
    move-result-object v0

    .line 37
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->n:I

    .line 39
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->n:I

    .line 41
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 44
    move-result-object v0

    .line 45
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->o:I

    .line 47
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->o:I

    .line 49
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 52
    move-result-object v0

    .line 53
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->p:I

    .line 55
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 58
    move-result-object v1

    .line 59
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->p:I

    .line 61
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    move-result-object v2

    .line 65
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 68
    move-result-object v3

    .line 69
    invoke-virtual {v3}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 72
    move-result-object v3

    .line 73
    invoke-virtual {v0, v1, v2, v3}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 76
    move-result-object v0

    .line 77
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->q:Z

    .line 79
    iget-boolean v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->q:Z

    .line 81
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 84
    move-result-object v0

    .line 85
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->r:I

    .line 87
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->r:I

    .line 89
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 92
    move-result-object v0

    .line 93
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->i:Z

    .line 95
    iget-boolean v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->i:Z

    .line 97
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 100
    move-result-object v0

    .line 101
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->e:Z

    .line 103
    iget-boolean v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->e:Z

    .line 105
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 108
    move-result-object v0

    .line 109
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->g:Z

    .line 111
    iget-boolean v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->g:Z

    .line 113
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 116
    move-result-object v0

    .line 117
    iget v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->l:I

    .line 119
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 122
    move-result-object v1

    .line 123
    iget v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->l:I

    .line 125
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 128
    move-result-object v2

    .line 129
    invoke-static {}, Lcom/google/common/collect/z8;->c0()Lcom/google/common/collect/z8;

    .line 132
    move-result-object v3

    .line 133
    invoke-virtual {v3}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 136
    move-result-object v3

    .line 137
    invoke-virtual {v0, v1, v2, v3}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 140
    move-result-object v0

    .line 141
    iget-boolean v1, p0, Landroidx/media3/exoplayer/trackselection/o$j;->u:Z

    .line 143
    iget-boolean v2, p1, Landroidx/media3/exoplayer/trackselection/o$j;->u:Z

    .line 145
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 148
    move-result-object v0

    .line 149
    iget-boolean p0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->w:Z

    .line 151
    iget-boolean p1, p1, Landroidx/media3/exoplayer/trackselection/o$j;->w:Z

    .line 153
    invoke-virtual {v0, p0, p1}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 156
    move-result-object p0

    .line 157
    invoke-virtual {p0}, Lcom/google/common/collect/n3;->m()I

    .line 160
    move-result p0

    .line 161
    return p0
.end method

.method private static f(Landroidx/media3/exoplayer/trackselection/o$j;Landroidx/media3/exoplayer/trackselection/o$j;)I
    .locals 5

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->h:Z

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o;->D()Lcom/google/common/collect/z8;

    .line 12
    move-result-object v0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o;->D()Lcom/google/common/collect/z8;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {v0}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 21
    move-result-object v0

    .line 22
    :goto_0
    invoke-static {}, Lcom/google/common/collect/n3;->n()Lcom/google/common/collect/n3;

    .line 25
    move-result-object v1

    .line 26
    iget-object v2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->f:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 28
    iget-boolean v2, v2, Landroidx/media3/common/t4;->F:Z

    .line 30
    if-eqz v2, :cond_1

    .line 32
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->j:I

    .line 34
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object v2

    .line 38
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$j;->j:I

    .line 40
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 43
    move-result-object v3

    .line 44
    invoke-static {}, Landroidx/media3/exoplayer/trackselection/o;->D()Lcom/google/common/collect/z8;

    .line 47
    move-result-object v4

    .line 48
    invoke-virtual {v4}, Lcom/google/common/collect/z8;->l0()Lcom/google/common/collect/z8;

    .line 51
    move-result-object v4

    .line 52
    invoke-virtual {v1, v2, v3, v4}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 55
    move-result-object v1

    .line 56
    :cond_1
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->y:Z

    .line 58
    iget-boolean v3, p1, Landroidx/media3/exoplayer/trackselection/o$j;->y:Z

    .line 60
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 63
    move-result-object v1

    .line 64
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->k:I

    .line 66
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 69
    move-result-object v2

    .line 70
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$j;->k:I

    .line 72
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 75
    move-result-object v3

    .line 76
    invoke-virtual {v1, v2, v3, v0}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 79
    move-result-object v1

    .line 80
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->u:Z

    .line 82
    if-eqz v2, :cond_2

    .line 84
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->w:Z

    .line 86
    if-eqz v2, :cond_2

    .line 88
    iget v2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->x:I

    .line 90
    iget v3, p1, Landroidx/media3/exoplayer/trackselection/o$j;->x:I

    .line 92
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 95
    move-result-object v1

    .line 96
    :cond_2
    iget-boolean v2, p0, Landroidx/media3/exoplayer/trackselection/o$j;->v:Z

    .line 98
    iget-boolean v3, p1, Landroidx/media3/exoplayer/trackselection/o$j;->v:Z

    .line 100
    invoke-virtual {v1, v2, v3}, Lcom/google/common/collect/n3;->k(ZZ)Lcom/google/common/collect/n3;

    .line 103
    move-result-object v1

    .line 104
    iget p0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->j:I

    .line 106
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 109
    move-result-object p0

    .line 110
    iget p1, p1, Landroidx/media3/exoplayer/trackselection/o$j;->j:I

    .line 112
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 115
    move-result-object p1

    .line 116
    invoke-virtual {v1, p0, p1, v0}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 119
    move-result-object p0

    .line 120
    invoke-virtual {p0}, Lcom/google/common/collect/n3;->m()I

    .line 123
    move-result p0

    .line 124
    return p0
.end method

.method public static g(Ljava/util/List;Ljava/util/List;)I
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/o$j;",
            ">;",
            "Ljava/util/List<",
            "Landroidx/media3/exoplayer/trackselection/o$j;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/collect/n3;->n()Lcom/google/common/collect/n3;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/media3/exoplayer/trackselection/t;

    .line 7
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 10
    invoke-static {p0, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    check-cast v1, Landroidx/media3/exoplayer/trackselection/o$j;

    .line 16
    new-instance v2, Landroidx/media3/exoplayer/trackselection/t;

    .line 18
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 21
    invoke-static {p1, v2}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Landroidx/media3/exoplayer/trackselection/o$j;

    .line 27
    new-instance v3, Landroidx/media3/exoplayer/trackselection/t;

    .line 29
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 32
    invoke-virtual {v0, v1, v2, v3}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 35
    move-result-object v0

    .line 36
    invoke-interface {p0}, Ljava/util/List;->size()I

    .line 39
    move-result v1

    .line 40
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 43
    move-result v2

    .line 44
    invoke-virtual {v0, v1, v2}, Lcom/google/common/collect/n3;->f(II)Lcom/google/common/collect/n3;

    .line 47
    move-result-object v0

    .line 48
    new-instance v1, Landroidx/media3/exoplayer/trackselection/u;

    .line 50
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 53
    invoke-static {p0, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 56
    move-result-object p0

    .line 57
    check-cast p0, Landroidx/media3/exoplayer/trackselection/o$j;

    .line 59
    new-instance v1, Landroidx/media3/exoplayer/trackselection/u;

    .line 61
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 64
    invoke-static {p1, v1}, Ljava/util/Collections;->max(Ljava/util/Collection;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    check-cast p1, Landroidx/media3/exoplayer/trackselection/o$j;

    .line 70
    new-instance v1, Landroidx/media3/exoplayer/trackselection/u;

    .line 72
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 75
    invoke-virtual {v0, p0, p1, v1}, Lcom/google/common/collect/n3;->j(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;)Lcom/google/common/collect/n3;

    .line 78
    move-result-object p0

    .line 79
    invoke-virtual {p0}, Lcom/google/common/collect/n3;->m()I

    .line 82
    move-result p0

    .line 83
    return p0
.end method

.method public static h(ILandroidx/media3/common/q4;Landroidx/media3/exoplayer/trackselection/o$e;[ILjava/lang/String;ILandroid/graphics/Point;)Lcom/google/common/collect/k6;
    .locals 12
    .param p4    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p6    # Landroid/graphics/Point;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Landroidx/media3/common/q4;",
            "Landroidx/media3/exoplayer/trackselection/o$e;",
            "[I",
            "Ljava/lang/String;",
            "I",
            "Landroid/graphics/Point;",
            ")",
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/exoplayer/trackselection/o$j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p6

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget v1, v0, Landroid/graphics/Point;->x:I

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    iget v1, p2, Landroidx/media3/common/t4;->i:I

    .line 10
    :goto_0
    if-eqz v0, :cond_1

    .line 12
    iget v0, v0, Landroid/graphics/Point;->y:I

    .line 14
    goto :goto_1

    .line 15
    :cond_1
    iget v0, p2, Landroidx/media3/common/t4;->j:I

    .line 17
    :goto_1
    iget-boolean v2, p2, Landroidx/media3/common/t4;->l:Z

    .line 19
    invoke-static {p1, v1, v0, v2}, Landroidx/media3/exoplayer/trackselection/o;->z(Landroidx/media3/common/q4;IIZ)I

    .line 22
    move-result v0

    .line 23
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    .line 26
    move-result-object v1

    .line 27
    const/4 v2, 0x0

    .line 28
    move v6, v2

    .line 29
    :goto_2
    iget v3, p1, Landroidx/media3/common/q4;->a:I

    .line 31
    if-ge v6, v3, :cond_4

    .line 33
    invoke-virtual {p1, v6}, Landroidx/media3/common/q4;->c(I)Landroidx/media3/common/m0;

    .line 36
    move-result-object v3

    .line 37
    invoke-virtual {v3}, Landroidx/media3/common/m0;->g()I

    .line 40
    move-result v3

    .line 41
    const v4, 0x7fffffff

    .line 44
    if-eq v0, v4, :cond_3

    .line 46
    const/4 v4, -0x1

    .line 47
    if-eq v3, v4, :cond_2

    .line 49
    if-gt v3, v0, :cond_2

    .line 51
    goto :goto_3

    .line 52
    :cond_2
    move v11, v2

    .line 53
    goto :goto_4

    .line 54
    :cond_3
    :goto_3
    const/4 v3, 0x1

    .line 55
    move v11, v3

    .line 56
    :goto_4
    new-instance v3, Landroidx/media3/exoplayer/trackselection/o$j;

    .line 58
    aget v8, p3, v6

    .line 60
    move v4, p0

    .line 61
    move-object v5, p1

    .line 62
    move-object v7, p2

    .line 63
    move-object/from16 v9, p4

    .line 65
    move/from16 v10, p5

    .line 67
    invoke-direct/range {v3 .. v11}, Landroidx/media3/exoplayer/trackselection/o$j;-><init>(ILandroidx/media3/common/q4;ILandroidx/media3/exoplayer/trackselection/o$e;ILjava/lang/String;IZ)V

    .line 70
    invoke-virtual {v1, v3}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    .line 73
    add-int/lit8 v6, v6, 0x1

    .line 75
    goto :goto_2

    .line 76
    :cond_4
    invoke-virtual {v1}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    .line 79
    move-result-object p0

    .line 80
    return-object p0
.end method

.method private i(II)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 3
    iget v0, v0, Landroidx/media3/common/m0;->f:I

    .line 5
    and-int/lit16 v0, v0, 0x4000

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->f:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 13
    iget-boolean v0, v0, Landroidx/media3/exoplayer/trackselection/o$e;->J0:Z

    .line 15
    invoke-static {p1, v0}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_1

    .line 21
    return v1

    .line 22
    :cond_1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->e:Z

    .line 24
    if-nez v0, :cond_2

    .line 26
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->f:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 28
    iget-boolean v0, v0, Landroidx/media3/exoplayer/trackselection/o$e;->y0:Z

    .line 30
    if-nez v0, :cond_2

    .line 32
    return v1

    .line 33
    :cond_2
    invoke-static {p1, v1}, Landroidx/media3/exoplayer/i5;->D(IZ)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 39
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->g:Z

    .line 41
    if-eqz v0, :cond_3

    .line 43
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->e:Z

    .line 45
    if-eqz v0, :cond_3

    .line 47
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$i;->d:Landroidx/media3/common/m0;

    .line 49
    iget v0, v0, Landroidx/media3/common/m0;->j:I

    .line 51
    const/4 v1, -0x1

    .line 52
    if-eq v0, v1, :cond_3

    .line 54
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->f:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 56
    iget-boolean v1, v0, Landroidx/media3/common/t4;->G:Z

    .line 58
    if-nez v1, :cond_3

    .line 60
    iget-boolean v0, v0, Landroidx/media3/common/t4;->F:Z

    .line 62
    if-nez v0, :cond_3

    .line 64
    and-int/2addr p1, p2

    .line 65
    if-eqz p1, :cond_3

    .line 67
    const/4 p1, 0x2

    .line 68
    return p1

    .line 69
    :cond_3
    const/4 p1, 0x1

    .line 70
    return p1
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->t:I

    .line 3
    return v0
.end method

.method public bridge synthetic b(Landroidx/media3/exoplayer/trackselection/o$i;)Z
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/media3/exoplayer/trackselection/o$j;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/exoplayer/trackselection/o$j;->j(Landroidx/media3/exoplayer/trackselection/o$j;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public j(Landroidx/media3/exoplayer/trackselection/o$j;)Z
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->s:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->z:Ljava/lang/String;

    .line 7
    iget-object v1, p1, Landroidx/media3/exoplayer/trackselection/o$j;->z:Ljava/lang/String;

    .line 9
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_1

    .line 15
    :cond_0
    iget-object v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->f:Landroidx/media3/exoplayer/trackselection/o$e;

    .line 17
    iget-boolean v0, v0, Landroidx/media3/exoplayer/trackselection/o$e;->B0:Z

    .line 19
    if-nez v0, :cond_2

    .line 21
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->u:Z

    .line 23
    iget-boolean v1, p1, Landroidx/media3/exoplayer/trackselection/o$j;->u:Z

    .line 25
    if-ne v0, v1, :cond_1

    .line 27
    iget-boolean v0, p0, Landroidx/media3/exoplayer/trackselection/o$j;->w:Z

    .line 29
    iget-boolean p1, p1, Landroidx/media3/exoplayer/trackselection/o$j;->w:Z

    .line 31
    if-ne v0, p1, :cond_1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const/4 p1, 0x0

    .line 35
    return p1

    .line 36
    :cond_2
    :goto_0
    const/4 p1, 0x1

    .line 37
    return p1
.end method
