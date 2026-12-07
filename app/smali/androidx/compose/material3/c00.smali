.class public final synthetic Landroidx/compose/material3/c00;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/material3/ct;

.field public final synthetic c:Lkotlin/ranges/ClosedFloatingPointRange;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/material3/ct;Lkotlin/ranges/ClosedFloatingPointRange;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/c00;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/c00;->b:Landroidx/compose/material3/ct;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/c00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/c00;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/c00;->b:Landroidx/compose/material3/ct;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/c00;->c:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 7
    check-cast p1, Landroidx/compose/ui/semantics/k0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/i00;->h(ZLandroidx/compose/material3/ct;Lkotlin/ranges/ClosedFloatingPointRange;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
