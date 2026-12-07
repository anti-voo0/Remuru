.class public final synthetic Landroidx/compose/material3/sr;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:J

.field public final synthetic c:J

.field public final synthetic d:I

.field public final synthetic e:F

.field public final synthetic f:I

.field public final synthetic g:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;JJIFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/sr;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/sr;->b:J

    .line 8
    iput-wide p4, p0, Landroidx/compose/material3/sr;->c:J

    .line 10
    iput p6, p0, Landroidx/compose/material3/sr;->d:I

    .line 12
    iput p7, p0, Landroidx/compose/material3/sr;->e:F

    .line 14
    iput p8, p0, Landroidx/compose/material3/sr;->f:I

    .line 16
    iput p9, p0, Landroidx/compose/material3/sr;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/sr;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/sr;->b:J

    .line 5
    iget-wide v3, p0, Landroidx/compose/material3/sr;->c:J

    .line 7
    iget v5, p0, Landroidx/compose/material3/sr;->d:I

    .line 9
    iget v6, p0, Landroidx/compose/material3/sr;->e:F

    .line 11
    iget v7, p0, Landroidx/compose/material3/sr;->f:I

    .line 13
    iget v8, p0, Landroidx/compose/material3/sr;->g:I

    .line 15
    move-object v9, p1

    .line 16
    check-cast v9, Landroidx/compose/runtime/h0;

    .line 18
    check-cast p2, Ljava/lang/Integer;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 23
    move-result v10

    .line 24
    invoke-static/range {v0 .. v10}, Landroidx/compose/material3/ps;->g(Landroidx/compose/ui/g0;JJIFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method
