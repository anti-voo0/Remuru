.class final synthetic Landroidx/compose/foundation/relocation/g;
.super Ljava/lang/Object;
.source "BringIntoViewResponder.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a#\u0010\t\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/relocation/i;",
        "responder",
        "b",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/relocation/i;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/layout/j0;",
        "sourceCoordinates",
        "Lo0/j;",
        "rect",
        "c",
        "(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;Lo0/j;)Lo0/j;",
        "foundation"
    }
    k = 0x5
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
    xs = "androidx/compose/foundation/relocation/BringIntoViewRequesterKt"
.end annotation


# direct methods
.method public static final synthetic a(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;Lo0/j;)Lo0/j;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/relocation/g;->c(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;Lo0/j;)Lo0/j;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/relocation/i;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/relocation/i;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/Deprecated;
        message = "Use BringIntoViewModifierNode instead"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/relocation/j;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/relocation/j;-><init>(Landroidx/compose/foundation/relocation/i;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method private static final c(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;Lo0/j;)Lo0/j;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p0, p1, v0}, Landroidx/compose/ui/layout/j0;->c0(Landroidx/compose/ui/layout/j0;Z)Lo0/j;

    .line 5
    move-result-object p0

    .line 6
    invoke-virtual {p0}, Lo0/j;->E()J

    .line 9
    move-result-wide p0

    .line 10
    invoke-virtual {p2, p0, p1}, Lo0/j;->T(J)Lo0/j;

    .line 13
    move-result-object p0

    .line 14
    return-object p0
.end method
