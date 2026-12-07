.class public final synthetic Landroidx/compose/material3/mq;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/nq;

.field public final synthetic b:Z

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/foundation/interaction/h;

.field public final synthetic e:Landroidx/compose/material3/j40;

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:F

.field public final synthetic h:F

.field public final synthetic i:I

.field public final synthetic j:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/nq;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/mq;->a:Landroidx/compose/material3/nq;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/mq;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/mq;->c:Z

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/mq;->d:Landroidx/compose/foundation/interaction/h;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/mq;->e:Landroidx/compose/material3/j40;

    .line 14
    iput-object p6, p0, Landroidx/compose/material3/mq;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput p7, p0, Landroidx/compose/material3/mq;->g:F

    .line 18
    iput p8, p0, Landroidx/compose/material3/mq;->h:F

    .line 20
    iput p9, p0, Landroidx/compose/material3/mq;->i:I

    .line 22
    iput p10, p0, Landroidx/compose/material3/mq;->j:I

    .line 24
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/mq;->a:Landroidx/compose/material3/nq;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/mq;->b:Z

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/mq;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/mq;->d:Landroidx/compose/foundation/interaction/h;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/mq;->e:Landroidx/compose/material3/j40;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/mq;->f:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget v6, p0, Landroidx/compose/material3/mq;->g:F

    .line 15
    iget v7, p0, Landroidx/compose/material3/mq;->h:F

    .line 17
    iget v8, p0, Landroidx/compose/material3/mq;->i:I

    .line 19
    iget v9, p0, Landroidx/compose/material3/mq;->j:I

    .line 21
    move-object v10, p1

    .line 22
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 24
    check-cast p2, Ljava/lang/Integer;

    .line 26
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 29
    move-result v11

    .line 30
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/nq;->b(Landroidx/compose/material3/nq;ZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/material3/j40;Landroidx/compose/ui/graphics/j5;FFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 33
    move-result-object p1

    .line 34
    return-object p1
.end method
