.class public abstract Lnet/time4j/tz/l;
.super Ljava/lang/Object;
.source "Timezone.java"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/tz/l$d;,
        Lnet/time4j/tz/l$e;,
        Lnet/time4j/tz/l$c;,
        Lnet/time4j/tz/l$b;
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:Ljava/lang/String;

.field private static final c:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation
.end field

.field public static final d:Lnet/time4j/tz/o;

.field public static final e:Lnet/time4j/tz/o;

.field private static final f:Z

.field private static final g:Z

.field private static volatile h:Lnet/time4j/tz/l$e;

.field private static volatile i:Lnet/time4j/tz/l;

.field private static volatile j:Z

.field private static k:I

.field private static final l:Ljava/lang/String;

.field private static final m:Ljava/lang/String;

.field private static final n:Ljava/lang/String;

.field private static final o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation
.end field

.field private static final p:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation
.end field

.field private static final q:Lnet/time4j/tz/r;

.field private static final r:Lnet/time4j/tz/r;

.field private static final s:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Ljava/lang/String;",
            "Lnet/time4j/tz/l$c;",
            ">;"
        }
    .end annotation
.end field

.field private static final t:Ljava/lang/ref/ReferenceQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/ref/ReferenceQueue<",
            "Lnet/time4j/tz/l;",
            ">;"
        }
    .end annotation
.end field

.field private static final u:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lnet/time4j/tz/l;",
            ">;"
        }
    .end annotation
.end field

.field private static final v:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Ljava/lang/String;",
            "Lnet/time4j/tz/r;",
            ">;"
        }
    .end annotation
.end field

.field static final w:Lnet/time4j/tz/s;

.field private static final x:Lnet/time4j/tz/l;

