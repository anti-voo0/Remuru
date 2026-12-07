.class public final synthetic Landroidx/compose/animation/core/k1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/e5;

.field public final synthetic b:Landroidx/compose/animation/core/j1;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic d:Lkotlinx/coroutines/r0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/j1;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlinx/coroutines/r0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/k1;->a:Landroidx/compose/runtime/e5;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/core/k1;->b:Landroidx/compose/animation/core/j1;

    .line 8
    iput-object p3, p0, Landroidx/compose/animation/core/k1;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 10
    iput-object p4, p0, Landroidx/compose/animation/core/k1;->d:Lkotlinx/coroutines/r0;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/k1;->a:Landroidx/compose/runtime/e5;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/core/k1;->b:Landroidx/compose/animation/core/j1;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/core/k1;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/core/k1;->d:Lkotlinx/coroutines/r0;

    .line 9
    check-cast p1, Ljava/lang/Long;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 14
    move-result-wide v4

    .line 15
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/j1$b;->j(Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/j1;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlinx/coroutines/r0;J)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
