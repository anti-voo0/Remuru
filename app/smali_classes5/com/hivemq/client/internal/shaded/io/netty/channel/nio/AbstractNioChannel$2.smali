.class Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$2;
.super Ljava/lang/Object;
.source "AbstractNioChannel.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->setReadPending(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

.field final synthetic val$readPending:Z


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;Z)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 3
    iput-boolean p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$2;->val$readPending:Z

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;

    .line 3
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel$2;->val$readPending:Z

    .line 5
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/nio/AbstractNioChannel;Z)V

    .line 8
    return-void
.end method
