.class public final Lv9/f;
.super Ljava/lang/Object;
.source "ExtendedTheme.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\"\u001d\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0002\u0010\u0003\u001a\u0004\u0008\u0004\u0010\u0005\"\u001d\u0010\n\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\u0003\u001a\u0004\u0008\t\u0010\u0005\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/runtime/g6;",
        "Lv9/a;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "e",
        "()Landroidx/compose/runtime/g6;",
        "LocalExtendedColors",
        "Lv9/b;",
        "b",
        "f",
        "LocalExtendedFeedbackResources",
        "common_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Lv9/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Lv9/b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lv9/d;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/runtime/e9;

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-direct {v1, v0, v2}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    sput-object v1, Lv9/f;->a:Landroidx/compose/runtime/g6;

    .line 14
    new-instance v0, Lv9/e;

    .line 16
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 19
    new-instance v1, Landroidx/compose/runtime/e9;

    .line 21
    invoke-direct {v1, v0, v2}, Landroidx/compose/runtime/r0;-><init>(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 24
    sput-object v1, Lv9/f;->b:Landroidx/compose/runtime/g6;

    .line 26
    return-void
.end method

.method public static synthetic a()Lv9/a;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lv9/f;->c()Lv9/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public static synthetic b()Lv9/b;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lv9/f;->d()Lv9/b;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final c()Lv9/a;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Lv9/a;

    .line 3
    sget-object v1, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 5
    invoke-static {v1}, Landroidx/compose/material3/n6;->a(Landroidx/compose/ui/graphics/h2$a;)J

    .line 8
    move-result-wide v1

    .line 9
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 12
    move-result-wide v3

    .line 13
    const/4 v5, 0x0

    .line 14
    invoke-direct/range {v0 .. v5}, Lv9/a;-><init>(JJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 17
    return-object v0
.end method

.method private static final d()Lv9/b;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lv9/b;

    .line 3
    const/16 v6, 0x1f

    .line 5
    const/4 v7, 0x0

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x0

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x0

    .line 11
    invoke-direct/range {v0 .. v7}, Lv9/b;-><init>(Landroidx/compose/ui/graphics/h2;Landroidx/compose/ui/graphics/h2;Landroidx/compose/ui/graphics/h2;Landroidx/compose/ui/graphics/painter/e;Landroidx/compose/ui/unit/i;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 14
    return-object v0
.end method

.method public static final e()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Lv9/a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lv9/f;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final f()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Lv9/b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lv9/f;->b:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method
