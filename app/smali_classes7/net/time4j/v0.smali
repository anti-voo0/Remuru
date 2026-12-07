.class Lnet/time4j/v0;
.super Ljava/lang/Object;
.source "StdNormalizer.java"

# interfaces
.implements Lnet/time4j/engine/f0;
.implements Ljava/util/Comparator;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<U::",
        "Lnet/time4j/z;",
        ">",
        "Ljava/lang/Object;",
        "Lnet/time4j/engine/f0<",
        "TU;>;",
        "Ljava/util/Comparator<",
        "Lnet/time4j/engine/n0$a<",
        "+",
        "Lnet/time4j/engine/w;",
        ">;>;"
    }
.end annotation


# static fields
.field private static final b:I = 0xf4240

.field private static final c:I = 0x3b9aca00


# instance fields
.field private final a:Z


# direct methods
.method private constructor <init>(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lnet/time4j/v0;->a:Z

    .line 6
    return-void
.end method

.method static a()Ljava/util/Comparator;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Comparator<",
            "Lnet/time4j/engine/n0$a<",
            "+",
            "Lnet/time4j/engine/w;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/v0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lnet/time4j/v0;-><init>(Z)V

    .line 7
    return-object v0
.end method

.method static d(Lnet/time4j/engine/w;Lnet/time4j/engine/w;)I
    .locals 4

    .prologue
    .line 1
    invoke-interface {p1}, Lnet/time4j/engine/w;->getLength()D

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p0}, Lnet/time4j/engine/w;->getLength()D

    .line 8
    move-result-wide v2

    .line 9
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Double;->compare(DD)I

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_1

    .line 15
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 24
    const-string p1, "Mixing different units of same length not allowed."

    .line 26
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p0

    .line 30
    :cond_1
    :goto_0
    return v0
.end method

.method static p()Lnet/time4j/v0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/v0<",
            "Lnet/time4j/h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/v0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lnet/time4j/v0;-><init>(Z)V

    .line 7
    return-object v0
.end method

.method static r()Lnet/time4j/v0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/v0<",
            "Lnet/time4j/j;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/v0;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lnet/time4j/v0;-><init>(Z)V

    .line 7
    return-object v0
.end method

.method static u()Lnet/time4j/v0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/v0<",
            "Lnet/time4j/z;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/v0;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lnet/time4j/v0;-><init>(Z)V

    .line 7
    return-object v0
.end method


