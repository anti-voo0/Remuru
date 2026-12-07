.class public final synthetic Landroidx/compose/material3/pulltorefresh/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/internal/o2;

.field public final synthetic b:Landroidx/compose/runtime/d9;

.field public final synthetic c:J

.field public final synthetic d:Landroidx/compose/ui/graphics/d4;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/internal/o2;Landroidx/compose/runtime/d9;JLandroidx/compose/ui/graphics/d4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/m;->a:Landroidx/compose/material3/internal/o2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/pulltorefresh/m;->b:Landroidx/compose/runtime/d9;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/pulltorefresh/m;->c:J

    .line 10
    iput-object p5, p0, Landroidx/compose/material3/pulltorefresh/m;->d:Landroidx/compose/ui/graphics/d4;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/m;->a:Landroidx/compose/material3/internal/o2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/pulltorefresh/m;->b:Landroidx/compose/runtime/d9;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material3/pulltorefresh/m;->c:J

    .line 7
    iget-object v4, p0, Landroidx/compose/material3/pulltorefresh/m;->d:Landroidx/compose/ui/graphics/d4;

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, Landroidx/compose/ui/graphics/drawscope/f;

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/pulltorefresh/q;->f(Landroidx/compose/material3/internal/o2;Landroidx/compose/runtime/d9;JLandroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
