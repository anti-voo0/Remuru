.class public final synthetic Landroidx/compose/material/wi;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/b5;

.field public final synthetic b:Landroidx/compose/runtime/b5;

.field public final synthetic c:Lkotlin/ranges/ClosedFloatingPointRange;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic e:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic f:Landroidx/compose/runtime/d9;

.field public final synthetic g:Lkotlin/ranges/ClosedFloatingPointRange;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/runtime/d9;Lkotlin/ranges/ClosedFloatingPointRange;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/wi;->a:Landroidx/compose/runtime/b5;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/wi;->b:Landroidx/compose/runtime/b5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/wi;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/wi;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/wi;->e:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/wi;->f:Landroidx/compose/runtime/d9;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/wi;->g:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/wi;->a:Landroidx/compose/runtime/b5;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/wi;->b:Landroidx/compose/runtime/b5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/wi;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/wi;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/wi;->e:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/wi;->f:Landroidx/compose/runtime/d9;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/wi;->g:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 15
    check-cast p1, Ljava/lang/Boolean;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 20
    move-result v7

    .line 21
    check-cast p2, Ljava/lang/Float;

    .line 23
    invoke-virtual {p2}, Ljava/lang/Float;->floatValue()F

    .line 26
    move-result v8

    .line 27
    invoke-static/range {v0 .. v8}, Landroidx/compose/material/oj;->w(Landroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Lkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/runtime/d9;Lkotlin/ranges/ClosedFloatingPointRange;ZF)Lkotlin/Unit;

    .line 30
    move-result-object p1

    .line 31
    return-object p1
.end method