.field static final synthetic y:Z


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .prologue
    const-string v0, "java.util.TimeZone"

    sput-object v0, Lnet/time4j/tz/l;->l:Ljava/lang/String;

    const-string v0, "TZDB"

    sput-object v0, Lnet/time4j/tz/l;->m:Ljava/lang/String;

    const-string v0, "DEFAULT"

    sput-object v0, Lnet/time4j/tz/l;->n:Ljava/lang/String;

    .line 1
    const-string v0, "line.separator"

    .line 3
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lnet/time4j/tz/l;->a:Ljava/lang/String;

    .line 9
    const-string v0, "net.time4j.tz.repository.version"

    .line 11
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lnet/time4j/tz/l;->b:Ljava/lang/String;

    .line 17
    new-instance v0, Lnet/time4j/tz/l$a;

    .line 19
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 22
    sput-object v0, Lnet/time4j/tz/l;->c:Ljava/util/Comparator;

    .line 24
    sget-object v0, Lnet/time4j/tz/b;->PUSH_FORWARD:Lnet/time4j/tz/b;

    .line 26
    sget-object v1, Lnet/time4j/tz/g;->LATER_OFFSET:Lnet/time4j/tz/g;

    .line 28
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {v0, v1}, Lnet/time4j/tz/n;->e(Lnet/time4j/tz/b;Lnet/time4j/tz/g;)Lnet/time4j/tz/n;

    .line 34
    move-result-object v0

    .line 35
    sput-object v0, Lnet/time4j/tz/l;->d:Lnet/time4j/tz/o;

    .line 37
    sget-object v0, Lnet/time4j/tz/b;->ABORT:Lnet/time4j/tz/b;

    .line 39
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {v0, v1}, Lnet/time4j/tz/n;->e(Lnet/time4j/tz/b;Lnet/time4j/tz/g;)Lnet/time4j/tz/n;

    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lnet/time4j/tz/l;->e:Lnet/time4j/tz/o;

    .line 48
    const-string v0, "java.vm.name"

    .line 50
    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 53
    move-result-object v0

    .line 54
    const-string v1, "Dalvik"

    .line 56
    invoke-virtual {v1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 59
    move-result v0

    .line 60
    sput-boolean v0, Lnet/time4j/tz/l;->f:Z

    .line 62
    const/4 v1, 0x1

    .line 63
    const/4 v2, 0x0

    .line 64
    if-nez v0, :cond_1

    .line 66
    const-string v0, "net.time4j.allow.system.tz.override"

    .line 68
    invoke-static {v0}, Ljava/lang/Boolean;->getBoolean(Ljava/lang/String;)Z

    .line 71
    move-result v0

    .line 72
    if-eqz v0, :cond_0

    .line 74
    goto :goto_0

    .line 75
    :cond_0
    move v0, v2

    .line 76
    goto :goto_1

    .line 77
    :cond_1
    :goto_0
    move v0, v1

    .line 78
    :goto_1
    sput-boolean v0, Lnet/time4j/tz/l;->g:Z

    .line 80
    const/4 v0, 0x0

    .line 81
    sput-object v0, Lnet/time4j/tz/l;->h:Lnet/time4j/tz/l$e;

    .line 83
    sput-object v0, Lnet/time4j/tz/l;->i:Lnet/time4j/tz/l;

    .line 85
    sput-boolean v1, Lnet/time4j/tz/l;->j:Z

    .line 87
    const/16 v1, 0xb

    .line 89
    sput v1, Lnet/time4j/tz/l;->k:I

    .line 91
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 93
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 96
    sput-object v1, Lnet/time4j/tz/l;->s:Ljava/util/concurrent/ConcurrentMap;

    .line 98
    new-instance v1, Ljava/util/concurrent/ConcurrentHashMap;

    .line 100
    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 103
    sput-object v1, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 105
    new-instance v1, Ljava/lang/ref/ReferenceQueue;

    .line 107
    invoke-direct {v1}, Ljava/lang/ref/ReferenceQueue;-><init>()V

    .line 110
    sput-object v1, Lnet/time4j/tz/l;->t:Ljava/lang/ref/ReferenceQueue;

    .line 112
    new-instance v1, Ljava/util/LinkedList;

    .line 114
    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    .line 117
    sput-object v1, Lnet/time4j/tz/l;->u:Ljava/util/LinkedList;

    .line 119
    :try_start_0
    const-class v1, Lnet/time4j/tz/l;

    .line 121
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 124
    move-result-object v1

    .line 125
    const-string v3, "AFRICA"

    .line 127
    const-string v4, "AMERICA"

    .line 129
    const-string v5, "AMERICA$ARGENTINA"

    .line 131
    const-string v6, "AMERICA$INDIANA"

    .line 133
    const-string v7, "AMERICA$KENTUCKY"

    .line 135
    const-string v8, "AMERICA$NORTH_DAKOTA"

    .line 137
    const-string v9, "ANTARCTICA"

    .line 139
    const-string v10, "ASIA"

    .line 141
    const-string v11, "ATLANTIC"

    .line 143
    const-string v12, "AUSTRALIA"

    .line 145
    const-string v13, "EUROPE"

    .line 147
    const-string v14, "INDIAN"

    .line 149
    const-string v15, "PACIFIC"

    .line 151
    filled-new-array/range {v3 .. v15}, [Ljava/lang/String;

    .line 154
    move-result-object v3

    .line 155
    invoke-static {v1, v3}, Lnet/time4j/tz/l;->W(Ljava/lang/ClassLoader;[Ljava/lang/String;)Ljava/util/List;

    .line 158
    move-result-object v1
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 159
    goto :goto_2

    .line 160
    :catch_0
    sget-object v1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 162
    :goto_2
    new-instance v3, Ljava/util/HashMap;

    .line 164
    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    .line 167
    sget-object v4, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 169
    const-string v5, "Z"

    .line 171
    invoke-virtual {v3, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    const-string v6, "UT"

    .line 176
    invoke-virtual {v3, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 179
    const-string v6, "UTC"

    .line 181
    invoke-virtual {v3, v6, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    const-string v7, "GMT"

    .line 186
    invoke-virtual {v3, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    const-string v7, "UTC0"

    .line 191
    invoke-virtual {v3, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    const-string v7, "GMT0"

    .line 196
    invoke-virtual {v3, v7, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 202
    move-result-object v1

    .line 203
    :cond_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 206
    move-result v4

    .line 207
    if-eqz v4, :cond_3

    .line 209
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 212
    move-result-object v4

    .line 213
    check-cast v4, Ljava/lang/Class;

    .line 215
    invoke-virtual {v4}, Ljava/lang/Class;->getEnumConstants()[Ljava/lang/Object;

    .line 218
    move-result-object v4

    .line 219
    check-cast v4, [Lnet/time4j/tz/k;

    .line 221
    array-length v7, v4

    .line 222
    move v8, v2

    .line 223
    :goto_3
    if-ge v8, v7, :cond_2

    .line 225
    aget-object v9, v4, v8

    .line 227
    invoke-interface {v9}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 230
    move-result-object v10

    .line 231
    invoke-virtual {v3, v10, v9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    add-int/lit8 v8, v8, 0x1

    .line 236
    goto :goto_3

    .line 237
    :cond_3
    invoke-static {v3}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 240
    move-result-object v1

    .line 241
    sput-object v1, Lnet/time4j/tz/l;->o:Ljava/util/Map;

    .line 243
    new-instance v1, Ljava/util/HashMap;

    .line 245
    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 248
    invoke-static {v1}, Lnet/time4j/tz/l;->y(Ljava/util/Map;)V

    .line 251
    invoke-static {v1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 254
    move-result-object v1

    .line 255
    sput-object v1, Lnet/time4j/tz/l;->p:Ljava/util/Map;

    .line 257
    invoke-static {}, Lnet/time4j/base/d;->c()Lnet/time4j/base/d;

    .line 260
    move-result-object v1

    .line 261
    const-class v3, Lnet/time4j/tz/r;

    .line 263
    invoke-virtual {v1, v3}, Lnet/time4j/base/d;->g(Ljava/lang/Class;)Ljava/lang/Iterable;

    .line 266
    move-result-object v1

    .line 267
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 270
    move-result-object v1

    .line 271
    move-object v3, v0

    .line 272
    :cond_4
    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 275
    move-result v4

    .line 276
    const-string v7, "TZDB"

    .line 278
    if-eqz v4, :cond_6

    .line 280
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 283
    move-result-object v4

    .line 284
    check-cast v4, Lnet/time4j/tz/r;

    .line 286
    invoke-interface {v4}, Lnet/time4j/tz/r;->getName()Ljava/lang/String;

    .line 289
    move-result-object v8

    .line 290
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 293
    move-result v7

    .line 294
    if-eqz v7, :cond_5

    .line 296
    invoke-static {v4, v3}, Lnet/time4j/tz/l;->x(Lnet/time4j/tz/r;Lnet/time4j/tz/r;)Lnet/time4j/tz/r;

    .line 299
    move-result-object v3

    .line 300
    goto :goto_4

    .line 301
    :cond_5
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    .line 304
    move-result v7

    .line 305
    if-nez v7, :cond_4

    .line 307
    const-string v7, "DEFAULT"

    .line 309
    invoke-virtual {v8, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 312
    move-result v7

    .line 313
    if-nez v7, :cond_4

    .line 315
    sget-object v7, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 317
    invoke-interface {v7, v8, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 320
    goto :goto_4

    .line 321
    :cond_6
    invoke-static {}, Lnet/time4j/base/d;->c()Lnet/time4j/base/d;

    .line 324
    move-result-object v1

    .line 325
    const-class v4, Lnet/time4j/tz/s;

    .line 327
    invoke-virtual {v1, v4}, Lnet/time4j/base/d;->g(Ljava/lang/Class;)Ljava/lang/Iterable;

    .line 330
    move-result-object v1

    .line 331
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 334
    move-result-object v1

    .line 335
    move-object v4, v0

    .line 336
    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 339
    move-result v8

    .line 340
    if-eqz v8, :cond_7

    .line 342
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 345
    move-result-object v4

    .line 346
    check-cast v4, Lnet/time4j/tz/s;

    .line 348
    goto :goto_5

    .line 349
    :cond_7
    new-instance v1, Lnet/time4j/tz/l$d;

    .line 351
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 354
    sput-object v1, Lnet/time4j/tz/l;->q:Lnet/time4j/tz/r;

    .line 356
    if-nez v4, :cond_8

    .line 358
    move-object v4, v1

    .line 359
    :cond_8
    sput-object v4, Lnet/time4j/tz/l;->w:Lnet/time4j/tz/s;

    .line 361
    sget-object v4, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 363
    const-string v8, "java.util.TimeZone"

    .line 365
    invoke-interface {v4, v8, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 368
    if-nez v3, :cond_9

    .line 370
    sput-object v1, Lnet/time4j/tz/l;->r:Lnet/time4j/tz/r;

    .line 372
    goto :goto_6

    .line 373
    :cond_9
    invoke-interface {v4, v7, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 376
    sput-object v3, Lnet/time4j/tz/l;->r:Lnet/time4j/tz/r;

    .line 378
    :goto_6
    :try_start_1
    const-string v1, "user.timezone"

    .line 380
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 383
    move-result-object v1

    .line 384
    invoke-virtual {v5, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 387
    move-result v3

    .line 388
    if-nez v3, :cond_b

    .line 390
    invoke-virtual {v6, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 393
    move-result v3

    .line 394
    if-eqz v3, :cond_a

    .line 396
    goto :goto_7

    .line 397
    :cond_a
    if-eqz v1, :cond_c

    .line 399
    invoke-static {v1}, Lnet/time4j/tz/l;->g0(Ljava/lang/String;)Lnet/time4j/tz/k;

    .line 402
    move-result-object v3

    .line 403
    invoke-static {v3, v1, v2}, Lnet/time4j/tz/l;->P(Lnet/time4j/tz/k;Ljava/lang/String;Z)Lnet/time4j/tz/l;

    .line 406
    move-result-object v0

    .line 407
    goto :goto_8

    .line 408
    :cond_b
    :goto_7
    sget-object v1, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 410
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 413
    invoke-static {v1}, Lnet/time4j/tz/j;->i0(Lnet/time4j/tz/p;)Lnet/time4j/tz/j;

    .line 416
    move-result-object v0
    :try_end_1
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1

    .line 417
    :catch_1
    :cond_c
    :goto_8
    if-nez v0, :cond_d

    .line 419
    invoke-static {}, Lnet/time4j/tz/l;->C()Lnet/time4j/tz/l;

    .line 422
    move-result-object v0

    .line 423
    sput-object v0, Lnet/time4j/tz/l;->x:Lnet/time4j/tz/l;

    .line 425
    goto :goto_9

    .line 426
    :cond_d
    sput-object v0, Lnet/time4j/tz/l;->x:Lnet/time4j/tz/l;

    .line 428
    :goto_9
    sget-boolean v0, Lnet/time4j/tz/l;->g:Z

    .line 430
    if-eqz v0, :cond_e

    .line 432
    sget-object v0, Lnet/time4j/tz/l;->x:Lnet/time4j/tz/l;

    .line 434
    sput-object v0, Lnet/time4j/tz/l;->i:Lnet/time4j/tz/l;

    .line 436
    :cond_e
    new-instance v0, Lnet/time4j/tz/l$e;

    .line 438
    invoke-direct {v0}, Lnet/time4j/tz/l$e;-><init>()V

    .line 441
    sput-object v0, Lnet/time4j/tz/l;->h:Lnet/time4j/tz/l$e;

    .line 443
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static A(Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "INCLUDE_ALIAS"

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget-object p0, Lnet/time4j/tz/l;->h:Lnet/time4j/tz/l$e;

    .line 11
    invoke-static {p0}, Lnet/time4j/tz/l$e;->b(Lnet/time4j/tz/l$e;)Ljava/util/List;

    .line 14
    move-result-object p0

    .line 15
    return-object p0

    .line 16
    :cond_0
    invoke-static {p0}, Lnet/time4j/tz/l;->K(Ljava/lang/String;)Lnet/time4j/tz/r;

    .line 19
    move-result-object p0

    .line 20
    if-nez p0, :cond_1

    .line 22
    sget-object p0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    .line 27
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 30
    invoke-interface {p0}, Lnet/time4j/tz/r;->h()Ljava/util/Set;

    .line 33
    move-result-object p0

    .line 34
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 37
    move-result-object p0

    .line 38
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 41
    move-result v1

    .line 42
    if-eqz v1, :cond_2

    .line 44
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 47
    move-result-object v1

    .line 48
    check-cast v1, Ljava/lang/String;

    .line 50
    invoke-static {v1}, Lnet/time4j/tz/l;->g0(Ljava/lang/String;)Lnet/time4j/tz/k;

    .line 53
    move-result-object v1

    .line 54
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 57
    goto :goto_0

    .line 58
    :cond_2
    sget-object p0, Lnet/time4j/tz/l;->c:Ljava/util/Comparator;

    .line 60
    invoke-static {v0, p0}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    .line 63
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 66
    move-result-object p0

    .line 67
    return-object p0
.end method

.method private static C()Lnet/time4j/tz/l;
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    invoke-static {v1, v0, v2}, Lnet/time4j/tz/l;->P(Lnet/time4j/tz/k;Ljava/lang/String;Z)Lnet/time4j/tz/l;

    .line 14
    move-result-object v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    new-instance v1, Lnet/time4j/tz/h;

    .line 19
    new-instance v2, Lnet/time4j/tz/e;

    .line 21
    invoke-direct {v2, v0}, Lnet/time4j/tz/e;-><init>(Ljava/lang/String;)V

    .line 24
    invoke-direct {v1, v2}, Lnet/time4j/tz/h;-><init>(Lnet/time4j/tz/k;)V

    .line 27
    :cond_0
    return-object v1
.end method

.method public static E(Lnet/time4j/tz/k;Lnet/time4j/tz/d;Ljava/util/Locale;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    const/16 v0, 0x7e

    .line 7
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    .line 10
    move-result v0

    .line 11
    sget-object v1, Lnet/time4j/tz/l;->r:Lnet/time4j/tz/r;

    .line 13
    if-ltz v0, :cond_1

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual {p0, v2, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 19
    move-result-object v2

    .line 20
    const-string v3, "DEFAULT"

    .line 22
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 25
    move-result v3

    .line 26
    if-nez v3, :cond_0

    .line 28
    sget-object v1, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 30
    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    check-cast v1, Lnet/time4j/tz/r;

    .line 36
    if-nez v1, :cond_0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 41
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 44
    move-result-object v0

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    move-object v0, p0

    .line 47
    :goto_0
    invoke-interface {v1}, Lnet/time4j/tz/r;->a()Lnet/time4j/tz/s;

    .line 50
    move-result-object v1

    .line 51
    if-nez v1, :cond_2

    .line 53
    sget-object v1, Lnet/time4j/tz/l;->w:Lnet/time4j/tz/s;

    .line 55
    :cond_2
    invoke-interface {v1, v0, p1, p2}, Lnet/time4j/tz/s;->g(Ljava/lang/String;Lnet/time4j/tz/d;Ljava/util/Locale;)Ljava/lang/String;

    .line 58
    move-result-object v2

    .line 59
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_4

    .line 65
    sget-object v3, Lnet/time4j/tz/l;->w:Lnet/time4j/tz/s;

    .line 67
    if-eq v1, v3, :cond_3

    .line 69
    invoke-interface {v3, v0, p1, p2}, Lnet/time4j/tz/s;->g(Ljava/lang/String;Lnet/time4j/tz/d;Ljava/util/Locale;)Ljava/lang/String;

    .line 72
    move-result-object v2

    .line 73
    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 76
    move-result p1

    .line 77
    if-eqz p1, :cond_4

    .line 79
    :goto_1
    return-object p0

    .line 80
    :cond_4
    return-object v2
.end method

.method public static J(Ljava/util/Locale;ZLjava/lang/String;)Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Locale;",
            "Z",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lnet/time4j/tz/l;->K(Ljava/lang/String;)Lnet/time4j/tz/r;

    .line 4
    move-result-object p2

    .line 5
    if-nez p2, :cond_0

    .line 7
    sget-object p0, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-interface {p2}, Lnet/time4j/tz/r;->a()Lnet/time4j/tz/s;

    .line 13
    move-result-object p2

    .line 14
    if-nez p2, :cond_1

    .line 16
    sget-object p2, Lnet/time4j/tz/l;->w:Lnet/time4j/tz/s;

    .line 18
    :cond_1
    new-instance v0, Ljava/util/HashSet;

    .line 20
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 23
    invoke-interface {p2, p0, p1}, Lnet/time4j/tz/s;->b(Ljava/util/Locale;Z)Ljava/util/Set;

    .line 26
    move-result-object p0

    .line 27
    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 30
    move-result-object p0

    .line 31
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_2

    .line 37
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    check-cast p1, Ljava/lang/String;

    .line 43
    invoke-static {p1}, Lnet/time4j/tz/l;->g0(Ljava/lang/String;)Lnet/time4j/tz/k;

    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method

.method private static K(Ljava/lang/String;)Lnet/time4j/tz/r;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    const-string v0, "DEFAULT"

    .line 9
    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    sget-object p0, Lnet/time4j/tz/l;->r:Lnet/time4j/tz/r;

    .line 17
    return-object p0

    .line 18
    :cond_0
    sget-object v0, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 20
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object p0

    .line 24
    check-cast p0, Lnet/time4j/tz/r;

    .line 26
    return-object p0

    .line 27
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 29
    const-string v0, "Missing zone model provider."

    .line 31
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p0
.end method

.method public static L()Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x80

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    const-class v1, Lnet/time4j/tz/l;

    .line 10
    const-string v2, ":[default-provider="

    .line 12
    invoke-static {v1, v0, v2}, Landroidx/datastore/preferences/protobuf/m2;->a(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 15
    sget-object v1, Lnet/time4j/tz/l;->r:Lnet/time4j/tz/r;

    .line 17
    invoke-interface {v1}, Lnet/time4j/tz/r;->getName()Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    const-string v1, ", registered={"

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    sget-object v1, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 31
    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 38
    move-result-object v1

    .line 39
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 42
    move-result v2

    .line 43
    if-eqz v2, :cond_3

    .line 45
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    move-result-object v2

    .line 49
    check-cast v2, Ljava/lang/String;

    .line 51
    sget-object v3, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 53
    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    move-result-object v2

    .line 57
    check-cast v2, Lnet/time4j/tz/r;

    .line 59
    if-eqz v2, :cond_0

    .line 61
    const-string v3, "(name="

    .line 63
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 66
    invoke-interface {v2}, Lnet/time4j/tz/r;->getName()Ljava/lang/String;

    .line 69
    move-result-object v3

    .line 70
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 73
    invoke-interface {v2}, Lnet/time4j/tz/r;->e()Ljava/lang/String;

    .line 76
    move-result-object v3

    .line 77
    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    .line 80
    move-result v4

    .line 81
    if-nez v4, :cond_1

    .line 83
    const-string v4, ",location="

    .line 85
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    :cond_1
    invoke-interface {v2}, Lnet/time4j/tz/r;->getVersion()Ljava/lang/String;

    .line 94
    move-result-object v2

    .line 95
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    .line 98
    move-result v3

    .line 99
    if-nez v3, :cond_2

    .line 101
    const-string v3, ",version="

    .line 103
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 106
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    :cond_2
    const/16 v2, 0x29

    .line 111
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 114
    goto :goto_0

    .line 115
    :cond_3
    const-string v1, "}]"

    .line 117
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 120
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 123
    move-result-object v0

    .line 124
    return-object v0
.end method

.method public static M()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method private static P(Lnet/time4j/tz/k;Ljava/lang/String;Z)Lnet/time4j/tz/l;
    .locals 9

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->s:Ljava/util/concurrent/ConcurrentMap;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lnet/time4j/tz/l$c;

    .line 9
    const/4 v2, 0x0

    .line 10
    if-eqz v1, :cond_0

    .line 12
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 15
    move-result-object v3

    .line 16
    check-cast v3, Lnet/time4j/tz/l;

    .line 18
    if-nez v3, :cond_1

    .line 20
    invoke-static {v1}, Lnet/time4j/tz/l$c;->a(Lnet/time4j/tz/l$c;)Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v3, v2

    .line 29
    :cond_1
    :goto_0
    if-eqz v3, :cond_2

    .line 31
    return-object v3

    .line 32
    :cond_2
    const-string v0, ""

    .line 34
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 37
    move-result v1

    .line 38
    const/4 v4, 0x0

    .line 39
    move v5, v4

    .line 40
    :goto_1
    const/4 v6, 0x1

    .line 41
    if-ge v5, v1, :cond_4

    .line 43
    invoke-virtual {p1, v5}, Ljava/lang/String;->charAt(I)C

    .line 46
    move-result v7

    .line 47
    const/16 v8, 0x7e

    .line 49
    if-ne v7, v8, :cond_3

    .line 51
    invoke-virtual {p1, v4, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 54
    move-result-object v0

    .line 55
    add-int/2addr v5, v6

    .line 56
    invoke-virtual {p1, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 59
    move-result-object v1

    .line 60
    goto :goto_2

    .line 61
    :cond_3
    add-int/lit8 v5, v5, 0x1

    .line 63
    goto :goto_1

    .line 64
    :cond_4
    move-object v1, p1

    .line 65
    :goto_2
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 68
    move-result v5

    .line 69
    if-eqz v5, :cond_6

    .line 71
    if-nez p2, :cond_5

    .line 73
    return-object v2

    .line 74
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 76
    const-string p1, "Timezone key is empty."

    .line 78
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 81
    throw p0

    .line 82
    :cond_6
    sget-object v5, Lnet/time4j/tz/l;->r:Lnet/time4j/tz/r;

    .line 84
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 87
    move-result v7

    .line 88
    if-nez v7, :cond_7

    .line 90
    const-string v7, "DEFAULT"

    .line 92
    invoke-virtual {v0, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 95
    move-result v7

    .line 96
    if-eqz v7, :cond_8

    .line 98
    :cond_7
    move v4, v6

    .line 99
    :cond_8
    if-nez v4, :cond_b

    .line 101
    sget-object v5, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 103
    invoke-interface {v5, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 106
    move-result-object v5

    .line 107
    check-cast v5, Lnet/time4j/tz/r;

    .line 109
    if-nez v5, :cond_b

    .line 111
    if-eqz p2, :cond_a

    .line 113
    const-string p0, "TZDB"

    .line 115
    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 118
    move-result p0

    .line 119
    if-eqz p0, :cond_9

    .line 121
    const-string p0, "TZDB provider not available: "

    .line 123
    goto :goto_3

    .line 124
    :cond_9
    const-string p0, "Timezone model provider not registered: "

    .line 126
    :goto_3
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 128
    invoke-virtual {p0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 131
    move-result-object p0

    .line 132
    invoke-direct {p2, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 135
    throw p2

    .line 136
    :cond_a
    return-object v2

    .line 137
    :cond_b
    if-nez p0, :cond_d

    .line 139
    if-eqz v4, :cond_c

    .line 141
    invoke-static {v1}, Lnet/time4j/tz/l;->g0(Ljava/lang/String;)Lnet/time4j/tz/k;

    .line 144
    move-result-object p0

    .line 145
    instance-of v0, p0, Lnet/time4j/tz/p;

    .line 147
    if-eqz v0, :cond_d

    .line 149
    check-cast p0, Lnet/time4j/tz/p;

    .line 151
    invoke-static {p0}, Lnet/time4j/tz/j;->i0(Lnet/time4j/tz/p;)Lnet/time4j/tz/j;

    .line 154
    move-result-object p0

    .line 155
    return-object p0

    .line 156
    :cond_c
    new-instance p0, Lnet/time4j/tz/e;

    .line 158
    invoke-direct {p0, p1}, Lnet/time4j/tz/e;-><init>(Ljava/lang/String;)V

    .line 161
    :cond_d
    sget-object v0, Lnet/time4j/tz/l;->q:Lnet/time4j/tz/r;

    .line 163
    if-ne v5, v0, :cond_f

    .line 165
    new-instance v0, Lnet/time4j/tz/h;

    .line 167
    invoke-direct {v0, p0, v1}, Lnet/time4j/tz/h;-><init>(Lnet/time4j/tz/k;Ljava/lang/String;)V

    .line 170
    invoke-virtual {v0}, Lnet/time4j/tz/h;->k0()Z

    .line 173
    move-result p0

    .line 174
    if-eqz p0, :cond_e

    .line 176
    const-string p0, "GMT"

    .line 178
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    move-result p0

    .line 182
    if-nez p0, :cond_e

    .line 184
    const-string p0, "UT"

    .line 186
    invoke-virtual {v1, p0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 189
    move-result p0

    .line 190
    if-nez p0, :cond_e

    .line 192
    const-string p0, "Z"

    .line 194
    invoke-virtual {v1, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 197
    move-result p0

    .line 198
    if-eqz p0, :cond_11

    .line 200
    :cond_e
    move-object v3, v0

    .line 201
    goto :goto_4

    .line 202
    :cond_f
    invoke-interface {v5, v1}, Lnet/time4j/tz/r;->load(Ljava/lang/String;)Lnet/time4j/tz/m;

    .line 205
    move-result-object v0

    .line 206
    if-nez v0, :cond_10

    .line 208
    invoke-static {v5, p0, v1}, Lnet/time4j/tz/l;->S(Lnet/time4j/tz/r;Lnet/time4j/tz/k;Ljava/lang/String;)Lnet/time4j/tz/l;

    .line 211
    move-result-object v3

    .line 212
    goto :goto_4

    .line 213
    :cond_10
    new-instance v3, Lnet/time4j/tz/c;

    .line 215
    invoke-direct {v3, p0, v0}, Lnet/time4j/tz/c;-><init>(Lnet/time4j/tz/k;Lnet/time4j/tz/m;)V

    .line 218
    :cond_11
    :goto_4
    if-nez v3, :cond_14

    .line 220
    if-nez p2, :cond_12

    .line 222
    return-object v2

    .line 223
    :cond_12
    invoke-static {}, Ljava/util/TimeZone;->getDefault()Ljava/util/TimeZone;

    .line 226
    move-result-object p0

    .line 227
    invoke-virtual {p0}, Ljava/util/TimeZone;->getID()Ljava/lang/String;

    .line 230
    move-result-object p0

    .line 231
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 234
    move-result p0

    .line 235
    if-eqz p0, :cond_13

    .line 237
    new-instance p0, Lnet/time4j/tz/h;

    .line 239
    new-instance p2, Lnet/time4j/tz/e;

    .line 241
    invoke-direct {p2, p1}, Lnet/time4j/tz/e;-><init>(Ljava/lang/String;)V

    .line 244
    invoke-direct {p0, p2}, Lnet/time4j/tz/h;-><init>(Lnet/time4j/tz/k;)V

    .line 247
    return-object p0

    .line 248
    :cond_13
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 250
    const-string p2, "Unknown timezone: "

    .line 252
    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 255
    move-result-object p1

    .line 256
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 259
    throw p0

    .line 260
    :cond_14
    sget-boolean p0, Lnet/time4j/tz/l;->j:Z

    .line 262
    if-eqz p0, :cond_17

    .line 264
    sget-object p0, Lnet/time4j/tz/l;->s:Ljava/util/concurrent/ConcurrentMap;

    .line 266
    new-instance p2, Lnet/time4j/tz/l$c;

    .line 268
    sget-object v0, Lnet/time4j/tz/l;->t:Ljava/lang/ref/ReferenceQueue;

    .line 270
    invoke-direct {p2, v3, v0}, Lnet/time4j/tz/l$c;-><init>(Lnet/time4j/tz/l;Ljava/lang/ref/ReferenceQueue;)V

    .line 273
    invoke-interface {p0, p1, p2}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 276
    move-result-object p0

    .line 277
    check-cast p0, Lnet/time4j/tz/l$c;

    .line 279
    if-nez p0, :cond_16

    .line 281
    const-class p1, Lnet/time4j/tz/l;

    .line 283
    monitor-enter p1

    .line 284
    :try_start_0
    sget-object p0, Lnet/time4j/tz/l;->u:Ljava/util/LinkedList;

    .line 286
    invoke-virtual {p0, v3}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    .line 289
    :goto_5
    sget-object p0, Lnet/time4j/tz/l;->u:Ljava/util/LinkedList;

    .line 291
    invoke-virtual {p0}, Ljava/util/LinkedList;->size()I

    .line 294
    move-result p2

    .line 295
    sget v0, Lnet/time4j/tz/l;->k:I

    .line 297
    if-lt p2, v0, :cond_15

    .line 299
    invoke-virtual {p0}, Ljava/util/LinkedList;->removeLast()Ljava/lang/Object;

    .line 302
    goto :goto_5

    .line 303
    :catchall_0
    move-exception p0

    .line 304
    goto :goto_6

    .line 305
    :cond_15
    monitor-exit p1

    .line 306
    return-object v3

    .line 307
    :goto_6
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 308
    throw p0

    .line 309
    :cond_16
    invoke-virtual {p0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    .line 312
    move-result-object p0

    .line 313
    check-cast p0, Lnet/time4j/tz/l;

    .line 315
    if-eqz p0, :cond_17

    .line 317
    return-object p0

    .line 318
    :cond_17
    return-object v3
.end method

.method private static Q(Lnet/time4j/tz/k;Z)Lnet/time4j/tz/l;
    .locals 1

    .prologue
    .line 1
    instance-of v0, p0, Lnet/time4j/tz/p;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Lnet/time4j/tz/p;

    .line 7
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {p0}, Lnet/time4j/tz/j;->i0(Lnet/time4j/tz/p;)Lnet/time4j/tz/j;

    .line 13
    move-result-object p0

    .line 14
    return-object p0

    .line 15
    :cond_0
    invoke-interface {p0}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 18
    move-result-object v0

    .line 19
    invoke-static {p0, v0, p1}, Lnet/time4j/tz/l;->P(Lnet/time4j/tz/k;Ljava/lang/String;Z)Lnet/time4j/tz/l;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method

.method public static R(Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/tz/l;->K(Ljava/lang/String;)Lnet/time4j/tz/r;

    .line 4
    move-result-object p0

    .line 5
    if-nez p0, :cond_0

    .line 7
    const-string p0, ""

    .line 9
    return-object p0

    .line 10
    :cond_0
    invoke-interface {p0}, Lnet/time4j/tz/r;->getVersion()Ljava/lang/String;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method

.method private static S(Lnet/time4j/tz/r;Lnet/time4j/tz/k;Ljava/lang/String;)Lnet/time4j/tz/l;
    .locals 4

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/tz/r;->f()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move-object v3, p2

    .line 7
    move-object v2, v1

    .line 8
    :goto_0
    if-nez v2, :cond_0

    .line 10
    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object v3

    .line 14
    check-cast v3, Ljava/lang/String;

    .line 16
    if-eqz v3, :cond_0

    .line 18
    invoke-interface {p0, v3}, Lnet/time4j/tz/r;->load(Ljava/lang/String;)Lnet/time4j/tz/m;

    .line 21
    move-result-object v2

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    if-nez v2, :cond_3

    .line 25
    invoke-interface {p0}, Lnet/time4j/tz/r;->d()Ljava/lang/String;

    .line 28
    move-result-object v0

    .line 29
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 32
    move-result v2

    .line 33
    if-eqz v2, :cond_1

    .line 35
    return-object v1

    .line 36
    :cond_1
    invoke-interface {p0}, Lnet/time4j/tz/r;->getName()Ljava/lang/String;

    .line 39
    move-result-object v2

    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 43
    move-result v2

    .line 44
    if-nez v2, :cond_2

    .line 46
    new-instance p0, Lnet/time4j/tz/a;

    .line 48
    const-string v2, "~"

    .line 50
    invoke-static {v0, v2, p2}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 53
    move-result-object p2

    .line 54
    const/4 v0, 0x1

    .line 55
    invoke-static {v1, p2, v0}, Lnet/time4j/tz/l;->P(Lnet/time4j/tz/k;Ljava/lang/String;Z)Lnet/time4j/tz/l;

    .line 58
    move-result-object p2

    .line 59
    invoke-direct {p0, p1, p2}, Lnet/time4j/tz/a;-><init>(Lnet/time4j/tz/k;Lnet/time4j/tz/l;)V

    .line 62
    return-object p0

    .line 63
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 65
    invoke-interface {p0}, Lnet/time4j/tz/r;->getName()Ljava/lang/String;

    .line 68
    move-result-object p0

    .line 69
    const-string p2, "Circular zone model provider fallback: "

    .line 71
    invoke-virtual {p2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 74
    move-result-object p0

    .line 75
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 78
    throw p1

    .line 79
    :cond_3
    new-instance p0, Lnet/time4j/tz/c;

    .line 81
    invoke-direct {p0, p1, v2}, Lnet/time4j/tz/c;-><init>(Lnet/time4j/tz/k;Lnet/time4j/tz/m;)V

    .line 84
    return-object p0
.end method

.method private static varargs W(Ljava/lang/ClassLoader;[Ljava/lang/String;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ClassLoader;",
            "[",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/Class<",
            "+",
            "Lnet/time4j/tz/k;",
            ">;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/ArrayList;

    .line 3
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 6
    array-length v1, p1

    .line 7
    const/4 v2, 0x0

    .line 8
    :goto_0
    if-ge v2, v1, :cond_1

    .line 10
    aget-object v3, p1, v2

    .line 12
    new-instance v4, Ljava/lang/StringBuilder;

    .line 14
    const-string v5, "net.time4j.tz.olson."

    .line 16
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    move-result-object v3

    .line 26
    const/4 v4, 0x1

    .line 27
    invoke-static {v3, v4, p0}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    .line 30
    move-result-object v3

    .line 31
    const-class v4, Lnet/time4j/tz/k;

    .line 33
    invoke-virtual {v4, v3}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    .line 36
    move-result v4

    .line 37
    if-eqz v4, :cond_0

    .line 39
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 48
    move-result-object p0

    .line 49
    return-object p0
.end method

.method public static X(Ljava/lang/String;)Lnet/time4j/tz/k;
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    move v2, v1

    .line 7
    :goto_0
    if-ge v2, v0, :cond_1

    .line 9
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 12
    move-result v3

    .line 13
    const/16 v4, 0x7e

    .line 15
    if-ne v3, v4, :cond_0

    .line 17
    invoke-virtual {p0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    add-int/lit8 v2, v2, 0x1

    .line 23
    invoke-virtual {p0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 26
    move-result-object v1

    .line 27
    goto :goto_1

    .line 28
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const-string v0, ""

    .line 33
    move-object v1, p0

    .line 34
    :goto_1
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_7

    .line 40
    sget-object v2, Lnet/time4j/tz/l;->r:Lnet/time4j/tz/r;

    .line 42
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 45
    move-result v3

    .line 46
    if-nez v3, :cond_4

    .line 48
    const-string v3, "DEFAULT"

    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v3

    .line 54
    if-eqz v3, :cond_2

    .line 56
    goto :goto_3

    .line 57
    :cond_2
    const-string v3, "WINDOWS"

    .line 59
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 62
    move-result v3

    .line 63
    if-nez v3, :cond_4

    .line 65
    const-string v3, "MILITARY"

    .line 67
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 70
    move-result v3

    .line 71
    if-nez v3, :cond_4

    .line 73
    sget-object v2, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 75
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    move-result-object v2

    .line 79
    check-cast v2, Lnet/time4j/tz/r;

    .line 81
    if-nez v2, :cond_4

    .line 83
    const-string v1, "TZDB"

    .line 85
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 88
    move-result v0

    .line 89
    if-eqz v0, :cond_3

    .line 91
    const-string v0, "TZDB provider not available: "

    .line 93
    goto :goto_2

    .line 94
    :cond_3
    const-string v0, "Timezone model provider not registered: "

    .line 96
    :goto_2
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 98
    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 101
    move-result-object p0

    .line 102
    invoke-direct {v1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 105
    throw v1

    .line 106
    :cond_4
    :goto_3
    invoke-interface {v2}, Lnet/time4j/tz/r;->f()Ljava/util/Map;

    .line 109
    move-result-object p0

    .line 110
    :goto_4
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    move-result-object v0

    .line 114
    check-cast v0, Ljava/lang/String;

    .line 116
    if-eqz v0, :cond_5

    .line 118
    move-object v1, v0

    .line 119
    goto :goto_4

    .line 120
    :cond_5
    sget-object p0, Lnet/time4j/tz/l;->p:Ljava/util/Map;

    .line 122
    invoke-interface {p0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 125
    move-result v0

    .line 126
    if-eqz v0, :cond_6

    .line 128
    invoke-interface {p0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    move-result-object p0

    .line 132
    check-cast p0, Lnet/time4j/tz/k;

    .line 134
    return-object p0

    .line 135
    :cond_6
    invoke-static {v1}, Lnet/time4j/tz/l;->g0(Ljava/lang/String;)Lnet/time4j/tz/k;

    .line 138
    move-result-object p0

    .line 139
    return-object p0

    .line 140
    :cond_7
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 142
    const-string v1, "Empty zone identifier: "

    .line 144
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    move-result-object p0

    .line 148
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 151
    throw v0
.end method

.method public static Y(Lnet/time4j/tz/k;)Lnet/time4j/tz/k;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lnet/time4j/tz/l;->X(Ljava/lang/String;)Lnet/time4j/tz/k;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static Z(Ljava/lang/String;)Lnet/time4j/tz/l;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x1

    .line 3
    invoke-static {v0, p0, v1}, Lnet/time4j/tz/l;->P(Lnet/time4j/tz/k;Ljava/lang/String;Z)Lnet/time4j/tz/l;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static a0(Ljava/lang/String;Lnet/time4j/tz/k;)Lnet/time4j/tz/l;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {v0, p0, v1}, Lnet/time4j/tz/l;->P(Lnet/time4j/tz/k;Ljava/lang/String;Z)Lnet/time4j/tz/l;

    .line 6
    move-result-object p0

    .line 7
    if-nez p0, :cond_0

    .line 9
    invoke-static {p1, v1}, Lnet/time4j/tz/l;->Q(Lnet/time4j/tz/k;Z)Lnet/time4j/tz/l;

    .line 12
    move-result-object p0

    .line 13
    if-nez p0, :cond_0

    .line 15
    invoke-static {}, Lnet/time4j/tz/l;->e0()Lnet/time4j/tz/l;

    .line 18
    move-result-object p0

    .line 19
    :cond_0
    return-object p0
.end method

.method public static b0(Ljava/lang/String;Lnet/time4j/tz/m;)Lnet/time4j/tz/l;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/tz/c;

    .line 3
    invoke-static {p0}, Lnet/time4j/tz/l;->g0(Ljava/lang/String;)Lnet/time4j/tz/k;

    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0, p1}, Lnet/time4j/tz/c;-><init>(Lnet/time4j/tz/k;Lnet/time4j/tz/m;)V

    .line 10
    return-object v0
.end method

.method public static c0(Lnet/time4j/tz/k;)Lnet/time4j/tz/l;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p0, v0}, Lnet/time4j/tz/l;->Q(Lnet/time4j/tz/k;Z)Lnet/time4j/tz/l;

    .line 5
    move-result-object p0

    .line 6
    return-object p0
.end method

.method public static d0()Lnet/time4j/tz/l;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/tz/h;

    .line 3
    invoke-direct {v0}, Lnet/time4j/tz/h;-><init>()V

    .line 6
    return-object v0
.end method

.method public static e0()Lnet/time4j/tz/l;
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lnet/time4j/tz/l;->g:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Lnet/time4j/tz/l;->i:Lnet/time4j/tz/l;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget-object v0, Lnet/time4j/tz/l;->i:Lnet/time4j/tz/l;

    .line 11
    return-object v0

    .line 12
    :cond_0
    sget-object v0, Lnet/time4j/tz/l;->x:Lnet/time4j/tz/l;

    .line 14
    return-object v0
.end method

.method public static f0(Lnet/time4j/tz/r;)Z
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/tz/r;->getName()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_5

    .line 11
    const-string v1, "TZDB"

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v1

    .line 17
    if-nez v1, :cond_4

    .line 19
    const-string v1, "java.util.TimeZone"

    .line 21
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 24
    move-result v1

    .line 25
    if-nez v1, :cond_3

    .line 27
    const-string v1, "DEFAULT"

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_2

    .line 35
    sget-object v1, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 37
    invoke-interface {v1, v0, p0}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object p0

    .line 41
    if-nez p0, :cond_0

    .line 43
    const/4 p0, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 p0, 0x0

    .line 46
    :goto_0
    if-eqz p0, :cond_1

    .line 48
    new-instance v0, Lnet/time4j/tz/l$e;

    .line 50
    invoke-direct {v0}, Lnet/time4j/tz/l$e;-><init>()V

    .line 53
    sput-object v0, Lnet/time4j/tz/l;->h:Lnet/time4j/tz/l$e;

    .line 55
    :cond_1
    return p0

    .line 56
    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 58
    const-string v0, "Default zone model provider cannot be overridden."

    .line 60
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    throw p0

    .line 64
    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 66
    const-string v0, "Platform provider cannot be replaced."

    .line 68
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    throw p0

    .line 72
    :cond_4
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 74
    const-string v0, "TZDB provider cannot be registered after startup."

    .line 76
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 79
    throw p0

    .line 80
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 82
    const-string v0, "Missing name of zone model provider."

    .line 84
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 87
    throw p0
.end method

.method private static g0(Ljava/lang/String;)Lnet/time4j/tz/k;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->o:Ljava/util/Map;

    .line 3
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lnet/time4j/tz/k;

    .line 9
    if-nez v0, :cond_1

    .line 11
    const-string v0, "GMT"

    .line 13
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_0

    .line 19
    new-instance v0, Ljava/lang/StringBuilder;

    .line 21
    const-string v1, "UTC"

    .line 23
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 26
    const/4 v1, 0x3

    .line 27
    invoke-virtual {p0, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object p0

    .line 38
    :cond_0
    const/4 v0, 0x0

    .line 39
    invoke-static {p0, v0}, Lnet/time4j/tz/p;->w(Ljava/lang/String;Z)Lnet/time4j/tz/p;

    .line 42
    move-result-object v0

    .line 43
    if-nez v0, :cond_1

    .line 45
    new-instance v0, Lnet/time4j/tz/e;

    .line 47
    invoke-direct {v0, p0}, Lnet/time4j/tz/e;-><init>(Ljava/lang/String;)V

    .line 50
    :cond_1
    return-object v0
.end method

.method static synthetic j()Lnet/time4j/tz/l;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/tz/l;->C()Lnet/time4j/tz/l;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method static synthetic k(Z)Z
    .locals 0

    .prologue
    .line 1
    sput-boolean p0, Lnet/time4j/tz/l;->j:Z

    .line 3
    return p0
.end method

.method static synthetic l(I)I
    .locals 0

    .prologue
    .line 1
    sput p0, Lnet/time4j/tz/l;->k:I

    .line 3
    return p0
.end method

.method static synthetic m()Ljava/util/concurrent/ConcurrentMap;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->v:Ljava/util/concurrent/ConcurrentMap;

    .line 3
    return-object v0
.end method

.method static synthetic n()Lnet/time4j/tz/r;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->q:Lnet/time4j/tz/r;

    .line 3
    return-object v0
.end method

.method static synthetic o()Lnet/time4j/tz/r;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->r:Lnet/time4j/tz/r;

    .line 3
    return-object v0
.end method

.method static synthetic p(Ljava/lang/String;)Lnet/time4j/tz/k;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lnet/time4j/tz/l;->g0(Ljava/lang/String;)Lnet/time4j/tz/k;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method static synthetic q()Ljava/util/Comparator;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->c:Ljava/util/Comparator;

    .line 3
    return-object v0
.end method

.method static synthetic r()Ljava/lang/ref/ReferenceQueue;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->t:Ljava/lang/ref/ReferenceQueue;

    .line 3
    return-object v0
.end method

.method static synthetic s()Ljava/util/LinkedList;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->u:Ljava/util/LinkedList;

    .line 3
    return-object v0
.end method

.method static synthetic t(Lnet/time4j/tz/l$e;)Lnet/time4j/tz/l$e;
    .locals 0

    .prologue
    .line 1
    sput-object p0, Lnet/time4j/tz/l;->h:Lnet/time4j/tz/l$e;

    .line 3
    return-object p0
.end method

.method static synthetic u()Ljava/util/concurrent/ConcurrentMap;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->s:Ljava/util/concurrent/ConcurrentMap;

    .line 3
    return-object v0
.end method

.method static synthetic v()Z
    .locals 1

    .prologue
    .line 1
    sget-boolean v0, Lnet/time4j/tz/l;->g:Z

    .line 3
    return v0
.end method

.method static synthetic w(Lnet/time4j/tz/l;)Lnet/time4j/tz/l;
    .locals 0

    .prologue
    .line 1
    sput-object p0, Lnet/time4j/tz/l;->i:Lnet/time4j/tz/l;

    .line 3
    return-object p0
.end method

.method private static x(Lnet/time4j/tz/r;Lnet/time4j/tz/r;)Lnet/time4j/tz/r;
    .locals 3

    .prologue
    .line 1
    invoke-interface {p0}, Lnet/time4j/tz/r;->getVersion()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_3

    .line 11
    sget-object v1, Lnet/time4j/tz/l;->b:Ljava/lang/String;

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v2

    .line 17
    if-eqz v2, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    if-nez v1, :cond_3

    .line 22
    if-eqz p1, :cond_2

    .line 24
    invoke-interface {p1}, Lnet/time4j/tz/r;->getVersion()Ljava/lang/String;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 31
    move-result v1

    .line 32
    if-lez v1, :cond_1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-interface {p1}, Lnet/time4j/tz/r;->getVersion()Ljava/lang/String;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/String;->compareTo(Ljava/lang/String;)I

    .line 42
    move-result v0

    .line 43
    if-nez v0, :cond_3

    .line 45
    invoke-interface {p0}, Lnet/time4j/tz/r;->e()Ljava/lang/String;

    .line 48
    move-result-object v0

    .line 49
    const-string v1, "{java.home}"

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    .line 54
    move-result v0

    .line 55
    if-nez v0, :cond_3

    .line 57
    :cond_2
    :goto_0
    return-object p0

    .line 58
    :cond_3
    return-object p1
.end method

.method private static y(Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lnet/time4j/tz/k;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 3
    const-string v1, "Etc/GMT"

    .line 5
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    const-string v1, "Etc/Greenwich"

    .line 10
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    const-string v1, "Etc/Universal"

    .line 15
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    const-string v1, "Etc/Zulu"

    .line 20
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    const-string v1, "Etc/GMT+0"

    .line 25
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 28
    const-string v1, "Etc/GMT-0"

    .line 30
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    const-string v1, "Etc/GMT0"

    .line 35
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    const-string v1, "Etc/UTC"

    .line 40
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    const-string v1, "Etc/UCT"

    .line 45
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    const v0, 0xc4e0

    .line 51
    const/4 v1, 0x0

    .line 52
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 55
    move-result-object v0

    .line 56
    const-string v2, "Etc/GMT-14"

    .line 58
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    const v0, 0xb6d0

    .line 64
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 67
    move-result-object v0

    .line 68
    const-string v2, "Etc/GMT-13"

    .line 70
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    const v0, 0xa8c0

    .line 76
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 79
    move-result-object v0

    .line 80
    const-string v2, "Etc/GMT-12"

    .line 82
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 85
    const v0, 0x9ab0

    .line 88
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 91
    move-result-object v0

    .line 92
    const-string v2, "Etc/GMT-11"

    .line 94
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 97
    const v0, 0x8ca0

    .line 100
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 103
    move-result-object v0

    .line 104
    const-string v2, "Etc/GMT-10"

    .line 106
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    const/16 v0, 0x7e90

    .line 111
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 114
    move-result-object v0

    .line 115
    const-string v2, "Etc/GMT-9"

    .line 117
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 120
    const/16 v0, 0x7080

    .line 122
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 125
    move-result-object v0

    .line 126
    const-string v2, "Etc/GMT-8"

    .line 128
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 131
    const/16 v0, 0x6270

    .line 133
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 136
    move-result-object v0

    .line 137
    const-string v2, "Etc/GMT-7"

    .line 139
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    const/16 v0, 0x5460

    .line 144
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 147
    move-result-object v0

    .line 148
    const-string v2, "Etc/GMT-6"

    .line 150
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 153
    const/16 v0, 0x4650

    .line 155
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 158
    move-result-object v0

    .line 159
    const-string v2, "Etc/GMT-5"

    .line 161
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 164
    const/16 v0, 0x3840

    .line 166
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 169
    move-result-object v0

    .line 170
    const-string v2, "Etc/GMT-4"

    .line 172
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    const/16 v0, 0x2a30

    .line 177
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 180
    move-result-object v0

    .line 181
    const-string v2, "Etc/GMT-3"

    .line 183
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 186
    const/16 v0, 0x1c20

    .line 188
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 191
    move-result-object v0

    .line 192
    const-string v2, "Etc/GMT-2"

    .line 194
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 197
    const/16 v0, 0xe10

    .line 199
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 202
    move-result-object v0

    .line 203
    const-string v2, "Etc/GMT-1"

    .line 205
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    const/16 v0, -0xe10

    .line 210
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 213
    move-result-object v0

    .line 214
    const-string v2, "Etc/GMT+1"

    .line 216
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 219
    const/16 v0, -0x1c20

    .line 221
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 224
    move-result-object v0

    .line 225
    const-string v2, "Etc/GMT+2"

    .line 227
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 230
    const/16 v0, -0x2a30

    .line 232
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 235
    move-result-object v0

    .line 236
    const-string v2, "Etc/GMT+3"

    .line 238
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 241
    const/16 v0, -0x3840

    .line 243
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 246
    move-result-object v0

    .line 247
    const-string v2, "Etc/GMT+4"

    .line 249
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    const/16 v0, -0x4650

    .line 254
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 257
    move-result-object v0

    .line 258
    const-string v2, "Etc/GMT+5"

    .line 260
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 263
    const/16 v0, -0x5460

    .line 265
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 268
    move-result-object v0

    .line 269
    const-string v2, "Etc/GMT+6"

    .line 271
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 274
    const/16 v0, -0x6270

    .line 276
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 279
    move-result-object v0

    .line 280
    const-string v2, "Etc/GMT+7"

    .line 282
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 285
    const/16 v0, -0x7080

    .line 287
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 290
    move-result-object v0

    .line 291
    const-string v2, "Etc/GMT+8"

    .line 293
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    const/16 v0, -0x7e90

    .line 298
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 301
    move-result-object v0

    .line 302
    const-string v2, "Etc/GMT+9"

    .line 304
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    const v0, -0x8ca0

    .line 310
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 313
    move-result-object v0

    .line 314
    const-string v2, "Etc/GMT+10"

    .line 316
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 319
    const v0, -0x9ab0

    .line 322
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 325
    move-result-object v0

    .line 326
    const-string v2, "Etc/GMT+11"

    .line 328
    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 331
    const v0, -0xa8c0

    .line 334
    invoke-static {v0, v1}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 337
    move-result-object v0

    .line 338
    const-string v1, "Etc/GMT+12"

    .line 340
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 343
    return-void
.end method

.method public static z()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/tz/l;->h:Lnet/time4j/tz/l$e;

    .line 3
    invoke-static {v0}, Lnet/time4j/tz/l$e;->a(Lnet/time4j/tz/l$e;)Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public abstract B(Lnet/time4j/base/f;)Lnet/time4j/tz/p;
.end method

.method public D(Lnet/time4j/tz/d;Ljava/util/Locale;)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/tz/l;->G()Lnet/time4j/tz/k;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0, p1, p2}, Lnet/time4j/tz/l;->E(Lnet/time4j/tz/k;Lnet/time4j/tz/d;Ljava/util/Locale;)Ljava/lang/String;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public abstract F()Lnet/time4j/tz/m;
.end method

.method public abstract G()Lnet/time4j/tz/k;
.end method

.method public abstract H(Lnet/time4j/base/a;Lnet/time4j/base/g;)Lnet/time4j/tz/p;
.end method

.method public abstract I(Lnet/time4j/base/f;)Lnet/time4j/tz/p;
.end method

.method public abstract N(Lnet/time4j/base/f;)Lnet/time4j/tz/p;
.end method

.method public abstract O()Lnet/time4j/tz/o;
.end method

.method public abstract T(Lnet/time4j/base/f;)Z
.end method

.method public abstract U()Z
.end method

.method public abstract V(Lnet/time4j/base/a;Lnet/time4j/base/g;)Z
.end method

.method public d(Ljava/lang/Appendable;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/16 v0, 0x1000

    .line 3
    const-string v1, "Start Of Dump =>"

    .line 5
    invoke-static {v0, v1}, Landroidx/fragment/app/a;->a(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lnet/time4j/tz/l;->a:Ljava/lang/String;

    .line 11
    const-string v2, "*** Timezone-ID:"

    .line 13
    const-string v3, ">>> "

    .line 15
    invoke-static {v0, v1, v2, v1, v3}, Landroidx/constraintlayout/core/dsl/p;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    invoke-virtual {p0}, Lnet/time4j/tz/l;->G()Lnet/time4j/tz/k;

    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Lnet/time4j/tz/k;->b()Ljava/lang/String;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {p0}, Lnet/time4j/tz/l;->U()Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 38
    const-string v2, "*** Fixed offset:"

    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {p0}, Lnet/time4j/tz/l;->F()Lnet/time4j/tz/m;

    .line 52
    move-result-object v2

    .line 53
    invoke-interface {v2}, Lnet/time4j/tz/m;->g()Lnet/time4j/tz/p;

    .line 56
    move-result-object v2

    .line 57
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    goto :goto_0

    .line 64
    :cond_0
    const-string v2, "*** Strategy:"

    .line 66
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 69
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {p0}, Lnet/time4j/tz/l;->O()Lnet/time4j/tz/o;

    .line 78
    move-result-object v2

    .line 79
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 82
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 85
    invoke-virtual {p0}, Lnet/time4j/tz/l;->F()Lnet/time4j/tz/m;

    .line 88
    move-result-object v2

    .line 89
    const-string v3, "*** History:"

    .line 91
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    if-nez v2, :cond_1

    .line 99
    const-string v2, ">>> Not public!"

    .line 101
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    goto :goto_0

    .line 108
    :cond_1
    invoke-interface {v2, v0}, Lnet/time4j/tz/m;->d(Ljava/lang/Appendable;)V

    .line 111
    :goto_0
    const-string v2, "<= End Of Dump"

    .line 113
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 122
    move-result-object v0

    .line 123
    invoke-interface {p1, v0}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 126
    return-void
.end method

.method public abstract h0(Lnet/time4j/tz/o;)Lnet/time4j/tz/l;
.end method
