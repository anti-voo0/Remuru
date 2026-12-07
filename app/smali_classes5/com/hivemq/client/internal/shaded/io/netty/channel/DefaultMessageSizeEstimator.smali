.class public final Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator;
.super Ljava/lang/Object;
.source "DefaultMessageSizeEstimator.java"

# interfaces
.implements Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator$HandleImpl;
    }
.end annotation


# static fields
.field public static final DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;


# instance fields
.field private final handle:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator;

    .line 3
    const/16 v1, 0x8

    .line 5
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator;-><init>(I)V

    .line 8
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator;

    .line 10
    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, "unknownSize"

    .line 6
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkPositiveOrZero(ILjava/lang/String;)I

    .line 9
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator$HandleImpl;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator$HandleImpl;-><init>(ILcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator$1;)V

    .line 15
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator;->handle:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 17
    return-void
.end method


# virtual methods
.method public newHandle()Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultMessageSizeEstimator;->handle:Lcom/hivemq/client/internal/shaded/io/netty/channel/MessageSizeEstimator$Handle;

    .line 3
    return-object v0
.end method
