.class public final synthetic Landroidx/compose/foundation/pager/y;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# instance fields
.field public final synthetic a:Landroidx/compose/foundation/pager/o1;

.field public final synthetic b:Landroidx/compose/ui/unit/x;

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/unit/x;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/pager/y;->a:Landroidx/compose/foundation/pager/o1;

    .line 6
    iput-object p2, p0, Landroidx/compose/foundation/pager/y;->b:Landroidx/compose/ui/unit/x;

    .line 8
    iput p3, p0, Landroidx/compose/foundation/pager/y;->c:F

    .line 10
    return-void
.end method


# virtual methods
.method public final r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/pager/y;->a:Landroidx/compose/foundation/pager/o1;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/pager/y;->b:Landroidx/compose/ui/unit/x;

    .line 5
    iget v2, p0, Landroidx/compose/foundation/pager/y;->c:F

    .line 7
    check-cast p1, Ljava/lang/Float;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 12
    move-result v3

    .line 13
    check-cast p2, Ljava/lang/Float;

    .line 15
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 18
    move-result v4

    .line 19
    check-cast p3, Ljava/lang/Float;

    .line 21
    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    .line 24
    move-result v5

    .line 25
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/snapping/g;->c(Landroidx/compose/foundation/pager/o1;Landroidx/compose/ui/unit/x;FFFF)F

    .line 28
    move-result p1

    .line 29
    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 32
    move-result-object p1

    .line 33
    return-object p1
.end method
