.class public final Lkotlinx/serialization/internal/g0;
.super Ljava/lang/Object;
.source "ElementMarker.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlinx/serialization/internal/g0$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u0016\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\t\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000 \u000c2\u00020\u0001:\u0001\u0014B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0014\u0010\u0011J\r\u0010\u0015\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0015\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0016R&\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0017R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0019R\u0014\u0010\u001c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "Lkotlinx/serialization/internal/g0;",
        "",
        "Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "Lkotlin/Function2;",
        "",
        "",
        "readIfAbsent",
        "<init>",
        "(Lkotlinx/serialization/descriptors/f;Lkotlin/jvm/functions/Function2;)V",
        "elementsCount",
        "",
        "e",
        "(I)[J",
        "index",
        "",
        "b",
        "(I)V",
        "c",
        "()I",
        "a",
        "d",
        "Lkotlinx/serialization/descriptors/f;",
        "Lkotlin/jvm/functions/Function2;",
        "",
        "J",
        "lowerMarks",
        "[J",
        "highMarksArray",
        "kotlinx-serialization-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlinx/serialization/internal/b0;
.end annotation


# static fields
.field private static final e:Lkotlinx/serialization/internal/g0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:[J
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:Lkotlinx/serialization/descriptors/f;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Lkotlinx/serialization/descriptors/f;",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:J

.field private final d:[J
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lkotlinx/serialization/internal/g0$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lkotlinx/serialization/internal/g0;->e:Lkotlinx/serialization/internal/g0$a;

    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [J

    .line 11
    sput-object v0, Lkotlinx/serialization/internal/g0;->f:[J

    .line 13
    return-void
.end method

.method public constructor <init>(Lkotlinx/serialization/descriptors/f;Lkotlin/jvm/functions/Function2;)V
    .locals 2
    .param p1    # Lkotlinx/serialization/descriptors/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/descriptors/f;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Lkotlinx/serialization/descriptors/f;",
            "-",
            "Ljava/lang/Integer;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "descriptor"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "readIfAbsent"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 14
    iput-object p1, p0, Lkotlinx/serialization/internal/g0;->a:Lkotlinx/serialization/descriptors/f;

    .line 16
    iput-object p2, p0, Lkotlinx/serialization/internal/g0;->b:Lkotlin/jvm/functions/Function2;

    .line 18
    invoke-interface {p1}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 21
    move-result p1

    .line 22
    const-wide/16 v0, 0x0

    .line 24
    const/16 p2, 0x40

    .line 26
    if-gt p1, p2, :cond_1

    .line 28
    if-ne p1, p2, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    const-wide/16 v0, -0x1

    .line 33
    shl-long/2addr v0, p1

    .line 34
    :goto_0
    iput-wide v0, p0, Lkotlinx/serialization/internal/g0;->c:J

    .line 36
    sget-object p1, Lkotlinx/serialization/internal/g0;->f:[J

    .line 38
    iput-object p1, p0, Lkotlinx/serialization/internal/g0;->d:[J

    .line 40
    return-void

    .line 41
    :cond_1
    iput-wide v0, p0, Lkotlinx/serialization/internal/g0;->c:J

    .line 43
    invoke-direct {p0, p1}, Lkotlinx/serialization/internal/g0;->e(I)[J

    .line 46
    move-result-object p1

    .line 47
    iput-object p1, p0, Lkotlinx/serialization/internal/g0;->d:[J

    .line 49
    return-void
.end method

.method private final b(I)V
    .locals 6

    .prologue
    .line 1
    ushr-int/lit8 v0, p1, 0x6

    .line 3
    add-int/lit8 v0, v0, -0x1

    .line 5
    and-int/lit8 p1, p1, 0x3f

    .line 7
    iget-object v1, p0, Lkotlinx/serialization/internal/g0;->d:[J

    .line 9
    aget-wide v2, v1, v0

    .line 11
    const-wide/16 v4, 0x1

    .line 13
    shl-long/2addr v4, p1

    .line 14
    or-long/2addr v2, v4

    .line 15
    aput-wide v2, v1, v0

    .line 17
    return-void
.end method

.method private final c()I
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/g0;->d:[J

    .line 3
    array-length v0, v0

    .line 4
    const/4 v1, 0x0

    .line 5
    :goto_0
    if-ge v1, v0, :cond_2

    .line 7
    add-int/lit8 v2, v1, 0x1

    .line 9
    mul-int/lit8 v3, v2, 0x40

    .line 11
    iget-object v4, p0, Lkotlinx/serialization/internal/g0;->d:[J

    .line 13
    aget-wide v5, v4, v1

    .line 15
    :cond_0
    const-wide/16 v7, -0x1

    .line 17
    cmp-long v4, v5, v7

    .line 19
    if-eqz v4, :cond_1

    .line 21
    not-long v7, v5

    .line 22
    invoke-static {v7, v8}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 25
    move-result v4

    .line 26
    const-wide/16 v7, 0x1

    .line 28
    shl-long/2addr v7, v4

    .line 29
    or-long/2addr v5, v7

    .line 30
    add-int/2addr v4, v3

    .line 31
    iget-object v7, p0, Lkotlinx/serialization/internal/g0;->b:Lkotlin/jvm/functions/Function2;

    .line 33
    iget-object v8, p0, Lkotlinx/serialization/internal/g0;->a:Lkotlinx/serialization/descriptors/f;

    .line 35
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 38
    move-result-object v9

    .line 39
    invoke-interface {v7, v8, v9}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 42
    move-result-object v7

    .line 43
    check-cast v7, Ljava/lang/Boolean;

    .line 45
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 48
    move-result v7

    .line 49
    if-eqz v7, :cond_0

    .line 51
    iget-object v0, p0, Lkotlinx/serialization/internal/g0;->d:[J

    .line 53
    aput-wide v5, v0, v1

    .line 55
    return v4

    .line 56
    :cond_1
    iget-object v3, p0, Lkotlinx/serialization/internal/g0;->d:[J

    .line 58
    aput-wide v5, v3, v1

    .line 60
    move v1, v2

    .line 61
    goto :goto_0

    .line 62
    :cond_2
    const/4 v0, -0x1

    .line 63
    return v0
.end method

.method private final e(I)[J
    .locals 4

    .prologue
    .line 1
    add-int/lit8 v0, p1, -0x1

    .line 3
    ushr-int/lit8 v0, v0, 0x6

    .line 5
    and-int/lit8 v1, p1, 0x3f

    .line 7
    new-array v0, v0, [J

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-static {v0}, Lkotlin/collections/ArraysKt;->Ne([J)I

    .line 14
    move-result v1

    .line 15
    const-wide/16 v2, -0x1

    .line 17
    shl-long/2addr v2, p1

    .line 18
    aput-wide v2, v0, v1

    .line 20
    :cond_0
    return-object v0
.end method


# virtual methods
.method public final a(I)V
    .locals 4

    .prologue
    .line 1
    const/16 v0, 0x40

    .line 3
    if-ge p1, v0, :cond_0

    .line 5
    iget-wide v0, p0, Lkotlinx/serialization/internal/g0;->c:J

    .line 7
    const-wide/16 v2, 0x1

    .line 9
    shl-long/2addr v2, p1

    .line 10
    or-long/2addr v0, v2

    .line 11
    iput-wide v0, p0, Lkotlinx/serialization/internal/g0;->c:J

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-direct {p0, p1}, Lkotlinx/serialization/internal/g0;->b(I)V

    .line 17
    return-void
.end method

.method public final d()I
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/g0;->a:Lkotlinx/serialization/descriptors/f;

    .line 3
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->e()I

    .line 6
    move-result v0

    .line 7
    :cond_0
    iget-wide v1, p0, Lkotlinx/serialization/internal/g0;->c:J

    .line 9
    const-wide/16 v3, -0x1

    .line 11
    cmp-long v3, v1, v3

    .line 13
    if-eqz v3, :cond_1

    .line 15
    not-long v1, v1

    .line 16
    invoke-static {v1, v2}, Ljava/lang/Long;->numberOfTrailingZeros(J)I

    .line 19
    move-result v1

    .line 20
    iget-wide v2, p0, Lkotlinx/serialization/internal/g0;->c:J

    .line 22
    const-wide/16 v4, 0x1

    .line 24
    shl-long/2addr v4, v1

    .line 25
    or-long/2addr v2, v4

    .line 26
    iput-wide v2, p0, Lkotlinx/serialization/internal/g0;->c:J

    .line 28
    iget-object v2, p0, Lkotlinx/serialization/internal/g0;->b:Lkotlin/jvm/functions/Function2;

    .line 30
    iget-object v3, p0, Lkotlinx/serialization/internal/g0;->a:Lkotlinx/serialization/descriptors/f;

    .line 32
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 35
    move-result-object v4

    .line 36
    invoke-interface {v2, v3, v4}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    move-result-object v2

    .line 40
    check-cast v2, Ljava/lang/Boolean;

    .line 42
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 45
    move-result v2

    .line 46
    if-eqz v2, :cond_0

    .line 48
    return v1

    .line 49
    :cond_1
    const/16 v1, 0x40

    .line 51
    if-le v0, v1, :cond_2

    .line 53
    invoke-direct {p0}, Lkotlinx/serialization/internal/g0;->c()I

    .line 56
    move-result v0

    .line 57
    return v0

    .line 58
    :cond_2
    const/4 v0, -0x1

    .line 59
    return v0
.end method
