.class Lnet/time4j/n$b;
.super Lnet/time4j/engine/e;
.source "DayPeriod.java"

# interfaces
.implements Lnet/time4j/format/v;
.implements Lnet/time4j/engine/a0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lnet/time4j/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lnet/time4j/engine/e<",
        "Ljava/lang/String;",
        ">;",
        "Lnet/time4j/format/v<",
        "Ljava/lang/String;",
        ">;",
        "Lnet/time4j/engine/a0<",
        "Lnet/time4j/engine/r<",
        "*>;",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = 0x4d9395be98365580L


# instance fields
.field private final transient a:Z

.field private final transient b:Lnet/time4j/n;


# direct methods
.method constructor <init>(ZLjava/util/Locale;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p2, p3}, Lnet/time4j/n;->u(Ljava/util/Locale;Ljava/lang/String;)Lnet/time4j/n;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lnet/time4j/n$b;-><init>(ZLnet/time4j/n;)V

    return-void
.end method

.method constructor <init>(ZLnet/time4j/n;)V
    .locals 1

    .prologue
    if-eqz p1, :cond_0

    .line 2
    const-string v0, "FIXED_DAY_PERIOD"

    goto :goto_0

    :cond_0
    const-string v0, "APPROXIMATE_DAY_PERIOD"

    :goto_0
    invoke-direct {p0, v0}, Lnet/time4j/engine/e;-><init>(Ljava/lang/String;)V

    .line 3
    iput-boolean p1, p0, Lnet/time4j/n$b;->a:Z

    .line 4
    iput-object p2, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    return-void
.end method

