.class public final Landroidx/lifecycle/b0$b;
.super Ljava/lang/Object;
.source "LegacySavedStateHandleController.android.kt"

# interfaces
.implements Landroidx/lifecycle/j0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/lifecycle/b0;->c(Landroidx/savedstate/j;Landroidx/lifecycle/d0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "androidx/lifecycle/b0$b",
        "Landroidx/lifecycle/j0;",
        "Landroidx/lifecycle/o0;",
        "source",
        "Landroidx/lifecycle/d0$a;",
        "event",
        "",
        "k",
        "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V",
        "lifecycle-viewmodel-savedstate_release"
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
.field final synthetic a:Landroidx/lifecycle/d0;

.field final synthetic b:Landroidx/savedstate/j;


# direct methods
.method constructor <init>(Landroidx/lifecycle/d0;Landroidx/savedstate/j;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/lifecycle/b0$b;->a:Landroidx/lifecycle/d0;

    .line 3
    iput-object p2, p0, Landroidx/lifecycle/b0$b;->b:Landroidx/savedstate/j;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public k(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p1, "event"

    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object p1, Landroidx/lifecycle/d0$a;->ON_START:Landroidx/lifecycle/d0$a;

    .line 13
    if-ne p2, p1, :cond_0

    .line 15
    iget-object p1, p0, Landroidx/lifecycle/b0$b;->a:Landroidx/lifecycle/d0;

    .line 17
    invoke-virtual {p1, p0}, Landroidx/lifecycle/d0;->g(Landroidx/lifecycle/n0;)V

    .line 20
    iget-object p1, p0, Landroidx/lifecycle/b0$b;->b:Landroidx/savedstate/j;

    .line 22
    const-class p2, Landroidx/lifecycle/b0$a;

    .line 24
    invoke-virtual {p1, p2}, Landroidx/savedstate/j;->e(Ljava/lang/Class;)V

    .line 27
    :cond_0
    return-void
.end method
