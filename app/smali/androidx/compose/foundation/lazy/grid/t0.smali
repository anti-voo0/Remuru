.class public final synthetic Landroidx/compose/foundation/lazy/grid/t0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/e5;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/t0;->a:Landroidx/compose/runtime/e5;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/t0;->b:Ljava/util/List;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/grid/t0;->c:Ljava/util/List;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/foundation/lazy/grid/t0;->d:Z

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/t0;->a:Landroidx/compose/runtime/e5;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/t0;->b:Ljava/util/List;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/grid/t0;->c:Ljava/util/List;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/foundation/lazy/grid/t0;->d:Z

    .line 9
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/lazy/grid/u0;->a(Landroidx/compose/runtime/e5;Ljava/util/List;Ljava/util/List;ZLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
