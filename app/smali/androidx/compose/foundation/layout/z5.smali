.class final Landroidx/compose/foundation/layout/z5;
.super Landroidx/compose/ui/node/g1;
.source "Grid.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/ui/node/g1<",
        "Landroidx/compose/foundation/layout/a6;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000e\u0008\u0002\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u000f*\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001c\u001a\u0004\u0008\u001f\u0010\u001bR\u0017\u0010\u0006\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u001c\u001a\u0004\u0008 \u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\u001c\u001a\u0004\u0008\"\u0010\u001bR\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010#\u001a\u0004\u0008!\u0010$\u00a8\u0006%"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/z5;",
        "Landroidx/compose/ui/node/g1;",
        "Landroidx/compose/foundation/layout/a6;",
        "",
        "row",
        "column",
        "rowSpan",
        "columnSpan",
        "Landroidx/compose/ui/e;",
        "alignment",
        "<init>",
        "(IIIILandroidx/compose/ui/e;)V",
        "e",
        "()Landroidx/compose/foundation/layout/a6;",
        "node",
        "",
        "l",
        "(Landroidx/compose/foundation/layout/a6;)V",
        "Landroidx/compose/ui/platform/n2;",
        "c",
        "(Landroidx/compose/ui/platform/n2;)V",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "I",
        "j",
        "d",
        "g",
        "k",
        "f",
        "h",
        "Landroidx/compose/ui/e;",
        "()Landroidx/compose/ui/e;",
        "foundation-layout"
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

.field private final g:Landroidx/compose/ui/e;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(IIIILandroidx/compose/ui/e;)V
    .locals 0
    .param p5    # Landroidx/compose/ui/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/g1;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/layout/z5;->c:I

    .line 6
    iput p2, p0, Landroidx/compose/foundation/layout/z5;->d:I

    .line 8
    iput p3, p0, Landroidx/compose/foundation/layout/z5;->e:I

    .line 10
    iput p4, p0, Landroidx/compose/foundation/layout/z5;->f:I

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/layout/z5;->g:Landroidx/compose/ui/e;

    .line 14
    return-void
.end method


