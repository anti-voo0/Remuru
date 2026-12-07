.class Landroidx/camera/core/impl/utils/futures/p;
.super Ljava/lang/Object;
.source "ListFuture.java"

# interfaces
.implements Lcom/google/common/util/concurrent/t1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/common/util/concurrent/t1<",
        "Ljava/util/List<",
        "TV;>;>;"
    }
.end annotation


# instance fields
.field a:Ljava/util/List;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+",
            "Lcom/google/common/util/concurrent/t1<",
            "+TV;>;>;"
        }
    .end annotation
.end field

.field b:Ljava/util/List;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "TV;>;"
        }
    .end annotation
.end field

.field private final c:Z

.field private final d:Ljava/util/concurrent/atomic/AtomicInteger;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field private final e:Lcom/google/common/util/concurrent/t1;
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/util/concurrent/t1<",
            "Ljava/util/List<",
            "TV;>;>;"
        }
    .end annotation
.end field

.field f:Landroidx/concurrent/futures/d$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/concurrent/futures/d$a<",
            "Ljava/util/List<",
            "TV;>;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Ljava/util/List;ZLjava/util/concurrent/Executor;)V
    .locals 2
    .param p1    # Ljava/util/List;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Ljava/util/concurrent/Executor;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/google/common/util/concurrent/t1<",
            "+TV;>;>;Z",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    move-object v0, p1

    .line 8
    check-cast v0, Ljava/util/List;

    .line 10
    iput-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->a:Ljava/util/List;

    .line 12
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 17
    move-result v1

    .line 18
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 21
    iput-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 23
    iput-boolean p2, p0, Landroidx/camera/core/impl/utils/futures/p;->c:Z

    .line 25
    new-instance p2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 27
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 30
    move-result p1

    .line 31
    invoke-direct {p2, p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 34
    iput-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 36
    new-instance p1, Landroidx/camera/core/impl/utils/futures/p$a;

    .line 38
    invoke-direct {p1, p0}, Landroidx/camera/core/impl/utils/futures/p$a;-><init>(Landroidx/camera/core/impl/utils/futures/p;)V

    .line 41
    invoke-static {p1}, Landroidx/concurrent/futures/d;->a(Landroidx/concurrent/futures/d$c;)Lcom/google/common/util/concurrent/t1;

    .line 44
    move-result-object p1

    .line 45
    iput-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->e:Lcom/google/common/util/concurrent/t1;

    .line 47
    invoke-direct {p0, p3}, Landroidx/camera/core/impl/utils/futures/p;->d(Ljava/util/concurrent/Executor;)V

    .line 50
    return-void
.end method

.method private a()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->a:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_2

    .line 5
    invoke-virtual {p0}, Landroidx/camera/core/impl/utils/futures/p;->isDone()Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_2

    .line 11
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 14
    move-result-object v0

    .line 15
    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_2

    .line 21
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Lcom/google/common/util/concurrent/t1;

    .line 27
    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/concurrent/Future;->isDone()Z

    .line 30
    move-result v2

    .line 31
    if-nez v2, :cond_0

    .line 33
    :try_start_0
    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    iget-boolean v2, p0, Landroidx/camera/core/impl/utils/futures/p;->c:Z

    .line 39
    if-eqz v2, :cond_1

    .line 41
    goto :goto_1

    .line 42
    :catch_0
    move-exception v0

    .line 43
    throw v0

    .line 44
    :catch_1
    move-exception v0

    .line 45
    throw v0

    .line 46
    :cond_2
    :goto_1
    return-void
.end method

.method private d(Ljava/util/concurrent/Executor;)V
    .locals 4
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/impl/utils/futures/p$b;

    .line 3
    invoke-direct {v0, p0}, Landroidx/camera/core/impl/utils/futures/p$b;-><init>(Landroidx/camera/core/impl/utils/futures/p;)V

    .line 6
    invoke-static {}, Landroidx/camera/core/impl/utils/executor/c;->b()Ljava/util/concurrent/Executor;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {p0, v0, v1}, Landroidx/camera/core/impl/utils/futures/p;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 13
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->a:Ljava/util/List;

    .line 15
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    .line 25
    iget-object v1, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 27
    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 30
    invoke-virtual {p1, v0}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 33
    return-void

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    move v1, v0

    .line 36
    :goto_0
    iget-object v2, p0, Landroidx/camera/core/impl/utils/futures/p;->a:Ljava/util/List;

    .line 38
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 41
    move-result v2

    .line 42
    if-ge v1, v2, :cond_1

    .line 44
    iget-object v2, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 46
    const/4 v3, 0x0

    .line 47
    invoke-interface {v2, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 50
    add-int/lit8 v1, v1, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    iget-object v1, p0, Landroidx/camera/core/impl/utils/futures/p;->a:Ljava/util/List;

    .line 55
    :goto_1
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 58
    move-result v2

    .line 59
    if-ge v0, v2, :cond_2

    .line 61
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 64
    move-result-object v2

    .line 65
    check-cast v2, Lcom/google/common/util/concurrent/t1;

    .line 67
    new-instance v3, Landroidx/camera/core/impl/utils/futures/p$c;

    .line 69
    invoke-direct {v3, p0, v0, v2}, Landroidx/camera/core/impl/utils/futures/p$c;-><init>(Landroidx/camera/core/impl/utils/futures/p;ILcom/google/common/util/concurrent/t1;)V

    .line 72
    invoke-interface {v2, v3, p1}, Lcom/google/common/util/concurrent/t1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 75
    add-int/lit8 v0, v0, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    return-void
.end method


# virtual methods
.method public addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V
    .locals 1
    .param p1    # Ljava/lang/Runnable;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/util/concurrent/Executor;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->e:Lcom/google/common/util/concurrent/t1;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/google/common/util/concurrent/t1;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    .line 6
    return-void
.end method

.method public b()Ljava/util/List;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TV;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/camera/core/impl/utils/futures/p;->a()V

    .line 4
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->e:Lcom/google/common/util/concurrent/t1;

    .line 6
    invoke-interface {v0}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    check-cast v0, Ljava/util/List;

    .line 12
    return-object v0
.end method

.method public c(JLjava/util/concurrent/TimeUnit;)Ljava/util/List;
    .locals 1
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Ljava/util/List<",
            "TV;>;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/ExecutionException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->e:Lcom/google/common/util/concurrent/t1;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Ljava/util/concurrent/Future;->get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Ljava/util/List;

    .line 9
    return-object p1
.end method

.method public cancel(Z)Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->a:Ljava/util/List;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 8
    move-result-object v0

    .line 9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 12
    move-result v1

    .line 13
    if-eqz v1, :cond_0

    .line 15
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    check-cast v1, Lcom/google/common/util/concurrent/t1;

    .line 21
    invoke-interface {v1, p1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->e:Lcom/google/common/util/concurrent/t1;

    .line 27
    invoke-interface {v0, p1}, Ljava/util/concurrent/Future;->cancel(Z)Z

    .line 30
    move-result p1

    .line 31
    return p1
.end method

.method e(ILjava/util/concurrent/Future;)V
    .locals 7
    .param p2    # Ljava/util/concurrent/Future;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/util/concurrent/Future<",
            "+TV;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Less than 0 remaining futures"

    .line 3
    iget-object v1, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 5
    invoke-virtual {p0}, Landroidx/camera/core/impl/utils/futures/p;->isDone()Z

    .line 8
    move-result v2

    .line 9
    if-nez v2, :cond_f

    .line 11
    if-nez v1, :cond_0

    .line 13
    goto/16 :goto_d

    .line 15
    :cond_0
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x1

    .line 17
    const/4 v4, 0x0

    .line 18
    :try_start_0
    invoke-interface {p2}, Ljava/util/concurrent/Future;->isDone()Z

    .line 21
    move-result v5

    .line 22
    const-string v6, "Tried to set value from future which is not done"

    .line 24
    invoke-static {v5, v6}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 27
    invoke-static {p2}, Landroidx/camera/core/impl/utils/futures/n;->m(Ljava/util/concurrent/Future;)Ljava/lang/Object;

    .line 30
    move-result-object p2

    .line 31
    invoke-interface {v1, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Error; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 36
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 39
    move-result p1

    .line 40
    if-ltz p1, :cond_1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    move v3, v4

    .line 44
    :goto_0
    invoke-static {v3, v0}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 47
    if-nez p1, :cond_b

    .line 49
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 51
    if-eqz p1, :cond_2

    .line 53
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 55
    new-instance v0, Ljava/util/ArrayList;

    .line 57
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 60
    invoke-virtual {p2, v0}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 63
    return-void

    .line 64
    :cond_2
    invoke-virtual {p0}, Landroidx/camera/core/impl/utils/futures/p;->isDone()Z

    .line 67
    move-result p1

    .line 68
    invoke-static {p1, v2}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 71
    return-void

    .line 72
    :catchall_0
    move-exception p1

    .line 73
    goto/16 :goto_a

    .line 75
    :catch_0
    move-exception p1

    .line 76
    goto :goto_1

    .line 77
    :catch_1
    move-exception p1

    .line 78
    goto :goto_4

    .line 79
    :catch_2
    move-exception p1

    .line 80
    goto :goto_6

    .line 81
    :goto_1
    :try_start_1
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 83
    invoke-virtual {p2, p1}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 86
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 88
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 91
    move-result p1

    .line 92
    if-ltz p1, :cond_3

    .line 94
    goto :goto_2

    .line 95
    :cond_3
    move v3, v4

    .line 96
    :goto_2
    invoke-static {v3, v0}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 99
    if-nez p1, :cond_b

    .line 101
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 103
    if-eqz p1, :cond_4

    .line 105
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 107
    new-instance v0, Ljava/util/ArrayList;

    .line 109
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 112
    :goto_3
    invoke-virtual {p2, v0}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 115
    goto/16 :goto_9

    .line 117
    :cond_4
    invoke-virtual {p0}, Landroidx/camera/core/impl/utils/futures/p;->isDone()Z

    .line 120
    move-result p1

    .line 121
    invoke-static {p1, v2}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 124
    goto/16 :goto_9

    .line 126
    :goto_4
    :try_start_2
    iget-boolean p2, p0, Landroidx/camera/core/impl/utils/futures/p;->c:Z

    .line 128
    if-eqz p2, :cond_5

    .line 130
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 132
    invoke-virtual {p2, p1}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 135
    :cond_5
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 137
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 140
    move-result p1

    .line 141
    if-ltz p1, :cond_6

    .line 143
    goto :goto_5

    .line 144
    :cond_6
    move v3, v4

    .line 145
    :goto_5
    invoke-static {v3, v0}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 148
    if-nez p1, :cond_b

    .line 150
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 152
    if-eqz p1, :cond_4

    .line 154
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 156
    new-instance v0, Ljava/util/ArrayList;

    .line 158
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 161
    goto :goto_3

    .line 162
    :goto_6
    :try_start_3
    iget-boolean p2, p0, Landroidx/camera/core/impl/utils/futures/p;->c:Z

    .line 164
    if-eqz p2, :cond_7

    .line 166
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 168
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    .line 171
    move-result-object p1

    .line 172
    invoke-virtual {p2, p1}, Landroidx/concurrent/futures/d$a;->f(Ljava/lang/Throwable;)Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 175
    :cond_7
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 177
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 180
    move-result p1

    .line 181
    if-ltz p1, :cond_8

    .line 183
    goto :goto_7

    .line 184
    :cond_8
    move v3, v4

    .line 185
    :goto_7
    invoke-static {v3, v0}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 188
    if-nez p1, :cond_b

    .line 190
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 192
    if-eqz p1, :cond_4

    .line 194
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 196
    new-instance v0, Ljava/util/ArrayList;

    .line 198
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 201
    goto :goto_3

    .line 202
    :catch_3
    :try_start_4
    iget-boolean p1, p0, Landroidx/camera/core/impl/utils/futures/p;->c:Z

    .line 204
    if-eqz p1, :cond_9

    .line 206
    invoke-virtual {p0, v4}, Landroidx/camera/core/impl/utils/futures/p;->cancel(Z)Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 209
    :cond_9
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 211
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 214
    move-result p1

    .line 215
    if-ltz p1, :cond_a

    .line 217
    goto :goto_8

    .line 218
    :cond_a
    move v3, v4

    .line 219
    :goto_8
    invoke-static {v3, v0}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 222
    if-nez p1, :cond_b

    .line 224
    iget-object p1, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 226
    if-eqz p1, :cond_4

    .line 228
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 230
    new-instance v0, Ljava/util/ArrayList;

    .line 232
    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 235
    goto :goto_3

    .line 236
    :cond_b
    :goto_9
    return-void

    .line 237
    :goto_a
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 239
    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 242
    move-result p2

    .line 243
    if-ltz p2, :cond_c

    .line 245
    goto :goto_b

    .line 246
    :cond_c
    move v3, v4

    .line 247
    :goto_b
    invoke-static {v3, v0}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 250
    if-nez p2, :cond_e

    .line 252
    iget-object p2, p0, Landroidx/camera/core/impl/utils/futures/p;->b:Ljava/util/List;

    .line 254
    if-eqz p2, :cond_d

    .line 256
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->f:Landroidx/concurrent/futures/d$a;

    .line 258
    new-instance v1, Ljava/util/ArrayList;

    .line 260
    invoke-direct {v1, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 263
    invoke-virtual {v0, v1}, Landroidx/concurrent/futures/d$a;->c(Ljava/lang/Object;)Z

    .line 266
    goto :goto_c

    .line 267
    :cond_d
    invoke-virtual {p0}, Landroidx/camera/core/impl/utils/futures/p;->isDone()Z

    .line 270
    move-result p2

    .line 271
    invoke-static {p2, v2}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 274
    :cond_e
    :goto_c
    throw p1

    .line 275
    :cond_f
    :goto_d
    iget-boolean p1, p0, Landroidx/camera/core/impl/utils/futures/p;->c:Z

    .line 277
    const-string p2, "Future was done before all dependencies completed"

    .line 279
    invoke-static {p1, p2}, Landroidx/core/util/t;->o(ZLjava/lang/String;)V

    .line 282
    return-void
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;,
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/camera/core/impl/utils/futures/p;->b()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get(JLjava/util/concurrent/TimeUnit;)Ljava/lang/Object;
    .locals 0
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/concurrent/ExecutionException;,
            Ljava/lang/InterruptedException;,
            Ljava/util/concurrent/TimeoutException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Landroidx/camera/core/impl/utils/futures/p;->c(JLjava/util/concurrent/TimeUnit;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public isCancelled()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->e:Lcom/google/common/util/concurrent/t1;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isCancelled()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public isDone()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/impl/utils/futures/p;->e:Lcom/google/common/util/concurrent/t1;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/Future;->isDone()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method
