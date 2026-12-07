.class public final Landroidx/core/splashscreen/c$b$b;
.super Ljava/lang/Object;
.source "SplashScreen.kt"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/core/splashscreen/c$b;->v(Landroidx/core/splashscreen/c$e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "androidx/core/splashscreen/c$b$b",
        "Landroid/view/View$OnLayoutChangeListener;",
        "Landroid/view/View;",
        "view",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "oldLeft",
        "oldTop",
        "oldRight",
        "oldBottom",
        "",
        "onLayoutChange",
        "(Landroid/view/View;IIIIIIII)V",
        "core-splashscreen_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x6,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/core/splashscreen/c$b;

.field final synthetic b:Landroidx/core/splashscreen/o;


# direct methods
.method constructor <init>(Landroidx/core/splashscreen/c$b;Landroidx/core/splashscreen/o;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/core/splashscreen/c$b$b;->a:Landroidx/core/splashscreen/c$b;

    .line 3
    iput-object p2, p0, Landroidx/core/splashscreen/c$b$b;->b:Landroidx/core/splashscreen/o;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string p2, "view"

    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroid/view/View;->isAttachedToWindow()Z

    .line 9
    move-result p2

    .line 10
    if-nez p2, :cond_0

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 16
    iget-object p1, p0, Landroidx/core/splashscreen/c$b$b;->a:Landroidx/core/splashscreen/c$b;

    .line 18
    invoke-virtual {p1}, Landroidx/core/splashscreen/c$b;->n()Landroidx/core/splashscreen/c$d;

    .line 21
    move-result-object p1

    .line 22
    invoke-interface {p1}, Landroidx/core/splashscreen/c$d;->a()Z

    .line 25
    move-result p1

    .line 26
    if-nez p1, :cond_1

    .line 28
    iget-object p1, p0, Landroidx/core/splashscreen/c$b$b;->a:Landroidx/core/splashscreen/c$b;

    .line 30
    iget-object p2, p0, Landroidx/core/splashscreen/c$b$b;->b:Landroidx/core/splashscreen/o;

    .line 32
    invoke-virtual {p1, p2}, Landroidx/core/splashscreen/c$b;->e(Landroidx/core/splashscreen/o;)V

    .line 35
    return-void

    .line 36
    :cond_1
    iget-object p1, p0, Landroidx/core/splashscreen/c$b$b;->a:Landroidx/core/splashscreen/c$b;

    .line 38
    iget-object p2, p0, Landroidx/core/splashscreen/c$b$b;->b:Landroidx/core/splashscreen/o;

    .line 40
    invoke-static {p1, p2}, Landroidx/core/splashscreen/c$b;->d(Landroidx/core/splashscreen/c$b;Landroidx/core/splashscreen/o;)V

    .line 43
    return-void
.end method
