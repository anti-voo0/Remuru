.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec$Encoder;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequestEncoder;
.source "HttpClientCodec.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "Encoder"
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

.field upgraded:Z


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec$Encoder;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequestEncoder;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec$1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec$Encoder;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;)V

    return-void
.end method


# virtual methods
.method protected encode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Ljava/lang/Object;",
            "Ljava/util/List<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec$Encoder;->upgraded:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-interface {p3, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    return-void

    .line 9
    :cond_0
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec$Encoder;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 15
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;)Ljava/util/Queue;

    .line 18
    move-result-object v0

    .line 19
    move-object v1, p2

    .line 20
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    .line 22
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;->method()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;

    .line 25
    move-result-object v1

    .line 26
    invoke-interface {v0, v1}, Ljava/util/Queue;->offer(Ljava/lang/Object;)Z

    .line 29
    :cond_1
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectEncoder;->encode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Ljava/util/List;)V

    .line 32
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec$Encoder;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 34
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;)Z

    .line 37
    move-result p1

    .line 38
    if-eqz p1, :cond_2

    .line 40
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec$Encoder;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 42
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;)Z

    .line 45
    move-result p1

    .line 46
    if-nez p1, :cond_2

    .line 48
    instance-of p1, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/LastHttpContent;

    .line 50
    if-eqz p1, :cond_2

    .line 52
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec$Encoder;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;

    .line 54
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientCodec;)Ljava/util/concurrent/atomic/AtomicLong;

    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    .line 61
    :cond_2
    return-void
.end method
