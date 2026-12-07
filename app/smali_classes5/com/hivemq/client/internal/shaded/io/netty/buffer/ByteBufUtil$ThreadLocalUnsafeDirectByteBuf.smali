.class final Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;
.super Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeDirectByteBuf;
.source "ByteBufUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "ThreadLocalUnsafeDirectByteBuf"
.end annotation


# static fields
.field private static final RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final handle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf$1;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->newPool(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 12
    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;->DEFAULT:Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledByteBufAllocator;

    const/16 v1, 0x100

    const v2, 0x7fffffff

    invoke-direct {p0, v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledUnsafeDirectByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufAllocator;II)V

    .line 3
    check-cast p1, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;->handle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V

    return-void
.end method

.method static newInstance()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;

    .line 9
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractReferenceCountedByteBuf;->resetRefCnt()V

    .line 12
    return-object v0
.end method


# virtual methods
.method protected deallocate()V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledDirectByteBuf;->capacity()I

    .line 4
    move-result v0

    .line 5
    invoke-static {}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil;->access$700()I

    .line 8
    move-result v1

    .line 9
    if-le v0, v1, :cond_0

    .line 11
    invoke-super {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/UnpooledDirectByteBuf;->deallocate()V

    .line 14
    return-void

    .line 15
    :cond_0
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/buffer/AbstractByteBuf;->clear()Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBuf;

    .line 18
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/buffer/ByteBufUtil$ThreadLocalUnsafeDirectByteBuf;->handle:Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;

    .line 20
    invoke-virtual {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/Recycler$EnhancedHandle;->unguardedRecycle(Ljava/lang/Object;)V

    .line 23
    return-void
.end method
