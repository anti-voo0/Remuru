.class final Landroidx/compose/foundation/text/input/internal/p4;
.super Ljava/lang/Object;
.source "OffsetMappingCalculator.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0015\n\u0002\u0008\u0007\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u000c\u0008\u0083@\u0018\u00002\u00020\u0001B\u0011\u0008\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0011\u0008\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ-\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013Jo\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0016\u001a\u00020\u00152K\u0010\u001a\u001aG\u0012\u0013\u0012\u00110\u0002\u00a2\u0006\u000c\u0008\u0018\u0012\u0008\u0008\u0019\u0012\u0004\u0008\u0008(\u000b\u0012\u0013\u0012\u00110\u0002\u00a2\u0006\u000c\u0008\u0018\u0012\u0008\u0008\u0019\u0012\u0004\u0008\u0008(\u000c\u0012\u0013\u0012\u00110\u0002\u00a2\u0006\u000c\u0008\u0018\u0012\u0008\u0008\u0019\u0012\u0004\u0008\u0008(\r\u0012\u0004\u0012\u00020\u000e0\u0017H\u0086\u0008\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dH\u00d6\u0001\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\u0008 \u0010!J\u001a\u0010#\u001a\u00020\u00152\u0008\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008%\u0010&R\u0011\u0010\u0003\u001a\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\u0008\'\u0010(\u0088\u0001\u0007\u0092\u0001\u00020\u0006\u00a8\u0006)"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/p4;",
        "",
        "",
        "size",
        "b",
        "(I)[I",
        "",
        "values",
        "c",
        "([I)[I",
        "index",
        "offset",
        "srcLen",
        "destLen",
        "",
        "k",
        "([IIIII)V",
        "newSize",
        "d",
        "([II)[I",
        "max",
        "",
        "reversed",
        "Lkotlin/Function3;",
        "Lkotlin/ParameterName;",
        "name",
        "block",
        "g",
        "([IIZLkotlin/jvm/functions/Function3;)V",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "()I",
        "other",
        "equals",
        "(Ljava/lang/Object;)Z",
        "a",
        "[I",
        "i",
        "([I)I",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/jvm/JvmInline;
.end annotation


