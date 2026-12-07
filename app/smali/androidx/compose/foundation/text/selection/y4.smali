.class public final synthetic Landroidx/compose/foundation/text/selection/y4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:Landroidx/compose/foundation/text/selection/s4;

.field public final synthetic c:Landroidx/compose/foundation/contextmenu/u;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/contextmenu/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/y4;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/y4;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/y4;->c:Landroidx/compose/foundation/contextmenu/u;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/y4;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/y4;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/y4;->c:Landroidx/compose/foundation/contextmenu/u;

    .line 7
    check-cast p1, Landroidx/compose/foundation/contextmenu/s;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/selection/f5;->g(Landroidx/compose/runtime/d9;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/foundation/contextmenu/s;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
