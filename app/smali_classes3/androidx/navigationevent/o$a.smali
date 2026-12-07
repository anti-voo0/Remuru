.class public final Landroidx/navigationevent/o$a;
.super Ljava/lang/Object;
.source "OnBackInvokedInput.android.kt"

# interfaces
.implements Landroid/window/OnBackAnimationCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigationevent/o;->t()Landroid/window/OnBackInvokedCallback;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0007*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006J\u000f\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\t\u00a8\u0006\u000b"
    }
    d2 = {
        "androidx/navigationevent/o$a",
        "Landroid/window/OnBackAnimationCallback;",
        "Landroid/window/BackEvent;",
        "backEvent",
        "",
        "onBackStarted",
        "(Landroid/window/BackEvent;)V",
        "onBackProgressed",
        "onBackInvoked",
        "()V",
        "onBackCancelled",
        "navigationevent"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic a:Landroidx/navigationevent/o;


# direct methods
.method constructor <init>(Landroidx/navigationevent/o;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigationevent/o$a;->a:Landroidx/navigationevent/o;

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public onBackCancelled()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/o$a;->a:Landroidx/navigationevent/o;

    .line 3
    invoke-virtual {v0}, Landroidx/navigationevent/h;->a()V

    .line 6
    return-void
.end method

.method public onBackInvoked()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/o$a;->a:Landroidx/navigationevent/o;

    .line 3
    invoke-virtual {v0}, Landroidx/navigationevent/h;->b()V

    .line 6
    return-void
.end method

.method public onBackProgressed(Landroid/window/BackEvent;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "backEvent"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigationevent/o$a;->a:Landroidx/navigationevent/o;

    .line 8
    invoke-static {p1}, Landroidx/navigationevent/k;->a(Landroid/window/BackEvent;)Landroidx/navigationevent/b;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Landroidx/navigationevent/h;->c(Landroidx/navigationevent/b;)V

    .line 15
    return-void
.end method

.method public onBackStarted(Landroid/window/BackEvent;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "backEvent"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigationevent/o$a;->a:Landroidx/navigationevent/o;

    .line 8
    invoke-static {p1}, Landroidx/navigationevent/k;->a(Landroid/window/BackEvent;)Landroidx/navigationevent/b;

    .line 11
    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Landroidx/navigationevent/h;->d(Landroidx/navigationevent/b;)V

    .line 15
    return-void
.end method
