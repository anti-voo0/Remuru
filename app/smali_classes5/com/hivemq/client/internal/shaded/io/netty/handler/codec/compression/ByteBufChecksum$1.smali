.class Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$1;
.super Ljava/lang/Object;
.source "ByteBufChecksum.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/ByteProcessor;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public process(B)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/compression/ByteBufChecksum;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/zip/Checksum;->update(I)V

    .line 6
    const/4 p1, 0x1

    .line 7
    return p1
.end method
