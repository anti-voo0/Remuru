.class public final synthetic Landroidx/compose/material3/vz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Lkotlin/jvm/functions/Function0;

.field public final synthetic f:Landroidx/compose/material3/jy;

.field public final synthetic g:Landroidx/compose/foundation/interaction/j;

.field public final synthetic h:I

.field public final synthetic i:Lkotlin/jvm/functions/Function3;

.field public final synthetic j:Lkotlin/jvm/functions/Function3;

.field public final synthetic k:Lkotlin/ranges/ClosedFloatingPointRange;

.field public final synthetic l:I

.field public final synthetic m:I

.field public final synthetic n:I


# direct methods
.method public synthetic constructor <init>(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/ranges/ClosedFloatingPointRange;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/vz;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/vz;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/vz;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/vz;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/vz;->e:Lkotlin/jvm/functions/Function0;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/vz;->f:Landroidx/compose/material3/jy;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/vz;->g:Landroidx/compose/foundation/interaction/j;

    .line 18
    iput p8, p0, Landroidx/compose/material3/vz;->h:I

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/vz;->i:Lkotlin/jvm/functions/Function3;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/vz;->j:Lkotlin/jvm/functions/Function3;

    .line 24
    iput-object p11, p0, Landroidx/compose/material3/vz;->k:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 26
    iput p12, p0, Landroidx/compose/material3/vz;->l:I

    .line 28
    iput p13, p0, Landroidx/compose/material3/vz;->m:I

    .line 30
    iput p14, p0, Landroidx/compose/material3/vz;->n:I

    .line 32
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget v1, v0, Landroidx/compose/material3/vz;->a:F

    .line 5
    iget-object v2, v0, Landroidx/compose/material3/vz;->b:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/vz;->c:Landroidx/compose/ui/g0;

    .line 9
    iget-boolean v4, v0, Landroidx/compose/material3/vz;->d:Z

    .line 11
    iget-object v5, v0, Landroidx/compose/material3/vz;->e:Lkotlin/jvm/functions/Function0;

    .line 13
    iget-object v6, v0, Landroidx/compose/material3/vz;->f:Landroidx/compose/material3/jy;

    .line 15
    iget-object v7, v0, Landroidx/compose/material3/vz;->g:Landroidx/compose/foundation/interaction/j;

    .line 17
    iget v8, v0, Landroidx/compose/material3/vz;->h:I

    .line 19
    iget-object v9, v0, Landroidx/compose/material3/vz;->i:Lkotlin/jvm/functions/Function3;

    .line 21
    iget-object v10, v0, Landroidx/compose/material3/vz;->j:Lkotlin/jvm/functions/Function3;

    .line 23
    iget-object v11, v0, Landroidx/compose/material3/vz;->k:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 25
    iget v12, v0, Landroidx/compose/material3/vz;->l:I

    .line 27
    iget v13, v0, Landroidx/compose/material3/vz;->m:I

    .line 29
    iget v14, v0, Landroidx/compose/material3/vz;->n:I

    .line 31
    move-object/from16 v15, p1

    .line 33
    check-cast v15, Landroidx/compose/runtime/h0;

    .line 35
    move-object/from16 v16, p2

    .line 37
    check-cast v16, Ljava/lang/Integer;

    .line 39
    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    .line 42
    move-result v16

    .line 43
    invoke-static/range {v1 .. v16}, Landroidx/compose/material3/i00;->s(FLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;ZLkotlin/jvm/functions/Function0;Landroidx/compose/material3/jy;Landroidx/compose/foundation/interaction/j;ILkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Lkotlin/ranges/ClosedFloatingPointRange;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 46
    move-result-object v1

    .line 47
    return-object v1
.end method
