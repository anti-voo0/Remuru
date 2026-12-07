.class public final synthetic Landroidx/compose/material3/m40;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/n40;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/foundation/interaction/h;

.field public final synthetic e:Landroidx/compose/ui/g0;

.field public final synthetic f:Landroidx/compose/material3/j40;

.field public final synthetic g:Landroidx/compose/ui/graphics/j5;

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/n40;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/m40;->a:Landroidx/compose/material3/n40;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/m40;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/m40;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/m40;->d:Landroidx/compose/foundation/interaction/h;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/m40;->e:Landroidx/compose/ui/g0;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/m40;->f:Landroidx/compose/material3/j40;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/m40;->g:Landroidx/compose/ui/graphics/j5;

    .line 18
    iput p8, p0, Landroidx/compose/material3/m40;->h:F

    .line 20
    iput p9, p0, Landroidx/compose/material3/m40;->i:F

    .line 22
    iput p10, p0, Landroidx/compose/material3/m40;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/material3/m40;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/m40;->a:Landroidx/compose/material3/n40;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/m40;->b:Z

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/m40;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/m40;->d:Landroidx/compose/foundation/interaction/h;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/m40;->e:Landroidx/compose/ui/g0;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/m40;->f:Landroidx/compose/material3/j40;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/m40;->g:Landroidx/compose/ui/graphics/j5;

    .line 15
    iget v7, p0, Landroidx/compose/material3/m40;->h:F

    .line 17
    iget v8, p0, Landroidx/compose/material3/m40;->i:F

    .line 19
    iget v9, p0, Landroidx/compose/material3/m40;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/material3/m40;->k:I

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
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/n40;->a(Landroidx/compose/material3/n40;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
