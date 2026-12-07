.class public final Landroidx/compose/animation/core/x4$a;
.super Ljava/lang/Object;
.source "VectorizedAnimationSpec.kt"

# interfaces
.implements Landroidx/compose/animation/core/x;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/core/x4;->f(Landroidx/compose/animation/core/v;FF)Landroidx/compose/animation/core/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0011\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0096\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u001a\u0010\t\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00078\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "androidx/compose/animation/core/x4$a",
        "Landroidx/compose/animation/core/x;",
        "",
        "index",
        "Landroidx/compose/animation/core/e1;",
        "a",
        "(I)Landroidx/compose/animation/core/e1;",
        "",
        "[Landroidx/compose/animation/core/e1;",
        "anims",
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


# instance fields
.field private final a:[Landroidx/compose/animation/core/e1;


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/v;FF)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TV;FF)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroidx/compose/animation/core/v;->b()I

    .line 7
    move-result v0

    .line 8
    new-array v1, v0, [Landroidx/compose/animation/core/e1;

    .line 10
    const/4 v2, 0x0

    .line 11
    :goto_0
    if-ge v2, v0, :cond_0

    .line 13
    new-instance v3, Landroidx/compose/animation/core/e1;

    .line 15
    invoke-virtual {p1, v2}, Landroidx/compose/animation/core/v;->a(I)F

    .line 18
    move-result v4

    .line 19
    invoke-direct {v3, p2, p3, v4}, Landroidx/compose/animation/core/e1;-><init>(FFF)V

    .line 22
    aput-object v3, v1, v2

    .line 24
    add-int/lit8 v2, v2, 0x1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iput-object v1, p0, Landroidx/compose/animation/core/x4$a;->a:[Landroidx/compose/animation/core/e1;

    .line 29
    return-void
.end method


# virtual methods
.method public a(I)Landroidx/compose/animation/core/e1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/x4$a;->a:[Landroidx/compose/animation/core/e1;

    .line 3
    aget-object p1, v0, p1

    .line 5
    return-object p1
.end method

.method public get(I)Landroidx/compose/animation/core/a1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/x4$a;->a:[Landroidx/compose/animation/core/e1;

    .line 3
    aget-object p1, v0, p1

    .line 5
    return-object p1
.end method
