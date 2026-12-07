.class public final synthetic Landroidx/compose/foundation/text/input/internal/selection/w;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$LongRef;

.field public final synthetic b:Lkotlin/jvm/internal/Ref$LongRef;

.field public final synthetic c:Landroidx/compose/foundation/text/input/internal/selection/a0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/input/internal/selection/w;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/text/input/internal/selection/w;->b:Lkotlin/jvm/internal/Ref$LongRef;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/text/input/internal/selection/w;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/input/internal/selection/w;->a:Lkotlin/jvm/internal/Ref$LongRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/input/internal/selection/w;->b:Lkotlin/jvm/internal/Ref$LongRef;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/input/internal/selection/w;->c:Landroidx/compose/foundation/text/input/internal/selection/a0;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/text/input/internal/selection/a0;->a(Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/jvm/internal/Ref$LongRef;Landroidx/compose/foundation/text/input/internal/selection/a0;)Lkotlin/Unit;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
