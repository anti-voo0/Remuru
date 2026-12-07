.class public final Landroidx/compose/ui/graphics/p3$a;
.super Ljava/lang/Object;
.source "Interpolatable.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/graphics/p3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0010\u0007\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J+\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/p3$a;",
        "",
        "<init>",
        "()V",
        "a",
        "b",
        "",
        "t",
        "(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;",
        "ui-graphics"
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
.field static final synthetic a:Landroidx/compose/ui/graphics/p3$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/p3$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/ui/graphics/p3$a;->a:Landroidx/compose/ui/graphics/p3$a;

    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x3f000000    # 0.5f

    .line 7
    if-eqz v0, :cond_0

    .line 9
    cmpg-float p3, p3, v1

    .line 11
    if-gez p3, :cond_3

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    instance-of v0, p1, Landroidx/compose/ui/graphics/p3;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    move-object v0, p1

    .line 19
    check-cast v0, Landroidx/compose/ui/graphics/p3;

    .line 21
    invoke-interface {v0, p2, p3}, Landroidx/compose/ui/graphics/p3;->b(Ljava/lang/Object;F)Ljava/lang/Object;

    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    :goto_0
    if-nez v0, :cond_2

    .line 29
    instance-of v2, p2, Landroidx/compose/ui/graphics/p3;

    .line 31
    if-eqz v2, :cond_2

    .line 33
    move-object v0, p2

    .line 34
    check-cast v0, Landroidx/compose/ui/graphics/p3;

    .line 36
    const/4 v2, 0x1

    .line 37
    int-to-float v2, v2

    .line 38
    sub-float/2addr v2, p3

    .line 39
    invoke-interface {v0, p1, v2}, Landroidx/compose/ui/graphics/p3;->b(Ljava/lang/Object;F)Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    :cond_2
    if-nez v0, :cond_4

    .line 45
    cmpg-float p3, p3, v1

    .line 47
    if-gez p3, :cond_3

    .line 49
    :goto_1
    return-object p1

    .line 50
    :cond_3
    return-object p2

    .line 51
    :cond_4
    return-object v0
.end method
