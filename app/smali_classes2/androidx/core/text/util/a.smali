.class Landroidx/core/text/util/a;
.super Ljava/lang/Object;
.source "FindAddress.java"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/text/util/a$a;
    }
.end annotation


# static fields
.field private static final a:I = 0x4

.field private static final b:I = 0xe

.field private static final c:I = 0x5

.field private static final d:I = 0x19

.field private static final e:I = 0x5

.field private static final f:[Landroidx/core/text/util/a$a;

.field private static final g:Ljava/lang/String;

.field private static final h:Ljava/lang/String;

.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;

.field private static final l:Ljava/util/regex/Pattern;

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static final o:Ljava/lang/String;

.field private static final p:Ljava/lang/String;

.field private static final q:Ljava/util/regex/Pattern;

.field private static final r:Ljava/util/regex/Pattern;

.field private static final s:Ljava/util/regex/Pattern;

.field private static final t:Ljava/util/regex/Pattern;

.field private static final u:Ljava/util/regex/Pattern;


# direct methods
.method static constructor <clinit>()V
    .locals 64

    .prologue
    const-string v0, "(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)"

    sput-object v0, Landroidx/core/text/util/a;->p:Ljava/lang/String;

    const-string v0, "\n\u000b\u000c\r\u0085\u2028\u2029"

    sput-object v0, Landroidx/core/text/util/a;->g:Ljava/lang/String;

    const-string v0, "\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000"

    sput-object v0, Landroidx/core/text/util/a;->h:Ljava/lang/String;

    const-string v0, "\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029"

    sput-object v0, Landroidx/core/text/util/a;->i:Ljava/lang/String;

    const-string v0, ",*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029"

    sput-object v0, Landroidx/core/text/util/a;->j:Ljava/lang/String;

    const-string v0, "(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)"

    sput-object v0, Landroidx/core/text/util/a;->k:Ljava/lang/String;

    const-string v0, ",\"\'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029"

    sput-object v0, Landroidx/core/text/util/a;->m:Ljava/lang/String;

    const-string v0, "(?=[,\"\'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)"

    sput-object v0, Landroidx/core/text/util/a;->n:Ljava/lang/String;

    const-string v0, ":,\"\'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029"

    sput-object v0, Landroidx/core/text/util/a;->o:Ljava/lang/String;

    .line 1
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 3
    const/16 v0, 0x63

    .line 5
    const/4 v2, -0x1

    .line 6
    invoke-direct {v1, v0, v0, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 9
    new-instance v3, Landroidx/core/text/util/a$a;

    .line 11
    const/16 v4, 0x23

    .line 13
    const/16 v5, 0x24

    .line 15
    invoke-direct {v3, v4, v5, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 18
    move-object v4, v3

    .line 19
    new-instance v3, Landroidx/core/text/util/a$a;

    .line 21
    const/16 v5, 0x48

    .line 23
    const/16 v6, 0x47

    .line 25
    invoke-direct {v3, v6, v5, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 28
    move-object v5, v4

    .line 29
    new-instance v4, Landroidx/core/text/util/a$a;

    .line 31
    const/16 v7, 0x60

    .line 33
    invoke-direct {v4, v7, v7, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 36
    move-object v8, v5

    .line 37
    new-instance v5, Landroidx/core/text/util/a$a;

    .line 39
    const/16 v9, 0x55

    .line 41
    const/16 v10, 0x56

    .line 43
    invoke-direct {v5, v9, v10, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 46
    new-instance v9, Landroidx/core/text/util/a$a;

    .line 48
    const/16 v11, 0x5a

    .line 50
    invoke-direct {v9, v11, v7, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 53
    new-instance v11, Landroidx/core/text/util/a$a;

    .line 55
    const/16 v12, 0x50

    .line 57
    const/16 v13, 0x51

    .line 59
    invoke-direct {v11, v12, v13, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 62
    move-object v12, v8

    .line 63
    new-instance v8, Landroidx/core/text/util/a$a;

    .line 65
    const/4 v13, 0x6

    .line 66
    invoke-direct {v8, v13, v13, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 69
    move-object v14, v9

    .line 70
    new-instance v9, Landroidx/core/text/util/a$a;

    .line 72
    const/16 v15, 0x14

    .line 74
    invoke-direct {v9, v15, v15, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 77
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 79
    const/16 v13, 0x13

    .line 81
    invoke-direct {v0, v13, v13, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 84
    move-object/from16 v18, v11

    .line 86
    new-instance v11, Landroidx/core/text/util/a$a;

    .line 88
    const/16 v13, 0x20

    .line 90
    const/16 v10, 0x22

    .line 92
    invoke-direct {v11, v13, v10, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 95
    move-object v10, v12

    .line 96
    new-instance v12, Landroidx/core/text/util/a$a;

    .line 98
    invoke-direct {v12, v7, v7, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 101
    new-instance v13, Landroidx/core/text/util/a$a;

    .line 103
    const/16 v15, 0x1e

    .line 105
    const/16 v6, 0x1f

    .line 107
    invoke-direct {v13, v15, v6, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 110
    move-object v6, v14

    .line 111
    new-instance v14, Landroidx/core/text/util/a$a;

    .line 113
    invoke-direct {v14, v7, v7, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 116
    new-instance v15, Landroidx/core/text/util/a$a;

    .line 118
    invoke-direct {v15, v7, v7, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 121
    new-instance v7, Landroidx/core/text/util/a$a;

    .line 123
    move-object/from16 v24, v0

    .line 125
    const/16 v0, 0x32

    .line 127
    move-object/from16 v25, v1

    .line 129
    const/16 v1, 0x34

    .line 131
    invoke-direct {v7, v0, v1, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 134
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 136
    const/16 v1, 0x53

    .line 138
    invoke-direct {v0, v1, v1, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 141
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 143
    move-object/from16 v27, v0

    .line 145
    const/16 v0, 0x3c

    .line 147
    move-object/from16 v28, v3

    .line 149
    const/16 v3, 0x3e

    .line 151
    invoke-direct {v1, v0, v3, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 154
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 156
    const/16 v3, 0x2e

    .line 158
    move-object/from16 v29, v1

    .line 160
    const/16 v1, 0x2f

    .line 162
    invoke-direct {v0, v3, v1, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 165
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 167
    const/16 v3, 0x42

    .line 169
    move-object/from16 v30, v0

    .line 171
    const/16 v0, 0x43

    .line 173
    move-object/from16 v31, v4

    .line 175
    const/16 v4, 0x49

    .line 177
    invoke-direct {v1, v3, v0, v4, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 180
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 182
    const/16 v3, 0x28

    .line 184
    const/16 v4, 0x2a

    .line 186
    invoke-direct {v0, v3, v4, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 189
    new-instance v3, Landroidx/core/text/util/a$a;

    .line 191
    const/16 v4, 0x46

    .line 193
    move-object/from16 v33, v0

    .line 195
    const/16 v0, 0x47

    .line 197
    invoke-direct {v3, v4, v0, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 200
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 202
    const/4 v4, 0x1

    .line 203
    move-object/from16 v22, v1

    .line 205
    const/4 v1, 0x2

    .line 206
    invoke-direct {v0, v4, v1, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 209
    new-instance v4, Landroidx/core/text/util/a$a;

    .line 211
    const/16 v1, 0x15

    .line 213
    move-object/from16 v35, v0

    .line 215
    const/16 v0, 0x14

    .line 217
    invoke-direct {v4, v0, v1, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 220
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 222
    const/4 v1, 0x3

    .line 223
    move-object/from16 v36, v3

    .line 225
    const/4 v3, 0x4

    .line 226
    invoke-direct {v0, v1, v3, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 229
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 231
    const/16 v3, 0x60

    .line 233
    invoke-direct {v1, v3, v3, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 236
    new-instance v3, Landroidx/core/text/util/a$a;

    .line 238
    move-object/from16 v39, v0

    .line 240
    const/16 v0, 0x30

    .line 242
    move-object/from16 v40, v1

    .line 244
    const/16 v1, 0x31

    .line 246
    invoke-direct {v3, v0, v1, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 249
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 251
    const/16 v1, 0x37

    .line 253
    move-object/from16 v41, v3

    .line 255
    const/16 v3, 0x38

    .line 257
    invoke-direct {v0, v1, v3, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 260
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 262
    const/16 v3, 0x3f

    .line 264
    move-object/from16 v44, v0

    .line 266
    const/16 v0, 0x41

    .line 268
    invoke-direct {v1, v3, v0, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 271
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 273
    const/16 v3, 0x60

    .line 275
    invoke-direct {v0, v3, v3, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 278
    new-instance v3, Landroidx/core/text/util/a$a;

    .line 280
    move-object/from16 v45, v0

    .line 282
    const/16 v0, 0x27

    .line 284
    move-object/from16 v46, v1

    .line 286
    const/16 v1, 0x26

    .line 288
    invoke-direct {v3, v1, v0, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 291
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 293
    move-object/from16 v42, v3

    .line 295
    const/16 v1, 0x37

    .line 297
    const/16 v3, 0x38

    .line 299
    invoke-direct {v0, v1, v3, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 302
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 304
    const/16 v3, 0x1b

    .line 306
    move-object/from16 v43, v0

    .line 308
    const/16 v0, 0x1c

    .line 310
    invoke-direct {v1, v3, v0, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 313
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 315
    const/16 v3, 0x3a

    .line 317
    invoke-direct {v0, v3, v3, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 320
    new-instance v3, Landroidx/core/text/util/a$a;

    .line 322
    move-object/from16 v48, v0

    .line 324
    const/16 v0, 0x44

    .line 326
    move-object/from16 v49, v1

    .line 328
    const/16 v1, 0x45

    .line 330
    invoke-direct {v3, v0, v1, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 333
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 335
    move-object/from16 v37, v3

    .line 337
    const/4 v1, 0x3

    .line 338
    const/4 v3, 0x4

    .line 339
    invoke-direct {v0, v1, v3, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 342
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 344
    const/4 v3, 0x7

    .line 345
    move-object/from16 v38, v0

    .line 347
    const/16 v0, 0x8

    .line 349
    invoke-direct {v1, v3, v0, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 352
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 354
    const/16 v3, 0x57

    .line 356
    move-object/from16 v50, v1

    .line 358
    const/16 v1, 0x58

    .line 360
    move-object/from16 v51, v4

    .line 362
    const/16 v4, 0x56

    .line 364
    invoke-direct {v0, v3, v1, v4, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 367
    new-instance v4, Landroidx/core/text/util/a$a;

    .line 369
    const/16 v3, 0x59

    .line 371
    move-object/from16 v52, v0

    .line 373
    const/16 v0, 0x60

    .line 375
    invoke-direct {v4, v1, v3, v0, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 378
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 380
    const/16 v3, 0xa

    .line 382
    const/16 v1, 0xe

    .line 384
    const/4 v2, 0x0

    .line 385
    move-object/from16 v55, v4

    .line 387
    const/4 v4, 0x6

    .line 388
    invoke-direct {v0, v3, v1, v2, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 391
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 393
    const/16 v3, 0x2b

    .line 395
    const/16 v4, 0x2d

    .line 397
    const/4 v2, -0x1

    .line 398
    invoke-direct {v1, v3, v4, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 401
    new-instance v3, Landroidx/core/text/util/a$a;

    .line 403
    const/16 v4, 0x4a

    .line 405
    move-object/from16 v54, v0

    .line 407
    const/16 v0, 0x49

    .line 409
    invoke-direct {v3, v0, v4, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 412
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 414
    const/16 v4, 0x61

    .line 416
    invoke-direct {v0, v4, v4, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 419
    new-instance v4, Landroidx/core/text/util/a$a;

    .line 421
    move-object/from16 v32, v0

    .line 423
    const/16 v0, 0xf

    .line 425
    move-object/from16 v57, v1

    .line 427
    const/16 v1, 0x13

    .line 429
    invoke-direct {v4, v0, v1, v2, v2}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 432
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 434
    const/16 v1, 0x9

    .line 436
    move-object/from16 v56, v3

    .line 438
    const/4 v2, 0x6

    .line 439
    const/4 v3, 0x0

    .line 440
    invoke-direct {v0, v2, v2, v3, v1}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 443
    new-instance v2, Landroidx/core/text/util/a$a;

    .line 445
    const/16 v1, 0x60

    .line 447
    const/4 v3, -0x1

    .line 448
    invoke-direct {v2, v1, v1, v3, v3}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 451
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 453
    move-object/from16 v23, v0

    .line 455
    const/4 v0, 0x2

    .line 456
    invoke-direct {v1, v0, v0, v3, v3}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 459
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 461
    move-object/from16 v58, v1

    .line 463
    const/16 v1, 0x1d

    .line 465
    move-object/from16 v59, v2

    .line 467
    const/16 v2, 0x1d

    .line 469
    invoke-direct {v0, v1, v2, v3, v3}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 472
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 474
    const/16 v2, 0x39

    .line 476
    move-object/from16 v60, v0

    .line 478
    const/16 v0, 0x39

    .line 480
    invoke-direct {v1, v2, v0, v3, v3}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 483
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 485
    const/16 v2, 0x25

    .line 487
    move-object/from16 v61, v1

    .line 489
    const/16 v1, 0x26

    .line 491
    invoke-direct {v0, v2, v1, v3, v3}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 494
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 496
    const/16 v2, 0x4b

    .line 498
    const/16 v3, 0x4f

    .line 500
    move-object/from16 v62, v0

    .line 502
    move-object/from16 v20, v4

    .line 504
    const/16 v0, 0x57

    .line 506
    const/16 v4, 0x58

    .line 508
    invoke-direct {v1, v2, v3, v0, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 511
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 513
    const/16 v2, 0x54

    .line 515
    const/16 v3, 0x54

    .line 517
    const/4 v4, -0x1

    .line 518
    invoke-direct {v0, v2, v3, v4, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 521
    new-instance v2, Landroidx/core/text/util/a$a;

    .line 523
    const/16 v3, 0x16

    .line 525
    move-object/from16 v47, v0

    .line 527
    const/16 v0, 0x18

    .line 529
    move-object/from16 v53, v1

    .line 531
    const/16 v1, 0x14

    .line 533
    invoke-direct {v2, v3, v0, v1, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 536
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 538
    const/4 v1, 0x6

    .line 539
    const/16 v3, 0x9

    .line 541
    invoke-direct {v0, v1, v3, v4, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 544
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 546
    const/4 v3, 0x5

    .line 547
    move-object/from16 v17, v0

    .line 549
    const/4 v0, 0x5

    .line 550
    invoke-direct {v1, v3, v0, v4, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 553
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 555
    const/16 v3, 0x62

    .line 557
    move-object/from16 v19, v1

    .line 559
    const/16 v1, 0x63

    .line 561
    invoke-direct {v0, v3, v1, v4, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 564
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 566
    const/16 v3, 0x35

    .line 568
    move-object/from16 v16, v0

    .line 570
    const/16 v0, 0x36

    .line 572
    invoke-direct {v1, v3, v0, v4, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 575
    new-instance v0, Landroidx/core/text/util/a$a;

    .line 577
    const/16 v3, 0x18

    .line 579
    move-object/from16 v21, v1

    .line 581
    const/16 v1, 0x1a

    .line 583
    invoke-direct {v0, v3, v1, v4, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 586
    new-instance v1, Landroidx/core/text/util/a$a;

    .line 588
    const/16 v3, 0x52

    .line 590
    move-object/from16 v63, v0

    .line 592
    const/16 v0, 0x53

    .line 594
    invoke-direct {v1, v3, v0, v4, v4}, Landroidx/core/text/util/a$a;-><init>(IIII)V

    .line 597
    move-object/from16 v0, v53

    .line 599
    move-object/from16 v53, v2

    .line 601
    move-object v2, v10

    .line 602
    move-object/from16 v10, v24

    .line 604
    move-object/from16 v24, v51

    .line 606
    move-object/from16 v51, v0

    .line 608
    move-object/from16 v0, v43

    .line 610
    move-object/from16 v43, v32

    .line 612
    move-object/from16 v32, v0

    .line 614
    move-object/from16 v3, v28

    .line 616
    move-object/from16 v4, v31

    .line 618
    move-object/from16 v26, v40

    .line 620
    move-object/from16 v31, v42

    .line 622
    move-object/from16 v28, v44

    .line 624
    move-object/from16 v34, v48

    .line 626
    move-object/from16 v40, v54

    .line 628
    move-object/from16 v42, v56

    .line 630
    move-object/from16 v48, v60

    .line 632
    const/4 v0, 0x2

    .line 633
    move-object/from16 v56, v16

    .line 635
    move-object/from16 v54, v17

    .line 637
    move-object/from16 v44, v20

    .line 639
    move-object/from16 v20, v22

    .line 641
    move-object/from16 v17, v27

    .line 643
    move-object/from16 v22, v36

    .line 645
    move-object/from16 v36, v38

    .line 647
    move-object/from16 v27, v41

    .line 649
    move-object/from16 v38, v52

    .line 651
    move-object/from16 v41, v57

    .line 653
    move-object/from16 v16, v7

    .line 655
    move-object/from16 v7, v18

    .line 657
    move-object/from16 v57, v21

    .line 659
    move-object/from16 v18, v29

    .line 661
    move-object/from16 v21, v33

    .line 663
    move-object/from16 v29, v46

    .line 665
    move-object/from16 v52, v47

    .line 667
    move-object/from16 v33, v49

    .line 669
    move-object/from16 v47, v58

    .line 671
    move-object/from16 v46, v59

    .line 673
    move-object/from16 v49, v61

    .line 675
    move-object/from16 v58, v63

    .line 677
    move-object/from16 v59, v1

    .line 679
    move-object/from16 v1, v25

    .line 681
    move-object/from16 v25, v39

    .line 683
    move-object/from16 v39, v55

    .line 685
    move-object/from16 v55, v19

    .line 687
    move-object/from16 v19, v30

    .line 689
    move-object/from16 v30, v45

    .line 691
    move-object/from16 v45, v23

    .line 693
    move-object/from16 v23, v35

    .line 695
    move-object/from16 v35, v37

    .line 697
    move-object/from16 v37, v50

    .line 699
    move-object/from16 v50, v62

    .line 701
    filled-new-array/range {v1 .. v59}, [Landroidx/core/text/util/a$a;

    .line 704
    move-result-object v1

    .line 705
    sput-object v1, Landroidx/core/text/util/a;->f:[Landroidx/core/text/util/a$a;

    .line 707
    const-string v1, "[^,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]+(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)"

    .line 709
    invoke-static {v1, v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 712
    move-result-object v1

    .line 713
    sput-object v1, Landroidx/core/text/util/a;->l:Ljava/util/regex/Pattern;

    .line 715
    const-string v1, "(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?)(?:-(?:one|[0-9]+([a-z](?=[^a-z]|$)|st|nd|rd|th)?))*(?=[,\"\'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)"

    .line 717
    invoke-static {v1, v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 720
    move-result-object v1

    .line 721
    sput-object v1, Landroidx/core/text/util/a;->q:Ljava/util/regex/Pattern;

    .line 723
    const-string v1, "(?:(ak|alaska)|(al|alabama)|(ar|arkansas)|(as|american[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+samoa)|(az|arizona)|(ca|california)|(co|colorado)|(ct|connecticut)|(dc|district[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+of[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+columbia)|(de|delaware)|(fl|florida)|(fm|federated[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+states[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+of[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+micronesia)|(ga|georgia)|(gu|guam)|(hi|hawaii)|(ia|iowa)|(id|idaho)|(il|illinois)|(in|indiana)|(ks|kansas)|(ky|kentucky)|(la|louisiana)|(ma|massachusetts)|(md|maryland)|(me|maine)|(mh|marshall[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+islands)|(mi|michigan)|(mn|minnesota)|(mo|missouri)|(mp|northern[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+mariana[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+islands)|(ms|mississippi)|(mt|montana)|(nc|north[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+carolina)|(nd|north[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+dakota)|(ne|nebraska)|(nh|new[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+hampshire)|(nj|new[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+jersey)|(nm|new[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+mexico)|(nv|nevada)|(ny|new[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+york)|(oh|ohio)|(ok|oklahoma)|(or|oregon)|(pa|pennsylvania)|(pr|puerto[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+rico)|(pw|palau)|(ri|rhode[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+island)|(sc|south[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+carolina)|(sd|south[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+dakota)|(tn|tennessee)|(tx|texas)|(ut|utah)|(va|virginia)|(vi|virgin[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+islands)|(vt|vermont)|(wa|washington)|(wi|wisconsin)|(wv|west[\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000]+virginia)|(wy|wyoming))(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)"

    .line 725
    invoke-static {v1, v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 728
    move-result-object v1

    .line 729
    sput-object v1, Landroidx/core/text/util/a;->r:Ljava/util/regex/Pattern;

    .line 731
    const-string v1, "(?:alley|annex|arcade|ave[.]?|avenue|alameda|bayou|beach|bend|bluffs?|bottom|boulevard|branch|bridge|brooks?|burgs?|bypass|broadway|camino|camp|canyon|cape|causeway|centers?|circles?|cliffs?|club|common|corners?|course|courts?|coves?|creek|crescent|crest|crossing|crossroad|curve|circulo|dale|dam|divide|drives?|estates?|expressway|extensions?|falls?|ferry|fields?|flats?|fords?|forest|forges?|forks?|fort|freeway|gardens?|gateway|glens?|greens?|groves?|harbors?|haven|heights|highway|hills?|hollow|inlet|islands?|isle|junctions?|keys?|knolls?|lakes?|land|landing|lane|lights?|loaf|locks?|lodge|loop|mall|manors?|meadows?|mews|mills?|mission|motorway|mount|mountains?|neck|orchard|oval|overpass|parks?|parkways?|pass|passage|path|pike|pines?|plains?|plaza|points?|ports?|prairie|privada|radial|ramp|ranch|rapids?|rd[.]?|rest|ridges?|river|roads?|route|row|rue|run|shoals?|shores?|skyway|springs?|spurs?|squares?|station|stravenue|stream|st[.]?|streets?|summit|speedway|terrace|throughway|trace|track|trafficway|trail|tunnel|turnpike|underpass|unions?|valleys?|viaduct|views?|villages?|ville|vista|walks?|wall|ways?|wells?|xing|xrd)(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)"

    .line 733
    invoke-static {v1, v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 736
    move-result-object v1

    .line 737
    sput-object v1, Landroidx/core/text/util/a;->s:Ljava/util/regex/Pattern;

    .line 739
    const-string v1, "([0-9]+)(st|nd|rd|th)"

    .line 741
    invoke-static {v1, v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 744
    move-result-object v1

    .line 745
    sput-object v1, Landroidx/core/text/util/a;->t:Ljava/util/regex/Pattern;

    .line 747
    const-string v1, "(?:[0-9]{5}(?:-[0-9]{4})?)(?=[,*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029]|$)"

    .line 749
    invoke-static {v1, v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;I)Ljava/util/regex/Pattern;

    .line 752
    move-result-object v0

    .line 753
    sput-object v0, Landroidx/core/text/util/a;->u:Ljava/util/regex/Pattern;

    .line 755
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

.method private static a(Ljava/lang/String;Ljava/util/regex/MatchResult;)I
    .locals 13

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/regex/MatchResult;->end()I

    .line 4
    move-result p1

    .line 5
    sget-object v0, Landroidx/core/text/util/a;->l:Ljava/util/regex/Pattern;

    .line 7
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 10
    move-result-object v0

    .line 11
    const/4 v1, -0x1

    .line 12
    const/4 v2, 0x1

    .line 13
    const/4 v3, 0x0

    .line 14
    const-string v4, ""

    .line 16
    move v9, v1

    .line 17
    move v10, v9

    .line 18
    move v5, v2

    .line 19
    move v6, v5

    .line 20
    move v7, v6

    .line 21
    move v8, v3

    .line 22
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 25
    move-result v11

    .line 26
    if-ge p1, v11, :cond_e

    .line 28
    invoke-virtual {v0, p1}, Ljava/util/regex/Matcher;->find(I)Z

    .line 31
    move-result v11

    .line 32
    if-nez v11, :cond_0

    .line 34
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 37
    move-result p0

    .line 38
    :goto_1
    neg-int p0, p0

    .line 39
    return p0

    .line 40
    :cond_0
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    .line 43
    move-result v11

    .line 44
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    .line 47
    move-result v12

    .line 48
    sub-int/2addr v11, v12

    .line 49
    const/16 v12, 0x19

    .line 51
    if-le v11, v12, :cond_1

    .line 53
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    .line 56
    move-result p0

    .line 57
    goto :goto_1

    .line 58
    :cond_1
    :goto_2
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    .line 61
    move-result v11

    .line 62
    if-ge p1, v11, :cond_3

    .line 64
    add-int/lit8 v11, p1, 0x1

    .line 66
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 69
    move-result p1

    .line 70
    const-string v12, "\n\u000b\u000c\r\u0085\u2028\u2029"

    .line 72
    invoke-virtual {v12, p1}, Ljava/lang/String;->indexOf(I)I

    .line 75
    move-result p1

    .line 76
    if-eq p1, v1, :cond_2

    .line 78
    add-int/lit8 v5, v5, 0x1

    .line 80
    :cond_2
    move p1, v11

    .line 81
    goto :goto_2

    .line 82
    :cond_3
    const/4 v11, 0x5

    .line 83
    if-le v5, v11, :cond_4

    .line 85
    goto/16 :goto_5

    .line 87
    :cond_4
    add-int/2addr v6, v2

    .line 88
    const/16 v12, 0xe

    .line 90
    if-le v6, v12, :cond_5

    .line 92
    goto/16 :goto_5

    .line 94
    :cond_5
    invoke-static {p0, p1}, Landroidx/core/text/util/a;->h(Ljava/lang/String;I)Ljava/util/regex/MatchResult;

    .line 97
    move-result-object v12

    .line 98
    if-eqz v12, :cond_7

    .line 100
    if-eqz v7, :cond_6

    .line 102
    if-le v5, v2, :cond_6

    .line 104
    neg-int p0, p1

    .line 105
    return p0

    .line 106
    :cond_6
    if-ne v9, v1, :cond_d

    .line 108
    move v9, p1

    .line 109
    goto :goto_4

    .line 110
    :cond_7
    invoke-virtual {v0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 113
    move-result-object v7

    .line 114
    invoke-static {v7}, Landroidx/core/text/util/a;->d(Ljava/lang/String;)Z

    .line 117
    move-result v7

    .line 118
    if-eqz v7, :cond_9

    .line 120
    move v8, v2

    .line 121
    :cond_8
    :goto_3
    move v7, v3

    .line 122
    goto :goto_4

    .line 123
    :cond_9
    if-ne v6, v11, :cond_a

    .line 125
    if-nez v8, :cond_a

    .line 127
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    .line 130
    move-result p1

    .line 131
    goto :goto_5

    .line 132
    :cond_a
    if-eqz v8, :cond_8

    .line 134
    const/4 v7, 0x4

    .line 135
    if-le v6, v7, :cond_8

    .line 137
    invoke-static {p0, p1}, Landroidx/core/text/util/a;->i(Ljava/lang/String;I)Ljava/util/regex/MatchResult;

    .line 140
    move-result-object p1

    .line 141
    if-eqz p1, :cond_8

    .line 143
    const-string v7, "et"

    .line 145
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 148
    move-result v4

    .line 149
    if-eqz v4, :cond_b

    .line 151
    invoke-interface {p1, v3}, Ljava/util/regex/MatchResult;->group(I)Ljava/lang/String;

    .line 154
    move-result-object v4

    .line 155
    const-string v7, "al"

    .line 157
    invoke-virtual {v4, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 160
    move-result v4

    .line 161
    if-eqz v4, :cond_b

    .line 163
    invoke-interface {p1}, Ljava/util/regex/MatchResult;->end()I

    .line 166
    move-result p1

    .line 167
    goto :goto_5

    .line 168
    :cond_b
    sget-object v4, Landroidx/core/text/util/a;->l:Ljava/util/regex/Pattern;

    .line 170
    invoke-virtual {v4, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 173
    move-result-object v4

    .line 174
    invoke-interface {p1}, Ljava/util/regex/MatchResult;->end()I

    .line 177
    move-result v7

    .line 178
    invoke-virtual {v4, v7}, Ljava/util/regex/Matcher;->find(I)Z

    .line 181
    move-result v7

    .line 182
    if-eqz v7, :cond_c

    .line 184
    invoke-virtual {v4, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 187
    move-result-object v7

    .line 188
    invoke-static {v7, p1}, Landroidx/core/text/util/a;->g(Ljava/lang/String;Ljava/util/regex/MatchResult;)Z

    .line 191
    move-result p1

    .line 192
    if-eqz p1, :cond_8

    .line 194
    invoke-virtual {v4}, Ljava/util/regex/Matcher;->end()I

    .line 197
    move-result p0

    .line 198
    return p0

    .line 199
    :cond_c
    invoke-interface {p1}, Ljava/util/regex/MatchResult;->end()I

    .line 202
    move-result v10

    .line 203
    goto :goto_3

    .line 204
    :cond_d
    :goto_4
    invoke-virtual {v0, v3}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 207
    move-result-object v4

    .line 208
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    .line 211
    move-result p1

    .line 212
    goto/16 :goto_0

    .line 214
    :cond_e
    :goto_5
    if-lez v10, :cond_f

    .line 216
    return v10

    .line 217
    :cond_f
    if-lez v9, :cond_10

    .line 219
    goto :goto_6

    .line 220
    :cond_10
    move v9, p1

    .line 221
    :goto_6
    neg-int p0, v9

    .line 222
    return p0
.end method

.method private static b(Ljava/lang/String;)Z
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    move v2, v1

    .line 4
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 7
    move-result v3

    .line 8
    if-ge v1, v3, :cond_1

    .line 10
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 13
    move-result v3

    .line 14
    invoke-static {v3}, Ljava/lang/Character;->isDigit(C)Z

    .line 17
    move-result v3

    .line 18
    if-eqz v3, :cond_0

    .line 20
    add-int/lit8 v2, v2, 0x1

    .line 22
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    const/4 v1, 0x5

    .line 26
    if-le v2, v1, :cond_2

    .line 28
    return v0

    .line 29
    :cond_2
    sget-object v1, Landroidx/core/text/util/a;->t:Ljava/util/regex/Pattern;

    .line 31
    invoke-virtual {v1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 38
    move-result v1

    .line 39
    const/4 v2, 0x1

    .line 40
    if-eqz v1, :cond_a

    .line 42
    invoke-virtual {p0, v2}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 45
    move-result-object v1

    .line 46
    invoke-static {v1}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_3

    .line 52
    return v0

    .line 53
    :cond_3
    const/4 v0, 0x2

    .line 54
    invoke-virtual {p0, v0}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 57
    move-result-object p0

    .line 58
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    .line 61
    move-result-object v3

    .line 62
    invoke-virtual {p0, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 65
    move-result-object p0

    .line 66
    rem-int/lit8 v3, v1, 0xa

    .line 68
    const-string v4, "th"

    .line 70
    if-eq v3, v2, :cond_8

    .line 72
    if-eq v3, v0, :cond_6

    .line 74
    const/4 v0, 0x3

    .line 75
    if-eq v3, v0, :cond_4

    .line 77
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 80
    move-result p0

    .line 81
    return p0

    .line 82
    :cond_4
    rem-int/lit8 v1, v1, 0x64

    .line 84
    const/16 v0, 0xd

    .line 86
    if-ne v1, v0, :cond_5

    .line 88
    goto :goto_1

    .line 89
    :cond_5
    const-string v4, "rd"

    .line 91
    :goto_1
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 94
    move-result p0

    .line 95
    return p0

    .line 96
    :cond_6
    rem-int/lit8 v1, v1, 0x64

    .line 98
    const/16 v0, 0xc

    .line 100
    if-ne v1, v0, :cond_7

    .line 102
    goto :goto_2

    .line 103
    :cond_7
    const-string v4, "nd"

    .line 105
    :goto_2
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 108
    move-result p0

    .line 109
    return p0

    .line 110
    :cond_8
    rem-int/lit8 v1, v1, 0x64

    .line 112
    const/16 v0, 0xb

    .line 114
    if-ne v1, v0, :cond_9

    .line 116
    goto :goto_3

    .line 117
    :cond_9
    const-string v4, "st"

    .line 119
    :goto_3
    invoke-virtual {p0, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 122
    move-result p0

    .line 123
    return p0

    .line 124
    :cond_a
    return v2
.end method

.method static c(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/core/text/util/a;->q:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    invoke-virtual {v0, v2}, Ljava/util/regex/Matcher;->find(I)Z

    .line 12
    move-result v2

    .line 13
    if-eqz v2, :cond_2

    .line 15
    invoke-virtual {v0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 18
    move-result-object v2

    .line 19
    invoke-static {v2}, Landroidx/core/text/util/a;->b(Ljava/lang/String;)Z

    .line 22
    move-result v2

    .line 23
    if-eqz v2, :cond_1

    .line 25
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->start()I

    .line 28
    move-result v2

    .line 29
    invoke-static {p0, v0}, Landroidx/core/text/util/a;->a(Ljava/lang/String;Ljava/util/regex/MatchResult;)I

    .line 32
    move-result v3

    .line 33
    if-lez v3, :cond_0

    .line 35
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 38
    move-result-object p0

    .line 39
    return-object p0

    .line 40
    :cond_0
    neg-int v2, v3

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->end()I

    .line 45
    move-result v2

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    const/4 p0, 0x0

    .line 48
    return-object p0
.end method

.method public static d(Ljava/lang/String;)Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/core/text/util/a;->s:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static e(Ljava/lang/String;)Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/core/text/util/a;->u:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 6
    move-result-object p0

    .line 7
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->matches()Z

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static f(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p1, v0}, Landroidx/core/text/util/a;->i(Ljava/lang/String;I)Ljava/util/regex/MatchResult;

    .line 5
    move-result-object p1

    .line 6
    invoke-static {p0, p1}, Landroidx/core/text/util/a;->g(Ljava/lang/String;Ljava/util/regex/MatchResult;)Z

    .line 9
    move-result p0

    .line 10
    return p0
.end method

.method private static g(Ljava/lang/String;Ljava/util/regex/MatchResult;)Z
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_2

    .line 4
    :cond_0
    invoke-interface {p1}, Ljava/util/regex/MatchResult;->groupCount()I

    .line 7
    move-result v0

    .line 8
    :goto_0
    if-lez v0, :cond_2

    .line 10
    add-int/lit8 v1, v0, -0x1

    .line 12
    invoke-interface {p1, v0}, Ljava/util/regex/MatchResult;->group(I)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    move v0, v1

    .line 19
    goto :goto_1

    .line 20
    :cond_1
    move v0, v1

    .line 21
    goto :goto_0

    .line 22
    :cond_2
    :goto_1
    sget-object p1, Landroidx/core/text/util/a;->u:Ljava/util/regex/Pattern;

    .line 24
    invoke-virtual {p1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 27
    move-result-object p1

    .line 28
    invoke-virtual {p1}, Ljava/util/regex/Matcher;->matches()Z

    .line 31
    move-result p1

    .line 32
    if-eqz p1, :cond_3

    .line 34
    sget-object p1, Landroidx/core/text/util/a;->f:[Landroidx/core/text/util/a$a;

    .line 36
    aget-object p1, p1, v0

    .line 38
    invoke-virtual {p1, p0}, Landroidx/core/text/util/a$a;->a(Ljava/lang/String;)Z

    .line 41
    move-result p0

    .line 42
    if-eqz p0, :cond_3

    .line 44
    const/4 p0, 0x1

    .line 45
    return p0

    .line 46
    :cond_3
    :goto_2
    const/4 p0, 0x0

    .line 47
    return p0
.end method

.method public static h(Ljava/lang/String;I)Ljava/util/regex/MatchResult;
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-lez p1, :cond_0

    .line 4
    add-int/lit8 v1, p1, -0x1

    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 9
    move-result v1

    .line 10
    const-string v2, ":,\"\'\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029"

    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/String;->indexOf(I)I

    .line 15
    move-result v1

    .line 16
    const/4 v2, -0x1

    .line 17
    if-ne v1, v2, :cond_0

    .line 19
    return-object v0

    .line 20
    :cond_0
    sget-object v1, Landroidx/core/text/util/a;->q:Ljava/util/regex/Pattern;

    .line 22
    invoke-virtual {v1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 29
    move-result p0

    .line 30
    invoke-virtual {v1, p1, p0}, Ljava/util/regex/Matcher;->region(II)Ljava/util/regex/Matcher;

    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->lookingAt()Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_1

    .line 40
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->toMatchResult()Ljava/util/regex/MatchResult;

    .line 43
    move-result-object p0

    .line 44
    const/4 p1, 0x0

    .line 45
    invoke-interface {p0, p1}, Ljava/util/regex/MatchResult;->group(I)Ljava/lang/String;

    .line 48
    move-result-object p1

    .line 49
    invoke-static {p1}, Landroidx/core/text/util/a;->b(Ljava/lang/String;)Z

    .line 52
    move-result p1

    .line 53
    if-eqz p1, :cond_1

    .line 55
    return-object p0

    .line 56
    :cond_1
    return-object v0
.end method

.method public static i(Ljava/lang/String;I)Ljava/util/regex/MatchResult;
    .locals 3
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-lez p1, :cond_0

    .line 4
    add-int/lit8 v1, p1, -0x1

    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 9
    move-result v1

    .line 10
    const-string v2, ",*\u2022\t \u00a0\u1680\u2000\u2001\u2002\u2003\u2004\u2005\u2006\u2007\u2008\u2009\u200a\u202f\u205f\u3000\n\u000b\u000c\r\u0085\u2028\u2029"

    .line 12
    invoke-virtual {v2, v1}, Ljava/lang/String;->indexOf(I)I

    .line 15
    move-result v1

    .line 16
    const/4 v2, -0x1

    .line 17
    if-ne v1, v2, :cond_0

    .line 19
    return-object v0

    .line 20
    :cond_0
    sget-object v1, Landroidx/core/text/util/a;->r:Ljava/util/regex/Pattern;

    .line 22
    invoke-virtual {v1, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 29
    move-result p0

    .line 30
    invoke-virtual {v1, p1, p0}, Ljava/util/regex/Matcher;->region(II)Ljava/util/regex/Matcher;

    .line 33
    move-result-object p0

    .line 34
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->lookingAt()Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_1

    .line 40
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->toMatchResult()Ljava/util/regex/MatchResult;

    .line 43
    move-result-object p0

    .line 44
    return-object p0

    .line 45
    :cond_1
    return-object v0
.end method
