.class final Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;
.super Ljava/lang/Object;
.source "PendingWriteQueue.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "PendingWrite"
.end annotation


# static fields
.field private static final RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final handle:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;",
            ">;"
        }
    .end annotation
.end field

.field private msg:Ljava/lang/Object;

.field private next:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;

.field private promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

.field private size:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite$1;

    .line 3
    invoke-direct {v0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite$1;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->newPool(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$ObjectCreator;)Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 12
    return-void
.end method

.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle<",
            "Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->handle:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;)V

    return-void
.end method

.method static synthetic access$000(Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;)Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;

    .line 3
    return-object p0
.end method

.method static synthetic access$002(Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;)Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;

    .line 3
    return-object p1
.end method

.method static synthetic access$100(Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;)J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->size:J

    .line 3
    return-wide v0
.end method

.method static synthetic access$200(Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->msg:Ljava/lang/Object;

    .line 3
    return-object p0
.end method

.method static synthetic access$300(Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;)Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 3
    return-object p0
.end method

.method static synthetic access$400(Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->recycle()V

    .line 4
    return-void
.end method

.method static newInstance(Ljava/lang/Object;ILcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;)Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;
    .locals 3

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->RECYCLER:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool;->get()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;

    .line 9
    int-to-long v1, p1

    .line 10
    iput-wide v1, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->size:J

    .line 12
    iput-object p0, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->msg:Ljava/lang/Object;

    .line 14
    iput-object p2, v0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 16
    return-object v0
.end method

.method private recycle()V
    .locals 2

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    iput-wide v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->size:J

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->next:Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;

    .line 8
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->msg:Ljava/lang/Object;

    .line 10
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->promise:Lcom/hivemq/client/internal/shaded/io/netty/channel/ChannelPromise;

    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/channel/PendingWriteQueue$PendingWrite;->handle:Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;

    .line 14
    invoke-interface {v0, p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectPool$Handle;->recycle(Ljava/lang/Object;)V

    .line 17
    return-void
.end method
