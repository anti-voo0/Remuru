.class public final synthetic Landroidx/compose/foundation/lazy/layout/q1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/foundation/lazy/layout/s1;

.field public final synthetic d:Lkotlin/jvm/functions/Function2;

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ILandroidx/compose/foundation/lazy/layout/s1;Lkotlin/jvm/functions/Function2;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/q1;->a:Ljava/lang/Object;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/lazy/layout/q1;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/lazy/layout/q1;->c:Landroidx/compose/foundation/lazy/layout/s1;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/lazy/layout/q1;->d:Lkotlin/jvm/functions/Function2;

    .line 12
    iput p5, p0, Landroidx/compose/foundation/lazy/layout/q1;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/lazy/layout/q1;->a:Ljava/lang/Object;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/q1;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/q1;->c:Landroidx/compose/foundation/lazy/layout/s1;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/lazy/layout/q1;->d:Lkotlin/jvm/functions/Function2;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/lazy/layout/q1;->e:I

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
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/lazy/layout/r1;->b(Ljava/lang/Object;ILandroidx/compose/foundation/lazy/layout/s1;Lkotlin/jvm/functions/Function2;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
