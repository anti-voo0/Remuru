.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategy;
.super Ljava/lang/Object;
.source "DefaultSelectStrategy.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;


# static fields
.field static final INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategy;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategy;-><init>()V

    .line 6
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultSelectStrategy;->INSTANCE:Lcom/hivemq/client/internal/shaded/io/netty/channel/SelectStrategy;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public calculateStrategy(Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;Z)I
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p2, :cond_0

    .line 3
    invoke-interface {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/IntSupplier;->get()I

    .line 6
    move-result p1

    .line 7
    return p1

    .line 8
    :cond_0
    const/4 p1, -0x1

    .line 9
    return p1
.end method
