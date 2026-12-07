.class public final synthetic Landroidx/compose/foundation/text/input/internal/selection/q;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$LongRef;

.field public final synthetic b:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field public final synthetic c:Landroidx/compose/foundation/text/m4;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$LongRef;

.field public final synthetic e:Z


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->b:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->c:Landroidx/compose/foundation/text/m4;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->d:Lkotlin/jvm/internal/Ref$LongRef;

    .line 12
    iput-boolean p5, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->e:Z

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->b:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->c:Landroidx/compose/foundation/text/m4;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->d:Lkotlin/jvm/internal/Ref$LongRef;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/foundation/text/input/internal/selection/q;->e:Z

    .line 11
    move-object v5, p1

    .line 12
    check-cast v5, Landroidx/compose/ui/input/pointer/f0;

    .line 14
    move-object v6, p2

    .line 15
    check-cast v6, Lo0/g;

    .line 17
    invoke-static/range {v0 .. v6}, Landroidx/compose/foundation/text/input/internal/selection/a0;->g(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/m4;Lkotlin/jvm/internal/Ref$LongRef;ZLandroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;

    .line 20
    move-result-object p1

    .line 21
    return-object p1
.end method
