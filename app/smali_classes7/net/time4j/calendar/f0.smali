.class public final Lnet/time4j/calendar/f0;
.super Ljava/lang/Object;
.source "Nengo.java"

# interfaces
.implements Lnet/time4j/engine/j;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/f0$c;,
        Lnet/time4j/calendar/f0$e;,
        Lnet/time4j/calendar/f0$b;,
        Lnet/time4j/calendar/f0$d;
    }
.end annotation


# static fields
.field public static final A:Lnet/time4j/engine/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/c<",
            "Lnet/time4j/calendar/f0$d;",
            ">;"
        }
    .end annotation
.end field

.field private static final B:[Ljava/lang/String;

.field private static final C:[Lnet/time4j/calendar/f0;

.field private static final h:B = 0x1t

.field private static final i:B = 0x0t

.field private static final j:B = -0x1t

.field private static final k:Ljava/lang/String;

.field private static final l:[Lnet/time4j/calendar/f0;

.field private static final m:[Lnet/time4j/calendar/f0;

.field private static final n:Lnet/time4j/calendar/f0;

.field private static final o:Lnet/time4j/calendar/f0;

.field private static final p:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lnet/time4j/calendar/f0;",
            ">;"
        }
    .end annotation
.end field

.field private static final q:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lnet/time4j/calendar/f0;",
            ">;"
        }
    .end annotation
.end field

.field private static final r:Lnet/time4j/calendar/f0$e;

.field private static final s:Lnet/time4j/calendar/f0$e;

.field private static final serialVersionUID:J = 0x4f0da9c3afe86293L

.field private static final t:Lnet/time4j/calendar/f0$e;

.field public static final u:Lnet/time4j/calendar/f0;

.field public static final v:Lnet/time4j/calendar/f0;

.field public static final w:Lnet/time4j/calendar/f0;

.field public static final x:Lnet/time4j/calendar/f0;

.field public static final y:Lnet/time4j/calendar/f0;

.field public static final z:Lnet/time4j/calendar/f0;


# instance fields
.field private final transient a:I

.field private final transient b:J

.field private final transient c:Ljava/lang/String;

.field private final court:B

.field private final transient d:Ljava/lang/String;

.field private final transient e:Ljava/lang/String;

.field private final transient f:Ljava/lang/String;

.field private final transient g:Ljava/lang/String;

.field private final index:I


# direct methods
.method static constructor <clinit>()V
    .locals 28

    .prologue
    const-string v0, "net.time4j.calendar.japanese.supplemental.era"

    sput-object v0, Lnet/time4j/calendar/f0;->k:Ljava/lang/String;

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    const/16 v1, 0x100

    .line 5
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    new-instance v1, Ljava/util/ArrayList;

    .line 10
    const/16 v2, 0x10

    .line 12
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 15
    new-instance v2, Ljava/util/HashMap;

    .line 17
    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 20
    new-instance v3, Ljava/util/HashMap;

    .line 22
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 25
    new-instance v4, Lnet/time4j/calendar/f0$e;

    .line 27
    const/4 v5, 0x0

    .line 28
    invoke-direct {v4, v5}, Lnet/time4j/calendar/f0$e;-><init>(Lnet/time4j/calendar/f0$a;)V

    .line 31
    new-instance v6, Lnet/time4j/calendar/f0$e;

    .line 33
    invoke-direct {v6, v5}, Lnet/time4j/calendar/f0$e;-><init>(Lnet/time4j/calendar/f0$a;)V

    .line 36
    new-instance v7, Lnet/time4j/calendar/f0$e;

    .line 38
    invoke-direct {v7, v5}, Lnet/time4j/calendar/f0$e;-><init>(Lnet/time4j/calendar/f0$a;)V

    .line 41
    invoke-static {}, Lnet/time4j/base/d;->c()Lnet/time4j/base/d;

    .line 44
    move-result-object v8

    .line 45
    const-string v9, "calendar"

    .line 47
    const-class v10, Lnet/time4j/calendar/f0;

    .line 49
    const-string v11, "data/nengo.data"

    .line 51
    invoke-virtual {v8, v9, v10, v11}, Lnet/time4j/base/d;->f(Ljava/lang/String;Ljava/lang/Class;Ljava/lang/String;)Ljava/net/URI;

    .line 54
    move-result-object v8

    .line 55
    invoke-static {}, Lnet/time4j/base/d;->c()Lnet/time4j/base/d;

    .line 58
    move-result-object v9

    .line 59
    const/4 v12, 0x1

    .line 60
    invoke-virtual {v9, v8, v12}, Lnet/time4j/base/d;->e(Ljava/net/URI;Z)Ljava/io/InputStream;

    .line 63
    move-result-object v8

    .line 64
    if-nez v8, :cond_0

    .line 66
    :try_start_0
    invoke-static {}, Lnet/time4j/base/d;->c()Lnet/time4j/base/d;

    .line 69
    move-result-object v8

    .line 70
    invoke-virtual {v8, v10, v11, v12}, Lnet/time4j/base/d;->d(Ljava/lang/Class;Ljava/lang/String;Z)Ljava/io/InputStream;

    .line 73
    move-result-object v8
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_9

    .line 74
    goto :goto_0

    .line 75
    :catch_0
    move-object v8, v5

    .line 76
    move-object v11, v8

    .line 77
    :catch_1
    move-object v5, v6

    .line 78
    goto/16 :goto_9

    .line 80
    :cond_0
    :goto_0
    :try_start_1
    new-instance v10, Ljava/io/DataInputStream;

    .line 82
    invoke-direct {v10, v8}, Ljava/io/DataInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_8
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_9

    .line 85
    move-object v8, v5

    .line 86
    move-object v11, v8

    .line 87
    :goto_1
    :try_start_2
    invoke-virtual {v10}, Ljava/io/DataInputStream;->readShort()S

    .line 90
    move-result v14

    .line 91
    invoke-virtual {v10}, Ljava/io/DataInputStream;->readInt()I

    .line 94
    move-result v13

    .line 95
    invoke-virtual {v10}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    .line 98
    move-result-object v17

    .line 99
    invoke-virtual {v10}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    .line 102
    move-result-object v18

    .line 103
    invoke-virtual {v10}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    .line 106
    move-result-object v19

    .line 107
    invoke-virtual {v10}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    .line 110
    move-result-object v20

    .line 111
    invoke-virtual {v10}, Ljava/io/DataInputStream;->readByte()B

    .line 114
    move-result v15

    .line 115
    invoke-virtual {v10}, Ljava/io/DataInputStream;->readByte()B

    .line 118
    move-result v5

    .line 119
    new-instance v12, Ljava/util/ArrayList;

    .line 121
    invoke-direct {v12, v5}, Ljava/util/ArrayList;-><init>(I)V
    :try_end_2
    .catch Ljava/io/EOFException; {:try_start_2 .. :try_end_2} :catch_7
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_9

    .line 124
    const/4 v9, 0x0

    .line 125
    :goto_2
    if-ge v9, v5, :cond_1

    .line 127
    move/from16 v16, v5

    .line 129
    :try_start_3
    invoke-virtual {v10}, Ljava/io/DataInputStream;->readUTF()Ljava/lang/String;

    .line 132
    move-result-object v5

    .line 133
    invoke-virtual {v12, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catch Ljava/io/EOFException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_9

    .line 136
    add-int/lit8 v9, v9, 0x1

    .line 138
    move/from16 v5, v16

    .line 140
    goto :goto_2

    .line 141
    :cond_1
    const/4 v5, 0x0

    .line 142
    :try_start_4
    invoke-virtual {v12, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 145
    move-result-object v9

    .line 146
    move-object/from16 v21, v9

    .line 148
    check-cast v21, Ljava/lang/String;
    :try_end_4
    .catch Ljava/io/EOFException; {:try_start_4 .. :try_end_4} :catch_7
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_9

    .line 150
    const/4 v9, 0x1

    .line 151
    if-ne v15, v9, :cond_2

    .line 153
    :try_start_5
    new-instance v9, Lnet/time4j/calendar/f0;
    :try_end_5
    .catch Ljava/io/EOFException; {:try_start_5 .. :try_end_5} :catch_1
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_9

    .line 155
    move-object/from16 v27, v6

    .line 157
    int-to-long v5, v13

    .line 158
    :try_start_6
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 161
    move-result v23

    .line 162
    move-object v13, v9

    .line 163
    move/from16 v22, v15

    .line 165
    move-wide v15, v5

    .line 166
    invoke-direct/range {v13 .. v23}, Lnet/time4j/calendar/f0;-><init>(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BI)V

    .line 169
    invoke-virtual {v1, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_6
    .catch Ljava/io/EOFException; {:try_start_6 .. :try_end_6} :catch_2
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_9

    .line 172
    move-object v9, v13

    .line 173
    move-object/from16 v5, v17

    .line 175
    move-object/from16 v6, v18

    .line 177
    move-object/from16 v13, v19

    .line 179
    move-object/from16 v15, v20

    .line 181
    goto :goto_4

    .line 182
    :catch_2
    :goto_3
    move-object/from16 v5, v27

    .line 184
    goto/16 :goto_9

    .line 186
    :cond_2
    move-object/from16 v27, v6

    .line 188
    move/from16 v22, v15

    .line 190
    :try_start_7
    new-instance v5, Lnet/time4j/calendar/f0;

    .line 192
    move-object v9, v5

    .line 193
    int-to-long v5, v13

    .line 194
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 197
    move-result v23

    .line 198
    move-wide v15, v5

    .line 199
    move-object v13, v9

    .line 200
    invoke-direct/range {v13 .. v23}, Lnet/time4j/calendar/f0;-><init>(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BI)V

    .line 203
    move-object v9, v13

    .line 204
    move-object/from16 v5, v17

    .line 206
    move-object/from16 v6, v18

    .line 208
    move-object/from16 v13, v19

    .line 210
    move-object/from16 v15, v20

    .line 212
    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 215
    move-object/from16 v16, v8

    .line 217
    const/16 v8, 0x536

    .line 219
    if-ne v14, v8, :cond_3

    .line 221
    move-object v8, v9

    .line 222
    goto :goto_4

    .line 223
    :cond_3
    const/16 v8, 0x572

    .line 225
    if-ne v14, v8, :cond_4

    .line 227
    move-object v11, v9

    .line 228
    :cond_4
    move-object/from16 v8, v16

    .line 230
    :goto_4
    iget-byte v14, v9, Lnet/time4j/calendar/f0;->court:B
    :try_end_7
    .catch Ljava/io/EOFException; {:try_start_7 .. :try_end_7} :catch_6
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_9

    .line 232
    move-object/from16 v16, v8

    .line 234
    const/4 v8, 0x1

    .line 235
    if-ne v14, v8, :cond_6

    .line 237
    :try_start_8
    iget v8, v9, Lnet/time4j/calendar/f0;->a:I
    :try_end_8
    .catch Ljava/io/EOFException; {:try_start_8 .. :try_end_8} :catch_3
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_9

    .line 239
    const/16 v14, 0x536

    .line 241
    if-eq v8, v14, :cond_5

    .line 243
    goto :goto_5

    .line 244
    :cond_5
    move-object/from16 v5, v27

    .line 246
    goto :goto_8

    .line 247
    :catch_3
    move-object/from16 v8, v16

    .line 249
    goto :goto_3

    .line 250
    :cond_6
    :goto_5
    :try_start_9
    invoke-virtual {v2, v5, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 253
    invoke-virtual {v3, v6, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 256
    move-result-object v5

    .line 257
    if-nez v5, :cond_8

    .line 259
    invoke-virtual {v4, v13, v9}, Lnet/time4j/calendar/f0$e;->d(Ljava/lang/String;Lnet/time4j/calendar/f0;)V
    :try_end_9
    .catch Ljava/io/EOFException; {:try_start_9 .. :try_end_9} :catch_5
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_9

    .line 262
    move-object/from16 v5, v27

    .line 264
    :try_start_a
    invoke-virtual {v5, v15, v9}, Lnet/time4j/calendar/f0$e;->d(Ljava/lang/String;Lnet/time4j/calendar/f0;)V

    .line 267
    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    .line 270
    move-result v6

    .line 271
    const/4 v8, 0x0

    .line 272
    :goto_6
    if-ge v8, v6, :cond_7

    .line 274
    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 277
    move-result-object v13

    .line 278
    add-int/lit8 v8, v8, 0x1

    .line 280
    check-cast v13, Ljava/lang/String;

    .line 282
    invoke-virtual {v7, v13, v9}, Lnet/time4j/calendar/f0$e;->d(Ljava/lang/String;Lnet/time4j/calendar/f0;)V

    .line 285
    goto :goto_6

    .line 286
    :catch_4
    :goto_7
    move-object/from16 v8, v16

    .line 288
    goto :goto_9

    .line 289
    :cond_7
    :goto_8
    move-object v6, v5

    .line 290
    move-object/from16 v8, v16

    .line 292
    const/4 v5, 0x0

    .line 293
    const/4 v12, 0x1

    .line 294
    goto/16 :goto_1

    .line 296
    :catch_5
    move-object/from16 v5, v27

    .line 298
    goto :goto_7

    .line 299
    :cond_8
    move-object/from16 v5, v27

    .line 301
    new-instance v6, Ljava/lang/IllegalStateException;

    .line 303
    new-instance v8, Ljava/lang/StringBuilder;

    .line 305
    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    .line 308
    iget v10, v9, Lnet/time4j/calendar/f0;->a:I

    .line 310
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 313
    const-string v10, " "

    .line 315
    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 318
    iget-object v9, v9, Lnet/time4j/calendar/f0;->d:Ljava/lang/String;

    .line 320
    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 323
    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 326
    move-result-object v8

    .line 327
    invoke-direct {v6, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 330
    throw v6
    :try_end_a
    .catch Ljava/io/EOFException; {:try_start_a .. :try_end_a} :catch_4
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_9

    .line 331
    :catch_6
    move-object/from16 v16, v8

    .line 333
    goto/16 :goto_3

    .line 335
    :catch_7
    move-object v5, v6

    .line 336
    move-object/from16 v16, v8

    .line 338
    goto :goto_9

    .line 339
    :catch_8
    move-object v5, v6

    .line 340
    const/4 v8, 0x0

    .line 341
    const/4 v11, 0x0

    .line 342
    goto :goto_9

    .line 343
    :catch_9
    move-exception v0

    .line 344
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 346
    const-string v2, "Invalid nengo data."

    .line 348
    invoke-direct {v1, v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 351
    throw v1

    .line 352
    :goto_9
    const-string v6, "net.time4j.calendar.japanese.supplemental.era"

    .line 354
    invoke-static {v6}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 357
    move-result-object v6

    .line 358
    if-eqz v6, :cond_17

    .line 360
    const-string v9, ","

    .line 362
    invoke-virtual {v6, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 365
    move-result-object v9

    .line 366
    array-length v10, v9

    .line 367
    const/4 v12, 0x0

    .line 368
    const/4 v13, 0x0

    .line 369
    const/4 v14, 0x0

    .line 370
    const/4 v15, 0x0

    .line 371
    const/16 v17, 0x0

    .line 373
    const/16 v21, 0x0

    .line 375
    const/16 v24, 0x0

    .line 377
    :goto_a
    if-ge v12, v10, :cond_11

    .line 379
    move-object/from16 v27, v8

    .line 381
    aget-object v8, v9, v12

    .line 383
    move-object/from16 v16, v9

    .line 385
    const-string v9, "="

    .line 387
    invoke-virtual {v8, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 390
    move-result-object v8

    .line 391
    array-length v9, v8

    .line 392
    move-object/from16 v18, v8

    .line 394
    const/4 v8, 0x2

    .line 395
    if-ne v9, v8, :cond_10

    .line 397
    const/4 v9, 0x0

    .line 398
    aget-object v8, v18, v9

    .line 400
    const-string v9, "name"

    .line 402
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 405
    move-result v8

    .line 406
    if-eqz v8, :cond_9

    .line 408
    const/16 v25, 0x1

    .line 410
    aget-object v8, v18, v25

    .line 412
    const/4 v9, 0x0

    .line 413
    invoke-static {v8, v9}, Lnet/time4j/calendar/f0;->z(Ljava/lang/CharSequence;I)Ljava/lang/String;

    .line 416
    move-result-object v8

    .line 417
    move-object/from16 v21, v8

    .line 419
    goto/16 :goto_b

    .line 421
    :cond_9
    const/4 v9, 0x0

    .line 422
    const/16 v25, 0x1

    .line 424
    aget-object v8, v18, v9

    .line 426
    const-string v9, "kanji"

    .line 428
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 431
    move-result v8

    .line 432
    if-eqz v8, :cond_b

    .line 434
    aget-object v8, v18, v25

    .line 436
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 439
    move-result v9

    .line 440
    move-object/from16 v17, v8

    .line 442
    const/4 v8, 0x2

    .line 443
    if-ne v9, v8, :cond_a

    .line 445
    goto/16 :goto_b

    .line 447
    :cond_a
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 449
    const-string v1, "Japanese kanji must be of length 2."

    .line 451
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 454
    throw v0

    .line 455
    :cond_b
    const/16 v26, 0x0

    .line 457
    aget-object v8, v18, v26

    .line 459
    const-string v9, "chinese"

    .line 461
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 464
    move-result v8

    .line 465
    if-eqz v8, :cond_d

    .line 467
    const/16 v25, 0x1

    .line 469
    aget-object v8, v18, v25

    .line 471
    invoke-virtual {v8}, Ljava/lang/String;->length()I

    .line 474
    move-result v9

    .line 475
    move-object/from16 v18, v8

    .line 477
    const/4 v8, 0x2

    .line 478
    if-ne v9, v8, :cond_c

    .line 480
    move-object/from16 v24, v18

    .line 482
    goto :goto_b

    .line 483
    :cond_c
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 485
    const-string v1, "Chinese kanji must be of length 2."

    .line 487
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 490
    throw v0

    .line 491
    :cond_d
    const/4 v9, 0x0

    .line 492
    aget-object v8, v18, v9

    .line 494
    move/from16 v26, v9

    .line 496
    const-string v9, "korean"

    .line 498
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 501
    move-result v8

    .line 502
    if-eqz v8, :cond_e

    .line 504
    const/16 v25, 0x1

    .line 506
    aget-object v8, v18, v25

    .line 508
    move-object v14, v8

    .line 509
    goto :goto_b

    .line 510
    :cond_e
    const/16 v25, 0x1

    .line 512
    aget-object v8, v18, v26

    .line 514
    const-string v9, "russian"

    .line 516
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 519
    move-result v8

    .line 520
    if-eqz v8, :cond_f

    .line 522
    aget-object v8, v18, v25

    .line 524
    move/from16 v9, v26

    .line 526
    invoke-static {v8, v9}, Lnet/time4j/calendar/f0;->n(Ljava/lang/CharSequence;I)Ljava/lang/String;

    .line 529
    move-result-object v8

    .line 530
    move-object v15, v8

    .line 531
    goto :goto_b

    .line 532
    :cond_f
    move/from16 v9, v26

    .line 534
    aget-object v8, v18, v9

    .line 536
    const-string v9, "since"

    .line 538
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 541
    move-result v8

    .line 542
    if-eqz v8, :cond_10

    .line 544
    :try_start_b
    aget-object v8, v18, v25

    .line 546
    invoke-static {v8}, Lnet/time4j/format/expert/n;->i(Ljava/lang/CharSequence;)Lnet/time4j/l0;

    .line 549
    move-result-object v8
    :try_end_b
    .catch Ljava/text/ParseException; {:try_start_b .. :try_end_b} :catch_a

    .line 550
    move-object v13, v8

    .line 551
    :catch_a
    :cond_10
    :goto_b
    add-int/lit8 v12, v12, 0x1

    .line 553
    move-object/from16 v9, v16

    .line 555
    move-object/from16 v8, v27

    .line 557
    goto/16 :goto_a

    .line 559
    :cond_11
    move-object/from16 v27, v8

    .line 561
    if-eqz v21, :cond_16

    .line 563
    if-eqz v17, :cond_16

    .line 565
    if-eqz v13, :cond_16

    .line 567
    const/4 v8, 0x1

    .line 568
    invoke-static {v0, v8}, Landroidx/compose/runtime/l2;->a(Ljava/util/ArrayList;I)Ljava/lang/Object;

    .line 571
    move-result-object v6

    .line 572
    check-cast v6, Lnet/time4j/calendar/f0;

    .line 574
    invoke-virtual {v6}, Lnet/time4j/calendar/f0;->v()Lnet/time4j/l0;

    .line 577
    move-result-object v8

    .line 578
    invoke-virtual {v13, v8}, Lnet/time4j/engine/n;->Z(Lnet/time4j/engine/h;)Z

    .line 581
    move-result v8

    .line 582
    if-eqz v8, :cond_15

    .line 584
    if-nez v24, :cond_12

    .line 586
    move-object/from16 v18, v17

    .line 588
    goto :goto_c

    .line 589
    :cond_12
    move-object/from16 v18, v24

    .line 591
    :goto_c
    if-nez v14, :cond_13

    .line 593
    move-object/from16 v19, v21

    .line 595
    goto :goto_d

    .line 596
    :cond_13
    move-object/from16 v19, v14

    .line 598
    :goto_d
    if-nez v15, :cond_14

    .line 600
    move-object/from16 v20, v21

    .line 602
    :goto_e
    move-object/from16 v24, v13

    .line 604
    goto :goto_f

    .line 605
    :cond_14
    move-object/from16 v20, v15

    .line 607
    goto :goto_e

    .line 608
    :goto_f
    new-instance v13, Lnet/time4j/calendar/f0;

    .line 610
    invoke-virtual/range {v24 .. v24}, Lnet/time4j/l0;->l()I

    .line 613
    move-result v14

    .line 614
    invoke-virtual/range {v24 .. v24}, Lnet/time4j/engine/n;->d()J

    .line 617
    move-result-wide v15

    .line 618
    const/16 v22, 0x0

    .line 620
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 623
    move-result v23

    .line 624
    invoke-direct/range {v13 .. v23}, Lnet/time4j/calendar/f0;-><init>(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BI)V

    .line 627
    move-object/from16 v8, v17

    .line 629
    move-object/from16 v9, v18

    .line 631
    move-object/from16 v14, v19

    .line 633
    move-object/from16 v15, v20

    .line 635
    move-object/from16 v6, v21

    .line 637
    invoke-virtual {v0, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 640
    invoke-virtual {v2, v8, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 643
    invoke-virtual {v3, v9, v13}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 646
    invoke-virtual {v4, v14, v13}, Lnet/time4j/calendar/f0$e;->d(Ljava/lang/String;Lnet/time4j/calendar/f0;)V

    .line 649
    invoke-virtual {v5, v15, v13}, Lnet/time4j/calendar/f0$e;->d(Ljava/lang/String;Lnet/time4j/calendar/f0;)V

    .line 652
    invoke-virtual {v7, v6, v13}, Lnet/time4j/calendar/f0$e;->d(Ljava/lang/String;Lnet/time4j/calendar/f0;)V

    .line 655
    goto :goto_10

    .line 656
    :cond_15
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 658
    new-instance v1, Ljava/lang/StringBuilder;

    .line 660
    const-string v2, "New Japanese era must be after last defined nengo: "

    .line 662
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 665
    iget-object v2, v6, Lnet/time4j/calendar/f0;->g:Ljava/lang/String;

    .line 667
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 670
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 673
    move-result-object v1

    .line 674
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 677
    throw v0

    .line 678
    :cond_16
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 680
    const-string v1, "Invalid syntax: "

    .line 682
    invoke-virtual {v1, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 685
    move-result-object v1

    .line 686
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 689
    throw v0

    .line 690
    :cond_17
    move-object/from16 v27, v8

    .line 692
    :goto_10
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 695
    move-result v6

    .line 696
    new-array v6, v6, [Lnet/time4j/calendar/f0;

    .line 698
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 701
    move-result-object v0

    .line 702
    check-cast v0, [Lnet/time4j/calendar/f0;

    .line 704
    sput-object v0, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 706
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 709
    move-result v6

    .line 710
    new-array v6, v6, [Lnet/time4j/calendar/f0;

    .line 712
    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 715
    move-result-object v1

    .line 716
    check-cast v1, [Lnet/time4j/calendar/f0;

    .line 718
    sput-object v1, Lnet/time4j/calendar/f0;->m:[Lnet/time4j/calendar/f0;

    .line 720
    sput-object v27, Lnet/time4j/calendar/f0;->n:Lnet/time4j/calendar/f0;

    .line 722
    sput-object v11, Lnet/time4j/calendar/f0;->o:Lnet/time4j/calendar/f0;

    .line 724
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 727
    move-result-object v1

    .line 728
    sput-object v1, Lnet/time4j/calendar/f0;->p:Ljava/util/Map;

    .line 730
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 733
    move-result-object v1

    .line 734
    sput-object v1, Lnet/time4j/calendar/f0;->q:Ljava/util/Map;

    .line 736
    sput-object v4, Lnet/time4j/calendar/f0;->r:Lnet/time4j/calendar/f0$e;

    .line 738
    sput-object v5, Lnet/time4j/calendar/f0;->s:Lnet/time4j/calendar/f0$e;

    .line 740
    sput-object v7, Lnet/time4j/calendar/f0;->t:Lnet/time4j/calendar/f0$e;

    .line 742
    const/16 v1, 0xdf

    .line 744
    aget-object v1, v0, v1

    .line 746
    sput-object v1, Lnet/time4j/calendar/f0;->u:Lnet/time4j/calendar/f0;

    .line 748
    const/16 v2, 0xe0

    .line 750
    aget-object v2, v0, v2

    .line 752
    sput-object v2, Lnet/time4j/calendar/f0;->v:Lnet/time4j/calendar/f0;

    .line 754
    const/16 v3, 0xe1

    .line 756
    aget-object v3, v0, v3

    .line 758
    sput-object v3, Lnet/time4j/calendar/f0;->w:Lnet/time4j/calendar/f0;

    .line 760
    const/16 v4, 0xe2

    .line 762
    aget-object v4, v0, v4

    .line 764
    sput-object v4, Lnet/time4j/calendar/f0;->x:Lnet/time4j/calendar/f0;

    .line 766
    const/16 v5, 0xe3

    .line 768
    aget-object v5, v0, v5

    .line 770
    sput-object v5, Lnet/time4j/calendar/f0;->y:Lnet/time4j/calendar/f0;

    .line 772
    array-length v6, v0

    .line 773
    const/16 v25, 0x1

    .line 775
    add-int/lit8 v6, v6, -0x1

    .line 777
    aget-object v0, v0, v6

    .line 779
    sput-object v0, Lnet/time4j/calendar/f0;->z:Lnet/time4j/calendar/f0;

    .line 781
    const-string v0, "NENGO_SELECTOR"

    .line 783
    const-class v6, Lnet/time4j/calendar/f0$d;

    .line 785
    invoke-static {v0, v6}, Lnet/time4j/format/a;->e(Ljava/lang/String;Ljava/lang/Class;)Lnet/time4j/engine/c;

    .line 788
    move-result-object v0

    .line 789
    sput-object v0, Lnet/time4j/calendar/f0;->A:Lnet/time4j/engine/c;

    .line 791
    const-string v0, "heisei"

    .line 793
    const-string v6, "showa"

    .line 795
    const-string v7, "reiwa"

    .line 797
    const-string v8, "taisho"

    .line 799
    const-string v9, "meiji"

    .line 801
    filled-new-array {v7, v0, v6, v8, v9}, [Ljava/lang/String;

    .line 804
    move-result-object v0

    .line 805
    sput-object v0, Lnet/time4j/calendar/f0;->B:[Ljava/lang/String;

    .line 807
    filled-new-array {v5, v4, v3, v2, v1}, [Lnet/time4j/calendar/f0;

    .line 810
    move-result-object v0

    .line 811
    sput-object v0, Lnet/time4j/calendar/f0;->C:[Lnet/time4j/calendar/f0;

    .line 813
    return-void
.end method

.method private constructor <init>(IJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BI)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p4}, Ljava/lang/String;->isEmpty()Z

    .line 7
    move-result v0

    .line 8
    if-nez v0, :cond_2

    .line 10
    invoke-virtual {p8}, Ljava/lang/String;->isEmpty()Z

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_1

    .line 16
    const/4 v0, 0x1

    .line 17
    if-gt p9, v0, :cond_0

    .line 19
    const/4 v0, -0x1

    .line 20
    if-lt p9, v0, :cond_0

    .line 22
    iput p1, p0, Lnet/time4j/calendar/f0;->a:I

    .line 24
    iput-wide p2, p0, Lnet/time4j/calendar/f0;->b:J

    .line 26
    iput-object p4, p0, Lnet/time4j/calendar/f0;->c:Ljava/lang/String;

    .line 28
    iput-object p5, p0, Lnet/time4j/calendar/f0;->d:Ljava/lang/String;

    .line 30
    iput-object p6, p0, Lnet/time4j/calendar/f0;->e:Ljava/lang/String;

    .line 32
    iput-object p7, p0, Lnet/time4j/calendar/f0;->f:Ljava/lang/String;

    .line 34
    iput-object p8, p0, Lnet/time4j/calendar/f0;->g:Ljava/lang/String;

    .line 36
    iput-byte p9, p0, Lnet/time4j/calendar/f0;->court:B

    .line 38
    iput p10, p0, Lnet/time4j/calendar/f0;->index:I

    .line 40
    return-void

    .line 41
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 43
    const-string p2, "Undefined court byte: "

    .line 45
    invoke-static {p2, p9}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 48
    move-result-object p2

    .line 49
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 52
    throw p1

    .line 53
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 55
    const-string p2, "Missing latin transcription."

    .line 57
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    throw p1

    .line 61
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 63
    const-string p2, "Missing kanji."

    .line 65
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 68
    throw p1
.end method

.method public static B()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lnet/time4j/calendar/f0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0$d;->OFFICIAL:Lnet/time4j/calendar/f0$d;

    .line 3
    invoke-static {v0}, Lnet/time4j/calendar/f0;->C(Lnet/time4j/calendar/f0$d;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public static C(Lnet/time4j/calendar/f0$d;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/calendar/f0$d;",
            ")",
            "Ljava/util/List<",
            "Lnet/time4j/calendar/f0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 12
    const/4 v2, 0x3

    .line 13
    if-eq v0, v2, :cond_0

    .line 15
    invoke-static {p0}, Lnet/time4j/calendar/f0;->u(Lnet/time4j/calendar/f0$d;)I

    .line 18
    move-result v0

    .line 19
    invoke-static {p0}, Lnet/time4j/calendar/f0;->x(Lnet/time4j/calendar/f0$d;)I

    .line 22
    move-result p0

    .line 23
    new-instance v2, Ljava/util/ArrayList;

    .line 25
    sub-int v3, p0, v0

    .line 27
    add-int/2addr v3, v1

    .line 28
    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 31
    :goto_0
    if-gt v0, p0, :cond_2

    .line 33
    sget-object v1, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 35
    aget-object v1, v1, v0

    .line 37
    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    add-int/lit8 v0, v0, 0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_0
    sget-object p0, Lnet/time4j/calendar/f0;->m:[Lnet/time4j/calendar/f0;

    .line 45
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 48
    move-result-object v2

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    sget-object p0, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 52
    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    .line 55
    move-result-object v2

    .line 56
    :cond_2
    :goto_1
    invoke-static {v2}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method private static E(IZ)Lnet/time4j/calendar/f0;
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget-object p1, Lnet/time4j/calendar/f0;->m:[Lnet/time4j/calendar/f0;

    .line 5
    aget-object p0, p1, p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object p1, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 10
    aget-object p0, p1, p0

    .line 12
    return-object p0
.end method

.method static F(I)Lnet/time4j/calendar/f0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 3
    aget-object p0, v0, p0

    .line 5
    return-object p0
.end method

.method public static G(Ljava/lang/String;)Lnet/time4j/calendar/f0;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->p:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lnet/time4j/calendar/f0;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 14
    const-string v1, "Could not find any nengo for Japanese kanji: "

    .line 16
    invoke-static {v1, p0}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 19
    move-result-object p0

    .line 20
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v0
.end method

.method public static H(I)Lnet/time4j/calendar/f0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0$d;->OFFICIAL:Lnet/time4j/calendar/f0$d;

    .line 3
    invoke-static {p0, v0}, Lnet/time4j/calendar/f0;->I(ILnet/time4j/calendar/f0$d;)Lnet/time4j/calendar/f0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static I(ILnet/time4j/calendar/f0$d;)Lnet/time4j/calendar/f0;
    .locals 6

    .prologue
    .line 1
    const/16 v0, 0x2bd

    .line 3
    const/4 v1, 0x0

    .line 4
    if-lt p0, v0, :cond_c

    .line 6
    sget-object v0, Lnet/time4j/calendar/f0$a;->a:[I

    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result v2

    .line 12
    aget v0, v0, v2

    .line 14
    const/4 v2, 0x1

    .line 15
    if-eq v0, v2, :cond_7

    .line 17
    const/4 v3, 0x2

    .line 18
    if-eq v0, v3, :cond_5

    .line 20
    const/4 v3, 0x3

    .line 21
    if-eq v0, v3, :cond_3

    .line 23
    const/4 v3, 0x4

    .line 24
    if-eq v0, v3, :cond_1

    .line 26
    invoke-static {p1}, Lnet/time4j/calendar/f0;->u(Lnet/time4j/calendar/f0$d;)I

    .line 29
    move-result v0

    .line 30
    invoke-static {p1}, Lnet/time4j/calendar/f0;->x(Lnet/time4j/calendar/f0$d;)I

    .line 33
    move-result v2

    .line 34
    sget-object v3, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 36
    aget-object v4, v3, v0

    .line 38
    iget v4, v4, Lnet/time4j/calendar/f0;->a:I

    .line 40
    if-lt p0, v4, :cond_c

    .line 42
    add-int/lit8 v4, v2, 0x1

    .line 44
    aget-object v3, v3, v4

    .line 46
    iget v3, v3, Lnet/time4j/calendar/f0;->a:I

    .line 48
    if-gt p0, v3, :cond_c

    .line 50
    :goto_0
    if-lt v2, v0, :cond_c

    .line 52
    sget-object v3, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 54
    aget-object v3, v3, v2

    .line 56
    iget v4, v3, Lnet/time4j/calendar/f0;->a:I

    .line 58
    if-gt v4, p0, :cond_0

    .line 60
    :goto_1
    move-object v1, v3

    .line 61
    goto/16 :goto_7

    .line 63
    :cond_0
    add-int/lit8 v2, v2, -0x1

    .line 65
    goto :goto_0

    .line 66
    :cond_1
    const/16 v0, 0x536

    .line 68
    if-lt p0, v0, :cond_c

    .line 70
    const/16 v0, 0x571

    .line 72
    if-gt p0, v0, :cond_c

    .line 74
    sget-object v0, Lnet/time4j/calendar/f0;->o:Lnet/time4j/calendar/f0;

    .line 76
    iget v0, v0, Lnet/time4j/calendar/f0;->index:I

    .line 78
    sub-int/2addr v0, v2

    .line 79
    :goto_2
    sget-object v2, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 81
    aget-object v2, v2, v0

    .line 83
    iget-byte v3, v2, Lnet/time4j/calendar/f0;->court:B

    .line 85
    const/4 v4, -0x1

    .line 86
    if-ne v3, v4, :cond_c

    .line 88
    iget v3, v2, Lnet/time4j/calendar/f0;->a:I

    .line 90
    if-gt v3, p0, :cond_2

    .line 92
    :goto_3
    move-object v1, v2

    .line 93
    goto/16 :goto_7

    .line 95
    :cond_2
    add-int/lit8 v0, v0, -0x1

    .line 97
    goto :goto_2

    .line 98
    :cond_3
    const/16 v0, 0x534

    .line 100
    if-lt p0, v0, :cond_c

    .line 102
    const/16 v0, 0x572

    .line 104
    if-gt p0, v0, :cond_c

    .line 106
    sget-object v0, Lnet/time4j/calendar/f0;->m:[Lnet/time4j/calendar/f0;

    .line 108
    array-length v0, v0

    .line 109
    sub-int/2addr v0, v2

    .line 110
    :goto_4
    if-ltz v0, :cond_c

    .line 112
    sget-object v2, Lnet/time4j/calendar/f0;->m:[Lnet/time4j/calendar/f0;

    .line 114
    aget-object v2, v2, v0

    .line 116
    iget v3, v2, Lnet/time4j/calendar/f0;->a:I

    .line 118
    if-gt v3, p0, :cond_4

    .line 120
    goto :goto_3

    .line 121
    :cond_4
    add-int/lit8 v0, v0, -0x1

    .line 123
    goto :goto_4

    .line 124
    :cond_5
    sget-object v0, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 126
    array-length v0, v0

    .line 127
    sub-int/2addr v0, v2

    .line 128
    invoke-static {p1}, Lnet/time4j/calendar/f0;->u(Lnet/time4j/calendar/f0$d;)I

    .line 131
    move-result v2

    .line 132
    :goto_5
    if-lt v0, v2, :cond_c

    .line 134
    sget-object v3, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 136
    aget-object v3, v3, v0

    .line 138
    iget v4, v3, Lnet/time4j/calendar/f0;->a:I

    .line 140
    if-gt v4, p0, :cond_6

    .line 142
    goto :goto_1

    .line 143
    :cond_6
    add-int/lit8 v0, v0, -0x1

    .line 145
    goto :goto_5

    .line 146
    :cond_7
    const/16 v0, 0x751

    .line 148
    if-lt p0, v0, :cond_8

    .line 150
    sget-object p1, Lnet/time4j/calendar/f0$d;->MODERN:Lnet/time4j/calendar/f0$d;

    .line 152
    invoke-static {p0, p1}, Lnet/time4j/calendar/f0;->I(ILnet/time4j/calendar/f0$d;)Lnet/time4j/calendar/f0;

    .line 155
    move-result-object p0

    .line 156
    return-object p0

    .line 157
    :cond_8
    sget-object v0, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 159
    array-length v0, v0

    .line 160
    sub-int/2addr v0, v2

    .line 161
    const/4 v3, 0x0

    .line 162
    :goto_6
    if-gt v3, v0, :cond_a

    .line 164
    add-int v4, v3, v0

    .line 166
    shr-int/2addr v4, v2

    .line 167
    sget-object v5, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 169
    aget-object v5, v5, v4

    .line 171
    iget v5, v5, Lnet/time4j/calendar/f0;->a:I

    .line 173
    if-gt v5, p0, :cond_9

    .line 175
    add-int/lit8 v4, v4, 0x1

    .line 177
    move v3, v4

    .line 178
    goto :goto_6

    .line 179
    :cond_9
    add-int/lit8 v4, v4, -0x1

    .line 181
    move v0, v4

    .line 182
    goto :goto_6

    .line 183
    :cond_a
    if-nez v3, :cond_b

    .line 185
    goto :goto_7

    .line 186
    :cond_b
    sget-object p0, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 188
    sub-int/2addr v3, v2

    .line 189
    aget-object p0, p0, v3

    .line 191
    return-object p0

    .line 192
    :cond_c
    :goto_7
    if-eqz v1, :cond_d

    .line 194
    return-object v1

    .line 195
    :cond_d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 197
    new-instance v1, Ljava/lang/StringBuilder;

    .line 199
    const-string v2, "Could not find nengo for year="

    .line 201
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 204
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 207
    const-string p0, ", selector="

    .line 209
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 215
    const-string p0, "."

    .line 217
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 220
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 223
    move-result-object p0

    .line 224
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 227
    throw v0
.end method

.method public static J(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lnet/time4j/calendar/f0;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0}, Lnet/time4j/calendar/f0;->z(Ljava/lang/CharSequence;I)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    sget-object v1, Lnet/time4j/calendar/f0;->t:Lnet/time4j/calendar/f0$e;

    .line 8
    invoke-virtual {v1, p0, v0}, Lnet/time4j/calendar/f0$e;->e(Ljava/lang/CharSequence;I)Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v1, p0}, Lnet/time4j/calendar/f0$e;->a(Ljava/lang/String;)Ljava/util/List;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method static synthetic a()Lnet/time4j/calendar/f0$e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->r:Lnet/time4j/calendar/f0$e;

    .line 3
    return-object v0
.end method

.method static synthetic b()Lnet/time4j/calendar/f0$e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->s:Lnet/time4j/calendar/f0$e;

    .line 3
    return-object v0
.end method

.method static synthetic c()Lnet/time4j/calendar/f0$e;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->t:Lnet/time4j/calendar/f0$e;

    .line 3
    return-object v0
.end method

.method static synthetic d(Lnet/time4j/calendar/f0;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lnet/time4j/calendar/f0;->b:J

    .line 3
    return-wide v0
.end method

.method static synthetic e()[Lnet/time4j/calendar/f0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 3
    return-object v0
.end method

.method static synthetic f(Lnet/time4j/calendar/f0;)B
    .locals 0

    .prologue
    .line 1
    iget-byte p0, p0, Lnet/time4j/calendar/f0;->court:B

    .line 3
    return p0
.end method

.method static synthetic g(Lnet/time4j/calendar/f0;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 3
    return p0
.end method

.method static synthetic h(Lnet/time4j/calendar/f0;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lnet/time4j/calendar/f0;->a:I

    .line 3
    return p0
.end method

.method static synthetic i(Ljava/lang/CharSequence;I)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lnet/time4j/calendar/f0;->n(Ljava/lang/CharSequence;I)Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic j()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->B:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method static synthetic k()[Lnet/time4j/calendar/f0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->C:[Lnet/time4j/calendar/f0;

    .line 3
    return-object v0
.end method

.method static synthetic l()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->p:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method static synthetic m()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0;->q:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method private static n(Ljava/lang/CharSequence;I)Ljava/lang/String;
    .locals 8

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v1, p1, 0x20

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    move v3, p1

    .line 14
    move v4, v2

    .line 15
    :goto_0
    if-ge v3, v0, :cond_5

    .line 17
    invoke-interface {p0, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 20
    move-result v5

    .line 21
    if-eqz v4, :cond_0

    .line 23
    invoke-static {v5}, Ljava/lang/Character;->toUpperCase(C)C

    .line 26
    move-result v4

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    invoke-static {v5}, Ljava/lang/Character;->toLowerCase(C)C

    .line 31
    move-result v4

    .line 32
    :goto_1
    const/16 v6, 0x20

    .line 34
    if-ne v5, v6, :cond_1

    .line 36
    move v7, v2

    .line 37
    goto :goto_2

    .line 38
    :cond_1
    const/4 v7, 0x0

    .line 39
    :goto_2
    if-nez v1, :cond_2

    .line 41
    if-eq v4, v5, :cond_4

    .line 43
    :cond_2
    if-nez v1, :cond_3

    .line 45
    new-instance v1, Ljava/lang/StringBuilder;

    .line 47
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 50
    invoke-interface {p0, p1, v3}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 53
    move-result-object v5

    .line 54
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 57
    :cond_3
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    :cond_4
    add-int/lit8 v3, v3, 0x1

    .line 62
    move v4, v7

    .line 63
    goto :goto_0

    .line 64
    :cond_5
    if-nez v1, :cond_6

    .line 66
    invoke-interface {p0, p1, v0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 69
    move-result-object p0

    .line 70
    invoke-interface {p0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 73
    move-result-object p0

    .line 74
    return-object p0

    .line 75
    :cond_6
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    move-result-object p0

    .line 79
    return-object p0
.end method

.method private readResolve()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/ObjectStreamException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 3
    iget-byte v1, p0, Lnet/time4j/calendar/f0;->court:B

    .line 5
    const/4 v2, 0x1

    .line 6
    if-ne v1, v2, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    const/4 v2, 0x0

    .line 10
    :goto_0
    invoke-static {v0, v2}, Lnet/time4j/calendar/f0;->E(IZ)Lnet/time4j/calendar/f0;

    .line 13
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object v0

    .line 15
    :catch_0
    new-instance v0, Ljava/io/StreamCorruptedException;

    .line 17
    invoke-direct {v0}, Ljava/io/StreamCorruptedException;-><init>()V

    .line 20
    throw v0
.end method

.method private static u(Lnet/time4j/calendar/f0$d;)I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 9
    packed-switch p0, :pswitch_data_0

    .line 12
    :pswitch_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :pswitch_1
    const/4 p0, 0x3

    .line 15
    return p0

    .line 16
    :pswitch_2
    const/16 p0, 0xf

    .line 18
    return p0

    .line 19
    :pswitch_3
    const/16 p0, 0x67

    .line 21
    return p0

    .line 22
    :pswitch_4
    sget-object p0, Lnet/time4j/calendar/f0;->n:Lnet/time4j/calendar/f0;

    .line 24
    iget p0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 26
    add-int/lit8 p0, p0, 0x1

    .line 28
    return p0

    .line 29
    :pswitch_5
    const/16 p0, 0xb9

    .line 31
    return p0

    .line 32
    :pswitch_6
    const/16 p0, 0xbc

    .line 34
    return p0

    .line 35
    :pswitch_7
    sget-object p0, Lnet/time4j/calendar/f0;->n:Lnet/time4j/calendar/f0;

    .line 37
    iget p0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 39
    return p0

    .line 40
    :pswitch_8
    sget-object p0, Lnet/time4j/calendar/f0;->u:Lnet/time4j/calendar/f0;

    .line 42
    iget p0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 44
    return p0

    .line 9
    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_8
        :pswitch_0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method private static x(Lnet/time4j/calendar/f0$d;)I
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 9
    packed-switch p0, :pswitch_data_0

    .line 12
    sget-object p0, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 14
    array-length p0, p0

    .line 15
    add-int/lit8 p0, p0, -0x1

    .line 17
    return p0

    .line 18
    :pswitch_0
    const/4 p0, 0x2

    .line 19
    return p0

    .line 20
    :pswitch_1
    const/16 p0, 0xe

    .line 22
    return p0

    .line 23
    :pswitch_2
    const/16 p0, 0x66

    .line 25
    return p0

    .line 26
    :pswitch_3
    sget-object p0, Lnet/time4j/calendar/f0;->n:Lnet/time4j/calendar/f0;

    .line 28
    iget p0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 30
    add-int/lit8 p0, p0, -0x1

    .line 32
    return p0

    .line 33
    :pswitch_4
    const/16 p0, 0xb8

    .line 35
    return p0

    .line 36
    :pswitch_5
    const/16 p0, 0xbb

    .line 38
    return p0

    .line 39
    :pswitch_6
    sget-object p0, Lnet/time4j/calendar/f0;->u:Lnet/time4j/calendar/f0;

    .line 41
    iget p0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 43
    add-int/lit8 p0, p0, -0x1

    .line 45
    return p0

    .line 46
    :pswitch_7
    sget-object p0, Lnet/time4j/calendar/f0;->n:Lnet/time4j/calendar/f0;

    .line 48
    iget p0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 50
    add-int/lit8 p0, p0, 0x8

    .line 52
    return p0

    .line 53
    :pswitch_8
    sget-object p0, Lnet/time4j/calendar/f0;->m:[Lnet/time4j/calendar/f0;

    .line 55
    array-length p0, p0

    .line 56
    add-int/lit8 p0, p0, -0x1

    .line 58
    return p0

    .line 9
    :pswitch_data_0
    .packed-switch 0x3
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

.method static z(Ljava/lang/CharSequence;I)Ljava/lang/String;
    .locals 12

    .prologue
    .line 1
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 4
    move-result v0

    .line 5
    add-int/lit8 v1, p1, 0x20

    .line 7
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x0

    .line 12
    move v2, p1

    .line 13
    :goto_0
    if-ge v2, v0, :cond_e

    .line 15
    invoke-interface {p0, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 18
    move-result v3

    .line 19
    const/16 v4, 0x16a

    .line 21
    const/16 v5, 0x16b

    .line 23
    const/16 v6, 0xfb

    .line 25
    const/16 v7, 0xdb

    .line 27
    const/16 v8, 0x14c

    .line 29
    const/16 v9, 0x14d

    .line 31
    const/16 v10, 0xf4

    .line 33
    const/16 v11, 0xd4

    .line 35
    if-ne v2, p1, :cond_3

    .line 37
    if-eq v3, v11, :cond_1

    .line 39
    if-eq v3, v10, :cond_1

    .line 41
    if-ne v3, v9, :cond_0

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    invoke-static {v3}, Ljava/lang/Character;->toUpperCase(C)C

    .line 47
    move-result v8

    .line 48
    :cond_1
    :goto_1
    if-eq v3, v7, :cond_8

    .line 50
    if-eq v3, v6, :cond_8

    .line 52
    if-ne v3, v5, :cond_2

    .line 54
    goto :goto_4

    .line 55
    :cond_2
    move v4, v8

    .line 56
    goto :goto_4

    .line 57
    :cond_3
    if-eq v3, v11, :cond_5

    .line 59
    if-eq v3, v10, :cond_5

    .line 61
    if-ne v3, v8, :cond_4

    .line 63
    goto :goto_2

    .line 64
    :cond_4
    invoke-static {v3}, Ljava/lang/Character;->toLowerCase(C)C

    .line 67
    move-result v9

    .line 68
    :cond_5
    :goto_2
    if-eq v3, v7, :cond_7

    .line 70
    if-eq v3, v6, :cond_7

    .line 72
    if-ne v3, v4, :cond_6

    .line 74
    goto :goto_3

    .line 75
    :cond_6
    move v5, v9

    .line 76
    :cond_7
    :goto_3
    move v4, v5

    .line 77
    :cond_8
    :goto_4
    const/16 v5, 0x27

    .line 79
    if-ne v3, v5, :cond_9

    .line 81
    const/16 v4, 0x2019

    .line 83
    :cond_9
    const/16 v5, 0x20

    .line 85
    if-ne v3, v5, :cond_a

    .line 87
    const/16 v4, 0x2d

    .line 89
    :cond_a
    if-nez v1, :cond_b

    .line 91
    if-eq v4, v3, :cond_d

    .line 93
    :cond_b
    if-nez v1, :cond_c

    .line 95
    new-instance v1, Ljava/lang/StringBuilder;

    .line 97
    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 100
    invoke-interface {p0, p1, v2}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 103
    move-result-object v3

    .line 104
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 107
    :cond_c
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 110
    :cond_d
    add-int/lit8 v2, v2, 0x1

    .line 112
    goto :goto_0

    .line 113
    :cond_e
    if-nez v1, :cond_f

    .line 115
    invoke-interface {p0, p1, v0}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 118
    move-result-object p0

    .line 119
    invoke-interface {p0}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 122
    move-result-object p0

    .line 123
    return-object p0

    .line 124
    :cond_f
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    move-result-object p0

    .line 128
    return-object p0
.end method


# virtual methods
.method public A()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 3
    sget-object v1, Lnet/time4j/calendar/f0;->u:Lnet/time4j/calendar/f0;

    .line 5
    iget v1, v1, Lnet/time4j/calendar/f0;->index:I

    .line 7
    if-lt v0, v1, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    return v0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    return v0
.end method

.method public D(Lnet/time4j/calendar/f0$d;)Z
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1, p0}, Lnet/time4j/engine/o;->test(Ljava/lang/Object;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lnet/time4j/calendar/f0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/calendar/f0;

    .line 12
    iget v1, p0, Lnet/time4j/calendar/f0;->a:I

    .line 14
    iget v3, p1, Lnet/time4j/calendar/f0;->a:I

    .line 16
    if-ne v1, v3, :cond_1

    .line 18
    iget-wide v3, p0, Lnet/time4j/calendar/f0;->b:J

    .line 20
    iget-wide v5, p1, Lnet/time4j/calendar/f0;->b:J

    .line 22
    cmp-long v1, v3, v5

    .line 24
    if-nez v1, :cond_1

    .line 26
    iget-object v1, p0, Lnet/time4j/calendar/f0;->c:Ljava/lang/String;

    .line 28
    iget-object v3, p1, Lnet/time4j/calendar/f0;->c:Ljava/lang/String;

    .line 30
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 33
    move-result v1

    .line 34
    if-eqz v1, :cond_1

    .line 36
    iget-object v1, p0, Lnet/time4j/calendar/f0;->g:Ljava/lang/String;

    .line 38
    iget-object v3, p1, Lnet/time4j/calendar/f0;->g:Ljava/lang/String;

    .line 40
    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_1

    .line 46
    iget-byte v1, p0, Lnet/time4j/calendar/f0;->court:B

    .line 48
    iget-byte p1, p1, Lnet/time4j/calendar/f0;->court:B

    .line 50
    if-ne v1, p1, :cond_1

    .line 52
    return v0

    .line 53
    :cond_1
    return v2
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lnet/time4j/calendar/f0;->b:J

    .line 3
    const/16 v2, 0x20

    .line 5
    ushr-long v2, v0, v2

    .line 7
    xor-long/2addr v0, v2

    .line 8
    long-to-int v0, v0

    .line 9
    return v0
.end method

.method public name()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Lnet/time4j/calendar/f0;->g:Ljava/lang/String;

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string v1, " ("

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    invoke-virtual {p0}, Lnet/time4j/calendar/f0;->o()Lnet/time4j/calendar/f0;

    .line 19
    move-result-object v1

    .line 20
    if-eqz v1, :cond_0

    .line 22
    iget v2, p0, Lnet/time4j/calendar/f0;->a:I

    .line 24
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    const/16 v2, 0x2d

    .line 29
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    iget v1, v1, Lnet/time4j/calendar/f0;->a:I

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    const-string v1, "since "

    .line 40
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    iget v1, p0, Lnet/time4j/calendar/f0;->a:I

    .line 45
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    :goto_0
    const/16 v1, 0x29

    .line 50
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 53
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    return-object v0
.end method

.method public o()Lnet/time4j/calendar/f0;
    .locals 4

    .prologue
    .line 1
    iget-byte v0, p0, Lnet/time4j/calendar/f0;->court:B

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 6
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 8
    sget-object v2, Lnet/time4j/calendar/f0;->m:[Lnet/time4j/calendar/f0;

    .line 10
    array-length v3, v2

    .line 11
    sub-int/2addr v3, v1

    .line 12
    if-ne v0, v3, :cond_0

    .line 14
    sget-object v0, Lnet/time4j/calendar/f0;->o:Lnet/time4j/calendar/f0;

    .line 16
    return-object v0

    .line 17
    :cond_0
    add-int/2addr v0, v1

    .line 18
    aget-object v0, v2, v0

    .line 20
    return-object v0

    .line 21
    :cond_1
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 23
    sget-object v2, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 25
    array-length v3, v2

    .line 26
    sub-int/2addr v3, v1

    .line 27
    if-ne v0, v3, :cond_2

    .line 29
    const/4 v0, 0x0

    .line 30
    return-object v0

    .line 31
    :cond_2
    add-int/2addr v0, v1

    .line 32
    aget-object v0, v2, v0

    .line 34
    return-object v0
.end method

.method public p()Lnet/time4j/calendar/f0;
    .locals 3

    .prologue
    .line 1
    iget-byte v0, p0, Lnet/time4j/calendar/f0;->court:B

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 6
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 8
    if-nez v0, :cond_0

    .line 10
    sget-object v0, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 12
    sget-object v2, Lnet/time4j/calendar/f0;->n:Lnet/time4j/calendar/f0;

    .line 14
    iget v2, v2, Lnet/time4j/calendar/f0;->index:I

    .line 16
    sub-int/2addr v2, v1

    .line 17
    aget-object v0, v0, v2

    .line 19
    return-object v0

    .line 20
    :cond_0
    sget-object v2, Lnet/time4j/calendar/f0;->m:[Lnet/time4j/calendar/f0;

    .line 22
    sub-int/2addr v0, v1

    .line 23
    aget-object v0, v2, v0

    .line 25
    return-object v0

    .line 26
    :cond_1
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 28
    if-nez v0, :cond_2

    .line 30
    const/4 v0, 0x0

    .line 31
    return-object v0

    .line 32
    :cond_2
    sget-object v2, Lnet/time4j/calendar/f0;->l:[Lnet/time4j/calendar/f0;

    .line 34
    sub-int/2addr v0, v1

    .line 35
    aget-object v0, v2, v0

    .line 37
    return-object v0
.end method

.method public q(Ljava/util/Locale;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/x;->WIDE:Lnet/time4j/format/x;

    .line 3
    invoke-virtual {p0, p1, v0}, Lnet/time4j/calendar/f0;->r(Ljava/util/Locale;Lnet/time4j/format/x;)Ljava/lang/String;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public r(Ljava/util/Locale;Lnet/time4j/format/x;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iget-object p1, p0, Lnet/time4j/calendar/f0;->g:Ljava/lang/String;

    .line 13
    return-object p1

    .line 14
    :cond_0
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 16
    sget-object v1, Lnet/time4j/calendar/f0;->u:Lnet/time4j/calendar/f0;

    .line 18
    iget v1, v1, Lnet/time4j/calendar/f0;->index:I

    .line 20
    const-string v2, "ru"

    .line 22
    if-lt v0, v1, :cond_5

    .line 24
    sget-object v1, Lnet/time4j/calendar/f0;->z:Lnet/time4j/calendar/f0;

    .line 26
    iget v1, v1, Lnet/time4j/calendar/f0;->index:I

    .line 28
    if-gt v0, v1, :cond_5

    .line 30
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 33
    move-result-object v0

    .line 34
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 37
    move-result v0

    .line 38
    if-nez v0, :cond_5

    .line 40
    const/4 v0, 0x0

    .line 41
    :goto_0
    sget-object v1, Lnet/time4j/calendar/f0;->C:[Lnet/time4j/calendar/f0;

    .line 43
    array-length v2, v1

    .line 44
    if-ge v0, v2, :cond_2

    .line 46
    aget-object v1, v1, v0

    .line 48
    invoke-virtual {p0, v1}, Lnet/time4j/calendar/f0;->equals(Ljava/lang/Object;)Z

    .line 51
    move-result v1

    .line 52
    if-eqz v1, :cond_1

    .line 54
    sget-object v1, Lnet/time4j/calendar/f0;->B:[Ljava/lang/String;

    .line 56
    aget-object v0, v1, v0

    .line 58
    goto :goto_1

    .line 59
    :cond_1
    add-int/lit8 v0, v0, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v0, 0x0

    .line 63
    :goto_1
    if-eqz v0, :cond_4

    .line 65
    sget-object v1, Lnet/time4j/format/x;->NARROW:Lnet/time4j/format/x;

    .line 67
    if-ne p2, v1, :cond_3

    .line 69
    const-string p2, "_n"

    .line 71
    invoke-virtual {v0, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    move-result-object v0

    .line 75
    :cond_3
    const-string p2, "japanese"

    .line 77
    invoke-static {p2, p1}, Lnet/time4j/format/b;->d(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/format/b;

    .line 80
    move-result-object p1

    .line 81
    invoke-virtual {p1}, Lnet/time4j/format/b;->o()Ljava/util/Map;

    .line 84
    move-result-object p1

    .line 85
    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 88
    move-result-object p1

    .line 89
    check-cast p1, Ljava/lang/String;

    .line 91
    return-object p1

    .line 92
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 94
    const-string p2, "Modern nengos need an update."

    .line 96
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 99
    throw p1

    .line 100
    :cond_5
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 103
    move-result-object p2

    .line 104
    const-string v0, "ja"

    .line 106
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 109
    move-result p2

    .line 110
    if-eqz p2, :cond_6

    .line 112
    iget-object p1, p0, Lnet/time4j/calendar/f0;->c:Ljava/lang/String;

    .line 114
    return-object p1

    .line 115
    :cond_6
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 118
    move-result-object p2

    .line 119
    const-string v0, "zh"

    .line 121
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 124
    move-result p2

    .line 125
    if-eqz p2, :cond_7

    .line 127
    iget-object p1, p0, Lnet/time4j/calendar/f0;->d:Ljava/lang/String;

    .line 129
    return-object p1

    .line 130
    :cond_7
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 133
    move-result-object p2

    .line 134
    const-string v0, "ko"

    .line 136
    invoke-virtual {p2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 139
    move-result p2

    .line 140
    if-eqz p2, :cond_8

    .line 142
    iget-object p1, p0, Lnet/time4j/calendar/f0;->e:Ljava/lang/String;

    .line 144
    return-object p1

    .line 145
    :cond_8
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 148
    move-result-object p1

    .line 149
    invoke-virtual {p1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 152
    move-result p1

    .line 153
    if-eqz p1, :cond_9

    .line 155
    new-instance p1, Ljava/lang/StringBuilder;

    .line 157
    const-string p2, "\u041f\u0435\u0440\u0438\u043e\u0434 "

    .line 159
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 162
    iget-object p2, p0, Lnet/time4j/calendar/f0;->f:Ljava/lang/String;

    .line 164
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 170
    move-result-object p1

    .line 171
    return-object p1

    .line 172
    :cond_9
    iget-object p1, p0, Lnet/time4j/calendar/f0;->g:Ljava/lang/String;

    .line 174
    return-object p1
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/f0;->a:I

    .line 3
    return v0
.end method

.method t()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Lnet/time4j/calendar/f0;->g:Ljava/lang/String;

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const/16 v1, 0x20

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 16
    iget-object v2, p0, Lnet/time4j/calendar/f0;->c:Ljava/lang/String;

    .line 18
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {p0}, Lnet/time4j/calendar/f0;->o()Lnet/time4j/calendar/f0;

    .line 27
    move-result-object v1

    .line 28
    if-eqz v1, :cond_0

    .line 30
    iget v2, p0, Lnet/time4j/calendar/f0;->a:I

    .line 32
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 35
    const/16 v2, 0x2d

    .line 37
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 40
    iget v1, v1, Lnet/time4j/calendar/f0;->a:I

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    goto :goto_0

    .line 46
    :cond_0
    const-string v1, "since "

    .line 48
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 51
    iget v1, p0, Lnet/time4j/calendar/f0;->a:I

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 56
    :goto_0
    iget-byte v1, p0, Lnet/time4j/calendar/f0;->court:B

    .line 58
    if-eqz v1, :cond_2

    .line 60
    const-string v1, " ("

    .line 62
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    iget-byte v1, p0, Lnet/time4j/calendar/f0;->court:B

    .line 67
    const/4 v2, 0x1

    .line 68
    if-ne v1, v2, :cond_1

    .line 70
    const/16 v1, 0x4e

    .line 72
    goto :goto_1

    .line 73
    :cond_1
    const/16 v1, 0x53

    .line 75
    :goto_1
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 78
    const/16 v1, 0x29

    .line 80
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 83
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    move-result-object v0

    .line 87
    return-object v0
.end method

.method public v()Lnet/time4j/l0;
    .locals 3

    .prologue
    .line 1
    iget-wide v0, p0, Lnet/time4j/calendar/f0;->b:J

    .line 3
    sget-object v2, Lnet/time4j/engine/b0;->UTC:Lnet/time4j/engine/b0;

    .line 5
    invoke-static {v0, v1, v2}, Lnet/time4j/l0;->C1(JLnet/time4j/engine/b0;)Lnet/time4j/l0;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method w()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lnet/time4j/calendar/f0;->b:J

    .line 3
    return-wide v0
.end method

.method y()I
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/f0$d;->NORTHERN_COURT:Lnet/time4j/calendar/f0$d;

    .line 3
    invoke-interface {v0, p0}, Lnet/time4j/engine/o;->test(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 11
    sget-object v1, Lnet/time4j/calendar/f0;->m:[Lnet/time4j/calendar/f0;

    .line 13
    array-length v1, v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    sget-object v1, Lnet/time4j/calendar/f0;->o:Lnet/time4j/calendar/f0;

    .line 17
    iget v1, v1, Lnet/time4j/calendar/f0;->index:I

    .line 19
    add-int/2addr v0, v1

    .line 20
    sget-object v1, Lnet/time4j/calendar/f0;->w:Lnet/time4j/calendar/f0;

    .line 22
    iget v1, v1, Lnet/time4j/calendar/f0;->index:I

    .line 24
    :goto_0
    sub-int/2addr v0, v1

    .line 25
    add-int/lit8 v0, v0, 0x1

    .line 27
    return v0

    .line 28
    :cond_0
    iget v0, p0, Lnet/time4j/calendar/f0;->index:I

    .line 30
    sget-object v1, Lnet/time4j/calendar/f0;->w:Lnet/time4j/calendar/f0;

    .line 32
    iget v1, v1, Lnet/time4j/calendar/f0;->index:I

    .line 34
    goto :goto_0
.end method
