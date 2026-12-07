.class public final synthetic Landroidx/compose/material3/cs;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/ui/g0;

.field public final synthetic c:J

.field public final synthetic d:J

.field public final synthetic e:I

.field public final synthetic f:I


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/ui/g0;JJII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/cs;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/cs;->b:Landroidx/compose/ui/g0;

    .line 8
    iput-wide p3, p0, Landroidx/compose/material3/cs;->c:J

    .line 10
    iput-wide p5, p0, Landroidx/compose/material3/cs;->d:J

    .line 12
    iput p7, p0, Landroidx/compose/material3/cs;->e:I

    .line 14
    iput p8, p0, Landroidx/compose/material3/cs;->f:I

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/cs;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/cs;->b:Landroidx/compose/ui/g0;

    .line 5
    iget-wide v2, p0, Landroidx/compose/material3/cs;->c:J

    .line 7
    iget-wide v4, p0, Landroidx/compose/material3/cs;->d:J

    .line 9
    iget v6, p0, Landroidx/compose/material3/cs;->e:I

    .line 11
    iget v7, p0, Landroidx/compose/material3/cs;->f:I

    .line 13
    move-object v8, p1

    .line 14
    check-cast v8, Landroidx/compose/runtime/h0;

    .line 16
    check-cast p2, Ljava/lang/Integer;

    .line 18
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 21
    move-result v9

    .line 22
    invoke-static/range {v0 .. v9}, Landroidx/compose/material3/ps;->k(FLandroidx/compose/ui/g0;JJIILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 25
    move-result-object p1

    .line 26
    return-object p1
.end method
