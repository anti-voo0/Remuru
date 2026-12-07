.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;
.super Ljava/lang/Object;
.source "HttpRequest.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMessage;


# virtual methods
.method public abstract getMethod()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract getUri()Ljava/lang/String;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract method()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;
.end method

.method public abstract setMethod(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpMethod;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;
.end method

.method public abstract setProtocolVersion(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpVersion;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;
.end method

.method public abstract setUri(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/http/HttpRequest;
.end method

.method public abstract uri()Ljava/lang/String;
.end method
