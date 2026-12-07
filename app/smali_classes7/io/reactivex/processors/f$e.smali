.class final Lio/reactivex/processors/f$e;
.super Ljava/lang/Object;
.source "ReplayProcessor.java"

# interfaces
.implements Lio/reactivex/processors/f$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/processors/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lio/reactivex/processors/f$b<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final a:I

.field b:I

.field volatile c:Lio/reactivex/processors/f$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/processors/f$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field d:Lio/reactivex/processors/f$a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/processors/f$a<",
            "TT;>;"
        }
    .end annotation
.end field

.field e:Ljava/lang/Throwable;

.field volatile f:Z


# direct methods
.method constructor <init>(I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "maxSize"

    .line 6
    invoke-static {p1, v0}, Lio/reactivex/internal/functions/b;->h(ILjava/lang/String;)I

    .line 9
    iput p1, p0, Lio/reactivex/processors/f$e;->a:I

    .line 11
    new-instance p1, Lio/reactivex/processors/f$a;

    .line 13
    const/4 v0, 0x0

    .line 14
    invoke-direct {p1, v0}, Lio/reactivex/processors/f$a;-><init>(Ljava/lang/Object;)V

    .line 17
    iput-object p1, p0, Lio/reactivex/processors/f$e;->d:Lio/reactivex/processors/f$a;

    .line 19
    iput-object p1, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 21
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 3
    iget-object v0, v0, Lio/reactivex/processors/f$a;->a:Ljava/lang/Object;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    new-instance v0, Lio/reactivex/processors/f$a;

    .line 9
    const/4 v1, 0x0

    .line 10
    invoke-direct {v0, v1}, Lio/reactivex/processors/f$a;-><init>(Ljava/lang/Object;)V

    .line 13
    iget-object v1, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 15
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 18
    move-result-object v1

    .line 19
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->lazySet(Ljava/lang/Object;)V

    .line 22
    iput-object v0, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 24
    :cond_0
    return-void
.end method

.method public b()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lio/reactivex/processors/f$e;->a()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lio/reactivex/processors/f$e;->f:Z

    .line 7
    return-void
.end method

.method public c(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lio/reactivex/processors/f$a;

    .line 3
    invoke-direct {v0, p1}, Lio/reactivex/processors/f$a;-><init>(Ljava/lang/Object;)V

    .line 6
    iget-object p1, p0, Lio/reactivex/processors/f$e;->d:Lio/reactivex/processors/f$a;

    .line 8
    iput-object v0, p0, Lio/reactivex/processors/f$e;->d:Lio/reactivex/processors/f$a;

    .line 10
    iget v1, p0, Lio/reactivex/processors/f$e;->b:I

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    iput v1, p0, Lio/reactivex/processors/f$e;->b:I

    .line 16
    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 19
    invoke-virtual {p0}, Lio/reactivex/processors/f$e;->f()V

    .line 22
    return-void
.end method

.method public d([Ljava/lang/Object;)[Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([TT;)[TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    move-object v2, v0

    .line 5
    move v3, v1

    .line 6
    :goto_0
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 9
    move-result-object v2

    .line 10
    check-cast v2, Lio/reactivex/processors/f$a;

    .line 12
    if-nez v2, :cond_3

    .line 14
    array-length v2, p1

    .line 15
    if-ge v2, v3, :cond_0

    .line 17
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    move-result-object p1

    .line 21
    invoke-virtual {p1}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    .line 24
    move-result-object p1

    .line 25
    invoke-static {p1, v3}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;I)Ljava/lang/Object;

    .line 28
    move-result-object p1

    .line 29
    check-cast p1, [Ljava/lang/Object;

    .line 31
    :cond_0
    :goto_1
    if-ge v1, v3, :cond_1

    .line 33
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lio/reactivex/processors/f$a;

    .line 39
    iget-object v2, v0, Lio/reactivex/processors/f$a;->a:Ljava/lang/Object;

    .line 41
    aput-object v2, p1, v1

    .line 43
    add-int/lit8 v1, v1, 0x1

    .line 45
    goto :goto_1

    .line 46
    :cond_1
    array-length v0, p1

    .line 47
    if-le v0, v3, :cond_2

    .line 49
    const/4 v0, 0x0

    .line 50
    aput-object v0, p1, v3

    .line 52
    :cond_2
    return-object p1

    .line 53
    :cond_3
    add-int/lit8 v3, v3, 0x1

    .line 55
    goto :goto_0
.end method

.method public e(Lio/reactivex/processors/f$c;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/processors/f$c<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    goto/16 :goto_3

    .line 9
    :cond_0
    iget-object v0, p1, Lio/reactivex/processors/f$c;->a:Lorg/reactivestreams/v;

    .line 11
    iget-object v1, p1, Lio/reactivex/processors/f$c;->c:Ljava/lang/Object;

    .line 13
    check-cast v1, Lio/reactivex/processors/f$a;

    .line 15
    if-nez v1, :cond_1

    .line 17
    iget-object v1, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 19
    :cond_1
    iget-wide v2, p1, Lio/reactivex/processors/f$c;->f:J

    .line 21
    const/4 v4, 0x1

    .line 22
    move v5, v4

    .line 23
    :cond_2
    iget-object v6, p1, Lio/reactivex/processors/f$c;->d:Ljava/util/concurrent/atomic/AtomicLong;

    .line 25
    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicLong;->get()J

    .line 28
    move-result-wide v6

    .line 29
    :goto_0
    cmp-long v8, v2, v6

    .line 31
    const/4 v9, 0x0

    .line 32
    if-eqz v8, :cond_8

    .line 34
    iget-boolean v10, p1, Lio/reactivex/processors/f$c;->e:Z

    .line 36
    if-eqz v10, :cond_3

    .line 38
    iput-object v9, p1, Lio/reactivex/processors/f$c;->c:Ljava/lang/Object;

    .line 40
    return-void

    .line 41
    :cond_3
    iget-boolean v10, p0, Lio/reactivex/processors/f$e;->f:Z

    .line 43
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 46
    move-result-object v11

    .line 47
    check-cast v11, Lio/reactivex/processors/f$a;

    .line 49
    if-nez v11, :cond_4

    .line 51
    move v12, v4

    .line 52
    goto :goto_1

    .line 53
    :cond_4
    const/4 v12, 0x0

    .line 54
    :goto_1
    if-eqz v10, :cond_6

    .line 56
    if-eqz v12, :cond_6

    .line 58
    iput-object v9, p1, Lio/reactivex/processors/f$c;->c:Ljava/lang/Object;

    .line 60
    iput-boolean v4, p1, Lio/reactivex/processors/f$c;->e:Z

    .line 62
    iget-object p1, p0, Lio/reactivex/processors/f$e;->e:Ljava/lang/Throwable;

    .line 64
    if-nez p1, :cond_5

    .line 66
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V

    .line 69
    return-void

    .line 70
    :cond_5
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 73
    return-void

    .line 74
    :cond_6
    if-eqz v12, :cond_7

    .line 76
    goto :goto_2

    .line 77
    :cond_7
    iget-object v1, v11, Lio/reactivex/processors/f$a;->a:Ljava/lang/Object;

    .line 79
    invoke-interface {v0, v1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 82
    const-wide/16 v8, 0x1

    .line 84
    add-long/2addr v2, v8

    .line 85
    move-object v1, v11

    .line 86
    goto :goto_0

    .line 87
    :cond_8
    :goto_2
    if-nez v8, :cond_b

    .line 89
    iget-boolean v6, p1, Lio/reactivex/processors/f$c;->e:Z

    .line 91
    if-eqz v6, :cond_9

    .line 93
    iput-object v9, p1, Lio/reactivex/processors/f$c;->c:Ljava/lang/Object;

    .line 95
    return-void

    .line 96
    :cond_9
    iget-boolean v6, p0, Lio/reactivex/processors/f$e;->f:Z

    .line 98
    if-eqz v6, :cond_b

    .line 100
    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 103
    move-result-object v6

    .line 104
    if-nez v6, :cond_b

    .line 106
    iput-object v9, p1, Lio/reactivex/processors/f$c;->c:Ljava/lang/Object;

    .line 108
    iput-boolean v4, p1, Lio/reactivex/processors/f$c;->e:Z

    .line 110
    iget-object p1, p0, Lio/reactivex/processors/f$e;->e:Ljava/lang/Throwable;

    .line 112
    if-nez p1, :cond_a

    .line 114
    invoke-interface {v0}, Lorg/reactivestreams/v;->onComplete()V

    .line 117
    return-void

    .line 118
    :cond_a
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onError(Ljava/lang/Throwable;)V

    .line 121
    return-void

    .line 122
    :cond_b
    iput-object v1, p1, Lio/reactivex/processors/f$c;->c:Ljava/lang/Object;

    .line 124
    iput-wide v2, p1, Lio/reactivex/processors/f$c;->f:J

    .line 126
    neg-int v5, v5

    .line 127
    invoke-virtual {p1, v5}, Ljava/util/concurrent/atomic/AtomicInteger;->addAndGet(I)I

    .line 130
    move-result v5

    .line 131
    if-nez v5, :cond_2

    .line 133
    :goto_3
    return-void
.end method

.method public error(Ljava/lang/Throwable;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lio/reactivex/processors/f$e;->e:Ljava/lang/Throwable;

    .line 3
    invoke-virtual {p0}, Lio/reactivex/processors/f$e;->a()V

    .line 6
    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lio/reactivex/processors/f$e;->f:Z

    .line 9
    return-void
.end method

.method f()V
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lio/reactivex/processors/f$e;->b:I

    .line 3
    iget v1, p0, Lio/reactivex/processors/f$e;->a:I

    .line 5
    if-le v0, v1, :cond_0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    iput v0, p0, Lio/reactivex/processors/f$e;->b:I

    .line 11
    iget-object v0, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 13
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lio/reactivex/processors/f$a;

    .line 19
    iput-object v0, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 21
    :cond_0
    return-void
.end method

.method public getError()Ljava/lang/Throwable;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/f$e;->e:Ljava/lang/Throwable;

    .line 3
    return-object v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 3
    :goto_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Lio/reactivex/processors/f$a;

    .line 9
    if-nez v1, :cond_0

    .line 11
    iget-object v0, v0, Lio/reactivex/processors/f$a;->a:Ljava/lang/Object;

    .line 13
    return-object v0

    .line 14
    :cond_0
    move-object v0, v1

    .line 15
    goto :goto_0
.end method

.method public isDone()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lio/reactivex/processors/f$e;->f:Z

    .line 3
    return v0
.end method

.method public size()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/processors/f$e;->c:Lio/reactivex/processors/f$a;

    .line 3
    const/4 v1, 0x0

    .line 4
    :goto_0
    const v2, 0x7fffffff

    .line 7
    if-eq v1, v2, :cond_1

    .line 9
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Lio/reactivex/processors/f$a;

    .line 15
    if-nez v0, :cond_0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    :goto_1
    return v1
.end method
