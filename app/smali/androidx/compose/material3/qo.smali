.class public final synthetic Landroidx/compose/material3/qo;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/he;

.field public final synthetic b:Landroidx/compose/ui/layout/t2;

.field public final synthetic c:Landroidx/compose/ui/layout/t2;

.field public final synthetic d:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/he;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/qo;->a:Landroidx/compose/material3/he;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/qo;->b:Landroidx/compose/ui/layout/t2;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/qo;->c:Landroidx/compose/ui/layout/t2;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/qo;->d:Landroidx/compose/runtime/e5;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/qo;->a:Landroidx/compose/material3/he;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/qo;->b:Landroidx/compose/ui/layout/t2;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/qo;->c:Landroidx/compose/ui/layout/t2;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/qo;->d:Landroidx/compose/runtime/e5;

    .line 9
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 11
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/compose/material3/po$c;->g(Landroidx/compose/material3/he;Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2;Landroidx/compose/runtime/e5;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
