.class public final Landroidx/paging/compose/i;
.super Ljava/lang/Object;
.source "UiDispatcher.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0005\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0001\u0010\u0002\u001a\u0004\u0008\u0001\u0010\u0003\u00a8\u0006\u0005"
    }
    d2 = {
        "Lkotlin/coroutines/CoroutineContext;",
        "a",
        "Lkotlin/coroutines/CoroutineContext;",
        "()Lkotlin/coroutines/CoroutineContext;",
        "uiDispatcher",
        "paging-compose"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Lkotlin/coroutines/CoroutineContext;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/platform/k0;->m:Landroidx/compose/ui/platform/k0$c;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/k0$c;->b()Lkotlin/coroutines/CoroutineContext;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Landroidx/paging/compose/i;->a:Lkotlin/coroutines/CoroutineContext;

    .line 9
    return-void
.end method

.method public static final a()Lkotlin/coroutines/CoroutineContext;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/paging/compose/i;->a:Lkotlin/coroutines/CoroutineContext;

    .line 3
    return-object v0
.end method
