.class abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;
.super Ljava/lang/Object;
.source "DefaultChannelPipeline.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x40a
    name = "PendingHandlerCallback"
.end annotation


# instance fields
.field final ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

.field next:Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPipeline$PendingHandlerCallback;->ctx:Lcom/hivemq/client/internal/shaded/io/netty/channel/AbstractChannelHandlerContext;

    .line 6
    return-void
.end method


# virtual methods
.method abstract execute()V
.end method
