.class public final synthetic Landroidx/compose/material3/jd;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/g0;

.field public final synthetic b:F

.field public final synthetic c:J

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/g0;FJII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/jd;->a:Landroidx/compose/ui/g0;

    .line 6
    iput p2, p0, Landroidx/compose/material3/jd;->b:F

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/jd;->c:J

    .line 10
    iput p5, p0, Landroidx/compose/material3/jd;->d:I

    .line 12
    iput p6, p0, Landroidx/compose/material3/jd;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/jd;->a:Landroidx/compose/ui/g0;

    .line 3
    iget v1, p0, Landroidx/compose/material3/jd;->b:F

    .line 5
    iget-wide v2, p0, Landroidx/compose/material3/jd;->c:J

    .line 7
    iget v4, p0, Landroidx/compose/material3/jd;->d:I

    .line 9
    iget v5, p0, Landroidx/compose/material3/jd;->e:I

    .line 11
    move-object v6, p1

    .line 12
    check-cast v6, Landroidx/compose/runtime/h0;

    .line 14
    check-cast p2, Ljava/lang/Integer;

    .line 16
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 19
    move-result v7

    .line 20
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/od;->e(Landroidx/compose/ui/g0;FJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
