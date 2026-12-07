.class public final synthetic Landroidx/compose/material/h5;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material/c5;

.field public final synthetic b:Landroidx/compose/runtime/d9;

.field public final synthetic c:Landroidx/compose/runtime/d9;

.field public final synthetic d:Landroidx/compose/runtime/d9;

.field public final synthetic e:Landroidx/compose/runtime/d9;

.field public final synthetic f:Landroidx/compose/runtime/d9;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/c5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/h5;->a:Landroidx/compose/material/c5;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/h5;->b:Landroidx/compose/runtime/d9;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/h5;->c:Landroidx/compose/runtime/d9;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/h5;->d:Landroidx/compose/runtime/d9;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/h5;->e:Landroidx/compose/runtime/d9;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/h5;->f:Landroidx/compose/runtime/d9;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/h5;->a:Landroidx/compose/material/c5;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/h5;->b:Landroidx/compose/runtime/d9;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/h5;->c:Landroidx/compose/runtime/d9;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/h5;->d:Landroidx/compose/runtime/d9;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/h5;->e:Landroidx/compose/runtime/d9;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/h5;->f:Landroidx/compose/runtime/d9;

    .line 13
    move-object v6, p1

    .line 14
    check-cast v6, Landroidx/compose/ui/graphics/drawscope/f;

    .line 16
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/m5;->c(Landroidx/compose/material/c5;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/d9;Landroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
