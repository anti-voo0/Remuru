.class public final synthetic Landroidx/compose/material/dm;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/n;

.field public final synthetic b:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/dm;->a:Landroidx/compose/animation/core/n;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/dm;->b:Lkotlin/jvm/functions/Function1;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/dm;->a:Landroidx/compose/animation/core/n;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/dm;->b:Lkotlin/jvm/functions/Function1;

    .line 5
    new-instance v2, Landroidx/compose/material/em;

    .line 7
    invoke-direct {v2, p1, v0, v1}, Landroidx/compose/material/em;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function1;)V

    .line 10
    return-object v2
.end method
