.class public final synthetic Landroidx/compose/material3/td;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/yd;

.field public final synthetic b:Landroidx/compose/runtime/d9;

.field public final synthetic c:Landroidx/compose/runtime/e5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/yd;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/td;->a:Landroidx/compose/material3/yd;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/td;->b:Landroidx/compose/runtime/d9;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/td;->c:Landroidx/compose/runtime/e5;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/td;->a:Landroidx/compose/material3/yd;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/td;->b:Landroidx/compose/runtime/d9;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/td;->c:Landroidx/compose/runtime/e5;

    .line 7
    check-cast p1, Landroidx/compose/ui/graphics/j3;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/xd;->b(Landroidx/compose/material3/yd;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/e5;Landroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
