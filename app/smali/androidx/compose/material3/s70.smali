.class public final synthetic Landroidx/compose/material3/s70;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/layout/t2;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Landroidx/compose/ui/layout/t2;

.field public final synthetic d:J

.field public final synthetic e:F

.field public final synthetic f:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/layout/t2;Ljava/util/List;Landroidx/compose/ui/layout/t2;JFF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/s70;->a:Landroidx/compose/ui/layout/t2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/s70;->b:Ljava/util/List;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/s70;->c:Landroidx/compose/ui/layout/t2;

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/s70;->d:J

    .line 12
    iput p6, p0, Landroidx/compose/material3/s70;->e:F

    .line 14
    iput p7, p0, Landroidx/compose/material3/s70;->f:F

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/s70;->a:Landroidx/compose/ui/layout/t2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/s70;->b:Ljava/util/List;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/s70;->c:Landroidx/compose/ui/layout/t2;

    .line 7
    iget-wide v3, p0, Landroidx/compose/material3/s70;->d:J

    .line 9
    iget v5, p0, Landroidx/compose/material3/s70;->e:F

    .line 11
    iget v6, p0, Landroidx/compose/material3/s70;->f:F

    .line 13
    move-object v7, p1

    .line 14
    check-cast v7, Landroidx/compose/ui/layout/t2$a;

    .line 16
    invoke-static/range {v0 .. v7}, Landroidx/compose/material3/t70$a;->f(Landroidx/compose/ui/layout/t2;Ljava/util/List;Landroidx/compose/ui/layout/t2;JFFLandroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method
