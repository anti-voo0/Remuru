.class public final synthetic Landroidx/compose/foundation/lazy/grid/z1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:Lkotlin/jvm/internal/Ref$IntRef;

.field public final synthetic c:Ljava/util/List;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;

.field public final synthetic e:I

.field public final synthetic f:Landroidx/compose/foundation/lazy/grid/v0;


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILandroidx/compose/foundation/lazy/grid/v0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/z1;->a:Ljava/util/List;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/grid/z1;->b:Lkotlin/jvm/internal/Ref$IntRef;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/grid/z1;->c:Ljava/util/List;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/lazy/grid/z1;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    iput p5, p0, Landroidx/compose/foundation/lazy/grid/z1;->e:I

    .line 14
    iput-object p6, p0, Landroidx/compose/foundation/lazy/grid/z1;->f:Landroidx/compose/foundation/lazy/grid/v0;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/z1;->a:Ljava/util/List;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/grid/z1;->b:Lkotlin/jvm/internal/Ref$IntRef;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/grid/z1;->c:Ljava/util/List;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/lazy/grid/z1;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/lazy/grid/z1;->e:I

    .line 11
    iget-object v5, p0, Landroidx/compose/foundation/lazy/grid/z1;->f:Landroidx/compose/foundation/lazy/grid/v0;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/foundation/lazy/layout/t1$c;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/lazy/grid/y1$d;->c(Ljava/util/List;Lkotlin/jvm/internal/Ref$IntRef;Ljava/util/List;Lkotlin/jvm/functions/Function1;ILandroidx/compose/foundation/lazy/grid/v0;Landroidx/compose/foundation/lazy/layout/t1$c;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
