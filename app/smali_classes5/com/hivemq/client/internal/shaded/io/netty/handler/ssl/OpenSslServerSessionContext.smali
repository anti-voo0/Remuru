.class public final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslServerSessionContext;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;
.source "OpenSslServerSessionContext.java"


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;)V
    .locals 6

    .prologue
    .line 1
    sget-wide v3, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_SESS_CACHE_SERVER:J

    .line 3
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 5
    iget-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 7
    invoke-direct {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;)V

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    move-object v2, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;JLcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;)V

    .line 16
    return-void
.end method


# virtual methods
.method public setSessionIdContext([B)Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctxLock:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 5
    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 12
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 14
    iget-wide v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctx:J

    .line 16
    invoke-static {v1, v2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setSessionIdContext(J[B)Z

    .line 19
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 23
    return p1

    .line 24
    :catchall_0
    move-exception p1

    .line 25
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 28
    throw p1
.end method
