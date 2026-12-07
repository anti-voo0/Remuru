.class public abstract Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;
.super Ljava/lang/Object;
.source "MqttClientExecutorConfigImplBuilder.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Nested;,
        Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Default;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<B:",
        "Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder<",
        "TB;>;>",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private applicationScheduler:Lio/reactivex/j0;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private nettyExecutor:Ljava/util/concurrent/Executor;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private nettyThreads:I


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyThreads:I

    .line 3
    sget-object v0, Lcom/hivemq/client/mqtt/MqttClientExecutorConfig;->DEFAULT_APPLICATION_SCHEDULER:Lio/reactivex/j0;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->applicationScheduler:Lio/reactivex/j0;

    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyThreads:I

    .line 6
    sget-object v0, Lcom/hivemq/client/mqtt/MqttClientExecutorConfig;->DEFAULT_APPLICATION_SCHEDULER:Lio/reactivex/j0;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->applicationScheduler:Lio/reactivex/j0;

    .line 7
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getRawNettyExecutor()Ljava/util/concurrent/Executor;

    move-result-object v0

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyExecutor:Ljava/util/concurrent/Executor;

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getRawNettyThreads()I

    move-result v0

    iput v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyThreads:I

    .line 9
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->getApplicationScheduler()Lio/reactivex/j0;

    move-result-object p1

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->applicationScheduler:Lio/reactivex/j0;

    return-void
.end method


# virtual methods
.method public applicationScheduler(Lio/reactivex/j0;)Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;
    .locals 1
    .param p1    # Lio/reactivex/j0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/j0;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Application scheduler"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Lio/reactivex/j0;

    .line 9
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->applicationScheduler:Lio/reactivex/j0;

    .line 11
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public build()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;
    .locals 4
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyExecutor:Ljava/util/concurrent/Executor;

    .line 5
    iget v2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyThreads:I

    .line 7
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->applicationScheduler:Lio/reactivex/j0;

    .line 9
    invoke-direct {v0, v1, v2, v3}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;-><init>(Ljava/util/concurrent/Executor;ILio/reactivex/j0;)V

    .line 12
    return-object v0
.end method

.method public nettyExecutor(Ljava/util/concurrent/Executor;)Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;
    .locals 0
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            ")TB;"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyExecutor:Ljava/util/concurrent/Executor;

    .line 3
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public nettyThreads(I)Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TB;"
        }
    .end annotation

    .prologue
    .line 1
    if-lez p1, :cond_0

    .line 3
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->nettyThreads:I

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;->self()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 12
    const-string v1, "Number of Netty threads must be greater than 0. Found: "

    .line 14
    invoke-static {v1, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0
.end method

.method abstract self()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TB;"
        }
    .end annotation
.end method
