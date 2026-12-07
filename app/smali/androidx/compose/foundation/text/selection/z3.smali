.class public final synthetic Landroidx/compose/foundation/text/selection/z3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/j0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/j0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/z3;->a:Landroidx/compose/ui/layout/j0;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/z3;->a:Landroidx/compose/ui/layout/j0;

    .line 3
    check-cast p1, Landroidx/compose/foundation/text/selection/t0;

    .line 5
    check-cast p2, Landroidx/compose/foundation/text/selection/t0;

    .line 7
    invoke-static {v0, p1, p2}, Landroidx/compose/foundation/text/selection/b4;->k(Landroidx/compose/ui/layout/j0;Landroidx/compose/foundation/text/selection/t0;Landroidx/compose/foundation/text/selection/t0;)I

    .line 10
    move-result p1

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
