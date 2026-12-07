.class public final Landroidx/activity/f1$a;
.super Landroidx/navigationevent/e;
.source "OnBackPressedCallback.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/activity/f1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/navigationevent/e<",
        "Landroidx/navigationevent/g;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\t\u0008\u0000\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0014\u00a2\u0006\u0004\u0008\u0010\u0010\u000fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0012R*\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138\u0006@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/activity/f1$a;",
        "Landroidx/navigationevent/e;",
        "Landroidx/navigationevent/g;",
        "Landroidx/activity/f1;",
        "onBackPressedCallback",
        "info",
        "<init>",
        "(Landroidx/activity/f1;Landroidx/navigationevent/g;)V",
        "Landroidx/navigationevent/b;",
        "event",
        "",
        "s",
        "(Landroidx/navigationevent/b;)V",
        "r",
        "q",
        "()V",
        "p",
        "h",
        "Landroidx/activity/f1;",
        "",
        "value",
        "i",
        "Z",
        "F",
        "()Z",
        "G",
        "(Z)V",
        "isLifecycleActive",
        "activity"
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
.field private final h:Landroidx/activity/f1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Z


# direct methods
.method public constructor <init>(Landroidx/activity/f1;Landroidx/navigationevent/g;)V
    .locals 1
    .param p1    # Landroidx/activity/f1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/navigationevent/g;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "onBackPressedCallback"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "info"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Landroidx/activity/f1;->isEnabled()Z

    .line 14
    move-result v0

    .line 15
    invoke-direct {p0, p2, v0}, Landroidx/navigationevent/e;-><init>(Landroidx/navigationevent/g;Z)V

    .line 18
    iput-object p1, p0, Landroidx/activity/f1$a;->h:Landroidx/activity/f1;

    .line 20
    const/4 p1, 0x1

    .line 21
    iput-boolean p1, p0, Landroidx/activity/f1$a;->i:Z

    .line 23
    return-void
.end method


# virtual methods
.method public final F()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/activity/f1$a;->i:Z

    .line 3
    return v0
.end method

.method public final G(Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/activity/f1$a;->i:Z

    .line 3
    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/activity/f1$a;->h:Landroidx/activity/f1;

    .line 7
    invoke-virtual {p1}, Landroidx/activity/f1;->isEnabled()Z

    .line 10
    move-result p1

    .line 11
    if-eqz p1, :cond_0

    .line 13
    const/4 p1, 0x1

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 p1, 0x0

    .line 16
    :goto_0
    invoke-virtual {p0, p1}, Landroidx/navigationevent/e;->y(Z)V

    .line 19
    return-void
.end method

.method protected p()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/f1$a;->h:Landroidx/activity/f1;

    .line 3
    invoke-virtual {v0}, Landroidx/activity/f1;->handleOnBackCancelled()V

    .line 6
    return-void
.end method

.method protected q()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/activity/f1$a;->h:Landroidx/activity/f1;

    .line 3
    invoke-virtual {v0}, Landroidx/activity/f1;->handleOnBackPressed()V

    .line 6
    return-void
.end method

.method protected r(Landroidx/navigationevent/b;)V
    .locals 2
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/activity/f1$a;->h:Landroidx/activity/f1;

    .line 8
    new-instance v1, Landroidx/activity/m;

    .line 10
    invoke-direct {v1, p1}, Landroidx/activity/m;-><init>(Landroidx/navigationevent/b;)V

    .line 13
    invoke-virtual {v0, v1}, Landroidx/activity/f1;->handleOnBackProgressed(Landroidx/activity/m;)V

    .line 16
    return-void
.end method

.method protected s(Landroidx/navigationevent/b;)V
    .locals 2
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/activity/f1$a;->h:Landroidx/activity/f1;

    .line 8
    new-instance v1, Landroidx/activity/m;

    .line 10
    invoke-direct {v1, p1}, Landroidx/activity/m;-><init>(Landroidx/navigationevent/b;)V

    .line 13
    invoke-virtual {v0, v1}, Landroidx/activity/f1;->handleOnBackStarted(Landroidx/activity/m;)V

    .line 16
    return-void
.end method
