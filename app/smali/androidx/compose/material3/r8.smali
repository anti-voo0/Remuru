.class public final synthetic Landroidx/compose/material3/r8;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/z0;

.field public final synthetic b:Landroidx/compose/animation/core/z0;

.field public final synthetic c:Landroidx/compose/animation/core/z0;

.field public final synthetic d:I

.field public final synthetic e:Landroidx/compose/animation/core/z0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;ILandroidx/compose/animation/core/z0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/r8;->a:Landroidx/compose/animation/core/z0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/r8;->b:Landroidx/compose/animation/core/z0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/r8;->c:Landroidx/compose/animation/core/z0;

    .line 10
    iput p4, p0, Landroidx/compose/material3/r8;->d:I

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/r8;->e:Landroidx/compose/animation/core/z0;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/r8;->a:Landroidx/compose/animation/core/z0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/r8;->b:Landroidx/compose/animation/core/z0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/r8;->c:Landroidx/compose/animation/core/z0;

    .line 7
    iget v3, p0, Landroidx/compose/material3/r8;->d:I

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/r8;->e:Landroidx/compose/animation/core/z0;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/animation/m;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/l9;->h(Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;Landroidx/compose/animation/core/z0;ILandroidx/compose/animation/core/z0;Landroidx/compose/animation/m;)Landroidx/compose/animation/f0;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
