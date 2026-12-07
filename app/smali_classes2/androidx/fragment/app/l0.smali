.class public final Landroidx/fragment/app/l0;
.super Ljava/lang/Object;
.source "FragmentManager.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u001a7\u0010\u0008\u001a\u00020\u0005*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u0006H\u0086\u0008\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a7\u0010\n\u001a\u00020\u0005*\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u0006H\u0087\u0008\u00a2\u0006\u0004\u0008\n\u0010\t\u001aA\u0010\u000c\u001a\u00020\u0005*\u00020\u00002\u0008\u0008\u0002\u0010\u000b\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u00012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0002\u0008\u0006H\u0087\u0008\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/fragment/app/FragmentManager;",
        "",
        "allowStateLoss",
        "Lkotlin/Function1;",
        "Landroidx/fragment/app/w0;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "body",
        "a",
        "(Landroidx/fragment/app/FragmentManager;ZLkotlin/jvm/functions/Function1;)V",
        "c",
        "now",
        "e",
        "(Landroidx/fragment/app/FragmentManager;ZZLkotlin/jvm/functions/Function1;)V",
        "fragment-ktx_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroidx/fragment/app/FragmentManager;ZLkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p0    # Landroidx/fragment/app/FragmentManager;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/FragmentManager;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/fragment/app/w0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    if-eqz p1, :cond_0

    .line 10
    check-cast p0, Landroidx/fragment/app/b;

    .line 12
    const/4 p1, 0x1

    .line 13
    invoke-virtual {p0, p1, p1}, Landroidx/fragment/app/b;->X(ZZ)I

    .line 16
    return-void

    .line 17
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->q()I

    .line 20
    return-void
.end method

.method public static b(Landroidx/fragment/app/FragmentManager;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    const/4 p4, 0x1

    .line 2
    and-int/2addr p3, p4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    if-eqz p1, :cond_1

    .line 15
    check-cast p0, Landroidx/fragment/app/b;

    .line 17
    invoke-virtual {p0, p4, p4}, Landroidx/fragment/app/b;->X(ZZ)I

    .line 20
    return-void

    .line 21
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->q()I

    .line 24
    return-void
.end method

.method public static final c(Landroidx/fragment/app/FragmentManager;ZLkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p0    # Landroidx/fragment/app/FragmentManager;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/FragmentManager;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/fragment/app/w0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    if-eqz p1, :cond_0

    .line 10
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->t()V

    .line 13
    return-void

    .line 14
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->s()V

    .line 17
    return-void
.end method

.method public static synthetic d(Landroidx/fragment/app/FragmentManager;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x1

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p1, 0x0

    .line 6
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    if-eqz p1, :cond_1

    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->t()V

    .line 18
    return-void

    .line 19
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->s()V

    .line 22
    return-void
.end method

.method public static final e(Landroidx/fragment/app/FragmentManager;ZZLkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p0    # Landroidx/fragment/app/FragmentManager;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/fragment/app/FragmentManager;",
            "ZZ",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/fragment/app/w0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "Use commit { .. } or commitNow { .. } extensions"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 4
    move-result-object p0

    .line 5
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    if-eqz p1, :cond_1

    .line 10
    if-eqz p2, :cond_0

    .line 12
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->t()V

    .line 15
    return-void

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->s()V

    .line 19
    return-void

    .line 20
    :cond_1
    if-eqz p2, :cond_2

    .line 22
    check-cast p0, Landroidx/fragment/app/b;

    .line 24
    const/4 p1, 0x1

    .line 25
    invoke-virtual {p0, p1, p1}, Landroidx/fragment/app/b;->X(ZZ)I

    .line 28
    return-void

    .line 29
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->q()I

    .line 32
    return-void
.end method

.method public static f(Landroidx/fragment/app/FragmentManager;ZZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p5, :cond_0

    .line 6
    move p1, v0

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 9
    if-eqz p4, :cond_1

    .line 11
    move p2, v0

    .line 12
    :cond_1
    invoke-virtual {p0}, Landroidx/fragment/app/FragmentManager;->w()Landroidx/fragment/app/w0;

    .line 15
    move-result-object p0

    .line 16
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    if-eqz p1, :cond_3

    .line 21
    if-eqz p2, :cond_2

    .line 23
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->t()V

    .line 26
    return-void

    .line 27
    :cond_2
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->s()V

    .line 30
    return-void

    .line 31
    :cond_3
    if-eqz p2, :cond_4

    .line 33
    check-cast p0, Landroidx/fragment/app/b;

    .line 35
    const/4 p1, 0x1

    .line 36
    invoke-virtual {p0, p1, p1}, Landroidx/fragment/app/b;->X(ZZ)I

    .line 39
    return-void

    .line 40
    :cond_4
    invoke-virtual {p0}, Landroidx/fragment/app/w0;->q()I

    .line 43
    return-void
.end method