# virtual methods
.method public bridge synthetic a()Landroidx/compose/ui/g0$d;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/layout/z5;->e()Landroidx/compose/foundation/layout/a6;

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
    const-string v0, "gridItem"

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/ui/platform/n2;->d(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 9
    move-result-object v0

    .line 10
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->c:I

    .line 12
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 15
    move-result-object v1

    .line 16
    const-string v2, "row"

    .line 18
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 24
    move-result-object v0

    .line 25
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->d:I

    .line 27
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 30
    move-result-object v1

    .line 31
    const-string v2, "column"

    .line 33
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 39
    move-result-object v0

    .line 40
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->e:I

    .line 42
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 45
    move-result-object v1

    .line 46
    const-string v2, "rowSpan"

    .line 48
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 51
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 54
    move-result-object v0

    .line 55
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->f:I

    .line 57
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 60
    move-result-object v1

    .line 61
    const-string v2, "columnSpan"

    .line 63
    invoke-virtual {v0, v2, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 66
    invoke-virtual {p1}, Landroidx/compose/ui/platform/n2;->b()Landroidx/compose/ui/platform/g5;

    .line 69
    move-result-object p1

    .line 70
    const-string v0, "alignment"

    .line 72
    iget-object v1, p0, Landroidx/compose/foundation/layout/z5;->g:Landroidx/compose/ui/e;

    .line 74
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/platform/g5;->c(Ljava/lang/String;Ljava/lang/Object;)V

    .line 77
    return-void
.end method

.method public bridge synthetic d(Landroidx/compose/ui/g0$d;)V
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/layout/a6;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/layout/z5;->l(Landroidx/compose/foundation/layout/a6;)V

    .line 6
    return-void
.end method

.method public e()Landroidx/compose/foundation/layout/a6;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/layout/a6;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->c:I

    .line 5
    iget v2, p0, Landroidx/compose/foundation/layout/z5;->d:I

    .line 7
    iget v3, p0, Landroidx/compose/foundation/layout/z5;->e:I

    .line 9
    iget v4, p0, Landroidx/compose/foundation/layout/z5;->f:I

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/layout/z5;->g:Landroidx/compose/ui/e;

    .line 13
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/layout/a6;-><init>(IIIILandroidx/compose/ui/e;)V

    .line 16
    return-object v0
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
    instance-of v1, p1, Landroidx/compose/foundation/layout/z5;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->c:I

    .line 13
    check-cast p1, Landroidx/compose/foundation/layout/z5;

    .line 15
    iget v3, p1, Landroidx/compose/foundation/layout/z5;->c:I

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->d:I

    .line 22
    iget v3, p1, Landroidx/compose/foundation/layout/z5;->d:I

    .line 24
    if-eq v1, v3, :cond_3

    .line 26
    return v2

    .line 27
    :cond_3
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->e:I

    .line 29
    iget v3, p1, Landroidx/compose/foundation/layout/z5;->e:I

    .line 31
    if-eq v1, v3, :cond_4

    .line 33
    return v2

    .line 34
    :cond_4
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->f:I

    .line 36
    iget v3, p1, Landroidx/compose/foundation/layout/z5;->f:I

    .line 38
    if-eq v1, v3, :cond_5

    .line 40
    return v2

    .line 41
    :cond_5
    iget-object v1, p0, Landroidx/compose/foundation/layout/z5;->g:Landroidx/compose/ui/e;

    .line 43
    iget-object p1, p1, Landroidx/compose/foundation/layout/z5;->g:Landroidx/compose/ui/e;

    .line 45
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    move-result p1

    .line 49
    if-nez p1, :cond_6

    .line 51
    return v2

    .line 52
    :cond_6
    return v0
.end method

.method public final f()Landroidx/compose/ui/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/z5;->g:Landroidx/compose/ui/e;

    .line 3
    return-object v0
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/z5;->d:I

    .line 3
    return v0
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/z5;->f:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/z5;->c:I

    .line 3
    mul-int/lit8 v0, v0, 0x1f

    .line 5
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->d:I

    .line 7
    add-int/2addr v0, v1

    .line 8
    mul-int/lit8 v0, v0, 0x1f

    .line 10
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->e:I

    .line 12
    add-int/2addr v0, v1

    .line 13
    mul-int/lit8 v0, v0, 0x1f

    .line 15
    iget v1, p0, Landroidx/compose/foundation/layout/z5;->f:I

    .line 17
    add-int/2addr v0, v1

    .line 18
    mul-int/lit8 v0, v0, 0x1f

    .line 20
    iget-object v1, p0, Landroidx/compose/foundation/layout/z5;->g:Landroidx/compose/ui/e;

    .line 22
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 25
    move-result v1

    .line 26
    add-int/2addr v1, v0

    .line 27
    return v1
.end method

.method public final j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/z5;->c:I

    .line 3
    return v0
.end method

.method public final k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/z5;->e:I

    .line 3
    return v0
.end method

.method public l(Landroidx/compose/foundation/layout/a6;)V
    .locals 1
    .param p1    # Landroidx/compose/foundation/layout/a6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/layout/z5;->c:I

    .line 3
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/layout/a6;->pc(I)V

    .line 6
    iget v0, p0, Landroidx/compose/foundation/layout/z5;->d:I

    .line 8
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/layout/a6;->nc(I)V

    .line 11
    iget v0, p0, Landroidx/compose/foundation/layout/z5;->e:I

    .line 13
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/layout/a6;->qc(I)V

    .line 16
    iget v0, p0, Landroidx/compose/foundation/layout/z5;->f:I

    .line 18
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/layout/a6;->oc(I)V

    .line 21
    iget-object v0, p0, Landroidx/compose/foundation/layout/z5;->g:Landroidx/compose/ui/e;

    .line 23
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/layout/a6;->mc(Landroidx/compose/ui/e;)V

    .line 26
    return-void
.end method
