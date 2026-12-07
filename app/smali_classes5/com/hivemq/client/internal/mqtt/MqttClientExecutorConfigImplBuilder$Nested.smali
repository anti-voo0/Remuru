.class public Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Nested;
.super Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;
.source "MqttClientExecutorConfigImplBuilder.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilder$Nested;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Nested"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<P:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder<",
        "Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Nested<",
        "TP;>;>;",
        "Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilder$Nested<",
        "TP;>;"
    }
.end annotation


# instance fields
.field private final parentConsumer:Ljava/util/function/Function;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/function/Function<",
            "-",
            "Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;",
            "TP;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;Ljava/util/function/Function;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/util/function/Function;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;",
            "Ljava/util/function/Function<",
            "-",
            "Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;",
            "TP;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;)V

    .line 4
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Nested;->parentConsumer:Ljava/util/function/Function;

    .line 6
    return-void
.end method


# virtual methods
.method public bridge synthetic applicationScheduler(Lio/reactivex/j0;)Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilderBase;
    .locals 0
    .param p1    # Lio/reactivex/j0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->applicationScheduler(Lio/reactivex/j0;)Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilderBase;

    .line 7
    return-object p1
.end method

.method public applyExecutorConfig()Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TP;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Nested;->parentConsumer:Ljava/util/function/Function;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->build()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1}, Ljava/util/function/Function;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public bridge synthetic nettyExecutor(Ljava/util/concurrent/Executor;)Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilderBase;
    .locals 0
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyExecutor(Ljava/util/concurrent/Executor;)Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilderBase;

    .line 7
    return-object p1
.end method

.method public bridge synthetic nettyThreads(I)Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilderBase;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyThreads(I)Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilderBase;

    .line 7
    return-object p1
.end method

.method self()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Nested;
    .locals 0
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Nested<",
            "TP;>;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method bridge synthetic self()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Nested;->self()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Nested;

    move-result-object v0

    return-object v0
.end method
