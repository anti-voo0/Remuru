.class public final synthetic Landroidx/compose/material3/i30;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/k30;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:J

.field public final synthetic f:Landroidx/compose/ui/graphics/j5;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/k30;Landroidx/compose/ui/g0;FFJLandroidx/compose/ui/graphics/j5;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/i30;->a:Landroidx/compose/material3/k30;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/i30;->b:Landroidx/compose/ui/g0;

    .line 8
    iput p3, p0, Landroidx/compose/material3/i30;->c:F

    .line 10
    iput p4, p0, Landroidx/compose/material3/i30;->d:F

    .line 12
    iput-wide p5, p0, Landroidx/compose/material3/i30;->e:J

    .line 14
    iput-object p7, p0, Landroidx/compose/material3/i30;->f:Landroidx/compose/ui/graphics/j5;

    .line 16
    iput p8, p0, Landroidx/compose/material3/i30;->g:I

    .line 18
    iput p9, p0, Landroidx/compose/material3/i30;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/i30;->a:Landroidx/compose/material3/k30;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/i30;->b:Landroidx/compose/ui/g0;

    .line 5
    iget v2, p0, Landroidx/compose/material3/i30;->c:F

    .line 7
    iget v3, p0, Landroidx/compose/material3/i30;->d:F

    .line 9
    iget-wide v4, p0, Landroidx/compose/material3/i30;->e:J

    .line 11
    iget-object v6, p0, Landroidx/compose/material3/i30;->f:Landroidx/compose/ui/graphics/j5;

    .line 13
    iget v7, p0, Landroidx/compose/material3/i30;->g:I

    .line 15
    iget v8, p0, Landroidx/compose/material3/i30;->h:I

    .line 17
    move-object v9, p1

    .line 18
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 20
    check-cast p2, Ljava/lang/Integer;

    .line 22
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 25
    move-result v10

    .line 26
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/k30;->a(Landroidx/compose/material3/k30;Landroidx/compose/ui/g0;FFJLandroidx/compose/ui/graphics/j5;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
