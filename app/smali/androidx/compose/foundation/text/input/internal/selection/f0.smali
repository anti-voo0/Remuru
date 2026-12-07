.class public final synthetic Landroidx/compose/foundation/text/input/internal/selection/f0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:Landroidx/compose/foundation/contextmenu/u;

.field public final synthetic c:Lkotlin/jvm/functions/Function2;

.field public final synthetic d:Landroidx/compose/foundation/text/input/internal/selection/a0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/contextmenu/u;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/internal/selection/a0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/f0;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/f0;->b:Landroidx/compose/foundation/contextmenu/u;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/selection/f0;->c:Lkotlin/jvm/functions/Function2;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/selection/f0;->d:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/f0;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/f0;->b:Landroidx/compose/foundation/contextmenu/u;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/f0;->c:Lkotlin/jvm/functions/Function2;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/selection/f0;->d:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 9
    check-cast p1, Landroidx/compose/foundation/contextmenu/s;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/text/input/internal/selection/g0;->b(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/contextmenu/u;Lkotlin/jvm/functions/Function2;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/contextmenu/s;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
