.class public final synthetic Landroidx/compose/material3/ns;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:J

.field public final synthetic c:F

.field public final synthetic d:J

.field public final synthetic e:I

.field public final synthetic f:F

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;JFJIFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ns;->a:Landroidx/compose/ui/g0;

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/ns;->b:J

    .line 8
    iput p4, p0, Landroidx/compose/material3/ns;->c:F

    .line 10
    iput-wide p5, p0, Landroidx/compose/material3/ns;->d:J

    .line 12
    iput p7, p0, Landroidx/compose/material3/ns;->e:I

    .line 14
    iput p8, p0, Landroidx/compose/material3/ns;->f:F

    .line 16
    iput p9, p0, Landroidx/compose/material3/ns;->g:I

    .line 18
    iput p10, p0, Landroidx/compose/material3/ns;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ns;->a:Landroidx/compose/ui/g0;

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/ns;->b:J

    .line 5
    iget v3, p0, Landroidx/compose/material3/ns;->c:F

    .line 7
    iget-wide v4, p0, Landroidx/compose/material3/ns;->d:J

    .line 9
    iget v6, p0, Landroidx/compose/material3/ns;->e:I

    .line 11
    iget v7, p0, Landroidx/compose/material3/ns;->f:F

    .line 13
    iget v8, p0, Landroidx/compose/material3/ns;->g:I

    .line 15
    iget v9, p0, Landroidx/compose/material3/ns;->h:I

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/ps;->x(Landroidx/compose/ui/g0;JFJIFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
