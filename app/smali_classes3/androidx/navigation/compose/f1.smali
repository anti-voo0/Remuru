.class public final synthetic Landroidx/navigation/compose/f1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Lkotlinx/coroutines/r0;

.field public final synthetic b:Landroidx/compose/animation/core/l2;

.field public final synthetic c:Landroidx/navigation/p0;


# direct methods
.method public synthetic constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/l2;Landroidx/navigation/p0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/navigation/compose/f1;->a:Lkotlinx/coroutines/r0;

    .line 6
    iput-object p2, p0, Landroidx/navigation/compose/f1;->b:Landroidx/compose/animation/core/l2;

    .line 8
    iput-object p3, p0, Landroidx/navigation/compose/f1;->c:Landroidx/navigation/p0;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/compose/f1;->a:Lkotlinx/coroutines/r0;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/f1;->b:Landroidx/compose/animation/core/l2;

    .line 5
    iget-object v2, p0, Landroidx/navigation/compose/f1;->c:Landroidx/navigation/p0;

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
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/navigation/compose/e1$c;->j(Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/l2;Landroidx/navigation/p0;FF)Lkotlin/Unit;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
