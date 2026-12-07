.class public final synthetic Landroidx/compose/foundation/gestures/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic c:Landroidx/compose/foundation/gestures/a;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;


# direct methods
.method public synthetic constructor <init>(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/foundation/gestures/l;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/l;->b:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/l;->c:Landroidx/compose/foundation/gestures/a;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/gestures/l;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/foundation/gestures/l;->a:F

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/l;->b:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/l;->c:Landroidx/compose/foundation/gestures/a;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/l;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    check-cast p1, Landroidx/compose/animation/core/m;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/gestures/k$e;->j(FLkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/a;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
