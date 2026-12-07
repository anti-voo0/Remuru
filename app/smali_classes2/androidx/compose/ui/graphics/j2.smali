.class public final Landroidx/compose/ui/graphics/j2;
.super Ljava/lang/Object;
.source "Color.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n+ 4 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n*L\n1#1,659:1\n583#1:986\n583#1:987\n583#1:988\n635#1:1003\n65#2,10:660\n65#2,10:670\n65#2,10:680\n65#2,10:690\n65#2,10:708\n65#2,10:756\n65#2,10:804\n65#2,10:852\n65#2,10:976\n65#2,10:993\n34#3,4:700\n34#3,4:704\n34#3,4:989\n535#4,38:718\n535#4,38:766\n535#4,38:814\n535#4,38:862\n535#4,38:900\n535#4,38:938\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n568#1:986\n569#1:987\n570#1:988\n646#1:1003\n387#1:660,10\n388#1:670,10\n389#1:680,10\n390#1:690,10\n403#1:708,10\n404#1:756,10\n405#1:804,10\n406#1:852,10\n537#1:976,10\n617#1:993,10\n394#1:700,4\n399#1:704,4\n607#1:989,4\n403#1:718,38\n404#1:766,38\n405#1:814,38\n441#1:862,38\n442#1:900,38\n443#1:938,38\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0012\n\u0002\u0010\u0014\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\t\u001a;\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a;\u0010\n\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u0001\u00a2\u0006\u0004\u0008\n\u0010\t\u001a\u0019\u0010\r\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u000c\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000e\u001a\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u000fH\u0007\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u001a7\u0010\u0012\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0001\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0002\u001a\u00020\u000b2\u0008\u0008\u0001\u0010\u0003\u001a\u00020\u000b2\u0008\u0008\u0003\u0010\u0004\u001a\u00020\u000bH\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013\u001a)\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0008\u0008\u0001\u0010\u0016\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u001b\u0010\u001a\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u001a8\u0010 \u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u0000H\u0082\u0008\u00a2\u0006\u0004\u0008 \u0010!\u001a\u0013\u0010#\u001a\u00020\"*\u00020\u0007H\u0003\u00a2\u0006\u0004\u0008#\u0010$\u001a\u0013\u0010%\u001a\u00020\u0000*\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008%\u0010&\u001a\u0013\u0010\'\u001a\u00020\u000b*\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\'\u0010(\u001a\"\u0010+\u001a\u00020\u0007*\u00020\u00072\u000c\u0010*\u001a\u0008\u0012\u0004\u0012\u00020\u00070)H\u0086\u0008\u00a2\u0006\u0004\u0008+\u0010,\"\u001a\u00101\u001a\u00020-8\u0000X\u0081T\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010.\u0012\u0004\u0008/\u00100\"\u001f\u00107\u001a\u000202*\u00020\u00078\u00c6\u0002X\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u00085\u00106\u001a\u0004\u00083\u00104\"\u001f\u0010:\u001a\u000202*\u00020\u00078\u00c6\u0002X\u0087\u0004\u00a2\u0006\u000c\u0012\u0004\u00089\u00106\u001a\u0004\u00088\u00104\u00a8\u0006;"
    }
    d2 = {
        "",
        "red",
        "green",
        "blue",
        "alpha",
        "Landroidx/compose/ui/graphics/colorspace/c;",
        "colorSpace",
        "Landroidx/compose/ui/graphics/h2;",
        "a",
        "(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J",
        "g",
        "",
        "color",
        "b",
        "(I)J",
        "",
        "d",
        "(J)J",
        "c",
        "(IIII)J",
        "start",
        "stop",
        "fraction",
        "q",
        "(JJF)J",
        "background",
        "j",
        "(JJ)J",
        "fgC",
        "bgC",
        "fgA",
        "bgA",
        "i",
        "(FFFFF)F",
        "",
        "k",
        "(J)[F",
        "r",
        "(J)F",
        "t",
        "(J)I",
        "Lkotlin/Function0;",
        "block",
        "s",
        "(JLkotlin/jvm/functions/Function0;)J",
        "Lkotlin/ULong;",
        "J",
        "l",
        "()V",
        "UnspecifiedColor",
        "",
        "m",
        "(J)Z",
        "n",
        "(J)V",
        "isSpecified",
        "o",
        "p",
        "isUnspecified",
        "ui-graphics"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nColor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 2 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/graphics/InlineClassHelperKt\n+ 4 Float16.kt\nandroidx/compose/ui/graphics/Float16Kt\n*L\n1#1,659:1\n583#1:986\n583#1:987\n583#1:988\n635#1:1003\n65#2,10:660\n65#2,10:670\n65#2,10:680\n65#2,10:690\n65#2,10:708\n65#2,10:756\n65#2,10:804\n65#2,10:852\n65#2,10:976\n65#2,10:993\n34#3,4:700\n34#3,4:704\n34#3,4:989\n535#4,38:718\n535#4,38:766\n535#4,38:814\n535#4,38:862\n535#4,38:900\n535#4,38:938\n*S KotlinDebug\n*F\n+ 1 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n568#1:986\n569#1:987\n570#1:988\n646#1:1003\n387#1:660,10\n388#1:670,10\n389#1:680,10\n390#1:690,10\n403#1:708,10\n404#1:756,10\n405#1:804,10\n406#1:852,10\n537#1:976,10\n617#1:993,10\n394#1:700,4\n399#1:704,4\n607#1:989,4\n403#1:718,38\n404#1:766,38\n405#1:814,38\n441#1:862,38\n442#1:900,38\n443#1:938,38\n*E\n"
    }
.end annotation


# static fields
.field public static final a:J = 0x10L


