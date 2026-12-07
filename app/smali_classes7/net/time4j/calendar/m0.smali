.class public Lnet/time4j/calendar/m0;
.super Ljava/lang/Object;
.source "SexagesimalName.java"

# interfaces
.implements Ljava/lang/Comparable;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/calendar/m0$a;,
        Lnet/time4j/calendar/m0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lnet/time4j/calendar/m0;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field private static final a:[Ljava/lang/String;

.field private static final b:[Ljava/lang/String;

.field private static final c:[Ljava/lang/String;

.field private static final d:[Ljava/lang/String;

.field private static final e:[Ljava/lang/String;

.field private static final f:[Ljava/lang/String;

.field private static final g:[Ljava/lang/String;

.field private static final h:[Ljava/lang/String;

.field private static final i:[Ljava/lang/String;

.field private static final j:[Ljava/lang/String;

.field private static final k:[Ljava/lang/String;

.field private static final l:[Ljava/lang/String;

.field private static final m:[Lnet/time4j/calendar/m0;

.field private static final n:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "[",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final p:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final serialVersionUID:J = -0x3f3c89f2788f42b5L


# instance fields
.field private final number:I


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .prologue
    .line 1
    const-string v8, "ren"

    .line 3
    const-string v9, "gui"

    .line 5
    const-string v0, "jia"

    .line 7
    const-string v1, "yi"

    .line 9
    const-string v2, "bing"

    .line 11
    const-string v3, "ding"

    .line 13
    const-string v4, "wu"

    .line 15
    const-string v5, "ji"

    .line 17
    const-string v6, "geng"

    .line 19
    const-string v7, "xin"

    .line 21
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lnet/time4j/calendar/m0;->a:[Ljava/lang/String;

    .line 27
    const-string v9, "r\u00e9n"

    .line 29
    const-string v10, "gu\u01d0"

    .line 31
    const-string v1, "ji\u01ce"

    .line 33
    const-string v2, "y\u01d0"

    .line 35
    const-string v3, "b\u01d0ng"

    .line 37
    const-string v4, "d\u012bng"

    .line 39
    const-string v5, "w\u00f9"

    .line 41
    const-string v6, "j\u01d0"

    .line 43
    const-string v7, "g\u0113ng"

    .line 45
    const-string v8, "x\u012bn"

    .line 47
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 50
    move-result-object v0

    .line 51
    sput-object v0, Lnet/time4j/calendar/m0;->b:[Ljava/lang/String;

    .line 53
    const-string v9, "\u58ec"

    .line 55
    const-string v10, "\u7678"

    .line 57
    const-string v1, "\u7532"

    .line 59
    const-string v2, "\u4e59"

    .line 61
    const-string v3, "\u4e19"

    .line 63
    const-string v4, "\u4e01"

    .line 65
    const-string v5, "\u620a"

    .line 67
    const-string v6, "\u5df1"

    .line 69
    const-string v7, "\u5e9a"

    .line 71
    const-string v8, "\u8f9b"

    .line 73
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 76
    move-result-object v0

    .line 77
    sput-object v0, Lnet/time4j/calendar/m0;->c:[Ljava/lang/String;

    .line 79
    const-string v9, "\uc784"

    .line 81
    const-string v10, "\uacc4"

    .line 83
    const-string v1, "\uac11"

    .line 85
    const-string v2, "\uc744"

    .line 87
    const-string v3, "\ubcd1"

    .line 89
    const-string v4, "\uc815"

    .line 91
    const-string v5, "\ubb34"

    .line 93
    const-string v6, "\uae30"

    .line 95
    const-string v7, "\uacbd"

    .line 97
    const-string v8, "\uc2e0"

    .line 99
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 102
    move-result-object v0

    .line 103
    sput-object v0, Lnet/time4j/calendar/m0;->d:[Ljava/lang/String;

    .line 105
    const-string v9, "nh\u00e2m"

    .line 107
    const-string v10, "qu\u00fd"

    .line 109
    const-string v1, "gi\u00e1p"

    .line 111
    const-string v2, "\u1ea5t"

    .line 113
    const-string v3, "b\u00ednh"

    .line 115
    const-string v4, "\u0111inh"

    .line 117
    const-string v5, "m\u1eadu"

    .line 119
    const-string v6, "k\u1ef7"

    .line 121
    const-string v7, "canh"

    .line 123
    const-string v8, "t\u00e2n"

    .line 125
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 128
    move-result-object v0

    .line 129
    sput-object v0, Lnet/time4j/calendar/m0;->e:[Ljava/lang/String;

    .line 131
    const-string v9, "\u0416\u044d\u043d\u044c"

    .line 133
    const-string v10, "\u0413\u0443\u0439"

    .line 135
    const-string v1, "\u0426\u0437\u044f"

    .line 137
    const-string v2, "\u0418"

    .line 139
    const-string v3, "\u0411\u0438\u043d"

    .line 141
    const-string v4, "\u0414\u0438\u043d"

    .line 143
    const-string v5, "\u0423"

    .line 145
    const-string v6, "\u0426\u0437\u0438"

    .line 147
    const-string v7, "\u0413\u044d\u043d"

    .line 149
    const-string v8, "\u0421\u0438\u043d\u044c"

    .line 151
    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    .line 154
    move-result-object v0

    .line 155
    sput-object v0, Lnet/time4j/calendar/m0;->f:[Ljava/lang/String;

    .line 157
    const-string v11, "xu"

    .line 159
    const-string v12, "hai"

    .line 161
    const-string v1, "zi"

    .line 163
    const-string v2, "chou"

    .line 165
    const-string v3, "yin"

    .line 167
    const-string v4, "mao"

    .line 169
    const-string v5, "chen"

    .line 171
    const-string v6, "si"

    .line 173
    const-string v7, "wu"

    .line 175
    const-string v8, "wei"

    .line 177
    const-string v9, "shen"

    .line 179
    const-string v10, "you"

    .line 181
    filled-new-array/range {v1 .. v12}, [Ljava/lang/String;

    .line 184
    move-result-object v0

    .line 185
    sput-object v0, Lnet/time4j/calendar/m0;->g:[Ljava/lang/String;

    .line 187
    const-string v11, "x\u016b"

    .line 189
    const-string v12, "h\u00e0i"

    .line 191
    const-string v1, "z\u01d0"

    .line 193
    const-string v2, "ch\u01d2u"

    .line 195
    const-string v3, "y\u00edn"

    .line 197
    const-string v4, "m\u01ceo"

    .line 199
    const-string v5, "ch\u00e9n"

    .line 201
    const-string v6, "s\u00ec"

    .line 203
    const-string v7, "w\u01d4"

    .line 205
    const-string v8, "w\u00e8i"

    .line 207
    const-string v9, "sh\u0113n"

    .line 209
    const-string v10, "y\u01d2u"

    .line 211
    filled-new-array/range {v1 .. v12}, [Ljava/lang/String;

    .line 214
    move-result-object v0

    .line 215
    sput-object v0, Lnet/time4j/calendar/m0;->h:[Ljava/lang/String;

    .line 217
    const-string v11, "\u620c"

    .line 219
    const-string v12, "\u4ea5"

    .line 221
    const-string v1, "\u5b50"

    .line 223
    const-string v2, "\u4e11"

    .line 225
    const-string v3, "\u5bc5"

    .line 227
    const-string v4, "\u536f"

    .line 229
    const-string v5, "\u8fb0"

    .line 231
    const-string v6, "\u5df3"

    .line 233
    const-string v7, "\u5348"

    .line 235
    const-string v8, "\u672a"

    .line 237
    const-string v9, "\u7533"

    .line 239
    const-string v10, "\u9149"

    .line 241
    filled-new-array/range {v1 .. v12}, [Ljava/lang/String;

    .line 244
    move-result-object v0

    .line 245
    sput-object v0, Lnet/time4j/calendar/m0;->i:[Ljava/lang/String;

    .line 247
    const-string v11, "\uc220"

    .line 249
    const-string v12, "\ud574"

    .line 251
    const-string v1, "\uc790"

    .line 253
    const-string v2, "\ucd95"

    .line 255
    const-string v3, "\uc778"

    .line 257
    const-string v4, "\ubb18"

    .line 259
    const-string v5, "\uc9c4"

    .line 261
    const-string v6, "\uc0ac"

    .line 263
    const-string v7, "\uc624"

    .line 265
    const-string v8, "\ubbf8"

    .line 267
    const-string v9, "\uc2e0"

    .line 269
    const-string v10, "\uc720"

    .line 271
    filled-new-array/range {v1 .. v12}, [Ljava/lang/String;

    .line 274
    move-result-object v0

    .line 275
    sput-object v0, Lnet/time4j/calendar/m0;->j:[Ljava/lang/String;

    .line 277
    const-string v11, "tu\u1ea5t"

    .line 279
    const-string v12, "h\u1ee3i"

    .line 281
    const-string v1, "t\u00ed"

    .line 283
    const-string v2, "s\u1eedu"

    .line 285
    const-string v3, "d\u1ea7n"

    .line 287
    const-string v4, "m\u00e3o"

    .line 289
    const-string v5, "th\u00ecn"

    .line 291
    const-string v6, "t\u1ecb"

    .line 293
    const-string v7, "ng\u1ecd"

    .line 295
    const-string v8, "m\u00f9i"

    .line 297
    const-string v9, "th\u00e2n"

    .line 299
    const-string v10, "d\u1eadu"

    .line 301
    filled-new-array/range {v1 .. v12}, [Ljava/lang/String;

    .line 304
    move-result-object v0

    .line 305
    sput-object v0, Lnet/time4j/calendar/m0;->k:[Ljava/lang/String;

    .line 307
    const-string v11, "\u0421\u044e\u0439"

    .line 309
    const-string v12, "\u0425\u0430\u0439"

    .line 311
    const-string v1, "\u0426\u0437\u044b"

    .line 313
    const-string v2, "\u0427\u043e\u0443"

    .line 315
    const-string v3, "\u0418\u043d\u044c"

    .line 317
    const-string v4, "\u041c\u0430\u043e"

    .line 319
    const-string v5, "\u0427\u044d\u043d\u044c"

    .line 321
    const-string v6, "\u0421\u044b"

    .line 323
    const-string v7, "\u0423"

    .line 325
    const-string v8, "\u0412\u044d\u0439"

    .line 327
    const-string v9, "\u0428\u044d\u043d\u044c"

    .line 329
    const-string v10, "\u042e"

    .line 331
    filled-new-array/range {v1 .. v12}, [Ljava/lang/String;

    .line 334
    move-result-object v0

    .line 335
    sput-object v0, Lnet/time4j/calendar/m0;->l:[Ljava/lang/String;

    .line 337
    const/16 v0, 0x3c

    .line 339
    new-array v1, v0, [Lnet/time4j/calendar/m0;

    .line 341
    const/4 v2, 0x0

    .line 342
    :goto_0
    if-ge v2, v0, :cond_0

    .line 344
    new-instance v3, Lnet/time4j/calendar/m0;

    .line 346
    add-int/lit8 v4, v2, 0x1

    .line 348
    invoke-direct {v3, v4}, Lnet/time4j/calendar/m0;-><init>(I)V

    .line 351
    aput-object v3, v1, v2

    .line 353
    move v2, v4

    .line 354
    goto :goto_0

    .line 355
    :cond_0
    sput-object v1, Lnet/time4j/calendar/m0;->m:[Lnet/time4j/calendar/m0;

    .line 357
    new-instance v0, Ljava/util/HashMap;

    .line 359
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 362
    sget-object v1, Lnet/time4j/calendar/m0;->a:[Ljava/lang/String;

    .line 364
    const-string v2, "root"

    .line 366
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 369
    sget-object v1, Lnet/time4j/calendar/m0;->c:[Ljava/lang/String;

    .line 371
    const-string v3, "zh"

    .line 373
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    const-string v4, "ja"

    .line 378
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 381
    sget-object v1, Lnet/time4j/calendar/m0;->d:[Ljava/lang/String;

    .line 383
    const-string v5, "ko"

    .line 385
    invoke-virtual {v0, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 388
    sget-object v1, Lnet/time4j/calendar/m0;->e:[Ljava/lang/String;

    .line 390
    const-string v6, "vi"

    .line 392
    invoke-virtual {v0, v6, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 395
    sget-object v1, Lnet/time4j/calendar/m0;->f:[Ljava/lang/String;

    .line 397
    const-string v7, "ru"

    .line 399
    invoke-virtual {v0, v7, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 402
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 405
    move-result-object v0

    .line 406
    sput-object v0, Lnet/time4j/calendar/m0;->n:Ljava/util/Map;

    .line 408
    new-instance v0, Ljava/util/HashMap;

    .line 410
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 413
    sget-object v1, Lnet/time4j/calendar/m0;->g:[Ljava/lang/String;

    .line 415
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 418
    sget-object v1, Lnet/time4j/calendar/m0;->i:[Ljava/lang/String;

    .line 420
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 423
    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 426
    sget-object v1, Lnet/time4j/calendar/m0;->j:[Ljava/lang/String;

    .line 428
    invoke-virtual {v0, v5, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 431
    sget-object v1, Lnet/time4j/calendar/m0;->k:[Ljava/lang/String;

    .line 433
    invoke-virtual {v0, v6, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 436
    sget-object v1, Lnet/time4j/calendar/m0;->l:[Ljava/lang/String;

    .line 438
    invoke-virtual {v0, v7, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 441
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 444
    move-result-object v0

    .line 445
    sput-object v0, Lnet/time4j/calendar/m0;->o:Ljava/util/Map;

    .line 447
    new-instance v0, Ljava/util/HashSet;

    .line 449
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 452
    invoke-virtual {v0, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 455
    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 458
    invoke-virtual {v0, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 461
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 464
    move-result-object v0

    .line 465
    sput-object v0, Lnet/time4j/calendar/m0;->p:Ljava/util/Set;

    .line 467
    return-void
.end method

.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lnet/time4j/calendar/m0;->number:I

    .line 6
    return-void
.end method

.method static synthetic a()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/m0;->n:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method static synthetic b()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/m0;->b:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method static synthetic c()Ljava/util/Map;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/m0;->o:Ljava/util/Map;

    .line 3
    return-object v0
.end method

.method static synthetic d()[Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/calendar/m0;->h:[Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public static j(I)Lnet/time4j/calendar/m0;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-lt p0, v0, :cond_0

    .line 4
    const/16 v1, 0x3c

    .line 6
    if-gt p0, v1, :cond_0

    .line 8
    sget-object v1, Lnet/time4j/calendar/m0;->m:[Lnet/time4j/calendar/m0;

    .line 10
    sub-int/2addr p0, v0

    .line 11
    aget-object p0, v1, p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 16
    const-string v1, "Out of range: "

    .line 18
    invoke-static {v1, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 21
    move-result-object p0

    .line 22
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    throw v0
.end method

.method public static k(Lnet/time4j/calendar/m0$b;Lnet/time4j/calendar/m0$a;)Lnet/time4j/calendar/m0;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result v1

    .line 9
    add-int/lit8 v2, v0, 0x1

    .line 11
    sub-int/2addr v1, v0

    .line 12
    mul-int/lit8 v1, v1, 0x19

    .line 14
    const/16 v0, 0x3c

    .line 16
    invoke-static {v1, v0}, Lnet/time4j/base/c;->c(II)I

    .line 19
    move-result v0

    .line 20
    add-int/2addr v0, v2

    .line 21
    invoke-static {v0}, Lnet/time4j/calendar/m0;->j(I)Lnet/time4j/calendar/m0;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Lnet/time4j/calendar/m0;->h()Lnet/time4j/calendar/m0$b;

    .line 28
    move-result-object v1

    .line 29
    if-ne v1, p0, :cond_0

    .line 31
    invoke-virtual {v0}, Lnet/time4j/calendar/m0;->f()Lnet/time4j/calendar/m0$a;

    .line 34
    move-result-object p0

    .line 35
    if-ne p0, p1, :cond_0

    .line 37
    return-object v0

    .line 38
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 40
    const-string p1, "Invalid combination of stem and branch."

    .line 42
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 45
    throw p0
.end method

.method static l(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/util/Locale;Z)Lnet/time4j/calendar/m0;
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    invoke-virtual {v1}, Ljava/text/ParsePosition;->getIndex()I

    .line 10
    move-result v3

    .line 11
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 14
    move-result v4

    .line 15
    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 18
    move-result-object v5

    .line 19
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    .line 22
    move-result v5

    .line 23
    add-int/lit8 v6, v3, 0x1

    .line 25
    const/4 v7, 0x0

    .line 26
    if-ge v6, v4, :cond_0

    .line 28
    if-gez v3, :cond_1

    .line 30
    :cond_0
    move-object/from16 v16, v7

    .line 32
    goto/16 :goto_e

    .line 34
    :cond_1
    sget-object v8, Lnet/time4j/calendar/m0;->p:Ljava/util/Set;

    .line 36
    invoke-virtual {v2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 39
    move-result-object v9

    .line 40
    invoke-interface {v8, v9}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 43
    move-result v8

    .line 44
    const/4 v9, 0x0

    .line 45
    if-eqz v8, :cond_7

    .line 47
    invoke-static {}, Lnet/time4j/calendar/m0$b;->values()[Lnet/time4j/calendar/m0$b;

    .line 50
    move-result-object v4

    .line 51
    array-length v8, v4

    .line 52
    move v11, v9

    .line 53
    :goto_0
    if-ge v11, v8, :cond_3

    .line 55
    aget-object v12, v4, v11

    .line 57
    invoke-virtual {v12, v2}, Lnet/time4j/calendar/m0$b;->a(Ljava/util/Locale;)Ljava/lang/String;

    .line 60
    move-result-object v13

    .line 61
    invoke-virtual {v13, v9}, Ljava/lang/String;->charAt(I)C

    .line 64
    move-result v13

    .line 65
    invoke-interface {v0, v3}, Ljava/lang/CharSequence;->charAt(I)C

    .line 68
    move-result v14

    .line 69
    if-ne v13, v14, :cond_2

    .line 71
    goto :goto_1

    .line 72
    :cond_2
    add-int/lit8 v11, v11, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    move-object v12, v7

    .line 76
    :goto_1
    if-eqz v12, :cond_6

    .line 78
    invoke-static {}, Lnet/time4j/calendar/m0$a;->values()[Lnet/time4j/calendar/m0$a;

    .line 81
    move-result-object v4

    .line 82
    array-length v8, v4

    .line 83
    move v11, v9

    .line 84
    :goto_2
    if-ge v11, v8, :cond_5

    .line 86
    aget-object v13, v4, v11

    .line 88
    invoke-virtual {v13, v2}, Lnet/time4j/calendar/m0$a;->a(Ljava/util/Locale;)Ljava/lang/String;

    .line 91
    move-result-object v14

    .line 92
    invoke-virtual {v14, v9}, Ljava/lang/String;->charAt(I)C

    .line 95
    move-result v14

    .line 96
    invoke-interface {v0, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 99
    move-result v15

    .line 100
    if-ne v14, v15, :cond_4

    .line 102
    add-int/lit8 v3, v3, 0x2

    .line 104
    goto :goto_3

    .line 105
    :cond_4
    add-int/lit8 v11, v11, 0x1

    .line 107
    goto :goto_2

    .line 108
    :cond_5
    move-object v13, v7

    .line 109
    :goto_3
    move/from16 v18, v5

    .line 111
    move-object/from16 v16, v7

    .line 113
    goto/16 :goto_c

    .line 115
    :cond_6
    move/from16 v18, v5

    .line 117
    move-object v13, v7

    .line 118
    move-object/from16 v16, v13

    .line 120
    goto/16 :goto_c

    .line 122
    :cond_7
    :goto_4
    const/4 v8, -0x1

    .line 123
    if-ge v6, v4, :cond_9

    .line 125
    invoke-interface {v0, v6}, Ljava/lang/CharSequence;->charAt(I)C

    .line 128
    move-result v11

    .line 129
    const/16 v12, 0x2d

    .line 131
    if-ne v11, v12, :cond_8

    .line 133
    goto :goto_5

    .line 134
    :cond_8
    add-int/lit8 v6, v6, 0x1

    .line 136
    goto :goto_4

    .line 137
    :cond_9
    move v6, v8

    .line 138
    :goto_5
    if-ne v6, v8, :cond_a

    .line 140
    invoke-virtual {v1, v3}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 143
    return-object v7

    .line 144
    :cond_a
    invoke-static {}, Lnet/time4j/calendar/m0$b;->values()[Lnet/time4j/calendar/m0$b;

    .line 147
    move-result-object v8

    .line 148
    array-length v11, v8

    .line 149
    move-object v12, v7

    .line 150
    move v13, v9

    .line 151
    :goto_6
    if-ge v13, v11, :cond_f

    .line 153
    aget-object v14, v8, v13

    .line 155
    invoke-virtual {v14, v2}, Lnet/time4j/calendar/m0$b;->a(Ljava/util/Locale;)Ljava/lang/String;

    .line 158
    move-result-object v15

    .line 159
    move-object/from16 v16, v7

    .line 161
    move v7, v3

    .line 162
    :goto_7
    if-ge v7, v6, :cond_d

    .line 164
    sub-int v9, v7, v3

    .line 166
    invoke-interface {v0, v7}, Ljava/lang/CharSequence;->charAt(I)C

    .line 169
    move-result v18

    .line 170
    if-eqz v5, :cond_b

    .line 172
    invoke-static/range {v18 .. v18}, Lnet/time4j/calendar/m0;->o(C)C

    .line 175
    move-result v18

    .line 176
    :cond_b
    move/from16 v10, v18

    .line 178
    const/16 v19, 0x1

    .line 180
    move/from16 v18, v5

    .line 182
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 185
    move-result v5

    .line 186
    if-ge v9, v5, :cond_e

    .line 188
    invoke-virtual {v15, v9}, Ljava/lang/String;->charAt(I)C

    .line 191
    move-result v5

    .line 192
    if-ne v5, v10, :cond_e

    .line 194
    add-int/lit8 v9, v9, 0x1

    .line 196
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 199
    move-result v5

    .line 200
    if-ne v9, v5, :cond_c

    .line 202
    move-object v12, v14

    .line 203
    goto :goto_8

    .line 204
    :cond_c
    add-int/lit8 v7, v7, 0x1

    .line 206
    move/from16 v5, v18

    .line 208
    const/4 v9, 0x0

    .line 209
    goto :goto_7

    .line 210
    :cond_d
    move/from16 v18, v5

    .line 212
    const/16 v19, 0x1

    .line 214
    :cond_e
    :goto_8
    add-int/lit8 v13, v13, 0x1

    .line 216
    move-object/from16 v7, v16

    .line 218
    move/from16 v5, v18

    .line 220
    const/4 v9, 0x0

    .line 221
    goto :goto_6

    .line 222
    :cond_f
    move/from16 v18, v5

    .line 224
    move-object/from16 v16, v7

    .line 226
    const/16 v19, 0x1

    .line 228
    if-nez v12, :cond_11

    .line 230
    if-eqz p3, :cond_10

    .line 232
    if-nez v18, :cond_10

    .line 234
    add-int/lit8 v6, v6, 0x1

    .line 236
    if-ge v6, v4, :cond_10

    .line 238
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 240
    move/from16 v3, v19

    .line 242
    invoke-static {v0, v1, v2, v3}, Lnet/time4j/calendar/m0;->l(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/util/Locale;Z)Lnet/time4j/calendar/m0;

    .line 245
    move-result-object v0

    .line 246
    return-object v0

    .line 247
    :cond_10
    invoke-virtual {v1, v3}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 250
    return-object v16

    .line 251
    :cond_11
    invoke-static {}, Lnet/time4j/calendar/m0$a;->values()[Lnet/time4j/calendar/m0$a;

    .line 254
    move-result-object v5

    .line 255
    array-length v7, v5

    .line 256
    move-object/from16 v13, v16

    .line 258
    const/4 v9, 0x0

    .line 259
    :goto_9
    if-ge v9, v7, :cond_16

    .line 261
    aget-object v8, v5, v9

    .line 263
    invoke-virtual {v8, v2}, Lnet/time4j/calendar/m0$a;->a(Ljava/util/Locale;)Ljava/lang/String;

    .line 266
    move-result-object v10

    .line 267
    add-int/lit8 v11, v6, 0x1

    .line 269
    :goto_a
    if-ge v11, v4, :cond_14

    .line 271
    sub-int v14, v11, v6

    .line 273
    add-int/lit8 v15, v14, -0x1

    .line 275
    invoke-interface {v0, v11}, Ljava/lang/CharSequence;->charAt(I)C

    .line 278
    move-result v17

    .line 279
    if-eqz v18, :cond_12

    .line 281
    invoke-static/range {v17 .. v17}, Lnet/time4j/calendar/m0;->o(C)C

    .line 284
    move-result v17

    .line 285
    :cond_12
    move/from16 v2, v17

    .line 287
    move/from16 v17, v3

    .line 289
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 292
    move-result v3

    .line 293
    if-ge v15, v3, :cond_15

    .line 295
    invoke-virtual {v10, v15}, Ljava/lang/String;->charAt(I)C

    .line 298
    move-result v3

    .line 299
    if-ne v3, v2, :cond_15

    .line 301
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 304
    move-result v2

    .line 305
    if-ne v14, v2, :cond_13

    .line 307
    add-int/lit8 v11, v11, 0x1

    .line 309
    move-object v13, v8

    .line 310
    move v3, v11

    .line 311
    goto :goto_b

    .line 312
    :cond_13
    add-int/lit8 v11, v11, 0x1

    .line 314
    move-object/from16 v2, p2

    .line 316
    move/from16 v3, v17

    .line 318
    goto :goto_a

    .line 319
    :cond_14
    move/from16 v17, v3

    .line 321
    :cond_15
    move/from16 v3, v17

    .line 323
    :goto_b
    add-int/lit8 v9, v9, 0x1

    .line 325
    move-object/from16 v2, p2

    .line 327
    goto :goto_9

    .line 328
    :cond_16
    move/from16 v17, v3

    .line 330
    :goto_c
    if-eqz v12, :cond_18

    .line 332
    if-nez v13, :cond_17

    .line 334
    goto :goto_d

    .line 335
    :cond_17
    invoke-virtual {v1, v3}, Ljava/text/ParsePosition;->setIndex(I)V

    .line 338
    invoke-static {v12, v13}, Lnet/time4j/calendar/m0;->k(Lnet/time4j/calendar/m0$b;Lnet/time4j/calendar/m0$a;)Lnet/time4j/calendar/m0;

    .line 341
    move-result-object v0

    .line 342
    return-object v0

    .line 343
    :cond_18
    :goto_d
    if-eqz p3, :cond_19

    .line 345
    if-nez v18, :cond_19

    .line 347
    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 349
    const/4 v3, 0x1

    .line 350
    invoke-static {v0, v1, v2, v3}, Lnet/time4j/calendar/m0;->l(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/util/Locale;Z)Lnet/time4j/calendar/m0;

    .line 353
    move-result-object v0

    .line 354
    return-object v0

    .line 355
    :cond_19
    invoke-virtual {v1, v3}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 358
    return-object v16

    .line 359
    :goto_e
    invoke-virtual {v1, v3}, Ljava/text/ParsePosition;->setErrorIndex(I)V

    .line 362
    return-object v16
.end method

.method public static m(Ljava/lang/String;Ljava/util/Locale;)Lnet/time4j/calendar/m0;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/text/ParseException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/text/ParsePosition;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ljava/text/ParsePosition;-><init>(I)V

    .line 7
    const/4 v2, 0x1

    .line 8
    invoke-static {p0, v0, p1, v2}, Lnet/time4j/calendar/m0;->l(Ljava/lang/CharSequence;Ljava/text/ParsePosition;Ljava/util/Locale;Z)Lnet/time4j/calendar/m0;

    .line 11
    move-result-object p1

    .line 12
    if-eqz p1, :cond_0

    .line 14
    return-object p1

    .line 15
    :cond_0
    new-instance p1, Ljava/text/ParseException;

    .line 17
    invoke-direct {p1, p0, v1}, Ljava/text/ParseException;-><init>(Ljava/lang/String;I)V

    .line 20
    throw p1
.end method

.method private static o(C)C
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xe0

    .line 3
    if-eq p0, v0, :cond_4

    .line 5
    const/16 v0, 0xf9

    .line 7
    if-eq p0, v0, :cond_3

    .line 9
    const/16 v0, 0x113

    .line 11
    if-eq p0, v0, :cond_2

    .line 13
    const/16 v0, 0x12b

    .line 15
    if-eq p0, v0, :cond_1

    .line 17
    const/16 v0, 0x16b

    .line 19
    if-eq p0, v0, :cond_3

    .line 21
    const/16 v0, 0x1ce

    .line 23
    if-eq p0, v0, :cond_4

    .line 25
    const/16 v0, 0x1d0

    .line 27
    if-eq p0, v0, :cond_1

    .line 29
    const/16 v0, 0x1d2

    .line 31
    if-eq p0, v0, :cond_0

    .line 33
    const/16 v0, 0xe8

    .line 35
    if-eq p0, v0, :cond_2

    .line 37
    const/16 v0, 0xe9

    .line 39
    if-eq p0, v0, :cond_2

    .line 41
    const/16 v0, 0xec

    .line 43
    if-eq p0, v0, :cond_1

    .line 45
    const/16 v0, 0xed

    .line 47
    if-eq p0, v0, :cond_1

    .line 49
    return p0

    .line 50
    :cond_0
    const/16 p0, 0x6f

    .line 52
    return p0

    .line 53
    :cond_1
    const/16 p0, 0x69

    .line 55
    return p0

    .line 56
    :cond_2
    const/16 p0, 0x65

    .line 58
    return p0

    .line 59
    :cond_3
    const/16 p0, 0x75

    .line 61
    return p0

    .line 62
    :cond_4
    const/16 p0, 0x61

    .line 64
    return p0
.end method


# virtual methods
.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lnet/time4j/calendar/m0;

    .line 3
    invoke-virtual {p0, p1}, Lnet/time4j/calendar/m0;->e(Lnet/time4j/calendar/m0;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public e(Lnet/time4j/calendar/m0;)I
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    iget v0, p0, Lnet/time4j/calendar/m0;->number:I

    .line 17
    const-class v1, Lnet/time4j/calendar/m0;

    .line 19
    invoke-virtual {v1, p1}, Ljava/lang/Class;->cast(Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    move-result-object p1

    .line 23
    check-cast p1, Lnet/time4j/calendar/m0;

    .line 25
    iget p1, p1, Lnet/time4j/calendar/m0;->number:I

    .line 27
    sub-int/2addr v0, p1

    .line 28
    return v0

    .line 29
    :cond_0
    new-instance p1, Ljava/lang/ClassCastException;

    .line 31
    const-string v0, "Cannot compare different types."

    .line 33
    invoke-direct {p1, v0}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    iget v0, p0, Lnet/time4j/calendar/m0;->number:I

    .line 18
    check-cast p1, Lnet/time4j/calendar/m0;

    .line 20
    iget p1, p1, Lnet/time4j/calendar/m0;->number:I

    .line 22
    if-ne v0, p1, :cond_0

    .line 24
    const/4 p1, 0x1

    .line 25
    return p1

    .line 26
    :cond_0
    return v1
.end method

.method public f()Lnet/time4j/calendar/m0$a;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/m0;->number:I

    .line 3
    const/16 v1, 0xc

    .line 5
    rem-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    invoke-static {}, Lnet/time4j/calendar/m0$a;->values()[Lnet/time4j/calendar/m0$a;

    .line 13
    move-result-object v0

    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 16
    aget-object v0, v0, v1

    .line 18
    return-object v0
.end method

.method public g(Ljava/util/Locale;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/m0;->h()Lnet/time4j/calendar/m0$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Lnet/time4j/calendar/m0;->f()Lnet/time4j/calendar/m0$a;

    .line 8
    move-result-object v1

    .line 9
    sget-object v2, Lnet/time4j/calendar/m0;->p:Ljava/util/Set;

    .line 11
    invoke-virtual {p1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    .line 14
    move-result-object v3

    .line 15
    invoke-interface {v2, v3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 18
    move-result v2

    .line 19
    if-eqz v2, :cond_0

    .line 21
    const-string v2, ""

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const-string v2, "-"

    .line 26
    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 28
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 31
    invoke-virtual {v0, p1}, Lnet/time4j/calendar/m0$b;->a(Ljava/util/Locale;)Ljava/lang/String;

    .line 34
    move-result-object v0

    .line 35
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v1, p1}, Lnet/time4j/calendar/m0$a;->a(Ljava/util/Locale;)Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 51
    move-result-object p1

    .line 52
    return-object p1
.end method

.method public getNumber()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/m0;->number:I

    .line 3
    return v0
.end method

.method public h()Lnet/time4j/calendar/m0$b;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/m0;->number:I

    .line 3
    const/16 v1, 0xa

    .line 5
    rem-int/2addr v0, v1

    .line 6
    if-nez v0, :cond_0

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    move v1, v0

    .line 10
    :goto_0
    invoke-static {}, Lnet/time4j/calendar/m0$b;->values()[Lnet/time4j/calendar/m0$b;

    .line 13
    move-result-object v0

    .line 14
    add-int/lit8 v1, v1, -0x1

    .line 16
    aget-object v0, v0, v1

    .line 18
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/m0;->number:I

    .line 3
    return v0
.end method

.method public i(Ljava/util/Locale;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/calendar/m0;->f()Lnet/time4j/calendar/m0$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1}, Lnet/time4j/calendar/m0$a;->b(Ljava/util/Locale;)Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public n(I)Lnet/time4j/calendar/m0;
    .locals 1

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    iget v0, p0, Lnet/time4j/calendar/m0;->number:I

    .line 6
    add-int/lit8 v0, v0, -0x1

    .line 8
    invoke-static {v0, p1}, Lnet/time4j/base/c;->e(II)I

    .line 11
    move-result p1

    .line 12
    const/16 v0, 0x3c

    .line 14
    invoke-static {p1, v0}, Lnet/time4j/base/c;->c(II)I

    .line 17
    move-result p1

    .line 18
    add-int/lit8 p1, p1, 0x1

    .line 20
    invoke-static {p1}, Lnet/time4j/calendar/m0;->j(I)Lnet/time4j/calendar/m0;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method

.method readResolve()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/ObjectStreamException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lnet/time4j/calendar/m0;->number:I

    .line 3
    invoke-static {v0}, Lnet/time4j/calendar/m0;->j(I)Lnet/time4j/calendar/m0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 8
    invoke-virtual {p0, v1}, Lnet/time4j/calendar/m0;->g(Ljava/util/Locale;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, "("

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    iget v1, p0, Lnet/time4j/calendar/m0;->number:I

    .line 22
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    const-string v1, ")"

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object v0

    .line 38
    return-object v0
.end method
