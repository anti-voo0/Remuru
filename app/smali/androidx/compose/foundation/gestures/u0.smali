.class public final synthetic Landroidx/compose/foundation/gestures/u0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic b:Landroidx/compose/foundation/gestures/d4;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic d:Landroidx/compose/foundation/gestures/v0;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/v0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/u0;->a:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/u0;->b:Landroidx/compose/foundation/gestures/d4;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/u0;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/gestures/u0;->d:Landroidx/compose/foundation/gestures/v0;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/u0;->a:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/u0;->b:Landroidx/compose/foundation/gestures/d4;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/u0;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/u0;->d:Landroidx/compose/foundation/gestures/v0;

    .line 9
    check-cast p1, Landroidx/compose/animation/core/m;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/gestures/v0$a;->j(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/d4;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/v0;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