# direct methods
.method public static final a(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J
    .locals 21
    .param p4    # Landroidx/compose/ui/graphics/colorspace/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/c;->i()Z

    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x20

    .line 9
    const/16 v3, 0x10

    .line 11
    const/high16 v4, 0x3f000000    # 0.5f

    .line 13
    const/high16 v5, 0x3f800000    # 1.0f

    .line 15
    const/4 v6, 0x0

    .line 16
    if-eqz v1, :cond_8

    .line 18
    cmpg-float v0, p3, v6

    .line 20
    if-gez v0, :cond_0

    .line 22
    move v0, v6

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move/from16 v0, p3

    .line 26
    :goto_0
    cmpl-float v1, v0, v5

    .line 28
    if-lez v1, :cond_1

    .line 30
    move v0, v5

    .line 31
    :cond_1
    const/high16 v1, 0x437f0000    # 255.0f

    .line 33
    mul-float/2addr v0, v1

    .line 34
    add-float/2addr v0, v4

    .line 35
    float-to-int v0, v0

    .line 36
    shl-int/lit8 v0, v0, 0x18

    .line 38
    cmpg-float v7, p0, v6

    .line 40
    if-gez v7, :cond_2

    .line 42
    move v7, v6

    .line 43
    goto :goto_1

    .line 44
    :cond_2
    move/from16 v7, p0

    .line 46
    :goto_1
    cmpl-float v8, v7, v5

    .line 48
    if-lez v8, :cond_3

    .line 50
    move v7, v5

    .line 51
    :cond_3
    mul-float/2addr v7, v1

    .line 52
    add-float/2addr v7, v4

    .line 53
    float-to-int v7, v7

    .line 54
    shl-int/lit8 v3, v7, 0x10

    .line 56
    or-int/2addr v0, v3

    .line 57
    cmpg-float v3, p1, v6

    .line 59
    if-gez v3, :cond_4

    .line 61
    move v3, v6

    .line 62
    goto :goto_2

    .line 63
    :cond_4
    move/from16 v3, p1

    .line 65
    :goto_2
    cmpl-float v7, v3, v5

    .line 67
    if-lez v7, :cond_5

    .line 69
    move v3, v5

    .line 70
    :cond_5
    mul-float/2addr v3, v1

    .line 71
    add-float/2addr v3, v4

    .line 72
    float-to-int v3, v3

    .line 73
    shl-int/lit8 v3, v3, 0x8

    .line 75
    or-int/2addr v0, v3

    .line 76
    cmpg-float v3, p2, v6

    .line 78
    if-gez v3, :cond_6

    .line 80
    goto :goto_3

    .line 81
    :cond_6
    move/from16 v6, p2

    .line 83
    :goto_3
    cmpl-float v3, v6, v5

    .line 85
    if-lez v3, :cond_7

    .line 87
    goto :goto_4

    .line 88
    :cond_7
    move v5, v6

    .line 89
    :goto_4
    mul-float/2addr v5, v1

    .line 90
    add-float/2addr v5, v4

    .line 91
    float-to-int v1, v5

    .line 92
    or-int/2addr v0, v1

    .line 93
    int-to-long v0, v0

    .line 94
    invoke-static {v0, v1}, Lkotlin/ULong;->h(J)J

    .line 97
    shl-long/2addr v0, v2

    .line 98
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->t(J)J

    .line 101
    return-wide v0

    .line 102
    :cond_8
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/c;->c()I

    .line 105
    move-result v1

    .line 106
    const/4 v7, 0x3

    .line 107
    if-ne v1, v7, :cond_9

    .line 109
    goto :goto_5

    .line 110
    :cond_9
    const-string v1, "Color only works with ColorSpaces with 3 components"

    .line 112
    invoke-static {v1}, Landroidx/compose/ui/graphics/o3;->b(Ljava/lang/String;)V

    .line 115
    :goto_5
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/c;->d()I

    .line 118
    move-result v1

    .line 119
    const/4 v7, -0x1

    .line 120
    if-eq v1, v7, :cond_a

    .line 122
    goto :goto_6

    .line 123
    :cond_a
    const-string v7, "Unknown color space, please use a color space in ColorSpaces"

    .line 125
    invoke-static {v7}, Landroidx/compose/ui/graphics/o3;->b(Ljava/lang/String;)V

    .line 128
    :goto_6
    const/4 v7, 0x0

    .line 129
    invoke-virtual {v0, v7}, Landroidx/compose/ui/graphics/colorspace/c;->f(I)F

    .line 132
    move-result v8

    .line 133
    invoke-virtual {v0, v7}, Landroidx/compose/ui/graphics/colorspace/c;->e(I)F

    .line 136
    move-result v9

    .line 137
    cmpg-float v10, p0, v8

    .line 139
    if-gez v10, :cond_b

    .line 141
    goto :goto_7

    .line 142
    :cond_b
    move/from16 v8, p0

    .line 144
    :goto_7
    cmpl-float v10, v8, v9

    .line 146
    if-lez v10, :cond_c

    .line 148
    goto :goto_8

    .line 149
    :cond_c
    move v9, v8

    .line 150
    :goto_8
    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 153
    move-result v8

    .line 154
    ushr-int/lit8 v9, v8, 0x1f

    .line 156
    ushr-int/lit8 v10, v8, 0x17

    .line 158
    const/16 v11, 0xff

    .line 160
    and-int/2addr v10, v11

    .line 161
    const v12, 0x7fffff

    .line 164
    and-int v13, v8, v12

    .line 166
    const/16 v14, 0x1f

    .line 168
    const/4 v15, 0x1

    .line 169
    const/high16 v16, 0x800000

    .line 171
    move/from16 v17, v2

    .line 173
    const/16 v2, -0xa

    .line 175
    const/16 v18, 0x31

    .line 177
    const/16 v19, 0x200

    .line 179
    if-ne v10, v11, :cond_e

    .line 181
    if-eqz v13, :cond_d

    .line 183
    move/from16 v8, v19

    .line 185
    goto :goto_9

    .line 186
    :cond_d
    move v8, v7

    .line 187
    :goto_9
    move v10, v14

    .line 188
    goto :goto_b

    .line 189
    :cond_e
    add-int/lit8 v10, v10, -0x70

    .line 191
    if-lt v10, v14, :cond_f

    .line 193
    move v8, v7

    .line 194
    move/from16 v10, v18

    .line 196
    goto :goto_b

    .line 197
    :cond_f
    if-gtz v10, :cond_12

    .line 199
    if-lt v10, v2, :cond_11

    .line 201
    or-int v8, v13, v16

    .line 203
    rsub-int/lit8 v10, v10, 0x1

    .line 205
    shr-int/2addr v8, v10

    .line 206
    and-int/lit16 v10, v8, 0x1000

    .line 208
    if-eqz v10, :cond_10

    .line 210
    add-int/lit16 v8, v8, 0x2000

    .line 212
    :cond_10
    shr-int/lit8 v8, v8, 0xd

    .line 214
    move v10, v7

    .line 215
    goto :goto_b

    .line 216
    :cond_11
    move v8, v7

    .line 217
    move v10, v8

    .line 218
    goto :goto_b

    .line 219
    :cond_12
    shr-int/lit8 v13, v13, 0xd

    .line 221
    and-int/lit16 v8, v8, 0x1000

    .line 223
    if-eqz v8, :cond_13

    .line 225
    shl-int/lit8 v8, v10, 0xa

    .line 227
    or-int/2addr v8, v13

    .line 228
    add-int/2addr v8, v15

    .line 229
    shl-int/lit8 v9, v9, 0xf

    .line 231
    or-int/2addr v8, v9

    .line 232
    :goto_a
    int-to-short v8, v8

    .line 233
    goto :goto_c

    .line 234
    :cond_13
    move v8, v13

    .line 235
    :goto_b
    shl-int/lit8 v9, v9, 0xf

    .line 237
    shl-int/lit8 v10, v10, 0xa

    .line 239
    or-int/2addr v9, v10

    .line 240
    or-int/2addr v8, v9

    .line 241
    goto :goto_a

    .line 242
    :goto_c
    invoke-virtual {v0, v15}, Landroidx/compose/ui/graphics/colorspace/c;->f(I)F

    .line 245
    move-result v9

    .line 246
    invoke-virtual {v0, v15}, Landroidx/compose/ui/graphics/colorspace/c;->e(I)F

    .line 249
    move-result v10

    .line 250
    cmpg-float v13, p1, v9

    .line 252
    if-gez v13, :cond_14

    .line 254
    goto :goto_d

    .line 255
    :cond_14
    move/from16 v9, p1

    .line 257
    :goto_d
    cmpl-float v13, v9, v10

    .line 259
    if-lez v13, :cond_15

    .line 261
    goto :goto_e

    .line 262
    :cond_15
    move v10, v9

    .line 263
    :goto_e
    invoke-static {v10}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 266
    move-result v9

    .line 267
    ushr-int/lit8 v10, v9, 0x1f

    .line 269
    ushr-int/lit8 v13, v9, 0x17

    .line 271
    and-int/2addr v13, v11

    .line 272
    and-int v20, v9, v12

    .line 274
    if-ne v13, v11, :cond_17

    .line 276
    if-eqz v20, :cond_16

    .line 278
    move/from16 v9, v19

    .line 280
    goto :goto_f

    .line 281
    :cond_16
    move v9, v7

    .line 282
    :goto_f
    move v13, v14

    .line 283
    goto :goto_11

    .line 284
    :cond_17
    add-int/lit8 v13, v13, -0x70

    .line 286
    if-lt v13, v14, :cond_18

    .line 288
    move v9, v7

    .line 289
    move/from16 v13, v18

    .line 291
    goto :goto_11

    .line 292
    :cond_18
    if-gtz v13, :cond_1b

    .line 294
    if-lt v13, v2, :cond_1a

    .line 296
    or-int v9, v20, v16

    .line 298
    rsub-int/lit8 v13, v13, 0x1

    .line 300
    shr-int/2addr v9, v13

    .line 301
    and-int/lit16 v13, v9, 0x1000

    .line 303
    if-eqz v13, :cond_19

    .line 305
    add-int/lit16 v9, v9, 0x2000

    .line 307
    :cond_19
    shr-int/lit8 v9, v9, 0xd

    .line 309
    move v13, v7

    .line 310
    goto :goto_11

    .line 311
    :cond_1a
    move v9, v7

    .line 312
    move v13, v9

    .line 313
    goto :goto_11

    .line 314
    :cond_1b
    shr-int/lit8 v20, v20, 0xd

    .line 316
    and-int/lit16 v9, v9, 0x1000

    .line 318
    if-eqz v9, :cond_1c

    .line 320
    shl-int/lit8 v9, v13, 0xa

    .line 322
    or-int v9, v9, v20

    .line 324
    add-int/2addr v9, v15

    .line 325
    shl-int/lit8 v10, v10, 0xf

    .line 327
    or-int/2addr v9, v10

    .line 328
    :goto_10
    int-to-short v9, v9

    .line 329
    goto :goto_12

    .line 330
    :cond_1c
    move/from16 v9, v20

    .line 332
    :goto_11
    shl-int/lit8 v10, v10, 0xf

    .line 334
    shl-int/lit8 v13, v13, 0xa

    .line 336
    or-int/2addr v10, v13

    .line 337
    or-int/2addr v9, v10

    .line 338
    goto :goto_10

    .line 339
    :goto_12
    const/4 v10, 0x2

    .line 340
    invoke-virtual {v0, v10}, Landroidx/compose/ui/graphics/colorspace/c;->f(I)F

    .line 343
    move-result v13

    .line 344
    invoke-virtual {v0, v10}, Landroidx/compose/ui/graphics/colorspace/c;->e(I)F

    .line 347
    move-result v0

    .line 348
    cmpg-float v10, p2, v13

    .line 350
    if-gez v10, :cond_1d

    .line 352
    goto :goto_13

    .line 353
    :cond_1d
    move/from16 v13, p2

    .line 355
    :goto_13
    cmpl-float v10, v13, v0

    .line 357
    if-lez v10, :cond_1e

    .line 359
    goto :goto_14

    .line 360
    :cond_1e
    move v0, v13

    .line 361
    :goto_14
    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 364
    move-result v0

    .line 365
    ushr-int/lit8 v10, v0, 0x1f

    .line 367
    ushr-int/lit8 v13, v0, 0x17

    .line 369
    and-int/2addr v13, v11

    .line 370
    and-int/2addr v12, v0

    .line 371
    if-ne v13, v11, :cond_20

    .line 373
    if-eqz v12, :cond_1f

    .line 375
    move/from16 v7, v19

    .line 377
    :cond_1f
    move v0, v7

    .line 378
    move v7, v14

    .line 379
    goto :goto_16

    .line 380
    :cond_20
    add-int/lit8 v13, v13, -0x70

    .line 382
    if-lt v13, v14, :cond_21

    .line 384
    move v0, v7

    .line 385
    move/from16 v7, v18

    .line 387
    goto :goto_16

    .line 388
    :cond_21
    if-gtz v13, :cond_24

    .line 390
    if-lt v13, v2, :cond_23

    .line 392
    or-int v0, v12, v16

    .line 394
    rsub-int/lit8 v2, v13, 0x1

    .line 396
    shr-int/2addr v0, v2

    .line 397
    and-int/lit16 v2, v0, 0x1000

    .line 399
    if-eqz v2, :cond_22

    .line 401
    add-int/lit16 v0, v0, 0x2000

    .line 403
    :cond_22
    shr-int/lit8 v0, v0, 0xd

    .line 405
    goto :goto_16

    .line 406
    :cond_23
    move v0, v7

    .line 407
    goto :goto_16

    .line 408
    :cond_24
    shr-int/lit8 v7, v12, 0xd

    .line 410
    and-int/lit16 v0, v0, 0x1000

    .line 412
    if-eqz v0, :cond_25

    .line 414
    shl-int/lit8 v0, v13, 0xa

    .line 416
    or-int/2addr v0, v7

    .line 417
    add-int/2addr v0, v15

    .line 418
    shl-int/lit8 v2, v10, 0xf

    .line 420
    or-int/2addr v0, v2

    .line 421
    :goto_15
    int-to-short v0, v0

    .line 422
    goto :goto_17

    .line 423
    :cond_25
    move v0, v7

    .line 424
    move v7, v13

    .line 425
    :goto_16
    shl-int/lit8 v2, v10, 0xf

    .line 427
    shl-int/lit8 v7, v7, 0xa

    .line 429
    or-int/2addr v2, v7

    .line 430
    or-int/2addr v0, v2

    .line 431
    goto :goto_15

    .line 432
    :goto_17
    cmpg-float v2, p3, v6

    .line 434
    if-gez v2, :cond_26

    .line 436
    goto :goto_18

    .line 437
    :cond_26
    move/from16 v6, p3

    .line 439
    :goto_18
    cmpl-float v2, v6, v5

    .line 441
    if-lez v2, :cond_27

    .line 443
    goto :goto_19

    .line 444
    :cond_27
    move v5, v6

    .line 445
    :goto_19
    const v2, 0x447fc000    # 1023.0f

    .line 448
    mul-float/2addr v5, v2

    .line 449
    add-float/2addr v5, v4

    .line 450
    float-to-int v2, v5

    .line 451
    int-to-long v4, v8

    .line 452
    const-wide/32 v6, 0xffff

    .line 455
    and-long/2addr v4, v6

    .line 456
    const/16 v8, 0x30

    .line 458
    shl-long/2addr v4, v8

    .line 459
    int-to-long v8, v9

    .line 460
    and-long/2addr v8, v6

    .line 461
    shl-long v8, v8, v17

    .line 463
    or-long/2addr v4, v8

    .line 464
    int-to-long v8, v0

    .line 465
    and-long/2addr v6, v8

    .line 466
    shl-long/2addr v6, v3

    .line 467
    or-long v3, v4, v6

    .line 469
    int-to-long v5, v2

    .line 470
    const-wide/16 v7, 0x3ff

    .line 472
    and-long/2addr v5, v7

    .line 473
    const/4 v0, 0x6

    .line 474
    shl-long/2addr v5, v0

    .line 475
    or-long v2, v3, v5

    .line 477
    int-to-long v0, v1

    .line 478
    const-wide/16 v4, 0x3f

    .line 480
    and-long/2addr v0, v4

    .line 481
    or-long/2addr v0, v2

    .line 482
    invoke-static {v0, v1}, Lkotlin/ULong;->h(J)J

    .line 485
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->t(J)J

    .line 488
    return-wide v0
.end method

.method public static final b(I)J
    .locals 2
    .param p0    # I
        .annotation build Landroidx/annotation/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    int-to-long v0, p0

    .line 2
    invoke-static {v0, v1}, Lkotlin/ULong;->h(J)J

    .line 5
    const/16 p0, 0x20

    .line 7
    shl-long/2addr v0, p0

    .line 8
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->t(J)J

    .line 11
    return-wide v0
.end method

.method public static final c(IIII)J
    .locals 0
    .param p0    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
    .param p1    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
    .param p3    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x0L
            to = 0xffL
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    and-int/lit16 p3, p3, 0xff

    .line 3
    shl-int/lit8 p3, p3, 0x18

    .line 5
    and-int/lit16 p0, p0, 0xff

    .line 7
    shl-int/lit8 p0, p0, 0x10

    .line 9
    or-int/2addr p0, p3

    .line 10
    and-int/lit16 p1, p1, 0xff

    .line 12
    shl-int/lit8 p1, p1, 0x8

    .line 14
    or-int/2addr p0, p1

    .line 15
    and-int/lit16 p1, p2, 0xff

    .line 17
    or-int/2addr p0, p1

    .line 18
    invoke-static {p0}, Landroidx/compose/ui/graphics/j2;->b(I)J

    .line 21
    move-result-wide p0

    .line 22
    return-wide p0
.end method

.method public static final d(J)J
    .locals 1
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x20

    .line 3
    shl-long/2addr p0, v0

    .line 4
    invoke-static {p0, p1}, Lkotlin/ULong;->h(J)J

    .line 7
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->t(J)J

    .line 10
    return-wide p0
.end method

.method public static synthetic e(FFFFLandroidx/compose/ui/graphics/colorspace/c;ILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x8

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/high16 p3, 0x3f800000    # 1.0f

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x10

    .line 9
    if-eqz p5, :cond_1

    .line 11
    sget-object p4, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 13
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/colorspace/k;->K()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 16
    move-result-object p4

    .line 17
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/j2;->a(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J

    .line 20
    move-result-wide p0

    .line 21
    return-wide p0
.end method

.method public static synthetic f(IIIIILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x8

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/16 p3, 0xff

    .line 7
    :cond_0
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/graphics/j2;->c(IIII)J

    .line 10
    move-result-wide p0

    .line 11
    return-wide p0
.end method

.method public static final g(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J
    .locals 17
    .param p4    # Landroidx/compose/ui/graphics/colorspace/c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    move/from16 v0, p3

    .line 3
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/graphics/colorspace/c;->i()Z

    .line 6
    move-result v1

    .line 7
    const/16 v2, 0x20

    .line 9
    const/16 v3, 0x10

    .line 11
    const/high16 v4, 0x3f000000    # 0.5f

    .line 13
    if-eqz v1, :cond_0

    .line 15
    const/high16 v1, 0x437f0000    # 255.0f

    .line 17
    mul-float/2addr v0, v1

    .line 18
    add-float/2addr v0, v4

    .line 19
    float-to-int v0, v0

    .line 20
    shl-int/lit8 v0, v0, 0x18

    .line 22
    mul-float v5, p0, v1

    .line 24
    add-float/2addr v5, v4

    .line 25
    float-to-int v5, v5

    .line 26
    shl-int/lit8 v3, v5, 0x10

    .line 28
    or-int/2addr v0, v3

    .line 29
    mul-float v3, p1, v1

    .line 31
    add-float/2addr v3, v4

    .line 32
    float-to-int v3, v3

    .line 33
    shl-int/lit8 v3, v3, 0x8

    .line 35
    or-int/2addr v0, v3

    .line 36
    mul-float v1, v1, p2

    .line 38
    add-float/2addr v1, v4

    .line 39
    float-to-int v1, v1

    .line 40
    or-int/2addr v0, v1

    .line 41
    int-to-long v0, v0

    .line 42
    invoke-static {v0, v1}, Lkotlin/ULong;->h(J)J

    .line 45
    shl-long/2addr v0, v2

    .line 46
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->t(J)J

    .line 49
    return-wide v0

    .line 50
    :cond_0
    invoke-static/range {p0 .. p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 53
    move-result v1

    .line 54
    ushr-int/lit8 v5, v1, 0x1f

    .line 56
    ushr-int/lit8 v6, v1, 0x17

    .line 58
    const/16 v7, 0xff

    .line 60
    and-int/2addr v6, v7

    .line 61
    const v8, 0x7fffff

    .line 64
    and-int v9, v1, v8

    .line 66
    const/16 v10, 0x1f

    .line 68
    const/high16 v11, 0x800000

    .line 70
    const/16 v12, -0xa

    .line 72
    const/16 v13, 0x31

    .line 74
    const/16 v14, 0x200

    .line 76
    const/4 v15, 0x0

    .line 77
    if-ne v6, v7, :cond_2

    .line 79
    if-eqz v9, :cond_1

    .line 81
    move v1, v14

    .line 82
    goto :goto_0

    .line 83
    :cond_1
    move v1, v15

    .line 84
    :goto_0
    move v6, v10

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    add-int/lit8 v6, v6, -0x70

    .line 88
    if-lt v6, v10, :cond_3

    .line 90
    move v6, v13

    .line 91
    move v1, v15

    .line 92
    goto :goto_2

    .line 93
    :cond_3
    if-gtz v6, :cond_6

    .line 95
    if-lt v6, v12, :cond_5

    .line 97
    or-int v1, v9, v11

    .line 99
    rsub-int/lit8 v6, v6, 0x1

    .line 101
    shr-int/2addr v1, v6

    .line 102
    and-int/lit16 v6, v1, 0x1000

    .line 104
    if-eqz v6, :cond_4

    .line 106
    add-int/lit16 v1, v1, 0x2000

    .line 108
    :cond_4
    shr-int/lit8 v1, v1, 0xd

    .line 110
    move v6, v15

    .line 111
    goto :goto_2

    .line 112
    :cond_5
    move v1, v15

    .line 113
    move v6, v1

    .line 114
    goto :goto_2

    .line 115
    :cond_6
    shr-int/lit8 v9, v9, 0xd

    .line 117
    and-int/lit16 v1, v1, 0x1000

    .line 119
    if-eqz v1, :cond_7

    .line 121
    shl-int/lit8 v1, v6, 0xa

    .line 123
    or-int/2addr v1, v9

    .line 124
    add-int/lit8 v1, v1, 0x1

    .line 126
    shl-int/lit8 v5, v5, 0xf

    .line 128
    or-int/2addr v1, v5

    .line 129
    :goto_1
    int-to-short v1, v1

    .line 130
    goto :goto_3

    .line 131
    :cond_7
    move v1, v9

    .line 132
    :goto_2
    shl-int/lit8 v5, v5, 0xf

    .line 134
    shl-int/lit8 v6, v6, 0xa

    .line 136
    or-int/2addr v5, v6

    .line 137
    or-int/2addr v1, v5

    .line 138
    goto :goto_1

    .line 139
    :goto_3
    invoke-static/range {p1 .. p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 142
    move-result v5

    .line 143
    ushr-int/lit8 v6, v5, 0x1f

    .line 145
    ushr-int/lit8 v9, v5, 0x17

    .line 147
    and-int/2addr v9, v7

    .line 148
    and-int v16, v5, v8

    .line 150
    if-ne v9, v7, :cond_9

    .line 152
    if-eqz v16, :cond_8

    .line 154
    move v5, v14

    .line 155
    goto :goto_4

    .line 156
    :cond_8
    move v5, v15

    .line 157
    :goto_4
    move v9, v10

    .line 158
    goto :goto_6

    .line 159
    :cond_9
    add-int/lit8 v9, v9, -0x70

    .line 161
    if-lt v9, v10, :cond_a

    .line 163
    move v9, v13

    .line 164
    move v5, v15

    .line 165
    goto :goto_6

    .line 166
    :cond_a
    if-gtz v9, :cond_d

    .line 168
    if-lt v9, v12, :cond_c

    .line 170
    or-int v5, v16, v11

    .line 172
    rsub-int/lit8 v9, v9, 0x1

    .line 174
    shr-int/2addr v5, v9

    .line 175
    and-int/lit16 v9, v5, 0x1000

    .line 177
    if-eqz v9, :cond_b

    .line 179
    add-int/lit16 v5, v5, 0x2000

    .line 181
    :cond_b
    shr-int/lit8 v5, v5, 0xd

    .line 183
    move v9, v15

    .line 184
    goto :goto_6

    .line 185
    :cond_c
    move v5, v15

    .line 186
    move v9, v5

    .line 187
    goto :goto_6

    .line 188
    :cond_d
    shr-int/lit8 v16, v16, 0xd

    .line 190
    and-int/lit16 v5, v5, 0x1000

    .line 192
    if-eqz v5, :cond_e

    .line 194
    shl-int/lit8 v5, v9, 0xa

    .line 196
    or-int v5, v5, v16

    .line 198
    add-int/lit8 v5, v5, 0x1

    .line 200
    shl-int/lit8 v6, v6, 0xf

    .line 202
    or-int/2addr v5, v6

    .line 203
    :goto_5
    int-to-short v5, v5

    .line 204
    goto :goto_7

    .line 205
    :cond_e
    move/from16 v5, v16

    .line 207
    :goto_6
    shl-int/lit8 v6, v6, 0xf

    .line 209
    shl-int/lit8 v9, v9, 0xa

    .line 211
    or-int/2addr v6, v9

    .line 212
    or-int/2addr v5, v6

    .line 213
    goto :goto_5

    .line 214
    :goto_7
    invoke-static/range {p2 .. p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 217
    move-result v6

    .line 218
    ushr-int/lit8 v9, v6, 0x1f

    .line 220
    move/from16 v16, v2

    .line 222
    ushr-int/lit8 v2, v6, 0x17

    .line 224
    and-int/2addr v2, v7

    .line 225
    and-int/2addr v8, v6

    .line 226
    if-ne v2, v7, :cond_10

    .line 228
    if-eqz v8, :cond_f

    .line 230
    goto :goto_8

    .line 231
    :cond_f
    move v14, v15

    .line 232
    :goto_8
    move v15, v14

    .line 233
    goto :goto_a

    .line 234
    :cond_10
    add-int/lit8 v2, v2, -0x70

    .line 236
    if-lt v2, v10, :cond_11

    .line 238
    move v10, v13

    .line 239
    goto :goto_a

    .line 240
    :cond_11
    if-gtz v2, :cond_14

    .line 242
    if-lt v2, v12, :cond_13

    .line 244
    or-int v6, v8, v11

    .line 246
    rsub-int/lit8 v2, v2, 0x1

    .line 248
    shr-int v2, v6, v2

    .line 250
    and-int/lit16 v6, v2, 0x1000

    .line 252
    if-eqz v6, :cond_12

    .line 254
    add-int/lit16 v2, v2, 0x2000

    .line 256
    :cond_12
    shr-int/lit8 v2, v2, 0xd

    .line 258
    move v10, v15

    .line 259
    move v15, v2

    .line 260
    goto :goto_a

    .line 261
    :cond_13
    move v10, v15

    .line 262
    goto :goto_a

    .line 263
    :cond_14
    shr-int/lit8 v15, v8, 0xd

    .line 265
    and-int/lit16 v6, v6, 0x1000

    .line 267
    if-eqz v6, :cond_15

    .line 269
    shl-int/lit8 v2, v2, 0xa

    .line 271
    or-int/2addr v2, v15

    .line 272
    add-int/lit8 v2, v2, 0x1

    .line 274
    shl-int/lit8 v6, v9, 0xf

    .line 276
    or-int/2addr v2, v6

    .line 277
    :goto_9
    int-to-short v2, v2

    .line 278
    goto :goto_b

    .line 279
    :cond_15
    move v10, v2

    .line 280
    :goto_a
    shl-int/lit8 v2, v9, 0xf

    .line 282
    shl-int/lit8 v6, v10, 0xa

    .line 284
    or-int/2addr v2, v6

    .line 285
    or-int/2addr v2, v15

    .line 286
    goto :goto_9

    .line 287
    :goto_b
    const/high16 v6, 0x3f800000    # 1.0f

    .line 289
    invoke-static {v0, v6}, Ljava/lang/Math;->min(FF)F

    .line 292
    move-result v0

    .line 293
    const/4 v6, 0x0

    .line 294
    invoke-static {v6, v0}, Ljava/lang/Math;->max(FF)F

    .line 297
    move-result v0

    .line 298
    const v6, 0x447fc000    # 1023.0f

    .line 301
    mul-float/2addr v0, v6

    .line 302
    add-float/2addr v0, v4

    .line 303
    float-to-int v0, v0

    .line 304
    invoke-virtual/range {p4 .. p4}, Landroidx/compose/ui/graphics/colorspace/c;->d()I

    .line 307
    move-result v4

    .line 308
    int-to-long v6, v1

    .line 309
    const-wide/32 v8, 0xffff

    .line 312
    and-long/2addr v6, v8

    .line 313
    const/16 v1, 0x30

    .line 315
    shl-long/2addr v6, v1

    .line 316
    int-to-long v10, v5

    .line 317
    and-long/2addr v10, v8

    .line 318
    shl-long v10, v10, v16

    .line 320
    or-long v5, v6, v10

    .line 322
    int-to-long v1, v2

    .line 323
    and-long/2addr v1, v8

    .line 324
    shl-long/2addr v1, v3

    .line 325
    or-long/2addr v1, v5

    .line 326
    int-to-long v5, v0

    .line 327
    const-wide/16 v7, 0x3ff

    .line 329
    and-long/2addr v5, v7

    .line 330
    const/4 v0, 0x6

    .line 331
    shl-long/2addr v5, v0

    .line 332
    or-long v0, v1, v5

    .line 334
    int-to-long v2, v4

    .line 335
    const-wide/16 v4, 0x3f

    .line 337
    and-long/2addr v2, v4

    .line 338
    or-long/2addr v0, v2

    .line 339
    invoke-static {v0, v1}, Lkotlin/ULong;->h(J)J

    .line 342
    invoke-static {v0, v1}, Landroidx/compose/ui/graphics/h2;->t(J)J

    .line 345
    return-wide v0
.end method

.method public static synthetic h(FFFFLandroidx/compose/ui/graphics/colorspace/c;ILjava/lang/Object;)J
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x8

    .line 3
    if-eqz p6, :cond_0

    .line 5
    const/high16 p3, 0x3f800000    # 1.0f

    .line 7
    :cond_0
    and-int/lit8 p5, p5, 0x10

    .line 9
    if-eqz p5, :cond_1

    .line 11
    sget-object p4, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 13
    invoke-virtual {p4}, Landroidx/compose/ui/graphics/colorspace/k;->K()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 16
    move-result-object p4

    .line 17
    :cond_1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/ui/graphics/j2;->g(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J

    .line 20
    move-result-wide p0

    .line 21
    return-wide p0
.end method

.method private static final i(FFFFF)F
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v1, p4, v0

    .line 4
    if-nez v1, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    mul-float/2addr p0, p2

    .line 8
    mul-float/2addr p1, p3

    .line 9
    const/high16 p3, 0x3f800000    # 1.0f

    .line 11
    sub-float/2addr p3, p2

    .line 12
    mul-float/2addr p3, p1

    .line 13
    add-float/2addr p3, p0

    .line 14
    div-float/2addr p3, p4

    .line 15
    return p3
.end method

.method public static final j(JJ)J
    .locals 9
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    invoke-static {p2, p3}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p0, p1, v0}, Landroidx/compose/ui/graphics/h2;->u(JLandroidx/compose/ui/graphics/colorspace/c;)J

    .line 8
    move-result-wide p0

    .line 9
    invoke-static {p2, p3}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 12
    move-result v0

    .line 13
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 16
    move-result v1

    .line 17
    const/high16 v2, 0x3f800000    # 1.0f

    .line 19
    sub-float/2addr v2, v1

    .line 20
    mul-float v3, v0, v2

    .line 22
    add-float/2addr v3, v1

    .line 23
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->I(J)F

    .line 26
    move-result v4

    .line 27
    invoke-static {p2, p3}, Landroidx/compose/ui/graphics/h2;->I(J)F

    .line 30
    move-result v5

    .line 31
    const/4 v6, 0x0

    .line 32
    cmpg-float v7, v3, v6

    .line 34
    if-nez v7, :cond_0

    .line 36
    move v5, v6

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    mul-float/2addr v4, v1

    .line 39
    mul-float/2addr v5, v0

    .line 40
    mul-float/2addr v5, v2

    .line 41
    add-float/2addr v5, v4

    .line 42
    div-float/2addr v5, v3

    .line 43
    :goto_0
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->G(J)F

    .line 46
    move-result v4

    .line 47
    invoke-static {p2, p3}, Landroidx/compose/ui/graphics/h2;->G(J)F

    .line 50
    move-result v8

    .line 51
    if-nez v7, :cond_1

    .line 53
    move v8, v6

    .line 54
    goto :goto_1

    .line 55
    :cond_1
    mul-float/2addr v4, v1

    .line 56
    mul-float/2addr v8, v0

    .line 57
    mul-float/2addr v8, v2

    .line 58
    add-float/2addr v8, v4

    .line 59
    div-float/2addr v8, v3

    .line 60
    :goto_1
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->C(J)F

    .line 63
    move-result p0

    .line 64
    invoke-static {p2, p3}, Landroidx/compose/ui/graphics/h2;->C(J)F

    .line 67
    move-result p1

    .line 68
    if-nez v7, :cond_2

    .line 70
    goto :goto_2

    .line 71
    :cond_2
    mul-float/2addr p0, v1

    .line 72
    mul-float/2addr p1, v0

    .line 73
    mul-float/2addr p1, v2

    .line 74
    add-float/2addr p1, p0

    .line 75
    div-float v6, p1, v3

    .line 77
    :goto_2
    invoke-static {p2, p3}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 80
    move-result-object p0

    .line 81
    invoke-static {v5, v8, v6, v3, p0}, Landroidx/compose/ui/graphics/j2;->g(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J

    .line 84
    move-result-wide p0

    .line 85
    return-wide p0
.end method

.method private static final k(J)[F
    .locals 4
    .annotation build Landroidx/annotation/e1;
        value = 0x4L
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->I(J)F

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->G(J)F

    .line 8
    move-result v1

    .line 9
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->C(J)F

    .line 12
    move-result v2

    .line 13
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 16
    move-result p0

    .line 17
    const/4 p1, 0x4

    .line 18
    new-array p1, p1, [F

    .line 20
    const/4 v3, 0x0

    .line 21
    aput v0, p1, v3

    .line 23
    const/4 v0, 0x1

    .line 24
    aput v1, p1, v0

    .line 26
    const/4 v0, 0x2

    .line 27
    aput v2, p1, v0

    .line 29
    const/4 v0, 0x3

    .line 30
    aput p0, p1, v0

    .line 32
    return-object p1
.end method

.method public static synthetic l()V
    .locals 0
    .annotation build Lkotlin/PublishedApi;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final m(J)Z
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x10

    .line 3
    cmp-long p0, p0, v0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public static synthetic n(J)V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final o(J)Z
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x10

    .line 3
    cmp-long p0, p0, v0

    .line 5
    if-nez p0, :cond_0

    .line 7
    const/4 p0, 0x1

    .line 8
    return p0

    .line 9
    :cond_0
    const/4 p0, 0x0

    .line 10
    return p0
.end method

.method public static synthetic p(J)V
    .locals 0
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final q(JJF)J
    .locals 9
    .param p4    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->H()Landroidx/compose/ui/graphics/colorspace/c;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, p1, v0}, Landroidx/compose/ui/graphics/h2;->u(JLandroidx/compose/ui/graphics/colorspace/c;)J

    .line 10
    move-result-wide p0

    .line 11
    invoke-static {p2, p3, v0}, Landroidx/compose/ui/graphics/h2;->u(JLandroidx/compose/ui/graphics/colorspace/c;)J

    .line 14
    move-result-wide v1

    .line 15
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 18
    move-result v3

    .line 19
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->I(J)F

    .line 22
    move-result v4

    .line 23
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->G(J)F

    .line 26
    move-result v5

    .line 27
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->C(J)F

    .line 30
    move-result p0

    .line 31
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/h2;->A(J)F

    .line 34
    move-result p1

    .line 35
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/h2;->I(J)F

    .line 38
    move-result v6

    .line 39
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/h2;->G(J)F

    .line 42
    move-result v7

    .line 43
    invoke-static {v1, v2}, Landroidx/compose/ui/graphics/h2;->C(J)F

    .line 46
    move-result v1

    .line 47
    const/4 v2, 0x0

    .line 48
    cmpg-float v8, p4, v2

    .line 50
    if-gez v8, :cond_0

    .line 52
    move p4, v2

    .line 53
    :cond_0
    const/high16 v2, 0x3f800000    # 1.0f

    .line 55
    cmpl-float v8, p4, v2

    .line 57
    if-lez v8, :cond_1

    .line 59
    move p4, v2

    .line 60
    :cond_1
    invoke-static {v4, v6, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 63
    move-result v2

    .line 64
    invoke-static {v5, v7, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 67
    move-result v4

    .line 68
    invoke-static {p0, v1, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 71
    move-result p0

    .line 72
    invoke-static {v3, p1, p4}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 75
    move-result p1

    .line 76
    invoke-static {v2, v4, p0, p1, v0}, Landroidx/compose/ui/graphics/j2;->g(FFFFLandroidx/compose/ui/graphics/colorspace/c;)J

    .line 79
    move-result-wide p0

    .line 80
    invoke-static {p2, p3}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 83
    move-result-object p2

    .line 84
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/h2;->u(JLandroidx/compose/ui/graphics/colorspace/c;)J

    .line 87
    move-result-wide p0

    .line 88
    return-wide p0
.end method

.method public static final r(J)F
    .locals 7
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->E(J)Landroidx/compose/ui/graphics/colorspace/c;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/c;->g()J

    .line 8
    move-result-wide v1

    .line 9
    sget-object v3, Landroidx/compose/ui/graphics/colorspace/b;->b:Landroidx/compose/ui/graphics/colorspace/b$a;

    .line 11
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/graphics/colorspace/b;->c()J

    .line 17
    move-result-wide v3

    .line 18
    invoke-static {v1, v2, v3, v4}, Landroidx/compose/ui/graphics/colorspace/b;->h(JJ)Z

    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 24
    new-instance v1, Ljava/lang/StringBuilder;

    .line 26
    const-string v2, "The specified color must be encoded in an RGB color space. The supplied color space is "

    .line 28
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/c;->g()J

    .line 34
    move-result-wide v2

    .line 35
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/colorspace/b;->l(J)Ljava/lang/String;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 42
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Landroidx/compose/ui/graphics/o3;->b(Ljava/lang/String;)V

    .line 49
    :cond_0
    check-cast v0, Landroidx/compose/ui/graphics/colorspace/j0;

    .line 51
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/j0;->L()Landroidx/compose/ui/graphics/colorspace/n;

    .line 54
    move-result-object v0

    .line 55
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->I(J)F

    .line 58
    move-result v1

    .line 59
    float-to-double v1, v1

    .line 60
    invoke-interface {v0, v1, v2}, Landroidx/compose/ui/graphics/colorspace/n;->a(D)D

    .line 63
    move-result-wide v1

    .line 64
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->G(J)F

    .line 67
    move-result v3

    .line 68
    float-to-double v3, v3

    .line 69
    invoke-interface {v0, v3, v4}, Landroidx/compose/ui/graphics/colorspace/n;->a(D)D

    .line 72
    move-result-wide v3

    .line 73
    invoke-static {p0, p1}, Landroidx/compose/ui/graphics/h2;->C(J)F

    .line 76
    move-result p0

    .line 77
    float-to-double p0, p0

    .line 78
    invoke-interface {v0, p0, p1}, Landroidx/compose/ui/graphics/colorspace/n;->a(D)D

    .line 81
    move-result-wide p0

    .line 82
    const-wide v5, 0x3fcb367a0f9096bcL    # 0.2126

    .line 87
    mul-double/2addr v1, v5

    .line 88
    const-wide v5, 0x3fe6e2eb1c432ca5L    # 0.7152

    .line 93
    mul-double/2addr v3, v5

    .line 94
    add-double/2addr v3, v1

    .line 95
    const-wide v0, 0x3fb27bb2fec56d5dL    # 0.0722

    .line 100
    mul-double/2addr p0, v0

    .line 101
    add-double/2addr p0, v3

    .line 102
    double-to-float p0, p0

    .line 103
    const/4 p1, 0x0

    .line 104
    cmpg-float v0, p0, p1

    .line 106
    if-gez v0, :cond_1

    .line 108
    move p0, p1

    .line 109
    :cond_1
    const/high16 p1, 0x3f800000    # 1.0f

    .line 111
    cmpl-float v0, p0, p1

    .line 113
    if-lez v0, :cond_2

    .line 115
    return p1

    .line 116
    :cond_2
    return p0
.end method

.method public static final s(JLkotlin/jvm/functions/Function0;)J
    .locals 2
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/graphics/h2;",
            ">;)J"
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x10

    .line 3
    cmp-long v0, p0, v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-wide p0

    .line 8
    :cond_0
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Landroidx/compose/ui/graphics/h2;

    .line 14
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/h2;->M()J

    .line 17
    move-result-wide p0

    .line 18
    return-wide p0
.end method

.method public static final t(J)I
    .locals 1
    .annotation build Landroidx/annotation/l;
    .end annotation

    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/colorspace/k;->a:Landroidx/compose/ui/graphics/colorspace/k;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/graphics/colorspace/k;->K()Landroidx/compose/ui/graphics/colorspace/j0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {p0, p1, v0}, Landroidx/compose/ui/graphics/h2;->u(JLandroidx/compose/ui/graphics/colorspace/c;)J

    .line 10
    move-result-wide p0

    .line 11
    const/16 v0, 0x20

    .line 13
    ushr-long/2addr p0, v0

    .line 14
    long-to-int p0, p0

    .line 15
    return p0
.end method
