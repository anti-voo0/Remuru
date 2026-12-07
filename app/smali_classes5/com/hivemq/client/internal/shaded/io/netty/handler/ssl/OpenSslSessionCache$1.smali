.class Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$1;
.super Ljava/util/LinkedHashMap;
.source "OpenSslSessionCache.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/LinkedHashMap<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;",
        ">;"
    }
.end annotation


# static fields
.field private static final serialVersionUID:J = -0x6be1b80ac06cecb0L


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 3
    invoke-direct {p0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method protected removeEldestEntry(Ljava/util/Map$Entry;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map$Entry<",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$NativeSslSession;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->access$000(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;)Ljava/util/concurrent/atomic/AtomicInteger;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    .line 10
    move-result v0

    .line 11
    if-ltz v0, :cond_0

    .line 13
    invoke-virtual {p0}, Ljava/util/AbstractMap;->size()I

    .line 16
    move-result v1

    .line 17
    if-le v1, v0, :cond_0

    .line 19
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;

    .line 21
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;

    .line 27
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionCache;->removeSessionWithId(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionId;)V

    .line 30
    :cond_0
    const/4 p1, 0x0

    .line 31
    return p1
.end method
