.class public final synthetic Landroidx/compose/material3/rr;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:Landroidx/compose/runtime/d9;

.field public final synthetic d:J

.field public final synthetic e:Landroidx/compose/runtime/d9;

.field public final synthetic f:J

.field public final synthetic g:Landroidx/compose/runtime/d9;

.field public final synthetic h:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(IFLandroidx/compose/runtime/d9;JLandroidx/compose/runtime/d9;JLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/rr;->a:I

    .line 6
    iput p2, p0, Landroidx/compose/material3/rr;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/rr;->c:Landroidx/compose/runtime/d9;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/rr;->d:J

    .line 12
    iput-object p6, p0, Landroidx/compose/material3/rr;->e:Landroidx/compose/runtime/d9;

    .line 14
    iput-wide p7, p0, Landroidx/compose/material3/rr;->f:J

    .line 16
    iput-object p9, p0, Landroidx/compose/material3/rr;->g:Landroidx/compose/runtime/d9;

    .line 18
    iput-object p10, p0, Landroidx/compose/material3/rr;->h:Landroidx/compose/runtime/d9;

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/rr;->a:I

    .line 3
    iget v1, p0, Landroidx/compose/material3/rr;->b:F

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/rr;->c:Landroidx/compose/runtime/d9;

    .line 7
    iget-wide v3, p0, Landroidx/compose/material3/rr;->d:J

    .line 9
    iget-object v5, p0, Landroidx/compose/material3/rr;->e:Landroidx/compose/runtime/d9;

    .line 11
    iget-wide v6, p0, Landroidx/compose/material3/rr;->f:J

    .line 13
    iget-object v8, p0, Landroidx/compose/material3/rr;->g:Landroidx/compose/runtime/d9;

    .line 15
    iget-object v9, p0, Landroidx/compose/material3/rr;->h:Landroidx/compose/runtime/d9;

    .line 17
    move-object v10, p1

    .line 18
    check-cast v10, Landroidx/compose/ui/graphics/drawscope/f;

    .line 20
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/ps;->n(IFLandroidx/compose/runtime/d9;JLandroidx/compose/runtime/d9;JLandroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
