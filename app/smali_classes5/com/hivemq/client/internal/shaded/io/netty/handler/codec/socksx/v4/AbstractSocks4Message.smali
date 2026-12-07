.class public abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/AbstractSocks4Message;
.super Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/AbstractSocksMessage;
.source "AbstractSocks4Message.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v4/Socks4Message;


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/AbstractSocksMessage;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final version()Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;->SOCKS4a:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/SocksVersion;

    .line 3
    return-object v0
.end method
