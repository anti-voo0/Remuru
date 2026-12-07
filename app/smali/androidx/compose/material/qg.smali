.class public final synthetic Landroidx/compose/material/qg;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Landroidx/compose/ui/graphics/drawscope/n;

.field public final synthetic c:F

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/runtime/d9;

.field public final synthetic f:Landroidx/compose/runtime/d9;

.field public final synthetic g:Landroidx/compose/runtime/d9;

.field public final synthetic h:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(JLandroidx/compose/ui/graphics/drawscope/n;FJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material/qg;->a:J

    .line 6
    iput-object p3, p0, Landroidx/compose/material/qg;->b:Landroidx/compose/ui/graphics/drawscope/n;

    .line 8
    iput p4, p0, Landroidx/compose/material/qg;->c:F

    .line 10
    iput-wide p5, p0, Landroidx/compose/material/qg;->d:J

    .line 12
    iput-object p7, p0, Landroidx/compose/material/qg;->e:Landroidx/compose/runtime/d9;

    .line 14
    iput-object p8, p0, Landroidx/compose/material/qg;->f:Landroidx/compose/runtime/d9;

    .line 16
    iput-object p9, p0, Landroidx/compose/material/qg;->g:Landroidx/compose/runtime/d9;

    .line 18
    iput-object p10, p0, Landroidx/compose/material/qg;->h:Landroidx/compose/runtime/d9;

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/qg;->a:J

    .line 3
    iget-object v2, p0, Landroidx/compose/material/qg;->b:Landroidx/compose/ui/graphics/drawscope/n;

    .line 5
    iget v3, p0, Landroidx/compose/material/qg;->c:F

    .line 7
    iget-wide v4, p0, Landroidx/compose/material/qg;->d:J

    .line 9
    iget-object v6, p0, Landroidx/compose/material/qg;->e:Landroidx/compose/runtime/d9;

    .line 11
    iget-object v7, p0, Landroidx/compose/material/qg;->f:Landroidx/compose/runtime/d9;

    .line 13
    iget-object v8, p0, Landroidx/compose/material/qg;->g:Landroidx/compose/runtime/d9;

    .line 15
    iget-object v9, p0, Landroidx/compose/material/qg;->h:Landroidx/compose/runtime/d9;

    .line 17
    move-object v10, p1

    .line 18
    check-cast v10, Landroidx/compose/ui/graphics/drawscope/f;

    .line 20
    invoke-static/range {v0 .. v10}, Landroidx/compose/material/xg;->j(JLandroidx/compose/ui/graphics/drawscope/n;FJLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
