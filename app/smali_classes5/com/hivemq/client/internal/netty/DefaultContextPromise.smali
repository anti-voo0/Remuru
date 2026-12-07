.class public Lcom/hivemq/client/internal/netty/DefaultContextPromise;
.super Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;
.source "DefaultContextPromise.java"

# interfaces
.implements Lcom/hivemq/client/internal/netty/ContextFuture$Promise;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<C:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;",
        "Lcom/hivemq/client/internal/netty/ContextFuture$Promise<",
        "TC;>;"
    }
.end annotation


# instance fields
.field private final context:Ljava/lang/Object;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TC;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;Ljava/lang/Object;)V
    .locals 0
    .param p1    # Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;",
            "TC;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/DefaultChannelPromise;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/channel/Channel;)V

    .line 4
    iput-object p2, p0, Lcom/hivemq/client/internal/netty/DefaultContextPromise;->context:Ljava/lang/Object;

    .line 6
    return-void
.end method


# virtual methods
.method public getContext()Ljava/lang/Object;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TC;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/netty/DefaultContextPromise;->context:Ljava/lang/Object;

    .line 3
    return-object v0
.end method
