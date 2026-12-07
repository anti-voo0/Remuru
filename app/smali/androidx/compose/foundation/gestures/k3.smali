.class public final synthetic Landroidx/compose/foundation/gestures/k3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/gestures/j3;

.field public final synthetic b:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic d:Landroidx/compose/foundation/gestures/g5;

.field public final synthetic e:Lkotlin/jvm/internal/Ref$BooleanRef;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$BooleanRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/k3;->a:Landroidx/compose/foundation/gestures/j3;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/k3;->b:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 8
    iput-object p3, p0, Landroidx/compose/foundation/gestures/k3;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 10
    iput-object p4, p0, Landroidx/compose/foundation/gestures/k3;->d:Landroidx/compose/foundation/gestures/g5;

    .line 12
    iput-object p5, p0, Landroidx/compose/foundation/gestures/k3;->e:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/k3;->a:Landroidx/compose/foundation/gestures/j3;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/k3;->b:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/k3;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/k3;->d:Landroidx/compose/foundation/gestures/g5;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/gestures/k3;->e:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 11
    check-cast p1, Ljava/lang/Float;

    .line 13
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 16
    move-result v5

    .line 17
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/j3$c;->j(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$BooleanRef;F)Z

    .line 20
    move-result p1

    .line 21
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
