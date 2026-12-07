.class public final Landroidx/compose/ui/viewinterop/AndroidViewHolder$a;
.super Landroidx/core/view/r2$b;
.source "AndroidViewHolder.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/viewinterop/AndroidViewHolder;-><init>(Landroid/content/Context;Landroidx/compose/runtime/m0;ILandroidx/compose/ui/input/nestedscroll/b;Landroid/view/View;Landroidx/compose/ui/node/z1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J%\u0010\u000c\u001a\u00020\u00082\u0006\u0010\t\u001a\u00020\u00082\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "androidx/compose/ui/viewinterop/AndroidViewHolder$a",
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


# instance fields
.field final synthetic e:Landroidx/compose/ui/viewinterop/AndroidViewHolder;


# direct methods
.method constructor <init>(Landroidx/compose/ui/viewinterop/AndroidViewHolder;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$a;->e:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Landroidx/core/view/r2$b;-><init>(I)V

    .line 7
    return-void
.end method


# virtual methods
.method public d(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;
    .locals 0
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
    iget-object p2, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$a;->e:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 3
    invoke-static {p2, p1}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->y(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/core/view/o3;)Landroidx/core/view/o3;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public e(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;
    .locals 0

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/viewinterop/AndroidViewHolder$a;->e:Landroidx/compose/ui/viewinterop/AndroidViewHolder;

    .line 3
    invoke-static {p1, p2}, Landroidx/compose/ui/viewinterop/AndroidViewHolder;->v(Landroidx/compose/ui/viewinterop/AndroidViewHolder;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
