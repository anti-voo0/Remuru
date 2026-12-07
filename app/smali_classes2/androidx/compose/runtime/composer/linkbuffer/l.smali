.class public final Landroidx/compose/runtime/composer/linkbuffer/l;
.super Ljava/lang/Object;
.source "LinkAnchor.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\n\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u001f\u0010\t\u001a\u00020\u0008*\u00020\u00042\n\u0010\u0007\u001a\u00060\u0005j\u0002`\u0006H\u0000\u00a2\u0006\u0004\u0008\t\u0010\n\u001a\u001b\u0010\r\u001a\u00020\u000c*\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000e\"\u001a\u0010\u0012\u001a\u00020\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u001a\u0010\u0015\u001a\u00020\u00018\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0013\u0010\u000f\u001a\u0004\u0008\u0014\u0010\u0011\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/runtime/g;",
        "Landroidx/compose/runtime/composer/linkbuffer/k;",
        "c",
        "(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;",
        "Landroidx/compose/runtime/composer/linkbuffer/t;",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;",
        "handle",
        "Landroidx/compose/runtime/composer/linkbuffer/a;",
        "a",
        "(Landroidx/compose/runtime/composer/linkbuffer/t;J)Landroidx/compose/runtime/composer/linkbuffer/a;",
        "anchorHandle",
        "",
        "f",
        "(Landroidx/compose/runtime/composer/linkbuffer/t;Landroidx/compose/runtime/composer/linkbuffer/a;)Z",
        "Landroidx/compose/runtime/composer/linkbuffer/k;",
        "e",
        "()Landroidx/compose/runtime/composer/linkbuffer/k;",
        "NullAnchor",
        "b",
        "d",
        "LazyAnchor",
        "runtime"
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
.field private static final a:Landroidx/compose/runtime/composer/linkbuffer/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/runtime/composer/linkbuffer/k;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 3
    const/4 v1, -0x1

    .line 4
    invoke-direct {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/k;-><init>(I)V

    .line 7
    sput-object v0, Landroidx/compose/runtime/composer/linkbuffer/l;->a:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 9
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Landroidx/compose/runtime/composer/linkbuffer/k;-><init>(I)V

    .line 15
    sput-object v0, Landroidx/compose/runtime/composer/linkbuffer/l;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 17
    return-void
.end method

.method public static final a(Landroidx/compose/runtime/composer/linkbuffer/t;J)Landroidx/compose/runtime/composer/linkbuffer/a;
    .locals 3
    .param p0    # Landroidx/compose/runtime/composer/linkbuffer/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/composer/linkbuffer/a;

    .line 3
    long-to-int v1, p1

    .line 4
    invoke-static {p0, v1}, Landroidx/compose/runtime/composer/linkbuffer/l;->b(Landroidx/compose/runtime/composer/linkbuffer/t;I)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 7
    move-result-object v1

    .line 8
    const/16 v2, 0x20

    .line 10
    ushr-long/2addr p1, v2

    .line 11
    long-to-int p1, p1

    .line 12
    invoke-static {p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/l;->b(Landroidx/compose/runtime/composer/linkbuffer/t;I)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 15
    move-result-object p0

    .line 16
    invoke-direct {v0, v1, p0}, Landroidx/compose/runtime/composer/linkbuffer/a;-><init>(Landroidx/compose/runtime/composer/linkbuffer/k;Landroidx/compose/runtime/composer/linkbuffer/k;)V

    .line 19
    return-object v0
.end method

.method private static final b(Landroidx/compose/runtime/composer/linkbuffer/t;I)Landroidx/compose/runtime/composer/linkbuffer/k;
    .locals 1

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_1

    .line 4
    if-eqz p1, :cond_0

    .line 6
    invoke-virtual {p0, p1}, Landroidx/compose/runtime/composer/linkbuffer/t;->e(I)Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 9
    move-result-object p0

    .line 10
    return-object p0

    .line 11
    :cond_0
    sget-object p0, Landroidx/compose/runtime/composer/linkbuffer/l;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 13
    return-object p0

    .line 14
    :cond_1
    sget-object p0, Landroidx/compose/runtime/composer/linkbuffer/l;->a:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 16
    return-object p0
.end method

.method public static final c(Landroidx/compose/runtime/g;)Landroidx/compose/runtime/composer/linkbuffer/k;
    .locals 1
    .param p0    # Landroidx/compose/runtime/g;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p0, Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    check-cast p0, Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    :goto_0
    if-eqz p0, :cond_1

    .line 11
    return-object p0

    .line 12
    :cond_1
    const-string p0, "Inconsistent composition"

    .line 14
    invoke-static {p0}, Landroidx/compose/runtime/o0;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 17
    move-result-object p0

    .line 18
    throw p0
.end method

.method public static final d()Landroidx/compose/runtime/composer/linkbuffer/k;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/composer/linkbuffer/l;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 3
    return-object v0
.end method

.method public static final e()Landroidx/compose/runtime/composer/linkbuffer/k;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/runtime/composer/linkbuffer/l;->a:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 3
    return-object v0
.end method

.method public static final f(Landroidx/compose/runtime/composer/linkbuffer/t;Landroidx/compose/runtime/composer/linkbuffer/a;)Z
    .locals 0
    .param p0    # Landroidx/compose/runtime/composer/linkbuffer/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1, p0}, Landroidx/compose/runtime/composer/linkbuffer/a;->b(Landroidx/compose/runtime/composer/linkbuffer/t;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method
