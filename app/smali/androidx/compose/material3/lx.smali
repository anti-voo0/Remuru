.class public final synthetic Landroidx/compose/material3/lx;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/sx;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/sx;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/lx;->a:Landroidx/compose/material3/sx;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/lx;->a:Landroidx/compose/material3/sx;

    .line 3
    invoke-static {v0}, Landroidx/compose/material3/sx;->b(Landroidx/compose/material3/sx;)Landroidx/compose/animation/core/n;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
