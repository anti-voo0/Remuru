.class public final Landroidx/collection/g;
.super Ljava/lang/Object;
.source "CircularArray.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCircularArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,266:1\n59#2,5:267\n59#2,5:272\n24#3:277\n24#3:278\n24#3:279\n24#3:280\n24#3:281\n24#3:282\n24#3:283\n*S KotlinDebug\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n*L\n38#1:267,5\n39#1:272,5\n104#1:277\n121#1:278\n148#1:279\n183#1:280\n217#1:281\n231#1:282\n245#1:283\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0012\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u000b\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u00020\u0002B\u0013\u0008\u0007\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\r\u001a\u00020\u00072\u0006\u0010\n\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\r\u0010\u000e\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0011\u0010\tJ\u0015\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0006J\u0015\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0006J\u0018\u0010\u0016\u001a\u00028\u00002\u0006\u0010\u0015\u001a\u00020\u0003H\u0086\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a\u00a2\u0006\u0004\u0008\u001b\u0010\u001cR\u001e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001d8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u001eR\u0016\u0010!\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010 R\u0016\u0010\"\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010 R\u0016\u0010#\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010 R\u0011\u0010%\u001a\u00028\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010\u000fR\u0011\u0010\'\u001a\u00028\u00008F\u00a2\u0006\u0006\u001a\u0004\u0008&\u0010\u000f\u00a8\u0006("
    }
    d2 = {
        "Landroidx/collection/g;",
        "E",
        "",
        "",
        "minCapacity",
        "<init>",
        "(I)V",
        "",
        "d",
        "()V",
        "element",
        "a",
        "(Ljava/lang/Object;)V",
        "b",
        "i",
        "()Ljava/lang/Object;",
        "j",
        "c",
        "count",
        "l",
        "k",
        "index",
        "e",
        "(I)Ljava/lang/Object;",
        "m",
        "()I",
        "",
        "h",
        "()Z",
        "",
        "[Ljava/lang/Object;",
        "elements",
        "I",
        "head",
        "tail",
        "capacityBitmask",
        "f",
        "first",
        "g",
        "last",
        "collection"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nCircularArray.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n+ 2 RuntimeHelpers.kt\nandroidx/collection/internal/RuntimeHelpersKt\n+ 3 CollectionPlatformUtils.jvm.kt\nandroidx/collection/CollectionPlatformUtils\n*L\n1#1,266:1\n59#2,5:267\n59#2,5:272\n24#3:277\n24#3:278\n24#3:279\n24#3:280\n24#3:281\n24#3:282\n24#3:283\n*S KotlinDebug\n*F\n+ 1 CircularArray.kt\nandroidx/collection/CircularArray\n*L\n38#1:267,5\n39#1:272,5\n104#1:277\n121#1:278\n148#1:279\n183#1:280\n217#1:281\n231#1:282\n245#1:283\n*E\n"
    }
.end annotation


