.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;
.super Ljava/lang/Object;
.source "HttpResponse.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;


# virtual methods
.method public abstract getStatus()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract setProtocolVersion(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;
.end method

.method public abstract setStatus(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponse;
.end method

.method public abstract status()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpResponseStatus;
.end method
