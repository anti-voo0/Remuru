.class public final synthetic Landroidx/compose/foundation/lazy/grid/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function4;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function4;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/s;->a:Lkotlin/jvm/functions/Function4;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/grid/s;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/s;->a:Lkotlin/jvm/functions/Function4;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/s;->b:I

    .line 5
    check-cast p1, Landroidx/compose/foundation/lazy/grid/g0;

    .line 7
    check-cast p2, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p3, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p3

    .line 15
    invoke-static {v0, v1, p1, p2, p3}, Landroidx/compose/foundation/lazy/grid/w;->O(Lkotlin/jvm/functions/Function4;ILandroidx/compose/foundation/lazy/grid/g0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
