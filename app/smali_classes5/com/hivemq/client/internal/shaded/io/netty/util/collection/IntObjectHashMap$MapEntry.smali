.class final Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;
.super Ljava/lang/Object;
.source "IntObjectHashMap.java"

# interfaces
.implements Ljava/util/Map$Entry;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "MapEntry"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Map$Entry<",
        "Ljava/lang/Integer;",
        "TV;>;"
    }
.end annotation


# instance fields
.field private final entryIndex:I

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;I)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->entryIndex:I

    .line 8
    return-void
.end method

.method private verifyExists()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 3
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;->access$600(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;)[Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->entryIndex:I

    .line 9
    aget-object v0, v0, v1

    .line 11
    if-eqz v0, :cond_0

    .line 13
    return-void

    .line 14
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 16
    const-string v1, "The map entry has been removed"

    .line 18
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw v0
.end method


# virtual methods
.method public getKey()Ljava/lang/Integer;
    .locals 2

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->verifyExists()V

    .line 3
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;->access$800(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;)[I

    move-result-object v0

    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->entryIndex:I

    aget v0, v0, v1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic getKey()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->getKey()Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getValue()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TV;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->verifyExists()V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;->access$600(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;)[Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->entryIndex:I

    .line 12
    aget-object v0, v0, v1

    .line 14
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;->access$900(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    return-object v0
.end method

.method public setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;)TV;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->verifyExists()V

    .line 4
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 6
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;->access$600(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;)[Ljava/lang/Object;

    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->entryIndex:I

    .line 12
    aget-object v0, v0, v1

    .line 14
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;->access$900(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;

    .line 20
    invoke-static {v1}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;->access$600(Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;)[Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    iget v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap$MapEntry;->entryIndex:I

    .line 26
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/util/collection/IntObjectHashMap;->access$1000(Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    move-result-object p1

    .line 30
    aput-object p1, v1, v2

    .line 32
    return-object v0
.end method
