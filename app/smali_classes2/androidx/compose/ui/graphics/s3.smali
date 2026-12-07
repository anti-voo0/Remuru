.class public final Landroidx/compose/ui/graphics/s3;
.super Ljava/lang/Object;
.source "IntervalTree.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0007\"\"\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0002\u0010\u0003\u001a\u0004\u0008\u0002\u0010\u0004\"\u0014\u0010\t\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0008\"\u0014\u0010\u000b\u001a\u00020\u00068\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0008*\u000c\u0008\u0002\u0010\u000c\"\u00020\u00062\u00020\u0006\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/q3;",
        "",
        "a",
        "Landroidx/compose/ui/graphics/q3;",
        "()Landroidx/compose/ui/graphics/q3;",
        "EmptyInterval",
        "",
        "b",
        "I",
        "TreeColorRed",
        "c",
        "TreeColorBlack",
        "TreeColor",
        "ui-graphics"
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
.field private static final a:Landroidx/compose/ui/graphics/q3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/ui/graphics/q3<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:I = 0x0

.field private static final c:I = 0x1


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/q3;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const v3, 0x7f7fffff    # Float.MAX_VALUE

    .line 8
    invoke-direct {v0, v3, v1, v2}, Landroidx/compose/ui/graphics/q3;-><init>(FFLjava/lang/Object;)V

    .line 11
    sput-object v0, Landroidx/compose/ui/graphics/s3;->a:Landroidx/compose/ui/graphics/q3;

    .line 13
    return-void
.end method

.method public static final a()Landroidx/compose/ui/graphics/q3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/ui/graphics/q3<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/s3;->a:Landroidx/compose/ui/graphics/q3;

    .line 3
    return-object v0
.end method
