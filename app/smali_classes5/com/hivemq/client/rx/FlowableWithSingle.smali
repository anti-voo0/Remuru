.class public abstract Lcom/hivemq/client/rx/FlowableWithSingle;
.super Lio/reactivex/l;
.source "FlowableWithSingle.java"

# interfaces
.implements Lcom/hivemq/client/rx/reactivestreams/PublisherWithSingle;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<F:",
        "Ljava/lang/Object;",
        "S:",
        "Ljava/lang/Object;",
        ">",
        "Lio/reactivex/l<",
        "TF;>;",
        "Lcom/hivemq/client/rx/reactivestreams/PublisherWithSingle<",
        "TF;TS;>;"
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic d(Lqb/g;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p1}, Lqb/g;->accept(Ljava/lang/Object;)V

    .line 4
    return-object p1
.end method


# virtual methods
.method public final doOnSingle(Lqb/g;)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lqb/g;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TS;>;)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "Single consumer"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lcom/hivemq/client/rx/a;

    .line 8
    invoke-direct {v0, p1}, Lcom/hivemq/client/rx/a;-><init>(Lqb/g;)V

    .line 11
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->mapSingle(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;)Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final mapBoth(Lqb/o;Lqb/o;)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<FM:",
            "Ljava/lang/Object;",
            "SM:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TF;+TFM;>;",
            "Lqb/o<",
            "-TS;+TSM;>;)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TFM;TSM;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "Flowable mapper"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    const-string v0, "Single mapper"

    .line 8
    invoke-static {p2, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    invoke-static {p0, p1, p2}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->mapBoth(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;Lqb/o;)Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public final mapError(Lqb/o;)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Ljava/lang/Throwable;",
            ">;)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "Mapper"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    new-instance v0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError;

    .line 8
    invoke-direct {v0, p0, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;)V

    .line 11
    return-object v0
.end method

.method public final mapSingle(Lqb/o;)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<SM:",
            "Ljava/lang/Object;",
            ">(",
            "Lqb/o<",
            "-TS;+TSM;>;)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TSM;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->PASS_THROUGH:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    const-string v0, "Single mapper"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-static {p0, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->mapSingle(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;)Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final observeOnBoth(Lio/reactivex/j0;)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 2
    .param p1    # Lio/reactivex/j0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1}, Lcom/hivemq/client/rx/FlowableWithSingle;->observeOnBoth(Lio/reactivex/j0;ZI)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    return-object p1
.end method

.method public final observeOnBoth(Lio/reactivex/j0;Z)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lio/reactivex/j0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            "Z)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 2
    invoke-static {}, Lio/reactivex/l;->bufferSize()I

    move-result v0

    invoke-virtual {p0, p1, p2, v0}, Lcom/hivemq/client/rx/FlowableWithSingle;->observeOnBoth(Lio/reactivex/j0;ZI)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    return-object p1
.end method

.method public final observeOnBoth(Lio/reactivex/j0;ZI)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lio/reactivex/j0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            "ZI)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->FULL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "custom"
    .end annotation

    .prologue
    .line 3
    const-string v0, "Scheduler"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;Lio/reactivex/j0;ZI)V

    return-object v0
.end method

