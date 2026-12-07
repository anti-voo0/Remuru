.class public interface abstract Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
.super Ljava/lang/Object;
.source "AddressedEnvelope.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<M:",
        "Ljava/lang/Object;",
        "A:",
        "Ljava/net/SocketAddress;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/ReferenceCounted;"
    }
.end annotation


# virtual methods
.method public abstract content()Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TM;"
        }
    .end annotation
.end method

.method public abstract recipient()Ljava/net/SocketAddress;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TA;"
        }
    .end annotation
.end method

.method public abstract retain()Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope<",
            "TM;TA;>;"
        }
    .end annotation
.end method

.method public abstract retain(I)Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope<",
            "TM;TA;>;"
        }
    .end annotation
.end method

.method public abstract sender()Ljava/net/SocketAddress;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TA;"
        }
    .end annotation
.end method

.method public abstract touch()Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope<",
            "TM;TA;>;"
        }
    .end annotation
.end method

.method public abstract touch(Ljava/lang/Object;)Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/AddressedEnvelope<",
            "TM;TA;>;"
        }
    .end annotation
.end method
