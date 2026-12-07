.class public final synthetic Landroidx/compose/foundation/text/selection/c3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/e3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/e3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/c3;->a:Landroidx/compose/foundation/text/selection/e3;

    .line 6
    return-void
.end method


# virtual methods
.method public final H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/c3;->a:Landroidx/compose/foundation/text/selection/e3;

    .line 3
    check-cast p1, Ljava/lang/Boolean;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    move-result p1

    .line 9
    check-cast p2, Landroidx/compose/ui/layout/j0;

    .line 11
    check-cast p3, Lo0/g;

    .line 13
    check-cast p4, Landroidx/compose/foundation/text/selection/c1;

    .line 15
    invoke-static {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/selection/e3;->c(Landroidx/compose/foundation/text/selection/e3;ZLandroidx/compose/ui/layout/j0;Lo0/g;Landroidx/compose/foundation/text/selection/c1;)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
