.class public final synthetic Landroidx/compose/material3/carousel/p;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/carousel/j0;

.field public final synthetic b:F

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:F

.field public final synthetic e:Landroidx/compose/foundation/gestures/l5;

.field public final synthetic f:Landroidx/compose/foundation/layout/g8;

.field public final synthetic g:Lkotlin/jvm/functions/Function4;

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/carousel/p;->a:Landroidx/compose/material3/carousel/j0;

    .line 6
    iput p2, p0, Landroidx/compose/material3/carousel/p;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/carousel/p;->c:Landroidx/compose/ui/g0;

    .line 10
    iput p4, p0, Landroidx/compose/material3/carousel/p;->d:F

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/carousel/p;->e:Landroidx/compose/foundation/gestures/l5;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/carousel/p;->f:Landroidx/compose/foundation/layout/g8;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/carousel/p;->g:Lkotlin/jvm/functions/Function4;

    .line 18
    iput p8, p0, Landroidx/compose/material3/carousel/p;->h:I

    .line 20
    iput p9, p0, Landroidx/compose/material3/carousel/p;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/p;->a:Landroidx/compose/material3/carousel/j0;

    .line 3
    iget v1, p0, Landroidx/compose/material3/carousel/p;->b:F

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/carousel/p;->c:Landroidx/compose/ui/g0;

    .line 7
    iget v3, p0, Landroidx/compose/material3/carousel/p;->d:F

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/carousel/p;->e:Landroidx/compose/foundation/gestures/l5;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/carousel/p;->f:Landroidx/compose/foundation/layout/g8;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/carousel/p;->g:Lkotlin/jvm/functions/Function4;

    .line 15
    iget v7, p0, Landroidx/compose/material3/carousel/p;->h:I

    .line 17
    iget v8, p0, Landroidx/compose/material3/carousel/p;->i:I

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v10

    .line 28
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/carousel/z;->j(Landroidx/compose/material3/carousel/j0;FLandroidx/compose/ui/g0;FLandroidx/compose/foundation/gestures/l5;Landroidx/compose/foundation/layout/g8;Lkotlin/jvm/functions/Function4;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
