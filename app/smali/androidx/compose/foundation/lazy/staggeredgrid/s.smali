.class public final synthetic Landroidx/compose/foundation/lazy/staggeredgrid/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/staggeredgrid/t;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/staggeredgrid/t;ILjava/lang/Object;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s;->a:Landroidx/compose/foundation/lazy/staggeredgrid/t;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s;->c:Ljava/lang/Object;

    .line 10
    iput p4, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s;->d:I

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s;->a:Landroidx/compose/foundation/lazy/staggeredgrid/t;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s;->c:Ljava/lang/Object;

    .line 7
    iget v3, p0, Landroidx/compose/foundation/lazy/staggeredgrid/s;->d:I

    .line 9
    move-object v4, p1

    .line 10
    check-cast v4, Landroidx/compose/runtime/h0;

    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    move-result v5

    .line 18
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/lazy/staggeredgrid/t;->g(Landroidx/compose/foundation/lazy/staggeredgrid/t;ILjava/lang/Object;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
