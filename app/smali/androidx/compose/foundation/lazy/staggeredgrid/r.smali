.class public final synthetic Landroidx/compose/foundation/lazy/staggeredgrid/r;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/staggeredgrid/t;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/staggeredgrid/t;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/r;->a:Landroidx/compose/foundation/lazy/staggeredgrid/t;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/staggeredgrid/r;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/staggeredgrid/r;->a:Landroidx/compose/foundation/lazy/staggeredgrid/t;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/staggeredgrid/r;->b:I

    .line 5
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 7
    check-cast p2, Ljava/lang/Integer;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 12
    move-result p2

    .line 13
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/foundation/lazy/staggeredgrid/t;->h(Landroidx/compose/foundation/lazy/staggeredgrid/t;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
