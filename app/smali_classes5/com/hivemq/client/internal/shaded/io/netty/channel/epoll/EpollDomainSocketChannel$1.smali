.class synthetic Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$1;
.super Ljava/lang/Object;
.source "EpollDomainSocketChannel.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic $SwitchMap$io$netty$channel$unix$DomainSocketReadMode:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;->values()[Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;

    .line 4
    move-result-object v0

    .line 5
    array-length v0, v0

    .line 6
    new-array v0, v0, [I

    .line 8
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$1;->$SwitchMap$io$netty$channel$unix$DomainSocketReadMode:[I

    .line 10
    :try_start_0
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;->BYTES:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;

    .line 12
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x1

    .line 17
    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    .line 19
    :catch_0
    :try_start_1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/epoll/EpollDomainSocketChannel$1;->$SwitchMap$io$netty$channel$unix$DomainSocketReadMode:[I

    .line 21
    sget-object v1, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;->FILE_DESCRIPTORS:Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/DomainSocketReadMode;

    .line 23
    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x2

    .line 28
    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    .line 30
    :catch_1
    return-void
.end method
