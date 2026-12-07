.class public final synthetic Landroidx/compose/animation/core/b;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/c;

.field public final synthetic b:Landroidx/compose/animation/core/p;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Lkotlin/jvm/internal/Ref$BooleanRef;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$BooleanRef;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/core/b;->a:Landroidx/compose/animation/core/c;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/core/b;->b:Landroidx/compose/animation/core/p;

    .line 8
    iput-object p3, p0, Landroidx/compose/animation/core/b;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/animation/core/b;->d:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/b;->a:Landroidx/compose/animation/core/c;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/core/b;->b:Landroidx/compose/animation/core/p;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/core/b;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/core/b;->d:Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 9
    check-cast p1, Landroidx/compose/animation/core/m;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/animation/core/c$a;->j(Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
