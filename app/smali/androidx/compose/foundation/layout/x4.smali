.class public final synthetic Landroidx/compose/foundation/layout/x4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/layout/d5;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/foundation/layout/u4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/x4;->a:Landroidx/compose/foundation/layout/d5;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/layout/x4;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/layout/x4;->c:Landroidx/compose/foundation/layout/u4;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/x4;->a:Landroidx/compose/foundation/layout/d5;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/layout/x4;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/layout/x4;->c:Landroidx/compose/foundation/layout/u4;

    .line 7
    check-cast p1, Landroidx/compose/runtime/h0;

    .line 9
    check-cast p2, Ljava/lang/Integer;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 14
    move-result p2

    .line 15
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/foundation/layout/d5;->e(Landroidx/compose/foundation/layout/d5;ILandroidx/compose/foundation/layout/u4;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
