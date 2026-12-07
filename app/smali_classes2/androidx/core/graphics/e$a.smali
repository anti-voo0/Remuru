.class synthetic Landroidx/core/graphics/e$a;
.super Ljava/lang/Object;
.source "BlendModeUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/graphics/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic a:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Landroidx/core/graphics/d;->values()[Landroidx/core/graphics/d;

    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 8
    sput-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 10
    :try_start_0
    sget-object v1, Landroidx/core/graphics/d;->CLEAR:Landroidx/core/graphics/d;

    .line 12
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :catch_0
    :try_start_1
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 21
    sget-object v1, Landroidx/core/graphics/d;->SRC:Landroidx/core/graphics/d;

    .line 23
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x2

    .line 28
    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 30
    :catch_1
    :try_start_2
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 32
    sget-object v1, Landroidx/core/graphics/d;->DST:Landroidx/core/graphics/d;

    .line 34
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 37
    move-result v1

    .line 38
    const/4 v2, 0x3

    .line 39
    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    .line 41
    :catch_2
    :try_start_3
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 43
    sget-object v1, Landroidx/core/graphics/d;->SRC_OVER:Landroidx/core/graphics/d;

    .line 45
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 48
    move-result v1

    .line 49
    const/4 v2, 0x4

    .line 50
    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    .line 52
    :catch_3
    :try_start_4
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 54
    sget-object v1, Landroidx/core/graphics/d;->DST_OVER:Landroidx/core/graphics/d;

    .line 56
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 59
    move-result v1

    .line 60
    const/4 v2, 0x5

    .line 61
    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    .line 63
    :catch_4
    :try_start_5
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 65
    sget-object v1, Landroidx/core/graphics/d;->SRC_IN:Landroidx/core/graphics/d;

    .line 67
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 70
    move-result v1

    .line 71
    const/4 v2, 0x6

    .line 72
    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    .line 74
    :catch_5
    :try_start_6
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 76
    sget-object v1, Landroidx/core/graphics/d;->DST_IN:Landroidx/core/graphics/d;

    .line 78
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 81
    move-result v1

    .line 82
    const/4 v2, 0x7

    .line 83
    aput v2, v0, v1
    :try_end_6
    .catch Ljava/lang/NoSuchFieldError; {:try_start_6 .. :try_end_6} :catch_6

    .line 85
    :catch_6
    :try_start_7
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 87
    sget-object v1, Landroidx/core/graphics/d;->SRC_OUT:Landroidx/core/graphics/d;

    .line 89
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 92
    move-result v1

    .line 93
    const/16 v2, 0x8

    .line 95
    aput v2, v0, v1
    :try_end_7
    .catch Ljava/lang/NoSuchFieldError; {:try_start_7 .. :try_end_7} :catch_7

    .line 97
    :catch_7
    :try_start_8
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 99
    sget-object v1, Landroidx/core/graphics/d;->DST_OUT:Landroidx/core/graphics/d;

    .line 101
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 104
    move-result v1

    .line 105
    const/16 v2, 0x9

    .line 107
    aput v2, v0, v1
    :try_end_8
    .catch Ljava/lang/NoSuchFieldError; {:try_start_8 .. :try_end_8} :catch_8

    .line 109
    :catch_8
    :try_start_9
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 111
    sget-object v1, Landroidx/core/graphics/d;->SRC_ATOP:Landroidx/core/graphics/d;

    .line 113
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 116
    move-result v1

    .line 117
    const/16 v2, 0xa

    .line 119
    aput v2, v0, v1
    :try_end_9
    .catch Ljava/lang/NoSuchFieldError; {:try_start_9 .. :try_end_9} :catch_9

    .line 121
    :catch_9
    :try_start_a
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 123
    sget-object v1, Landroidx/core/graphics/d;->DST_ATOP:Landroidx/core/graphics/d;

    .line 125
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 128
    move-result v1

    .line 129
    const/16 v2, 0xb

    .line 131
    aput v2, v0, v1
    :try_end_a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_a .. :try_end_a} :catch_a

    .line 133
    :catch_a
    :try_start_b
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 135
    sget-object v1, Landroidx/core/graphics/d;->XOR:Landroidx/core/graphics/d;

    .line 137
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 140
    move-result v1

    .line 141
    const/16 v2, 0xc

    .line 143
    aput v2, v0, v1
    :try_end_b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_b .. :try_end_b} :catch_b

    .line 145
    :catch_b
    :try_start_c
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 147
    sget-object v1, Landroidx/core/graphics/d;->PLUS:Landroidx/core/graphics/d;

    .line 149
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 152
    move-result v1

    .line 153
    const/16 v2, 0xd

    .line 155
    aput v2, v0, v1
    :try_end_c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_c .. :try_end_c} :catch_c

    .line 157
    :catch_c
    :try_start_d
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 159
    sget-object v1, Landroidx/core/graphics/d;->MODULATE:Landroidx/core/graphics/d;

    .line 161
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 164
    move-result v1

    .line 165
    const/16 v2, 0xe

    .line 167
    aput v2, v0, v1
    :try_end_d
    .catch Ljava/lang/NoSuchFieldError; {:try_start_d .. :try_end_d} :catch_d

    .line 169
    :catch_d
    :try_start_e
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 171
    sget-object v1, Landroidx/core/graphics/d;->SCREEN:Landroidx/core/graphics/d;

    .line 173
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 176
    move-result v1

    .line 177
    const/16 v2, 0xf

    .line 179
    aput v2, v0, v1
    :try_end_e
    .catch Ljava/lang/NoSuchFieldError; {:try_start_e .. :try_end_e} :catch_e

    .line 181
    :catch_e
    :try_start_f
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 183
    sget-object v1, Landroidx/core/graphics/d;->OVERLAY:Landroidx/core/graphics/d;

    .line 185
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 188
    move-result v1

    .line 189
    const/16 v2, 0x10

    .line 191
    aput v2, v0, v1
    :try_end_f
    .catch Ljava/lang/NoSuchFieldError; {:try_start_f .. :try_end_f} :catch_f

    .line 193
    :catch_f
    :try_start_10
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 195
    sget-object v1, Landroidx/core/graphics/d;->DARKEN:Landroidx/core/graphics/d;

    .line 197
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 200
    move-result v1

    .line 201
    const/16 v2, 0x11

    .line 203
    aput v2, v0, v1
    :try_end_10
    .catch Ljava/lang/NoSuchFieldError; {:try_start_10 .. :try_end_10} :catch_10

    .line 205
    :catch_10
    :try_start_11
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 207
    sget-object v1, Landroidx/core/graphics/d;->LIGHTEN:Landroidx/core/graphics/d;

    .line 209
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 212
    move-result v1

    .line 213
    const/16 v2, 0x12

    .line 215
    aput v2, v0, v1
    :try_end_11
    .catch Ljava/lang/NoSuchFieldError; {:try_start_11 .. :try_end_11} :catch_11

    .line 217
    :catch_11
    :try_start_12
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 219
    sget-object v1, Landroidx/core/graphics/d;->COLOR_DODGE:Landroidx/core/graphics/d;

    .line 221
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 224
    move-result v1

    .line 225
    const/16 v2, 0x13

    .line 227
    aput v2, v0, v1
    :try_end_12
    .catch Ljava/lang/NoSuchFieldError; {:try_start_12 .. :try_end_12} :catch_12

    .line 229
    :catch_12
    :try_start_13
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 231
    sget-object v1, Landroidx/core/graphics/d;->COLOR_BURN:Landroidx/core/graphics/d;

    .line 233
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 236
    move-result v1

    .line 237
    const/16 v2, 0x14

    .line 239
    aput v2, v0, v1
    :try_end_13
    .catch Ljava/lang/NoSuchFieldError; {:try_start_13 .. :try_end_13} :catch_13

    .line 241
    :catch_13
    :try_start_14
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 243
    sget-object v1, Landroidx/core/graphics/d;->HARD_LIGHT:Landroidx/core/graphics/d;

    .line 245
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 248
    move-result v1

    .line 249
    const/16 v2, 0x15

    .line 251
    aput v2, v0, v1
    :try_end_14
    .catch Ljava/lang/NoSuchFieldError; {:try_start_14 .. :try_end_14} :catch_14

    .line 253
    :catch_14
    :try_start_15
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 255
    sget-object v1, Landroidx/core/graphics/d;->SOFT_LIGHT:Landroidx/core/graphics/d;

    .line 257
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 260
    move-result v1

    .line 261
    const/16 v2, 0x16

    .line 263
    aput v2, v0, v1
    :try_end_15
    .catch Ljava/lang/NoSuchFieldError; {:try_start_15 .. :try_end_15} :catch_15

    .line 265
    :catch_15
    :try_start_16
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 267
    sget-object v1, Landroidx/core/graphics/d;->DIFFERENCE:Landroidx/core/graphics/d;

    .line 269
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 272
    move-result v1

    .line 273
    const/16 v2, 0x17

    .line 275
    aput v2, v0, v1
    :try_end_16
    .catch Ljava/lang/NoSuchFieldError; {:try_start_16 .. :try_end_16} :catch_16

    .line 277
    :catch_16
    :try_start_17
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 279
    sget-object v1, Landroidx/core/graphics/d;->EXCLUSION:Landroidx/core/graphics/d;

    .line 281
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 284
    move-result v1

    .line 285
    const/16 v2, 0x18

    .line 287
    aput v2, v0, v1
    :try_end_17
    .catch Ljava/lang/NoSuchFieldError; {:try_start_17 .. :try_end_17} :catch_17

    .line 289
    :catch_17
    :try_start_18
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 291
    sget-object v1, Landroidx/core/graphics/d;->MULTIPLY:Landroidx/core/graphics/d;

    .line 293
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 296
    move-result v1

    .line 297
    const/16 v2, 0x19

    .line 299
    aput v2, v0, v1
    :try_end_18
    .catch Ljava/lang/NoSuchFieldError; {:try_start_18 .. :try_end_18} :catch_18

    .line 301
    :catch_18
    :try_start_19
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 303
    sget-object v1, Landroidx/core/graphics/d;->HUE:Landroidx/core/graphics/d;

    .line 305
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 308
    move-result v1

    .line 309
    const/16 v2, 0x1a

    .line 311
    aput v2, v0, v1
    :try_end_19
    .catch Ljava/lang/NoSuchFieldError; {:try_start_19 .. :try_end_19} :catch_19

    .line 313
    :catch_19
    :try_start_1a
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 315
    sget-object v1, Landroidx/core/graphics/d;->SATURATION:Landroidx/core/graphics/d;

    .line 317
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 320
    move-result v1

    .line 321
    const/16 v2, 0x1b

    .line 323
    aput v2, v0, v1
    :try_end_1a
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1a .. :try_end_1a} :catch_1a

    .line 325
    :catch_1a
    :try_start_1b
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 327
    sget-object v1, Landroidx/core/graphics/d;->COLOR:Landroidx/core/graphics/d;

    .line 329
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 332
    move-result v1

    .line 333
    const/16 v2, 0x1c

    .line 335
    aput v2, v0, v1
    :try_end_1b
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1b .. :try_end_1b} :catch_1b

    .line 337
    :catch_1b
    :try_start_1c
    sget-object v0, Landroidx/core/graphics/e$a;->a:[I

    .line 339
    sget-object v1, Landroidx/core/graphics/d;->LUMINOSITY:Landroidx/core/graphics/d;

    .line 341
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 344
    move-result v1

    .line 345
    const/16 v2, 0x1d

    .line 347
    aput v2, v0, v1
    :try_end_1c
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1c .. :try_end_1c} :catch_1c

    .line 349
    :catch_1c
    return-void
.end method
