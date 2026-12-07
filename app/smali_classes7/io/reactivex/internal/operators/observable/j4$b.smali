.class final Lio/reactivex/internal/operators/observable/j4$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ObservableWindowBoundarySupplier.java"

# interfaces
.implements Lio/reactivex/i0;
.implements Lio/reactivex/disposables/c;
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/j4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "B:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/i0<",
        "TT;>;",
        "Lio/reactivex/disposables/c;",
        "Ljava/lang/Runnable;"
    }
.end annotation


# static fields
.field private static final l:J = 0x1efd47eb1fc2a3a0L

.field static final m:Lio/reactivex/internal/operators/observable/j4$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/observable/j4$a<",
            "Ljava/lang/Object;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field static final n:Ljava/lang/Object;


# instance fields
.field final a:Lio/reactivex/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/i0<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;>;"
        }
    .end annotation
.end field

.field final b:I

.field final c:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lio/reactivex/internal/operators/observable/j4$a<",
            "TT;TB;>;>;"
        }
    .end annotation
.end field

.field final d:Ljava/util/concurrent/atomic/AtomicInteger;

.field final e:Lio/reactivex/internal/queue/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/queue/a<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final f:Lio/reactivex/internal/util/c;

.field final g:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final h:Ljava/util/concurrent/Callable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/g0<",
            "TB;>;>;"
        }
    .end annotation
.end field

.field i:Lio/reactivex/disposables/c;

.field volatile j:Z

.field k:Lio/reactivex/subjects/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/subjects/j<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/internal/operators/observable/j4$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lio/reactivex/internal/operators/observable/j4$a;-><init>(Lio/reactivex/internal/operators/observable/j4$b;)V

    .line 7
    sput-object v0, Lio/reactivex/internal/operators/observable/j4$b;->m:Lio/reactivex/internal/operators/observable/j4$a;

    .line 9
    new-instance v0, Ljava/lang/Object;

    .line 11
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 14
    sput-object v0, Lio/reactivex/internal/operators/observable/j4$b;->n:Ljava/lang/Object;

    .line 16
    return-void
.end method

