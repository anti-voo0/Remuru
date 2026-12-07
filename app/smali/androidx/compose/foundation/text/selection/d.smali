.class public final synthetic Landroidx/compose/foundation/text/selection/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/platform/l5;

.field public final synthetic b:J

.field public final synthetic c:Z

.field public final synthetic d:Landroidx/compose/ui/g0;

.field public final synthetic e:Landroidx/compose/foundation/text/selection/a0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/platform/l5;JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/d;->a:Landroidx/compose/ui/platform/l5;

    .line 6
    iput-wide p2, p0, Landroidx/compose/foundation/text/selection/d;->b:J

    .line 8
    iput-boolean p4, p0, Landroidx/compose/foundation/text/selection/d;->c:Z

    .line 10
    iput-object p5, p0, Landroidx/compose/foundation/text/selection/d;->d:Landroidx/compose/ui/g0;

    .line 12
    iput-object p6, p0, Landroidx/compose/foundation/text/selection/d;->e:Landroidx/compose/foundation/text/selection/a0;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/d;->a:Landroidx/compose/ui/platform/l5;

    .line 3
    iget-wide v1, p0, Landroidx/compose/foundation/text/selection/d;->b:J

    .line 5
    iget-boolean v3, p0, Landroidx/compose/foundation/text/selection/d;->c:Z

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/d;->d:Landroidx/compose/ui/g0;

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/text/selection/d;->e:Landroidx/compose/foundation/text/selection/a0;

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
    invoke-static/range {v0 .. v7}, Landroidx/compose/foundation/text/selection/l;->j(Landroidx/compose/ui/platform/l5;JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 23
    move-result-object p1

    .line 24
    return-object p1
.end method
