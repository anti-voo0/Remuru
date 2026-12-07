.class public final Landroidx/graphics/shapes/g$b;
.super Landroidx/graphics/shapes/g;
.source "Features.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/graphics/shapes/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\u0008\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00002\u0006\u0010\u0008\u001a\u00020\u0007H\u0010\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/graphics/shapes/g$b;",
        "Landroidx/graphics/shapes/g;",
        "",
        "Landroidx/graphics/shapes/d;",
        "cubics",
        "<init>",
        "(Ljava/util/List;)V",
        "Landroidx/graphics/shapes/s;",
        "f",
        "c",
        "(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/g$b;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "graphics-shapes_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public constructor <init>(Ljava/util/List;)V
    .locals 1
    .param p1    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/graphics/shapes/d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "cubics"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p1}, Landroidx/graphics/shapes/g;-><init>(Ljava/util/List;)V

    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/g;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/graphics/shapes/g$b;->c(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/g$b;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public c(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/g$b;
    .locals 5
    .param p1    # Landroidx/graphics/shapes/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "f"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {}, Lkotlin/collections/CollectionsKt;->j()Ljava/util/List;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {p0}, Landroidx/graphics/shapes/g;->a()Ljava/util/List;

    .line 13
    move-result-object v1

    .line 14
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 17
    move-result v1

    .line 18
    const/4 v2, 0x0

    .line 19
    :goto_0
    if-ge v2, v1, :cond_0

    .line 21
    invoke-virtual {p0}, Landroidx/graphics/shapes/g;->a()Ljava/util/List;

    .line 24
    move-result-object v3

    .line 25
    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Landroidx/graphics/shapes/d;

    .line 31
    invoke-virtual {v3, p1}, Landroidx/graphics/shapes/d;->v(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/d;

    .line 34
    move-result-object v3

    .line 35
    move-object v4, v0

    .line 36
    check-cast v4, Lkotlin/collections/builders/ListBuilder;

    .line 38
    invoke-virtual {v4, v3}, Lkotlin/collections/builders/ListBuilder;->add(Ljava/lang/Object;)Z

    .line 41
    add-int/lit8 v2, v2, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-static {v0}, Lkotlin/collections/CollectionsKt;->b(Ljava/util/List;)Ljava/util/List;

    .line 47
    move-result-object p1

    .line 48
    new-instance v0, Landroidx/graphics/shapes/g$b;

    .line 50
    invoke-direct {v0, p1}, Landroidx/graphics/shapes/g$b;-><init>(Ljava/util/List;)V

    .line 53
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "Edge"

    .line 3
    return-object v0
.end method
