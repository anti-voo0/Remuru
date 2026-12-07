.class final Lio/reactivex/internal/operators/flowable/p1$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableGroupJoin.java"

# interfaces
.implements Lorg/reactivestreams/w;
.implements Lio/reactivex/internal/operators/flowable/p1$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/p1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T",
        "Left:Ljava/lang/Object;",
        "TRight:",
        "Ljava/lang/Object;",
        "T",
        "LeftEnd:Ljava/lang/Object;",
        "TRightEnd:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lorg/reactivestreams/w;",
        "Lio/reactivex/internal/operators/flowable/p1$b;"
    }
.end annotation


# static fields
.field private static final o:J = -0x54414b546f40e739L

.field static final p:Ljava/lang/Integer;

.field static final q:Ljava/lang/Integer;

.field static final r:Ljava/lang/Integer;

.field static final s:Ljava/lang/Integer;


# instance fields
.field final a:Lorg/reactivestreams/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-TR;>;"
        }
    .end annotation
.end field

.field final b:Ljava/util/concurrent/atomic/AtomicLong;

.field final c:Lio/reactivex/internal/queue/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/queue/c<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final d:Lio/reactivex/disposables/b;

.field final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Lio/reactivex/processors/h<",
            "TTRight;>;>;"
        }
    .end annotation
.end field

.field final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "TTRight;>;"
        }
    .end annotation
.end field

.field final g:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field

.field final h:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT",
            "Left;",
            "+",
            "Lorg/reactivestreams/u<",
            "TT",
            "LeftEnd;",
            ">;>;"
        }
    .end annotation
.end field

.field final i:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TTRight;+",
            "Lorg/reactivestreams/u<",
            "TTRightEnd;>;>;"
        }
    .end annotation
.end field

.field final j:Lqb/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/c<",
            "-TT",
            "Left;",
            "-",
            "Lio/reactivex/l<",
            "TTRight;>;+TR;>;"
        }
    .end annotation
.end field

.field final k:Ljava/util/concurrent/atomic/AtomicInteger;

.field l:I

.field m:I

.field volatile n:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    move-result-object v0

    .line 6
    sput-object v0, Lio/reactivex/internal/operators/flowable/p1$a;->p:Ljava/lang/Integer;

    .line 8
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lio/reactivex/internal/operators/flowable/p1$a;->q:Ljava/lang/Integer;

    .line 15
    const/4 v0, 0x3

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lio/reactivex/internal/operators/flowable/p1$a;->r:Ljava/lang/Integer;

    .line 22
    const/4 v0, 0x4

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lio/reactivex/internal/operators/flowable/p1$a;->s:Ljava/lang/Integer;

    .line 29
    return-void
.end method

