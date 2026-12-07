.class public Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;
.source "HttpClientUpgradeHandler.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundHandler;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$SourceCodec;,
        Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeEvent;
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z


# instance fields
.field private final sourceCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$SourceCodec;

.field private final upgradeCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;

.field private upgradeRequested:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$SourceCodec;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObjectAggregator;-><init>(I)V

    .line 4
    const-string p3, "sourceCodec"

    .line 6
    invoke-static {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$SourceCodec;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->sourceCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$SourceCodec;

    .line 14
    const-string p1, "upgradeCodec"

    .line 16
    invoke-static {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;

    .line 22
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->upgradeCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;

    .line 24
    return-void
.end method

.method private static removeThisHandler(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->pipeline()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->name()Ljava/lang/String;

    .line 8
    move-result-object p0

    .line 9
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPipeline;->remove(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandler;

    .line 12
    return-void
.end method

.method private setUpgradeRequestHeaders(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;)V
    .locals 3

    .prologue
    .line 1
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->UPGRADE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 7
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->upgradeCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;

    .line 9
    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;->protocol()Ljava/lang/CharSequence;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->set(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 16
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 18
    const/4 v1, 0x2

    .line 19
    invoke-direct {v0, v1}, Ljava/util/LinkedHashSet;-><init>(I)V

    .line 22
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->upgradeCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;

    .line 24
    invoke-interface {v1, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;->setUpgradeHeaders(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;)Ljava/util/Collection;

    .line 27
    move-result-object p1

    .line 28
    invoke-interface {v0, p1}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 31
    new-instance p1, Ljava/lang/StringBuilder;

    .line 33
    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    .line 36
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 39
    move-result-object v0

    .line 40
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 43
    move-result v1

    .line 44
    if-eqz v1, :cond_0

    .line 46
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 49
    move-result-object v1

    .line 50
    check-cast v1, Ljava/lang/CharSequence;

    .line 52
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 55
    const/16 v1, 0x2c

    .line 57
    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    goto :goto_0

    .line 61
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderValues;->UPGRADE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 63
    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;)Ljava/lang/StringBuilder;

    .line 66
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 69
    move-result-object p2

    .line 70
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->CONNECTION:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    .line 72
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p2, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->add(Ljava/lang/CharSequence;Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    .line 79
    return-void
.end method


# virtual methods
.method public bind(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->bind(Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    return-void
.end method

.method public close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    return-void
.end method

.method public connect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->connect(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    return-void
.end method

.method protected decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;Ljava/util/List;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;",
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
    .line 2
    const-string v0, "Switching Protocols response with unexpected UPGRADE protocol: "

    const/4 v1, 0x0

    .line 3
    :try_start_0
    iget-boolean v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->upgradeRequested:Z

    if-eqz v2, :cond_5

    .line 4
    instance-of v2, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    if-eqz v2, :cond_0

    .line 5
    move-object v2, p2

    check-cast v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;

    .line 6
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->SWITCHING_PROTOCOLS:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;->status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;

    move-result-object v2

    invoke-virtual {v3, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    .line 7
    sget-object p3, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeEvent;->UPGRADE_REJECTED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeEvent;

    invoke-interface {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 8
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->removeThisHandler(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 9
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireChannelRead(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    return-void

    :catchall_0
    move-exception p2

    goto/16 :goto_3

    .line 10
    :cond_0
    instance-of v2, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    if-eqz v2, :cond_1

    .line 11
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    :try_start_1
    invoke-interface {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;->retain()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    .line 13
    invoke-interface {p3, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_0
    move-object v1, p2

    goto :goto_1

    :catchall_1
    move-exception p3

    move-object v1, p2

    move-object p2, p3

    goto :goto_3

    .line 14
    :cond_1
    :try_start_2
    invoke-super {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/MessageAggregator;->decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Ljava/util/List;)V

    .line 15
    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_2

    goto :goto_4

    :cond_2
    const/4 p2, 0x0

    .line 16
    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;

    goto :goto_0

    .line 17
    :goto_1
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;->headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;

    move-result-object p2

    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaderNames;->UPGRADE:Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;

    invoke-virtual {p2, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;->get(Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_4

    .line 18
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->upgradeCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;

    invoke-interface {v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;->protocol()Ljava/lang/CharSequence;

    move-result-object v2

    invoke-static {v2, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/AsciiString;->contentEqualsIgnoreCase(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_2

    .line 19
    :cond_3
    new-instance p3, Ljava/lang/IllegalStateException;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p3, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p3

    .line 20
    :cond_4
    :goto_2
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->sourceCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$SourceCodec;

    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$SourceCodec;->prepareUpgradeFrom(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 21
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->upgradeCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;

    invoke-interface {p2, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeCodec;->upgradeTo(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/FullHttpResponse;)V

    .line 22
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeEvent;->UPGRADE_SUCCESSFUL:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeEvent;

    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 23
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->sourceCodec:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$SourceCodec;

    invoke-interface {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$SourceCodec;->upgradeFrom(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    .line 24
    invoke-interface {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;->release()Z

    .line 25
    invoke-interface {p3}, Ljava/util/List;->clear()V

    .line 26
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->removeThisHandler(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    return-void

    .line 27
    :cond_5
    new-instance p2, Ljava/lang/IllegalStateException;

    const-string p3, "Read HTTP response without requesting protocol switch"

    invoke-direct {p2, p3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 28
    :goto_3
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCountUtil;->release(Ljava/lang/Object;)Z

    .line 29
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireExceptionCaught(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 30
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->removeThisHandler(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V

    :goto_4
    return-void
.end method

.method protected bridge synthetic decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;

    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->decode(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;Ljava/util/List;)V

    return-void
.end method

.method public deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->deregister(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    return-void
.end method

.method public disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->disconnect(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 4
    return-void
.end method

.method public flush(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->flush()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 4
    return-void
.end method

.method public read(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->read()Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 4
    return-void
.end method

.method public write(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 8
    return-void

    .line 9
    :cond_0
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->upgradeRequested:Z

    .line 11
    if-eqz v0, :cond_1

    .line 13
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 15
    const-string p2, "Attempting to write HTTP request with upgrade in progress"

    .line 17
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-interface {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;->setFailure(Ljava/lang/Throwable;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 23
    return-void

    .line 24
    :cond_1
    const/4 v0, 0x1

    .line 25
    iput-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->upgradeRequested:Z

    .line 27
    move-object v0, p2

    .line 28
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;

    .line 30
    invoke-direct {p0, p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler;->setUpgradeRequestHeaders(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;)V

    .line 33
    invoke-interface {p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundInvoker;->write(Ljava/lang/Object;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;

    .line 36
    sget-object p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeEvent;->UPGRADE_ISSUED:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpClientUpgradeHandler$UpgradeEvent;

    .line 38
    invoke-interface {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;->fireUserEventTriggered(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelHandlerContext;

    .line 41
    return-void
.end method
