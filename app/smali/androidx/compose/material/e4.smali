.class public final synthetic Landroidx/compose/material/e4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/material/k4;

.field public final synthetic c:F

.field public final synthetic d:Landroidx/compose/ui/graphics/j5;

.field public final synthetic e:F

.field public final synthetic f:J

.field public final synthetic g:J

.field public final synthetic h:Lkotlin/jvm/functions/Function3;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/material/k4;FLandroidx/compose/ui/graphics/j5;FJJLkotlin/jvm/functions/Function3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/e4;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/e4;->b:Landroidx/compose/material/k4;

    .line 8
    iput p3, p0, Landroidx/compose/material/e4;->c:F

    .line 10
    iput-object p4, p0, Landroidx/compose/material/e4;->d:Landroidx/compose/ui/graphics/j5;

    .line 12
    iput p5, p0, Landroidx/compose/material/e4;->e:F

    .line 14
    iput-wide p6, p0, Landroidx/compose/material/e4;->f:J

    .line 16
    iput-wide p8, p0, Landroidx/compose/material/e4;->g:J

    .line 18
    iput-object p10, p0, Landroidx/compose/material/e4;->h:Lkotlin/jvm/functions/Function3;

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/e4;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material/e4;->b:Landroidx/compose/material/k4;

    .line 5
    iget v2, p0, Landroidx/compose/material/e4;->c:F

    .line 7
    iget-object v3, p0, Landroidx/compose/material/e4;->d:Landroidx/compose/ui/graphics/j5;

    .line 9
    iget v4, p0, Landroidx/compose/material/e4;->e:F

    .line 11
    iget-wide v5, p0, Landroidx/compose/material/e4;->f:J

    .line 13
    iget-wide v7, p0, Landroidx/compose/material/e4;->g:J

    .line 15
    iget-object v9, p0, Landroidx/compose/material/e4;->h:Lkotlin/jvm/functions/Function3;

    .line 17
    move-object v10, p1

    .line 18
    check-cast v10, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v11

    .line 26
    invoke-static/range {v0 .. v11}, Landroidx/compose/material/i4;->c(ZLandroidx/compose/material/k4;FLandroidx/compose/ui/graphics/j5;FJJLkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
