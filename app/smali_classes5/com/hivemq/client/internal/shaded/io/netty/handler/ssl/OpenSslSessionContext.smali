.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;
.super Ljava/lang/Object;
.source "OpenSslSessionContext.java"

# interfaces
.implements Ljavax/net/ssl/SSLSessionContext;


# instance fields
.field final context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

.field private final mask:J

.field private final provider:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;

.field private final sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

.field private final stats:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionStats;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;JLcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->provider:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;

    .line 8
    iput-wide p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->mask:J

    .line 10
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionStats;

    .line 12
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionStats;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;)V

    .line 15
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->stats:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionStats;

    .line 17
    iput-object p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 19
    iget-wide p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctx:J

    .line 21
    invoke-static {p1, p2, p5}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setSSLSessionCache(JLcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLSessionCache;)V

    .line 24
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 3
    return-object p0
.end method


# virtual methods
.method final destroy()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->provider:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;->destroy()V

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 10
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->clear()V

    .line 13
    return-void
.end method

.method public getIds()Ljava/util/Enumeration;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Enumeration<",
            "[B>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext$1;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;)V

    .line 6
    return-object v0
.end method

.method public getSession([B)Ljavax/net/ssl/SSLSession;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 3
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    .line 5
    invoke-direct {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;-><init>([B)V

    .line 8
    invoke-virtual {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->getSession(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public getSessionCacheSize()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->getSessionCacheSize()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public getSessionTimeout()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->getSessionTimeout()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method final isInCache(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->containsSessionWithId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public isSessionCacheEnabled()Z
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctxLock:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 5
    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->readLock()Ljava/util/concurrent/locks/Lock;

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
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->getSessionCacheMode(J)J

    .line 19
    move-result-wide v1

    .line 20
    iget-wide v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->mask:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    and-long/2addr v1, v3

    .line 23
    const-wide/16 v3, 0x0

    .line 25
    cmp-long v1, v1, v3

    .line 27
    if-eqz v1, :cond_0

    .line 29
    const/4 v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const/4 v1, 0x0

    .line 32
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 35
    return v1

    .line 36
    :catchall_0
    move-exception v1

    .line 37
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 40
    throw v1
.end method

.method final removeFromCache(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 3
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->removeSessionWithId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V

    .line 6
    return-void
.end method

.method public setSessionCacheEnabled(Z)V
    .locals 5

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->mask:J

    .line 5
    sget-wide v2, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_SESS_CACHE_NO_INTERNAL_LOOKUP:J

    .line 7
    or-long/2addr v0, v2

    .line 8
    sget-wide v2, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_SESS_CACHE_NO_INTERNAL_STORE:J

    .line 10
    or-long/2addr v0, v2

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    sget-wide v0, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_SESS_CACHE_OFF:J

    .line 14
    :goto_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 16
    iget-object v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctxLock:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 18
    invoke-interface {v2}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 25
    :try_start_0
    iget-object v3, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 27
    iget-wide v3, v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctx:J

    .line 29
    invoke-static {v3, v4, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setSessionCacheMode(JJ)J

    .line 32
    if-nez p1, :cond_1

    .line 34
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 36
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    goto :goto_1

    .line 40
    :catchall_0
    move-exception p1

    .line 41
    goto :goto_2

    .line 42
    :cond_1
    :goto_1
    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 45
    return-void

    .line 46
    :goto_2
    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 49
    throw p1
.end method

.method public setSessionCacheSize(I)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "size"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 8
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->setSessionCacheSize(I)V

    .line 11
    return-void
.end method

.method setSessionFromCache(Ljava/lang/String;IJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 3
    invoke-virtual {v0, p3, p4, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->setSession(JLjava/lang/String;I)V

    .line 6
    return-void
.end method

.method public setSessionTimeout(I)V
    .locals 5

    .prologue
    .line 1
    const-string v0, "seconds"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 6
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 8
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctxLock:Ljava/util/concurrent/locks/ReadWriteLock;

    .line 10
    invoke-interface {v0}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    .line 13
    move-result-object v0

    .line 14
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 17
    :try_start_0
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    .line 19
    iget-wide v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctx:J

    .line 21
    int-to-long v3, p1

    .line 22
    invoke-static {v1, v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setSessionCacheTimeout(JJ)J

    .line 25
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->sessionCache:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 27
    invoke-virtual {v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->setSessionTimeout(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 30
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 38
    throw p1
.end method

.method public setTicketKeys([B)V
    .locals 9
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    rem-int/lit8 v0, v0, 0x30

    if-nez v0, :cond_1

    .line 2
    array-length v0, p1

    div-int/lit8 v0, v0, 0x30

    new-array v1, v0, [Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SessionTicketKey;

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v2, v0, :cond_0

    const/16 v4, 0x10

    .line 3
    invoke-static {p1, v3, v4}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v5

    add-int/lit8 v6, v3, 0x10

    .line 4
    invoke-static {p1, v6, v4}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v7

    add-int/lit8 v8, v2, 0x10

    .line 5
    invoke-static {p1, v6, v4}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v4

    add-int/lit8 v3, v3, 0x20

    .line 6
    new-instance v6, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SessionTicketKey;

    invoke-direct {v6, v5, v7, v4}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SessionTicketKey;-><init>([B[B[B)V

    aput-object v6, v1, v8

    add-int/lit8 v2, v2, 0x11

    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctxLock:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {p1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object p1

    .line 8
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 9
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    iget-wide v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctx:J

    sget v0, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_OP_NO_TICKET:I

    invoke-static {v2, v3, v0}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->clearOptions(JI)V

    .line 10
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    iget-wide v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctx:J

    invoke-static {v2, v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setSessionTicketKeys(J[Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SessionTicketKey;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-void

    :catchall_0
    move-exception v0

    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 12
    throw v0

    .line 13
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "keys.length % 48 != 0"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public varargs setTicketKeys([Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionTicketKey;)V
    .locals 5

    .prologue
    .line 14
    const-string v0, "keys"

    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 15
    array-length v0, p1

    new-array v1, v0, [Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SessionTicketKey;

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    .line 16
    aget-object v3, p1, v2

    iget-object v3, v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionTicketKey;->key:Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SessionTicketKey;

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 17
    :cond_0
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctxLock:Ljava/util/concurrent/locks/ReadWriteLock;

    invoke-interface {p1}, Ljava/util/concurrent/locks/ReadWriteLock;->writeLock()Ljava/util/concurrent/locks/Lock;

    move-result-object p1

    .line 18
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 19
    :try_start_0
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    iget-wide v2, v2, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctx:J

    sget v4, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_OP_NO_TICKET:I

    invoke-static {v2, v3, v4}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->clearOptions(JI)V

    if-lez v0, :cond_1

    .line 20
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->context:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;

    iget-wide v2, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->ctx:J

    invoke-static {v2, v3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLContext;->setSessionTicketKeys(J[Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SessionTicketKey;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    .line 21
    :cond_1
    :goto_1
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    return-void

    :goto_2
    invoke-interface {p1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 22
    throw v0
.end method

.method public stats()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionStats;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->stats:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionStats;

    .line 3
    return-object v0
.end method

.method final useKeyManager()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;->provider:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method
