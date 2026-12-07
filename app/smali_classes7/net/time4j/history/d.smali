.class public final Lnet/time4j/history/d;
.super Ljava/lang/Object;
.source "ChronoHistory.java"

# interfaces
.implements Lnet/time4j/engine/q0;
.implements Ljava/io/Serializable;


# static fields
.field public static final p:Lnet/time4j/engine/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/c<",
            "Lnet/time4j/history/p;",
            ">;"
        }
    .end annotation
.end field

.field public static final q:Lnet/time4j/history/d;

.field public static final r:Lnet/time4j/history/d;

.field public static final s:Lnet/time4j/history/d;

.field private static final serialVersionUID:J = 0x38e8946252654f6bL

.field static final t:I = 0x3b9a8f4d

.field static final u:I = 0x3b9a79c9

.field private static final v:J

.field private static final w:Lnet/time4j/history/d;

.field private static final x:Lnet/time4j/history/d;

.field private static final y:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lnet/time4j/history/d;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final transient a:Lnet/time4j/history/internal/b;

.field private final transient b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lnet/time4j/history/f;",
            ">;"
        }
    .end annotation
.end field

.field private final transient c:Lnet/time4j/history/a;

.field private final transient d:Lnet/time4j/history/o;

.field private final transient e:Lnet/time4j/history/g;

.field private final transient f:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/history/h;",
            ">;"
        }
    .end annotation
.end field

.field private final transient g:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/history/j;",
            ">;"
        }
    .end annotation
.end field

