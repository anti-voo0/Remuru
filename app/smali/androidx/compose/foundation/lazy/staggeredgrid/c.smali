.class public final Landroidx/compose/foundation/lazy/staggeredgrid/c;
.super Ljava/lang/Object;
.source "LazyStaggeredGridBeyondBoundsModifier.kt"

# interfaces
.implements Landroidx/compose/foundation/lazy/layout/z;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\n\u001a\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\r\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\u0008R\u0014\u0010\u0011\u001a\u00020\u000e8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0008R\u0014\u0010\u0015\u001a\u00020\u00068VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0008\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/staggeredgrid/c;",
        "Landroidx/compose/foundation/lazy/layout/z;",
        "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
        "state",
        "<init>",
        "(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)V",
        "",
        "c",
        "()I",
        "a",
        "Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
        "f",
        "()Landroidx/compose/foundation/lazy/staggeredgrid/a1;",
        "itemCount",
        "",
        "b",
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
.field public static final b:I


# instance fields
.field private final a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/lazy/staggeredgrid/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/c;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 6
    return-void
.end method


# virtual methods
.method public a()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/c;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->d()I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/c;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->i()Ljava/util/List;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/c;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->i()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 17
    const/4 v0, 0x0

    .line 18
    return v0

    .line 19
    :cond_0
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/c;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 21
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 24
    move-result-object v0

    .line 25
    invoke-static {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/m0;->f(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)I

    .line 28
    move-result v0

    .line 29
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/c;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 31
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 34
    move-result-object v1

    .line 35
    invoke-static {v1}, Landroidx/compose/foundation/lazy/staggeredgrid/m0;->g(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)I

    .line 38
    move-result v1

    .line 39
    const/4 v2, 0x1

    .line 40
    if-nez v1, :cond_1

    .line 42
    goto :goto_0

    .line 43
    :cond_1
    div-int/2addr v0, v1

    .line 44
    if-ge v0, v2, :cond_2

    .line 46
    :goto_0
    return v2

    .line 47
    :cond_2
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/c;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->I()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public e()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/c;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/c0;->i()Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Landroidx/compose/foundation/lazy/staggeredgrid/p;

    .line 17
    invoke-interface {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/p;->getIndex()I

    .line 20
    move-result v0

    .line 21
    return v0
.end method

.method public final f()Landroidx/compose/foundation/lazy/staggeredgrid/a1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/c;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    return-object v0
.end method
