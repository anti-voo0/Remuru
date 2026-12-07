.class Lcom/airbnb/lottie/parser/q;
.super Ljava/lang/Object;
.source "GradientStrokeParser.java"


# static fields
.field private static final a:Lcom/airbnb/lottie/parser/moshi/c$a;

.field private static final b:Lcom/airbnb/lottie/parser/moshi/c$a;

.field private static final c:Lcom/airbnb/lottie/parser/moshi/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 12

    .prologue
    .line 1
    const-string v10, "hd"

    .line 3
    const-string v11, "d"

    .line 5
    const-string v0, "nm"

    .line 7
    const-string v1, "g"

    .line 9
    const-string v2, "o"

    .line 11
    const-string v3, "t"

    .line 13
    const-string v4, "s"

    .line 15
    const-string v5, "e"

    .line 17
    const-string v6, "w"

    .line 19
    const-string v7, "lc"

    .line 21
    const-string v8, "lj"

    .line 23
    const-string v9, "ml"

    .line 25
    filled-new-array/range {v0 .. v11}, [Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lcom/airbnb/lottie/parser/q;->a:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 35
    const-string v0, "p"

    .line 37
    const-string v1, "k"

    .line 39
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 42
    move-result-object v0

    .line 43
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 46
    move-result-object v0

    .line 47
    sput-object v0, Lcom/airbnb/lottie/parser/q;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 49
    const-string v0, "n"

    .line 51
    const-string v1, "v"

    .line 53
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 60
    move-result-object v0

    .line 61
    sput-object v0, Lcom/airbnb/lottie/parser/q;->c:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 63
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/content/f;
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    new-instance v11, Ljava/util/ArrayList;

    .line 7
    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    .line 10
    const/4 v2, 0x0

    .line 11
    const/4 v3, 0x0

    .line 12
    move-object v5, v2

    .line 13
    move-object v6, v5

    .line 14
    move-object v7, v6

    .line 15
    move-object v8, v7

    .line 16
    move-object v9, v8

    .line 17
    move-object v12, v9

    .line 18
    move-object v13, v12

    .line 19
    move-object v14, v13

    .line 20
    move-object v15, v14

    .line 21
    move v10, v3

    .line 22
    const/16 v16, 0x0

    .line 24
    move-object v3, v15

    .line 25
    :goto_0
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 28
    move-result v17

    .line 29
    if-eqz v17, :cond_c

    .line 31
    sget-object v6, Lcom/airbnb/lottie/parser/q;->a:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 33
    invoke-virtual {v0, v6}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 36
    move-result v6

    .line 37
    packed-switch v6, :pswitch_data_0

    .line 40
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 43
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 46
    :goto_1
    const/4 v6, 0x0

    .line 47
    goto :goto_0

    .line 48
    :pswitch_0
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 51
    :goto_2
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 54
    move-result v6

    .line 55
    if-eqz v6, :cond_6

    .line 57
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 60
    const/4 v6, 0x0

    .line 61
    const/16 v18, 0x0

    .line 63
    :goto_3
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 66
    move-result v19

    .line 67
    if-eqz v19, :cond_2

    .line 69
    sget-object v4, Lcom/airbnb/lottie/parser/q;->c:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 71
    invoke-virtual {v0, v4}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 74
    move-result v4

    .line 75
    if-eqz v4, :cond_1

    .line 77
    move-object/from16 v20, v2

    .line 79
    const/4 v2, 0x1

    .line 80
    if-eq v4, v2, :cond_0

    .line 82
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 85
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 88
    :goto_4
    move-object/from16 v2, v20

    .line 90
    goto :goto_3

    .line 91
    :cond_0
    invoke-static {v0, v1, v2}, Lcom/airbnb/lottie/parser/d;->f(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Z)Lcom/airbnb/lottie/model/animatable/b;

    .line 94
    move-result-object v18

    .line 95
    goto :goto_4

    .line 96
    :cond_1
    move-object/from16 v20, v2

    .line 98
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 101
    move-result-object v6

    .line 102
    goto :goto_3

    .line 103
    :cond_2
    move-object/from16 v20, v2

    .line 105
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 108
    const-string v2, "o"

    .line 110
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 113
    move-result v2

    .line 114
    if-eqz v2, :cond_4

    .line 116
    move-object/from16 v15, v18

    .line 118
    :cond_3
    const/4 v2, 0x1

    .line 119
    goto :goto_5

    .line 120
    :cond_4
    const-string v2, "d"

    .line 122
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 125
    move-result v2

    .line 126
    if-nez v2, :cond_5

    .line 128
    const-string v2, "g"

    .line 130
    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 133
    move-result v2

    .line 134
    if-eqz v2, :cond_3

    .line 136
    :cond_5
    const/4 v2, 0x1

    .line 137
    invoke-virtual {v1, v2}, Lcom/airbnb/lottie/k;->y(Z)V

    .line 140
    move-object/from16 v4, v18

    .line 142
    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    :goto_5
    move-object/from16 v2, v20

    .line 147
    goto :goto_2

    .line 148
    :cond_6
    move-object/from16 v20, v2

    .line 150
    const/4 v2, 0x1

    .line 151
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 154
    invoke-virtual {v11}, Ljava/util/ArrayList;->size()I

    .line 157
    move-result v4

    .line 158
    if-ne v4, v2, :cond_7

    .line 160
    const/4 v2, 0x0

    .line 161
    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 164
    move-result-object v4

    .line 165
    check-cast v4, Lcom/airbnb/lottie/model/animatable/b;

    .line 167
    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 170
    goto :goto_6

    .line 171
    :cond_7
    const/4 v2, 0x0

    .line 172
    :goto_6
    move-object/from16 v2, v20

    .line 174
    goto/16 :goto_1

    .line 176
    :pswitch_1
    move-object/from16 v20, v2

    .line 178
    const/4 v2, 0x0

    .line 179
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->g()Z

    .line 182
    move-result v16

    .line 183
    goto :goto_6

    .line 184
    :pswitch_2
    move-object/from16 v20, v2

    .line 186
    move-object v4, v3

    .line 187
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 190
    move-result-wide v2

    .line 191
    double-to-float v10, v2

    .line 192
    :goto_7
    move-object v3, v4

    .line 193
    goto :goto_6

    .line 194
    :pswitch_3
    move-object/from16 v20, v2

    .line 196
    move-object v4, v3

    .line 197
    invoke-static {}, Lcom/airbnb/lottie/model/content/r$c;->values()[Lcom/airbnb/lottie/model/content/r$c;

    .line 200
    move-result-object v2

    .line 201
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 204
    move-result v3

    .line 205
    const/4 v6, 0x1

    .line 206
    sub-int/2addr v3, v6

    .line 207
    aget-object v14, v2, v3

    .line 209
    goto :goto_7

    .line 210
    :pswitch_4
    move-object/from16 v20, v2

    .line 212
    move-object v4, v3

    .line 213
    const/4 v6, 0x1

    .line 214
    invoke-static {}, Lcom/airbnb/lottie/model/content/r$b;->values()[Lcom/airbnb/lottie/model/content/r$b;

    .line 217
    move-result-object v2

    .line 218
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 221
    move-result v3

    .line 222
    sub-int/2addr v3, v6

    .line 223
    aget-object v13, v2, v3

    .line 225
    goto :goto_7

    .line 226
    :pswitch_5
    move-object/from16 v20, v2

    .line 228
    move-object v4, v3

    .line 229
    const/4 v6, 0x1

    .line 230
    invoke-static {v0, v1, v6}, Lcom/airbnb/lottie/parser/d;->f(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Z)Lcom/airbnb/lottie/model/animatable/b;

    .line 233
    move-result-object v12

    .line 234
    goto :goto_7

    .line 235
    :pswitch_6
    move-object/from16 v20, v2

    .line 237
    move-object v4, v3

    .line 238
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/d;->i(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/f;

    .line 241
    move-result-object v9

    .line 242
    goto/16 :goto_1

    .line 244
    :pswitch_7
    move-object/from16 v20, v2

    .line 246
    move-object v4, v3

    .line 247
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/d;->i(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/f;

    .line 250
    move-result-object v8

    .line 251
    goto/16 :goto_1

    .line 253
    :pswitch_8
    move-object v4, v3

    .line 254
    const/4 v6, 0x1

    .line 255
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 258
    move-result v2

    .line 259
    if-ne v2, v6, :cond_8

    .line 261
    sget-object v2, Lcom/airbnb/lottie/model/content/g;->LINEAR:Lcom/airbnb/lottie/model/content/g;

    .line 263
    goto :goto_8

    .line 264
    :cond_8
    sget-object v2, Lcom/airbnb/lottie/model/content/g;->RADIAL:Lcom/airbnb/lottie/model/content/g;

    .line 266
    :goto_8
    move-object v3, v4

    .line 267
    goto/16 :goto_1

    .line 269
    :pswitch_9
    move-object/from16 v20, v2

    .line 271
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/d;->h(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/d;

    .line 274
    move-result-object v3

    .line 275
    goto/16 :goto_1

    .line 277
    :pswitch_a
    move-object/from16 v20, v2

    .line 279
    move-object v4, v3

    .line 280
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 283
    const/4 v2, -0x1

    .line 284
    :goto_9
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 287
    move-result v3

    .line 288
    if-eqz v3, :cond_b

    .line 290
    sget-object v3, Lcom/airbnb/lottie/parser/q;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 292
    invoke-virtual {v0, v3}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 295
    move-result v3

    .line 296
    if-eqz v3, :cond_a

    .line 298
    const/4 v6, 0x1

    .line 299
    if-eq v3, v6, :cond_9

    .line 301
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 304
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 307
    goto :goto_9

    .line 308
    :cond_9
    invoke-static {v0, v1, v2}, Lcom/airbnb/lottie/parser/d;->g(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;I)Lcom/airbnb/lottie/model/animatable/c;

    .line 311
    move-result-object v7

    .line 312
    goto :goto_9

    .line 313
    :cond_a
    const/4 v6, 0x1

    .line 314
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 317
    move-result v2

    .line 318
    goto :goto_9

    .line 319
    :cond_b
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 322
    goto/16 :goto_7

    .line 324
    :pswitch_b
    move-object/from16 v20, v2

    .line 326
    move-object v4, v3

    .line 327
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 330
    move-result-object v5

    .line 331
    goto/16 :goto_1

    .line 333
    :cond_c
    move-object/from16 v20, v2

    .line 335
    move-object v4, v3

    .line 336
    if-nez v4, :cond_d

    .line 338
    new-instance v3, Lcom/airbnb/lottie/model/animatable/d;

    .line 340
    new-instance v0, Lcom/airbnb/lottie/value/a;

    .line 342
    const/16 v1, 0x64

    .line 344
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 347
    move-result-object v1

    .line 348
    invoke-direct {v0, v1}, Lcom/airbnb/lottie/value/a;-><init>(Ljava/lang/Object;)V

    .line 351
    invoke-static {v0}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 354
    move-result-object v0

    .line 355
    invoke-direct {v3, v0}, Lcom/airbnb/lottie/model/animatable/d;-><init>(Ljava/util/List;)V

    .line 358
    move-object v4, v3

    .line 359
    :cond_d
    new-instance v0, Lcom/airbnb/lottie/model/content/f;

    .line 361
    move-object v1, v5

    .line 362
    move-object v3, v7

    .line 363
    move-object v5, v8

    .line 364
    move-object v6, v9

    .line 365
    move-object v7, v12

    .line 366
    move-object v8, v13

    .line 367
    move-object v9, v14

    .line 368
    move-object v12, v15

    .line 369
    move/from16 v13, v16

    .line 371
    move-object/from16 v2, v20

    .line 373
    invoke-direct/range {v0 .. v13}, Lcom/airbnb/lottie/model/content/f;-><init>(Ljava/lang/String;Lcom/airbnb/lottie/model/content/g;Lcom/airbnb/lottie/model/animatable/c;Lcom/airbnb/lottie/model/animatable/d;Lcom/airbnb/lottie/model/animatable/f;Lcom/airbnb/lottie/model/animatable/f;Lcom/airbnb/lottie/model/animatable/b;Lcom/airbnb/lottie/model/content/r$b;Lcom/airbnb/lottie/model/content/r$c;FLjava/util/List;Lcom/airbnb/lottie/model/animatable/b;Z)V

    .line 376
    return-object v0

    .line 37
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
