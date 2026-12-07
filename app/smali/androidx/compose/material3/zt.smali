.class public final synthetic Landroidx/compose/material3/zt;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:Lkotlin/jvm/functions/Function0;

.field public final synthetic d:Z

.field public final synthetic e:Landroidx/compose/animation/core/n;

.field public final synthetic f:Landroidx/compose/animation/core/g0;


# direct methods
.method public synthetic constructor <init>(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/zt;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/material3/zt;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/zt;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/zt;->d:Z

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/zt;->e:Landroidx/compose/animation/core/n;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/zt;->f:Landroidx/compose/animation/core/g0;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/zt;->a:F

    .line 3
    iget v1, p0, Landroidx/compose/material3/zt;->b:F

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/zt;->c:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/zt;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/zt;->e:Landroidx/compose/animation/core/n;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/zt;->f:Landroidx/compose/animation/core/g0;

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/ju;->k(FFLkotlin/jvm/functions/Function0;ZLandroidx/compose/animation/core/n;Landroidx/compose/animation/core/g0;)Landroidx/compose/material3/ue;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method
