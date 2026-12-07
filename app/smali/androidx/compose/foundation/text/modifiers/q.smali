.class public final Landroidx/compose/foundation/text/modifiers/q;
.super Ljava/lang/Object;
.source "SelectionController.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a+\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\u0000\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/w3;",
        "",
        "selectableId",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/layout/j0;",
        "layoutCoordinates",
        "Landroidx/compose/ui/g0;",
        "a",
        "(Landroidx/compose/foundation/text/selection/w3;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;",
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
.method public static final a(Landroidx/compose/foundation/text/selection/w3;JLkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;
    .locals 2
    .param p0    # Landroidx/compose/foundation/text/selection/w3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/w3;",
            "J",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;)",
            "Landroidx/compose/ui/g0;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/modifiers/q$b;

    .line 3
    invoke-direct {v0, p3, p0, p1, p2}, Landroidx/compose/foundation/text/modifiers/q$b;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/text/selection/w3;J)V

    .line 6
    new-instance v1, Landroidx/compose/foundation/text/modifiers/q$c;

    .line 8
    invoke-direct {v1, p3, p0, p1, p2}, Landroidx/compose/foundation/text/modifiers/q$c;-><init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/text/selection/w3;J)V

    .line 11
    sget-object p0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 13
    new-instance p1, Landroidx/compose/foundation/text/modifiers/q$a;

    .line 15
    invoke-direct {p1, v1, v0}, Landroidx/compose/foundation/text/modifiers/q$a;-><init>(Landroidx/compose/foundation/text/modifiers/q$c;Landroidx/compose/foundation/text/modifiers/q$b;)V

    .line 18
    invoke-static {p0, v1, v0, p1}, Landroidx/compose/ui/input/pointer/a1;->f(Landroidx/compose/ui/g0;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/ui/input/pointer/PointerInputEventHandler;)Landroidx/compose/ui/g0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
