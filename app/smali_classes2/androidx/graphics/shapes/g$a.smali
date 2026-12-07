.class public final Landroidx/graphics/shapes/g$a;
.super Landroidx/graphics/shapes/g;
.source "Features.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/graphics/shapes/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\n\u0008\u0000\u0018\u00002\u00020\u0001B7\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006\u0012\n\u0010\u0008\u001a\u00060\u0005j\u0002`\u0006\u0012\u0008\u0008\u0002\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\rH\u0010\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R!\u0010\u0007\u001a\u00060\u0005j\u0002`\u00068\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0014\u001a\u0004\u0008\u0015\u0010\u0016R!\u0010\u0008\u001a\u00060\u0005j\u0002`\u00068\u0006\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0014\u001a\u0004\u0008\u0018\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u0017\u0010\u001a\u0082\u0002\u000b\n\u0005\u0008\u00a1\u001e0\u0001\n\u0002\u0008!\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/graphics/shapes/g$a;",
        "Landroidx/graphics/shapes/g;",
        "",
        "Landroidx/graphics/shapes/d;",
        "cubics",
        "Landroidx/collection/t;",
        "Landroidx/graphics/shapes/Point;",
        "vertex",
        "roundedCenter",
        "",
        "convex",
        "<init>",
        "(Ljava/util/List;JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/graphics/shapes/s;",
        "f",
        "b",
        "(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/g;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "J",
        "e",
        "()J",
        "c",
        "d",
        "Z",
        "()Z",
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


# instance fields
.field private final b:J

.field private final c:J

.field private final d:Z


# direct methods
.method private constructor <init>(Ljava/util/List;JJZ)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Landroidx/graphics/shapes/d;",
            ">;JJZ)V"
        }
    .end annotation

    .prologue
    const-string v0, "cubics"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0, p1}, Landroidx/graphics/shapes/g;-><init>(Ljava/util/List;)V

    .line 4
    iput-wide p2, p0, Landroidx/graphics/shapes/g$a;->b:J

    .line 5
    iput-wide p4, p0, Landroidx/graphics/shapes/g$a;->c:J

    .line 6
    iput-boolean p6, p0, Landroidx/graphics/shapes/g$a;->d:Z

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;JJZILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 7

    .prologue
    and-int/lit8 p7, p7, 0x8

    if-eqz p7, :cond_0

    const/4 p6, 0x1

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-wide v4, p4

    move v6, p6

    .line 1
    invoke-direct/range {v0 .. v6}, Landroidx/graphics/shapes/g$a;-><init>(Ljava/util/List;JJZ)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct/range {p0 .. p6}, Landroidx/graphics/shapes/g$a;-><init>(Ljava/util/List;JJZ)V

    return-void
.end method


# virtual methods
.method public b(Landroidx/graphics/shapes/s;)Landroidx/graphics/shapes/g;
    .locals 10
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
    move-result-object v4

    .line 48
    iget-wide v0, p0, Landroidx/graphics/shapes/g$a;->b:J

    .line 50
    invoke-static {v0, v1, p1}, Landroidx/graphics/shapes/r;->q(JLandroidx/graphics/shapes/s;)J

    .line 53
    move-result-wide v5

    .line 54
    iget-wide v0, p0, Landroidx/graphics/shapes/g$a;->c:J

    .line 56
    invoke-static {v0, v1, p1}, Landroidx/graphics/shapes/r;->q(JLandroidx/graphics/shapes/s;)J

    .line 59
    move-result-wide v7

    .line 60
    iget-boolean v9, p0, Landroidx/graphics/shapes/g$a;->d:Z

    .line 62
    new-instance v3, Landroidx/graphics/shapes/g$a;

    .line 64
    invoke-direct/range {v3 .. v9}, Landroidx/graphics/shapes/g$a;-><init>(Ljava/util/List;JJZ)V

    .line 67
    return-object v3
.end method

.method public final c()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/graphics/shapes/g$a;->d:Z

    .line 3
    return v0
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/graphics/shapes/g$a;->c:J

    .line 3
    return-wide v0
.end method

.method public final e()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/graphics/shapes/g$a;->b:J

    .line 3
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "Corner: vertex="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-wide v1, p0, Landroidx/graphics/shapes/g$a;->b:J

    .line 10
    invoke-static {v1, v2}, Landroidx/collection/t;->k(J)Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 17
    const-string v1, ", center="

    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    iget-wide v1, p0, Landroidx/graphics/shapes/g$a;->c:J

    .line 24
    invoke-static {v1, v2}, Landroidx/collection/t;->k(J)Ljava/lang/String;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 31
    const-string v1, ", convex="

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    iget-boolean v1, p0, Landroidx/graphics/shapes/g$a;->d:Z

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method