# instance fields
.field private a:[Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[TE;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:I

.field private c:I

.field private d:I


# direct methods
.method public constructor <init>()V
    .locals 3
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {p0, v2, v0, v1}, Landroidx/collection/g;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 4
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-lt p1, v1, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    const/4 v3, 0x0

    if-eqz v2, :cond_4

    const/high16 v2, 0x40000000    # 2.0f

    if-gt p1, v2, :cond_1

    move v0, v1

    :cond_1
    if-eqz v0, :cond_3

    .line 3
    invoke-static {p1}, Ljava/lang/Integer;->bitCount(I)I

    move-result v0

    if-eq v0, v1, :cond_2

    add-int/lit8 p1, p1, -0x1

    .line 4
    invoke-static {p1}, Ljava/lang/Integer;->highestOneBit(I)I

    move-result p1

    shl-int/2addr p1, v1

    :cond_2
    add-int/lit8 v0, p1, -0x1

    .line 5
    iput v0, p0, Landroidx/collection/g;->d:I

    .line 6
    new-array p1, p1, [Ljava/lang/Object;

    iput-object p1, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    return-void

    .line 7
    :cond_3
    const-string p1, "capacity must be <= 2^30"

    .line 8
    invoke-static {p1}, Lr/f;->c(Ljava/lang/String;)V

    throw v3

    .line 9
    :cond_4
    const-string p1, "capacity must be >= 1"

    .line 10
    invoke-static {p1}, Lr/f;->c(Ljava/lang/String;)V

    throw v3
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/16 p1, 0x8

    .line 11
    :cond_0
    invoke-direct {p0, p1}, Landroidx/collection/g;-><init>(I)V

    return-void
.end method

.method private final d()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 3
    array-length v1, v0

    .line 4
    iget v2, p0, Landroidx/collection/g;->b:I

    .line 6
    sub-int v3, v1, v2

    .line 8
    shl-int/lit8 v4, v1, 0x1

    .line 10
    if-ltz v4, :cond_0

    .line 12
    new-array v5, v4, [Ljava/lang/Object;

    .line 14
    const/4 v6, 0x0

    .line 15
    invoke-static {v0, v5, v6, v2, v1}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 18
    iget-object v0, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 20
    iget v2, p0, Landroidx/collection/g;->b:I

    .line 22
    invoke-static {v0, v5, v3, v6, v2}, Lkotlin/collections/ArraysKt;->B0([Ljava/lang/Object;[Ljava/lang/Object;III)[Ljava/lang/Object;

    .line 25
    iput-object v5, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 27
    iput v6, p0, Landroidx/collection/g;->b:I

    .line 29
    iput v1, p0, Landroidx/collection/g;->c:I

    .line 31
    add-int/lit8 v4, v4, -0x1

    .line 33
    iput v4, p0, Landroidx/collection/g;->d:I

    .line 35
    return-void

    .line 36
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    .line 38
    const-string v1, "Max array capacity exceeded"

    .line 40
    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 43
    throw v0
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/g;->b:I

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    iget v1, p0, Landroidx/collection/g;->d:I

    .line 7
    and-int/2addr v0, v1

    .line 8
    iput v0, p0, Landroidx/collection/g;->b:I

    .line 10
    iget-object v1, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 12
    aput-object p1, v1, v0

    .line 14
    iget p1, p0, Landroidx/collection/g;->c:I

    .line 16
    if-ne v0, p1, :cond_0

    .line 18
    invoke-direct {p0}, Landroidx/collection/g;->d()V

    .line 21
    :cond_0
    return-void
.end method

.method public final b(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 3
    iget v1, p0, Landroidx/collection/g;->c:I

    .line 5
    aput-object p1, v0, v1

    .line 7
    add-int/lit8 v1, v1, 0x1

    .line 9
    iget p1, p0, Landroidx/collection/g;->d:I

    .line 11
    and-int/2addr p1, v1

    .line 12
    iput p1, p0, Landroidx/collection/g;->c:I

    .line 14
    iget v0, p0, Landroidx/collection/g;->b:I

    .line 16
    if-ne p1, v0, :cond_0

    .line 18
    invoke-direct {p0}, Landroidx/collection/g;->d()V

    .line 21
    :cond_0
    return-void
.end method

.method public final c()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/collection/g;->m()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Landroidx/collection/g;->l(I)V

    .line 8
    return-void
.end method

.method public final e(I)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)TE;"
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    invoke-virtual {p0}, Landroidx/collection/g;->m()I

    .line 6
    move-result v0

    .line 7
    if-ge p1, v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 11
    iget v1, p0, Landroidx/collection/g;->b:I

    .line 13
    add-int/2addr v1, p1

    .line 14
    iget p1, p0, Landroidx/collection/g;->d:I

    .line 16
    and-int/2addr p1, v1

    .line 17
    aget-object p1, v0, p1

    .line 19
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 22
    return-object p1

    .line 23
    :cond_0
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 25
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 28
    throw p1
.end method

.method public final f()Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/g;->b:I

    .line 3
    iget v1, p0, Landroidx/collection/g;->c:I

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 9
    aget-object v0, v1, v0

    .line 11
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 14
    return-object v0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 17
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 20
    throw v0
.end method

.method public final g()Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/g;->b:I

    .line 3
    iget v1, p0, Landroidx/collection/g;->c:I

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    iget-object v0, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 9
    add-int/lit8 v1, v1, -0x1

    .line 11
    iget v2, p0, Landroidx/collection/g;->d:I

    .line 13
    and-int/2addr v1, v2

    .line 14
    aget-object v0, v0, v1

    .line 16
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 19
    return-object v0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 22
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 25
    throw v0
.end method

.method public final h()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/g;->b:I

    .line 3
    iget v1, p0, Landroidx/collection/g;->c:I

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final i()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/g;->b:I

    .line 3
    iget v1, p0, Landroidx/collection/g;->c:I

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    iget-object v1, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 9
    aget-object v2, v1, v0

    .line 11
    const/4 v3, 0x0

    .line 12
    aput-object v3, v1, v0

    .line 14
    add-int/lit8 v0, v0, 0x1

    .line 16
    iget v1, p0, Landroidx/collection/g;->d:I

    .line 18
    and-int/2addr v0, v1

    .line 19
    iput v0, p0, Landroidx/collection/g;->b:I

    .line 21
    return-object v2

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 24
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 27
    throw v0
.end method

.method public final j()Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/g;->b:I

    .line 3
    iget v1, p0, Landroidx/collection/g;->c:I

    .line 5
    if-eq v0, v1, :cond_0

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 9
    iget v0, p0, Landroidx/collection/g;->d:I

    .line 11
    and-int/2addr v0, v1

    .line 12
    iget-object v1, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 14
    aget-object v2, v1, v0

    .line 16
    const/4 v3, 0x0

    .line 17
    aput-object v3, v1, v0

    .line 19
    iput v0, p0, Landroidx/collection/g;->c:I

    .line 21
    return-object v2

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 24
    invoke-direct {v0}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 27
    throw v0
.end method

.method public final k(I)V
    .locals 5

    .prologue
    .line 1
    if-gtz p1, :cond_0

    .line 3
    goto :goto_3

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroidx/collection/g;->m()I

    .line 7
    move-result v0

    .line 8
    if-gt p1, v0, :cond_5

    .line 10
    iget v0, p0, Landroidx/collection/g;->c:I

    .line 12
    if-ge p1, v0, :cond_1

    .line 14
    sub-int v1, v0, p1

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    const/4 v1, 0x0

    .line 18
    :goto_0
    move v2, v1

    .line 19
    :goto_1
    const/4 v3, 0x0

    .line 20
    if-ge v2, v0, :cond_2

    .line 22
    iget-object v4, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 24
    aput-object v3, v4, v2

    .line 26
    add-int/lit8 v2, v2, 0x1

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    iget v0, p0, Landroidx/collection/g;->c:I

    .line 31
    sub-int v1, v0, v1

    .line 33
    sub-int/2addr p1, v1

    .line 34
    sub-int/2addr v0, v1

    .line 35
    iput v0, p0, Landroidx/collection/g;->c:I

    .line 37
    if-lez p1, :cond_4

    .line 39
    iget-object v0, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 41
    array-length v0, v0

    .line 42
    iput v0, p0, Landroidx/collection/g;->c:I

    .line 44
    sub-int p1, v0, p1

    .line 46
    move v1, p1

    .line 47
    :goto_2
    if-ge v1, v0, :cond_3

    .line 49
    iget-object v2, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 51
    aput-object v3, v2, v1

    .line 53
    add-int/lit8 v1, v1, 0x1

    .line 55
    goto :goto_2

    .line 56
    :cond_3
    iput p1, p0, Landroidx/collection/g;->c:I

    .line 58
    :cond_4
    :goto_3
    return-void

    .line 59
    :cond_5
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 61
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 64
    throw p1
.end method

.method public final l(I)V
    .locals 4

    .prologue
    .line 1
    if-gtz p1, :cond_0

    .line 3
    goto :goto_2

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroidx/collection/g;->m()I

    .line 7
    move-result v0

    .line 8
    if-gt p1, v0, :cond_5

    .line 10
    iget-object v0, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 12
    array-length v0, v0

    .line 13
    iget v1, p0, Landroidx/collection/g;->b:I

    .line 15
    sub-int v2, v0, v1

    .line 17
    if-ge p1, v2, :cond_1

    .line 19
    add-int v0, v1, p1

    .line 21
    :cond_1
    :goto_0
    const/4 v2, 0x0

    .line 22
    if-ge v1, v0, :cond_2

    .line 24
    iget-object v3, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 26
    aput-object v2, v3, v1

    .line 28
    add-int/lit8 v1, v1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    iget v1, p0, Landroidx/collection/g;->b:I

    .line 33
    sub-int/2addr v0, v1

    .line 34
    sub-int/2addr p1, v0

    .line 35
    add-int/2addr v1, v0

    .line 36
    iget v0, p0, Landroidx/collection/g;->d:I

    .line 38
    and-int/2addr v0, v1

    .line 39
    iput v0, p0, Landroidx/collection/g;->b:I

    .line 41
    if-lez p1, :cond_4

    .line 43
    const/4 v0, 0x0

    .line 44
    :goto_1
    if-ge v0, p1, :cond_3

    .line 46
    iget-object v1, p0, Landroidx/collection/g;->a:[Ljava/lang/Object;

    .line 48
    aput-object v2, v1, v0

    .line 50
    add-int/lit8 v0, v0, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    iput p1, p0, Landroidx/collection/g;->b:I

    .line 55
    :cond_4
    :goto_2
    return-void

    .line 56
    :cond_5
    new-instance p1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 58
    invoke-direct {p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>()V

    .line 61
    throw p1
.end method

.method public final m()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/collection/g;->c:I

    .line 3
    iget v1, p0, Landroidx/collection/g;->b:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    iget v1, p0, Landroidx/collection/g;->d:I

    .line 8
    and-int/2addr v0, v1

    .line 9
    return v0
.end method
