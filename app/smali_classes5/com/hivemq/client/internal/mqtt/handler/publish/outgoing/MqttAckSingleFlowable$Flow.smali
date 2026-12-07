.class Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;
.super Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckFlow;
.source "MqttAckSingleFlowable.java"

# interfaces
.implements Lorg/reactivestreams/w;
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "Flow"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final STATE_CANCELLED:I = 0x3

.field private static final STATE_NONE:I = 0x0

.field private static final STATE_REQUESTED:I = 0x2

.field private static final STATE_RESULT:I = 0x1


# instance fields
.field private final outgoingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private result:Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final state:Ljava/util/concurrent/atomic/AtomicInteger;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final subscriber:Lorg/reactivestreams/v;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lorg/reactivestreams/v<",
            "-",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method constructor <init>(Lorg/reactivestreams/v;Lcom/hivemq/client/internal/mqtt/MqttClientConfig;Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;)V
    .locals 1
    .param p1    # Lorg/reactivestreams/v;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Lcom/hivemq/client/internal/mqtt/MqttClientConfig;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/reactivestreams/v<",
            "-",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;",
            ">;",
            "Lcom/hivemq/client/internal/mqtt/MqttClientConfig;",
            "Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p2}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckFlow;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)V

    .line 4
    new-instance p2, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p2, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 10
    iput-object p2, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->state:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->subscriber:Lorg/reactivestreams/v;

    .line 14
    iput-object p3, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->outgoingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;

    .line 16
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->init()Z

    .line 19
    return-void
.end method

.method private done(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;)V
    .locals 2
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;->acknowledged()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const-wide/16 v0, 0x1

    .line 9
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->acknowledged(J)V

    .line 12
    :cond_0
    return-void
.end method


# virtual methods
.method acknowledged(J)V
    .locals 2
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->setDone()Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->subscriber:Lorg/reactivestreams/v;

    .line 9
    invoke-interface {p1}, Lorg/reactivestreams/v;->onComplete()V

    .line 12
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->outgoingQosHandler:Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;

    .line 14
    const-wide/16 v0, 0x1

    .line 16
    invoke-virtual {p1, v0, v1}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttOutgoingQosHandler;->request(J)V

    .line 19
    return-void
.end method

.method protected onCancel()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->state:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x1

    .line 9
    if-ne v0, v1, :cond_0

    .line 11
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 13
    invoke-interface {v0, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 16
    :cond_0
    return-void
.end method

.method onNext(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;)V
    .locals 3
    .param p1    # Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->state:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_2

    .line 9
    const/4 v1, 0x2

    .line 10
    if-eq v0, v1, :cond_1

    .line 12
    const/4 v1, 0x3

    .line 13
    if-eq v0, v1, :cond_0

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->done(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;)V

    .line 19
    return-void

    .line 20
    :cond_1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->subscriber:Lorg/reactivestreams/v;

    .line 22
    invoke-interface {v0, p1}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 25
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->done(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;)V

    .line 28
    return-void

    .line 29
    :cond_2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->state:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 31
    const/4 v1, 0x0

    .line 32
    const/4 v2, 0x1

    .line 33
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_3

    .line 39
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->result:Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;

    .line 41
    return-void

    .line 42
    :cond_3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->onNext(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;)V

    .line 45
    return-void
.end method

.method public request(J)V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    cmp-long p1, p1, v0

    .line 5
    if-lez p1, :cond_0

    .line 7
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->state:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 9
    const/4 p2, 0x2

    .line 10
    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 13
    move-result p1

    .line 14
    const/4 p2, 0x1

    .line 15
    if-ne p1, p2, :cond_0

    .line 17
    iget-object p1, p0, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->eventLoop:Lcom/hivemq/client/internal/shaded/io/netty/channel/EventLoop;

    .line 19
    invoke-interface {p1, p0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 22
    :cond_0
    return-void
.end method

.method public run()V
    .locals 2
    .annotation build Lcom/hivemq/client/internal/annotations/CallByThread;
        value = "Netty EventLoop"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->result:Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->result:Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;

    .line 8
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/handler/util/FlowWithEventLoop;->isCancelled()Z

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->subscriber:Lorg/reactivestreams/v;

    .line 16
    invoke-interface {v1, v0}, Lorg/reactivestreams/v;->onNext(Ljava/lang/Object;)V

    .line 19
    :cond_0
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/handler/publish/outgoing/MqttAckSingleFlowable$Flow;->done(Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublishResult;)V

    .line 22
    :cond_1
    return-void
.end method
