.class Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$1;
.super Ljava/lang/Object;
.source "AbstractNioByteChannel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioByteChannel;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->unsafe()Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$NioUnsafe;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$AbstractNioUnsafe;->flush0()V

    .line 12
    return-void
.end method
