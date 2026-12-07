.class public final synthetic Landroidx/compose/material3/ms;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:Landroidx/compose/runtime/d9;

.field public final synthetic f:Landroidx/compose/runtime/d9;

.field public final synthetic g:J

.field public final synthetic h:Landroidx/compose/ui/graphics/drawscope/n;

.field public final synthetic i:J


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;IFFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;JLandroidx/compose/ui/graphics/drawscope/n;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ms;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput p2, p0, Landroidx/compose/material3/ms;->b:I

    .line 8
    iput p3, p0, Landroidx/compose/material3/ms;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/material3/ms;->d:F

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/ms;->e:Landroidx/compose/runtime/d9;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/ms;->f:Landroidx/compose/runtime/d9;

    .line 16
    iput-wide p7, p0, Landroidx/compose/material3/ms;->g:J

    .line 18
    iput-object p9, p0, Landroidx/compose/material3/ms;->h:Landroidx/compose/ui/graphics/drawscope/n;

    .line 20
    iput-wide p10, p0, Landroidx/compose/material3/ms;->i:J

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ms;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget v1, p0, Landroidx/compose/material3/ms;->b:I

    .line 5
    iget v2, p0, Landroidx/compose/material3/ms;->c:F

    .line 7
    iget v3, p0, Landroidx/compose/material3/ms;->d:F

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/ms;->e:Landroidx/compose/runtime/d9;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/ms;->f:Landroidx/compose/runtime/d9;

    .line 13
    iget-wide v6, p0, Landroidx/compose/material3/ms;->g:J

    .line 15
    iget-object v8, p0, Landroidx/compose/material3/ms;->h:Landroidx/compose/ui/graphics/drawscope/n;

    .line 17
    iget-wide v9, p0, Landroidx/compose/material3/ms;->i:J

    .line 19
    move-object v11, p1

    .line 20
    check-cast v11, Landroidx/compose/ui/graphics/drawscope/f;

    .line 22
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/ps;->m(Landroidx/compose/runtime/d9;IFFLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;JLandroidx/compose/ui/graphics/drawscope/n;JLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
