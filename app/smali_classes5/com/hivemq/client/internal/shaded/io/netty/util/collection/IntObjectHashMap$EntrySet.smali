.class final Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$EntrySet;
.super Ljava/util/AbstractSet;
.source "IntObjectHashMap.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "EntrySet"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/util/AbstractSet<",
        "Ljava/util/Map$Entry<",
        "Ljava/lang/Integer;",
        "TV;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$EntrySet;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    invoke-direct {p0}, Ljava/util/AbstractSet;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$EntrySet;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;)V

    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "Ljava/lang/Integer;",
            "TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapIterator;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$EntrySet;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapIterator;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$1;)V

    .line 9
    return-object v0
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$EntrySet;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;->size()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method
