.class public Landroidx/navigation/y0$b;
.super Landroidx/navigation/y3;
.source "NavController.android.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/navigation/y0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u000c\u0008\u0090\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\'\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00032\u000e\u0010\u0010\u001a\n\u0018\u00010\u000ej\u0004\u0018\u0001`\u000fH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u000bJ\u0017\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u000bR\u001f\u0010\u0004\u001a\n\u0012\u0006\u0008\u0001\u0012\u00020\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u001f\u00a8\u0006 "
    }
    d2 = {
        "Landroidx/navigation/y0$b;",
        "Landroidx/navigation/y3;",
        "Landroidx/navigation/t3;",
        "Landroidx/navigation/a2;",
        "navigator",
        "<init>",
        "(Landroidx/navigation/y0;Landroidx/navigation/t3;)V",
        "Landroidx/navigation/p0;",
        "backStackEntry",
        "",
        "l",
        "(Landroidx/navigation/p0;)V",
        "q",
        "destination",
        "Landroid/os/Bundle;",
        "Landroidx/savedstate/SavedState;",
        "arguments",
        "b",
        "(Landroidx/navigation/a2;Landroid/os/Bundle;)Landroidx/navigation/p0;",
        "popUpTo",
        "",
        "saveState",
        "i",
        "(Landroidx/navigation/p0;Z)V",
        "j",
        "entry",
        "f",
        "k",
        "g",
        "Landroidx/navigation/t3;",
        "r",
        "()Landroidx/navigation/t3;",
        "navigation-runtime_release"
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
.field private final g:Landroidx/navigation/t3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/navigation/t3<",
            "+",
            "Landroidx/navigation/a2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field final synthetic h:Landroidx/navigation/y0;


# direct methods
.method public constructor <init>(Landroidx/navigation/y0;Landroidx/navigation/t3;)V
    .locals 1
    .param p1    # Landroidx/navigation/y0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/t3<",
            "+",
            "Landroidx/navigation/a2;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "navigator"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/navigation/y0$b;->h:Landroidx/navigation/y0;

    .line 8
    invoke-direct {p0}, Landroidx/navigation/y3;-><init>()V

    .line 11
    iput-object p2, p0, Landroidx/navigation/y0$b;->g:Landroidx/navigation/t3;

    .line 13
    return-void
.end method

.method public static o(Landroidx/navigation/y0$b;Landroidx/navigation/p0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/navigation/y3;->f(Landroidx/navigation/p0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static p(Landroidx/navigation/y0$b;Landroidx/navigation/p0;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/navigation/y3;->i(Landroidx/navigation/p0;Z)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final s(Landroidx/navigation/y0$b;Landroidx/navigation/p0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroidx/navigation/y3;->f(Landroidx/navigation/p0;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final t(Landroidx/navigation/y0$b;Landroidx/navigation/p0;Z)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-super {p0, p1, p2}, Landroidx/navigation/y3;->i(Landroidx/navigation/p0;Z)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public b(Landroidx/navigation/a2;Landroid/os/Bundle;)Landroidx/navigation/p0;
    .locals 1
    .param p1    # Landroidx/navigation/a2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/os/Bundle;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "destination"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/y0$b;->h:Landroidx/navigation/y0;

    .line 8
    invoke-static {v0}, Landroidx/navigation/y0;->g(Landroidx/navigation/y0;)Landroidx/navigation/internal/x;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p1, p2}, Landroidx/navigation/internal/x;->z(Landroidx/navigation/a2;Landroid/os/Bundle;)Landroidx/navigation/p0;

    .line 15
    move-result-object p1

    .line 16
    return-object p1
.end method

.method public f(Landroidx/navigation/p0;)V
    .locals 2
    .param p1    # Landroidx/navigation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "entry"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/y0$b;->h:Landroidx/navigation/y0;

    .line 8
    invoke-static {v0}, Landroidx/navigation/y0;->g(Landroidx/navigation/y0;)Landroidx/navigation/internal/x;

    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Landroidx/navigation/z0;

    .line 14
    invoke-direct {v1, p0, p1}, Landroidx/navigation/z0;-><init>(Landroidx/navigation/y0$b;Landroidx/navigation/p0;)V

    .line 17
    invoke-virtual {v0, p0, p1, v1}, Landroidx/navigation/internal/x;->G0(Landroidx/navigation/y0$b;Landroidx/navigation/p0;Lkotlin/jvm/functions/Function0;)V

    .line 20
    return-void
.end method

.method public i(Landroidx/navigation/p0;Z)V
    .locals 2
    .param p1    # Landroidx/navigation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "popUpTo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/y0$b;->h:Landroidx/navigation/y0;

    .line 8
    invoke-static {v0}, Landroidx/navigation/y0;->g(Landroidx/navigation/y0;)Landroidx/navigation/internal/x;

    .line 11
    move-result-object v0

    .line 12
    new-instance v1, Landroidx/navigation/a1;

    .line 14
    invoke-direct {v1, p0, p1, p2}, Landroidx/navigation/a1;-><init>(Landroidx/navigation/y0$b;Landroidx/navigation/p0;Z)V

    .line 17
    invoke-virtual {v0, p0, p1, p2, v1}, Landroidx/navigation/internal/x;->a1(Landroidx/navigation/y0$b;Landroidx/navigation/p0;ZLkotlin/jvm/functions/Function0;)V

    .line 20
    return-void
.end method

.method public j(Landroidx/navigation/p0;Z)V
    .locals 1
    .param p1    # Landroidx/navigation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "popUpTo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-super {p0, p1, p2}, Landroidx/navigation/y3;->j(Landroidx/navigation/p0;Z)V

    .line 9
    return-void
.end method

.method public k(Landroidx/navigation/p0;)V
    .locals 1
    .param p1    # Landroidx/navigation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "entry"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-super {p0, p1}, Landroidx/navigation/y3;->k(Landroidx/navigation/p0;)V

    .line 9
    iget-object v0, p0, Landroidx/navigation/y0$b;->h:Landroidx/navigation/y0;

    .line 11
    invoke-static {v0}, Landroidx/navigation/y0;->g(Landroidx/navigation/y0;)Landroidx/navigation/internal/x;

    .line 14
    move-result-object v0

    .line 15
    invoke-virtual {v0, p1}, Landroidx/navigation/internal/x;->t1(Landroidx/navigation/p0;)V

    .line 18
    return-void
.end method

.method public l(Landroidx/navigation/p0;)V
    .locals 1
    .param p1    # Landroidx/navigation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "backStackEntry"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Landroidx/navigation/y0$b;->h:Landroidx/navigation/y0;

    .line 8
    invoke-static {v0}, Landroidx/navigation/y0;->g(Landroidx/navigation/y0;)Landroidx/navigation/internal/x;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0, p0, p1}, Landroidx/navigation/internal/x;->u1(Landroidx/navigation/y0$b;Landroidx/navigation/p0;)V

    .line 15
    return-void
.end method

.method public final q(Landroidx/navigation/p0;)V
    .locals 1
    .param p1    # Landroidx/navigation/p0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "backStackEntry"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-super {p0, p1}, Landroidx/navigation/y3;->l(Landroidx/navigation/p0;)V

    .line 9
    return-void
.end method

.method public final r()Landroidx/navigation/t3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/navigation/t3<",
            "+",
            "Landroidx/navigation/a2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigation/y0$b;->g:Landroidx/navigation/t3;

    .line 3
    return-object v0
.end method
