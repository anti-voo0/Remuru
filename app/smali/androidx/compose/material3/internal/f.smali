.class public final synthetic Landroidx/compose/material3/internal/f;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Landroidx/compose/material3/internal/x2;

.field public final synthetic b:Landroid/view/accessibility/AccessibilityManager;


# direct methods
.method public synthetic constructor <init>(Landroidx/compose/material3/internal/x2;Landroid/view/accessibility/AccessibilityManager;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/internal/f;->a:Landroidx/compose/material3/internal/x2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/f;->b:Landroid/view/accessibility/AccessibilityManager;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/f;->a:Landroidx/compose/material3/internal/x2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/f;->b:Landroid/view/accessibility/AccessibilityManager;

    .line 5
    check-cast p1, Landroidx/lifecycle/d0$a;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/compose/material3/internal/h;->e(Landroidx/compose/material3/internal/x2;Landroid/view/accessibility/AccessibilityManager;Landroidx/lifecycle/d0$a;)Lkotlin/Unit;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
