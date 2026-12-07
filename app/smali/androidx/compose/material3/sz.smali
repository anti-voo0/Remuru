.class public final synthetic Landroidx/compose/material3/sz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/ranges/ClosedFloatingPointRange;

.field public final synthetic f:I

.field public final synthetic g:Lkotlin/jvm/functions/Function0;

.field public final synthetic h:Landroidx/compose/material3/jy;

.field public final synthetic i:Landroidx/compose/foundation/interaction/j;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/sz;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/sz;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/sz;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/sz;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/sz;->e:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 14
    iput p6, p0, Landroidx/compose/material3/sz;->f:I

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/sz;->g:Lkotlin/jvm/functions/Function0;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/sz;->h:Landroidx/compose/material3/jy;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/sz;->i:Landroidx/compose/foundation/interaction/j;

    .line 22
    iput p10, p0, Landroidx/compose/material3/sz;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/material3/sz;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/sz;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/sz;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/sz;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/sz;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/sz;->e:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 11
    iget v5, p0, Landroidx/compose/material3/sz;->f:I

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/sz;->g:Lkotlin/jvm/functions/Function0;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/sz;->h:Landroidx/compose/material3/jy;

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/sz;->i:Landroidx/compose/foundation/interaction/j;

    .line 19
    iget v9, p0, Landroidx/compose/material3/sz;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/material3/sz;->k:I

    .line 23
    move-object v11, p1

    .line 24
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 26
    check-cast p2, Ljava/lang/Integer;

    .line 28
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 31
    move-result v12

    .line 32
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/i00;->i(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/ranges/ClosedFloatingPointRange;ILkotlin/jvm/functions/Function0;Landroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
