.class final Lio/reactivex/internal/operators/observable/v$a;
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
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/reactivex/internal/operators/observable/v$a$a;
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
.field private static final m:J = -0x6077449f877ccfe7L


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
            "Lio/reactivex/g0<",
            "+TR;>;>;"
        }
    .end annotation
.end field

.field final c:I

.field final d:Lio/reactivex/internal/util/c;

.field final e:Lio/reactivex/internal/operators/observable/v$a$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/observable/v$a$a<",
            "TR;>;"
        }
    .end annotation
.end field

.field final f:Z

.field g:Lrb/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lrb/o<",
            "TT;>;"
        }
    .end annotation
.end field

.field h:Lio/reactivex/disposables/c;

.field volatile i:Z

.field volatile j:Z

.field volatile k:Z

.field l:I


# direct methods
.method constructor <init>(Lio/reactivex/i0;Lqb/o;IZ)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/i0<",
            "-TR;>;",
            "Lqb/o<",
            "-TT;+",
            "Lio/reactivex/g0<",
            "+TR;>;>;IZ)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    .line 4
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$a;->a:Lio/reactivex/i0;

    .line 6
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/v$a;->b:Lqb/o;

    .line 8
    iput p3, p0, Lio/reactivex/internal/operators/observable/v$a;->c:I

    .line 10
    iput-boolean p4, p0, Lio/reactivex/internal/operators/observable/v$a;->f:Z

    .line 12
    new-instance p2, Lio/reactivex/internal/util/c;

    .line 14
    invoke-direct {p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 17
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/v$a;->d:Lio/reactivex/internal/util/c;

    .line 19
    new-instance p2, Lio/reactivex/internal/operators/observable/v$a$a;

    .line 21
    invoke-direct {p2, p1, p0}, Lio/reactivex/internal/operators/observable/v$a$a;-><init>(Lio/reactivex/i0;Lio/reactivex/internal/operators/observable/v$a;)V

    .line 24
    iput-object p2, p0, Lio/reactivex/internal/operators/observable/v$a;->e:Lio/reactivex/internal/operators/observable/v$a$a;

    .line 26
    return-void
.end method


# virtual methods
.method a()V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_3

    .line 9
    :cond_0
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$a;->a:Lio/reactivex/i0;

    .line 11
    iget-object v1, p0, Lio/reactivex/internal/operators/observable/v$a;->g:Lrb/o;

    .line 13
    iget-object v2, p0, Lio/reactivex/internal/operators/observable/v$a;->d:Lio/reactivex/internal/util/c;

    .line 15
    :cond_1
    :goto_0
    iget-boolean v3, p0, Lio/reactivex/internal/operators/observable/v$a;->i:Z

    .line 17
    if-nez v3, :cond_8

    .line 19
    iget-boolean v3, p0, Lio/reactivex/internal/operators/observable/v$a;->k:Z

    .line 21
    if-eqz v3, :cond_2

    .line 23
    invoke-interface {v1}, Lrb/o;->clear()V

    .line 26
    return-void

    .line 27
    :cond_2
    iget-boolean v3, p0, Lio/reactivex/internal/operators/observable/v$a;->f:Z

    .line 29
    const/4 v4, 0x1

    .line 30
    if-nez v3, :cond_3

    .line 32
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Ljava/lang/Throwable;

    .line 38
    if-eqz v3, :cond_3

    .line 40
    invoke-interface {v1}, Lrb/o;->clear()V

    .line 43
    iput-boolean v4, p0, Lio/reactivex/internal/operators/observable/v$a;->k:Z

    .line 45
    invoke-static {v2}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 48
    move-result-object v1

    .line 49
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 52
    return-void

    .line 53
    :cond_3
    iget-boolean v3, p0, Lio/reactivex/internal/operators/observable/v$a;->j:Z

    .line 55
    :try_start_0
    invoke-interface {v1}, Lrb/o;->poll()Ljava/lang/Object;

    .line 58
    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 59
    if-nez v5, :cond_4

    .line 61
    move v6, v4

    .line 62
    goto :goto_1

    .line 63
    :cond_4
    const/4 v6, 0x0

    .line 64
    :goto_1
    if-eqz v3, :cond_6

    .line 66
    if-eqz v6, :cond_6

    .line 68
    iput-boolean v4, p0, Lio/reactivex/internal/operators/observable/v$a;->k:Z

    .line 70
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 73
    invoke-static {v2}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 76
    move-result-object v1

    .line 77
    if-eqz v1, :cond_5

    .line 79
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 82
    goto/16 :goto_3

    .line 84
    :cond_5
    invoke-interface {v0}, Lio/reactivex/i0;->onComplete()V

    .line 87
    goto :goto_3

    .line 88
    :cond_6
    if-nez v6, :cond_8

    .line 90
    :try_start_1
    iget-object v3, p0, Lio/reactivex/internal/operators/observable/v$a;->b:Lqb/o;

    .line 92
    invoke-interface {v3, v5}, Lqb/o;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object v3

    .line 96
    const-string v5, "The mapper returned a null ObservableSource"

    .line 98
    invoke-static {v3, v5}, Lio/reactivex/internal/functions/b;->g(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 101
    check-cast v3, Lio/reactivex/g0;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 103
    instance-of v5, v3, Ljava/util/concurrent/Callable;

    .line 105
    if-eqz v5, :cond_7

    .line 107
    :try_start_2
    check-cast v3, Ljava/util/concurrent/Callable;

    .line 109
    invoke-interface {v3}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    .line 112
    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 113
    if-eqz v3, :cond_1

    .line 115
    iget-boolean v4, p0, Lio/reactivex/internal/operators/observable/v$a;->k:Z

    .line 117
    if-nez v4, :cond_1

    .line 119
    invoke-interface {v0, v3}, Lio/reactivex/i0;->onNext(Ljava/lang/Object;)V

    .line 122
    goto :goto_0

    .line 123
    :catchall_0
    move-exception v3

    .line 124
    invoke-static {v3}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 127
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 130
    invoke-static {v2, v3}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 133
    goto :goto_0

    .line 134
    :cond_7
    iput-boolean v4, p0, Lio/reactivex/internal/operators/observable/v$a;->i:Z

    .line 136
    iget-object v4, p0, Lio/reactivex/internal/operators/observable/v$a;->e:Lio/reactivex/internal/operators/observable/v$a$a;

    .line 138
    invoke-interface {v3, v4}, Lio/reactivex/g0;->b(Lio/reactivex/i0;)V

    .line 141
    goto :goto_2

    .line 142
    :catchall_1
    move-exception v3

    .line 143
    invoke-static {v3}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 146
    iput-boolean v4, p0, Lio/reactivex/internal/operators/observable/v$a;->k:Z

    .line 148
    iget-object v4, p0, Lio/reactivex/internal/operators/observable/v$a;->h:Lio/reactivex/disposables/c;

    .line 150
    invoke-interface {v4}, Lio/reactivex/disposables/c;->dispose()V

    .line 153
    invoke-interface {v1}, Lrb/o;->clear()V

    .line 156
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 159
    invoke-static {v2, v3}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 162
    invoke-static {v2}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 165
    move-result-object v1

    .line 166
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 169
    return-void

    .line 170
    :catchall_2
    move-exception v1

    .line 171
    invoke-static {v1}, Lio/reactivex/exceptions/a;->b(Ljava/lang/Throwable;)V

    .line 174
    iput-boolean v4, p0, Lio/reactivex/internal/operators/observable/v$a;->k:Z

    .line 176
    iget-object v3, p0, Lio/reactivex/internal/operators/observable/v$a;->h:Lio/reactivex/disposables/c;

    .line 178
    invoke-interface {v3}, Lio/reactivex/disposables/c;->dispose()V

    .line 181
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 184
    invoke-static {v2, v1}, Lio/reactivex/internal/util/k;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Throwable;)Z

    .line 187
    invoke-static {v2}, Lio/reactivex/internal/util/k;->c(Ljava/util/concurrent/atomic/AtomicReference;)Ljava/lang/Throwable;

    .line 190
    move-result-object v1

    .line 191
    invoke-interface {v0, v1}, Lio/reactivex/i0;->onError(Ljava/lang/Throwable;)V

    .line 194
    return-void

    .line 195
    :cond_8
    :goto_2
    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    .line 198
    move-result v3

    .line 199
    if-nez v3, :cond_1

    .line 201
    :goto_3
    return-void
.end method

.method public dispose()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$a;->k:Z

    .line 4
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$a;->h:Lio/reactivex/disposables/c;

    .line 6
    invoke-interface {v0}, Lio/reactivex/disposables/c;->dispose()V

    .line 9
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$a;->e:Lio/reactivex/internal/operators/observable/v$a$a;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {v0}, Lio/reactivex/internal/disposables/d;->a(Ljava/util/concurrent/atomic/AtomicReference;)Z

    .line 17
    return-void
.end method

.method public isDisposed()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$a;->k:Z

    .line 3
    return v0
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput-boolean v0, p0, Lio/reactivex/internal/operators/observable/v$a;->j:Z

    .line 4
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$a;->a()V

    .line 7
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$a;->d:Lio/reactivex/internal/util/c;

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
    iput-boolean p1, p0, Lio/reactivex/internal/operators/observable/v$a;->j:Z

    .line 15
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$a;->a()V

    .line 18
    return-void

    .line 19
    :cond_0
    invoke-static {p1}, Lio/reactivex/plugins/a;->Y(Ljava/lang/Throwable;)V

    .line 22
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
    iget v0, p0, Lio/reactivex/internal/operators/observable/v$a;->l:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$a;->g:Lrb/o;

    .line 7
    invoke-interface {v0, p1}, Lrb/o;->offer(Ljava/lang/Object;)Z

    .line 10
    :cond_0
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$a;->a()V

    .line 13
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/c;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/observable/v$a;->h:Lio/reactivex/disposables/c;

    .line 3
    invoke-static {v0, p1}, Lio/reactivex/internal/disposables/d;->h(Lio/reactivex/disposables/c;Lio/reactivex/disposables/c;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$a;->h:Lio/reactivex/disposables/c;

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
    iput v0, p0, Lio/reactivex/internal/operators/observable/v$a;->l:I

    .line 27
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$a;->g:Lrb/o;

    .line 29
    iput-boolean v1, p0, Lio/reactivex/internal/operators/observable/v$a;->j:Z

    .line 31
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/v$a;->a:Lio/reactivex/i0;

    .line 33
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 36
    invoke-virtual {p0}, Lio/reactivex/internal/operators/observable/v$a;->a()V

    .line 39
    return-void

    .line 40
    :cond_0
    const/4 v1, 0x2

    .line 41
    if-ne v0, v1, :cond_1

    .line 43
    iput v0, p0, Lio/reactivex/internal/operators/observable/v$a;->l:I

    .line 45
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$a;->g:Lrb/o;

    .line 47
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/v$a;->a:Lio/reactivex/i0;

    .line 49
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 52
    return-void

    .line 53
    :cond_1
    new-instance p1, Lio/reactivex/internal/queue/c;

    .line 55
    iget v0, p0, Lio/reactivex/internal/operators/observable/v$a;->c:I

    .line 57
    invoke-direct {p1, v0}, Lio/reactivex/internal/queue/c;-><init>(I)V

    .line 60
    iput-object p1, p0, Lio/reactivex/internal/operators/observable/v$a;->g:Lrb/o;

    .line 62
    iget-object p1, p0, Lio/reactivex/internal/operators/observable/v$a;->a:Lio/reactivex/i0;

    .line 64
    invoke-interface {p1, p0}, Lio/reactivex/i0;->onSubscribe(Lio/reactivex/disposables/c;)V

    .line 67
    :cond_2
    return-void
.end method
