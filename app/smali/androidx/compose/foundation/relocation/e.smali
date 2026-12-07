.class public final Landroidx/compose/foundation/relocation/e;
.super Ljava/lang/Object;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "androidx/compose/foundation/relocation/f",
        "androidx/compose/foundation/relocation/g"
    }
    d2 = {}
    k = 0x4
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a()Landroidx/compose/foundation/relocation/a;
    .locals 1
    .annotation build Ld0/d;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/relocation/d;

    .line 3
    invoke-direct {v0}, Landroidx/compose/foundation/relocation/d;-><init>()V

    .line 6
    return-object v0
.end method

.method public static final b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/relocation/a;)Landroidx/compose/ui/g0;
    .locals 0
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/relocation/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/relocation/f;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/relocation/a;)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/g0;Landroidx/compose/foundation/relocation/i;)Landroidx/compose/ui/g0;
    .locals 0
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
    invoke-static {p0, p1}, Landroidx/compose/foundation/relocation/g;->b(Landroidx/compose/ui/g0;Landroidx/compose/foundation/relocation/i;)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
