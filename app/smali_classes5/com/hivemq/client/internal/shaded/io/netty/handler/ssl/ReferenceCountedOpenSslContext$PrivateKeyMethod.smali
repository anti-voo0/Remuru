.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$PrivateKeyMethod;
.super Ljava/lang/Object;
.source "ReferenceCountedOpenSslContext.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/SSLPrivateKeyMethod;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "PrivateKeyMethod"
.end annotation


# instance fields
.field private final engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

.field private final keyMethod:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKeyMethod;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKeyMethod;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$PrivateKeyMethod;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$PrivateKeyMethod;->keyMethod:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKeyMethod;

    .line 8
    return-void
.end method


# virtual methods
.method public decrypt(J[B)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$PrivateKeyMethod;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;J)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 6
    move-result-object p1

    .line 7
    :try_start_0
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$PrivateKeyMethod;->keyMethod:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKeyMethod;

    .line 9
    invoke-interface {p2, p1, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKeyMethod;->decrypt(Ljavax/net/ssl/SSLEngine;[B)[B

    .line 12
    move-result-object p2

    .line 13
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$500([B)[B

    .line 16
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return-object p1

    .line 18
    :catch_0
    move-exception p2

    .line 19
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->initHandshakeException(Ljava/lang/Throwable;)V

    .line 22
    throw p2
.end method

.method public sign(JI[B)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$PrivateKeyMethod;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;J)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 6
    move-result-object p1

    .line 7
    :try_start_0
    iget-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$PrivateKeyMethod;->keyMethod:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKeyMethod;

    .line 9
    invoke-interface {p2, p1, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslPrivateKeyMethod;->sign(Ljavax/net/ssl/SSLEngine;I[B)[B

    .line 12
    move-result-object p2

    .line 13
    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$500([B)[B

    .line 16
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    return-object p1

    .line 18
    :catch_0
    move-exception p2

    .line 19
    invoke-virtual {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;->initHandshakeException(Ljava/lang/Throwable;)V

    .line 22
    throw p2
.end method
