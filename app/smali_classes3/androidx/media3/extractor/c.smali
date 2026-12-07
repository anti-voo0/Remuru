.class public final Landroidx/media3/extractor/c;
.super Ljava/lang/Object;
.source "Ac4Util.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/extractor/c$b;,
        Landroidx/media3/extractor/c$c;
    }
.end annotation


# static fields
.field private static final a:I = -0x1

.field private static final b:I = 0x0

.field private static final c:I = 0x1

.field private static final d:I = 0x2

.field private static final e:I = 0x3

.field private static final f:I = 0x4

.field private static final g:I = 0x5

.field private static final h:I = 0x6

.field private static final i:I = 0x7

.field private static final j:I = 0x8

.field private static final k:I = 0x9

.field private static final l:I = 0xa

.field private static final m:I = 0xb

.field private static final n:I = 0xc

.field private static final o:I = 0xd

.field private static final p:I = 0xe

.field private static final q:I = 0xf

.field public static final r:I = 0xac40

.field public static final s:I = 0xac41

.field public static final t:I = 0x52080

.field private static final u:Ljava/lang/String;

.field private static final v:I = 0x2

.field public static final w:I = 0x7

.field public static final x:I = 0x10

.field private static final y:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "Ac4Util"

    sput-object v0, Landroidx/media3/extractor/c;->u:Ljava/lang/String;

    .line 1
    const/16 v0, 0xe

    .line 3
    new-array v0, v0, [I

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Landroidx/media3/extractor/c;->y:[I

    .line 10
    return-void

    .line 5
    :array_0
    .array-data 4
        0x7d2
        0x7d0
        0x780
        0x641
        0x640
        0x3e9
        0x3e8
        0x3c0
        0x320
        0x320
        0x1e0
        0x190
        0x190
        0x800
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static a(III)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 8
    move-result-object p1

    .line 9
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p2

    .line 13
    filled-new-array {p0, p1, p2}, [Ljava/lang/Object;

    .line 16
    move-result-object p0

    .line 17
    const-string p1, "ac-4.%02d.%02d.%02d"

    .line 19
    invoke-static {p1, p0}, Landroidx/media3/common/util/r1;->V(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static b(ILandroidx/media3/common/util/s0;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p1, v0}, Landroidx/media3/common/util/s0;->f0(I)V

    .line 5
    invoke-virtual {p1}, Landroidx/media3/common/util/s0;->f()[B

    .line 8
    move-result-object p1

    .line 9
    const/4 v0, 0x0

    .line 10
    const/16 v1, -0x54

    .line 12
    aput-byte v1, p1, v0

    .line 14
    const/4 v0, 0x1

    .line 15
    const/16 v1, 0x40

    .line 17
    aput-byte v1, p1, v0

    .line 19
    const/4 v0, 0x2

    .line 20
    const/4 v1, -0x1

    .line 21
    aput-byte v1, p1, v0

    .line 23
    const/4 v0, 0x3

    .line 24
    aput-byte v1, p1, v0

    .line 26
    shr-int/lit8 v0, p0, 0x10

    .line 28
    and-int/lit16 v0, v0, 0xff

    .line 30
    int-to-byte v0, v0

    .line 31
    const/4 v1, 0x4

    .line 32
    aput-byte v0, p1, v1

    .line 34
    shr-int/lit8 v0, p0, 0x8

    .line 36
    and-int/lit16 v0, v0, 0xff

    .line 38
    int-to-byte v0, v0

    .line 39
    const/4 v1, 0x5

    .line 40
    aput-byte v0, p1, v1

    .line 42
    and-int/lit16 p0, p0, 0xff

    .line 44
    int-to-byte p0, p0

    .line 45
    const/4 v0, 0x6

    .line 46
    aput-byte p0, p1, v0

    .line 48
    return-void
.end method

.method private static c(IZI)I
    .locals 2

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/extractor/c;->d(I)I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0xb

    .line 7
    if-eq p0, v1, :cond_1

    .line 9
    const/16 v1, 0xc

    .line 11
    if-eq p0, v1, :cond_1

    .line 13
    const/16 v1, 0xd

    .line 15
    if-eq p0, v1, :cond_1

    .line 17
    const/16 v1, 0xe

    .line 19
    if-ne p0, v1, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    return v0

    .line 23
    :cond_1
    :goto_0
    if-nez p1, :cond_2

    .line 25
    add-int/lit8 v0, v0, -0x2

    .line 27
    :cond_2
    if-eqz p2, :cond_4

    .line 29
    const/4 p0, 0x1

    .line 30
    if-eq p2, p0, :cond_3

    .line 32
    return v0

    .line 33
    :cond_3
    add-int/lit8 v0, v0, -0x2

    .line 35
    return v0

    .line 36
    :cond_4
    add-int/lit8 v0, v0, -0x4

    .line 38
    return v0
.end method

.method private static d(I)I
    .locals 0

    .prologue
    .line 1
    packed-switch p0, :pswitch_data_0

    .line 4
    const/4 p0, -0x1

    .line 5
    return p0

    .line 6
    :pswitch_0
    const/16 p0, 0x18

    .line 8
    return p0

    .line 9
    :pswitch_1
    const/16 p0, 0xe

    .line 11
    return p0

    .line 12
    :pswitch_2
    const/16 p0, 0xd

    .line 14
    return p0

    .line 15
    :pswitch_3
    const/16 p0, 0xc

    .line 17
    return p0

    .line 18
    :pswitch_4
    const/16 p0, 0xb

    .line 20
    return p0

    .line 21
    :pswitch_5
    const/16 p0, 0x8

    .line 23
    return p0

    .line 24
    :pswitch_6
    const/4 p0, 0x7

    .line 25
    return p0

    .line 26
    :pswitch_7
    const/4 p0, 0x6

    .line 27
    return p0

    .line 28
    :pswitch_8
    const/4 p0, 0x5

    .line 29
    return p0

    .line 30
    :pswitch_9
    const/4 p0, 0x3

    .line 31
    return p0

    .line 32
    :pswitch_a
    const/4 p0, 0x2

    .line 33
    return p0

    .line 34
    :pswitch_b
    const/4 p0, 0x1

    .line 35
    return p0

    .line 1
    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static e(Landroidx/media3/common/util/s0;Ljava/lang/String;Ljava/lang/String;Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0;
    .locals 20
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
    .line 1
    new-instance v0, Landroidx/media3/common/util/r0;

    .line 3
    invoke-direct {v0}, Landroidx/media3/common/util/r0;-><init>()V

    .line 6
    move-object/from16 v1, p0

    .line 8
    invoke-virtual {v0, v1}, Landroidx/media3/common/util/r0;->n(Landroidx/media3/common/util/s0;)V

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->b()I

    .line 14
    move-result v1

    .line 15
    const/4 v2, 0x3

    .line 16
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 19
    move-result v3

    .line 20
    const/4 v4, 0x1

    .line 21
    if-gt v3, v4, :cond_32

    .line 23
    const/4 v5, 0x7

    .line 24
    invoke-virtual {v0, v5}, Landroidx/media3/common/util/r0;->h(I)I

    .line 27
    move-result v6

    .line 28
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 31
    move-result v7

    .line 32
    if-eqz v7, :cond_0

    .line 34
    const v7, 0xbb80

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const v7, 0xac44

    .line 41
    :goto_0
    const/4 v8, 0x4

    .line 42
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/r0;->s(I)V

    .line 45
    const/16 v9, 0x9

    .line 47
    invoke-virtual {v0, v9}, Landroidx/media3/common/util/r0;->h(I)I

    .line 50
    move-result v9

    .line 51
    const/16 v10, 0x10

    .line 53
    if-le v6, v4, :cond_2

    .line 55
    if-eqz v3, :cond_1

    .line 57
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 60
    move-result v11

    .line 61
    if-eqz v11, :cond_2

    .line 63
    invoke-virtual {v0, v10}, Landroidx/media3/common/util/r0;->s(I)V

    .line 66
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 69
    move-result v11

    .line 70
    if-eqz v11, :cond_2

    .line 72
    const/16 v11, 0x80

    .line 74
    invoke-virtual {v0, v11}, Landroidx/media3/common/util/r0;->s(I)V

    .line 77
    goto :goto_1

    .line 78
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 80
    const-string v1, "Invalid AC-4 DSI version: "

    .line 82
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    move-result-object v0

    .line 92
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 95
    move-result-object v0

    .line 96
    throw v0

    .line 97
    :cond_2
    :goto_1
    if-ne v3, v4, :cond_4

    .line 99
    invoke-static {v0}, Landroidx/media3/extractor/c;->l(Landroidx/media3/common/util/r0;)Z

    .line 102
    move-result v11

    .line 103
    if-eqz v11, :cond_3

    .line 105
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->c()V

    .line 108
    goto :goto_2

    .line 109
    :cond_3
    const-string v0, "Invalid AC-4 DSI bitrate."

    .line 111
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 114
    move-result-object v0

    .line 115
    throw v0

    .line 116
    :cond_4
    :goto_2
    new-instance v11, Landroidx/media3/extractor/c$b;

    .line 118
    const/4 v12, 0x0

    .line 119
    invoke-direct {v11, v12}, Landroidx/media3/extractor/c$b;-><init>(Landroidx/media3/extractor/c$a;)V

    .line 122
    const/4 v13, 0x0

    .line 123
    :goto_3
    const/4 v15, 0x6

    .line 124
    const/16 v12, 0x8

    .line 126
    const/4 v5, 0x2

    .line 127
    if-ge v13, v9, :cond_27

    .line 129
    const/4 v8, 0x5

    .line 130
    if-nez v3, :cond_5

    .line 132
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 135
    move-result v9

    .line 136
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/r0;->h(I)I

    .line 139
    move-result v16

    .line 140
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/r0;->h(I)I

    .line 143
    move-result v17

    .line 144
    move/from16 v18, v12

    .line 146
    move/from16 v14, v16

    .line 148
    move/from16 v5, v17

    .line 150
    const/4 v4, 0x0

    .line 151
    const/4 v10, 0x0

    .line 152
    const/4 v12, 0x0

    .line 153
    goto :goto_5

    .line 154
    :cond_5
    invoke-virtual {v0, v12}, Landroidx/media3/common/util/r0;->h(I)I

    .line 157
    move-result v14

    .line 158
    invoke-virtual {v0, v12}, Landroidx/media3/common/util/r0;->h(I)I

    .line 161
    move-result v4

    .line 162
    move/from16 v18, v12

    .line 164
    const/16 v12, 0xff

    .line 166
    if-ne v4, v12, :cond_6

    .line 168
    invoke-virtual {v0, v10}, Landroidx/media3/common/util/r0;->h(I)I

    .line 171
    move-result v12

    .line 172
    add-int/2addr v4, v12

    .line 173
    :cond_6
    if-le v14, v5, :cond_7

    .line 175
    mul-int/lit8 v4, v4, 0x8

    .line 177
    invoke-virtual {v0, v4}, Landroidx/media3/common/util/r0;->s(I)V

    .line 180
    add-int/lit8 v13, v13, 0x1

    .line 182
    const/4 v4, 0x1

    .line 183
    const/4 v5, 0x7

    .line 184
    const/4 v8, 0x4

    .line 185
    goto :goto_3

    .line 186
    :cond_7
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->b()I

    .line 189
    move-result v9

    .line 190
    sub-int v9, v1, v9

    .line 192
    div-int/lit8 v9, v9, 0x8

    .line 194
    invoke-virtual {v0, v8}, Landroidx/media3/common/util/r0;->h(I)I

    .line 197
    move-result v12

    .line 198
    const/16 v10, 0x1f

    .line 200
    if-ne v12, v10, :cond_8

    .line 202
    const/4 v10, 0x1

    .line 203
    goto :goto_4

    .line 204
    :cond_8
    const/4 v10, 0x0

    .line 205
    :goto_4
    move v5, v14

    .line 206
    move v14, v12

    .line 207
    move v12, v10

    .line 208
    move v10, v9

    .line 209
    const/4 v9, 0x0

    .line 210
    :goto_5
    iput v5, v11, Landroidx/media3/extractor/c$b;->f:I

    .line 212
    const/16 v8, 0xf

    .line 214
    if-nez v9, :cond_9

    .line 216
    if-nez v12, :cond_9

    .line 218
    if-ne v14, v15, :cond_9

    .line 220
    const/4 v2, 0x1

    .line 221
    goto/16 :goto_14

    .line 223
    :cond_9
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 226
    move-result v15

    .line 227
    iput v15, v11, Landroidx/media3/extractor/c$b;->g:I

    .line 229
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 232
    move-result v15

    .line 233
    if-eqz v15, :cond_a

    .line 235
    const/4 v15, 0x5

    .line 236
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/r0;->s(I)V

    .line 239
    :cond_a
    const/4 v15, 0x2

    .line 240
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/r0;->s(I)V

    .line 243
    const/4 v2, 0x1

    .line 244
    if-ne v3, v2, :cond_b

    .line 246
    if-eq v5, v2, :cond_c

    .line 248
    if-ne v5, v15, :cond_b

    .line 250
    goto :goto_7

    .line 251
    :cond_b
    :goto_6
    const/4 v15, 0x5

    .line 252
    goto :goto_8

    .line 253
    :cond_c
    :goto_7
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/r0;->s(I)V

    .line 256
    goto :goto_6

    .line 257
    :goto_8
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/r0;->s(I)V

    .line 260
    const/16 v15, 0xa

    .line 262
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/r0;->s(I)V

    .line 265
    if-ne v3, v2, :cond_15

    .line 267
    if-lez v5, :cond_d

    .line 269
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 272
    move-result v15

    .line 273
    iput-boolean v15, v11, Landroidx/media3/extractor/c$b;->a:Z

    .line 275
    :cond_d
    iget-boolean v15, v11, Landroidx/media3/extractor/c$b;->a:Z

    .line 277
    if-eqz v15, :cond_12

    .line 279
    if-eq v5, v2, :cond_e

    .line 281
    const/4 v15, 0x2

    .line 282
    if-ne v5, v15, :cond_11

    .line 284
    :cond_e
    const/4 v15, 0x5

    .line 285
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/r0;->h(I)I

    .line 288
    move-result v2

    .line 289
    if-ltz v2, :cond_f

    .line 291
    if-gt v2, v8, :cond_f

    .line 293
    iput v2, v11, Landroidx/media3/extractor/c$b;->b:I

    .line 295
    :cond_f
    const/16 v15, 0xb

    .line 297
    if-lt v2, v15, :cond_10

    .line 299
    const/16 v15, 0xe

    .line 301
    if-gt v2, v15, :cond_10

    .line 303
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 306
    move-result v2

    .line 307
    iput-boolean v2, v11, Landroidx/media3/extractor/c$b;->d:Z

    .line 309
    const/4 v15, 0x2

    .line 310
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/r0;->h(I)I

    .line 313
    move-result v2

    .line 314
    iput v2, v11, Landroidx/media3/extractor/c$b;->e:I

    .line 316
    goto :goto_9

    .line 317
    :cond_10
    const/4 v15, 0x2

    .line 318
    :cond_11
    :goto_9
    const/16 v2, 0x18

    .line 320
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->s(I)V

    .line 323
    const/4 v2, 0x1

    .line 324
    goto :goto_a

    .line 325
    :cond_12
    const/4 v15, 0x2

    .line 326
    :goto_a
    if-eq v5, v2, :cond_13

    .line 328
    if-ne v5, v15, :cond_15

    .line 330
    :cond_13
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 333
    move-result v2

    .line 334
    if-eqz v2, :cond_14

    .line 336
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 339
    move-result v2

    .line 340
    if-eqz v2, :cond_14

    .line 342
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/r0;->s(I)V

    .line 345
    :cond_14
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 348
    move-result v2

    .line 349
    if-eqz v2, :cond_15

    .line 351
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 354
    move/from16 v2, v18

    .line 356
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 359
    move-result v15

    .line 360
    const/4 v8, 0x0

    .line 361
    :goto_b
    if-ge v8, v15, :cond_15

    .line 363
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->s(I)V

    .line 366
    add-int/lit8 v8, v8, 0x1

    .line 368
    const/16 v2, 0x8

    .line 370
    goto :goto_b

    .line 371
    :cond_15
    if-nez v9, :cond_1d

    .line 373
    if-eqz v12, :cond_16

    .line 375
    goto/16 :goto_12

    .line 377
    :cond_16
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 380
    if-eqz v14, :cond_1b

    .line 382
    const/4 v2, 0x1

    .line 383
    if-eq v14, v2, :cond_1b

    .line 385
    const/4 v15, 0x2

    .line 386
    if-eq v14, v15, :cond_1b

    .line 388
    const/4 v2, 0x3

    .line 389
    if-eq v14, v2, :cond_19

    .line 391
    const/4 v2, 0x4

    .line 392
    if-eq v14, v2, :cond_19

    .line 394
    const/4 v15, 0x5

    .line 395
    if-eq v14, v15, :cond_17

    .line 397
    const/4 v2, 0x7

    .line 398
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 401
    move-result v8

    .line 402
    const/4 v2, 0x0

    .line 403
    :goto_c
    if-ge v2, v8, :cond_1f

    .line 405
    const/16 v9, 0x8

    .line 407
    invoke-virtual {v0, v9}, Landroidx/media3/common/util/r0;->s(I)V

    .line 410
    add-int/lit8 v2, v2, 0x1

    .line 412
    goto :goto_c

    .line 413
    :cond_17
    if-nez v5, :cond_18

    .line 415
    invoke-static {v0, v11}, Landroidx/media3/extractor/c;->i(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V

    .line 418
    goto :goto_13

    .line 419
    :cond_18
    const/4 v2, 0x3

    .line 420
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 423
    move-result v8

    .line 424
    const/4 v2, 0x0

    .line 425
    :goto_d
    const/16 v19, 0x2

    .line 427
    add-int/lit8 v9, v8, 0x2

    .line 429
    if-ge v2, v9, :cond_1f

    .line 431
    invoke-static {v0, v11}, Landroidx/media3/extractor/c;->j(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V

    .line 434
    add-int/lit8 v2, v2, 0x1

    .line 436
    goto :goto_d

    .line 437
    :cond_19
    if-nez v5, :cond_1a

    .line 439
    const/4 v2, 0x3

    .line 440
    const/4 v8, 0x0

    .line 441
    :goto_e
    if-ge v8, v2, :cond_1f

    .line 443
    invoke-static {v0, v11}, Landroidx/media3/extractor/c;->i(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V

    .line 446
    add-int/lit8 v8, v8, 0x1

    .line 448
    goto :goto_e

    .line 449
    :cond_1a
    const/4 v8, 0x0

    .line 450
    :goto_f
    const/4 v2, 0x3

    .line 451
    if-ge v8, v2, :cond_1f

    .line 453
    invoke-static {v0, v11}, Landroidx/media3/extractor/c;->j(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V

    .line 456
    add-int/lit8 v8, v8, 0x1

    .line 458
    goto :goto_f

    .line 459
    :cond_1b
    if-nez v5, :cond_1c

    .line 461
    const/4 v2, 0x0

    .line 462
    const/4 v15, 0x2

    .line 463
    :goto_10
    if-ge v2, v15, :cond_1f

    .line 465
    invoke-static {v0, v11}, Landroidx/media3/extractor/c;->i(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V

    .line 468
    add-int/lit8 v2, v2, 0x1

    .line 470
    goto :goto_10

    .line 471
    :cond_1c
    const/4 v2, 0x0

    .line 472
    :goto_11
    const/4 v15, 0x2

    .line 473
    if-ge v2, v15, :cond_1f

    .line 475
    invoke-static {v0, v11}, Landroidx/media3/extractor/c;->j(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V

    .line 478
    add-int/lit8 v2, v2, 0x1

    .line 480
    goto :goto_11

    .line 481
    :cond_1d
    :goto_12
    if-nez v5, :cond_1e

    .line 483
    invoke-static {v0, v11}, Landroidx/media3/extractor/c;->i(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V

    .line 486
    goto :goto_13

    .line 487
    :cond_1e
    invoke-static {v0, v11}, Landroidx/media3/extractor/c;->j(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V

    .line 490
    :cond_1f
    :goto_13
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->r()V

    .line 493
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 496
    move-result v2

    .line 497
    :goto_14
    if-eqz v2, :cond_20

    .line 499
    const/4 v2, 0x7

    .line 500
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 503
    move-result v2

    .line 504
    const/4 v8, 0x0

    .line 505
    :goto_15
    if-ge v8, v2, :cond_20

    .line 507
    const/16 v9, 0xf

    .line 509
    invoke-virtual {v0, v9}, Landroidx/media3/common/util/r0;->s(I)V

    .line 512
    add-int/lit8 v8, v8, 0x1

    .line 514
    goto :goto_15

    .line 515
    :cond_20
    if-lez v5, :cond_23

    .line 517
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 520
    move-result v2

    .line 521
    if-eqz v2, :cond_22

    .line 523
    invoke-static {v0}, Landroidx/media3/extractor/c;->l(Landroidx/media3/common/util/r0;)Z

    .line 526
    move-result v2

    .line 527
    if-eqz v2, :cond_21

    .line 529
    goto :goto_16

    .line 530
    :cond_21
    const-string v0, "Can\'t parse bitrate DSI."

    .line 532
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 535
    move-result-object v0

    .line 536
    throw v0

    .line 537
    :cond_22
    :goto_16
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->g()Z

    .line 540
    move-result v2

    .line 541
    if-eqz v2, :cond_23

    .line 543
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->c()V

    .line 546
    const/16 v2, 0x10

    .line 548
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 551
    move-result v2

    .line 552
    invoke-virtual {v0, v2}, Landroidx/media3/common/util/r0;->t(I)V

    .line 555
    const/4 v15, 0x5

    .line 556
    invoke-virtual {v0, v15}, Landroidx/media3/common/util/r0;->h(I)I

    .line 559
    move-result v2

    .line 560
    const/4 v12, 0x0

    .line 561
    :goto_17
    if-ge v12, v2, :cond_23

    .line 563
    const/4 v5, 0x3

    .line 564
    invoke-virtual {v0, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 567
    const/16 v9, 0x8

    .line 569
    invoke-virtual {v0, v9}, Landroidx/media3/common/util/r0;->s(I)V

    .line 572
    add-int/lit8 v12, v12, 0x1

    .line 574
    goto :goto_17

    .line 575
    :cond_23
    const/16 v9, 0x8

    .line 577
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->c()V

    .line 580
    const/4 v2, 0x1

    .line 581
    if-ne v3, v2, :cond_25

    .line 583
    invoke-virtual {v0}, Landroidx/media3/common/util/r0;->b()I

    .line 586
    move-result v2

    .line 587
    sub-int/2addr v1, v2

    .line 588
    div-int/2addr v1, v9

    .line 589
    sub-int/2addr v1, v10

    .line 590
    if-lt v4, v1, :cond_24

    .line 592
    sub-int/2addr v4, v1

    .line 593
    invoke-virtual {v0, v4}, Landroidx/media3/common/util/r0;->t(I)V

    .line 596
    goto :goto_18

    .line 597
    :cond_24
    const-string v0, "pres_bytes is smaller than presentation bytes read."

    .line 599
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 602
    move-result-object v0

    .line 603
    throw v0

    .line 604
    :cond_25
    :goto_18
    iget-boolean v0, v11, Landroidx/media3/extractor/c$b;->a:Z

    .line 606
    if-eqz v0, :cond_28

    .line 608
    iget v0, v11, Landroidx/media3/extractor/c$b;->b:I

    .line 610
    const/4 v1, -0x1

    .line 611
    if-eq v0, v1, :cond_26

    .line 613
    goto :goto_19

    .line 614
    :cond_26
    new-instance v0, Ljava/lang/StringBuilder;

    .line 616
    const-string v1, "Can\'t determine channel mode of presentation "

    .line 618
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 621
    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 624
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 627
    move-result-object v0

    .line 628
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 631
    move-result-object v0

    .line 632
    throw v0

    .line 633
    :cond_27
    move v9, v12

    .line 634
    :cond_28
    :goto_19
    iget-boolean v0, v11, Landroidx/media3/extractor/c$b;->a:Z

    .line 636
    if-eqz v0, :cond_29

    .line 638
    iget v0, v11, Landroidx/media3/extractor/c$b;->b:I

    .line 640
    iget-boolean v1, v11, Landroidx/media3/extractor/c$b;->d:Z

    .line 642
    iget v2, v11, Landroidx/media3/extractor/c$b;->e:I

    .line 644
    invoke-static {v0, v1, v2}, Landroidx/media3/extractor/c;->c(IZI)I

    .line 647
    move-result v14

    .line 648
    goto :goto_1b

    .line 649
    :cond_29
    iget v0, v11, Landroidx/media3/extractor/c$b;->c:I

    .line 651
    if-lez v0, :cond_2b

    .line 653
    const/16 v17, 0x1

    .line 655
    add-int/lit8 v0, v0, 0x1

    .line 657
    iget v1, v11, Landroidx/media3/extractor/c$b;->g:I

    .line 659
    const/4 v2, 0x4

    .line 660
    if-ne v1, v2, :cond_2a

    .line 662
    const/16 v1, 0x11

    .line 664
    if-ne v0, v1, :cond_2a

    .line 666
    const/16 v0, 0x15

    .line 668
    :cond_2a
    move v14, v0

    .line 669
    goto :goto_1b

    .line 670
    :cond_2b
    iget v0, v11, Landroidx/media3/extractor/c$b;->g:I

    .line 672
    if-eqz v0, :cond_30

    .line 674
    const/4 v2, 0x1

    .line 675
    if-eq v0, v2, :cond_2f

    .line 677
    const/4 v15, 0x2

    .line 678
    if-eq v0, v15, :cond_2e

    .line 680
    const/4 v2, 0x3

    .line 681
    if-eq v0, v2, :cond_2d

    .line 683
    const/4 v2, 0x4

    .line 684
    if-eq v0, v2, :cond_2c

    .line 686
    new-instance v0, Ljava/lang/StringBuilder;

    .line 688
    const-string v1, "AC-4 level "

    .line 690
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 693
    iget v1, v11, Landroidx/media3/extractor/c$b;->g:I

    .line 695
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 698
    const-string v1, " has not been defined."

    .line 700
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 703
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 706
    move-result-object v0

    .line 707
    const-string v1, "Ac4Util"

    .line 709
    invoke-static {v1, v0}, Landroidx/media3/common/util/c0;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 712
    :goto_1a
    move v14, v15

    .line 713
    goto :goto_1b

    .line 714
    :cond_2c
    const/16 v14, 0xc

    .line 716
    goto :goto_1b

    .line 717
    :cond_2d
    const/16 v14, 0xa

    .line 719
    goto :goto_1b

    .line 720
    :cond_2e
    move v14, v9

    .line 721
    goto :goto_1b

    .line 722
    :cond_2f
    const/4 v14, 0x6

    .line 723
    goto :goto_1b

    .line 724
    :cond_30
    const/4 v15, 0x2

    .line 725
    goto :goto_1a

    .line 726
    :goto_1b
    if-lez v14, :cond_31

    .line 728
    iget v0, v11, Landroidx/media3/extractor/c$b;->f:I

    .line 730
    iget v1, v11, Landroidx/media3/extractor/c$b;->g:I

    .line 732
    invoke-static {v6, v0, v1}, Landroidx/media3/extractor/c;->a(III)Ljava/lang/String;

    .line 735
    move-result-object v0

    .line 736
    new-instance v1, Landroidx/media3/common/m0$b;

    .line 738
    invoke-direct {v1}, Landroidx/media3/common/m0$b;-><init>()V

    .line 741
    move-object/from16 v2, p1

    .line 743
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->k0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 746
    const-string v2, "audio/ac4"

    .line 748
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->A0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 751
    invoke-virtual {v1, v14}, Landroidx/media3/common/m0$b;->U(I)Landroidx/media3/common/m0$b;

    .line 754
    invoke-virtual {v1, v7}, Landroidx/media3/common/m0$b;->B0(I)Landroidx/media3/common/m0$b;

    .line 757
    move-object/from16 v2, p3

    .line 759
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->d0(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/m0$b;

    .line 762
    move-object/from16 v2, p2

    .line 764
    invoke-virtual {v1, v2}, Landroidx/media3/common/m0$b;->o0(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 767
    invoke-virtual {v1, v0}, Landroidx/media3/common/m0$b;->V(Ljava/lang/String;)Landroidx/media3/common/m0$b;

    .line 770
    invoke-virtual {v1}, Landroidx/media3/common/m0$b;->Q()Landroidx/media3/common/m0;

    .line 773
    move-result-object v0

    .line 774
    return-object v0

    .line 775
    :cond_31
    const-string v0, "Cannot determine channel count of presentation."

    .line 777
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 780
    move-result-object v0

    .line 781
    throw v0

    .line 782
    :cond_32
    new-instance v0, Ljava/lang/StringBuilder;

    .line 784
    const-string v1, "Unsupported AC-4 DSI version: "

    .line 786
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 789
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 792
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 795
    move-result-object v0

    .line 796
    invoke-static {v0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 799
    move-result-object v0

    .line 800
    throw v0
.end method

.method public static f(Ljava/nio/ByteBuffer;)I
    .locals 3

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    new-array v1, v0, [B

    .line 5
    invoke-virtual {p0}, Ljava/nio/Buffer;->position()I

    .line 8
    move-result v2

    .line 9
    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 12
    invoke-virtual {p0, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 15
    new-instance p0, Landroidx/media3/common/util/r0;

    .line 17
    invoke-direct {p0, v1, v0}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 20
    invoke-static {p0}, Landroidx/media3/extractor/c;->g(Landroidx/media3/common/util/r0;)Landroidx/media3/extractor/c$c;

    .line 23
    move-result-object p0

    .line 24
    iget p0, p0, Landroidx/media3/extractor/c$c;->e:I

    .line 26
    return p0
.end method

.method public static g(Landroidx/media3/common/util/r0;)Landroidx/media3/extractor/c$c;
    .locals 11

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 10
    move-result v0

    .line 11
    const v2, 0xffff

    .line 14
    const/4 v3, 0x4

    .line 15
    if-ne v0, v2, :cond_0

    .line 17
    const/16 v0, 0x18

    .line 19
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 22
    move-result v0

    .line 23
    const/4 v2, 0x7

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    move v2, v3

    .line 26
    :goto_0
    add-int/2addr v0, v2

    .line 27
    const v2, 0xac41

    .line 30
    if-ne v1, v2, :cond_1

    .line 32
    add-int/lit8 v0, v0, 0x2

    .line 34
    :cond_1
    move v8, v0

    .line 35
    const/4 v0, 0x2

    .line 36
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 39
    move-result v1

    .line 40
    const/4 v2, 0x3

    .line 41
    if-ne v1, v2, :cond_2

    .line 43
    invoke-static {p0, v0}, Landroidx/media3/extractor/c;->k(Landroidx/media3/common/util/r0;I)I

    .line 46
    move-result v4

    .line 47
    add-int/2addr v1, v4

    .line 48
    :cond_2
    move v5, v1

    .line 49
    const/16 v1, 0xa

    .line 51
    invoke-virtual {p0, v1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 54
    move-result v1

    .line 55
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 58
    move-result v4

    .line 59
    if-eqz v4, :cond_3

    .line 61
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 64
    move-result v4

    .line 65
    if-lez v4, :cond_3

    .line 67
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 70
    :cond_3
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 73
    move-result v4

    .line 74
    const v6, 0xac44

    .line 77
    const v7, 0xbb80

    .line 80
    if-eqz v4, :cond_4

    .line 82
    move v4, v7

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    move v4, v7

    .line 85
    move v7, v6

    .line 86
    :goto_1
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/r0;->h(I)I

    .line 89
    move-result p0

    .line 90
    if-ne v7, v6, :cond_5

    .line 92
    const/16 v6, 0xd

    .line 94
    if-ne p0, v6, :cond_5

    .line 96
    sget-object v0, Landroidx/media3/extractor/c;->y:[I

    .line 98
    aget p0, v0, p0

    .line 100
    :goto_2
    move v9, p0

    .line 101
    goto :goto_5

    .line 102
    :cond_5
    if-ne v7, v4, :cond_b

    .line 104
    sget-object v4, Landroidx/media3/extractor/c;->y:[I

    .line 106
    array-length v6, v4

    .line 107
    if-ge p0, v6, :cond_b

    .line 109
    aget v4, v4, p0

    .line 111
    rem-int/lit8 v1, v1, 0x5

    .line 113
    const/16 v6, 0x8

    .line 115
    const/4 v9, 0x1

    .line 116
    if-eq v1, v9, :cond_9

    .line 118
    const/16 v9, 0xb

    .line 120
    if-eq v1, v0, :cond_8

    .line 122
    if-eq v1, v2, :cond_9

    .line 124
    if-eq v1, v3, :cond_6

    .line 126
    goto :goto_4

    .line 127
    :cond_6
    if-eq p0, v2, :cond_7

    .line 129
    if-eq p0, v6, :cond_7

    .line 131
    if-ne p0, v9, :cond_a

    .line 133
    :cond_7
    :goto_3
    add-int/lit8 p0, v4, 0x1

    .line 135
    goto :goto_2

    .line 136
    :cond_8
    if-eq p0, v6, :cond_7

    .line 138
    if-ne p0, v9, :cond_a

    .line 140
    goto :goto_3

    .line 141
    :cond_9
    if-eq p0, v2, :cond_7

    .line 143
    if-ne p0, v6, :cond_a

    .line 145
    goto :goto_3

    .line 146
    :cond_a
    :goto_4
    move v9, v4

    .line 147
    goto :goto_5

    .line 148
    :cond_b
    const/4 p0, 0x0

    .line 149
    goto :goto_2

    .line 150
    :goto_5
    new-instance v4, Landroidx/media3/extractor/c$c;

    .line 152
    const/4 v6, 0x2

    .line 153
    const/4 v10, 0x0

    .line 154
    invoke-direct/range {v4 .. v10}, Landroidx/media3/extractor/c$c;-><init>(IIIIILandroidx/media3/extractor/c$a;)V

    .line 157
    return-object v4
.end method

.method public static h([BI)I
    .locals 4

    .prologue
    .line 1
    array-length v0, p0

    .line 2
    const/4 v1, 0x7

    .line 3
    if-ge v0, v1, :cond_0

    .line 5
    const/4 p0, -0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 v0, 0x2

    .line 8
    aget-byte v0, p0, v0

    .line 10
    and-int/lit16 v0, v0, 0xff

    .line 12
    shl-int/lit8 v0, v0, 0x8

    .line 14
    const/4 v2, 0x3

    .line 15
    aget-byte v2, p0, v2

    .line 17
    and-int/lit16 v2, v2, 0xff

    .line 19
    or-int/2addr v0, v2

    .line 20
    const v2, 0xffff

    .line 23
    const/4 v3, 0x4

    .line 24
    if-ne v0, v2, :cond_1

    .line 26
    aget-byte v0, p0, v3

    .line 28
    and-int/lit16 v0, v0, 0xff

    .line 30
    shl-int/lit8 v0, v0, 0x10

    .line 32
    const/4 v2, 0x5

    .line 33
    aget-byte v2, p0, v2

    .line 35
    and-int/lit16 v2, v2, 0xff

    .line 37
    shl-int/lit8 v2, v2, 0x8

    .line 39
    or-int/2addr v0, v2

    .line 40
    const/4 v2, 0x6

    .line 41
    aget-byte p0, p0, v2

    .line 43
    and-int/lit16 p0, p0, 0xff

    .line 45
    or-int/2addr v0, p0

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move v1, v3

    .line 48
    :goto_0
    const p0, 0xac41

    .line 51
    if-ne p1, p0, :cond_2

    .line 53
    add-int/lit8 v1, v1, 0x2

    .line 55
    :cond_2
    add-int/2addr v0, v1

    .line 56
    return v0
.end method

.method private static i(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 5
    move-result v1

    .line 6
    const/4 v2, 0x2

    .line 7
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/r0;->s(I)V

    .line 10
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 13
    move-result v2

    .line 14
    if-eqz v2, :cond_0

    .line 16
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 19
    :cond_0
    const/4 v0, 0x7

    .line 20
    if-lt v1, v0, :cond_1

    .line 22
    const/16 v0, 0xa

    .line 24
    if-gt v1, v0, :cond_1

    .line 26
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->r()V

    .line 29
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_4

    .line 35
    const/4 v0, 0x3

    .line 36
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 39
    move-result v0

    .line 40
    iget v2, p1, Landroidx/media3/extractor/c$b;->b:I

    .line 42
    const/4 v3, -0x1

    .line 43
    if-ne v2, v3, :cond_3

    .line 45
    if-ltz v1, :cond_3

    .line 47
    const/16 v2, 0xf

    .line 49
    if-gt v1, v2, :cond_3

    .line 51
    if-eqz v0, :cond_2

    .line 53
    const/4 v2, 0x1

    .line 54
    if-ne v0, v2, :cond_3

    .line 56
    :cond_2
    iput v1, p1, Landroidx/media3/extractor/c$b;->b:I

    .line 58
    :cond_3
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_4

    .line 64
    invoke-static {p0}, Landroidx/media3/extractor/c;->m(Landroidx/media3/common/util/r0;)V

    .line 67
    :cond_4
    return-void
.end method

.method private static j(Landroidx/media3/common/util/r0;Landroidx/media3/extractor/c$b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x8

    .line 11
    invoke-virtual {p0, v2}, Landroidx/media3/common/util/r0;->h(I)I

    .line 14
    move-result v2

    .line 15
    const/4 v3, 0x0

    .line 16
    :goto_0
    if-ge v3, v2, :cond_4

    .line 18
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 21
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 24
    move-result v4

    .line 25
    if-eqz v4, :cond_0

    .line 27
    const/4 v4, 0x5

    .line 28
    invoke-virtual {p0, v4}, Landroidx/media3/common/util/r0;->s(I)V

    .line 31
    :cond_0
    if-eqz v1, :cond_1

    .line 33
    const/16 v4, 0x18

    .line 35
    invoke-virtual {p0, v4}, Landroidx/media3/common/util/r0;->s(I)V

    .line 38
    goto :goto_1

    .line 39
    :cond_1
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 42
    move-result v4

    .line 43
    const/4 v5, 0x4

    .line 44
    if-eqz v4, :cond_3

    .line 46
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 49
    move-result v4

    .line 50
    if-nez v4, :cond_2

    .line 52
    invoke-virtual {p0, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 55
    :cond_2
    const/4 v4, 0x6

    .line 56
    invoke-virtual {p0, v4}, Landroidx/media3/common/util/r0;->h(I)I

    .line 59
    move-result v4

    .line 60
    add-int/lit8 v4, v4, 0x1

    .line 62
    iput v4, p1, Landroidx/media3/extractor/c$b;->c:I

    .line 64
    :cond_3
    invoke-virtual {p0, v5}, Landroidx/media3/common/util/r0;->s(I)V

    .line 67
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_4
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_5

    .line 76
    const/4 p1, 0x3

    .line 77
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 80
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 83
    move-result p1

    .line 84
    if-eqz p1, :cond_5

    .line 86
    invoke-static {p0}, Landroidx/media3/extractor/c;->m(Landroidx/media3/common/util/r0;)V

    .line 89
    :cond_5
    return-void
.end method

.method private static k(Landroidx/media3/common/util/r0;I)I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 5
    move-result v1

    .line 6
    add-int/2addr v1, v0

    .line 7
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->g()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    return v1

    .line 14
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 16
    shl-int v0, v1, p1

    .line 18
    goto :goto_0
.end method

.method private static l(Landroidx/media3/common/util/r0;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/r0;->b()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x42

    .line 7
    if-ge v0, v1, :cond_0

    .line 9
    const/4 p0, 0x0

    .line 10
    return p0

    .line 11
    :cond_0
    invoke-virtual {p0, v1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 14
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method private static m(Landroidx/media3/common/util/r0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/ParserException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x6

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 5
    move-result v0

    .line 6
    const/4 v1, 0x2

    .line 7
    if-lt v0, v1, :cond_0

    .line 9
    const/16 v1, 0x2a

    .line 11
    if-gt v0, v1, :cond_0

    .line 13
    mul-int/lit8 v0, v0, 0x8

    .line 15
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/r0;->s(I)V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 22
    move-result-object p0

    .line 23
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 26
    move-result-object p0

    .line 27
    const-string v0, "Invalid language tag bytes number: %d. Must be between 2 and 42."

    .line 29
    invoke-static {v0, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    move-result-object p0

    .line 33
    invoke-static {p0}, Landroidx/media3/common/ParserException;->f(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    .line 36
    move-result-object p0

    .line 37
    throw p0
.end method
