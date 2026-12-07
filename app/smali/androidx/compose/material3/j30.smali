.class public final synthetic Landroidx/compose/material3/j30;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/k30;

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:F

.field public final synthetic d:J

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/k30;Landroidx/compose/ui/g0;FJII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/j30;->a:Landroidx/compose/material3/k30;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/j30;->b:Landroidx/compose/ui/g0;

    .line 8
    iput p3, p0, Landroidx/compose/material3/j30;->c:F

    .line 10
    iput-wide p4, p0, Landroidx/compose/material3/j30;->d:J

    .line 12
    iput p6, p0, Landroidx/compose/material3/j30;->e:I

    .line 14
    iput p7, p0, Landroidx/compose/material3/j30;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/j30;->a:Landroidx/compose/material3/k30;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/j30;->b:Landroidx/compose/ui/g0;

    .line 5
    iget v2, p0, Landroidx/compose/material3/j30;->c:F

    .line 7
    iget-wide v3, p0, Landroidx/compose/material3/j30;->d:J

    .line 9
    iget v5, p0, Landroidx/compose/material3/j30;->e:I

    .line 11
    iget v6, p0, Landroidx/compose/material3/j30;->f:I

    .line 13
    move-object v7, p1

    .line 14
    check-cast v7, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v8

    .line 22
    invoke-static/range {v0 .. v8}, Landroidx/compose/material3/k30;->b(Landroidx/compose/material3/k30;Landroidx/compose/ui/g0;FJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
