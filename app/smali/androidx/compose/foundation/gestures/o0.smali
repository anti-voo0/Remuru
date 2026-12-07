.class public final synthetic Landroidx/compose/foundation/gestures/o0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/gestures/n0;

.field public final synthetic b:Landroidx/compose/foundation/gestures/m6;

.field public final synthetic c:Lkotlinx/coroutines/m2;

.field public final synthetic d:Landroidx/compose/foundation/gestures/m3;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Lkotlinx/coroutines/m2;Landroidx/compose/foundation/gestures/m3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/o0;->a:Landroidx/compose/foundation/gestures/n0;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/o0;->b:Landroidx/compose/foundation/gestures/m6;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/o0;->c:Lkotlinx/coroutines/m2;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/gestures/o0;->d:Landroidx/compose/foundation/gestures/m3;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/o0;->a:Landroidx/compose/foundation/gestures/n0;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/o0;->b:Landroidx/compose/foundation/gestures/m6;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/o0;->c:Lkotlinx/coroutines/m2;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/o0;->d:Landroidx/compose/foundation/gestures/m3;

    .line 9
    check-cast p1, Ljava/lang/Float;

    .line 11
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 14
    move-result p1

    .line 15
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/gestures/n0$c$a;->l(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Lkotlinx/coroutines/m2;Landroidx/compose/foundation/gestures/m3;F)Lkotlin/Unit;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method
