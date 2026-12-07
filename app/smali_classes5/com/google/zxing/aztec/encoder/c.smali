.class public final Lcom/google/zxing/aztec/encoder/c;
.super Ljava/lang/Object;
.source "Encoder.java"


# static fields
.field public static final a:I = 0x21

.field public static final b:I = 0x0

.field private static final c:I = 0x20

.field private static final d:I = 0x4

.field private static final e:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x21

    .line 3
    new-array v0, v0, [I

    .line 5
    fill-array-data v0, :array_0

    .line 8
    sput-object v0, Lcom/google/zxing/aztec/encoder/c;->e:[I

    .line 10
    return-void

    .line 5
    :array_0
    .array-data 4
        0x4
        0x6
        0x6
        0x8
        0x8
        0x8
        0x8
        0x8
        0x8
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xa
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
        0xc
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

.method private static a(Lcom/google/zxing/common/a;II)[I
    .locals 7

    .prologue
    .line 1
    new-array p2, p2, [I

    .line 3
    invoke-virtual {p0}, Lcom/google/zxing/common/a;->l()I

    .line 6
    move-result v0

    .line 7
    div-int/2addr v0, p1

    .line 8
    const/4 v1, 0x0

    .line 9
    move v2, v1

    .line 10
    :goto_0
    if-ge v2, v0, :cond_2

    .line 12
    move v3, v1

    .line 13
    move v4, v3

    .line 14
    :goto_1
    if-ge v3, p1, :cond_1

    .line 16
    mul-int v5, v2, p1

    .line 18
    add-int/2addr v5, v3

    .line 19
    invoke-virtual {p0, v5}, Lcom/google/zxing/common/a;->h(I)Z

    .line 22
    move-result v5

    .line 23
    if-eqz v5, :cond_0

    .line 25
    sub-int v5, p1, v3

    .line 27
    const/4 v6, 0x1

    .line 28
    sub-int/2addr v5, v6

    .line 29
    shl-int v5, v6, v5

    .line 31
    goto :goto_2

    .line 32
    :cond_0
    move v5, v1

    .line 33
    :goto_2
    or-int/2addr v4, v5

    .line 34
    add-int/lit8 v3, v3, 0x1

    .line 36
    goto :goto_1

    .line 37
    :cond_1
    aput v4, p2, v2

    .line 39
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    return-object p2
.end method

.method private static b(Lcom/google/zxing/common/b;II)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p2, :cond_1

    .line 4
    sub-int v1, p1, v0

    .line 6
    move v2, v1

    .line 7
    :goto_1
    add-int v3, p1, v0

    .line 9
    if-gt v2, v3, :cond_0

    .line 11
    invoke-virtual {p0, v2, v1}, Lcom/google/zxing/common/b;->p(II)V

    .line 14
    invoke-virtual {p0, v2, v3}, Lcom/google/zxing/common/b;->p(II)V

    .line 17
    invoke-virtual {p0, v1, v2}, Lcom/google/zxing/common/b;->p(II)V

    .line 20
    invoke-virtual {p0, v3, v2}, Lcom/google/zxing/common/b;->p(II)V

    .line 23
    add-int/lit8 v2, v2, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    add-int/lit8 v0, v0, 0x2

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    sub-int v0, p1, p2

    .line 31
    invoke-virtual {p0, v0, v0}, Lcom/google/zxing/common/b;->p(II)V

    .line 34
    add-int/lit8 v1, v0, 0x1

    .line 36
    invoke-virtual {p0, v1, v0}, Lcom/google/zxing/common/b;->p(II)V

    .line 39
    invoke-virtual {p0, v0, v1}, Lcom/google/zxing/common/b;->p(II)V

    .line 42
    add-int/2addr p1, p2

    .line 43
    invoke-virtual {p0, p1, v0}, Lcom/google/zxing/common/b;->p(II)V

    .line 46
    invoke-virtual {p0, p1, v1}, Lcom/google/zxing/common/b;->p(II)V

    .line 49
    add-int/lit8 p2, p1, -0x1

    .line 51
    invoke-virtual {p0, p1, p2}, Lcom/google/zxing/common/b;->p(II)V

    .line 54
    return-void
.end method

.method private static c(Lcom/google/zxing/common/b;ZILcom/google/zxing/common/a;)V
    .locals 2

    .prologue
    .line 1
    div-int/lit8 p2, p2, 0x2

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p1, :cond_4

    .line 6
    :goto_0
    const/4 p1, 0x7

    .line 7
    if-ge v0, p1, :cond_9

    .line 9
    add-int/lit8 p1, p2, -0x3

    .line 11
    add-int/2addr p1, v0

    .line 12
    invoke-virtual {p3, v0}, Lcom/google/zxing/common/a;->h(I)Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    add-int/lit8 v1, p2, -0x5

    .line 20
    invoke-virtual {p0, p1, v1}, Lcom/google/zxing/common/b;->p(II)V

    .line 23
    :cond_0
    add-int/lit8 v1, v0, 0x7

    .line 25
    invoke-virtual {p3, v1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 28
    move-result v1

    .line 29
    if-eqz v1, :cond_1

    .line 31
    add-int/lit8 v1, p2, 0x5

    .line 33
    invoke-virtual {p0, v1, p1}, Lcom/google/zxing/common/b;->p(II)V

    .line 36
    :cond_1
    rsub-int/lit8 v1, v0, 0x14

    .line 38
    invoke-virtual {p3, v1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 44
    add-int/lit8 v1, p2, 0x5

    .line 46
    invoke-virtual {p0, p1, v1}, Lcom/google/zxing/common/b;->p(II)V

    .line 49
    :cond_2
    rsub-int/lit8 v1, v0, 0x1b

    .line 51
    invoke-virtual {p3, v1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_3

    .line 57
    add-int/lit8 v1, p2, -0x5

    .line 59
    invoke-virtual {p0, v1, p1}, Lcom/google/zxing/common/b;->p(II)V

    .line 62
    :cond_3
    add-int/lit8 v0, v0, 0x1

    .line 64
    goto :goto_0

    .line 65
    :cond_4
    :goto_1
    const/16 p1, 0xa

    .line 67
    if-ge v0, p1, :cond_9

    .line 69
    add-int/lit8 p1, p2, -0x5

    .line 71
    add-int/2addr p1, v0

    .line 72
    div-int/lit8 v1, v0, 0x5

    .line 74
    add-int/2addr v1, p1

    .line 75
    invoke-virtual {p3, v0}, Lcom/google/zxing/common/a;->h(I)Z

    .line 78
    move-result p1

    .line 79
    if-eqz p1, :cond_5

    .line 81
    add-int/lit8 p1, p2, -0x7

    .line 83
    invoke-virtual {p0, v1, p1}, Lcom/google/zxing/common/b;->p(II)V

    .line 86
    :cond_5
    add-int/lit8 p1, v0, 0xa

    .line 88
    invoke-virtual {p3, p1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 91
    move-result p1

    .line 92
    if-eqz p1, :cond_6

    .line 94
    add-int/lit8 p1, p2, 0x7

    .line 96
    invoke-virtual {p0, p1, v1}, Lcom/google/zxing/common/b;->p(II)V

    .line 99
    :cond_6
    rsub-int/lit8 p1, v0, 0x1d

    .line 101
    invoke-virtual {p3, p1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 104
    move-result p1

    .line 105
    if-eqz p1, :cond_7

    .line 107
    add-int/lit8 p1, p2, 0x7

    .line 109
    invoke-virtual {p0, v1, p1}, Lcom/google/zxing/common/b;->p(II)V

    .line 112
    :cond_7
    rsub-int/lit8 p1, v0, 0x27

    .line 114
    invoke-virtual {p3, p1}, Lcom/google/zxing/common/a;->h(I)Z

    .line 117
    move-result p1

    .line 118
    if-eqz p1, :cond_8

    .line 120
    add-int/lit8 p1, p2, -0x7

    .line 122
    invoke-virtual {p0, p1, v1}, Lcom/google/zxing/common/b;->p(II)V

    .line 125
    :cond_8
    add-int/lit8 v0, v0, 0x1

    .line 127
    goto :goto_1

    .line 128
    :cond_9
    return-void
.end method

.method public static d([B)Lcom/google/zxing/aztec/encoder/a;
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x21

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {p0, v0, v1}, Lcom/google/zxing/aztec/encoder/c;->e([BII)Lcom/google/zxing/aztec/encoder/a;

    .line 7
    move-result-object p0

    .line 8
    return-object p0
.end method

.method public static e([BII)Lcom/google/zxing/aztec/encoder/a;
    .locals 19

    .prologue
    .line 1
    new-instance v0, Lcom/google/zxing/aztec/encoder/d;

    .line 3
    move-object/from16 v1, p0

    .line 5
    invoke-direct {v0, v1}, Lcom/google/zxing/aztec/encoder/d;-><init>([B)V

    .line 8
    invoke-virtual {v0}, Lcom/google/zxing/aztec/encoder/d;->a()Lcom/google/zxing/common/a;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, Lcom/google/zxing/common/a;->l()I

    .line 15
    move-result v1

    .line 16
    mul-int v1, v1, p1

    .line 18
    div-int/lit8 v1, v1, 0x64

    .line 20
    const/16 v2, 0xb

    .line 22
    add-int/2addr v1, v2

    .line 23
    invoke-virtual {v0}, Lcom/google/zxing/common/a;->l()I

    .line 26
    move-result v3

    .line 27
    add-int/2addr v3, v1

    .line 28
    const/16 v4, 0x20

    .line 30
    const/4 v6, 0x1

    .line 31
    if-eqz p2, :cond_5

    .line 33
    if-gez p2, :cond_0

    .line 35
    move v3, v6

    .line 36
    goto :goto_0

    .line 37
    :cond_0
    const/4 v3, 0x0

    .line 38
    :goto_0
    invoke-static/range {p2 .. p2}, Ljava/lang/Math;->abs(I)I

    .line 41
    move-result v7

    .line 42
    if-eqz v3, :cond_1

    .line 44
    const/4 v4, 0x4

    .line 45
    :cond_1
    if-gt v7, v4, :cond_4

    .line 47
    invoke-static {v7, v3}, Lcom/google/zxing/aztec/encoder/c;->j(IZ)I

    .line 50
    move-result v4

    .line 51
    sget-object v8, Lcom/google/zxing/aztec/encoder/c;->e:[I

    .line 53
    aget v8, v8, v7

    .line 55
    rem-int v9, v4, v8

    .line 57
    sub-int v9, v4, v9

    .line 59
    invoke-static {v0, v8}, Lcom/google/zxing/aztec/encoder/c;->i(Lcom/google/zxing/common/a;I)Lcom/google/zxing/common/a;

    .line 62
    move-result-object v0

    .line 63
    invoke-virtual {v0}, Lcom/google/zxing/common/a;->l()I

    .line 66
    move-result v10

    .line 67
    add-int/2addr v10, v1

    .line 68
    const-string v1, "Data to large for user specified layer"

    .line 70
    if-gt v10, v9, :cond_3

    .line 72
    if-eqz v3, :cond_d

    .line 74
    invoke-virtual {v0}, Lcom/google/zxing/common/a;->l()I

    .line 77
    move-result v9

    .line 78
    shl-int/lit8 v10, v8, 0x6

    .line 80
    if-gt v9, v10, :cond_2

    .line 82
    goto/16 :goto_4

    .line 84
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 86
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 89
    throw v0

    .line 90
    :cond_3
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 92
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 95
    throw v0

    .line 96
    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 98
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 101
    move-result-object v1

    .line 102
    filled-new-array {v1}, [Ljava/lang/Object;

    .line 105
    move-result-object v1

    .line 106
    const-string v2, "Illegal value %s for layers"

    .line 108
    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 111
    move-result-object v1

    .line 112
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 115
    throw v0

    .line 116
    :cond_5
    const/4 v7, 0x0

    .line 117
    const/4 v8, 0x0

    .line 118
    const/4 v9, 0x0

    .line 119
    :goto_1
    if-gt v8, v4, :cond_1d

    .line 121
    const/4 v10, 0x3

    .line 122
    if-gt v8, v10, :cond_6

    .line 124
    move v10, v6

    .line 125
    goto :goto_2

    .line 126
    :cond_6
    const/4 v10, 0x0

    .line 127
    :goto_2
    if-eqz v10, :cond_7

    .line 129
    add-int/lit8 v11, v8, 0x1

    .line 131
    goto :goto_3

    .line 132
    :cond_7
    move v11, v8

    .line 133
    :goto_3
    invoke-static {v11, v10}, Lcom/google/zxing/aztec/encoder/c;->j(IZ)I

    .line 136
    move-result v12

    .line 137
    if-gt v3, v12, :cond_b

    .line 139
    if-eqz v7, :cond_8

    .line 141
    sget-object v13, Lcom/google/zxing/aztec/encoder/c;->e:[I

    .line 143
    aget v13, v13, v11

    .line 145
    if-eq v9, v13, :cond_9

    .line 147
    :cond_8
    sget-object v7, Lcom/google/zxing/aztec/encoder/c;->e:[I

    .line 149
    aget v7, v7, v11

    .line 151
    invoke-static {v0, v7}, Lcom/google/zxing/aztec/encoder/c;->i(Lcom/google/zxing/common/a;I)Lcom/google/zxing/common/a;

    .line 154
    move-result-object v9

    .line 155
    move-object/from16 v18, v9

    .line 157
    move v9, v7

    .line 158
    move-object/from16 v7, v18

    .line 160
    :cond_9
    rem-int v13, v12, v9

    .line 162
    sub-int v13, v12, v13

    .line 164
    if-eqz v10, :cond_a

    .line 166
    invoke-virtual {v7}, Lcom/google/zxing/common/a;->l()I

    .line 169
    move-result v14

    .line 170
    shl-int/lit8 v15, v9, 0x6

    .line 172
    if-gt v14, v15, :cond_b

    .line 174
    :cond_a
    invoke-virtual {v7}, Lcom/google/zxing/common/a;->l()I

    .line 177
    move-result v14

    .line 178
    add-int/2addr v14, v1

    .line 179
    if-le v14, v13, :cond_c

    .line 181
    :cond_b
    move/from16 p1, v6

    .line 183
    goto/16 :goto_11

    .line 185
    :cond_c
    move-object v0, v7

    .line 186
    move v8, v9

    .line 187
    move v3, v10

    .line 188
    move v7, v11

    .line 189
    move v4, v12

    .line 190
    :cond_d
    :goto_4
    invoke-static {v0, v4, v8}, Lcom/google/zxing/aztec/encoder/c;->f(Lcom/google/zxing/common/a;II)Lcom/google/zxing/common/a;

    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {v0}, Lcom/google/zxing/common/a;->l()I

    .line 197
    move-result v0

    .line 198
    div-int/2addr v0, v8

    .line 199
    invoke-static {v3, v7, v0}, Lcom/google/zxing/aztec/encoder/c;->g(ZII)Lcom/google/zxing/common/a;

    .line 202
    move-result-object v4

    .line 203
    if-eqz v3, :cond_e

    .line 205
    goto :goto_5

    .line 206
    :cond_e
    const/16 v2, 0xe

    .line 208
    :goto_5
    shl-int/lit8 v8, v7, 0x2

    .line 210
    add-int/2addr v2, v8

    .line 211
    new-array v8, v2, [I

    .line 213
    const/4 v9, 0x2

    .line 214
    if-eqz v3, :cond_10

    .line 216
    const/4 v10, 0x0

    .line 217
    :goto_6
    if-ge v10, v2, :cond_f

    .line 219
    aput v10, v8, v10

    .line 221
    add-int/lit8 v10, v10, 0x1

    .line 223
    goto :goto_6

    .line 224
    :cond_f
    move v12, v2

    .line 225
    goto :goto_8

    .line 226
    :cond_10
    add-int/lit8 v10, v2, 0x1

    .line 228
    div-int/lit8 v11, v2, 0x2

    .line 230
    add-int/lit8 v12, v11, -0x1

    .line 232
    div-int/lit8 v12, v12, 0xf

    .line 234
    mul-int/2addr v12, v9

    .line 235
    add-int/2addr v12, v10

    .line 236
    div-int/lit8 v10, v12, 0x2

    .line 238
    const/4 v13, 0x0

    .line 239
    :goto_7
    if-ge v13, v11, :cond_11

    .line 241
    div-int/lit8 v14, v13, 0xf

    .line 243
    add-int/2addr v14, v13

    .line 244
    sub-int v15, v11, v13

    .line 246
    sub-int/2addr v15, v6

    .line 247
    sub-int v16, v10, v14

    .line 249
    add-int/lit8 v16, v16, -0x1

    .line 251
    aput v16, v8, v15

    .line 253
    add-int v15, v11, v13

    .line 255
    add-int/2addr v14, v10

    .line 256
    add-int/2addr v14, v6

    .line 257
    aput v14, v8, v15

    .line 259
    add-int/lit8 v13, v13, 0x1

    .line 261
    goto :goto_7

    .line 262
    :cond_11
    :goto_8
    new-instance v10, Lcom/google/zxing/common/b;

    .line 264
    invoke-direct {v10, v12, v12}, Lcom/google/zxing/common/b;-><init>(II)V

    .line 267
    const/4 v11, 0x0

    .line 268
    const/4 v13, 0x0

    .line 269
    :goto_9
    if-ge v11, v7, :cond_19

    .line 271
    sub-int v14, v7, v11

    .line 273
    shl-int/2addr v14, v9

    .line 274
    if-eqz v3, :cond_12

    .line 276
    const/16 v15, 0x9

    .line 278
    goto :goto_a

    .line 279
    :cond_12
    const/16 v15, 0xc

    .line 281
    :goto_a
    add-int/2addr v14, v15

    .line 282
    const/4 v15, 0x0

    .line 283
    :goto_b
    if-ge v15, v14, :cond_18

    .line 285
    shl-int/lit8 v16, v15, 0x1

    .line 287
    const/4 v5, 0x0

    .line 288
    :goto_c
    if-ge v5, v9, :cond_17

    .line 290
    add-int v17, v13, v16

    .line 292
    move/from16 p1, v6

    .line 294
    add-int v6, v17, v5

    .line 296
    invoke-virtual {v1, v6}, Lcom/google/zxing/common/a;->h(I)Z

    .line 299
    move-result v6

    .line 300
    if-eqz v6, :cond_13

    .line 302
    shl-int/lit8 v6, v11, 0x1

    .line 304
    add-int v17, v6, v5

    .line 306
    move/from16 p2, v9

    .line 308
    aget v9, v8, v17

    .line 310
    add-int/2addr v6, v15

    .line 311
    aget v6, v8, v6

    .line 313
    invoke-virtual {v10, v9, v6}, Lcom/google/zxing/common/b;->p(II)V

    .line 316
    goto :goto_d

    .line 317
    :cond_13
    move/from16 p2, v9

    .line 319
    :goto_d
    shl-int/lit8 v6, v14, 0x1

    .line 321
    add-int/2addr v6, v13

    .line 322
    add-int v6, v6, v16

    .line 324
    add-int/2addr v6, v5

    .line 325
    invoke-virtual {v1, v6}, Lcom/google/zxing/common/a;->h(I)Z

    .line 328
    move-result v6

    .line 329
    if-eqz v6, :cond_14

    .line 331
    shl-int/lit8 v6, v11, 0x1

    .line 333
    add-int v9, v6, v15

    .line 335
    aget v9, v8, v9

    .line 337
    add-int/lit8 v17, v2, -0x1

    .line 339
    sub-int v17, v17, v6

    .line 341
    sub-int v17, v17, v5

    .line 343
    aget v6, v8, v17

    .line 345
    invoke-virtual {v10, v9, v6}, Lcom/google/zxing/common/b;->p(II)V

    .line 348
    :cond_14
    shl-int/lit8 v6, v14, 0x2

    .line 350
    add-int/2addr v6, v13

    .line 351
    add-int v6, v6, v16

    .line 353
    add-int/2addr v6, v5

    .line 354
    invoke-virtual {v1, v6}, Lcom/google/zxing/common/a;->h(I)Z

    .line 357
    move-result v6

    .line 358
    if-eqz v6, :cond_15

    .line 360
    add-int/lit8 v6, v2, -0x1

    .line 362
    shl-int/lit8 v9, v11, 0x1

    .line 364
    sub-int/2addr v6, v9

    .line 365
    sub-int v9, v6, v5

    .line 367
    aget v9, v8, v9

    .line 369
    sub-int/2addr v6, v15

    .line 370
    aget v6, v8, v6

    .line 372
    invoke-virtual {v10, v9, v6}, Lcom/google/zxing/common/b;->p(II)V

    .line 375
    :cond_15
    mul-int/lit8 v6, v14, 0x6

    .line 377
    add-int/2addr v6, v13

    .line 378
    add-int v6, v6, v16

    .line 380
    add-int/2addr v6, v5

    .line 381
    invoke-virtual {v1, v6}, Lcom/google/zxing/common/a;->h(I)Z

    .line 384
    move-result v6

    .line 385
    if-eqz v6, :cond_16

    .line 387
    add-int/lit8 v6, v2, -0x1

    .line 389
    shl-int/lit8 v9, v11, 0x1

    .line 391
    sub-int/2addr v6, v9

    .line 392
    sub-int/2addr v6, v15

    .line 393
    aget v6, v8, v6

    .line 395
    add-int/2addr v9, v5

    .line 396
    aget v9, v8, v9

    .line 398
    invoke-virtual {v10, v6, v9}, Lcom/google/zxing/common/b;->p(II)V

    .line 401
    :cond_16
    add-int/lit8 v5, v5, 0x1

    .line 403
    move/from16 v6, p1

    .line 405
    move/from16 v9, p2

    .line 407
    goto :goto_c

    .line 408
    :cond_17
    move/from16 p1, v6

    .line 410
    move/from16 p2, v9

    .line 412
    add-int/lit8 v15, v15, 0x1

    .line 414
    goto/16 :goto_b

    .line 416
    :cond_18
    move/from16 p1, v6

    .line 418
    move/from16 p2, v9

    .line 420
    shl-int/lit8 v5, v14, 0x3

    .line 422
    add-int/2addr v13, v5

    .line 423
    add-int/lit8 v11, v11, 0x1

    .line 425
    goto/16 :goto_9

    .line 427
    :cond_19
    move/from16 p1, v6

    .line 429
    move/from16 p2, v9

    .line 431
    invoke-static {v10, v3, v12, v4}, Lcom/google/zxing/aztec/encoder/c;->c(Lcom/google/zxing/common/b;ZILcom/google/zxing/common/a;)V

    .line 434
    if-eqz v3, :cond_1a

    .line 436
    div-int/lit8 v1, v12, 0x2

    .line 438
    const/4 v2, 0x5

    .line 439
    invoke-static {v10, v1, v2}, Lcom/google/zxing/aztec/encoder/c;->b(Lcom/google/zxing/common/b;II)V

    .line 442
    goto :goto_10

    .line 443
    :cond_1a
    div-int/lit8 v1, v12, 0x2

    .line 445
    const/4 v4, 0x7

    .line 446
    invoke-static {v10, v1, v4}, Lcom/google/zxing/aztec/encoder/c;->b(Lcom/google/zxing/common/b;II)V

    .line 449
    const/4 v4, 0x0

    .line 450
    const/4 v5, 0x0

    .line 451
    :goto_e
    div-int/lit8 v6, v2, 0x2

    .line 453
    add-int/lit8 v6, v6, -0x1

    .line 455
    if-ge v5, v6, :cond_1c

    .line 457
    and-int/lit8 v6, v1, 0x1

    .line 459
    :goto_f
    if-ge v6, v12, :cond_1b

    .line 461
    sub-int v8, v1, v4

    .line 463
    invoke-virtual {v10, v8, v6}, Lcom/google/zxing/common/b;->p(II)V

    .line 466
    add-int v9, v1, v4

    .line 468
    invoke-virtual {v10, v9, v6}, Lcom/google/zxing/common/b;->p(II)V

    .line 471
    invoke-virtual {v10, v6, v8}, Lcom/google/zxing/common/b;->p(II)V

    .line 474
    invoke-virtual {v10, v6, v9}, Lcom/google/zxing/common/b;->p(II)V

    .line 477
    add-int/lit8 v6, v6, 0x2

    .line 479
    goto :goto_f

    .line 480
    :cond_1b
    add-int/lit8 v5, v5, 0xf

    .line 482
    add-int/lit8 v4, v4, 0x10

    .line 484
    goto :goto_e

    .line 485
    :cond_1c
    :goto_10
    new-instance v1, Lcom/google/zxing/aztec/encoder/a;

    .line 487
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 490
    invoke-virtual {v1, v3}, Lcom/google/zxing/aztec/encoder/a;->g(Z)V

    .line 493
    invoke-virtual {v1, v12}, Lcom/google/zxing/aztec/encoder/a;->j(I)V

    .line 496
    invoke-virtual {v1, v7}, Lcom/google/zxing/aztec/encoder/a;->h(I)V

    .line 499
    invoke-virtual {v1, v0}, Lcom/google/zxing/aztec/encoder/a;->f(I)V

    .line 502
    invoke-virtual {v1, v10}, Lcom/google/zxing/aztec/encoder/a;->i(Lcom/google/zxing/common/b;)V

    .line 505
    return-object v1

    .line 506
    :goto_11
    add-int/lit8 v8, v8, 0x1

    .line 508
    move/from16 v6, p1

    .line 510
    goto/16 :goto_1

    .line 512
    :cond_1d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 514
    const-string v1, "Data too large for an Aztec code"

    .line 516
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 519
    throw v0
.end method

.method private static f(Lcom/google/zxing/common/a;II)Lcom/google/zxing/common/a;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/zxing/common/a;->l()I

    .line 4
    move-result v0

    .line 5
    div-int/2addr v0, p2

    .line 6
    new-instance v1, Lcom/google/zxing/common/reedsolomon/d;

    .line 8
    invoke-static {p2}, Lcom/google/zxing/aztec/encoder/c;->h(I)Lcom/google/zxing/common/reedsolomon/a;

    .line 11
    move-result-object v2

    .line 12
    invoke-direct {v1, v2}, Lcom/google/zxing/common/reedsolomon/d;-><init>(Lcom/google/zxing/common/reedsolomon/a;)V

    .line 15
    div-int v2, p1, p2

    .line 17
    invoke-static {p0, p2, v2}, Lcom/google/zxing/aztec/encoder/c;->a(Lcom/google/zxing/common/a;II)[I

    .line 20
    move-result-object p0

    .line 21
    sub-int/2addr v2, v0

    .line 22
    invoke-virtual {v1, p0, v2}, Lcom/google/zxing/common/reedsolomon/d;->b([II)V

    .line 25
    rem-int/2addr p1, p2

    .line 26
    new-instance v0, Lcom/google/zxing/common/a;

    .line 28
    invoke-direct {v0}, Lcom/google/zxing/common/a;-><init>()V

    .line 31
    const/4 v1, 0x0

    .line 32
    invoke-virtual {v0, v1, p1}, Lcom/google/zxing/common/a;->c(II)V

    .line 35
    array-length p1, p0

    .line 36
    :goto_0
    if-ge v1, p1, :cond_0

    .line 38
    aget v2, p0, v1

    .line 40
    invoke-virtual {v0, v2, p2}, Lcom/google/zxing/common/a;->c(II)V

    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-object v0
.end method

.method static g(ZII)Lcom/google/zxing/common/a;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/zxing/common/a;

    .line 3
    invoke-direct {v0}, Lcom/google/zxing/common/a;-><init>()V

    .line 6
    const/4 v1, 0x4

    .line 7
    if-eqz p0, :cond_0

    .line 9
    add-int/lit8 p1, p1, -0x1

    .line 11
    const/4 p0, 0x2

    .line 12
    invoke-virtual {v0, p1, p0}, Lcom/google/zxing/common/a;->c(II)V

    .line 15
    add-int/lit8 p2, p2, -0x1

    .line 17
    const/4 p0, 0x6

    .line 18
    invoke-virtual {v0, p2, p0}, Lcom/google/zxing/common/a;->c(II)V

    .line 21
    const/16 p0, 0x1c

    .line 23
    invoke-static {v0, p0, v1}, Lcom/google/zxing/aztec/encoder/c;->f(Lcom/google/zxing/common/a;II)Lcom/google/zxing/common/a;

    .line 26
    move-result-object p0

    .line 27
    return-object p0

    .line 28
    :cond_0
    add-int/lit8 p1, p1, -0x1

    .line 30
    const/4 p0, 0x5

    .line 31
    invoke-virtual {v0, p1, p0}, Lcom/google/zxing/common/a;->c(II)V

    .line 34
    add-int/lit8 p2, p2, -0x1

    .line 36
    const/16 p0, 0xb

    .line 38
    invoke-virtual {v0, p2, p0}, Lcom/google/zxing/common/a;->c(II)V

    .line 41
    const/16 p0, 0x28

    .line 43
    invoke-static {v0, p0, v1}, Lcom/google/zxing/aztec/encoder/c;->f(Lcom/google/zxing/common/a;II)Lcom/google/zxing/common/a;

    .line 46
    move-result-object p0

    .line 47
    return-object p0
.end method

.method private static h(I)Lcom/google/zxing/common/reedsolomon/a;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    if-eq p0, v0, :cond_4

    .line 4
    const/4 v0, 0x6

    .line 5
    if-eq p0, v0, :cond_3

    .line 7
    const/16 v0, 0x8

    .line 9
    if-eq p0, v0, :cond_2

    .line 11
    const/16 v0, 0xa

    .line 13
    if-eq p0, v0, :cond_1

    .line 15
    const/16 v0, 0xc

    .line 17
    if-ne p0, v0, :cond_0

    .line 19
    sget-object p0, Lcom/google/zxing/common/reedsolomon/a;->h:Lcom/google/zxing/common/reedsolomon/a;

    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 24
    const-string v1, "Unsupported word size "

    .line 26
    invoke-static {p0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 29
    move-result-object p0

    .line 30
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object p0

    .line 34
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 37
    throw v0

    .line 38
    :cond_1
    sget-object p0, Lcom/google/zxing/common/reedsolomon/a;->i:Lcom/google/zxing/common/reedsolomon/a;

    .line 40
    return-object p0

    .line 41
    :cond_2
    sget-object p0, Lcom/google/zxing/common/reedsolomon/a;->n:Lcom/google/zxing/common/reedsolomon/a;

    .line 43
    return-object p0

    .line 44
    :cond_3
    sget-object p0, Lcom/google/zxing/common/reedsolomon/a;->j:Lcom/google/zxing/common/reedsolomon/a;

    .line 46
    return-object p0

    .line 47
    :cond_4
    sget-object p0, Lcom/google/zxing/common/reedsolomon/a;->k:Lcom/google/zxing/common/reedsolomon/a;

    .line 49
    return-object p0
.end method

.method static i(Lcom/google/zxing/common/a;I)Lcom/google/zxing/common/a;
    .locals 9

    .prologue
    .line 1
    new-instance v0, Lcom/google/zxing/common/a;

    .line 3
    invoke-direct {v0}, Lcom/google/zxing/common/a;-><init>()V

    .line 6
    invoke-virtual {p0}, Lcom/google/zxing/common/a;->l()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x1

    .line 11
    shl-int v3, v2, p1

    .line 13
    add-int/lit8 v3, v3, -0x2

    .line 15
    const/4 v4, 0x0

    .line 16
    move v5, v4

    .line 17
    :goto_0
    if-ge v5, v1, :cond_5

    .line 19
    move v6, v4

    .line 20
    move v7, v6

    .line 21
    :goto_1
    if-ge v6, p1, :cond_2

    .line 23
    add-int v8, v5, v6

    .line 25
    if-ge v8, v1, :cond_0

    .line 27
    invoke-virtual {p0, v8}, Lcom/google/zxing/common/a;->h(I)Z

    .line 30
    move-result v8

    .line 31
    if-eqz v8, :cond_1

    .line 33
    :cond_0
    add-int/lit8 v8, p1, -0x1

    .line 35
    sub-int/2addr v8, v6

    .line 36
    shl-int v8, v2, v8

    .line 38
    or-int/2addr v7, v8

    .line 39
    :cond_1
    add-int/lit8 v6, v6, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_2
    and-int v6, v7, v3

    .line 44
    if-ne v6, v3, :cond_3

    .line 46
    invoke-virtual {v0, v6, p1}, Lcom/google/zxing/common/a;->c(II)V

    .line 49
    :goto_2
    add-int/lit8 v5, v5, -0x1

    .line 51
    goto :goto_3

    .line 52
    :cond_3
    if-nez v6, :cond_4

    .line 54
    or-int/lit8 v6, v7, 0x1

    .line 56
    invoke-virtual {v0, v6, p1}, Lcom/google/zxing/common/a;->c(II)V

    .line 59
    goto :goto_2

    .line 60
    :cond_4
    invoke-virtual {v0, v7, p1}, Lcom/google/zxing/common/a;->c(II)V

    .line 63
    :goto_3
    add-int/2addr v5, p1

    .line 64
    goto :goto_0

    .line 65
    :cond_5
    return-object v0
.end method

.method private static j(IZ)I
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    const/16 p1, 0x58

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/16 p1, 0x70

    .line 8
    :goto_0
    shl-int/lit8 v0, p0, 0x4

    .line 10
    add-int/2addr p1, v0

    .line 11
    mul-int/2addr p1, p0

    .line 12
    return p1
.end method
