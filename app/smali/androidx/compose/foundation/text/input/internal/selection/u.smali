.class public final synthetic Landroidx/compose/foundation/text/input/internal/selection/u;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$LongRef;

.field public final synthetic b:Landroidx/compose/foundation/text/input/internal/selection/a0;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$LongRef;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/u;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/u;->b:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/selection/u;->c:Lkotlin/jvm/internal/Ref$LongRef;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/u;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/u;->b:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/u;->c:Lkotlin/jvm/internal/Ref$LongRef;

    .line 7
    check-cast p1, Lo0/g;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/foundation/text/input/internal/selection/a0;->k(Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;Lkotlin/jvm/internal/Ref$LongRef;Lo0/g;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
