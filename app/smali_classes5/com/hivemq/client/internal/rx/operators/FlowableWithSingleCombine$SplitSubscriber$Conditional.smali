.class Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber$Conditional;
.super Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber;
.source "FlowableWithSingleCombine.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "Conditional"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<F:",
        "Ljava/lang/Object;",
        "S:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber<",
        "TF;TS;",
        "Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber<",
        "-TF;-TS;>;>;"
    }
.end annotation


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber<",
            "-TF;-TS;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber;-><init>(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;)V

    .line 4
    return-void
.end method


# virtual methods
.method tryOnNextActual(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TF;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleCombine$SplitSubscriber;->subscriber:Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber;

    .line 5
    invoke-interface {v0, p1}, Lrb/a;->tryOnNext(Ljava/lang/Object;)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method
