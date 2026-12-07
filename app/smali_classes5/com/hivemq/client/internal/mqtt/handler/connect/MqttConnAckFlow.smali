.class public Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;
.super Ljava/lang/Object;
.source "MqttConnAckFlow.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow$MqttConnAckDisposable;
    }
.end annotation


# instance fields
.field private final attempts:I

.field private final disposable:Lio/reactivex/disposables/c;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private done:Z

.field private final observer:Lio/reactivex/n0;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lio/reactivex/n0<",
            "-",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-nez p1, :cond_0

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->observer:Lio/reactivex/n0;

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow$MqttConnAckDisposable;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow$MqttConnAckDisposable;-><init>(Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow$1;)V

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->disposable:Lio/reactivex/disposables/c;

    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->attempts:I

    return-void

    .line 9
    :cond_0
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->observer:Lio/reactivex/n0;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->observer:Lio/reactivex/n0;

    .line 10
    iget-object v0, p1, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->disposable:Lio/reactivex/disposables/c;

    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->disposable:Lio/reactivex/disposables/c;

    .line 11
    iget p1, p1, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->attempts:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->attempts:I

    return-void
.end method

.method constructor <init>(Lio/reactivex/n0;)V
    .locals 1
    .param p1    # Lio/reactivex/n0;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/n0<",
            "-",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->observer:Lio/reactivex/n0;

    .line 3
    new-instance p1, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow$MqttConnAckDisposable;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow$MqttConnAckDisposable;-><init>(Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow$1;)V

    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->disposable:Lio/reactivex/disposables/c;

    const/4 p1, 0x0

    .line 4
    iput p1, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->attempts:I

    return-void
.end method


# virtual methods
.method getAttempts()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->attempts:I

    .line 3
    return v0
.end method

.method getDisposable()Lio/reactivex/disposables/c;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->disposable:Lio/reactivex/disposables/c;

    .line 3
    return-object v0
.end method

.method onError(Ljava/lang/Throwable;)V
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->observer:Lio/reactivex/n0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lio/reactivex/n0;->onError(Ljava/lang/Throwable;)V

    .line 8
    :cond_0
    return-void
.end method

.method onSuccess(Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->observer:Lio/reactivex/n0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0, p1}, Lio/reactivex/n0;->onSuccess(Ljava/lang/Object;)V

    .line 8
    :cond_0
    return-void
.end method

.method setDone()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->done:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x1

    .line 8
    iput-boolean v0, p0, Lcom/hivemq/client/internal/mqtt/handler/connect/MqttConnAckFlow;->done:Z

    .line 10
    return v0
.end method
