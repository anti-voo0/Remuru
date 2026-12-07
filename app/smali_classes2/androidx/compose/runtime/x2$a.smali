.class public final Landroidx/compose/runtime/x2$a;
.super Ljava/lang/Object;
.source "HotReloader.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/x2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00082\u0006\u0010\u0004\u001a\u00020\u0001H\u0001\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00082\u0006\u0010\r\u001a\u00020\u000cH\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u0008\u0012\u0004\u0012\u00020\u00110\u0010H\u0001\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0010H\u0001\u00a2\u0006\u0004\u0008\u0015\u0010\u0013J\u000f\u0010\u0016\u001a\u00020\u0008H\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0003\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/runtime/x2$a;",
        "",
        "<init>",
        "()V",
        "context",
        "f",
        "(Ljava/lang/Object;)Ljava/lang/Object;",
        "token",
        "",
        "e",
        "(Ljava/lang/Object;)V",
        "g",
        "",
        "key",
        "d",
        "(I)V",
        "",
        "Landroidx/compose/runtime/z6;",
        "b",
        "()Ljava/util/List;",
        "Landroidx/compose/runtime/a7;",
        "c",
        "a",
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

.method private final e(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/w6$a;->i(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final f(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    sget-object p1, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/runtime/w6$a;->k()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method


# virtual methods
.method public final a()V
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "clearErrors"
    .end annotation

    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/w6$a;->d()V

    .line 6
    return-void
.end method

.method public final b()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/z6;",
            ">;"
        }
    .end annotation

    .annotation runtime Lkotlin/Deprecated;
        message = "`getCurrentErrors` only exists for backwards compatibility. Use `getRecomposerErrors` instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "getRecomposerErrors"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getCurrentErrors"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/w6$a;->e()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final c()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/a7;",
            ">;"
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getRecomposerErrors"
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/w6$a;->f()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final d(I)V
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "invalidateGroupsWithKey"
    .end annotation

    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/w6$a;->h(I)V

    .line 6
    return-void
.end method

.method public final g(Ljava/lang/Object;)V
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/p;
    .end annotation

    .prologue
    .line 1
    sget-object p1, Landroidx/compose/runtime/w6;->E:Landroidx/compose/runtime/w6$a;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/runtime/w6$a;->k()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/runtime/x2$a;->e(Ljava/lang/Object;)V

    .line 10
    return-void
.end method
