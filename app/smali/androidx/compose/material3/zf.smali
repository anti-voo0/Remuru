.class public final synthetic Landroidx/compose/material3/zf;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/runtime/e5;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/runtime/e5;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/zf;->a:Landroidx/compose/runtime/e5;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/zf;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/compose/material3/zf;->c:Lkotlin/jvm/functions/Function1;

    .line 10
    iput-boolean p4, p0, Landroidx/compose/material3/zf;->d:Z

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/zf;->a:Landroidx/compose/runtime/e5;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/zf;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/zf;->c:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/zf;->d:Z

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material3/ag$a;->x(Landroidx/compose/runtime/e5;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Z)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
