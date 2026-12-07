.class final Lio/reactivex/internal/operators/observable/n4$a;
.super Ljava/util/concurrent/atomic/AtomicInteger;
.source "ObservableZip.java"

# interfaces
.implements Lio/reactivex/disposables/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/observable/n4;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        "R:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Lio/reactivex/disposables/c;"
    }
.end annotation


# static fields
.field private static final g:J = 0x296842a962149c03L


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
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;"
        }
    .end annotation
.end field

.field final c:[Lio/reactivex/internal/operators/observable/n4$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lio/reactivex/internal/operators/observable/n4$b<",
            "TT;TR;>;"
        }
    .end annotation
.end field

.field final d:[Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TT;"
        }
    .end annotation
.end field

.field final e:Z

.field volatile f:Z


# direct methods
.method constructor <init>(Lio/reactivex/i0;Lqb/o;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TR;>;",
            "Lqb/o<",
            "-[",
            "Ljava/lang/Object;",
            "+TR;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/n4$a;->a:Lio/reactivex/i0;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/n4$a;->b:Lqb/o;

    .line 8
    new-array p1, p3, [Lio/reactivex/internal/operators/observable/n4$b;

    .line 10
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/n4$a;->c:[Lio/reactivex/internal/operators/observable/n4$b;

    .line 12
    new-array p1, p3, [Ljava/lang/Object;

    .line 14
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/n4$a;->d:[Ljava/lang/Object;

    .line 16
    iput-boolean p4, p0, Lio/reactivex/internal/operators/observable/n4$a;->e:Z

    .line 18
    return-void
.end method


# virtual methods
.method a()V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/n4$a;->d()V

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/n4$a;->b()V

    .line 7
    return-void
.end method

.method b()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/n4$a;->c:[Lio/reactivex/internal/operators/observable/n4$b;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    aget-object v3, v0, v2

    .line 9
    invoke-virtual {v3}, Lio/reactivex/internal/operators/observable/n4$b;->a()V

    .line 12
    add-int/lit8 v2, v2, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    return-void
.end method

.method c(ZZLio/reactivex/i0;ZLio/reactivex/internal/operators/observable/n4$b;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lio/reactivex/i0<",
            "-TR;>;Z",
            "Lio/reactivex/internal/operators/observable/n4$b<",
            "**>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/n4$a;->f:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/n4$a;->a()V

    .line 9
    return v1

    .line 10
    :cond_0
    if-eqz p1, :cond_4

    .line 12
    if-eqz p4, :cond_2

    .line 14
    if-eqz p2, :cond_4

    .line 16
    iget-object p1, p5, Lio/reactivex/internal/operators/observable/n4$b;->d:Ljava/lang/Throwable;

    .line 18
    iput-boolean v1, p0, Lio/reactivex/internal/operators/observable/n4$a;->f:Z

    .line 20
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/n4$a;->a()V

    .line 23
    if-eqz p1, :cond_1

    .line 25
    invoke-interface {p3, p1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    invoke-interface {p3}, Lio/reactivex/i0;->onComplete()V

    .line 32
    :goto_0
    return v1

    .line 33
    :cond_2
    iget-object p1, p5, Lio/reactivex/internal/operators/observable/n4$b;->d:Ljava/lang/Throwable;

    .line 35
    if-eqz p1, :cond_3

    .line 37
    iput-boolean v1, p0, Lio/reactivex/internal/operators/observable/n4$a;->f:Z

    .line 39
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/n4$a;->a()V

    .line 42
    invoke-interface {p3, p1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 45
    return v1

    .line 46
    :cond_3
    if-eqz p2, :cond_4

    .line 48
    iput-boolean v1, p0, Lio/reactivex/internal/operators/observable/n4$a;->f:Z

    .line 50
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/n4$a;->a()V

    .line 53
    invoke-interface {p3}, Lio/reactivex/i0;->onComplete()V

    .line 56
    return v1

    .line 57
    :cond_4
    const/4 p1, 0x0

    .line 58
    return p1
.end method

.method d()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/n4$a;->c:[Lio/reactivex/internal/operators/observable/n4$b;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    :goto_0
    if-ge v2, v1, :cond_0

    .line 7
    aget-object v3, v0, v2

    .line 9
    iget-object v3, v3, Lio/reactivex/internal/operators/observable/n4$b;->b:Lio/reactivex/internal/queue/c;

    .line 11
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->clear()V

    .line 14
    add-int/lit8 v2, v2, 0x1

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    return-void
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/n4$a;->f:Z

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/n4$a;->f:Z

    .line 8
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/n4$a;->b()V

    .line 11
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/n4$a;->d()V

    .line 20
    :cond_0
    return-void
.end method

.method public e()V
    .locals 16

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
    goto :goto_4

    .line 10
    :cond_0
    iget-object v0, v1, Lio/reactivex/internal/operators/observable/n4$a;->c:[Lio/reactivex/internal/operators/observable/n4$b;

    .line 12
    iget-object v4, v1, Lio/reactivex/internal/operators/observable/n4$a;->a:Lio/reactivex/i0;

    .line 14
    iget-object v7, v1, Lio/reactivex/internal/operators/observable/n4$a;->d:[Ljava/lang/Object;

    .line 16
    iget-boolean v5, v1, Lio/reactivex/internal/operators/observable/n4$a;->e:Z

    .line 18
    const/4 v8, 0x1

    .line 19
    move v9, v8

    .line 20
    :cond_1
    :goto_0
    array-length v10, v0

    .line 21
    const/4 v11, 0x0

    .line 22
    move v12, v11

    .line 23
    move v13, v12

    .line 24
    move v14, v13

    .line 25
    :goto_1
    if-ge v12, v10, :cond_7

    .line 27
    aget-object v6, v0, v12

    .line 29
    aget-object v2, v7, v14

    .line 31
    if-nez v2, :cond_5

    .line 33
    iget-boolean v2, v6, Lio/reactivex/internal/operators/observable/n4$b;->c:Z

    .line 35
    iget-object v3, v6, Lio/reactivex/internal/operators/observable/n4$b;->b:Lio/reactivex/internal/queue/c;

    .line 37
    invoke-virtual {v3}, Lio/reactivex/internal/queue/c;->poll()Ljava/lang/Object;

    .line 40
    move-result-object v15

    .line 41
    if-nez v15, :cond_2

    .line 43
    move v3, v8

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    move v3, v11

    .line 46
    :goto_2
    invoke-virtual/range {v1 .. v6}, Lio/reactivex/internal/operators/observable/n4$a;->c(ZZLio/reactivex/i0;ZLio/reactivex/internal/operators/observable/n4$b;)Z

    .line 49
    move-result v2

    .line 50
    if-eqz v2, :cond_3

    .line 52
    goto :goto_4

    .line 53
    :cond_3
    if-nez v3, :cond_4

    .line 55
    aput-object v15, v7, v14

    .line 57
    goto :goto_3

    .line 58
    :cond_4
    add-int/lit8 v13, v13, 0x1

    .line 60
    goto :goto_3

    .line 61
    :cond_5
    iget-boolean v2, v6, Lio/reactivex/internal/operators/observable/n4$b;->c:Z

    .line 63
    if-eqz v2, :cond_6

    .line 65
    if-nez v5, :cond_6

    .line 67
    iget-object v2, v6, Lio/reactivex/internal/operators/observable/n4$b;->d:Ljava/lang/Throwable;

    .line 69
    if-eqz v2, :cond_6

    .line 71
    iput-boolean v8, v1, Lio/reactivex/internal/operators/observable/n4$a;->f:Z

    .line 73
    invoke-virtual {v1}, Lio/reactivex/internal/operators/observable/n4$a;->a()V

    .line 76
    invoke-interface {v4, v2}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 79
    return-void

    .line 80
    :cond_6
    :goto_3
    add-int/lit8 v14, v14, 0x1

    .line 82
    add-int/lit8 v12, v12, 0x1

    .line 84
    goto :goto_1

    .line 85
    :cond_7
    if-eqz v13, :cond_8

    .line 87
    neg-int v2, v9

    .line 88
    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 91
    move-result v9

    .line 92
    if-nez v9, :cond_1

    .line 94
    :goto_4
    return-void

    .line 95
    :cond_8
    :try_start_0
    iget-object v2, v1, Lio/reactivex/internal/operators/observable/n4$a;->b:Lqb/o;

    .line 97
    invoke-virtual {v7}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 100
    move-result-object v3

    .line 101
    invoke-interface {v2, v3}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 104
    move-result-object v2

    .line 105
    const-string v3, "The zipper returned a null value"

    .line 107
    invoke-static {v2, v3}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    invoke-interface {v4, v2}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 113
    const/4 v2, 0x0

    .line 114
    invoke-static {v7, v2}, Ljava/util/Arrays;->fill([Ljava/lang/Object;Ljava/lang/Object;)V

    .line 117
    goto :goto_0

    .line 118
    :catchall_0
    move-exception v0

    .line 119
    invoke-static {v0}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 122
    invoke-virtual {v1}, Lio/reactivex/internal/operators/observable/n4$a;->a()V

    .line 125
    invoke-interface {v4, v0}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 128
    return-void
.end method

.method public f([Lio/reactivex/g0;I)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lio/reactivex/g0<",
            "+TT;>;I)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/n4$a;->c:[Lio/reactivex/internal/operators/observable/n4$b;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_0

    .line 8
    new-instance v4, Lio/reactivex/internal/operators/observable/n4$b;

    .line 10
    invoke-direct {v4, p0, p2}, Lio/reactivex/internal/operators/observable/n4$b;-><init>(Lio/reactivex/internal/operators/observable/n4$a;I)V

    .line 13
    aput-object v4, v0, v3

    .line 15
    add-int/lit8 v3, v3, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    invoke-virtual {p0, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->lazySet(I)V

    .line 21
    iget-object p2, p0, Lio/reactivex/internal/operators/observable/n4$a;->a:Lio/reactivex/i0;

    .line 23
    invoke-interface {p2, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 26
    :goto_1
    if-ge v2, v1, :cond_2

    .line 28
    iget-boolean p2, p0, Lio/reactivex/internal/operators/observable/n4$a;->f:Z

    .line 30
    if-eqz p2, :cond_1

    .line 32
    goto :goto_2

    .line 33
    :cond_1
    aget-object p2, p1, v2

    .line 35
    aget-object v3, v0, v2

    .line 37
    invoke-interface {p2, v3}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 40
    add-int/lit8 v2, v2, 0x1

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    :goto_2
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/n4$a;->f:Z

    .line 3
    return v0
.end method
