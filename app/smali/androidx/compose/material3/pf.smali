.class public final synthetic Landroidx/compose/material3/pf;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function0;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroidx/compose/ui/platform/v4;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/pf;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/pf;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/pf;->c:Landroidx/compose/ui/platform/v4;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/pf;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/pf;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/pf;->c:Landroidx/compose/ui/platform/v4;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/compose/material3/ag;->g(Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/platform/v4;)Z

    .line 10
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 12
    return-object v0
.end method
