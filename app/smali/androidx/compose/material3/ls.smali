.class public final synthetic Landroidx/compose/material3/ls;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:J

.field public final synthetic d:F

.field public final synthetic e:J

.field public final synthetic f:I

.field public final synthetic g:F

.field public final synthetic h:I

.field public final synthetic i:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JFJIFII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/ls;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/ls;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/ls;->c:J

    .line 10
    iput p5, p0, Landroidx/compose/material3/ls;->d:F

    .line 12
    iput-wide p6, p0, Landroidx/compose/material3/ls;->e:J

    .line 14
    iput p8, p0, Landroidx/compose/material3/ls;->f:I

    .line 16
    iput p9, p0, Landroidx/compose/material3/ls;->g:F

    .line 18
    iput p10, p0, Landroidx/compose/material3/ls;->h:I

    .line 20
    iput p11, p0, Landroidx/compose/material3/ls;->i:I

    .line 22
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/ls;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/ls;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material3/ls;->c:J

    .line 7
    iget v4, p0, Landroidx/compose/material3/ls;->d:F

    .line 9
    iget-wide v5, p0, Landroidx/compose/material3/ls;->e:J

    .line 11
    iget v7, p0, Landroidx/compose/material3/ls;->f:I

    .line 13
    iget v8, p0, Landroidx/compose/material3/ls;->g:F

    .line 15
    iget v9, p0, Landroidx/compose/material3/ls;->h:I

    .line 17
    iget v10, p0, Landroidx/compose/material3/ls;->i:I

    .line 19
    move-object v11, p1

    .line 20
    check-cast v11, Landroidx/compose/runtime/h0;

    .line 22
    check-cast p2, Ljava/lang/Integer;

    .line 24
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 27
    move-result v12

    .line 28
    invoke-static/range {v0 .. v12}, Landroidx/compose/material3/ps;->u(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JFJIFIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 31
    move-result-object p1

    .line 32
    return-object p1
.end method