# instance fields
.field private final a:[I
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private synthetic constructor <init>([I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/p4;->a:[I

    .line 6
    return-void
.end method

.method public static final synthetic a([I)Landroidx/compose/foundation/text/input/internal/p4;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/p4;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/input/internal/p4;-><init>([I)V

    .line 6
    return-object v0
.end method

.method public static b(I)[I
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    mul-int/lit8 p0, p0, 0x3

    .line 3
    new-array p0, p0, [I

    .line 5
    return-object p0
.end method

.method private static c([I)[I
    .locals 0

    .prologue
    .line 1
    return-object p0
.end method

.method public static final d([II)[I
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x3

    .line 3
    invoke-static {p0, p1}, Ljava/util/Arrays;->copyOf([II)[I

    .line 6
    move-result-object p0

    .line 7
    const-string p1, "copyOf(...)"

    .line 9
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    return-object p0
.end method

.method public static e([ILjava/lang/Object;)Z
    .locals 2

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/foundation/text/input/internal/p4;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Landroidx/compose/foundation/text/input/internal/p4;

    .line 9
    iget-object p1, p1, Landroidx/compose/foundation/text/input/internal/p4;->a:[I

    .line 11
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_1

    .line 17
    return v1

    .line 18
    :cond_1
    const/4 p0, 0x1

    .line 19
    return p0
.end method

.method public static final f([I[I)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final g([IIZLkotlin/jvm/functions/Function3;)V
    .locals 3
    .param p3    # Lkotlin/jvm/functions/Function3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([IIZ",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    if-gez p1, :cond_0

    .line 3
    goto :goto_2

    .line 4
    :cond_0
    if-eqz p2, :cond_1

    .line 6
    add-int/lit8 p1, p1, -0x1

    .line 8
    :goto_0
    const/4 p2, -0x1

    .line 9
    if-ge p2, p1, :cond_2

    .line 11
    mul-int/lit8 p2, p1, 0x3

    .line 13
    aget v0, p0, p2

    .line 15
    add-int/lit8 v1, p2, 0x1

    .line 17
    aget v1, p0, v1

    .line 19
    add-int/lit8 p2, p2, 0x2

    .line 21
    aget p2, p0, p2

    .line 23
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object v0

    .line 27
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    move-result-object v1

    .line 31
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 34
    move-result-object p2

    .line 35
    invoke-interface {p3, v0, v1, p2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    add-int/lit8 p1, p1, -0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_1
    const/4 p2, 0x0

    .line 42
    :goto_1
    if-ge p2, p1, :cond_2

    .line 44
    mul-int/lit8 v0, p2, 0x3

    .line 46
    aget v1, p0, v0

    .line 48
    add-int/lit8 v2, v0, 0x1

    .line 50
    aget v2, p0, v2

    .line 52
    add-int/lit8 v0, v0, 0x2

    .line 54
    aget v0, p0, v0

    .line 56
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 59
    move-result-object v1

    .line 60
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 63
    move-result-object v2

    .line 64
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 67
    move-result-object v0

    .line 68
    invoke-interface {p3, v1, v2, v0}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 71
    add-int/lit8 p2, p2, 0x1

    .line 73
    goto :goto_1

    .line 74
    :cond_2
    :goto_2
    return-void
.end method

.method public static synthetic h([IIZLkotlin/jvm/functions/Function3;ILjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    const/4 p5, 0x0

    .line 4
    if-eqz p4, :cond_0

    .line 6
    move p2, p5

    .line 7
    :cond_0
    if-gez p1, :cond_1

    .line 9
    goto :goto_2

    .line 10
    :cond_1
    if-eqz p2, :cond_2

    .line 12
    add-int/lit8 p1, p1, -0x1

    .line 14
    :goto_0
    const/4 p2, -0x1

    .line 15
    if-ge p2, p1, :cond_3

    .line 17
    mul-int/lit8 p2, p1, 0x3

    .line 19
    aget p4, p0, p2

    .line 21
    add-int/lit8 p5, p2, 0x1

    .line 23
    aget p5, p0, p5

    .line 25
    add-int/lit8 p2, p2, 0x2

    .line 27
    aget p2, p0, p2

    .line 29
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 32
    move-result-object p4

    .line 33
    invoke-static {p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 36
    move-result-object p5

    .line 37
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 40
    move-result-object p2

    .line 41
    invoke-interface {p3, p4, p5, p2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    add-int/lit8 p1, p1, -0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    :goto_1
    if-ge p5, p1, :cond_3

    .line 49
    mul-int/lit8 p2, p5, 0x3

    .line 51
    aget p4, p0, p2

    .line 53
    add-int/lit8 v0, p2, 0x1

    .line 55
    aget v0, p0, v0

    .line 57
    add-int/lit8 p2, p2, 0x2

    .line 59
    aget p2, p0, p2

    .line 61
    invoke-static {p4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 64
    move-result-object p4

    .line 65
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 68
    move-result-object v0

    .line 69
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 72
    move-result-object p2

    .line 73
    invoke-interface {p3, p4, v0, p2}, Lkotlin/jvm/functions/Function3;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 76
    add-int/lit8 p5, p5, 0x1

    .line 78
    goto :goto_1

    .line 79
    :cond_3
    :goto_2
    return-void
.end method

.method public static final i([I)I
    .locals 0

    .prologue
    .line 1
    array-length p0, p0

    .line 2
    div-int/lit8 p0, p0, 0x3

    .line 4
    return p0
.end method

.method public static j([I)I
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Ljava/util/Arrays;->hashCode([I)I

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final k([IIIII)V
    .locals 0

    .prologue
    .line 1
    mul-int/lit8 p1, p1, 0x3

    .line 3
    aput p2, p0, p1

    .line 5
    add-int/lit8 p2, p1, 0x1

    .line 7
    aput p3, p0, p2

    .line 9
    add-int/lit8 p1, p1, 0x2

    .line 11
    aput p4, p0, p1

    .line 13
    return-void
.end method

.method public static l([I)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "OpArray(values="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-static {p0}, Ljava/util/Arrays;->toString([I)Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const/16 p0, 0x29

    .line 17
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 20
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 23
    move-result-object p0

    .line 24
    return-object p0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/p4;->a:[I

    .line 3
    invoke-static {v0, p1}, Landroidx/compose/foundation/text/input/internal/p4;->e([ILjava/lang/Object;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/p4;->a:[I

    .line 3
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([I)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final synthetic m()[I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/p4;->a:[I

    .line 3
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/p4;->a:[I

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/text/input/internal/p4;->l([I)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
