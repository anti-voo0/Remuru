.class public final synthetic Landroidx/compose/foundation/gestures/f6;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/Ref$ObjectRef;

.field public final synthetic b:Landroidx/compose/foundation/gestures/u5;

.field public final synthetic c:J


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/u5;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/gestures/f6;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/gestures/f6;->b:Landroidx/compose/foundation/gestures/u5;

    .line 8
    iput-wide p3, p0, Landroidx/compose/foundation/gestures/f6;->c:J

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/f6;->a:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/f6;->b:Landroidx/compose/foundation/gestures/u5;

    .line 5
    iget-wide v2, p0, Landroidx/compose/foundation/gestures/f6;->c:J

    .line 7
    check-cast p1, Landroidx/compose/animation/core/m;

    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/foundation/gestures/g6$a;->j(Lkotlin/jvm/internal/Ref$ObjectRef;Landroidx/compose/foundation/gestures/u5;JLandroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
