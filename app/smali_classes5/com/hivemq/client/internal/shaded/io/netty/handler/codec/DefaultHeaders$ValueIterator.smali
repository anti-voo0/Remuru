.class final Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;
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
    name = "ValueIterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Iterator<",
        "TV;>;"
    }
.end annotation


# instance fields
.field private final hash:I

.field private final name:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TK;"
        }
    .end annotation
.end field

.field private next:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field private previous:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field private removalPrevious:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;


# direct methods
.method constructor <init>(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v0, "name"

    .line 8
    invoke-static {p2, v0}, Lcom/hivemq/client/internal/shaded/io/netty/util/internal/ObjectUtil;->checkNotNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->name:Ljava/lang/Object;

    .line 14
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;)Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {v0, p2}, Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;->hashCode(Ljava/lang/Object;)I

    .line 21
    move-result p2

    .line 22
    iput p2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->hash:I

    .line 24
    invoke-static {p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;->access$200(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;)[Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 27
    move-result-object v0

    .line 28
    invoke-static {p1, p2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;->access$300(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;I)I

    .line 31
    move-result p1

    .line 32
    aget-object p1, v0, p1

    .line 34
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->calculateNext(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;)V

    .line 37
    return-void
.end method

.method private calculateNext(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry<",
            "TK;TV;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    :goto_0
    if-eqz p1, :cond_1

    .line 3
    iget v0, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;->hash:I

    .line 5
    iget v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->hash:I

    .line 7
    if-ne v0, v1, :cond_0

    .line 9
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;

    .line 11
    invoke-static {v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;->access$100(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;)Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;

    .line 14
    move-result-object v0

    .line 15
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->name:Ljava/lang/Object;

    .line 17
    iget-object v2, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;->key:Ljava/lang/Object;

    .line 19
    invoke-interface {v0, v1, v2}, Lcom/hivemq/client/internal/shaded/io/netty/util/HashingStrategy;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_0

    .line 25
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->next:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 27
    return-void

    .line 28
    :cond_0
    iget-object p1, p1, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;->next:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    const/4 p1, 0x0

    .line 32
    iput-object p1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->next:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 34
    return-void
.end method


# virtual methods
.method public hasNext()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->next:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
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
    invoke-virtual {p0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->hasNext()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->previous:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->removalPrevious:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->next:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 15
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->previous:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 17
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;->next:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 19
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->calculateNext(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;)V

    .line 22
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->previous:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 24
    iget-object v0, v0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;->value:Ljava/lang/Object;

    .line 26
    return-object v0

    .line 27
    :cond_1
    new-instance v0, Ljava/util/NoSuchElementException;

    .line 29
    invoke-direct {v0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 32
    throw v0
.end method

.method public remove()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->previous:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iget-object v1, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->this$0:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;

    .line 7
    iget-object v2, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->removalPrevious:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 9
    invoke-virtual {v1, v0, v2}, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders;->remove0(Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;)Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->removalPrevious:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 15
    const/4 v0, 0x0

    .line 16
    iput-object v0, p0, Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$ValueIterator;->previous:Lcom/hivemq/client/internal/shaded/io/netty/handler/codec/DefaultHeaders$HeaderEntry;

    .line 18
    return-void

    .line 19
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 21
    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    .line 24
    throw v0
.end method
