.class public abstract Landroidx/lifecycle/d0;
.super Ljava/lang/Object;
.source "Lifecycle.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/lifecycle/d0$a;,
        Landroidx/lifecycle/d0$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Lifecycle.kt\nandroidx/lifecycle/Lifecycle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,376:1\n1#2:377\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008&\u0018\u00002\u00020\u0001:\u0002\u000c\u001bB\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\'\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\'\u00a2\u0006\u0004\u0008\t\u0010\u0008R:\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n2\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\n8G@GX\u0087\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\"\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138gX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00178VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/lifecycle/d0;",
        "",
        "<init>",
        "()V",
        "Landroidx/lifecycle/n0;",
        "observer",
        "",
        "c",
        "(Landroidx/lifecycle/n0;)V",
        "g",
        "Landroidx/lifecycle/e;",
        "value",
        "a",
        "Landroidx/lifecycle/e;",
        "f",
        "()Landroidx/lifecycle/e;",
        "h",
        "(Landroidx/lifecycle/e;)V",
        "internalScopeRef",
        "Landroidx/lifecycle/d0$b;",
        "d",
        "()Landroidx/lifecycle/d0$b;",
        "currentState",
        "Lkotlinx/coroutines/flow/x0;",
        "e",
        "()Lkotlinx/coroutines/flow/x0;",
        "currentStateFlow",
        "b",
        "lifecycle-common"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLifecycle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Lifecycle.kt\nandroidx/lifecycle/Lifecycle\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,376:1\n1#2:377\n*E\n"
    }
.end annotation


# instance fields
.field private a:Landroidx/lifecycle/e;
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/lifecycle/e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/lifecycle/e;

    .line 6
    const/4 v1, 0x0

    .line 7
    invoke-direct {v0, v1}, Landroidx/lifecycle/e;-><init>(Ljava/lang/Object;)V

    .line 10
    iput-object v0, p0, Landroidx/lifecycle/d0;->a:Landroidx/lifecycle/e;

    .line 12
    return-void
.end method

.method public static synthetic a(Lkotlinx/coroutines/flow/i0;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/lifecycle/d0;->b(Lkotlinx/coroutines/flow/i0;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V

    .line 4
    return-void
.end method

.method private static final b(Lkotlinx/coroutines/flow/i0;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V
    .locals 1

    .prologue
    .line 1
    const-string v0, "<unused var>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string p1, "event"

    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p2}, Landroidx/lifecycle/d0$a;->e()Landroidx/lifecycle/d0$b;

    .line 14
    move-result-object p1

    .line 15
    invoke-interface {p0, p1}, Lkotlinx/coroutines/flow/i0;->setValue(Ljava/lang/Object;)V

    .line 18
    return-void
.end method


# virtual methods
.method public abstract c(Landroidx/lifecycle/n0;)V
    .param p1    # Landroidx/lifecycle/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation
.end method

.method public abstract d()Landroidx/lifecycle/d0$b;
    .annotation build Landroidx/annotation/l0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public e()Lkotlinx/coroutines/flow/x0;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x0<",
            "Landroidx/lifecycle/d0$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/lifecycle/d0;->d()Landroidx/lifecycle/d0$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lkotlinx/coroutines/flow/z0;->a(Ljava/lang/Object;)Lkotlinx/coroutines/flow/i0;

    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Landroidx/lifecycle/c0;

    .line 11
    invoke-direct {v1, v0}, Landroidx/lifecycle/c0;-><init>(Lkotlinx/coroutines/flow/i0;)V

    .line 14
    invoke-virtual {p0, v1}, Landroidx/lifecycle/d0;->c(Landroidx/lifecycle/n0;)V

    .line 17
    invoke-static {v0}, Lkotlinx/coroutines/flow/k;->l(Lkotlinx/coroutines/flow/i0;)Lkotlinx/coroutines/flow/x0;

    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public final f()Landroidx/lifecycle/e;
    .locals 1
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/lifecycle/e<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/lifecycle/d0;->a:Landroidx/lifecycle/e;

    .line 3
    return-object v0
.end method

.method public abstract g(Landroidx/lifecycle/n0;)V
    .param p1    # Landroidx/lifecycle/n0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/l0;
    .end annotation
.end method

.method public final h(Landroidx/lifecycle/e;)V
    .locals 1
    .param p1    # Landroidx/lifecycle/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/c1;
        value = {
            .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP:Landroidx/annotation/c1$a;
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/lifecycle/e<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "<set-?>"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iput-object p1, p0, Landroidx/lifecycle/d0;->a:Landroidx/lifecycle/e;

    .line 8
    return-void
.end method
