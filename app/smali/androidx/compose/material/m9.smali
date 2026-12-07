.class public final synthetic Landroidx/compose/material/m9;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:F

.field public final synthetic b:F

.field public final synthetic c:Landroidx/compose/material/w9;


# direct methods
.method public synthetic constructor <init>(FFLandroidx/compose/material/w9;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material/m9;->a:F

    .line 6
    iput p2, p0, Landroidx/compose/material/m9;->b:F

    .line 8
    iput-object p3, p0, Landroidx/compose/material/m9;->c:Landroidx/compose/material/w9;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material/m9;->a:F

    .line 3
    const/4 v1, 0x0

    .line 4
    iget-object v2, p0, Landroidx/compose/material/m9;->c:Landroidx/compose/material/w9;

    .line 6
    invoke-static {v0, v1, v2}, Landroidx/compose/material/o9;->e(FFLandroidx/compose/material/w9;)F

    .line 9
    move-result v0

    .line 10
    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method
