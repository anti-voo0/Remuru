.class public final Landroidx/navigation/z3;
.super Landroidx/navigation/t3;
.source "NoOpNavigator.kt"


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation runtime Landroidx/navigation/t3$b;
    value = "NoOp"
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
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J;\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00022\u000e\u0010\n\u001a\n\u0018\u00010\u0008j\u0004\u0018\u0001`\t2\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000b2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/navigation/z3;",
        "Landroidx/navigation/t3;",
        "Landroidx/navigation/a2;",
        "<init>",
        "()V",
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
        "navigation-common_release"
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
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    const-string v0, "NoOp"

    .line 3
    invoke-direct {p0, v0}, Landroidx/navigation/t3;-><init>(Ljava/lang/String;)V

    .line 6
    return-void
.end method


# virtual methods
.method public c()Landroidx/navigation/a2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/navigation/a2;

    .line 3
    invoke-direct {v0, p0}, Landroidx/navigation/a2;-><init>(Landroidx/navigation/t3;)V

    .line 6
    return-object v0
.end method

.method public g(Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/navigation/y2;Landroidx/navigation/t3$a;)Landroidx/navigation/a2;
    .locals 0
    .param p1    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Landroidx/navigation/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/navigation/t3$a;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string p2, "destination"

    .line 3
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-object p1
.end method
