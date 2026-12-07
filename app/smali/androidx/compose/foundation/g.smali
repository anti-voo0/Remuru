.class final Landroidx/compose/foundation/g;
.super Ljava/lang/Object;
.source "AndroidOverscroll.android.kt"

# interfaces
.implements Landroidx/compose/foundation/g5;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\n\u0008\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001bR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010\u001d\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/foundation/g;",
        "Landroidx/compose/foundation/g5;",
        "Landroid/content/Context;",
        "context",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Landroidx/compose/ui/graphics/h2;",
        "glowColor",
        "Landroidx/compose/foundation/layout/g8;",
        "glowDrawPadding",
        "<init>",
        "(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/foundation/f5;",
        "a",
        "()Landroidx/compose/foundation/f5;",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "Landroid/content/Context;",
        "b",
        "Landroidx/compose/ui/unit/e;",
        "c",
        "J",
        "d",
        "Landroidx/compose/foundation/layout/g8;",
        "foundation"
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
.field private final a:Landroid/content/Context;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/unit/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:J

.field private final d:Landroidx/compose/foundation/layout/g8;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/compose/foundation/g;->a:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/g;->b:Landroidx/compose/ui/unit/e;

    .line 5
    iput-wide p3, p0, Landroidx/compose/foundation/g;->c:J

    .line 6
    iput-object p5, p0, Landroidx/compose/foundation/g;->d:Landroidx/compose/foundation/layout/g8;

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    .prologue
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_0

    .line 7
    invoke-static {}, Landroidx/compose/foundation/v;->b()J

    move-result-wide p3

    :cond_0
    move-wide v3, p3

    and-int/lit8 p3, p6, 0x8

    if-eqz p3, :cond_1

    .line 8
    invoke-static {}, Landroidx/compose/foundation/v;->c()Landroidx/compose/foundation/layout/g8;

    move-result-object p5

    :cond_1
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v5, p5

    .line 9
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/g;-><init>(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/g;-><init>(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;)V

    return-void
.end method


# virtual methods
.method public a()Landroidx/compose/foundation/f5;
    .locals 7
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/f;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/g;->a:Landroid/content/Context;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/g;->b:Landroidx/compose/ui/unit/e;

    .line 7
    iget-wide v3, p0, Landroidx/compose/foundation/g;->c:J

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/g;->d:Landroidx/compose/foundation/layout/g8;

    .line 11
    const/4 v6, 0x0

    .line 12
    invoke-direct/range {v0 .. v6}, Landroidx/compose/foundation/f;-><init>(Landroid/content/Context;Landroidx/compose/ui/unit/e;JLandroidx/compose/foundation/layout/g8;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    if-eqz p1, :cond_1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    move-result-object v1

    .line 11
    goto :goto_0

    .line 12
    :cond_1
    const/4 v1, 0x0

    .line 13
    :goto_0
    const-class v2, Landroidx/compose/foundation/g;

    .line 15
    invoke-virtual {v2, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    if-nez v1, :cond_2

    .line 22
    return v2

    .line 23
    :cond_2
    const-string v1, "null cannot be cast to non-null type androidx.compose.foundation.AndroidEdgeEffectOverscrollFactory"

    .line 25
    invoke-static {p1, v1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    check-cast p1, Landroidx/compose/foundation/g;

    .line 30
    iget-object v1, p0, Landroidx/compose/foundation/g;->a:Landroid/content/Context;

    .line 32
    iget-object v3, p1, Landroidx/compose/foundation/g;->a:Landroid/content/Context;

    .line 34
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 37
    move-result v1

    .line 38
    if-nez v1, :cond_3

    .line 40
    return v2

    .line 41
    :cond_3
    iget-object v1, p0, Landroidx/compose/foundation/g;->b:Landroidx/compose/ui/unit/e;

    .line 43
    iget-object v3, p1, Landroidx/compose/foundation/g;->b:Landroidx/compose/ui/unit/e;

    .line 45
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 48
    move-result v1

    .line 49
    if-nez v1, :cond_4

    .line 51
    return v2

    .line 52
    :cond_4
    iget-wide v3, p0, Landroidx/compose/foundation/g;->c:J

    .line 54
    iget-wide v5, p1, Landroidx/compose/foundation/g;->c:J

    .line 56
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/ui/graphics/h2;->y(JJ)Z

    .line 59
    move-result v1

    .line 60
    if-nez v1, :cond_5

    .line 62
    return v2

    .line 63
    :cond_5
    iget-object v1, p0, Landroidx/compose/foundation/g;->d:Landroidx/compose/foundation/layout/g8;

    .line 65
    iget-object p1, p1, Landroidx/compose/foundation/g;->d:Landroidx/compose/foundation/layout/g8;

    .line 67
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 70
    move-result p1

    .line 71
    if-nez p1, :cond_6

    .line 73
    return v2

    .line 74
    :cond_6
    return v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/g;->a:Landroid/content/Context;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/compose/foundation/g;->b:Landroidx/compose/ui/unit/e;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 18
    iget-wide v2, p0, Landroidx/compose/foundation/g;->c:J

    .line 20
    invoke-static {v2, v3}, Landroidx/compose/ui/graphics/h2;->K(J)I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 27
    iget-object v1, p0, Landroidx/compose/foundation/g;->d:Landroidx/compose/foundation/layout/g8;

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, v0

    .line 34
    return v1
.end method
