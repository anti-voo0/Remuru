.class public final synthetic Landroidx/compose/material3/internal/p0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/internal/x1;

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/ui/window/l;

.field public final synthetic d:Landroidx/compose/ui/unit/x;

.field public final synthetic e:Z

.field public final synthetic f:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/internal/x1;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroidx/compose/ui/unit/x;ZZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/p0;->a:Landroidx/compose/material3/internal/x1;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/p0;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/internal/p0;->c:Landroidx/compose/ui/window/l;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/internal/p0;->d:Landroidx/compose/ui/unit/x;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/material3/internal/p0;->e:Z

    .line 14
    iput-boolean p6, p0, Landroidx/compose/material3/internal/p0;->f:Z

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/p0;->a:Landroidx/compose/material3/internal/x1;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/p0;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/internal/p0;->c:Landroidx/compose/ui/window/l;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/internal/p0;->d:Landroidx/compose/ui/unit/x;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/internal/p0;->e:Z

    .line 11
    iget-boolean v5, p0, Landroidx/compose/material3/internal/p0;->f:Z

    .line 13
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/internal/x1;->s(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroidx/compose/ui/unit/x;ZZ)V

    .line 16
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 18
    return-object v0
.end method
