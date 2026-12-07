.class public Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;
.super Ljava/lang/Object;
.source "ImmutableList.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/util/collections/ImmutableList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final INITIAL_CAPACITY:I = 0x4


# instance fields
.field private array:[Ljava/lang/Object;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private e:Ljava/lang/Object;
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/Nullable;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TE;"
        }
    .end annotation
.end field

.field private size:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private constructor <init>(I)V
    .locals 1

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    if-le p1, v0, :cond_0

    .line 5
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->array:[Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method synthetic constructor <init>(ILcom/hivemq/client/internal/util/collections/ImmutableList$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;-><init>(I)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/util/collections/ImmutableList$1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;-><init>()V

    return-void
.end method

.method private ensureCapacity(I)[Ljava/lang/Object;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->array:[Ljava/lang/Object;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/4 v0, 0x4

    .line 6
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 9
    move-result p1

    .line 10
    new-array p1, p1, [Ljava/lang/Object;

    .line 12
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->array:[Ljava/lang/Object;

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    array-length v1, v0

    .line 16
    if-le p1, v1, :cond_1

    .line 18
    array-length v1, v0

    .line 19
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->newCapacity(I)I

    .line 22
    move-result v1

    .line 23
    invoke-static {v1, p1}, Ljava/lang/Math;->max(II)I

    .line 26
    move-result p1

    .line 27
    const-class v1, [Ljava/lang/Object;

    .line 29
    invoke-static {v0, p1, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;ILjava/lang/Class;)[Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->array:[Ljava/lang/Object;

    .line 35
    :cond_1
    :goto_0
    iget-object p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->e:Ljava/lang/Object;

    .line 37
    if-eqz p1, :cond_2

    .line 39
    iget-object v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->array:[Ljava/lang/Object;

    .line 41
    const/4 v1, 0x0

    .line 42
    aput-object p1, v0, v1

    .line 44
    const/4 p1, 0x0

    .line 45
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->e:Ljava/lang/Object;

    .line 47
    :cond_2
    iget-object p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->array:[Ljava/lang/Object;

    .line 49
    return-object p1
.end method

.method static first(Ljava/util/Collection;)Ljava/lang/Object;
    .locals 1
    .param p0    # Ljava/util/Collection;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Collection<",
            "TE;>;)TE;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Ljava/util/List;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Ljava/util/List;

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method private newCapacity(I)I
    .locals 1

    .prologue
    .line 1
    shr-int/lit8 v0, p1, 0x1

    .line 3
    add-int/2addr p1, v0

    .line 4
    return p1
.end method


# virtual methods
.method public add(Ljava/lang/Object;)Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder<",
            "TE;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Immutable list element"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 8
    const/4 v1, 0x1

    .line 9
    if-nez v0, :cond_0

    .line 11
    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->e:Ljava/lang/Object;

    .line 13
    iput v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 15
    return-object p0

    .line 16
    :cond_0
    add-int/2addr v0, v1

    .line 17
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->ensureCapacity(I)[Ljava/lang/Object;

    .line 20
    move-result-object v1

    .line 21
    iget v2, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 23
    aput-object p1, v1, v2

    .line 25
    iput v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 27
    return-object p0
.end method

.method public addAll(Ljava/util/Collection;)Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;
    .locals 7
    .param p1    # Ljava/util/Collection;
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+TE;>;)",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder<",
            "TE;>;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "Immutable list elements"

    .line 3
    invoke-static {p1, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_3

    .line 12
    const/4 v1, 0x1

    .line 13
    if-eq v0, v1, :cond_2

    .line 15
    iget v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 17
    add-int/2addr v1, v0

    .line 18
    invoke-direct {p0, v1}, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->ensureCapacity(I)[Ljava/lang/Object;

    .line 21
    move-result-object v2

    .line 22
    instance-of v3, p1, Ljava/util/List;

    .line 24
    const-string v4, "Immutable list"

    .line 26
    if-eqz v3, :cond_0

    .line 28
    instance-of v3, p1, Ljava/util/RandomAccess;

    .line 30
    if-eqz v3, :cond_0

    .line 32
    check-cast p1, Ljava/util/List;

    .line 34
    const/4 v3, 0x0

    .line 35
    :goto_0
    if-ge v3, v0, :cond_1

    .line 37
    iget v5, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 39
    add-int/2addr v5, v3

    .line 40
    invoke-interface {p1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    move-result-object v6

    .line 44
    invoke-static {v6, v4}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 47
    move-result-object v6

    .line 48
    aput-object v6, v2, v5

    .line 50
    add-int/lit8 v3, v3, 0x1

    .line 52
    goto :goto_0

    .line 53
    :cond_0
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 55
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    .line 58
    move-result-object p1

    .line 59
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 62
    move-result v3

    .line 63
    if-eqz v3, :cond_1

    .line 65
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 68
    move-result-object v3

    .line 69
    add-int/lit8 v5, v0, 0x1

    .line 71
    invoke-static {v3, v4}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 74
    move-result-object v3

    .line 75
    aput-object v3, v2, v0

    .line 77
    move v0, v5

    .line 78
    goto :goto_1

    .line 79
    :cond_1
    iput v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 81
    return-object p0

    .line 82
    :cond_2
    invoke-static {p1}, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->first(Ljava/util/Collection;)Ljava/lang/Object;

    .line 85
    move-result-object p1

    .line 86
    invoke-virtual {p0, p1}, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->add(Ljava/lang/Object;)Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;

    .line 89
    :cond_3
    return-object p0
.end method

.method public build()Lcom/hivemq/client/internal/util/collections/ImmutableList;
    .locals 5
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/hivemq/client/internal/util/collections/ImmutableList<",
            "TE;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 3
    if-eqz v0, :cond_2

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->array:[Ljava/lang/Object;

    .line 10
    array-length v2, v1

    .line 11
    if-ne v2, v0, :cond_0

    .line 13
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableArray;

    .line 15
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/util/collections/ImmutableArray;-><init>([Ljava/lang/Object;)V

    .line 18
    return-object v0

    .line 19
    :cond_0
    new-instance v2, Lcom/hivemq/client/internal/util/collections/ImmutableArray;

    .line 21
    const/4 v3, 0x0

    .line 22
    const-class v4, [Ljava/lang/Object;

    .line 24
    invoke-static {v1, v3, v0, v4}, Ljava/util/Arrays;->copyOfRange([Ljava/lang/Object;IILjava/lang/Class;)[Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    invoke-direct {v2, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableArray;-><init>([Ljava/lang/Object;)V

    .line 31
    return-object v2

    .line 32
    :cond_1
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableElement;

    .line 34
    iget-object v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->e:Ljava/lang/Object;

    .line 36
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/util/collections/ImmutableElement;-><init>(Ljava/lang/Object;)V

    .line 39
    return-object v0

    .line 40
    :cond_2
    invoke-static {}, Lcom/hivemq/client/internal/util/collections/ImmutableEmptyList;->of()Lcom/hivemq/client/internal/util/collections/ImmutableList;

    .line 43
    move-result-object v0

    .line 44
    return-object v0
.end method

.method public ensureFree(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 3
    add-int/2addr v0, p1

    .line 4
    const/4 p1, 0x1

    .line 5
    if-le v0, p1, :cond_0

    .line 7
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->ensureCapacity(I)[Ljava/lang/Object;

    .line 10
    :cond_0
    return-void
.end method

.method public getSize()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableList$Builder;->size:I

    .line 3
    return v0
.end method
