.class final Lio/reactivex/internal/operators/flowable/x$c;
.super Lio/reactivex/internal/operators/flowable/x$b;
.source "FlowableConcatMap.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/internal/operators/flowable/x$b<",
        "TT;TR;>;"
    }
.end annotation


# static fields
.field private static final p:J = -0x28e181349daae86aL


# instance fields
.field final n:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TR;>;"
        }
    .end annotation
.end field

.field final o:Z


# direct methods
.method constructor <init>(Lorg/reactivestreams/v;Lqb/o;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;",
            "Lqb/o<",
            "-TT;+",
            "Lorg/reactivestreams/u<",
            "+TR;>;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2, p3}, Lio/reactivex/internal/operators/flowable/x$b;-><init>(Lqb/o;I)V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 6
    iput-boolean p4, p0, Lio/reactivex/internal/operators/flowable/x$c;->o:Z

    .line 8
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-boolean p1, p0, Lio/reactivex/internal/operators/flowable/x$c;->o:Z

    .line 14
    if-nez p1, :cond_0

    .line 16
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/x$b;->e:Lorg/reactivestreams/w;

    .line 18
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 21
    const/4 p1, 0x1

    .line 22
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/x$b;->h:Z

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/x$b;->k:Z

    .line 27
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/x$c;->d()V

    .line 30
    return-void

    .line 31
    :cond_1
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 34
    return-void
.end method

.method public c(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TR;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 3
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->i:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->i:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->a:Lio/reactivex/internal/operators/flowable/x$e;

    .line 10
    invoke-virtual {v0}, Lio/reactivex/internal/subscriptions/i;->cancel()V

    .line 13
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->e:Lorg/reactivestreams/w;

    .line 15
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 18
    :cond_0
    return-void
.end method

.method d()V
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_d

    .line 7
    :cond_0
    :goto_0
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->i:Z

    .line 9
    if-eqz v0, :cond_1

    .line 11
    goto/16 :goto_5

    .line 13
    :cond_1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->k:Z

    .line 15
    if-nez v0, :cond_c

    .line 17
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->h:Z

    .line 19
    if-eqz v0, :cond_2

    .line 21
    iget-boolean v1, p0, Lio/reactivex/internal/operators/flowable/x$c;->o:Z

    .line 23
    if-nez v1, :cond_2

    .line 25
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 27
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 30
    move-result-object v1

    .line 31
    check-cast v1, Ljava/lang/Throwable;

    .line 33
    if-eqz v1, :cond_2

    .line 35
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 37
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 39
    invoke-static {v1, v1, v0}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 42
    return-void

    .line 43
    :cond_2
    :try_start_0
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->g:Lrb/o;

    .line 45
    invoke-interface {v1}, Lrb/o;->poll()Ljava/lang/Object;

    .line 48
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 49
    const/4 v2, 0x0

    .line 50
    const/4 v3, 0x1

    .line 51
    if-nez v1, :cond_3

    .line 53
    move v4, v3

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    move v4, v2

    .line 56
    :goto_1
    if-eqz v0, :cond_5

    .line 58
    if-eqz v4, :cond_5

    .line 60
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 62
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 68
    move-result-object v0

    .line 69
    if-eqz v0, :cond_4

    .line 71
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 73
    invoke-interface {v1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 76
    goto/16 :goto_5

    .line 78
    :cond_4
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 80
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V

    .line 83
    goto/16 :goto_5

    .line 85
    :cond_5
    if-nez v4, :cond_c

    .line 87
    :try_start_1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->b:Lqb/o;

    .line 89
    invoke-interface {v0, v1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 92
    move-result-object v0

    .line 93
    const-string v1, "The mapper returned a null Publisher"

    .line 95
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 98
    check-cast v0, Lorg/reactivestreams/u;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 100
    iget v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->l:I

    .line 102
    if-eq v1, v3, :cond_7

    .line 104
    iget v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->f:I

    .line 106
    add-int/2addr v1, v3

    .line 107
    iget v4, p0, Lio/reactivex/internal/operators/flowable/x$b;->d:I

    .line 109
    if-ne v1, v4, :cond_6

    .line 111
    iput v2, p0, Lio/reactivex/internal/operators/flowable/x$b;->f:I

    .line 113
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/x$b;->e:Lorg/reactivestreams/w;

    .line 115
    int-to-long v4, v1

    .line 116
    invoke-interface {v2, v4, v5}, Lorg/reactivestreams/w;->request(J)V

    .line 119
    goto :goto_2

    .line 120
    :cond_6
    iput v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->f:I

    .line 122
    :cond_7
    :goto_2
    instance-of v1, v0, Ljava/util/concurrent/Callable;

    .line 124
    if-eqz v1, :cond_b

    .line 126
    check-cast v0, Ljava/util/concurrent/Callable;

    .line 128
    :try_start_2
    invoke-interface {v0}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 131
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 132
    goto :goto_3

    .line 133
    :catchall_0
    move-exception v0

    .line 134
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 137
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 139
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 142
    invoke-static {v1, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 145
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/x$c;->o:Z

    .line 147
    if-nez v0, :cond_8

    .line 149
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->e:Lorg/reactivestreams/w;

    .line 151
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 154
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 156
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 158
    invoke-static {v1, v1, v0}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 161
    return-void

    .line 162
    :cond_8
    const/4 v0, 0x0

    .line 163
    :goto_3
    if-nez v0, :cond_9

    .line 165
    goto/16 :goto_0

    .line 167
    :cond_9
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->a:Lio/reactivex/internal/operators/flowable/x$e;

    .line 169
    invoke-virtual {v1}, Lio/reactivex/internal/subscriptions/i;->f()Z

    .line 172
    move-result v1

    .line 173
    if-eqz v1, :cond_a

    .line 175
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 177
    invoke-interface {v1, v0}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 180
    goto/16 :goto_0

    .line 182
    :cond_a
    iput-boolean v3, p0, Lio/reactivex/internal/operators/flowable/x$b;->k:Z

    .line 184
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->a:Lio/reactivex/internal/operators/flowable/x$e;

    .line 186
    new-instance v2, Lio/reactivex/internal/operators/flowable/x$g;

    .line 188
    iget-object v3, p0, Lio/reactivex/internal/operators/flowable/x$b;->a:Lio/reactivex/internal/operators/flowable/x$e;

    .line 190
    invoke-direct {v2, v0, v3}, Lio/reactivex/internal/operators/flowable/x$g;-><init>(Ljava/lang/Object;Lorg/reactivestreams/v;)V

    .line 193
    invoke-virtual {v1, v2}, Lio/reactivex/internal/subscriptions/i;->h(Lorg/reactivestreams/w;)V

    .line 196
    goto :goto_4

    .line 197
    :cond_b
    iput-boolean v3, p0, Lio/reactivex/internal/operators/flowable/x$b;->k:Z

    .line 199
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->a:Lio/reactivex/internal/operators/flowable/x$e;

    .line 201
    invoke-interface {v0, v1}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 204
    goto :goto_4

    .line 205
    :catchall_1
    move-exception v0

    .line 206
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 209
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->e:Lorg/reactivestreams/w;

    .line 211
    invoke-interface {v1}, Lorg/reactivestreams/w;->cancel()V

    .line 214
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 216
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 219
    invoke-static {v1, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 222
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 224
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 226
    invoke-static {v1, v1, v0}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 229
    return-void

    .line 230
    :catchall_2
    move-exception v0

    .line 231
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 234
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->e:Lorg/reactivestreams/w;

    .line 236
    invoke-interface {v1}, Lorg/reactivestreams/w;->cancel()V

    .line 239
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 241
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 244
    invoke-static {v1, v0}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 247
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 249
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

    .line 251
    invoke-static {v1, v1, v0}, Lio/reactivex/internal/operators/flowable/n;->a(Lio/reactivex/internal/util/c;Lio/reactivex/internal/util/c;Lorg/reactivestreams/v;)V

    .line 254
    return-void

    .line 255
    :cond_c
    :goto_4
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 258
    move-result v0

    .line 259
    if-nez v0, :cond_0

    .line 261
    :cond_d
    :goto_5
    return-void
.end method

.method e()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$c;->n:Lorg/reactivestreams/v;

    .line 3
    invoke-interface {v0, p0}, Lorg/reactivestreams/v;->onSubscribe(Lorg/reactivestreams/w;)V

    .line 6
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->j:Lio/reactivex/internal/util/c;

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
    iput-boolean p1, p0, Lio/reactivex/internal/operators/flowable/x$b;->h:Z

    .line 15
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/x$c;->d()V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 22
    return-void
.end method

.method public request(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/x$b;->a:Lio/reactivex/internal/operators/flowable/x$e;

    .line 3
    invoke-virtual {v0, p1, p2}, Lio/reactivex/internal/subscriptions/i;->request(J)V

    .line 6
    return-void
.end method
