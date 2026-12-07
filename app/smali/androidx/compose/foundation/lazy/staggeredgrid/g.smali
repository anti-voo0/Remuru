.class public final synthetic Landroidx/compose/foundation/lazy/staggeredgrid/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/g8;

.field public final synthetic b:Landroidx/compose/foundation/lazy/staggeredgrid/e1;

.field public final synthetic c:Landroidx/compose/foundation/layout/t$n;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g;->a:Landroidx/compose/foundation/layout/g8;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g;->b:Landroidx/compose/foundation/lazy/staggeredgrid/e1;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g;->c:Landroidx/compose/foundation/layout/t$n;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g;->a:Landroidx/compose/foundation/layout/g8;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g;->b:Landroidx/compose/foundation/lazy/staggeredgrid/e1;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g;->c:Landroidx/compose/foundation/layout/t$n;

    .line 7
    check-cast p1, Landroidx/compose/ui/unit/e;

    .line 9
    check-cast p2, Landroidx/compose/ui/unit/c;

    .line 11
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/k;->e(Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/lazy/staggeredgrid/e1;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/unit/c;)Landroidx/compose/foundation/lazy/staggeredgrid/v0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
