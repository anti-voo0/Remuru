.class public final synthetic Landroidx/compose/material/pullrefresh/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material/pullrefresh/r;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/pullrefresh/r;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/pullrefresh/l;->a:Landroidx/compose/material/pullrefresh/r;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material/pullrefresh/l;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/pullrefresh/l;->a:Landroidx/compose/material/pullrefresh/r;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material/pullrefresh/l;->b:Z

    .line 5
    check-cast p1, Landroidx/compose/ui/graphics/j3;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material/pullrefresh/m;->a(Landroidx/compose/material/pullrefresh/r;ZLandroidx/compose/ui/graphics/j3;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
