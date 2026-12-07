.class public final synthetic Landroidx/compose/material3/j20;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/j20;->a:Lkotlin/jvm/functions/Function1;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/j20;->a:Lkotlin/jvm/functions/Function1;

    .line 3
    check-cast p1, Landroidx/compose/material3/n20;

    .line 5
    new-instance v1, Landroidx/compose/material3/m20;

    .line 7
    invoke-direct {v1, p1, v0}, Landroidx/compose/material3/m20;-><init>(Landroidx/compose/material3/n20;Lkotlin/jvm/functions/Function1;)V

    .line 10
    return-object v1
.end method
