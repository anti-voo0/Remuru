.class public final synthetic Lcom/hivemq/client/internal/netty/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFactory;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final newChannel()Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/nio/NioSocketChannel;-><init>()V

    .line 6
    return-object v0
.end method
