.class public final synthetic Landroidx/compose/material3/iu;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Landroidx/compose/material3/xv;

.field public final synthetic c:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Landroidx/compose/material3/xv;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/iu;->a:Ljava/lang/String;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/iu;->b:Landroidx/compose/material3/xv;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/iu;->c:Ljava/lang/String;

    .line 10
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/iu;->a:Ljava/lang/String;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/iu;->b:Landroidx/compose/material3/xv;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/iu;->c:Ljava/lang/String;

    .line 7
    check-cast p1, Landroidx/compose/ui/semantics/k0;

    .line 9
    invoke-static {v0, v1, v2, p1}, Landroidx/compose/material3/ju;->h(Ljava/lang/String;Landroidx/compose/material3/xv;Ljava/lang/String;Landroidx/compose/ui/semantics/k0;)Lkotlin/Unit;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
