.class public final synthetic Landroidx/compose/material3/j60;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/k;

.field public final synthetic b:Landroidx/compose/ui/unit/e;

.field public final synthetic c:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/k;Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/j60;->a:Landroidx/compose/material3/k;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/j60;->b:Landroidx/compose/ui/unit/e;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/j60;->c:Landroidx/compose/runtime/e5;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/j60;->a:Landroidx/compose/material3/k;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/j60;->b:Landroidx/compose/ui/unit/e;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/j60;->c:Landroidx/compose/runtime/e5;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/material3/t70;->d(Landroidx/compose/material3/k;Landroidx/compose/ui/unit/e;Landroidx/compose/runtime/e5;)Z

    .line 10
    move-result v0

    .line 11
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
