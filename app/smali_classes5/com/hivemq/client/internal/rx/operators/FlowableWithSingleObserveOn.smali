.class public Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;
.super Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;
.source "FlowableWithSingleObserveOn.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<F:",
        "Ljava/lang/Object;",
        "S:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator<",
        "TF;TS;TF;TS;>;"
    }
.end annotation


# instance fields
.field private final bufferSize:I

.field private final delayError:Z

.field private final scheduler:Lio/reactivex/j0;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/rx/FlowableWithSingle;Lio/reactivex/j0;ZI)V
    .locals 0
    .param p1    # Lcom/hivemq/client/rx/FlowableWithSingle;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lio/reactivex/j0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;",
            "Lio/reactivex/j0;",
            "ZI)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V

    .line 4
    iput-object p2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;->scheduler:Lio/reactivex/j0;

    .line 6
    iput-boolean p3, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;->delayError:Z

    .line 8
    iput p4, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;->bufferSize:I

    .line 10
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 4
    .param p1    # Lorg/reactivestreams/v;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-TF;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;->scheduler:Lio/reactivex/j0;

    .line 5
    iget-boolean v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;->delayError:Z

    .line 7
    iget v3, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;->bufferSize:I

    .line 9
    invoke-virtual {v0, v1, v2, v3}, Lio/reactivex/l;->observeOn(Lio/reactivex/j0;ZI)Lio/reactivex/l;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p1}, Lio/reactivex/l;->subscribe(Lorg/reactivestreams/v;)V

    .line 16
    return-void
.end method

.method protected subscribeBothActual(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V
    .locals 4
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

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;->scheduler:Lio/reactivex/j0;

    .line 10
    iget-boolean v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;->delayError:Z

    .line 12
    iget v3, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleObserveOn;->bufferSize:I

    .line 14
    invoke-virtual {v0, v1, v2, v3}, Lio/reactivex/l;->observeOn(Lio/reactivex/j0;ZI)Lio/reactivex/l;

    .line 17
    move-result-object v0

    .line 18
    invoke-static {v0, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine;->split(Lio/reactivex/l;Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V

    .line 21
    return-void
.end method
