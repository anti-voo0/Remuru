.class public interface abstract Landroidx/window/layout/util/u;
.super Ljava/lang/Object;
.source "WindowMetricsCompatHelper.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/layout/util/u$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008`\u0018\u0000 \u00072\u00020\u0001:\u0001\u0007J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\'\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000c\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008\u0013\u0010\u000e\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0014\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/window/layout/util/u;",
        "",
        "Landroid/view/WindowMetrics;",
        "windowMetrics",
        "",
        "density",
        "Landroidx/window/layout/w;",
        "a",
        "(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/window/layout/util/l;",
        "densityCompatHelper",
        "b",
        "(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;",
        "Landroid/app/Activity;",
        "activity",
        "c",
        "(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;",
        "d",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/window/layout/util/u$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/layout/util/u$a;->a:Landroidx/window/layout/util/u$a;

    .line 3
    sput-object v0, Landroidx/window/layout/util/u;->a:Landroidx/window/layout/util/u$a;

    .line 5
    return-void
.end method


# virtual methods
.method public abstract a(Landroid/view/WindowMetrics;F)Landroidx/window/layout/w;
    .param p1    # Landroid/view/WindowMetrics;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/x0;
        value = 0x1e
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract b(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/layout/util/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract c(Landroid/app/Activity;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;
    .param p1    # Landroid/app/Activity;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/layout/util/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract d(Landroid/content/Context;Landroidx/window/layout/util/l;)Landroidx/window/layout/w;
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/window/layout/util/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation
.end method