# virtual methods
.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/n0$a;

    .line 3
    check-cast p2, Lnet/time4j/engine/n0$a;

    .line 5
    invoke-virtual {p0, p1, p2}, Lnet/time4j/v0;->h(Lnet/time4j/engine/n0$a;Lnet/time4j/engine/n0$a;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public bridge synthetic g(Lnet/time4j/engine/n0;)Lnet/time4j/engine/n0;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lnet/time4j/v0;->k(Lnet/time4j/engine/n0;)Lnet/time4j/p;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public h(Lnet/time4j/engine/n0$a;Lnet/time4j/engine/n0$a;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/n0$a<",
            "+",
            "Lnet/time4j/engine/w;",
            ">;",
            "Lnet/time4j/engine/n0$a<",
            "+",
            "Lnet/time4j/engine/w;",
            ">;)I"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lnet/time4j/engine/w;

    .line 7
    invoke-virtual {p2}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 10
    move-result-object p2

    .line 11
    check-cast p2, Lnet/time4j/engine/w;

    .line 13
    invoke-static {p1, p2}, Lnet/time4j/v0;->d(Lnet/time4j/engine/w;Lnet/time4j/engine/w;)I

    .line 16
    move-result p1

    .line 17
    return p1
.end method

.method public k(Lnet/time4j/engine/n0;)Lnet/time4j/p;
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/n0<",
            "+TU;>;)",
            "Lnet/time4j/p<",
            "TU;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface/range {p1 .. p1}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v0

    .line 9
    new-instance v1, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 14
    const/4 v4, 0x0

    .line 15
    const-wide/16 v2, 0x0

    .line 17
    const-wide/16 v5, 0x0

    .line 19
    const-wide/16 v7, 0x0

    .line 21
    const-wide/16 v9, 0x0

    .line 23
    const-wide/16 v11, 0x0

    .line 25
    const-wide/16 v13, 0x0

    .line 27
    const-wide/16 v15, 0x0

    .line 29
    const-wide/16 v17, 0x0

    .line 31
    const-wide/16 v19, 0x0

    .line 33
    :goto_0
    if-ge v4, v0, :cond_2

    .line 35
    move-wide/from16 v21, v15

    .line 37
    invoke-interface/range {p1 .. p1}, Lnet/time4j/engine/n0;->f()Ljava/util/List;

    .line 40
    move-result-object v15

    .line 41
    invoke-interface {v15, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 44
    move-result-object v15

    .line 45
    check-cast v15, Lnet/time4j/engine/n0$a;

    .line 47
    move/from16 v16, v4

    .line 49
    move-wide/from16 v23, v5

    .line 51
    invoke-virtual {v15}, Lnet/time4j/engine/n0$a;->a()J

    .line 54
    move-result-wide v4

    .line 55
    invoke-virtual {v15}, Lnet/time4j/engine/n0$a;->b()Ljava/lang/Object;

    .line 58
    move-result-object v6

    .line 59
    check-cast v6, Lnet/time4j/z;

    .line 61
    instance-of v15, v6, Lnet/time4j/h;

    .line 63
    move-wide/from16 v25, v7

    .line 65
    if-eqz v15, :cond_0

    .line 67
    sget-object v15, Lnet/time4j/v0$a;->a:[I

    .line 69
    const-class v7, Lnet/time4j/h;

    .line 71
    invoke-virtual {v7, v6}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 74
    move-result-object v7

    .line 75
    check-cast v7, Lnet/time4j/h;

    .line 77
    invoke-virtual {v7}, Ljava/lang/Enum;->ordinal()I

    .line 80
    move-result v7

    .line 81
    aget v7, v15, v7

    .line 83
    packed-switch v7, :pswitch_data_0

    .line 86
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 88
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 91
    move-result-object v1

    .line 92
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 95
    throw v0

    .line 96
    :pswitch_0
    move-wide/from16 v17, v4

    .line 98
    :goto_1
    move-wide/from16 v5, v23

    .line 100
    :goto_2
    move-wide/from16 v7, v25

    .line 102
    goto/16 :goto_3

    .line 104
    :pswitch_1
    move-wide/from16 v19, v4

    .line 106
    goto :goto_1

    .line 107
    :pswitch_2
    invoke-static {v4, v5, v13, v14}, Lnet/time4j/base/c;->f(JJ)J

    .line 110
    move-result-wide v13

    .line 111
    goto :goto_1

    .line 112
    :pswitch_3
    const-wide/16 v6, 0x3

    .line 114
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 117
    move-result-wide v4

    .line 118
    invoke-static {v4, v5, v13, v14}, Lnet/time4j/base/c;->f(JJ)J

    .line 121
    move-result-wide v13

    .line 122
    goto :goto_1

    .line 123
    :pswitch_4
    invoke-static {v4, v5, v2, v3}, Lnet/time4j/base/c;->f(JJ)J

    .line 126
    move-result-wide v2

    .line 127
    goto :goto_1

    .line 128
    :pswitch_5
    const-wide/16 v6, 0xa

    .line 130
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 133
    move-result-wide v4

    .line 134
    invoke-static {v4, v5, v2, v3}, Lnet/time4j/base/c;->f(JJ)J

    .line 137
    move-result-wide v2

    .line 138
    goto :goto_1

    .line 139
    :pswitch_6
    const-wide/16 v6, 0x64

    .line 141
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 144
    move-result-wide v4

    .line 145
    invoke-static {v4, v5, v2, v3}, Lnet/time4j/base/c;->f(JJ)J

    .line 148
    move-result-wide v2

    .line 149
    goto :goto_1

    .line 150
    :pswitch_7
    const-wide/16 v6, 0x3e8

    .line 152
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 155
    move-result-wide v4

    .line 156
    invoke-static {v4, v5, v2, v3}, Lnet/time4j/base/c;->f(JJ)J

    .line 159
    move-result-wide v2

    .line 160
    goto :goto_1

    .line 161
    :cond_0
    instance-of v7, v6, Lnet/time4j/j;

    .line 163
    if-eqz v7, :cond_1

    .line 165
    sget-object v7, Lnet/time4j/v0$a;->b:[I

    .line 167
    const-class v8, Lnet/time4j/j;

    .line 169
    invoke-virtual {v8, v6}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 172
    move-result-object v8

    .line 173
    check-cast v8, Lnet/time4j/j;

    .line 175
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 178
    move-result v8

    .line 179
    aget v7, v7, v8

    .line 181
    packed-switch v7, :pswitch_data_1

    .line 184
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 186
    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 189
    move-result-object v1

    .line 190
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 193
    throw v0

    .line 194
    :pswitch_8
    invoke-static {v4, v5, v11, v12}, Lnet/time4j/base/c;->f(JJ)J

    .line 197
    move-result-wide v11

    .line 198
    goto :goto_1

    .line 199
    :pswitch_9
    const-wide/16 v6, 0x3e8

    .line 201
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 204
    move-result-wide v4

    .line 205
    invoke-static {v4, v5, v11, v12}, Lnet/time4j/base/c;->f(JJ)J

    .line 208
    move-result-wide v11

    .line 209
    goto :goto_1

    .line 210
    :pswitch_a
    const-wide/32 v6, 0xf4240

    .line 213
    invoke-static {v4, v5, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 216
    move-result-wide v4

    .line 217
    invoke-static {v4, v5, v11, v12}, Lnet/time4j/base/c;->f(JJ)J

    .line 220
    move-result-wide v11

    .line 221
    goto :goto_1

    .line 222
    :pswitch_b
    move-wide v9, v4

    .line 223
    goto :goto_1

    .line 224
    :pswitch_c
    move-wide v7, v4

    .line 225
    move-wide/from16 v5, v23

    .line 227
    goto :goto_3

    .line 228
    :pswitch_d
    move-wide v5, v4

    .line 229
    goto/16 :goto_2

    .line 231
    :cond_1
    invoke-static {v4, v5, v6}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 234
    move-result-object v4

    .line 235
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 238
    goto/16 :goto_1

    .line 240
    :goto_3
    add-int/lit8 v4, v16, 0x1

    .line 242
    move-wide/from16 v15, v21

    .line 244
    goto/16 :goto_0

    .line 246
    :cond_2
    move-wide/from16 v23, v5

    .line 248
    move-wide/from16 v25, v7

    .line 250
    move-wide/from16 v21, v15

    .line 252
    or-long v4, v23, v25

    .line 254
    or-long/2addr v4, v9

    .line 255
    or-long/2addr v4, v11

    .line 256
    cmp-long v0, v4, v21

    .line 258
    if-eqz v0, :cond_4

    .line 260
    const-wide/32 v4, 0x3b9aca00

    .line 263
    rem-long v6, v11, v4

    .line 265
    div-long/2addr v11, v4

    .line 266
    invoke-static {v9, v10, v11, v12}, Lnet/time4j/base/c;->f(JJ)J

    .line 269
    move-result-wide v4

    .line 270
    const-wide/16 v8, 0x3c

    .line 272
    rem-long v10, v4, v8

    .line 274
    div-long/2addr v4, v8

    .line 275
    move-wide v15, v8

    .line 276
    move-wide/from16 v8, v25

    .line 278
    invoke-static {v8, v9, v4, v5}, Lnet/time4j/base/c;->f(JJ)J

    .line 281
    move-result-wide v4

    .line 282
    rem-long v8, v4, v15

    .line 284
    div-long/2addr v4, v15

    .line 285
    move-wide v15, v6

    .line 286
    move-wide/from16 v6, v23

    .line 288
    invoke-static {v6, v7, v4, v5}, Lnet/time4j/base/c;->f(JJ)J

    .line 291
    move-result-wide v4

    .line 292
    move-object/from16 v0, p0

    .line 294
    iget-boolean v6, v0, Lnet/time4j/v0;->a:Z

    .line 296
    if-eqz v6, :cond_3

    .line 298
    const-wide/16 v6, 0x18

    .line 300
    rem-long v23, v4, v6

    .line 302
    div-long/2addr v4, v6

    .line 303
    move-wide/from16 v6, v17

    .line 305
    invoke-static {v6, v7, v4, v5}, Lnet/time4j/base/c;->f(JJ)J

    .line 308
    move-result-wide v4

    .line 309
    move-wide v6, v15

    .line 310
    move-wide v15, v13

    .line 311
    move-wide v12, v4

    .line 312
    move-wide/from16 v4, v23

    .line 314
    goto :goto_4

    .line 315
    :cond_3
    move-wide/from16 v6, v17

    .line 317
    move-wide/from16 v27, v13

    .line 319
    move-wide v12, v6

    .line 320
    move-wide v6, v15

    .line 321
    move-wide/from16 v15, v27

    .line 323
    goto :goto_4

    .line 324
    :cond_4
    move-object/from16 v0, p0

    .line 326
    move-wide/from16 v6, v17

    .line 328
    move-wide v15, v13

    .line 329
    move-wide/from16 v4, v21

    .line 331
    move-wide v8, v4

    .line 332
    move-wide v10, v8

    .line 333
    move-wide v12, v6

    .line 334
    move-wide v6, v10

    .line 335
    :goto_4
    or-long v17, v2, v15

    .line 337
    or-long v17, v17, v12

    .line 339
    cmp-long v14, v17, v21

    .line 341
    if-eqz v14, :cond_7

    .line 343
    const-wide/16 v17, 0xc

    .line 345
    move-wide/from16 v23, v15

    .line 347
    div-long v14, v23, v17

    .line 349
    invoke-static {v2, v3, v14, v15}, Lnet/time4j/base/c;->f(JJ)J

    .line 352
    move-result-wide v2

    .line 353
    rem-long v14, v23, v17

    .line 355
    move-wide/from16 v16, v6

    .line 357
    const-wide/16 v6, 0x7

    .line 359
    move-wide/from16 v23, v10

    .line 361
    move-wide/from16 v10, v19

    .line 363
    invoke-static {v10, v11, v6, v7}, Lnet/time4j/base/c;->i(JJ)J

    .line 366
    move-result-wide v6

    .line 367
    invoke-static {v6, v7, v12, v13}, Lnet/time4j/base/c;->f(JJ)J

    .line 370
    move-result-wide v6

    .line 371
    cmp-long v10, v2, v21

    .line 373
    if-eqz v10, :cond_5

    .line 375
    sget-object v10, Lnet/time4j/h;->YEARS:Lnet/time4j/h;

    .line 377
    invoke-static {v2, v3, v10}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 380
    move-result-object v2

    .line 381
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 384
    :cond_5
    cmp-long v2, v14, v21

    .line 386
    if-eqz v2, :cond_6

    .line 388
    sget-object v2, Lnet/time4j/h;->MONTHS:Lnet/time4j/h;

    .line 390
    invoke-static {v14, v15, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 393
    move-result-object v2

    .line 394
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 397
    :cond_6
    cmp-long v2, v6, v21

    .line 399
    if-eqz v2, :cond_8

    .line 401
    sget-object v2, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 403
    invoke-static {v6, v7, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 406
    move-result-object v2

    .line 407
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 410
    goto :goto_5

    .line 411
    :cond_7
    move-wide/from16 v16, v6

    .line 413
    move-wide/from16 v23, v10

    .line 415
    move-wide/from16 v10, v19

    .line 417
    cmp-long v2, v10, v21

    .line 419
    if-eqz v2, :cond_8

    .line 421
    sget-object v2, Lnet/time4j/h;->WEEKS:Lnet/time4j/h;

    .line 423
    invoke-static {v10, v11, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 426
    move-result-object v2

    .line 427
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 430
    :cond_8
    :goto_5
    cmp-long v2, v4, v21

    .line 432
    if-eqz v2, :cond_9

    .line 434
    sget-object v2, Lnet/time4j/j;->HOURS:Lnet/time4j/j;

    .line 436
    invoke-static {v4, v5, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 439
    move-result-object v2

    .line 440
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 443
    :cond_9
    cmp-long v2, v8, v21

    .line 445
    if-eqz v2, :cond_a

    .line 447
    sget-object v2, Lnet/time4j/j;->MINUTES:Lnet/time4j/j;

    .line 449
    invoke-static {v8, v9, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 452
    move-result-object v2

    .line 453
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 456
    :cond_a
    cmp-long v2, v23, v21

    .line 458
    if-eqz v2, :cond_b

    .line 460
    sget-object v2, Lnet/time4j/j;->SECONDS:Lnet/time4j/j;

    .line 462
    move-wide/from16 v10, v23

    .line 464
    invoke-static {v10, v11, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 467
    move-result-object v2

    .line 468
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 471
    :cond_b
    cmp-long v2, v16, v21

    .line 473
    if-eqz v2, :cond_c

    .line 475
    sget-object v2, Lnet/time4j/j;->NANOS:Lnet/time4j/j;

    .line 477
    move-wide/from16 v3, v16

    .line 479
    invoke-static {v3, v4, v2}, Lnet/time4j/engine/n0$a;->c(JLjava/lang/Object;)Lnet/time4j/engine/n0$a;

    .line 482
    move-result-object v2

    .line 483
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 486
    :cond_c
    new-instance v2, Lnet/time4j/p;

    .line 488
    invoke-interface/range {p1 .. p1}, Lnet/time4j/engine/n0;->d()Z

    .line 491
    move-result v3

    .line 492
    invoke-direct {v2, v1, v3}, Lnet/time4j/p;-><init>(Ljava/util/List;Z)V

    .line 495
    return-object v2

    .line 83
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 181
    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
    .end packed-switch
.end method
