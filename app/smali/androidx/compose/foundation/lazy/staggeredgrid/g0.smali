.class public final synthetic Landroidx/compose/foundation/lazy/staggeredgrid/g0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/staggeredgrid/d0;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Z

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/foundation/lazy/layout/g1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/staggeredgrid/d0;Ljava/util/List;ZJLandroidx/compose/foundation/lazy/layout/g1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->a:Landroidx/compose/foundation/lazy/staggeredgrid/d0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->b:Ljava/util/List;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->c:Z

    .line 10
    iput-wide p4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->d:J

    .line 12
    iput-object p6, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->e:Landroidx/compose/foundation/lazy/layout/g1;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->a:Landroidx/compose/foundation/lazy/staggeredgrid/d0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->b:Ljava/util/List;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->c:Z

    .line 7
    iget-wide v3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->d:J

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/lazy/staggeredgrid/g0;->e:Landroidx/compose/foundation/lazy/layout/g1;

    .line 11
    move-object v6, p1

    .line 12
    check-cast v6, Landroidx/compose/ui/layout/t2$a;

    .line 14
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/lazy/staggeredgrid/h0;->b(Landroidx/compose/foundation/lazy/staggeredgrid/d0;Ljava/util/List;ZJLandroidx/compose/foundation/lazy/layout/g1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
