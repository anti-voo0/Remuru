.class public final synthetic Landroidx/compose/foundation/lazy/staggeredgrid/e0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Z

.field public final synthetic c:J

.field public final synthetic d:Landroidx/compose/foundation/lazy/layout/g1;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;ZJLandroidx/compose/foundation/lazy/layout/g1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/e0;->a:Ljava/util/List;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/e0;->b:Z

    .line 8
    iput-wide p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/e0;->c:J

    .line 10
    iput-object p5, p0, Landroidx/compose/foundation/lazy/staggeredgrid/e0;->d:Landroidx/compose/foundation/lazy/layout/g1;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/e0;->a:Ljava/util/List;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/e0;->b:Z

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/e0;->c:J

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/e0;->d:Landroidx/compose/foundation/lazy/layout/g1;

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, Landroidx/compose/ui/layout/t2$a;

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/staggeredgrid/h0;->a(Ljava/util/List;ZJLandroidx/compose/foundation/lazy/layout/g1;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
