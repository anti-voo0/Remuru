.class public final Landroidx/compose/runtime/composer/gapbuffer/changelist/j$a;
.super Ljava/lang/Object;
.source "Operation.kt"

# interfaces
.implements Landroidx/compose/runtime/composer/gapbuffer/changelist/h;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/runtime/composer/gapbuffer/changelist/j;->k(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/gapbuffer/q;)Landroidx/compose/runtime/composer/gapbuffer/changelist/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00088VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\t\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "androidx/compose/runtime/composer/gapbuffer/changelist/j$a",
        "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;",
        "",
        "currentOffset",
        "",
        "Landroidx/compose/runtime/tooling/d;",
        "l",
        "(Ljava/lang/Integer;)Ljava/util/List;",
        "",
        "c",
        "()Z",
        "sourceInformationEnabled",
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


# instance fields
.field final synthetic a:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;

.field final synthetic b:Landroidx/compose/runtime/composer/gapbuffer/q;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/composer/gapbuffer/changelist/h;Landroidx/compose/runtime/composer/gapbuffer/q;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/j$a;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;

    .line 3
    iput-object p2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/j$a;->b:Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public c()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/j$a;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/composer/gapbuffer/changelist/h;->c()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public l(Ljava/lang/Integer;)Ljava/util/List;
    .locals 4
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

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/j$a;->a:Landroidx/compose/runtime/composer/gapbuffer/changelist/h;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-interface {v0, v1}, Landroidx/compose/runtime/composer/gapbuffer/changelist/h;->l(Ljava/lang/Integer;)Ljava/util/List;

    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/j$a;->b:Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 10
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->l0()I

    .line 13
    move-result v1

    .line 14
    if-gez v1, :cond_0

    .line 16
    return-object v0

    .line 17
    :cond_0
    iget-object v2, p0, Landroidx/compose/runtime/composer/gapbuffer/changelist/j$a;->b:Landroidx/compose/runtime/composer/gapbuffer/q;

    .line 19
    invoke-virtual {v2, v1}, Landroidx/compose/runtime/composer/gapbuffer/q;->Z0(I)I

    .line 22
    move-result v3

    .line 23
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 26
    move-result-object v3

    .line 27
    invoke-static {v2, p1, v1, v3}, Landroidx/compose/runtime/tooling/c;->b(Landroidx/compose/runtime/composer/gapbuffer/q;Ljava/lang/Object;ILjava/lang/Integer;)Ljava/util/List;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ljava/util/Collection;

    .line 33
    check-cast v0, Ljava/lang/Iterable;

    .line 35
    invoke-static {p1, v0}, Lkotlin/collections/CollectionsKt;->I4(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    .line 38
    move-result-object p1

    .line 39
    return-object p1
.end method
