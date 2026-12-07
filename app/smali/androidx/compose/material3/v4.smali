.class public final synthetic Landroidx/compose/material3/v4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Lx0/a;

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Landroidx/compose/material3/s4;

.field public final synthetic e:Landroidx/compose/ui/graphics/drawscope/n;

.field public final synthetic f:Landroidx/compose/ui/graphics/drawscope/n;

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;I)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/v4;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/v4;->b:Lx0/a;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/v4;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/v4;->d:Landroidx/compose/material3/s4;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/v4;->e:Landroidx/compose/ui/graphics/drawscope/n;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/v4;->f:Landroidx/compose/ui/graphics/drawscope/n;

    .line 16
    iput p7, p0, Landroidx/compose/material3/v4;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/v4;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/v4;->b:Lx0/a;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/v4;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/v4;->d:Landroidx/compose/material3/s4;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/v4;->e:Landroidx/compose/ui/graphics/drawscope/n;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/v4;->f:Landroidx/compose/ui/graphics/drawscope/n;

    .line 13
    iget v6, p0, Landroidx/compose/material3/v4;->g:I

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v8

    .line 24
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/c5;->h(ZLx0/a;Landroidx/compose/ui/g0;Landroidx/compose/material3/s4;Landroidx/compose/ui/graphics/drawscope/n;Landroidx/compose/ui/graphics/drawscope/n;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