.method constructor <init>(Lio/reactivex/i0;ILjava/util/concurrent/Callable;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-",
            "Lio/reactivex/b0<",
            "TT;>;>;I",
            "Ljava/util/concurrent/Callable<",
            "+",
            "Lio/reactivex/g0<",
            "TB;>;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->a:Lio/reactivex/i0;

    .line 6
    iput p2, p0, Lio/reactivex/internal/operators/observable/j4$b;->b:I

    .line 8
    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    .line 10
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 13
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 15
    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 17
    const/4 p2, 0x1

    .line 18
    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 21
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 23
    new-instance p1, Lio/reactivex/internal/queue/a;

    .line 25
    invoke-direct {p1}, Lio/reactivex/internal/queue/a;-><init>()V

    .line 28
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->e:Lio/reactivex/internal/queue/a;

    .line 30
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 32
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 35
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->f:Lio/reactivex/internal/util/c;

    .line 37
    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 39
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>()V

    .line 42
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 44
    iput-object p3, p0, Lio/reactivex/internal/operators/observable/j4$b;->h:Ljava/util/concurrent/Callable;

    .line 46
    return-void
.end method


# virtual methods
.method a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    sget-object v1, Lio/reactivex/internal/operators/observable/j4$b;->m:Lio/reactivex/internal/operators/observable/j4$a;

    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lio/reactivex/disposables/c;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    if-eq v0, v1, :cond_0

    .line 15
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 18
    :cond_0
    return-void
.end method

.method b()V
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_2

    .line 9
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->a:Lio/reactivex/i0;

    .line 11
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/j4$b;->e:Lio/reactivex/internal/queue/a;

    .line 13
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/j4$b;->f:Lio/reactivex/internal/util/c;

    .line 15
    const/4 v3, 0x1

    .line 16
    move v4, v3

    .line 17
    :cond_1
    :goto_0
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/j4$b;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 19
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 22
    move-result v5

    .line 23
    const/4 v6, 0x0

    .line 24
    if-nez v5, :cond_2

    .line 26
    invoke-virtual {v1}, Lio/reactivex/internal/queue/a;->clear()V

    .line 29
    iput-object v6, p0, Lio/reactivex/internal/operators/observable/j4$b;->k:Lio/reactivex/subjects/j;

    .line 31
    return-void

    .line 32
    :cond_2
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/j4$b;->k:Lio/reactivex/subjects/j;

    .line 34
    iget-boolean v7, p0, Lio/reactivex/internal/operators/observable/j4$b;->j:Z

    .line 36
    if-eqz v7, :cond_4

    .line 38
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 41
    move-result-object v8

    .line 42
    if-eqz v8, :cond_4

    .line 44
    invoke-virtual {v1}, Lio/reactivex/internal/queue/a;->clear()V

    .line 47
    invoke-static {v2}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 50
    move-result-object v1

    .line 51
    if-eqz v5, :cond_3

    .line 53
    iput-object v6, p0, Lio/reactivex/internal/operators/observable/j4$b;->k:Lio/reactivex/subjects/j;

    .line 55
    invoke-virtual {v5, v1}, Lio/reactivex/subjects/j;->onError(Ljava/lang/Throwable;)V

    .line 58
    :cond_3
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 61
    return-void

    .line 62
    :cond_4
    invoke-virtual {v1}, Lio/reactivex/internal/queue/a;->poll()Ljava/lang/Object;

    .line 65
    move-result-object v8

    .line 66
    if-nez v8, :cond_5

    .line 68
    move v9, v3

    .line 69
    goto :goto_1

    .line 70
    :cond_5
    const/4 v9, 0x0

    .line 71
    :goto_1
    if-eqz v7, :cond_9

    .line 73
    if-eqz v9, :cond_9

    .line 75
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {v2}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 81
    move-result-object v1

    .line 82
    if-nez v1, :cond_7

    .line 84
    if-eqz v5, :cond_6

    .line 86
    iput-object v6, p0, Lio/reactivex/internal/operators/observable/j4$b;->k:Lio/reactivex/subjects/j;

    .line 88
    invoke-virtual {v5}, Lio/reactivex/subjects/j;->onComplete()V

    .line 91
    :cond_6
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 94
    goto :goto_2

    .line 95
    :cond_7
    if-eqz v5, :cond_8

    .line 97
    iput-object v6, p0, Lio/reactivex/internal/operators/observable/j4$b;->k:Lio/reactivex/subjects/j;

    .line 99
    invoke-virtual {v5, v1}, Lio/reactivex/subjects/j;->onError(Ljava/lang/Throwable;)V

    .line 102
    :cond_8
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 105
    goto :goto_2

    .line 106
    :cond_9
    if-eqz v9, :cond_a

    .line 108
    neg-int v4, v4

    .line 109
    invoke-virtual {p0, v4}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 112
    move-result v4

    .line 113
    if-nez v4, :cond_1

    .line 115
    :goto_2
    return-void

    .line 116
    :cond_a
    sget-object v7, Lio/reactivex/internal/operators/observable/j4$b;->n:Ljava/lang/Object;

    .line 118
    if-eq v8, v7, :cond_b

    .line 120
    invoke-virtual {v5, v8}, Lio/reactivex/subjects/j;->onNext(Ljava/lang/Object;)V

    .line 123
    goto :goto_0

    .line 124
    :cond_b
    if-eqz v5, :cond_c

    .line 126
    iput-object v6, p0, Lio/reactivex/internal/operators/observable/j4$b;->k:Lio/reactivex/subjects/j;

    .line 128
    invoke-virtual {v5}, Lio/reactivex/subjects/j;->onComplete()V

    .line 131
    :cond_c
    iget-object v5, p0, Lio/reactivex/internal/operators/observable/j4$b;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 133
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 136
    move-result v5

    .line 137
    if-nez v5, :cond_1

    .line 139
    iget v5, p0, Lio/reactivex/internal/operators/observable/j4$b;->b:I

    .line 141
    invoke-static {v5, p0}, Lio/reactivex/subjects/j;->o8(ILjava/lang/Runnable;)Lio/reactivex/subjects/j;

    .line 144
    move-result-object v5

    .line 145
    iput-object v5, p0, Lio/reactivex/internal/operators/observable/j4$b;->k:Lio/reactivex/subjects/j;

    .line 147
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/j4$b;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 149
    invoke-virtual {v7}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 152
    :try_start_0
    iget-object v7, p0, Lio/reactivex/internal/operators/observable/j4$b;->h:Ljava/util/concurrent/Callable;

    .line 154
    invoke-interface {v7}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 157
    move-result-object v7

    .line 158
    const-string v8, "The other Callable returned a null ObservableSource"

    .line 160
    invoke-static {v7, v8}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 163
    check-cast v7, Lio/reactivex/g0;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 165
    new-instance v8, Lio/reactivex/internal/operators/observable/j4$a;

    .line 167
    invoke-direct {v8, p0}, Lio/reactivex/internal/operators/observable/j4$a;-><init>(Lio/reactivex/internal/operators/observable/j4$b;)V

    .line 170
    iget-object v9, p0, Lio/reactivex/internal/operators/observable/j4$b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 172
    invoke-static {v9, v6, v8}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 175
    move-result v6

    .line 176
    if-eqz v6, :cond_1

    .line 178
    invoke-interface {v7, v8}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 181
    invoke-interface {v0, v5}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 184
    goto/16 :goto_0

    .line 186
    :catchall_0
    move-exception v5

    .line 187
    invoke-static {v5}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 190
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 193
    invoke-static {v2, v5}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 196
    iput-boolean v3, p0, Lio/reactivex/internal/operators/observable/j4$b;->j:Z

    .line 198
    goto/16 :goto_0
.end method

.method c()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->i:Lio/reactivex/disposables/c;

    .line 3
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->j:Z

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->b()V

    .line 12
    return-void
.end method

.method d(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->i:Lio/reactivex/disposables/c;

    .line 3
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 6
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->f:Lio/reactivex/internal/util/c;

    .line 8
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 p1, 0x1

    .line 18
    iput-boolean p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->j:Z

    .line 20
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->b()V

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 27
    return-void
.end method

.method public dispose()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->a()V

    .line 14
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 16
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 22
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->i:Lio/reactivex/disposables/c;

    .line 24
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 27
    :cond_0
    return-void
.end method

.method e(Lio/reactivex/internal/operators/observable/j4$a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/internal/operators/observable/j4$a<",
            "TT;TB;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->c:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, p1, v1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->e:Lio/reactivex/internal/queue/a;

    .line 9
    sget-object v0, Lio/reactivex/internal/operators/observable/j4$b;->n:Ljava/lang/Object;

    .line 11
    invoke-virtual {p1, v0}, Lio/reactivex/internal/queue/a;->offer(Ljava/lang/Object;)Z

    .line 14
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->b()V

    .line 17
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->a()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->j:Z

    .line 7
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->b()V

    .line 10
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->a()V

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->f:Lio/reactivex/internal/util/c;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    const/4 p1, 0x1

    .line 16
    iput-boolean p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->j:Z

    .line 18
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->b()V

    .line 21
    return-void

    .line 22
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 25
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
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->e:Lio/reactivex/internal/queue/a;

    .line 3
    invoke-virtual {v0, p1}, Lio/reactivex/internal/queue/a;->offer(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->b()V

    .line 9
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->i:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->i:Lio/reactivex/disposables/c;

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->a:Lio/reactivex/i0;

    .line 13
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 16
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/j4$b;->e:Lio/reactivex/internal/queue/a;

    .line 18
    sget-object v0, Lio/reactivex/internal/operators/observable/j4$b;->n:Ljava/lang/Object;

    .line 20
    invoke-virtual {p1, v0}, Lio/reactivex/internal/queue/a;->offer(Ljava/lang/Object;)Z

    .line 23
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/j4$b;->b()V

    .line 26
    :cond_0
    return-void
.end method

.method public run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->d:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/j4$b;->i:Lio/reactivex/disposables/c;

    .line 11
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 14
    :cond_0
    return-void
.end method
