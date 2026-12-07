.class public final synthetic Lcom/hivemq/client/internal/mqtt/message/publish/mqtt3/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lqb/o;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;

    .line 3
    invoke-static {p1}, Lcom/hivemq/client/internal/mqtt/message/publish/mqtt3/Mqtt3PublishResultView;->of(Lcom/hivemq/client/mqtt/mqtt5/message/publish/Mqtt5PublishResult;)Lcom/hivemq/client/internal/mqtt/message/publish/mqtt3/Mqtt3PublishResultView;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
