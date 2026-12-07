.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;
.source "GenericUnixChannelOption.java"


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


# instance fields
.field private final level:I

.field private final optname:I


# direct methods
.method constructor <init>(Ljava/lang/String;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/UnixChannelOption;-><init>(Ljava/lang/String;)V

    .line 4
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->level:I

    .line 6
    iput p3, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->optname:I

    .line 8
    return-void
.end method


# virtual methods
.method public level()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->level:I

    .line 3
    return v0
.end method

.method public optname()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/unix/GenericUnixChannelOption;->optname:I

    .line 3
    return v0
.end method
