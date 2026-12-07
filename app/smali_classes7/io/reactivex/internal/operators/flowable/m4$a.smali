.class final Lio/reactivex/internal/operators/flowable/m4$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableThrottleLatest.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lorg/reactivestreams/w;
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/m4;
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
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/q<",
        "TT;>;",
        "Lorg/reactivestreams/w;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# static fields
.field private static final o:J = -0x7323c2cdbcdaca16L


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TT;>;"
        }
    .end annotation
.end field

.field final b:J

.field final c:Ljava/util/concurrent/TimeUnit;

.field final d:Lio/reactivex/j0$c;

.field final e:Z

.field final f:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "TT;>;"
        }
    .end annotation
.end field

.field final g:Ljava/util/concurrent/atomic/AtomicLong;

.field h:Lorg/reactivestreams/w;

.field volatile i:Z

.field j:Ljava/lang/Throwable;

.field volatile k:Z

.field volatile l:Z

.field m:J

.field n:Z


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;JLjava/util/concurrent/TimeUnit;Lio/reactivex/j0$c;Z)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TT;>;J",
            "Ljava/util/concurrent/TimeUnit;",
            "Lio/reactivex/j0$c;",
            "Z)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/m4$a;->a:Lorg/reactivestreams/v;

    .line 6
    iput-wide p2, p0, Lio/reactivex/internal/operators/flowable/m4$a;->b:J

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/m4$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 10
    iput-object p5, p0, Lio/reactivex/internal/operators/flowable/m4$a;->d:Lio/reactivex/j0$c;

    .line 12
    iput-boolean p6, p0, Lio/reactivex/internal/operators/flowable/m4$a;->e:Z

    .line 14
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 16
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 19
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/m4$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 21
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 23
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 26
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/m4$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 28
    return-void
.end method


