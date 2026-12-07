.class public final Landroidx/compose/foundation/lazy/grid/y;
.super Ljava/lang/Object;
.source "LazyGridItemInfo.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroidx/compose/foundation/lazy/grid/x;",
        "Landroidx/compose/foundation/gestures/u3;",
        "orientation",
        "",
        "a",
        "(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/compose/foundation/lazy/grid/x;Landroidx/compose/foundation/gestures/u3;)I
    .locals 1
    .param p0    # Landroidx/compose/foundation/lazy/grid/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/u3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/u3;->Vertical:Landroidx/compose/foundation/gestures/u3;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/x;->l()I

    .line 8
    move-result p0

    .line 9
    return p0

    .line 10
    :cond_0
    invoke-interface {p0}, Landroidx/compose/foundation/lazy/grid/x;->i()I

    .line 13
    move-result p0

    .line 14
    return p0
.end method
