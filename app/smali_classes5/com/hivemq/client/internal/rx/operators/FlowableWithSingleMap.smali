.class public Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;
.super Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;
.source "FlowableWithSingleMap.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$WithSingleMapSubscriber;,
        Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$MapSubscriber;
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
        "Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator<",
        "TF;TS;TFM;TSM;>;"
    }
.end annotation


# instance fields
.field private final flowableMapper:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TF;+TFM;>;"
        }
    .end annotation
.end field

.field private final singleMapper:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "-TS;+TSM;>;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;Lqb/o;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/rx/FlowableWithSingle;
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
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;",
            "Lqb/o<",
            "-TF;+TFM;>;",
            "Lqb/o<",
            "-TS;+TSM;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;)V

    .line 4
    iput-object p2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->flowableMapper:Lqb/o;

    .line 6
    iput-object p3, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->singleMapper:Lqb/o;

    .line 8
    return-void
.end method

.method public static mapBoth(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;Lqb/o;)Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;
    .locals 1
    .param p0    # Lcom/hivemq/client/rx/FlowableWithSingle;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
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
            ">(",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;",
            "Lqb/o<",
            "-TF;+TFM;>;",
            "Lqb/o<",
            "-TS;+TSM;>;)",
            "Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap<",
            "TF;TS;TFM;TSM;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;Lqb/o;)V

    .line 6
    return-object v0
.end method

.method public static mapSingle(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;)Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;
    .locals 2
    .param p0    # Lcom/hivemq/client/rx/FlowableWithSingle;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lqb/o;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<F:",
            "Ljava/lang/Object;",
            "S:",
            "Ljava/lang/Object;",
            "SM:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "TF;TS;>;",
            "Lqb/o<",
            "-TS;+TSM;>;)",
            "Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap<",
            "TF;TS;TF;TSM;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1, p1}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;-><init>(Lcom/hivemq/client/rx/FlowableWithSingle;Lqb/o;Lqb/o;)V

    .line 7
    return-object v0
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
            "-TFM;>;)V"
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
    new-instance v1, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$MapSubscriber$Conditional;

    .line 11
    iget-object v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->flowableMapper:Lqb/o;

    .line 13
    iget-object v3, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->singleMapper:Lqb/o;

    .line 15
    invoke-direct {v1, p1, v2, v3}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$MapSubscriber$Conditional;-><init>(Lrb/a;Lqb/o;Lqb/o;)V

    .line 18
    invoke-virtual {v0, v1}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBoth(Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;)V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 24
    new-instance v1, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$MapSubscriber;

    .line 26
    iget-object v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->flowableMapper:Lqb/o;

    .line 28
    iget-object v3, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->singleMapper:Lqb/o;

    .line 30
    invoke-direct {v1, p1, v2, v3}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$MapSubscriber;-><init>(Lorg/reactivestreams/v;Lqb/o;Lqb/o;)V

    .line 33
    invoke-virtual {v0, v1}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBoth(Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;)V

    .line 36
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
            "-TFM;-TSM;>;)V"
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
    new-instance v1, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$WithSingleMapSubscriber$Conditional;

    .line 11
    iget-object v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->flowableMapper:Lqb/o;

    .line 13
    iget-object v3, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->singleMapper:Lqb/o;

    .line 15
    invoke-direct {v1, p1, v2, v3}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$WithSingleMapSubscriber$Conditional;-><init>(Lcom/hivemq/client/internal/rx/WithSingleConditionalSubscriber;Lqb/o;Lqb/o;)V

    .line 18
    invoke-virtual {v0, v1}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBoth(Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;)V

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleOperator;->source:Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 24
    new-instance v1, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$WithSingleMapSubscriber;

    .line 26
    iget-object v2, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->flowableMapper:Lqb/o;

    .line 28
    iget-object v3, p0, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap;->singleMapper:Lqb/o;

    .line 30
    invoke-direct {v1, p1, v2, v3}, Lcom/hivemq/client/internal/rx/operators/FlowableWithSingleMap$WithSingleMapSubscriber;-><init>(Lcom/hivemq/client/rx/reactivestreams/WithSingleSubscriber;Lqb/o;Lqb/o;)V

    .line 33
    invoke-virtual {v0, v1}, Lcom/hivemq/client/rx/FlowableWithSingle;->subscribeBoth(Lcom/hivemq/client/rx/FlowableWithSingleSubscriber;)V

    .line 36
    return-void
.end method
