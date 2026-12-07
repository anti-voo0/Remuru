.class final Lio/reactivex/internal/operators/mixed/d$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableConcatMapMaybe.java"

# interfaces
.implements Lio/reactivex/q;
.implements Lorg/reactivestreams/w;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/mixed/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/mixed/d$a$a;
    }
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
        "Lorg/reactivestreams/w;"
    }
.end annotation


# static fields
.field private static final p:J = -0x7ed83da4674d8da5L

.field static final q:I = 0x0

.field static final r:I = 0x1

.field static final s:I = 0x2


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
            "Lio/reactivex/y<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final c:I

.field final d:Ljava/util/concurrent/atomic/AtomicLong;

.field final e:Lio/reactivex/internal/util/c;

.field final f:Lio/reactivex/internal/operators/mixed/d$a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/mixed/d$a$a<",
            "TR;>;"
        }
    .end annotation
.end field

.field final g:Lrb/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/n<",
            "TT;>;"
        }
    .end annotation
.end field

.field final h:Lio/reactivex/internal/util/j;

.field i:Lorg/reactivestreams/w;

.field volatile j:Z

.field volatile k:Z

.field l:J

.field m:I

.field n:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TR;"
        }
    .end annotation
.end field

.field volatile o:I


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Lqb/o;ILio/reactivex/internal/util/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/y<",
            "+TR;>;>;I",
            "Lio/reactivex/internal/util/j;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->a:Lorg/reactivestreams/v;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/mixed/d$a;->b:Lqb/o;

    .line 8
    iput p3, p0, Lio/reactivex/internal/operators/mixed/d$a;->c:I

    .line 10
    iput-object p4, p0, Lio/reactivex/internal/operators/mixed/d$a;->h:Lio/reactivex/internal/util/j;

    .line 12
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 14
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 17
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 21
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 24
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->e:Lio/reactivex/internal/util/c;

    .line 26
    new-instance p1, Lio/reactivex/internal/operators/mixed/d$a$a;

    .line 28
    invoke-direct {p1, p0}, Lio/reactivex/internal/operators/mixed/d$a$a;-><init>(Lio/reactivex/internal/operators/mixed/d$a;)V

    .line 31
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->f:Lio/reactivex/internal/operators/mixed/d$a$a;

    .line 33
    new-instance p1, Lio/reactivex/internal/queue/b;

    .line 35
    invoke-direct {p1, p3}, Lio/reactivex/internal/queue/b;-><init>(I)V

    .line 38
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->g:Lrb/n;

    .line 40
    return-void
.end method


