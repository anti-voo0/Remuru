.class public final synthetic Landroidx/compose/material3/ak;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/animation/core/y1;

.field public final synthetic c:Landroidx/compose/runtime/e5;

.field public final synthetic d:Landroidx/compose/runtime/d9;

.field public final synthetic e:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/ak;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/ak;->b:Landroidx/compose/animation/core/y1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/ak;->c:Landroidx/compose/runtime/e5;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/ak;->d:Landroidx/compose/runtime/d9;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/ak;->e:Landroidx/compose/runtime/d9;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/ak;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ak;->b:Landroidx/compose/animation/core/y1;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ak;->c:Landroidx/compose/runtime/e5;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/ak;->d:Landroidx/compose/runtime/d9;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/ak;->e:Landroidx/compose/runtime/d9;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/graphics/j3;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/ck;->c(ZLandroidx/compose/animation/core/y1;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
