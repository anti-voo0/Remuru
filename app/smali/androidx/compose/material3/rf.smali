.class public final synthetic Landroidx/compose/material3/rf;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/fc0;

.field public final synthetic b:I

.field public final synthetic c:Landroidx/compose/runtime/e5;

.field public final synthetic d:Landroidx/compose/runtime/c5;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/rf;->a:Landroidx/compose/material3/fc0;

    .line 6
    iput p2, p0, Landroidx/compose/material3/rf;->b:I

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/rf;->c:Landroidx/compose/runtime/e5;

    .line 10
    iput-object p4, p0, Landroidx/compose/material3/rf;->d:Landroidx/compose/runtime/c5;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/rf;->a:Landroidx/compose/material3/fc0;

    .line 3
    iget v1, p0, Landroidx/compose/material3/rf;->b:I

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/rf;->c:Landroidx/compose/runtime/e5;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/rf;->d:Landroidx/compose/runtime/c5;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material3/ag;->d(Landroidx/compose/material3/fc0;ILandroidx/compose/runtime/e5;Landroidx/compose/runtime/c5;)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
