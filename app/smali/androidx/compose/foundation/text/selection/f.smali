.class public final synthetic Landroidx/compose/foundation/text/selection/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/ui/g0;

.field public final synthetic d:Landroidx/compose/foundation/text/selection/a0;


# direct methods
.method public synthetic constructor <init>(JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Landroidx/compose/foundation/text/selection/f;->a:J

    .line 6
    iput-boolean p3, p0, Landroidx/compose/foundation/text/selection/f;->b:Z

    .line 8
    iput-object p4, p0, Landroidx/compose/foundation/text/selection/f;->c:Landroidx/compose/ui/g0;

    .line 10
    iput-object p5, p0, Landroidx/compose/foundation/text/selection/f;->d:Landroidx/compose/foundation/text/selection/a0;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/foundation/text/selection/f;->a:J

    .line 3
    iget-boolean v2, p0, Landroidx/compose/foundation/text/selection/f;->b:Z

    .line 5
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/f;->c:Landroidx/compose/ui/g0;

    .line 7
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/f;->d:Landroidx/compose/foundation/text/selection/a0;

    .line 9
    move-object v5, p1

    .line 10
    check-cast v5, Landroidx/compose/runtime/h0;

    .line 12
    check-cast p2, Ljava/lang/Integer;

    .line 14
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 17
    move-result v6

    .line 18
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/selection/l;->b(JZLandroidx/compose/ui/g0;Landroidx/compose/foundation/text/selection/a0;Landroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
