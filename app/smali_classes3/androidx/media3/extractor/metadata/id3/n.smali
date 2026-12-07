.class public final Landroidx/media3/extractor/metadata/id3/n;
.super Landroidx/media3/extractor/metadata/id3/i;
.source "TextInformationFrame.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public final b:Ljava/lang/String;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final c:Ljava/lang/String;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public final d:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .annotation build Ly5/l;
        imports = {
            "com.google.common.collect.ImmutableList"
        }
        replacement = "this(id, description, ImmutableList.of(value))"
    .end annotation

    .prologue
    .line 6
    invoke-static {p3}, Lcom/google/common/collect/k6;->J(Ljava/lang/Object;)Lcom/google/common/collect/k6;

    move-result-object p3

    invoke-direct {p0, p1, p2, p3}, Landroidx/media3/extractor/metadata/id3/n;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V
    .locals 0
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/extractor/metadata/id3/i;-><init>(Ljava/lang/String;)V

    .line 2
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    invoke-static {p1}, Lcom/google/common/base/j0;->d(Z)V

    .line 3
    iput-object p2, p0, Landroidx/media3/extractor/metadata/id3/n;->b:Ljava/lang/String;

    .line 4
    invoke-static {p3}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    move-result-object p1

    iput-object p1, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    const/4 p2, 0x0

    .line 5
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, Landroidx/media3/extractor/metadata/id3/n;->c:Ljava/lang/String;

    return-void
.end method

