.class public final synthetic Landroidx/compose/material3/lw;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/km;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:Landroidx/compose/ui/g0;

.field public final synthetic f:Z

.field public final synthetic g:Landroidx/compose/material3/ew;

.field public final synthetic h:Landroidx/compose/foundation/l1;

.field public final synthetic i:Landroidx/compose/foundation/layout/g8;

.field public final synthetic j:Landroidx/compose/foundation/interaction/j;

.field public final synthetic k:Lkotlin/jvm/functions/Function2;

.field public final synthetic l:Lkotlin/jvm/functions/Function2;

.field public final synthetic m:I

.field public final synthetic n:I

.field public final synthetic o:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/lw;->a:Landroidx/compose/material3/km;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/lw;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/lw;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/lw;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/lw;->e:Landroidx/compose/ui/g0;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/lw;->f:Z

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/lw;->g:Landroidx/compose/material3/ew;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/lw;->h:Landroidx/compose/foundation/l1;

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/lw;->i:Landroidx/compose/foundation/layout/g8;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/lw;->j:Landroidx/compose/foundation/interaction/j;

    .line 24
    iput-object p11, p0, Landroidx/compose/material3/lw;->k:Lkotlin/jvm/functions/Function2;

    .line 26
    iput-object p12, p0, Landroidx/compose/material3/lw;->l:Lkotlin/jvm/functions/Function2;

    .line 28
    iput p13, p0, Landroidx/compose/material3/lw;->m:I

    .line 30
    iput p14, p0, Landroidx/compose/material3/lw;->n:I

    .line 32
    iput p15, p0, Landroidx/compose/material3/lw;->o:I

    .line 34
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Landroidx/compose/material3/lw;->a:Landroidx/compose/material3/km;

    .line 5
    iget-boolean v2, v0, Landroidx/compose/material3/lw;->b:Z

    .line 7
    iget-object v3, v0, Landroidx/compose/material3/lw;->c:Lkotlin/jvm/functions/Function1;

    .line 9
    iget-object v4, v0, Landroidx/compose/material3/lw;->d:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object v5, v0, Landroidx/compose/material3/lw;->e:Landroidx/compose/ui/g0;

    .line 13
    iget-boolean v6, v0, Landroidx/compose/material3/lw;->f:Z

    .line 15
    iget-object v7, v0, Landroidx/compose/material3/lw;->g:Landroidx/compose/material3/ew;

    .line 17
    iget-object v8, v0, Landroidx/compose/material3/lw;->h:Landroidx/compose/foundation/l1;

    .line 19
    iget-object v9, v0, Landroidx/compose/material3/lw;->i:Landroidx/compose/foundation/layout/g8;

    .line 21
    iget-object v10, v0, Landroidx/compose/material3/lw;->j:Landroidx/compose/foundation/interaction/j;

    .line 23
    iget-object v11, v0, Landroidx/compose/material3/lw;->k:Lkotlin/jvm/functions/Function2;

    .line 25
    iget-object v12, v0, Landroidx/compose/material3/lw;->l:Lkotlin/jvm/functions/Function2;

    .line 27
    iget v13, v0, Landroidx/compose/material3/lw;->m:I

    .line 29
    iget v14, v0, Landroidx/compose/material3/lw;->n:I

    .line 31
    iget v15, v0, Landroidx/compose/material3/lw;->o:I

    .line 33
    move-object/from16 v16, p1

    .line 35
    check-cast v16, Landroidx/compose/runtime/h0;

    .line 37
    move-object/from16 v17, p2

    .line 39
    check-cast v17, Ljava/lang/Integer;

    .line 41
    invoke-virtual/range {v17 .. v17}, Ljava/lang/Integer;->intValue()I

    .line 44
    move-result v17

    .line 45
    invoke-static/range {v1 .. v17}, Landroidx/compose/material3/uw;->c(Landroidx/compose/material3/km;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/ew;Landroidx/compose/foundation/l1;Landroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/interaction/j;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;IIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 48
    move-result-object v1

    .line 49
    return-object v1
.end method
