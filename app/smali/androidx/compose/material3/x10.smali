.class public final synthetic Landroidx/compose/material3/x10;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/n20;

.field public final synthetic b:Landroidx/compose/ui/unit/e;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/x10;->a:Landroidx/compose/material3/n20;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/x10;->b:Landroidx/compose/ui/unit/e;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/x10;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/x10;->d:Lkotlin/jvm/functions/Function1;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/x10;->a:Landroidx/compose/material3/n20;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/x10;->b:Landroidx/compose/ui/unit/e;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/x10;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/x10;->d:Lkotlin/jvm/functions/Function1;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material3/f20;->h(Landroidx/compose/material3/n20;Landroidx/compose/ui/unit/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Landroidx/compose/material3/m20;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
