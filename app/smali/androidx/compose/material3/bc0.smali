.class public final synthetic Landroidx/compose/material3/bc0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/zl;

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Landroidx/compose/material3/cm;

.field public final synthetic d:Landroidx/compose/ui/unit/x;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/zl;Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/cm;Landroidx/compose/ui/unit/x;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/bc0;->a:Landroidx/compose/material3/zl;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/bc0;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/bc0;->c:Landroidx/compose/material3/cm;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/bc0;->d:Landroidx/compose/ui/unit/x;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/bc0;->a:Landroidx/compose/material3/zl;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/bc0;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/bc0;->c:Landroidx/compose/material3/cm;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/bc0;->d:Landroidx/compose/ui/unit/x;

    .line 9
    invoke-virtual {v0, v1, v2, v3}, Landroidx/compose/material3/zl;->u(Lkotlin/jvm/functions/Function0;Landroidx/compose/material3/cm;Landroidx/compose/ui/unit/x;)V

    .line 12
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 14
    return-object v0
.end method
