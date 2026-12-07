.class public final Landroidx/compose/ui/window/k$a;
.super Landroidx/core/view/r2$b;
.source "AndroidDialog.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/window/k;-><init>(Landroid/content/Context;Landroid/view/Window;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout$1\n+ 2 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout\n*L\n1#1,831:1\n481#2,12:832\n481#2,12:844\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout$1\n*L\n320#1:832,12\n326#1:844,12\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J%\u0010\u000c\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "androidx/compose/ui/window/k$a",
        "Landroidx/core/view/r2$b;",
        "Landroidx/core/view/r2;",
        "animation",
        "Landroidx/core/view/r2$a;",
        "bounds",
        "e",
        "(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;",
        "Landroidx/core/view/o3;",
        "insets",
        "",
        "runningAnimations",
        "d",
        "(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout$1\n+ 2 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout\n*L\n1#1,831:1\n481#2,12:832\n481#2,12:844\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogLayout$1\n*L\n320#1:832,12\n326#1:844,12\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic e:Landroidx/compose/ui/window/k;


# direct methods
.method constructor <init>(Landroidx/compose/ui/window/k;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/k$a;->e:Landroidx/compose/ui/window/k;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Landroidx/core/view/r2$b;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public d(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/view/o3;",
            "Ljava/util/List<",
            "Landroidx/core/view/r2;",
            ">;)",
            "Landroidx/core/view/o3;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p2, p0, Landroidx/compose/ui/window/k$a;->e:Landroidx/compose/ui/window/k;

    .line 3
    invoke-static {p2}, Landroidx/compose/ui/window/k;->J(Landroidx/compose/ui/window/k;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p2, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 18
    move-result v2

    .line 19
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 22
    move-result v2

    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 26
    move-result v3

    .line 27
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 30
    move-result v3

    .line 31
    invoke-virtual {p2}, Landroid/view/View;->getWidth()I

    .line 34
    move-result v4

    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    .line 38
    move-result v5

    .line 39
    sub-int/2addr v4, v5

    .line 40
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 43
    move-result v4

    .line 44
    invoke-virtual {p2}, Landroid/view/View;->getHeight()I

    .line 47
    move-result p2

    .line 48
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 51
    move-result v1

    .line 52
    sub-int/2addr p2, v1

    .line 53
    invoke-static {v0, p2}, Ljava/lang/Math;->max(II)I

    .line 56
    move-result p2

    .line 57
    if-nez v2, :cond_1

    .line 59
    if-nez v3, :cond_1

    .line 61
    if-nez v4, :cond_1

    .line 63
    if-nez p2, :cond_1

    .line 65
    :goto_0
    return-object p1

    .line 66
    :cond_1
    invoke-virtual {p1, v2, v3, v4, p2}, Landroidx/core/view/o3;->x(IIII)Landroidx/core/view/o3;

    .line 69
    move-result-object p1

    .line 70
    return-object p1
.end method

.method public e(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;
    .locals 6

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/window/k$a;->e:Landroidx/compose/ui/window/k;

    .line 3
    invoke-static {p1}, Landroidx/compose/ui/window/k;->J(Landroidx/compose/ui/window/k;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/4 v0, 0x0

    .line 11
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 14
    move-result-object v1

    .line 15
    invoke-virtual {v1}, Landroid/view/View;->getLeft()I

    .line 18
    move-result v2

    .line 19
    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    .line 22
    move-result v2

    .line 23
    invoke-virtual {v1}, Landroid/view/View;->getTop()I

    .line 26
    move-result v3

    .line 27
    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    .line 30
    move-result v3

    .line 31
    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    .line 34
    move-result v4

    .line 35
    invoke-virtual {v1}, Landroid/view/View;->getRight()I

    .line 38
    move-result v5

    .line 39
    sub-int/2addr v4, v5

    .line 40
    invoke-static {v0, v4}, Ljava/lang/Math;->max(II)I

    .line 43
    move-result v4

    .line 44
    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    .line 47
    move-result p1

    .line 48
    invoke-virtual {v1}, Landroid/view/View;->getBottom()I

    .line 51
    move-result v1

    .line 52
    sub-int/2addr p1, v1

    .line 53
    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    .line 56
    move-result p1

    .line 57
    if-nez v2, :cond_1

    .line 59
    if-nez v3, :cond_1

    .line 61
    if-nez v4, :cond_1

    .line 63
    if-nez p1, :cond_1

    .line 65
    :goto_0
    return-object p2

    .line 66
    :cond_1
    invoke-static {v2, v3, v4, p1}, Landroidx/core/graphics/m;->d(IIII)Landroidx/core/graphics/m;

    .line 69
    move-result-object p1

    .line 70
    invoke-virtual {p2, p1}, Landroidx/core/view/r2$a;->c(Landroidx/core/graphics/m;)Landroidx/core/view/r2$a;

    .line 73
    move-result-object p1

    .line 74
    return-object p1
.end method
