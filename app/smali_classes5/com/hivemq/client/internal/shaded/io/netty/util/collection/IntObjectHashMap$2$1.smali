.class Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2$1;
.super Ljava/lang/Object;
.source "IntObjectHashMap.java"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2;->iterator()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TV;>;"
    }
.end annotation


# instance fields
.field final iter:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap<",
            "TV;>.PrimitiveIterator;"
        }
    .end annotation
.end field

.field final synthetic this$1:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2;)V
    .locals 2

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2$1;->this$1:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;

    .line 8
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, p1, v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$1;)V

    .line 14
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2$1;->iter:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;

    .line 16
    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2$1;->iter:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;->hasNext()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public next()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2$1;->iter:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;->next()Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap$PrimitiveEntry;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectMap$PrimitiveEntry;->value()Ljava/lang/Object;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public remove()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$2$1;->iter:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;

    .line 3
    invoke-virtual {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$PrimitiveIterator;->remove()V

    .line 6
    return-void
.end method
