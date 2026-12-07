.class public final synthetic Landroidx/compose/foundation/text/selection/f3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/e3;

.field public final synthetic b:Landroidx/compose/foundation/contextmenu/u;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/contextmenu/u;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/f3;->a:Landroidx/compose/foundation/text/selection/e3;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/f3;->b:Landroidx/compose/foundation/contextmenu/u;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/f3;->a:Landroidx/compose/foundation/text/selection/e3;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/f3;->b:Landroidx/compose/foundation/contextmenu/u;

    .line 5
    check-cast p1, Landroidx/compose/foundation/contextmenu/s;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/text/selection/i3;->b(Landroidx/compose/foundation/text/selection/e3;Landroidx/compose/foundation/contextmenu/u;Landroidx/compose/foundation/contextmenu/s;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
