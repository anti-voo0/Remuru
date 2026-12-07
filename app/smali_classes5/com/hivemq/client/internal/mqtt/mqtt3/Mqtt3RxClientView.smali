.class public Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;
.super Ljava/lang/Object;
.source "Mqtt3RxClientView.java"

# interfaces
.implements Lcom/hivemq/client/mqtt/mqtt3/Mqtt3RxClient;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView$Mqtt3SubscribeViewPublishesBuilder;
    }
.end annotation


# static fields
.field private static final EXCEPTION_MAPPER_COMPLETABLE:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "Ljava/lang/Throwable;",
            "Lio/reactivex/c;",
            ">;"
        }
    .end annotation
.end field

.field private static final EXCEPTION_MAPPER_FLOWABLE_PUBLISH:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "Ljava/lang/Throwable;",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5Publish;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final EXCEPTION_MAPPER_FLOWABLE_PUBLISH_RESULT:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "Ljava/lang/Throwable;",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final EXCEPTION_MAPPER_SINGLE_CONNACK:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "Ljava/lang/Throwable;",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/connect/connack/Mqtt5ConnAck;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final EXCEPTION_MAPPER_SINGLE_SUBACK:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "Ljava/lang/Throwable;",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/suback/Mqtt5SubAck;",
            ">;>;"
        }
    .end annotation
.end field

.field private static final PUBLISH_MAPPER:Lqb/o;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lqb/o<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/publish/Mqtt3Publish;",
            "Lcom/hivemq/client/internal/mqtt/message/publish/MqttPublish;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final clientConfig:Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3ClientConfigView;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/r;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->PUBLISH_MAPPER:Lqb/o;

    .line 8
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/s;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_COMPLETABLE:Lqb/o;

    .line 15
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/t;

    .line 17
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 20
    sput-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_SINGLE_CONNACK:Lqb/o;

    .line 22
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/u;

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    sput-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_SINGLE_SUBACK:Lqb/o;

    .line 29
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/v;

    .line 31
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 34
    sput-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_FLOWABLE_PUBLISH:Lqb/o;

    .line 36
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/w;

    .line 38
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 41
    sput-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_FLOWABLE_PUBLISH_RESULT:Lqb/o;

    .line 43
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/mqtt/MqttRxClient;)V
    .locals 1
    .param p1    # Lcom/hivemq/client/internal/mqtt/MqttRxClient;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 6
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3ClientConfigView;

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->getConfig()Lcom/hivemq/client/internal/mqtt/MqttClientConfig;

    .line 11
    move-result-object p1

    .line 12
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3ClientConfigView;-><init>(Lcom/hivemq/client/internal/mqtt/MqttClientConfig;)V

    .line 15
    iput-object v0, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->clientConfig:Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3ClientConfigView;

    .line 17
    return-void
.end method

