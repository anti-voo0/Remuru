.class public Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
.source "UnixChannelOption.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final DOMAIN_SOCKET_READ_MODE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;",
            ">;"
        }
    .end annotation
.end field

.field public static final SO_REUSEPORT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "SO_REUSEPORT"

    .line 3
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;

    .line 5
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;->SO_REUSEPORT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 11
    const-string v0, "DOMAIN_SOCKET_READ_MODE"

    .line 13
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;->DOMAIN_SOCKET_READ_MODE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 19
    return-void
.end method

.method protected constructor <init>()V
    .locals 1

    .prologue
    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method constructor <init>(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;-><init>(Ljava/lang/String;)V

    return-void
.end method
