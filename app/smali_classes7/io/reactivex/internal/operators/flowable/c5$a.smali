.class final Lio/reactivex/internal/operators/flowable/c5$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableZip.java"

# interfaces
.implements Lorg/reactivestreams/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/c5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lorg/reactivestreams/w;"
    }
.end annotation


# static fields
.field private static final i:J = -0x21ca630c444d714fL


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TR;>;"
        }
    .end annotation
.end field

.field final b:[Lio/reactivex/internal/operators/flowable/c5$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lio/reactivex/internal/operators/flowable/c5$b<",
            "TT;TR;>;"
        }
    .end annotation
.end field

.field final c:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;"
        }
    .end annotation
.end field

.field final d:Ljava/util/concurrent/atomic/AtomicLong;

.field final e:Lio/reactivex/internal/util/c;

.field final f:Z

.field volatile g:Z

.field final h:[Ljava/lang/Object;


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Lqb/o;IIZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;IIZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/c5$a;->a:Lorg/reactivestreams/v;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/c5$a;->c:Lqb/o;

    .line 8
    iput-boolean p5, p0, Lio/reactivex/internal/operators/flowable/c5$a;->f:Z

    .line 10
    new-array p1, p3, [Lio/reactivex/internal/operators/flowable/c5$b;

    .line 12
    const/4 p2, 0x0

    .line 13
    :goto_0
    if-ge p2, p3, :cond_0

    .line 15
    new-instance p5, Lio/reactivex/internal/operators/flowable/c5$b;

    .line 17
    invoke-direct {p5, p0, p4}, Lio/reactivex/internal/operators/flowable/c5$b;-><init>(Lio/reactivex/internal/operators/flowable/c5$a;I)V

    .line 20
    aput-object p5, p1, p2

    .line 22
    add-int/lit8 p2, p2, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    new-array p2, p3, [Ljava/lang/Object;

    .line 27
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/c5$a;->h:[Ljava/lang/Object;

    .line 29
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/c5$a;->b:[Lio/reactivex/internal/operators/flowable/c5$b;

    .line 31
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 33
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 36
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/c5$a;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 38
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 40
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 43
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 45
    return-void
.end method


# virtual methods
.method a()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c5$a;->b:[Lio/reactivex/internal/operators/flowable/c5$b;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    aget-object v3, v0, v2

    .line 9
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {v3}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 15
    add-int/lit8 v2, v2, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    return-void
.end method

.method b()V
    .locals 20

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto/16 :goto_d

    .line 11
    :cond_0
    iget-object v2, v1, Lio/reactivex/internal/operators/flowable/c5$a;->a:Lorg/reactivestreams/v;

    .line 13
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/c5$a;->b:[Lio/reactivex/internal/operators/flowable/c5$b;

    .line 15
    array-length v4, v3

    .line 16
    iget-object v5, v1, Lio/reactivex/internal/operators/flowable/c5$a;->h:[Ljava/lang/Object;

    .line 18
    const/4 v7, 0x1

    .line 19
    :cond_1
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 21
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 24
    move-result-wide v8

    .line 25
    const-wide/16 v12, 0x0

    .line 27
    :goto_0
    cmp-long v14, v8, v12

    .line 29
    const/4 v15, 0x0

    .line 30
    const/16 v16, 0x0

    .line 32
    if-eqz v14, :cond_c

    .line 34
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->g:Z

    .line 36
    if-eqz v0, :cond_2

    .line 38
    goto/16 :goto_d

    .line 40
    :cond_2
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->f:Z

    .line 42
    if-nez v0, :cond_3

    .line 44
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 46
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 49
    move-result-object v0

    .line 50
    if-eqz v0, :cond_3

    .line 52
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/c5$a;->a()V

    .line 55
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 57
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 60
    return-void

    .line 61
    :cond_3
    move/from16 v0, v16

    .line 63
    move v6, v0

    .line 64
    :goto_1
    if-ge v6, v4, :cond_a

    .line 66
    const-wide/16 v17, 0x0

    .line 68
    aget-object v10, v3, v6

    .line 70
    aget-object v11, v5, v6

    .line 72
    if-nez v11, :cond_9

    .line 74
    :try_start_0
    iget-boolean v11, v10, Lio/reactivex/internal/operators/flowable/c5$b;->f:Z

    .line 76
    iget-object v10, v10, Lio/reactivex/internal/operators/flowable/c5$b;->d:Lrb/o;

    .line 78
    if-eqz v10, :cond_4

    .line 80
    invoke-interface {v10}, Lrb/o;->poll()Ljava/lang/Object;

    .line 83
    move-result-object v10

    .line 84
    goto :goto_2

    .line 85
    :catchall_0
    move-exception v0

    .line 86
    goto :goto_4

    .line 87
    :cond_4
    move-object v10, v15

    .line 88
    :goto_2
    if-nez v10, :cond_5

    .line 90
    const/16 v19, 0x1

    .line 92
    goto :goto_3

    .line 93
    :cond_5
    move/from16 v19, v16

    .line 95
    :goto_3
    if-eqz v11, :cond_7

    .line 97
    if-eqz v19, :cond_7

    .line 99
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/c5$a;->a()V

    .line 102
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 104
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 107
    move-result-object v0

    .line 108
    check-cast v0, Ljava/lang/Throwable;

    .line 110
    if-eqz v0, :cond_6

    .line 112
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 114
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 117
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 120
    move-result-object v0

    .line 121
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 124
    goto/16 :goto_d

    .line 126
    :cond_6
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 129
    goto/16 :goto_d

    .line 131
    :cond_7
    if-nez v19, :cond_8

    .line 133
    aput-object v10, v5, v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 135
    goto :goto_5

    .line 136
    :goto_4
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 139
    iget-object v10, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 141
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 144
    invoke-static {v10, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 147
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->f:Z

    .line 149
    if-nez v0, :cond_8

    .line 151
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/c5$a;->a()V

    .line 154
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 156
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 159
    return-void

    .line 160
    :cond_8
    const/4 v0, 0x1

    .line 161
    :cond_9
    :goto_5
    add-int/lit8 v6, v6, 0x1

    .line 163
    goto :goto_1

    .line 164
    :cond_a
    const-wide/16 v17, 0x0

    .line 166
    if-eqz v0, :cond_b

    .line 168
    goto :goto_6

    .line 169
    :cond_b
    :try_start_1
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->c:Lqb/o;

    .line 171
    invoke-virtual {v5}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 174
    move-result-object v6

    .line 175
    invoke-interface {v0, v6}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    move-result-object v0

    .line 179
    const-string v6, "The zipper returned a null value"

    .line 181
    invoke-static {v0, v6}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 184
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 187
    const-wide/16 v10, 0x1

    .line 189
    add-long/2addr v12, v10

    .line 190
    invoke-static {v5, v15}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 193
    goto/16 :goto_0

    .line 195
    :catchall_1
    move-exception v0

    .line 196
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 199
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/c5$a;->a()V

    .line 202
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 204
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 207
    invoke-static {v3, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 210
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 212
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 215
    return-void

    .line 216
    :cond_c
    const-wide/16 v17, 0x0

    .line 218
    :goto_6
    if-nez v14, :cond_14

    .line 220
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->g:Z

    .line 222
    if-eqz v0, :cond_d

    .line 224
    goto/16 :goto_d

    .line 226
    :cond_d
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->f:Z

    .line 228
    if-nez v0, :cond_e

    .line 230
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 232
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 235
    move-result-object v0

    .line 236
    if-eqz v0, :cond_e

    .line 238
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/c5$a;->a()V

    .line 241
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 243
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 246
    return-void

    .line 247
    :cond_e
    move/from16 v6, v16

    .line 249
    :goto_7
    if-ge v6, v4, :cond_14

    .line 251
    aget-object v0, v3, v6

    .line 253
    aget-object v10, v5, v6

    .line 255
    if-nez v10, :cond_13

    .line 257
    :try_start_2
    iget-boolean v10, v0, Lio/reactivex/internal/operators/flowable/c5$b;->f:Z

    .line 259
    iget-object v0, v0, Lio/reactivex/internal/operators/flowable/c5$b;->d:Lrb/o;

    .line 261
    if-eqz v0, :cond_f

    .line 263
    invoke-interface {v0}, Lrb/o;->poll()Ljava/lang/Object;

    .line 266
    move-result-object v0

    .line 267
    goto :goto_8

    .line 268
    :catchall_2
    move-exception v0

    .line 269
    goto :goto_a

    .line 270
    :cond_f
    move-object v0, v15

    .line 271
    :goto_8
    if-nez v0, :cond_10

    .line 273
    const/4 v11, 0x1

    .line 274
    goto :goto_9

    .line 275
    :cond_10
    move/from16 v11, v16

    .line 277
    :goto_9
    if-eqz v10, :cond_12

    .line 279
    if-eqz v11, :cond_12

    .line 281
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/c5$a;->a()V

    .line 284
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 286
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 289
    move-result-object v0

    .line 290
    check-cast v0, Ljava/lang/Throwable;

    .line 292
    if-eqz v0, :cond_11

    .line 294
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 296
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 299
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 302
    move-result-object v0

    .line 303
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 306
    goto :goto_d

    .line 307
    :cond_11
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 310
    goto :goto_d

    .line 311
    :cond_12
    if-nez v11, :cond_13

    .line 313
    aput-object v0, v5, v6
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 315
    goto :goto_b

    .line 316
    :goto_a
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 319
    iget-object v10, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 321
    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 324
    invoke-static {v10, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 327
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->f:Z

    .line 329
    if-nez v0, :cond_13

    .line 331
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/c5$a;->a()V

    .line 334
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 336
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 339
    return-void

    .line 340
    :cond_13
    :goto_b
    add-int/lit8 v6, v6, 0x1

    .line 342
    goto :goto_7

    .line 343
    :cond_14
    cmp-long v0, v12, v17

    .line 345
    if-eqz v0, :cond_16

    .line 347
    array-length v0, v3

    .line 348
    move/from16 v6, v16

    .line 350
    :goto_c
    if-ge v6, v0, :cond_15

    .line 352
    aget-object v10, v3, v6

    .line 354
    invoke-virtual {v10, v12, v13}, Lio/reactivex/internal/operators/flowable/c5$b;->request(J)V

    .line 357
    add-int/lit8 v6, v6, 0x1

    .line 359
    goto :goto_c

    .line 360
    :cond_15
    const-wide v10, 0x7fffffffffffffffL

    .line 365
    cmp-long v0, v8, v10

    .line 367
    if-eqz v0, :cond_16

    .line 369
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/c5$a;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 371
    neg-long v8, v12

    .line 372
    invoke-virtual {v0, v8, v9}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 375
    :cond_16
    neg-int v0, v7

    .line 376
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 379
    move-result v7

    .line 380
    if-nez v7, :cond_1

    .line 382
    :goto_d
    return-void
.end method

.method c(Lio/reactivex/internal/operators/flowable/c5$b;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/c5$b<",
            "TT;TR;>;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p2}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 p2, 0x1

    .line 13
    iput-boolean p2, p1, Lio/reactivex/internal/operators/flowable/c5$b;->f:Z

    .line 15
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/c5$a;->b()V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {p2}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 22
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/c5$a;->g:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/c5$a;->g:Z

    .line 8
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/c5$a;->a()V

    .line 11
    :cond_0
    return-void
.end method

.method d([Lorg/reactivestreams/u;I)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/reactivestreams/u<",
            "+TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c5$a;->b:[Lio/reactivex/internal/operators/flowable/c5$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    if-ge v1, p2, :cond_1

    .line 6
    iget-boolean v2, p0, Lio/reactivex/internal/operators/flowable/c5$a;->g:Z

    .line 8
    if-nez v2, :cond_1

    .line 10
    iget-boolean v2, p0, Lio/reactivex/internal/operators/flowable/c5$a;->f:Z

    .line 12
    if-nez v2, :cond_0

    .line 14
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/c5$a;->e:Lio/reactivex/internal/util/c;

    .line 16
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 19
    move-result-object v2

    .line 20
    if-eqz v2, :cond_0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    aget-object v2, p1, v1

    .line 25
    aget-object v3, v0, v1

    .line 27
    invoke-interface {v2, v3}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    :goto_1
    return-void
.end method

.method public request(J)V
    .locals 1

    .prologue
    .line 1
    invoke-static {p1, p2}, Lio/reactivex/internal/subscriptions/j;->j(J)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/c5$a;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/c5$a;->b()V

    .line 15
    :cond_0
    return-void
.end method
