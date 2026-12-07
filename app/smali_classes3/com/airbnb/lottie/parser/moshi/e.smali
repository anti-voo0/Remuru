.class final Lcom/airbnb/lottie/parser/moshi/e;
.super Lcom/airbnb/lottie/parser/moshi/c;
.source "JsonUtf8Reader.java"


# static fields
.field private static final A:I = 0x7

.field private static final B:I = 0x8

.field private static final C:I = 0x9

.field private static final D:I = 0xa

.field private static final E:I = 0xb

.field private static final F:I = 0xc

.field private static final G:I = 0xd

.field private static final H:I = 0xe

.field private static final I:I = 0xf

.field private static final L:I = 0x10

.field private static final M:I = 0x11

.field private static final Q:I = 0x12

.field private static final Q1:I = 0x5

.field private static final X:I = 0x0

.field private static final Y:I = 0x1

.field private static final Z:I = 0x2

.field private static final n:J = -0xcccccccccccccccL

.field private static final o:Lokio/o;

.field private static final p:Lokio/o;

.field private static final p0:I = 0x3

.field private static final p1:I = 0x4

.field private static final p2:I = 0x6

.field private static final q:Lokio/o;

.field private static final r:Lokio/o;

.field private static final s:Lokio/o;

.field private static final t:I = 0x0

.field private static final u:I = 0x1

.field private static final v:I = 0x2

.field private static final w:I = 0x3

.field private static final w2:I = 0x7

.field private static final x:I = 0x4

.field private static final y:I = 0x5

.field private static final z:I = 0x6


# instance fields
.field private final h:Lokio/n;

.field private final i:Lokio/l;

.field private j:I

.field private k:J

.field private l:I

