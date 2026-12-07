.class public final synthetic Landroidx/compose/material3/ib0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/c;

.field public final synthetic b:Landroidx/compose/material3/hm;

.field public final synthetic c:Landroidx/compose/material3/ws;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/c;Landroidx/compose/material3/hm;Landroidx/compose/material3/ws;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ib0;->a:Landroidx/compose/animation/core/c;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/ib0;->b:Landroidx/compose/material3/hm;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/ib0;->c:Landroidx/compose/material3/ws;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/ib0;->d:Z

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ib0;->a:Landroidx/compose/animation/core/c;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ib0;->b:Landroidx/compose/material3/hm;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/ib0;->c:Landroidx/compose/material3/ws;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/ib0;->d:Z

    .line 9
    check-cast p1, Landroidx/compose/ui/graphics/j3;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/material3/jb0;->i(Landroidx/compose/animation/core/c;Landroidx/compose/material3/hm;Landroidx/compose/material3/ws;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
