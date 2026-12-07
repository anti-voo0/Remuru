.class public final synthetic Landroidx/compose/material3/kn;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:Landroidx/compose/material3/he;

.field public final synthetic c:Landroidx/compose/runtime/b5;


# direct methods
.method public synthetic constructor <init>(FLandroidx/compose/material3/he;Landroidx/compose/runtime/b5;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/kn;->a:F

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/kn;->b:Landroidx/compose/material3/he;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/kn;->c:Landroidx/compose/runtime/b5;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/kn;->b:Landroidx/compose/material3/he;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/kn;->c:Landroidx/compose/runtime/b5;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-static {v2, v0, v1}, Landroidx/compose/material3/po;->c(FLandroidx/compose/material3/he;Landroidx/compose/runtime/b5;)F

    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method
