.class public final Landroidx/navigation/p0$a;
.super Ljava/lang/Object;
.source "NavBackStackEntry.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/navigation/p0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003Je\u0010\u0013\u001a\u00020\u00122\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\u0008\u0002\u0010\n\u001a\n\u0018\u00010\u0008j\u0004\u0018\u0001`\t2\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u000b2\n\u0008\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0008\u0008\u0002\u0010\u0010\u001a\u00020\u000f2\u0010\u0008\u0002\u0010\u0011\u001a\n\u0018\u00010\u0008j\u0004\u0018\u0001`\tH\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/navigation/p0$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/navigation/internal/h;",
        "context",
        "Landroidx/navigation/a2;",
        "destination",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "arguments",
        "Landroidx/lifecycle/d0$b;",
        "hostLifecycleState",
        "Landroidx/navigation/l3;",
        "viewModelStoreProvider",
        "",
        "id",
        "savedState",
        "Landroidx/navigation/p0;",
        "a",
        "(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/p0;",
        "c",
        "()Ljava/lang/String;",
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

.method public static synthetic b(Landroidx/navigation/p0$a;Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;ILjava/lang/Object;)Landroidx/navigation/p0;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p9, p8, 0x4

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p9, :cond_0

    .line 6
    move-object p3, v0

    .line 7
    :cond_0
    and-int/lit8 p9, p8, 0x8

    .line 9
    if-eqz p9, :cond_1

    .line 11
    sget-object p4, Landroidx/lifecycle/d0$b;->CREATED:Landroidx/lifecycle/d0$b;

    .line 13
    :cond_1
    and-int/lit8 p9, p8, 0x10

    .line 15
    if-eqz p9, :cond_2

    .line 17
    move-object p5, v0

    .line 18
    :cond_2
    and-int/lit8 p9, p8, 0x20

    .line 20
    if-eqz p9, :cond_3

    .line 22
    invoke-virtual {p0}, Landroidx/navigation/p0$a;->c()Ljava/lang/String;

    .line 25
    move-result-object p6

    .line 26
    :cond_3
    and-int/lit8 p8, p8, 0x40

    .line 28
    if-eqz p8, :cond_4

    .line 30
    move-object p7, v0

    .line 31
    :cond_4
    invoke-virtual/range {p0 .. p7}, Landroidx/navigation/p0$a;->a(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/p0;

    .line 34
    move-result-object p0

    .line 35
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;)Landroidx/navigation/p0;
    .locals 10
    .param p1    # Landroidx/navigation/internal/h;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/lifecycle/d0$b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/navigation/l3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p7    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "destination"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "hostLifecycleState"

    .line 8
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "id"

    .line 13
    move-object/from16 v7, p6

    .line 15
    invoke-static {v7, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    new-instance v1, Landroidx/navigation/p0;

    .line 20
    const/4 v9, 0x0

    .line 21
    move-object v2, p1

    .line 22
    move-object v3, p2

    .line 23
    move-object v4, p3

    .line 24
    move-object v5, p4

    .line 25
    move-object v6, p5

    .line 26
    move-object/from16 v8, p7

    .line 28
    invoke-direct/range {v1 .. v9}, Landroidx/navigation/p0;-><init>(Landroidx/navigation/internal/h;Landroidx/navigation/a2;Landroid/os/Bundle;Landroidx/lifecycle/d0$b;Landroidx/navigation/l3;Ljava/lang/String;Landroid/os/Bundle;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 31
    return-object v1
.end method

.method public final c()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "toString(...)"

    .line 3
    invoke-static {v0}, Landroidx/navigation/o0;->a(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
