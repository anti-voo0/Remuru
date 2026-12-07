.class Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$WithSingleMapSubscriber;
.super Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$MapSubscriber;
.source "FlowableWithSingleMap.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "WithSingleMapSubscriber"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$WithSingleMapSubscriber$Conditional;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<F:",
        "Ljava/lang/Object;",
        "S:",
        "Ljava/lang/Object;",
        "FM:",
        "Ljava/lang/Object;",
        "SM:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$MapSubscriber<",
        "TF;TS;TFM;TSM;",
        "Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber<",
        "-TFM;-TSM;>;>;"
    }
.end annotation


# direct methods
.method constructor <init>(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;Lqb/o;Lqb/o;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber<",
            "-TFM;-TSM;>;",
            "Lqb/o<",
            "-TF;+TFM;>;",
            "Lqb/o<",
            "-TS;+TSM;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$MapSubscriber;-><init>(Lorg/reactivestreams/v;Lqb/o;Lqb/o;)V

    .line 4
    return-void
.end method


# virtual methods
.method onSingleMapped(Ljava/lang/Object;)V
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TSM;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$MapSubscriber;->subscriber:Lorg/reactivestreams/v;

    .line 3
    check-cast v0, Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;

    .line 5
    invoke-interface {v0, p1}, Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;->onSingle(Ljava/lang/Object;)V

    .line 8
    return-void
.end method
