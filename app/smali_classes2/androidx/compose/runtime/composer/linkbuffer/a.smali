.class public final Landroidx/compose/runtime/composer/linkbuffer/a;
.super Ljava/lang/Object;
.source "LinkAnchor.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLinkAnchor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkAnchor.kt\nandroidx/compose/runtime/composer/linkbuffer/AnchorHandle\n+ 2 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,80:1\n70#2:81\n*S KotlinDebug\n*F\n+ 1 LinkAnchor.kt\nandroidx/compose/runtime/composer/linkbuffer/AnchorHandle\n*L\n52#1:81\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0011\u0010\u000f\u001a\u00060\rj\u0002`\u000e\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00020\u0007H\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0016\u00a8\u0006\u0017"
    }
    d2 = {
        "Landroidx/compose/runtime/composer/linkbuffer/a;",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/k;",
        "groupAnchor",
        "contextAnchor",
        "<init>",
        "(Landroidx/compose/runtime/composer/linkbuffer/k;Landroidx/compose/runtime/composer/linkbuffer/k;)V",
        "Landroidx/compose/runtime/composer/linkbuffer/t;",
        "addressSpace",
        "anchor",
        "",
        "a",
        "(Landroidx/compose/runtime/composer/linkbuffer/t;Landroidx/compose/runtime/composer/linkbuffer/k;)Z",
        "",
        "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;",
        "c",
        "()J",
        "",
        "toString",
        "()Ljava/lang/String;",
        "b",
        "(Landroidx/compose/runtime/composer/linkbuffer/t;)Z",
        "Landroidx/compose/runtime/composer/linkbuffer/k;",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLinkAnchor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LinkAnchor.kt\nandroidx/compose/runtime/composer/linkbuffer/AnchorHandle\n+ 2 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n*L\n1#1,80:1\n70#2:81\n*S KotlinDebug\n*F\n+ 1 LinkAnchor.kt\nandroidx/compose/runtime/composer/linkbuffer/AnchorHandle\n*L\n52#1:81\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Landroidx/compose/runtime/composer/linkbuffer/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/composer/linkbuffer/k;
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

.method public constructor <init>(Landroidx/compose/runtime/composer/linkbuffer/k;Landroidx/compose/runtime/composer/linkbuffer/k;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/composer/linkbuffer/k;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/composer/linkbuffer/a;->a:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/composer/linkbuffer/a;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 8
    return-void
.end method

.method private final a(Landroidx/compose/runtime/composer/linkbuffer/t;Landroidx/compose/runtime/composer/linkbuffer/k;)Z
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/composer/linkbuffer/l;->e()Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_1

    .line 11
    invoke-static {}, Landroidx/compose/runtime/composer/linkbuffer/l;->d()Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/composer/linkbuffer/t;->y(Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 28
    return p1
.end method


# virtual methods
.method public final b(Landroidx/compose/runtime/composer/linkbuffer/t;)Z
    .locals 1
    .param p1    # Landroidx/compose/runtime/composer/linkbuffer/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a;->a:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 3
    invoke-direct {p0, p1, v0}, Landroidx/compose/runtime/composer/linkbuffer/a;->a(Landroidx/compose/runtime/composer/linkbuffer/t;Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 11
    invoke-direct {p0, p1, v0}, Landroidx/compose/runtime/composer/linkbuffer/a;->a(Landroidx/compose/runtime/composer/linkbuffer/t;Landroidx/compose/runtime/composer/linkbuffer/k;)Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    const/4 p1, 0x1

    .line 18
    return p1

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    return p1
.end method

.method public final c()J
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/composer/linkbuffer/a;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a;->a:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 12
    move-result v1

    .line 13
    int-to-long v2, v0

    .line 14
    const/16 v0, 0x20

    .line 16
    shl-long/2addr v2, v0

    .line 17
    invoke-static {v1}, Lkotlin/UInt;->h(I)I

    .line 20
    int-to-long v0, v1

    .line 21
    const-wide v4, 0xffffffffL

    .line 26
    and-long/2addr v0, v4

    .line 27
    or-long/2addr v0, v2

    .line 28
    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ": "

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a;->a:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 20
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 23
    move-result v1

    .line 24
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 27
    const/16 v1, 0x3a

    .line 29
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 32
    iget-object v1, p0, Landroidx/compose/runtime/composer/linkbuffer/a;->b:Landroidx/compose/runtime/composer/linkbuffer/k;

    .line 34
    invoke-virtual {v1}, Landroidx/compose/runtime/composer/linkbuffer/k;->b()I

    .line 37
    move-result v1

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object v0

    .line 45
    return-object v0
.end method
