.class public final synthetic Landroidx/compose/material3/carousel/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/carousel/b0;

.field public final synthetic b:Landroidx/compose/material3/carousel/j0;

.field public final synthetic c:F

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/carousel/b0;Landroidx/compose/material3/carousel/j0;FJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/carousel/k;->a:Landroidx/compose/material3/carousel/b0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/carousel/k;->b:Landroidx/compose/material3/carousel/j0;

    .line 8
    iput p3, p0, Landroidx/compose/material3/carousel/k;->c:F

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/carousel/k;->d:J

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/k;->a:Landroidx/compose/material3/carousel/b0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/carousel/k;->b:Landroidx/compose/material3/carousel/j0;

    .line 5
    iget v2, p0, Landroidx/compose/material3/carousel/k;->c:F

    .line 7
    iget-wide v3, p0, Landroidx/compose/material3/carousel/k;->d:J

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, Landroidx/compose/ui/graphics/drawscope/c;

    .line 12
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/carousel/z;->p(Landroidx/compose/material3/carousel/b0;Landroidx/compose/material3/carousel/j0;FJLandroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
