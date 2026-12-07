.class public final synthetic Landroidx/compose/material3/pulltorefresh/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/t2;

.field public final synthetic b:Landroidx/compose/material3/pulltorefresh/s;

.field public final synthetic c:Z

.field public final synthetic d:F

.field public final synthetic e:F

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/t2;Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/g;->a:Landroidx/compose/ui/layout/t2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/pulltorefresh/g;->b:Landroidx/compose/material3/pulltorefresh/s;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/pulltorefresh/g;->c:Z

    .line 10
    iput p4, p0, Landroidx/compose/material3/pulltorefresh/g;->d:F

    .line 12
    iput p5, p0, Landroidx/compose/material3/pulltorefresh/g;->e:F

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/pulltorefresh/g;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/g;->a:Landroidx/compose/ui/layout/t2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/pulltorefresh/g;->b:Landroidx/compose/material3/pulltorefresh/s;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/pulltorefresh/g;->c:Z

    .line 7
    iget v3, p0, Landroidx/compose/material3/pulltorefresh/g;->d:F

    .line 9
    iget v4, p0, Landroidx/compose/material3/pulltorefresh/g;->e:F

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/pulltorefresh/g;->f:Landroidx/compose/ui/graphics/j5;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/layout/t2$a;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/pulltorefresh/i;->d(Landroidx/compose/ui/layout/t2;Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
