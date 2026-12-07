.class final Lkotlin/random/a;
.super Ljava/util/Random;
.source "PlatformRandom.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlin/random/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\r\u0008\u0002\u0018\u0000 \'2\u00020\u0001:\u0001!B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0014\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u000c\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\n\u0010\tJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\"\u001a\u0004\u0008!\u0010#R\u0016\u0010&\u001a\u00020\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008$\u0010%\u00a8\u0006("
    }
    d2 = {
        "Lkotlin/random/a;",
        "Ljava/util/Random;",
        "Lkotlin/random/Random;",
        "impl",
        "<init>",
        "(Lkotlin/random/Random;)V",
        "",
        "bits",
        "next",
        "(I)I",
        "nextInt",
        "()I",
        "bound",
        "",
        "nextBoolean",
        "()Z",
        "",
        "nextLong",
        "()J",
        "",
        "nextFloat",
        "()F",
        "",
        "nextDouble",
        "()D",
        "",
        "bytes",
        "",
        "nextBytes",
        "([B)V",
        "seed",
        "setSeed",
        "(J)V",
        "a",
        "Lkotlin/random/Random;",
        "()Lkotlin/random/Random;",
        "b",
        "Z",
        "seedInitialized",
        "c",
        "kotlin-stdlib"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final c:Lkotlin/random/a$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:J


# instance fields
.field private final a:Lkotlin/random/Random;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lkotlin/random/a$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lkotlin/random/a;->c:Lkotlin/random/a$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Lkotlin/random/Random;)V
    .locals 1
    .param p1    # Lkotlin/random/Random;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "impl"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/util/Random;-><init>()V

    .line 9
    iput-object p1, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    .line 11
    return-void
.end method


# virtual methods
.method public final a()Lkotlin/random/Random;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    .line 3
    return-object v0
.end method

.method protected next(I)I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    .line 3
    invoke-virtual {v0, p1}, Lkotlin/random/Random;->b(I)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public nextBoolean()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    .line 3
    invoke-virtual {v0}, Lkotlin/random/Random;->c()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public nextBytes([B)V
    .locals 1
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "bytes"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    .line 8
    invoke-virtual {v0, p1}, Lkotlin/random/Random;->e([B)[B

    .line 11
    return-void
.end method

.method public nextDouble()D
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    .line 3
    invoke-virtual {v0}, Lkotlin/random/Random;->h()D

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public nextFloat()F
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    .line 3
    invoke-virtual {v0}, Lkotlin/random/Random;->k()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public nextInt()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    invoke-virtual {v0}, Lkotlin/random/Random;->l()I

    move-result v0

    return v0
.end method

.method public nextInt(I)I
    .locals 1

    .prologue
    .line 2
    iget-object v0, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    invoke-virtual {v0, p1}, Lkotlin/random/Random;->m(I)I

    move-result p1

    return p1
.end method

.method public nextLong()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lkotlin/random/a;->a:Lkotlin/random/Random;

    .line 3
    invoke-virtual {v0}, Lkotlin/random/Random;->o()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public setSeed(J)V
    .locals 0

    .prologue
    .line 1
    iget-boolean p1, p0, Lkotlin/random/a;->b:Z

    .line 3
    if-nez p1, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    iput-boolean p1, p0, Lkotlin/random/a;->b:Z

    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 11
    const-string p2, "Setting seed is not supported."

    .line 13
    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 16
    throw p1
.end method
