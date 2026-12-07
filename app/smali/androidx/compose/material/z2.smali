.class public final synthetic Landroidx/compose/material/z2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/ui/unit/e;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;

.field public final synthetic c:Landroidx/compose/animation/core/n;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/z2;->a:Landroidx/compose/ui/unit/e;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/z2;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/z2;->c:Landroidx/compose/animation/core/n;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/z2;->a:Landroidx/compose/ui/unit/e;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/z2;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/z2;->c:Landroidx/compose/animation/core/n;

    .line 7
    check-cast p1, Landroidx/compose/material/b3;

    .line 9
    new-instance v3, Landroidx/compose/material/a3;

    .line 11
    invoke-direct {v3, p1, v0, v1, v2}, Landroidx/compose/material/a3;-><init>(Landroidx/compose/material/b3;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/n;)V

    .line 14
    return-object v3
.end method
