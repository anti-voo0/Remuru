.class public Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;
.super Ljava/lang/Object;
.source "MqttClientExecutorConfigImpl.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/MqttClientExecutorConfig;


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field public static final DEFAULT_NETTY_THREADS:I


# instance fields
.field private final applicationScheduler:Lio/reactivex/j0;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final nettyExecutor:Ljava/util/concurrent/Executor;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final nettyThreads:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 3
    const/4 v1, 0x0

    .line 4
    sget-object v2, Lcom/hivemq/client/mqtt/MqttClientExecutorConfig;->DEFAULT_APPLICATION_SCHEDULER:Lio/reactivex/j0;

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-direct {v0, v3, v1, v2}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;-><init>(Ljava/util/concurrent/Executor;ILio/reactivex/j0;)V

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->DEFAULT:Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 12
    return-void
.end method

.method constructor <init>(Ljava/util/concurrent/Executor;ILio/reactivex/j0;)V
    .locals 0
    .param p1    # Ljava/util/concurrent/Executor;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lio/reactivex/j0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyExecutor:Ljava/util/concurrent/Executor;

    .line 6
    iput p2, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyThreads:I

    .line 8
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->applicationScheduler:Lio/reactivex/j0;

    .line 10
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;

    .line 13
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyExecutor:Ljava/util/concurrent/Executor;

    .line 15
    iget-object v3, p1, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyExecutor:Ljava/util/concurrent/Executor;

    .line 17
    invoke-static {v1, v3}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyThreads:I

    .line 25
    iget v3, p1, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyThreads:I

    .line 27
    if-ne v1, v3, :cond_2

    .line 29
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->applicationScheduler:Lio/reactivex/j0;

    .line 31
    iget-object p1, p1, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->applicationScheduler:Lio/reactivex/j0;

    .line 33
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_2

    .line 39
    return v0

    .line 40
    :cond_2
    return v2
.end method

.method public extend()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Default;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Default;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Default;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;)V

    return-object v0
.end method

.method public bridge synthetic extend()Lcom/hivemq/client/mqtt/MqttClientExecutorConfigBuilder;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->extend()Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImplBuilder$Default;

    move-result-object v0

    return-object v0
.end method

.method public getApplicationScheduler()Lio/reactivex/j0;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->applicationScheduler:Lio/reactivex/j0;

    .line 3
    return-object v0
.end method

.method public getNettyExecutor()Ljava/util/Optional;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Ljava/util/concurrent/Executor;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyExecutor:Ljava/util/concurrent/Executor;

    .line 3
    invoke-static {v0}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public getNettyThreads()Ljava/util/OptionalInt;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyThreads:I

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Ljava/util/OptionalInt;->empty()Ljava/util/OptionalInt;

    .line 8
    move-result-object v0

    .line 9
    return-object v0

    .line 10
    :cond_0
    invoke-static {v0}, Ljava/util/OptionalInt;->of(I)Ljava/util/OptionalInt;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public getRawNettyExecutor()Ljava/util/concurrent/Executor;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyExecutor:Ljava/util/concurrent/Executor;

    .line 3
    return-object v0
.end method

.method public getRawNettyThreads()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyThreads:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyExecutor:Ljava/util/concurrent/Executor;

    .line 3
    invoke-static {v0}, Ljava/util/Objects;->hashCode(Ljava/lang/Object;)I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->nettyThreads:I

    .line 11
    add-int/2addr v0, v1

    .line 12
    mul-int/lit8 v0, v0, 0x1f

    .line 14
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttClientExecutorConfigImpl;->applicationScheduler:Lio/reactivex/j0;

    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 19
    move-result v1

    .line 20
    add-int/2addr v1, v0

    .line 21
    return v1
.end method
