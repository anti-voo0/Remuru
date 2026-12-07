.class public final Landroidx/compose/ui/platform/s0;
.super Ljava/lang/Object;
.source "AndroidWindowInfo.android.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidWindowInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/AndroidWindowInfo_androidKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,163:1\n30#2:164\n80#3:165\n118#4:166\n*S KotlinDebug\n*F\n+ 1 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/AndroidWindowInfo_androidKt\n*L\n93#1:164\n93#1:165\n102#1:166\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroid/view/View;",
        "view",
        "Landroidx/compose/ui/platform/t1;",
        "a",
        "(Landroid/view/View;)Landroidx/compose/ui/platform/t1;",
        "Landroid/content/Context;",
        "context",
        "b",
        "(Landroid/content/Context;)Landroid/content/Context;",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidWindowInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/AndroidWindowInfo_androidKt\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,163:1\n30#2:164\n80#3:165\n118#4:166\n*S KotlinDebug\n*F\n+ 1 AndroidWindowInfo.android.kt\nandroidx/compose/ui/platform/AndroidWindowInfo_androidKt\n*L\n93#1:164\n93#1:165\n102#1:166\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroid/view/View;)Landroidx/compose/ui/platform/t1;
    .locals 8
    .param p0    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroidx/compose/ui/platform/s0;->b(Landroid/content/Context;)Landroid/content/Context;

    .line 8
    move-result-object v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    sget-object p0, Landroidx/window/layout/z;->a:Landroidx/window/layout/z$a;

    .line 13
    invoke-virtual {p0}, Landroidx/window/layout/z$a;->e()Landroidx/window/layout/z;

    .line 16
    move-result-object p0

    .line 17
    invoke-interface {p0, v0}, Landroidx/window/layout/z;->c(Landroid/content/Context;)Landroidx/window/layout/w;

    .line 20
    move-result-object p0

    .line 21
    sget-object v1, Landroidx/compose/ui/platform/t1;->c:Landroidx/compose/ui/platform/t1$a;

    .line 23
    invoke-virtual {p0}, Landroidx/window/layout/w;->a()Landroid/graphics/Rect;

    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v2}, Landroid/graphics/Rect;->width()I

    .line 30
    move-result v2

    .line 31
    invoke-virtual {p0}, Landroidx/window/layout/w;->a()Landroid/graphics/Rect;

    .line 34
    move-result-object p0

    .line 35
    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    .line 38
    move-result p0

    .line 39
    int-to-long v2, v2

    .line 40
    const/16 v4, 0x20

    .line 42
    shl-long/2addr v2, v4

    .line 43
    int-to-long v4, p0

    .line 44
    const-wide v6, 0xffffffffL

    .line 49
    and-long/2addr v4, v6

    .line 50
    or-long/2addr v2, v4

    .line 51
    invoke-static {v0}, Landroidx/compose/ui/unit/a;->a(Landroid/content/Context;)Landroidx/compose/ui/unit/e;

    .line 54
    move-result-object p0

    .line 55
    invoke-virtual {v1, v2, v3, p0}, Landroidx/compose/ui/platform/t1$a;->b(JLandroidx/compose/ui/unit/e;)Landroidx/compose/ui/platform/t1;

    .line 58
    move-result-object p0

    .line 59
    return-object p0

    .line 60
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 63
    move-result-object v0

    .line 64
    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    .line 67
    move-result-object v0

    .line 68
    invoke-static {p0}, Landroidx/compose/ui/unit/a;->a(Landroid/content/Context;)Landroidx/compose/ui/unit/e;

    .line 71
    move-result-object p0

    .line 72
    sget-object v1, Landroidx/compose/ui/platform/t1;->c:Landroidx/compose/ui/platform/t1$a;

    .line 74
    iget v2, v0, Landroid/content/res/Configuration;->screenWidthDp:I

    .line 76
    int-to-float v2, v2

    .line 77
    iget v0, v0, Landroid/content/res/Configuration;->screenHeightDp:I

    .line 79
    int-to-float v0, v0

    .line 80
    invoke-static {v2, v0}, Landroidx/compose/ui/unit/j;->b(FF)J

    .line 83
    move-result-wide v2

    .line 84
    invoke-virtual {v1, v2, v3, p0}, Landroidx/compose/ui/platform/t1$a;->a(JLandroidx/compose/ui/unit/e;)Landroidx/compose/ui/platform/t1;

    .line 87
    move-result-object p0

    .line 88
    return-object p0
.end method

.method private static final b(Landroid/content/Context;)Landroid/content/Context;
    .locals 2

    .prologue
    .line 1
    :goto_0
    instance-of v0, p0, Landroid/content/ContextWrapper;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_4

    .line 6
    instance-of v0, p0, Landroid/app/Activity;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    return-object p0

    .line 11
    :cond_0
    instance-of v0, p0, Landroid/inputmethodservice/InputMethodService;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    return-object p0

    .line 16
    :cond_1
    instance-of v0, p0, Landroid/app/Application;

    .line 18
    if-eqz v0, :cond_2

    .line 20
    return-object p0

    .line 21
    :cond_2
    check-cast p0, Landroid/content/ContextWrapper;

    .line 23
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 26
    move-result-object v0

    .line 27
    if-nez v0, :cond_3

    .line 29
    return-object v1

    .line 30
    :cond_3
    invoke-virtual {p0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 33
    move-result-object p0

    .line 34
    goto :goto_0

    .line 35
    :cond_4
    return-object v1
.end method
