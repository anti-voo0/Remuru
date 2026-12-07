.class Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;
.super Ljava/lang/Object;
.source "OpenSslSessionCache.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLSessionCache;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;
    }
.end annotation


# static fields
.field private static final DEFAULT_CACHE_SIZE:I

.field private static final EMPTY_SESSIONS:[Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;


# instance fields
.field private final engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

.field private final maximumCacheSize:Ljava/util/concurrent/atomic/AtomicInteger;

.field private sessionCounter:I

.field private final sessionTimeout:Ljava/util/concurrent/atomic/AtomicInteger;

.field private final sessions:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    new-array v0, v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 4
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->EMPTY_SESSIONS:[Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 6
    const-string v0, "javax.net.ssl.sessionCacheSize"

    .line 8
    const/16 v1, 0x5000

    .line 10
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SystemPropertyUtil;->getInt(Ljava/lang/String;I)I

    .line 13
    move-result v0

    .line 14
    if-ltz v0, :cond_0

    .line 16
    sput v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->DEFAULT_CACHE_SIZE:I

    .line 18
    return-void

    .line 19
    :cond_0
    sput v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->DEFAULT_CACHE_SIZE:I

    .line 21
    return-void
.end method

.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$1;

    .line 6
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;)V

    .line 9
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    .line 11
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 13
    sget v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->DEFAULT_CACHE_SIZE:I

    .line 15
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 18
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->maximumCacheSize:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 20
    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    .line 22
    const/16 v1, 0x12c

    .line 24
    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    .line 27
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessionTimeout:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 29
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 31
    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;)Ljava/util/concurrent/atomic/AtomicInteger;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->maximumCacheSize:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    return-object p0
.end method

