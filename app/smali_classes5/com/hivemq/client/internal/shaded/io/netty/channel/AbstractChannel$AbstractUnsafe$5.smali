.class Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;
.super Ljava/lang/Object;
.source "AbstractChannel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->close(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Ljava/lang/Throwable;Ljava/nio/channels/ClosedChannelException;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

.field final synthetic val$cause:Ljava/lang/Throwable;

.field final synthetic val$closeCause:Ljava/nio/channels/ClosedChannelException;

.field final synthetic val$notify:Z

.field final synthetic val$outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

.field final synthetic val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field final synthetic val$wasActive:Z


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;Ljava/lang/Throwable;ZLjava/nio/channels/ClosedChannelException;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 3
    iput-object p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 5
    iput-object p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->val$outboundBuffer:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOutboundBuffer;

    .line 7
    iput-object p4, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->val$cause:Ljava/lang/Throwable;

    .line 9
    iput-boolean p5, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->val$notify:Z

    .line 11
    iput-object p6, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->val$closeCause:Ljava/nio/channels/ClosedChannelException;

    .line 13
    iput-boolean p7, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->val$wasActive:Z

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->val$promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->access$900(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 10
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5$1;

    .line 12
    invoke-direct {v1, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;)V

    .line 15
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->access$1100(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Ljava/lang/Runnable;)V

    .line 18
    return-void

    .line 19
    :catchall_0
    move-exception v0

    .line 20
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;

    .line 22
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5$1;

    .line 24
    invoke-direct {v2, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5$1;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe$5;)V

    .line 27
    invoke-static {v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;->access$1100(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannel$AbstractUnsafe;Ljava/lang/Runnable;)V

    .line 30
    throw v0
.end method
