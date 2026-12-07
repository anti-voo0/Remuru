.class final Lio/reactivex/internal/operators/flowable/e$a;
.super Ljava/lang/Object;
.source "BlockingFlowableNext.java"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/flowable/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lio/reactivex/internal/operators/flowable/e$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/internal/operators/flowable/e$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final b:Lorg/reactivestreams/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/u<",
            "+TT;>;"
        }
    .end annotation
.end field

.field private c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private d:Z

.field private e:Z

.field private f:Ljava/lang/Throwable;

.field private g:Z


# direct methods
.method constructor <init>(Lorg/reactivestreams/u;Lio/reactivex/internal/operators/flowable/e$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/u<",
            "+TT;>;",
            "Lio/reactivex/internal/operators/flowable/e$b<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->d:Z

    .line 7
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->e:Z

    .line 9
    iput-object p1, p0, Lio/reactivex/internal/operators/flowable/e$a;->b:Lorg/reactivestreams/u;

    .line 11
    iput-object p2, p0, Lio/reactivex/internal/operators/flowable/e$a;->a:Lio/reactivex/internal/operators/flowable/e$b;

    .line 13
    return-void
.end method

.method private a()Z
    .locals 4

    .prologue
    .line 1
    :try_start_0
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->g:Z

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    iput-boolean v1, p0, Lio/reactivex/internal/operators/flowable/e$a;->g:Z

    .line 8
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->a:Lio/reactivex/internal/operators/flowable/e$b;

    .line 10
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/e$b;->e()V

    .line 13
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->b:Lorg/reactivestreams/u;

    .line 15
    invoke-static {v0}, Lio/reactivex/l;->fromPublisher(Lorg/reactivestreams/u;)Lio/reactivex/l;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Lio/reactivex/l;->materialize()Lio/reactivex/l;

    .line 22
    move-result-object v0

    .line 23
    iget-object v2, p0, Lio/reactivex/internal/operators/flowable/e$a;->a:Lio/reactivex/internal/operators/flowable/e$b;

    .line 25
    invoke-virtual {v0, v2}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 28
    goto :goto_0

    .line 29
    :catch_0
    move-exception v0

    .line 30
    goto :goto_1

    .line 31
    :cond_0
    :goto_0
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->a:Lio/reactivex/internal/operators/flowable/e$b;

    .line 33
    invoke-virtual {v0}, Lio/reactivex/internal/operators/flowable/e$b;->f()Lio/reactivex/a0;

    .line 36
    move-result-object v0

    .line 37
    invoke-virtual {v0}, Lio/reactivex/a0;->h()Z

    .line 40
    move-result v2

    .line 41
    const/4 v3, 0x0

    .line 42
    if-eqz v2, :cond_1

    .line 44
    iput-boolean v3, p0, Lio/reactivex/internal/operators/flowable/e$a;->e:Z

    .line 46
    invoke-virtual {v0}, Lio/reactivex/a0;->e()Ljava/lang/Object;

    .line 49
    move-result-object v0

    .line 50
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->c:Ljava/lang/Object;

    .line 52
    return v1

    .line 53
    :cond_1
    iput-boolean v3, p0, Lio/reactivex/internal/operators/flowable/e$a;->d:Z

    .line 55
    invoke-virtual {v0}, Lio/reactivex/a0;->f()Z

    .line 58
    move-result v1

    .line 59
    if-eqz v1, :cond_2

    .line 61
    return v3

    .line 62
    :cond_2
    invoke-virtual {v0}, Lio/reactivex/a0;->g()Z

    .line 65
    move-result v1

    .line 66
    if-eqz v1, :cond_3

    .line 68
    invoke-virtual {v0}, Lio/reactivex/a0;->d()Ljava/lang/Throwable;

    .line 71
    move-result-object v0

    .line 72
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->f:Ljava/lang/Throwable;

    .line 74
    invoke-static {v0}, Lio/reactivex/internal/util/k;->f(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 77
    move-result-object v0

    .line 78
    throw v0

    .line 79
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 81
    const-string v1, "Should not reach here"

    .line 83
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 86
    throw v0
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    .line 87
    :goto_1
    iget-object v1, p0, Lio/reactivex/internal/operators/flowable/e$a;->a:Lio/reactivex/internal/operators/flowable/e$b;

    .line 89
    invoke-virtual {v1}, Lio/reactivex/subscribers/b;->dispose()V

    .line 92
    iput-object v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->f:Ljava/lang/Throwable;

    .line 94
    invoke-static {v0}, Lio/reactivex/internal/util/k;->f(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 97
    move-result-object v0

    .line 98
    throw v0
.end method


# virtual methods
.method public hasNext()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->f:Ljava/lang/Throwable;

    .line 3
    if-nez v0, :cond_3

    .line 5
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->d:Z

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    return v1

    .line 11
    :cond_0
    iget-boolean v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->e:Z

    .line 13
    if-eqz v0, :cond_2

    .line 15
    invoke-direct {p0}, Lio/reactivex/internal/operators/flowable/e$a;->a()Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_1

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    return v1

    .line 23
    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 24
    return v0

    .line 25
    :cond_3
    invoke-static {v0}, Lio/reactivex/internal/util/k;->f(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 28
    move-result-object v0

    .line 29
    throw v0
.end method

.method public next()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->f:Ljava/lang/Throwable;

    .line 3
    if-nez v0, :cond_1

    .line 5
    invoke-virtual {p0}, Lio/reactivex/internal/operators/flowable/e$a;->hasNext()Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    iput-boolean v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->e:Z

    .line 14
    iget-object v0, p0, Lio/reactivex/internal/operators/flowable/e$a;->c:Ljava/lang/Object;

    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 19
    const-string v1, "No more elements"

    .line 21
    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    .line 24
    throw v0

    .line 25
    :cond_1
    invoke-static {v0}, Lio/reactivex/internal/util/k;->f(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 28
    move-result-object v0

    .line 29
    throw v0
.end method

.method public remove()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "Read only iterator"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method
