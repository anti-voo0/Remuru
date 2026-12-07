.class Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine;
.super Lio/reactivex/l;
.source "FlowableWithSingleCombine.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SingleElement;,
        Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber;,
        Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$CombineSubscriber;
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
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field private final source:Lcom/hivemq/client/rx/FlowableWithSingle;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/rx/FlowableWithSingle;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lio/reactivex/l;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 6
    return-void
.end method

.method static split(Lio/reactivex/l;Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V
    .locals 1
    .param p0    # Lio/reactivex/l;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<F:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            ">(",
            "Lio/reactivex/l<",
            "Ljava/lang/Object;",
            ">;",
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
    new-instance v0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber$Conditional;

    .line 7
    check-cast p1, Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber;

    .line 9
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber$Conditional;-><init>(Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber;)V

    .line 12
    invoke-virtual {p0, v0}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 15
    return-void

    .line 16
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber$Default;

    .line 18
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber$Default;-><init>(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V

    .line 21
    invoke-virtual {p0, v0}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 24
    return-void
.end method


# virtual methods
.method protected subscribeActual(Lorg/reactivestreams/v;)V
    .locals 2
    .param p1    # Lorg/reactivestreams/v;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 3
    new-instance v1, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$CombineSubscriber;

    .line 5
    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$CombineSubscriber;-><init>(Lorg/reactivestreams/v;)V

    .line 8
    invoke-virtual {v0, v1}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBoth(Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;)V

    .line 11
    return-void
.end method
