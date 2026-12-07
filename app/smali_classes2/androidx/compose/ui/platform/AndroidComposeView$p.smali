.class public final Landroidx/compose/ui/platform/AndroidComposeView$p;
.super Ljava/lang/Object;
.source "AndroidComposeView.android.kt"

# interfaces
.implements Landroidx/compose/ui/input/pointer/c0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/platform/AndroidComposeView;-><init>(Landroid/content/Context;Landroidx/compose/ui/platform/l1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0008*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u0019\u0010\u0007\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0011\u0010\t\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\t\u0010\u0004J\u0019\u0010\n\u001a\u00020\u00062\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u0008R\u0016\u0010\u000c\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u000b\u00a8\u0006\u000e"
    }
    d2 = {
        "androidx/compose/ui/platform/AndroidComposeView$p",
        "Landroidx/compose/ui/input/pointer/c0;",
        "Landroidx/compose/ui/input/pointer/a0;",
        "getIcon",
        "()Landroidx/compose/ui/input/pointer/a0;",
        "value",
        "",
        "b",
        "(Landroidx/compose/ui/input/pointer/a0;)V",
        "c",
        "a",
        "Landroidx/compose/ui/input/pointer/a0;",
        "currentMouseCursorIcon",
        "currentStylusHoverIcon",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private a:Landroidx/compose/ui/input/pointer/a0;

.field private b:Landroidx/compose/ui/input/pointer/a0;

.field final synthetic c:Landroidx/compose/ui/platform/AndroidComposeView;


# direct methods
.method constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$p;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    sget-object p1, Landroidx/compose/ui/input/pointer/a0;->a:Landroidx/compose/ui/input/pointer/a0$a;

    .line 8
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/a0$a;->b()Landroidx/compose/ui/input/pointer/a0;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$p;->a:Landroidx/compose/ui/input/pointer/a0;

    .line 14
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/input/pointer/a0;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$p;->b:Landroidx/compose/ui/input/pointer/a0;

    .line 3
    return-void
.end method

.method public b(Landroidx/compose/ui/input/pointer/a0;)V
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    sget-object p1, Landroidx/compose/ui/input/pointer/a0;->a:Landroidx/compose/ui/input/pointer/a0$a;

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/a0$a;->b()Landroidx/compose/ui/input/pointer/a0;

    .line 8
    move-result-object p1

    .line 9
    :cond_0
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$p;->a:Landroidx/compose/ui/input/pointer/a0;

    .line 11
    sget-object v0, Landroidx/compose/ui/platform/d0;->a:Landroidx/compose/ui/platform/d0;

    .line 13
    iget-object v1, p0, Landroidx/compose/ui/platform/AndroidComposeView$p;->c:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 15
    invoke-virtual {v0, v1, p1}, Landroidx/compose/ui/platform/d0;->a(Landroid/view/View;Landroidx/compose/ui/input/pointer/a0;)V

    .line 18
    return-void
.end method

.method public c()Landroidx/compose/ui/input/pointer/a0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$p;->b:Landroidx/compose/ui/input/pointer/a0;

    .line 3
    return-object v0
.end method

.method public getIcon()Landroidx/compose/ui/input/pointer/a0;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$p;->a:Landroidx/compose/ui/input/pointer/a0;

    .line 3
    return-object v0
.end method
