.class public final synthetic Landroidx/compose/material/fj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lkotlin/ranges/ClosedFloatingPointRange;

.field public final synthetic c:I

.field public final synthetic d:F

.field public final synthetic e:Lkotlin/jvm/functions/Function1;

.field public final synthetic f:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(ZLkotlin/ranges/ClosedFloatingPointRange;IFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/fj;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/fj;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 8
    iput p3, p0, Landroidx/compose/material/fj;->c:I

    .line 10
    iput p4, p0, Landroidx/compose/material/fj;->d:F

    .line 12
    iput-object p5, p0, Landroidx/compose/material/fj;->e:Lkotlin/jvm/functions/Function1;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/fj;->f:Lkotlin/jvm/functions/Function0;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/fj;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material/fj;->b:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 5
    iget v2, p0, Landroidx/compose/material/fj;->c:I

    .line 7
    iget v3, p0, Landroidx/compose/material/fj;->d:F

    .line 9
    iget-object v4, p0, Landroidx/compose/material/fj;->e:Lkotlin/jvm/functions/Function1;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/fj;->f:Lkotlin/jvm/functions/Function0;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/semantics/k0;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/oj;->u(ZLkotlin/ranges/ClosedFloatingPointRange;IFLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