# virtual methods
.method a()V
    .locals 15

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
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->a:Lorg/reactivestreams/v;

    .line 11
    iget-object v1, p0, Lio/reactivex/internal/operators/mixed/d$a;->h:Lio/reactivex/internal/util/j;

    .line 13
    iget-object v2, p0, Lio/reactivex/internal/operators/mixed/d$a;->g:Lrb/n;

    .line 15
    iget-object v3, p0, Lio/reactivex/internal/operators/mixed/d$a;->e:Lio/reactivex/internal/util/c;

    .line 17
    iget-object v4, p0, Lio/reactivex/internal/operators/mixed/d$a;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 19
    iget v5, p0, Lio/reactivex/internal/operators/mixed/d$a;->c:I

    .line 21
    shr-int/lit8 v6, v5, 0x1

    .line 23
    sub-int/2addr v5, v6

    .line 24
    const/4 v6, 0x1

    .line 25
    move v7, v6

    .line 26
    :cond_1
    :goto_0
    iget-boolean v8, p0, Lio/reactivex/internal/operators/mixed/d$a;->k:Z

    .line 28
    const/4 v9, 0x0

    .line 29
    if-eqz v8, :cond_2

    .line 31
    invoke-interface {v2}, Lrb/o;->clear()V

    .line 34
    iput-object v9, p0, Lio/reactivex/internal/operators/mixed/d$a;->n:Ljava/lang/Object;

    .line 36
    goto/16 :goto_3

    .line 38
    :cond_2
    iget v8, p0, Lio/reactivex/internal/operators/mixed/d$a;->o:I

    .line 40
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 43
    move-result-object v10

    .line 44
    if-eqz v10, :cond_4

    .line 46
    sget-object v10, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 48
    if-eq v1, v10, :cond_3

    .line 50
    sget-object v10, Lio/reactivex/internal/util/j;->BOUNDARY:Lio/reactivex/internal/util/j;

    .line 52
    if-ne v1, v10, :cond_4

    .line 54
    if-nez v8, :cond_4

    .line 56
    :cond_3
    invoke-interface {v2}, Lrb/o;->clear()V

    .line 59
    iput-object v9, p0, Lio/reactivex/internal/operators/mixed/d$a;->n:Ljava/lang/Object;

    .line 61
    invoke-static {v3}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 64
    move-result-object v1

    .line 65
    invoke-interface {v0, v1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 68
    return-void

    .line 69
    :cond_4
    const/4 v10, 0x0

    .line 70
    if-nez v8, :cond_a

    .line 72
    iget-boolean v8, p0, Lio/reactivex/internal/operators/mixed/d$a;->j:Z

    .line 74
    invoke-interface {v2}, Lrb/n;->poll()Ljava/lang/Object;

    .line 77
    move-result-object v9

    .line 78
    if-nez v9, :cond_5

    .line 80
    move v11, v6

    .line 81
    goto :goto_1

    .line 82
    :cond_5
    move v11, v10

    .line 83
    :goto_1
    if-eqz v8, :cond_7

    .line 85
    if-eqz v11, :cond_7

    .line 87
    invoke-static {v3}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 90
    move-result-object v1

    .line 91
    if-nez v1, :cond_6

    .line 93
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V

    .line 96
    return-void

    .line 97
    :cond_6
    invoke-interface {v0, v1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 100
    return-void

    .line 101
    :cond_7
    if-eqz v11, :cond_8

    .line 103
    goto :goto_3

    .line 104
    :cond_8
    iget v8, p0, Lio/reactivex/internal/operators/mixed/d$a;->m:I

    .line 106
    add-int/2addr v8, v6

    .line 107
    if-ne v8, v5, :cond_9

    .line 109
    iput v10, p0, Lio/reactivex/internal/operators/mixed/d$a;->m:I

    .line 111
    iget-object v8, p0, Lio/reactivex/internal/operators/mixed/d$a;->i:Lorg/reactivestreams/w;

    .line 113
    int-to-long v10, v5

    .line 114
    invoke-interface {v8, v10, v11}, Lorg/reactivestreams/w;->request(J)V

    .line 117
    goto :goto_2

    .line 118
    :cond_9
    iput v8, p0, Lio/reactivex/internal/operators/mixed/d$a;->m:I

    .line 120
    :goto_2
    :try_start_0
    iget-object v8, p0, Lio/reactivex/internal/operators/mixed/d$a;->b:Lqb/o;

    .line 122
    invoke-interface {v8, v9}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 125
    move-result-object v8

    .line 126
    const-string v9, "The mapper returned a null MaybeSource"

    .line 128
    invoke-static {v8, v9}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 131
    check-cast v8, Lio/reactivex/y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 133
    iput v6, p0, Lio/reactivex/internal/operators/mixed/d$a;->o:I

    .line 135
    iget-object v9, p0, Lio/reactivex/internal/operators/mixed/d$a;->f:Lio/reactivex/internal/operators/mixed/d$a$a;

    .line 137
    invoke-interface {v8, v9}, Lio/reactivex/y;->subscribe(Lio/reactivex/v;)V

    .line 140
    goto :goto_3

    .line 141
    :catchall_0
    move-exception v1

    .line 142
    invoke-static {v1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 145
    iget-object v4, p0, Lio/reactivex/internal/operators/mixed/d$a;->i:Lorg/reactivestreams/w;

    .line 147
    invoke-interface {v4}, Lorg/reactivestreams/w;->cancel()V

    .line 150
    invoke-interface {v2}, Lrb/o;->clear()V

    .line 153
    invoke-static {v3, v1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 156
    invoke-static {v3}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 159
    move-result-object v1

    .line 160
    invoke-interface {v0, v1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 163
    return-void

    .line 164
    :cond_a
    const/4 v11, 0x2

    .line 165
    if-ne v8, v11, :cond_b

    .line 167
    iget-wide v11, p0, Lio/reactivex/internal/operators/mixed/d$a;->l:J

    .line 169
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 172
    move-result-wide v13

    .line 173
    cmp-long v8, v11, v13

    .line 175
    if-eqz v8, :cond_b

    .line 177
    iget-object v8, p0, Lio/reactivex/internal/operators/mixed/d$a;->n:Ljava/lang/Object;

    .line 179
    iput-object v9, p0, Lio/reactivex/internal/operators/mixed/d$a;->n:Ljava/lang/Object;

    .line 181
    invoke-interface {v0, v8}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 184
    const-wide/16 v8, 0x1

    .line 186
    add-long/2addr v11, v8

    .line 187
    iput-wide v11, p0, Lio/reactivex/internal/operators/mixed/d$a;->l:J

    .line 189
    iput v10, p0, Lio/reactivex/internal/operators/mixed/d$a;->o:I

    .line 191
    goto/16 :goto_0

    .line 193
    :cond_b
    :goto_3
    neg-int v7, v7

    .line 194
    invoke-virtual {p0, v7}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 197
    move-result v7

    .line 198
    if-nez v7, :cond_1

    .line 200
    :goto_4
    return-void
.end method

.method b()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->o:I

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/d$a;->a()V

    .line 7
    return-void
.end method

.method c(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->e:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->h:Lio/reactivex/internal/util/j;

    .line 14
    sget-object v0, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 16
    if-eq p1, v0, :cond_0

    .line 18
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->i:Lorg/reactivestreams/w;

    .line 20
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    iput p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->o:I

    .line 26
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/d$a;->a()V

    .line 29
    return-void

    .line 30
    :cond_1
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 33
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->k:Z

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->i:Lorg/reactivestreams/w;

    .line 6
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->f:Lio/reactivex/internal/operators/mixed/d$a$a;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {v0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 17
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->g:Lrb/n;

    .line 25
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 28
    const/4 v0, 0x0

    .line 29
    iput-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->n:Ljava/lang/Object;

    .line 31
    :cond_0
    return-void
.end method

.method d(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->n:Ljava/lang/Object;

    .line 3
    const/4 p1, 0x2

    .line 4
    iput p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->o:I

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/d$a;->a()V

    .line 9
    return-void
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->j:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/d$a;->a()V

    .line 7
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->e:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->h:Lio/reactivex/internal/util/j;

    .line 14
    sget-object v0, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 16
    if-ne p1, v0, :cond_0

    .line 18
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->f:Lio/reactivex/internal/operators/mixed/d$a$a;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {p1}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 26
    :cond_0
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->j:Z

    .line 29
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/d$a;->a()V

    .line 32
    return-void

    .line 33
    :cond_1
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 36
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
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->g:Lrb/n;

    .line 3
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    if-nez p1, :cond_0

    .line 9
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->i:Lorg/reactivestreams/w;

    .line 11
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 14
    new-instance p1, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 16
    const-string v0, "queue full?!"

    .line 18
    invoke-direct {p1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 21
    invoke-virtual {p0, p1}, Lio/reactivex/internal/operators/mixed/d$a;->onError(Ljava/lang/Throwable;)V

    .line 24
    return-void

    .line 25
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/d$a;->a()V

    .line 28
    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->i:Lorg/reactivestreams/w;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/subscriptions/j;->k(Lorg/reactivestreams/w;Lorg/reactivestreams/w;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/d$a;->i:Lorg/reactivestreams/w;

    .line 11
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->a:Lorg/reactivestreams/v;

    .line 13
    invoke-interface {v0, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 16
    iget v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->c:I

    .line 18
    int-to-long v0, v0

    .line 19
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 22
    :cond_0
    return-void
.end method

.method public request(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/d$a;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/d$a;->a()V

    .line 9
    return-void
.end method
