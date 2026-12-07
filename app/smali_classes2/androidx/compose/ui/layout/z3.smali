.class public final Landroidx/compose/ui/layout/z3;
.super Ljava/lang/Object;
.source "WindowInsetsRulers.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a\u0017\u0010\u0003\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\"\u001a\u0010\u0008\u001a\u00020\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0005\u001a\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/layout/t2$a;",
        "",
        "Landroidx/compose/ui/layout/x2;",
        "a",
        "(Landroidx/compose/ui/layout/t2$a;)Ljava/util/List;",
        "Landroidx/compose/ui/layout/x2;",
        "b",
        "()Landroidx/compose/ui/layout/x2;",
        "NeverProvidedRectRulers",
        "ui"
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
.field private static final a:Landroidx/compose/ui/layout/x2;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/ui/layout/z2;->a()Landroidx/compose/ui/layout/x2;

    .line 4
    move-result-object v0

    .line 5
    sput-object v0, Landroidx/compose/ui/layout/z3;->a:Landroidx/compose/ui/layout/x2;

    .line 7
    return-void
.end method

.method public static final a(Landroidx/compose/ui/layout/t2$a;)Ljava/util/List;
    .locals 0
    .param p0    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/t2$a;",
            ")",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/x2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/layout/a4;->b(Landroidx/compose/ui/layout/t2$a;)Ljava/util/List;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final b()Landroidx/compose/ui/layout/x2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/layout/z3;->a:Landroidx/compose/ui/layout/x2;

    .line 3
    return-object v0
.end method
