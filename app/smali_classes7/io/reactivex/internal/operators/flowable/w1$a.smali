.class final Lio/reactivex/internal/operators/flowable/w1$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "FlowableJoin.java"

# interfaces
.implements Lorg/reactivestreams/w;
.implements Lio/reactivex/internal/operators/flowable/p1$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/w1;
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
            "TT",
            "Left;",
            ">;"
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
            "-TTRight;+TR;>;"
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
    sput-object v0, Lio/reactivex/internal/operators/flowable/w1$a;->p:Ljava/lang/Integer;

    .line 8
    const/4 v0, 0x2

    .line 9
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object v0

    .line 13
    sput-object v0, Lio/reactivex/internal/operators/flowable/w1$a;->q:Ljava/lang/Integer;

    .line 15
    const/4 v0, 0x3

    .line 16
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 19
    move-result-object v0

    .line 20
    sput-object v0, Lio/reactivex/internal/operators/flowable/w1$a;->r:Ljava/lang/Integer;

    .line 22
    const/4 v0, 0x4

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object v0

    .line 27
    sput-object v0, Lio/reactivex/internal/operators/flowable/w1$a;->s:Ljava/lang/Integer;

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
            "-TTRight;+TR;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->a:Lorg/reactivestreams/v;

    .line 6
    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    .line 11
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 13
    new-instance p1, Lio/reactivex/disposables/b;

    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->d:Lio/reactivex/disposables/b;

    .line 20
    new-instance p1, Lio/reactivex/internal/queue/c;

    .line 22
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    .line 25
    move-result v0

    .line 26
    invoke-direct {p1, v0}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 29
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->c:Lio/reactivex/internal/queue/c;

    .line 31
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 33
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 36
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->e:Ljava/util/Map;

    .line 38
    new-instance p1, Ljava/util/LinkedHashMap;

    .line 40
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    .line 43
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->f:Ljava/util/Map;

    .line 45
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 47
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 50
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 52
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/w1$a;->h:Lqb/o;

    .line 54
    iput-object p3, p0, Lio/reactivex/internal/operators/flowable/w1$a;->i:Lqb/o;

    .line 56
    iput-object p4, p0, Lio/reactivex/internal/operators/flowable/w1$a;->j:Lqb/c;

    .line 58
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 60
    const/4 p2, 0x2

    .line 61
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 64
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 66
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 11
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 14
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/w1$a;->g()V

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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/w1$a;->g()V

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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->c:Lio/reactivex/internal/queue/c;

    .line 4
    if-eqz p1, :cond_0

    .line 6
    sget-object p1, Lio/reactivex/internal/operators/flowable/w1$a;->p:Ljava/lang/Integer;

    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object p1, Lio/reactivex/internal/operators/flowable/w1$a;->q:Ljava/lang/Integer;

    .line 13
    :goto_0
    invoke-virtual {v0, p1, p2}, Lio/reactivex/internal/queue/c;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/w1$a;->g()V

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
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->n:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->n:Z

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/w1$a;->f()V

    .line 12
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_1

    .line 18
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->c:Lio/reactivex/internal/queue/c;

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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->c:Lio/reactivex/internal/queue/c;

    .line 4
    if-eqz p1, :cond_0

    .line 6
    sget-object p1, Lio/reactivex/internal/operators/flowable/w1$a;->r:Ljava/lang/Integer;

    .line 8
    goto :goto_0

    .line 9
    :catchall_0
    move-exception p1

    .line 10
    goto :goto_1

    .line 11
    :cond_0
    sget-object p1, Lio/reactivex/internal/operators/flowable/w1$a;->s:Ljava/lang/Integer;

    .line 13
    :goto_0
    invoke-virtual {v0, p1, p2}, Lio/reactivex/internal/queue/c;->f(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/w1$a;->g()V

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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->d:Lio/reactivex/disposables/b;

    .line 3
    invoke-virtual {v0, p1}, Lio/reactivex/disposables/b;->b(Lio/reactivex/disposables/c;)Z

    .line 6
    iget-object p1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 8
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 11
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/w1$a;->g()V

    .line 14
    return-void
.end method

.method f()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->d:Lio/reactivex/disposables/b;

    .line 3
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 6
    return-void
.end method

.method g()V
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
    goto :goto_3

    .line 10
    :cond_0
    iget-object v2, v1, Lio/reactivex/internal/operators/flowable/w1$a;->c:Lio/reactivex/internal/queue/c;

    .line 12
    iget-object v3, v1, Lio/reactivex/internal/operators/flowable/w1$a;->a:Lorg/reactivestreams/v;

    .line 14
    const/4 v0, 0x1

    .line 15
    move v4, v0

    .line 16
    :cond_1
    :goto_0
    iget-boolean v5, v1, Lio/reactivex/internal/operators/flowable/w1$a;->n:Z

    .line 18
    if-eqz v5, :cond_2

    .line 20
    invoke-virtual {v2}, Lio/reactivex/internal/queue/c;->clear()V

    .line 23
    return-void

    .line 24
    :cond_2
    iget-object v5, v1, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 29
    move-result-object v5

    .line 30
    check-cast v5, Ljava/lang/Throwable;

    .line 32
    if-eqz v5, :cond_3

    .line 34
    invoke-virtual {v2}, Lio/reactivex/internal/queue/c;->clear()V

    .line 37
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/w1$a;->f()V

    .line 40
    invoke-virtual {v1, v3}, Lio/reactivex/internal/operators/flowable/w1$a;->h(Lorg/reactivestreams/v;)V

    .line 43
    return-void

    .line 44
    :cond_3
    iget-object v5, v1, Lio/reactivex/internal/operators/flowable/w1$a;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 46
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 49
    move-result v5

    .line 50
    const/4 v6, 0x0

    .line 51
    if-nez v5, :cond_4

    .line 53
    move v5, v0

    .line 54
    goto :goto_1

    .line 55
    :cond_4
    move v5, v6

    .line 56
    :goto_1
    invoke-virtual {v2}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 59
    move-result-object v7

    .line 60
    check-cast v7, Ljava/lang/Integer;

    .line 62
    if-nez v7, :cond_5

    .line 64
    move v8, v0

    .line 65
    goto :goto_2

    .line 66
    :cond_5
    move v8, v6

    .line 67
    :goto_2
    if-eqz v5, :cond_6

    .line 69
    if-eqz v8, :cond_6

    .line 71
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->e:Ljava/util/Map;

    .line 73
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 76
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->f:Ljava/util/Map;

    .line 78
    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 81
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->d:Lio/reactivex/disposables/b;

    .line 83
    invoke-virtual {v0}, Lio/reactivex/disposables/b;->dispose()V

    .line 86
    invoke-interface {v3}, Lorg/reactivestreams/v;->onComplete()V

    .line 89
    return-void

    .line 90
    :cond_6
    if-eqz v8, :cond_7

    .line 92
    neg-int v4, v4

    .line 93
    invoke-virtual {v1, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 96
    move-result v4

    .line 97
    if-nez v4, :cond_1

    .line 99
    :goto_3
    return-void

    .line 100
    :cond_7
    invoke-virtual {v2}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 103
    move-result-object v5

    .line 104
    sget-object v8, Lio/reactivex/internal/operators/flowable/w1$a;->p:Ljava/lang/Integer;

    .line 106
    const-string v9, "Could not emit value due to lack of requests"

    .line 108
    const-string v12, "The resultSelector returned a null value"

    .line 110
    if-ne v7, v8, :cond_b

    .line 112
    iget v6, v1, Lio/reactivex/internal/operators/flowable/w1$a;->l:I

    .line 114
    add-int/lit8 v7, v6, 0x1

    .line 116
    iput v7, v1, Lio/reactivex/internal/operators/flowable/w1$a;->l:I

    .line 118
    iget-object v7, v1, Lio/reactivex/internal/operators/flowable/w1$a;->e:Ljava/util/Map;

    .line 120
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 123
    move-result-object v8

    .line 124
    invoke-interface {v7, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 127
    :try_start_0
    iget-object v7, v1, Lio/reactivex/internal/operators/flowable/w1$a;->h:Lqb/o;

    .line 129
    invoke-interface {v7, v5}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 132
    move-result-object v7

    .line 133
    const-string v8, "The leftEnd returned a null Publisher"

    .line 135
    invoke-static {v7, v8}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 138
    check-cast v7, Lorg/reactivestreams/u;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 140
    new-instance v8, Lio/reactivex/internal/operators/flowable/p1$c;

    .line 142
    invoke-direct {v8, v1, v0, v6}, Lio/reactivex/internal/operators/flowable/p1$c;-><init>(Lio/reactivex/internal/operators/flowable/p1$b;ZI)V

    .line 145
    iget-object v6, v1, Lio/reactivex/internal/operators/flowable/w1$a;->d:Lio/reactivex/disposables/b;

    .line 147
    invoke-virtual {v6, v8}, Lio/reactivex/disposables/b;->c(Lio/reactivex/disposables/c;)Z

    .line 150
    invoke-interface {v7, v8}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 153
    iget-object v6, v1, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 155
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 158
    move-result-object v6

    .line 159
    check-cast v6, Ljava/lang/Throwable;

    .line 161
    if-eqz v6, :cond_8

    .line 163
    invoke-virtual {v2}, Lio/reactivex/internal/queue/c;->clear()V

    .line 166
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/w1$a;->f()V

    .line 169
    invoke-virtual {v1, v3}, Lio/reactivex/internal/operators/flowable/w1$a;->h(Lorg/reactivestreams/v;)V

    .line 172
    return-void

    .line 173
    :cond_8
    iget-object v6, v1, Lio/reactivex/internal/operators/flowable/w1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 175
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 178
    move-result-wide v6

    .line 179
    iget-object v8, v1, Lio/reactivex/internal/operators/flowable/w1$a;->f:Ljava/util/Map;

    .line 181
    invoke-interface {v8}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 184
    move-result-object v8

    .line 185
    invoke-interface {v8}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 188
    move-result-object v8

    .line 189
    const-wide/16 v10, 0x0

    .line 191
    const-wide/16 v14, 0x1

    .line 193
    :goto_4
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    .line 196
    move-result v16

    .line 197
    if-eqz v16, :cond_a

    .line 199
    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 202
    move-result-object v0

    .line 203
    const-wide/16 v17, 0x0

    .line 205
    :try_start_1
    iget-object v13, v1, Lio/reactivex/internal/operators/flowable/w1$a;->j:Lqb/c;

    .line 207
    invoke-interface {v13, v5, v0}, Lqb/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    move-result-object v0

    .line 211
    invoke-static {v0, v12}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 214
    cmp-long v13, v10, v6

    .line 216
    if-eqz v13, :cond_9

    .line 218
    invoke-interface {v3, v0}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 221
    add-long/2addr v10, v14

    .line 222
    const/4 v0, 0x1

    .line 223
    goto :goto_4

    .line 224
    :cond_9
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 226
    new-instance v4, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 228
    invoke-direct {v4, v9}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 231
    invoke-static {v0, v4}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 234
    invoke-virtual {v2}, Lio/reactivex/internal/queue/c;->clear()V

    .line 237
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/w1$a;->f()V

    .line 240
    invoke-virtual {v1, v3}, Lio/reactivex/internal/operators/flowable/w1$a;->h(Lorg/reactivestreams/v;)V

    .line 243
    return-void

    .line 244
    :catchall_0
    move-exception v0

    .line 245
    invoke-virtual {v1, v0, v3, v2}, Lio/reactivex/internal/operators/flowable/w1$a;->i(Ljava/lang/Throwable;Lorg/reactivestreams/v;Lrb/o;)V

    .line 248
    return-void

    .line 249
    :cond_a
    const-wide/16 v17, 0x0

    .line 251
    cmp-long v0, v10, v17

    .line 253
    if-eqz v0, :cond_11

    .line 255
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 257
    invoke-static {v0, v10, v11}, Lio/reactivex/internal/util/d;->e(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 260
    goto/16 :goto_6

    .line 262
    :catchall_1
    move-exception v0

    .line 263
    invoke-virtual {v1, v0, v3, v2}, Lio/reactivex/internal/operators/flowable/w1$a;->i(Ljava/lang/Throwable;Lorg/reactivestreams/v;Lrb/o;)V

    .line 266
    return-void

    .line 267
    :cond_b
    const-wide/16 v14, 0x1

    .line 269
    const-wide/16 v17, 0x0

    .line 271
    sget-object v0, Lio/reactivex/internal/operators/flowable/w1$a;->q:Ljava/lang/Integer;

    .line 273
    if-ne v7, v0, :cond_f

    .line 275
    iget v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->m:I

    .line 277
    add-int/lit8 v7, v0, 0x1

    .line 279
    iput v7, v1, Lio/reactivex/internal/operators/flowable/w1$a;->m:I

    .line 281
    iget-object v7, v1, Lio/reactivex/internal/operators/flowable/w1$a;->f:Ljava/util/Map;

    .line 283
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 286
    move-result-object v8

    .line 287
    invoke-interface {v7, v8, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    :try_start_2
    iget-object v7, v1, Lio/reactivex/internal/operators/flowable/w1$a;->i:Lqb/o;

    .line 292
    invoke-interface {v7, v5}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 295
    move-result-object v7

    .line 296
    const-string v8, "The rightEnd returned a null Publisher"

    .line 298
    invoke-static {v7, v8}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 301
    check-cast v7, Lorg/reactivestreams/u;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    .line 303
    new-instance v8, Lio/reactivex/internal/operators/flowable/p1$c;

    .line 305
    invoke-direct {v8, v1, v6, v0}, Lio/reactivex/internal/operators/flowable/p1$c;-><init>(Lio/reactivex/internal/operators/flowable/p1$b;ZI)V

    .line 308
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->d:Lio/reactivex/disposables/b;

    .line 310
    invoke-virtual {v0, v8}, Lio/reactivex/disposables/b;->c(Lio/reactivex/disposables/c;)Z

    .line 313
    invoke-interface {v7, v8}, Lorg/reactivestreams/u;->subscribe(Lorg/reactivestreams/v;)V

    .line 316
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 318
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 321
    move-result-object v0

    .line 322
    check-cast v0, Ljava/lang/Throwable;

    .line 324
    if-eqz v0, :cond_c

    .line 326
    invoke-virtual {v2}, Lio/reactivex/internal/queue/c;->clear()V

    .line 329
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/w1$a;->f()V

    .line 332
    invoke-virtual {v1, v3}, Lio/reactivex/internal/operators/flowable/w1$a;->h(Lorg/reactivestreams/v;)V

    .line 335
    return-void

    .line 336
    :cond_c
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 338
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 341
    move-result-wide v6

    .line 342
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->e:Ljava/util/Map;

    .line 344
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 347
    move-result-object v0

    .line 348
    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 351
    move-result-object v0

    .line 352
    move-wide/from16 v10, v17

    .line 354
    :goto_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 357
    move-result v8

    .line 358
    if-eqz v8, :cond_e

    .line 360
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 363
    move-result-object v8

    .line 364
    :try_start_3
    iget-object v13, v1, Lio/reactivex/internal/operators/flowable/w1$a;->j:Lqb/c;

    .line 366
    invoke-interface {v13, v8, v5}, Lqb/c;->apply(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 369
    move-result-object v8

    .line 370
    invoke-static {v8, v12}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 373
    cmp-long v13, v10, v6

    .line 375
    if-eqz v13, :cond_d

    .line 377
    invoke-interface {v3, v8}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 380
    add-long/2addr v10, v14

    .line 381
    goto :goto_5

    .line 382
    :cond_d
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 384
    new-instance v4, Lio/reactivex/exceptions/MissingBackpressureException;

    .line 386
    invoke-direct {v4, v9}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 389
    invoke-static {v0, v4}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 392
    invoke-virtual {v2}, Lio/reactivex/internal/queue/c;->clear()V

    .line 395
    invoke-virtual {v1}, Lio/reactivex/internal/operators/flowable/w1$a;->f()V

    .line 398
    invoke-virtual {v1, v3}, Lio/reactivex/internal/operators/flowable/w1$a;->h(Lorg/reactivestreams/v;)V

    .line 401
    return-void

    .line 402
    :catchall_2
    move-exception v0

    .line 403
    invoke-virtual {v1, v0, v3, v2}, Lio/reactivex/internal/operators/flowable/w1$a;->i(Ljava/lang/Throwable;Lorg/reactivestreams/v;Lrb/o;)V

    .line 406
    return-void

    .line 407
    :cond_e
    cmp-long v0, v10, v17

    .line 409
    if-eqz v0, :cond_11

    .line 411
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 413
    invoke-static {v0, v10, v11}, Lio/reactivex/internal/util/d;->e(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 416
    goto :goto_6

    .line 417
    :catchall_3
    move-exception v0

    .line 418
    invoke-virtual {v1, v0, v3, v2}, Lio/reactivex/internal/operators/flowable/w1$a;->i(Ljava/lang/Throwable;Lorg/reactivestreams/v;Lrb/o;)V

    .line 421
    return-void

    .line 422
    :cond_f
    sget-object v0, Lio/reactivex/internal/operators/flowable/w1$a;->r:Ljava/lang/Integer;

    .line 424
    if-ne v7, v0, :cond_10

    .line 426
    check-cast v5, Lio/reactivex/internal/operators/flowable/p1$c;

    .line 428
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->e:Ljava/util/Map;

    .line 430
    iget v6, v5, Lio/reactivex/internal/operators/flowable/p1$c;->c:I

    .line 432
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 435
    move-result-object v6

    .line 436
    invoke-interface {v0, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 439
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->d:Lio/reactivex/disposables/b;

    .line 441
    invoke-virtual {v0, v5}, Lio/reactivex/disposables/b;->a(Lio/reactivex/disposables/c;)Z

    .line 444
    goto :goto_6

    .line 445
    :cond_10
    sget-object v0, Lio/reactivex/internal/operators/flowable/w1$a;->s:Ljava/lang/Integer;

    .line 447
    if-ne v7, v0, :cond_11

    .line 449
    check-cast v5, Lio/reactivex/internal/operators/flowable/p1$c;

    .line 451
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->f:Ljava/util/Map;

    .line 453
    iget v6, v5, Lio/reactivex/internal/operators/flowable/p1$c;->c:I

    .line 455
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 458
    move-result-object v6

    .line 459
    invoke-interface {v0, v6}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 462
    iget-object v0, v1, Lio/reactivex/internal/operators/flowable/w1$a;->d:Lio/reactivex/disposables/b;

    .line 464
    invoke-virtual {v0, v5}, Lio/reactivex/disposables/b;->a(Lio/reactivex/disposables/c;)Z

    .line 467
    :cond_11
    :goto_6
    const/4 v0, 0x1

    .line 468
    goto/16 :goto_0
.end method

.method h(Lorg/reactivestreams/v;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-static {v0}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->e:Ljava/util/Map;

    .line 9
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 12
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/w1$a;->f:Ljava/util/Map;

    .line 14
    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 17
    invoke-interface {p1, v0}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 20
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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->g:Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    invoke-interface {p3}, Lrb/o;->clear()V

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/w1$a;->f()V

    .line 15
    invoke-virtual {p0, p2}, Lio/reactivex/internal/operators/flowable/w1$a;->h(Lorg/reactivestreams/v;)V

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
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/w1$a;->b:Ljava/util/concurrent/atomic/AtomicLong;

    .line 9
    invoke-static {v0, p1, p2}, Lio/reactivex/internal/util/d;->a(Ljava/util/concurrent/atomic/AtomicLong;J)J

    .line 12
    :cond_0
    return-void
.end method
