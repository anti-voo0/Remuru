.class public interface abstract Landroidx/compose/runtime/b7;
.super Ljava/lang/Object;
.source "Recomposer.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/b7$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0004\u0008f\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\"\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00080\u00078VX\u0097\u0004\u00a2\u0006\u000c\u0012\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\t\u0010\nR\u001a\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u001b\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/runtime/b7;",
        "",
        "Landroidx/compose/runtime/tooling/v;",
        "observer",
        "Landroidx/compose/runtime/tooling/t;",
        "d",
        "(Landroidx/compose/runtime/tooling/v;)Landroidx/compose/runtime/tooling/t;",
        "Lkotlinx/coroutines/flow/x0;",
        "Landroidx/compose/runtime/a7;",
        "c",
        "()Lkotlinx/coroutines/flow/x0;",
        "b",
        "()V",
        "errorState",
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/compose/runtime/w6$e;",
        "getState",
        "()Lkotlinx/coroutines/flow/i;",
        "state",
        "",
        "e",
        "()Z",
        "hasPendingWork",
        "",
        "a",
        "()J",
        "changeCount",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic a:Landroidx/compose/runtime/b7$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/b7$a;->a:Landroidx/compose/runtime/b7$a;

    .line 3
    sput-object v0, Landroidx/compose/runtime/b7;->a:Landroidx/compose/runtime/b7$a;

    .line 5
    return-void
.end method

.method public static synthetic b()V
    .locals 0
    .annotation build Landroidx/compose/runtime/tooling/g;
    .end annotation

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public abstract a()J
.end method

.method public c()Lkotlinx/coroutines/flow/x0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/x0<",
            "Landroidx/compose/runtime/a7;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/b7$a;->a()Lkotlinx/coroutines/flow/x0;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public d(Landroidx/compose/runtime/tooling/v;)Landroidx/compose/runtime/tooling/t;
    .locals 0
    .param p1    # Landroidx/compose/runtime/tooling/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a2;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return-object p1
.end method

.method public abstract e()Z
.end method

.method public abstract getState()Lkotlinx/coroutines/flow/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/compose/runtime/w6$e;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method
