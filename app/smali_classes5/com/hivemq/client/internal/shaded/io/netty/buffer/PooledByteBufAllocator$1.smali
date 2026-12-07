.class Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$1;
.super Ljava/lang/Object;
.source "PooledByteBufAllocator.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/PooledByteBufAllocator;->trimCurrentThreadCache()Z

    .line 6
    return-void
.end method
