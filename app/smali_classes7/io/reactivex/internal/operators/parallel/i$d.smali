.class final Lio/reactivex/internal/operators/parallel/i$d;
.super Lio/reactivex/internal/operators/parallel/i$c;
.source "ParallelJoin.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/parallel/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "d"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/parallel/i$c<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final h:J = -0x4fa158f1d44428dbL


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;II)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lio/reactivex/internal/operators/parallel/i$c;-><init>(Lorg/reactivestreams/v;II)V

    .line 4
    return-void
.end method


# virtual methods
.method c()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/i$d;->g()V

    .line 11
    return-void
.end method

.method d()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/i$c;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/i$d;->c()V

    .line 9
    return-void
.end method

.method e(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/i$c;->c:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/i$c;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 14
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/i$d;->c()V

    .line 17
    return-void
.end method

.method f(Lio/reactivex/internal/operators/parallel/i$a;Ljava/lang/Object;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/parallel/i$a<",
            "TT;>;TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 4
    move-result v0

    .line 5
    const-string v1, "Queue full?!"

    .line 7
    if-nez v0, :cond_3

    .line 9
    const/4 v0, 0x0

    .line 10
    const/4 v2, 0x1

    .line 11
    invoke-virtual {p0, v0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_3

    .line 17
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/i$c;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 22
    move-result-wide v2

    .line 23
    const-wide/16 v4, 0x0

    .line 25
    cmp-long v0, v2, v4

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/i$c;->a:Lorg/reactivestreams/v;

    .line 31
    invoke-interface {v0, p2}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 34
    iget-object p2, p0, Lio/reactivex/internal/operators/parallel/i$c;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 36
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 39
    move-result-wide v0

    .line 40
    const-wide v2, 0x7fffffffffffffffL

    .line 45
    cmp-long p2, v0, v2

    .line 47
    if-eqz p2, :cond_0

    .line 49
    iget-object p2, p0, Lio/reactivex/internal/operators/parallel/i$c;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 51
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->decrementAndGet()J

    .line 54
    :cond_0
    const-wide/16 v0, 0x1

    .line 56
    invoke-virtual {p1, v0, v1}, Lio/reactivex/internal/operators/parallel/i$a;->c(J)V

    .line 59
    goto :goto_0

    .line 60
    :cond_1
    invoke-virtual {p1}, Lio/reactivex/internal/operators/parallel/i$a;->b()Lrb/n;

    .line 63
    move-result-object v0

    .line 64
    invoke-interface {v0, p2}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 67
    move-result p2

    .line 68
    if-nez p2, :cond_2

    .line 70
    invoke-static {p1}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 73
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/i$c;->c:Lio/reactivex/internal/util/c;

    .line 75
    new-instance p2, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 77
    invoke-direct {p2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 80
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 83
    invoke-static {p1, p2}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 86
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/i$c;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 88
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 91
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/i$d;->g()V

    .line 94
    return-void

    .line 95
    :cond_2
    :goto_0
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 98
    move-result p1

    .line 99
    if-nez p1, :cond_5

    .line 101
    goto :goto_1

    .line 102
    :cond_3
    invoke-virtual {p1}, Lio/reactivex/internal/operators/parallel/i$a;->b()Lrb/n;

    .line 105
    move-result-object v0

    .line 106
    invoke-interface {v0, p2}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 109
    move-result p2

    .line 110
    if-nez p2, :cond_4

    .line 112
    invoke-static {p1}, Lio/reactivex/internal/subscriptions/j;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 115
    move-result p1

    .line 116
    if-eqz p1, :cond_4

    .line 118
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/i$c;->c:Lio/reactivex/internal/util/c;

    .line 120
    new-instance p2, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 122
    invoke-direct {p2, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 125
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 128
    invoke-static {p1, p2}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 131
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/i$c;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 133
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 136
    :cond_4
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 139
    move-result p1

    .line 140
    if-eqz p1, :cond_5

    .line 142
    :goto_1
    return-void

    .line 143
    :cond_5
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/i$d;->g()V

    .line 146
    return-void
.end method

.method g()V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lio/reactivex/internal/operators/parallel/i$c;->b:[Lio/reactivex/internal/operators/parallel/i$a;

    .line 5
    array-length v2, v1

    .line 6
    iget-object v3, v0, Lio/reactivex/internal/operators/parallel/i$c;->a:Lorg/reactivestreams/v;

    .line 8
    const/4 v5, 0x1

    .line 9
    :goto_0
    iget-object v6, v0, Lio/reactivex/internal/operators/parallel/i$c;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 11
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 14
    move-result-wide v6

    .line 15
    const-wide/16 v10, 0x0

    .line 17
    :cond_0
    cmp-long v12, v10, v6

    .line 19
    const/4 v13, 0x0

    .line 20
    if-eqz v12, :cond_8

    .line 22
    iget-boolean v12, v0, Lio/reactivex/internal/operators/parallel/i$c;->e:Z

    .line 24
    if-eqz v12, :cond_1

    .line 26
    invoke-virtual {v0}, Lio/reactivex/internal/operators/parallel/i$c;->b()V

    .line 29
    return-void

    .line 30
    :cond_1
    iget-object v12, v0, Lio/reactivex/internal/operators/parallel/i$c;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 32
    invoke-virtual {v12}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 35
    move-result v12

    .line 36
    if-nez v12, :cond_2

    .line 38
    const/4 v12, 0x1

    .line 39
    goto :goto_1

    .line 40
    :cond_2
    move v12, v13

    .line 41
    :goto_1
    move v14, v13

    .line 42
    const/4 v15, 0x1

    .line 43
    :goto_2
    if-ge v14, v2, :cond_5

    .line 45
    aget-object v4, v1, v14

    .line 47
    const-wide/16 v16, 0x0

    .line 49
    iget-object v8, v4, Lio/reactivex/internal/operators/parallel/i$a;->e:Lrb/n;

    .line 51
    if-eqz v8, :cond_4

    .line 53
    invoke-interface {v8}, Lrb/n;->poll()Ljava/lang/Object;

    .line 56
    move-result-object v8

    .line 57
    if-eqz v8, :cond_4

    .line 59
    invoke-interface {v3, v8}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 62
    invoke-virtual {v4}, Lio/reactivex/internal/operators/parallel/i$a;->d()V

    .line 65
    const-wide/16 v8, 0x1

    .line 67
    add-long/2addr v10, v8

    .line 68
    cmp-long v4, v10, v6

    .line 70
    if-nez v4, :cond_3

    .line 72
    goto :goto_3

    .line 73
    :cond_3
    move v15, v13

    .line 74
    :cond_4
    add-int/lit8 v14, v14, 0x1

    .line 76
    goto :goto_2

    .line 77
    :cond_5
    const-wide/16 v16, 0x0

    .line 79
    if-eqz v12, :cond_7

    .line 81
    if-eqz v15, :cond_7

    .line 83
    iget-object v1, v0, Lio/reactivex/internal/operators/parallel/i$c;->c:Lio/reactivex/internal/util/c;

    .line 85
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 88
    move-result-object v1

    .line 89
    check-cast v1, Ljava/lang/Throwable;

    .line 91
    if-eqz v1, :cond_6

    .line 93
    iget-object v1, v0, Lio/reactivex/internal/operators/parallel/i$c;->c:Lio/reactivex/internal/util/c;

    .line 95
    invoke-static {v1, v1, v3}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 98
    return-void

    .line 99
    :cond_6
    invoke-interface {v3}, Lorg/reactivestreams/v;->onComplete()V

    .line 102
    return-void

    .line 103
    :cond_7
    if-eqz v15, :cond_0

    .line 105
    goto :goto_3

    .line 106
    :cond_8
    const-wide/16 v16, 0x0

    .line 108
    :goto_3
    cmp-long v4, v10, v6

    .line 110
    if-nez v4, :cond_e

    .line 112
    iget-boolean v4, v0, Lio/reactivex/internal/operators/parallel/i$c;->e:Z

    .line 114
    if-eqz v4, :cond_9

    .line 116
    invoke-virtual {v0}, Lio/reactivex/internal/operators/parallel/i$c;->b()V

    .line 119
    return-void

    .line 120
    :cond_9
    iget-object v4, v0, Lio/reactivex/internal/operators/parallel/i$c;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 122
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 125
    move-result v4

    .line 126
    if-nez v4, :cond_a

    .line 128
    const/4 v4, 0x1

    .line 129
    goto :goto_4

    .line 130
    :cond_a
    move v4, v13

    .line 131
    :goto_4
    move v8, v13

    .line 132
    :goto_5
    if-ge v8, v2, :cond_c

    .line 134
    aget-object v9, v1, v8

    .line 136
    iget-object v9, v9, Lio/reactivex/internal/operators/parallel/i$a;->e:Lrb/n;

    .line 138
    if-eqz v9, :cond_b

    .line 140
    invoke-interface {v9}, Lrb/o;->isEmpty()Z

    .line 143
    move-result v9

    .line 144
    if-nez v9, :cond_b

    .line 146
    goto :goto_6

    .line 147
    :cond_b
    add-int/lit8 v8, v8, 0x1

    .line 149
    goto :goto_5

    .line 150
    :cond_c
    const/4 v13, 0x1

    .line 151
    :goto_6
    if-eqz v4, :cond_e

    .line 153
    if-eqz v13, :cond_e

    .line 155
    iget-object v1, v0, Lio/reactivex/internal/operators/parallel/i$c;->c:Lio/reactivex/internal/util/c;

    .line 157
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 160
    move-result-object v1

    .line 161
    check-cast v1, Ljava/lang/Throwable;

    .line 163
    if-eqz v1, :cond_d

    .line 165
    iget-object v1, v0, Lio/reactivex/internal/operators/parallel/i$c;->c:Lio/reactivex/internal/util/c;

    .line 167
    invoke-static {v1, v1, v3}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 170
    return-void

    .line 171
    :cond_d
    invoke-interface {v3}, Lorg/reactivestreams/v;->onComplete()V

    .line 174
    return-void

    .line 175
    :cond_e
    cmp-long v4, v10, v16

    .line 177
    if-eqz v4, :cond_f

    .line 179
    const-wide v8, 0x7fffffffffffffffL

    .line 184
    cmp-long v4, v6, v8

    .line 186
    if-eqz v4, :cond_f

    .line 188
    iget-object v4, v0, Lio/reactivex/internal/operators/parallel/i$c;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 190
    neg-long v6, v10

    .line 191
    invoke-virtual {v4, v6, v7}, Ljava/util/concurrent/atomic/AtomicLong;->addAndGet(J)J

    .line 194
    :cond_f
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 197
    move-result v4

    .line 198
    if-ne v4, v5, :cond_10

    .line 200
    neg-int v4, v5

    .line 201
    invoke-virtual {v0, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 204
    move-result v4

    .line 205
    if-nez v4, :cond_10

    .line 207
    return-void

    .line 208
    :cond_10
    move v5, v4

    .line 209
    goto/16 :goto_0
.end method
