.class public final synthetic Landroidx/compose/material/pullrefresh/c;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Landroidx/compose/material/pullrefresh/r;


# direct methods
.method public synthetic constructor <init>(ZLandroidx/compose/material/pullrefresh/r;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material/pullrefresh/c;->a:Z

    .line 6
    iput-object p2, p0, Landroidx/compose/material/pullrefresh/c;->b:Landroidx/compose/material/pullrefresh/r;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material/pullrefresh/c;->a:Z

    .line 3
    iget-object v1, p0, Landroidx/compose/material/pullrefresh/c;->b:Landroidx/compose/material/pullrefresh/r;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/material/pullrefresh/j;->g(ZLandroidx/compose/material/pullrefresh/r;)Z

    .line 8
    move-result v0

    .line 9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
