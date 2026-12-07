.class public final Landroidx/navigation/t1$b$a;
.super Landroidx/navigation/t3;
.source "NavDeepLinkBuilder.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/t1$b;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/navigation/t3<",
        "Landroidx/navigation/a2;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00001\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J=\u0010\r\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u000e\u0010\u0008\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00072\u0008\u0010\n\u001a\u0004\u0018\u00010\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "androidx/navigation/t1$b$a",
        "Landroidx/navigation/t3;",
        "Landroidx/navigation/a2;",
        "c",
        "()Landroidx/navigation/a2;",
        "destination",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "args",
        "Landroidx/navigation/y2;",
        "navOptions",
        "Landroidx/navigation/t3$a;",
        "navigatorExtras",
        "g",
        "(Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)Landroidx/navigation/a2;",
        "",
        "p",
        "()Z",
        "navigation-runtime_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/navigation/t3;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public c()Landroidx/navigation/a2;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/a2;

    .line 3
    const-string v1, "permissive"

    .line 5
    invoke-direct {v0, v1}, Landroidx/navigation/a2;-><init>(Ljava/lang/String;)V

    .line 8
    return-object v0
.end method

.method public g(Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)Landroidx/navigation/a2;
    .locals 0

    .prologue
    .line 1
    const-string p2, "destination"

    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 8
    const-string p2, "navigate is not supported"

    .line 10
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public p()Z
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 3
    const-string v1, "popBackStack is not supported"

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method
