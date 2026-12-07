.class public final synthetic Landroidx/compose/foundation/layout/k0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/ui/e;

.field public final synthetic c:Z

.field public final synthetic d:Lkotlin/jvm/functions/Function3;

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/layout/k0;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/layout/k0;->b:Landroidx/compose/ui/e;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/foundation/layout/k0;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/layout/k0;->d:Lkotlin/jvm/functions/Function3;

    .line 12
    iput p5, p0, Landroidx/compose/foundation/layout/k0;->e:I

    .line 14
    iput p6, p0, Landroidx/compose/foundation/layout/k0;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/layout/k0;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/layout/k0;->b:Landroidx/compose/ui/e;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/foundation/layout/k0;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/layout/k0;->d:Lkotlin/jvm/functions/Function3;

    .line 9
    iget v4, p0, Landroidx/compose/foundation/layout/k0;->e:I

    .line 11
    iget v5, p0, Landroidx/compose/foundation/layout/k0;->f:I

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v7

    .line 22
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/layout/m0;->b(Landroidx/compose/ui/g0;Landroidx/compose/ui/e;ZLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
