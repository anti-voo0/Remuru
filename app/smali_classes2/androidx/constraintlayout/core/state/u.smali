.class public Landroidx/constraintlayout/core/state/u;
.super Ljava/lang/Object;
.source "TransitionParser.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method private static varargs a(Ljava/lang/String;[Ljava/lang/String;)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    array-length v2, p1

    .line 4
    if-ge v1, v2, :cond_1

    .line 6
    aget-object v2, p1, v1

    .line 8
    invoke-virtual {v2, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    move-result v2

    .line 12
    if-eqz v2, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_1
    return v0
.end method

.method private static varargs b(Landroidx/constraintlayout/core/motion/utils/u;ILjava/lang/String;[Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    array-length v1, p3

    .line 3
    if-ge v0, v1, :cond_1

    .line 5
    aget-object v1, p3, v0

    .line 7
    invoke-virtual {v1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {p0, p1, v0}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 16
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    return-void
.end method

.method public static c(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V
    .locals 11
    .param p0    # Landroidx/constraintlayout/core/parser/h;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroidx/constraintlayout/core/state/t;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x5

    .line 2
    const/4 v1, 0x4

    .line 3
    const/4 v2, 0x3

    .line 4
    const/4 v3, 0x2

    .line 5
    invoke-virtual {p1}, Landroidx/constraintlayout/core/state/t;->b0()V

    .line 8
    const-string v4, "pathMotionArc"

    .line 10
    invoke-virtual {p0, v4}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 13
    move-result-object v4

    .line 14
    new-instance v5, Landroidx/constraintlayout/core/motion/utils/u;

    .line 16
    invoke-direct {v5}, Landroidx/constraintlayout/core/motion/utils/u;-><init>()V

    .line 19
    const/4 v6, 0x1

    .line 20
    const/4 v7, 0x0

    .line 21
    if-eqz v4, :cond_6

    .line 23
    const/16 v8, 0x1fd

    .line 25
    const/4 v9, -0x1

    .line 26
    invoke-virtual {v4}, Ljava/lang/String;->hashCode()I

    .line 29
    move-result v10

    .line 30
    sparse-switch v10, :sswitch_data_0

    .line 33
    goto :goto_0

    .line 34
    :sswitch_0
    const-string v10, "below"

    .line 36
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 39
    move-result v4

    .line 40
    if-nez v4, :cond_0

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    move v9, v0

    .line 44
    goto :goto_0

    .line 45
    :sswitch_1
    const-string v10, "above"

    .line 47
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 50
    move-result v4

    .line 51
    if-nez v4, :cond_1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    move v9, v1

    .line 55
    goto :goto_0

    .line 56
    :sswitch_2
    const-string v10, "none"

    .line 58
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 61
    move-result v4

    .line 62
    if-nez v4, :cond_2

    .line 64
    goto :goto_0

    .line 65
    :cond_2
    move v9, v2

    .line 66
    goto :goto_0

    .line 67
    :sswitch_3
    const-string v10, "flip"

    .line 69
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 72
    move-result v4

    .line 73
    if-nez v4, :cond_3

    .line 75
    goto :goto_0

    .line 76
    :cond_3
    move v9, v3

    .line 77
    goto :goto_0

    .line 78
    :sswitch_4
    const-string v10, "startHorizontal"

    .line 80
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 83
    move-result v4

    .line 84
    if-nez v4, :cond_4

    .line 86
    goto :goto_0

    .line 87
    :cond_4
    move v9, v6

    .line 88
    goto :goto_0

    .line 89
    :sswitch_5
    const-string v10, "startVertical"

    .line 91
    invoke-virtual {v4, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result v4

    .line 95
    if-nez v4, :cond_5

    .line 97
    goto :goto_0

    .line 98
    :cond_5
    move v9, v7

    .line 99
    :goto_0
    packed-switch v9, :pswitch_data_0

    .line 102
    goto :goto_1

    .line 103
    :pswitch_0
    invoke-virtual {v5, v8, v1}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 106
    goto :goto_1

    .line 107
    :pswitch_1
    invoke-virtual {v5, v8, v0}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 110
    goto :goto_1

    .line 111
    :pswitch_2
    invoke-virtual {v5, v8, v7}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 114
    goto :goto_1

    .line 115
    :pswitch_3
    invoke-virtual {v5, v8, v2}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 118
    goto :goto_1

    .line 119
    :pswitch_4
    invoke-virtual {v5, v8, v3}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 122
    goto :goto_1

    .line 123
    :pswitch_5
    invoke-virtual {v5, v8, v6}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 126
    :goto_1
    move v7, v6

    .line 127
    :cond_6
    const-string v0, "interpolator"

    .line 129
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 132
    move-result-object v0

    .line 133
    if-eqz v0, :cond_7

    .line 135
    const/16 v1, 0x2c1

    .line 137
    invoke-virtual {v5, v1, v0}, Landroidx/constraintlayout/core/motion/utils/u;->c(ILjava/lang/String;)V

    .line 140
    move v7, v6

    .line 141
    :cond_7
    const-string v0, "staggered"

    .line 143
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 146
    move-result v0

    .line 147
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    .line 150
    move-result v1

    .line 151
    if-nez v1, :cond_8

    .line 153
    const/16 v1, 0x2c2

    .line 155
    invoke-virtual {v5, v1, v0}, Landroidx/constraintlayout/core/motion/utils/u;->a(IF)V

    .line 158
    goto :goto_2

    .line 159
    :cond_8
    move v6, v7

    .line 160
    :goto_2
    if-eqz v6, :cond_9

    .line 162
    invoke-virtual {p1, v5}, Landroidx/constraintlayout/core/state/t;->d0(Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 165
    :cond_9
    const-string v0, "onSwipe"

    .line 167
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/parser/c;->n0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/h;

    .line 170
    move-result-object v0

    .line 171
    if-eqz v0, :cond_a

    .line 173
    invoke-static {v0, p1}, Landroidx/constraintlayout/core/state/u;->i(Landroidx/constraintlayout/core/parser/c;Landroidx/constraintlayout/core/state/t;)V

    .line 176
    :cond_a
    invoke-static {p0, p1}, Landroidx/constraintlayout/core/state/u;->g(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V

    .line 179
    return-void

    .line 30
    nop

    :sswitch_data_0
    .sparse-switch
        -0x6eaff208 -> :sswitch_5
        -0x3c0665da -> :sswitch_4
        0x30006d -> :sswitch_3
        0x33af38 -> :sswitch_2
        0x585239d -> :sswitch_1
        0x5948c31 -> :sswitch_0
    .end sparse-switch

    .line 99
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static d(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;Landroidx/constraintlayout/core/state/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/constraintlayout/core/state/u;->c(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V

    .line 4
    return-void
.end method

.method private static e(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V
    .locals 23
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const/16 v2, 0x9

    .line 7
    const/4 v4, 0x1

    .line 8
    const-string v5, "target"

    .line 10
    invoke-virtual {v0, v5}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 13
    move-result-object v5

    .line 14
    if-nez v5, :cond_0

    .line 16
    goto/16 :goto_11

    .line 18
    :cond_0
    const-string v6, "frames"

    .line 20
    invoke-virtual {v0, v6}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 23
    move-result-object v6

    .line 24
    if-nez v6, :cond_1

    .line 26
    goto/16 :goto_11

    .line 28
    :cond_1
    const-string v7, "transitionEasing"

    .line 30
    invoke-virtual {v0, v7}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v7

    .line 34
    const-string v13, "rotationX"

    .line 36
    const-string v14, "rotationY"

    .line 38
    const-string v8, "scaleX"

    .line 40
    const-string v9, "scaleY"

    .line 42
    const-string v10, "translationX"

    .line 44
    const-string v11, "translationY"

    .line 46
    const-string v12, "translationZ"

    .line 48
    const-string v15, "rotationZ"

    .line 50
    const-string v16, "alpha"

    .line 52
    filled-new-array/range {v8 .. v16}, [Ljava/lang/String;

    .line 55
    move-result-object v8

    .line 56
    new-array v9, v2, [I

    .line 58
    fill-array-data v9, :array_0

    .line 61
    new-array v10, v2, [Z

    .line 63
    fill-array-data v10, :array_1

    .line 66
    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 69
    move-result v11

    .line 70
    new-array v12, v11, [Landroidx/constraintlayout/core/motion/utils/u;

    .line 72
    const/4 v13, 0x0

    .line 73
    :goto_0
    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 76
    move-result v14

    .line 77
    if-ge v13, v14, :cond_2

    .line 79
    new-instance v14, Landroidx/constraintlayout/core/motion/utils/u;

    .line 81
    invoke-direct {v14}, Landroidx/constraintlayout/core/motion/utils/u;-><init>()V

    .line 84
    aput-object v14, v12, v13

    .line 86
    add-int/2addr v13, v4

    .line 87
    goto :goto_0

    .line 88
    :cond_2
    const/4 v13, 0x0

    .line 89
    :goto_1
    if-ge v13, v2, :cond_a

    .line 91
    aget-object v14, v8, v13

    .line 93
    aget v15, v9, v13

    .line 95
    aget-boolean v16, v10, v13

    .line 97
    invoke-virtual {v0, v14}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 100
    move-result-object v2

    .line 101
    move/from16 v18, v4

    .line 103
    if-eqz v2, :cond_4

    .line 105
    invoke-virtual {v2}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 108
    move-result v4

    .line 109
    if-ne v4, v11, :cond_3

    .line 111
    goto :goto_2

    .line 112
    :cond_3
    new-instance v1, Landroidx/constraintlayout/core/parser/CLParsingException;

    .line 114
    const-string v2, "incorrect size for "

    .line 116
    const-string v3, " array, not matching targets array!"

    .line 118
    invoke-static {v2, v14, v3}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 121
    move-result-object v2

    .line 122
    invoke-direct {v1, v2, v0}, Landroidx/constraintlayout/core/parser/CLParsingException;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 125
    throw v1

    .line 126
    :cond_4
    :goto_2
    if-eqz v2, :cond_7

    .line 128
    const/4 v4, 0x0

    .line 129
    :goto_3
    if-ge v4, v11, :cond_6

    .line 131
    invoke-virtual {v2, v4}, Landroidx/constraintlayout/core/parser/c;->getFloat(I)F

    .line 134
    move-result v14

    .line 135
    const/16 v19, 0x0

    .line 137
    if-eqz v16, :cond_5

    .line 139
    iget-object v3, v1, Landroidx/constraintlayout/core/state/t;->r:Landroidx/constraintlayout/core/state/d;

    .line 141
    invoke-interface {v3, v14}, Landroidx/constraintlayout/core/state/d;->a(F)F

    .line 144
    move-result v14

    .line 145
    :cond_5
    aget-object v3, v12, v4

    .line 147
    invoke-virtual {v3, v15, v14}, Landroidx/constraintlayout/core/motion/utils/u;->a(IF)V

    .line 150
    add-int/lit8 v4, v4, 0x1

    .line 152
    goto :goto_3

    .line 153
    :cond_6
    const/16 v19, 0x0

    .line 155
    goto :goto_5

    .line 156
    :cond_7
    const/16 v19, 0x0

    .line 158
    invoke-virtual {v0, v14}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 161
    move-result v2

    .line 162
    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    .line 165
    move-result v3

    .line 166
    if-nez v3, :cond_9

    .line 168
    if-eqz v16, :cond_8

    .line 170
    iget-object v3, v1, Landroidx/constraintlayout/core/state/t;->r:Landroidx/constraintlayout/core/state/d;

    .line 172
    invoke-interface {v3, v2}, Landroidx/constraintlayout/core/state/d;->a(F)F

    .line 175
    move-result v2

    .line 176
    :cond_8
    move/from16 v3, v19

    .line 178
    :goto_4
    if-ge v3, v11, :cond_9

    .line 180
    aget-object v4, v12, v3

    .line 182
    invoke-virtual {v4, v15, v2}, Landroidx/constraintlayout/core/motion/utils/u;->a(IF)V

    .line 185
    add-int/lit8 v3, v3, 0x1

    .line 187
    goto :goto_4

    .line 188
    :cond_9
    :goto_5
    add-int/lit8 v13, v13, 0x1

    .line 190
    move/from16 v4, v18

    .line 192
    const/16 v2, 0x9

    .line 194
    goto :goto_1

    .line 195
    :cond_a
    move/from16 v18, v4

    .line 197
    const/16 v19, 0x0

    .line 199
    const-string v2, "custom"

    .line 201
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/parser/c;->p0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/e;

    .line 204
    move-result-object v2

    .line 205
    if-eqz v2, :cond_11

    .line 207
    instance-of v4, v2, Landroidx/constraintlayout/core/parser/h;

    .line 209
    if-eqz v4, :cond_11

    .line 211
    check-cast v2, Landroidx/constraintlayout/core/parser/h;

    .line 213
    invoke-virtual {v2}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 216
    move-result v4

    .line 217
    invoke-virtual {v6}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 220
    move-result v8

    .line 221
    const/4 v9, 0x2

    .line 222
    new-array v9, v9, [I

    .line 224
    aput v4, v9, v18

    .line 226
    aput v8, v9, v19

    .line 228
    const-class v8, Landroidx/constraintlayout/core/motion/b;

    .line 230
    invoke-static {v8, v9}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    .line 233
    move-result-object v8

    .line 234
    check-cast v8, [[Landroidx/constraintlayout/core/motion/b;

    .line 236
    move/from16 v9, v19

    .line 238
    :goto_6
    if-ge v9, v4, :cond_12

    .line 240
    invoke-virtual {v2, v9}, Landroidx/constraintlayout/core/parser/c;->U(I)Landroidx/constraintlayout/core/parser/e;

    .line 243
    move-result-object v10

    .line 244
    check-cast v10, Landroidx/constraintlayout/core/parser/f;

    .line 246
    invoke-virtual {v10}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 249
    move-result-object v13

    .line 250
    invoke-virtual {v10}, Landroidx/constraintlayout/core/parser/f;->D0()Landroidx/constraintlayout/core/parser/e;

    .line 253
    move-result-object v14

    .line 254
    instance-of v14, v14, Landroidx/constraintlayout/core/parser/a;

    .line 256
    const-wide/16 v16, -0x1

    .line 258
    const/16 v3, 0x385

    .line 260
    if-eqz v14, :cond_f

    .line 262
    invoke-virtual {v10}, Landroidx/constraintlayout/core/parser/f;->D0()Landroidx/constraintlayout/core/parser/e;

    .line 265
    move-result-object v10

    .line 266
    check-cast v10, Landroidx/constraintlayout/core/parser/a;

    .line 268
    invoke-virtual {v10}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 271
    move-result v14

    .line 272
    if-ne v14, v11, :cond_b

    .line 274
    if-lez v14, :cond_b

    .line 276
    move/from16 v14, v19

    .line 278
    invoke-virtual {v10, v14}, Landroidx/constraintlayout/core/parser/c;->U(I)Landroidx/constraintlayout/core/parser/e;

    .line 281
    move-result-object v15

    .line 282
    instance-of v15, v15, Landroidx/constraintlayout/core/parser/g;

    .line 284
    if-eqz v15, :cond_c

    .line 286
    move v15, v14

    .line 287
    :goto_7
    if-ge v15, v11, :cond_b

    .line 289
    aget-object v16, v8, v15

    .line 291
    new-instance v14, Landroidx/constraintlayout/core/motion/b;

    .line 293
    invoke-virtual {v10, v15}, Landroidx/constraintlayout/core/parser/c;->U(I)Landroidx/constraintlayout/core/parser/e;

    .line 296
    move-result-object v17

    .line 297
    move-object/from16 v20, v2

    .line 299
    invoke-virtual/range {v17 .. v17}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 302
    move-result v2

    .line 303
    invoke-direct {v14, v13, v3, v2}, Landroidx/constraintlayout/core/motion/b;-><init>(Ljava/lang/String;IF)V

    .line 306
    aput-object v14, v16, v9

    .line 308
    add-int/lit8 v15, v15, 0x1

    .line 310
    move-object/from16 v2, v20

    .line 312
    const/4 v14, 0x0

    .line 313
    goto :goto_7

    .line 314
    :cond_b
    move-object/from16 v20, v2

    .line 316
    goto :goto_a

    .line 317
    :cond_c
    move-object/from16 v20, v2

    .line 319
    const/4 v2, 0x0

    .line 320
    :goto_8
    if-ge v2, v11, :cond_e

    .line 322
    invoke-virtual {v10, v2}, Landroidx/constraintlayout/core/parser/c;->U(I)Landroidx/constraintlayout/core/parser/e;

    .line 325
    move-result-object v3

    .line 326
    invoke-virtual {v3}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 329
    move-result-object v3

    .line 330
    invoke-static {v3}, Landroidx/constraintlayout/core/state/b;->h(Ljava/lang/String;)J

    .line 333
    move-result-wide v14

    .line 334
    cmp-long v3, v14, v16

    .line 336
    if-eqz v3, :cond_d

    .line 338
    aget-object v3, v8, v2

    .line 340
    move/from16 v21, v2

    .line 342
    new-instance v2, Landroidx/constraintlayout/core/motion/b;

    .line 344
    long-to-int v14, v14

    .line 345
    const/16 v15, 0x386

    .line 347
    invoke-direct {v2, v13, v15, v14}, Landroidx/constraintlayout/core/motion/b;-><init>(Ljava/lang/String;II)V

    .line 350
    aput-object v2, v3, v9

    .line 352
    goto :goto_9

    .line 353
    :cond_d
    move/from16 v21, v2

    .line 355
    :goto_9
    add-int/lit8 v2, v21, 0x1

    .line 357
    goto :goto_8

    .line 358
    :cond_e
    :goto_a
    move/from16 v16, v4

    .line 360
    goto :goto_d

    .line 361
    :cond_f
    move-object/from16 v20, v2

    .line 363
    invoke-virtual {v10}, Landroidx/constraintlayout/core/parser/f;->D0()Landroidx/constraintlayout/core/parser/e;

    .line 366
    move-result-object v2

    .line 367
    instance-of v10, v2, Landroidx/constraintlayout/core/parser/g;

    .line 369
    if-eqz v10, :cond_10

    .line 371
    invoke-virtual {v2}, Landroidx/constraintlayout/core/parser/e;->l()F

    .line 374
    move-result v2

    .line 375
    const/4 v10, 0x0

    .line 376
    :goto_b
    if-ge v10, v11, :cond_e

    .line 378
    aget-object v14, v8, v10

    .line 380
    new-instance v15, Landroidx/constraintlayout/core/motion/b;

    .line 382
    invoke-direct {v15, v13, v3, v2}, Landroidx/constraintlayout/core/motion/b;-><init>(Ljava/lang/String;IF)V

    .line 385
    aput-object v15, v14, v9

    .line 387
    add-int/lit8 v10, v10, 0x1

    .line 389
    goto :goto_b

    .line 390
    :cond_10
    invoke-virtual {v2}, Landroidx/constraintlayout/core/parser/e;->e()Ljava/lang/String;

    .line 393
    move-result-object v2

    .line 394
    invoke-static {v2}, Landroidx/constraintlayout/core/state/b;->h(Ljava/lang/String;)J

    .line 397
    move-result-wide v2

    .line 398
    cmp-long v10, v2, v16

    .line 400
    if-eqz v10, :cond_e

    .line 402
    const/4 v10, 0x0

    .line 403
    :goto_c
    if-ge v10, v11, :cond_e

    .line 405
    aget-object v14, v8, v10

    .line 407
    new-instance v15, Landroidx/constraintlayout/core/motion/b;

    .line 409
    move/from16 v16, v4

    .line 411
    long-to-int v4, v2

    .line 412
    move-wide/from16 v21, v2

    .line 414
    const/16 v2, 0x386

    .line 416
    invoke-direct {v15, v13, v2, v4}, Landroidx/constraintlayout/core/motion/b;-><init>(Ljava/lang/String;II)V

    .line 419
    aput-object v15, v14, v9

    .line 421
    add-int/lit8 v10, v10, 0x1

    .line 423
    move/from16 v4, v16

    .line 425
    move-wide/from16 v2, v21

    .line 427
    goto :goto_c

    .line 428
    :goto_d
    add-int/lit8 v9, v9, 0x1

    .line 430
    move/from16 v4, v16

    .line 432
    move-object/from16 v2, v20

    .line 434
    const/16 v19, 0x0

    .line 436
    goto/16 :goto_6

    .line 438
    :cond_11
    const/4 v8, 0x0

    .line 439
    :cond_12
    const-string v2, "curveFit"

    .line 441
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 444
    move-result-object v0

    .line 445
    const/4 v2, 0x0

    .line 446
    :goto_e
    invoke-virtual {v5}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 449
    move-result v3

    .line 450
    if-ge v2, v3, :cond_16

    .line 452
    const/4 v3, 0x0

    .line 453
    :goto_f
    if-ge v3, v11, :cond_15

    .line 455
    invoke-virtual {v5, v2}, Landroidx/constraintlayout/core/parser/c;->q0(I)Ljava/lang/String;

    .line 458
    move-result-object v4

    .line 459
    aget-object v9, v12, v3

    .line 461
    if-eqz v0, :cond_13

    .line 463
    const-string v10, "spline"

    .line 465
    const-string v13, "linear"

    .line 467
    filled-new-array {v10, v13}, [Ljava/lang/String;

    .line 470
    move-result-object v10

    .line 471
    invoke-static {v0, v10}, Landroidx/constraintlayout/core/state/u;->a(Ljava/lang/String;[Ljava/lang/String;)I

    .line 474
    move-result v10

    .line 475
    const/16 v13, 0x1fc

    .line 477
    invoke-virtual {v9, v13, v10}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 480
    :cond_13
    const/16 v10, 0x1f5

    .line 482
    invoke-virtual {v9, v10, v7}, Landroidx/constraintlayout/core/motion/utils/u;->e(ILjava/lang/String;)V

    .line 485
    invoke-virtual {v6, v3}, Landroidx/constraintlayout/core/parser/c;->getInt(I)I

    .line 488
    move-result v10

    .line 489
    const/16 v13, 0x64

    .line 491
    invoke-virtual {v9, v13, v10}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 494
    if-eqz v8, :cond_14

    .line 496
    aget-object v10, v8, v3

    .line 498
    goto :goto_10

    .line 499
    :cond_14
    const/4 v10, 0x0

    .line 500
    :goto_10
    invoke-virtual {v1, v4, v9, v10}, Landroidx/constraintlayout/core/state/t;->q(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/u;[Landroidx/constraintlayout/core/motion/b;)V

    .line 503
    add-int/lit8 v3, v3, 0x1

    .line 505
    goto :goto_f

    .line 506
    :cond_15
    add-int/lit8 v2, v2, 0x1

    .line 508
    goto :goto_e

    .line 509
    :cond_16
    :goto_11
    return-void

    .line 58
    nop

    :array_0
    .array-data 4
        0x137
        0x138
        0x130
        0x131
        0x132
        0x134
        0x135
        0x136
        0x12f
    .end array-data

    .line 63
    :array_1
    .array-data 1
        0x0t
        0x0t
        0x1t
        0x1t
        0x1t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method private static f(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V
    .locals 20
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    const-string v2, "target"

    .line 7
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/parser/c;->a0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 10
    move-result-object v2

    .line 11
    const-string v3, "frames"

    .line 13
    invoke-virtual {v0, v3}, Landroidx/constraintlayout/core/parser/c;->a0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 16
    move-result-object v3

    .line 17
    const-string v4, "transitionEasing"

    .line 19
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 22
    move-result-object v4

    .line 23
    const-string v13, "alpha"

    .line 25
    const-string v14, "period"

    .line 27
    const-string v5, "scaleX"

    .line 29
    const-string v6, "scaleY"

    .line 31
    const-string v7, "translationX"

    .line 33
    const-string v8, "translationY"

    .line 35
    const-string v9, "translationZ"

    .line 37
    const-string v10, "rotationX"

    .line 39
    const-string v11, "rotationY"

    .line 41
    const-string v12, "rotationZ"

    .line 43
    const-string v15, "offset"

    .line 45
    const-string v16, "phase"

    .line 47
    filled-new-array/range {v5 .. v16}, [Ljava/lang/String;

    .line 50
    move-result-object v5

    .line 51
    const/16 v6, 0xc

    .line 53
    new-array v7, v6, [I

    .line 55
    fill-array-data v7, :array_0

    .line 58
    const/4 v9, 0x1

    .line 59
    new-array v11, v6, [I

    .line 61
    fill-array-data v11, :array_1

    .line 64
    invoke-virtual {v3}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 67
    move-result v12

    .line 68
    new-array v13, v12, [Landroidx/constraintlayout/core/motion/utils/u;

    .line 70
    const/4 v14, 0x0

    .line 71
    :goto_0
    if-ge v14, v12, :cond_0

    .line 73
    new-instance v15, Landroidx/constraintlayout/core/motion/utils/u;

    .line 75
    invoke-direct {v15}, Landroidx/constraintlayout/core/motion/utils/u;-><init>()V

    .line 78
    aput-object v15, v13, v14

    .line 80
    add-int/2addr v14, v9

    .line 81
    goto :goto_0

    .line 82
    :cond_0
    const/4 v14, 0x0

    .line 83
    const/4 v15, 0x0

    .line 84
    :goto_1
    if-ge v14, v6, :cond_2

    .line 86
    aget-object v8, v5, v14

    .line 88
    invoke-virtual {v0, v8}, Landroidx/constraintlayout/core/parser/c;->v0(Ljava/lang/String;)Z

    .line 91
    move-result v8

    .line 92
    if-eqz v8, :cond_1

    .line 94
    aget v8, v11, v14

    .line 96
    if-ne v8, v9, :cond_1

    .line 98
    move v15, v9

    .line 99
    :cond_1
    add-int/2addr v14, v9

    .line 100
    goto :goto_1

    .line 101
    :cond_2
    const/4 v8, 0x0

    .line 102
    :goto_2
    if-ge v8, v6, :cond_d

    .line 104
    aget-object v14, v5, v8

    .line 106
    aget v6, v7, v8

    .line 108
    aget v10, v11, v8

    .line 110
    invoke-virtual {v0, v14}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 113
    move-result-object v9

    .line 114
    move-object/from16 v18, v5

    .line 116
    if-eqz v9, :cond_4

    .line 118
    invoke-virtual {v9}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 121
    move-result v5

    .line 122
    if-ne v5, v12, :cond_3

    .line 124
    goto :goto_3

    .line 125
    :cond_3
    new-instance v1, Landroidx/constraintlayout/core/parser/CLParsingException;

    .line 127
    const-string v2, "incorrect size for $attrName array, not matching targets array!"

    .line 129
    invoke-direct {v1, v2, v0}, Landroidx/constraintlayout/core/parser/CLParsingException;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/parser/e;)V

    .line 132
    throw v1

    .line 133
    :cond_4
    :goto_3
    if-eqz v9, :cond_9

    .line 135
    const/4 v5, 0x0

    .line 136
    :goto_4
    if-ge v5, v12, :cond_7

    .line 138
    invoke-virtual {v9, v5}, Landroidx/constraintlayout/core/parser/c;->getFloat(I)F

    .line 141
    move-result v14

    .line 142
    move/from16 v19, v5

    .line 144
    const/4 v5, 0x1

    .line 145
    if-ne v10, v5, :cond_5

    .line 147
    iget-object v5, v1, Landroidx/constraintlayout/core/state/t;->r:Landroidx/constraintlayout/core/state/d;

    .line 149
    invoke-interface {v5, v14}, Landroidx/constraintlayout/core/state/d;->a(F)F

    .line 152
    move-result v14

    .line 153
    goto :goto_5

    .line 154
    :cond_5
    const/4 v5, 0x2

    .line 155
    if-ne v10, v5, :cond_6

    .line 157
    if-eqz v15, :cond_6

    .line 159
    iget-object v5, v1, Landroidx/constraintlayout/core/state/t;->r:Landroidx/constraintlayout/core/state/d;

    .line 161
    invoke-interface {v5, v14}, Landroidx/constraintlayout/core/state/d;->a(F)F

    .line 164
    move-result v14

    .line 165
    :cond_6
    :goto_5
    aget-object v5, v13, v19

    .line 167
    invoke-virtual {v5, v6, v14}, Landroidx/constraintlayout/core/motion/utils/u;->a(IF)V

    .line 170
    const/4 v5, 0x1

    .line 171
    add-int/lit8 v14, v19, 0x1

    .line 173
    move v5, v14

    .line 174
    goto :goto_4

    .line 175
    :cond_7
    const/4 v5, 0x2

    .line 176
    :cond_8
    const/16 v17, 0x1

    .line 178
    goto :goto_8

    .line 179
    :cond_9
    const/4 v5, 0x1

    .line 180
    invoke-virtual {v0, v14}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 183
    move-result v9

    .line 184
    invoke-static {v9}, Ljava/lang/Float;->isNaN(F)Z

    .line 187
    move-result v14

    .line 188
    if-nez v14, :cond_c

    .line 190
    if-ne v10, v5, :cond_a

    .line 192
    iget-object v5, v1, Landroidx/constraintlayout/core/state/t;->r:Landroidx/constraintlayout/core/state/d;

    .line 194
    invoke-interface {v5, v9}, Landroidx/constraintlayout/core/state/d;->a(F)F

    .line 197
    move-result v9

    .line 198
    const/4 v5, 0x2

    .line 199
    goto :goto_6

    .line 200
    :cond_a
    const/4 v5, 0x2

    .line 201
    if-ne v10, v5, :cond_b

    .line 203
    if-eqz v15, :cond_b

    .line 205
    iget-object v10, v1, Landroidx/constraintlayout/core/state/t;->r:Landroidx/constraintlayout/core/state/d;

    .line 207
    invoke-interface {v10, v9}, Landroidx/constraintlayout/core/state/d;->a(F)F

    .line 210
    move-result v9

    .line 211
    :cond_b
    :goto_6
    const/4 v10, 0x0

    .line 212
    :goto_7
    if-ge v10, v12, :cond_8

    .line 214
    aget-object v14, v13, v10

    .line 216
    invoke-virtual {v14, v6, v9}, Landroidx/constraintlayout/core/motion/utils/u;->a(IF)V

    .line 219
    const/16 v17, 0x1

    .line 221
    add-int/lit8 v10, v10, 0x1

    .line 223
    goto :goto_7

    .line 224
    :cond_c
    move/from16 v17, v5

    .line 226
    const/4 v5, 0x2

    .line 227
    :goto_8
    add-int/lit8 v8, v8, 0x1

    .line 229
    move-object/from16 v5, v18

    .line 231
    const/16 v6, 0xc

    .line 233
    const/4 v9, 0x1

    .line 234
    goto/16 :goto_2

    .line 236
    :cond_d
    const-string v5, "curveFit"

    .line 238
    invoke-virtual {v0, v5}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 241
    move-result-object v5

    .line 242
    const-string v6, "easing"

    .line 244
    invoke-virtual {v0, v6}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 247
    move-result-object v6

    .line 248
    const-string v7, "waveShape"

    .line 250
    invoke-virtual {v0, v7}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 253
    move-result-object v7

    .line 254
    const-string v8, "customWave"

    .line 256
    invoke-virtual {v0, v8}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 259
    move-result-object v0

    .line 260
    const/4 v8, 0x0

    .line 261
    :goto_9
    invoke-virtual {v2}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 264
    move-result v9

    .line 265
    if-ge v8, v9, :cond_15

    .line 267
    const/4 v9, 0x0

    .line 268
    :goto_a
    if-ge v9, v12, :cond_14

    .line 270
    invoke-virtual {v2, v8}, Landroidx/constraintlayout/core/parser/c;->q0(I)Ljava/lang/String;

    .line 273
    move-result-object v10

    .line 274
    aget-object v11, v13, v9

    .line 276
    if-eqz v5, :cond_10

    .line 278
    const/16 v14, 0x191

    .line 280
    const-string v15, "linear"

    .line 282
    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 285
    move-result v15

    .line 286
    if-nez v15, :cond_f

    .line 288
    const-string v15, "spline"

    .line 290
    invoke-virtual {v5, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    move-result v15

    .line 294
    if-nez v15, :cond_e

    .line 296
    goto :goto_b

    .line 297
    :cond_e
    const/4 v15, 0x0

    .line 298
    invoke-virtual {v11, v14, v15}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 301
    goto :goto_b

    .line 302
    :cond_f
    const/4 v15, 0x1

    .line 303
    invoke-virtual {v11, v14, v15}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 306
    :cond_10
    :goto_b
    const/16 v14, 0x1f5

    .line 308
    invoke-virtual {v11, v14, v4}, Landroidx/constraintlayout/core/motion/utils/u;->e(ILjava/lang/String;)V

    .line 311
    if-eqz v6, :cond_11

    .line 313
    const/16 v14, 0x1a4

    .line 315
    invoke-virtual {v11, v14, v6}, Landroidx/constraintlayout/core/motion/utils/u;->c(ILjava/lang/String;)V

    .line 318
    :cond_11
    if-eqz v7, :cond_12

    .line 320
    const/16 v14, 0x1a5

    .line 322
    invoke-virtual {v11, v14, v7}, Landroidx/constraintlayout/core/motion/utils/u;->c(ILjava/lang/String;)V

    .line 325
    :cond_12
    if-eqz v0, :cond_13

    .line 327
    const/16 v14, 0x1a6

    .line 329
    invoke-virtual {v11, v14, v0}, Landroidx/constraintlayout/core/motion/utils/u;->c(ILjava/lang/String;)V

    .line 332
    :cond_13
    invoke-virtual {v3, v9}, Landroidx/constraintlayout/core/parser/c;->getInt(I)I

    .line 335
    move-result v14

    .line 336
    const/16 v15, 0x64

    .line 338
    invoke-virtual {v11, v15, v14}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 341
    invoke-virtual {v1, v10, v11}, Landroidx/constraintlayout/core/state/t;->r(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 344
    const/16 v17, 0x1

    .line 346
    add-int/lit8 v9, v9, 0x1

    .line 348
    goto :goto_a

    .line 349
    :cond_14
    const/16 v17, 0x1

    .line 351
    add-int/lit8 v8, v8, 0x1

    .line 353
    goto :goto_9

    .line 354
    :cond_15
    return-void

    .line 55
    :array_0
    .array-data 4
        0x137
        0x138
        0x130
        0x131
        0x132
        0x134
        0x135
        0x136
        0x193
        0x1a7
        0x1a8
        0x1a9
    .end array-data

    .line 61
    :array_1
    .array-data 4
        0x0
        0x0
        0x1
        0x1
        0x1
        0x0
        0x0
        0x0
        0x0
        0x0
        0x2
        0x0
    .end array-data
.end method

.method public static g(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "KeyFrames"

    .line 3
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/parser/c;->n0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/h;

    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 9
    goto :goto_3

    .line 10
    :cond_0
    const-string v0, "KeyPositions"

    .line 12
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 15
    move-result-object v0

    .line 16
    const/4 v1, 0x0

    .line 17
    if-eqz v0, :cond_2

    .line 19
    move v2, v1

    .line 20
    :goto_0
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 23
    move-result v3

    .line 24
    if-ge v2, v3, :cond_2

    .line 26
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/parser/c;->U(I)Landroidx/constraintlayout/core/parser/e;

    .line 29
    move-result-object v3

    .line 30
    instance-of v4, v3, Landroidx/constraintlayout/core/parser/h;

    .line 32
    if-eqz v4, :cond_1

    .line 34
    check-cast v3, Landroidx/constraintlayout/core/parser/h;

    .line 36
    invoke-static {v3, p1}, Landroidx/constraintlayout/core/state/u;->h(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V

    .line 39
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 41
    goto :goto_0

    .line 42
    :cond_2
    const-string v0, "KeyAttributes"

    .line 44
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_4

    .line 50
    move v2, v1

    .line 51
    :goto_1
    invoke-virtual {v0}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 54
    move-result v3

    .line 55
    if-ge v2, v3, :cond_4

    .line 57
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/parser/c;->U(I)Landroidx/constraintlayout/core/parser/e;

    .line 60
    move-result-object v3

    .line 61
    instance-of v4, v3, Landroidx/constraintlayout/core/parser/h;

    .line 63
    if-eqz v4, :cond_3

    .line 65
    check-cast v3, Landroidx/constraintlayout/core/parser/h;

    .line 67
    invoke-static {v3, p1}, Landroidx/constraintlayout/core/state/u;->e(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V

    .line 70
    :cond_3
    add-int/lit8 v2, v2, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_4
    const-string v0, "KeyCycles"

    .line 75
    invoke-virtual {p0, v0}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 78
    move-result-object p0

    .line 79
    if-eqz p0, :cond_6

    .line 81
    :goto_2
    invoke-virtual {p0}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 84
    move-result v0

    .line 85
    if-ge v1, v0, :cond_6

    .line 87
    invoke-virtual {p0, v1}, Landroidx/constraintlayout/core/parser/c;->U(I)Landroidx/constraintlayout/core/parser/e;

    .line 90
    move-result-object v0

    .line 91
    instance-of v2, v0, Landroidx/constraintlayout/core/parser/h;

    .line 93
    if-eqz v2, :cond_5

    .line 95
    check-cast v0, Landroidx/constraintlayout/core/parser/h;

    .line 97
    invoke-static {v0, p1}, Landroidx/constraintlayout/core/state/u;->f(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V

    .line 100
    :cond_5
    add-int/lit8 v1, v1, 0x1

    .line 102
    goto :goto_2

    .line 103
    :cond_6
    :goto_3
    return-void
.end method

.method private static h(Landroidx/constraintlayout/core/parser/h;Landroidx/constraintlayout/core/state/t;)V
    .locals 21
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    new-instance v1, Landroidx/constraintlayout/core/motion/utils/u;

    .line 5
    invoke-direct {v1}, Landroidx/constraintlayout/core/motion/utils/u;-><init>()V

    .line 8
    const-string v2, "target"

    .line 10
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/parser/c;->a0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 13
    move-result-object v2

    .line 14
    const-string v3, "frames"

    .line 16
    invoke-virtual {v0, v3}, Landroidx/constraintlayout/core/parser/c;->a0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 19
    move-result-object v3

    .line 20
    const-string v4, "percentX"

    .line 22
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 25
    move-result-object v4

    .line 26
    const-string v5, "percentY"

    .line 28
    invoke-virtual {v0, v5}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 31
    move-result-object v5

    .line 32
    const-string v6, "percentWidth"

    .line 34
    invoke-virtual {v0, v6}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 37
    move-result-object v6

    .line 38
    const-string v7, "percentHeight"

    .line 40
    invoke-virtual {v0, v7}, Landroidx/constraintlayout/core/parser/c;->e0(Ljava/lang/String;)Landroidx/constraintlayout/core/parser/a;

    .line 43
    move-result-object v7

    .line 44
    const-string v8, "pathMotionArc"

    .line 46
    invoke-virtual {v0, v8}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object v8

    .line 50
    const-string v9, "transitionEasing"

    .line 52
    invoke-virtual {v0, v9}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 55
    move-result-object v9

    .line 56
    const-string v10, "curveFit"

    .line 58
    invoke-virtual {v0, v10}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 61
    move-result-object v10

    .line 62
    const-string v11, "type"

    .line 64
    invoke-virtual {v0, v11}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 67
    move-result-object v0

    .line 68
    const-string v11, "parentRelative"

    .line 70
    if-nez v0, :cond_0

    .line 72
    move-object v0, v11

    .line 73
    :cond_0
    if-eqz v4, :cond_1

    .line 75
    invoke-virtual {v3}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 78
    move-result v12

    .line 79
    invoke-virtual {v4}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 82
    move-result v13

    .line 83
    if-eq v12, v13, :cond_1

    .line 85
    goto/16 :goto_2

    .line 87
    :cond_1
    if-eqz v5, :cond_2

    .line 89
    invoke-virtual {v3}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 92
    move-result v12

    .line 93
    invoke-virtual {v5}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 96
    move-result v13

    .line 97
    if-eq v12, v13, :cond_2

    .line 99
    goto/16 :goto_2

    .line 101
    :cond_2
    const/4 v13, 0x0

    .line 102
    :goto_0
    invoke-virtual {v2}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 105
    move-result v14

    .line 106
    if-ge v13, v14, :cond_6

    .line 108
    invoke-virtual {v2, v13}, Landroidx/constraintlayout/core/parser/c;->q0(I)Ljava/lang/String;

    .line 111
    move-result-object v14

    .line 112
    const-string v15, "deltaRelative"

    .line 114
    const-string v12, "pathRelative"

    .line 116
    filled-new-array {v15, v12, v11}, [Ljava/lang/String;

    .line 119
    move-result-object v12

    .line 120
    invoke-static {v0, v12}, Landroidx/constraintlayout/core/state/u;->a(Ljava/lang/String;[Ljava/lang/String;)I

    .line 123
    move-result v12

    .line 124
    invoke-virtual {v1}, Landroidx/constraintlayout/core/motion/utils/u;->h()V

    .line 127
    const/16 v15, 0x1fe

    .line 129
    invoke-virtual {v1, v15, v12}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 132
    if-eqz v10, :cond_3

    .line 134
    const-string v12, "spline"

    .line 136
    const-string v15, "linear"

    .line 138
    filled-new-array {v12, v15}, [Ljava/lang/String;

    .line 141
    move-result-object v12

    .line 142
    const/16 v15, 0x1fc

    .line 144
    invoke-static {v1, v15, v10, v12}, Landroidx/constraintlayout/core/state/u;->b(Landroidx/constraintlayout/core/motion/utils/u;ILjava/lang/String;[Ljava/lang/String;)V

    .line 147
    :cond_3
    const/16 v12, 0x1f5

    .line 149
    invoke-virtual {v1, v12, v9}, Landroidx/constraintlayout/core/motion/utils/u;->e(ILjava/lang/String;)V

    .line 152
    if-eqz v8, :cond_4

    .line 154
    const-string v17, "startHorizontal"

    .line 156
    const-string v18, "flip"

    .line 158
    const-string v15, "none"

    .line 160
    const-string v16, "startVertical"

    .line 162
    const-string v19, "below"

    .line 164
    const-string v20, "above"

    .line 166
    filled-new-array/range {v15 .. v20}, [Ljava/lang/String;

    .line 169
    move-result-object v12

    .line 170
    const/16 v15, 0x1fd

    .line 172
    invoke-static {v1, v15, v8, v12}, Landroidx/constraintlayout/core/state/u;->b(Landroidx/constraintlayout/core/motion/utils/u;ILjava/lang/String;[Ljava/lang/String;)V

    .line 175
    :cond_4
    const/4 v12, 0x0

    .line 176
    :goto_1
    invoke-virtual {v3}, Landroidx/constraintlayout/core/parser/c;->size()I

    .line 179
    move-result v15

    .line 180
    if-ge v12, v15, :cond_5

    .line 182
    invoke-virtual {v3, v12}, Landroidx/constraintlayout/core/parser/c;->getInt(I)I

    .line 185
    move-result v15

    .line 186
    move-object/from16 v16, v0

    .line 188
    const/16 v0, 0x64

    .line 190
    invoke-virtual {v1, v0, v15}, Landroidx/constraintlayout/core/motion/utils/u;->b(II)V

    .line 193
    const/16 v0, 0x1fa

    .line 195
    invoke-static {v1, v0, v4, v12}, Landroidx/constraintlayout/core/state/u;->j(Landroidx/constraintlayout/core/motion/utils/u;ILandroidx/constraintlayout/core/parser/a;I)V

    .line 198
    const/16 v0, 0x1fb

    .line 200
    invoke-static {v1, v0, v5, v12}, Landroidx/constraintlayout/core/state/u;->j(Landroidx/constraintlayout/core/motion/utils/u;ILandroidx/constraintlayout/core/parser/a;I)V

    .line 203
    const/16 v0, 0x1f7

    .line 205
    invoke-static {v1, v0, v6, v12}, Landroidx/constraintlayout/core/state/u;->j(Landroidx/constraintlayout/core/motion/utils/u;ILandroidx/constraintlayout/core/parser/a;I)V

    .line 208
    const/16 v0, 0x1f8

    .line 210
    invoke-static {v1, v0, v7, v12}, Landroidx/constraintlayout/core/state/u;->j(Landroidx/constraintlayout/core/motion/utils/u;ILandroidx/constraintlayout/core/parser/a;I)V

    .line 213
    move-object/from16 v0, p1

    .line 215
    invoke-virtual {v0, v14, v1}, Landroidx/constraintlayout/core/state/t;->t(Ljava/lang/String;Landroidx/constraintlayout/core/motion/utils/u;)V

    .line 218
    add-int/lit8 v12, v12, 0x1

    .line 220
    move-object/from16 v0, v16

    .line 222
    goto :goto_1

    .line 223
    :cond_5
    move-object/from16 v16, v0

    .line 225
    move-object/from16 v0, p1

    .line 227
    add-int/lit8 v13, v13, 0x1

    .line 229
    move-object/from16 v0, v16

    .line 231
    goto/16 :goto_0

    .line 233
    :cond_6
    :goto_2
    return-void
.end method

.method private static i(Landroidx/constraintlayout/core/parser/c;Landroidx/constraintlayout/core/state/t;)V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    const-string v1, "anchor"

    .line 5
    invoke-virtual {v0, v1}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    const-string v2, "side"

    .line 11
    invoke-virtual {v0, v2}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    move-result-object v2

    .line 15
    sget-object v3, Landroidx/constraintlayout/core/state/t$b;->B:[Ljava/lang/String;

    .line 17
    invoke-static {v2, v3}, Landroidx/constraintlayout/core/state/u;->a(Ljava/lang/String;[Ljava/lang/String;)I

    .line 20
    move-result v2

    .line 21
    const-string v3, "direction"

    .line 23
    invoke-virtual {v0, v3}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 26
    move-result-object v3

    .line 27
    sget-object v4, Landroidx/constraintlayout/core/state/t$b;->L:[Ljava/lang/String;

    .line 29
    invoke-static {v3, v4}, Landroidx/constraintlayout/core/state/u;->a(Ljava/lang/String;[Ljava/lang/String;)I

    .line 32
    move-result v3

    .line 33
    const-string v4, "scale"

    .line 35
    invoke-virtual {v0, v4}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 38
    move-result v4

    .line 39
    const-string v5, "threshold"

    .line 41
    invoke-virtual {v0, v5}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 44
    move-result v5

    .line 45
    const-string v6, "maxVelocity"

    .line 47
    invoke-virtual {v0, v6}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 50
    move-result v6

    .line 51
    const-string v7, "maxAccel"

    .line 53
    invoke-virtual {v0, v7}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 56
    move-result v7

    .line 57
    const-string v8, "limitBounds"

    .line 59
    invoke-virtual {v0, v8}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 62
    move-result-object v8

    .line 63
    const-string v9, "mode"

    .line 65
    invoke-virtual {v0, v9}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 68
    move-result-object v9

    .line 69
    sget-object v10, Landroidx/constraintlayout/core/state/t$b;->O:[Ljava/lang/String;

    .line 71
    invoke-static {v9, v10}, Landroidx/constraintlayout/core/state/u;->a(Ljava/lang/String;[Ljava/lang/String;)I

    .line 74
    move-result v9

    .line 75
    const-string v10, "touchUp"

    .line 77
    invoke-virtual {v0, v10}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 80
    move-result-object v10

    .line 81
    sget-object v11, Landroidx/constraintlayout/core/state/t$b;->X:[Ljava/lang/String;

    .line 83
    invoke-static {v10, v11}, Landroidx/constraintlayout/core/state/u;->a(Ljava/lang/String;[Ljava/lang/String;)I

    .line 86
    move-result v10

    .line 87
    const-string v11, "springMass"

    .line 89
    invoke-virtual {v0, v11}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 92
    move-result v11

    .line 93
    const-string v12, "springStiffness"

    .line 95
    invoke-virtual {v0, v12}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 98
    move-result v12

    .line 99
    const-string v13, "springDamping"

    .line 101
    invoke-virtual {v0, v13}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 104
    move-result v13

    .line 105
    const-string v14, "stopThreshold"

    .line 107
    invoke-virtual {v0, v14}, Landroidx/constraintlayout/core/parser/c;->i0(Ljava/lang/String;)F

    .line 110
    move-result v14

    .line 111
    const-string v15, "springBoundary"

    .line 113
    invoke-virtual {v0, v15}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 116
    move-result-object v15

    .line 117
    move/from16 v16, v14

    .line 119
    sget-object v14, Landroidx/constraintlayout/core/state/t$b;->c0:[Ljava/lang/String;

    .line 121
    invoke-static {v15, v14}, Landroidx/constraintlayout/core/state/u;->a(Ljava/lang/String;[Ljava/lang/String;)I

    .line 124
    move-result v14

    .line 125
    const-string v15, "around"

    .line 127
    invoke-virtual {v0, v15}, Landroidx/constraintlayout/core/parser/c;->u0(Ljava/lang/String;)Ljava/lang/String;

    .line 130
    move-result-object v0

    .line 131
    invoke-virtual/range {p1 .. p1}, Landroidx/constraintlayout/core/state/t;->y()Landroidx/constraintlayout/core/state/t$b;

    .line 134
    move-result-object v15

    .line 135
    iput-object v1, v15, Landroidx/constraintlayout/core/state/t$b;->a:Ljava/lang/String;

    .line 137
    invoke-virtual {v15, v2}, Landroidx/constraintlayout/core/state/t$b;->j(I)V

    .line 140
    invoke-virtual {v15, v3}, Landroidx/constraintlayout/core/state/t$b;->l(I)V

    .line 143
    invoke-virtual {v15, v4}, Landroidx/constraintlayout/core/state/t$b;->m(F)V

    .line 146
    invoke-virtual {v15, v5}, Landroidx/constraintlayout/core/state/t$b;->n(F)V

    .line 149
    invoke-virtual {v15, v6}, Landroidx/constraintlayout/core/state/t$b;->q(F)V

    .line 152
    invoke-virtual {v15, v7}, Landroidx/constraintlayout/core/state/t$b;->p(F)V

    .line 155
    iput-object v8, v15, Landroidx/constraintlayout/core/state/t$b;->e:Ljava/lang/String;

    .line 157
    invoke-virtual {v15, v9}, Landroidx/constraintlayout/core/state/t$b;->k(I)V

    .line 160
    invoke-virtual {v15, v10}, Landroidx/constraintlayout/core/state/t$b;->r(I)V

    .line 163
    invoke-virtual {v15, v11}, Landroidx/constraintlayout/core/state/t$b;->v(F)V

    .line 166
    invoke-virtual {v15, v12}, Landroidx/constraintlayout/core/state/t$b;->w(F)V

    .line 169
    invoke-virtual {v15, v13}, Landroidx/constraintlayout/core/state/t$b;->u(F)V

    .line 172
    move/from16 v1, v16

    .line 174
    invoke-virtual {v15, v1}, Landroidx/constraintlayout/core/state/t$b;->x(F)V

    .line 177
    invoke-virtual {v15, v14}, Landroidx/constraintlayout/core/state/t$b;->t(I)V

    .line 180
    invoke-virtual {v15, v0}, Landroidx/constraintlayout/core/state/t$b;->s(Ljava/lang/String;)V

    .line 183
    return-void
.end method

.method private static j(Landroidx/constraintlayout/core/motion/utils/u;ILandroidx/constraintlayout/core/parser/a;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/constraintlayout/core/parser/CLParsingException;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-virtual {p2, p3}, Landroidx/constraintlayout/core/parser/c;->getFloat(I)F

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/core/motion/utils/u;->a(IF)V

    .line 10
    :cond_0
    return-void
.end method
