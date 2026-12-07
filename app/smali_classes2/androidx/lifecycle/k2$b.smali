.class public final Landroidx/lifecycle/k2$b;
.super Ljava/lang/Object;
.source "ViewModelProvider.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/lifecycle/k2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ+\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008H\u0007\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/lifecycle/k2$b;",
        "",
        "<init>",
        "()V",
        "Landroidx/lifecycle/o2;",
        "owner",
        "Landroidx/lifecycle/k2$c;",
        "factory",
        "Lx2/a;",
        "extras",
        "Landroidx/lifecycle/k2;",
        "b",
        "(Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/k2;",
        "Landroidx/lifecycle/n2;",
        "store",
        "a",
        "(Landroidx/lifecycle/n2;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/k2;",
        "Lx2/a$c;",
        "",
        "VIEW_MODEL_KEY",
        "Lx2/a$c;",
        "lifecycle-viewmodel_release"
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

.method public static synthetic c(Landroidx/lifecycle/k2$b;Landroidx/lifecycle/n2;Landroidx/lifecycle/k2$c;Lx2/a;ILjava/lang/Object;)Landroidx/lifecycle/k2;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    sget-object p2, Ly2/d;->b:Ly2/d;

    .line 7
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 9
    if-eqz p4, :cond_1

    .line 11
    sget-object p3, Lx2/a$b;->c:Lx2/a$b;

    .line 13
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/lifecycle/k2$b;->a(Landroidx/lifecycle/n2;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/k2;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method public static synthetic d(Landroidx/lifecycle/k2$b;Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;Lx2/a;ILjava/lang/Object;)Landroidx/lifecycle/k2;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    sget-object p2, Ly2/j;->a:Ly2/j;

    .line 7
    invoke-virtual {p2, p1}, Ly2/j;->e(Landroidx/lifecycle/o2;)Landroidx/lifecycle/k2$c;

    .line 10
    move-result-object p2

    .line 11
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 13
    if-eqz p4, :cond_1

    .line 15
    sget-object p3, Ly2/j;->a:Ly2/j;

    .line 17
    invoke-virtual {p3, p1}, Ly2/j;->d(Landroidx/lifecycle/o2;)Lx2/a;

    .line 20
    move-result-object p3

    .line 21
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/lifecycle/k2$b;->b(Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/k2;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/n2;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/k2;
    .locals 1
    .param p1    # Landroidx/lifecycle/n2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/k2$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lx2/a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "store"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "factory"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "extras"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/lifecycle/k2;

    .line 18
    invoke-direct {v0, p1, p2, p3}, Landroidx/lifecycle/k2;-><init>(Landroidx/lifecycle/n2;Landroidx/lifecycle/k2$c;Lx2/a;)V

    .line 21
    return-object v0
.end method

.method public final b(Landroidx/lifecycle/o2;Landroidx/lifecycle/k2$c;Lx2/a;)Landroidx/lifecycle/k2;
    .locals 1
    .param p1    # Landroidx/lifecycle/o2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/lifecycle/k2$c;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lx2/a;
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
    const-string v0, "factory"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "extras"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Landroidx/lifecycle/k2;

    .line 18
    invoke-interface {p1}, Landroidx/lifecycle/o2;->getViewModelStore()Landroidx/lifecycle/n2;

    .line 21
    move-result-object p1

    .line 22
    invoke-direct {v0, p1, p2, p3}, Landroidx/lifecycle/k2;-><init>(Landroidx/lifecycle/n2;Landroidx/lifecycle/k2$c;Lx2/a;)V

    .line 25
    return-object v0
.end method