.method private static d(Ljava/lang/String;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    :try_start_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 9
    move-result v1

    .line 10
    const/4 v2, 0x5

    .line 11
    const/16 v3, 0xa

    .line 13
    const/4 v4, 0x7

    .line 14
    const/4 v5, 0x0

    .line 15
    const/4 v6, 0x4

    .line 16
    if-lt v1, v3, :cond_0

    .line 18
    invoke-virtual {p0, v5, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 21
    move-result-object v1

    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 25
    move-result v1

    .line 26
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 33
    invoke-virtual {p0, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 36
    move-result-object v1

    .line 37
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 40
    move-result v1

    .line 41
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 48
    const/16 v1, 0x8

    .line 50
    invoke-virtual {p0, v1, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 53
    move-result-object p0

    .line 54
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 57
    move-result p0

    .line 58
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 61
    move-result-object p0

    .line 62
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 65
    return-object v0

    .line 66
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 69
    move-result v1

    .line 70
    if-lt v1, v4, :cond_1

    .line 72
    invoke-virtual {p0, v5, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 75
    move-result-object v1

    .line 76
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 79
    move-result v1

    .line 80
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 83
    move-result-object v1

    .line 84
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 87
    invoke-virtual {p0, v2, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 90
    move-result-object p0

    .line 91
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 94
    move-result p0

    .line 95
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 98
    move-result-object p0

    .line 99
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 102
    return-object v0

    .line 103
    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 106
    move-result v1

    .line 107
    if-lt v1, v6, :cond_2

    .line 109
    invoke-virtual {p0, v5, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 112
    move-result-object p0

    .line 113
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 116
    move-result p0

    .line 117
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 120
    move-result-object p0

    .line 121
    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 124
    :cond_2
    return-object v0

    .line 125
    :catch_0
    new-instance p0, Ljava/util/ArrayList;

    .line 127
    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 130
    return-object p0
.end method


# virtual methods
.method public c(Landroidx/media3/common/f1$b;)V
    .locals 9

    .prologue
    .line 1
    const/16 v0, 0xa

    .line 3
    const/4 v1, 0x4

    .line 4
    iget-object v2, p0, Landroidx/media3/extractor/metadata/id3/i;->a:Ljava/lang/String;

    .line 6
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    const/4 v3, 0x3

    .line 10
    const/4 v4, 0x2

    .line 11
    const/4 v5, 0x1

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v7, -0x1

    .line 14
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    .line 17
    move-result v8

    .line 18
    sparse-switch v8, :sswitch_data_0

    .line 21
    goto/16 :goto_0

    .line 23
    :sswitch_0
    const-string v8, "TYER"

    .line 25
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 28
    move-result v2

    .line 29
    if-nez v2, :cond_0

    .line 31
    goto/16 :goto_0

    .line 33
    :cond_0
    const/16 v7, 0x16

    .line 35
    goto/16 :goto_0

    .line 37
    :sswitch_1
    const-string v8, "TRCK"

    .line 39
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 42
    move-result v2

    .line 43
    if-nez v2, :cond_1

    .line 45
    goto/16 :goto_0

    .line 47
    :cond_1
    const/16 v7, 0x15

    .line 49
    goto/16 :goto_0

    .line 51
    :sswitch_2
    const-string v8, "TPE3"

    .line 53
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result v2

    .line 57
    if-nez v2, :cond_2

    .line 59
    goto/16 :goto_0

    .line 61
    :cond_2
    const/16 v7, 0x14

    .line 63
    goto/16 :goto_0

    .line 65
    :sswitch_3
    const-string v8, "TPE2"

    .line 67
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v2

    .line 71
    if-nez v2, :cond_3

    .line 73
    goto/16 :goto_0

    .line 75
    :cond_3
    const/16 v7, 0x13

    .line 77
    goto/16 :goto_0

    .line 79
    :sswitch_4
    const-string v8, "TPE1"

    .line 81
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 84
    move-result v2

    .line 85
    if-nez v2, :cond_4

    .line 87
    goto/16 :goto_0

    .line 89
    :cond_4
    const/16 v7, 0x12

    .line 91
    goto/16 :goto_0

    .line 93
    :sswitch_5
    const-string v8, "TIT2"

    .line 95
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 98
    move-result v2

    .line 99
    if-nez v2, :cond_5

    .line 101
    goto/16 :goto_0

    .line 103
    :cond_5
    const/16 v7, 0x11

    .line 105
    goto/16 :goto_0

    .line 107
    :sswitch_6
    const-string v8, "TEXT"

    .line 109
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 112
    move-result v2

    .line 113
    if-nez v2, :cond_6

    .line 115
    goto/16 :goto_0

    .line 117
    :cond_6
    const/16 v7, 0x10

    .line 119
    goto/16 :goto_0

    .line 121
    :sswitch_7
    const-string v8, "TDRL"

    .line 123
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 126
    move-result v2

    .line 127
    if-nez v2, :cond_7

    .line 129
    goto/16 :goto_0

    .line 131
    :cond_7
    const/16 v7, 0xf

    .line 133
    goto/16 :goto_0

    .line 135
    :sswitch_8
    const-string v8, "TDRC"

    .line 137
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 140
    move-result v2

    .line 141
    if-nez v2, :cond_8

    .line 143
    goto/16 :goto_0

    .line 145
    :cond_8
    const/16 v7, 0xe

    .line 147
    goto/16 :goto_0

    .line 149
    :sswitch_9
    const-string v8, "TDAT"

    .line 151
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 154
    move-result v2

    .line 155
    if-nez v2, :cond_9

    .line 157
    goto/16 :goto_0

    .line 159
    :cond_9
    const/16 v7, 0xd

    .line 161
    goto/16 :goto_0

    .line 163
    :sswitch_a
    const-string v8, "TCON"

    .line 165
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 168
    move-result v2

    .line 169
    if-nez v2, :cond_a

    .line 171
    goto/16 :goto_0

    .line 173
    :cond_a
    const/16 v7, 0xc

    .line 175
    goto/16 :goto_0

    .line 177
    :sswitch_b
    const-string v8, "TCOM"

    .line 179
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 182
    move-result v2

    .line 183
    if-nez v2, :cond_b

    .line 185
    goto/16 :goto_0

    .line 187
    :cond_b
    const/16 v7, 0xb

    .line 189
    goto/16 :goto_0

    .line 191
    :sswitch_c
    const-string v8, "TALB"

    .line 193
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 196
    move-result v2

    .line 197
    if-nez v2, :cond_c

    .line 199
    goto/16 :goto_0

    .line 201
    :cond_c
    move v7, v0

    .line 202
    goto/16 :goto_0

    .line 204
    :sswitch_d
    const-string v8, "TYE"

    .line 206
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 209
    move-result v2

    .line 210
    if-nez v2, :cond_d

    .line 212
    goto/16 :goto_0

    .line 214
    :cond_d
    const/16 v7, 0x9

    .line 216
    goto/16 :goto_0

    .line 218
    :sswitch_e
    const-string v8, "TXT"

    .line 220
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 223
    move-result v2

    .line 224
    if-nez v2, :cond_e

    .line 226
    goto/16 :goto_0

    .line 228
    :cond_e
    const/16 v7, 0x8

    .line 230
    goto/16 :goto_0

    .line 232
    :sswitch_f
    const-string v8, "TT2"

    .line 234
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 237
    move-result v2

    .line 238
    if-nez v2, :cond_f

    .line 240
    goto :goto_0

    .line 241
    :cond_f
    const/4 v7, 0x7

    .line 242
    goto :goto_0

    .line 243
    :sswitch_10
    const-string v8, "TRK"

    .line 245
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 248
    move-result v2

    .line 249
    if-nez v2, :cond_10

    .line 251
    goto :goto_0

    .line 252
    :cond_10
    const/4 v7, 0x6

    .line 253
    goto :goto_0

    .line 254
    :sswitch_11
    const-string v8, "TP3"

    .line 256
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 259
    move-result v2

    .line 260
    if-nez v2, :cond_11

    .line 262
    goto :goto_0

    .line 263
    :cond_11
    const/4 v7, 0x5

    .line 264
    goto :goto_0

    .line 265
    :sswitch_12
    const-string v8, "TP2"

    .line 267
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 270
    move-result v2

    .line 271
    if-nez v2, :cond_12

    .line 273
    goto :goto_0

    .line 274
    :cond_12
    move v7, v1

    .line 275
    goto :goto_0

    .line 276
    :sswitch_13
    const-string v8, "TP1"

    .line 278
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 281
    move-result v2

    .line 282
    if-nez v2, :cond_13

    .line 284
    goto :goto_0

    .line 285
    :cond_13
    move v7, v3

    .line 286
    goto :goto_0

    .line 287
    :sswitch_14
    const-string v8, "TDA"

    .line 289
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 292
    move-result v2

    .line 293
    if-nez v2, :cond_14

    .line 295
    goto :goto_0

    .line 296
    :cond_14
    move v7, v4

    .line 297
    goto :goto_0

    .line 298
    :sswitch_15
    const-string v8, "TCM"

    .line 300
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 303
    move-result v2

    .line 304
    if-nez v2, :cond_15

    .line 306
    goto :goto_0

    .line 307
    :cond_15
    move v7, v5

    .line 308
    goto :goto_0

    .line 309
    :sswitch_16
    const-string v8, "TAL"

    .line 311
    invoke-virtual {v2, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 314
    move-result v2

    .line 315
    if-nez v2, :cond_16

    .line 317
    goto :goto_0

    .line 318
    :cond_16
    move v7, v6

    .line 319
    :goto_0
    packed-switch v7, :pswitch_data_0

    .line 322
    goto/16 :goto_2

    .line 324
    :pswitch_0
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 326
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 329
    move-result-object v0

    .line 330
    check-cast v0, Ljava/lang/String;

    .line 332
    invoke-static {v0}, Landroidx/media3/extractor/metadata/id3/n;->d(Ljava/lang/String;)Ljava/util/List;

    .line 335
    move-result-object v0

    .line 336
    check-cast v0, Ljava/util/ArrayList;

    .line 338
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 341
    move-result v1

    .line 342
    if-eq v1, v5, :cond_19

    .line 344
    if-eq v1, v4, :cond_18

    .line 346
    if-eq v1, v3, :cond_17

    .line 348
    goto/16 :goto_2

    .line 350
    :cond_17
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 353
    move-result-object v1

    .line 354
    check-cast v1, Ljava/lang/Integer;

    .line 356
    invoke-virtual {p1, v1}, Landroidx/media3/common/f1$b;->o0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 359
    :cond_18
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 362
    move-result-object v1

    .line 363
    check-cast v1, Ljava/lang/Integer;

    .line 365
    invoke-virtual {p1, v1}, Landroidx/media3/common/f1$b;->p0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 368
    :cond_19
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 371
    move-result-object v0

    .line 372
    check-cast v0, Ljava/lang/Integer;

    .line 374
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->q0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 377
    return-void

    .line 378
    :pswitch_1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 380
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 383
    move-result-object v0

    .line 384
    check-cast v0, Ljava/lang/String;

    .line 386
    invoke-static {v0}, Landroidx/media3/extractor/metadata/id3/n;->d(Ljava/lang/String;)Ljava/util/List;

    .line 389
    move-result-object v0

    .line 390
    check-cast v0, Ljava/util/ArrayList;

    .line 392
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 395
    move-result v1

    .line 396
    if-eq v1, v5, :cond_1c

    .line 398
    if-eq v1, v4, :cond_1b

    .line 400
    if-eq v1, v3, :cond_1a

    .line 402
    goto/16 :goto_2

    .line 404
    :cond_1a
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 407
    move-result-object v1

    .line 408
    check-cast v1, Ljava/lang/Integer;

    .line 410
    invoke-virtual {p1, v1}, Landroidx/media3/common/f1$b;->l0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 413
    :cond_1b
    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 416
    move-result-object v1

    .line 417
    check-cast v1, Ljava/lang/Integer;

    .line 419
    invoke-virtual {p1, v1}, Landroidx/media3/common/f1$b;->m0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 422
    :cond_1c
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 425
    move-result-object v0

    .line 426
    check-cast v0, Ljava/lang/Integer;

    .line 428
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->n0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 431
    return-void

    .line 432
    :pswitch_2
    iget-object v1, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 434
    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 437
    move-result-object v1

    .line 438
    check-cast v1, Ljava/lang/String;

    .line 440
    invoke-static {v1, v0}, Lcom/google/common/primitives/l;->H(Ljava/lang/String;I)Ljava/lang/Integer;

    .line 443
    move-result-object v0

    .line 444
    if-nez v0, :cond_1d

    .line 446
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 448
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 451
    move-result-object v0

    .line 452
    check-cast v0, Ljava/lang/CharSequence;

    .line 454
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->g0(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 457
    return-void

    .line 458
    :cond_1d
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    .line 461
    move-result v0

    .line 462
    invoke-static {v0}, Landroidx/media3/extractor/metadata/id3/j;->a(I)Ljava/lang/String;

    .line 465
    move-result-object v0

    .line 466
    if-eqz v0, :cond_1f

    .line 468
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->g0(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 471
    return-void

    .line 472
    :pswitch_3
    :try_start_0
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 474
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 477
    move-result-object v0

    .line 478
    check-cast v0, Ljava/lang/String;

    .line 480
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 483
    move-result v0

    .line 484
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 487
    move-result-object v0

    .line 488
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->n0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 491
    return-void

    .line 492
    :pswitch_4
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 494
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 497
    move-result-object v0

    .line 498
    check-cast v0, Ljava/lang/CharSequence;

    .line 500
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->z0(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 503
    return-void

    .line 504
    :pswitch_5
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 506
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 509
    move-result-object v0

    .line 510
    check-cast v0, Ljava/lang/CharSequence;

    .line 512
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->u0(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 515
    return-void

    .line 516
    :pswitch_6
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 518
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 521
    move-result-object v0

    .line 522
    check-cast v0, Ljava/lang/String;

    .line 524
    const-string v1, "/"

    .line 526
    invoke-static {v0, v1}, Landroidx/media3/common/util/r1;->z2(Ljava/lang/String;Ljava/lang/String;)[Ljava/lang/String;

    .line 529
    move-result-object v0

    .line 530
    :try_start_1
    aget-object v1, v0, v6

    .line 532
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 535
    move-result v1

    .line 536
    array-length v2, v0

    .line 537
    if-le v2, v5, :cond_1e

    .line 539
    aget-object v0, v0, v5

    .line 541
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 544
    move-result v0

    .line 545
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 548
    move-result-object v0

    .line 549
    goto :goto_1

    .line 550
    :cond_1e
    const/4 v0, 0x0

    .line 551
    :goto_1
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 554
    move-result-object v1

    .line 555
    invoke-virtual {p1, v1}, Landroidx/media3/common/f1$b;->x0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 558
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->w0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    .line 561
    return-void

    .line 562
    :pswitch_7
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 564
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 567
    move-result-object v0

    .line 568
    check-cast v0, Ljava/lang/CharSequence;

    .line 570
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->Z(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 573
    return-void

    .line 574
    :pswitch_8
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 576
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 579
    move-result-object v0

    .line 580
    check-cast v0, Ljava/lang/CharSequence;

    .line 582
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->Q(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 585
    return-void

    .line 586
    :pswitch_9
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 588
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 591
    move-result-object v0

    .line 592
    check-cast v0, Ljava/lang/CharSequence;

    .line 594
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->S(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 597
    return-void

    .line 598
    :pswitch_a
    :try_start_2
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 600
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 603
    move-result-object v0

    .line 604
    check-cast v0, Ljava/lang/String;

    .line 606
    invoke-virtual {v0, v4, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 609
    move-result-object v1

    .line 610
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 613
    move-result v1

    .line 614
    invoke-virtual {v0, v6, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 617
    move-result-object v0

    .line 618
    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 621
    move-result v0

    .line 622
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 625
    move-result-object v1

    .line 626
    invoke-virtual {p1, v1}, Landroidx/media3/common/f1$b;->m0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;

    .line 629
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 632
    move-result-object v0

    .line 633
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->l0(Ljava/lang/Integer;)Landroidx/media3/common/f1$b;
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/StringIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_0

    .line 636
    :catch_0
    :cond_1f
    :goto_2
    return-void

    .line 637
    :pswitch_b
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 639
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 642
    move-result-object v0

    .line 643
    check-cast v0, Ljava/lang/CharSequence;

    .line 645
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->Y(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 648
    return-void

    .line 649
    :pswitch_c
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 651
    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 654
    move-result-object v0

    .line 655
    check-cast v0, Ljava/lang/CharSequence;

    .line 657
    invoke-virtual {p1, v0}, Landroidx/media3/common/f1$b;->R(Ljava/lang/CharSequence;)Landroidx/media3/common/f1$b;

    .line 660
    return-void

    .line 18
    :sswitch_data_0
    .sparse-switch
        0x1437f -> :sswitch_16
        0x143be -> :sswitch_15
        0x143d1 -> :sswitch_14
        0x14535 -> :sswitch_13
        0x14536 -> :sswitch_12
        0x14537 -> :sswitch_11
        0x1458d -> :sswitch_10
        0x145b2 -> :sswitch_f
        0x14650 -> :sswitch_e
        0x14660 -> :sswitch_d
        0x272ca3 -> :sswitch_c
        0x27348d -> :sswitch_b
        0x27348e -> :sswitch_a
        0x2736a3 -> :sswitch_9
        0x2738a1 -> :sswitch_8
        0x2738aa -> :sswitch_7
        0x273d2d -> :sswitch_6
        0x274b93 -> :sswitch_5
        0x276408 -> :sswitch_4
        0x276409 -> :sswitch_3
        0x27640a -> :sswitch_2
        0x276b66 -> :sswitch_1
        0x2785f2 -> :sswitch_0
    .end sparse-switch

    .line 319
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_c
        :pswitch_b
        :pswitch_2
        :pswitch_a
        :pswitch_1
        :pswitch_0
        :pswitch_4
        :pswitch_5
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_3
    .end packed-switch
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    const/4 v1, 0x0

    .line 6
    if-eqz p1, :cond_2

    .line 8
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    move-result-object v2

    .line 12
    const-class v3, Landroidx/media3/extractor/metadata/id3/n;

    .line 14
    if-eq v3, v2, :cond_1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    check-cast p1, Landroidx/media3/extractor/metadata/id3/n;

    .line 19
    iget-object v2, p0, Landroidx/media3/extractor/metadata/id3/i;->a:Ljava/lang/String;

    .line 21
    iget-object v3, p1, Landroidx/media3/extractor/metadata/id3/i;->a:Ljava/lang/String;

    .line 23
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v2

    .line 27
    if-eqz v2, :cond_2

    .line 29
    iget-object v2, p0, Landroidx/media3/extractor/metadata/id3/n;->b:Ljava/lang/String;

    .line 31
    iget-object v3, p1, Landroidx/media3/extractor/metadata/id3/n;->b:Ljava/lang/String;

    .line 33
    invoke-static {v2, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_2

    .line 39
    iget-object v2, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 41
    iget-object p1, p1, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 43
    invoke-virtual {v2, p1}, Lcom/google/common/collect/k6;->equals(Ljava/lang/Object;)Z

    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_2

    .line 49
    return v0

    .line 50
    :cond_2
    :goto_0
    return v1
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/extractor/metadata/id3/i;->a:Ljava/lang/String;

    .line 3
    const/16 v1, 0x20f

    .line 5
    const/16 v2, 0x1f

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/modifiers/k0;->a(Ljava/lang/String;II)I

    .line 10
    move-result v0

    .line 11
    iget-object v1, p0, Landroidx/media3/extractor/metadata/id3/n;->b:Ljava/lang/String;

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    .line 18
    move-result v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 v1, 0x0

    .line 21
    :goto_0
    add-int/2addr v0, v1

    .line 22
    mul-int/2addr v0, v2

    .line 23
    iget-object v1, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 25
    invoke-virtual {v1}, Lcom/google/common/collect/k6;->hashCode()I

    .line 28
    move-result v1

    .line 29
    add-int/2addr v1, v0

    .line 30
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Landroidx/media3/extractor/metadata/id3/i;->a:Ljava/lang/String;

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string v1, ": description="

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    iget-object v1, p0, Landroidx/media3/extractor/metadata/id3/n;->b:Ljava/lang/String;

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    const-string v1, ": values="

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 26
    iget-object v1, p0, Landroidx/media3/extractor/metadata/id3/n;->d:Lcom/google/common/collect/k6;

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 34
    move-result-object v0

    .line 35
    return-object v0
.end method
