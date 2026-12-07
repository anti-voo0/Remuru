.class public final synthetic Landroidx/compose/material3/qf;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/fc0;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/runtime/e5;

.field public final synthetic d:Landroidx/compose/runtime/c5;

.field public final synthetic e:Landroidx/compose/runtime/c5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/qf;->a:Landroidx/compose/material3/fc0;

    .line 6
    iput p2, p0, Landroidx/compose/material3/qf;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/qf;->c:Landroidx/compose/runtime/e5;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/qf;->d:Landroidx/compose/runtime/c5;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/qf;->e:Landroidx/compose/runtime/c5;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/qf;->a:Landroidx/compose/material3/fc0;

    .line 3
    iget v1, p0, Landroidx/compose/material3/qf;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/qf;->c:Landroidx/compose/runtime/e5;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/qf;->d:Landroidx/compose/runtime/c5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/qf;->e:Landroidx/compose/runtime/c5;

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/layout/j0;

    .line 14
    invoke-static/range {v0 .. v5}, Landroidx/compose/material3/ag;->a(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;Landroidx/compose/runtime/c5;Landroidx/compose/ui/layout/j0;)Lkotlin/Unit;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method
