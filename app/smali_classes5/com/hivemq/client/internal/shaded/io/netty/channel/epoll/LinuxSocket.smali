.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;
.source "LinuxSocket.java"


# static fields
.field static final INET6_ANY:Ljava/net/InetAddress;

.field private static final INET_ANY:Ljava/net/InetAddress;

.field private static final MAX_UINT32_T:J = 0xffffffffL


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "::"

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->unsafeInetAddrByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->INET6_ANY:Ljava/net/InetAddress;

    .line 9
    const-string v0, "0.0.0.0"

    .line 11
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->unsafeInetAddrByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->INET_ANY:Ljava/net/InetAddress;

    .line 17
    return-void
.end method

.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;-><init>(I)V

    .line 4
    return-void
.end method

.method private static native bindVSock(III)I
.end method

.method private static native connectVSock(III)I
.end method

.method private static deriveInetAddress(Ljava/net/NetworkInterface;Z)Ljava/net/InetAddress;
    .locals 3

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->INET6_ANY:Ljava/net/InetAddress;

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->INET_ANY:Ljava/net/InetAddress;

    .line 8
    :goto_0
    if-eqz p0, :cond_2

    .line 10
    invoke-virtual {p0}, Ljava/net/NetworkInterface;->getInetAddresses()Ljava/util/Enumeration;

    .line 13
    move-result-object p0

    .line 14
    :cond_1
    invoke-interface {p0}, Ljava/util/Enumeration;->hasMoreElements()Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_2

    .line 20
    invoke-interface {p0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Ljava/net/InetAddress;

    .line 26
    instance-of v2, v1, Ljava/net/Inet6Address;

    .line 28
    if-ne v2, p1, :cond_1

    .line 30
    return-object v1

    .line 31
    :cond_2
    return-object v0
.end method

.method private static getIntAt([BI)I
    .locals 2

    .prologue
    .line 1
    aget-byte v0, p0, p1

    .line 3
    shl-int/lit8 v0, v0, 0x18

    .line 5
    add-int/lit8 v1, p1, 0x1

    .line 7
    aget-byte v1, p0, v1

    .line 9
    and-int/lit16 v1, v1, 0xff

    .line 11
    shl-int/lit8 v1, v1, 0x10

    .line 13
    or-int/2addr v0, v1

    .line 14
    add-int/lit8 v1, p1, 0x2

    .line 16
    aget-byte v1, p0, v1

    .line 18
    and-int/lit16 v1, v1, 0xff

    .line 20
    shl-int/lit8 v1, v1, 0x8

    .line 22
    or-int/2addr v0, v1

    .line 23
    add-int/lit8 p1, p1, 0x3

    .line 25
    aget-byte p0, p0, p1

    .line 27
    and-int/lit16 p0, p0, 0xff

    .line 29
    or-int/2addr p0, v0

    .line 30
    return p0
.end method

.method private static native getInterface(IZ)I
.end method

.method private static native getIpMulticastLoop(IZ)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getPeerCredentials(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PeerCredentials;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getSoBusyPoll(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getTcpDeferAccept(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getTcpInfo(I[J)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getTcpKeepCnt(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getTcpKeepIdle(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getTcpKeepIntvl(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getTcpNotSentLowAt(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getTcpUserTimeout(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native getTimeToLive(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static inetAddress(I)Ljava/net/InetAddress;
    .locals 5

    .prologue
    .line 1
    ushr-int/lit8 v0, p0, 0x18

    .line 3
    and-int/lit16 v0, v0, 0xff

    .line 5
    int-to-byte v0, v0

    .line 6
    ushr-int/lit8 v1, p0, 0x10

    .line 8
    and-int/lit16 v1, v1, 0xff

    .line 10
    int-to-byte v1, v1

    .line 11
    ushr-int/lit8 v2, p0, 0x8

    .line 13
    and-int/lit16 v2, v2, 0xff

    .line 15
    int-to-byte v2, v2

    .line 16
    and-int/lit16 p0, p0, 0xff

    .line 18
    int-to-byte p0, p0

    .line 19
    const/4 v3, 0x4

    .line 20
    new-array v3, v3, [B

    .line 22
    const/4 v4, 0x0

    .line 23
    aput-byte v0, v3, v4

    .line 25
    const/4 v0, 0x1

    .line 26
    aput-byte v1, v3, v0

    .line 28
    const/4 v0, 0x2

    .line 29
    aput-byte v2, v3, v0

    .line 31
    const/4 v0, 0x3

    .line 32
    aput-byte p0, v3, v0

    .line 34
    :try_start_0
    invoke-static {v3}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    .line 37
    move-result-object p0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 38
    return-object p0

    .line 39
    :catch_0
    const/4 p0, 0x0

    .line 40
    return-object p0
.end method

.method private static interfaceIndex(Ljava/net/InetAddress;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 2
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_0

    .line 3
    invoke-static {p0}, Ljava/net/NetworkInterface;->getByInetAddress(Ljava/net/InetAddress;)Ljava/net/NetworkInterface;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 4
    invoke-virtual {p0}, Ljava/net/NetworkInterface;->getIndex()I

    move-result p0

    return p0

    :cond_0
    const/4 p0, -0x1

    return p0
.end method

.method private static interfaceIndex(Ljava/net/NetworkInterface;)I
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    move-result v0

    const/4 v1, 0x7

    if-lt v0, v1, :cond_0

    invoke-virtual {p0}, Ljava/net/NetworkInterface;->getIndex()I

    move-result p0

    return p0

    :cond_0
    const/4 p0, -0x1

    return p0
.end method

.method private static native isIpFreeBind(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native isIpRecvOrigDestAddr(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native isIpTransparent(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native isTcpCork(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native isTcpQuickAck(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native isUdpGro(I)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native joinGroup(IZ[B[BII)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native joinSsmGroup(IZ[B[BII[B)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native leaveGroup(IZ[B[BII)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native leaveSsmGroup(IZ[B[BII[B)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native localVSockAddress(I)[B
.end method

.method public static newSocket(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    .line 6
    return-object v0
.end method

.method public static newSocketDgram()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 1

    .prologue
    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isIPv6Preferred()Z

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->newSocketDgram(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    move-result-object v0

    return-object v0
.end method

.method public static newSocketDgram(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->newSocketDgram0(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;)I

    move-result p0

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    return-object v0
.end method

.method public static newSocketDgram(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->newSocketDgram0(Z)I

    move-result p0

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    return-object v0
.end method

.method public static newSocketDomain()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->newSocketDomain0()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    .line 10
    return-object v0
.end method

.method public static newSocketDomainDgram()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->newSocketDomainDgram0()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    .line 10
    return-object v0
.end method

.method public static newSocketStream()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 1

    .prologue
    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->isIPv6Preferred()Z

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->newSocketStream(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    move-result-object v0

    return-object v0
.end method

.method public static newSocketStream(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 1

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->newSocketStream0(Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;)I

    move-result p0

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    return-object v0
.end method

.method public static newSocketStream(Z)Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    invoke-static {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->newSocketStream0(Z)I

    move-result p0

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    return-object v0
.end method

.method public static newVSockStream()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;

    .line 3
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->newVSockStream0()I

    .line 6
    move-result v1

    .line 7
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;-><init>(I)V

    .line 10
    return-object v0
.end method

.method static newVSockStream0()I
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->newVSockStreamFd()I

    .line 4
    move-result v0

    .line 5
    if-ltz v0, :cond_0

    .line 7
    return v0

    .line 8
    :cond_0
    new-instance v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 10
    const-string v2, "newVSockStream"

    .line 12
    invoke-static {v2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->newIOException(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors$NativeIoException;

    .line 15
    move-result-object v0

    .line 16
    invoke-direct {v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 19
    throw v1
.end method

.method private static native newVSockStreamFd()I
.end method

.method private static native remoteVSockAddress(I)[B
.end method

.method private static native sendFile(ILcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;JJJ)J
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setInterface(IZ[BII)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setIpFreeBind(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setIpMulticastLoop(IZI)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setIpRecvOrigDestAddr(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setIpTransparent(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setSoBusyPoll(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpCork(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpDeferAccept(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpFastOpen(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpKeepCnt(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpKeepIdle(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpKeepIntvl(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpMd5Sig(IZ[BI[B)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpNotSentLowAt(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpQuickAck(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTcpUserTimeout(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setTimeToLive(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static native setUdpGro(II)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method private static unsafeInetAddrByName(Ljava/lang/String;)Ljava/net/InetAddress;
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-static {p0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    .line 4
    move-result-object p0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 5
    return-object p0

    .line 6
    :catch_0
    move-exception p0

    .line 7
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;

    .line 9
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelException;-><init>(Ljava/lang/Throwable;)V

    .line 12
    throw v0
.end method


# virtual methods
.method public bindVSock(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->getCid()I

    move-result v1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->getPort()I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->bindVSock(III)I

    move-result p1

    if-ltz p1, :cond_0

    return-void

    .line 2
    :cond_0
    const-string v0, "bindVSock"

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->newIOException(Ljava/lang/String;I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors$NativeIoException;

    move-result-object p1

    throw p1
.end method

.method public connectVSock(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->getCid()I

    move-result v1

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->getPort()I

    move-result p1

    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->connectVSock(III)I

    move-result p1

    if-gez p1, :cond_0

    .line 2
    const-string v0, "connectVSock"

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->handleConnectErrno(Ljava/lang/String;I)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method family()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;->IPv6:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;

    .line 7
    return-object v0

    .line 8
    :cond_0
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;->IPv4:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;

    .line 10
    return-object v0
.end method

.method getInterface()Ljava/net/InetAddress;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getNetworkInterface()Ljava/net/NetworkInterface;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/SocketUtils;->addressesFromNetworkInterface(Ljava/net/NetworkInterface;)Ljava/util/Enumeration;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Ljava/util/Enumeration;->hasMoreElements()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-interface {v0}, Ljava/util/Enumeration;->nextElement()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/net/InetAddress;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method getNetworkInterface()Ljava/net/NetworkInterface;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    .line 7
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getInterface(IZ)I

    .line 10
    move-result v0

    .line 11
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    .line 13
    const/4 v2, 0x0

    .line 14
    if-eqz v1, :cond_1

    .line 16
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/PlatformDependent;->javaVersion()I

    .line 19
    move-result v1

    .line 20
    const/4 v3, 0x7

    .line 21
    if-lt v1, v3, :cond_0

    .line 23
    invoke-static {v0}, Ljava/net/NetworkInterface;->getByIndex(I)Ljava/net/NetworkInterface;

    .line 26
    move-result-object v0

    .line 27
    return-object v0

    .line 28
    :cond_0
    return-object v2

    .line 29
    :cond_1
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->inetAddress(I)Ljava/net/InetAddress;

    .line 32
    move-result-object v0

    .line 33
    if-eqz v0, :cond_2

    .line 35
    invoke-static {v0}, Ljava/net/NetworkInterface;->getByInetAddress(Ljava/net/InetAddress;)Ljava/net/NetworkInterface;

    .line 38
    move-result-object v0

    .line 39
    return-object v0

    .line 40
    :cond_2
    return-object v2
.end method

.method getPeerCredentials()Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PeerCredentials;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getPeerCredentials(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/PeerCredentials;

    move-result-object v0

    return-object v0
.end method

.method getSoBusyPoll()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getSoBusyPoll(I)I

    move-result v0

    return v0
.end method

.method getTcpDeferAccept()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpDeferAccept(I)I

    move-result v0

    return v0
.end method

.method getTcpInfo(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollTcpInfo;->info:[J

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpInfo(I[J)V

    return-void
.end method

.method getTcpKeepCnt()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpKeepCnt(I)I

    move-result v0

    return v0
.end method

.method getTcpKeepIdle()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpKeepIdle(I)I

    move-result v0

    return v0
.end method

.method getTcpKeepIntvl()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpKeepIntvl(I)I

    move-result v0

    return v0
.end method

.method getTcpNotSentLowAt()J
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpNotSentLowAt(I)I

    move-result v0

    int-to-long v0, v0

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    return-wide v0
.end method

.method getTcpUserTimeout()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTcpUserTimeout(I)I

    move-result v0

    return v0
.end method

.method getTimeToLive()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getTimeToLive(I)I

    move-result v0

    return v0
.end method

.method isIpFreeBind()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isIpFreeBind(I)I

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method isIpRecvOrigDestAddr()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isIpRecvOrigDestAddr(I)I

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method isIpTransparent()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isIpTransparent(I)I

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method isLoopbackModeDisabled()Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    .line 7
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getIpMulticastLoop(IZ)I

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 13
    const/4 v0, 0x1

    .line 14
    return v0

    .line 15
    :cond_0
    const/4 v0, 0x0

    .line 16
    return v0
.end method

.method isTcpCork()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isTcpCork(I)I

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method isTcpQuickAck()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isTcpQuickAck(I)I

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method isUdpGro()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->isUdpGro(I)I

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method joinGroup(Ljava/net/InetAddress;Ljava/net/NetworkInterface;Ljava/net/InetAddress;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->newInstance(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;

    move-result-object v0

    .line 2
    instance-of v1, p1, Ljava/net/Inet6Address;

    .line 3
    invoke-static {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->deriveInetAddress(Ljava/net/NetworkInterface;Z)Ljava/net/InetAddress;

    move-result-object v2

    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->newInstance(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz p3, :cond_2

    .line 4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    if-ne v5, p1, :cond_1

    .line 5
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->newInstance(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;

    move-result-object p1

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v5

    iget-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    if-eqz p3, :cond_0

    if-eqz v1, :cond_0

    move v6, v4

    goto :goto_0

    :cond_0
    move v6, v3

    :goto_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v7

    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v8

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->scopeId()I

    move-result v9

    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->interfaceIndex(Ljava/net/NetworkInterface;)I

    move-result v10

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v11

    .line 8
    invoke-static/range {v5 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->joinSsmGroup(IZ[B[BII[B)V

    return-void

    .line 9
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Source address is different type to group"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    move-object p1, v0

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    iget-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    if-eqz p3, :cond_3

    if-eqz v1, :cond_3

    move v1, v4

    :goto_1
    move-object p3, v2

    goto :goto_2

    :cond_3
    move v1, v3

    goto :goto_1

    :goto_2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v2

    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v3

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->scopeId()I

    move-result v4

    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->interfaceIndex(Ljava/net/NetworkInterface;)I

    move-result v5

    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->joinGroup(IZ[B[BII)V

    return-void
.end method

.method leaveGroup(Ljava/net/InetAddress;Ljava/net/NetworkInterface;Ljava/net/InetAddress;)V
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->newInstance(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;

    move-result-object v0

    .line 2
    instance-of v1, p1, Ljava/net/Inet6Address;

    .line 3
    invoke-static {p2, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->deriveInetAddress(Ljava/net/NetworkInterface;Z)Ljava/net/InetAddress;

    move-result-object v2

    invoke-static {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->newInstance(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz p3, :cond_2

    .line 4
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v5

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    if-ne v5, p1, :cond_1

    .line 5
    invoke-static {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->newInstance(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;

    move-result-object p1

    .line 6
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v5

    iget-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    if-eqz p3, :cond_0

    if-eqz v1, :cond_0

    move v6, v4

    goto :goto_0

    :cond_0
    move v6, v3

    :goto_0
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v7

    invoke-virtual {v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v8

    .line 7
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->scopeId()I

    move-result v9

    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->interfaceIndex(Ljava/net/NetworkInterface;)I

    move-result v10

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v11

    .line 8
    invoke-static/range {v5 .. v11}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->leaveSsmGroup(IZ[B[BII[B)V

    return-void

    .line 9
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Source address is different type to group"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    move-object p1, v0

    .line 10
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    iget-boolean p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    if-eqz p3, :cond_3

    if-eqz v1, :cond_3

    move v1, v4

    :goto_1
    move-object p3, v2

    goto :goto_2

    :cond_3
    move v1, v3

    goto :goto_1

    :goto_2
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v2

    invoke-virtual {p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v3

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->scopeId()I

    move-result v4

    invoke-static {p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->interfaceIndex(Ljava/net/NetworkInterface;)I

    move-result v5

    invoke-static/range {v0 .. v5}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->leaveGroup(IZ[B[BII)V

    return-void
.end method

.method public localVSockAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->localVSockAddress(I)[B

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    const/4 v1, 0x0

    .line 2
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getIntAt([BI)I

    move-result v1

    const/4 v2, 0x4

    .line 3
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getIntAt([BI)I

    move-result v0

    .line 4
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;

    invoke-direct {v2, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;-><init>(II)V

    return-object v2
.end method

.method recvmmsg([Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    .line 7
    invoke-static {v0, v1, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->recvmmsg(IZ[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method recvmsg(Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    .line 7
    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->recvmsg(IZLcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method public remoteVSockAddress()Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->remoteVSockAddress(I)[B

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    const/4 v1, 0x0

    .line 2
    invoke-static {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getIntAt([BI)I

    move-result v1

    const/4 v2, 0x4

    .line 3
    invoke-static {v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->getIntAt([BI)I

    move-result v0

    .line 4
    new-instance v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;

    invoke-direct {v2, v1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;-><init>(II)V

    return-object v2
.end method

.method sendFile(Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;JJJ)J
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;->open()V

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    move-object v1, p1

    move-wide v2, p2

    move-wide v4, p4

    move-wide v6, p6

    invoke-static/range {v0 .. v7}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->sendFile(ILcom/hivemq/client/internal/shaded/io/netty/channel/DefaultFileRegion;JJJ)J

    move-result-wide p1

    const-wide/16 p3, 0x0

    cmp-long p3, p1, p3

    if-ltz p3, :cond_0

    return-wide p1

    .line 3
    :cond_0
    const-string p3, "sendfile"

    long-to-int p1, p1

    invoke-static {p3, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Errors;->ioResult(Ljava/lang/String;I)I

    move-result p1

    int-to-long p1, p1

    return-wide p1
.end method

.method sendmmsg([Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    .line 7
    invoke-static {v0, v1, p1, p2, p3}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/Native;->sendmmsg(IZ[Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/NativeDatagramPacketArray$NativeDatagramPacket;II)I

    .line 10
    move-result p1

    .line 11
    return p1
.end method

.method setInterface(Ljava/net/InetAddress;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->newInstance(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;

    move-result-object v0

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v1

    iget-boolean v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v3

    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->scopeId()I

    move-result v0

    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->interfaceIndex(Ljava/net/InetAddress;)I

    move-result p1

    invoke-static {v1, v2, v3, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setInterface(IZ[BII)V

    return-void
.end method

.method setIpFreeBind(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setIpFreeBind(II)V

    return-void
.end method

.method setIpRecvOrigDestAddr(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setIpRecvOrigDestAddr(II)V

    return-void
.end method

.method setIpTransparent(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setIpTransparent(II)V

    return-void
.end method

.method setLoopbackModeDisabled(Z)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 4
    move-result v0

    .line 5
    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    .line 7
    xor-int/lit8 p1, p1, 0x1

    .line 9
    invoke-static {v0, v1, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setIpMulticastLoop(IZI)V

    .line 12
    return-void
.end method

.method setNetworkInterface(Ljava/net/NetworkInterface;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->family()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;

    .line 4
    move-result-object v0

    .line 5
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;->IPv6:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->deriveInetAddress(Ljava/net/NetworkInterface;Z)Ljava/net/InetAddress;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->family()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;

    .line 19
    move-result-object v1

    .line 20
    sget-object v2, Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;->IPv4:Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;

    .line 22
    if-ne v1, v2, :cond_1

    .line 24
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->INET_ANY:Ljava/net/InetAddress;

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->INET6_ANY:Ljava/net/InetAddress;

    .line 29
    :goto_1
    invoke-virtual {v0, v1}, Ljava/net/InetAddress;->equals(Ljava/lang/Object;)Z

    .line 32
    move-result v1

    .line 33
    if-nez v1, :cond_2

    .line 35
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->newInstance(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;

    .line 38
    move-result-object v0

    .line 39
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    .line 42
    move-result v1

    .line 43
    iget-boolean v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    .line 45
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    .line 48
    move-result-object v3

    .line 49
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->scopeId()I

    .line 52
    move-result v0

    .line 53
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->interfaceIndex(Ljava/net/NetworkInterface;)I

    .line 56
    move-result p1

    .line 57
    invoke-static {v1, v2, v3, v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setInterface(IZ[BII)V

    .line 60
    return-void

    .line 61
    :cond_2
    new-instance p1, Ljava/io/IOException;

    .line 63
    new-instance v0, Ljava/lang/StringBuilder;

    .line 65
    const-string v1, "NetworkInterface does not support "

    .line 67
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 70
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->family()Lcom/hivemq/client/internal/shaded/io/netty/channel/socket/InternetProtocolFamily;

    .line 73
    move-result-object v1

    .line 74
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 77
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    move-result-object v0

    .line 81
    invoke-direct {p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 84
    throw p1
.end method

.method setSoBusyPoll(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setSoBusyPoll(II)V

    return-void
.end method

.method setTcpCork(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpCork(II)V

    return-void
.end method

.method setTcpDeferAccept(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpDeferAccept(II)V

    return-void
.end method

.method setTcpFastOpen(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpFastOpen(II)V

    return-void
.end method

.method setTcpKeepCnt(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpKeepCnt(II)V

    return-void
.end method

.method setTcpKeepIdle(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpKeepIdle(II)V

    return-void
.end method

.method setTcpKeepIntvl(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpKeepIntvl(II)V

    return-void
.end method

.method setTcpMd5Sig(Ljava/net/InetAddress;[B)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->newInstance(Ljava/net/InetAddress;)Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;

    move-result-object p1

    .line 2
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    iget-boolean v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/Socket;->ipv6:Z

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->address()[B

    move-result-object v2

    invoke-virtual {p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/NativeInetAddress;->scopeId()I

    move-result p1

    invoke-static {v0, v1, v2, p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpMd5Sig(IZ[BI[B)V

    return-void
.end method

.method setTcpNotSentLowAt(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-ltz v0, :cond_0

    const-wide v0, 0xffffffffL

    cmp-long v0, p1, v0

    if-gtz v0, :cond_0

    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    long-to-int p1, p1

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpNotSentLowAt(II)V

    return-void

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "tcpNotSentLowAt must be a uint32_t"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method setTcpQuickAck(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpQuickAck(II)V

    return-void
.end method

.method setTcpUserTimeout(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTcpUserTimeout(II)V

    return-void
.end method

.method setTimeToLive(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setTimeToLive(II)V

    return-void
.end method

.method setUdpGro(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/FileDescriptor;->intValue()I

    move-result v0

    invoke-static {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/LinuxSocket;->setUdpGro(II)V

    return-void
.end method
