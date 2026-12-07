.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;
.super Ljava/lang/Object;
.source "DefaultHeaders.java"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "HeaderIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field private current:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;->head:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;->current:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$1;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;-><init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;)V

    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;->current:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 3
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;->after:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;

    .line 7
    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;->head:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;->next()Ljava/util/Map$Entry;

    move-result-object v0

    return-object v0
.end method

.method public next()Ljava/util/Map$Entry;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 2
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;->current:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;->after:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;->current:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 3
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderIterator;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;

    iget-object v1, v1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;->head:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    if-eq v0, v1, :cond_0

    return-object v0

    .line 4
    :cond_0
    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    throw v0
.end method

.method public remove()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "read only"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method
