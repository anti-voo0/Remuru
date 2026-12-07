.class public final synthetic Landroidx/compose/foundation/gestures/u4;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic b:Landroidx/compose/foundation/gestures/g5;

.field public final synthetic c:Landroidx/compose/foundation/gestures/m3;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/m3;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/u4;->a:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/u4;->b:Landroidx/compose/foundation/gestures/g5;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/u4;->c:Landroidx/compose/foundation/gestures/m3;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/u4;->a:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/u4;->b:Landroidx/compose/foundation/gestures/g5;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/u4;->c:Landroidx/compose/foundation/gestures/m3;

    .line 7
    check-cast p1, Ljava/lang/Float;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    move-result p1

    .line 13
    check-cast p2, Ljava/lang/Float;

    .line 15
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 18
    move-result p2

    .line 19
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/foundation/gestures/t4$e;->j(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/m3;FF)Lkotlin/Unit;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
