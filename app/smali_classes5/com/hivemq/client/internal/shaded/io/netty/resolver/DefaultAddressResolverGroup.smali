.class public final Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultAddressResolverGroup;
.super Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;
.source "DefaultAddressResolverGroup.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup<",
        "Ljava/net/InetSocketAddress;",
        ">;"
    }
.end annotation


# static fields
.field public static final INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultAddressResolverGroup;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultAddressResolverGroup;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultAddressResolverGroup;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultAddressResolverGroup;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultAddressResolverGroup;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolverGroup;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method protected newResolver(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;",
            ")",
            "Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver<",
            "Ljava/net/InetSocketAddress;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultNameResolver;

    .line 3
    invoke-direct {v0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/DefaultNameResolver;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/concurrent/EventExecutor;)V

    .line 6
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/resolver/InetNameResolver;->asAddressResolver()Lcom/hivemq/client/internal/shaded/io/netty/resolver/AddressResolver;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method
