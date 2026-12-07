.class final Lio/reactivex/internal/operators/flowable/g1$a;
.super Lio/reactivex/internal/subscriptions/c;
.source "FlowableFlattenIterable.java"

# interfaces
.implements Lio/reactivex/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/g1;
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
        "Lio/reactivex/internal/subscriptions/c<",
        "TR;>;",
        "Lio/reactivex/q<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final o:J = -0x2af733f1e9031a6bL


# instance fields
.field final b:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TR;>;"
        }
    .end annotation
.end field

.field final c:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final d:I

.field final e:I

.field final f:Ljava/util/concurrent/atomic/AtomicLong;

.field g:Lorg/reactivestreams/w;

.field h:Lrb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field volatile i:Z

.field volatile j:Z

.field final k:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field l:Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "+TR;>;"
        }
    .end annotation
.end field

.field m:I

.field n:I


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Lqb/o;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;",
            "Lqb/o<",
            "-TT;+",
            "Ljava/lang/Iterable<",
            "+TR;>;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->b:Lorg/reactivestreams/v;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/g1$a;->c:Lqb/o;

    .line 8
    iput p3, p0, Lio/reactivex/internal/operators/flowable/g1$a;->d:I

    .line 10
    shr-int/lit8 p1, p3, 0x2

    .line 12
    sub-int/2addr p3, p1

    .line 13
    iput p3, p0, Lio/reactivex/internal/operators/flowable/g1$a;->e:I

    .line 15
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 20
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 24
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 27
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 29
    return-void
.end method


