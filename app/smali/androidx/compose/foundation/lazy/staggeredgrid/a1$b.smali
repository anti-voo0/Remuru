.class public final Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;
.super Ljava/lang/Object;
.source "LazyStaggeredGridState.kt"

# interfaces
.implements Landroidx/compose/foundation/z5;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/staggeredgrid/a1;-><init>([I[ILandroidx/compose/foundation/lazy/layout/h3;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0008*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\u0004\u00a8\u0006\n"
    }
    d2 = {
        "androidx/compose/foundation/lazy/staggeredgrid/a1$b",
        "Landroidx/compose/foundation/z5;",
        "",
        "b",
        "()I",
        "scrollOffset",
        "d",
        "contentSize",
        "c",
        "viewportSize",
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
.field final synthetic a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public b()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->t(Landroidx/compose/foundation/lazy/staggeredgrid/a1;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/m0;->f(Landroidx/compose/foundation/lazy/staggeredgrid/c0;)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public d()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->P()Landroidx/compose/foundation/lazy/staggeredgrid/c0;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/a1$b;->a:Landroidx/compose/foundation/lazy/staggeredgrid/a1;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/foundation/lazy/staggeredgrid/a1;->N()I

    .line 12
    move-result v1

    .line 13
    invoke-static {v0, v1}, Landroidx/compose/foundation/lazy/staggeredgrid/m0;->b(Landroidx/compose/foundation/lazy/staggeredgrid/c0;I)I

    .line 16
    move-result v0

    .line 17
    return v0
.end method
