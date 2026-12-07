.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod;
.super Ljava/lang/Object;
.source "ReferenceCountedOpenSslContext.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/AsyncSSLPrivateKeyMethod;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "AsyncPrivateKeyMethod"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod$ResultCallbackListener;
    }
.end annotation


# instance fields
.field private final engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

.field private final keyMethod:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslAsyncPrivateKeyMethod;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslAsyncPrivateKeyMethod;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 6
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod;->keyMethod:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslAsyncPrivateKeyMethod;

    .line 8
    return-void
.end method


# virtual methods
.method public decrypt(J[BLcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/ResultCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(J[B",
            "Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/ResultCallback<",
            "[B>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;J)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod;->keyMethod:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslAsyncPrivateKeyMethod;

    .line 9
    invoke-interface {v1, v0, p3}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslAsyncPrivateKeyMethod;->decrypt(Ljavax/net/ssl/SSLEngine;[B)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 12
    move-result-object p3

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod$ResultCallbackListener;

    .line 15
    invoke-direct {v1, v0, p1, p2, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod$ResultCallbackListener;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;JLcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/ResultCallback;)V

    .line 18
    invoke-interface {p3, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    :try_end_0
    .catch Ljavax/net/ssl/SSLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-void

    .line 22
    :catch_0
    move-exception p3

    .line 23
    invoke-interface {p4, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/ResultCallback;->onError(JLjava/lang/Throwable;)V

    .line 26
    return-void
.end method

.method public sign(JI[BLcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/ResultCallback;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JI[B",
            "Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/ResultCallback<",
            "[B>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod;->engineMap:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;

    .line 3
    invoke-static {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext;->access$400(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslEngineMap;J)Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod;->keyMethod:Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslAsyncPrivateKeyMethod;

    .line 9
    invoke-interface {v1, v0, p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/OpenSslAsyncPrivateKeyMethod;->sign(Ljavax/net/ssl/SSLEngine;I[B)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;

    .line 12
    move-result-object p3

    .line 13
    new-instance p4, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod$ResultCallbackListener;

    .line 15
    invoke-direct {p4, v0, p1, p2, p5}, Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslContext$AsyncPrivateKeyMethod$ResultCallbackListener;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/ssl/ReferenceCountedOpenSslEngine;JLcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/ResultCallback;)V

    .line 18
    invoke-interface {p3, p4}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;->addListener(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;)Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/Future;
    :try_end_0
    .catch Ljavax/net/ssl/SSLException; {:try_start_0 .. :try_end_0} :catch_0

    .line 21
    return-void

    .line 22
    :catch_0
    move-exception p3

    .line 23
    invoke-interface {p5, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/internal/tcnative/ResultCallback;->onError(JLjava/lang/Throwable;)V

    .line 26
    return-void
.end method
