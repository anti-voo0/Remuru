.class public final synthetic Landroidx/compose/material3/pulltorefresh/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/compose/material3/internal/o2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/pulltorefresh/s;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/pulltorefresh/s;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pulltorefresh/h;->a:Landroidx/compose/material3/pulltorefresh/s;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pulltorefresh/h;->a:Landroidx/compose/material3/pulltorefresh/s;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/pulltorefresh/s;->a()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method