.field private final transient h:Lnet/time4j/format/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/format/v<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final transient i:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final transient j:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final transient k:Lnet/time4j/format/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/format/v<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final transient l:Lnet/time4j/format/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/format/v<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final transient m:Lnet/time4j/format/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/format/v<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final transient n:Lnet/time4j/engine/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private final transient o:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 16

    .prologue
    .line 1
    const-string v0, "YEAR_DEFINITION"

    .line 3
    const-class v1, Lnet/time4j/history/p;

    .line 5
    invoke-static {v0, v1}, Lnet/time4j/format/a;->e(Ljava/lang/String;Ljava/lang/Class;)Lnet/time4j/engine/c;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lnet/time4j/history/d;->p:Lnet/time4j/engine/c;

    .line 11
    new-instance v0, Lnet/time4j/history/d;

    .line 13
    sget-object v1, Lnet/time4j/history/internal/b;->PROLEPTIC_GREGORIAN:Lnet/time4j/history/internal/b;

    .line 15
    new-instance v2, Lnet/time4j/history/f;

    .line 17
    sget-object v3, Lnet/time4j/history/c;->GREGORIAN:Lnet/time4j/history/c;

    .line 19
    const-wide/high16 v4, -0x8000000000000000L

    .line 21
    invoke-direct {v2, v4, v5, v3, v3}, Lnet/time4j/history/f;-><init>(JLnet/time4j/history/c;Lnet/time4j/history/c;)V

    .line 24
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 27
    move-result-object v2

    .line 28
    invoke-direct {v0, v1, v2}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;)V

    .line 31
    sput-object v0, Lnet/time4j/history/d;->q:Lnet/time4j/history/d;

    .line 33
    new-instance v0, Lnet/time4j/history/d;

    .line 35
    sget-object v1, Lnet/time4j/history/internal/b;->PROLEPTIC_JULIAN:Lnet/time4j/history/internal/b;

    .line 37
    new-instance v2, Lnet/time4j/history/f;

    .line 39
    sget-object v6, Lnet/time4j/history/c;->JULIAN:Lnet/time4j/history/c;

    .line 41
    invoke-direct {v2, v4, v5, v6, v6}, Lnet/time4j/history/f;-><init>(JLnet/time4j/history/c;Lnet/time4j/history/c;)V

    .line 44
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 47
    move-result-object v2

    .line 48
    invoke-direct {v0, v1, v2}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;)V

    .line 51
    sput-object v0, Lnet/time4j/history/d;->r:Lnet/time4j/history/d;

    .line 53
    new-instance v7, Lnet/time4j/history/d;

    .line 55
    sget-object v8, Lnet/time4j/history/internal/b;->PROLEPTIC_BYZANTINE:Lnet/time4j/history/internal/b;

    .line 57
    new-instance v1, Lnet/time4j/history/f;

    .line 59
    invoke-direct {v1, v4, v5, v6, v6}, Lnet/time4j/history/f;-><init>(JLnet/time4j/history/c;Lnet/time4j/history/c;)V

    .line 62
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 65
    move-result-object v9

    .line 66
    new-instance v11, Lnet/time4j/history/o;

    .line 68
    sget-object v1, Lnet/time4j/history/n;->BEGIN_OF_SEPTEMBER:Lnet/time4j/history/n;

    .line 70
    const v2, 0x7fffffff

    .line 73
    invoke-direct {v11, v1, v2}, Lnet/time4j/history/o;-><init>(Lnet/time4j/history/n;I)V

    .line 76
    invoke-static {}, Lnet/time4j/l0;->Y0()Lnet/time4j/engine/j0;

    .line 79
    move-result-object v2

    .line 80
    invoke-virtual {v2}, Lnet/time4j/engine/j0;->m0()Lnet/time4j/engine/m0;

    .line 83
    move-result-object v2

    .line 84
    check-cast v2, Lnet/time4j/l0;

    .line 86
    invoke-static {v2}, Lnet/time4j/history/g;->e(Lnet/time4j/l0;)Lnet/time4j/history/g;

    .line 89
    move-result-object v12

    .line 90
    const/4 v10, 0x0

    .line 91
    invoke-direct/range {v7 .. v12}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;Lnet/time4j/history/a;Lnet/time4j/history/o;Lnet/time4j/history/g;)V

    .line 94
    sput-object v7, Lnet/time4j/history/d;->s:Lnet/time4j/history/d;

    .line 96
    const/16 v2, 0x62e

    .line 98
    const/16 v4, 0xa

    .line 100
    const/16 v5, 0xf

    .line 102
    invoke-static {v2, v4, v5}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 105
    move-result-object v5

    .line 106
    sget-object v7, Lnet/time4j/engine/b0;->MODIFIED_JULIAN_DATE:Lnet/time4j/engine/b0;

    .line 108
    invoke-virtual {v5, v7}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 111
    move-result-object v5

    .line 112
    check-cast v5, Ljava/lang/Long;

    .line 114
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 117
    move-result-wide v7

    .line 118
    sput-wide v7, Lnet/time4j/history/d;->v:J

    .line 120
    invoke-static {v7, v8}, Lnet/time4j/history/d;->F(J)Lnet/time4j/history/d;

    .line 123
    move-result-object v5

    .line 124
    sput-object v5, Lnet/time4j/history/d;->w:Lnet/time4j/history/d;

    .line 126
    new-instance v7, Ljava/util/ArrayList;

    .line 128
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 131
    new-instance v8, Lnet/time4j/history/f;

    .line 133
    sget-object v9, Lnet/time4j/history/c;->SWEDISH:Lnet/time4j/history/c;

    .line 135
    const-wide/32 v10, -0xe267

    .line 138
    invoke-direct {v8, v10, v11, v6, v9}, Lnet/time4j/history/f;-><init>(JLnet/time4j/history/c;Lnet/time4j/history/c;)V

    .line 141
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 144
    new-instance v8, Lnet/time4j/history/f;

    .line 146
    const-wide/32 v10, -0xd147

    .line 149
    invoke-direct {v8, v10, v11, v9, v6}, Lnet/time4j/history/f;-><init>(JLnet/time4j/history/c;Lnet/time4j/history/c;)V

    .line 152
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 155
    new-instance v8, Lnet/time4j/history/f;

    .line 157
    const-wide/32 v9, -0x96d3

    .line 160
    invoke-direct {v8, v9, v10, v6, v3}, Lnet/time4j/history/f;-><init>(JLnet/time4j/history/c;Lnet/time4j/history/c;)V

    .line 163
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 166
    new-instance v3, Lnet/time4j/history/d;

    .line 168
    sget-object v6, Lnet/time4j/history/internal/b;->SWEDEN:Lnet/time4j/history/internal/b;

    .line 170
    invoke-static {v7}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 173
    move-result-object v7

    .line 174
    invoke-direct {v3, v6, v7}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;)V

    .line 177
    sput-object v3, Lnet/time4j/history/d;->x:Lnet/time4j/history/d;

    .line 179
    new-instance v6, Ljava/util/HashMap;

    .line 181
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 184
    sget-object v7, Lnet/time4j/history/j;->AD:Lnet/time4j/history/j;

    .line 186
    const/16 v8, 0x3dc

    .line 188
    const/4 v9, 0x3

    .line 189
    const/4 v10, 0x1

    .line 190
    invoke-static {v7, v8, v9, v10}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 193
    move-result-object v11

    .line 194
    invoke-virtual {v0, v11}, Lnet/time4j/history/d;->d(Lnet/time4j/history/h;)Lnet/time4j/l0;

    .line 197
    move-result-object v11

    .line 198
    const/16 v12, 0x566

    .line 200
    const/16 v13, 0xc

    .line 202
    const/16 v14, 0x18

    .line 204
    invoke-static {v7, v12, v13, v14}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 207
    move-result-object v12

    .line 208
    invoke-virtual {v0, v12}, Lnet/time4j/history/d;->d(Lnet/time4j/history/h;)Lnet/time4j/l0;

    .line 211
    move-result-object v12

    .line 212
    const/16 v15, 0x58d

    .line 214
    invoke-static {v7, v15, v13, v14}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 217
    move-result-object v14

    .line 218
    invoke-virtual {v0, v14}, Lnet/time4j/history/d;->d(Lnet/time4j/history/h;)Lnet/time4j/l0;

    .line 221
    move-result-object v14

    .line 222
    const/16 v15, 0x6a3

    .line 224
    const/16 v8, 0x1f

    .line 226
    invoke-static {v7, v15, v13, v8}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 229
    move-result-object v7

    .line 230
    invoke-virtual {v0, v7}, Lnet/time4j/history/d;->d(Lnet/time4j/history/h;)Lnet/time4j/l0;

    .line 233
    move-result-object v0

    .line 234
    sget-object v7, Lnet/time4j/history/n;->BEGIN_OF_JANUARY:Lnet/time4j/history/n;

    .line 236
    const/16 v8, 0x567

    .line 238
    invoke-virtual {v7, v8}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 241
    move-result-object v8

    .line 242
    sget-object v15, Lnet/time4j/history/n;->CHRISTMAS_STYLE:Lnet/time4j/history/n;

    .line 244
    const/16 v9, 0x614

    .line 246
    invoke-virtual {v15, v9}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 249
    move-result-object v10

    .line 250
    invoke-virtual {v8, v10}, Lnet/time4j/history/o;->b(Lnet/time4j/history/o;)Lnet/time4j/history/o;

    .line 253
    move-result-object v8

    .line 254
    invoke-virtual {v5, v8}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 257
    move-result-object v8

    .line 258
    invoke-static {v12}, Lnet/time4j/history/g;->h(Lnet/time4j/l0;)Lnet/time4j/history/g;

    .line 261
    move-result-object v10

    .line 262
    invoke-virtual {v8, v10}, Lnet/time4j/history/d;->J(Lnet/time4j/history/g;)Lnet/time4j/history/d;

    .line 265
    move-result-object v8

    .line 266
    const-string v10, "ES"

    .line 268
    invoke-virtual {v6, v10, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 271
    const/16 v8, 0x58e

    .line 273
    invoke-virtual {v7, v8}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 276
    move-result-object v8

    .line 277
    invoke-virtual {v15, v9}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 280
    move-result-object v9

    .line 281
    invoke-virtual {v8, v9}, Lnet/time4j/history/o;->b(Lnet/time4j/history/o;)Lnet/time4j/history/o;

    .line 284
    move-result-object v8

    .line 285
    invoke-virtual {v5, v8}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 288
    move-result-object v8

    .line 289
    invoke-static {v14}, Lnet/time4j/history/g;->h(Lnet/time4j/l0;)Lnet/time4j/history/g;

    .line 292
    move-result-object v9

    .line 293
    invoke-virtual {v8, v9}, Lnet/time4j/history/d;->J(Lnet/time4j/history/g;)Lnet/time4j/history/d;

    .line 296
    move-result-object v8

    .line 297
    const-string v9, "PT"

    .line 299
    invoke-virtual {v6, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 302
    const/16 v8, 0x14

    .line 304
    invoke-static {v2, v13, v8}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 307
    move-result-object v2

    .line 308
    invoke-static {v2}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 311
    move-result-object v2

    .line 312
    sget-object v8, Lnet/time4j/history/n;->EASTER_STYLE:Lnet/time4j/history/n;

    .line 314
    const/16 v9, 0x61f

    .line 316
    invoke-virtual {v8, v9}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 319
    move-result-object v8

    .line 320
    invoke-virtual {v2, v8}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 323
    move-result-object v2

    .line 324
    const-string v8, "FR"

    .line 326
    invoke-virtual {v6, v8, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 329
    const/16 v2, 0x608

    .line 331
    invoke-virtual {v15, v2}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 334
    move-result-object v8

    .line 335
    invoke-virtual {v5, v8}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 338
    move-result-object v8

    .line 339
    const-string v9, "DE"

    .line 341
    invoke-virtual {v6, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    const/16 v8, 0x62f

    .line 346
    const/16 v9, 0x10

    .line 348
    invoke-static {v8, v4, v9}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 351
    move-result-object v4

    .line 352
    invoke-static {v4}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 355
    move-result-object v4

    .line 356
    invoke-virtual {v15, v2}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 359
    move-result-object v2

    .line 360
    invoke-virtual {v4, v2}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 363
    move-result-object v2

    .line 364
    const-string v4, "DE-BAYERN"

    .line 366
    invoke-virtual {v6, v4, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 369
    const/16 v2, 0x64a

    .line 371
    const/16 v4, 0x9

    .line 373
    const/4 v9, 0x2

    .line 374
    invoke-static {v2, v4, v9}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 377
    move-result-object v2

    .line 378
    invoke-static {v2}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 381
    move-result-object v2

    .line 382
    const/16 v10, 0x617

    .line 384
    invoke-virtual {v15, v10}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 387
    move-result-object v12

    .line 388
    invoke-virtual {v2, v12}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 391
    move-result-object v2

    .line 392
    const-string v12, "DE-PREUSSEN"

    .line 394
    invoke-virtual {v6, v12, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 397
    const/16 v2, 0x6a4

    .line 399
    const/4 v12, 0x3

    .line 400
    const/4 v13, 0x1

    .line 401
    invoke-static {v2, v12, v13}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 404
    move-result-object v14

    .line 405
    invoke-static {v14}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 408
    move-result-object v12

    .line 409
    invoke-virtual {v15, v10}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 412
    move-result-object v10

    .line 413
    invoke-virtual {v12, v10}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 416
    move-result-object v10

    .line 417
    const-string v12, "DE-PROTESTANT"

    .line 419
    invoke-virtual {v6, v12, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 422
    invoke-static {v8, v13, v13}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 425
    move-result-object v10

    .line 426
    invoke-static {v10}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 429
    move-result-object v10

    .line 430
    const-string v12, "NL"

    .line 432
    invoke-virtual {v6, v12, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 435
    const/16 v10, 0x630

    .line 437
    const/16 v12, 0x11

    .line 439
    invoke-static {v10, v13, v12}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 442
    move-result-object v12

    .line 443
    invoke-static {v12}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 446
    move-result-object v12

    .line 447
    const-string v14, "AT"

    .line 449
    invoke-virtual {v6, v14, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 452
    const/16 v12, 0x16

    .line 454
    invoke-static {v10, v13, v12}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 457
    move-result-object v10

    .line 458
    invoke-static {v10}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 461
    move-result-object v10

    .line 462
    const-string v12, "CH"

    .line 464
    invoke-virtual {v6, v12, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 467
    const/16 v10, 0x633

    .line 469
    const/16 v12, 0xb

    .line 471
    invoke-static {v10, v12, v13}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 474
    move-result-object v10

    .line 475
    invoke-static {v10}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 478
    move-result-object v10

    .line 479
    const-string v12, "HU"

    .line 481
    invoke-virtual {v6, v12, v10}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 484
    const/4 v12, 0x3

    .line 485
    invoke-static {v2, v12, v13}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 488
    move-result-object v10

    .line 489
    invoke-static {v10}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 492
    move-result-object v10

    .line 493
    sget-object v14, Lnet/time4j/history/n;->MARIA_ANUNCIATA:Lnet/time4j/history/n;

    .line 495
    const/16 v9, 0x657

    .line 497
    invoke-virtual {v14, v9}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 500
    move-result-object v4

    .line 501
    invoke-virtual {v10, v4}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 504
    move-result-object v4

    .line 505
    const-string v10, "DK"

    .line 507
    invoke-virtual {v6, v10, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 510
    invoke-static {v2, v12, v13}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 513
    move-result-object v4

    .line 514
    invoke-static {v4}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 517
    move-result-object v4

    .line 518
    invoke-virtual {v14, v9}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 521
    move-result-object v9

    .line 522
    invoke-virtual {v4, v9}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 525
    move-result-object v4

    .line 526
    const-string v9, "NO"

    .line 528
    invoke-virtual {v6, v9, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 531
    invoke-virtual {v15, v8}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 534
    move-result-object v4

    .line 535
    invoke-virtual {v5, v4}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 538
    move-result-object v4

    .line 539
    const-string v8, "IT"

    .line 541
    invoke-virtual {v6, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 544
    const/16 v4, 0x6d5

    .line 546
    invoke-virtual {v14, v4}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 549
    move-result-object v8

    .line 550
    invoke-virtual {v5, v8}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 553
    move-result-object v8

    .line 554
    const-string v9, "IT-FLORENCE"

    .line 556
    invoke-virtual {v6, v9, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 559
    sget-object v8, Lnet/time4j/history/n;->CALCULUS_PISANUS:Lnet/time4j/history/n;

    .line 561
    invoke-virtual {v8, v4}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 564
    move-result-object v4

    .line 565
    invoke-virtual {v5, v4}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 568
    move-result-object v4

    .line 569
    const-string v8, "IT-PISA"

    .line 571
    invoke-virtual {v6, v8, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 574
    sget-object v4, Lnet/time4j/history/n;->BEGIN_OF_MARCH:Lnet/time4j/history/n;

    .line 576
    const/16 v8, 0x706

    .line 578
    invoke-virtual {v4, v8}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 581
    move-result-object v8

    .line 582
    invoke-virtual {v5, v8}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 585
    move-result-object v5

    .line 586
    const-string v8, "IT-VENICE"

    .line 588
    invoke-virtual {v6, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 591
    const/16 v5, 0x6d8

    .line 593
    const/16 v8, 0xe

    .line 595
    const/16 v9, 0x9

    .line 597
    invoke-static {v5, v9, v8}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 600
    move-result-object v10

    .line 601
    invoke-static {v10}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 604
    move-result-object v9

    .line 605
    const/16 v10, 0x43f

    .line 607
    invoke-virtual {v15, v10}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 610
    move-result-object v12

    .line 611
    const/16 v13, 0x483

    .line 613
    invoke-virtual {v7, v13}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 616
    move-result-object v2

    .line 617
    invoke-virtual {v12, v2}, Lnet/time4j/history/o;->b(Lnet/time4j/history/o;)Lnet/time4j/history/o;

    .line 620
    move-result-object v2

    .line 621
    invoke-virtual {v14, v5}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 624
    move-result-object v12

    .line 625
    invoke-virtual {v2, v12}, Lnet/time4j/history/o;->b(Lnet/time4j/history/o;)Lnet/time4j/history/o;

    .line 628
    move-result-object v2

    .line 629
    invoke-virtual {v9, v2}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 632
    move-result-object v2

    .line 633
    const-string v9, "GB"

    .line 635
    invoke-virtual {v6, v9, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 638
    const/16 v9, 0x9

    .line 640
    invoke-static {v5, v9, v8}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 643
    move-result-object v2

    .line 644
    invoke-static {v2}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 647
    move-result-object v2

    .line 648
    invoke-virtual {v15, v10}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 651
    move-result-object v5

    .line 652
    invoke-virtual {v7, v13}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 655
    move-result-object v9

    .line 656
    invoke-virtual {v5, v9}, Lnet/time4j/history/o;->b(Lnet/time4j/history/o;)Lnet/time4j/history/o;

    .line 659
    move-result-object v5

    .line 660
    const/16 v9, 0x640

    .line 662
    invoke-virtual {v14, v9}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 665
    move-result-object v9

    .line 666
    invoke-virtual {v5, v9}, Lnet/time4j/history/o;->b(Lnet/time4j/history/o;)Lnet/time4j/history/o;

    .line 669
    move-result-object v5

    .line 670
    invoke-virtual {v2, v5}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 673
    move-result-object v2

    .line 674
    const-string v5, "GB-SCT"

    .line 676
    invoke-virtual {v6, v5, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 679
    const/16 v2, 0x77e

    .line 681
    const/4 v5, 0x2

    .line 682
    invoke-static {v2, v5, v8}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 685
    move-result-object v2

    .line 686
    invoke-static {v2}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 689
    move-result-object v2

    .line 690
    const/16 v5, 0x3dc

    .line 692
    invoke-virtual {v7, v5}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 695
    move-result-object v5

    .line 696
    const/16 v7, 0x5d5

    .line 698
    invoke-virtual {v4, v7}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 701
    move-result-object v4

    .line 702
    invoke-virtual {v5, v4}, Lnet/time4j/history/o;->b(Lnet/time4j/history/o;)Lnet/time4j/history/o;

    .line 705
    move-result-object v4

    .line 706
    const/16 v5, 0x6a4

    .line 708
    invoke-virtual {v1, v5}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 711
    move-result-object v1

    .line 712
    invoke-virtual {v4, v1}, Lnet/time4j/history/o;->b(Lnet/time4j/history/o;)Lnet/time4j/history/o;

    .line 715
    move-result-object v1

    .line 716
    invoke-virtual {v2, v1}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 719
    move-result-object v1

    .line 720
    invoke-static {v11, v0}, Lnet/time4j/history/g;->d(Lnet/time4j/l0;Lnet/time4j/l0;)Lnet/time4j/history/g;

    .line 723
    move-result-object v0

    .line 724
    invoke-virtual {v1, v0}, Lnet/time4j/history/d;->J(Lnet/time4j/history/g;)Lnet/time4j/history/d;

    .line 727
    move-result-object v0

    .line 728
    const-string v1, "RU"

    .line 730
    invoke-virtual {v6, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 733
    const-string v0, "SE"

    .line 735
    invoke-virtual {v6, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 738
    invoke-static {v6}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 741
    move-result-object v0

    .line 742
    sput-object v0, Lnet/time4j/history/d;->y:Ljava/util/Map;

    .line 744
    return-void
.end method

.method private constructor <init>(Lnet/time4j/history/internal/b;Ljava/util/List;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/history/internal/b;",
            "Ljava/util/List<",
            "Lnet/time4j/history/f;",
            ">;)V"
        }
    .end annotation

    .prologue
    const/4 v4, 0x0

    .line 1
    sget-object v5, Lnet/time4j/history/g;->d:Lnet/time4j/history/g;

    const/4 v3, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;Lnet/time4j/history/a;Lnet/time4j/history/o;Lnet/time4j/history/g;)V

    return-void
.end method

.method private constructor <init>(Lnet/time4j/history/internal/b;Ljava/util/List;Lnet/time4j/history/a;Lnet/time4j/history/o;Lnet/time4j/history/g;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/history/internal/b;",
            "Ljava/util/List<",
            "Lnet/time4j/history/f;",
            ">;",
            "Lnet/time4j/history/a;",
            "Lnet/time4j/history/o;",
            "Lnet/time4j/history/g;",
            ")V"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p5

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    if-eqz p1, :cond_1

    if-eqz v0, :cond_0

    .line 4
    iput-object p1, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 5
    iput-object p2, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    move-object/from16 p1, p3

    .line 6
    iput-object p1, p0, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    move-object/from16 p1, p4

    .line 7
    iput-object p1, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 8
    iput-object v0, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 9
    new-instance p1, Lnet/time4j/history/i;

    invoke-direct {p1, p0}, Lnet/time4j/history/i;-><init>(Lnet/time4j/history/d;)V

    iput-object p1, p0, Lnet/time4j/history/d;->f:Lnet/time4j/engine/q;

    .line 10
    new-instance v0, Lnet/time4j/history/k;

    invoke-direct {v0, p0}, Lnet/time4j/history/k;-><init>(Lnet/time4j/history/d;)V

    iput-object v0, p0, Lnet/time4j/history/d;->g:Lnet/time4j/engine/q;

    .line 11
    new-instance v1, Lnet/time4j/history/l;

    const v4, 0x3b9ac9ff

    const/4 v6, 0x2

    const/16 v2, 0x79

    const/4 v3, 0x1

    move-object v5, p0

    invoke-direct/range {v1 .. v6}, Lnet/time4j/history/l;-><init>(CIILnet/time4j/history/d;I)V

    iput-object v1, p0, Lnet/time4j/history/d;->h:Lnet/time4j/format/v;

    .line 12
    new-instance v7, Lnet/time4j/history/l;

    const v10, 0x3b9ac9ff

    const/4 v12, 0x6

    const/4 v8, 0x0

    const/4 v9, 0x1

    move-object v11, p0

    invoke-direct/range {v7 .. v12}, Lnet/time4j/history/l;-><init>(CIILnet/time4j/history/d;I)V

    move-object v2, v7

    iput-object v2, p0, Lnet/time4j/history/d;->i:Lnet/time4j/engine/q;

    .line 13
    new-instance v7, Lnet/time4j/history/l;

    const/4 v12, 0x7

    invoke-direct/range {v7 .. v12}, Lnet/time4j/history/l;-><init>(CIILnet/time4j/history/d;I)V

    move-object v3, v7

    iput-object v3, p0, Lnet/time4j/history/d;->j:Lnet/time4j/engine/q;

    .line 14
    new-instance v7, Lnet/time4j/history/l;

    const/16 v10, 0xc

    const/4 v12, 0x3

    const/16 v8, 0x4d

    invoke-direct/range {v7 .. v12}, Lnet/time4j/history/l;-><init>(CIILnet/time4j/history/d;I)V

    move-object v4, v7

    iput-object v4, p0, Lnet/time4j/history/d;->k:Lnet/time4j/format/v;

    .line 15
    new-instance v7, Lnet/time4j/history/l;

    const/16 v10, 0x1f

    const/4 v12, 0x4

    const/16 v8, 0x64

    invoke-direct/range {v7 .. v12}, Lnet/time4j/history/l;-><init>(CIILnet/time4j/history/d;I)V

    move-object v5, v7

    iput-object v5, p0, Lnet/time4j/history/d;->l:Lnet/time4j/format/v;

    .line 16
    new-instance v7, Lnet/time4j/history/l;

    const/16 v10, 0x16d

    const/4 v12, 0x5

    const/16 v8, 0x44

    invoke-direct/range {v7 .. v12}, Lnet/time4j/history/l;-><init>(CIILnet/time4j/history/d;I)V

    move-object v6, v7

    iput-object v6, p0, Lnet/time4j/history/d;->m:Lnet/time4j/format/v;

    .line 17
    new-instance v7, Lnet/time4j/history/l;

    const v10, 0x989680

    const/16 v12, 0x8

    const/4 v8, 0x0

    invoke-direct/range {v7 .. v12}, Lnet/time4j/history/l;-><init>(CIILnet/time4j/history/d;I)V

    iput-object v7, p0, Lnet/time4j/history/d;->n:Lnet/time4j/engine/q;

    .line 18
    new-instance v8, Ljava/util/HashSet;

    invoke-direct {v8}, Ljava/util/HashSet;-><init>()V

    .line 19
    invoke-virtual {v8, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 20
    invoke-virtual {v8, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 21
    invoke-virtual {v8, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 22
    invoke-virtual {v8, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 23
    invoke-virtual {v8, v3}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 24
    invoke-virtual {v8, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 25
    invoke-virtual {v8, v5}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 26
    invoke-virtual {v8, v6}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 27
    invoke-virtual {v8, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 28
    invoke-static {v8}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object p1

    iput-object p1, p0, Lnet/time4j/history/d;->o:Ljava/util/Set;

    return-void

    .line 29
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "Missing era preference."

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 30
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "Missing historic variant."

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 31
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "At least one cutover event must be present in chronological history."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private A(Lnet/time4j/history/h;)Z
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p1}, Lnet/time4j/history/h;->c()Lnet/time4j/history/j;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Lnet/time4j/history/h;->e()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {v0, v1}, Lnet/time4j/history/j;->a(I)I

    .line 12
    move-result v0

    .line 13
    sget-object v1, Lnet/time4j/history/d;->s:Lnet/time4j/history/d;

    .line 15
    const v2, 0x3b9a79c9

    .line 18
    const/4 v3, 0x1

    .line 19
    const/4 v4, 0x0

    .line 20
    if-ne p0, v1, :cond_3

    .line 22
    const/16 v1, -0x1584

    .line 24
    if-lt v0, v1, :cond_2

    .line 26
    if-ne v0, v1, :cond_0

    .line 28
    invoke-virtual {p1}, Lnet/time4j/history/h;->d()I

    .line 31
    move-result p1

    .line 32
    const/16 v1, 0x9

    .line 34
    if-lt p1, v1, :cond_2

    .line 36
    :cond_0
    if-le v0, v2, :cond_1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    return v4

    .line 40
    :cond_2
    :goto_0
    return v3

    .line 41
    :cond_3
    sget-object p1, Lnet/time4j/history/d;->r:Lnet/time4j/history/d;

    .line 43
    if-ne p0, p1, :cond_5

    .line 45
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 48
    move-result p1

    .line 49
    if-le p1, v2, :cond_4

    .line 51
    return v3

    .line 52
    :cond_4
    return v4

    .line 53
    :cond_5
    sget-object p1, Lnet/time4j/history/d;->q:Lnet/time4j/history/d;

    .line 55
    if-ne p0, p1, :cond_7

    .line 57
    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    .line 60
    move-result p1

    .line 61
    const v0, 0x3b9ac9ff

    .line 64
    if-le p1, v0, :cond_6

    .line 66
    return v3

    .line 67
    :cond_6
    return v4

    .line 68
    :cond_7
    const/16 p1, -0x2c

    .line 70
    if-lt v0, p1, :cond_9

    .line 72
    const/16 p1, 0x270f

    .line 74
    if-le v0, p1, :cond_8

    .line 76
    goto :goto_1

    .line 77
    :cond_8
    return v4

    .line 78
    :cond_9
    :goto_1
    return v3
.end method

.method public static D(Ljava/util/Locale;)Lnet/time4j/history/d;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0}, Ljava/util/Locale;->getVariant()Ljava/lang/String;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_0

    .line 15
    const-string v1, "-"

    .line 17
    invoke-static {v0, v1}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {p0}, Ljava/util/Locale;->getVariant()Ljava/lang/String;

    .line 24
    move-result-object p0

    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    move-result-object v0

    .line 32
    sget-object p0, Lnet/time4j/history/d;->y:Ljava/util/Map;

    .line 34
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lnet/time4j/history/d;

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    const/4 p0, 0x0

    .line 42
    :goto_0
    if-nez p0, :cond_1

    .line 44
    sget-object p0, Lnet/time4j/history/d;->y:Ljava/util/Map;

    .line 46
    invoke-interface {p0, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    move-result-object p0

    .line 50
    check-cast p0, Lnet/time4j/history/d;

    .line 52
    :cond_1
    if-nez p0, :cond_2

    .line 54
    sget-object p0, Lnet/time4j/history/d;->w:Lnet/time4j/history/d;

    .line 56
    :cond_2
    return-object p0
.end method

.method public static E()Lnet/time4j/history/d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/d;->w:Lnet/time4j/history/d;

    .line 3
    return-object v0
.end method

.method private static F(J)Lnet/time4j/history/d;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/history/d;

    .line 3
    sget-wide v1, Lnet/time4j/history/d;->v:J

    .line 5
    cmp-long v1, p0, v1

    .line 7
    if-nez v1, :cond_0

    .line 9
    sget-object v1, Lnet/time4j/history/internal/b;->INTRODUCTION_ON_1582_10_15:Lnet/time4j/history/internal/b;

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-object v1, Lnet/time4j/history/internal/b;->SINGLE_CUTOVER_DATE:Lnet/time4j/history/internal/b;

    .line 14
    :goto_0
    new-instance v2, Lnet/time4j/history/f;

    .line 16
    sget-object v3, Lnet/time4j/history/c;->JULIAN:Lnet/time4j/history/c;

    .line 18
    sget-object v4, Lnet/time4j/history/c;->GREGORIAN:Lnet/time4j/history/c;

    .line 20
    invoke-direct {v2, p0, p1, v3, v4}, Lnet/time4j/history/f;-><init>(JLnet/time4j/history/c;Lnet/time4j/history/c;)V

    .line 23
    invoke-static {v2}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    .line 26
    move-result-object p0

    .line 27
    invoke-direct {v0, v1, p0}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;)V

    .line 30
    return-object v0
.end method

.method public static G(Lnet/time4j/l0;)Lnet/time4j/history/d;
    .locals 4

    .prologue
    .line 1
    invoke-static {}, Lnet/time4j/l0;->Y0()Lnet/time4j/engine/j0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lnet/time4j/engine/j0;->m0()Lnet/time4j/engine/m0;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lnet/time4j/l0;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    sget-object p0, Lnet/time4j/history/d;->r:Lnet/time4j/history/d;

    .line 17
    return-object p0

    .line 18
    :cond_0
    invoke-static {}, Lnet/time4j/l0;->Y0()Lnet/time4j/engine/j0;

    .line 21
    move-result-object v0

    .line 22
    invoke-virtual {v0}, Lnet/time4j/engine/j0;->n0()Lnet/time4j/engine/m0;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p0, v0}, Lnet/time4j/l0;->equals(Ljava/lang/Object;)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_1

    .line 32
    sget-object p0, Lnet/time4j/history/d;->q:Lnet/time4j/history/d;

    .line 34
    return-object p0

    .line 35
    :cond_1
    sget-object v0, Lnet/time4j/engine/b0;->MODIFIED_JULIAN_DATE:Lnet/time4j/engine/b0;

    .line 37
    invoke-virtual {p0, v0}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 40
    move-result-object p0

    .line 41
    check-cast p0, Ljava/lang/Long;

    .line 43
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 46
    move-result-wide v0

    .line 47
    invoke-static {v0, v1}, Lnet/time4j/history/d;->c(J)V

    .line 50
    sget-wide v2, Lnet/time4j/history/d;->v:J

    .line 52
    cmp-long p0, v0, v2

    .line 54
    if-nez p0, :cond_2

    .line 56
    sget-object p0, Lnet/time4j/history/d;->w:Lnet/time4j/history/d;

    .line 58
    return-object p0

    .line 59
    :cond_2
    invoke-static {v0, v1}, Lnet/time4j/history/d;->F(J)Lnet/time4j/history/d;

    .line 62
    move-result-object p0

    .line 63
    return-object p0
.end method

.method public static H()Lnet/time4j/history/d;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/d;->x:Lnet/time4j/history/d;

    .line 3
    return-object v0
.end method

.method private static c(J)V
    .locals 2

    .prologue
    .line 1
    sget-wide v0, Lnet/time4j/history/d;->v:J

    .line 3
    cmp-long p0, p0, v0

    .line 5
    if-ltz p0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 10
    const-string p1, "Gregorian calendar did not exist before 1582-10-15"

    .line 12
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 15
    throw p0
.end method

.method public static j(Ljava/lang/String;)Lnet/time4j/history/d;
    .locals 14

    .prologue
    .line 1
    const-string v0, "historic-"

    .line 3
    invoke-virtual {p0, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_d

    .line 9
    const/16 v0, 0x9

    .line 11
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, ":"

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 20
    move-result-object v0

    .line 21
    array-length v1, v0

    .line 22
    if-eqz v1, :cond_c

    .line 24
    const/4 v1, 0x0

    .line 25
    aget-object v2, v0, v1

    .line 27
    invoke-static {v2}, Lnet/time4j/history/internal/b;->valueOf(Ljava/lang/String;)Lnet/time4j/history/internal/b;

    .line 30
    move-result-object v2

    .line 31
    sget-object v3, Lnet/time4j/history/d$a;->a:[I

    .line 33
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 36
    move-result v4

    .line 37
    aget v3, v3, v4

    .line 39
    const/4 v4, 0x1

    .line 40
    const/4 v5, 0x2

    .line 41
    packed-switch v3, :pswitch_data_0

    .line 44
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 46
    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 49
    move-result-object v0

    .line 50
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p0

    .line 54
    :pswitch_0
    invoke-static {v0, p0}, Lnet/time4j/history/d;->r([Ljava/lang/String;Ljava/lang/String;)Lnet/time4j/l0;

    .line 57
    move-result-object v2

    .line 58
    invoke-static {v2}, Lnet/time4j/history/d;->G(Lnet/time4j/l0;)Lnet/time4j/history/d;

    .line 61
    move-result-object v2

    .line 62
    :goto_0
    move v3, v5

    .line 63
    goto :goto_1

    .line 64
    :pswitch_1
    invoke-static {v0, p0}, Lnet/time4j/history/d;->r([Ljava/lang/String;Ljava/lang/String;)Lnet/time4j/l0;

    .line 67
    move-result-object v2

    .line 68
    const/16 v3, 0xf

    .line 70
    const/16 v6, 0x62e

    .line 72
    const/16 v7, 0xa

    .line 74
    invoke-static {v6, v7, v3}, Lnet/time4j/l0;->x1(III)Lnet/time4j/l0;

    .line 77
    move-result-object v3

    .line 78
    invoke-virtual {v2, v3}, Lnet/time4j/l0;->equals(Ljava/lang/Object;)Z

    .line 81
    move-result v2

    .line 82
    if-eqz v2, :cond_0

    .line 84
    sget-object v2, Lnet/time4j/history/d;->w:Lnet/time4j/history/d;

    .line 86
    goto :goto_0

    .line 87
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 89
    const-string v1, "Inconsistent cutover date: "

    .line 91
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 94
    move-result-object p0

    .line 95
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 98
    throw v0

    .line 99
    :pswitch_2
    sget-object v2, Lnet/time4j/history/d;->x:Lnet/time4j/history/d;

    .line 101
    move v3, v4

    .line 102
    :goto_1
    aget-object v6, v0, v3

    .line 104
    const-string v7, "="

    .line 106
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 109
    move-result-object v6

    .line 110
    aget-object v8, v6, v1

    .line 112
    const-string v9, "ancient-julian-leap-years"

    .line 114
    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 117
    move-result v8

    .line 118
    const-string v9, ","

    .line 120
    if-eqz v8, :cond_2

    .line 122
    aget-object v6, v6, v4

    .line 124
    invoke-static {v6, v4, v4}, Landroidx/core/content/g;->a(Ljava/lang/String;II)Ljava/lang/String;

    .line 127
    move-result-object v6

    .line 128
    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    .line 131
    move-result v8

    .line 132
    if-nez v8, :cond_2

    .line 134
    invoke-virtual {v6, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 137
    move-result-object v6

    .line 138
    array-length v8, v6

    .line 139
    new-array v8, v8, [I

    .line 141
    move v10, v1

    .line 142
    :goto_2
    array-length v11, v6

    .line 143
    if-ge v10, v11, :cond_1

    .line 145
    aget-object v11, v6, v10

    .line 147
    invoke-static {v11}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 150
    move-result v11

    .line 151
    rsub-int/lit8 v11, v11, 0x1

    .line 153
    aput v11, v8, v10

    .line 155
    add-int/lit8 v10, v10, 0x1

    .line 157
    goto :goto_2

    .line 158
    :cond_1
    invoke-static {v8}, Lnet/time4j/history/a;->f([I)Lnet/time4j/history/a;

    .line 161
    move-result-object v6

    .line 162
    invoke-virtual {v2, v6}, Lnet/time4j/history/d;->I(Lnet/time4j/history/a;)Lnet/time4j/history/d;

    .line 165
    move-result-object v2

    .line 166
    :cond_2
    add-int/lit8 v6, v3, 0x1

    .line 168
    aget-object v6, v0, v6

    .line 170
    invoke-virtual {v6, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 173
    move-result-object v6

    .line 174
    aget-object v8, v6, v1

    .line 176
    const-string v10, "new-year-strategy"

    .line 178
    invoke-virtual {v8, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 181
    move-result v8

    .line 182
    if-eqz v8, :cond_7

    .line 184
    aget-object v6, v6, v4

    .line 186
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 189
    move-result v8

    .line 190
    sub-int/2addr v8, v4

    .line 191
    invoke-virtual {v6, v4, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 194
    move-result-object v6

    .line 195
    invoke-virtual {v6, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 198
    move-result-object v6

    .line 199
    const/4 v8, 0x0

    .line 200
    move v10, v1

    .line 201
    :goto_3
    array-length v11, v6

    .line 202
    if-ge v10, v11, :cond_6

    .line 204
    aget-object v11, v6, v10

    .line 206
    const-string v12, "->"

    .line 208
    invoke-virtual {v11, v12}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 211
    move-result-object v11

    .line 212
    aget-object v12, v11, v1

    .line 214
    invoke-static {v12}, Lnet/time4j/history/n;->valueOf(Ljava/lang/String;)Lnet/time4j/history/n;

    .line 217
    move-result-object v12

    .line 218
    array-length v13, v11

    .line 219
    if-ne v13, v5, :cond_3

    .line 221
    aget-object v11, v11, v4

    .line 223
    invoke-static {v11}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 226
    move-result v11

    .line 227
    goto :goto_4

    .line 228
    :cond_3
    const v11, 0x7fffffff

    .line 231
    :goto_4
    if-nez v8, :cond_5

    .line 233
    sget-object v13, Lnet/time4j/history/n;->BEGIN_OF_JANUARY:Lnet/time4j/history/n;

    .line 235
    if-ne v12, v13, :cond_4

    .line 237
    const/16 v13, 0x237

    .line 239
    if-ne v11, v13, :cond_4

    .line 241
    goto :goto_5

    .line 242
    :cond_4
    invoke-virtual {v12, v11}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 245
    move-result-object v8

    .line 246
    goto :goto_5

    .line 247
    :cond_5
    invoke-virtual {v12, v11}, Lnet/time4j/history/n;->d(I)Lnet/time4j/history/o;

    .line 250
    move-result-object v11

    .line 251
    invoke-virtual {v8, v11}, Lnet/time4j/history/o;->b(Lnet/time4j/history/o;)Lnet/time4j/history/o;

    .line 254
    move-result-object v8

    .line 255
    :goto_5
    add-int/lit8 v10, v10, 0x1

    .line 257
    goto :goto_3

    .line 258
    :cond_6
    invoke-virtual {v2, v8}, Lnet/time4j/history/d;->K(Lnet/time4j/history/o;)Lnet/time4j/history/d;

    .line 261
    move-result-object v2

    .line 262
    :cond_7
    add-int/2addr v3, v5

    .line 263
    aget-object v0, v0, v3

    .line 265
    invoke-virtual {v0, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 268
    move-result-object v0

    .line 269
    aget-object v3, v0, v1

    .line 271
    const-string v6, "era-preference"

    .line 273
    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 276
    move-result v3

    .line 277
    if-eqz v3, :cond_b

    .line 279
    aget-object v0, v0, v4

    .line 281
    invoke-static {v0, v4, v4}, Landroidx/core/content/g;->a(Ljava/lang/String;II)Ljava/lang/String;

    .line 284
    move-result-object v0

    .line 285
    const-string v3, "default"

    .line 287
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 290
    move-result v3

    .line 291
    if-nez v3, :cond_b

    .line 293
    invoke-virtual {v0, v9}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 296
    move-result-object v0

    .line 297
    :try_start_0
    aget-object v1, v0, v1

    .line 299
    const/4 v3, 0x5

    .line 300
    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 303
    move-result-object v1

    .line 304
    invoke-static {v1}, Lnet/time4j/history/j;->valueOf(Ljava/lang/String;)Lnet/time4j/history/j;

    .line 307
    move-result-object v1

    .line 308
    aget-object v6, v0, v4

    .line 310
    const/4 v7, 0x7

    .line 311
    invoke-virtual {v6, v7}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 314
    move-result-object v6

    .line 315
    invoke-static {v6}, Lnet/time4j/format/expert/n;->i(Ljava/lang/CharSequence;)Lnet/time4j/l0;

    .line 318
    move-result-object v6

    .line 319
    aget-object v0, v0, v5

    .line 321
    invoke-virtual {v0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 324
    move-result-object v0

    .line 325
    invoke-static {v0}, Lnet/time4j/format/expert/n;->i(Ljava/lang/CharSequence;)Lnet/time4j/l0;

    .line 328
    move-result-object v0

    .line 329
    sget-object v3, Lnet/time4j/history/d$a;->b:[I

    .line 331
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 334
    move-result v1

    .line 335
    aget v1, v3, v1

    .line 337
    if-eq v1, v4, :cond_a

    .line 339
    if-eq v1, v5, :cond_9

    .line 341
    const/4 v3, 0x3

    .line 342
    if-ne v1, v3, :cond_8

    .line 344
    invoke-static {v6, v0}, Lnet/time4j/history/g;->b(Lnet/time4j/l0;Lnet/time4j/l0;)Lnet/time4j/history/g;

    .line 347
    move-result-object v0

    .line 348
    invoke-virtual {v2, v0}, Lnet/time4j/history/d;->J(Lnet/time4j/history/g;)Lnet/time4j/history/d;

    .line 351
    move-result-object p0

    .line 352
    return-object p0

    .line 353
    :cond_8
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 355
    new-instance v1, Ljava/lang/StringBuilder;

    .line 357
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 360
    const-string v2, "BC/AD not allowed as era preference: "

    .line 362
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 365
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 368
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 371
    move-result-object v1

    .line 372
    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 375
    throw v0

    .line 376
    :cond_9
    invoke-static {v6, v0}, Lnet/time4j/history/g;->d(Lnet/time4j/l0;Lnet/time4j/l0;)Lnet/time4j/history/g;

    .line 379
    move-result-object v0

    .line 380
    invoke-virtual {v2, v0}, Lnet/time4j/history/d;->J(Lnet/time4j/history/g;)Lnet/time4j/history/d;

    .line 383
    move-result-object p0

    .line 384
    return-object p0

    .line 385
    :cond_a
    invoke-static {v6, v0}, Lnet/time4j/history/g;->g(Lnet/time4j/l0;Lnet/time4j/l0;)Lnet/time4j/history/g;

    .line 388
    move-result-object v0

    .line 389
    invoke-virtual {v2, v0}, Lnet/time4j/history/d;->J(Lnet/time4j/history/g;)Lnet/time4j/history/d;

    .line 392
    move-result-object p0
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 393
    return-object p0

    .line 394
    :catch_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 396
    const-string v1, "Invalid date syntax: "

    .line 398
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 401
    move-result-object p0

    .line 402
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 405
    throw v0

    .line 406
    :cond_b
    return-object v2

    .line 407
    :pswitch_3
    sget-object p0, Lnet/time4j/history/d;->s:Lnet/time4j/history/d;

    .line 409
    return-object p0

    .line 410
    :pswitch_4
    sget-object p0, Lnet/time4j/history/d;->r:Lnet/time4j/history/d;

    .line 412
    return-object p0

    .line 413
    :pswitch_5
    sget-object p0, Lnet/time4j/history/d;->q:Lnet/time4j/history/d;

    .line 415
    return-object p0

    .line 416
    :cond_c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 418
    const-string v0, "Invalid variant description."

    .line 420
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 423
    throw p0

    .line 424
    :cond_d
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 426
    const-string v1, "Variant does not start with \"historic-\": "

    .line 428
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 431
    move-result-object p0

    .line 432
    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 435
    throw v0

    .line 41
    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private static r([Ljava/lang/String;Ljava/lang/String;)Lnet/time4j/l0;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    aget-object p0, p0, v0

    .line 4
    const-string v1, "="

    .line 6
    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    .line 9
    move-result-object p0

    .line 10
    array-length v1, p0

    .line 11
    const/4 v2, 0x2

    .line 12
    if-ne v1, v2, :cond_1

    .line 14
    const/4 v1, 0x0

    .line 15
    aget-object v1, p0, v1

    .line 17
    const-string v2, "cutover"

    .line 19
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 22
    move-result v1

    .line 23
    if-eqz v1, :cond_0

    .line 25
    :try_start_0
    sget-object v1, Lnet/time4j/format/expert/n;->m:Lnet/time4j/format/expert/c;

    .line 27
    aget-object p0, p0, v0

    .line 29
    invoke-virtual {v1, p0}, Lnet/time4j/format/expert/c;->j(Ljava/lang/CharSequence;)Ljava/lang/Object;

    .line 32
    move-result-object p0

    .line 33
    check-cast p0, Lnet/time4j/l0;
    :try_end_0
    .catch Ljava/text/ParseException; {:try_start_0 .. :try_end_0} :catch_0

    .line 35
    return-object p0

    .line 36
    :catch_0
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 38
    const-string v0, "Invalid cutover definition: "

    .line 40
    invoke-static {v0, p1}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 43
    move-result-object p1

    .line 44
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p0

    .line 48
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 50
    const-string v0, "Invalid syntax in variant description: "

    .line 52
    invoke-static {v0, p1}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 55
    move-result-object p1

    .line 56
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 59
    throw p0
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

.method private u()Lnet/time4j/history/b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lnet/time4j/history/a;->d()Lnet/time4j/history/b;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    sget-object v0, Lnet/time4j/history/c;->JULIAN:Lnet/time4j/history/c;

    .line 12
    return-object v0
.end method

.method private writeReplace()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/history/SPX;

    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-direct {v0, p0, v1}, Lnet/time4j/history/SPX;-><init>(Ljava/lang/Object;I)V

    .line 7
    return-object v0
.end method

.method private static z(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    if-nez p0, :cond_1

    .line 3
    if-nez p1, :cond_0

    .line 5
    const/4 p0, 0x1

    .line 6
    return p0

    .line 7
    :cond_0
    const/4 p0, 0x0

    .line 8
    return p0

    .line 9
    :cond_1
    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 12
    move-result p0

    .line 13
    return p0
.end method


# virtual methods
.method public B(Lnet/time4j/history/h;)Z
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    if-eqz p1, :cond_1

    .line 4
    invoke-direct {p0, p1}, Lnet/time4j/history/d;->A(Lnet/time4j/history/h;)Z

    .line 7
    move-result v1

    .line 8
    if-eqz v1, :cond_0

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {p0, p1}, Lnet/time4j/history/d;->k(Lnet/time4j/history/h;)Lnet/time4j/history/b;

    .line 14
    move-result-object v1

    .line 15
    if-eqz v1, :cond_1

    .line 17
    invoke-interface {v1, p1}, Lnet/time4j/history/b;->b(Lnet/time4j/history/h;)Z

    .line 20
    move-result p1

    .line 21
    if-eqz p1, :cond_1

    .line 23
    const/4 p1, 0x1

    .line 24
    return p1

    .line 25
    :cond_1
    :goto_0
    return v0
.end method

.method public C()Lnet/time4j/format/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/format/v<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        alt = "L"
        format = "M"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->k:Lnet/time4j/format/v;

    .line 3
    return-object v0
.end method

.method public I(Lnet/time4j/history/a;)Lnet/time4j/history/d;
    .locals 7

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    invoke-virtual {p0}, Lnet/time4j/history/d;->y()Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    return-object p0

    .line 10
    :cond_0
    new-instance v1, Lnet/time4j/history/d;

    .line 12
    iget-object v2, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 14
    iget-object v3, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 16
    iget-object v5, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 18
    iget-object v6, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 20
    move-object v4, p1

    .line 21
    invoke-direct/range {v1 .. v6}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;Lnet/time4j/history/a;Lnet/time4j/history/o;Lnet/time4j/history/g;)V

    .line 24
    return-object v1

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    .line 27
    const-string v0, "Missing ancient julian leap years."

    .line 29
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p1
.end method

.method public J(Lnet/time4j/history/g;)Lnet/time4j/history/d;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 3
    invoke-virtual {p1, v0}, Lnet/time4j/history/g;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    invoke-virtual {p0}, Lnet/time4j/history/d;->y()Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance v1, Lnet/time4j/history/d;

    .line 18
    iget-object v2, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 20
    iget-object v3, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 22
    iget-object v4, p0, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    .line 24
    iget-object v5, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 26
    move-object v6, p1

    .line 27
    invoke-direct/range {v1 .. v6}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;Lnet/time4j/history/a;Lnet/time4j/history/o;Lnet/time4j/history/g;)V

    .line 30
    return-object v1

    .line 31
    :cond_1
    :goto_0
    return-object p0
.end method

.method public K(Lnet/time4j/history/o;)Lnet/time4j/history/d;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/o;->d:Lnet/time4j/history/o;

    .line 3
    invoke-virtual {p1, v0}, Lnet/time4j/history/o;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iget-object p1, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 11
    if-nez p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    new-instance v0, Lnet/time4j/history/d;

    .line 16
    iget-object v1, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 18
    iget-object v2, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 20
    iget-object v3, p0, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    .line 22
    const/4 v4, 0x0

    .line 23
    iget-object v5, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 25
    invoke-direct/range {v0 .. v5}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;Lnet/time4j/history/a;Lnet/time4j/history/o;Lnet/time4j/history/g;)V

    .line 28
    return-object v0

    .line 29
    :cond_1
    invoke-virtual {p0}, Lnet/time4j/history/d;->y()Z

    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_2

    .line 35
    :goto_0
    return-object p0

    .line 36
    :cond_2
    new-instance v1, Lnet/time4j/history/d;

    .line 38
    iget-object v2, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 40
    iget-object v3, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 42
    iget-object v4, p0, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    .line 44
    iget-object v6, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 46
    move-object v5, p1

    .line 47
    invoke-direct/range {v1 .. v6}, Lnet/time4j/history/d;-><init>(Lnet/time4j/history/internal/b;Ljava/util/List;Lnet/time4j/history/a;Lnet/time4j/history/o;Lnet/time4j/history/g;)V

    .line 50
    return-object v1
.end method

.method public L(Lnet/time4j/history/p;)Lnet/time4j/engine/q;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/history/p;",
            ")",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/history/d$a;->c:[I

    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result v1

    .line 7
    aget v0, v0, v1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_2

    .line 12
    const/4 v1, 0x2

    .line 13
    if-eq v0, v1, :cond_1

    .line 15
    const/4 v1, 0x3

    .line 16
    if-ne v0, v1, :cond_0

    .line 18
    iget-object p1, p0, Lnet/time4j/history/d;->j:Lnet/time4j/engine/q;

    .line 20
    return-object p1

    .line 21
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 23
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 26
    move-result-object p1

    .line 27
    invoke-direct {v0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 30
    throw v0

    .line 31
    :cond_1
    iget-object p1, p0, Lnet/time4j/history/d;->i:Lnet/time4j/engine/q;

    .line 33
    return-object p1

    .line 34
    :cond_2
    iget-object p1, p0, Lnet/time4j/history/d;->h:Lnet/time4j/format/v;

    .line 36
    return-object p1
.end method

.method public M()Lnet/time4j/format/v;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/format/v<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "y"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->h:Lnet/time4j/format/v;

    .line 3
    return-object v0
.end method

.method a(Lnet/time4j/history/h;)Lnet/time4j/history/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lnet/time4j/history/d;->k(Lnet/time4j/history/h;)Lnet/time4j/history/b;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-object p1

    .line 8
    :cond_0
    invoke-interface {v0, p1}, Lnet/time4j/history/b;->d(Lnet/time4j/history/h;)I

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1}, Lnet/time4j/history/h;->b()I

    .line 15
    move-result v1

    .line 16
    if-ge v0, v1, :cond_1

    .line 18
    invoke-virtual {p1}, Lnet/time4j/history/h;->c()Lnet/time4j/history/j;

    .line 21
    move-result-object v1

    .line 22
    invoke-virtual {p1}, Lnet/time4j/history/h;->e()I

    .line 25
    move-result v2

    .line 26
    invoke-virtual {p1}, Lnet/time4j/history/h;->d()I

    .line 29
    move-result p1

    .line 30
    invoke-static {v1, v2, p1, v0}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 33
    move-result-object p1

    .line 34
    :cond_1
    return-object p1
.end method

.method public b()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->n:Lnet/time4j/engine/q;

    .line 3
    return-object v0
.end method

.method public d(Lnet/time4j/history/h;)Lnet/time4j/l0;
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lnet/time4j/history/d;->A(Lnet/time4j/history/h;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    invoke-virtual {p0, p1}, Lnet/time4j/history/d;->k(Lnet/time4j/history/h;)Lnet/time4j/history/b;

    .line 10
    move-result-object v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v0, p1}, Lnet/time4j/history/b;->c(Lnet/time4j/history/h;)J

    .line 16
    move-result-wide v0

    .line 17
    sget-object p1, Lnet/time4j/engine/b0;->MODIFIED_JULIAN_DATE:Lnet/time4j/engine/b0;

    .line 19
    invoke-static {v0, v1, p1}, Lnet/time4j/l0;->C1(JLnet/time4j/engine/b0;)Lnet/time4j/l0;

    .line 22
    move-result-object p1

    .line 23
    return-object p1

    .line 24
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 26
    new-instance v1, Ljava/lang/StringBuilder;

    .line 28
    const-string v2, "Invalid historic date: "

    .line 30
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 43
    throw v0

    .line 44
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 46
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    const-string v2, "Out of supported range: "

    .line 50
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 53
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 59
    move-result-object p1

    .line 60
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 63
    throw v0
.end method

.method public e(Lnet/time4j/l0;)Lnet/time4j/history/h;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/engine/b0;->MODIFIED_JULIAN_DATE:Lnet/time4j/engine/b0;

    .line 3
    invoke-virtual {p1, v0}, Lnet/time4j/engine/r;->v(Lnet/time4j/engine/q;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/lang/Long;

    .line 9
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 12
    move-result-wide v0

    .line 13
    iget-object v2, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 15
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 18
    move-result v2

    .line 19
    add-int/lit8 v2, v2, -0x1

    .line 21
    :goto_0
    if-ltz v2, :cond_1

    .line 23
    iget-object v3, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 25
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Lnet/time4j/history/f;

    .line 31
    iget-wide v4, v3, Lnet/time4j/history/f;->a:J

    .line 33
    cmp-long v4, v0, v4

    .line 35
    if-ltz v4, :cond_0

    .line 37
    iget-object v2, v3, Lnet/time4j/history/f;->b:Lnet/time4j/history/c;

    .line 39
    invoke-interface {v2, v0, v1}, Lnet/time4j/history/b;->a(J)Lnet/time4j/history/h;

    .line 42
    move-result-object v2

    .line 43
    goto :goto_1

    .line 44
    :cond_0
    add-int/lit8 v2, v2, -0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    const/4 v2, 0x0

    .line 48
    :goto_1
    if-nez v2, :cond_2

    .line 50
    invoke-direct {p0}, Lnet/time4j/history/d;->u()Lnet/time4j/history/b;

    .line 53
    move-result-object v2

    .line 54
    invoke-interface {v2, v0, v1}, Lnet/time4j/history/b;->a(J)Lnet/time4j/history/h;

    .line 57
    move-result-object v2

    .line 58
    :cond_2
    iget-object v0, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 60
    invoke-virtual {v0, v2, p1}, Lnet/time4j/history/g;->f(Lnet/time4j/history/h;Lnet/time4j/l0;)Lnet/time4j/history/j;

    .line 63
    move-result-object p1

    .line 64
    invoke-virtual {v2}, Lnet/time4j/history/h;->c()Lnet/time4j/history/j;

    .line 67
    move-result-object v0

    .line 68
    if-eq p1, v0, :cond_3

    .line 70
    invoke-virtual {v2}, Lnet/time4j/history/h;->c()Lnet/time4j/history/j;

    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {v2}, Lnet/time4j/history/h;->e()I

    .line 77
    move-result v1

    .line 78
    invoke-virtual {p1, v0, v1}, Lnet/time4j/history/j;->d(Lnet/time4j/history/j;I)I

    .line 81
    move-result v0

    .line 82
    invoke-virtual {v2}, Lnet/time4j/history/h;->d()I

    .line 85
    move-result v1

    .line 86
    invoke-virtual {v2}, Lnet/time4j/history/h;->b()I

    .line 89
    move-result v2

    .line 90
    invoke-static {p1, v0, v1, v2}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 93
    move-result-object v2

    .line 94
    :cond_3
    invoke-direct {p0, v2}, Lnet/time4j/history/d;->A(Lnet/time4j/history/h;)Z

    .line 97
    move-result p1

    .line 98
    if-nez p1, :cond_4

    .line 100
    return-object v2

    .line 101
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 103
    new-instance v0, Ljava/lang/StringBuilder;

    .line 105
    const-string v1, "Out of supported range: "

    .line 107
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 110
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 113
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 116
    move-result-object v0

    .line 117
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 120
    throw p1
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
    instance-of v1, p1, Lnet/time4j/history/d;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_3

    .line 10
    check-cast p1, Lnet/time4j/history/d;

    .line 12
    iget-object v1, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 14
    iget-object v3, p1, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 16
    if-ne v1, v3, :cond_3

    .line 18
    iget-object v1, p0, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    .line 20
    iget-object v3, p1, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    .line 22
    invoke-static {v1, v3}, Lnet/time4j/history/d;->z(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 25
    move-result v1

    .line 26
    if-eqz v1, :cond_3

    .line 28
    iget-object v1, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 30
    iget-object v3, p1, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 32
    invoke-static {v1, v3}, Lnet/time4j/history/d;->z(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    move-result v1

    .line 36
    if-eqz v1, :cond_3

    .line 38
    iget-object v1, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 40
    iget-object v3, p1, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 42
    invoke-virtual {v1, v3}, Lnet/time4j/history/g;->equals(Ljava/lang/Object;)Z

    .line 45
    move-result v1

    .line 46
    if-eqz v1, :cond_3

    .line 48
    iget-object v1, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 50
    sget-object v3, Lnet/time4j/history/internal/b;->SINGLE_CUTOVER_DATE:Lnet/time4j/history/internal/b;

    .line 52
    if-ne v1, v3, :cond_2

    .line 54
    iget-object v1, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 56
    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 59
    move-result-object v1

    .line 60
    check-cast v1, Lnet/time4j/history/f;

    .line 62
    iget-wide v3, v1, Lnet/time4j/history/f;->a:J

    .line 64
    iget-object p1, p1, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 66
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 69
    move-result-object p1

    .line 70
    check-cast p1, Lnet/time4j/history/f;

    .line 72
    iget-wide v5, p1, Lnet/time4j/history/f;->a:J

    .line 74
    cmp-long p1, v3, v5

    .line 76
    if-nez p1, :cond_1

    .line 78
    goto :goto_0

    .line 79
    :cond_1
    return v2

    .line 80
    :cond_2
    :goto_0
    return v0

    .line 81
    :cond_3
    return v2
.end method

.method public f()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/history/h;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->f:Lnet/time4j/engine/q;

    .line 3
    return-object v0
.end method

.method public g()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "d"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->l:Lnet/time4j/format/v;

    .line 3
    return-object v0
.end method

.method public h()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "D"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->m:Lnet/time4j/format/v;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 3
    sget-object v1, Lnet/time4j/history/internal/b;->SINGLE_CUTOVER_DATE:Lnet/time4j/history/internal/b;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, Lnet/time4j/history/f;

    .line 16
    iget-wide v0, v0, Lnet/time4j/history/f;->a:J

    .line 18
    const/16 v2, 0x20

    .line 20
    shl-long v2, v0, v2

    .line 22
    xor-long/2addr v0, v2

    .line 23
    long-to-int v0, v0

    .line 24
    return v0

    .line 25
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 28
    move-result v0

    .line 29
    return v0
.end method

.method public i()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/history/j;",
            ">;"
        }
    .end annotation

    .annotation runtime Lnet/time4j/engine/d0;
        format = "G"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->g:Lnet/time4j/engine/q;

    .line 3
    return-object v0
.end method

.method k(Lnet/time4j/history/h;)Lnet/time4j/history/b;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    :goto_0
    if-ltz v0, :cond_2

    .line 11
    iget-object v1, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 13
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Lnet/time4j/history/f;

    .line 19
    iget-object v2, v1, Lnet/time4j/history/f;->c:Lnet/time4j/history/h;

    .line 21
    invoke-virtual {p1, v2}, Lnet/time4j/history/h;->a(Lnet/time4j/history/h;)I

    .line 24
    move-result v2

    .line 25
    if-ltz v2, :cond_0

    .line 27
    iget-object p1, v1, Lnet/time4j/history/f;->b:Lnet/time4j/history/c;

    .line 29
    return-object p1

    .line 30
    :cond_0
    iget-object v1, v1, Lnet/time4j/history/f;->d:Lnet/time4j/history/h;

    .line 32
    invoke-virtual {p1, v1}, Lnet/time4j/history/h;->a(Lnet/time4j/history/h;)I

    .line 35
    move-result v1

    .line 36
    if-lez v1, :cond_1

    .line 38
    const/4 p1, 0x0

    .line 39
    return-object p1

    .line 40
    :cond_1
    add-int/lit8 v0, v0, -0x1

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-direct {p0}, Lnet/time4j/history/d;->u()Lnet/time4j/history/b;

    .line 46
    move-result-object p1

    .line 47
    return-object p1
.end method

.method public l()Lnet/time4j/history/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 8
    const-string v1, "No historic julian leap years were defined."

    .line 10
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 13
    throw v0
.end method

.method public m(Lnet/time4j/history/j;I)Lnet/time4j/history/h;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lnet/time4j/history/d;->w()Lnet/time4j/history/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p1, p2}, Lnet/time4j/history/o;->d(Lnet/time4j/history/j;I)Lnet/time4j/history/h;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {p0, v0}, Lnet/time4j/history/d;->B(Lnet/time4j/history/h;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-virtual {p0, v0}, Lnet/time4j/history/d;->d(Lnet/time4j/history/h;)Lnet/time4j/l0;

    .line 18
    move-result-object p2

    .line 19
    iget-object v1, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 21
    invoke-virtual {v1, v0, p2}, Lnet/time4j/history/g;->f(Lnet/time4j/history/h;Lnet/time4j/l0;)Lnet/time4j/history/j;

    .line 24
    move-result-object p2

    .line 25
    if-eq p2, p1, :cond_0

    .line 27
    invoke-virtual {v0}, Lnet/time4j/history/h;->c()Lnet/time4j/history/j;

    .line 30
    move-result-object p1

    .line 31
    invoke-virtual {v0}, Lnet/time4j/history/h;->e()I

    .line 34
    move-result v1

    .line 35
    invoke-virtual {p2, p1, v1}, Lnet/time4j/history/j;->d(Lnet/time4j/history/j;I)I

    .line 38
    move-result p1

    .line 39
    invoke-virtual {v0}, Lnet/time4j/history/h;->d()I

    .line 42
    move-result v1

    .line 43
    invoke-virtual {v0}, Lnet/time4j/history/h;->b()I

    .line 46
    move-result v0

    .line 47
    invoke-static {p2, p1, v1, v0}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 50
    move-result-object p1

    .line 51
    return-object p1

    .line 52
    :cond_0
    return-object v0

    .line 53
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 55
    new-instance v1, Ljava/lang/StringBuilder;

    .line 57
    const-string v2, "Cannot determine valid New Year: "

    .line 59
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 65
    const-string p1, "-"

    .line 67
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 73
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 76
    move-result-object p1

    .line 77
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 80
    throw v0
.end method

.method public n()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lnet/time4j/engine/q<",
            "*>;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->o:Ljava/util/Set;

    .line 3
    return-object v0
.end method

.method o()Lnet/time4j/history/g;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 3
    return-object v0
.end method

.method p()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lnet/time4j/history/f;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public q()Lnet/time4j/l0;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lnet/time4j/history/f;

    .line 10
    iget-wide v0, v0, Lnet/time4j/history/f;->a:J

    .line 12
    const-wide/high16 v2, -0x8000000000000000L

    .line 14
    cmp-long v2, v0, v2

    .line 16
    if-eqz v2, :cond_0

    .line 18
    sget-object v2, Lnet/time4j/engine/b0;->MODIFIED_JULIAN_DATE:Lnet/time4j/engine/b0;

    .line 20
    invoke-static {v0, v1, v2}, Lnet/time4j/l0;->C1(JLnet/time4j/engine/b0;)Lnet/time4j/l0;

    .line 23
    move-result-object v0

    .line 24
    return-object v0

    .line 25
    :cond_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 27
    const-string v1, "Proleptic history without any gregorian reform date."

    .line 29
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 32
    throw v0
.end method

.method s()Lnet/time4j/history/internal/b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 3
    return-object v0
.end method

.method public t()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x40

    .line 3
    const-string v1, "historic-"

    .line 5
    invoke-static {v0, v1}, Landroidx/fragment/app/a;->a(ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    sget-object v1, Lnet/time4j/history/d$a;->a:[I

    .line 20
    iget-object v2, p0, Lnet/time4j/history/d;->a:Lnet/time4j/history/internal/b;

    .line 22
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 25
    move-result v2

    .line 26
    aget v1, v1, v2

    .line 28
    const/4 v2, 0x1

    .line 29
    if-eq v1, v2, :cond_3

    .line 31
    const/4 v3, 0x2

    .line 32
    if-eq v1, v3, :cond_3

    .line 34
    const/4 v3, 0x3

    .line 35
    if-eq v1, v3, :cond_3

    .line 37
    const/4 v3, 0x5

    .line 38
    if-eq v1, v3, :cond_0

    .line 40
    const/4 v3, 0x6

    .line 41
    if-eq v1, v3, :cond_0

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const-string v1, ":cutover="

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {p0}, Lnet/time4j/history/d;->q()Lnet/time4j/l0;

    .line 52
    move-result-object v1

    .line 53
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    :goto_0
    const-string v1, ":ancient-julian-leap-years="

    .line 58
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    iget-object v1, p0, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    .line 63
    if-eqz v1, :cond_2

    .line 65
    invoke-virtual {v1}, Lnet/time4j/history/a;->e()[I

    .line 68
    move-result-object v1

    .line 69
    const/16 v3, 0x5b

    .line 71
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 74
    const/4 v3, 0x0

    .line 75
    aget v3, v1, v3

    .line 77
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 80
    :goto_1
    array-length v3, v1

    .line 81
    if-ge v2, v3, :cond_1

    .line 83
    const/16 v3, 0x2c

    .line 85
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 88
    aget v3, v1, v2

    .line 90
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 93
    add-int/lit8 v2, v2, 0x1

    .line 95
    goto :goto_1

    .line 96
    :cond_1
    const/16 v1, 0x5d

    .line 98
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 101
    goto :goto_2

    .line 102
    :cond_2
    const-string v1, "[]"

    .line 104
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 107
    :goto_2
    const-string v1, ":new-year-strategy="

    .line 109
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 112
    invoke-virtual {p0}, Lnet/time4j/history/d;->w()Lnet/time4j/history/o;

    .line 115
    move-result-object v1

    .line 116
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 119
    const-string v1, ":era-preference="

    .line 121
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    iget-object v1, p0, Lnet/time4j/history/d;->e:Lnet/time4j/history/g;

    .line 126
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 129
    goto :goto_3

    .line 130
    :cond_3
    const-string v1, ":no-cutover"

    .line 132
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 135
    :goto_3
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 138
    move-result-object v0

    .line 139
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "ChronoHistory["

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0}, Lnet/time4j/history/d;->t()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, "]"

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public v(Lnet/time4j/history/j;I)I
    .locals 4

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    invoke-static {p1, p2, v1, v1}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 9
    move-result-object v0

    .line 10
    const/16 v2, 0xc

    .line 12
    const/16 v3, 0x1f

    .line 14
    invoke-static {p1, p2, v2, v3}, Lnet/time4j/history/h;->g(Lnet/time4j/history/j;III)Lnet/time4j/history/h;

    .line 17
    move-result-object p1

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    invoke-virtual {v0, p1, p2}, Lnet/time4j/history/o;->d(Lnet/time4j/history/j;I)Lnet/time4j/history/h;

    .line 22
    move-result-object v0

    .line 23
    sget-object v2, Lnet/time4j/history/j;->BC:Lnet/time4j/history/j;

    .line 25
    if-ne p1, v2, :cond_2

    .line 27
    if-ne p2, v1, :cond_1

    .line 29
    iget-object p1, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 31
    sget-object p2, Lnet/time4j/history/j;->AD:Lnet/time4j/history/j;

    .line 33
    invoke-virtual {p1, p2, v1}, Lnet/time4j/history/o;->d(Lnet/time4j/history/j;I)Lnet/time4j/history/h;

    .line 36
    move-result-object p1

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    iget-object v2, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 40
    sub-int/2addr p2, v1

    .line 41
    invoke-virtual {v2, p1, p2}, Lnet/time4j/history/o;->f(Lnet/time4j/history/j;I)Lnet/time4j/history/n;

    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {v1, p1, p2}, Lnet/time4j/history/n;->b(Lnet/time4j/history/j;I)Lnet/time4j/history/h;

    .line 48
    move-result-object p1

    .line 49
    goto :goto_0

    .line 50
    :cond_2
    iget-object v1, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 52
    add-int/lit8 v2, p2, 0x1

    .line 54
    invoke-virtual {v1, p1, v2}, Lnet/time4j/history/o;->f(Lnet/time4j/history/j;I)Lnet/time4j/history/n;

    .line 57
    move-result-object v1

    .line 58
    invoke-virtual {v1, p1, v2}, Lnet/time4j/history/n;->b(Lnet/time4j/history/j;I)Lnet/time4j/history/h;

    .line 61
    move-result-object v1

    .line 62
    sget-object v2, Lnet/time4j/history/j;->BYZANTINE:Lnet/time4j/history/j;

    .line 64
    if-ne p1, v2, :cond_3

    .line 66
    iget-object v2, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 68
    sget-object v3, Lnet/time4j/history/j;->AD:Lnet/time4j/history/j;

    .line 70
    invoke-virtual {p1, p2}, Lnet/time4j/history/j;->a(I)I

    .line 73
    move-result p1

    .line 74
    invoke-virtual {v2, v3, p1}, Lnet/time4j/history/o;->d(Lnet/time4j/history/j;I)Lnet/time4j/history/h;

    .line 77
    move-result-object p1

    .line 78
    invoke-virtual {p1, v0}, Lnet/time4j/history/h;->a(Lnet/time4j/history/h;)I

    .line 81
    move-result p2

    .line 82
    if-lez p2, :cond_3

    .line 84
    goto :goto_0

    .line 85
    :cond_3
    move-object p1, v1

    .line 86
    :goto_0
    const/4 v1, 0x0

    .line 87
    :goto_1
    sget-object p2, Lnet/time4j/h;->DAYS:Lnet/time4j/h;

    .line 89
    invoke-virtual {p0, v0}, Lnet/time4j/history/d;->d(Lnet/time4j/history/h;)Lnet/time4j/l0;

    .line 92
    move-result-object v0

    .line 93
    invoke-virtual {p0, p1}, Lnet/time4j/history/d;->d(Lnet/time4j/history/h;)Lnet/time4j/l0;

    .line 96
    move-result-object p1

    .line 97
    invoke-virtual {p2, v0, p1}, Lnet/time4j/h;->b(Lnet/time4j/engine/m0;Lnet/time4j/engine/m0;)J

    .line 100
    move-result-wide p1
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 101
    int-to-long v0, v1

    .line 102
    add-long/2addr p1, v0

    .line 103
    long-to-int p1, p1

    .line 104
    return p1

    .line 105
    :catch_0
    const/4 p1, -0x1

    .line 106
    return p1
.end method

.method public w()Lnet/time4j/history/o;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->d:Lnet/time4j/history/o;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object v0, Lnet/time4j/history/o;->d:Lnet/time4j/history/o;

    .line 7
    :cond_0
    return-object v0
.end method

.method public x()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->c:Lnet/time4j/history/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public y()Z
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lnet/time4j/history/d;->b:Ljava/util/List;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-static {v0, v1}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    check-cast v0, Lnet/time4j/history/f;

    .line 10
    iget-wide v2, v0, Lnet/time4j/history/f;->a:J

    .line 12
    const-wide/high16 v4, -0x8000000000000000L

    .line 14
    cmp-long v0, v2, v4

    .line 16
    if-lez v0, :cond_0

    .line 18
    return v1

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method
