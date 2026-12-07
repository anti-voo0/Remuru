.class public Landroidx/fragment/app/f$f;
.super Ljava/lang/Object;
.source "DefaultSpecialEffectsController.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "f"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0008\u0010\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0007\u001a\u0004\u0008\u0006\u0010\u0008R\u0011\u0010\u000c\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/fragment/app/f$f;",
        "",
        "Landroidx/fragment/app/i1$d;",
        "operation",
        "<init>",
        "(Landroidx/fragment/app/i1$d;)V",
        "a",
        "Landroidx/fragment/app/i1$d;",
        "()Landroidx/fragment/app/i1$d;",
        "",
        "b",
        "()Z",
        "isVisibilityUnchanged",
        "fragment_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroidx/fragment/app/i1$d;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/fragment/app/i1$d;)V
    .locals 1
    .param p1    # Landroidx/fragment/app/i1$d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "operation"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Landroidx/fragment/app/f$f;->a:Landroidx/fragment/app/i1$d;

    .line 11
    return-void
.end method


# virtual methods
.method public final a()Landroidx/fragment/app/i1$d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/f$f;->a:Landroidx/fragment/app/i1$d;

    .line 3
    return-object v0
.end method

.method public final b()Z
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/fragment/app/f$f;->a:Landroidx/fragment/app/i1$d;

    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/i1$d;->h()Landroidx/fragment/app/Fragment;

    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Landroidx/fragment/app/Fragment;->mView:Landroid/view/View;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    sget-object v1, Landroidx/fragment/app/i1$d$b;->Companion:Landroidx/fragment/app/i1$d$b$a;

    .line 13
    invoke-virtual {v1, v0}, Landroidx/fragment/app/i1$d$b$a;->a(Landroid/view/View;)Landroidx/fragment/app/i1$d$b;

    .line 16
    move-result-object v0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v0, 0x0

    .line 19
    :goto_0
    iget-object v1, p0, Landroidx/fragment/app/f$f;->a:Landroidx/fragment/app/i1$d;

    .line 21
    invoke-virtual {v1}, Landroidx/fragment/app/i1$d;->g()Landroidx/fragment/app/i1$d$b;

    .line 24
    move-result-object v1

    .line 25
    if-eq v0, v1, :cond_2

    .line 27
    sget-object v2, Landroidx/fragment/app/i1$d$b;->VISIBLE:Landroidx/fragment/app/i1$d$b;

    .line 29
    if-eq v0, v2, :cond_1

    .line 31
    if-eq v1, v2, :cond_1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    const/4 v0, 0x0

    .line 35
    return v0

    .line 36
    :cond_2
    :goto_1
    const/4 v0, 0x1

    .line 37
    return v0
.end method
