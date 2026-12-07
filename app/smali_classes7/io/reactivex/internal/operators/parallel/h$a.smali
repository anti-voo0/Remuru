.class final Lio/reactivex/internal/operators/parallel/h$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ParallelFromPublisher.java"

# interfaces
.implements Lio/reactivex/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/parallel/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/parallel/h$a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/q<",
        "TT;>;"
    }
.end annotation


# static fields
.field private static final o:J = -0x3e0ae1f3a0d08e59L


# instance fields
.field final a:[Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lorg/reactivestreams/v<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final b:Ljava/util/concurrent/atomic/AtomicLongArray;

.field final c:[J

.field final d:I

.field final e:I

.field f:Lorg/reactivestreams/w;

.field g:Lrb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field h:Ljava/lang/Throwable;

.field volatile i:Z

.field j:I

.field volatile k:Z

.field final l:Ljava/util/concurrent/atomic/AtomicInteger;

.field m:I

.field n:I


# direct methods
.method constructor <init>([Lorg/reactivestreams/v;I)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lorg/reactivestreams/v<",
            "-TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 9
    iput-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a;->a:[Lorg/reactivestreams/v;

    .line 13
    iput p2, p0, Lio/reactivex/internal/operators/parallel/h$a;->d:I

    .line 15
    shr-int/lit8 v0, p2, 0x2

    .line 17
    sub-int/2addr p2, v0

    .line 18
    iput p2, p0, Lio/reactivex/internal/operators/parallel/h$a;->e:I

    .line 20
    array-length p1, p1

    .line 21
    new-instance p2, Ljava/util/concurrent/atomic/AtomicLongArray;

    .line 23
    add-int v0, p1, p1

    .line 25
    add-int/lit8 v1, v0, 0x1

    .line 27
    invoke-direct {p2, v1}, Ljava/util/concurrent/atomic/AtomicLongArray;-><init>(I)V

    .line 30
    iput-object p2, p0, Lio/reactivex/internal/operators/parallel/h$a;->b:Ljava/util/concurrent/atomic/AtomicLongArray;

    .line 32
    int-to-long v1, p1

    .line 33
    invoke-virtual {p2, v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLongArray;->lazySet(IJ)V

    .line 36
    new-array p1, p1, [J

    .line 38
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a;->c:[J

    .line 40
    return-void
.end method


# virtual methods
.method a(I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->b:Ljava/util/concurrent/atomic/AtomicLongArray;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicLongArray;->decrementAndGet(I)J

    .line 6
    move-result-wide v0

    .line 7
    const-wide/16 v2, 0x0

    .line 9
    cmp-long p1, v0, v2

    .line 11
    if-nez p1, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    iput-boolean p1, p0, Lio/reactivex/internal/operators/parallel/h$a;->k:Z

    .line 16
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a;->f:Lorg/reactivestreams/w;

    .line 18
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 21
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 24
    move-result p1

    .line 25
    if-nez p1, :cond_0

    .line 27
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a;->g:Lrb/o;

    .line 29
    invoke-interface {p1}, Lrb/o;->clear()V

    .line 32
    :cond_0
    return-void
.end method

.method b()V
    .locals 2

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
    iget v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->n:I

    .line 10
    const/4 v1, 0x1

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/h$a;->d()V

    .line 16
    return-void

    .line 17
    :cond_1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/h$a;->c()V

    .line 20
    return-void
.end method

.method c()V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Lio/reactivex/internal/operators/parallel/h$a;->g:Lrb/o;

    .line 5
    iget-object v2, v1, Lio/reactivex/internal/operators/parallel/h$a;->a:[Lorg/reactivestreams/v;

    .line 7
    iget-object v3, v1, Lio/reactivex/internal/operators/parallel/h$a;->b:Ljava/util/concurrent/atomic/AtomicLongArray;

    .line 9
    iget-object v4, v1, Lio/reactivex/internal/operators/parallel/h$a;->c:[J

    .line 11
    array-length v5, v4

    .line 12
    iget v6, v1, Lio/reactivex/internal/operators/parallel/h$a;->j:I

    .line 14
    iget v7, v1, Lio/reactivex/internal/operators/parallel/h$a;->m:I

    .line 16
    const/4 v8, 0x1

    .line 17
    move v9, v8

    .line 18
    :cond_0
    :goto_0
    const/4 v10, 0x0

    .line 19
    move v11, v10

    .line 20
    :cond_1
    iget-boolean v12, v1, Lio/reactivex/internal/operators/parallel/h$a;->k:Z

    .line 22
    if-eqz v12, :cond_2

    .line 24
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 27
    return-void

    .line 28
    :cond_2
    iget-boolean v12, v1, Lio/reactivex/internal/operators/parallel/h$a;->i:Z

    .line 30
    if-eqz v12, :cond_3

    .line 32
    iget-object v13, v1, Lio/reactivex/internal/operators/parallel/h$a;->h:Ljava/lang/Throwable;

    .line 34
    if-eqz v13, :cond_3

    .line 36
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 39
    array-length v0, v2

    .line 40
    :goto_1
    if-ge v10, v0, :cond_a

    .line 42
    aget-object v3, v2, v10

    .line 44
    invoke-interface {v3, v13}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 47
    add-int/lit8 v10, v10, 0x1

    .line 49
    goto :goto_1

    .line 50
    :cond_3
    invoke-interface {v0}, Lrb/o;->isEmpty()Z

    .line 53
    move-result v13

    .line 54
    if-eqz v12, :cond_4

    .line 56
    if-eqz v13, :cond_4

    .line 58
    array-length v0, v2

    .line 59
    :goto_2
    if-ge v10, v0, :cond_a

    .line 61
    aget-object v3, v2, v10

    .line 63
    invoke-interface {v3}, Lorg/reactivestreams/v;->onComplete()V

    .line 66
    add-int/lit8 v10, v10, 0x1

    .line 68
    goto :goto_2

    .line 69
    :cond_4
    if-eqz v13, :cond_5

    .line 71
    goto :goto_5

    .line 72
    :cond_5
    invoke-virtual {v3, v6}, Ljava/util/concurrent/atomic/AtomicLongArray;->get(I)J

    .line 75
    move-result-wide v12

    .line 76
    aget-wide v14, v4, v6

    .line 78
    cmp-long v12, v12, v14

    .line 80
    if-eqz v12, :cond_8

    .line 82
    add-int v12, v5, v6

    .line 84
    invoke-virtual {v3, v12}, Ljava/util/concurrent/atomic/AtomicLongArray;->get(I)J

    .line 87
    move-result-wide v12

    .line 88
    const-wide/16 v16, 0x0

    .line 90
    cmp-long v12, v12, v16

    .line 92
    if-nez v12, :cond_8

    .line 94
    :try_start_0
    invoke-interface {v0}, Lrb/o;->poll()Ljava/lang/Object;

    .line 97
    move-result-object v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 98
    if-nez v11, :cond_6

    .line 100
    goto :goto_5

    .line 101
    :cond_6
    aget-object v12, v2, v6

    .line 103
    invoke-interface {v12, v11}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 106
    const-wide/16 v11, 0x1

    .line 108
    add-long/2addr v14, v11

    .line 109
    aput-wide v14, v4, v6

    .line 111
    add-int/lit8 v7, v7, 0x1

    .line 113
    iget v11, v1, Lio/reactivex/internal/operators/parallel/h$a;->e:I

    .line 115
    if-ne v7, v11, :cond_7

    .line 117
    iget-object v11, v1, Lio/reactivex/internal/operators/parallel/h$a;->f:Lorg/reactivestreams/w;

    .line 119
    int-to-long v12, v7

    .line 120
    invoke-interface {v11, v12, v13}, Lorg/reactivestreams/w;->request(J)V

    .line 123
    move v7, v10

    .line 124
    :cond_7
    move v11, v10

    .line 125
    goto :goto_4

    .line 126
    :catchall_0
    move-exception v0

    .line 127
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 130
    iget-object v3, v1, Lio/reactivex/internal/operators/parallel/h$a;->f:Lorg/reactivestreams/w;

    .line 132
    invoke-interface {v3}, Lorg/reactivestreams/w;->cancel()V

    .line 135
    array-length v3, v2

    .line 136
    :goto_3
    if-ge v10, v3, :cond_a

    .line 138
    aget-object v4, v2, v10

    .line 140
    invoke-interface {v4, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 143
    add-int/lit8 v10, v10, 0x1

    .line 145
    goto :goto_3

    .line 146
    :cond_8
    add-int/2addr v11, v8

    .line 147
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 149
    if-ne v6, v5, :cond_9

    .line 151
    move v6, v10

    .line 152
    :cond_9
    if-ne v11, v5, :cond_1

    .line 154
    :goto_5
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 157
    move-result v10

    .line 158
    if-ne v10, v9, :cond_b

    .line 160
    iput v6, v1, Lio/reactivex/internal/operators/parallel/h$a;->j:I

    .line 162
    iput v7, v1, Lio/reactivex/internal/operators/parallel/h$a;->m:I

    .line 164
    neg-int v9, v9

    .line 165
    invoke-virtual {v1, v9}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 168
    move-result v9

    .line 169
    if-nez v9, :cond_0

    .line 171
    :cond_a
    return-void

    .line 172
    :cond_b
    move v9, v10

    .line 173
    goto/16 :goto_0
.end method

.method d()V
    .locals 17

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    iget-object v0, v1, Lio/reactivex/internal/operators/parallel/h$a;->g:Lrb/o;

    .line 5
    iget-object v2, v1, Lio/reactivex/internal/operators/parallel/h$a;->a:[Lorg/reactivestreams/v;

    .line 7
    iget-object v3, v1, Lio/reactivex/internal/operators/parallel/h$a;->b:Ljava/util/concurrent/atomic/AtomicLongArray;

    .line 9
    iget-object v4, v1, Lio/reactivex/internal/operators/parallel/h$a;->c:[J

    .line 11
    array-length v5, v4

    .line 12
    iget v6, v1, Lio/reactivex/internal/operators/parallel/h$a;->j:I

    .line 14
    const/4 v7, 0x1

    .line 15
    move v8, v7

    .line 16
    :cond_0
    :goto_0
    const/4 v9, 0x0

    .line 17
    move v10, v9

    .line 18
    :cond_1
    iget-boolean v11, v1, Lio/reactivex/internal/operators/parallel/h$a;->k:Z

    .line 20
    if-eqz v11, :cond_2

    .line 22
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 25
    return-void

    .line 26
    :cond_2
    invoke-interface {v0}, Lrb/o;->isEmpty()Z

    .line 29
    move-result v11

    .line 30
    if-eqz v11, :cond_3

    .line 32
    array-length v0, v2

    .line 33
    :goto_1
    if-ge v9, v0, :cond_7

    .line 35
    aget-object v3, v2, v9

    .line 37
    invoke-interface {v3}, Lorg/reactivestreams/v;->onComplete()V

    .line 40
    add-int/lit8 v9, v9, 0x1

    .line 42
    goto :goto_1

    .line 43
    :cond_3
    invoke-virtual {v3, v6}, Ljava/util/concurrent/atomic/AtomicLongArray;->get(I)J

    .line 46
    move-result-wide v11

    .line 47
    aget-wide v13, v4, v6

    .line 49
    cmp-long v11, v11, v13

    .line 51
    if-eqz v11, :cond_5

    .line 53
    add-int v11, v5, v6

    .line 55
    invoke-virtual {v3, v11}, Ljava/util/concurrent/atomic/AtomicLongArray;->get(I)J

    .line 58
    move-result-wide v11

    .line 59
    const-wide/16 v15, 0x0

    .line 61
    cmp-long v11, v11, v15

    .line 63
    if-nez v11, :cond_5

    .line 65
    :try_start_0
    invoke-interface {v0}, Lrb/o;->poll()Ljava/lang/Object;

    .line 68
    move-result-object v10
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    if-nez v10, :cond_4

    .line 71
    array-length v0, v2

    .line 72
    :goto_2
    if-ge v9, v0, :cond_7

    .line 74
    aget-object v3, v2, v9

    .line 76
    invoke-interface {v3}, Lorg/reactivestreams/v;->onComplete()V

    .line 79
    add-int/lit8 v9, v9, 0x1

    .line 81
    goto :goto_2

    .line 82
    :cond_4
    aget-object v11, v2, v6

    .line 84
    invoke-interface {v11, v10}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 87
    const-wide/16 v10, 0x1

    .line 89
    add-long/2addr v13, v10

    .line 90
    aput-wide v13, v4, v6

    .line 92
    move v10, v9

    .line 93
    goto :goto_4

    .line 94
    :catchall_0
    move-exception v0

    .line 95
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 98
    iget-object v3, v1, Lio/reactivex/internal/operators/parallel/h$a;->f:Lorg/reactivestreams/w;

    .line 100
    invoke-interface {v3}, Lorg/reactivestreams/w;->cancel()V

    .line 103
    array-length v3, v2

    .line 104
    :goto_3
    if-ge v9, v3, :cond_7

    .line 106
    aget-object v4, v2, v9

    .line 108
    invoke-interface {v4, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 111
    add-int/lit8 v9, v9, 0x1

    .line 113
    goto :goto_3

    .line 114
    :cond_5
    add-int/2addr v10, v7

    .line 115
    :goto_4
    add-int/lit8 v6, v6, 0x1

    .line 117
    if-ne v6, v5, :cond_6

    .line 119
    move v6, v9

    .line 120
    :cond_6
    if-ne v10, v5, :cond_1

    .line 122
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 125
    move-result v9

    .line 126
    if-ne v9, v8, :cond_8

    .line 128
    iput v6, v1, Lio/reactivex/internal/operators/parallel/h$a;->j:I

    .line 130
    neg-int v8, v8

    .line 131
    invoke-virtual {v1, v8}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 134
    move-result v8

    .line 135
    if-nez v8, :cond_0

    .line 137
    :cond_7
    return-void

    .line 138
    :cond_8
    move v8, v9

    .line 139
    goto :goto_0
.end method

.method e()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->a:[Lorg/reactivestreams/v;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_1

    .line 7
    iget-boolean v3, p0, Lio/reactivex/internal/operators/parallel/h$a;->k:Z

    .line 9
    if-eqz v3, :cond_0

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iget-object v3, p0, Lio/reactivex/internal/operators/parallel/h$a;->l:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 14
    add-int/lit8 v4, v2, 0x1

    .line 16
    invoke-virtual {v3, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->lazySet(I)V

    .line 19
    aget-object v3, v0, v2

    .line 21
    new-instance v5, Lio/reactivex/internal/operators/parallel/h$a$a;

    .line 23
    invoke-direct {v5, p0, v2, v1}, Lio/reactivex/internal/operators/parallel/h$a$a;-><init>(Lio/reactivex/internal/operators/parallel/h$a;II)V

    .line 26
    invoke-interface {v3, v5}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 29
    move v2, v4

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    :goto_1
    return-void
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->i:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/h$a;->b()V

    .line 7
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a;->h:Ljava/lang/Throwable;

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lio/reactivex/internal/operators/parallel/h$a;->i:Z

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/h$a;->b()V

    .line 9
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
    iget v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->n:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->g:Lrb/o;

    .line 7
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 10
    move-result p1

    .line 11
    if-nez p1, :cond_0

    .line 13
    iget-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a;->f:Lorg/reactivestreams/w;

    .line 15
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 18
    new-instance p1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 20
    const-string v0, "Queue is full?"

    .line 22
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 25
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/parallel/h$a;->onError(Ljava/lang/Throwable;)V

    .line 28
    return-void

    .line 29
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/h$a;->b()V

    .line 32
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->f:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/parallel/h$a;->f:Lorg/reactivestreams/w;

    .line 11
    instance-of v0, p1, Lrb/l;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    move-object v0, p1

    .line 16
    check-cast v0, Lrb/l;

    .line 18
    const/4 v1, 0x7

    .line 19
    invoke-interface {v0, v1}, Lrb/k;->e(I)I

    .line 22
    move-result v1

    .line 23
    const/4 v2, 0x1

    .line 24
    if-ne v1, v2, :cond_0

    .line 26
    iput v1, p0, Lio/reactivex/internal/operators/parallel/h$a;->n:I

    .line 28
    iput-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->g:Lrb/o;

    .line 30
    iput-boolean v2, p0, Lio/reactivex/internal/operators/parallel/h$a;->i:Z

    .line 32
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/h$a;->e()V

    .line 35
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/h$a;->b()V

    .line 38
    return-void

    .line 39
    :cond_0
    const/4 v2, 0x2

    .line 40
    if-ne v1, v2, :cond_1

    .line 42
    iput v1, p0, Lio/reactivex/internal/operators/parallel/h$a;->n:I

    .line 44
    iput-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->g:Lrb/o;

    .line 46
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/h$a;->e()V

    .line 49
    iget v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->d:I

    .line 51
    int-to-long v0, v0

    .line 52
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 55
    return-void

    .line 56
    :cond_1
    new-instance v0, Lio/reactivex/internal/queue/b;

    .line 58
    iget v1, p0, Lio/reactivex/internal/operators/parallel/h$a;->d:I

    .line 60
    invoke-direct {v0, v1}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 63
    iput-object v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->g:Lrb/o;

    .line 65
    invoke-virtual {p0}, Lio/reactivex/internal/operators/parallel/h$a;->e()V

    .line 68
    iget v0, p0, Lio/reactivex/internal/operators/parallel/h$a;->d:I

    .line 70
    int-to-long v0, v0

    .line 71
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 74
    :cond_2
    return-void
.end method
