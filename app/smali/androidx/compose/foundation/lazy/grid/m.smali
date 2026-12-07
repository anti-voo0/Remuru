.class public final synthetic Landroidx/compose/foundation/lazy/grid/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/grid/b;

.field public final synthetic b:Landroidx/compose/foundation/layout/t$n;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/m;->a:Landroidx/compose/foundation/lazy/grid/b;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/m;->b:Landroidx/compose/foundation/layout/t$n;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/m;->a:Landroidx/compose/foundation/lazy/grid/b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/m;->b:Landroidx/compose/foundation/layout/t$n;

    .line 5
    check-cast p1, Landroidx/compose/ui/unit/e;

    .line 7
    check-cast p2, Landroidx/compose/ui/unit/c;

    .line 9
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/foundation/lazy/grid/p;->e(Landroidx/compose/foundation/lazy/grid/b;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/grid/l1;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
