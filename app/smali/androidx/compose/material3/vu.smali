.class public final synthetic Landroidx/compose/material3/vu;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/xv;

.field public final synthetic b:Lkotlin/jvm/functions/Function2;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:Landroidx/compose/material3/tt;

.field public final synthetic f:F

.field public final synthetic g:F

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/vu;->a:Landroidx/compose/material3/xv;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/vu;->b:Lkotlin/jvm/functions/Function2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/vu;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/vu;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/vu;->e:Landroidx/compose/material3/tt;

    .line 14
    iput p6, p0, Landroidx/compose/material3/vu;->f:F

    .line 16
    iput p7, p0, Landroidx/compose/material3/vu;->g:F

    .line 18
    iput p8, p0, Landroidx/compose/material3/vu;->h:I

    .line 20
    iput p9, p0, Landroidx/compose/material3/vu;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/vu;->a:Landroidx/compose/material3/xv;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/vu;->b:Lkotlin/jvm/functions/Function2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/vu;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/vu;->d:Landroidx/compose/ui/graphics/j5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/vu;->e:Landroidx/compose/material3/tt;

    .line 11
    iget v5, p0, Landroidx/compose/material3/vu;->f:F

    .line 13
    iget v6, p0, Landroidx/compose/material3/vu;->g:F

    .line 15
    iget v7, p0, Landroidx/compose/material3/vu;->h:I

    .line 17
    iget v8, p0, Landroidx/compose/material3/vu;->i:I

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
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/nv;->g(Landroidx/compose/material3/xv;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
