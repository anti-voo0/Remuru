.class public final synthetic Landroidx/compose/material3/z00;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/t00;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/t00;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/z00;->a:Landroidx/compose/material3/t00;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/z00;->a:Landroidx/compose/material3/t00;

    .line 3
    invoke-interface {v0}, Landroidx/compose/material3/t00;->dismiss()V

    .line 6
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 8
    return-object v0
.end method
