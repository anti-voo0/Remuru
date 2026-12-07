.class public final synthetic Landroidx/compose/material3/vr;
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

.field public final synthetic g:I

.field public final synthetic h:I


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JFJIII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/vr;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/vr;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/vr;->c:J

    .line 10
    iput p5, p0, Landroidx/compose/material3/vr;->d:F

    .line 12
    iput-wide p6, p0, Landroidx/compose/material3/vr;->e:J

    .line 14
    iput p8, p0, Landroidx/compose/material3/vr;->f:I

    .line 16
    iput p9, p0, Landroidx/compose/material3/vr;->g:I

    .line 18
    iput p10, p0, Landroidx/compose/material3/vr;->h:I

    .line 20
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/vr;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/vr;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material3/vr;->c:J

    .line 7
    iget v4, p0, Landroidx/compose/material3/vr;->d:F

    .line 9
    iget-wide v5, p0, Landroidx/compose/material3/vr;->e:J

    .line 11
    iget v7, p0, Landroidx/compose/material3/vr;->f:I

    .line 13
    iget v8, p0, Landroidx/compose/material3/vr;->g:I

    .line 15
    iget v9, p0, Landroidx/compose/material3/vr;->h:I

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
    invoke-static/range {v0 .. v11}, Landroidx/compose/material3/ps;->h(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/g0;JFJIIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 29
    move-result-object p1

    .line 30
    return-object p1
.end method
