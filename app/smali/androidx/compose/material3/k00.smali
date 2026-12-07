.class public final synthetic Landroidx/compose/material3/k00;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/t2;

.field public final synthetic b:I

.field public final synthetic c:I

.field public final synthetic d:Landroidx/compose/ui/layout/t2;

.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/internal/Ref$IntRef;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;ILkotlin/jvm/internal/Ref$IntRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/k00;->a:Landroidx/compose/ui/layout/t2;

    .line 6
    iput p2, p0, Landroidx/compose/material3/k00;->b:I

    .line 8
    iput p3, p0, Landroidx/compose/material3/k00;->c:I

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/k00;->d:Landroidx/compose/ui/layout/t2;

    .line 12
    iput p5, p0, Landroidx/compose/material3/k00;->e:I

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/k00;->f:Lkotlin/jvm/internal/Ref$IntRef;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/k00;->a:Landroidx/compose/ui/layout/t2;

    .line 3
    iget v1, p0, Landroidx/compose/material3/k00;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/material3/k00;->c:I

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/k00;->d:Landroidx/compose/ui/layout/t2;

    .line 9
    iget v4, p0, Landroidx/compose/material3/k00;->e:I

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/k00;->f:Lkotlin/jvm/internal/Ref$IntRef;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/layout/t2$a;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/i00$r;->f(Landroidx/compose/ui/layout/t2;IILandroidx/compose/ui/layout/t2;ILkotlin/jvm/internal/Ref$IntRef;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
