.class public final synthetic Landroidx/compose/foundation/lazy/grid/r1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/grid/y1;

.field public final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/grid/y1;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/grid/r1;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/grid/r1;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/grid/r1;->a:Landroidx/compose/foundation/lazy/grid/y1;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/grid/r1;->b:I

    .line 5
    check-cast p1, Landroidx/compose/foundation/lazy/layout/z2;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/foundation/lazy/grid/y1;->p(Landroidx/compose/foundation/lazy/grid/y1;ILandroidx/compose/foundation/lazy/layout/z2;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
