.class final Landroidx/compose/ui/platform/AndroidComposeView$b$e;
.super Lkotlin/jvm/internal/Lambda;
.source "AndroidComposeView.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/AndroidComposeView$b;-><init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/ui/layout/f3;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/layout/f3;",
        "",
        "d",
        "(Landroidx/compose/ui/layout/f3;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/platform/AndroidComposeView$b;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b$e;->b:Landroidx/compose/ui/platform/AndroidComposeView$b;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/ui/layout/f3;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b$e;->b:Landroidx/compose/ui/platform/AndroidComposeView$b;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView$b;->gc()Landroidx/compose/runtime/c5;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v1}, Landroidx/compose/runtime/c5;->h()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {v0, v1}, Landroidx/compose/ui/platform/AndroidComposeView$b;->kc(I)V

    .line 14
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b$e;->b:Landroidx/compose/ui/platform/AndroidComposeView$b;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView$b;->hc()I

    .line 19
    move-result v0

    .line 20
    if-lez v0, :cond_0

    .line 22
    invoke-static {}, Landroidx/compose/ui/platform/n1;->f()Z

    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_0

    .line 28
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b$e;->b:Landroidx/compose/ui/platform/AndroidComposeView$b;

    .line 30
    invoke-static {p1, v0}, Landroidx/compose/ui/layout/a4;->e(Landroidx/compose/ui/layout/f3;Landroidx/compose/ui/layout/w3;)V

    .line 33
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/layout/f3;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/platform/AndroidComposeView$b$e;->d(Landroidx/compose/ui/layout/f3;)V

    .line 6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 8
    return-object p1
.end method