.method private L(CC)Z
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x7a

    .line 3
    const/16 v1, 0x61

    .line 5
    if-lt p1, v1, :cond_0

    .line 7
    if-gt p1, v0, :cond_0

    .line 9
    add-int/lit8 p1, p1, -0x20

    .line 11
    int-to-char p1, p1

    .line 12
    :cond_0
    if-lt p2, v1, :cond_1

    .line 14
    if-gt p2, v0, :cond_1

    .line 16
    add-int/lit8 p2, p2, -0x20

    .line 18
    int-to-char p2, p2

    .line 19
    :cond_1
    const/16 v0, 0x41

    .line 21
    if-lt p1, v0, :cond_3

    .line 23
    const/16 v0, 0x5a

    .line 25
    if-gt p1, v0, :cond_3

    .line 27
    if-ne p1, p2, :cond_2

    .line 29
    const/4 p1, 0x1

    .line 30
    return p1

    .line 31
    :cond_2
    const/4 p1, 0x0

    .line 32
    return p1

    .line 33
    :cond_3
    invoke-virtual {p0}, Lnet/time4j/n$b;->Z()Ljava/util/Locale;

    .line 36
    move-result-object v0

    .line 37
    invoke-static {p1}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 40
    move-result-object p1

    .line 41
    invoke-virtual {p1, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    invoke-static {p2}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    .line 48
    move-result-object p2

    .line 49
    invoke-virtual {p2, v0}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 52
    move-result-object p2

    .line 53
    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 56
    move-result p1

    .line 57
    return p1
.end method

.method private k0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;Lnet/time4j/format/m;)Ljava/lang/String;
    .locals 25

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object/from16 v2, p3

    .line 7
    move-object/from16 v3, p4

    .line 9
    new-instance v4, Ljava/util/ArrayList;

    .line 11
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 14
    iget-boolean v5, v0, Lnet/time4j/n$b;->a:Z

    .line 16
    const-string v6, "pm"

    .line 18
    const-string v7, "am"

    .line 20
    const-string v8, "noon"

    .line 22
    const-string v9, "midnight"

    .line 24
    if-eqz v5, :cond_0

    .line 26
    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 29
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 35
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    new-instance v5, Ljava/util/LinkedHashSet;

    .line 41
    iget-object v10, v0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 43
    invoke-static {v10}, Lnet/time4j/n;->d(Lnet/time4j/n;)Ljava/util/SortedMap;

    .line 46
    move-result-object v10

    .line 47
    invoke-interface {v10}, Ljava/util/SortedMap;->values()Ljava/util/Collection;

    .line 50
    move-result-object v10

    .line 51
    invoke-direct {v5, v10}, Ljava/util/LinkedHashSet;-><init>(Ljava/util/Collection;)V

    .line 54
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 57
    iget-object v5, v0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 59
    invoke-static {v5}, Lnet/time4j/n;->c(Lnet/time4j/n;)Z

    .line 62
    move-result v5

    .line 63
    if-eqz v5, :cond_1

    .line 65
    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 68
    invoke-virtual {v4, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 71
    :cond_1
    :goto_0
    iget-object v5, v0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 73
    invoke-static {v5}, Lnet/time4j/n;->c(Lnet/time4j/n;)Z

    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_2

    .line 79
    invoke-virtual {v0}, Lnet/time4j/n$b;->Z()Ljava/util/Locale;

    .line 82
    move-result-object v5

    .line 83
    invoke-virtual {v0}, Lnet/time4j/n$b;->N()Ljava/lang/String;

    .line 86
    move-result-object v11

    .line 87
    invoke-static {v5, v11}, Lnet/time4j/n;->f(Ljava/util/Locale;Ljava/lang/String;)Ljava/util/Map;

    .line 90
    move-result-object v5

    .line 91
    goto :goto_1

    .line 92
    :cond_2
    const/4 v5, 0x0

    .line 93
    :goto_1
    sget-object v11, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 95
    sget-object v12, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 97
    invoke-interface {v2, v11, v12}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    move-result-object v11

    .line 101
    check-cast v11, Lnet/time4j/format/x;

    .line 103
    sget-object v12, Lnet/time4j/format/a;->i:Lnet/time4j/engine/c;

    .line 105
    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 107
    invoke-interface {v2, v12, v13}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 110
    move-result-object v12

    .line 111
    check-cast v12, Ljava/lang/Boolean;

    .line 113
    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    .line 116
    move-result v12

    .line 117
    sget-object v13, Lnet/time4j/format/a;->j:Lnet/time4j/engine/c;

    .line 119
    sget-object v14, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 121
    invoke-interface {v2, v13, v14}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    move-result-object v2

    .line 125
    check-cast v2, Ljava/lang/Boolean;

    .line 127
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 130
    move-result v2

    .line 131
    invoke-virtual {v1}, Ljava/text/ParsePosition;->getIndex()I

    .line 134
    move-result v13

    .line 135
    invoke-interface/range {p1 .. p1}, Ljava/lang/CharSequence;->length()I

    .line 138
    move-result v14

    .line 139
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 142
    move-result v15

    .line 143
    const/16 v16, 0x0

    .line 145
    move/from16 p3, v2

    .line 147
    move/from16 v17, v12

    .line 149
    move/from16 v2, v16

    .line 151
    move v12, v2

    .line 152
    const/4 v10, 0x0

    .line 153
    :goto_2
    if-ge v12, v15, :cond_15

    .line 155
    invoke-virtual {v4, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 158
    move-result-object v18

    .line 159
    add-int/lit8 v12, v12, 0x1

    .line 161
    move-object/from16 v19, v4

    .line 163
    move-object/from16 v4, v18

    .line 165
    check-cast v4, Ljava/lang/String;

    .line 167
    move/from16 v18, v12

    .line 169
    iget-object v12, v0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 171
    invoke-static {v12}, Lnet/time4j/n;->c(Lnet/time4j/n;)Z

    .line 174
    move-result v12

    .line 175
    if-eqz v12, :cond_7

    .line 177
    iget-boolean v12, v0, Lnet/time4j/n$b;->a:Z

    .line 179
    if-eqz v12, :cond_4

    .line 181
    invoke-static {v5, v11, v3, v4}, Lnet/time4j/n;->g(Ljava/util/Map;Lnet/time4j/format/x;Lnet/time4j/format/m;Ljava/lang/String;)Ljava/lang/String;

    .line 184
    move-result-object v12

    .line 185
    invoke-interface {v5, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 188
    move-result v20

    .line 189
    if-nez v20, :cond_5

    .line 191
    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 194
    move-result v20

    .line 195
    if-eqz v20, :cond_3

    .line 197
    invoke-static {v5, v11, v3, v7}, Lnet/time4j/n;->g(Ljava/util/Map;Lnet/time4j/format/x;Lnet/time4j/format/m;Ljava/lang/String;)Ljava/lang/String;

    .line 200
    move-result-object v12

    .line 201
    goto :goto_3

    .line 202
    :cond_3
    invoke-virtual {v4, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 205
    move-result v20

    .line 206
    if-eqz v20, :cond_5

    .line 208
    invoke-static {v5, v11, v3, v6}, Lnet/time4j/n;->g(Ljava/util/Map;Lnet/time4j/format/x;Lnet/time4j/format/m;Ljava/lang/String;)Ljava/lang/String;

    .line 211
    move-result-object v12

    .line 212
    goto :goto_3

    .line 213
    :cond_4
    invoke-static {v5, v11, v3, v4}, Lnet/time4j/n;->g(Ljava/util/Map;Lnet/time4j/format/x;Lnet/time4j/format/m;Ljava/lang/String;)Ljava/lang/String;

    .line 216
    move-result-object v12

    .line 217
    :cond_5
    :goto_3
    invoke-interface {v5, v12}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 220
    move-result v20

    .line 221
    if-eqz v20, :cond_6

    .line 223
    invoke-interface {v5, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    move-result-object v12

    .line 227
    check-cast v12, Ljava/lang/String;

    .line 229
    goto :goto_4

    .line 230
    :cond_6
    const/4 v12, 0x0

    .line 231
    goto :goto_4

    .line 232
    :cond_7
    move-object v12, v4

    .line 233
    :goto_4
    if-eqz v12, :cond_13

    .line 235
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 238
    move-result v3

    .line 239
    move-object/from16 v20, v5

    .line 241
    move/from16 v22, v13

    .line 243
    move/from16 v5, v16

    .line 245
    const/16 v21, 0x1

    .line 247
    :goto_5
    if-eqz v21, :cond_c

    .line 249
    if-ge v5, v3, :cond_c

    .line 251
    move-object/from16 v23, v6

    .line 253
    add-int v6, v13, v5

    .line 255
    if-lt v6, v14, :cond_8

    .line 257
    move-object/from16 v24, v7

    .line 259
    move/from16 v21, v16

    .line 261
    goto :goto_7

    .line 262
    :cond_8
    move-object/from16 v24, v7

    .line 264
    move-object/from16 v7, p1

    .line 266
    invoke-interface {v7, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 269
    move-result v6

    .line 270
    invoke-virtual {v12, v5}, Ljava/lang/String;->charAt(I)C

    .line 273
    move-result v7

    .line 274
    if-eqz v17, :cond_9

    .line 276
    invoke-direct {v0, v6, v7}, Lnet/time4j/n$b;->L(CC)Z

    .line 279
    move-result v6

    .line 280
    goto :goto_6

    .line 281
    :cond_9
    if-ne v6, v7, :cond_a

    .line 283
    const/4 v6, 0x1

    .line 284
    goto :goto_6

    .line 285
    :cond_a
    move/from16 v6, v16

    .line 287
    :goto_6
    if-eqz v6, :cond_b

    .line 289
    add-int/lit8 v22, v22, 0x1

    .line 291
    :cond_b
    move/from16 v21, v6

    .line 293
    :goto_7
    add-int/lit8 v5, v5, 0x1

    .line 295
    move-object/from16 v6, v23

    .line 297
    move-object/from16 v7, v24

    .line 299
    goto :goto_5

    .line 300
    :cond_c
    move-object/from16 v23, v6

    .line 302
    move-object/from16 v24, v7

    .line 304
    const-string v5, "|"

    .line 306
    if-nez p3, :cond_10

    .line 308
    const/4 v6, 0x1

    .line 309
    if-ne v3, v6, :cond_d

    .line 311
    goto :goto_a

    .line 312
    :cond_d
    if-eqz v21, :cond_14

    .line 314
    if-nez v10, :cond_e

    .line 316
    :goto_8
    move v2, v3

    .line 317
    move-object v10, v4

    .line 318
    goto :goto_b

    .line 319
    :cond_e
    iget-boolean v2, v0, Lnet/time4j/n$b;->a:Z

    .line 321
    if-eqz v2, :cond_f

    .line 323
    move v2, v3

    .line 324
    :goto_9
    const/4 v10, 0x0

    .line 325
    goto :goto_b

    .line 326
    :cond_f
    invoke-static {v10, v5, v4}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 329
    move-result-object v10

    .line 330
    move v2, v3

    .line 331
    goto :goto_b

    .line 332
    :cond_10
    :goto_a
    sub-int v3, v22, v13

    .line 334
    if-ge v2, v3, :cond_11

    .line 336
    goto :goto_8

    .line 337
    :cond_11
    if-eqz v10, :cond_14

    .line 339
    if-ne v2, v3, :cond_14

    .line 341
    iget-boolean v3, v0, Lnet/time4j/n$b;->a:Z

    .line 343
    if-eqz v3, :cond_12

    .line 345
    goto :goto_9

    .line 346
    :cond_12
    invoke-static {v10, v5, v4}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 349
    move-result-object v10

    .line 350
    goto :goto_b

    .line 351
    :cond_13
    move-object/from16 v20, v5

    .line 353
    move-object/from16 v23, v6

    .line 355
    move-object/from16 v24, v7

    .line 357
    :cond_14
    :goto_b
    move-object/from16 v3, p4

    .line 359
    move/from16 v12, v18

    .line 361
    move-object/from16 v4, v19

    .line 363
    move-object/from16 v5, v20

    .line 365
    move-object/from16 v6, v23

    .line 367
    move-object/from16 v7, v24

    .line 369
    goto/16 :goto_2

    .line 371
    :cond_15
    if-nez v10, :cond_16

    .line 373
    invoke-virtual {v1, v13}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 376
    return-object v10

    .line 377
    :cond_16
    add-int/2addr v13, v2

    .line 378
    invoke-virtual {v1, v13}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 381
    return-object v10
.end method

.method private readObject(Ljava/io/ObjectInputStream;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/io/InvalidObjectException;

    .line 3
    const-string v0, "Serialization proxy required."

    .line 5
    invoke-direct {p1, v0}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method private writeReplace()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/SPX;

    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-direct {v0, p0, v1}, Lnet/time4j/SPX;-><init>(Ljava/lang/Object;I)V

    .line 7
    return-object v0
.end method


# virtual methods
.method protected A(Lnet/time4j/engine/e;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/e<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/n$b;

    .line 3
    iget-object v0, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 5
    iget-object p1, p1, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 7
    invoke-virtual {v0, p1}, Lnet/time4j/n;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public J0(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lnet/time4j/engine/ChronoException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->g:Lnet/time4j/engine/c;

    .line 3
    sget-object v1, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 5
    invoke-interface {p3, v0, v1}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lnet/time4j/format/x;

    .line 11
    sget-object v1, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 13
    sget-object v2, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 15
    invoke-interface {p3, v1, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    move-result-object p3

    .line 19
    check-cast p3, Lnet/time4j/format/m;

    .line 21
    iget-boolean v1, p0, Lnet/time4j/n$b;->a:Z

    .line 23
    if-eqz v1, :cond_0

    .line 25
    iget-object v1, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 27
    invoke-virtual {v1, v0, p3}, Lnet/time4j/n;->n(Lnet/time4j/format/x;Lnet/time4j/format/m;)Lnet/time4j/engine/t;

    .line 30
    move-result-object p3

    .line 31
    check-cast p3, Lnet/time4j/n$d;

    .line 33
    invoke-virtual {p3, p1}, Lnet/time4j/n$d;->a(Lnet/time4j/engine/p;)Ljava/lang/String;

    .line 36
    move-result-object p1

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-object v1, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 40
    invoke-virtual {v1, v0, p3}, Lnet/time4j/n;->k(Lnet/time4j/format/x;Lnet/time4j/format/m;)Lnet/time4j/engine/t;

    .line 43
    move-result-object p3

    .line 44
    check-cast p3, Lnet/time4j/n$d;

    .line 46
    invoke-virtual {p3, p1}, Lnet/time4j/n$d;->a(Lnet/time4j/engine/p;)Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    :goto_0
    invoke-interface {p2, p1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 53
    return-void
.end method

.method N()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 3
    invoke-static {v0}, Lnet/time4j/n;->i(Lnet/time4j/n;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public P(Lnet/time4j/engine/r;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;)",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public Q(Lnet/time4j/engine/r;)Lnet/time4j/engine/q;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;)",
            "Lnet/time4j/engine/q<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method R()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 3
    invoke-static {v0}, Lnet/time4j/n;->d(Lnet/time4j/n;)Ljava/util/SortedMap;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public V()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/n$b;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "pm"

    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 10
    invoke-static {v0}, Lnet/time4j/n;->d(Lnet/time4j/n;)Ljava/util/SortedMap;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/SortedMap;->lastKey()Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lnet/time4j/m0;

    .line 20
    iget-object v1, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 22
    invoke-static {v1}, Lnet/time4j/n;->d(Lnet/time4j/n;)Ljava/util/SortedMap;

    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/String;

    .line 32
    return-object v0
.end method

.method public W()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/n$b;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const-string v0, "am"

    .line 7
    return-object v0

    .line 8
    :cond_0
    iget-object v0, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 10
    invoke-static {v0}, Lnet/time4j/n;->d(Lnet/time4j/n;)Ljava/util/SortedMap;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/SortedMap;->firstKey()Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Lnet/time4j/m0;

    .line 20
    iget-object v1, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 22
    invoke-static {v1}, Lnet/time4j/n;->d(Lnet/time4j/n;)Ljava/util/SortedMap;

    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object v0

    .line 30
    check-cast v0, Ljava/lang/String;

    .line 32
    return-object v0
.end method

.method public bridge synthetic Y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/n$b;->W()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method Z()Ljava/util/Locale;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 3
    invoke-static {v0}, Lnet/time4j/n;->h(Lnet/time4j/n;)Ljava/util/Locale;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public Z0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public bridge synthetic a(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/r;

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1
.end method

.method public a0(Lnet/time4j/engine/r;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/n$b;->V()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public b0(Lnet/time4j/engine/r;)Ljava/lang/String;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/n$b;->W()Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c0(Lnet/time4j/engine/r;)Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;)",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/m0;->s:Lnet/time4j/c1;

    .line 3
    invoke-virtual {p1, v0}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lnet/time4j/m0;

    .line 9
    iget-boolean v0, p0, Lnet/time4j/n$b;->a:Z

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-static {p1}, Lnet/time4j/n;->e(Lnet/time4j/m0;)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    return-object p1

    .line 18
    :cond_0
    iget-object v0, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 20
    invoke-static {v0}, Lnet/time4j/n;->c(Lnet/time4j/n;)Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_3

    .line 26
    invoke-virtual {p0}, Lnet/time4j/n$b;->Z()Ljava/util/Locale;

    .line 29
    move-result-object v0

    .line 30
    invoke-virtual {p0}, Lnet/time4j/n$b;->N()Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    invoke-static {v0, v1}, Lnet/time4j/n;->f(Ljava/util/Locale;Ljava/lang/String;)Ljava/util/Map;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {p1}, Lnet/time4j/m0;->Z0()Z

    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_1

    .line 44
    const-string v1, "midnight"

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/16 v1, 0xc

    .line 49
    invoke-static {v1}, Lnet/time4j/m0;->f1(I)Lnet/time4j/m0;

    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {p1, v1}, Lnet/time4j/m0;->a1(Lnet/time4j/m0;)Z

    .line 56
    move-result v1

    .line 57
    if-eqz v1, :cond_2

    .line 59
    const-string v1, "noon"

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v1, 0x0

    .line 63
    :goto_0
    if-eqz v1, :cond_3

    .line 65
    sget-object v2, Lnet/time4j/format/x;->ABBREVIATED:Lnet/time4j/format/x;

    .line 67
    sget-object v3, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 69
    invoke-static {v0, v2, v3, v1}, Lnet/time4j/n;->g(Ljava/util/Map;Lnet/time4j/format/x;Lnet/time4j/format/m;Ljava/lang/String;)Ljava/lang/String;

    .line 72
    move-result-object v2

    .line 73
    invoke-interface {v0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 76
    move-result v0

    .line 77
    if-eqz v0, :cond_3

    .line 79
    return-object v1

    .line 80
    :cond_3
    iget-object v0, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 82
    invoke-virtual {v0, p1}, Lnet/time4j/n;->q(Lnet/time4j/m0;)Lnet/time4j/m0;

    .line 85
    move-result-object p1

    .line 86
    iget-object v0, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 88
    invoke-static {v0}, Lnet/time4j/n;->d(Lnet/time4j/n;)Ljava/util/SortedMap;

    .line 91
    move-result-object v0

    .line 92
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object p1

    .line 96
    check-cast p1, Ljava/lang/String;

    .line 98
    return-object p1
.end method

.method d0()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/n$b;->a:Z

    .line 3
    return v0
.end method

.method public e0(Lnet/time4j/engine/r;Ljava/lang/String;)Z
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;",
            "Ljava/lang/String;",
            ")Z"
        }
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public bridge synthetic g(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/r;

    .line 3
    check-cast p2, Ljava/lang/String;

    .line 5
    const/4 p1, 0x0

    .line 6
    return p1
.end method

.method public g0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/String;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p2}, Ljava/text/ParsePosition;->getIndex()I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Lnet/time4j/format/a;->h:Lnet/time4j/engine/c;

    .line 7
    sget-object v2, Lnet/time4j/format/m;->FORMAT:Lnet/time4j/format/m;

    .line 9
    invoke-interface {p3, v1, v2}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object v1

    .line 13
    check-cast v1, Lnet/time4j/format/m;

    .line 15
    invoke-direct {p0, p1, p2, p3, v1}, Lnet/time4j/n$b;->k0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;Lnet/time4j/format/m;)Ljava/lang/String;

    .line 18
    move-result-object v3

    .line 19
    if-nez v3, :cond_1

    .line 21
    sget-object v4, Lnet/time4j/format/a;->k:Lnet/time4j/engine/c;

    .line 23
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 25
    invoke-interface {p3, v4, v5}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Ljava/lang/Boolean;

    .line 31
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 34
    move-result v4

    .line 35
    if-eqz v4, :cond_1

    .line 37
    const/4 v3, -0x1

    .line 38
    invoke-virtual {p2, v3}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 41
    invoke-virtual {p2, v0}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 44
    if-ne v1, v2, :cond_0

    .line 46
    sget-object v2, Lnet/time4j/format/m;->STANDALONE:Lnet/time4j/format/m;

    .line 48
    :cond_0
    invoke-direct {p0, p1, p2, p3, v2}, Lnet/time4j/n$b;->k0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;Lnet/time4j/format/m;)Ljava/lang/String;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_1
    return-object v3
.end method

.method public getType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-class v0, Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public bridge synthetic h(Ljava/lang/Object;Ljava/lang/Object;Z)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/r;

    .line 3
    check-cast p2, Ljava/lang/String;

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/n$b;->l0(Lnet/time4j/engine/r;Ljava/lang/String;Z)Lnet/time4j/engine/r;

    .line 8
    const/4 p1, 0x0

    .line 9
    throw p1
.end method

.method public l()C
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/n$b;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/16 v0, 0x62

    .line 7
    return v0

    .line 8
    :cond_0
    const/16 v0, 0x42

    .line 10
    return v0
.end method

.method public l0(Lnet/time4j/engine/r;Ljava/lang/String;Z)Lnet/time4j/engine/r;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/r<",
            "*>;",
            "Ljava/lang/String;",
            "Z)",
            "Lnet/time4j/engine/r<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 3
    const-string p2, "Day period element cannot be set."

    .line 5
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method public bridge synthetic p(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/r;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/n$b;->c0(Lnet/time4j/engine/r;)Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;)Lnet/time4j/engine/q;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/r;

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1
.end method

.method public s0()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x20

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    invoke-virtual {p0}, Lnet/time4j/engine/e;->name()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const/16 v1, 0x40

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    iget-object v1, p0, Lnet/time4j/n$b;->b:Lnet/time4j/n;

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    return-object v0
.end method

.method public bridge synthetic u(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/r;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/n$b;->a0(Lnet/time4j/engine/r;)Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic v(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/engine/r;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/n$b;->b0(Lnet/time4j/engine/r;)Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method protected y(Lnet/time4j/engine/x;)Lnet/time4j/engine/a0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lnet/time4j/engine/r<",
            "TT;>;>(",
            "Lnet/time4j/engine/x<",
            "TT;>;)",
            "Lnet/time4j/engine/a0<",
            "TT;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/m0;->s:Lnet/time4j/c1;

    .line 3
    invoke-virtual {p1, v0}, Lnet/time4j/engine/x;->R(Lnet/time4j/engine/q;)Z

    .line 6
    move-result p1

    .line 7
    if-eqz p1, :cond_0

    .line 9
    return-object p0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return-object p1
.end method

.method public bridge synthetic y0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/n$b;->V()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public bridge synthetic z(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3}, Lnet/time4j/n$b;->g0(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Lnet/time4j/engine/d;)Ljava/lang/String;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method
