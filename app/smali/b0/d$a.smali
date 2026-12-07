.class public final Lb0/d$a;
.super Ljava/lang/Object;
.source "Frame.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb0/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J5\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0017\u0010\u000f\u001a\u00020\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lb0/d$a;",
        "",
        "<init>",
        "()V",
        "",
        "whitepoint",
        "",
        "adaptingLuminance",
        "backgroundLstar",
        "surround",
        "",
        "discountingIlluminant",
        "Lb0/d;",
        "b",
        "([FFFFZ)Lb0/d;",
        "Default",
        "Lb0/d;",
        "a",
        "()Lb0/d;",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a()Lb0/d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lb0/d;->a()Lb0/d;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final b([FFFFZ)Lb0/d;
    .locals 24
    .param p1    # [F
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p2

    .line 3
    const/4 v1, 0x3

    .line 4
    sget-object v2, Lb0/b;->a:Lb0/b;

    .line 6
    invoke-virtual {v2}, Lb0/b;->i()[[F

    .line 9
    move-result-object v3

    .line 10
    const/4 v4, 0x0

    .line 11
    aget v5, p1, v4

    .line 13
    aget-object v6, v3, v4

    .line 15
    aget v7, v6, v4

    .line 17
    mul-float/2addr v7, v5

    .line 18
    const/4 v8, 0x1

    .line 19
    aget v9, p1, v8

    .line 21
    aget v10, v6, v8

    .line 23
    mul-float/2addr v10, v9

    .line 24
    add-float/2addr v10, v7

    .line 25
    const/4 v7, 0x2

    .line 26
    aget v11, p1, v7

    .line 28
    aget v6, v6, v7

    .line 30
    mul-float/2addr v6, v11

    .line 31
    add-float/2addr v6, v10

    .line 32
    aget-object v10, v3, v8

    .line 34
    aget v12, v10, v4

    .line 36
    mul-float/2addr v12, v5

    .line 37
    aget v13, v10, v8

    .line 39
    mul-float/2addr v13, v9

    .line 40
    add-float/2addr v13, v12

    .line 41
    aget v10, v10, v7

    .line 43
    mul-float/2addr v10, v11

    .line 44
    add-float/2addr v10, v13

    .line 45
    aget-object v3, v3, v7

    .line 47
    aget v12, v3, v4

    .line 49
    mul-float/2addr v5, v12

    .line 50
    aget v12, v3, v8

    .line 52
    mul-float/2addr v9, v12

    .line 53
    add-float/2addr v9, v5

    .line 54
    aget v3, v3, v7

    .line 56
    mul-float/2addr v11, v3

    .line 57
    add-float/2addr v11, v9

    .line 58
    const/high16 v3, 0x41200000    # 10.0f

    .line 60
    div-float v5, p4, v3

    .line 62
    const v9, 0x3f4ccccd    # 0.8f

    .line 65
    add-float/2addr v5, v9

    .line 66
    float-to-double v12, v5

    .line 67
    const-wide v14, 0x3feccccccccccccdL    # 0.9

    .line 72
    cmpl-double v12, v12, v14

    .line 74
    const v13, 0x3f170a3d    # 0.59f

    .line 77
    if-ltz v12, :cond_0

    .line 79
    const v9, 0x3f666666    # 0.9f

    .line 82
    sub-float v9, v5, v9

    .line 84
    mul-float/2addr v9, v3

    .line 85
    const v3, 0x3f30a3d7    # 0.69f

    .line 88
    invoke-static {v13, v3, v9}, Lb0/e;->a(FFF)F

    .line 91
    move-result v3

    .line 92
    :goto_0
    move/from16 v17, v3

    .line 94
    goto :goto_1

    .line 95
    :cond_0
    sub-float v9, v5, v9

    .line 97
    mul-float/2addr v9, v3

    .line 98
    const v3, 0x3f066666    # 0.525f

    .line 101
    invoke-static {v3, v13, v9}, Lb0/e;->a(FFF)F

    .line 104
    move-result v3

    .line 105
    goto :goto_0

    .line 106
    :goto_1
    const/high16 v3, 0x3f800000    # 1.0f

    .line 108
    if-eqz p5, :cond_1

    .line 110
    move v9, v3

    .line 111
    goto :goto_2

    .line 112
    :cond_1
    neg-float v9, v0

    .line 113
    const/high16 v12, 0x42280000    # 42.0f

    .line 115
    sub-float/2addr v9, v12

    .line 116
    const/high16 v12, 0x42b80000    # 92.0f

    .line 118
    div-float/2addr v9, v12

    .line 119
    float-to-double v12, v9

    .line 120
    invoke-static {v12, v13}, Ljava/lang/Math;->exp(D)D

    .line 123
    move-result-wide v12

    .line 124
    double-to-float v9, v12

    .line 125
    const v12, 0x3e8e38e4

    .line 128
    invoke-static {v9, v12, v3, v5}, Lb0/c;->a(FFFF)F

    .line 131
    move-result v9

    .line 132
    :goto_2
    float-to-double v12, v9

    .line 133
    const-wide/high16 v14, 0x3ff0000000000000L    # 1.0

    .line 135
    cmpl-double v14, v12, v14

    .line 137
    if-lez v14, :cond_2

    .line 139
    move v9, v3

    .line 140
    goto :goto_3

    .line 141
    :cond_2
    const-wide/16 v14, 0x0

    .line 143
    cmpg-double v12, v12, v14

    .line 145
    if-gez v12, :cond_3

    .line 147
    const/4 v9, 0x0

    .line 148
    :cond_3
    :goto_3
    const/high16 v12, 0x42c80000    # 100.0f

    .line 150
    div-float v13, v12, v6

    .line 152
    mul-float/2addr v13, v9

    .line 153
    add-float/2addr v13, v3

    .line 154
    sub-float/2addr v13, v9

    .line 155
    div-float v14, v12, v10

    .line 157
    mul-float/2addr v14, v9

    .line 158
    add-float/2addr v14, v3

    .line 159
    sub-float/2addr v14, v9

    .line 160
    div-float v15, v12, v11

    .line 162
    mul-float/2addr v15, v9

    .line 163
    add-float/2addr v15, v3

    .line 164
    sub-float/2addr v15, v9

    .line 165
    new-array v9, v1, [F

    .line 167
    aput v13, v9, v4

    .line 169
    aput v14, v9, v8

    .line 171
    aput v15, v9, v7

    .line 173
    const/high16 v13, 0x40a00000    # 5.0f

    .line 175
    mul-float/2addr v13, v0

    .line 176
    add-float/2addr v13, v3

    .line 177
    div-float v13, v3, v13

    .line 179
    mul-float v14, v13, v13

    .line 181
    mul-float/2addr v14, v13

    .line 182
    mul-float/2addr v14, v13

    .line 183
    sub-float/2addr v3, v14

    .line 184
    mul-float/2addr v14, v0

    .line 185
    const v13, 0x3dcccccd    # 0.1f

    .line 188
    mul-float/2addr v13, v3

    .line 189
    mul-float/2addr v13, v3

    .line 190
    const-wide/high16 v15, 0x4014000000000000L    # 5.0

    .line 192
    move v3, v4

    .line 193
    move/from16 v18, v5

    .line 195
    float-to-double v4, v0

    .line 196
    mul-double/2addr v4, v15

    .line 197
    invoke-static {v4, v5}, Ljava/lang/Math;->cbrt(D)D

    .line 200
    move-result-wide v4

    .line 201
    double-to-float v0, v4

    .line 202
    mul-float/2addr v13, v0

    .line 203
    add-float/2addr v13, v14

    .line 204
    move/from16 v0, p3

    .line 206
    float-to-double v4, v0

    .line 207
    invoke-virtual {v2, v4, v5}, Lb0/b;->q(D)D

    .line 210
    move-result-wide v4

    .line 211
    double-to-float v0, v4

    .line 212
    aget v2, p1, v8

    .line 214
    div-float/2addr v0, v2

    .line 215
    float-to-double v4, v0

    .line 216
    invoke-static {v4, v5}, Ljava/lang/Math;->sqrt(D)D

    .line 219
    move-result-wide v14

    .line 220
    double-to-float v2, v14

    .line 221
    const v14, 0x3fbd70a4    # 1.48f

    .line 224
    add-float v22, v2, v14

    .line 226
    const v2, 0x3e4ccccd    # 0.2f

    .line 229
    float-to-double v14, v2

    .line 230
    invoke-static {v4, v5, v14, v15}, Ljava/lang/Math;->pow(DD)D

    .line 233
    move-result-wide v4

    .line 234
    double-to-float v2, v4

    .line 235
    const v4, 0x3f39999a    # 0.725f

    .line 238
    div-float v15, v4, v2

    .line 240
    aget v2, v9, v3

    .line 242
    mul-float/2addr v2, v13

    .line 243
    mul-float/2addr v2, v6

    .line 244
    div-float/2addr v2, v12

    .line 245
    float-to-double v4, v2

    .line 246
    const v2, 0x3ed70a3d    # 0.42f

    .line 249
    move v14, v7

    .line 250
    move v6, v8

    .line 251
    float-to-double v7, v2

    .line 252
    invoke-static {v4, v5, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 255
    move-result-wide v4

    .line 256
    double-to-float v2, v4

    .line 257
    aget v4, v9, v6

    .line 259
    mul-float/2addr v4, v13

    .line 260
    mul-float/2addr v4, v10

    .line 261
    div-float/2addr v4, v12

    .line 262
    float-to-double v4, v4

    .line 263
    invoke-static {v4, v5, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 266
    move-result-wide v4

    .line 267
    double-to-float v4, v4

    .line 268
    aget v5, v9, v14

    .line 270
    mul-float/2addr v5, v13

    .line 271
    mul-float/2addr v5, v11

    .line 272
    div-float/2addr v5, v12

    .line 273
    float-to-double v10, v5

    .line 274
    invoke-static {v10, v11, v7, v8}, Ljava/lang/Math;->pow(DD)D

    .line 277
    move-result-wide v7

    .line 278
    double-to-float v5, v7

    .line 279
    new-array v7, v1, [F

    .line 281
    aput v2, v7, v3

    .line 283
    aput v4, v7, v6

    .line 285
    aput v5, v7, v14

    .line 287
    aget v2, v7, v3

    .line 289
    const/high16 v4, 0x43c80000    # 400.0f

    .line 291
    mul-float v5, v2, v4

    .line 293
    const v8, 0x41d90a3d    # 27.13f

    .line 296
    add-float/2addr v2, v8

    .line 297
    div-float/2addr v5, v2

    .line 298
    aget v2, v7, v6

    .line 300
    mul-float v10, v2, v4

    .line 302
    add-float/2addr v2, v8

    .line 303
    div-float/2addr v10, v2

    .line 304
    aget v2, v7, v14

    .line 306
    mul-float/2addr v4, v2

    .line 307
    add-float/2addr v2, v8

    .line 308
    div-float/2addr v4, v2

    .line 309
    new-array v1, v1, [F

    .line 311
    aput v5, v1, v3

    .line 313
    aput v10, v1, v6

    .line 315
    aput v4, v1, v14

    .line 317
    const/high16 v2, 0x40000000    # 2.0f

    .line 319
    aget v3, v1, v3

    .line 321
    mul-float/2addr v3, v2

    .line 322
    aget v2, v1, v6

    .line 324
    add-float/2addr v3, v2

    .line 325
    const v2, 0x3d4ccccd    # 0.05f

    .line 328
    aget v1, v1, v14

    .line 330
    invoke-static {v1, v2, v3, v15}, Landroidx/compose/animation/s2;->a(FFFF)F

    .line 333
    move-result v14

    .line 334
    new-instance v12, Lb0/d;

    .line 336
    float-to-double v1, v13

    .line 337
    const/high16 v3, 0x3e800000    # 0.25f

    .line 339
    float-to-double v3, v3

    .line 340
    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->pow(DD)D

    .line 343
    move-result-wide v1

    .line 344
    double-to-float v1, v1

    .line 345
    const/16 v23, 0x0

    .line 347
    move/from16 v16, v15

    .line 349
    move/from16 v21, v1

    .line 351
    move-object/from16 v19, v9

    .line 353
    move/from16 v20, v13

    .line 355
    move v13, v0

    .line 356
    invoke-direct/range {v12 .. v23}, Lb0/d;-><init>(FFFFFF[FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 359
    return-object v12
.end method
