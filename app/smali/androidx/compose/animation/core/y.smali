.class public final Landroidx/compose/animation/core/y;
.super Ljava/lang/Object;
.source "AnimationSpec.kt"

# interfaces
.implements Landroidx/compose/animation/core/k0;


# annotations
.annotation build Landroidx/compose/animation/core/x0;
.end annotation

.annotation build Landroidx/compose/runtime/z2;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/animation/core/k0<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000f\u0008\u0007\u0018\u0000*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002B/\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0005\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ3\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00010\u0010\"\u0008\u0008\u0001\u0010\r*\u00020\u000c2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0096\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u0019R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001a\u001a\u0004\u0008\u001d\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001a\u001a\u0004\u0008\u001f\u0010\u0019R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#\u00a8\u0006$"
    }
    d2 = {
        "Landroidx/compose/animation/core/y;",
        "T",
        "Landroidx/compose/animation/core/k0;",
        "Landroidx/compose/animation/core/a0;",
        "mode",
        "",
        "durationMillis",
        "delayMillis",
        "Landroidx/compose/animation/core/l0;",
        "easing",
        "<init>",
        "(IIILandroidx/compose/animation/core/l0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/animation/core/b4;",
        "converter",
        "Landroidx/compose/animation/core/z4;",
        "a",
        "(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/z4;",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "I",
        "k",
        "b",
        "i",
        "c",
        "h",
        "d",
        "Landroidx/compose/animation/core/l0;",
        "j",
        "()Landroidx/compose/animation/core/l0;",
        "animation-core"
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
.field public static final e:I


# instance fields
.field private final a:I

.field private final b:I

.field private final c:I

.field private final d:Landroidx/compose/animation/core/l0;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(IIILandroidx/compose/animation/core/l0;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/animation/core/y;->a:I

    .line 4
    iput p2, p0, Landroidx/compose/animation/core/y;->b:I

    .line 5
    iput p3, p0, Landroidx/compose/animation/core/y;->c:I

    .line 6
    iput-object p4, p0, Landroidx/compose/animation/core/y;->d:Landroidx/compose/animation/core/l0;

    return-void
.end method

.method public constructor <init>(IIILandroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 7
    sget-object p1, Landroidx/compose/animation/core/a0;->b:Landroidx/compose/animation/core/a0$a;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/animation/core/a0;->b()I

    move-result p1

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    const/16 p2, 0x12c

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    const/4 p3, 0x0

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    .line 9
    invoke-static {}, Landroidx/compose/animation/core/v0;->d()Landroidx/compose/animation/core/l0;

    move-result-object p4

    .line 10
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/animation/core/y;-><init>(IIILandroidx/compose/animation/core/l0;)V

    return-void
.end method

.method public synthetic constructor <init>(IIILandroidx/compose/animation/core/l0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/compose/animation/core/y;-><init>(IIILandroidx/compose/animation/core/l0;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/a5;
    .locals 0

    .prologue
    .line 2
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/y;->a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/z4;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/w4;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/y;->a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/z4;

    move-result-object p1

    return-object p1
.end method

.method public a(Landroidx/compose/animation/core/b4;)Landroidx/compose/animation/core/z4;
    .locals 8
    .param p1    # Landroidx/compose/animation/core/b4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Landroidx/compose/animation/core/v;",
            ">(",
            "Landroidx/compose/animation/core/b4<",
            "TT;TV;>;)",
            "Landroidx/compose/animation/core/z4<",
            "TV;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 3
    new-instance v0, Landroidx/compose/animation/core/f5;

    const/4 p1, 0x0

    .line 4
    iget v1, p0, Landroidx/compose/animation/core/y;->b:I

    invoke-static {p1, v1}, Landroidx/collection/n0;->f(II)Landroidx/collection/m0;

    move-result-object v1

    .line 5
    invoke-static {}, Landroidx/collection/r0;->c()Landroidx/collection/q0;

    move-result-object v2

    .line 6
    iget v3, p0, Landroidx/compose/animation/core/y;->b:I

    .line 7
    iget v4, p0, Landroidx/compose/animation/core/y;->c:I

    .line 8
    iget-object v5, p0, Landroidx/compose/animation/core/y;->d:Landroidx/compose/animation/core/l0;

    .line 9
    iget v6, p0, Landroidx/compose/animation/core/y;->a:I

    const/4 v7, 0x0

    .line 10
    invoke-direct/range {v0 .. v7}, Landroidx/compose/animation/core/f5;-><init>(Landroidx/collection/m0;Landroidx/collection/q0;IILandroidx/compose/animation/core/l0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-ne p0, p1, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    instance-of v0, p1, Landroidx/compose/animation/core/y;

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_1

    .line 10
    return v1

    .line 11
    :cond_1
    iget v0, p0, Landroidx/compose/animation/core/y;->a:I

    .line 13
    check-cast p1, Landroidx/compose/animation/core/y;

    .line 15
    iget v2, p1, Landroidx/compose/animation/core/y;->a:I

    .line 17
    if-ne v0, v2, :cond_4

    .line 19
    iget v0, p0, Landroidx/compose/animation/core/y;->b:I

    .line 21
    iget v2, p1, Landroidx/compose/animation/core/y;->b:I

    .line 23
    if-eq v0, v2, :cond_2

    .line 25
    return v1

    .line 26
    :cond_2
    iget v0, p0, Landroidx/compose/animation/core/y;->c:I

    .line 28
    iget v2, p1, Landroidx/compose/animation/core/y;->c:I

    .line 30
    if-eq v0, v2, :cond_3

    .line 32
    return v1

    .line 33
    :cond_3
    iget-object v0, p0, Landroidx/compose/animation/core/y;->d:Landroidx/compose/animation/core/l0;

    .line 35
    iget-object p1, p1, Landroidx/compose/animation/core/y;->d:Landroidx/compose/animation/core/l0;

    .line 37
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result p1

    .line 41
    return p1

    .line 42
    :cond_4
    return v1
.end method

.method public final h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/y;->c:I

    .line 3
    return v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/y;->a:I

    .line 3
    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget v1, p0, Landroidx/compose/animation/core/y;->b:I

    .line 11
    add-int/2addr v0, v1

    .line 12
    mul-int/lit8 v0, v0, 0x1f

    .line 14
    iget v1, p0, Landroidx/compose/animation/core/y;->c:I

    .line 16
    add-int/2addr v0, v1

    .line 17
    mul-int/lit8 v0, v0, 0x1f

    .line 19
    iget-object v1, p0, Landroidx/compose/animation/core/y;->d:Landroidx/compose/animation/core/l0;

    .line 21
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 24
    move-result v1

    .line 25
    add-int/2addr v1, v0

    .line 26
    return v1
.end method

.method public final i()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/y;->b:I

    .line 3
    return v0
.end method

.method public final j()Landroidx/compose/animation/core/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/y;->d:Landroidx/compose/animation/core/l0;

    .line 3
    return-object v0
.end method

.method public final k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/animation/core/y;->a:I

    .line 3
    return v0
.end method
