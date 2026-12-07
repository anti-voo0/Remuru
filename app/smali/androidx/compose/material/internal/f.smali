.class public final synthetic Landroidx/compose/material/internal/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# instance fields
.field public final synthetic a:Landroidx/compose/material/internal/v;

.field public final synthetic b:Lkotlin/jvm/functions/Function0;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Landroidx/compose/ui/unit/x;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material/internal/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material/internal/f;->a:Landroidx/compose/material/internal/v;

    .line 6
    iput-object p2, p0, Landroidx/compose/material/internal/f;->b:Lkotlin/jvm/functions/Function0;

    .line 8
    iput-object p3, p0, Landroidx/compose/material/internal/f;->c:Ljava/lang/String;

    .line 10
    iput-object p4, p0, Landroidx/compose/material/internal/f;->d:Landroidx/compose/ui/unit/x;

    .line 12
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material/internal/f;->a:Landroidx/compose/material/internal/v;

    .line 3
    iget-object v1, p0, Landroidx/compose/material/internal/f;->b:Lkotlin/jvm/functions/Function0;

    .line 5
    iget-object v2, p0, Landroidx/compose/material/internal/f;->c:Ljava/lang/String;

    .line 7
    iget-object v3, p0, Landroidx/compose/material/internal/f;->d:Landroidx/compose/ui/unit/x;

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/compose/material/internal/n;->c(Landroidx/compose/material/internal/v;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/ui/unit/x;)Lkotlin/Unit;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method
