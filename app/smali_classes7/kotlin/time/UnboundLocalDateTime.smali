.class final Lkotlin/time/UnboundLocalDateTime;
.super Ljava/lang/Object;
.source "Instant.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlin/time/UnboundLocalDateTime$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u000e\n\u0002\u0008\r\u0008\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001#B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\u0008\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJY\u0010\u0015\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u000c2\u0006\u0010\r\u001a\u00020\u000226\u0010\u0014\u001a2\u0012\u0013\u0012\u00110\u000f\u00a2\u0006\u000c\u0008\u0010\u0012\u0008\u0008\u0011\u0012\u0004\u0008\u0008(\u0012\u0012\u0013\u0012\u00110\u0002\u00a2\u0006\u000c\u0008\u0010\u0012\u0008\u0008\u0011\u0012\u0004\u0008\u0008(\u0013\u0012\u0004\u0012\u00028\u00000\u000eH\u0086\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001b\u001a\u0004\u0008\u001f\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010\u001b\u001a\u0004\u0008\u001a\u0010\u001dR\u0017\u0010\u0006\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001f\u0010\u001b\u001a\u0004\u0008\u001e\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008!\u0010\u001b\u001a\u0004\u0008 \u0010\u001dR\u0017\u0010\u0008\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\"\u0010\u001b\u001a\u0004\u0008\"\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001c\u0010\u001b\u001a\u0004\u0008!\u0010\u001d\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006$"
    }
    d2 = {
        "Lkotlin/time/UnboundLocalDateTime;",
        "",
        "",
        "year",
        "month",
        "day",
        "hour",
        "minute",
        "second",
        "nanosecond",
        "<init>",
        "(IIIIIII)V",
        "T",
        "offsetSeconds",
        "Lkotlin/Function2;",
        "",
        "Lkotlin/ParameterName;",
        "name",
        "epochSeconds",
        "nanosecondOfSecond",
        "buildInstant",
        "h",
        "(ILkotlin/jvm/functions/Function2;)Ljava/lang/Object;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "I",
        "g",
        "()I",
        "b",
        "d",
        "c",
        "e",
        "f",
        "Companion",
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

.annotation build Lkotlin/time/ExperimentalTime;
.end annotation


# static fields
.field public static final h:Lkotlin/time/UnboundLocalDateTime$Companion;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:I

.field private final b:I

.field private final c:I

.field private final d:I

.field private final e:I

.field private final f:I

.field private final g:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lkotlin/time/UnboundLocalDateTime$Companion;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lkotlin/time/UnboundLocalDateTime$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    sput-object v0, Lkotlin/time/UnboundLocalDateTime;->h:Lkotlin/time/UnboundLocalDateTime$Companion;

    .line 9
    return-void
.end method

.method public constructor <init>(IIIIIII)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput p1, p0, Lkotlin/time/UnboundLocalDateTime;->a:I

    .line 6
    iput p2, p0, Lkotlin/time/UnboundLocalDateTime;->b:I

    .line 8
    iput p3, p0, Lkotlin/time/UnboundLocalDateTime;->c:I

    .line 10
    iput p4, p0, Lkotlin/time/UnboundLocalDateTime;->d:I

    .line 12
    iput p5, p0, Lkotlin/time/UnboundLocalDateTime;->e:I

    .line 14
    iput p6, p0, Lkotlin/time/UnboundLocalDateTime;->f:I

    .line 16
    iput p7, p0, Lkotlin/time/UnboundLocalDateTime;->g:I

    .line 18
    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->c:I

    .line 3
    return v0
.end method

.method public final b()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->d:I

    .line 3
    return v0
.end method

.method public final c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->e:I

    .line 3
    return v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->b:I

    .line 3
    return v0
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->g:I

    .line 3
    return v0
.end method

.method public final f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->f:I

    .line 3
    return v0
.end method

.method public final g()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->a:I

    .line 3
    return v0
.end method

.method public final h(ILkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 11
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(I",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Ljava/lang/Long;",
            "-",
            "Ljava/lang/Integer;",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "buildInstant"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->a:I

    .line 8
    int-to-long v1, v0

    .line 9
    const/16 v3, 0x16d

    .line 11
    int-to-long v3, v3

    .line 12
    mul-long/2addr v3, v1

    .line 13
    const-wide/16 v5, 0x0

    .line 15
    cmp-long v5, v1, v5

    .line 17
    if-ltz v5, :cond_0

    .line 19
    const/4 v5, 0x3

    .line 20
    int-to-long v5, v5

    .line 21
    add-long/2addr v5, v1

    .line 22
    const/4 v7, 0x4

    .line 23
    int-to-long v7, v7

    .line 24
    div-long/2addr v5, v7

    .line 25
    const/16 v7, 0x63

    .line 27
    int-to-long v7, v7

    .line 28
    add-long/2addr v7, v1

    .line 29
    const/16 v9, 0x64

    .line 31
    int-to-long v9, v9

    .line 32
    div-long/2addr v7, v9

    .line 33
    sub-long/2addr v5, v7

    .line 34
    const/16 v7, 0x18f

    .line 36
    int-to-long v7, v7

    .line 37
    add-long/2addr v1, v7

    .line 38
    const/16 v7, 0x190

    .line 40
    int-to-long v7, v7

    .line 41
    div-long/2addr v1, v7

    .line 42
    add-long/2addr v1, v5

    .line 43
    add-long/2addr v1, v3

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    const/4 v5, -0x4

    .line 46
    int-to-long v5, v5

    .line 47
    div-long v5, v1, v5

    .line 49
    const/16 v7, -0x64

    .line 51
    int-to-long v7, v7

    .line 52
    div-long v7, v1, v7

    .line 54
    sub-long/2addr v5, v7

    .line 55
    const/16 v7, -0x190

    .line 57
    int-to-long v7, v7

    .line 58
    div-long/2addr v1, v7

    .line 59
    add-long/2addr v1, v5

    .line 60
    sub-long v1, v3, v1

    .line 62
    :goto_0
    iget v3, p0, Lkotlin/time/UnboundLocalDateTime;->b:I

    .line 64
    mul-int/lit16 v4, v3, 0x16f

    .line 66
    add-int/lit16 v4, v4, -0x16a

    .line 68
    div-int/lit8 v4, v4, 0xc

    .line 70
    int-to-long v4, v4

    .line 71
    add-long/2addr v1, v4

    .line 72
    iget v4, p0, Lkotlin/time/UnboundLocalDateTime;->c:I

    .line 74
    add-int/lit8 v4, v4, -0x1

    .line 76
    int-to-long v4, v4

    .line 77
    add-long/2addr v1, v4

    .line 78
    const/4 v4, 0x2

    .line 79
    if-le v3, v4, :cond_2

    .line 81
    const-wide/16 v3, -0x1

    .line 83
    add-long/2addr v3, v1

    .line 84
    invoke-static {v0}, Lkotlin/time/InstantKt;->p(I)Z

    .line 87
    move-result v0

    .line 88
    if-nez v0, :cond_1

    .line 90
    const-wide/16 v3, -0x2

    .line 92
    add-long/2addr v1, v3

    .line 93
    goto :goto_1

    .line 94
    :cond_1
    move-wide v1, v3

    .line 95
    :cond_2
    :goto_1
    const v0, 0xafaa8

    .line 98
    int-to-long v3, v0

    .line 99
    sub-long/2addr v1, v3

    .line 100
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->d:I

    .line 102
    mul-int/lit16 v0, v0, 0xe10

    .line 104
    iget v3, p0, Lkotlin/time/UnboundLocalDateTime;->e:I

    .line 106
    mul-int/lit8 v3, v3, 0x3c

    .line 108
    add-int/2addr v3, v0

    .line 109
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->f:I

    .line 111
    add-int/2addr v3, v0

    .line 112
    const v0, 0x15180

    .line 115
    int-to-long v4, v0

    .line 116
    mul-long/2addr v1, v4

    .line 117
    int-to-long v3, v3

    .line 118
    add-long/2addr v1, v3

    .line 119
    int-to-long v3, p1

    .line 120
    sub-long/2addr v1, v3

    .line 121
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 124
    move-result-object p1

    .line 125
    iget v0, p0, Lkotlin/time/UnboundLocalDateTime;->g:I

    .line 127
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 130
    move-result-object v0

    .line 131
    invoke-interface {p2, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    move-result-object p1

    .line 135
    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "UnboundLocalDateTime("

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget v1, p0, Lkotlin/time/UnboundLocalDateTime;->a:I

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 13
    const/16 v1, 0x2d

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 18
    iget v2, p0, Lkotlin/time/UnboundLocalDateTime;->b:I

    .line 20
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 26
    iget v1, p0, Lkotlin/time/UnboundLocalDateTime;->c:I

    .line 28
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 31
    const/16 v1, 0x20

    .line 33
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 36
    iget v1, p0, Lkotlin/time/UnboundLocalDateTime;->d:I

    .line 38
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 41
    const/16 v1, 0x3a

    .line 43
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 46
    iget v2, p0, Lkotlin/time/UnboundLocalDateTime;->e:I

    .line 48
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 54
    iget v1, p0, Lkotlin/time/UnboundLocalDateTime;->f:I

    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 59
    const/16 v1, 0x2e

    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 64
    iget v1, p0, Lkotlin/time/UnboundLocalDateTime;->g:I

    .line 66
    const/16 v2, 0x29

    .line 68
    invoke-static {v0, v1, v2}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 71
    move-result-object v0

    .line 72
    return-object v0
.end method
