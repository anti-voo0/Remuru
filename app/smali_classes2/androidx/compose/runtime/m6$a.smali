.class public final Landroidx/compose/runtime/m6$a;
.super Ljava/lang/Object;
.source "RecomposeScopeImpl.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/m6;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,450:1\n35#2,5:451\n106#2:456\n35#2,5:457\n107#2:462\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n*L\n433#1:451,5\n444#1:456\n444#1:457,5\n444#1:462\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J-\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\rJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u000e2\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u0006H\u0000\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/runtime/m6$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/runtime/composer/gapbuffer/q;",
        "slots",
        "",
        "Landroidx/compose/runtime/composer/gapbuffer/e;",
        "anchors",
        "Landroidx/compose/runtime/o6;",
        "newOwner",
        "",
        "a",
        "(Landroidx/compose/runtime/composer/gapbuffer/q;Ljava/util/List;Landroidx/compose/runtime/o6;)V",
        "Landroidx/compose/runtime/composer/gapbuffer/n;",
        "",
        "b",
        "(Landroidx/compose/runtime/composer/gapbuffer/n;Ljava/util/List;)Z",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRecomposeScopeImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n+ 2 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,450:1\n35#2,5:451\n106#2:456\n35#2,5:457\n107#2:462\n*S KotlinDebug\n*F\n+ 1 RecomposeScopeImpl.kt\nandroidx/compose/runtime/RecomposeScopeImpl$Companion\n*L\n433#1:451,5\n444#1:456\n444#1:457,5\n444#1:462\n*E\n"
    }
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


# virtual methods
.method public final a(Landroidx/compose/runtime/composer/gapbuffer/q;Ljava/util/List;Landroidx/compose/runtime/o6;)V
    .locals 5
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/q;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/runtime/o6;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/gapbuffer/q;",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;",
            "Landroidx/compose/runtime/o6;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    move-result v1

    .line 8
    if-nez v1, :cond_2

    .line 10
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x0

    .line 15
    move v2, v1

    .line 16
    :goto_0
    if-ge v2, v0, :cond_2

    .line 18
    invoke-interface {p2, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 24
    invoke-virtual {p1, v3, v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->y1(Landroidx/compose/runtime/composer/gapbuffer/e;I)Ljava/lang/Object;

    .line 27
    move-result-object v3

    .line 28
    instance-of v4, v3, Landroidx/compose/runtime/m6;

    .line 30
    if-eqz v4, :cond_0

    .line 32
    check-cast v3, Landroidx/compose/runtime/m6;

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    const/4 v3, 0x0

    .line 36
    :goto_1
    if-eqz v3, :cond_1

    .line 38
    invoke-virtual {v3, p3}, Landroidx/compose/runtime/m6;->d(Landroidx/compose/runtime/o6;)V

    .line 41
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_2
    return-void
.end method

.method public final b(Landroidx/compose/runtime/composer/gapbuffer/n;Ljava/util/List;)Z
    .locals 5
    .param p1    # Landroidx/compose/runtime/composer/gapbuffer/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/composer/gapbuffer/n;",
            "Ljava/util/List<",
            "Landroidx/compose/runtime/composer/gapbuffer/e;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 7
    move-result v1

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_1

    .line 11
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 14
    move-result v0

    .line 15
    move v1, v2

    .line 16
    :goto_0
    if-ge v1, v0, :cond_1

    .line 18
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v3

    .line 22
    check-cast v3, Landroidx/compose/runtime/composer/gapbuffer/e;

    .line 24
    invoke-virtual {p1, v3}, Landroidx/compose/runtime/composer/gapbuffer/n;->F0(Landroidx/compose/runtime/composer/gapbuffer/e;)Z

    .line 27
    move-result v4

    .line 28
    if-eqz v4, :cond_0

    .line 30
    invoke-virtual {p1, v3}, Landroidx/compose/runtime/composer/gapbuffer/n;->a0(Landroidx/compose/runtime/composer/gapbuffer/e;)I

    .line 33
    move-result v3

    .line 34
    invoke-virtual {p1, v3, v2}, Landroidx/compose/runtime/composer/gapbuffer/n;->P0(II)Ljava/lang/Object;

    .line 37
    move-result-object v3

    .line 38
    instance-of v3, v3, Landroidx/compose/runtime/m6;

    .line 40
    if-eqz v3, :cond_0

    .line 42
    const/4 p1, 0x1

    .line 43
    return p1

    .line 44
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    return v2
.end method
