.class public final synthetic Landroidx/compose/material/mj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/runtime/d9;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:Landroidx/compose/runtime/d9;

.field public final synthetic g:Ljava/util/List;

.field public final synthetic h:Landroidx/compose/runtime/d9;

.field public final synthetic i:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/runtime/d9;FFFLandroidx/compose/runtime/d9;Ljava/util/List;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/mj;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material/mj;->b:Landroidx/compose/runtime/d9;

    .line 8
    iput p3, p0, Landroidx/compose/material/mj;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/material/mj;->d:F

    .line 12
    iput p5, p0, Landroidx/compose/material/mj;->e:F

    .line 14
    iput-object p6, p0, Landroidx/compose/material/mj;->f:Landroidx/compose/runtime/d9;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/mj;->g:Ljava/util/List;

    .line 18
    iput-object p8, p0, Landroidx/compose/material/mj;->h:Landroidx/compose/runtime/d9;

    .line 20
    iput-object p9, p0, Landroidx/compose/material/mj;->i:Landroidx/compose/runtime/d9;

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/mj;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material/mj;->b:Landroidx/compose/runtime/d9;

    .line 5
    iget v2, p0, Landroidx/compose/material/mj;->c:F

    .line 7
    iget v3, p0, Landroidx/compose/material/mj;->d:F

    .line 9
    iget v4, p0, Landroidx/compose/material/mj;->e:F

    .line 11
    iget-object v5, p0, Landroidx/compose/material/mj;->f:Landroidx/compose/runtime/d9;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/mj;->g:Ljava/util/List;

    .line 15
    iget-object v7, p0, Landroidx/compose/material/mj;->h:Landroidx/compose/runtime/d9;

    .line 17
    iget-object v8, p0, Landroidx/compose/material/mj;->i:Landroidx/compose/runtime/d9;

    .line 19
    move-object v9, p1

    .line 20
    check-cast v9, Landroidx/compose/ui/graphics/drawscope/f;

    .line 22
    invoke-static/range {v0 .. v9}, Landroidx/compose/material/oj;->q(FLandroidx/compose/runtime/d9;FFFLandroidx/compose/runtime/d9;Ljava/util/List;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