.method public static synthetic a(Ljava/lang/Throwable;)Lio/reactivex/c;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/exceptions/mqtt3/Mqtt3ExceptionFactory;->map(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lio/reactivex/c;->error(Ljava/lang/Throwable;)Lio/reactivex/c;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic b(Ljava/lang/Throwable;)Lio/reactivex/k0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/exceptions/mqtt3/Mqtt3ExceptionFactory;->map(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lio/reactivex/k0;->error(Ljava/lang/Throwable;)Lio/reactivex/k0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic c(Ljava/lang/Throwable;)Lio/reactivex/k0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/exceptions/mqtt3/Mqtt3ExceptionFactory;->map(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lio/reactivex/k0;->error(Ljava/lang/Throwable;)Lio/reactivex/k0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic d(Ljava/lang/Throwable;)Lio/reactivex/l;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/exceptions/mqtt3/Mqtt3ExceptionFactory;->map(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lio/reactivex/l;->error(Ljava/lang/Throwable;)Lio/reactivex/l;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public static synthetic e(Ljava/lang/Throwable;)Lio/reactivex/l;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Lcom/hivemq/client/internal/mqtt/exceptions/mqtt3/Mqtt3ExceptionFactory;->map(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lio/reactivex/l;->error(Ljava/lang/Throwable;)Lio/reactivex/l;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public connect()Lio/reactivex/k0;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/connect/connack/Mqtt3ConnAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/connect/mqtt3/Mqtt3ConnectView;->DEFAULT:Lcom/hivemq/client/internal/mqtt/message/connect/mqtt3/Mqtt3ConnectView;

    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->connect(Lcom/hivemq/client/mqtt/mqtt3/message/connect/Mqtt3Connect;)Lio/reactivex/k0;

    move-result-object v0

    return-object v0
.end method

.method public connect(Lcom/hivemq/client/mqtt/mqtt3/message/connect/Mqtt3Connect;)Lio/reactivex/k0;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt3/message/connect/Mqtt3Connect;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt3/message/connect/Mqtt3Connect;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/connect/connack/Mqtt3ConnAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->connect(Lcom/hivemq/client/mqtt/mqtt3/message/connect/Mqtt3Connect;)Lcom/hivemq/client/internal/mqtt/message/connect/MqttConnect;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->connect(Lcom/hivemq/client/mqtt/mqtt5/message/connect/Mqtt5Connect;)Lio/reactivex/k0;

    move-result-object p1

    sget-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_SINGLE_CONNACK:Lqb/o;

    .line 4
    invoke-virtual {p1, v0}, Lio/reactivex/k0;->onErrorResumeNext(Lqb/o;)Lio/reactivex/k0;

    move-result-object p1

    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/connect/connack/mqtt3/Mqtt3ConnAckView;->MAPPER:Lqb/o;

    .line 5
    invoke-virtual {p1, v0}, Lio/reactivex/k0;->map(Lqb/o;)Lio/reactivex/k0;

    move-result-object p1

    return-object p1
.end method

.method public connectWith()Lcom/hivemq/client/internal/mqtt/message/connect/mqtt3/Mqtt3ConnectViewBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/connect/mqtt3/Mqtt3ConnectViewBuilder$Nested<",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/connect/connack/Mqtt3ConnAck;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/connect/mqtt3/Mqtt3ConnectViewBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/mqtt3/n;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/n;-><init>(Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/connect/mqtt3/Mqtt3ConnectViewBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic connectWith()Lcom/hivemq/client/mqtt/mqtt3/message/connect/Mqtt3ConnectBuilder$Nested;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->connectWith()Lcom/hivemq/client/internal/mqtt/message/connect/mqtt3/Mqtt3ConnectViewBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public disconnect()Lio/reactivex/c;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 3
    sget-object v1, Lcom/hivemq/client/internal/mqtt/message/disconnect/mqtt3/Mqtt3DisconnectView;->DELEGATE:Lcom/hivemq/client/internal/mqtt/message/disconnect/MqttDisconnect;

    .line 5
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->disconnect(Lcom/hivemq/client/mqtt/mqtt5/message/disconnect/Mqtt5Disconnect;)Lio/reactivex/c;

    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_COMPLETABLE:Lqb/o;

    .line 11
    invoke-virtual {v0, v1}, Lio/reactivex/c;->onErrorResumeNext(Lqb/o;)Lio/reactivex/c;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method

.method public getConfig()Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3ClientConfigView;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->clientConfig:Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3ClientConfigView;

    return-object v0
.end method

.method public bridge synthetic getConfig()Lcom/hivemq/client/mqtt/MqttClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->getConfig()Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3ClientConfigView;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getConfig()Lcom/hivemq/client/mqtt/mqtt3/Mqtt3ClientConfig;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->getConfig()Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3ClientConfigView;

    move-result-object v0

    return-object v0
.end method

.method public publish(Lio/reactivex/l;)Lio/reactivex/l;
    .locals 2
    .param p1    # Lio/reactivex/l;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/publish/Mqtt3Publish;",
            ">;)",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/publish/Mqtt3PublishResult;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Publish flowable"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 8
    sget-object v1, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->PUBLISH_MAPPER:Lqb/o;

    .line 10
    invoke-virtual {v0, p1, v1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->publish(Lio/reactivex/l;Lqb/o;)Lio/reactivex/l;

    .line 13
    move-result-object p1

    .line 14
    sget-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_FLOWABLE_PUBLISH_RESULT:Lqb/o;

    .line 16
    invoke-virtual {p1, v0}, Lio/reactivex/l;->onErrorResumeNext(Lqb/o;)Lio/reactivex/l;

    .line 19
    move-result-object p1

    .line 20
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/publish/mqtt3/Mqtt3PublishResultView;->MAPPER:Lqb/o;

    .line 22
    invoke-virtual {p1, v0}, Lio/reactivex/l;->map(Lqb/o;)Lio/reactivex/l;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method

.method public publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;)Lio/reactivex/l;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;",
            ")",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/publish/Mqtt3Publish;",
            ">;"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lio/reactivex/l;

    move-result-object p1

    return-object p1
.end method

.method public publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lio/reactivex/l;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;",
            "Z)",
            "Lio/reactivex/l<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/publish/Mqtt3Publish;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    const-string v0, "Global publish filter"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->publishes(Lcom/hivemq/client/mqtt/MqttGlobalPublishFilter;Z)Lio/reactivex/l;

    move-result-object p1

    sget-object p2, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_FLOWABLE_PUBLISH:Lqb/o;

    .line 4
    invoke-virtual {p1, p2}, Lio/reactivex/l;->onErrorResumeNext(Lqb/o;)Lio/reactivex/l;

    move-result-object p1

    sget-object p2, Lcom/hivemq/client/internal/mqtt/message/publish/mqtt3/Mqtt3PublishView;->MAPPER:Lqb/o;

    .line 5
    invoke-virtual {p1, p2}, Lio/reactivex/l;->map(Lqb/o;)Lio/reactivex/l;

    move-result-object p1

    return-object p1
.end method

.method public subscribe(Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;)Lio/reactivex/k0;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;",
            ")",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/suback/Mqtt3SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->subscribe(Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribe(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;)Lio/reactivex/k0;

    .line 10
    move-result-object p1

    .line 11
    sget-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_SINGLE_SUBACK:Lqb/o;

    .line 13
    invoke-virtual {p1, v0}, Lio/reactivex/k0;->onErrorResumeNext(Lqb/o;)Lio/reactivex/k0;

    .line 16
    move-result-object p1

    .line 17
    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/subscribe/suback/mqtt3/Mqtt3SubAckView;->MAPPER:Lqb/o;

    .line 19
    invoke-virtual {p1, v0}, Lio/reactivex/k0;->map(Lqb/o;)Lio/reactivex/k0;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public subscribePublishes(Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;",
            ")",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/publish/Mqtt3Publish;",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/suback/Mqtt3SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->subscribePublishes(Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;Z)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    return-object p1
.end method

.method public subscribePublishes(Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;Z)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;",
            "Z)",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/publish/Mqtt3Publish;",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/suback/Mqtt3SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->subscribe(Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;)Lcom/hivemq/client/internal/mqtt/message/subscribe/MqttSubscribe;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->subscribePublishes(Lcom/hivemq/client/mqtt/mqtt5/message/subscribe/Mqtt5Subscribe;Z)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    sget-object p2, Lcom/hivemq/client/internal/mqtt/exceptions/mqtt3/Mqtt3ExceptionFactory;->MAPPER:Lqb/o;

    .line 4
    invoke-virtual {p1, p2}, Lcom/hivemq/client/rx/FlowableWithSingle;->mapError(Lqb/o;)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    sget-object p2, Lcom/hivemq/client/internal/mqtt/message/publish/mqtt3/Mqtt3PublishView;->MAPPER:Lqb/o;

    sget-object v0, Lcom/hivemq/client/internal/mqtt/message/subscribe/suback/mqtt3/Mqtt3SubAckView;->MAPPER:Lqb/o;

    .line 5
    invoke-virtual {p1, p2, v0}, Lcom/hivemq/client/rx/FlowableWithSingle;->mapBoth(Lqb/o;Lqb/o;)Lcom/hivemq/client/rx/FlowableWithSingle;

    move-result-object p1

    return-object p1
.end method

.method public subscribePublishesWith()Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView$Mqtt3SubscribeViewPublishesBuilder;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView$Mqtt3SubscribeViewPublishesBuilder;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView$Mqtt3SubscribeViewPublishesBuilder;-><init>(Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView$1;)V

    return-object v0
.end method

.method public bridge synthetic subscribePublishesWith()Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3SubscribeBuilder$Publishes$Start;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->subscribePublishesWith()Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView$Mqtt3SubscribeViewPublishesBuilder;

    move-result-object v0

    return-object v0
.end method

.method public subscribeStream(Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;)Lcom/hivemq/client/rx/FlowableWithSingle;
    .locals 0
    .param p1    # Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;",
            ")",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/publish/Mqtt3Publish;",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/suback/Mqtt3SubAck;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->subscribePublishes(Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3Subscribe;)Lcom/hivemq/client/rx/FlowableWithSingle;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public subscribeStreamWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested<",
            "Lcom/hivemq/client/rx/FlowableWithSingle<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/publish/Mqtt3Publish;",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/suback/Mqtt3SubAck;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/mqtt3/o;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/o;-><init>(Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic subscribeStreamWith()Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3SubscribeBuilder$Nested$Start;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->subscribeStreamWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public subscribeWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested<",
            "Lio/reactivex/k0<",
            "Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/suback/Mqtt3SubAck;",
            ">;>;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/mqtt3/q;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/q;-><init>(Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic subscribeWith()Lcom/hivemq/client/mqtt/mqtt3/message/subscribe/Mqtt3SubscribeBuilder$Nested$Start;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->subscribeWith()Lcom/hivemq/client/internal/mqtt/message/subscribe/mqtt3/Mqtt3SubscribeViewBuilder$Nested;

    move-result-object v0

    return-object v0
.end method

.method public toAsync()Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3AsyncClientView;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3AsyncClientView;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->toAsync()Lcom/hivemq/client/internal/mqtt/MqttAsyncClient;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3AsyncClientView;-><init>(Lcom/hivemq/client/internal/mqtt/MqttAsyncClient;)V

    return-object v0
.end method

.method public bridge synthetic toAsync()Lcom/hivemq/client/mqtt/mqtt3/Mqtt3AsyncClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->toAsync()Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3AsyncClientView;

    move-result-object v0

    return-object v0
.end method

.method public toBlocking()Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3BlockingClientView;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3BlockingClientView;

    iget-object v1, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    invoke-virtual {v1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->toBlocking()Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3BlockingClientView;-><init>(Lcom/hivemq/client/internal/mqtt/MqttBlockingClient;)V

    return-object v0
.end method

.method public bridge synthetic toBlocking()Lcom/hivemq/client/mqtt/mqtt3/Mqtt3BlockingClient;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->toBlocking()Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3BlockingClientView;

    move-result-object v0

    return-object v0
.end method

.method public unsubscribe(Lcom/hivemq/client/mqtt/mqtt3/message/unsubscribe/Mqtt3Unsubscribe;)Lio/reactivex/c;
    .locals 1
    .param p1    # Lcom/hivemq/client/mqtt/mqtt3/message/unsubscribe/Mqtt3Unsubscribe;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/util/MqttChecks;->unsubscribe(Lcom/hivemq/client/mqtt/mqtt3/message/unsubscribe/Mqtt3Unsubscribe;)Lcom/hivemq/client/internal/mqtt/message/unsubscribe/MqttUnsubscribe;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->delegate:Lcom/hivemq/client/internal/mqtt/MqttRxClient;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/mqtt/MqttRxClient;->unsubscribe(Lcom/hivemq/client/mqtt/mqtt5/message/unsubscribe/Mqtt5Unsubscribe;)Lio/reactivex/k0;

    .line 10
    move-result-object p1

    .line 11
    invoke-virtual {p1}, Lio/reactivex/k0;->ignoreElement()Lio/reactivex/c;

    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->EXCEPTION_MAPPER_COMPLETABLE:Lqb/o;

    .line 17
    invoke-virtual {p1, v0}, Lio/reactivex/c;->onErrorResumeNext(Lqb/o;)Lio/reactivex/c;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method

.method public unsubscribeWith()Lcom/hivemq/client/internal/mqtt/message/unsubscribe/mqtt3/Mqtt3UnsubscribeViewBuilder$Nested;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/mqtt/message/unsubscribe/mqtt3/Mqtt3UnsubscribeViewBuilder$Nested<",
            "Lio/reactivex/c;",
            ">;"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/mqtt3/Mqtt3UnsubscribeViewBuilder$Nested;

    new-instance v1, Lcom/hivemq/client/internal/mqtt/mqtt3/p;

    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/p;-><init>(Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;)V

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/mqtt/message/unsubscribe/mqtt3/Mqtt3UnsubscribeViewBuilder$Nested;-><init>(Ljava/util/function/Function;)V

    return-object v0
.end method

.method public bridge synthetic unsubscribeWith()Lcom/hivemq/client/mqtt/mqtt3/message/unsubscribe/Mqtt3UnsubscribeBuilder$Nested$Start;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/mqtt/mqtt3/Mqtt3RxClientView;->unsubscribeWith()Lcom/hivemq/client/internal/mqtt/message/unsubscribe/mqtt3/Mqtt3UnsubscribeViewBuilder$Nested;

    move-result-object v0

    return-object v0
.end method
