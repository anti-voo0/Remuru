.class public final Landroidx/compose/runtime/tooling/n;
.super Ljava/lang/Object;
.source "CompositionErrorContext.kt"

# interfaces
.implements Landroidx/compose/runtime/tooling/l;
.implements Landroidx/compose/runtime/composer/gapbuffer/changelist/h;
.implements Lkotlin/coroutines/CoroutineContext$Element;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/tooling/n$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u0000 \u001d2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0014B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001b\u0010\u000c\u001a\u00020\u000b*\u00020\u00082\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001f\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u000b8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0016\u0010\u0017R\u0018\u0010\u001c\u001a\u0006\u0012\u0002\u0008\u00030\u00198VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/runtime/tooling/n;",
        "Landroidx/compose/runtime/tooling/l;",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
        "Lkotlin/coroutines/CoroutineContext$Element;",
        "Landroidx/compose/runtime/e3;",
        "composer",
        "<init>",
        "(Landroidx/compose/runtime/e3;)V",
        "",
        "",
        "composeNode",
        "",
        "j",
        "(Ljava/lang/Throwable;Ljava/lang/Object;)Z",
        "",
        "currentOffset",
        "",
        "Landroidx/compose/runtime/tooling/d;",
        "l",
        "(Ljava/lang/Integer;)Ljava/util/List;",
        "a",
        "Landroidx/compose/runtime/e3;",
        "c",
        "()Z",
        "sourceInformationEnabled",
        "Lkotlin/coroutines/CoroutineContext$Key;",
        "getKey",
        "()Lkotlin/coroutines/CoroutineContext$Key;",
        "key",
        "b",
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
.field public static final b:Landroidx/compose/runtime/tooling/n$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I


# instance fields
.field private final a:Landroidx/compose/runtime/e3;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/tooling/n$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/tooling/n;->b:Landroidx/compose/runtime/tooling/n$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Landroidx/compose/runtime/e3;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/e3;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/tooling/n;->a:Landroidx/compose/runtime/e3;

    .line 6
    return-void
.end method

.method public static m(Landroidx/compose/runtime/tooling/n;Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/tooling/n;->a:Landroidx/compose/runtime/e3;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/e3;->Q0(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private static final n(Landroidx/compose/runtime/tooling/n;Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/runtime/tooling/n;->a:Landroidx/compose/runtime/e3;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/e3;->Q0(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/a;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public bridge P(Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;
    .locals 0
    .param p1    # Lkotlin/coroutines/CoroutineContext;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlin/coroutines/CoroutineContext$Element$DefaultImpls;->d(Lkotlin/coroutines/CoroutineContext$Element;Lkotlin/coroutines/CoroutineContext;)Lkotlin/coroutines/CoroutineContext;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public bridge a(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext;
    .locals 0
    .param p1    # Lkotlin/coroutines/CoroutineContext$Key;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/CoroutineContext$Key<",
            "*>;)",
            "Lkotlin/coroutines/CoroutineContext;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlin/coroutines/CoroutineContext$Element$DefaultImpls;->c(Lkotlin/coroutines/CoroutineContext$Element;Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/tooling/n;->a:Landroidx/compose/runtime/e3;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/e3;->K0()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public bridge e(Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;
    .locals 0
    .param p1    # Lkotlin/coroutines/CoroutineContext$Key;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lkotlin/coroutines/CoroutineContext$Element;",
            ">(",
            "Lkotlin/coroutines/CoroutineContext$Key<",
            "TE;>;)TE;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Lkotlin/coroutines/CoroutineContext$Element$DefaultImpls;->b(Lkotlin/coroutines/CoroutineContext$Element;Lkotlin/coroutines/CoroutineContext$Key;)Lkotlin/coroutines/CoroutineContext$Element;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public getKey()Lkotlin/coroutines/CoroutineContext$Key;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/coroutines/CoroutineContext$Key<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/tooling/n;->b:Landroidx/compose/runtime/tooling/n$a;

    .line 3
    return-object v0
.end method

.method public j(Ljava/lang/Throwable;Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Throwable;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/tooling/m;

    .line 3
    invoke-direct {v0, p0, p2}, Landroidx/compose/runtime/tooling/m;-><init>(Landroidx/compose/runtime/tooling/n;Ljava/lang/Object;)V

    .line 6
    invoke-static {p1, v0}, Landroidx/compose/runtime/tooling/e;->f(Ljava/lang/Throwable;Lkotlin/jvm/functions/Function0;)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public bridge k(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lkotlin/jvm/functions/Function2<",
            "-TR;-",
            "Lkotlin/coroutines/CoroutineContext$Element;",
            "+TR;>;)TR;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lkotlin/coroutines/CoroutineContext$Element$DefaultImpls;->a(Lkotlin/coroutines/CoroutineContext$Element;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public l(Ljava/lang/Integer;)Ljava/util/List;
    .locals 0
    .param p1    # Ljava/lang/Integer;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Integer;",
            ")",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/tooling/d;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/runtime/tooling/n;->a:Landroidx/compose/runtime/e3;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/runtime/e3;->N0()Ljava/util/List;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
