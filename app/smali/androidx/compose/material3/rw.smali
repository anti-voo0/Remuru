.class public final synthetic Landroidx/compose/material3/rw;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/d9;

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/ui/layout/t2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/t2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/rw;->a:Landroidx/compose/runtime/d9;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/rw;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/rw;->c:Landroidx/compose/ui/layout/t2;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/rw;->a:Landroidx/compose/runtime/d9;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/rw;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/rw;->c:Landroidx/compose/ui/layout/t2;

    .line 7
    check-cast p1, Landroidx/compose/ui/layout/t2$a;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/uw;->e(Landroidx/compose/runtime/d9;ZLandroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/t2$a;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
