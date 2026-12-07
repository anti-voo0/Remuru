.class public final synthetic Landroidx/compose/material3/kd;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(FJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/kd;->a:F

    .line 6
    iput-wide p2, p0, Landroidx/compose/material3/kd;->b:J

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/kd;->a:F

    .line 3
    iget-wide v1, p0, Landroidx/compose/material3/kd;->b:J

    .line 5
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/f;

    .line 7
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/od;->c(FJLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