.method private expungeInvalidSessions()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    .line 3
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 13
    move-result-wide v0

    .line 14
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    .line 16
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 19
    move-result-object v2

    .line 20
    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 23
    move-result-object v2

    .line 24
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    move-result v3

    .line 28
    if-eqz v3, :cond_2

    .line 30
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Ljava/util/Map$Entry;

    .line 36
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 39
    move-result-object v3

    .line 40
    check-cast v3, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;

    .line 42
    invoke-virtual {v3, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->isValid(J)Z

    .line 45
    move-result v4

    .line 46
    if-eqz v4, :cond_1

    .line 48
    goto :goto_1

    .line 49
    :cond_1
    invoke-interface {v2}, Ljava/util/Iterator;->remove()V

    .line 52
    invoke-direct {p0, v3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->notifyRemovalAndFree(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;)V

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    :goto_1
    return-void
.end method

.method private notifyRemovalAndFree(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;)V
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessionRemoved(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;)V

    .line 4
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->free()V

    .line 7
    return-void
.end method


# virtual methods
.method declared-synchronized clear()V
    .locals 2

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    .line 4
    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 7
    move-result-object v0

    .line 8
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object v0

    .line 12
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 21
    move-result-object v1

    .line 22
    check-cast v1, Ljava/util/Map$Entry;

    .line 24
    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;

    .line 30
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 33
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->notifyRemovalAndFree(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception v0

    .line 38
    goto :goto_1

    .line 39
    :cond_0
    monitor-exit p0

    .line 40
    return-void

    .line 41
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 42
    throw v0
.end method

.method final declared-synchronized containsSessionWithId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)Z
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 7
    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    .line 9
    return p1

    .line 10
    :catchall_0
    move-exception p1

    .line 11
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 12
    throw p1
.end method

.method final getIds()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    .line 4
    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->EMPTY_SESSIONS:[Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 10
    invoke-interface {v0, v1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    .line 13
    move-result-object v0

    .line 14
    check-cast v0, [Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;

    .line 16
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    new-instance v1, Ljava/util/ArrayList;

    .line 19
    array-length v2, v0

    .line 20
    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 23
    array-length v2, v0

    .line 24
    const/4 v3, 0x0

    .line 25
    :goto_0
    if-ge v3, v2, :cond_1

    .line 27
    aget-object v4, v0, v3

    .line 29
    invoke-interface {v4}, Ljavax/net/ssl/SSLSession;->isValid()Z

    .line 32
    move-result v5

    .line 33
    if-eqz v5, :cond_0

    .line 35
    invoke-interface {v4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;->sessionId()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    .line 38
    move-result-object v4

    .line 39
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 42
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 44
    goto :goto_0

    .line 45
    :cond_1
    return-object v1

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 48
    throw v0
.end method

.method public final getSession(J[B)J
    .locals 1

    .prologue
    .line 1
    new-instance p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    invoke-direct {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;-><init>([B)V

    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;

    const-wide/16 p2, -0x1

    if-nez p1, :cond_0

    .line 4
    monitor-exit p0

    return-wide p2

    :catchall_0
    move-exception p1

    goto :goto_1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->isValid()Z

    move-result v0

    if-eqz v0, :cond_3

    .line 6
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->upRef()Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_0

    .line 7
    :cond_1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->shouldBeSingleUse()Z

    move-result p2

    if-eqz p2, :cond_2

    .line 8
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->sessionId()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    move-result-object p2

    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->removeSessionWithId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V

    .line 9
    :cond_2
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->updateLastAccessedTime()V

    .line 11
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->session()J

    move-result-wide p1

    return-wide p1

    .line 12
    :cond_3
    :goto_0
    :try_start_1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->sessionId()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->removeSessionWithId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V

    .line 13
    monitor-exit p0

    return-wide p2

    .line 14
    :goto_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method final declared-synchronized getSession(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSession;
    .locals 1

    .prologue
    monitor-enter p0

    .line 15
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;

    if-eqz p1, :cond_0

    .line 16
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->isValid()Z

    move-result v0

    if-nez v0, :cond_0

    .line 17
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->sessionId()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->removeSessionWithId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 18
    monitor-exit p0

    const/4 p1, 0x0

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    .line 19
    :cond_0
    monitor-exit p0

    return-object p1

    :goto_0
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method final getSessionCacheSize()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->maximumCacheSize:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method final getSessionTimeout()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessionTimeout:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method final declared-synchronized removeSessionWithId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V
    .locals 1

    .prologue
    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    move-result-object p1

    .line 8
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;

    .line 10
    if-eqz p1, :cond_0

    .line 12
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->notifyRemovalAndFree(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    goto :goto_0

    .line 16
    :catchall_0
    move-exception p1

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    :goto_0
    monitor-exit p0

    .line 19
    return-void

    .line 20
    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    throw p1
.end method

.method public final sessionCreated(JJ)Z
    .locals 7

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;->get(J)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    move-result-object p1

    const/4 p2, 0x0

    if-nez p1, :cond_0

    return p2

    .line 3
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;

    invoke-virtual {p1}, Ljavax/net/ssl/SSLEngine;->getPeerHost()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, Ljavax/net/ssl/SSLEngine;->getPeerPort()I

    move-result v4

    .line 4
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->getSessionTimeout()I

    move-result v1

    int-to-long v1, v1

    const-wide/16 v5, 0x3e8

    mul-long/2addr v5, v1

    move-wide v1, p3

    invoke-direct/range {v0 .. v6}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;-><init>(JLjava/lang/String;IJ)V

    .line 5
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->sessionId()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    move-result-object p3

    invoke-virtual {p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->setSessionId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V

    .line 6
    monitor-enter p0

    .line 7
    :try_start_0
    iget p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessionCounter:I

    const/4 p3, 0x1

    add-int/2addr p1, p3

    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessionCounter:I

    const/16 p4, 0xff

    if-ne p1, p4, :cond_1

    .line 8
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessionCounter:I

    .line 9
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->expungeInvalidSessions()V

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    .line 10
    :cond_1
    :goto_0
    invoke-virtual {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessionCreated(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;)Z

    move-result p1

    if-nez p1, :cond_2

    .line 11
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->close()V

    .line 12
    monitor-exit p0

    return p2

    .line 13
    :cond_2
    iget-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessions:Ljava/util/Map;

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;->sessionId()Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    move-result-object p2

    invoke-interface {p1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;

    if-eqz p1, :cond_3

    .line 14
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->notifyRemovalAndFree(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;)V

    .line 15
    :cond_3
    monitor-exit p0

    return p3

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method protected sessionCreated(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;)Z
    .locals 0

    .prologue
    .line 1
    const/4 p1, 0x1

    return p1
.end method

.method protected sessionRemoved(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method setSession(JLjava/lang/String;I)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method final setSessionCacheSize(I)V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->maximumCacheSize:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 6
    move-result v0

    .line 7
    int-to-long v0, v0

    .line 8
    int-to-long v2, p1

    .line 9
    cmp-long v0, v0, v2

    .line 11
    if-gtz v0, :cond_1

    .line 13
    if-nez p1, :cond_0

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    return-void

    .line 17
    :cond_1
    :goto_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->clear()V

    .line 20
    return-void
.end method

.method final setSessionTimeout(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->sessionTimeout:Ljava/util/concurrent/atomic/AtomicInteger;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndSet(I)I

    .line 6
    move-result v0

    .line 7
    if-le v0, p1, :cond_0

    .line 9
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->clear()V

    .line 12
    :cond_0
    return-void
.end method
