.class public final synthetic Landroidx/compose/material3/qq;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Landroidx/compose/foundation/layout/g8;

.field public final synthetic c:Landroidx/compose/ui/e$b;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/e$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/qq;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/qq;->b:Landroidx/compose/foundation/layout/g8;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/qq;->c:Landroidx/compose/ui/e$b;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/qq;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/qq;->b:Landroidx/compose/foundation/layout/g8;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/qq;->c:Landroidx/compose/ui/e$b;

    .line 7
    check-cast p1, Landroidx/compose/ui/graphics/drawscope/c;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/wq;->d(Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/g8;Landroidx/compose/ui/e$b;Landroidx/compose/ui/graphics/drawscope/c;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
