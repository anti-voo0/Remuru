.class public final synthetic Landroidx/compose/material3/e00;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:I

.field public final synthetic d:Lkotlin/jvm/functions/Function0;

.field public final synthetic e:Lkotlin/ranges/ClosedFloatingPointRange;


# direct methods
.method public synthetic constructor <init>(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/e00;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/material3/e00;->b:F

    .line 8
    iput p3, p0, Landroidx/compose/material3/e00;->c:I

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/e00;->d:Lkotlin/jvm/functions/Function0;

    .line 12
    iput-object p5, p0, Landroidx/compose/material3/e00;->e:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 14
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/e00;->a:F

    .line 3
    iget v1, p0, Landroidx/compose/material3/e00;->b:F

    .line 5
    iget v2, p0, Landroidx/compose/material3/e00;->c:I

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/e00;->d:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/e00;->e:Lkotlin/ranges/ClosedFloatingPointRange;

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/compose/material3/i00;->e(FFILkotlin/jvm/functions/Function0;Lkotlin/ranges/ClosedFloatingPointRange;)Landroidx/compose/material3/ct;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
