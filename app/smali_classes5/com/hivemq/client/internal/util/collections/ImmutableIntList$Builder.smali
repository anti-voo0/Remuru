.class public Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;
.super Ljava/lang/Object;
.source "ImmutableIntList.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/hivemq/client/internal/util/collections/ImmutableIntList;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


# static fields
.field static final synthetic $assertionsDisabled:Z = false

.field private static final INITIAL_CAPACITY:I = 0x4


# instance fields
.field private array:[I

.field private i:I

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
    new-array p1, p1, [I

    iput-object p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->array:[I

    :cond_0
    return-void
.end method

.method synthetic constructor <init>(ILcom/hivemq/client/internal/util/collections/ImmutableIntList$1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;-><init>(I)V

    return-void
.end method

.method synthetic constructor <init>(Lcom/hivemq/client/internal/util/collections/ImmutableIntList$1;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;-><init>()V

    return-void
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
.method public add(I)Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;
    .locals 4
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->size:I

    .line 3
    const/4 v1, 0x1

    .line 4
    if-nez v0, :cond_0

    .line 6
    iput p1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->i:I

    .line 8
    iput v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->size:I

    .line 10
    return-object p0

    .line 11
    :cond_0
    iget-object v2, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->array:[I

    .line 13
    if-nez v2, :cond_1

    .line 15
    const/4 v0, 0x4

    .line 16
    new-array v0, v0, [I

    .line 18
    iput-object v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->array:[I

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    array-length v3, v2

    .line 22
    if-ne v0, v3, :cond_2

    .line 24
    array-length v0, v2

    .line 25
    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->newCapacity(I)I

    .line 28
    move-result v0

    .line 29
    invoke-static {v2, v0}, Ljava/util/Arrays;->copyOf([II)[I

    .line 32
    move-result-object v0

    .line 33
    iput-object v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->array:[I

    .line 35
    :cond_2
    :goto_0
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->size:I

    .line 37
    if-ne v0, v1, :cond_3

    .line 39
    iget-object v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->array:[I

    .line 41
    const/4 v2, 0x0

    .line 42
    iget v3, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->i:I

    .line 44
    aput v3, v1, v2

    .line 46
    :cond_3
    iget-object v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->array:[I

    .line 48
    add-int/lit8 v2, v0, 0x1

    .line 50
    iput v2, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->size:I

    .line 52
    aput p1, v1, v0

    .line 54
    return-object p0
.end method

.method public build()Lcom/hivemq/client/internal/util/collections/ImmutableIntList;
    .locals 4
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->size:I

    .line 3
    if-eqz v0, :cond_2

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_1

    .line 8
    iget-object v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->array:[I

    .line 10
    array-length v2, v1

    .line 11
    if-ne v2, v0, :cond_0

    .line 13
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;

    .line 15
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;-><init>([I)V

    .line 18
    return-object v0

    .line 19
    :cond_0
    new-instance v2, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;

    .line 21
    const/4 v3, 0x0

    .line 22
    invoke-static {v1, v3, v0}, Ljava/util/Arrays;->copyOfRange([III)[I

    .line 25
    move-result-object v0

    .line 26
    invoke-direct {v2, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;-><init>([I)V

    .line 29
    return-object v2

    .line 30
    :cond_1
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;

    .line 32
    iget v1, p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;->i:I

    .line 34
    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;-><init>(I)V

    .line 37
    return-object v0

    .line 38
    :cond_2
    sget-object v0, Lcom/hivemq/client/internal/util/collections/ImmutableEmptyIntList;->INSTANCE:Lcom/hivemq/client/internal/util/collections/ImmutableEmptyIntList;

    .line 40
    return-object v0
.end method
