.class public final synthetic Landroidx/compose/foundation/lazy/layout/q0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/t0;

.field public final synthetic b:I

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/t0;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/q0;->a:Landroidx/compose/foundation/lazy/layout/t0;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/q0;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/q0;->c:Ljava/lang/Object;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/q0;->a:Landroidx/compose/foundation/lazy/layout/t0;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/q0;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/q0;->c:Ljava/lang/Object;

    .line 7
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p2

    .line 15
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/foundation/lazy/layout/s0;->b(Landroidx/compose/foundation/lazy/layout/t0;ILjava/lang/Object;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
