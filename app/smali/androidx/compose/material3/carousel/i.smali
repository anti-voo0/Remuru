.class public final synthetic Landroidx/compose/material3/carousel/i;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/carousel/j0;

.field public final synthetic b:Landroidx/compose/material3/carousel/y0;

.field public final synthetic c:I

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/material3/carousel/e;

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/carousel/i;->a:Landroidx/compose/material3/carousel/j0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/carousel/i;->b:Landroidx/compose/material3/carousel/y0;

    .line 8
    iput p3, p0, Landroidx/compose/material3/carousel/i;->c:I

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/carousel/i;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/carousel/i;->e:Landroidx/compose/material3/carousel/e;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/carousel/i;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput-boolean p7, p0, Landroidx/compose/material3/carousel/i;->g:Z

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/i;->a:Landroidx/compose/material3/carousel/j0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/carousel/i;->b:Landroidx/compose/material3/carousel/y0;

    .line 5
    iget v2, p0, Landroidx/compose/material3/carousel/i;->c:I

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/carousel/i;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/carousel/i;->e:Landroidx/compose/material3/carousel/e;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/carousel/i;->f:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget-boolean v6, p0, Landroidx/compose/material3/carousel/i;->g:Z

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/ui/graphics/j3;

    .line 18
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/carousel/z;->m(Landroidx/compose/material3/carousel/j0;Landroidx/compose/material3/carousel/y0;IZLandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
