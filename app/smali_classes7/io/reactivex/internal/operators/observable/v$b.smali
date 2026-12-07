.class final Lio/reactivex/internal/operators/observable/v$b;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ObservableConcatMap.java"

# interfaces
.implements Lio/reactivex/i0;
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/v$b$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "U:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/i0<",
        "TT;>;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# static fields
.field private static final k:J = 0x7a85719c209ca572L


# instance fields
.field final a:Lio/reactivex/i0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/i0<",
            "-TU;>;"
        }
    .end annotation
.end field

.field final b:Lqb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TU;>;>;"
        }
    .end annotation
.end field

.field final c:Lio/reactivex/internal/operators/observable/v$b$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/observable/v$b$a<",
            "TU;>;"
        }
    .end annotation
.end field

.field final d:I

.field e:Lrb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field f:Lio/reactivex/disposables/c;

.field volatile g:Z

.field volatile h:Z

.field volatile i:Z

.field j:I


# direct methods
.method constructor <init>(Lio/reactivex/i0;Lqb/o;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TU;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TU;>;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$b;->a:Lio/reactivex/i0;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/v$b;->b:Lqb/o;

    .line 8
    iput p3, p0, Lio/reactivex/internal/operators/observable/v$b;->d:I

    .line 10
    new-instance p2, Lio/reactivex/internal/operators/observable/v$b$a;

    .line 12
    invoke-direct {p2, p1, p0}, Lio/reactivex/internal/operators/observable/v$b$a;-><init>(Lio/reactivex/i0;Lio/reactivex/internal/operators/observable/v$b;)V

    .line 15
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/v$b;->c:Lio/reactivex/internal/operators/observable/v$b$a;

    .line 17
    return-void
.end method


# virtual methods
.method a()V
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto :goto_2

    .line 8
    :cond_0
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->h:Z

    .line 10
    if-eqz v0, :cond_1

    .line 12
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$b;->e:Lrb/o;

    .line 14
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 17
    return-void

    .line 18
    :cond_1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->g:Z

    .line 20
    if-nez v0, :cond_4

    .line 22
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->i:Z

    .line 24
    :try_start_0
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/v$b;->e:Lrb/o;

    .line 26
    invoke-interface {v1}, Lrb/o;->poll()Ljava/lang/Object;

    .line 29
    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 30
    const/4 v2, 0x1

    .line 31
    if-nez v1, :cond_2

    .line 33
    move v3, v2

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    const/4 v3, 0x0

    .line 36
    :goto_0
    if-eqz v0, :cond_3

    .line 38
    if-eqz v3, :cond_3

    .line 40
    iput-boolean v2, p0, Lio/reactivex/internal/operators/observable/v$b;->h:Z

    .line 42
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$b;->a:Lio/reactivex/i0;

    .line 44
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 47
    return-void

    .line 48
    :cond_3
    if-nez v3, :cond_4

    .line 50
    :try_start_1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$b;->b:Lqb/o;

    .line 52
    invoke-interface {v0, v1}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    move-result-object v0

    .line 56
    const-string v1, "The mapper returned a null ObservableSource"

    .line 58
    invoke-static {v0, v1}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 61
    check-cast v0, Lio/reactivex/g0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 63
    iput-boolean v2, p0, Lio/reactivex/internal/operators/observable/v$b;->g:Z

    .line 65
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/v$b;->c:Lio/reactivex/internal/operators/observable/v$b$a;

    .line 67
    invoke-interface {v0, v1}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 70
    goto :goto_1

    .line 71
    :catchall_0
    move-exception v0

    .line 72
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 75
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$b;->dispose()V

    .line 78
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/v$b;->e:Lrb/o;

    .line 80
    invoke-interface {v1}, Lrb/o;->clear()V

    .line 83
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/v$b;->a:Lio/reactivex/i0;

    .line 85
    invoke-interface {v1, v0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 88
    return-void

    .line 89
    :catchall_1
    move-exception v0

    .line 90
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 93
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$b;->dispose()V

    .line 96
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/v$b;->e:Lrb/o;

    .line 98
    invoke-interface {v1}, Lrb/o;->clear()V

    .line 101
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/v$b;->a:Lio/reactivex/i0;

    .line 103
    invoke-interface {v1, v0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 106
    return-void

    .line 107
    :cond_4
    :goto_1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 110
    move-result v0

    .line 111
    if-nez v0, :cond_0

    .line 113
    :goto_2
    return-void
.end method

.method b()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->g:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$b;->a()V

    .line 7
    return-void
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->h:Z

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$b;->c:Lio/reactivex/internal/operators/observable/v$b$a;

    .line 6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    invoke-static {v0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 12
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$b;->f:Lio/reactivex/disposables/c;

    .line 14
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 17
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$b;->e:Lrb/o;

    .line 25
    invoke-interface {v0}, Lrb/o;->clear()V

    .line 28
    :cond_0
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->h:Z

    .line 3
    return v0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->i:Z

    .line 9
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$b;->a()V

    .line 12
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 8
    return-void

    .line 9
    :cond_0
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->i:Z

    .line 12
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$b;->dispose()V

    .line 15
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$b;->a:Lio/reactivex/i0;

    .line 17
    invoke-interface {v0, p1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 20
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
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$b;->i:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget v0, p0, Lio/reactivex/internal/operators/observable/v$b;->j:I

    .line 8
    if-nez v0, :cond_1

    .line 10
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$b;->e:Lrb/o;

    .line 12
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 15
    :cond_1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$b;->a()V

    .line 18
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$b;->f:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$b;->f:Lio/reactivex/disposables/c;

    .line 11
    instance-of v0, p1, Lrb/j;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    check-cast p1, Lrb/j;

    .line 17
    const/4 v0, 0x3

    .line 18
    invoke-interface {p1, v0}, Lrb/k;->e(I)I

    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x1

    .line 23
    if-ne v0, v1, :cond_0

    .line 25
    iput v0, p0, Lio/reactivex/internal/operators/observable/v$b;->j:I

    .line 27
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$b;->e:Lrb/o;

    .line 29
    iput-boolean v1, p0, Lio/reactivex/internal/operators/observable/v$b;->i:Z

    .line 31
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/v$b;->a:Lio/reactivex/i0;

    .line 33
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 36
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$b;->a()V

    .line 39
    return-void

    .line 40
    :cond_0
    const/4 v1, 0x2

    .line 41
    if-ne v0, v1, :cond_1

    .line 43
    iput v0, p0, Lio/reactivex/internal/operators/observable/v$b;->j:I

    .line 45
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$b;->e:Lrb/o;

    .line 47
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/v$b;->a:Lio/reactivex/i0;

    .line 49
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 52
    return-void

    .line 53
    :cond_1
    new-instance p1, Lio/reactivex/internal/queue/c;

    .line 55
    iget v0, p0, Lio/reactivex/internal/operators/observable/v$b;->d:I

    .line 57
    invoke-direct {p1, v0}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 60
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$b;->e:Lrb/o;

    .line 62
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/v$b;->a:Lio/reactivex/i0;

    .line 64
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 67
    :cond_2
    return-void
.end method
