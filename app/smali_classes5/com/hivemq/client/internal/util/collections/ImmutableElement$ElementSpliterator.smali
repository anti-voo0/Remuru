.class Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;
.super Ljava/lang/Object;
.source "ImmutableElement.java"

# interfaces
.implements Ljava/util/Spliterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/util/collections/ImmutableElement;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "ElementSpliterator"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/Spliterator<",
        "TE;>;"
    }
.end annotation


# instance fields
.field private size:I

.field final synthetic this$0:Lcom/hivemq/client/internal/util/collections/ImmutableElement;


# direct methods
.method private constructor <init>(Lcom/hivemq/client/internal/util/collections/ImmutableElement;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;->this$0:Lcom/hivemq/client/internal/util/collections/ImmutableElement;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x1

    .line 2
    iput p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;->size:I

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/util/collections/ImmutableElement;Lcom/hivemq/client/internal/util/collections/ImmutableElement$1;)V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;-><init>(Lcom/hivemq/client/internal/util/collections/ImmutableElement;)V

    return-void
.end method


# virtual methods
.method public characteristics()I
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x4551

    .line 3
    return v0
.end method

.method public estimateSize()J
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;->size:I

    .line 3
    int-to-long v0, v0

    .line 4
    return-wide v0
.end method

.method public forEachRemaining(Ljava/util/function/Consumer;)V
    .locals 1
    .param p1    # Ljava/util/function/Consumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/Consumer<",
            "-TE;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Consumer"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;->tryAdvance(Ljava/util/function/Consumer;)Z

    .line 9
    return-void
.end method

.method public getExactSizeIfKnown()J
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;->size:I

    .line 3
    int-to-long v0, v0

    .line 4
    return-wide v0
.end method

.method public tryAdvance(Ljava/util/function/Consumer;)Z
    .locals 3
    .param p1    # Ljava/util/function/Consumer;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/function/Consumer<",
            "-TE;>;)Z"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Consumer"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;->size:I

    .line 8
    const/4 v1, 0x0

    .line 9
    const/4 v2, 0x1

    .line 10
    if-ne v0, v2, :cond_0

    .line 12
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;->this$0:Lcom/hivemq/client/internal/util/collections/ImmutableElement;

    .line 14
    invoke-static {v0}, Lcom/hivemq/client/internal/util/collections/ImmutableElement;->access$100(Lcom/hivemq/client/internal/util/collections/ImmutableElement;)Ljava/lang/Object;

    .line 17
    move-result-object v0

    .line 18
    invoke-interface {p1, v0}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    .line 21
    iput v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableElement$ElementSpliterator;->size:I

    .line 23
    return v2

    .line 24
    :cond_0
    return v1
.end method

.method public trySplit()Ljava/util/Spliterator;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Spliterator<",
            "TE;>;"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method
