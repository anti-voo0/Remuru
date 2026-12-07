.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;
.super Ljava/lang/Object;
.source "Socks5AddressDecoder.java"


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder$1;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressDecoder;

    .line 8
    return-void
.end method


# virtual methods
.method public abstract decodeAddress(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/socksx/v5/Socks5AddressType;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;)Ljava/lang/String;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation
.end method
