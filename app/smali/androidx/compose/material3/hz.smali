.class public final synthetic Landroidx/compose/material3/hz;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/jz;

.field public final synthetic b:Landroidx/compose/material3/ct;

.field public final synthetic c:F

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Z

.field public final synthetic f:Landroidx/compose/material3/jy;

.field public final synthetic g:Lkotlin/jvm/functions/Function2;

.field public final synthetic h:Lkotlin/jvm/functions/Function3;

.field public final synthetic i:F

.field public final synthetic j:F

.field public final synthetic k:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/jz;Landroidx/compose/material3/ct;FLandroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/hz;->a:Landroidx/compose/material3/jz;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/hz;->b:Landroidx/compose/material3/ct;

    .line 8
    iput p3, p0, Landroidx/compose/material3/hz;->c:F

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/hz;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/hz;->e:Z

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/hz;->f:Landroidx/compose/material3/jy;

    .line 16
    iput-object p7, p0, Landroidx/compose/material3/hz;->g:Lkotlin/jvm/functions/Function2;

    .line 18
    iput-object p8, p0, Landroidx/compose/material3/hz;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    iput p9, p0, Landroidx/compose/material3/hz;->i:F

    .line 22
    iput p10, p0, Landroidx/compose/material3/hz;->j:F

    .line 24
    iput p11, p0, Landroidx/compose/material3/hz;->k:I

    .line 26
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/hz;->a:Landroidx/compose/material3/jz;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/hz;->b:Landroidx/compose/material3/ct;

    .line 5
    iget v2, p0, Landroidx/compose/material3/hz;->c:F

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/hz;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/hz;->e:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/hz;->f:Landroidx/compose/material3/jy;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/hz;->g:Lkotlin/jvm/functions/Function2;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/hz;->h:Lkotlin/jvm/functions/Function3;

    .line 17
    iget v8, p0, Landroidx/compose/material3/hz;->i:F

    .line 19
    iget v9, p0, Landroidx/compose/material3/hz;->j:F

    .line 21
    iget v10, p0, Landroidx/compose/material3/hz;->k:I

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
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/jz;->n(Landroidx/compose/material3/jz;Landroidx/compose/material3/ct;FLandroidx/compose/ui/g0;ZLandroidx/compose/material3/jy;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 35
    move-result-object p1

    .line 36
    return-object p1
.end method
