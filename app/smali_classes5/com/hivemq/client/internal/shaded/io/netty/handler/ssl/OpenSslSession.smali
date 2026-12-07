.class interface abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;
.super Ljava/lang/Object;
.source "OpenSslSession.java"

# interfaces
.implements Ljavax/net/ssl/SSLSession;


# virtual methods
.method public abstract getSessionContext()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;
.end method

.method public abstract handshakeFinished([BLjava/lang/String;Ljava/lang/String;[B[[BJJ)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljavax/net/ssl/SSLException;
        }
    .end annotation
.end method

.method public abstract sessionId()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;
.end method

.method public abstract setLocalCertificate([Ljava/security/cert/Certificate;)V
.end method

.method public abstract setSessionId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V
.end method

.method public abstract tryExpandApplicationBufferSize(I)V
.end method
