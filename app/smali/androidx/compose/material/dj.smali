.class public final synthetic Landroidx/compose/material/dj;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/b5;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$FloatRef;

.field public final synthetic e:Lkotlinx/coroutines/r0;

.field public final synthetic f:Landroidx/compose/material/qi;

.field public final synthetic g:Lkotlin/jvm/functions/Function0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/b5;Ljava/util/List;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlinx/coroutines/r0;Landroidx/compose/material/qi;Lkotlin/jvm/functions/Function0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/dj;->a:Landroidx/compose/runtime/b5;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/dj;->b:Ljava/util/List;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/dj;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/dj;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 12
    iput-object p5, p0, Landroidx/compose/material/dj;->e:Lkotlinx/coroutines/r0;

    .line 14
    iput-object p6, p0, Landroidx/compose/material/dj;->f:Landroidx/compose/material/qi;

    .line 16
    iput-object p7, p0, Landroidx/compose/material/dj;->g:Lkotlin/jvm/functions/Function0;

    .line 18
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/dj;->a:Landroidx/compose/runtime/b5;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/dj;->b:Ljava/util/List;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/dj;->c:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/dj;->d:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 9
    iget-object v4, p0, Landroidx/compose/material/dj;->e:Lkotlinx/coroutines/r0;

    .line 11
    iget-object v5, p0, Landroidx/compose/material/dj;->f:Landroidx/compose/material/qi;

    .line 13
    iget-object v6, p0, Landroidx/compose/material/dj;->g:Lkotlin/jvm/functions/Function0;

    .line 15
    check-cast p1, Ljava/lang/Float;

    .line 17
    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    .line 20
    move-result v7

    .line 21
    invoke-static/range {v0 .. v7}, Landroidx/compose/material/oj;->p(Landroidx/compose/runtime/b5;Ljava/util/List;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlinx/coroutines/r0;Landroidx/compose/material/qi;Lkotlin/jvm/functions/Function0;F)Lkotlin/Unit;

    .line 24
    move-result-object p1

    .line 25
    return-object p1
.end method
