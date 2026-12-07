.class public final Landroidx/compose/foundation/lazy/grid/y1$b;
.super Ljava/lang/Object;
.source "LazyGridState.kt"

# interfaces
.implements Landroidx/compose/foundation/z5;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/grid/y1;-><init>(IILandroidx/compose/foundation/lazy/grid/e1;)V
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
        "androidx/compose/foundation/lazy/grid/y1$b",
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
.field final synthetic a:Landroidx/compose/foundation/lazy/grid/y1;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/grid/y1;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/y1$b;->a:Landroidx/compose/foundation/lazy/grid/y1;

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
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1$b;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-static {v0}, Landroidx/compose/foundation/lazy/grid/y1;->u(Landroidx/compose/foundation/lazy/grid/y1;)I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1$b;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/compose/foundation/lazy/grid/p0;->c(Landroidx/compose/foundation/lazy/grid/o0;)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public d()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/y1$b;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/lazy/grid/y1;->P()Landroidx/compose/foundation/lazy/grid/o0;

    .line 6
    move-result-object v0

    .line 7
    invoke-static {v0}, Landroidx/compose/foundation/lazy/grid/p0;->a(Landroidx/compose/foundation/lazy/grid/o0;)I

    .line 10
    move-result v0

    .line 11
    return v0
.end method
