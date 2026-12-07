.class public final synthetic Landroidx/compose/material/nj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:Landroidx/compose/material/oi;

.field public final synthetic c:Z

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:Ljava/util/List;

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;Landroidx/compose/material/oi;ZFFLjava/util/List;FFI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/nj;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/nj;->b:Landroidx/compose/material/oi;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material/nj;->c:Z

    .line 10
    iput p4, p0, Landroidx/compose/material/nj;->d:F

    .line 12
    iput p5, p0, Landroidx/compose/material/nj;->e:F

    .line 14
    iput-object p6, p0, Landroidx/compose/material/nj;->f:Ljava/util/List;

    .line 16
    iput p7, p0, Landroidx/compose/material/nj;->g:F

    .line 18
    iput p8, p0, Landroidx/compose/material/nj;->h:F

    .line 20
    iput p9, p0, Landroidx/compose/material/nj;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/nj;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/nj;->b:Landroidx/compose/material/oi;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material/nj;->c:Z

    .line 7
    iget v3, p0, Landroidx/compose/material/nj;->d:F

    .line 9
    iget v4, p0, Landroidx/compose/material/nj;->e:F

    .line 11
    iget-object v5, p0, Landroidx/compose/material/nj;->f:Ljava/util/List;

    .line 13
    iget v6, p0, Landroidx/compose/material/nj;->g:F

    .line 15
    iget v7, p0, Landroidx/compose/material/nj;->h:F

    .line 17
    iget v8, p0, Landroidx/compose/material/nj;->i:I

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
    invoke-static/range {v0 .. v10}, Landroidx/compose/material/oj;->t(Landroidx/compose/ui/g0;Landroidx/compose/material/oi;ZFFLjava/util/List;FFILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
