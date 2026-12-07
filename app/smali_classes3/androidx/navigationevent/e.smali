.class public abstract Landroidx/navigationevent/e;
.super Ljava/lang/Object;
.source "NavigationEventHandler.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroidx/navigationevent/g;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u001a\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008&\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\tB\u0019\u0008\u0016\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0008\u0010\nJ\r\u0010\u000c\u001a\u00020\u000b\u00a2\u0006\u0004\u0008\u000c\u0010\rJ7\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00028\u00002\u000e\u0008\u0002\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000f2\u000e\u0008\u0002\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000fH\u0007\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0015\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0015\u00a2\u0006\u0004\u0008\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0015\u00a2\u0006\u0004\u0008\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\u001d\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0015\u00a2\u0006\u0004\u0008\u001e\u0010\rJ\u0017\u0010\u001f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000\u00a2\u0006\u0004\u0008\u001f\u0010\u0017J\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0015\u00a2\u0006\u0004\u0008 \u0010\u0017J\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0000\u00a2\u0006\u0004\u0008!\u0010\u0017J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0015\u00a2\u0006\u0004\u0008\"\u0010\u0017J\u000f\u0010#\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008#\u0010\rJ\u000f\u0010$\u001a\u00020\u000bH\u0015\u00a2\u0006\u0004\u0008$\u0010\rJ\u000f\u0010%\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008%\u0010\rJ\u000f\u0010&\u001a\u00020\u000bH\u0015\u00a2\u0006\u0004\u0008&\u0010\rR$\u0010\u000e\u001a\u00028\u00002\u0006\u0010\'\u001a\u00028\u00008\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001d\u0010(\u001a\u0004\u0008)\u0010*R0\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000f2\u000c\u0010\'\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000f8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010+\u001a\u0004\u0008,\u0010-R0\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000f2\u000c\u0010\'\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000f8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010+\u001a\u0004\u0008.\u0010-R$\u00103\u001a\u00020/2\u0006\u0010\'\u001a\u00020/8\u0006@BX\u0086\u000e\u00a2\u0006\u000c\n\u0004\u0008\u0016\u00100\u001a\u0004\u00081\u00102R*\u0010\u0006\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\u00058F@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008%\u00104\u001a\u0004\u00085\u00106\"\u0004\u00087\u00108R*\u0010\u0007\u001a\u00020\u00052\u0006\u0010\'\u001a\u00020\u00058F@FX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008#\u00104\u001a\u0004\u00089\u00106\"\u0004\u0008:\u00108R$\u0010A\u001a\u0004\u0018\u00010;8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008!\u0010<\u001a\u0004\u0008=\u0010>\"\u0004\u0008?\u0010@\u00a8\u0006B"
    }
    d2 = {
        "Landroidx/navigationevent/e;",
        "Landroidx/navigationevent/g;",
        "T",
        "",
        "initialInfo",
        "",
        "isBackEnabled",
        "isForwardEnabled",
        "<init>",
        "(Landroidx/navigationevent/g;ZZ)V",
        "(Landroidx/navigationevent/g;Z)V",
        "",
        "x",
        "()V",
        "currentInfo",
        "",
        "backInfo",
        "forwardInfo",
        "D",
        "(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)V",
        "Landroidx/navigationevent/b;",
        "event",
        "d",
        "(Landroidx/navigationevent/b;)V",
        "s",
        "c",
        "r",
        "b",
        "q",
        "a",
        "p",
        "h",
        "w",
        "g",
        "v",
        "f",
        "u",
        "e",
        "t",
        "value",
        "Landroidx/navigationevent/g;",
        "j",
        "()Landroidx/navigationevent/g;",
        "Ljava/util/List;",
        "i",
        "()Ljava/util/List;",
        "l",
        "Landroidx/navigationevent/j;",
        "Landroidx/navigationevent/j;",
        "m",
        "()Landroidx/navigationevent/j;",
        "transitionState",
        "Z",
        "n",
        "()Z",
        "y",
        "(Z)V",
        "o",
        "A",
        "Landroidx/navigationevent/c;",
        "Landroidx/navigationevent/c;",
        "k",
        "()Landroidx/navigationevent/c;",
        "z",
        "(Landroidx/navigationevent/c;)V",
        "dispatcher",
        "navigationevent"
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
.field private a:Landroidx/navigationevent/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "+TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/navigationevent/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Z

.field private f:Z

.field private g:Landroidx/navigationevent/c;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/navigationevent/g;Z)V
    .locals 1
    .param p1    # Landroidx/navigationevent/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;Z)V"
        }
    .end annotation

    .prologue
    const-string v0, "initialInfo"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 9
    invoke-direct {p0, p1, p2, v0}, Landroidx/navigationevent/e;-><init>(Landroidx/navigationevent/g;ZZ)V

    return-void
.end method

