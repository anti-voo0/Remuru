.class final Lio/reactivex/internal/operators/flowable/y$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableConcatMapEager.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lorg/reactivestreams/w;
.implements Lio/reactivex/internal/subscribers/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/y;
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
        "Lio/reactivex/q<",
        "TT;>;",
        "Lorg/reactivestreams/w;",
        "Lio/reactivex/internal/subscribers/l<",
        "TR;>;"
    }
.end annotation


# static fields
.field private static final m:J = -0x3b0ddc635a9c154fL


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TR;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final c:I

.field final d:I

.field final e:Lio/reactivex/internal/util/j;

.field final f:Lio/reactivex/internal/util/c;

.field final g:Ljava/util/concurrent/atomic/AtomicLong;

.field final h:Lio/reactivex/internal/queue/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/queue/c<",
            "Lio/reactivex/internal/subscribers/k<",
            "TR;>;>;"
        }
    .end annotation
.end field

.field i:Lorg/reactivestreams/w;

.field volatile j:Z

.field volatile k:Z

.field volatile l:Lio/reactivex/internal/subscribers/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/subscribers/k<",
            "TR;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Lqb/o;IILio/reactivex/internal/util/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;",
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;II",
            "Lio/reactivex/internal/util/j;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/y$a;->a:Lorg/reactivestreams/v;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/y$a;->b:Lqb/o;

    .line 8
    iput p3, p0, Lio/reactivex/internal/operators/flowable/y$a;->c:I

    .line 10
    iput p4, p0, Lio/reactivex/internal/operators/flowable/y$a;->d:I

    .line 12
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/y$a;->e:Lio/reactivex/internal/util/j;

    .line 14
    new-instance p1, Lio/reactivex/internal/queue/c;

    .line 16
    invoke-static {p4, p3}, Ljava/lang/Math;->min(II)I

    .line 19
    move-result p2

    .line 20
    invoke-direct {p1, p2}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 23
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/y$a;->h:Lio/reactivex/internal/queue/c;

    .line 25
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 27
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 30
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 32
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 34
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 37
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/y$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 39
    return-void
.end method


