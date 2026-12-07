.class public final synthetic Landroidx/compose/material3/pulltorefresh/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/pulltorefresh/s;

.field public final synthetic b:Z

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/c;->a:Landroidx/compose/material3/pulltorefresh/s;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/pulltorefresh/c;->b:Z

    .line 8
    iput p3, p0, Landroidx/compose/material3/pulltorefresh/c;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/material3/pulltorefresh/c;->d:F

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/pulltorefresh/c;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/c;->a:Landroidx/compose/material3/pulltorefresh/s;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/pulltorefresh/c;->b:Z

    .line 5
    iget v2, p0, Landroidx/compose/material3/pulltorefresh/c;->c:F

    .line 7
    iget v3, p0, Landroidx/compose/material3/pulltorefresh/c;->d:F

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/pulltorefresh/c;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/graphics/j3;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/pulltorefresh/i;->e(Landroidx/compose/material3/pulltorefresh/s;ZFFLandroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
