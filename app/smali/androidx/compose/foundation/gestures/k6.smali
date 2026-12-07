.class public final synthetic Landroidx/compose/foundation/gestures/k6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/gestures/m6;

.field public final synthetic b:F

.field public final synthetic c:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/gestures/m6;FLkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/k6;->a:Landroidx/compose/foundation/gestures/m6;

    .line 6
    iput p2, p0, Landroidx/compose/foundation/gestures/k6;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/k6;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k6;->a:Landroidx/compose/foundation/gestures/m6;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/k6;->b:F

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/k6;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    check-cast p1, Ljava/lang/Long;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    .line 12
    move-result-wide v3

    .line 13
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/compose/foundation/gestures/m6;->b(Landroidx/compose/foundation/gestures/m6;FLkotlin/jvm/functions/Function1;J)Lkotlin/Unit;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
