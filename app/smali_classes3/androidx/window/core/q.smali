.class public final Landroidx/window/core/q;
.super Ljava/lang/Object;
.source "Version.kt"

# interfaces
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/window/core/q$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Landroidx/window/core/q;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0008\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u0000 %2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0015B)\u0008\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\n\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0018\u0010\r\u001a\u00020\u00022\u0006\u0010\u000c\u001a\u00020\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\u0008\u0010\u000c\u001a\u0004\u0018\u00010\u000fH\u0096\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0016\u001a\u0004\u0008\u0019\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u0016\u001a\u0004\u0008\u001b\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\u000bR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#\u00a8\u0006&"
    }
    d2 = {
        "Landroidx/window/core/q;",
        "",
        "",
        "major",
        "minor",
        "patch",
        "",
        "description",
        "<init>",
        "(IIILjava/lang/String;)V",
        "toString",
        "()Ljava/lang/String;",
        "other",
        "g",
        "(Landroidx/window/core/q;)I",
        "",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "a",
        "I",
        "j",
        "b",
        "k",
        "c",
        "l",
        "d",
        "Ljava/lang/String;",
        "i",
        "Ljava/math/BigInteger;",
        "e",
        "Lkotlin/Lazy;",
        "h",
        "()Ljava/math/BigInteger;",
        "bigInteger",
        "f",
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
.field public static final f:Landroidx/window/core/q$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Landroidx/window/core/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final h:Landroidx/window/core/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final i:Landroidx/window/core/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final j:Landroidx/window/core/q;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final k:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:I

.field private final b:I

.field private final c:I

.field private final d:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    const-string v0, "(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?"

    sput-object v0, Landroidx/window/core/q;->k:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/window/core/q$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/window/core/q;->f:Landroidx/window/core/q$a;

    .line 8
    new-instance v0, Landroidx/window/core/q;

    .line 10
    const/4 v1, 0x0

    .line 11
    const-string v2, ""

    .line 13
    invoke-direct {v0, v1, v1, v1, v2}, Landroidx/window/core/q;-><init>(IIILjava/lang/String;)V

    .line 16
    sput-object v0, Landroidx/window/core/q;->g:Landroidx/window/core/q;

    .line 18
    new-instance v0, Landroidx/window/core/q;

    .line 20
    const/4 v3, 0x1

    .line 21
    invoke-direct {v0, v1, v3, v1, v2}, Landroidx/window/core/q;-><init>(IIILjava/lang/String;)V

    .line 24
    sput-object v0, Landroidx/window/core/q;->h:Landroidx/window/core/q;

    .line 26
    new-instance v0, Landroidx/window/core/q;

    .line 28
    invoke-direct {v0, v3, v1, v1, v2}, Landroidx/window/core/q;-><init>(IIILjava/lang/String;)V

    .line 31
    sput-object v0, Landroidx/window/core/q;->i:Landroidx/window/core/q;

    .line 33
    sput-object v0, Landroidx/window/core/q;->j:Landroidx/window/core/q;

    .line 35
    return-void
.end method

.method private constructor <init>(IIILjava/lang/String;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Landroidx/window/core/q;->a:I

    iput p2, p0, Landroidx/window/core/q;->b:I

    iput p3, p0, Landroidx/window/core/q;->c:I

    iput-object p4, p0, Landroidx/window/core/q;->d:Ljava/lang/String;

    .line 3
    new-instance p1, Landroidx/window/core/p;

    invoke-direct {p1, p0}, Landroidx/window/core/p;-><init>(Landroidx/window/core/q;)V

    invoke-static {p1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, Landroidx/window/core/q;->e:Lkotlin/Lazy;

    return-void
.end method

.method public synthetic constructor <init>(IIILjava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Landroidx/window/core/q;-><init>(IIILjava/lang/String;)V

    return-void
.end method

.method public static synthetic a(Landroidx/window/core/q;)Ljava/math/BigInteger;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/window/core/q;->f(Landroidx/window/core/q;)Ljava/math/BigInteger;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic b()Landroidx/window/core/q;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/core/q;->j:Landroidx/window/core/q;

    .line 3
    return-object v0
.end method

.method public static final synthetic c()Landroidx/window/core/q;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/core/q;->g:Landroidx/window/core/q;

    .line 3
    return-object v0
.end method

.method public static final synthetic d()Landroidx/window/core/q;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/core/q;->h:Landroidx/window/core/q;

    .line 3
    return-object v0
.end method

.method public static final synthetic e()Landroidx/window/core/q;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/window/core/q;->i:Landroidx/window/core/q;

    .line 3
    return-object v0
.end method

.method private static final f(Landroidx/window/core/q;)Ljava/math/BigInteger;
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Landroidx/window/core/q;->a:I

    .line 3
    int-to-long v0, v0

    .line 4
    invoke-static {v0, v1}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 7
    move-result-object v0

    .line 8
    const/16 v1, 0x20

    .line 10
    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->shiftLeft(I)Ljava/math/BigInteger;

    .line 13
    move-result-object v0

    .line 14
    iget v2, p0, Landroidx/window/core/q;->b:I

    .line 16
    int-to-long v2, v2

    .line 17
    invoke-static {v2, v3}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v0, v2}, Ljava/math/BigInteger;->or(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0, v1}, Ljava/math/BigInteger;->shiftLeft(I)Ljava/math/BigInteger;

    .line 28
    move-result-object v0

    .line 29
    iget p0, p0, Landroidx/window/core/q;->c:I

    .line 31
    int-to-long v1, p0

    .line 32
    invoke-static {v1, v2}, Ljava/math/BigInteger;->valueOf(J)Ljava/math/BigInteger;

    .line 35
    move-result-object p0

    .line 36
    invoke-virtual {v0, p0}, Ljava/math/BigInteger;->or(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method private final h()Ljava/math/BigInteger;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/core/q;->e:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "getValue(...)"

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    check-cast v0, Ljava/math/BigInteger;

    .line 14
    return-object v0
.end method

.method public static final m(Ljava/lang/String;)Landroidx/window/core/q;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/window/core/q;->f:Landroidx/window/core/q$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/window/core/q$a;->e(Ljava/lang/String;)Landroidx/window/core/q;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/window/core/q;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/window/core/q;->g(Landroidx/window/core/q;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/window/core/q;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    iget v0, p0, Landroidx/window/core/q;->a:I

    .line 9
    check-cast p1, Landroidx/window/core/q;

    .line 11
    iget v2, p1, Landroidx/window/core/q;->a:I

    .line 13
    if-ne v0, v2, :cond_1

    .line 15
    iget v0, p0, Landroidx/window/core/q;->b:I

    .line 17
    iget v2, p1, Landroidx/window/core/q;->b:I

    .line 19
    if-ne v0, v2, :cond_1

    .line 21
    iget v0, p0, Landroidx/window/core/q;->c:I

    .line 23
    iget p1, p1, Landroidx/window/core/q;->c:I

    .line 25
    if-ne v0, p1, :cond_1

    .line 27
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_1
    return v1
.end method

.method public g(Landroidx/window/core/q;)I
    .locals 1
    .param p1    # Landroidx/window/core/q;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Landroidx/window/core/q;->h()Ljava/math/BigInteger;

    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p1}, Landroidx/window/core/q;->h()Ljava/math/BigInteger;

    .line 13
    move-result-object p1

    .line 14
    invoke-virtual {v0, p1}, Ljava/math/BigInteger;->compareTo(Ljava/math/BigInteger;)I

    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    const/16 v0, 0x20f

    .line 3
    iget v1, p0, Landroidx/window/core/q;->a:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    mul-int/lit8 v0, v0, 0x1f

    .line 8
    iget v1, p0, Landroidx/window/core/q;->b:I

    .line 10
    add-int/2addr v0, v1

    .line 11
    mul-int/lit8 v0, v0, 0x1f

    .line 13
    iget v1, p0, Landroidx/window/core/q;->c:I

    .line 15
    add-int/2addr v0, v1

    .line 16
    return v0
.end method

.method public final i()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/core/q;->d:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public final j()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/window/core/q;->a:I

    .line 3
    return v0
.end method

.method public final k()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/window/core/q;->b:I

    .line 3
    return v0
.end method

.method public final l()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/window/core/q;->c:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/window/core/q;->d:Ljava/lang/String;

    .line 3
    invoke-static {v0}, Lkotlin/text/StringsKt;->O3(Ljava/lang/CharSequence;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    .line 11
    const-string v1, "-"

    .line 13
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 16
    iget-object v1, p0, Landroidx/window/core/q;->d:Ljava/lang/String;

    .line 18
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    const-string v0, ""

    .line 28
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    .line 30
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 33
    iget v2, p0, Landroidx/window/core/q;->a:I

    .line 35
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 38
    const/16 v2, 0x2e

    .line 40
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 43
    iget v3, p0, Landroidx/window/core/q;->b:I

    .line 45
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 48
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 51
    iget v2, p0, Landroidx/window/core/q;->c:I

    .line 53
    invoke-static {v1, v2, v0}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 56
    move-result-object v0

    .line 57
    return-object v0
.end method
