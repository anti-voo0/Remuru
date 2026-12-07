.class public final synthetic Landroidx/compose/material/ug;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:J

.field public final synthetic c:Landroidx/compose/ui/graphics/drawscope/n;

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(FJLandroidx/compose/ui/graphics/drawscope/n;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/ug;->a:F

    .line 6
    iput-wide p2, p0, Landroidx/compose/material/ug;->b:J

    .line 8
    iput-object p4, p0, Landroidx/compose/material/ug;->c:Landroidx/compose/ui/graphics/drawscope/n;

    .line 10
    iput-wide p5, p0, Landroidx/compose/material/ug;->d:J

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/ug;->a:F

    .line 3
    iget-wide v1, p0, Landroidx/compose/material/ug;->b:J

    .line 5
    iget-object v3, p0, Landroidx/compose/material/ug;->c:Landroidx/compose/ui/graphics/drawscope/n;

    .line 7
    iget-wide v4, p0, Landroidx/compose/material/ug;->d:J

    .line 9
    move-object v6, p1

    .line 10
    check-cast v6, Landroidx/compose/ui/graphics/drawscope/f;

    .line 12
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/xg;->u(FJLandroidx/compose/ui/graphics/drawscope/n;JLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
