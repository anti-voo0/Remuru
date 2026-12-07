.class Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$1;
.super Ljava/lang/Object;
.source "IntObjectHashMap.java"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap$PrimitiveEntry<",
        "TV;>;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public iterator()Ljava/util/Iterator;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap$PrimitiveEntry<",
            "TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$1;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$1;)V

    .line 9
    return-object v0
.end method
