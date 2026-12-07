.class public final synthetic Landroidx/compose/material3/carousel/k0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/carousel/f0;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/carousel/f0;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/carousel/k0;->a:Landroidx/compose/material3/carousel/f0;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/carousel/k0;->a:Landroidx/compose/material3/carousel/f0;

    .line 3
    check-cast p1, Landroidx/compose/foundation/gestures/d4;

    .line 5
    check-cast p2, Ljava/lang/Integer;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 10
    move-result p2

    .line 11
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/pager/o1;->Z0(Landroidx/compose/foundation/gestures/d4;I)V

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p1
.end method
