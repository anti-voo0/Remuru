.class public final Landroidx/window/embedding/z3;
.super Ljava/lang/Object;
.source "SplitAttributes.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/embedding/z3$a;,
        Landroidx/window/embedding/z3$b;,
        Landroidx/window/embedding/z3$c;,
        Landroidx/window/embedding/z3$d;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0010\u0018\u0000 \u00182\u00020\u0001:\u0004\u001c\u001e\u001a\u0016B1\u0008\u0002\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u0017\u001a\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008\u001a\u0010 R\u0017\u0010\t\u001a\u00020\u00088\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010!\u001a\u0004\u0008\u001e\u0010\"\u00a8\u0006#"
    }
    d2 = {
        "Landroidx/window/embedding/z3;",
        "",
        "Landroidx/window/embedding/z3$d;",
        "splitType",
        "Landroidx/window/embedding/z3$c;",
        "layoutDirection",
        "Landroidx/window/embedding/f0;",
        "animationParams",
        "Landroidx/window/embedding/l;",
        "dividerAttributes",
        "<init>",
        "(Landroidx/window/embedding/z3$d;Landroidx/window/embedding/z3$c;Landroidx/window/embedding/f0;Landroidx/window/embedding/l;)V",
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
        "Landroidx/window/embedding/z3$d;",
        "e",
        "()Landroidx/window/embedding/z3$d;",
        "b",
        "Landroidx/window/embedding/z3$c;",
        "d",
        "()Landroidx/window/embedding/z3$c;",
        "c",
        "Landroidx/window/embedding/f0;",
        "()Landroidx/window/embedding/f0;",
        "Landroidx/window/embedding/l;",
        "()Landroidx/window/embedding/l;",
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


# static fields
.field public static final e:Landroidx/window/embedding/z3$b;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/window/embedding/z3$d;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/window/embedding/z3$c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/window/embedding/f0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/window/embedding/l;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "z3"

    sput-object v0, Landroidx/window/embedding/z3;->f:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/window/embedding/z3$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/embedding/z3;->e:Landroidx/window/embedding/z3$b;

    .line 8
    return-void
.end method

.method private constructor <init>(Landroidx/window/embedding/z3$d;Landroidx/window/embedding/z3$c;Landroidx/window/embedding/f0;Landroidx/window/embedding/l;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/window/embedding/z3;->a:Landroidx/window/embedding/z3$d;

    .line 4
    iput-object p2, p0, Landroidx/window/embedding/z3;->b:Landroidx/window/embedding/z3$c;

    .line 5
    iput-object p3, p0, Landroidx/window/embedding/z3;->c:Landroidx/window/embedding/f0;

    .line 6
    iput-object p4, p0, Landroidx/window/embedding/z3;->d:Landroidx/window/embedding/l;

    return-void
.end method

.method synthetic constructor <init>(Landroidx/window/embedding/z3$d;Landroidx/window/embedding/z3$c;Landroidx/window/embedding/f0;Landroidx/window/embedding/l;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 7
    sget-object p1, Landroidx/window/embedding/z3$d;->e:Landroidx/window/embedding/z3$d;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    .line 8
    sget-object p2, Landroidx/window/embedding/z3$c;->d:Landroidx/window/embedding/z3$c;

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    .line 9
    new-instance p3, Landroidx/window/embedding/f0$b;

    invoke-direct {p3}, Landroidx/window/embedding/f0$b;-><init>()V

    invoke-virtual {p3}, Landroidx/window/embedding/f0$b;->a()Landroidx/window/embedding/f0;

    move-result-object p3

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    .line 10
    sget-object p4, Landroidx/window/embedding/l;->e:Landroidx/window/embedding/l;

    .line 11
    :cond_3
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/window/embedding/z3;-><init>(Landroidx/window/embedding/z3$d;Landroidx/window/embedding/z3$c;Landroidx/window/embedding/f0;Landroidx/window/embedding/l;)V

    return-void
.end method

.method public synthetic constructor <init>(Landroidx/window/embedding/z3$d;Landroidx/window/embedding/z3$c;Landroidx/window/embedding/f0;Landroidx/window/embedding/l;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/window/embedding/z3;-><init>(Landroidx/window/embedding/z3$d;Landroidx/window/embedding/z3$c;Landroidx/window/embedding/f0;Landroidx/window/embedding/l;)V

    return-void
.end method

.method public static final synthetic a()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/embedding/z3;->f:Ljava/lang/String;

    .line 3
    return-object v0
.end method


# virtual methods
.method public final b()Landroidx/window/embedding/f0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/z3;->c:Landroidx/window/embedding/f0;

    .line 3
    return-object v0
.end method

.method public final c()Landroidx/window/embedding/l;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/z3;->d:Landroidx/window/embedding/l;

    .line 3
    return-object v0
.end method

.method public final d()Landroidx/window/embedding/z3$c;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/z3;->b:Landroidx/window/embedding/z3$c;

    .line 3
    return-object v0
.end method

.method public final e()Landroidx/window/embedding/z3$d;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/embedding/z3;->a:Landroidx/window/embedding/z3$d;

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
    instance-of v1, p1, Landroidx/window/embedding/z3;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    iget-object v1, p0, Landroidx/window/embedding/z3;->a:Landroidx/window/embedding/z3$d;

    .line 13
    check-cast p1, Landroidx/window/embedding/z3;

    .line 15
    iget-object v3, p1, Landroidx/window/embedding/z3;->a:Landroidx/window/embedding/z3$d;

    .line 17
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_2

    .line 23
    iget-object v1, p0, Landroidx/window/embedding/z3;->b:Landroidx/window/embedding/z3$c;

    .line 25
    iget-object v3, p1, Landroidx/window/embedding/z3;->b:Landroidx/window/embedding/z3$c;

    .line 27
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    move-result v1

    .line 31
    if-eqz v1, :cond_2

    .line 33
    iget-object v1, p0, Landroidx/window/embedding/z3;->c:Landroidx/window/embedding/f0;

    .line 35
    iget-object v3, p1, Landroidx/window/embedding/z3;->c:Landroidx/window/embedding/f0;

    .line 37
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_2

    .line 43
    iget-object v1, p0, Landroidx/window/embedding/z3;->d:Landroidx/window/embedding/l;

    .line 45
    iget-object p1, p1, Landroidx/window/embedding/z3;->d:Landroidx/window/embedding/l;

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
    iget-object v0, p0, Landroidx/window/embedding/z3;->a:Landroidx/window/embedding/z3$d;

    .line 3
    invoke-virtual {v0}, Landroidx/window/embedding/z3$d;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Landroidx/window/embedding/z3;->b:Landroidx/window/embedding/z3$c;

    .line 11
    invoke-virtual {v1}, Landroidx/window/embedding/z3$c;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 18
    iget-object v0, p0, Landroidx/window/embedding/z3;->c:Landroidx/window/embedding/f0;

    .line 20
    invoke-virtual {v0}, Landroidx/window/embedding/f0;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    mul-int/lit8 v0, v0, 0x1f

    .line 27
    iget-object v1, p0, Landroidx/window/embedding/z3;->d:Landroidx/window/embedding/l;

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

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
    const-class v1, Landroidx/window/embedding/z3;

    .line 8
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    const-string v1, ":{splitType="

    .line 17
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    iget-object v1, p0, Landroidx/window/embedding/z3;->a:Landroidx/window/embedding/z3$d;

    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 25
    const-string v1, ", layoutDir="

    .line 27
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    iget-object v1, p0, Landroidx/window/embedding/z3;->b:Landroidx/window/embedding/z3$c;

    .line 32
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 35
    const-string v1, ", animationParams="

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 40
    iget-object v1, p0, Landroidx/window/embedding/z3;->c:Landroidx/window/embedding/f0;

    .line 42
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 45
    const-string v1, ", dividerAttributes="

    .line 47
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    iget-object v1, p0, Landroidx/window/embedding/z3;->d:Landroidx/window/embedding/l;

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
