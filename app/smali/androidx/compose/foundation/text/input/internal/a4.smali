.class public final Landroidx/compose/foundation/text/input/internal/a4;
.super Ljava/lang/Object;
.source "LegacyAdaptingPlatformTextInputModifierNode.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a+\u0010\u0007\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/text/input/internal/d4;",
        "serviceAdapter",
        "Landroidx/compose/foundation/text/s5;",
        "legacyTextFieldState",
        "Landroidx/compose/foundation/text/selection/s4;",
        "textFieldSelectionManager",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/input/internal/d4;Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/g0;",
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
.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/foundation/text/input/internal/d4;Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/text/input/internal/d4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/s5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/selection/s4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/input/internal/y3;

    .line 3
    invoke-direct {v0, p1, p2, p3}, Landroidx/compose/foundation/text/input/internal/y3;-><init>(Landroidx/compose/foundation/text/input/internal/d4;Landroidx/compose/foundation/text/s5;Landroidx/compose/foundation/text/selection/s4;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method
