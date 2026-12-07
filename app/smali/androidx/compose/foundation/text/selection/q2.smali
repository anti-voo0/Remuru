.class public final synthetic Landroidx/compose/foundation/text/selection/q2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function6;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/selection/e3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/selection/e3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/q2;->a:Landroidx/compose/foundation/text/selection/e3;

    .line 6
    return-void
.end method


# virtual methods
.method public final K(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/q2;->a:Landroidx/compose/foundation/text/selection/e3;

    .line 3
    check-cast p1, Ljava/lang/Boolean;

    .line 5
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 8
    move-result v1

    .line 9
    move-object v2, p2

    .line 10
    check-cast v2, Landroidx/compose/ui/layout/j0;

    .line 12
    move-object v3, p3

    .line 13
    check-cast v3, Lo0/g;

    .line 15
    move-object v4, p4

    .line 16
    check-cast v4, Lo0/g;

    .line 18
    check-cast p5, Ljava/lang/Boolean;

    .line 20
    invoke-virtual {p5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 23
    move-result v5

    .line 24
    move-object v6, p6

    .line 25
    check-cast v6, Landroidx/compose/foundation/text/selection/c1;

    .line 27
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/selection/e3;->j(Landroidx/compose/foundation/text/selection/e3;ZLandroidx/compose/ui/layout/j0;Lo0/g;Lo0/g;ZLandroidx/compose/foundation/text/selection/c1;)Z

    .line 30
    move-result p1

    .line 31
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method
