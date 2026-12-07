.class public final Landroidx/savedstate/l$a;
.super Ljava/lang/Object;
.source "SavedStateRegistryController.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/savedstate/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/savedstate/l$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/savedstate/m;",
        "owner",
        "Landroidx/savedstate/l;",
        "b",
        "(Landroidx/savedstate/m;)Landroidx/savedstate/l;",
        "savedstate_release"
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
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Landroidx/savedstate/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/savedstate/l$a;->c(Landroidx/savedstate/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c(Landroidx/savedstate/m;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/lifecycle/o0;->getLifecycle()Landroidx/lifecycle/d0;

    .line 4
    move-result-object v0

    .line 5
    new-instance v1, Landroidx/savedstate/b;

    .line 7
    invoke-direct {v1, p0}, Landroidx/savedstate/b;-><init>(Landroidx/savedstate/m;)V

    .line 10
    invoke-virtual {v0, v1}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method


# virtual methods
.method public final b(Landroidx/savedstate/m;)Landroidx/savedstate/l;
    .locals 2
    .param p1    # Landroidx/savedstate/m;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "owner"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/savedstate/internal/d;

    .line 8
    new-instance v1, Landroidx/savedstate/k;

    .line 10
    invoke-direct {v1, p1}, Landroidx/savedstate/k;-><init>(Landroidx/savedstate/m;)V

    .line 13
    invoke-direct {v0, p1, v1}, Landroidx/savedstate/internal/d;-><init>(Landroidx/savedstate/m;Lkotlin/jvm/functions/Function0;)V

    .line 16
    new-instance p1, Landroidx/savedstate/l;

    .line 18
    const/4 v1, 0x0

    .line 19
    invoke-direct {p1, v0, v1}, Landroidx/savedstate/l;-><init>(Landroidx/savedstate/internal/d;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 22
    return-object p1
.end method