.field private m:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "\'\\"

    .line 3
    invoke-static {v0}, Lokio/o;->m(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/e;->o:Lokio/o;

    .line 9
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 11
    const-string v1, "\"\\"

    .line 13
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 16
    move-result-object v1

    .line 17
    sput-object v1, Lcom/airbnb/lottie/parser/moshi/e;->p:Lokio/o;

    .line 19
    const-string v1, "{}[]:, \n\t\r\u000c/\\;#="

    .line 21
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 24
    move-result-object v1

    .line 25
    sput-object v1, Lcom/airbnb/lottie/parser/moshi/e;->q:Lokio/o;

    .line 27
    const-string v1, "\n\r"

    .line 29
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 32
    move-result-object v1

    .line 33
    sput-object v1, Lcom/airbnb/lottie/parser/moshi/e;->r:Lokio/o;

    .line 35
    const-string v1, "*/"

    .line 37
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/airbnb/lottie/parser/moshi/e;->s:Lokio/o;

    .line 43
    return-void
.end method

.method constructor <init>(Lokio/n;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/c;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 7
    if-eqz p1, :cond_0

    .line 9
    iput-object p1, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 11
    invoke-interface {p1}, Lokio/n;->buffer()Lokio/l;

    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 17
    const/4 p1, 0x6

    .line 18
    invoke-virtual {p0, p1}, Lcom/airbnb/lottie/parser/moshi/c;->t(I)V

    .line 21
    return-void

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 24
    const-string v0, "source == null"

    .line 26
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1
.end method

.method private A()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->e:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const-string v0, "Use JsonReader.setLenient(true) to accept malformed JSON"

    .line 8
    invoke-virtual {p0, v0}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 11
    const/4 v0, 0x0

    .line 12
    throw v0
.end method

.method private C()I
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/c;->b:[I

    .line 5
    iget v2, v0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 7
    add-int/lit8 v3, v2, -0x1

    .line 9
    aget v3, v1, v3

    .line 11
    const/16 v5, 0x22

    .line 13
    const/16 v6, 0x8

    .line 15
    const-wide/16 v7, 0x0

    .line 17
    const/4 v9, 0x3

    .line 18
    const/16 v10, 0x5d

    .line 20
    const/4 v11, 0x7

    .line 21
    const/16 v12, 0x3b

    .line 23
    const/16 v13, 0x2c

    .line 25
    const/4 v14, 0x4

    .line 26
    const/4 v15, 0x2

    .line 27
    const/16 v16, 0x0

    .line 29
    const/4 v4, 0x1

    .line 30
    if-ne v3, v4, :cond_0

    .line 32
    sub-int/2addr v2, v4

    .line 33
    aput v15, v1, v2

    .line 35
    goto/16 :goto_0

    .line 37
    :cond_0
    if-ne v3, v15, :cond_3

    .line 39
    invoke-direct {v0, v4}, Lcom/airbnb/lottie/parser/moshi/e;->K(Z)I

    .line 42
    move-result v1

    .line 43
    iget-object v2, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 45
    invoke-virtual {v2}, Lokio/l;->readByte()B

    .line 48
    if-eq v1, v13, :cond_a

    .line 50
    if-eq v1, v12, :cond_2

    .line 52
    if-ne v1, v10, :cond_1

    .line 54
    iput v14, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 56
    return v14

    .line 57
    :cond_1
    const-string v1, "Unterminated array"

    .line 59
    invoke-virtual {v0, v1}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 62
    throw v16

    .line 63
    :cond_2
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 66
    goto :goto_0

    .line 67
    :cond_3
    const/4 v15, 0x5

    .line 68
    if-eq v3, v9, :cond_17

    .line 70
    if-ne v3, v15, :cond_4

    .line 72
    goto/16 :goto_2

    .line 74
    :cond_4
    if-ne v3, v14, :cond_6

    .line 76
    sub-int/2addr v2, v4

    .line 77
    aput v15, v1, v2

    .line 79
    invoke-direct {v0, v4}, Lcom/airbnb/lottie/parser/moshi/e;->K(Z)I

    .line 82
    move-result v1

    .line 83
    iget-object v2, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 85
    invoke-virtual {v2}, Lokio/l;->readByte()B

    .line 88
    const/16 v2, 0x3a

    .line 90
    if-eq v1, v2, :cond_a

    .line 92
    const/16 v2, 0x3d

    .line 94
    if-ne v1, v2, :cond_5

    .line 96
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 99
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 101
    const-wide/16 v14, 0x1

    .line 103
    invoke-interface {v1, v14, v15}, Lokio/n;->request(J)Z

    .line 106
    move-result v1

    .line 107
    if-eqz v1, :cond_a

    .line 109
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 111
    invoke-virtual {v1, v7, v8}, Lokio/l;->y(J)B

    .line 114
    move-result v1

    .line 115
    const/16 v2, 0x3e

    .line 117
    if-ne v1, v2, :cond_a

    .line 119
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 121
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 124
    goto :goto_0

    .line 125
    :cond_5
    const-string v1, "Expected \':\'"

    .line 127
    invoke-virtual {v0, v1}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 130
    throw v16

    .line 131
    :cond_6
    const/4 v14, 0x6

    .line 132
    if-ne v3, v14, :cond_7

    .line 134
    sub-int/2addr v2, v4

    .line 135
    aput v11, v1, v2

    .line 137
    goto :goto_0

    .line 138
    :cond_7
    if-ne v3, v11, :cond_9

    .line 140
    const/4 v1, 0x0

    .line 141
    invoke-direct {v0, v1}, Lcom/airbnb/lottie/parser/moshi/e;->K(Z)I

    .line 144
    move-result v1

    .line 145
    const/4 v2, -0x1

    .line 146
    if-ne v1, v2, :cond_8

    .line 148
    const/16 v1, 0x12

    .line 150
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 152
    return v1

    .line 153
    :cond_8
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 156
    goto :goto_0

    .line 157
    :cond_9
    if-eq v3, v6, :cond_16

    .line 159
    :cond_a
    :goto_0
    invoke-direct {v0, v4}, Lcom/airbnb/lottie/parser/moshi/e;->K(Z)I

    .line 162
    move-result v1

    .line 163
    if-eq v1, v5, :cond_15

    .line 165
    const/16 v2, 0x27

    .line 167
    if-eq v1, v2, :cond_14

    .line 169
    if-eq v1, v13, :cond_11

    .line 171
    if-eq v1, v12, :cond_11

    .line 173
    const/16 v2, 0x5b

    .line 175
    if-eq v1, v2, :cond_10

    .line 177
    if-eq v1, v10, :cond_f

    .line 179
    const/16 v2, 0x7b

    .line 181
    if-eq v1, v2, :cond_e

    .line 183
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->P()I

    .line 186
    move-result v1

    .line 187
    if-eqz v1, :cond_b

    .line 189
    return v1

    .line 190
    :cond_b
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->Q()I

    .line 193
    move-result v1

    .line 194
    if-eqz v1, :cond_c

    .line 196
    return v1

    .line 197
    :cond_c
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 199
    invoke-virtual {v1, v7, v8}, Lokio/l;->y(J)B

    .line 202
    move-result v1

    .line 203
    invoke-direct {v0, v1}, Lcom/airbnb/lottie/parser/moshi/e;->H(I)Z

    .line 206
    move-result v1

    .line 207
    if-eqz v1, :cond_d

    .line 209
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 212
    const/16 v1, 0xa

    .line 214
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 216
    return v1

    .line 217
    :cond_d
    const-string v1, "Expected value"

    .line 219
    invoke-virtual {v0, v1}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 222
    throw v16

    .line 223
    :cond_e
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 225
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 228
    iput v4, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 230
    return v4

    .line 231
    :cond_f
    if-ne v3, v4, :cond_11

    .line 233
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 235
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 238
    const/4 v1, 0x4

    .line 239
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 241
    return v1

    .line 242
    :cond_10
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 244
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 247
    iput v9, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 249
    return v9

    .line 250
    :cond_11
    if-eq v3, v4, :cond_13

    .line 252
    const/4 v1, 0x2

    .line 253
    if-ne v3, v1, :cond_12

    .line 255
    goto :goto_1

    .line 256
    :cond_12
    const-string v1, "Unexpected value"

    .line 258
    invoke-virtual {v0, v1}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 261
    throw v16

    .line 262
    :cond_13
    :goto_1
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 265
    iput v11, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 267
    return v11

    .line 268
    :cond_14
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 271
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 273
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 276
    iput v6, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 278
    return v6

    .line 279
    :cond_15
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 281
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 284
    const/16 v1, 0x9

    .line 286
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 288
    return v1

    .line 289
    :cond_16
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 291
    const-string v2, "JsonReader is closed"

    .line 293
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 296
    throw v1

    .line 297
    :cond_17
    :goto_2
    sub-int/2addr v2, v4

    .line 298
    const/16 v17, 0x4

    .line 300
    aput v17, v1, v2

    .line 302
    const/16 v1, 0x7d

    .line 304
    if-ne v3, v15, :cond_1a

    .line 306
    invoke-direct {v0, v4}, Lcom/airbnb/lottie/parser/moshi/e;->K(Z)I

    .line 309
    move-result v2

    .line 310
    iget-object v6, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 312
    invoke-virtual {v6}, Lokio/l;->readByte()B

    .line 315
    if-eq v2, v13, :cond_1a

    .line 317
    if-eq v2, v12, :cond_19

    .line 319
    if-ne v2, v1, :cond_18

    .line 321
    const/4 v1, 0x2

    .line 322
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 324
    return v1

    .line 325
    :cond_18
    const-string v1, "Unterminated object"

    .line 327
    invoke-virtual {v0, v1}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 330
    throw v16

    .line 331
    :cond_19
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 334
    :cond_1a
    invoke-direct {v0, v4}, Lcom/airbnb/lottie/parser/moshi/e;->K(Z)I

    .line 337
    move-result v2

    .line 338
    if-eq v2, v5, :cond_1f

    .line 340
    const/16 v4, 0x27

    .line 342
    if-eq v2, v4, :cond_1e

    .line 344
    const-string v4, "Expected name"

    .line 346
    if-eq v2, v1, :cond_1c

    .line 348
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 351
    int-to-char v1, v2

    .line 352
    invoke-direct {v0, v1}, Lcom/airbnb/lottie/parser/moshi/e;->H(I)Z

    .line 355
    move-result v1

    .line 356
    if-eqz v1, :cond_1b

    .line 358
    const/16 v1, 0xe

    .line 360
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 362
    return v1

    .line 363
    :cond_1b
    invoke-virtual {v0, v4}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 366
    throw v16

    .line 367
    :cond_1c
    if-eq v3, v15, :cond_1d

    .line 369
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 371
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 374
    const/4 v1, 0x2

    .line 375
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 377
    return v1

    .line 378
    :cond_1d
    invoke-virtual {v0, v4}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 381
    throw v16

    .line 382
    :cond_1e
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 384
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 387
    invoke-direct {v0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 390
    const/16 v1, 0xc

    .line 392
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 394
    return v1

    .line 395
    :cond_1f
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 397
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 400
    const/16 v1, 0xd

    .line 402
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 404
    return v1
.end method

.method private D(Ljava/lang/String;Lcom/airbnb/lottie/parser/moshi/c$a;)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p2, Lcom/airbnb/lottie/parser/moshi/c$a;->a:[Ljava/lang/String;

    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    move v2, v1

    .line 6
    :goto_0
    if-ge v2, v0, :cond_1

    .line 8
    iget-object v3, p2, Lcom/airbnb/lottie/parser/moshi/c$a;->a:[Ljava/lang/String;

    .line 10
    aget-object v3, v3, v2

    .line 12
    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    move-result v3

    .line 16
    if-eqz v3, :cond_0

    .line 18
    iput v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 20
    iget-object p2, p0, Lcom/airbnb/lottie/parser/moshi/c;->c:[Ljava/lang/String;

    .line 22
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 24
    add-int/lit8 v0, v0, -0x1

    .line 26
    aput-object p1, p2, v0

    .line 28
    return v2

    .line 29
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const/4 p1, -0x1

    .line 33
    return p1
.end method

.method private H(I)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x9

    .line 3
    if-eq p1, v0, :cond_1

    .line 5
    const/16 v0, 0xa

    .line 7
    if-eq p1, v0, :cond_1

    .line 9
    const/16 v0, 0xc

    .line 11
    if-eq p1, v0, :cond_1

    .line 13
    const/16 v0, 0xd

    .line 15
    if-eq p1, v0, :cond_1

    .line 17
    const/16 v0, 0x20

    .line 19
    if-eq p1, v0, :cond_1

    .line 21
    const/16 v0, 0x23

    .line 23
    if-eq p1, v0, :cond_0

    .line 25
    const/16 v0, 0x2c

    .line 27
    if-eq p1, v0, :cond_1

    .line 29
    const/16 v0, 0x2f

    .line 31
    if-eq p1, v0, :cond_0

    .line 33
    const/16 v0, 0x3d

    .line 35
    if-eq p1, v0, :cond_0

    .line 37
    const/16 v0, 0x7b

    .line 39
    if-eq p1, v0, :cond_1

    .line 41
    const/16 v0, 0x7d

    .line 43
    if-eq p1, v0, :cond_1

    .line 45
    const/16 v0, 0x3a

    .line 47
    if-eq p1, v0, :cond_1

    .line 49
    const/16 v0, 0x3b

    .line 51
    if-eq p1, v0, :cond_0

    .line 53
    packed-switch p1, :pswitch_data_0

    .line 56
    const/4 p1, 0x1

    .line 57
    return p1

    .line 58
    :cond_0
    :pswitch_0
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 61
    :cond_1
    :pswitch_1
    const/4 p1, 0x0

    .line 62
    return p1

    .line 53
    :pswitch_data_0
    .packed-switch 0x5b
        :pswitch_1
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method private K(Z)I
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    move v1, v0

    .line 3
    :goto_1
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 5
    add-int/lit8 v3, v1, 0x1

    .line 7
    int-to-long v4, v3

    .line 8
    invoke-interface {v2, v4, v5}, Lokio/n;->request(J)Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_8

    .line 14
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 16
    int-to-long v4, v1

    .line 17
    invoke-virtual {v2, v4, v5}, Lokio/l;->y(J)B

    .line 20
    move-result v2

    .line 21
    const/16 v4, 0xa

    .line 23
    if-eq v2, v4, :cond_7

    .line 25
    const/16 v4, 0x20

    .line 27
    if-eq v2, v4, :cond_7

    .line 29
    const/16 v4, 0xd

    .line 31
    if-eq v2, v4, :cond_7

    .line 33
    const/16 v4, 0x9

    .line 35
    if-ne v2, v4, :cond_0

    .line 37
    goto :goto_3

    .line 38
    :cond_0
    iget-object v3, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 40
    int-to-long v4, v1

    .line 41
    invoke-virtual {v3, v4, v5}, Lokio/l;->skip(J)V

    .line 44
    const/16 v1, 0x2f

    .line 46
    if-ne v2, v1, :cond_5

    .line 48
    iget-object v3, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 50
    const-wide/16 v4, 0x2

    .line 52
    invoke-interface {v3, v4, v5}, Lokio/n;->request(J)Z

    .line 55
    move-result v3

    .line 56
    if-nez v3, :cond_1

    .line 58
    goto :goto_2

    .line 59
    :cond_1
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 62
    iget-object v3, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 64
    const-wide/16 v4, 0x1

    .line 66
    invoke-virtual {v3, v4, v5}, Lokio/l;->y(J)B

    .line 69
    move-result v3

    .line 70
    const/16 v4, 0x2a

    .line 72
    if-eq v3, v4, :cond_3

    .line 74
    if-eq v3, v1, :cond_2

    .line 76
    goto :goto_2

    .line 77
    :cond_2
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 79
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 82
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 84
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 87
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->W()V

    .line 90
    goto :goto_0

    .line 91
    :cond_3
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 93
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 96
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 98
    invoke-virtual {v1}, Lokio/l;->readByte()B

    .line 101
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->V()Z

    .line 104
    move-result v1

    .line 105
    if-eqz v1, :cond_4

    .line 107
    goto :goto_0

    .line 108
    :cond_4
    const-string p1, "Unterminated comment"

    .line 110
    invoke-virtual {p0, p1}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 113
    const/4 p1, 0x0

    .line 114
    throw p1

    .line 115
    :cond_5
    const/16 v1, 0x23

    .line 117
    if-ne v2, v1, :cond_6

    .line 119
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->A()V

    .line 122
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->W()V

    .line 125
    goto :goto_0

    .line 126
    :cond_6
    :goto_2
    return v2

    .line 127
    :cond_7
    :goto_3
    move v1, v3

    .line 128
    goto :goto_1

    .line 129
    :cond_8
    if-nez p1, :cond_9

    .line 131
    const/4 p1, -0x1

    .line 132
    return p1

    .line 133
    :cond_9
    new-instance p1, Ljava/io/EOFException;

    .line 135
    const-string v0, "End of input"

    .line 137
    invoke-direct {p1, v0}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 140
    throw p1
.end method

.method private L(Lokio/o;)Ljava/lang/String;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move-object v1, v0

    .line 3
    :goto_0
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 5
    invoke-interface {v2, p1}, Lokio/n;->P0(Lokio/o;)J

    .line 8
    move-result-wide v2

    .line 9
    const-wide/16 v4, -0x1

    .line 11
    cmp-long v4, v2, v4

    .line 13
    if-eqz v4, :cond_3

    .line 15
    iget-object v4, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 17
    invoke-virtual {v4, v2, v3}, Lokio/l;->y(J)B

    .line 20
    move-result v4

    .line 21
    const/16 v5, 0x5c

    .line 23
    if-ne v4, v5, :cond_1

    .line 25
    if-nez v1, :cond_0

    .line 27
    new-instance v1, Ljava/lang/StringBuilder;

    .line 29
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 32
    :cond_0
    iget-object v4, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 34
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 37
    sget-object v5, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 39
    invoke-virtual {v4, v2, v3, v5}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 48
    invoke-virtual {v2}, Lokio/l;->readByte()B

    .line 51
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->R()C

    .line 54
    move-result v2

    .line 55
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 58
    goto :goto_0

    .line 59
    :cond_1
    if-nez v1, :cond_2

    .line 61
    iget-object p1, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 63
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    sget-object v0, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 68
    invoke-virtual {p1, v2, v3, v0}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 74
    invoke-virtual {v0}, Lokio/l;->readByte()B

    .line 77
    return-object p1

    .line 78
    :cond_2
    iget-object p1, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    sget-object v0, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 85
    invoke-virtual {p1, v2, v3, v0}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 88
    move-result-object p1

    .line 89
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 92
    iget-object p1, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 94
    invoke-virtual {p1}, Lokio/l;->readByte()B

    .line 97
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    move-result-object p1

    .line 101
    return-object p1

    .line 102
    :cond_3
    const-string p1, "Unterminated string"

    .line 104
    invoke-virtual {p0, p1}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 107
    throw v0
.end method

.method private N()Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 3
    sget-object v1, Lcom/airbnb/lottie/parser/moshi/e;->q:Lokio/o;

    .line 5
    invoke-interface {v0, v1}, Lokio/n;->P0(Lokio/o;)J

    .line 8
    move-result-wide v0

    .line 9
    const-wide/16 v2, -0x1

    .line 11
    cmp-long v2, v0, v2

    .line 13
    if-eqz v2, :cond_0

    .line 15
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 17
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    sget-object v3, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 22
    invoke-virtual {v2, v0, v1, v3}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    return-object v0

    .line 27
    :cond_0
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 29
    invoke-virtual {v0}, Lokio/l;->r2()Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    return-object v0
.end method

.method private P()I
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 3
    const-wide/16 v1, 0x0

    .line 5
    invoke-virtual {v0, v1, v2}, Lokio/l;->y(J)B

    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x74

    .line 11
    const/4 v2, 0x0

    .line 12
    if-eq v0, v1, :cond_5

    .line 14
    const/16 v1, 0x54

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    const/16 v1, 0x66

    .line 21
    if-eq v0, v1, :cond_4

    .line 23
    const/16 v1, 0x46

    .line 25
    if-ne v0, v1, :cond_1

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    const/16 v1, 0x6e

    .line 30
    if-eq v0, v1, :cond_3

    .line 32
    const/16 v1, 0x4e

    .line 34
    if-ne v0, v1, :cond_2

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    return v2

    .line 38
    :cond_3
    :goto_0
    const-string v0, "null"

    .line 40
    const-string v1, "NULL"

    .line 42
    const/4 v3, 0x7

    .line 43
    goto :goto_3

    .line 44
    :cond_4
    :goto_1
    const-string v0, "false"

    .line 46
    const-string v1, "FALSE"

    .line 48
    const/4 v3, 0x6

    .line 49
    goto :goto_3

    .line 50
    :cond_5
    :goto_2
    const-string v0, "true"

    .line 52
    const-string v1, "TRUE"

    .line 54
    const/4 v3, 0x5

    .line 55
    :goto_3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    .line 58
    move-result v4

    .line 59
    const/4 v5, 0x1

    .line 60
    :goto_4
    if-ge v5, v4, :cond_8

    .line 62
    iget-object v6, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 64
    add-int/lit8 v7, v5, 0x1

    .line 66
    int-to-long v8, v7

    .line 67
    invoke-interface {v6, v8, v9}, Lokio/n;->request(J)Z

    .line 70
    move-result v6

    .line 71
    if-nez v6, :cond_6

    .line 73
    return v2

    .line 74
    :cond_6
    iget-object v6, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 76
    int-to-long v8, v5

    .line 77
    invoke-virtual {v6, v8, v9}, Lokio/l;->y(J)B

    .line 80
    move-result v6

    .line 81
    invoke-virtual {v0, v5}, Ljava/lang/String;->charAt(I)C

    .line 84
    move-result v8

    .line 85
    if-eq v6, v8, :cond_7

    .line 87
    invoke-virtual {v1, v5}, Ljava/lang/String;->charAt(I)C

    .line 90
    move-result v5

    .line 91
    if-eq v6, v5, :cond_7

    .line 93
    return v2

    .line 94
    :cond_7
    move v5, v7

    .line 95
    goto :goto_4

    .line 96
    :cond_8
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 98
    add-int/lit8 v1, v4, 0x1

    .line 100
    int-to-long v5, v1

    .line 101
    invoke-interface {v0, v5, v6}, Lokio/n;->request(J)Z

    .line 104
    move-result v0

    .line 105
    if-eqz v0, :cond_9

    .line 107
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 109
    int-to-long v5, v4

    .line 110
    invoke-virtual {v0, v5, v6}, Lokio/l;->y(J)B

    .line 113
    move-result v0

    .line 114
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->H(I)Z

    .line 117
    move-result v0

    .line 118
    if-eqz v0, :cond_9

    .line 120
    return v2

    .line 121
    :cond_9
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 123
    int-to-long v1, v4

    .line 124
    invoke-virtual {v0, v1, v2}, Lokio/l;->skip(J)V

    .line 127
    iput v3, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 129
    return v3
.end method

.method private Q()I
    .locals 19
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const/4 v4, 0x1

    .line 4
    move v7, v4

    .line 5
    const/4 v5, 0x0

    .line 6
    const/4 v6, 0x0

    .line 7
    const-wide/16 v8, 0x0

    .line 9
    const/4 v10, 0x0

    .line 10
    :goto_0
    iget-object v11, v0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 12
    add-int/lit8 v12, v5, 0x1

    .line 14
    int-to-long v13, v12

    .line 15
    invoke-interface {v11, v13, v14}, Lokio/n;->request(J)Z

    .line 18
    move-result v11

    .line 19
    const/4 v14, 0x4

    .line 20
    const/4 v15, 0x2

    .line 21
    if-nez v11, :cond_0

    .line 23
    const-wide/16 v16, 0x0

    .line 25
    const/16 v18, 0x0

    .line 27
    goto/16 :goto_5

    .line 29
    :cond_0
    iget-object v11, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 31
    const-wide/16 v16, 0x0

    .line 33
    int-to-long v1, v5

    .line 34
    invoke-virtual {v11, v1, v2}, Lokio/l;->y(J)B

    .line 37
    move-result v1

    .line 38
    const/16 v2, 0x2b

    .line 40
    const/4 v11, 0x6

    .line 41
    const/16 v18, 0x0

    .line 43
    const/4 v3, 0x5

    .line 44
    if-eq v1, v2, :cond_1a

    .line 46
    const/16 v2, 0x45

    .line 48
    if-eq v1, v2, :cond_17

    .line 50
    const/16 v2, 0x65

    .line 52
    if-eq v1, v2, :cond_17

    .line 54
    const/16 v2, 0x2d

    .line 56
    if-eq v1, v2, :cond_14

    .line 58
    const/16 v2, 0x2e

    .line 60
    const/4 v13, 0x3

    .line 61
    if-eq v1, v2, :cond_12

    .line 63
    const/16 v2, 0x30

    .line 65
    if-lt v1, v2, :cond_a

    .line 67
    const/16 v2, 0x39

    .line 69
    if-le v1, v2, :cond_1

    .line 71
    goto :goto_4

    .line 72
    :cond_1
    if-eq v6, v4, :cond_9

    .line 74
    if-nez v6, :cond_2

    .line 76
    goto :goto_3

    .line 77
    :cond_2
    if-ne v6, v15, :cond_6

    .line 79
    cmp-long v2, v8, v16

    .line 81
    if-nez v2, :cond_3

    .line 83
    return v18

    .line 84
    :cond_3
    const-wide/16 v2, 0xa

    .line 86
    mul-long/2addr v2, v8

    .line 87
    add-int/lit8 v1, v1, -0x30

    .line 89
    int-to-long v13, v1

    .line 90
    sub-long/2addr v2, v13

    .line 91
    const-wide v13, -0xcccccccccccccccL

    .line 96
    cmp-long v1, v8, v13

    .line 98
    if-gtz v1, :cond_5

    .line 100
    if-nez v1, :cond_4

    .line 102
    cmp-long v1, v2, v8

    .line 104
    if-gez v1, :cond_4

    .line 106
    goto :goto_1

    .line 107
    :cond_4
    move/from16 v1, v18

    .line 109
    goto :goto_2

    .line 110
    :cond_5
    :goto_1
    move v1, v4

    .line 111
    :goto_2
    and-int/2addr v7, v1

    .line 112
    move-wide v8, v2

    .line 113
    goto/16 :goto_a

    .line 115
    :cond_6
    if-ne v6, v13, :cond_7

    .line 117
    move v6, v14

    .line 118
    goto/16 :goto_a

    .line 120
    :cond_7
    if-eq v6, v3, :cond_8

    .line 122
    if-ne v6, v11, :cond_1b

    .line 124
    :cond_8
    const/4 v6, 0x7

    .line 125
    goto/16 :goto_a

    .line 127
    :cond_9
    :goto_3
    add-int/lit8 v1, v1, -0x30

    .line 129
    neg-int v1, v1

    .line 130
    int-to-long v8, v1

    .line 131
    move v6, v15

    .line 132
    goto/16 :goto_a

    .line 134
    :cond_a
    :goto_4
    invoke-direct {v0, v1}, Lcom/airbnb/lottie/parser/moshi/e;->H(I)Z

    .line 137
    move-result v1

    .line 138
    if-nez v1, :cond_11

    .line 140
    :goto_5
    if-ne v6, v15, :cond_e

    .line 142
    if-eqz v7, :cond_e

    .line 144
    const-wide/high16 v1, -0x8000000000000000L

    .line 146
    cmp-long v1, v8, v1

    .line 148
    if-nez v1, :cond_b

    .line 150
    if-eqz v10, :cond_e

    .line 152
    :cond_b
    cmp-long v1, v8, v16

    .line 154
    if-nez v1, :cond_c

    .line 156
    if-nez v10, :cond_e

    .line 158
    :cond_c
    if-eqz v10, :cond_d

    .line 160
    goto :goto_6

    .line 161
    :cond_d
    neg-long v8, v8

    .line 162
    :goto_6
    iput-wide v8, v0, Lcom/airbnb/lottie/parser/moshi/e;->k:J

    .line 164
    iget-object v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 166
    int-to-long v2, v5

    .line 167
    invoke-virtual {v1, v2, v3}, Lokio/l;->skip(J)V

    .line 170
    const/16 v1, 0x10

    .line 172
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 174
    return v1

    .line 175
    :cond_e
    if-eq v6, v15, :cond_10

    .line 177
    if-eq v6, v14, :cond_10

    .line 179
    const/4 v1, 0x7

    .line 180
    if-ne v6, v1, :cond_f

    .line 182
    goto :goto_7

    .line 183
    :cond_f
    return v18

    .line 184
    :cond_10
    :goto_7
    iput v5, v0, Lcom/airbnb/lottie/parser/moshi/e;->l:I

    .line 186
    const/16 v1, 0x11

    .line 188
    iput v1, v0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 190
    return v1

    .line 191
    :cond_11
    return v18

    .line 192
    :cond_12
    if-ne v6, v15, :cond_13

    .line 194
    move v6, v13

    .line 195
    goto :goto_a

    .line 196
    :cond_13
    return v18

    .line 197
    :cond_14
    if-nez v6, :cond_15

    .line 199
    move v6, v4

    .line 200
    move v10, v6

    .line 201
    goto :goto_a

    .line 202
    :cond_15
    if-ne v6, v3, :cond_16

    .line 204
    :goto_8
    move v6, v11

    .line 205
    goto :goto_a

    .line 206
    :cond_16
    return v18

    .line 207
    :cond_17
    if-eq v6, v15, :cond_19

    .line 209
    if-ne v6, v14, :cond_18

    .line 211
    goto :goto_9

    .line 212
    :cond_18
    return v18

    .line 213
    :cond_19
    :goto_9
    move v6, v3

    .line 214
    goto :goto_a

    .line 215
    :cond_1a
    if-ne v6, v3, :cond_1c

    .line 217
    goto :goto_8

    .line 218
    :cond_1b
    :goto_a
    move v5, v12

    .line 219
    goto/16 :goto_0

    .line 221
    :cond_1c
    return v18
.end method

.method private R()C
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 3
    const-wide/16 v1, 0x1

    .line 5
    invoke-interface {v0, v1, v2}, Lokio/n;->request(J)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_d

    .line 12
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 14
    invoke-virtual {v0}, Lokio/l;->readByte()B

    .line 17
    move-result v0

    .line 18
    const/16 v2, 0xa

    .line 20
    if-eq v0, v2, :cond_c

    .line 22
    const/16 v3, 0x22

    .line 24
    if-eq v0, v3, :cond_c

    .line 26
    const/16 v3, 0x27

    .line 28
    if-eq v0, v3, :cond_c

    .line 30
    const/16 v3, 0x2f

    .line 32
    if-eq v0, v3, :cond_c

    .line 34
    const/16 v3, 0x5c

    .line 36
    if-eq v0, v3, :cond_c

    .line 38
    const/16 v3, 0x62

    .line 40
    if-eq v0, v3, :cond_b

    .line 42
    const/16 v3, 0x66

    .line 44
    if-eq v0, v3, :cond_a

    .line 46
    const/16 v4, 0x6e

    .line 48
    if-eq v0, v4, :cond_9

    .line 50
    const/16 v2, 0x72

    .line 52
    if-eq v0, v2, :cond_8

    .line 54
    const/16 v2, 0x74

    .line 56
    if-eq v0, v2, :cond_7

    .line 58
    const/16 v2, 0x75

    .line 60
    if-eq v0, v2, :cond_1

    .line 62
    iget-boolean v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->e:Z

    .line 64
    if-eqz v2, :cond_0

    .line 66
    int-to-char v0, v0

    .line 67
    return v0

    .line 68
    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    .line 70
    const-string v3, "Invalid escape sequence: \\"

    .line 72
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 75
    int-to-char v0, v0

    .line 76
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 79
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 82
    move-result-object v0

    .line 83
    invoke-virtual {p0, v0}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 86
    throw v1

    .line 87
    :cond_1
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 89
    const-wide/16 v4, 0x4

    .line 91
    invoke-interface {v0, v4, v5}, Lokio/n;->request(J)Z

    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_6

    .line 97
    const/4 v0, 0x0

    .line 98
    move v2, v0

    .line 99
    :goto_0
    const/4 v6, 0x4

    .line 100
    if-ge v0, v6, :cond_5

    .line 102
    iget-object v6, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 104
    int-to-long v7, v0

    .line 105
    invoke-virtual {v6, v7, v8}, Lokio/l;->y(J)B

    .line 108
    move-result v6

    .line 109
    shl-int/lit8 v2, v2, 0x4

    .line 111
    int-to-char v2, v2

    .line 112
    const/16 v7, 0x30

    .line 114
    if-lt v6, v7, :cond_2

    .line 116
    const/16 v7, 0x39

    .line 118
    if-gt v6, v7, :cond_2

    .line 120
    add-int/lit8 v6, v6, -0x30

    .line 122
    :goto_1
    add-int/2addr v6, v2

    .line 123
    int-to-char v2, v6

    .line 124
    goto :goto_2

    .line 125
    :cond_2
    const/16 v7, 0x61

    .line 127
    if-lt v6, v7, :cond_3

    .line 129
    if-gt v6, v3, :cond_3

    .line 131
    add-int/lit8 v6, v6, -0x57

    .line 133
    goto :goto_1

    .line 134
    :cond_3
    const/16 v7, 0x41

    .line 136
    if-lt v6, v7, :cond_4

    .line 138
    const/16 v7, 0x46

    .line 140
    if-gt v6, v7, :cond_4

    .line 142
    add-int/lit8 v6, v6, -0x37

    .line 144
    goto :goto_1

    .line 145
    :goto_2
    add-int/lit8 v0, v0, 0x1

    .line 147
    goto :goto_0

    .line 148
    :cond_4
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 150
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 153
    sget-object v2, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 155
    invoke-virtual {v0, v4, v5, v2}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 158
    move-result-object v0

    .line 159
    const-string v2, "\\u"

    .line 161
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 164
    move-result-object v0

    .line 165
    invoke-virtual {p0, v0}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 168
    throw v1

    .line 169
    :cond_5
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 171
    invoke-virtual {v0, v4, v5}, Lokio/l;->skip(J)V

    .line 174
    return v2

    .line 175
    :cond_6
    new-instance v0, Ljava/io/EOFException;

    .line 177
    new-instance v1, Ljava/lang/StringBuilder;

    .line 179
    const-string v2, "Unterminated escape sequence at path "

    .line 181
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 184
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 187
    move-result-object v2

    .line 188
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 191
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 194
    move-result-object v1

    .line 195
    invoke-direct {v0, v1}, Ljava/io/EOFException;-><init>(Ljava/lang/String;)V

    .line 198
    throw v0

    .line 199
    :cond_7
    const/16 v0, 0x9

    .line 201
    return v0

    .line 202
    :cond_8
    const/16 v0, 0xd

    .line 204
    return v0

    .line 205
    :cond_9
    return v2

    .line 206
    :cond_a
    const/16 v0, 0xc

    .line 208
    return v0

    .line 209
    :cond_b
    const/16 v0, 0x8

    .line 211
    return v0

    .line 212
    :cond_c
    int-to-char v0, v0

    .line 213
    return v0

    .line 214
    :cond_d
    const-string v0, "Unterminated escape sequence"

    .line 216
    invoke-virtual {p0, v0}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 219
    throw v1
.end method

.method private T(Lokio/o;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 3
    invoke-interface {v0, p1}, Lokio/n;->P0(Lokio/o;)J

    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, -0x1

    .line 9
    cmp-long v2, v0, v2

    .line 11
    if-eqz v2, :cond_1

    .line 13
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 15
    invoke-virtual {v2, v0, v1}, Lokio/l;->y(J)B

    .line 18
    move-result v2

    .line 19
    const/16 v3, 0x5c

    .line 21
    const-wide/16 v4, 0x1

    .line 23
    if-ne v2, v3, :cond_0

    .line 25
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 27
    add-long/2addr v0, v4

    .line 28
    invoke-virtual {v2, v0, v1}, Lokio/l;->skip(J)V

    .line 31
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->R()C

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iget-object p1, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 37
    add-long/2addr v0, v4

    .line 38
    invoke-virtual {p1, v0, v1}, Lokio/l;->skip(J)V

    .line 41
    return-void

    .line 42
    :cond_1
    const-string p1, "Unterminated string"

    .line 44
    invoke-virtual {p0, p1}, Lcom/airbnb/lottie/parser/moshi/c;->z(Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/b;

    .line 47
    const/4 p1, 0x0

    .line 48
    throw p1
.end method

.method private V()Z
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 3
    sget-object v1, Lcom/airbnb/lottie/parser/moshi/e;->s:Lokio/o;

    .line 5
    invoke-interface {v0, v1}, Lokio/n;->J0(Lokio/o;)J

    .line 8
    move-result-wide v2

    .line 9
    const-wide/16 v4, -0x1

    .line 11
    cmp-long v0, v2, v4

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    :goto_0
    iget-object v4, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    invoke-virtual {v1}, Lokio/o;->s()I

    .line 25
    move-result v1

    .line 26
    int-to-long v5, v1

    .line 27
    add-long/2addr v2, v5

    .line 28
    goto :goto_1

    .line 29
    :cond_1
    invoke-virtual {v4}, Lokio/l;->size()J

    .line 32
    move-result-wide v2

    .line 33
    :goto_1
    invoke-virtual {v4, v2, v3}, Lokio/l;->skip(J)V

    .line 36
    return v0
.end method

.method private W()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 3
    sget-object v1, Lcom/airbnb/lottie/parser/moshi/e;->r:Lokio/o;

    .line 5
    invoke-interface {v0, v1}, Lokio/n;->P0(Lokio/o;)J

    .line 8
    move-result-wide v0

    .line 9
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 11
    const-wide/16 v3, -0x1

    .line 13
    cmp-long v3, v0, v3

    .line 15
    if-eqz v3, :cond_0

    .line 17
    const-wide/16 v3, 0x1

    .line 19
    add-long/2addr v0, v3

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {v2}, Lokio/l;->size()J

    .line 24
    move-result-wide v0

    .line 25
    :goto_0
    invoke-virtual {v2, v0, v1}, Lokio/l;->skip(J)V

    .line 28
    return-void
.end method

.method private Z()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 3
    sget-object v1, Lcom/airbnb/lottie/parser/moshi/e;->q:Lokio/o;

    .line 5
    invoke-interface {v0, v1}, Lokio/n;->P0(Lokio/o;)J

    .line 8
    move-result-wide v0

    .line 9
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 11
    const-wide/16 v3, -0x1

    .line 13
    cmp-long v3, v0, v3

    .line 15
    if-eqz v3, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {v2}, Lokio/l;->size()J

    .line 21
    move-result-wide v0

    .line 22
    :goto_0
    invoke-virtual {v2, v0, v1}, Lokio/l;->skip(J)V

    .line 25
    return-void
.end method


# virtual methods
.method public b()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/4 v1, 0x3

    .line 10
    if-ne v0, v1, :cond_1

    .line 12
    const/4 v0, 0x1

    .line 13
    invoke-virtual {p0, v0}, Lcom/airbnb/lottie/parser/moshi/c;->t(I)V

    .line 16
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 18
    iget v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 20
    sub-int/2addr v2, v0

    .line 21
    const/4 v0, 0x0

    .line 22
    aput v0, v1, v2

    .line 24
    iput v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 26
    return-void

    .line 27
    :cond_1
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 29
    new-instance v1, Ljava/lang/StringBuilder;

    .line 31
    const-string v2, "Expected BEGIN_ARRAY but was "

    .line 33
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 36
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 43
    const-string v2, " at path "

    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 51
    move-result-object v2

    .line 52
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 58
    move-result-object v1

    .line 59
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 62
    throw v0
.end method

.method public c()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/4 v1, 0x1

    .line 10
    if-ne v0, v1, :cond_1

    .line 12
    const/4 v0, 0x3

    .line 13
    invoke-virtual {p0, v0}, Lcom/airbnb/lottie/parser/moshi/c;->t(I)V

    .line 16
    const/4 v0, 0x0

    .line 17
    iput v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 19
    return-void

    .line 20
    :cond_1
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    .line 24
    const-string v2, "Expected BEGIN_OBJECT but was "

    .line 26
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 29
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 32
    move-result-object v2

    .line 33
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    const-string v2, " at path "

    .line 38
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object v1

    .line 52
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 55
    throw v0
.end method

.method public close()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 4
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->b:[I

    .line 6
    const/16 v2, 0x8

    .line 8
    aput v2, v1, v0

    .line 10
    const/4 v0, 0x1

    .line 11
    iput v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 13
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 15
    invoke-virtual {v0}, Lokio/l;->c()V

    .line 18
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 20
    invoke-interface {v0}, Lokio/c1;->close()V

    .line 23
    return-void
.end method

.method public d()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/4 v1, 0x4

    .line 10
    if-ne v0, v1, :cond_1

    .line 12
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 14
    add-int/lit8 v1, v0, -0x1

    .line 16
    iput v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 18
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 20
    add-int/lit8 v0, v0, -0x2

    .line 22
    aget v2, v1, v0

    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 26
    aput v2, v1, v0

    .line 28
    const/4 v0, 0x0

    .line 29
    iput v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 31
    return-void

    .line 32
    :cond_1
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 34
    new-instance v1, Ljava/lang/StringBuilder;

    .line 36
    const-string v2, "Expected END_ARRAY but was "

    .line 38
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 41
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 44
    move-result-object v2

    .line 45
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 48
    const-string v2, " at path "

    .line 50
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object v1

    .line 64
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 67
    throw v0
.end method

.method public e()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/4 v1, 0x2

    .line 10
    if-ne v0, v1, :cond_1

    .line 12
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 14
    add-int/lit8 v2, v0, -0x1

    .line 16
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 18
    iget-object v3, p0, Lcom/airbnb/lottie/parser/moshi/c;->c:[Ljava/lang/String;

    .line 20
    const/4 v4, 0x0

    .line 21
    aput-object v4, v3, v2

    .line 23
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 25
    sub-int/2addr v0, v1

    .line 26
    aget v1, v2, v0

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    aput v1, v2, v0

    .line 32
    const/4 v0, 0x0

    .line 33
    iput v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 35
    return-void

    .line 36
    :cond_1
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    const-string v2, "Expected END_OBJECT but was "

    .line 42
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 48
    move-result-object v2

    .line 49
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 52
    const-string v2, " at path "

    .line 54
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    move-result-object v1

    .line 68
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 71
    throw v0
.end method

.method public f()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/4 v1, 0x2

    .line 10
    if-eq v0, v1, :cond_1

    .line 12
    const/4 v1, 0x4

    .line 13
    if-eq v0, v1, :cond_1

    .line 15
    const/16 v1, 0x12

    .line 17
    if-eq v0, v1, :cond_1

    .line 19
    const/4 v0, 0x1

    .line 20
    return v0

    .line 21
    :cond_1
    const/4 v0, 0x0

    .line 22
    return v0
.end method

.method public g()Z
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/4 v1, 0x5

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x1

    .line 12
    if-ne v0, v1, :cond_1

    .line 14
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 16
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 18
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 20
    sub-int/2addr v1, v3

    .line 21
    aget v2, v0, v1

    .line 23
    add-int/2addr v2, v3

    .line 24
    aput v2, v0, v1

    .line 26
    return v3

    .line 27
    :cond_1
    const/4 v1, 0x6

    .line 28
    if-ne v0, v1, :cond_2

    .line 30
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 32
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 34
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 36
    sub-int/2addr v1, v3

    .line 37
    aget v4, v0, v1

    .line 39
    add-int/2addr v4, v3

    .line 40
    aput v4, v0, v1

    .line 42
    return v2

    .line 43
    :cond_2
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    const-string v2, "Expected a boolean but was "

    .line 49
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 52
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 55
    move-result-object v2

    .line 56
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 59
    const-string v2, " at path "

    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 67
    move-result-object v2

    .line 68
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 71
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 74
    move-result-object v1

    .line 75
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 78
    throw v0
.end method

.method public h()D
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/16 v1, 0x10

    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_1

    .line 14
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 16
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 18
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 20
    add-int/lit8 v1, v1, -0x1

    .line 22
    aget v2, v0, v1

    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 26
    aput v2, v0, v1

    .line 28
    iget-wide v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->k:J

    .line 30
    long-to-double v0, v0

    .line 31
    return-wide v0

    .line 32
    :cond_1
    const/16 v1, 0x11

    .line 34
    const-string v3, "Expected a double but was "

    .line 36
    const/16 v4, 0xb

    .line 38
    const-string v5, " at path "

    .line 40
    if-ne v0, v1, :cond_2

    .line 42
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 44
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->l:I

    .line 46
    int-to-long v6, v1

    .line 47
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    sget-object v1, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 52
    invoke-virtual {v0, v6, v7, v1}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    iput-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    const/16 v1, 0x9

    .line 61
    if-ne v0, v1, :cond_3

    .line 63
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->p:Lokio/o;

    .line 65
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->L(Lokio/o;)Ljava/lang/String;

    .line 68
    move-result-object v0

    .line 69
    iput-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 71
    goto :goto_0

    .line 72
    :cond_3
    const/16 v1, 0x8

    .line 74
    if-ne v0, v1, :cond_4

    .line 76
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->o:Lokio/o;

    .line 78
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->L(Lokio/o;)Ljava/lang/String;

    .line 81
    move-result-object v0

    .line 82
    iput-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 84
    goto :goto_0

    .line 85
    :cond_4
    const/16 v1, 0xa

    .line 87
    if-ne v0, v1, :cond_5

    .line 89
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->N()Ljava/lang/String;

    .line 92
    move-result-object v0

    .line 93
    iput-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 95
    goto :goto_0

    .line 96
    :cond_5
    if-ne v0, v4, :cond_8

    .line 98
    :goto_0
    iput v4, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 100
    :try_start_0
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 102
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 105
    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 106
    iget-boolean v3, p0, Lcom/airbnb/lottie/parser/moshi/c;->e:Z

    .line 108
    if-nez v3, :cond_7

    .line 110
    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    .line 113
    move-result v3

    .line 114
    if-nez v3, :cond_6

    .line 116
    invoke-static {v0, v1}, Ljava/lang/Double;->isInfinite(D)Z

    .line 119
    move-result v3

    .line 120
    if-nez v3, :cond_6

    .line 122
    goto :goto_1

    .line 123
    :cond_6
    new-instance v2, Lcom/airbnb/lottie/parser/moshi/b;

    .line 125
    new-instance v3, Ljava/lang/StringBuilder;

    .line 127
    const-string v4, "JSON forbids NaN and infinities: "

    .line 129
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 132
    invoke-virtual {v3, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 135
    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 138
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 145
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 148
    move-result-object v0

    .line 149
    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 152
    throw v2

    .line 153
    :cond_7
    :goto_1
    const/4 v3, 0x0

    .line 154
    iput-object v3, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 156
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 158
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 160
    iget v3, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 162
    add-int/lit8 v3, v3, -0x1

    .line 164
    aget v4, v2, v3

    .line 166
    add-int/lit8 v4, v4, 0x1

    .line 168
    aput v4, v2, v3

    .line 170
    return-wide v0

    .line 171
    :catch_0
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 173
    new-instance v1, Ljava/lang/StringBuilder;

    .line 175
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 178
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 180
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 183
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 186
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 189
    move-result-object v2

    .line 190
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 193
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 196
    move-result-object v1

    .line 197
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 200
    throw v0

    .line 201
    :cond_8
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 203
    new-instance v1, Ljava/lang/StringBuilder;

    .line 205
    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 208
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 211
    move-result-object v2

    .line 212
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 215
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 221
    move-result-object v2

    .line 222
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 225
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 228
    move-result-object v1

    .line 229
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 232
    throw v0
.end method

.method public i()I
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/16 v1, 0x10

    .line 11
    const/4 v2, 0x0

    .line 12
    const-string v3, " at path "

    .line 14
    const-string v4, "Expected an int but was "

    .line 16
    if-ne v0, v1, :cond_2

    .line 18
    iget-wide v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->k:J

    .line 20
    long-to-int v5, v0

    .line 21
    int-to-long v6, v5

    .line 22
    cmp-long v0, v0, v6

    .line 24
    if-nez v0, :cond_1

    .line 26
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 28
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 30
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 32
    add-int/lit8 v1, v1, -0x1

    .line 34
    aget v2, v0, v1

    .line 36
    add-int/lit8 v2, v2, 0x1

    .line 38
    aput v2, v0, v1

    .line 40
    return v5

    .line 41
    :cond_1
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 43
    new-instance v1, Ljava/lang/StringBuilder;

    .line 45
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 48
    iget-wide v4, p0, Lcom/airbnb/lottie/parser/moshi/e;->k:J

    .line 50
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 59
    move-result-object v2

    .line 60
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    move-result-object v1

    .line 67
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 70
    throw v0

    .line 71
    :cond_2
    const/16 v1, 0x11

    .line 73
    const/16 v5, 0xb

    .line 75
    if-ne v0, v1, :cond_3

    .line 77
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 79
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->l:I

    .line 81
    int-to-long v6, v1

    .line 82
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 85
    sget-object v1, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 87
    invoke-virtual {v0, v6, v7, v1}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 90
    move-result-object v0

    .line 91
    iput-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    const/16 v1, 0x9

    .line 96
    if-eq v0, v1, :cond_6

    .line 98
    const/16 v6, 0x8

    .line 100
    if-ne v0, v6, :cond_4

    .line 102
    goto :goto_0

    .line 103
    :cond_4
    if-ne v0, v5, :cond_5

    .line 105
    goto :goto_2

    .line 106
    :cond_5
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 108
    new-instance v1, Ljava/lang/StringBuilder;

    .line 110
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 113
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 120
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 126
    move-result-object v2

    .line 127
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 133
    move-result-object v1

    .line 134
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 137
    throw v0

    .line 138
    :cond_6
    :goto_0
    if-ne v0, v1, :cond_7

    .line 140
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->p:Lokio/o;

    .line 142
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->L(Lokio/o;)Ljava/lang/String;

    .line 145
    move-result-object v0

    .line 146
    goto :goto_1

    .line 147
    :cond_7
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->o:Lokio/o;

    .line 149
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->L(Lokio/o;)Ljava/lang/String;

    .line 152
    move-result-object v0

    .line 153
    :goto_1
    iput-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 155
    :try_start_0
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 158
    move-result v0

    .line 159
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 161
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 163
    iget v6, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 165
    add-int/lit8 v6, v6, -0x1

    .line 167
    aget v7, v1, v6

    .line 169
    add-int/lit8 v7, v7, 0x1

    .line 171
    aput v7, v1, v6
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 173
    return v0

    .line 174
    :catch_0
    :goto_2
    iput v5, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 176
    :try_start_1
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 178
    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    .line 181
    move-result-wide v0
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    .line 182
    double-to-int v5, v0

    .line 183
    int-to-double v6, v5

    .line 184
    cmpl-double v0, v6, v0

    .line 186
    if-nez v0, :cond_8

    .line 188
    const/4 v0, 0x0

    .line 189
    iput-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 191
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 193
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 195
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 197
    add-int/lit8 v1, v1, -0x1

    .line 199
    aget v2, v0, v1

    .line 201
    add-int/lit8 v2, v2, 0x1

    .line 203
    aput v2, v0, v1

    .line 205
    return v5

    .line 206
    :cond_8
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 208
    new-instance v1, Ljava/lang/StringBuilder;

    .line 210
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 213
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 215
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 221
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 224
    move-result-object v2

    .line 225
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 228
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 231
    move-result-object v1

    .line 232
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 235
    throw v0

    .line 236
    :catch_1
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 238
    new-instance v1, Ljava/lang/StringBuilder;

    .line 240
    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 243
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 245
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 248
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 254
    move-result-object v2

    .line 255
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 258
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 261
    move-result-object v1

    .line 262
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 265
    throw v0
.end method

.method public k()Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/16 v1, 0xe

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->N()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/16 v1, 0xd

    .line 20
    if-ne v0, v1, :cond_2

    .line 22
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->p:Lokio/o;

    .line 24
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->L(Lokio/o;)Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/16 v1, 0xc

    .line 31
    if-ne v0, v1, :cond_3

    .line 33
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->o:Lokio/o;

    .line 35
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->L(Lokio/o;)Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    const/16 v1, 0xf

    .line 42
    if-ne v0, v1, :cond_4

    .line 44
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 46
    :goto_0
    const/4 v1, 0x0

    .line 47
    iput v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 49
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->c:[Ljava/lang/String;

    .line 51
    iget v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 53
    add-int/lit8 v2, v2, -0x1

    .line 55
    aput-object v0, v1, v2

    .line 57
    return-object v0

    .line 58
    :cond_4
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 60
    new-instance v1, Ljava/lang/StringBuilder;

    .line 62
    const-string v2, "Expected a name but was "

    .line 64
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 74
    const-string v2, " at path "

    .line 76
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 86
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 89
    move-result-object v1

    .line 90
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 93
    throw v0
.end method

.method public o()Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/16 v1, 0xa

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->N()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    const/16 v1, 0x9

    .line 20
    if-ne v0, v1, :cond_2

    .line 22
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->p:Lokio/o;

    .line 24
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->L(Lokio/o;)Ljava/lang/String;

    .line 27
    move-result-object v0

    .line 28
    goto :goto_0

    .line 29
    :cond_2
    const/16 v1, 0x8

    .line 31
    if-ne v0, v1, :cond_3

    .line 33
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->o:Lokio/o;

    .line 35
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->L(Lokio/o;)Ljava/lang/String;

    .line 38
    move-result-object v0

    .line 39
    goto :goto_0

    .line 40
    :cond_3
    const/16 v1, 0xb

    .line 42
    if-ne v0, v1, :cond_4

    .line 44
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 46
    const/4 v1, 0x0

    .line 47
    iput-object v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 49
    goto :goto_0

    .line 50
    :cond_4
    const/16 v1, 0x10

    .line 52
    if-ne v0, v1, :cond_5

    .line 54
    iget-wide v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->k:J

    .line 56
    invoke-static {v0, v1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    .line 59
    move-result-object v0

    .line 60
    goto :goto_0

    .line 61
    :cond_5
    const/16 v1, 0x11

    .line 63
    if-ne v0, v1, :cond_6

    .line 65
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 67
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->l:I

    .line 69
    int-to-long v1, v1

    .line 70
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    sget-object v3, Lkotlin/text/Charsets;->b:Ljava/nio/charset/Charset;

    .line 75
    invoke-virtual {v0, v1, v2, v3}, Lokio/l;->t2(JLjava/nio/charset/Charset;)Ljava/lang/String;

    .line 78
    move-result-object v0

    .line 79
    :goto_0
    const/4 v1, 0x0

    .line 80
    iput v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 82
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 84
    iget v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 86
    add-int/lit8 v2, v2, -0x1

    .line 88
    aget v3, v1, v2

    .line 90
    add-int/lit8 v3, v3, 0x1

    .line 92
    aput v3, v1, v2

    .line 94
    return-object v0

    .line 95
    :cond_6
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 97
    new-instance v1, Ljava/lang/StringBuilder;

    .line 99
    const-string v2, "Expected a string but was "

    .line 101
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    const-string v2, " at path "

    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    move-result-object v1

    .line 127
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 130
    throw v0
.end method

.method public r()Lcom/airbnb/lottie/parser/moshi/c$b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    packed-switch v0, :pswitch_data_0

    .line 12
    new-instance v0, Ljava/lang/AssertionError;

    .line 14
    invoke-direct {v0}, Ljava/lang/AssertionError;-><init>()V

    .line 17
    throw v0

    .line 18
    :pswitch_0
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->END_DOCUMENT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 20
    return-object v0

    .line 21
    :pswitch_1
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->NUMBER:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 23
    return-object v0

    .line 24
    :pswitch_2
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->NAME:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 26
    return-object v0

    .line 27
    :pswitch_3
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->STRING:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 29
    return-object v0

    .line 30
    :pswitch_4
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->NULL:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 32
    return-object v0

    .line 33
    :pswitch_5
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->BOOLEAN:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 35
    return-object v0

    .line 36
    :pswitch_6
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->END_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 38
    return-object v0

    .line 39
    :pswitch_7
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->BEGIN_ARRAY:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 41
    return-object v0

    .line 42
    :pswitch_8
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->END_OBJECT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 44
    return-object v0

    .line 45
    :pswitch_9
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/c$b;->BEGIN_OBJECT:Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 47
    return-object v0

    .line 9
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_2
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "JsonReader("

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ")"

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    move-result-object v0

    .line 22
    return-object v0
.end method

.method public u(Lcom/airbnb/lottie/parser/moshi/c$a;)I
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 8
    move-result v0

    .line 9
    :cond_0
    const/16 v1, 0xc

    .line 11
    const/4 v2, -0x1

    .line 12
    if-lt v0, v1, :cond_5

    .line 14
    const/16 v1, 0xf

    .line 16
    if-le v0, v1, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    if-ne v0, v1, :cond_2

    .line 21
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 23
    invoke-direct {p0, v0, p1}, Lcom/airbnb/lottie/parser/moshi/e;->D(Ljava/lang/String;Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_2
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->h:Lokio/n;

    .line 30
    iget-object v3, p1, Lcom/airbnb/lottie/parser/moshi/c$a;->b:Lokio/q0;

    .line 32
    invoke-interface {v0, v3}, Lokio/n;->N4(Lokio/q0;)I

    .line 35
    move-result v0

    .line 36
    if-eq v0, v2, :cond_3

    .line 38
    const/4 v1, 0x0

    .line 39
    iput v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 41
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->c:[Ljava/lang/String;

    .line 43
    iget v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 45
    add-int/lit8 v2, v2, -0x1

    .line 47
    iget-object p1, p1, Lcom/airbnb/lottie/parser/moshi/c$a;->a:[Ljava/lang/String;

    .line 49
    aget-object p1, p1, v0

    .line 51
    aput-object p1, v1, v2

    .line 53
    return v0

    .line 54
    :cond_3
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->c:[Ljava/lang/String;

    .line 56
    iget v3, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 58
    add-int/lit8 v3, v3, -0x1

    .line 60
    aget-object v0, v0, v3

    .line 62
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->k()Ljava/lang/String;

    .line 65
    move-result-object v3

    .line 66
    invoke-direct {p0, v3, p1}, Lcom/airbnb/lottie/parser/moshi/e;->D(Ljava/lang/String;Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 69
    move-result p1

    .line 70
    if-ne p1, v2, :cond_4

    .line 72
    iput v1, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 74
    iput-object v3, p0, Lcom/airbnb/lottie/parser/moshi/e;->m:Ljava/lang/String;

    .line 76
    iget-object v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->c:[Ljava/lang/String;

    .line 78
    iget v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 80
    add-int/lit8 v2, v2, -0x1

    .line 82
    aput-object v0, v1, v2

    .line 84
    :cond_4
    return p1

    .line 85
    :cond_5
    :goto_0
    return v2
.end method

.method public v()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->f:Z

    .line 3
    if-nez v0, :cond_5

    .line 5
    iget v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 7
    if-nez v0, :cond_0

    .line 9
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 12
    move-result v0

    .line 13
    :cond_0
    const/16 v1, 0xe

    .line 15
    if-ne v0, v1, :cond_1

    .line 17
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->Z()V

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    const/16 v1, 0xd

    .line 23
    if-ne v0, v1, :cond_2

    .line 25
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->p:Lokio/o;

    .line 27
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->T(Lokio/o;)V

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    const/16 v1, 0xc

    .line 33
    if-ne v0, v1, :cond_3

    .line 35
    sget-object v0, Lcom/airbnb/lottie/parser/moshi/e;->o:Lokio/o;

    .line 37
    invoke-direct {p0, v0}, Lcom/airbnb/lottie/parser/moshi/e;->T(Lokio/o;)V

    .line 40
    goto :goto_0

    .line 41
    :cond_3
    const/16 v1, 0xf

    .line 43
    if-ne v0, v1, :cond_4

    .line 45
    :goto_0
    const/4 v0, 0x0

    .line 46
    iput v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 48
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->c:[Ljava/lang/String;

    .line 50
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 52
    add-int/lit8 v1, v1, -0x1

    .line 54
    const-string v2, "null"

    .line 56
    aput-object v2, v0, v1

    .line 58
    return-void

    .line 59
    :cond_4
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 61
    new-instance v1, Ljava/lang/StringBuilder;

    .line 63
    const-string v2, "Expected a name but was "

    .line 65
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 71
    move-result-object v2

    .line 72
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 75
    const-string v2, " at path "

    .line 77
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 83
    move-result-object v2

    .line 84
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 87
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 90
    move-result-object v1

    .line 91
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 94
    throw v0

    .line 95
    :cond_5
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 97
    new-instance v1, Ljava/lang/StringBuilder;

    .line 99
    const-string v2, "Cannot skip unexpected "

    .line 101
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 104
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 107
    move-result-object v2

    .line 108
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 111
    const-string v2, " at "

    .line 113
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 119
    move-result-object v2

    .line 120
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 123
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 126
    move-result-object v1

    .line 127
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 130
    throw v0
.end method

.method public x()V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->f:Z

    .line 3
    if-nez v0, :cond_10

    .line 5
    const/4 v0, 0x0

    .line 6
    move v1, v0

    .line 7
    :cond_0
    iget v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 9
    if-nez v2, :cond_1

    .line 11
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->C()I

    .line 14
    move-result v2

    .line 15
    :cond_1
    const/4 v3, 0x3

    .line 16
    const/4 v4, 0x1

    .line 17
    if-ne v2, v3, :cond_2

    .line 19
    invoke-virtual {p0, v4}, Lcom/airbnb/lottie/parser/moshi/c;->t(I)V

    .line 22
    :goto_0
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto/16 :goto_4

    .line 26
    :cond_2
    if-ne v2, v4, :cond_3

    .line 28
    invoke-virtual {p0, v3}, Lcom/airbnb/lottie/parser/moshi/c;->t(I)V

    .line 31
    goto :goto_0

    .line 32
    :cond_3
    const/4 v3, 0x4

    .line 33
    const-string v5, " at path "

    .line 35
    const-string v6, "Expected a value but was "

    .line 37
    if-ne v2, v3, :cond_5

    .line 39
    add-int/lit8 v1, v1, -0x1

    .line 41
    if-ltz v1, :cond_4

    .line 43
    iget v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 45
    sub-int/2addr v2, v4

    .line 46
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 48
    goto/16 :goto_4

    .line 50
    :cond_4
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 52
    new-instance v1, Ljava/lang/StringBuilder;

    .line 54
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 60
    move-result-object v2

    .line 61
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 67
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    move-result-object v1

    .line 78
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 81
    throw v0

    .line 82
    :cond_5
    const/4 v3, 0x2

    .line 83
    if-ne v2, v3, :cond_7

    .line 85
    add-int/lit8 v1, v1, -0x1

    .line 87
    if-ltz v1, :cond_6

    .line 89
    iget v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 91
    sub-int/2addr v2, v4

    .line 92
    iput v2, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 94
    goto/16 :goto_4

    .line 96
    :cond_6
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 98
    new-instance v1, Ljava/lang/StringBuilder;

    .line 100
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 103
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 106
    move-result-object v2

    .line 107
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 110
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 116
    move-result-object v2

    .line 117
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    move-result-object v1

    .line 124
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 127
    throw v0

    .line 128
    :cond_7
    const/16 v3, 0xe

    .line 130
    if-eq v2, v3, :cond_f

    .line 132
    const/16 v3, 0xa

    .line 134
    if-ne v2, v3, :cond_8

    .line 136
    goto :goto_3

    .line 137
    :cond_8
    const/16 v3, 0x9

    .line 139
    if-eq v2, v3, :cond_e

    .line 141
    const/16 v3, 0xd

    .line 143
    if-ne v2, v3, :cond_9

    .line 145
    goto :goto_2

    .line 146
    :cond_9
    const/16 v3, 0x8

    .line 148
    if-eq v2, v3, :cond_d

    .line 150
    const/16 v3, 0xc

    .line 152
    if-ne v2, v3, :cond_a

    .line 154
    goto :goto_1

    .line 155
    :cond_a
    const/16 v3, 0x11

    .line 157
    if-ne v2, v3, :cond_b

    .line 159
    iget-object v2, p0, Lcom/airbnb/lottie/parser/moshi/e;->i:Lokio/l;

    .line 161
    iget v3, p0, Lcom/airbnb/lottie/parser/moshi/e;->l:I

    .line 163
    int-to-long v5, v3

    .line 164
    invoke-virtual {v2, v5, v6}, Lokio/l;->skip(J)V

    .line 167
    goto :goto_4

    .line 168
    :cond_b
    const/16 v3, 0x12

    .line 170
    if-eq v2, v3, :cond_c

    .line 172
    goto :goto_4

    .line 173
    :cond_c
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 175
    new-instance v1, Ljava/lang/StringBuilder;

    .line 177
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 180
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 183
    move-result-object v2

    .line 184
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 187
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 193
    move-result-object v2

    .line 194
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 200
    move-result-object v1

    .line 201
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 204
    throw v0

    .line 205
    :cond_d
    :goto_1
    sget-object v2, Lcom/airbnb/lottie/parser/moshi/e;->o:Lokio/o;

    .line 207
    invoke-direct {p0, v2}, Lcom/airbnb/lottie/parser/moshi/e;->T(Lokio/o;)V

    .line 210
    goto :goto_4

    .line 211
    :cond_e
    :goto_2
    sget-object v2, Lcom/airbnb/lottie/parser/moshi/e;->p:Lokio/o;

    .line 213
    invoke-direct {p0, v2}, Lcom/airbnb/lottie/parser/moshi/e;->T(Lokio/o;)V

    .line 216
    goto :goto_4

    .line 217
    :cond_f
    :goto_3
    invoke-direct {p0}, Lcom/airbnb/lottie/parser/moshi/e;->Z()V

    .line 220
    :goto_4
    iput v0, p0, Lcom/airbnb/lottie/parser/moshi/e;->j:I

    .line 222
    if-nez v1, :cond_0

    .line 224
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->d:[I

    .line 226
    iget v1, p0, Lcom/airbnb/lottie/parser/moshi/c;->a:I

    .line 228
    add-int/lit8 v2, v1, -0x1

    .line 230
    aget v3, v0, v2

    .line 232
    add-int/2addr v3, v4

    .line 233
    aput v3, v0, v2

    .line 235
    iget-object v0, p0, Lcom/airbnb/lottie/parser/moshi/c;->c:[Ljava/lang/String;

    .line 237
    sub-int/2addr v1, v4

    .line 238
    const-string v2, "null"

    .line 240
    aput-object v2, v0, v1

    .line 242
    return-void

    .line 243
    :cond_10
    new-instance v0, Lcom/airbnb/lottie/parser/moshi/a;

    .line 245
    new-instance v1, Ljava/lang/StringBuilder;

    .line 247
    const-string v2, "Cannot skip unexpected "

    .line 249
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 252
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/e;->r()Lcom/airbnb/lottie/parser/moshi/c$b;

    .line 255
    move-result-object v2

    .line 256
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 259
    const-string v2, " at "

    .line 261
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 264
    invoke-virtual {p0}, Lcom/airbnb/lottie/parser/moshi/c;->getPath()Ljava/lang/String;

    .line 267
    move-result-object v2

    .line 268
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 271
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 274
    move-result-object v1

    .line 275
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 278
    throw v0
.end method
