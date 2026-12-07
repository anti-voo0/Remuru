.class public interface abstract Landroidx/window/layout/util/l;
.super Ljava/lang/Object;
.source "DensityCompatHelper.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/layout/util/l$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008`\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH&\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\r\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/window/layout/util/l;",
        "",
        "Landroid/content/Context;",
        "context",
        "",
        "a",
        "(Landroid/content/Context;)F",
        "Landroid/content/res/Configuration;",
        "configuration",
        "Landroid/view/WindowMetrics;",
        "windowMetrics",
        "b",
        "(Landroid/content/res/Configuration;Landroid/view/WindowMetrics;)F",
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
.field public static final a:Landroidx/window/layout/util/l$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/layout/util/l$a;->a:Landroidx/window/layout/util/l$a;

    .line 3
    sput-object v0, Landroidx/window/layout/util/l;->a:Landroidx/window/layout/util/l$a;

    .line 5
    return-void
.end method


# virtual methods
.method public abstract a(Landroid/content/Context;)F
    .param p1    # Landroid/content/Context;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract b(Landroid/content/res/Configuration;Landroid/view/WindowMetrics;)F
    .param p1    # Landroid/content/res/Configuration;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/WindowMetrics;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method
