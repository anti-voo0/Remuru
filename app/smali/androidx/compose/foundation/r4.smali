.class final Landroidx/compose/foundation/r4;
.super Landroidx/compose/ui/node/g1;
.source "BasicMarquee.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/v4;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0082\u0008\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\u0008\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003H\u00c2\u0003\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005H\u00c2\u0003\u00a2\u0006\u0004\u0008\u0011\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0003H\u00c2\u0003\u00a2\u0006\u0004\u0008\u0012\u0010\u0010J\u0010\u0010\u0013\u001a\u00020\u0003H\u00c2\u0003\u00a2\u0006\u0004\u0008\u0013\u0010\u0010J\u0010\u0010\u0014\u001a\u00020\tH\u00c2\u0003\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u000bH\u00c2\u0003\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001b*\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 JL\u0010!\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00032\u0008\u0008\u0002\u0010\n\u001a\u00020\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000bH\u00c6\u0001\u00a2\u0006\u0004\u0008!\u0010\"J\u0010\u0010$\u001a\u00020#H\u00d6\u0001\u00a2\u0006\u0004\u0008$\u0010%J\u0010\u0010&\u001a\u00020\u0003H\u00d6\u0001\u00a2\u0006\u0004\u0008&\u0010\u0010J\u001a\u0010*\u001a\u00020)2\u0008\u0010(\u001a\u0004\u0018\u00010\'H\u00d6\u0003\u00a2\u0006\u0004\u0008*\u0010+R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010,R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010,R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010,R\u0014\u0010\u0008\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010,R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010.R\u0014\u0010\u000c\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010/\u00a8\u00060"
    }
    d2 = {
        "Landroidx/compose/foundation/r4;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/v4;",
        "",
        "iterations",
        "Landroidx/compose/foundation/p4;",
        "animationMode",
        "delayMillis",
        "initialDelayMillis",
        "Landroidx/compose/foundation/y4;",
        "spacing",
        "Landroidx/compose/ui/unit/i;",
        "velocity",
        "<init>",
        "(IIIILandroidx/compose/foundation/y4;FLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "e",
        "()I",
        "f",
        "g",
        "h",
        "j",
        "()Landroidx/compose/foundation/y4;",
        "k",
        "()F",
        "n",
        "()Landroidx/compose/foundation/v4;",
        "node",
        "",
        "p",
        "(Landroidx/compose/foundation/v4;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "l",
        "(IIIILandroidx/compose/foundation/y4;F)Landroidx/compose/foundation/r4;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "hashCode",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "I",
        "d",
        "Landroidx/compose/foundation/y4;",
        "F",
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


# instance fields
.field private final c:I

.field private final d:I

.field private final e:I

.field private final f:I

.field private final g:Landroidx/compose/foundation/y4;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:F


# direct methods
.method private constructor <init>(IIIILandroidx/compose/foundation/y4;F)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/foundation/r4;->c:I

    .line 4
    iput p2, p0, Landroidx/compose/foundation/r4;->d:I

    .line 5
    iput p3, p0, Landroidx/compose/foundation/r4;->e:I

    .line 6
    iput p4, p0, Landroidx/compose/foundation/r4;->f:I

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 8
    iput p6, p0, Landroidx/compose/foundation/r4;->h:F

    return-void
.end method

.method public synthetic constructor <init>(IIIILandroidx/compose/foundation/y4;FLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/compose/foundation/r4;-><init>(IIIILandroidx/compose/foundation/y4;F)V

    return-void
.end method

.method private final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/r4;->c:I

    .line 3
    return v0
.end method

.method private final f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/r4;->d:I

    .line 3
    return v0
.end method

.method private final g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/r4;->e:I

    .line 3
    return v0
.end method

.method private final h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/r4;->f:I

    .line 3
    return v0
.end method

.method private final j()Landroidx/compose/foundation/y4;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 3
    return-object v0
.end method

.method private final k()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/r4;->h:F

    .line 3
    return v0
.end method

.method public static m(Landroidx/compose/foundation/r4;IIIILandroidx/compose/foundation/y4;FILjava/lang/Object;)Landroidx/compose/foundation/r4;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p8, p7, 0x1

    .line 3
    if-eqz p8, :cond_0

    .line 5
    iget p1, p0, Landroidx/compose/foundation/r4;->c:I

    .line 7
    :cond_0
    and-int/lit8 p8, p7, 0x2

    .line 9
    if-eqz p8, :cond_1

    .line 11
    iget p2, p0, Landroidx/compose/foundation/r4;->d:I

    .line 13
    :cond_1
    and-int/lit8 p8, p7, 0x4

    .line 15
    if-eqz p8, :cond_2

    .line 17
    iget p3, p0, Landroidx/compose/foundation/r4;->e:I

    .line 19
    :cond_2
    and-int/lit8 p8, p7, 0x8

    .line 21
    if-eqz p8, :cond_3

    .line 23
    iget p4, p0, Landroidx/compose/foundation/r4;->f:I

    .line 25
    :cond_3
    and-int/lit8 p8, p7, 0x10

    .line 27
    if-eqz p8, :cond_4

    .line 29
    iget-object p5, p0, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 31
    :cond_4
    and-int/lit8 p7, p7, 0x20

    .line 33
    if-eqz p7, :cond_5

    .line 35
    iget p6, p0, Landroidx/compose/foundation/r4;->h:F

    .line 37
    :cond_5
    move p8, p6

    .line 38
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    move p6, p4

    .line 42
    move p4, p2

    .line 43
    new-instance p2, Landroidx/compose/foundation/r4;

    .line 45
    move-object p7, p5

    .line 46
    move p5, p3

    .line 47
    move p3, p1

    .line 48
    invoke-direct/range {p2 .. p8}, Landroidx/compose/foundation/r4;-><init>(IIIILandroidx/compose/foundation/y4;F)V

    .line 51
    return-object p2
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/r4;->n()Landroidx/compose/foundation/v4;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c(Landroidx/compose/ui/platform/n2;)V
    .locals 3
    .param p1    # Landroidx/compose/ui/platform/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "basicMarquee"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Landroidx/compose/foundation/r4;->c:I

    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object v1

    .line 16
    const-string v2, "iterations"

    .line 18
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 24
    move-result-object v0

    .line 25
    iget v1, p0, Landroidx/compose/foundation/r4;->d:I

    .line 27
    invoke-static {v1}, Landroidx/compose/foundation/p4;->c(I)Landroidx/compose/foundation/p4;

    .line 30
    move-result-object v1

    .line 31
    const-string v2, "animationMode"

    .line 33
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 39
    move-result-object v0

    .line 40
    iget v1, p0, Landroidx/compose/foundation/r4;->e:I

    .line 42
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v1

    .line 46
    const-string v2, "delayMillis"

    .line 48
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 51
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 54
    move-result-object v0

    .line 55
    iget v1, p0, Landroidx/compose/foundation/r4;->f:I

    .line 57
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    move-result-object v1

    .line 61
    const-string v2, "initialDelayMillis"

    .line 63
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 66
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 69
    move-result-object v0

    .line 70
    const-string v1, "spacing"

    .line 72
    iget-object v2, p0, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 74
    invoke-virtual {v0, v1, v2}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 77
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 80
    move-result-object p1

    .line 81
    iget v0, p0, Landroidx/compose/foundation/r4;->h:F

    .line 83
    invoke-static {v0}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 86
    move-result-object v0

    .line 87
    const-string v1, "velocity"

    .line 89
    invoke-virtual {p1, v1, v0}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 92
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/v4;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/r4;->p(Landroidx/compose/foundation/v4;)V

    .line 6
    return-void
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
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
    instance-of v1, p1, Landroidx/compose/foundation/r4;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Landroidx/compose/foundation/r4;

    .line 13
    iget v1, p0, Landroidx/compose/foundation/r4;->c:I

    .line 15
    iget v3, p1, Landroidx/compose/foundation/r4;->c:I

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Landroidx/compose/foundation/r4;->d:I

    .line 22
    iget v3, p1, Landroidx/compose/foundation/r4;->d:I

    .line 24
    if-ne v1, v3, :cond_7

    .line 26
    iget v1, p0, Landroidx/compose/foundation/r4;->e:I

    .line 28
    iget v3, p1, Landroidx/compose/foundation/r4;->e:I

    .line 30
    if-eq v1, v3, :cond_3

    .line 32
    return v2

    .line 33
    :cond_3
    iget v1, p0, Landroidx/compose/foundation/r4;->f:I

    .line 35
    iget v3, p1, Landroidx/compose/foundation/r4;->f:I

    .line 37
    if-eq v1, v3, :cond_4

    .line 39
    return v2

    .line 40
    :cond_4
    iget-object v1, p0, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 42
    iget-object v3, p1, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 44
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    move-result v1

    .line 48
    if-nez v1, :cond_5

    .line 50
    return v2

    .line 51
    :cond_5
    iget v1, p0, Landroidx/compose/foundation/r4;->h:F

    .line 53
    iget p1, p1, Landroidx/compose/foundation/r4;->h:F

    .line 55
    invoke-static {v1, p1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 58
    move-result p1

    .line 59
    if-nez p1, :cond_6

    .line 61
    return v2

    .line 62
    :cond_6
    return v0

    .line 63
    :cond_7
    return v2
.end method

.method public hashCode()I
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/r4;->c:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x1f

    .line 9
    mul-int/2addr v0, v1

    .line 10
    iget v2, p0, Landroidx/compose/foundation/r4;->d:I

    .line 12
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 15
    move-result v0

    .line 16
    iget v2, p0, Landroidx/compose/foundation/r4;->e:I

    .line 18
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 21
    move-result v0

    .line 22
    iget v2, p0, Landroidx/compose/foundation/r4;->f:I

    .line 24
    invoke-static {v2, v0, v1}, Landroidx/compose/animation/core/r1;->a(III)I

    .line 27
    move-result v0

    .line 28
    iget-object v2, p0, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 30
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    .line 33
    move-result v2

    .line 34
    add-int/2addr v2, v0

    .line 35
    mul-int/2addr v2, v1

    .line 36
    iget v0, p0, Landroidx/compose/foundation/r4;->h:F

    .line 38
    invoke-static {v0}, Ljava/lang/Float;->hashCode(F)I

    .line 41
    move-result v0

    .line 42
    add-int/2addr v0, v2

    .line 43
    return v0
.end method

.method public final l(IIIILandroidx/compose/foundation/y4;F)Landroidx/compose/foundation/r4;
    .locals 7
    .param p5    # Landroidx/compose/foundation/y4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/r4;

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    move-object v5, p5

    .line 8
    move v6, p6

    .line 9
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/r4;-><init>(IIIILandroidx/compose/foundation/y4;F)V

    .line 12
    return-object v0
.end method

.method public n()Landroidx/compose/foundation/v4;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/v4;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/r4;->c:I

    .line 5
    iget v2, p0, Landroidx/compose/foundation/r4;->d:I

    .line 7
    iget v3, p0, Landroidx/compose/foundation/r4;->e:I

    .line 9
    iget v4, p0, Landroidx/compose/foundation/r4;->f:I

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 13
    iget v6, p0, Landroidx/compose/foundation/r4;->h:F

    .line 15
    const/4 v7, 0x0

    .line 16
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/v4;-><init>(IIIILandroidx/compose/foundation/y4;FLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    return-object v0
.end method

.method public p(Landroidx/compose/foundation/v4;)V
    .locals 7
    .param p1    # Landroidx/compose/foundation/v4;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v1, p0, Landroidx/compose/foundation/r4;->c:I

    .line 3
    iget v2, p0, Landroidx/compose/foundation/r4;->d:I

    .line 5
    iget v3, p0, Landroidx/compose/foundation/r4;->e:I

    .line 7
    iget v4, p0, Landroidx/compose/foundation/r4;->f:I

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 11
    iget v6, p0, Landroidx/compose/foundation/r4;->h:F

    .line 13
    move-object v0, p1

    .line 14
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/foundation/v4;->Jc(IIIILandroidx/compose/foundation/y4;F)V

    .line 17
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "MarqueeModifierElement(iterations="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Landroidx/compose/foundation/r4;->c:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", animationMode="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget v1, p0, Landroidx/compose/foundation/r4;->d:I

    .line 20
    invoke-static {v1}, Landroidx/compose/foundation/p4;->h(I)Ljava/lang/String;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    const-string v1, ", delayMillis="

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    iget v1, p0, Landroidx/compose/foundation/r4;->e:I

    .line 34
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 37
    const-string v1, ", initialDelayMillis="

    .line 39
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 42
    iget v1, p0, Landroidx/compose/foundation/r4;->f:I

    .line 44
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 47
    const-string v1, ", spacing="

    .line 49
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    iget-object v1, p0, Landroidx/compose/foundation/r4;->g:Landroidx/compose/foundation/y4;

    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 57
    const-string v1, ", velocity="

    .line 59
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    iget v1, p0, Landroidx/compose/foundation/r4;->h:F

    .line 64
    invoke-static {v1}, Landroidx/compose/ui/unit/i;->s(F)Ljava/lang/String;

    .line 67
    move-result-object v1

    .line 68
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 71
    const/16 v1, 0x29

    .line 73
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 76
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 79
    move-result-object v0

    .line 80
    return-object v0
.end method