.method constructor <init>(Lorg/reactivestreams/v;Lqb/o;Lqb/o;Lqb/c;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TR;>;",
            "Lqb/o<",
            "-TT",
            "Left;",
            "+",
            "Lorg/reactivestreams/u<",
            "TT",
            "LeftEnd;",
            ">;>;",
            "Lqb/o<",
            "-TTRight;+",
            "Lorg/reactivestreams/u<",
            "TTRightEnd;>;>;",
            "Lqb/c<",
            "-TT",
            "Left;",
            "-",
            "Lio/reactivex/l<",
            "TTRight;>;+TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->a:Lorg/reactivestreams/v;

    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 11
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 13
    new-instance p1, Lio/reactivex/disposables/b;

    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 20
    new-instance p1, Lio/reactivex/internal/queue/c;

    .line 22
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 25
    move-result v0

    .line 26
    invoke-direct {p1, v0}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 29
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->c:Lio/reactivex/internal/queue/c;

    .line 31
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 33
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 36
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->e:Ljava/util/Map;

    .line 38
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 40
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 43
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->f:Ljava/util/Map;

    .line 45
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 47
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 50
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/p1$a;->h:Lqb/o;

    .line 54
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/p1$a;->i:Lqb/o;

    .line 56
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/p1$a;->j:Lqb/c;

    .line 58
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 60
    const/4 p2, 0x2

    .line 61
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 64
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 66
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 14
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->g()V

    .line 17
    return-void

    .line 18
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 21
    return-void
.end method

.method public b(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->g()V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 16
    return-void
.end method

.method public c(ZLjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->c:Lio/reactivex/internal/queue/c;

    .line 4
    if-eqz p1, :cond_0

    .line 6
    sget-object p1, Lio/reactivex/internal/operators/flowable/p1$a;->p:Ljava/lang/Integer;

    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object p1, Lio/reactivex/internal/operators/flowable/p1$a;->q:Ljava/lang/Integer;

    .line 13
    :goto_0
    invoke-virtual {v0, p1, p2}, Lio/reactivex/internal/queue/c;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->g()V

    .line 20
    return-void

    .line 21
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public cancel()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->n:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->n:Z

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->f()V

    .line 12
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->c:Lio/reactivex/internal/queue/c;

    .line 20
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->clear()V

    .line 23
    :cond_1
    :goto_0
    return-void
.end method

.method public d(ZLio/reactivex/internal/operators/flowable/p1$c;)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->c:Lio/reactivex/internal/queue/c;

    .line 4
    if-eqz p1, :cond_0

    .line 6
    sget-object p1, Lio/reactivex/internal/operators/flowable/p1$a;->r:Ljava/lang/Integer;

    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object p1, Lio/reactivex/internal/operators/flowable/p1$a;->s:Ljava/lang/Integer;

    .line 13
    :goto_0
    invoke-virtual {v0, p1, p2}, Lio/reactivex/internal/queue/c;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->g()V

    .line 20
    return-void

    .line 21
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 22
    throw p1
.end method

.method public e(Lio/reactivex/internal/operators/flowable/p1$d;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 3
    invoke-virtual {v0, p1}, Lio/reactivex/disposables/b;->b(Lio/reactivex/disposables/c;)Z

    .line 6
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 11
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->g()V

    .line 14
    return-void
.end method

.method f()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 6
    return-void
.end method

.method g()V
    .locals 10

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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->c:Lio/reactivex/internal/queue/c;

    .line 11
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->a:Lorg/reactivestreams/v;

    .line 13
    const/4 v2, 0x1

    .line 14
    move v3, v2

    .line 15
    :cond_1
    :goto_0
    iget-boolean v4, p0, Lio/reactivex/internal/operators/flowable/p1$a;->n:Z

    .line 17
    if-eqz v4, :cond_2

    .line 19
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->clear()V

    .line 22
    return-void

    .line 23
    :cond_2
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 25
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 28
    move-result-object v4

    .line 29
    check-cast v4, Ljava/lang/Throwable;

    .line 31
    if-eqz v4, :cond_3

    .line 33
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->clear()V

    .line 36
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->f()V

    .line 39
    invoke-virtual {p0, v1}, Lio/reactivex/internal/operators/flowable/p1$a;->h(Lorg/reactivestreams/v;)V

    .line 42
    return-void

    .line 43
    :cond_3
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p1$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 45
    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 48
    move-result v4

    .line 49
    const/4 v5, 0x0

    .line 50
    if-nez v4, :cond_4

    .line 52
    move v4, v2

    .line 53
    goto :goto_1

    .line 54
    :cond_4
    move v4, v5

    .line 55
    :goto_1
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 58
    move-result-object v6

    .line 59
    check-cast v6, Ljava/lang/Integer;

    .line 61
    if-nez v6, :cond_5

    .line 63
    move v7, v2

    .line 64
    goto :goto_2

    .line 65
    :cond_5
    move v7, v5

    .line 66
    :goto_2
    if-eqz v4, :cond_7

    .line 68
    if-eqz v7, :cond_7

    .line 70
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->e:Ljava/util/Map;

    .line 72
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 75
    move-result-object v0

    .line 76
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 79
    move-result-object v0

    .line 80
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 83
    move-result v2

    .line 84
    if-eqz v2, :cond_6

    .line 86
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 89
    move-result-object v2

    .line 90
    check-cast v2, Lio/reactivex/processors/h;

    .line 92
    invoke-virtual {v2}, Lio/reactivex/processors/h;->onComplete()V

    .line 95
    goto :goto_3

    .line 96
    :cond_6
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->e:Ljava/util/Map;

    .line 98
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 101
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->f:Ljava/util/Map;

    .line 103
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 106
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 108
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 111
    invoke-interface {v1}, Lorg/reactivestreams/v;->onComplete()V

    .line 114
    return-void

    .line 115
    :cond_7
    if-eqz v7, :cond_8

    .line 117
    neg-int v3, v3

    .line 118
    invoke-virtual {p0, v3}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 121
    move-result v3

    .line 122
    if-nez v3, :cond_1

    .line 124
    :goto_4
    return-void

    .line 125
    :cond_8
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 128
    move-result-object v4

    .line 129
    sget-object v7, Lio/reactivex/internal/operators/flowable/p1$a;->p:Ljava/lang/Integer;

    .line 131
    if-ne v6, v7, :cond_b

    .line 133
    invoke-static {}, Lio/reactivex/processors/h;->j()Lio/reactivex/processors/h;

    .line 136
    move-result-object v5

    .line 137
    iget v6, p0, Lio/reactivex/internal/operators/flowable/p1$a;->l:I

    .line 139
    add-int/lit8 v7, v6, 0x1

    .line 141
    iput v7, p0, Lio/reactivex/internal/operators/flowable/p1$a;->l:I

    .line 143
    iget-object v7, p0, Lio/reactivex/internal/operators/flowable/p1$a;->e:Ljava/util/Map;

    .line 145
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 148
    move-result-object v8

    .line 149
    invoke-interface {v7, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    :try_start_0
    iget-object v7, p0, Lio/reactivex/internal/operators/flowable/p1$a;->h:Lqb/o;

    .line 154
    invoke-interface {v7, v4}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    move-result-object v7

    .line 158
    const-string v8, "The leftEnd returned a null Publisher"

    .line 160
    invoke-static {v7, v8}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 163
    check-cast v7, Lorg/reactivestreams/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 165
    new-instance v8, Lio/reactivex/internal/operators/flowable/p1$c;

    .line 167
    invoke-direct {v8, p0, v2, v6}, Lio/reactivex/internal/operators/flowable/p1$c;-><init>(Lio/reactivex/internal/operators/flowable/p1$b;ZI)V

    .line 170
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 172
    invoke-virtual {v6, v8}, Lio/reactivex/disposables/b;->c(Lio/reactivex/disposables/c;)Z

    .line 175
    invoke-interface {v7, v8}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 178
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/p1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 180
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 183
    move-result-object v6

    .line 184
    check-cast v6, Ljava/lang/Throwable;

    .line 186
    if-eqz v6, :cond_9

    .line 188
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->clear()V

    .line 191
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->f()V

    .line 194
    invoke-virtual {p0, v1}, Lio/reactivex/internal/operators/flowable/p1$a;->h(Lorg/reactivestreams/v;)V

    .line 197
    return-void

    .line 198
    :cond_9
    :try_start_1
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/p1$a;->j:Lqb/c;

    .line 200
    invoke-interface {v6, v4, v5}, Lqb/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    move-result-object v4

    .line 204
    const-string v6, "The resultSelector returned a null value"

    .line 206
    invoke-static {v4, v6}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 209
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/p1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 211
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 214
    move-result-wide v6

    .line 215
    const-wide/16 v8, 0x0

    .line 217
    cmp-long v6, v6, v8

    .line 219
    if-eqz v6, :cond_a

    .line 221
    invoke-interface {v1, v4}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 224
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 226
    const-wide/16 v6, 0x1

    .line 228
    invoke-static {v4, v6, v7}, Lio/reactivex/internal/util/d;->e(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 231
    iget-object v4, p0, Lio/reactivex/internal/operators/flowable/p1$a;->f:Ljava/util/Map;

    .line 233
    invoke-interface {v4}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 236
    move-result-object v4

    .line 237
    invoke-interface {v4}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 240
    move-result-object v4

    .line 241
    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 244
    move-result v6

    .line 245
    if-eqz v6, :cond_1

    .line 247
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 250
    move-result-object v6

    .line 251
    invoke-virtual {v5, v6}, Lio/reactivex/processors/h;->onNext(Ljava/lang/Object;)V

    .line 254
    goto :goto_5

    .line 255
    :cond_a
    new-instance v2, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 257
    const-string v3, "Could not emit value due to lack of requests"

    .line 259
    invoke-direct {v2, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 262
    invoke-virtual {p0, v2, v1, v0}, Lio/reactivex/internal/operators/flowable/p1$a;->i(Ljava/lang/Throwable;Lorg/reactivestreams/v;Lrb/o;)V

    .line 265
    return-void

    .line 266
    :catchall_0
    move-exception v2

    .line 267
    invoke-virtual {p0, v2, v1, v0}, Lio/reactivex/internal/operators/flowable/p1$a;->i(Ljava/lang/Throwable;Lorg/reactivestreams/v;Lrb/o;)V

    .line 270
    return-void

    .line 271
    :catchall_1
    move-exception v2

    .line 272
    invoke-virtual {p0, v2, v1, v0}, Lio/reactivex/internal/operators/flowable/p1$a;->i(Ljava/lang/Throwable;Lorg/reactivestreams/v;Lrb/o;)V

    .line 275
    return-void

    .line 276
    :cond_b
    sget-object v7, Lio/reactivex/internal/operators/flowable/p1$a;->q:Ljava/lang/Integer;

    .line 278
    if-ne v6, v7, :cond_d

    .line 280
    iget v6, p0, Lio/reactivex/internal/operators/flowable/p1$a;->m:I

    .line 282
    add-int/lit8 v7, v6, 0x1

    .line 284
    iput v7, p0, Lio/reactivex/internal/operators/flowable/p1$a;->m:I

    .line 286
    iget-object v7, p0, Lio/reactivex/internal/operators/flowable/p1$a;->f:Ljava/util/Map;

    .line 288
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 291
    move-result-object v8

    .line 292
    invoke-interface {v7, v8, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    :try_start_2
    iget-object v7, p0, Lio/reactivex/internal/operators/flowable/p1$a;->i:Lqb/o;

    .line 297
    invoke-interface {v7, v4}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 300
    move-result-object v7

    .line 301
    const-string v8, "The rightEnd returned a null Publisher"

    .line 303
    invoke-static {v7, v8}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 306
    check-cast v7, Lorg/reactivestreams/u;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 308
    new-instance v8, Lio/reactivex/internal/operators/flowable/p1$c;

    .line 310
    invoke-direct {v8, p0, v5, v6}, Lio/reactivex/internal/operators/flowable/p1$c;-><init>(Lio/reactivex/internal/operators/flowable/p1$b;ZI)V

    .line 313
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 315
    invoke-virtual {v5, v8}, Lio/reactivex/disposables/b;->c(Lio/reactivex/disposables/c;)Z

    .line 318
    invoke-interface {v7, v8}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 321
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/p1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 323
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 326
    move-result-object v5

    .line 327
    check-cast v5, Ljava/lang/Throwable;

    .line 329
    if-eqz v5, :cond_c

    .line 331
    invoke-virtual {v0}, Lio/reactivex/internal/queue/c;->clear()V

    .line 334
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->f()V

    .line 337
    invoke-virtual {p0, v1}, Lio/reactivex/internal/operators/flowable/p1$a;->h(Lorg/reactivestreams/v;)V

    .line 340
    return-void

    .line 341
    :cond_c
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/p1$a;->e:Ljava/util/Map;

    .line 343
    invoke-interface {v5}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 346
    move-result-object v5

    .line 347
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 350
    move-result-object v5

    .line 351
    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 354
    move-result v6

    .line 355
    if-eqz v6, :cond_1

    .line 357
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 360
    move-result-object v6

    .line 361
    check-cast v6, Lio/reactivex/processors/h;

    .line 363
    invoke-virtual {v6, v4}, Lio/reactivex/processors/h;->onNext(Ljava/lang/Object;)V

    .line 366
    goto :goto_6

    .line 367
    :catchall_2
    move-exception v2

    .line 368
    invoke-virtual {p0, v2, v1, v0}, Lio/reactivex/internal/operators/flowable/p1$a;->i(Ljava/lang/Throwable;Lorg/reactivestreams/v;Lrb/o;)V

    .line 371
    return-void

    .line 372
    :cond_d
    sget-object v5, Lio/reactivex/internal/operators/flowable/p1$a;->r:Ljava/lang/Integer;

    .line 374
    if-ne v6, v5, :cond_e

    .line 376
    check-cast v4, Lio/reactivex/internal/operators/flowable/p1$c;

    .line 378
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/p1$a;->e:Ljava/util/Map;

    .line 380
    iget v6, v4, Lio/reactivex/internal/operators/flowable/p1$c;->c:I

    .line 382
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 385
    move-result-object v6

    .line 386
    invoke-interface {v5, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 389
    move-result-object v5

    .line 390
    check-cast v5, Lio/reactivex/processors/h;

    .line 392
    iget-object v6, p0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 394
    invoke-virtual {v6, v4}, Lio/reactivex/disposables/b;->a(Lio/reactivex/disposables/c;)Z

    .line 397
    if-eqz v5, :cond_1

    .line 399
    invoke-virtual {v5}, Lio/reactivex/processors/h;->onComplete()V

    .line 402
    goto/16 :goto_0

    .line 404
    :cond_e
    sget-object v5, Lio/reactivex/internal/operators/flowable/p1$a;->s:Ljava/lang/Integer;

    .line 406
    if-ne v6, v5, :cond_1

    .line 408
    check-cast v4, Lio/reactivex/internal/operators/flowable/p1$c;

    .line 410
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/p1$a;->f:Ljava/util/Map;

    .line 412
    iget v6, v4, Lio/reactivex/internal/operators/flowable/p1$c;->c:I

    .line 414
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 417
    move-result-object v6

    .line 418
    invoke-interface {v5, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 421
    iget-object v5, p0, Lio/reactivex/internal/operators/flowable/p1$a;->d:Lio/reactivex/disposables/b;

    .line 423
    invoke-virtual {v5, v4}, Lio/reactivex/disposables/b;->a(Lio/reactivex/disposables/c;)Z

    .line 426
    goto/16 :goto_0
.end method

.method h(Lorg/reactivestreams/v;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->e:Ljava/util/Map;

    .line 9
    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 12
    move-result-object v1

    .line 13
    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object v1

    .line 17
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v2

    .line 21
    if-eqz v2, :cond_0

    .line 23
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v2

    .line 27
    check-cast v2, Lio/reactivex/processors/h;

    .line 29
    invoke-virtual {v2, v0}, Lio/reactivex/processors/h;->onError(Ljava/lang/Throwable;)V

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->e:Ljava/util/Map;

    .line 35
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 38
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/p1$a;->f:Ljava/util/Map;

    .line 40
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 43
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 46
    return-void
.end method

.method i(Ljava/lang/Throwable;Lorg/reactivestreams/v;Lrb/o;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Throwable;",
            "Lorg/reactivestreams/v<",
            "*>;",
            "Lrb/o<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    invoke-interface {p3}, Lrb/o;->clear()V

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/p1$a;->f()V

    .line 15
    invoke-virtual {p0, p2}, Lio/reactivex/internal/operators/flowable/p1$a;->h(Lorg/reactivestreams/v;)V

    .line 18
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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/p1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 12
    :cond_0
    return-void
.end method
