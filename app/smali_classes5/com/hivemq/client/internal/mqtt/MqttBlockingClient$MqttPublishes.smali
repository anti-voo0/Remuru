.class Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;
.super Ljava/lang/Object;
.source "MqttBlockingClient.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt5/Mqtt5BlockingClient$Mqtt5Publishes;
.implements Lio/reactivex/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "MqttPublishes"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/mqtt/mqtt5/Mqtt5BlockingClient$Mqtt5Publishes;",
        "Lio/reactivex/q<",
        "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
        ">;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private final entries:Ljava/util/LinkedList;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;",
            ">;"
        }
    .end annotation
.end field

.field private error:Ljava/lang/Throwable;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private queuedPublish:Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final subscription:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lorg/reactivestreams/w;",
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

.method constructor <init>(Lio/reactivex/l;)V
    .locals 1
    .param p1    # Lio/reactivex/l;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->subscription:Ljava/util/concurrent/atomic/AtomicReference;

    .line 11
    new-instance v0, Ljava/util/LinkedList;

    .line 13
    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    .line 16
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    .line 18
    invoke-virtual {p1, p0}, Lio/reactivex/l;->subscribe(Lio/reactivex/q;)V

    .line 21
    return-void
.end method

.method private handleError(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Ljava/lang/RuntimeException;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p1, Ljava/lang/RuntimeException;

    .line 7
    invoke-static {p1}, Lcom/hivemq/client/internal/util/AsyncRuntimeException;->fillInStackTrace(Ljava/lang/RuntimeException;)Ljava/lang/RuntimeException;

    .line 10
    move-result-object p1

    .line 11
    return-object p1

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 14
    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method private receiveNowUnsafe()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->queuedPublish:Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->queuedPublish:Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    .line 8
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->request()V

    .line 11
    return-object v0

    .line 12
    :cond_0
    return-object v1
.end method

.method private request()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->subscription:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lorg/reactivestreams/w;

    .line 9
    const-wide/16 v1, 0x1

    .line 11
    invoke-interface {v0, v1, v2}, Lorg/reactivestreams/w;->request(J)V

    .line 14
    return-void
.end method


# virtual methods
.method public close()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->subscription:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    sget-object v1, Lio/reactivex/internal/subscriptions/j;->CANCELLED:Lio/reactivex/internal/subscriptions/j;

    .line 5
    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v0

    .line 9
    check-cast v0, Lorg/reactivestreams/w;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-interface {v0}, Lorg/reactivestreams/w;->cancel()V

    .line 16
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    .line 18
    monitor-enter v0

    .line 19
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->error:Ljava/lang/Throwable;

    .line 21
    if-eqz v1, :cond_1

    .line 23
    monitor-exit v0

    .line 24
    return-void

    .line 25
    :catchall_0
    move-exception v1

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 29
    invoke-direct {v1}, Ljava/util/concurrent/CancellationException;-><init>()V

    .line 32
    iput-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->error:Ljava/lang/Throwable;

    .line 34
    :goto_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    .line 36
    invoke-virtual {v1}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    .line 39
    move-result-object v1

    .line 40
    check-cast v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;

    .line 42
    if-eqz v1, :cond_2

    .line 44
    iget-object v2, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->result:Ljava/util/concurrent/atomic/AtomicReference;

    .line 46
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->error:Ljava/lang/Throwable;

    .line 48
    invoke-virtual {v2, v3}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 51
    iget-object v1, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->latch:Ljava/util/concurrent/CountDownLatch;

    .line 53
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 56
    goto :goto_0

    .line 57
    :cond_2
    monitor-exit v0

    .line 58
    return-void

    .line 59
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 60
    throw v1
.end method

.method public onComplete()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 6
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->onError(Ljava/lang/Throwable;)V

    .line 9
    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 3
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->error:Ljava/lang/Throwable;

    .line 6
    if-eqz v1, :cond_0

    .line 8
    monitor-exit v0

    .line 9
    return-void

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    goto :goto_1

    .line 12
    :cond_0
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->error:Ljava/lang/Throwable;

    .line 14
    :goto_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    .line 16
    invoke-virtual {v1}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    check-cast v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;

    .line 22
    if-eqz v1, :cond_1

    .line 24
    iget-object v2, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->result:Ljava/util/concurrent/atomic/AtomicReference;

    .line 26
    invoke-virtual {v2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    .line 29
    iget-object v1, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->latch:Ljava/util/concurrent/CountDownLatch;

    .line 31
    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    monitor-exit v0

    .line 36
    return-void

    .line 37
    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 38
    throw p1
.end method

.method public onNext(Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;)V
    .locals 4
    .param p1    # Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->error:Ljava/lang/Throwable;

    if-eqz v1, :cond_0

    .line 4
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    invoke-virtual {v1}, Ljava/util/LinkedList;->poll()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;

    if-eqz v1, :cond_1

    .line 6
    iget-object v2, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->result:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v3, 0x0

    invoke-static {v2, v3, p1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    .line 7
    iget-object v1, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->latch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    if-eqz v2, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->request()V

    .line 9
    monitor-exit v0

    return-void

    .line 10
    :cond_1
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->queuedPublish:Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    .line 11
    monitor-exit v0

    return-void

    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->onNext(Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;)V

    return-void
.end method

.method public onSubscribe(Lorg/reactivestreams/w;)V
    .locals 2
    .param p1    # Lorg/reactivestreams/w;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->subscription:Ljava/util/concurrent/atomic/AtomicReference;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v0, v1, p1}, Landroidx/compose/animation/core/a2;->a(Ljava/util/concurrent/atomic/AtomicReference;Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 7
    move-result v0

    .line 8
    if-eqz v0, :cond_0

    .line 10
    const-wide/16 v0, 0x1

    .line 12
    invoke-interface {p1, v0, v1}, Lorg/reactivestreams/w;->request(J)V

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-interface {p1}, Lorg/reactivestreams/w;->cancel()V

    .line 19
    return-void
.end method

.method public receive()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;
    .locals 4
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->error:Ljava/lang/Throwable;

    if-nez v1, :cond_4

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->receiveNowUnsafe()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 4
    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    goto :goto_1

    .line 5
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;-><init>(Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$1;)V

    .line 6
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    invoke-virtual {v3, v1}, Ljava/util/LinkedList;->offer(Ljava/lang/Object;)Z

    .line 7
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    :try_start_1
    iget-object v0, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->latch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->await()V
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    move-object v2, v0

    .line 9
    :goto_0
    iget-object v0, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->result:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->CANCELLED:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    .line 10
    instance-of v1, v0, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    if-eqz v1, :cond_1

    .line 11
    check-cast v0, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    return-object v0

    .line 12
    :cond_1
    instance-of v1, v0, Ljava/lang/Throwable;

    if-nez v1, :cond_3

    if-eqz v2, :cond_2

    .line 13
    throw v2

    .line 14
    :cond_2
    new-instance v0, Ljava/lang/InterruptedException;

    invoke-direct {v0}, Ljava/lang/InterruptedException;-><init>()V

    throw v0

    .line 15
    :cond_3
    check-cast v0, Ljava/lang/Throwable;

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->handleError(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    move-result-object v0

    throw v0

    .line 16
    :cond_4
    :try_start_2
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->handleError(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    move-result-object v1

    throw v1

    .line 17
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method

.method public receive(JLjava/util/concurrent/TimeUnit;)Ljava/util/Optional;
    .locals 4
    .param p3    # Ljava/util/concurrent/TimeUnit;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J",
            "Ljava/util/concurrent/TimeUnit;",
            ")",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/InterruptedException;
        }
    .end annotation

    .prologue
    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_5

    .line 18
    const-string v0, "Time unit"

    invoke-static {p3, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    monitor-enter v0

    .line 20
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->error:Ljava/lang/Throwable;

    if-nez v1, :cond_4

    .line 21
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->receiveNowUnsafe()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 22
    invoke-static {v1}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    move-result-object p1

    monitor-exit v0

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 23
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;-><init>(Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$1;)V

    .line 24
    iget-object v3, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    invoke-virtual {v3, v1}, Ljava/util/LinkedList;->offer(Ljava/lang/Object;)Z

    .line 25
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    :try_start_1
    iget-object v0, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->latch:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v0, p1, p2, p3}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z
    :try_end_1
    .catch Ljava/lang/InterruptedException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    move-object v2, p1

    .line 27
    :goto_0
    iget-object p1, v1, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->result:Ljava/util/concurrent/atomic/AtomicReference;

    sget-object p2, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes$Entry;->CANCELLED:Ljava/lang/Object;

    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    .line 28
    instance-of p2, p1, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    if-eqz p2, :cond_1

    .line 29
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    invoke-static {p1}, Ljava/util/Optional;->of(Ljava/lang/Object;)Ljava/util/Optional;

    move-result-object p1

    return-object p1

    .line 30
    :cond_1
    instance-of p2, p1, Ljava/lang/Throwable;

    if-nez p2, :cond_3

    if-nez v2, :cond_2

    .line 31
    invoke-static {}, Ljava/util/Optional;->empty()Ljava/util/Optional;

    move-result-object p1

    return-object p1

    .line 32
    :cond_2
    throw v2

    .line 33
    :cond_3
    check-cast p1, Ljava/lang/Throwable;

    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->handleError(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 34
    :cond_4
    :try_start_2
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->handleError(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 35
    :goto_1
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    .line 36
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Timeout must be greater than 0."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public receiveNow()Ljava/util/Optional;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Optional<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->entries:Ljava/util/LinkedList;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->error:Ljava/lang/Throwable;

    .line 6
    if-nez v1, :cond_0

    .line 8
    invoke-direct {p0}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->receiveNowUnsafe()Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;

    .line 11
    move-result-object v1

    .line 12
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    invoke-static {v1}, Ljava/util/Optional;->ofNullable(Ljava/lang/Object;)Ljava/util/Optional;

    .line 16
    move-result-object v0

    .line 17
    return-object v0

    .line 18
    :catchall_0
    move-exception v1

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    :try_start_1
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/mqtt/MqttBlockingClient$MqttPublishes;->handleError(Ljava/lang/Throwable;)Ljava/lang/RuntimeException;

    .line 23
    move-result-object v1

    .line 24
    throw v1

    .line 25
    :goto_0
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 26
    throw v1
.end method
