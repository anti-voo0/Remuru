.class public final synthetic Landroidx/compose/material3/carousel/x;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/unit/e;

.field public final synthetic b:F

.field public final synthetic c:Landroidx/compose/material3/carousel/j0;

.field public final synthetic d:F

.field public final synthetic e:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/carousel/x;->a:Landroidx/compose/ui/unit/e;

    .line 6
    iput p2, p0, Landroidx/compose/material3/carousel/x;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/carousel/x;->c:Landroidx/compose/material3/carousel/j0;

    .line 10
    iput p4, p0, Landroidx/compose/material3/carousel/x;->d:F

    .line 12
    iput p5, p0, Landroidx/compose/material3/carousel/x;->e:F

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/x;->a:Landroidx/compose/ui/unit/e;

    .line 3
    iget v1, p0, Landroidx/compose/material3/carousel/x;->b:F

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/carousel/x;->c:Landroidx/compose/material3/carousel/j0;

    .line 7
    iget v3, p0, Landroidx/compose/material3/carousel/x;->d:F

    .line 9
    iget v4, p0, Landroidx/compose/material3/carousel/x;->e:F

    .line 11
    check-cast p1, Ljava/lang/Float;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 16
    move-result v5

    .line 17
    check-cast p2, Ljava/lang/Float;

    .line 19
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 22
    move-result v6

    .line 23
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/carousel/z;->n(Landroidx/compose/ui/unit/e;FLandroidx/compose/material3/carousel/j0;FFFF)Landroidx/compose/material3/carousel/p0;

    .line 26
    move-result-object p1

    .line 27
    return-object p1
.end method
