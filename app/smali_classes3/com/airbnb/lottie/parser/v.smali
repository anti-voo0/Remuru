.class public Lcom/airbnb/lottie/parser/v;
.super Ljava/lang/Object;
.source "LayerParser.java"


# static fields
.field private static final a:Lcom/airbnb/lottie/parser/moshi/c$a;

.field private static final b:Lcom/airbnb/lottie/parser/moshi/c$a;

.field private static final c:Lcom/airbnb/lottie/parser/moshi/c$a;


# direct methods
.method static constructor <clinit>()V
    .locals 24

    .prologue
    .line 1
    const-string v22, "cl"

    .line 3
    const-string v23, "hd"

    .line 5
    const-string v1, "nm"

    .line 7
    const-string v2, "ind"

    .line 9
    const-string v3, "refId"

    .line 11
    const-string v4, "ty"

    .line 13
    const-string v5, "parent"

    .line 15
    const-string v6, "sw"

    .line 17
    const-string v7, "sh"

    .line 19
    const-string v8, "sc"

    .line 21
    const-string v9, "ks"

    .line 23
    const-string v10, "tt"

    .line 25
    const-string v11, "masksProperties"

    .line 27
    const-string v12, "shapes"

    .line 29
    const-string v13, "t"

    .line 31
    const-string v14, "ef"

    .line 33
    const-string v15, "sr"

    .line 35
    const-string v16, "st"

    .line 37
    const-string v17, "w"

    .line 39
    const-string v18, "h"

    .line 41
    const-string v19, "ip"

    .line 43
    const-string v20, "op"

    .line 45
    const-string v21, "tm"

    .line 47
    filled-new-array/range {v1 .. v23}, [Ljava/lang/String;

    .line 50
    move-result-object v0

    .line 51
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 54
    move-result-object v0

    .line 55
    sput-object v0, Lcom/airbnb/lottie/parser/v;->a:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 57
    const-string v0, "d"

    .line 59
    const-string v1, "a"

    .line 61
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 64
    move-result-object v0

    .line 65
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 68
    move-result-object v0

    .line 69
    sput-object v0, Lcom/airbnb/lottie/parser/v;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 71
    const-string v0, "ty"

    .line 73
    const-string v1, "nm"

    .line 75
    filled-new-array {v0, v1}, [Ljava/lang/String;

    .line 78
    move-result-object v0

    .line 79
    invoke-static {v0}, Lcom/airbnb/lottie/parser/moshi/c$a;->a([Ljava/lang/String;)Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 82
    move-result-object v0

    .line 83
    sput-object v0, Lcom/airbnb/lottie/parser/v;->c:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 85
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

.method public static a(Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/layer/e;
    .locals 28

    .prologue
    .line 1
    invoke-virtual/range {p0 .. p0}, Lcom/airbnb/lottie/k;->b()Landroid/graphics/Rect;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Lcom/airbnb/lottie/model/layer/e;

    .line 7
    sget-object v2, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 9
    sget-object v7, Lcom/airbnb/lottie/model/layer/e$a;->PRE_COMP:Lcom/airbnb/lottie/model/layer/e$a;

    .line 11
    new-instance v12, Lcom/airbnb/lottie/model/animatable/l;

    .line 13
    invoke-direct {v12}, Lcom/airbnb/lottie/model/animatable/l;-><init>()V

    .line 16
    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    .line 19
    move-result v3

    .line 20
    int-to-float v3, v3

    .line 21
    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    .line 24
    move-result v0

    .line 25
    int-to-float v0, v0

    .line 26
    sget-object v23, Lcom/airbnb/lottie/model/layer/e$b;->NONE:Lcom/airbnb/lottie/model/layer/e$b;

    .line 28
    const/16 v24, 0x0

    .line 30
    const/16 v25, 0x0

    .line 32
    const-string v4, "__container"

    .line 34
    const-wide/16 v5, -0x1

    .line 36
    const-wide/16 v8, -0x1

    .line 38
    const/4 v10, 0x0

    .line 39
    const/4 v13, 0x0

    .line 40
    const/4 v14, 0x0

    .line 41
    const/4 v15, 0x0

    .line 42
    const/16 v16, 0x0

    .line 44
    const/16 v17, 0x0

    .line 46
    const/16 v20, 0x0

    .line 48
    const/16 v21, 0x0

    .line 50
    const/16 v26, 0x0

    .line 52
    const/16 v27, 0x0

    .line 54
    move-object v11, v2

    .line 55
    move-object/from16 v22, v2

    .line 57
    move/from16 v19, v0

    .line 59
    move/from16 v18, v3

    .line 61
    move-object/from16 v3, p0

    .line 63
    invoke-direct/range {v1 .. v27}, Lcom/airbnb/lottie/model/layer/e;-><init>(Ljava/util/List;Lcom/airbnb/lottie/k;Ljava/lang/String;JLcom/airbnb/lottie/model/layer/e$a;JLjava/lang/String;Ljava/util/List;Lcom/airbnb/lottie/model/animatable/l;IIIFFFFLcom/airbnb/lottie/model/animatable/j;Lcom/airbnb/lottie/model/animatable/k;Ljava/util/List;Lcom/airbnb/lottie/model/layer/e$b;Lcom/airbnb/lottie/model/animatable/b;ZLcom/airbnb/lottie/model/content/a;Lcom/airbnb/lottie/parser/j;)V

    .line 66
    return-object v1
.end method

.method public static b(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/layer/e;
    .locals 38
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
    sget-object v2, Lcom/airbnb/lottie/model/layer/e$b;->NONE:Lcom/airbnb/lottie/model/layer/e$b;

    .line 7
    new-instance v10, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    .line 12
    new-instance v7, Ljava/util/ArrayList;

    .line 14
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 17
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 20
    const/4 v8, 0x0

    .line 21
    move-object v3, v2

    .line 22
    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 25
    move-result-object v2

    .line 26
    const/high16 v4, 0x3f800000    # 1.0f

    .line 28
    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 31
    move-result-object v9

    .line 32
    const-string v5, "UNSET"

    .line 34
    const/4 v6, 0x0

    .line 35
    const-wide/16 v11, 0x0

    .line 37
    const/4 v13, 0x0

    .line 38
    const-wide/16 v14, -0x1

    .line 40
    move-object/from16 v22, v3

    .line 42
    move-object/from16 v16, v6

    .line 44
    move-object/from16 v19, v16

    .line 46
    move-object/from16 v20, v19

    .line 48
    move-object/from16 v23, v20

    .line 50
    move-object/from16 v25, v23

    .line 52
    move-object/from16 v26, v25

    .line 54
    move/from16 v24, v8

    .line 56
    move/from16 v29, v24

    .line 58
    move/from16 v33, v29

    .line 60
    move/from16 v34, v33

    .line 62
    move/from16 v35, v34

    .line 64
    move-object/from16 v21, v9

    .line 66
    move-wide/from16 v17, v11

    .line 68
    move/from16 v30, v13

    .line 70
    move/from16 v31, v30

    .line 72
    move/from16 v32, v31

    .line 74
    move/from16 v36, v32

    .line 76
    move-wide/from16 v27, v14

    .line 78
    move v15, v4

    .line 79
    move-object v11, v5

    .line 80
    move-object/from16 v9, v26

    .line 82
    move-object v12, v9

    .line 83
    move-object v14, v12

    .line 84
    :cond_0
    :goto_0
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 87
    move-result v3

    .line 88
    if-eqz v3, :cond_12

    .line 90
    sget-object v3, Lcom/airbnb/lottie/parser/v;->a:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 92
    invoke-virtual {v0, v3}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 95
    move-result v3

    .line 96
    const/4 v4, 0x1

    .line 97
    packed-switch v3, :pswitch_data_0

    .line 100
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 103
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 106
    goto :goto_0

    .line 107
    :pswitch_0
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->g()Z

    .line 110
    move-result v36

    .line 111
    goto :goto_0

    .line 112
    :pswitch_1
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 115
    move-result-object v12

    .line 116
    goto :goto_0

    .line 117
    :pswitch_2
    invoke-static {v0, v1, v13}, Lcom/airbnb/lottie/parser/d;->f(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;Z)Lcom/airbnb/lottie/model/animatable/b;

    .line 120
    move-result-object v23

    .line 121
    goto :goto_0

    .line 122
    :pswitch_3
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 125
    move-result-wide v3

    .line 126
    double-to-float v3, v3

    .line 127
    move/from16 v29, v3

    .line 129
    goto :goto_0

    .line 130
    :pswitch_4
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 133
    move-result-wide v3

    .line 134
    double-to-float v3, v3

    .line 135
    move/from16 v24, v3

    .line 137
    goto :goto_0

    .line 138
    :pswitch_5
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 141
    move-result-wide v3

    .line 142
    invoke-static {}, Lcom/airbnb/lottie/utils/j;->e()F

    .line 145
    move-result v5

    .line 146
    float-to-double v5, v5

    .line 147
    mul-double/2addr v3, v5

    .line 148
    double-to-float v3, v3

    .line 149
    move/from16 v34, v3

    .line 151
    goto :goto_0

    .line 152
    :pswitch_6
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 155
    move-result-wide v3

    .line 156
    invoke-static {}, Lcom/airbnb/lottie/utils/j;->e()F

    .line 159
    move-result v5

    .line 160
    float-to-double v5, v5

    .line 161
    mul-double/2addr v3, v5

    .line 162
    double-to-float v3, v3

    .line 163
    move/from16 v33, v3

    .line 165
    goto :goto_0

    .line 166
    :pswitch_7
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 169
    move-result-wide v3

    .line 170
    double-to-float v3, v3

    .line 171
    move/from16 v35, v3

    .line 173
    goto :goto_0

    .line 174
    :pswitch_8
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->h()D

    .line 177
    move-result-wide v3

    .line 178
    double-to-float v15, v3

    .line 179
    goto :goto_0

    .line 180
    :pswitch_9
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 183
    new-instance v3, Ljava/util/ArrayList;

    .line 185
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 188
    :goto_1
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 191
    move-result v5

    .line 192
    if-eqz v5, :cond_6

    .line 194
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 197
    :cond_1
    :goto_2
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 200
    move-result v5

    .line 201
    if-eqz v5, :cond_5

    .line 203
    sget-object v5, Lcom/airbnb/lottie/parser/v;->c:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 205
    invoke-virtual {v0, v5}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 208
    move-result v5

    .line 209
    if-eqz v5, :cond_3

    .line 211
    if-eq v5, v4, :cond_2

    .line 213
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 216
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 219
    goto :goto_2

    .line 220
    :cond_2
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 223
    move-result-object v5

    .line 224
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 227
    goto :goto_2

    .line 228
    :cond_3
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 231
    move-result v5

    .line 232
    const/16 v6, 0x1d

    .line 234
    if-ne v5, v6, :cond_4

    .line 236
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/e;->b(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/content/a;

    .line 239
    move-result-object v25

    .line 240
    goto :goto_2

    .line 241
    :cond_4
    const/16 v6, 0x19

    .line 243
    if-ne v5, v6, :cond_1

    .line 245
    new-instance v5, Lcom/airbnb/lottie/parser/k;

    .line 247
    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    .line 250
    invoke-virtual {v5, v0, v1}, Lcom/airbnb/lottie/parser/k;->b(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/parser/j;

    .line 253
    move-result-object v26

    .line 254
    goto :goto_2

    .line 255
    :cond_5
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 258
    goto :goto_1

    .line 259
    :cond_6
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 262
    new-instance v4, Ljava/lang/StringBuilder;

    .line 264
    const-string v5, "Lottie doesn\'t support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: "

    .line 266
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 269
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 272
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 275
    move-result-object v3

    .line 276
    invoke-virtual {v1, v3}, Lcom/airbnb/lottie/k;->a(Ljava/lang/String;)V

    .line 279
    goto/16 :goto_0

    .line 281
    :pswitch_a
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->c()V

    .line 284
    :goto_3
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 287
    move-result v3

    .line 288
    if-eqz v3, :cond_b

    .line 290
    sget-object v3, Lcom/airbnb/lottie/parser/v;->b:Lcom/airbnb/lottie/parser/moshi/c$a;

    .line 292
    invoke-virtual {v0, v3}, Lcom/airbnb/lottie/parser/moshi/c;->u(Lcom/airbnb/lottie/parser/moshi/c$a;)I

    .line 295
    move-result v3

    .line 296
    if-eqz v3, :cond_a

    .line 298
    if-eq v3, v4, :cond_7

    .line 300
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->v()V

    .line 303
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 306
    goto :goto_3

    .line 307
    :cond_7
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 310
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 313
    move-result v3

    .line 314
    if-eqz v3, :cond_8

    .line 316
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/b;->a(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/k;

    .line 319
    move-result-object v20

    .line 320
    :cond_8
    :goto_4
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 323
    move-result v3

    .line 324
    if-eqz v3, :cond_9

    .line 326
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->x()V

    .line 329
    goto :goto_4

    .line 330
    :cond_9
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 333
    goto :goto_3

    .line 334
    :cond_a
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/d;->d(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/j;

    .line 337
    move-result-object v19

    .line 338
    goto :goto_3

    .line 339
    :cond_b
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 342
    goto/16 :goto_0

    .line 344
    :pswitch_b
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 347
    :cond_c
    :goto_5
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 350
    move-result v3

    .line 351
    if-eqz v3, :cond_d

    .line 353
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/h;->a(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/content/c;

    .line 356
    move-result-object v3

    .line 357
    if-eqz v3, :cond_c

    .line 359
    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 362
    goto :goto_5

    .line 363
    :cond_d
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 366
    goto/16 :goto_0

    .line 368
    :pswitch_c
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->b()V

    .line 371
    :goto_6
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->f()Z

    .line 374
    move-result v3

    .line 375
    if-eqz v3, :cond_e

    .line 377
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/x;->a(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/content/h;

    .line 380
    move-result-object v3

    .line 381
    invoke-virtual {v10, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 384
    goto :goto_6

    .line 385
    :cond_e
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    .line 388
    move-result v3

    .line 389
    invoke-virtual {v1, v3}, Lcom/airbnb/lottie/k;->v(I)V

    .line 392
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->d()V

    .line 395
    goto/16 :goto_0

    .line 397
    :pswitch_d
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 400
    move-result v3

    .line 401
    invoke-static {}, Lcom/airbnb/lottie/model/layer/e$b;->values()[Lcom/airbnb/lottie/model/layer/e$b;

    .line 404
    move-result-object v5

    .line 405
    array-length v5, v5

    .line 406
    if-lt v3, v5, :cond_f

    .line 408
    new-instance v4, Ljava/lang/StringBuilder;

    .line 410
    const-string v5, "Unsupported matte type: "

    .line 412
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 415
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 418
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 421
    move-result-object v3

    .line 422
    invoke-virtual {v1, v3}, Lcom/airbnb/lottie/k;->a(Ljava/lang/String;)V

    .line 425
    goto/16 :goto_0

    .line 427
    :cond_f
    invoke-static {}, Lcom/airbnb/lottie/model/layer/e$b;->values()[Lcom/airbnb/lottie/model/layer/e$b;

    .line 430
    move-result-object v5

    .line 431
    aget-object v22, v5, v3

    .line 433
    sget-object v3, Lcom/airbnb/lottie/parser/v$a;->a:[I

    .line 435
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Enum;->ordinal()I

    .line 438
    move-result v5

    .line 439
    aget v3, v3, v5

    .line 441
    if-eq v3, v4, :cond_11

    .line 443
    const/4 v5, 0x2

    .line 444
    if-eq v3, v5, :cond_10

    .line 446
    goto :goto_7

    .line 447
    :cond_10
    const-string v3, "Unsupported matte type: Luma Inverted"

    .line 449
    invoke-virtual {v1, v3}, Lcom/airbnb/lottie/k;->a(Ljava/lang/String;)V

    .line 452
    goto :goto_7

    .line 453
    :cond_11
    const-string v3, "Unsupported matte type: Luma"

    .line 455
    invoke-virtual {v1, v3}, Lcom/airbnb/lottie/k;->a(Ljava/lang/String;)V

    .line 458
    :goto_7
    invoke-virtual {v1, v4}, Lcom/airbnb/lottie/k;->v(I)V

    .line 461
    goto/16 :goto_0

    .line 463
    :pswitch_e
    invoke-static/range {p0 .. p1}, Lcom/airbnb/lottie/parser/c;->g(Lcom/airbnb/lottie/parser/moshi/c;Lcom/airbnb/lottie/k;)Lcom/airbnb/lottie/model/animatable/l;

    .line 466
    move-result-object v16

    .line 467
    goto/16 :goto_0

    .line 469
    :pswitch_f
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 472
    move-result-object v3

    .line 473
    invoke-static {v3}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    .line 476
    move-result v32

    .line 477
    goto/16 :goto_0

    .line 479
    :pswitch_10
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 482
    move-result v3

    .line 483
    int-to-float v3, v3

    .line 484
    invoke-static {}, Lcom/airbnb/lottie/utils/j;->e()F

    .line 487
    move-result v4

    .line 488
    mul-float/2addr v4, v3

    .line 489
    float-to-int v3, v4

    .line 490
    move/from16 v31, v3

    .line 492
    goto/16 :goto_0

    .line 494
    :pswitch_11
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 497
    move-result v3

    .line 498
    int-to-float v3, v3

    .line 499
    invoke-static {}, Lcom/airbnb/lottie/utils/j;->e()F

    .line 502
    move-result v4

    .line 503
    mul-float/2addr v4, v3

    .line 504
    float-to-int v3, v4

    .line 505
    move/from16 v30, v3

    .line 507
    goto/16 :goto_0

    .line 509
    :pswitch_12
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 512
    move-result v3

    .line 513
    int-to-long v3, v3

    .line 514
    move-wide/from16 v27, v3

    .line 516
    goto/16 :goto_0

    .line 518
    :pswitch_13
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 521
    move-result v3

    .line 522
    sget-object v14, Lcom/airbnb/lottie/model/layer/e$a;->UNKNOWN:Lcom/airbnb/lottie/model/layer/e$a;

    .line 524
    invoke-virtual {v14}, Ljava/lang/Enum;->ordinal()I

    .line 527
    move-result v4

    .line 528
    if-ge v3, v4, :cond_0

    .line 530
    invoke-static {}, Lcom/airbnb/lottie/model/layer/e$a;->values()[Lcom/airbnb/lottie/model/layer/e$a;

    .line 533
    move-result-object v4

    .line 534
    aget-object v14, v4, v3

    .line 536
    goto/16 :goto_0

    .line 538
    :pswitch_14
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 541
    move-result-object v9

    .line 542
    goto/16 :goto_0

    .line 544
    :pswitch_15
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->i()I

    .line 547
    move-result v3

    .line 548
    int-to-long v3, v3

    .line 549
    move-wide/from16 v17, v3

    .line 551
    goto/16 :goto_0

    .line 553
    :pswitch_16
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->o()Ljava/lang/String;

    .line 556
    move-result-object v11

    .line 557
    goto/16 :goto_0

    .line 559
    :cond_12
    invoke-virtual {v0}, Lcom/airbnb/lottie/parser/moshi/c;->e()V

    .line 562
    new-instance v13, Ljava/util/ArrayList;

    .line 564
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 567
    cmpl-float v0, v24, v8

    .line 569
    if-lez v0, :cond_13

    .line 571
    new-instance v0, Lcom/airbnb/lottie/value/a;

    .line 573
    invoke-static/range {v24 .. v24}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 576
    move-result-object v6

    .line 577
    const/4 v4, 0x0

    .line 578
    const/4 v5, 0x0

    .line 579
    move-object v3, v2

    .line 580
    invoke-direct/range {v0 .. v6}, Lcom/airbnb/lottie/value/a;-><init>(Lcom/airbnb/lottie/k;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    .line 583
    move-object/from16 v37, v2

    .line 585
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 588
    goto :goto_8

    .line 589
    :cond_13
    move-object/from16 v37, v2

    .line 591
    :goto_8
    cmpl-float v0, v29, v8

    .line 593
    if-lez v0, :cond_14

    .line 595
    goto :goto_9

    .line 596
    :cond_14
    invoke-virtual/range {p1 .. p1}, Lcom/airbnb/lottie/k;->f()F

    .line 599
    move-result v29

    .line 600
    :goto_9
    new-instance v0, Lcom/airbnb/lottie/value/a;

    .line 602
    invoke-static/range {v29 .. v29}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 605
    move-result-object v6

    .line 606
    const/4 v4, 0x0

    .line 607
    move-object/from16 v3, v21

    .line 609
    move-object/from16 v1, p1

    .line 611
    move-object/from16 v2, v21

    .line 613
    move/from16 v5, v24

    .line 615
    invoke-direct/range {v0 .. v6}, Lcom/airbnb/lottie/value/a;-><init>(Lcom/airbnb/lottie/k;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    .line 618
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 621
    new-instance v0, Lcom/airbnb/lottie/value/a;

    .line 623
    const v1, 0x7f7fffff    # Float.MAX_VALUE

    .line 626
    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 629
    move-result-object v6

    .line 630
    move-object/from16 v3, v37

    .line 632
    move-object/from16 v1, p1

    .line 634
    move/from16 v5, v29

    .line 636
    move-object/from16 v2, v37

    .line 638
    invoke-direct/range {v0 .. v6}, Lcom/airbnb/lottie/value/a;-><init>(Lcom/airbnb/lottie/k;Ljava/lang/Object;Ljava/lang/Object;Landroid/view/animation/Interpolator;FLjava/lang/Float;)V

    .line 641
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 644
    const-string v0, ".ai"

    .line 646
    invoke-virtual {v11, v0}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 649
    move-result v0

    .line 650
    if-nez v0, :cond_15

    .line 652
    const-string v0, "ai"

    .line 654
    invoke-virtual {v0, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 657
    move-result v0

    .line 658
    if-eqz v0, :cond_16

    .line 660
    :cond_15
    const-string v0, "Convert your Illustrator layers to shape layers."

    .line 662
    invoke-virtual {v1, v0}, Lcom/airbnb/lottie/k;->a(Ljava/lang/String;)V

    .line 665
    :cond_16
    new-instance v0, Lcom/airbnb/lottie/model/layer/e;

    .line 667
    move-object v2, v1

    .line 668
    move-object v1, v7

    .line 669
    move-object v3, v11

    .line 670
    move-object/from16 v21, v13

    .line 672
    move-object v6, v14

    .line 673
    move-object/from16 v11, v16

    .line 675
    move-wide/from16 v4, v17

    .line 677
    move-wide/from16 v7, v27

    .line 679
    move/from16 v12, v30

    .line 681
    move/from16 v13, v31

    .line 683
    move/from16 v14, v32

    .line 685
    move/from16 v17, v33

    .line 687
    move/from16 v18, v34

    .line 689
    move/from16 v16, v35

    .line 691
    move/from16 v24, v36

    .line 693
    invoke-direct/range {v0 .. v26}, Lcom/airbnb/lottie/model/layer/e;-><init>(Ljava/util/List;Lcom/airbnb/lottie/k;Ljava/lang/String;JLcom/airbnb/lottie/model/layer/e$a;JLjava/lang/String;Ljava/util/List;Lcom/airbnb/lottie/model/animatable/l;IIIFFFFLcom/airbnb/lottie/model/animatable/j;Lcom/airbnb/lottie/model/animatable/k;Ljava/util/List;Lcom/airbnb/lottie/model/layer/e$b;Lcom/airbnb/lottie/model/animatable/b;ZLcom/airbnb/lottie/model/content/a;Lcom/airbnb/lottie/parser/j;)V

    .line 696
    return-object v0

    .line 97
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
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
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
