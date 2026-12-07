.class public final synthetic Landroidx/compose/material3/cz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/jz;

.field public final synthetic b:Landroidx/compose/material3/s00;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/material3/jy;

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:Lkotlin/jvm/functions/Function3;

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:I

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/jz;Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/cz;->a:Landroidx/compose/material3/jz;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/cz;->b:Landroidx/compose/material3/s00;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/cz;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/cz;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/cz;->e:Landroidx/compose/material3/jy;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/cz;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/cz;->g:Lkotlin/jvm/functions/Function3;

    .line 18
    iput p8, p0, Landroidx/compose/material3/cz;->h:F

    .line 20
    iput p9, p0, Landroidx/compose/material3/cz;->i:F

    .line 22
    iput p10, p0, Landroidx/compose/material3/cz;->j:I

    .line 24
    iput p11, p0, Landroidx/compose/material3/cz;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/cz;->a:Landroidx/compose/material3/jz;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/cz;->b:Landroidx/compose/material3/s00;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/cz;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/cz;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/cz;->e:Landroidx/compose/material3/jy;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/cz;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/cz;->g:Lkotlin/jvm/functions/Function3;

    .line 15
    iget v7, p0, Landroidx/compose/material3/cz;->h:F

    .line 17
    iget v8, p0, Landroidx/compose/material3/cz;->i:F

    .line 19
    iget v9, p0, Landroidx/compose/material3/cz;->j:I

    .line 21
    iget v10, p0, Landroidx/compose/material3/cz;->k:I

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
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/jz;->r(Landroidx/compose/material3/jz;Landroidx/compose/material3/s00;Landroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
