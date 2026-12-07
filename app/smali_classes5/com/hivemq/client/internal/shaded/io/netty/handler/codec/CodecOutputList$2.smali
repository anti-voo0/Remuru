.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList$2;
.super Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;
.source "CodecOutputList.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal<",
        "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList$CodecOutputLists;",
        ">;"
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/FastThreadLocal;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method protected initialValue()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList$CodecOutputLists;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList$CodecOutputLists;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList$CodecOutputLists;-><init>(I)V

    return-object v0
.end method

.method protected bridge synthetic initialValue()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList$2;->initialValue()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/CodecOutputList$CodecOutputLists;

    move-result-object v0

    return-object v0
.end method
