.class public final synthetic Landroidx/compose/material3/carousel/u;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/carousel/j0;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:Landroidx/compose/foundation/gestures/l5;

.field public final synthetic f:Z

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:Landroidx/compose/foundation/layout/g8;

.field public final synthetic j:Lkotlin/jvm/functions/Function4;

.field public final synthetic k:I

.field public final synthetic l:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/carousel/u;->a:Landroidx/compose/material3/carousel/j0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/carousel/u;->b:Landroidx/compose/ui/g0;

    .line 8
    iput p3, p0, Landroidx/compose/material3/carousel/u;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/material3/carousel/u;->d:F

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/carousel/u;->e:Landroidx/compose/foundation/gestures/l5;

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/carousel/u;->f:Z

    .line 16
    iput p7, p0, Landroidx/compose/material3/carousel/u;->g:F

    .line 18
    iput p8, p0, Landroidx/compose/material3/carousel/u;->h:F

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/carousel/u;->i:Landroidx/compose/foundation/layout/g8;

    .line 22
    iput-object p10, p0, Landroidx/compose/material3/carousel/u;->j:Lkotlin/jvm/functions/Function4;

    .line 24
    iput p11, p0, Landroidx/compose/material3/carousel/u;->k:I

    .line 26
    iput p12, p0, Landroidx/compose/material3/carousel/u;->l:I

    .line 28
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/u;->a:Landroidx/compose/material3/carousel/j0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/carousel/u;->b:Landroidx/compose/ui/g0;

    .line 5
    iget v2, p0, Landroidx/compose/material3/carousel/u;->c:F

    .line 7
    iget v3, p0, Landroidx/compose/material3/carousel/u;->d:F

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/carousel/u;->e:Landroidx/compose/foundation/gestures/l5;

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/carousel/u;->f:Z

    .line 13
    iget v6, p0, Landroidx/compose/material3/carousel/u;->g:F

    .line 15
    iget v7, p0, Landroidx/compose/material3/carousel/u;->h:F

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/carousel/u;->i:Landroidx/compose/foundation/layout/g8;

    .line 19
    iget-object v9, p0, Landroidx/compose/material3/carousel/u;->j:Lkotlin/jvm/functions/Function4;

    .line 21
    iget v10, p0, Landroidx/compose/material3/carousel/u;->k:I

    .line 23
    iget v11, p0, Landroidx/compose/material3/carousel/u;->l:I

    .line 25
    move-object v12, p1

    .line 26
    check-cast v12, Landroidx/compose/runtime/h0;

    .line 28
    move-object/from16 p1, p2

    .line 30
    check-cast p1, Ljava/lang/Integer;

    .line 32
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 35
    move-result v13

    .line 36
    invoke-static/range {v0 .. v13}, Landroidx/compose/material3/carousel/z;->o(Landroidx/compose/material3/carousel/j0;Landroidx/compose/ui/g0;FFLandroidx/compose/foundation/gestures/l5;ZFFLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 39
    move-result-object p1

    .line 40
    return-object p1
.end method
