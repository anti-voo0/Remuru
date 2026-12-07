.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;
.super Ljava/net/SocketAddress;
.source "VSockAddress.java"


# static fields
.field public static final VMADDR_CID_ANY:I = -0x1

.field public static final VMADDR_CID_HOST:I = 0x2

.field public static final VMADDR_CID_HYPERVISOR:I = 0x0

.field public static final VMADDR_CID_LOCAL:I = 0x1

.field public static final VMADDR_PORT_ANY:I = -0x1

.field private static final serialVersionUID:J = 0x775c839c7386d79dL


# instance fields
.field private final cid:I

.field private final port:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/net/SocketAddress;-><init>()V

    .line 4
    iput p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->cid:I

    .line 6
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->port:I

    .line 8
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;

    .line 13
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->cid:I

    .line 15
    iget v3, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->cid:I

    .line 17
    if-ne v1, v3, :cond_2

    .line 19
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->port:I

    .line 21
    iget p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->port:I

    .line 23
    if-ne v1, p1, :cond_2

    .line 25
    return v0

    .line 26
    :cond_2
    return v2
.end method

.method public getCid()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->cid:I

    .line 3
    return v0
.end method

.method public getPort()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->port:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->cid:I

    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 5
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->port:I

    .line 7
    add-int/2addr v0, v1

    .line 8
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "VSockAddress{cid="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->cid:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", port="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/VSockAddress;->port:I

    .line 20
    const/16 v2, 0x7d

    .line 22
    invoke-static {v0, v1, v2}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    return-object v0
.end method
