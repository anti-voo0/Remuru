.class final Landroidx/compose/ui/autofill/c$c;
.super Lkotlin/jvm/internal/Lambda;
.source "AndroidAutofillManager.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function4;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/autofill/c;->n(Landroidx/compose/ui/semantics/u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function4<",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "",
        "left",
        "top",
        "right",
        "bottom",
        "",
        "d",
        "(IIII)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/autofill/c;

.field final synthetic c:Landroidx/compose/ui/semantics/u;


# direct methods
.method constructor <init>(Landroidx/compose/ui/autofill/c;Landroidx/compose/ui/semantics/u;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/autofill/c$c;->b:Landroidx/compose/ui/autofill/c;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/autofill/c$c;->c:Landroidx/compose/ui/semantics/u;

    .line 5
    const/4 p1, 0x4

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic H(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Number;

    .line 3
    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    .line 6
    move-result p1

    .line 7
    check-cast p2, Ljava/lang/Number;

    .line 9
    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    .line 12
    move-result p2

    .line 13
    check-cast p3, Ljava/lang/Number;

    .line 15
    invoke-virtual {p3}, Ljava/lang/Number;->intValue()I

    .line 18
    move-result p3

    .line 19
    check-cast p4, Ljava/lang/Number;

    .line 21
    invoke-virtual {p4}, Ljava/lang/Number;->intValue()I

    .line 24
    move-result p4

    .line 25
    invoke-virtual {p0, p1, p2, p3, p4}, Landroidx/compose/ui/autofill/c$c;->d(IIII)V

    .line 28
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 30
    return-object p1
.end method

.method public final d(IIII)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/autofill/c$c;->b:Landroidx/compose/ui/autofill/c;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/autofill/c;->d(Landroidx/compose/ui/autofill/c;)Landroid/graphics/Rect;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0, p1, p2, p3, p4}, Landroid/graphics/Rect;->set(IIII)V

    .line 10
    iget-object p1, p0, Landroidx/compose/ui/autofill/c$c;->b:Landroidx/compose/ui/autofill/c;

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/autofill/c;->f()Landroidx/compose/ui/autofill/d0;

    .line 15
    move-result-object p1

    .line 16
    iget-object p2, p0, Landroidx/compose/ui/autofill/c$c;->b:Landroidx/compose/ui/autofill/c;

    .line 18
    invoke-static {p2}, Landroidx/compose/ui/autofill/c;->e(Landroidx/compose/ui/autofill/c;)Landroid/view/View;

    .line 21
    move-result-object p2

    .line 22
    iget-object p3, p0, Landroidx/compose/ui/autofill/c$c;->c:Landroidx/compose/ui/semantics/u;

    .line 24
    invoke-interface {p3}, Landroidx/compose/ui/layout/q0;->Z()I

    .line 27
    move-result p3

    .line 28
    iget-object p4, p0, Landroidx/compose/ui/autofill/c$c;->b:Landroidx/compose/ui/autofill/c;

    .line 30
    invoke-static {p4}, Landroidx/compose/ui/autofill/c;->d(Landroidx/compose/ui/autofill/c;)Landroid/graphics/Rect;

    .line 33
    move-result-object p4

    .line 34
    invoke-interface {p1, p2, p3, p4}, Landroidx/compose/ui/autofill/d0;->d(Landroid/view/View;ILandroid/graphics/Rect;)V

    .line 37
    return-void
.end method
