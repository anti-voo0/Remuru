.class public final synthetic Landroidx/compose/material/tl;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Landroidx/compose/animation/core/n;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/tl;->a:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/tl;->b:Landroidx/compose/animation/core/n;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/tl;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/tl;->a:Ljava/lang/Object;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/tl;->b:Landroidx/compose/animation/core/n;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/tl;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    new-instance v3, Landroidx/compose/material/em;

    .line 9
    invoke-direct {v3, v0, v1, v2}, Landroidx/compose/material/em;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V

    .line 12
    return-object v3
.end method
