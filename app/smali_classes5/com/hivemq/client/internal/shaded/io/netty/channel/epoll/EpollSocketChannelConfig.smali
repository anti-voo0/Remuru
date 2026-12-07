.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
.source "EpollSocketChannelConfig.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;


# instance fields
.field private volatile allowHalfClosure:Z

.field private volatile tcpFastopen:Z


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 4
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->canEnableTcpNoDelayByDefault()Z

    .line 7
    move-result p1

    .line 8
    if-eqz p1, :cond_0

    .line 10
    const/4 p1, 0x1

    .line 11
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpNoDelay(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 14
    :cond_0
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->calculateMaxBytesPerGatheringWrite()V

    .line 17
    return-void
.end method

.method private calculateMaxBytesPerGatheringWrite()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getSendBufferSize()I

    .line 4
    move-result v0

    .line 5
    shl-int/lit8 v0, v0, 0x1

    .line 7
    if-lez v0, :cond_0

    .line 9
    int-to-long v0, v0

    .line 10
    invoke-virtual {p0, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setMaxBytesPerGatheringWrite(J)V

    .line 13
    :cond_0
    return-void
.end method


# virtual methods
.method public getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_RCVBUF:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getReceiveBufferSize()I

    .line 8
    move-result p1

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 12
    move-result-object p1

    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_SNDBUF:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 16
    if-ne p1, v0, :cond_1

    .line 18
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getSendBufferSize()I

    .line 21
    move-result p1

    .line 22
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 25
    move-result-object p1

    .line 26
    return-object p1

    .line 27
    :cond_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_NODELAY:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 29
    if-ne p1, v0, :cond_2

    .line 31
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->isTcpNoDelay()Z

    .line 34
    move-result p1

    .line 35
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 38
    move-result-object p1

    .line 39
    return-object p1

    .line 40
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_KEEPALIVE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 42
    if-ne p1, v0, :cond_3

    .line 44
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->isKeepAlive()Z

    .line 47
    move-result p1

    .line 48
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_REUSEADDR:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 55
    if-ne p1, v0, :cond_4

    .line 57
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->isReuseAddress()Z

    .line 60
    move-result p1

    .line 61
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 64
    move-result-object p1

    .line 65
    return-object p1

    .line 66
    :cond_4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_LINGER:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 68
    if-ne p1, v0, :cond_5

    .line 70
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getSoLinger()I

    .line 73
    move-result p1

    .line 74
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :cond_5
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->IP_TOS:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 81
    if-ne p1, v0, :cond_6

    .line 83
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getTrafficClass()I

    .line 86
    move-result p1

    .line 87
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 90
    move-result-object p1

    .line 91
    return-object p1

    .line 92
    :cond_6
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->ALLOW_HALF_CLOSURE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 94
    if-ne p1, v0, :cond_7

    .line 96
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->isAllowHalfClosure()Z

    .line 99
    move-result p1

    .line 100
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 103
    move-result-object p1

    .line 104
    return-object p1

    .line 105
    :cond_7
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_CORK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 107
    if-ne p1, v0, :cond_8

    .line 109
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->isTcpCork()Z

    .line 112
    move-result p1

    .line 113
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 116
    move-result-object p1

    .line 117
    return-object p1

    .line 118
    :cond_8
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_NOTSENT_LOWAT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 120
    if-ne p1, v0, :cond_9

    .line 122
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getTcpNotSentLowAt()J

    .line 125
    move-result-wide v0

    .line 126
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 129
    move-result-object p1

    .line 130
    return-object p1

    .line 131
    :cond_9
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPIDLE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 133
    if-ne p1, v0, :cond_a

    .line 135
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getTcpKeepIdle()I

    .line 138
    move-result p1

    .line 139
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 142
    move-result-object p1

    .line 143
    return-object p1

    .line 144
    :cond_a
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPINTVL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 146
    if-ne p1, v0, :cond_b

    .line 148
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getTcpKeepIntvl()I

    .line 151
    move-result p1

    .line 152
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 155
    move-result-object p1

    .line 156
    return-object p1

    .line 157
    :cond_b
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPCNT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 159
    if-ne p1, v0, :cond_c

    .line 161
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getTcpKeepCnt()I

    .line 164
    move-result p1

    .line 165
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 168
    move-result-object p1

    .line 169
    return-object p1

    .line 170
    :cond_c
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_USER_TIMEOUT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 172
    if-ne p1, v0, :cond_d

    .line 174
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getTcpUserTimeout()I

    .line 177
    move-result p1

    .line 178
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 181
    move-result-object p1

    .line 182
    return-object p1

    .line 183
    :cond_d
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_QUICKACK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 185
    if-ne p1, v0, :cond_e

    .line 187
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->isTcpQuickAck()Z

    .line 190
    move-result p1

    .line 191
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 194
    move-result-object p1

    .line 195
    return-object p1

    .line 196
    :cond_e
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_TRANSPARENT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 198
    if-ne p1, v0, :cond_f

    .line 200
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->isIpTransparent()Z

    .line 203
    move-result p1

    .line 204
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 207
    move-result-object p1

    .line 208
    return-object p1

    .line 209
    :cond_f
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_FASTOPEN_CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 211
    if-ne p1, v0, :cond_10

    .line 213
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->isTcpFastOpenConnect()Z

    .line 216
    move-result p1

    .line 217
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 220
    move-result-object p1

    .line 221
    return-object p1

    .line 222
    :cond_10
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->SO_BUSY_POLL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 224
    if-ne p1, v0, :cond_11

    .line 226
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->getSoBusyPoll()I

    .line 229
    move-result p1

    .line 230
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 233
    move-result-object p1

    .line 234
    return-object p1

    .line 235
    :cond_11
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->getOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/lang/Object;

    .line 238
    move-result-object p1

    .line 239
    return-object p1
.end method

.method public getOptions()Ljava/util/Map;
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "*>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-super/range {p0 .. p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->getOptions()Ljava/util/Map;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_RCVBUF:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 7
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_SNDBUF:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 9
    sget-object v3, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_NODELAY:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 11
    sget-object v4, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_KEEPALIVE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 13
    sget-object v5, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_REUSEADDR:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 15
    sget-object v6, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_LINGER:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 17
    sget-object v7, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->IP_TOS:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 19
    sget-object v8, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->ALLOW_HALF_CLOSURE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 21
    sget-object v9, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_CORK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 23
    sget-object v10, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_NOTSENT_LOWAT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 25
    sget-object v11, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPCNT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 27
    sget-object v12, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPIDLE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 29
    sget-object v13, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPINTVL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 31
    sget-object v14, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_MD5SIG:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 33
    sget-object v15, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_QUICKACK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 35
    sget-object v16, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_TRANSPARENT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 37
    sget-object v17, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_FASTOPEN_CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 39
    sget-object v18, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->SO_BUSY_POLL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 41
    filled-new-array/range {v1 .. v18}, [Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 44
    move-result-object v1

    .line 45
    move-object/from16 v2, p0

    .line 47
    invoke-virtual {v2, v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->getOptions(Ljava/util/Map;[Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;)Ljava/util/Map;

    .line 50
    move-result-object v0

    .line 51
    return-object v0
.end method

.method public getReceiveBufferSize()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->getReceiveBufferSize()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getSendBufferSize()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->getSendBufferSize()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getSoBusyPoll()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getSoBusyPoll()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getSoLinger()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->getSoLinger()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getTcpKeepCnt()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpKeepCnt()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getTcpKeepIdle()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpKeepIdle()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getTcpKeepIntvl()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpKeepIntvl()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getTcpNotSentLowAt()J
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpNotSentLowAt()J

    .line 10
    move-result-wide v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return-wide v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getTcpUserTimeout()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpUserTimeout()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public getTrafficClass()I
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->getTrafficClass()I

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public isAllowHalfClosure()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->allowHalfClosure:Z

    .line 3
    return v0
.end method

.method public isIpTransparent()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isIpTransparent()Z

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public isKeepAlive()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isKeepAlive()Z

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public isReuseAddress()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isReuseAddress()Z

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public isTcpCork()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isTcpCork()Z

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public isTcpFastOpenConnect()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->tcpFastopen:Z

    .line 3
    return v0
.end method

.method public isTcpNoDelay()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isTcpNoDelay()Z

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public isTcpQuickAck()Z
    .locals 2

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isTcpQuickAck()Z

    .line 10
    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    return v0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 15
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 18
    throw v1
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAllocator(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAllowHalfClosure(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->allowHalfClosure:Z

    return-object p0
.end method

.method public bridge synthetic setAllowHalfClosure(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAllowHalfClosure(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAllowHalfClosure(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAllowHalfClosure(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAutoClose(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAutoRead(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setConnectTimeoutMillis(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setEpollMode(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollMode;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public setIpTransparent(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setIpTransparent(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setKeepAlive(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setKeepAlive(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic setKeepAlive(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setKeepAlive(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setMaxMessagesPerRead(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setMessageSizeEstimator(Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption<",
            "TT;>;TT;)Z"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->validate(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)V

    .line 4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_RCVBUF:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 6
    if-ne p1, v0, :cond_0

    .line 8
    check-cast p2, Ljava/lang/Integer;

    .line 10
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 13
    move-result p1

    .line 14
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 17
    goto/16 :goto_0

    .line 19
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_SNDBUF:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 21
    if-ne p1, v0, :cond_1

    .line 23
    check-cast p2, Ljava/lang/Integer;

    .line 25
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 28
    move-result p1

    .line 29
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setSendBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 32
    goto/16 :goto_0

    .line 34
    :cond_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_NODELAY:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 36
    if-ne p1, v0, :cond_2

    .line 38
    check-cast p2, Ljava/lang/Boolean;

    .line 40
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 43
    move-result p1

    .line 44
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpNoDelay(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 47
    goto/16 :goto_0

    .line 49
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_KEEPALIVE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 51
    if-ne p1, v0, :cond_3

    .line 53
    check-cast p2, Ljava/lang/Boolean;

    .line 55
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    move-result p1

    .line 59
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setKeepAlive(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 62
    goto/16 :goto_0

    .line 64
    :cond_3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_REUSEADDR:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 66
    if-ne p1, v0, :cond_4

    .line 68
    check-cast p2, Ljava/lang/Boolean;

    .line 70
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 73
    move-result p1

    .line 74
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 77
    goto/16 :goto_0

    .line 79
    :cond_4
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->SO_LINGER:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 81
    if-ne p1, v0, :cond_5

    .line 83
    check-cast p2, Ljava/lang/Integer;

    .line 85
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 88
    move-result p1

    .line 89
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setSoLinger(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 92
    goto/16 :goto_0

    .line 94
    :cond_5
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->IP_TOS:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 96
    if-ne p1, v0, :cond_6

    .line 98
    check-cast p2, Ljava/lang/Integer;

    .line 100
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 103
    move-result p1

    .line 104
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTrafficClass(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 107
    goto/16 :goto_0

    .line 109
    :cond_6
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->ALLOW_HALF_CLOSURE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 111
    if-ne p1, v0, :cond_7

    .line 113
    check-cast p2, Ljava/lang/Boolean;

    .line 115
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 118
    move-result p1

    .line 119
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setAllowHalfClosure(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 122
    goto/16 :goto_0

    .line 124
    :cond_7
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_CORK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 126
    if-ne p1, v0, :cond_8

    .line 128
    check-cast p2, Ljava/lang/Boolean;

    .line 130
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 133
    move-result p1

    .line 134
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpCork(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 137
    goto/16 :goto_0

    .line 139
    :cond_8
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_NOTSENT_LOWAT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 141
    if-ne p1, v0, :cond_9

    .line 143
    check-cast p2, Ljava/lang/Long;

    .line 145
    invoke-virtual {p2}, Ljava/lang/Long;->longValue()J

    .line 148
    move-result-wide p1

    .line 149
    invoke-virtual {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpNotSentLowAt(J)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 152
    goto/16 :goto_0

    .line 154
    :cond_9
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPIDLE:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 156
    if-ne p1, v0, :cond_a

    .line 158
    check-cast p2, Ljava/lang/Integer;

    .line 160
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 163
    move-result p1

    .line 164
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpKeepIdle(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 167
    goto/16 :goto_0

    .line 169
    :cond_a
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPCNT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 171
    if-ne p1, v0, :cond_b

    .line 173
    check-cast p2, Ljava/lang/Integer;

    .line 175
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 178
    move-result p1

    .line 179
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpKeepCnt(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 182
    goto :goto_0

    .line 183
    :cond_b
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_KEEPINTVL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 185
    if-ne p1, v0, :cond_c

    .line 187
    check-cast p2, Ljava/lang/Integer;

    .line 189
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 192
    move-result p1

    .line 193
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpKeepIntvl(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 196
    goto :goto_0

    .line 197
    :cond_c
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_USER_TIMEOUT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 199
    if-ne p1, v0, :cond_d

    .line 201
    check-cast p2, Ljava/lang/Integer;

    .line 203
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 206
    move-result p1

    .line 207
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpUserTimeout(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 210
    goto :goto_0

    .line 211
    :cond_d
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->IP_TRANSPARENT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 213
    if-ne p1, v0, :cond_e

    .line 215
    check-cast p2, Ljava/lang/Boolean;

    .line 217
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 220
    move-result p1

    .line 221
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setIpTransparent(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 224
    goto :goto_0

    .line 225
    :cond_e
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_MD5SIG:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 227
    if-ne p1, v0, :cond_f

    .line 229
    check-cast p2, Ljava/util/Map;

    .line 231
    invoke-virtual {p0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpMd5Sig(Ljava/util/Map;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 234
    goto :goto_0

    .line 235
    :cond_f
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->TCP_QUICKACK:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 237
    if-ne p1, v0, :cond_10

    .line 239
    check-cast p2, Ljava/lang/Boolean;

    .line 241
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 244
    move-result p1

    .line 245
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpQuickAck(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 248
    goto :goto_0

    .line 249
    :cond_10
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;->TCP_FASTOPEN_CONNECT:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 251
    if-ne p1, v0, :cond_11

    .line 253
    check-cast p2, Ljava/lang/Boolean;

    .line 255
    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 258
    move-result p1

    .line 259
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpFastOpenConnect(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 262
    goto :goto_0

    .line 263
    :cond_11
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelOption;->SO_BUSY_POLL:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;

    .line 265
    if-ne p1, v0, :cond_12

    .line 267
    check-cast p2, Ljava/lang/Integer;

    .line 269
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 272
    move-result p1

    .line 273
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setSoBusyPoll(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 276
    :goto_0
    const/4 p1, 0x1

    .line 277
    return p1

    .line 278
    :cond_12
    invoke-super {p0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setOption(Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelOption;Ljava/lang/Object;)Z

    .line 281
    move-result p1

    .line 282
    return p1
.end method

.method public setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public bridge synthetic setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setPerformancePreferences(III)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setReceiveBufferSize(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setReceiveBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setRecvByteBufAllocator(Lcom/hivemq/client/internal/shaded/io/netty/channel/RecvByteBufAllocator;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setReuseAddress(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setReuseAddress(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setSendBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setSendBufferSize(I)V

    .line 3
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->calculateMaxBytesPerGatheringWrite()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 4
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic setSendBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setSendBufferSize(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setSoBusyPoll(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setSoBusyPoll(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setSoLinger(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setSoLinger(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic setSoLinger(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setSoLinger(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setTcpCork(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpCork(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setTcpFastOpenConnect(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->tcpFastopen:Z

    .line 3
    return-object p0
.end method

.method public setTcpKeepCnt(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpKeepCnt(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setTcpKeepCntl(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpKeepCnt(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public setTcpKeepIdle(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpKeepIdle(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setTcpKeepIntvl(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpKeepIntvl(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setTcpMd5Sig(Ljava/util/Map;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/net/InetAddress;",
            "[B>;)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;->setTcpMd5Sig(Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 8
    return-object p0

    .line 9
    :catch_0
    move-exception p1

    .line 10
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 12
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 15
    throw v0
.end method

.method public setTcpNoDelay(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setTcpNoDelay(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic setTcpNoDelay(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTcpNoDelay(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setTcpNotSentLowAt(J)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpNotSentLowAt(J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance p2, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {p2, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw p2
.end method

.method public setTcpQuickAck(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpQuickAck(Z)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setTcpUserTimeout(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    .line 3
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    .line 5
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 7
    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpUserTimeout(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-object p0

    .line 11
    :catch_0
    move-exception p1

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 14
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 17
    throw v0
.end method

.method public setTrafficClass(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 1

    .prologue
    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelConfig;->channel:Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;

    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannel;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/AbstractEpollChannel;->socket:Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-virtual {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->setTrafficClass(I)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    .line 3
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public bridge synthetic setTrafficClass(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setTrafficClass(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteBufferHighWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteBufferLowWaterMark(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteBufferWaterMark(Lcom/hivemq/client/internal/shaded/io/netty/channel/WriteBufferWaterMark;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelConfig;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;
    .locals 0

    .prologue
    .line 5
    invoke-super {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollChannelConfig;

    return-object p0
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/DuplexChannelConfig;
    .locals 0

    .prologue
    .line 3
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/SocketChannelConfig;
    .locals 0

    .prologue
    .line 4
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;->setWriteSpinCount(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollSocketChannelConfig;

    move-result-object p1

    return-object p1
.end method
