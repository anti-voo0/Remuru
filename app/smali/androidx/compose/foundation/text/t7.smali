.class public final synthetic Landroidx/compose/foundation/text/t7;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/text/s5;

.field public final synthetic b:Landroidx/compose/ui/focus/k0;

.field public final synthetic c:Z

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/foundation/text/selection/s4;

.field public final synthetic f:Landroidx/compose/ui/text/input/m0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZZLandroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/m0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/t7;->a:Landroidx/compose/foundation/text/s5;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/t7;->b:Landroidx/compose/ui/focus/k0;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/text/t7;->c:Z

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/text/t7;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/text/t7;->e:Landroidx/compose/foundation/text/selection/s4;

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/text/t7;->f:Landroidx/compose/ui/text/input/m0;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/t7;->a:Landroidx/compose/foundation/text/s5;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/t7;->b:Landroidx/compose/ui/focus/k0;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/foundation/text/t7;->c:Z

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/text/t7;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/t7;->e:Landroidx/compose/foundation/text/selection/s4;

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/text/t7;->f:Landroidx/compose/ui/text/input/m0;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Lo0/g;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/u7;->a(Landroidx/compose/foundation/text/s5;Landroidx/compose/ui/focus/k0;ZZLandroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/m0;Lo0/g;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