.method public constructor <init>(Landroidx/navigationevent/g;ZZ)V
    .locals 1
    .param p1    # Landroidx/navigationevent/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;ZZ)V"
        }
    .end annotation

    .prologue
    const-string v0, "initialInfo"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/navigationevent/e;->a:Landroidx/navigationevent/g;

    .line 3
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 4
    iput-object p1, p0, Landroidx/navigationevent/e;->b:Ljava/util/List;

    .line 5
    iput-object p1, p0, Landroidx/navigationevent/e;->c:Ljava/util/List;

    .line 6
    sget-object p1, Landroidx/navigationevent/j$c;->e:Landroidx/navigationevent/j$c;

    iput-object p1, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 7
    iput-boolean p2, p0, Landroidx/navigationevent/e;->e:Z

    .line 8
    iput-boolean p3, p0, Landroidx/navigationevent/e;->f:Z

    return-void
.end method

.method public static E(Landroidx/navigationevent/e;Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p5, :cond_2

    .line 3
    and-int/lit8 p5, p4, 0x2

    .line 5
    if-eqz p5, :cond_0

    .line 7
    sget-object p2, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 9
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 11
    if-eqz p4, :cond_1

    .line 13
    sget-object p3, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 15
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/navigationevent/e;->D(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)V

    .line 18
    return-void

    .line 19
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 21
    const-string p1, "Super calls with default arguments not supported in this target, function: setInfo"

    .line 23
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p0
.end method


# virtual methods
.method public final A(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/navigationevent/e;->f:Z

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iput-boolean p1, p0, Landroidx/navigationevent/e;->f:Z

    .line 8
    iget-object p1, p0, Landroidx/navigationevent/e;->g:Landroidx/navigationevent/c;

    .line 10
    if-eqz p1, :cond_1

    .line 12
    invoke-virtual {p1}, Landroidx/navigationevent/c;->n()Landroidx/navigationevent/i;

    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 18
    invoke-virtual {p1}, Landroidx/navigationevent/i;->m()V

    .line 21
    :cond_1
    :goto_0
    return-void
.end method

.method public final B(Landroidx/navigationevent/g;)V
    .locals 7
    .param p1    # Landroidx/navigationevent/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "currentInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v5, 0x6

    .line 7
    const/4 v6, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    move-object v1, p0

    .line 11
    move-object v2, p1

    .line 12
    invoke-static/range {v1 .. v6}, Landroidx/navigationevent/e;->E(Landroidx/navigationevent/e;Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)V

    .line 15
    return-void
.end method

.method public final C(Landroidx/navigationevent/g;Ljava/util/List;)V
    .locals 7
    .param p1    # Landroidx/navigationevent/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/util/List<",
            "+TT;>;)V"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "currentInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "backInfo"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v5, 0x4

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v4, 0x0

    .line 14
    move-object v1, p0

    .line 15
    move-object v2, p1

    .line 16
    move-object v3, p2

    .line 17
    invoke-static/range {v1 .. v6}, Landroidx/navigationevent/e;->E(Landroidx/navigationevent/e;Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;ILjava/lang/Object;)V

    .line 20
    return-void
.end method

.method public final D(Landroidx/navigationevent/g;Ljava/util/List;Ljava/util/List;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Ljava/util/List<",
            "+TT;>;",
            "Ljava/util/List<",
            "+TT;>;)V"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "currentInfo"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "backInfo"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "forwardInfo"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    iput-object p1, p0, Landroidx/navigationevent/e;->a:Landroidx/navigationevent/g;

    .line 18
    iput-object p2, p0, Landroidx/navigationevent/e;->b:Ljava/util/List;

    .line 20
    iput-object p3, p0, Landroidx/navigationevent/e;->c:Ljava/util/List;

    .line 22
    iget-object p1, p0, Landroidx/navigationevent/e;->g:Landroidx/navigationevent/c;

    .line 24
    if-eqz p1, :cond_0

    .line 26
    invoke-virtual {p1}, Landroidx/navigationevent/c;->n()Landroidx/navigationevent/i;

    .line 29
    move-result-object p1

    .line 30
    if-eqz p1, :cond_0

    .line 32
    invoke-virtual {p1, p0}, Landroidx/navigationevent/i;->s(Landroidx/navigationevent/e;)V

    .line 35
    :cond_0
    return-void
.end method

.method public final a()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/navigationevent/j$c;->e:Landroidx/navigationevent/j$c;

    .line 3
    iput-object v0, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 5
    invoke-virtual {p0}, Landroidx/navigationevent/e;->p()V

    .line 8
    return-void
.end method

.method public final b()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/navigationevent/j$c;->e:Landroidx/navigationevent/j$c;

    .line 3
    iput-object v0, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 5
    invoke-virtual {p0}, Landroidx/navigationevent/e;->q()V

    .line 8
    return-void
.end method

.method public final c(Landroidx/navigationevent/b;)V
    .locals 2
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/navigationevent/j$d;

    .line 8
    const/4 v1, -0x1

    .line 9
    invoke-direct {v0, p1, v1}, Landroidx/navigationevent/j$d;-><init>(Landroidx/navigationevent/b;I)V

    .line 12
    iput-object v0, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 14
    invoke-virtual {p0, p1}, Landroidx/navigationevent/e;->r(Landroidx/navigationevent/b;)V

    .line 17
    return-void
.end method

.method public final d(Landroidx/navigationevent/b;)V
    .locals 2
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/navigationevent/j$d;

    .line 8
    const/4 v1, -0x1

    .line 9
    invoke-direct {v0, p1, v1}, Landroidx/navigationevent/j$d;-><init>(Landroidx/navigationevent/b;I)V

    .line 12
    iput-object v0, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 14
    invoke-virtual {p0, p1}, Landroidx/navigationevent/e;->s(Landroidx/navigationevent/b;)V

    .line 17
    return-void
.end method

.method public final e()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/navigationevent/j$c;->e:Landroidx/navigationevent/j$c;

    .line 3
    iput-object v0, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 5
    invoke-virtual {p0}, Landroidx/navigationevent/e;->t()V

    .line 8
    return-void
.end method

.method public final f()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/navigationevent/j$c;->e:Landroidx/navigationevent/j$c;

    .line 3
    iput-object v0, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 5
    invoke-virtual {p0}, Landroidx/navigationevent/e;->u()V

    .line 8
    return-void
.end method

.method public final g(Landroidx/navigationevent/b;)V
    .locals 2
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/navigationevent/j$d;

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p1, v1}, Landroidx/navigationevent/j$d;-><init>(Landroidx/navigationevent/b;I)V

    .line 12
    iput-object v0, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 14
    invoke-virtual {p0, p1}, Landroidx/navigationevent/e;->v(Landroidx/navigationevent/b;)V

    .line 17
    return-void
.end method

.method public final h(Landroidx/navigationevent/b;)V
    .locals 2
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Landroidx/navigationevent/j$d;

    .line 8
    const/4 v1, 0x1

    .line 9
    invoke-direct {v0, p1, v1}, Landroidx/navigationevent/j$d;-><init>(Landroidx/navigationevent/b;I)V

    .line 12
    iput-object v0, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 14
    invoke-virtual {p0, p1}, Landroidx/navigationevent/e;->w(Landroidx/navigationevent/b;)V

    .line 17
    return-void
.end method

.method public final i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/e;->b:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/navigationevent/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/e;->a:Landroidx/navigationevent/g;

    .line 3
    return-object v0
.end method

.method public final k()Landroidx/navigationevent/c;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/e;->g:Landroidx/navigationevent/c;

    .line 3
    return-object v0
.end method

.method public final l()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/e;->c:Ljava/util/List;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/navigationevent/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/e;->d:Landroidx/navigationevent/j;

    .line 3
    return-object v0
.end method

.method public final n()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/e;->g:Landroidx/navigationevent/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/navigationevent/c;->q()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    iget-boolean v0, p0, Landroidx/navigationevent/e;->e:Z

    .line 15
    return v0
.end method

.method public final o()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/e;->g:Landroidx/navigationevent/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/navigationevent/c;->q()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    return v0

    .line 13
    :cond_0
    iget-boolean v0, p0, Landroidx/navigationevent/e;->f:Z

    .line 15
    return v0
.end method

.method protected p()V
    .locals 0
    .annotation build Landroidx/annotation/w;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected q()V
    .locals 2
    .annotation build Landroidx/annotation/w;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "A handler that receives a \'backCompleted\' event must override \'onBackCompleted()\' to handle the callback."

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method protected r(Landroidx/navigationevent/b;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/w;
    .end annotation

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method protected s(Landroidx/navigationevent/b;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/w;
    .end annotation

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method protected t()V
    .locals 0
    .annotation build Landroidx/annotation/w;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method protected u()V
    .locals 2
    .annotation build Landroidx/annotation/w;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    .line 3
    const-string v1, "A handler that receives a \'forwardCompleted\' event must override \'onForwardCompleted()\' to handle the callback."

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 8
    throw v0
.end method

.method protected v(Landroidx/navigationevent/b;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/w;
    .end annotation

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method protected w(Landroidx/navigationevent/b;)V
    .locals 1
    .param p1    # Landroidx/navigationevent/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/w;
    .end annotation

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    return-void
.end method

.method public final x()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/navigationevent/e;->g:Landroidx/navigationevent/c;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p0}, Landroidx/navigationevent/c;->r(Landroidx/navigationevent/e;)V

    .line 8
    :cond_0
    return-void
.end method

.method public final y(Z)V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/navigationevent/e;->e:Z

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    goto :goto_0

    .line 6
    :cond_0
    iput-boolean p1, p0, Landroidx/navigationevent/e;->e:Z

    .line 8
    iget-object p1, p0, Landroidx/navigationevent/e;->g:Landroidx/navigationevent/c;

    .line 10
    if-eqz p1, :cond_1

    .line 12
    invoke-virtual {p1}, Landroidx/navigationevent/c;->n()Landroidx/navigationevent/i;

    .line 15
    move-result-object p1

    .line 16
    if-eqz p1, :cond_1

    .line 18
    invoke-virtual {p1}, Landroidx/navigationevent/i;->m()V

    .line 21
    :cond_1
    :goto_0
    return-void
.end method

.method public final z(Landroidx/navigationevent/c;)V
    .locals 0
    .param p1    # Landroidx/navigationevent/c;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigationevent/e;->g:Landroidx/navigationevent/c;

    .line 3
    return-void
.end method
