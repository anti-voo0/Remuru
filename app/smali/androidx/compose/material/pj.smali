.class public final synthetic Landroidx/compose/material/pj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/runtime/b5;

.field public final synthetic c:Landroidx/compose/runtime/b5;

.field public final synthetic d:Landroidx/compose/runtime/d9;

.field public final synthetic e:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic f:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic g:Lkotlin/ranges/ClosedFloatingPointRange;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/ranges/ClosedFloatingPointRange;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/pj;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/pj;->b:Landroidx/compose/runtime/b5;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/pj;->c:Landroidx/compose/runtime/b5;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/pj;->d:Landroidx/compose/runtime/d9;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/pj;->e:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/pj;->f:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/pj;->g:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/pj;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material/pj;->b:Landroidx/compose/runtime/b5;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/pj;->c:Landroidx/compose/runtime/b5;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/pj;->d:Landroidx/compose/runtime/d9;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/pj;->e:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/pj;->f:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/pj;->g:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 15
    move-object v7, p1

    .line 16
    check-cast v7, Landroidx/compose/animation/core/c;

    .line 18
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/oj$c;->j(ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/d9;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/animation/core/c;)Lkotlin/Unit;

    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method
