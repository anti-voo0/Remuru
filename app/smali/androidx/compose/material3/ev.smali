.class public final synthetic Landroidx/compose/material3/ev;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function2;

.field public final synthetic b:Z

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;

.field public final synthetic f:Landroidx/compose/material3/tt;

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:Lkotlin/jvm/functions/Function3;

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLkotlin/jvm/functions/Function3;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ev;->a:Lkotlin/jvm/functions/Function2;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/ev;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/ev;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/ev;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/ev;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/ev;->f:Landroidx/compose/material3/tt;

    .line 16
    iput p7, p0, Landroidx/compose/material3/ev;->g:F

    .line 18
    iput p8, p0, Landroidx/compose/material3/ev;->h:F

    .line 20
    iput-object p9, p0, Landroidx/compose/material3/ev;->i:Lkotlin/jvm/functions/Function3;

    .line 22
    iput p10, p0, Landroidx/compose/material3/ev;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/material3/ev;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ev;->a:Lkotlin/jvm/functions/Function2;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/ev;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ev;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/ev;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/ev;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/ev;->f:Landroidx/compose/material3/tt;

    .line 13
    iget v6, p0, Landroidx/compose/material3/ev;->g:F

    .line 15
    iget v7, p0, Landroidx/compose/material3/ev;->h:F

    .line 17
    iget-object v8, p0, Landroidx/compose/material3/ev;->i:Lkotlin/jvm/functions/Function3;

    .line 19
    iget v9, p0, Landroidx/compose/material3/ev;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/material3/ev;->k:I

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
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/nv;->e(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLkotlin/jvm/functions/Function3;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