# virtual methods
.method a()V
    .locals 13

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_4

    .line 9
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/m4$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 13
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/m4$a;->a:Lorg/reactivestreams/v;

    .line 15
    const/4 v3, 0x1

    .line 16
    move v4, v3

    .line 17
    :cond_1
    :goto_0
    iget-boolean v5, p0, Lio/reactivex/internal/operators/flowable/m4$a;->k:Z

    .line 19
    const/4 v6, 0x0

    .line 20
    if-eqz v5, :cond_2

    .line 22
    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 25
    return-void

    .line 26
    :cond_2
    iget-boolean v5, p0, Lio/reactivex/internal/operators/flowable/m4$a;->i:Z

    .line 28
    if-eqz v5, :cond_3

    .line 30
    iget-object v7, p0, Lio/reactivex/internal/operators/flowable/m4$a;->j:Ljava/lang/Throwable;

    .line 32
    if-eqz v7, :cond_3

    .line 34
    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 37
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->j:Ljava/lang/Throwable;

    .line 39
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 42
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->d:Lio/reactivex/j0$c;

    .line 44
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 47
    return-void

    .line 48
    :cond_3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 51
    move-result-object v7

    .line 52
    const/4 v8, 0x0

    .line 53
    if-nez v7, :cond_4

    .line 55
    move v7, v3

    .line 56
    goto :goto_1

    .line 57
    :cond_4
    move v7, v8

    .line 58
    :goto_1
    const-wide/16 v9, 0x1

    .line 60
    if-eqz v5, :cond_7

    .line 62
    if-nez v7, :cond_6

    .line 64
    iget-boolean v3, p0, Lio/reactivex/internal/operators/flowable/m4$a;->e:Z

    .line 66
    if-eqz v3, :cond_6

    .line 68
    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    move-result-object v0

    .line 72
    iget-wide v3, p0, Lio/reactivex/internal/operators/flowable/m4$a;->m:J

    .line 74
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 77
    move-result-wide v5

    .line 78
    cmp-long v1, v3, v5

    .line 80
    if-eqz v1, :cond_5

    .line 82
    add-long/2addr v3, v9

    .line 83
    iput-wide v3, p0, Lio/reactivex/internal/operators/flowable/m4$a;->m:J

    .line 85
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 88
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 91
    goto :goto_2

    .line 92
    :cond_5
    new-instance v0, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 94
    const-string v1, "Could not emit final value due to lack of requests"

    .line 96
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 99
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 102
    goto :goto_2

    .line 103
    :cond_6
    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 106
    invoke-interface {v2}, Lorg/reactivestreams/v;->onComplete()V

    .line 109
    :goto_2
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->d:Lio/reactivex/j0$c;

    .line 111
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 114
    return-void

    .line 115
    :cond_7
    if-eqz v7, :cond_8

    .line 117
    iget-boolean v5, p0, Lio/reactivex/internal/operators/flowable/m4$a;->l:Z

    .line 119
    if-eqz v5, :cond_9

    .line 121
    iput-boolean v8, p0, Lio/reactivex/internal/operators/flowable/m4$a;->n:Z

    .line 123
    iput-boolean v8, p0, Lio/reactivex/internal/operators/flowable/m4$a;->l:Z

    .line 125
    goto :goto_3

    .line 126
    :cond_8
    iget-boolean v5, p0, Lio/reactivex/internal/operators/flowable/m4$a;->n:Z

    .line 128
    if-eqz v5, :cond_a

    .line 130
    iget-boolean v5, p0, Lio/reactivex/internal/operators/flowable/m4$a;->l:Z

    .line 132
    if-eqz v5, :cond_9

    .line 134
    goto :goto_5

    .line 135
    :cond_9
    :goto_3
    neg-int v4, v4

    .line 136
    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 139
    move-result v4

    .line 140
    if-nez v4, :cond_1

    .line 142
    :goto_4
    return-void

    .line 143
    :cond_a
    :goto_5
    invoke-virtual {v0, v6}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 146
    move-result-object v5

    .line 147
    iget-wide v6, p0, Lio/reactivex/internal/operators/flowable/m4$a;->m:J

    .line 149
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 152
    move-result-wide v11

    .line 153
    cmp-long v11, v6, v11

    .line 155
    if-eqz v11, :cond_b

    .line 157
    invoke-interface {v2, v5}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 160
    add-long/2addr v6, v9

    .line 161
    iput-wide v6, p0, Lio/reactivex/internal/operators/flowable/m4$a;->m:J

    .line 163
    iput-boolean v8, p0, Lio/reactivex/internal/operators/flowable/m4$a;->l:Z

    .line 165
    iput-boolean v3, p0, Lio/reactivex/internal/operators/flowable/m4$a;->n:Z

    .line 167
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/m4$a;->d:Lio/reactivex/j0$c;

    .line 169
    iget-wide v6, p0, Lio/reactivex/internal/operators/flowable/m4$a;->b:J

    .line 171
    iget-object v8, p0, Lio/reactivex/internal/operators/flowable/m4$a;->c:Ljava/util/concurrent/TimeUnit;

    .line 173
    invoke-virtual {v5, p0, v6, v7, v8}, Lio/reactivex/j0$c;->c(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Lio/reactivex/disposables/c;

    .line 176
    goto/16 :goto_0

    .line 178
    :cond_b
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->h:Lorg/reactivestreams/w;

    .line 180
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 183
    new-instance v0, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 185
    const-string v1, "Could not emit value due to lack of requests"

    .line 187
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 190
    invoke-interface {v2, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 193
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->d:Lio/reactivex/j0$c;

    .line 195
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 198
    return-void
.end method

.method public cancel()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->k:Z

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->h:Lorg/reactivestreams/w;

    .line 6
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->d:Lio/reactivex/j0$c;

    .line 11
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 14
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_0

    .line 20
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 22
    const/4 v1, 0x0

    .line 23
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 26
    :cond_0
    return-void
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->i:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/m4$a;->a()V

    .line 7
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/m4$a;->j:Ljava/lang/Throwable;

    .line 3
    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/m4$a;->i:Z

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/m4$a;->a()V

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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->f:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/m4$a;->a()V

    .line 9
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->h:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/m4$a;->h:Lorg/reactivestreams/w;

    .line 11
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->a:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {v0, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 16
    const-wide v0, 0x7fffffffffffffffL

    .line 21
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 24
    :cond_0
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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->g:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 12
    :cond_0
    return-void
.end method

.method public run()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/m4$a;->l:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/m4$a;->a()V

    .line 7
    return-void
.end method
