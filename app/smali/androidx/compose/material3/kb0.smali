.class public final synthetic Landroidx/compose/material3/kb0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/c;

.field public final synthetic b:Landroidx/compose/material3/ws;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/c;Landroidx/compose/material3/ws;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/kb0;->a:Landroidx/compose/animation/core/c;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/kb0;->b:Landroidx/compose/material3/ws;

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/kb0;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/kb0;->a:Landroidx/compose/animation/core/c;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/kb0;->b:Landroidx/compose/material3/ws;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/kb0;->c:Z

    .line 7
    check-cast p1, Landroidx/compose/ui/graphics/j3;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/jb0$b;->d(Landroidx/compose/animation/core/c;Landroidx/compose/material3/ws;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
