.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;
.super Ljava/lang/Object;
.source "Socks5AddressEncoder.java"


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressEncoder;

    .line 8
    return-void
.end method


# virtual methods
.method public abstract encodeAddress(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Ljava/lang/String;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
