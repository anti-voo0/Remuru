.class public final synthetic Landroidx/compose/material/lj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:Ljava/util/List;

.field public final synthetic e:Landroidx/compose/material/oi;

.field public final synthetic f:F

.field public final synthetic g:Landroidx/compose/foundation/interaction/j;

.field public final synthetic h:Landroidx/compose/foundation/interaction/j;

.field public final synthetic i:Landroidx/compose/ui/g0;

.field public final synthetic j:Landroidx/compose/ui/g0;

.field public final synthetic k:Landroidx/compose/ui/g0;

.field public final synthetic l:I

.field public final synthetic m:I


# direct methods
.method public synthetic constructor <init>(ZFFLjava/util/List;Landroidx/compose/material/oi;FLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/g0;Landroidx/compose/ui/g0;Landroidx/compose/ui/g0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/lj;->a:Z

    .line 6
    iput p2, p0, Landroidx/compose/material/lj;->b:F

    .line 8
    iput p3, p0, Landroidx/compose/material/lj;->c:F

    .line 10
    iput-object p4, p0, Landroidx/compose/material/lj;->d:Ljava/util/List;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/lj;->e:Landroidx/compose/material/oi;

    .line 14
    iput p6, p0, Landroidx/compose/material/lj;->f:F

    .line 16
    iput-object p7, p0, Landroidx/compose/material/lj;->g:Landroidx/compose/foundation/interaction/j;

    .line 18
    iput-object p8, p0, Landroidx/compose/material/lj;->h:Landroidx/compose/foundation/interaction/j;

    .line 20
    iput-object p9, p0, Landroidx/compose/material/lj;->i:Landroidx/compose/ui/g0;

    .line 22
    iput-object p10, p0, Landroidx/compose/material/lj;->j:Landroidx/compose/ui/g0;

    .line 24
    iput-object p11, p0, Landroidx/compose/material/lj;->k:Landroidx/compose/ui/g0;

    .line 26
    iput p12, p0, Landroidx/compose/material/lj;->l:I

    .line 28
    iput p13, p0, Landroidx/compose/material/lj;->m:I

    .line 30
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-boolean v1, v0, Landroidx/compose/material/lj;->a:Z

    .line 5
    iget v2, v0, Landroidx/compose/material/lj;->b:F

    .line 7
    iget v3, v0, Landroidx/compose/material/lj;->c:F

    .line 9
    iget-object v4, v0, Landroidx/compose/material/lj;->d:Ljava/util/List;

    .line 11
    iget-object v5, v0, Landroidx/compose/material/lj;->e:Landroidx/compose/material/oi;

    .line 13
    iget v6, v0, Landroidx/compose/material/lj;->f:F

    .line 15
    iget-object v7, v0, Landroidx/compose/material/lj;->g:Landroidx/compose/foundation/interaction/j;

    .line 17
    iget-object v8, v0, Landroidx/compose/material/lj;->h:Landroidx/compose/foundation/interaction/j;

    .line 19
    iget-object v9, v0, Landroidx/compose/material/lj;->i:Landroidx/compose/ui/g0;

    .line 21
    iget-object v10, v0, Landroidx/compose/material/lj;->j:Landroidx/compose/ui/g0;

    .line 23
    iget-object v11, v0, Landroidx/compose/material/lj;->k:Landroidx/compose/ui/g0;

    .line 25
    iget v12, v0, Landroidx/compose/material/lj;->l:I

    .line 27
    iget v13, v0, Landroidx/compose/material/lj;->m:I

    .line 29
    move-object/from16 v14, p1

    .line 31
    check-cast v14, Landroidx/compose/runtime/h0;

    .line 33
    move-object/from16 v15, p2

    .line 35
    check-cast v15, Ljava/lang/Integer;

    .line 37
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    .line 40
    move-result v15

    .line 41
    invoke-static/range {v1 .. v15}, Landroidx/compose/material/oj;->f(ZFFLjava/util/List;Landroidx/compose/material/oi;FLandroidx/compose/foundation/interaction/j;Landroidx/compose/foundation/interaction/j;Landroidx/compose/ui/g0;Landroidx/compose/ui/g0;Landroidx/compose/ui/g0;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 44
    move-result-object v1

    .line 45
    return-object v1
.end method
