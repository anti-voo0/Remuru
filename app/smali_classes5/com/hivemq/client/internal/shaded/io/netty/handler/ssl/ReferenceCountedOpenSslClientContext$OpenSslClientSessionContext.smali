.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext$OpenSslClientSessionContext;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslSessionContext;
.source "ReferenceCountedOpenSslClientContext.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslClientContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "OpenSslClientSessionContext"
.end annotation


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslKeyMaterialProvider;)V
    .locals 6

    .prologue
    .line 1
    sget-wide v3, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSL;->SSL_SESS_CACHE_CLIENT:J

    .line 3
    new-instance v5, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientSessionCache;

    .line 5
    iget-object v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 7
    invoke-direct {v5, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslClientSessionCache;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;)V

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
