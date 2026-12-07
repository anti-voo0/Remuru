.class public final Landroidx/window/embedding/f0;
.super Ljava/lang/Object;
.source "EmbeddingAnimationParams.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/f0$a;,
        Landroidx/window/embedding/f0$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u000b\u0018\u00002\u00020\u0001:\u0002\u0014\u0017B1\u0008\u0002\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001a\u0010\u000f\u001a\u00020\u000e2\u0008\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u0018\u001a\u0004\u0008\u001b\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0019\u0010\u0018\u001a\u0004\u0008\u0017\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/window/embedding/f0;",
        "",
        "Landroidx/window/embedding/e0;",
        "animationBackground",
        "Landroidx/window/embedding/f0$a;",
        "openAnimation",
        "closeAnimation",
        "changeAnimation",
        "<init>",
        "(Landroidx/window/embedding/e0;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;)V",
        "",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Landroidx/window/embedding/e0;",
        "()Landroidx/window/embedding/e0;",
        "b",
        "Landroidx/window/embedding/f0$a;",
        "d",
        "()Landroidx/window/embedding/f0$a;",
        "c",
        "window_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Landroidx/window/embedding/e0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/window/embedding/f0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/window/embedding/f0$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/window/embedding/f0$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/window/embedding/e0;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/window/embedding/f0;->a:Landroidx/window/embedding/e0;

    .line 4
    iput-object p2, p0, Landroidx/window/embedding/f0;->b:Landroidx/window/embedding/f0$a;

    .line 5
    iput-object p3, p0, Landroidx/window/embedding/f0;->c:Landroidx/window/embedding/f0$a;

    .line 6
    iput-object p4, p0, Landroidx/window/embedding/f0;->d:Landroidx/window/embedding/f0$a;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/window/embedding/e0;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 7
    sget-object p1, Landroidx/window/embedding/e0;->b:Landroidx/window/embedding/e0;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    .line 8
    sget-object p2, Landroidx/window/embedding/f0$a;->c:Landroidx/window/embedding/f0$a;

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    .line 9
    sget-object p3, Landroidx/window/embedding/f0$a;->c:Landroidx/window/embedding/f0$a;

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    .line 10
    sget-object p4, Landroidx/window/embedding/f0$a;->c:Landroidx/window/embedding/f0$a;

    .line 11
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/window/embedding/f0;-><init>(Landroidx/window/embedding/e0;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/window/embedding/e0;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/window/embedding/f0;-><init>(Landroidx/window/embedding/e0;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;Landroidx/window/embedding/f0$a;)V

    return-void
.end method


# virtual methods
.method public final a()Landroidx/window/embedding/e0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/f0;->a:Landroidx/window/embedding/e0;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/window/embedding/f0$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/f0;->d:Landroidx/window/embedding/f0$a;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/window/embedding/f0$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/f0;->c:Landroidx/window/embedding/f0$a;

    .line 3
    return-object v0
.end method

.method public final d()Landroidx/window/embedding/f0$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/f0;->b:Landroidx/window/embedding/f0$a;

    .line 3
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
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
    instance-of v1, p1, Landroidx/window/embedding/f0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/window/embedding/f0;->a:Landroidx/window/embedding/e0;

    .line 13
    check-cast p1, Landroidx/window/embedding/f0;

    .line 15
    iget-object v3, p1, Landroidx/window/embedding/f0;->a:Landroidx/window/embedding/e0;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget-object v1, p0, Landroidx/window/embedding/f0;->b:Landroidx/window/embedding/f0$a;

    .line 25
    iget-object v3, p1, Landroidx/window/embedding/f0;->b:Landroidx/window/embedding/f0$a;

    .line 27
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    iget-object v1, p0, Landroidx/window/embedding/f0;->c:Landroidx/window/embedding/f0$a;

    .line 35
    iget-object v3, p1, Landroidx/window/embedding/f0;->c:Landroidx/window/embedding/f0$a;

    .line 37
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 43
    iget-object v1, p0, Landroidx/window/embedding/f0;->d:Landroidx/window/embedding/f0$a;

    .line 45
    iget-object p1, p1, Landroidx/window/embedding/f0;->d:Landroidx/window/embedding/f0$a;

    .line 47
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_2

    .line 53
    return v0

    .line 54
    :cond_2
    return v2
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/f0;->a:Landroidx/window/embedding/e0;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/window/embedding/f0;->b:Landroidx/window/embedding/f0$a;

    .line 11
    invoke-virtual {v1}, Landroidx/window/embedding/f0$a;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 18
    iget-object v0, p0, Landroidx/window/embedding/f0;->c:Landroidx/window/embedding/f0$a;

    .line 20
    invoke-virtual {v0}, Landroidx/window/embedding/f0$a;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 27
    iget-object v1, p0, Landroidx/window/embedding/f0;->d:Landroidx/window/embedding/f0$a;

    .line 29
    invoke-virtual {v1}, Landroidx/window/embedding/f0$a;->hashCode()I

    .line 32
    move-result v1

    .line 33
    add-int/2addr v1, v0

    .line 34
    return v1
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
    const-class v1, Landroidx/window/embedding/f0;

    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, ":{animationBackground="

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    iget-object v1, p0, Landroidx/window/embedding/f0;->a:Landroidx/window/embedding/e0;

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    const-string v1, ", openAnimation="

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    iget-object v1, p0, Landroidx/window/embedding/f0;->b:Landroidx/window/embedding/f0$a;

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    const-string v1, ", closeAnimation="

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    iget-object v1, p0, Landroidx/window/embedding/f0;->c:Landroidx/window/embedding/f0$a;

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    const-string v1, ", changeAnimation="

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    iget-object v1, p0, Landroidx/window/embedding/f0;->d:Landroidx/window/embedding/f0$a;

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 55
    const-string v1, " }"

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object v0

    .line 64
    return-object v0
.end method
