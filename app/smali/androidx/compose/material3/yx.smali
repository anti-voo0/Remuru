.class public final synthetic Landroidx/compose/material3/yx;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:Landroidx/compose/foundation/layout/qa;

.field public final synthetic e:I

.field public final synthetic f:Lkotlin/jvm/functions/Function2;

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/yx;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/yx;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/compose/material3/yx;->c:J

    .line 10
    iput-object p6, p0, Landroidx/compose/material3/yx;->d:Landroidx/compose/foundation/layout/qa;

    .line 12
    iput p7, p0, Landroidx/compose/material3/yx;->e:I

    .line 14
    iput-object p8, p0, Landroidx/compose/material3/yx;->f:Lkotlin/jvm/functions/Function2;

    .line 16
    iput p9, p0, Landroidx/compose/material3/yx;->g:I

    .line 18
    iput p10, p0, Landroidx/compose/material3/yx;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/yx;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/yx;->b:J

    .line 5
    iget-wide v3, p0, Landroidx/compose/material3/yx;->c:J

    .line 7
    iget-object v5, p0, Landroidx/compose/material3/yx;->d:Landroidx/compose/foundation/layout/qa;

    .line 9
    iget v6, p0, Landroidx/compose/material3/yx;->e:I

    .line 11
    iget-object v7, p0, Landroidx/compose/material3/yx;->f:Lkotlin/jvm/functions/Function2;

    .line 13
    iget v8, p0, Landroidx/compose/material3/yx;->g:I

    .line 15
    iget v9, p0, Landroidx/compose/material3/yx;->h:I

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/cy;->c(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/qa;ILkotlin/jvm/functions/Function2;IILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
