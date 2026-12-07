.class final Landroidx/media3/exoplayer/video/spherical/f;
.super Ljava/lang/Object;
.source "ProjectionDecoder.java"


# static fields
.field private static final a:I = 0x79746d70

.field private static final b:I = 0x6d736870

.field private static final c:I = 0x72617720

.field private static final d:I = 0x64666c38

.field private static final e:I = 0x6d657368

.field private static final f:I = 0x70726f6a

.field private static final g:I = 0x2710

.field private static final h:I = 0x7d00

.field private static final i:I = 0x1f400


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a([BI)Landroidx/media3/exoplayer/video/spherical/e;
    .locals 5
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 3
    invoke-direct {v0, p0}, Landroidx/media3/common/util/s0;-><init>([B)V

    .line 6
    const/4 p0, 0x0

    .line 7
    :try_start_0
    invoke-static {v0}, Landroidx/media3/exoplayer/video/spherical/f;->c(Landroidx/media3/common/util/s0;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-static {v0}, Landroidx/media3/exoplayer/video/spherical/f;->f(Landroidx/media3/common/util/s0;)Ljava/util/ArrayList;

    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-static {v0}, Landroidx/media3/exoplayer/video/spherical/f;->e(Landroidx/media3/common/util/s0;)Ljava/util/ArrayList;

    .line 21
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 22
    goto :goto_0

    .line 23
    :catch_0
    move-object v0, p0

    .line 24
    :goto_0
    if-nez v0, :cond_1

    .line 26
    return-object p0

    .line 27
    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 30
    move-result v1

    .line 31
    const/4 v2, 0x0

    .line 32
    const/4 v3, 0x1

    .line 33
    if-eq v1, v3, :cond_3

    .line 35
    const/4 v4, 0x2

    .line 36
    if-eq v1, v4, :cond_2

    .line 38
    return-object p0

    .line 39
    :cond_2
    new-instance p0, Landroidx/media3/exoplayer/video/spherical/e;

    .line 41
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v1

    .line 45
    check-cast v1, Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 47
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object v0

    .line 51
    check-cast v0, Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 53
    invoke-direct {p0, v1, v0, p1}, Landroidx/media3/exoplayer/video/spherical/e;-><init>(Landroidx/media3/exoplayer/video/spherical/e$b;Landroidx/media3/exoplayer/video/spherical/e$b;I)V

    .line 56
    return-object p0

    .line 57
    :cond_3
    new-instance p0, Landroidx/media3/exoplayer/video/spherical/e;

    .line 59
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 62
    move-result-object v0

    .line 63
    check-cast v0, Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 65
    invoke-direct {p0, v0, v0, p1}, Landroidx/media3/exoplayer/video/spherical/e;-><init>(Landroidx/media3/exoplayer/video/spherical/e$b;Landroidx/media3/exoplayer/video/spherical/e$b;I)V

    .line 68
    return-object p0
.end method

.method private static b(I)I
    .locals 1

    .prologue
    .line 1
    shr-int/lit8 v0, p0, 0x1

    .line 3
    and-int/lit8 p0, p0, 0x1

    .line 5
    neg-int p0, p0

    .line 6
    xor-int/2addr p0, v0

    .line 7
    return p0
.end method

.method private static c(Landroidx/media3/common/util/s0;)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x4

    .line 2
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 5
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-virtual {p0, v1}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 13
    const p0, 0x70726f6a

    .line 16
    if-ne v0, p0, :cond_0

    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    return v1
.end method

.method private static d(Landroidx/media3/common/util/s0;)Landroidx/media3/exoplayer/video/spherical/e$b;
    .locals 23
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->B()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x2710

    .line 7
    const/4 v2, 0x0

    .line 8
    if-le v0, v1, :cond_0

    .line 10
    return-object v2

    .line 11
    :cond_0
    new-array v1, v0, [F

    .line 13
    const/4 v4, 0x0

    .line 14
    :goto_0
    if-ge v4, v0, :cond_1

    .line 16
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->A()F

    .line 19
    move-result v5

    .line 20
    aput v5, v1, v4

    .line 22
    add-int/lit8 v4, v4, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->B()I

    .line 28
    move-result v4

    .line 29
    const/16 v5, 0x7d00

    .line 31
    if-le v4, v5, :cond_2

    .line 33
    return-object v2

    .line 34
    :cond_2
    const-wide/high16 v5, 0x4000000000000000L    # 2.0

    .line 36
    invoke-static {v5, v6}, Ljava/lang/Math;->log(D)D

    .line 39
    move-result-wide v7

    .line 40
    int-to-double v9, v0

    .line 41
    mul-double/2addr v9, v5

    .line 42
    invoke-static {v9, v10}, Ljava/lang/Math;->log(D)D

    .line 45
    move-result-wide v9

    .line 46
    div-double/2addr v9, v7

    .line 47
    invoke-static {v9, v10}, Ljava/lang/Math;->ceil(D)D

    .line 50
    move-result-wide v9

    .line 51
    double-to-int v9, v9

    .line 52
    new-instance v10, Landroidx/media3/common/util/r0;

    .line 54
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->f()[B

    .line 57
    move-result-object v11

    .line 58
    array-length v12, v11

    .line 59
    invoke-direct {v10, v11, v12}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 62
    invoke-virtual/range {p0 .. p0}, Landroidx/media3/common/util/s0;->g()I

    .line 65
    move-result v11

    .line 66
    const/16 v12, 0x8

    .line 68
    mul-int/2addr v11, v12

    .line 69
    invoke-virtual {v10, v11}, Landroidx/media3/common/util/r0;->q(I)V

    .line 72
    mul-int/lit8 v11, v4, 0x5

    .line 74
    new-array v11, v11, [F

    .line 76
    const/4 v13, 0x5

    .line 77
    new-array v14, v13, [I

    .line 79
    const/4 v15, 0x0

    .line 80
    const/16 v16, 0x0

    .line 82
    :goto_1
    if-ge v15, v4, :cond_6

    .line 84
    move-object/from16 v17, v2

    .line 86
    const/4 v2, 0x0

    .line 87
    :goto_2
    if-ge v2, v13, :cond_5

    .line 89
    aget v18, v14, v2

    .line 91
    invoke-virtual {v10, v9}, Landroidx/media3/common/util/r0;->h(I)I

    .line 94
    move-result v19

    .line 95
    invoke-static/range {v19 .. v19}, Landroidx/media3/exoplayer/video/spherical/f;->b(I)I

    .line 98
    move-result v19

    .line 99
    add-int v3, v18, v19

    .line 101
    if-ge v3, v0, :cond_4

    .line 103
    if-gez v3, :cond_3

    .line 105
    goto :goto_3

    .line 106
    :cond_3
    add-int/lit8 v18, v16, 0x1

    .line 108
    aget v19, v1, v3

    .line 110
    aput v19, v11, v16

    .line 112
    aput v3, v14, v2

    .line 114
    add-int/lit8 v2, v2, 0x1

    .line 116
    move/from16 v16, v18

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    :goto_3
    return-object v17

    .line 120
    :cond_5
    add-int/lit8 v15, v15, 0x1

    .line 122
    move-object/from16 v2, v17

    .line 124
    goto :goto_1

    .line 125
    :cond_6
    move-object/from16 v17, v2

    .line 127
    invoke-virtual {v10}, Landroidx/media3/common/util/r0;->e()I

    .line 130
    move-result v0

    .line 131
    add-int/lit8 v0, v0, 0x7

    .line 133
    and-int/lit8 v0, v0, -0x8

    .line 135
    invoke-virtual {v10, v0}, Landroidx/media3/common/util/r0;->q(I)V

    .line 138
    const/16 v0, 0x20

    .line 140
    invoke-virtual {v10, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 143
    move-result v1

    .line 144
    new-array v2, v1, [Landroidx/media3/exoplayer/video/spherical/e$c;

    .line 146
    const/4 v3, 0x0

    .line 147
    :goto_4
    if-ge v3, v1, :cond_b

    .line 149
    invoke-virtual {v10, v12}, Landroidx/media3/common/util/r0;->h(I)I

    .line 152
    move-result v9

    .line 153
    invoke-virtual {v10, v12}, Landroidx/media3/common/util/r0;->h(I)I

    .line 156
    move-result v13

    .line 157
    invoke-virtual {v10, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 160
    move-result v14

    .line 161
    const v15, 0x1f400

    .line 164
    if-le v14, v15, :cond_7

    .line 166
    return-object v17

    .line 167
    :cond_7
    move v15, v1

    .line 168
    int-to-double v0, v4

    .line 169
    mul-double/2addr v0, v5

    .line 170
    invoke-static {v0, v1}, Ljava/lang/Math;->log(D)D

    .line 173
    move-result-wide v0

    .line 174
    div-double/2addr v0, v7

    .line 175
    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    .line 178
    move-result-wide v0

    .line 179
    double-to-int v0, v0

    .line 180
    mul-int/lit8 v1, v14, 0x3

    .line 182
    new-array v1, v1, [F

    .line 184
    mul-int/lit8 v5, v14, 0x2

    .line 186
    new-array v5, v5, [F

    .line 188
    const/4 v6, 0x0

    .line 189
    const/16 v16, 0x0

    .line 191
    :goto_5
    if-ge v6, v14, :cond_a

    .line 193
    invoke-virtual {v10, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 196
    move-result v20

    .line 197
    invoke-static/range {v20 .. v20}, Landroidx/media3/exoplayer/video/spherical/f;->b(I)I

    .line 200
    move-result v20

    .line 201
    add-int v12, v16, v20

    .line 203
    if-ltz v12, :cond_9

    .line 205
    if-lt v12, v4, :cond_8

    .line 207
    goto :goto_6

    .line 208
    :cond_8
    mul-int/lit8 v16, v6, 0x3

    .line 210
    mul-int/lit8 v20, v12, 0x5

    .line 212
    aget v21, v11, v20

    .line 214
    aput v21, v1, v16

    .line 216
    add-int/lit8 v21, v16, 0x1

    .line 218
    add-int/lit8 v22, v20, 0x1

    .line 220
    aget v22, v11, v22

    .line 222
    aput v22, v1, v21

    .line 224
    add-int/lit8 v16, v16, 0x2

    .line 226
    add-int/lit8 v21, v20, 0x2

    .line 228
    aget v21, v11, v21

    .line 230
    aput v21, v1, v16

    .line 232
    mul-int/lit8 v16, v6, 0x2

    .line 234
    add-int/lit8 v21, v20, 0x3

    .line 236
    aget v21, v11, v21

    .line 238
    aput v21, v5, v16

    .line 240
    add-int/lit8 v16, v16, 0x1

    .line 242
    add-int/lit8 v20, v20, 0x4

    .line 244
    aget v20, v11, v20

    .line 246
    aput v20, v5, v16

    .line 248
    add-int/lit8 v6, v6, 0x1

    .line 250
    move/from16 v16, v12

    .line 252
    const/16 v12, 0x8

    .line 254
    goto :goto_5

    .line 255
    :cond_9
    :goto_6
    return-object v17

    .line 256
    :cond_a
    new-instance v0, Landroidx/media3/exoplayer/video/spherical/e$c;

    .line 258
    invoke-direct {v0, v9, v1, v5, v13}, Landroidx/media3/exoplayer/video/spherical/e$c;-><init>(I[F[FI)V

    .line 261
    aput-object v0, v2, v3

    .line 263
    add-int/lit8 v3, v3, 0x1

    .line 265
    move v1, v15

    .line 266
    const/16 v0, 0x20

    .line 268
    const-wide/high16 v5, 0x4000000000000000L    # 2.0

    .line 270
    const/16 v12, 0x8

    .line 272
    goto :goto_4

    .line 273
    :cond_b
    new-instance v0, Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 275
    invoke-direct {v0, v2}, Landroidx/media3/exoplayer/video/spherical/e$b;-><init>([Landroidx/media3/exoplayer/video/spherical/e$c;)V

    .line 278
    return-object v0
.end method

.method private static e(Landroidx/media3/common/util/s0;)Ljava/util/ArrayList;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            ")",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/video/spherical/e$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->U()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_0

    .line 8
    return-object v1

    .line 9
    :cond_0
    const/4 v0, 0x7

    .line 10
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 13
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 16
    move-result v0

    .line 17
    const v2, 0x64666c38

    .line 20
    if-ne v0, v2, :cond_2

    .line 22
    new-instance v0, Landroidx/media3/common/util/s0;

    .line 24
    invoke-direct {v0}, Landroidx/media3/common/util/s0;-><init>()V

    .line 27
    new-instance v2, Ljava/util/zip/Inflater;

    .line 29
    const/4 v3, 0x1

    .line 30
    invoke-direct {v2, v3}, Ljava/util/zip/Inflater;-><init>(Z)V

    .line 33
    :try_start_0
    invoke-static {p0, v0, v2}, Landroidx/media3/common/util/r1;->j1(Landroidx/media3/common/util/s0;Landroidx/media3/common/util/s0;Ljava/util/zip/Inflater;)Z

    .line 36
    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    if-nez p0, :cond_1

    .line 39
    invoke-virtual {v2}, Ljava/util/zip/Inflater;->end()V

    .line 42
    return-object v1

    .line 43
    :cond_1
    invoke-virtual {v2}, Ljava/util/zip/Inflater;->end()V

    .line 46
    move-object p0, v0

    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception p0

    .line 49
    invoke-virtual {v2}, Ljava/util/zip/Inflater;->end()V

    .line 52
    throw p0

    .line 53
    :cond_2
    const v2, 0x72617720

    .line 56
    if-eq v0, v2, :cond_3

    .line 58
    return-object v1

    .line 59
    :cond_3
    :goto_0
    invoke-static {p0}, Landroidx/media3/exoplayer/video/spherical/f;->g(Landroidx/media3/common/util/s0;)Ljava/util/ArrayList;

    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method private static f(Landroidx/media3/common/util/s0;)Ljava/util/ArrayList;
    .locals 4
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            ")",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/video/spherical/e$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x8

    .line 3
    invoke-virtual {p0, v0}, Landroidx/media3/common/util/s0;->l0(I)V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->j()I

    .line 13
    move-result v1

    .line 14
    :goto_0
    const/4 v2, 0x0

    .line 15
    if-ge v0, v1, :cond_3

    .line 17
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 20
    move-result v3

    .line 21
    add-int/2addr v3, v0

    .line 22
    if-le v3, v0, :cond_3

    .line 24
    if-le v3, v1, :cond_0

    .line 26
    goto :goto_2

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 30
    move-result v0

    .line 31
    const v2, 0x79746d70

    .line 34
    if-eq v0, v2, :cond_2

    .line 36
    const v2, 0x6d736870

    .line 39
    if-ne v0, v2, :cond_1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 45
    move v0, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    :goto_1
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/s0;->i0(I)V

    .line 50
    invoke-static {p0}, Landroidx/media3/exoplayer/video/spherical/f;->e(Landroidx/media3/common/util/s0;)Ljava/util/ArrayList;

    .line 53
    move-result-object p0

    .line 54
    return-object p0

    .line 55
    :cond_3
    :goto_2
    return-object v2
.end method

.method private static g(Landroidx/media3/common/util/s0;)Ljava/util/ArrayList;
    .locals 6
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/common/util/s0;",
            ")",
            "Ljava/util/ArrayList<",
            "Landroidx/media3/exoplayer/video/spherical/e$b;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->g()I

    .line 9
    move-result v1

    .line 10
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->j()I

    .line 13
    move-result v2

    .line 14
    :goto_0
    if-ge v1, v2, :cond_4

    .line 16
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 19
    move-result v3

    .line 20
    add-int/2addr v3, v1

    .line 21
    const/4 v4, 0x0

    .line 22
    if-le v3, v1, :cond_3

    .line 24
    if-le v3, v2, :cond_0

    .line 26
    goto :goto_1

    .line 27
    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/s0;->B()I

    .line 30
    move-result v1

    .line 31
    const v5, 0x6d657368

    .line 34
    if-ne v1, v5, :cond_2

    .line 36
    invoke-static {p0}, Landroidx/media3/exoplayer/video/spherical/f;->d(Landroidx/media3/common/util/s0;)Landroidx/media3/exoplayer/video/spherical/e$b;

    .line 39
    move-result-object v1

    .line 40
    if-nez v1, :cond_1

    .line 42
    return-object v4

    .line 43
    :cond_1
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 46
    :cond_2
    invoke-virtual {p0, v3}, Landroidx/media3/common/util/s0;->j0(I)V

    .line 49
    move v1, v3

    .line 50
    goto :goto_0

    .line 51
    :cond_3
    :goto_1
    return-object v4

    .line 52
    :cond_4
    return-object v0
.end method
