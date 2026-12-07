.class public Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError;
.super Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;
.source "FlowableWithSingleMapError.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$WithSingleMapErrorSubscriber;,
        Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$MapErrorSubscriber;
    }
.end annotation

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
.field private final errorMapper:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Ljava/lang/Throwable;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/rx/FlowableWithSingle;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;",
            "Lqb/o<",
            "-",
            "Ljava/lang/Throwable;",
            "+",
            "Ljava/lang/Throwable;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V

    .line 4
    iput-object p2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError;->errorMapper:Lqb/o;

    .line 6
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 3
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
    instance-of v0, p1, Lrb/a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Lrb/a;

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 9
    new-instance v1, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$MapErrorSubscriber$Conditional;

    .line 11
    iget-object v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError;->errorMapper:Lqb/o;

    .line 13
    invoke-direct {v1, p1, v2}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$MapErrorSubscriber$Conditional;-><init>(Lrb/a;Lqb/o;)V

    .line 16
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 22
    new-instance v1, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$MapErrorSubscriber;

    .line 24
    iget-object v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError;->errorMapper:Lqb/o;

    .line 26
    invoke-direct {v1, p1, v2}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$MapErrorSubscriber;-><init>(Lorg/reactivestreams/v;Lqb/o;)V

    .line 29
    invoke-virtual {v0, v1}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 32
    return-void
.end method

.method protected subscribeBothActual(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V
    .locals 3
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
    instance-of v0, p1, Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber;

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 9
    new-instance v1, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$WithSingleMapErrorSubscriber$Conditional;

    .line 11
    iget-object v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError;->errorMapper:Lqb/o;

    .line 13
    invoke-direct {v1, p1, v2}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$WithSingleMapErrorSubscriber$Conditional;-><init>(Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber;Lqb/o;)V

    .line 16
    invoke-virtual {v0, v1}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBoth(Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;)V

    .line 19
    return-void

    .line 20
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 22
    new-instance v1, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$WithSingleMapErrorSubscriber;

    .line 24
    iget-object v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError;->errorMapper:Lqb/o;

    .line 26
    invoke-direct {v1, p1, v2}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMapError$WithSingleMapErrorSubscriber;-><init>(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;Lqb/o;)V

    .line 29
    invoke-virtual {v0, v1}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBoth(Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;)V

    .line 32
    return-void
.end method
