.class public final synthetic Landroidx/compose/foundation/lazy/layout/r0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/lazy/layout/t0;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:I

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/r0;->a:Landroidx/compose/foundation/lazy/layout/t0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/r0;->b:Ljava/lang/Object;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/lazy/layout/r0;->c:I

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/lazy/layout/r0;->d:Ljava/lang/Object;

    .line 12
    iput p5, p0, Landroidx/compose/foundation/lazy/layout/r0;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/r0;->a:Landroidx/compose/foundation/lazy/layout/t0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/r0;->b:Ljava/lang/Object;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/lazy/layout/r0;->c:I

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/r0;->d:Ljava/lang/Object;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/lazy/layout/r0;->e:I

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v6

    .line 20
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/lazy/layout/s0;->a(Landroidx/compose/foundation/lazy/layout/t0;Ljava/lang/Object;ILjava/lang/Object;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