.method public final subscribeBoth(Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/rx/FlowableWithSingleSubscriber<",
            "-TF;-TS;>;)V"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->SPECIAL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 5
    const-string v0, "Subscriber"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBothActual(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V

    return-void
.end method

.method public final subscribeBoth(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber<",
            "-TF;-TS;>;)V"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->SPECIAL:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;

    if-eqz v0, :cond_0

    .line 2
    check-cast p1, Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBoth(Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;)V

    return-void

    .line 3
    :cond_0
    const-string v0, "Subscriber"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/rx/WithSingleStrictSubscriber;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/rx/WithSingleStrictSubscriber;-><init>(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V

    invoke-virtual {p0, v0}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBothActual(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V

    return-void
.end method

.method protected abstract subscribeBothActual(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V
    .param p1    # Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber<",
            "-TF;-TS;>;)V"
        }
    .end annotation
.end method

.method public final subscribeSingleFuture()Ljava/util/concurrent/CompletableFuture;
    .locals 2
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/concurrent/CompletableFuture<",
            "TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;

    invoke-direct {v0, p0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V

    .line 2
    invoke-virtual {v0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;->getFutureBeforeSubscribe()Ljava/util/concurrent/CompletableFuture;

    move-result-object v1

    .line 3
    invoke-virtual {v0}, Lio/reactivex/l;->subscribe()Lio/reactivex/disposables/c;

    return-object v1
.end method

.method public final subscribeSingleFuture(Lorg/reactivestreams/v;)Ljava/util/concurrent/CompletableFuture;
    .locals 2
    .param p1    # Lorg/reactivestreams/v;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TF;>;)",
            "Ljava/util/concurrent/CompletableFuture<",
            "TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 13
    new-instance v0, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;

    invoke-direct {v0, p0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V

    .line 14
    invoke-virtual {v0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;->getFutureBeforeSubscribe()Ljava/util/concurrent/CompletableFuture;

    move-result-object v1

    .line 15
    invoke-virtual {v0, p1}, Lio/reactivex/l;->subscribe(Lorg/reactivestreams/v;)V

    return-object v1
.end method

.method public final subscribeSingleFuture(Lqb/g;)Ljava/util/concurrent/CompletableFuture;
    .locals 2
    .param p1    # Lqb/g;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TF;>;)",
            "Ljava/util/concurrent/CompletableFuture<",
            "TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 4
    new-instance v0, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;

    invoke-direct {v0, p0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;->getFutureBeforeSubscribe()Ljava/util/concurrent/CompletableFuture;

    move-result-object v1

    .line 6
    invoke-virtual {v0, p1}, Lio/reactivex/l;->subscribe(Lqb/g;)Lio/reactivex/disposables/c;

    return-object v1
.end method

.method public final subscribeSingleFuture(Lqb/g;Lqb/g;)Ljava/util/concurrent/CompletableFuture;
    .locals 2
    .param p1    # Lqb/g;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lqb/g;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TF;>;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;)",
            "Ljava/util/concurrent/CompletableFuture<",
            "TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 7
    new-instance v0, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;

    invoke-direct {v0, p0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V

    .line 8
    invoke-virtual {v0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;->getFutureBeforeSubscribe()Ljava/util/concurrent/CompletableFuture;

    move-result-object v1

    .line 9
    invoke-virtual {v0, p1, p2}, Lio/reactivex/l;->subscribe(Lqb/g;Lqb/g;)Lio/reactivex/disposables/c;

    return-object v1
.end method

.method public final subscribeSingleFuture(Lqb/g;Lqb/g;Lqb/a;)Ljava/util/concurrent/CompletableFuture;
    .locals 2
    .param p1    # Lqb/g;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lqb/g;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lqb/a;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/annotations/CheckReturnValue;
    .end annotation

    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqb/g<",
            "-TF;>;",
            "Lqb/g<",
            "-",
            "Ljava/lang/Throwable;",
            ">;",
            "Lqb/a;",
            ")",
            "Ljava/util/concurrent/CompletableFuture<",
            "TS;>;"
        }
    .end annotation

    .annotation runtime Lpb/b;
        value = .enum Lpb/a;->UNBOUNDED_IN:Lpb/a;
    .end annotation

    .annotation runtime Lpb/h;
        value = "none"
    .end annotation

    .prologue
    .line 10
    new-instance v0, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;

    invoke-direct {v0, p0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V

    .line 11
    invoke-virtual {v0}, Lcom/hivemq/client/rx/FlowableWithSingle$SingleFutureSubscriber;->getFutureBeforeSubscribe()Ljava/util/concurrent/CompletableFuture;

    move-result-object v1

    .line 12
    invoke-virtual {v0, p1, p2, p3}, Lio/reactivex/l;->subscribe(Lqb/g;Lqb/g;Lqb/a;)Lio/reactivex/disposables/c;

    return-object v1
.end method
