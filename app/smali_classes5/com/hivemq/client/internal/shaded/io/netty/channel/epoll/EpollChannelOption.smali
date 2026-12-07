.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;
.source "EpollChannelOption.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption<",
        "TT;>;"
    }
.end annotation


# static fields
.field public static final EPOLL_MODE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;",
            ">;"
        }
    .end annotation
.end field

.field public static final IP_FREEBIND:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final IP_RECVORIGDSTADDR:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final IP_TRANSPARENT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final MAX_DATAGRAM_PAYLOAD_SIZE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final SO_BUSY_POLL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final TCP_CORK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final TCP_DEFER_ACCEPT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final TCP_FASTOPEN:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final TCP_FASTOPEN_CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final TCP_KEEPCNT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final TCP_KEEPIDLE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final TCP_KEEPINTVL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final TCP_MD5SIG:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/util/Map<",
            "Ljava/net/InetAddress;",
            "[B>;>;"
        }
    .end annotation
.end field

.field public static final TCP_NOTSENT_LOWAT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field public static final TCP_QUICKACK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public static final TCP_USER_TIMEOUT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public static final UDP_GRO:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;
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
    const-string v0, "TCP_CORK"

    .line 3
    const-class v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;

    .line 5
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 8
    move-result-object v0

    .line 9
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_CORK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 11
    const-string v0, "TCP_NOTSENT_LOWAT"

    .line 13
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 16
    move-result-object v0

    .line 17
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_NOTSENT_LOWAT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 19
    const-string v0, "TCP_KEEPIDLE"

    .line 21
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPIDLE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 27
    const-string v0, "TCP_KEEPINTVL"

    .line 29
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 32
    move-result-object v0

    .line 33
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPINTVL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 35
    const-string v0, "TCP_KEEPCNT"

    .line 37
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 40
    move-result-object v0

    .line 41
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPCNT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 43
    const-string v0, "TCP_USER_TIMEOUT"

    .line 45
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 48
    move-result-object v0

    .line 49
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_USER_TIMEOUT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 51
    const-string v0, "IP_FREEBIND"

    .line 53
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 56
    move-result-object v0

    .line 57
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_FREEBIND:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 59
    const-string v0, "IP_TRANSPARENT"

    .line 61
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 64
    move-result-object v0

    .line 65
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_TRANSPARENT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 67
    const-string v0, "IP_RECVORIGDSTADDR"

    .line 69
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 72
    move-result-object v0

    .line 73
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_RECVORIGDSTADDR:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 75
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_FASTOPEN:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 77
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_FASTOPEN:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 79
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_FASTOPEN_CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 81
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_FASTOPEN_CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 83
    const-string v0, "TCP_DEFER_ACCEPT"

    .line 85
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 88
    move-result-object v0

    .line 89
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_DEFER_ACCEPT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 91
    const-string v0, "TCP_QUICKACK"

    .line 93
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 96
    move-result-object v0

    .line 97
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_QUICKACK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 99
    const-string v0, "SO_BUSY_POLL"

    .line 101
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 104
    move-result-object v0

    .line 105
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->SO_BUSY_POLL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 107
    const-string v0, "EPOLL_MODE"

    .line 109
    invoke-static {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 112
    move-result-object v0

    .line 113
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->EPOLL_MODE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 115
    const-string v0, "TCP_MD5SIG"

    .line 117
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 120
    move-result-object v0

    .line 121
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_MD5SIG:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 123
    const-string v0, "MAX_DATAGRAM_PAYLOAD_SIZE"

    .line 125
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 128
    move-result-object v0

    .line 129
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->MAX_DATAGRAM_PAYLOAD_SIZE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 131
    const-string v0, "UDP_GRO"

    .line 133
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->valueOf(Ljava/lang/String;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 136
    move-result-object v0

    .line 137
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->UDP_GRO:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 139
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;-><init>()V

    .line 4
    return-void
.end method
