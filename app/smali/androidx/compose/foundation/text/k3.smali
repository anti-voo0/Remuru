.class public final synthetic Landroidx/compose/foundation/text/k3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/s5;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/ui/platform/s5;

.field public final synthetic d:Landroidx/compose/foundation/text/selection/s4;

.field public final synthetic e:Landroidx/compose/ui/text/input/y0;

.field public final synthetic f:Landroidx/compose/ui/text/input/m0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/s5;ZLandroidx/compose/ui/platform/s5;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/k3;->a:Landroidx/compose/foundation/text/s5;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/text/k3;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/k3;->c:Landroidx/compose/ui/platform/s5;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/k3;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/k3;->e:Landroidx/compose/ui/text/input/y0;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/k3;->f:Landroidx/compose/ui/text/input/m0;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/k3;->a:Landroidx/compose/foundation/text/s5;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/text/k3;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/k3;->c:Landroidx/compose/ui/platform/s5;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/k3;->d:Landroidx/compose/foundation/text/selection/s4;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/k3;->e:Landroidx/compose/ui/text/input/y0;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/text/k3;->f:Landroidx/compose/ui/text/input/m0;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/layout/j0;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/f4;->g(Landroidx/compose/foundation/text/s5;ZLandroidx/compose/ui/platform/s5;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/y0;Landroidx/compose/ui/text/input/m0;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
