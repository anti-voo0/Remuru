.class public final synthetic Landroidx/compose/material3/b20;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/m20;

.field public final synthetic b:Z

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/m20;ZZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/b20;->a:Landroidx/compose/material3/m20;

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/b20;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/compose/material3/b20;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/b20;->a:Landroidx/compose/material3/m20;

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/b20;->b:Z

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/b20;->c:Z

    .line 7
    check-cast p1, Landroidx/compose/ui/unit/v;

    .line 9
    check-cast p2, Landroidx/compose/ui/unit/c;

    .line 11
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/material3/f20;->c(Landroidx/compose/material3/m20;ZZLandroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
