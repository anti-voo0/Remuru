.class public final synthetic Landroidx/compose/material3/l40;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/n40;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/foundation/interaction/h;

.field public final synthetic e:Landroidx/compose/material3/j40;

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/n40;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/l40;->a:Landroidx/compose/material3/n40;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/l40;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/l40;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/l40;->d:Landroidx/compose/foundation/interaction/h;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/l40;->e:Landroidx/compose/material3/j40;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/l40;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput p7, p0, Landroidx/compose/material3/l40;->g:I

    .line 18
    iput p8, p0, Landroidx/compose/material3/l40;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/l40;->a:Landroidx/compose/material3/n40;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/l40;->b:Z

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/l40;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/l40;->d:Landroidx/compose/foundation/interaction/h;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/l40;->e:Landroidx/compose/material3/j40;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/l40;->f:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget v6, p0, Landroidx/compose/material3/l40;->g:I

    .line 15
    iget v7, p0, Landroidx/compose/material3/l40;->h:I

    .line 17
    move-object v8, p1

    .line 18
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v9

    .line 26
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/n40;->c(Landroidx/compose/material3/n40;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
