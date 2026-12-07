.class final Lio/reactivex/internal/operators/flowable/v2$a;
.super Lio/reactivex/l;
.source "FlowablePublishMulticast.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/v2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/l<",
        "TT;>;",
        "Lio/reactivex/q<",
        "TT;>;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# static fields
.field static final l:[Lio/reactivex/internal/operators/flowable/v2$b;

.field static final m:[Lio/reactivex/internal/operators/flowable/v2$b;


# instance fields
.field final a:Ljava/util/concurrent/atomic/AtomicInteger;

.field final b:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "[",
            "Lio/reactivex/internal/operators/flowable/v2$b<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field final c:I

.field final d:I

.field final e:Z

.field final f:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lorg/reactivestreams/w;",
            ">;"
        }
    .end annotation
.end field

.field volatile g:Lrb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field h:I

.field volatile i:Z

.field j:Ljava/lang/Throwable;

.field k:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v1, v0, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 4
    sput-object v1, Lio/reactivex/internal/operators/flowable/v2$a;->l:[Lio/reactivex/internal/operators/flowable/v2$b;

    .line 6
    new-array v0, v0, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 8
    sput-object v0, Lio/reactivex/internal/operators/flowable/v2$a;->m:[Lio/reactivex/internal/operators/flowable/v2$b;

    .line 10
    return-void
.end method

.method constructor <init>(IZ)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    iput p1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->c:I

    .line 6
    shr-int/lit8 v0, p1, 0x2

    .line 8
    sub-int/2addr p1, v0

    .line 9
    iput p1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->d:I

    .line 11
    iput-boolean p2, p0, Lio/reactivex/internal/operators/flowable/v2$a;->e:Z

    .line 13
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 15
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 18
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 25
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    sget-object p2, Lio/reactivex/internal/operators/flowable/v2$a;->l:[Lio/reactivex/internal/operators/flowable/v2$b;

    .line 31
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    .line 34
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 36
    return-void
.end method


# virtual methods
.method d(Lio/reactivex/internal/operators/flowable/v2$b;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/v2$b<",
            "TT;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 9
    sget-object v1, Lio/reactivex/internal/operators/flowable/v2$a;->m:[Lio/reactivex/internal/operators/flowable/v2$b;

    .line 11
    const/4 v2, 0x0

    .line 12
    if-ne v0, v1, :cond_1

    .line 14
    return v2

    .line 15
    :cond_1
    array-length v1, v0

    .line 16
    add-int/lit8 v3, v1, 0x1

    .line 18
    new-array v3, v3, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 20
    invoke-static {v0, v2, v3, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 23
    aput-object p1, v3, v1

    .line 25
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    invoke-static {v1, v0, v3}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    const/4 p1, 0x1

    .line 34
    return p1
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 11
    move-result v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->g:Lrb/o;

    .line 16
    if-eqz v0, :cond_0

    .line 18
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 21
    :cond_0
    return-void
.end method

.method e()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    sget-object v1, Lio/reactivex/internal/operators/flowable/v2$a;->m:[Lio/reactivex/internal/operators/flowable/v2$b;

    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 11
    array-length v1, v0

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    aget-object v3, v0, v2

    .line 17
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 20
    move-result-wide v4

    .line 21
    const-wide/high16 v6, -0x8000000000000000L

    .line 23
    cmp-long v4, v4, v6

    .line 25
    if-eqz v4, :cond_0

    .line 27
    iget-object v3, v3, Lio/reactivex/internal/operators/flowable/v2$b;->a:Lorg/reactivestreams/v;

    .line 29
    invoke-interface {v3}, Lorg/reactivestreams/v;->onComplete()V

    .line 32
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method f()V
    .locals 24

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/v2$a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 5
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto/16 :goto_b

    .line 13
    :cond_0
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/v2$a;->g:Lrb/o;

    .line 15
    iget v2, v1, Lio/reactivex/internal/operators/flowable/v2$a;->k:I

    .line 17
    iget v3, v1, Lio/reactivex/internal/operators/flowable/v2$a;->d:I

    .line 19
    iget v4, v1, Lio/reactivex/internal/operators/flowable/v2$a;->h:I

    .line 21
    const/4 v6, 0x1

    .line 22
    if-eq v4, v6, :cond_1

    .line 24
    move v4, v6

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v4, 0x0

    .line 27
    :goto_0
    iget-object v7, v1, Lio/reactivex/internal/operators/flowable/v2$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 29
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 32
    move-result-object v8

    .line 33
    check-cast v8, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 35
    move v9, v6

    .line 36
    :goto_1
    array-length v10, v8

    .line 37
    if-eqz v0, :cond_16

    .line 39
    if-eqz v10, :cond_16

    .line 41
    array-length v11, v8

    .line 42
    const-wide v12, 0x7fffffffffffffffL

    .line 47
    move-wide v15, v12

    .line 48
    const/4 v14, 0x0

    .line 49
    :goto_2
    const-wide/high16 v17, -0x8000000000000000L

    .line 51
    if-ge v14, v11, :cond_4

    .line 53
    aget-object v5, v8, v14

    .line 55
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 58
    move-result-wide v19

    .line 59
    move-object/from16 v21, v7

    .line 61
    iget-wide v6, v5, Lio/reactivex/internal/operators/flowable/v2$b;->c:J

    .line 63
    sub-long v19, v19, v6

    .line 65
    cmp-long v5, v19, v17

    .line 67
    if-eqz v5, :cond_2

    .line 69
    cmp-long v5, v15, v19

    .line 71
    if-lez v5, :cond_3

    .line 73
    move-wide/from16 v15, v19

    .line 75
    goto :goto_3

    .line 76
    :cond_2
    add-int/lit8 v10, v10, -0x1

    .line 78
    :cond_3
    :goto_3
    add-int/lit8 v14, v14, 0x1

    .line 80
    move-object/from16 v7, v21

    .line 82
    const/4 v6, 0x1

    .line 83
    goto :goto_2

    .line 84
    :cond_4
    move-object/from16 v21, v7

    .line 86
    const-wide/16 v5, 0x0

    .line 88
    if-nez v10, :cond_5

    .line 90
    move-wide v15, v5

    .line 91
    :cond_5
    :goto_4
    cmp-long v7, v15, v5

    .line 93
    if-eqz v7, :cond_12

    .line 95
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/v2$a;->isDisposed()Z

    .line 98
    move-result v10

    .line 99
    if-eqz v10, :cond_6

    .line 101
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 104
    return-void

    .line 105
    :cond_6
    iget-boolean v10, v1, Lio/reactivex/internal/operators/flowable/v2$a;->i:Z

    .line 107
    if-eqz v10, :cond_7

    .line 109
    iget-boolean v11, v1, Lio/reactivex/internal/operators/flowable/v2$a;->e:Z

    .line 111
    if-nez v11, :cond_7

    .line 113
    iget-object v11, v1, Lio/reactivex/internal/operators/flowable/v2$a;->j:Ljava/lang/Throwable;

    .line 115
    if-eqz v11, :cond_7

    .line 117
    invoke-virtual {v1, v11}, Lio/reactivex/internal/operators/flowable/v2$a;->g(Ljava/lang/Throwable;)V

    .line 120
    return-void

    .line 121
    :cond_7
    :try_start_0
    invoke-interface {v0}, Lrb/o;->poll()Ljava/lang/Object;

    .line 124
    move-result-object v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 125
    if-nez v11, :cond_8

    .line 127
    const/4 v14, 0x1

    .line 128
    goto :goto_5

    .line 129
    :cond_8
    const/4 v14, 0x0

    .line 130
    :goto_5
    if-eqz v10, :cond_a

    .line 132
    if-eqz v14, :cond_a

    .line 134
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/v2$a;->j:Ljava/lang/Throwable;

    .line 136
    if-eqz v0, :cond_9

    .line 138
    invoke-virtual {v1, v0}, Lio/reactivex/internal/operators/flowable/v2$a;->g(Ljava/lang/Throwable;)V

    .line 141
    return-void

    .line 142
    :cond_9
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/v2$a;->e()V

    .line 145
    return-void

    .line 146
    :cond_a
    if-eqz v14, :cond_b

    .line 148
    goto :goto_a

    .line 149
    :cond_b
    array-length v7, v8

    .line 150
    const/4 v10, 0x0

    .line 151
    const/4 v14, 0x0

    .line 152
    :goto_6
    const-wide/16 v19, 0x1

    .line 154
    if-ge v10, v7, :cond_e

    .line 156
    aget-object v5, v8, v10

    .line 158
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 161
    move-result-wide v22

    .line 162
    cmp-long v6, v22, v17

    .line 164
    if-eqz v6, :cond_d

    .line 166
    cmp-long v6, v22, v12

    .line 168
    if-eqz v6, :cond_c

    .line 170
    iget-wide v12, v5, Lio/reactivex/internal/operators/flowable/v2$b;->c:J

    .line 172
    add-long v12, v12, v19

    .line 174
    iput-wide v12, v5, Lio/reactivex/internal/operators/flowable/v2$b;->c:J

    .line 176
    :cond_c
    iget-object v5, v5, Lio/reactivex/internal/operators/flowable/v2$b;->a:Lorg/reactivestreams/v;

    .line 178
    invoke-interface {v5, v11}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 181
    goto :goto_7

    .line 182
    :cond_d
    const/4 v14, 0x1

    .line 183
    :goto_7
    add-int/lit8 v10, v10, 0x1

    .line 185
    const-wide/16 v5, 0x0

    .line 187
    const-wide v12, 0x7fffffffffffffffL

    .line 192
    goto :goto_6

    .line 193
    :cond_e
    sub-long v15, v15, v19

    .line 195
    if-eqz v4, :cond_f

    .line 197
    add-int/lit8 v2, v2, 0x1

    .line 199
    if-ne v2, v3, :cond_f

    .line 201
    iget-object v2, v1, Lio/reactivex/internal/operators/flowable/v2$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 203
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 206
    move-result-object v2

    .line 207
    check-cast v2, Lorg/reactivestreams/w;

    .line 209
    int-to-long v5, v3

    .line 210
    invoke-interface {v2, v5, v6}, Lorg/reactivestreams/w;->request(J)V

    .line 213
    const/4 v2, 0x0

    .line 214
    :cond_f
    invoke-virtual/range {v21 .. v21}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 217
    move-result-object v5

    .line 218
    check-cast v5, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 220
    if-nez v14, :cond_11

    .line 222
    if-eq v5, v8, :cond_10

    .line 224
    goto :goto_8

    .line 225
    :cond_10
    const-wide/16 v5, 0x0

    .line 227
    const-wide v12, 0x7fffffffffffffffL

    .line 232
    goto/16 :goto_4

    .line 234
    :cond_11
    :goto_8
    move-object v8, v5

    .line 235
    :goto_9
    move-object/from16 v7, v21

    .line 237
    const/4 v6, 0x1

    .line 238
    goto/16 :goto_1

    .line 240
    :catchall_0
    move-exception v0

    .line 241
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 244
    iget-object v2, v1, Lio/reactivex/internal/operators/flowable/v2$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 246
    invoke-static {v2}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 249
    invoke-virtual {v1, v0}, Lio/reactivex/internal/operators/flowable/v2$a;->g(Ljava/lang/Throwable;)V

    .line 252
    return-void

    .line 253
    :cond_12
    :goto_a
    if-nez v7, :cond_17

    .line 255
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/v2$a;->isDisposed()Z

    .line 258
    move-result v5

    .line 259
    if-eqz v5, :cond_13

    .line 261
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 264
    return-void

    .line 265
    :cond_13
    iget-boolean v5, v1, Lio/reactivex/internal/operators/flowable/v2$a;->i:Z

    .line 267
    if-eqz v5, :cond_14

    .line 269
    iget-boolean v6, v1, Lio/reactivex/internal/operators/flowable/v2$a;->e:Z

    .line 271
    if-nez v6, :cond_14

    .line 273
    iget-object v6, v1, Lio/reactivex/internal/operators/flowable/v2$a;->j:Ljava/lang/Throwable;

    .line 275
    if-eqz v6, :cond_14

    .line 277
    invoke-virtual {v1, v6}, Lio/reactivex/internal/operators/flowable/v2$a;->g(Ljava/lang/Throwable;)V

    .line 280
    return-void

    .line 281
    :cond_14
    if-eqz v5, :cond_17

    .line 283
    invoke-interface {v0}, Lrb/o;->isEmpty()Z

    .line 286
    move-result v5

    .line 287
    if-eqz v5, :cond_17

    .line 289
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/v2$a;->j:Ljava/lang/Throwable;

    .line 291
    if-eqz v0, :cond_15

    .line 293
    invoke-virtual {v1, v0}, Lio/reactivex/internal/operators/flowable/v2$a;->g(Ljava/lang/Throwable;)V

    .line 296
    return-void

    .line 297
    :cond_15
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/v2$a;->e()V

    .line 300
    return-void

    .line 301
    :cond_16
    move-object/from16 v21, v7

    .line 303
    :cond_17
    iput v2, v1, Lio/reactivex/internal/operators/flowable/v2$a;->k:I

    .line 305
    iget-object v5, v1, Lio/reactivex/internal/operators/flowable/v2$a;->a:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 307
    neg-int v6, v9

    .line 308
    invoke-virtual {v5, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 311
    move-result v9

    .line 312
    if-nez v9, :cond_18

    .line 314
    :goto_b
    return-void

    .line 315
    :cond_18
    if-nez v0, :cond_19

    .line 317
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/v2$a;->g:Lrb/o;

    .line 319
    :cond_19
    invoke-virtual/range {v21 .. v21}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 322
    move-result-object v5

    .line 323
    move-object v8, v5

    .line 324
    check-cast v8, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 326
    goto :goto_9
.end method

.method g(Ljava/lang/Throwable;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    sget-object v1, Lio/reactivex/internal/operators/flowable/v2$a;->m:[Lio/reactivex/internal/operators/flowable/v2$b;

    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 11
    array-length v1, v0

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_1

    .line 15
    aget-object v3, v0, v2

    .line 17
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 20
    move-result-wide v4

    .line 21
    const-wide/high16 v6, -0x8000000000000000L

    .line 23
    cmp-long v4, v4, v6

    .line 25
    if-eqz v4, :cond_0

    .line 27
    iget-object v3, v3, Lio/reactivex/internal/operators/flowable/v2$b;->a:Lorg/reactivestreams/v;

    .line 29
    invoke-interface {v3, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 32
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return-void
.end method

.method h(Lio/reactivex/internal/operators/flowable/v2$b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/flowable/v2$b<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 9
    array-length v1, v0

    .line 10
    if-nez v1, :cond_1

    .line 12
    goto :goto_3

    .line 13
    :cond_1
    const/4 v2, 0x0

    .line 14
    move v3, v2

    .line 15
    :goto_0
    if-ge v3, v1, :cond_3

    .line 17
    aget-object v4, v0, v3

    .line 19
    if-ne v4, p1, :cond_2

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    add-int/lit8 v3, v3, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_3
    const/4 v3, -0x1

    .line 26
    :goto_1
    if-gez v3, :cond_4

    .line 28
    goto :goto_3

    .line 29
    :cond_4
    const/4 v4, 0x1

    .line 30
    if-ne v1, v4, :cond_5

    .line 32
    sget-object v1, Lio/reactivex/internal/operators/flowable/v2$a;->l:[Lio/reactivex/internal/operators/flowable/v2$b;

    .line 34
    goto :goto_2

    .line 35
    :cond_5
    add-int/lit8 v5, v1, -0x1

    .line 37
    new-array v5, v5, [Lio/reactivex/internal/operators/flowable/v2$b;

    .line 39
    invoke-static {v0, v2, v5, v2, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 42
    add-int/lit8 v2, v3, 0x1

    .line 44
    sub-int/2addr v1, v3

    .line 45
    sub-int/2addr v1, v4

    .line 46
    invoke-static {v0, v2, v5, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 49
    move-object v1, v5

    .line 50
    :goto_2
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/v2$a;->b:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_0

    .line 58
    :goto_3
    return-void
.end method

.method public isDisposed()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    sget-object v1, Lio/reactivex/internal/subscriptions/j;->CANCELLED:Lio/reactivex/internal/subscriptions/j;

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->i:Z

    .line 8
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/v2$a;->f()V

    .line 11
    :cond_0
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->j:Ljava/lang/Throwable;

    .line 11
    const/4 p1, 0x1

    .line 12
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->i:Z

    .line 14
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/v2$a;->f()V

    .line 17
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->h:I

    .line 8
    if-nez v0, :cond_1

    .line 10
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->g:Lrb/o;

    .line 12
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_1

    .line 18
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 20
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 23
    move-result-object p1

    .line 24
    check-cast p1, Lorg/reactivestreams/w;

    .line 26
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 29
    new-instance p1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 31
    invoke-direct {p1}, Lio/reactivex/exceptions/MissingBackpressureException;-><init>()V

    .line 34
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/v2$a;->onError(Ljava/lang/Throwable;)V

    .line 37
    return-void

    .line 38
    :cond_1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/v2$a;->f()V

    .line 41
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->h(Ljava/util/concurrent/atomic/AtomicReference;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    instance-of v0, p1, Lrb/l;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    move-object v0, p1

    .line 14
    check-cast v0, Lrb/l;

    .line 16
    const/4 v1, 0x3

    .line 17
    invoke-interface {v0, v1}, Lrb/k;->e(I)I

    .line 20
    move-result v1

    .line 21
    const/4 v2, 0x1

    .line 22
    if-ne v1, v2, :cond_0

    .line 24
    iput v1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->h:I

    .line 26
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->g:Lrb/o;

    .line 28
    iput-boolean v2, p0, Lio/reactivex/internal/operators/flowable/v2$a;->i:Z

    .line 30
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/v2$a;->f()V

    .line 33
    return-void

    .line 34
    :cond_0
    const/4 v2, 0x2

    .line 35
    if-ne v1, v2, :cond_1

    .line 37
    iput v1, p0, Lio/reactivex/internal/operators/flowable/v2$a;->h:I

    .line 39
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->g:Lrb/o;

    .line 41
    iget v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->c:I

    .line 43
    invoke-static {p1, v0}, Lio/reactivex/internal/util/v;->j(Lorg/reactivestreams/w;I)V

    .line 46
    return-void

    .line 47
    :cond_1
    iget v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->c:I

    .line 49
    invoke-static {v0}, Lio/reactivex/internal/util/v;->c(I)Lrb/o;

    .line 52
    move-result-object v0

    .line 53
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->g:Lrb/o;

    .line 55
    iget v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->c:I

    .line 57
    invoke-static {p1, v0}, Lio/reactivex/internal/util/v;->j(Lorg/reactivestreams/w;I)V

    .line 60
    :cond_2
    return-void
.end method

.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/flowable/v2$b;

    .line 3
    invoke-direct {v0, p1, p0}, Lio/reactivex/internal/operators/flowable/v2$b;-><init>(Lorg/reactivestreams/v;Lio/reactivex/internal/operators/flowable/v2$a;)V

    .line 6
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 9
    invoke-virtual {p0, v0}, Lio/reactivex/internal/operators/flowable/v2$a;->d(Lio/reactivex/internal/operators/flowable/v2$b;)Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_1

    .line 15
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/v2$b;->a()Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_0

    .line 21
    invoke-virtual {p0, v0}, Lio/reactivex/internal/operators/flowable/v2$a;->h(Lio/reactivex/internal/operators/flowable/v2$b;)V

    .line 24
    return-void

    .line 25
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/v2$a;->f()V

    .line 28
    return-void

    .line 29
    :cond_1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/v2$a;->j:Ljava/lang/Throwable;

    .line 31
    if-eqz v0, :cond_2

    .line 33
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 36
    return-void

    .line 37
    :cond_2
    invoke-interface {p1}, Lorg/reactivestreams/v;->onComplete()V

    .line 40
    return-void
.end method
