.class public final synthetic Landroidx/compose/material/internal/t;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material/internal/v;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/internal/v;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/internal/t;->a:Landroidx/compose/material/internal/v;

    .line 6
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/t;->a:Landroidx/compose/material/internal/v;

    .line 3
    invoke-static {v0}, Landroidx/compose/material/internal/v;->K(Landroidx/compose/material/internal/v;)Z

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method
