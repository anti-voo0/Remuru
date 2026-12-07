.class public final synthetic Landroidx/compose/material3/h60;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroidx/compose/material3/i80;


# direct methods
.method public synthetic constructor <init>(ILandroidx/compose/material3/i80;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Landroidx/compose/material3/h60;->a:I

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/h60;->b:Landroidx/compose/material3/i80;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/h60;->a:I

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/h60;->b:Landroidx/compose/material3/i80;

    .line 5
    invoke-static {v0, v1}, Landroidx/compose/material3/t70;->g(ILandroidx/compose/material3/i80;)Lkotlin/Unit;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
