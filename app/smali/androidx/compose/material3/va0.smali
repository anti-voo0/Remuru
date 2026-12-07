.class public final synthetic Landroidx/compose/material3/va0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:Z

.field public final synthetic c:Landroidx/compose/material3/hm;


# direct methods
.method public synthetic constructor <init>(ZZLandroidx/compose/material3/hm;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Landroidx/compose/material3/va0;->a:Z

    .line 6
    iput-boolean p2, p0, Landroidx/compose/material3/va0;->b:Z

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/va0;->c:Landroidx/compose/material3/hm;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/material3/va0;->a:Z

    .line 3
    iget-boolean v1, p0, Landroidx/compose/material3/va0;->b:Z

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/va0;->c:Landroidx/compose/material3/hm;

    .line 7
    check-cast p1, Landroidx/compose/ui/unit/v;

    .line 9
    check-cast p2, Landroidx/compose/ui/unit/c;

    .line 11
    invoke-static {v0, v1, v2, p1, p2}, Landroidx/compose/material3/jb0;->j(ZZLandroidx/compose/material3/hm;Landroidx/compose/ui/unit/v;Landroidx/compose/ui/unit/c;)Lkotlin/Pair;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
