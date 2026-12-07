.class final Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;
.super Ljava/lang/Object;
.source "Bootstrap.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "ExternalAddressResolver"
.end annotation


# instance fields
.field final resolverGroup:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup<",
            "Ljava/net/SocketAddress;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup<",
            "*>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;->resolverGroup:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;

    .line 6
    return-void
.end method

.method static getOrDefault(Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;)Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup<",
            "Ljava/net/SocketAddress;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    sget-object p0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultAddressResolverGroup;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultAddressResolverGroup;

    .line 5
    return-object p0

    .line 6
    :cond_0
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/bootstrap/Bootstrap$ExternalAddressResolver;->resolverGroup:Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;

    .line 8
    return-object p0
.end method
