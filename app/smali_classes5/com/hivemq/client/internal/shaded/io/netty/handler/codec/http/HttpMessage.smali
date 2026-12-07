.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;
.super Ljava/lang/Object;
.source "HttpMessage.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpObject;


# virtual methods
.method public abstract getProtocolVersion()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract headers()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpHeaders;
.end method

.method public abstract protocolVersion()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;
.end method

.method public abstract setProtocolVersion(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;
.end method
