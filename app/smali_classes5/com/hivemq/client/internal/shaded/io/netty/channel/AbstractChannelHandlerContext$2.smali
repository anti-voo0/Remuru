.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$2;
.super Ljava/lang/Object;
.source "AbstractChannelHandlerContext.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->invokeChannelUnregistered(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic val$next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$2;->val$next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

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
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext$2;->val$next:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V

    .line 6
    return-void
.end method
