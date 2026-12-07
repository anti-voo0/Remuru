.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher;
.super Ljava/lang/Object;
.source "ReferenceCountedOpenSslServerContext.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SniHostNameMatcher;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslServerContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "OpenSslSniHostnameMatcher"
.end annotation


# instance fields
.field private final engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 6
    return-void
.end method


# virtual methods
.method public match(JLjava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslServerContext$OpenSslSniHostnameMatcher;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;->get(J)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    sget-object p1, Lcom/hivemq/client/internal/shaded/io/netty/util/CharsetUtil;->UTF_8:Ljava/nio/charset/Charset;

    .line 11
    invoke-virtual {p3, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->checkSniHostnameMatch([B)Z

    .line 18
    move-result p1

    .line 19
    return p1

    .line 20
    :cond_0
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslServerContext;->access$000()Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;

    .line 23
    move-result-object p3

    .line 24
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 27
    move-result-object p1

    .line 28
    const-string p2, "No ReferenceCountedOpenSslEngine found for SSL pointer: {}"

    .line 30
    invoke-interface {p3, p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/logging/InternalLogger;->warn(Ljava/lang/String;Ljava/lang/Object;)V

    .line 33
    const/4 p1, 0x0

    .line 34
    return p1
.end method
