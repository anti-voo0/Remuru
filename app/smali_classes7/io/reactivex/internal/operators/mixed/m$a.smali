.class final Lio/reactivex/internal/operators/mixed/m$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ObservableConcatMapMaybe.java"

# interfaces
.implements Lio/reactivex/i0;
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/mixed/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/mixed/m$a$a;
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
        "Lio/reactivex/i0<",
        "TT;>;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# static fields
.field private static final l:J = -0x7ed83da4674d8da5L

.field static final m:I = 0x0

.field static final n:I = 0x1

.field static final o:I = 0x2


# instance fields
.field final a:Lio/reactivex/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/i0<",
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

.field final c:Lio/reactivex/internal/util/c;

.field final d:Lio/reactivex/internal/operators/mixed/m$a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/mixed/m$a$a<",
            "TR;>;"
        }
    .end annotation
.end field

.field final e:Lrb/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/n<",
            "TT;>;"
        }
    .end annotation
.end field

.field final f:Lio/reactivex/internal/util/j;

.field g:Lio/reactivex/disposables/c;

.field volatile h:Z

.field volatile i:Z

.field j:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TR;"
        }
    .end annotation
.end field

.field volatile k:I


# direct methods
.method constructor <init>(Lio/reactivex/i0;Lqb/o;ILio/reactivex/internal/util/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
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
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->a:Lio/reactivex/i0;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/mixed/m$a;->b:Lqb/o;

    .line 8
    iput-object p4, p0, Lio/reactivex/internal/operators/mixed/m$a;->f:Lio/reactivex/internal/util/j;

    .line 10
    new-instance p1, Lio/reactivex/internal/util/c;

    .line 12
    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 15
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->c:Lio/reactivex/internal/util/c;

    .line 17
    new-instance p1, Lio/reactivex/internal/operators/mixed/m$a$a;

    .line 19
    invoke-direct {p1, p0}, Lio/reactivex/internal/operators/mixed/m$a$a;-><init>(Lio/reactivex/internal/operators/mixed/m$a;)V

    .line 22
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->d:Lio/reactivex/internal/operators/mixed/m$a$a;

    .line 24
    new-instance p1, Lio/reactivex/internal/queue/c;

    .line 26
    invoke-direct {p1, p3}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 29
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->e:Lrb/n;

    .line 31
    return-void
.end method


# virtual methods
.method a()V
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
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->a:Lio/reactivex/i0;

    .line 11
    iget-object v1, p0, Lio/reactivex/internal/operators/mixed/m$a;->f:Lio/reactivex/internal/util/j;

    .line 13
    iget-object v2, p0, Lio/reactivex/internal/operators/mixed/m$a;->e:Lrb/n;

    .line 15
    iget-object v3, p0, Lio/reactivex/internal/operators/mixed/m$a;->c:Lio/reactivex/internal/util/c;

    .line 17
    const/4 v4, 0x1

    .line 18
    move v5, v4

    .line 19
    :cond_1
    :goto_0
    iget-boolean v6, p0, Lio/reactivex/internal/operators/mixed/m$a;->i:Z

    .line 21
    const/4 v7, 0x0

    .line 22
    if-eqz v6, :cond_2

    .line 24
    invoke-interface {v2}, Lrb/o;->clear()V

    .line 27
    iput-object v7, p0, Lio/reactivex/internal/operators/mixed/m$a;->j:Ljava/lang/Object;

    .line 29
    goto/16 :goto_1

    .line 31
    :cond_2
    iget v6, p0, Lio/reactivex/internal/operators/mixed/m$a;->k:I

    .line 33
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 36
    move-result-object v8

    .line 37
    if-eqz v8, :cond_4

    .line 39
    sget-object v8, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 41
    if-eq v1, v8, :cond_3

    .line 43
    sget-object v8, Lio/reactivex/internal/util/j;->BOUNDARY:Lio/reactivex/internal/util/j;

    .line 45
    if-ne v1, v8, :cond_4

    .line 47
    if-nez v6, :cond_4

    .line 49
    :cond_3
    invoke-interface {v2}, Lrb/o;->clear()V

    .line 52
    iput-object v7, p0, Lio/reactivex/internal/operators/mixed/m$a;->j:Ljava/lang/Object;

    .line 54
    invoke-static {v3}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 57
    move-result-object v1

    .line 58
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 61
    return-void

    .line 62
    :cond_4
    const/4 v8, 0x0

    .line 63
    if-nez v6, :cond_9

    .line 65
    iget-boolean v6, p0, Lio/reactivex/internal/operators/mixed/m$a;->h:Z

    .line 67
    invoke-interface {v2}, Lrb/n;->poll()Ljava/lang/Object;

    .line 70
    move-result-object v7

    .line 71
    if-nez v7, :cond_5

    .line 73
    move v8, v4

    .line 74
    :cond_5
    if-eqz v6, :cond_7

    .line 76
    if-eqz v8, :cond_7

    .line 78
    invoke-static {v3}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 81
    move-result-object v1

    .line 82
    if-nez v1, :cond_6

    .line 84
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 87
    return-void

    .line 88
    :cond_6
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 91
    return-void

    .line 92
    :cond_7
    if-eqz v8, :cond_8

    .line 94
    goto :goto_1

    .line 95
    :cond_8
    :try_start_0
    iget-object v6, p0, Lio/reactivex/internal/operators/mixed/m$a;->b:Lqb/o;

    .line 97
    invoke-interface {v6, v7}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    move-result-object v6

    .line 101
    const-string v7, "The mapper returned a null MaybeSource"

    .line 103
    invoke-static {v6, v7}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 106
    check-cast v6, Lio/reactivex/y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 108
    iput v4, p0, Lio/reactivex/internal/operators/mixed/m$a;->k:I

    .line 110
    iget-object v7, p0, Lio/reactivex/internal/operators/mixed/m$a;->d:Lio/reactivex/internal/operators/mixed/m$a$a;

    .line 112
    invoke-interface {v6, v7}, Lio/reactivex/y;->subscribe(Lio/reactivex/v;)V

    .line 115
    goto :goto_1

    .line 116
    :catchall_0
    move-exception v1

    .line 117
    invoke-static {v1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 120
    iget-object v4, p0, Lio/reactivex/internal/operators/mixed/m$a;->g:Lio/reactivex/disposables/c;

    .line 122
    invoke-interface {v4}, Lio/reactivex/disposables/c;->dispose()V

    .line 125
    invoke-interface {v2}, Lrb/o;->clear()V

    .line 128
    invoke-static {v3, v1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 131
    invoke-static {v3}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 134
    move-result-object v1

    .line 135
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 138
    return-void

    .line 139
    :cond_9
    const/4 v9, 0x2

    .line 140
    if-ne v6, v9, :cond_a

    .line 142
    iget-object v6, p0, Lio/reactivex/internal/operators/mixed/m$a;->j:Ljava/lang/Object;

    .line 144
    iput-object v7, p0, Lio/reactivex/internal/operators/mixed/m$a;->j:Ljava/lang/Object;

    .line 146
    invoke-interface {v0, v6}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 149
    iput v8, p0, Lio/reactivex/internal/operators/mixed/m$a;->k:I

    .line 151
    goto/16 :goto_0

    .line 153
    :cond_a
    :goto_1
    neg-int v5, v5

    .line 154
    invoke-virtual {p0, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 157
    move-result v5

    .line 158
    if-nez v5, :cond_1

    .line 160
    :goto_2
    return-void
.end method

.method b()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->k:I

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/m$a;->a()V

    .line 7
    return-void
.end method

.method c(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->c:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->f:Lio/reactivex/internal/util/j;

    .line 14
    sget-object v0, Lio/reactivex/internal/util/j;->END:Lio/reactivex/internal/util/j;

    .line 16
    if-eq p1, v0, :cond_0

    .line 18
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->g:Lio/reactivex/disposables/c;

    .line 20
    invoke-interface {p1}, Lio/reactivex/disposables/c;->dispose()V

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    iput p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->k:I

    .line 26
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/m$a;->a()V

    .line 29
    return-void

    .line 30
    :cond_1
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 33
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
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->j:Ljava/lang/Object;

    .line 3
    const/4 p1, 0x2

    .line 4
    iput p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->k:I

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/m$a;->a()V

    .line 9
    return-void
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->i:Z

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->g:Lio/reactivex/disposables/c;

    .line 6
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->d:Lio/reactivex/internal/operators/mixed/m$a$a;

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
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->e:Lrb/n;

    .line 25
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 28
    const/4 v0, 0x0

    .line 29
    iput-object v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->j:Ljava/lang/Object;

    .line 31
    :cond_0
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->i:Z

    .line 3
    return v0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->h:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/m$a;->a()V

    .line 7
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->c:Lio/reactivex/internal/util/c;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {v0, p1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->f:Lio/reactivex/internal/util/j;

    .line 14
    sget-object v0, Lio/reactivex/internal/util/j;->IMMEDIATE:Lio/reactivex/internal/util/j;

    .line 16
    if-ne p1, v0, :cond_0

    .line 18
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->d:Lio/reactivex/internal/operators/mixed/m$a$a;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    invoke-static {p1}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 26
    :cond_0
    const/4 p1, 0x1

    .line 27
    iput-boolean p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->h:Z

    .line 29
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/m$a;->a()V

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
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->e:Lrb/n;

    .line 3
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/mixed/m$a;->a()V

    .line 9
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/mixed/m$a;->g:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->g:Lio/reactivex/disposables/c;

    .line 11
    iget-object p1, p0, Lio/reactivex/internal/operators/mixed/m$a;->a:Lio/reactivex/i0;

    .line 13
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 16
    :cond_0
    return-void
.end method
