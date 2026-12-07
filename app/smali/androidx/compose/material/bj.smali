.class public final synthetic Landroidx/compose/material/bj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/b5;

.field public final synthetic b:Landroidx/compose/runtime/b5;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic e:Landroidx/compose/runtime/d9;

.field public final synthetic f:Lkotlin/ranges/ClosedFloatingPointRange;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/runtime/d9;Lkotlin/ranges/ClosedFloatingPointRange;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/bj;->a:Landroidx/compose/runtime/b5;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/bj;->b:Landroidx/compose/runtime/b5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/bj;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/bj;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/bj;->e:Landroidx/compose/runtime/d9;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/bj;->f:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 16
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/bj;->a:Landroidx/compose/runtime/b5;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/bj;->b:Landroidx/compose/runtime/b5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/bj;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/bj;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/bj;->e:Landroidx/compose/runtime/d9;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/bj;->f:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 13
    check-cast p1, Ljava/lang/Float;

    .line 15
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 18
    move-result v6

    .line 19
    invoke-static/range {v0 .. v6}, Landroidx/compose/material/oj;->e(Landroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/runtime/d9;Lkotlin/ranges/ClosedFloatingPointRange;F)Lkotlin/Unit;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method
