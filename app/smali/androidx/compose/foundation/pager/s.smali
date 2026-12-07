.class public final Landroidx/compose/foundation/pager/s;
.super Ljava/lang/Object;
.source "PagerBeyondBoundsModifier.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/z;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\n\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\tR\u0014\u0010\u0011\u001a\u00020\u000f8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000c\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\tR\u0014\u0010\u0015\u001a\u00020\u00048VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\t\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/foundation/pager/s;",
        "Landroidx/compose/foundation/lazy/layout/z;",
        "Landroidx/compose/foundation/pager/o1;",
        "state",
        "",
        "beyondViewportPageCount",
        "<init>",
        "(Landroidx/compose/foundation/pager/o1;I)V",
        "c",
        "()I",
        "a",
        "Landroidx/compose/foundation/pager/o1;",
        "b",
        "I",
        "itemCount",
        "",
        "()Z",
        "hasVisibleItems",
        "d",
        "firstPlacedIndex",
        "e",
        "lastPlacedIndex",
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


# static fields
.field public static final c:I


# instance fields
.field private final a:Landroidx/compose/foundation/pager/o1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/pager/o1;I)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/pager/o1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/pager/s;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Ljava/util/Collection;

    .line 13
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 16
    move-result v0

    .line 17
    xor-int/lit8 v0, v0, 0x1

    .line 19
    return v0
.end method

.method public c()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_0

    .line 17
    const/4 v0, 0x0

    .line 18
    return v0

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Landroidx/compose/foundation/pager/m0;->b(Landroidx/compose/foundation/pager/l0;)I

    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 31
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 34
    move-result-object v1

    .line 35
    invoke-interface {v1}, Landroidx/compose/foundation/pager/l0;->U()I

    .line 38
    move-result v1

    .line 39
    iget-object v2, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 41
    invoke-virtual {v2}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 44
    move-result-object v2

    .line 45
    invoke-interface {v2}, Landroidx/compose/foundation/pager/l0;->Y()I

    .line 48
    move-result v2

    .line 49
    add-int/2addr v2, v1

    .line 50
    const/4 v1, 0x1

    .line 51
    if-nez v2, :cond_1

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    div-int/2addr v0, v2

    .line 55
    if-ge v0, v1, :cond_2

    .line 57
    :goto_0
    return v1

    .line 58
    :cond_2
    return v0
.end method

.method public d()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->O()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/foundation/pager/s;->b:I

    .line 9
    sub-int/2addr v0, v1

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    .line 14
    move-result v0

    .line 15
    return v0
.end method

.method public e()I
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/pager/o1;->d0()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x1

    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/pager/s;->a:Landroidx/compose/foundation/pager/o1;

    .line 11
    invoke-virtual {v1}, Landroidx/compose/foundation/pager/o1;->U()Landroidx/compose/foundation/pager/l0;

    .line 14
    move-result-object v1

    .line 15
    invoke-interface {v1}, Landroidx/compose/foundation/pager/l0;->X()Ljava/util/List;

    .line 18
    move-result-object v1

    .line 19
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 22
    move-result-object v1

    .line 23
    check-cast v1, Landroidx/compose/foundation/pager/p;

    .line 25
    invoke-interface {v1}, Landroidx/compose/foundation/pager/p;->getIndex()I

    .line 28
    move-result v1

    .line 29
    iget v2, p0, Landroidx/compose/foundation/pager/s;->b:I

    .line 31
    add-int/2addr v1, v2

    .line 32
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 35
    move-result v0

    .line 36
    return v0
.end method
