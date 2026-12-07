.class public final synthetic Landroidx/compose/material3/wv;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/animation/core/n;

.field public final synthetic b:Landroidx/compose/animation/core/n;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/wv;->a:Landroidx/compose/animation/core/n;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/wv;->b:Landroidx/compose/animation/core/n;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/wv;->a:Landroidx/compose/animation/core/n;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/wv;->b:Landroidx/compose/animation/core/n;

    .line 5
    check-cast p1, Ljava/util/List;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material3/xv$a;->b(Landroidx/compose/animation/core/n;Landroidx/compose/animation/core/n;Ljava/util/List;)Landroidx/compose/material3/xv;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