# virtual methods
.method b()V
    .locals 18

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
    iget-object v2, v1, Lio/reactivex/internal/operators/flowable/g1$a;->b:Lorg/reactivestreams/v;

    .line 13
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/g1$a;->h:Lrb/o;

    .line 15
    iget v0, v1, Lio/reactivex/internal/operators/flowable/g1$a;->n:I

    .line 17
    const/4 v4, 0x0

    .line 18
    const/4 v5, 0x1

    .line 19
    if-eq v0, v5, :cond_1

    .line 21
    move v0, v5

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    move v0, v4

    .line 24
    :goto_0
    iget-object v6, v1, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 26
    move v7, v5

    .line 27
    :goto_1
    const/4 v8, 0x0

    .line 28
    if-nez v6, :cond_5

    .line 30
    iget-boolean v9, v1, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 32
    :try_start_0
    invoke-interface {v3}, Lrb/o;->poll()Ljava/lang/Object;

    .line 35
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 36
    if-nez v10, :cond_2

    .line 38
    move v11, v5

    .line 39
    goto :goto_2

    .line 40
    :cond_2
    move v11, v4

    .line 41
    :goto_2
    invoke-virtual {v1, v9, v11, v2, v3}, Lio/reactivex/internal/operators/flowable/g1$a;->d(ZZLorg/reactivestreams/v;Lrb/o;)Z

    .line 44
    move-result v9

    .line 45
    if-eqz v9, :cond_3

    .line 47
    goto/16 :goto_7

    .line 49
    :cond_3
    if-eqz v10, :cond_5

    .line 51
    :try_start_1
    iget-object v6, v1, Lio/reactivex/internal/operators/flowable/g1$a;->c:Lqb/o;

    .line 53
    invoke-interface {v6, v10}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 56
    move-result-object v6

    .line 57
    check-cast v6, Ljava/lang/Iterable;

    .line 59
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 62
    move-result-object v6

    .line 63
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 66
    move-result v9
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 67
    if-nez v9, :cond_4

    .line 69
    invoke-virtual {v1, v0}, Lio/reactivex/internal/operators/flowable/g1$a;->g(Z)V

    .line 72
    move-object v6, v8

    .line 73
    goto :goto_1

    .line 74
    :cond_4
    iput-object v6, v1, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 76
    goto :goto_3

    .line 77
    :catchall_0
    move-exception v0

    .line 78
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 81
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/g1$a;->g:Lorg/reactivestreams/w;

    .line 83
    invoke-interface {v3}, Lorg/reactivestreams/w;->cancel()V

    .line 86
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 88
    invoke-static {v3, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 91
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 93
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 96
    move-result-object v0

    .line 97
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 100
    return-void

    .line 101
    :catchall_1
    move-exception v0

    .line 102
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 105
    iget-object v4, v1, Lio/reactivex/internal/operators/flowable/g1$a;->g:Lorg/reactivestreams/w;

    .line 107
    invoke-interface {v4}, Lorg/reactivestreams/w;->cancel()V

    .line 110
    iget-object v4, v1, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 112
    invoke-static {v4, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 115
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 117
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 120
    move-result-object v0

    .line 121
    iput-object v8, v1, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 123
    invoke-interface {v3}, Lrb/o;->clear()V

    .line 126
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 129
    return-void

    .line 130
    :cond_5
    :goto_3
    if-eqz v6, :cond_e

    .line 132
    iget-object v9, v1, Lio/reactivex/internal/operators/flowable/g1$a;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 134
    invoke-virtual {v9}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 137
    move-result-wide v9

    .line 138
    const-wide/16 v11, 0x0

    .line 140
    move-wide v13, v11

    .line 141
    :goto_4
    cmp-long v15, v13, v9

    .line 143
    if-eqz v15, :cond_9

    .line 145
    iget-boolean v15, v1, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 147
    invoke-virtual {v1, v15, v4, v2, v3}, Lio/reactivex/internal/operators/flowable/g1$a;->d(ZZLorg/reactivestreams/v;Lrb/o;)Z

    .line 150
    move-result v15

    .line 151
    if-eqz v15, :cond_6

    .line 153
    goto/16 :goto_7

    .line 155
    :cond_6
    :try_start_2
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 158
    move-result-object v15

    .line 159
    const-string v5, "The iterator returned a null value"

    .line 161
    invoke-static {v15, v5}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 164
    invoke-interface {v2, v15}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 167
    iget-boolean v5, v1, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 169
    invoke-virtual {v1, v5, v4, v2, v3}, Lio/reactivex/internal/operators/flowable/g1$a;->d(ZZLorg/reactivestreams/v;Lrb/o;)Z

    .line 172
    move-result v5

    .line 173
    if-eqz v5, :cond_7

    .line 175
    goto/16 :goto_7

    .line 177
    :cond_7
    const-wide/16 v16, 0x1

    .line 179
    add-long v13, v13, v16

    .line 181
    :try_start_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    .line 184
    move-result v5
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 185
    if-nez v5, :cond_8

    .line 187
    invoke-virtual {v1, v0}, Lio/reactivex/internal/operators/flowable/g1$a;->g(Z)V

    .line 190
    iput-object v8, v1, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 192
    move-object v6, v8

    .line 193
    goto :goto_5

    .line 194
    :cond_8
    const/4 v5, 0x1

    .line 195
    goto :goto_4

    .line 196
    :catchall_2
    move-exception v0

    .line 197
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 200
    iput-object v8, v1, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 202
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/g1$a;->g:Lorg/reactivestreams/w;

    .line 204
    invoke-interface {v3}, Lorg/reactivestreams/w;->cancel()V

    .line 207
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 209
    invoke-static {v3, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 212
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 214
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 217
    move-result-object v0

    .line 218
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 221
    return-void

    .line 222
    :catchall_3
    move-exception v0

    .line 223
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 226
    iput-object v8, v1, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 228
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/g1$a;->g:Lorg/reactivestreams/w;

    .line 230
    invoke-interface {v3}, Lorg/reactivestreams/w;->cancel()V

    .line 233
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 235
    invoke-static {v3, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 238
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 240
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 243
    move-result-object v0

    .line 244
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 247
    return-void

    .line 248
    :cond_9
    :goto_5
    cmp-long v5, v13, v9

    .line 250
    if-nez v5, :cond_b

    .line 252
    iget-boolean v5, v1, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 254
    invoke-interface {v3}, Lrb/o;->isEmpty()Z

    .line 257
    move-result v8

    .line 258
    if-eqz v8, :cond_a

    .line 260
    if-nez v6, :cond_a

    .line 262
    const/4 v8, 0x1

    .line 263
    goto :goto_6

    .line 264
    :cond_a
    move v8, v4

    .line 265
    :goto_6
    invoke-virtual {v1, v5, v8, v2, v3}, Lio/reactivex/internal/operators/flowable/g1$a;->d(ZZLorg/reactivestreams/v;Lrb/o;)Z

    .line 268
    move-result v5

    .line 269
    if-eqz v5, :cond_b

    .line 271
    goto :goto_7

    .line 272
    :cond_b
    cmp-long v5, v13, v11

    .line 274
    if-eqz v5, :cond_c

    .line 276
    const-wide v11, 0x7fffffffffffffffL

    .line 281
    cmp-long v5, v9, v11

    .line 283
    if-eqz v5, :cond_c

    .line 285
    iget-object v5, v1, Lio/reactivex/internal/operators/flowable/g1$a;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 287
    neg-long v8, v13

    .line 288
    invoke-virtual {v5, v8, v9}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 291
    :cond_c
    if-nez v6, :cond_e

    .line 293
    :cond_d
    const/4 v5, 0x1

    .line 294
    goto/16 :goto_1

    .line 296
    :cond_e
    neg-int v5, v7

    .line 297
    invoke-virtual {v1, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 300
    move-result v7

    .line 301
    if-nez v7, :cond_d

    .line 303
    :goto_7
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->j:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->j:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->g:Lorg/reactivestreams/w;

    .line 10
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 13
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 16
    move-result v0

    .line 17
    if-nez v0, :cond_0

    .line 19
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->h:Lrb/o;

    .line 21
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 24
    :cond_0
    return-void
.end method

.method public clear()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->h:Lrb/o;

    .line 6
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 9
    return-void
.end method

.method d(ZZLorg/reactivestreams/v;Lrb/o;)Z
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lorg/reactivestreams/v<",
            "*>;",
            "Lrb/o<",
            "*>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->j:Z

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 9
    invoke-interface {p4}, Lrb/o;->clear()V

    .line 12
    return v2

    .line 13
    :cond_0
    if-eqz p1, :cond_2

    .line 15
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 17
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 20
    move-result-object p1

    .line 21
    check-cast p1, Ljava/lang/Throwable;

    .line 23
    if-eqz p1, :cond_1

    .line 25
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 27
    invoke-static {p1}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 30
    move-result-object p1

    .line 31
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 33
    invoke-interface {p4}, Lrb/o;->clear()V

    .line 36
    invoke-interface {p3, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 39
    return v2

    .line 40
    :cond_1
    if-eqz p2, :cond_2

    .line 42
    invoke-interface {p3}, Lorg/reactivestreams/v;->onComplete()V

    .line 45
    return v2

    .line 46
    :cond_2
    const/4 p1, 0x0

    .line 47
    return p1
.end method

.method public e(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    and-int/2addr p1, v0

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->n:I

    .line 7
    if-ne p1, v0, :cond_0

    .line 9
    return v0

    .line 10
    :cond_0
    const/4 p1, 0x0

    .line 11
    return p1
.end method

.method g(Z)V
    .locals 3

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->m:I

    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 7
    iget v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->e:I

    .line 9
    if-ne p1, v0, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->m:I

    .line 14
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->g:Lorg/reactivestreams/w;

    .line 16
    int-to-long v1, p1

    .line 17
    invoke-interface {v0, v1, v2}, Lorg/reactivestreams/w;->request(J)V

    .line 20
    return-void

    .line 21
    :cond_0
    iput p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->m:I

    .line 23
    :cond_1
    return-void
.end method

.method public isEmpty()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->h:Lrb/o;

    .line 7
    invoke-interface {v0}, Lrb/o;->isEmpty()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/g1$a;->b()V

    .line 12
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->k:Ljava/util/concurrent/atomic/AtomicReference;

    .line 7
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 16
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/g1$a;->b()V

    .line 19
    return-void

    .line 20
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 23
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
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->n:I

    .line 8
    if-nez v0, :cond_1

    .line 10
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->h:Lrb/o;

    .line 12
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 15
    move-result p1

    .line 16
    if-nez p1, :cond_1

    .line 18
    new-instance p1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 20
    const-string v0, "Queue is full?!"

    .line 22
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/flowable/g1$a;->onError(Ljava/lang/Throwable;)V

    .line 28
    return-void

    .line 29
    :cond_1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/g1$a;->b()V

    .line 32
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->g:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->g:Lorg/reactivestreams/w;

    .line 11
    instance-of v0, p1, Lrb/l;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    move-object v0, p1

    .line 16
    check-cast v0, Lrb/l;

    .line 18
    const/4 v1, 0x3

    .line 19
    invoke-interface {v0, v1}, Lrb/k;->e(I)I

    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x1

    .line 24
    if-ne v1, v2, :cond_0

    .line 26
    iput v1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->n:I

    .line 28
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->h:Lrb/o;

    .line 30
    iput-boolean v2, p0, Lio/reactivex/internal/operators/flowable/g1$a;->i:Z

    .line 32
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->b:Lorg/reactivestreams/v;

    .line 34
    invoke-interface {p1, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 37
    return-void

    .line 38
    :cond_0
    const/4 v2, 0x2

    .line 39
    if-ne v1, v2, :cond_1

    .line 41
    iput v1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->n:I

    .line 43
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->h:Lrb/o;

    .line 45
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->b:Lorg/reactivestreams/v;

    .line 47
    invoke-interface {v0, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 50
    iget v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->d:I

    .line 52
    int-to-long v0, v0

    .line 53
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 56
    return-void

    .line 57
    :cond_1
    new-instance v0, Lio/reactivex/internal/queue/b;

    .line 59
    iget v1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->d:I

    .line 61
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 64
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->h:Lrb/o;

    .line 66
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->b:Lorg/reactivestreams/v;

    .line 68
    invoke-interface {v0, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 71
    iget v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->d:I

    .line 73
    int-to-long v0, v0

    .line 74
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 77
    :cond_2
    return-void
.end method

.method public poll()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TR;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .annotation build Lpb/g;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 3
    :goto_0
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_2

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->h:Lrb/o;

    .line 8
    invoke-interface {v0}, Lrb/o;->poll()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_0

    .line 14
    return-object v1

    .line 15
    :cond_0
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/g1$a;->c:Lqb/o;

    .line 17
    invoke-interface {v2, v0}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/lang/Iterable;

    .line 23
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 26
    move-result-object v0

    .line 27
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_1

    .line 33
    move-object v0, v1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 37
    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 40
    move-result-object v2

    .line 41
    const-string v3, "The iterator returned a null value"

    .line 43
    invoke-static {v2, v3}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 46
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 49
    move-result v0

    .line 50
    if-nez v0, :cond_3

    .line 52
    iput-object v1, p0, Lio/reactivex/internal/operators/flowable/g1$a;->l:Ljava/util/Iterator;

    .line 54
    :cond_3
    return-object v2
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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/g1$a;->f:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/g1$a;->b()V

    .line 15
    :cond_0
    return-void
.end method
