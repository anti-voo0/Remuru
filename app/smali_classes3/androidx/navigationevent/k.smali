.class public final Landroidx/navigationevent/k;
.super Ljava/lang/Object;
.source "NavigationEvent.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "Landroid/window/BackEvent;",
        "backEvent",
        "Landroidx/navigationevent/b;",
        "a",
        "(Landroid/window/BackEvent;)Landroidx/navigationevent/b;",
        "navigationevent"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroid/window/BackEvent;)Landroidx/navigationevent/b;
    .locals 8
    .param p0    # Landroid/window/BackEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .annotation build Landroidx/annotation/x0;
        value = 0x22
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "backEvent"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0}, Landroidx/activity/d;->a(Landroid/window/BackEvent;)F

    .line 9
    move-result v4

    .line 10
    invoke-static {p0}, Landroidx/activity/e;->a(Landroid/window/BackEvent;)F

    .line 13
    move-result v5

    .line 14
    invoke-static {p0}, Landroidx/activity/f;->a(Landroid/window/BackEvent;)F

    .line 17
    move-result v3

    .line 18
    invoke-static {p0}, Landroidx/activity/g;->a(Landroid/window/BackEvent;)I

    .line 21
    move-result v2

    .line 22
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 24
    const/16 v1, 0x24

    .line 26
    if-lt v0, v1, :cond_0

    .line 28
    invoke-static {p0}, Landroidx/activity/h;->a(Landroid/window/BackEvent;)J

    .line 31
    move-result-wide v0

    .line 32
    :goto_0
    move-wide v6, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_0
    const-wide/16 v0, 0x0

    .line 36
    goto :goto_0

    .line 37
    :goto_1
    new-instance v1, Landroidx/navigationevent/b;

    .line 39
    invoke-direct/range {v1 .. v7}, Landroidx/navigationevent/b;-><init>(IFFFJ)V

    .line 42
    return-object v1
.end method
