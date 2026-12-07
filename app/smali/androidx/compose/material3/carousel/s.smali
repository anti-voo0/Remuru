.class public final synthetic Landroidx/compose/material3/carousel/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Landroidx/compose/material3/carousel/j0;

.field public final synthetic c:I

.field public final synthetic d:Landroidx/compose/material3/carousel/e;

.field public final synthetic e:Landroidx/compose/ui/graphics/j5;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/j0;ILandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/carousel/s;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/carousel/s;->b:Landroidx/compose/material3/carousel/j0;

    .line 8
    iput p3, p0, Landroidx/compose/material3/carousel/s;->c:I

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/carousel/s;->d:Landroidx/compose/material3/carousel/e;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/carousel/s;->e:Landroidx/compose/ui/graphics/j5;

    .line 14
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/s;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/carousel/s;->b:Landroidx/compose/material3/carousel/j0;

    .line 5
    iget v2, p0, Landroidx/compose/material3/carousel/s;->c:I

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/carousel/s;->d:Landroidx/compose/material3/carousel/e;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/carousel/s;->e:Landroidx/compose/ui/graphics/j5;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/layout/h1;

    .line 14
    move-object v6, p2

    .line 15
    check-cast v6, Landroidx/compose/ui/layout/e1;

    .line 17
    move-object v7, p3

    .line 18
    check-cast v7, Landroidx/compose/ui/unit/c;

    .line 20
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/carousel/z;->d(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/carousel/j0;ILandroidx/compose/material3/carousel/e;Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;Landroidx/compose/ui/unit/c;)Landroidx/compose/ui/layout/g1;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
