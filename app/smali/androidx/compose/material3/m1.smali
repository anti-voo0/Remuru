.class public final synthetic Landroidx/compose/material3/m1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:F


# direct methods
.method public synthetic constructor <init>(FFF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/m1;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/material3/m1;->b:F

    .line 8
    iput p3, p0, Landroidx/compose/material3/m1;->c:F

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/m1;->a:F

    .line 3
    iget v1, p0, Landroidx/compose/material3/m1;->b:F

    .line 5
    iget v2, p0, Landroidx/compose/material3/m1;->c:F

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/material3/p1;->m(FFF)Landroidx/compose/material3/u2;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