# virtual methods
.method public a(Lio/reactivex/internal/subscribers/k;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/subscribers/k<",
            "TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lio/reactivex/internal/subscribers/k;->d()V

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/y$a;->b()V

    .line 7
    return-void
.end method

.method public b()V
    .locals 19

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
    goto/16 :goto_7

    .line 11
    :cond_0
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->l:Lio/reactivex/internal/subscribers/k;

    .line 13
    iget-object v2, v1, Lio/reactivex/internal/operators/flowable/y$a;->a:Lorg/reactivestreams/v;

    .line 15
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/y$a;->e:Lio/reactivex/internal/util/j;

    .line 17
    const/4 v5, 0x1

    .line 18
    :goto_0
    iget-object v6, v1, Lio/reactivex/internal/operators/flowable/y$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 20
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 23
    move-result-wide v6

    .line 24
    if-nez v0, :cond_4

    .line 26
    sget-object v0, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 28
    if-eq v3, v0, :cond_1

    .line 30
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 32
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    check-cast v0, Ljava/lang/Throwable;

    .line 38
    if-eqz v0, :cond_1

    .line 40
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/y$a;->e()V

    .line 43
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 45
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 48
    return-void

    .line 49
    :cond_1
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->k:Z

    .line 51
    iget-object v8, v1, Lio/reactivex/internal/operators/flowable/y$a;->h:Lio/reactivex/internal/queue/c;

    .line 53
    invoke-virtual {v8}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 56
    move-result-object v8

    .line 57
    check-cast v8, Lio/reactivex/internal/subscribers/k;

    .line 59
    if-eqz v0, :cond_3

    .line 61
    if-nez v8, :cond_3

    .line 63
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 65
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 71
    move-result-object v0

    .line 72
    if-eqz v0, :cond_2

    .line 74
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 77
    return-void

    .line 78
    :cond_2
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 81
    return-void

    .line 82
    :cond_3
    if-eqz v8, :cond_5

    .line 84
    iput-object v8, v1, Lio/reactivex/internal/operators/flowable/y$a;->l:Lio/reactivex/internal/subscribers/k;

    .line 86
    goto :goto_1

    .line 87
    :cond_4
    move-object v8, v0

    .line 88
    :cond_5
    :goto_1
    if-eqz v8, :cond_e

    .line 90
    invoke-virtual {v8}, Lio/reactivex/internal/subscribers/k;->b()Lrb/o;

    .line 93
    move-result-object v11

    .line 94
    if-eqz v11, :cond_e

    .line 96
    const-wide/16 v12, 0x0

    .line 98
    :goto_2
    cmp-long v14, v12, v6

    .line 100
    const-wide/16 v15, 0x0

    .line 102
    const-wide/16 v9, 0x1

    .line 104
    const/4 v4, 0x0

    .line 105
    if-eqz v14, :cond_b

    .line 107
    iget-boolean v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->j:Z

    .line 109
    if-eqz v0, :cond_6

    .line 111
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/y$a;->e()V

    .line 114
    return-void

    .line 115
    :cond_6
    sget-object v0, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 117
    if-ne v3, v0, :cond_7

    .line 119
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 121
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 124
    move-result-object v0

    .line 125
    check-cast v0, Ljava/lang/Throwable;

    .line 127
    if-eqz v0, :cond_7

    .line 129
    iput-object v4, v1, Lio/reactivex/internal/operators/flowable/y$a;->l:Lio/reactivex/internal/subscribers/k;

    .line 131
    invoke-static {v8}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 134
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/y$a;->e()V

    .line 137
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 139
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 142
    return-void

    .line 143
    :cond_7
    invoke-virtual {v8}, Lio/reactivex/internal/subscribers/k;->a()Z

    .line 146
    move-result v0

    .line 147
    move-wide/from16 v17, v15

    .line 149
    :try_start_0
    invoke-interface {v11}, Lrb/o;->poll()Ljava/lang/Object;

    .line 152
    move-result-object v15
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 153
    if-nez v15, :cond_8

    .line 155
    const/16 v16, 0x1

    .line 157
    goto :goto_3

    .line 158
    :cond_8
    const/16 v16, 0x0

    .line 160
    :goto_3
    if-eqz v0, :cond_9

    .line 162
    if-eqz v16, :cond_9

    .line 164
    iput-object v4, v1, Lio/reactivex/internal/operators/flowable/y$a;->l:Lio/reactivex/internal/subscribers/k;

    .line 166
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->i:Lorg/reactivestreams/w;

    .line 168
    invoke-interface {v0, v9, v10}, Lorg/reactivestreams/w;->request(J)V

    .line 171
    move-object v8, v4

    .line 172
    const/4 v0, 0x1

    .line 173
    goto :goto_5

    .line 174
    :cond_9
    if-eqz v16, :cond_a

    .line 176
    goto :goto_4

    .line 177
    :cond_a
    invoke-interface {v2, v15}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 180
    add-long/2addr v12, v9

    .line 181
    invoke-virtual {v8}, Lio/reactivex/internal/subscribers/k;->c()V

    .line 184
    goto :goto_2

    .line 185
    :catchall_0
    move-exception v0

    .line 186
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 189
    iput-object v4, v1, Lio/reactivex/internal/operators/flowable/y$a;->l:Lio/reactivex/internal/subscribers/k;

    .line 191
    invoke-static {v8}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 194
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/y$a;->e()V

    .line 197
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 200
    return-void

    .line 201
    :cond_b
    move-wide/from16 v17, v15

    .line 203
    :goto_4
    const/4 v0, 0x0

    .line 204
    :goto_5
    if-nez v14, :cond_f

    .line 206
    iget-boolean v14, v1, Lio/reactivex/internal/operators/flowable/y$a;->j:Z

    .line 208
    if-eqz v14, :cond_c

    .line 210
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/y$a;->e()V

    .line 213
    return-void

    .line 214
    :cond_c
    sget-object v14, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 216
    if-ne v3, v14, :cond_d

    .line 218
    iget-object v14, v1, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 220
    invoke-virtual {v14}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 223
    move-result-object v14

    .line 224
    check-cast v14, Ljava/lang/Throwable;

    .line 226
    if-eqz v14, :cond_d

    .line 228
    iput-object v4, v1, Lio/reactivex/internal/operators/flowable/y$a;->l:Lio/reactivex/internal/subscribers/k;

    .line 230
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 233
    invoke-static {v8}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 236
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/y$a;->e()V

    .line 239
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 241
    invoke-static {v0, v0, v2}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 244
    return-void

    .line 245
    :cond_d
    invoke-virtual {v8}, Lio/reactivex/internal/subscribers/k;->a()Z

    .line 248
    move-result v14

    .line 249
    invoke-interface {v11}, Lrb/o;->isEmpty()Z

    .line 252
    move-result v11

    .line 253
    if-eqz v14, :cond_f

    .line 255
    if-eqz v11, :cond_f

    .line 257
    iput-object v4, v1, Lio/reactivex/internal/operators/flowable/y$a;->l:Lio/reactivex/internal/subscribers/k;

    .line 259
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/y$a;->i:Lorg/reactivestreams/w;

    .line 261
    invoke-interface {v0, v9, v10}, Lorg/reactivestreams/w;->request(J)V

    .line 264
    move-object v8, v4

    .line 265
    const/4 v0, 0x1

    .line 266
    goto :goto_6

    .line 267
    :cond_e
    const-wide/16 v17, 0x0

    .line 269
    move-wide/from16 v12, v17

    .line 271
    const/4 v0, 0x0

    .line 272
    :cond_f
    :goto_6
    cmp-long v4, v12, v17

    .line 274
    if-eqz v4, :cond_10

    .line 276
    const-wide v9, 0x7fffffffffffffffL

    .line 281
    cmp-long v4, v6, v9

    .line 283
    if-eqz v4, :cond_10

    .line 285
    iget-object v4, v1, Lio/reactivex/internal/operators/flowable/y$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 287
    neg-long v6, v12

    .line 288
    invoke-virtual {v4, v6, v7}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 291
    :cond_10
    if-eqz v0, :cond_12

    .line 293
    :cond_11
    move-object v0, v8

    .line 294
    goto/16 :goto_0

    .line 296
    :cond_12
    neg-int v0, v5

    .line 297
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 300
    move-result v5

    .line 301
    if-nez v5, :cond_11

    .line 303
    :goto_7
    return-void
.end method

.method public c(Lio/reactivex/internal/subscribers/k;Ljava/lang/Throwable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/subscribers/k<",
            "TR;>;",
            "Ljava/lang/Throwable;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p2}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {p1}, Lio/reactivex/internal/subscribers/k;->d()V

    .line 15
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/y$a;->e:Lio/reactivex/internal/util/j;

    .line 17
    sget-object p2, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 19
    if-eq p1, p2, :cond_0

    .line 21
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/y$a;->i:Lorg/reactivestreams/w;

    .line 23
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 26
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/y$a;->b()V

    .line 29
    return-void

    .line 30
    :cond_1
    invoke-static {p2}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 33
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->j:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->j:Z

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->i:Lorg/reactivestreams/w;

    .line 11
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 14
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/y$a;->f()V

    .line 17
    return-void
.end method

.method public d(Lio/reactivex/internal/subscribers/k;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/subscribers/k<",
            "TR;>;TR;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lio/reactivex/internal/subscribers/k;->b()Lrb/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0, p2}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 8
    move-result p2

    .line 9
    if-eqz p2, :cond_0

    .line 11
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/y$a;->b()V

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-static {p1}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 18
    new-instance p2, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 20
    invoke-direct {p2}, Lio/reactivex/exceptions/MissingBackpressureException;-><init>()V

    .line 23
    invoke-virtual {p0, p1, p2}, Lio/reactivex/internal/operators/flowable/y$a;->c(Lio/reactivex/internal/subscribers/k;Ljava/lang/Throwable;)V

    .line 26
    return-void
.end method

.method e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->l:Lio/reactivex/internal/subscribers/k;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/y$a;->l:Lio/reactivex/internal/subscribers/k;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 11
    :cond_0
    :goto_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->h:Lio/reactivex/internal/queue/c;

    .line 13
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lio/reactivex/internal/subscribers/k;

    .line 19
    if-eqz v0, :cond_1

    .line 21
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    return-void
.end method

.method f()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_1

    .line 7
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/y$a;->e()V

    .line 10
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 13
    move-result v0

    .line 14
    if-nez v0, :cond_0

    .line 16
    :cond_1
    return-void
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->k:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/y$a;->b()V

    .line 7
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->f:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 p1, 0x1

    .line 13
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/y$a;->k:Z

    .line 15
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/y$a;->b()V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 22
    return-void
.end method

.method public onNext(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->b:Lqb/o;

    .line 3
    invoke-interface {v0, p1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    const-string v0, "The mapper returned a null Publisher"

    .line 9
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 12
    check-cast p1, Lorg/reactivestreams/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 14
    new-instance v0, Lio/reactivex/internal/subscribers/k;

    .line 16
    iget v1, p0, Lio/reactivex/internal/operators/flowable/y$a;->d:I

    .line 18
    invoke-direct {v0, p0, v1}, Lio/reactivex/internal/subscribers/k;-><init>(Lio/reactivex/internal/subscribers/l;I)V

    .line 21
    iget-boolean v1, p0, Lio/reactivex/internal/operators/flowable/y$a;->j:Z

    .line 23
    if-eqz v1, :cond_0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/y$a;->h:Lio/reactivex/internal/queue/c;

    .line 28
    invoke-virtual {v1, v0}, Lio/reactivex/internal/queue/c;->offer(Ljava/lang/Object;)Z

    .line 31
    invoke-interface {p1, v0}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 34
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/y$a;->j:Z

    .line 36
    if-eqz p1, :cond_1

    .line 38
    invoke-static {v0}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 41
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/y$a;->f()V

    .line 44
    :cond_1
    :goto_0
    return-void

    .line 45
    :catchall_0
    move-exception p1

    .line 46
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 49
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->i:Lorg/reactivestreams/w;

    .line 51
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 54
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/y$a;->onError(Ljava/lang/Throwable;)V

    .line 57
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->i:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/y$a;->i:Lorg/reactivestreams/w;

    .line 11
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->a:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {v0, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 16
    iget v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->c:I

    .line 18
    const v1, 0x7fffffff

    .line 21
    if-ne v0, v1, :cond_0

    .line 23
    const-wide v0, 0x7fffffffffffffffL

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    int-to-long v0, v0

    .line 30
    :goto_0
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 33
    :cond_1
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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/y$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/y$a;->b()V

    .line 15
    :cond_0
    return-void
.end method
