.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;
.super Ljava/lang/Object;
.source "ChannelFutureListener.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/GenericFutureListener<",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFuture;",
        ">;"
    }
.end annotation


# static fields
.field public static final CLOSE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

.field public static final CLOSE_ON_FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

.field public static final FIRE_EXCEPTION_ON_FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;->CLOSE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 8
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener$2;

    .line 10
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener$2;-><init>()V

    .line 13
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;->CLOSE_ON_FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 15
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener$3;

    .line 17
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener$3;-><init>()V

    .line 20
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;->FIRE_EXCEPTION_ON_FAILURE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelFutureListener;

    .line 22
    return-void
.end method
