.class public final synthetic Landroidx/compose/material3/pulltorefresh/k;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/internal/o2;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/internal/o2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/k;->a:Landroidx/compose/material3/internal/o2;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/k;->a:Landroidx/compose/material3/internal/o2;

    .line 3
    invoke-static {v0}, Landroidx/compose/material3/pulltorefresh/q;->c(Landroidx/compose/material3/internal/o2;)F

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
