.class public final synthetic Landroidx/compose/material3/internal/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lkotlin/jvm/functions/Function0;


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
    iput-object p1, p0, Landroidx/compose/material3/internal/g;->a:Landroidx/compose/material3/internal/x2;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/internal/g;->b:Landroid/view/accessibility/AccessibilityManager;

    .line 8
    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/internal/g;->a:Landroidx/compose/material3/internal/x2;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/internal/g;->b:Landroid/view/accessibility/AccessibilityManager;

    .line 5
    invoke-virtual {v0, v1}, Landroidx/compose/material3/internal/x2;->c0(Landroid/view/accessibility/AccessibilityManager;)V

    .line 8
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object v0
.end method
