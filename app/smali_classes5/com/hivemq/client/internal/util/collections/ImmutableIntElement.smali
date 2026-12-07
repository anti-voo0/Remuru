.class Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;
.super Ljava/lang/Object;
.source "ImmutableIntElement.java"

# interfaces
.implements Lcom/hivemq/client/internal/util/collections/ImmutableIntList;


# annotations
.annotation build Lcom/hivemq/client/annotations/Immutable;
.end annotation


# instance fields
.field private final element:I


# direct methods
.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;->element:I

    .line 6
    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;

    .line 13
    invoke-interface {p1}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;->size()I

    .line 16
    move-result v1

    .line 17
    if-ne v1, v0, :cond_2

    .line 19
    iget v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;->element:I

    .line 21
    invoke-interface {p1, v2}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;->get(I)I

    .line 24
    move-result p1

    .line 25
    if-ne v1, p1, :cond_2

    .line 27
    return v0

    .line 28
    :cond_2
    return v2
.end method

.method public get(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->index(II)I

    .line 5
    iget p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;->element:I

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;->element:I

    .line 3
    add-int/lit8 v0, v0, 0x1f

    .line 5
    return v0
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "["

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;->element:I

    .line 10
    const-string v2, "]"

    .line 12
    invoke-static {v0, v1, v2}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method
