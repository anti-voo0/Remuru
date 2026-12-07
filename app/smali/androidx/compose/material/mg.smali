.class public final synthetic Landroidx/compose/material/mg;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:I

.field public final synthetic c:F

.field public final synthetic d:J


# direct methods
.method public synthetic constructor <init>(JIFJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/material/mg;->a:J

    .line 6
    iput p3, p0, Landroidx/compose/material/mg;->b:I

    .line 8
    iput p4, p0, Landroidx/compose/material/mg;->c:F

    .line 10
    iput-wide p5, p0, Landroidx/compose/material/mg;->d:J

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/material/mg;->a:J

    .line 3
    iget v2, p0, Landroidx/compose/material/mg;->b:I

    .line 5
    iget v3, p0, Landroidx/compose/material/mg;->c:F

    .line 7
    iget-wide v4, p0, Landroidx/compose/material/mg;->d:J

    .line 9
    move-object v6, p1

    .line 10
    check-cast v6, Landroidx/compose/ui/graphics/drawscope/f;

    .line 12
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/xg;->r(JIFJLandroidx/compose/ui/graphics/drawscope/f;)Lkotlin/Unit;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method
