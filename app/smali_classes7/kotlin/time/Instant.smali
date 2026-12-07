.class public final Lkotlin/time/Instant;
.super Ljava/lang/Object;
.source "Instant.kt"

# interfaces
.implements Ljava/lang/Comparable;
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlin/time/Instant$Companion;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Comparable<",
        "Lkotlin/time/Instant;",
        ">;",
        "Ljava/io/Serializable;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Instant.kt\nkotlin/time/InstantKt\n+ 4 Duration.kt\nkotlin/time/Duration\n*L\n1#1,864:1\n1#2:865\n803#3,14:866\n786#3,6:880\n803#3,14:886\n786#3,6:900\n786#3,6:907\n548#4:906\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n*L\n150#1:866,14\n153#1:880,6\n161#1:886,14\n164#1:900,6\n188#1:907,6\n184#1:906\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000b\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0002\u0008\n\u0008\u0007\u0018\u0000 \u001d2\u0008\u0012\u0004\u0012\u00020\u00000\u00012\u00060\u0002j\u0002`\u0003:\u0001-B\u0019\u0008\u0000\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\u0011\u001a\u00020\u00102\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0018\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0086\u0002\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u0015H\u0086\u0002\u00a2\u0006\u0004\u0008\u0019\u0010\u0018J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0000H\u0086\u0002\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u0018\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001a\u0010 \u001a\u00020\u001f2\u0008\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0096\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u000f\u0010%\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010#\u00a8\u0006."
    }
    d2 = {
        "Lkotlin/time/Instant;",
        "",
        "Ljava/io/Serializable;",
        "Lkotlin/io/Serializable;",
        "",
        "epochSeconds",
        "",
        "nanosecondsOfSecond",
        "<init>",
        "(JI)V",
        "",
        "k",
        "()Ljava/lang/Object;",
        "Ljava/io/ObjectInputStream;",
        "Lkotlin/internal/ReadObjectParameterType;",
        "input",
        "",
        "i",
        "(Ljava/io/ObjectInputStream;)V",
        "j",
        "()J",
        "Lkotlin/time/Duration;",
        "duration",
        "h",
        "(J)Lkotlin/time/Instant;",
        "f",
        "other",
        "g",
        "(Lkotlin/time/Instant;)J",
        "c",
        "(Lkotlin/time/Instant;)I",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "J",
        "d",
        "b",
        "I",
        "e",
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

.annotation build Lkotlin/SinceKotlin;
    version = "2.1"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Instant.kt\nkotlin/time/InstantKt\n+ 4 Duration.kt\nkotlin/time/Duration\n*L\n1#1,864:1\n1#2:865\n803#3,14:866\n786#3,6:880\n803#3,14:886\n786#3,6:900\n786#3,6:907\n548#4:906\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant\n*L\n150#1:866,14\n153#1:880,6\n161#1:886,14\n164#1:900,6\n188#1:907,6\n184#1:906\n*E\n"
    }
.end annotation

.annotation build Lkotlin/time/ExperimentalTime;
.end annotation


# static fields
.field public static final c:Lkotlin/time/Instant$Companion;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Lkotlin/time/Instant;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Lkotlin/time/Instant;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:J

.field private final b:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Lkotlin/time/Instant$Companion;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lkotlin/time/Instant$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    sput-object v0, Lkotlin/time/Instant;->c:Lkotlin/time/Instant$Companion;

    .line 9
    new-instance v0, Lkotlin/time/Instant;

    .line 11
    const-wide v1, -0x701cefeb9bec00L

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-direct {v0, v1, v2, v3}, Lkotlin/time/Instant;-><init>(JI)V

    .line 20
    sput-object v0, Lkotlin/time/Instant;->d:Lkotlin/time/Instant;

    .line 22
    new-instance v0, Lkotlin/time/Instant;

    .line 24
    const-wide v1, 0x701cd2fa9578ffL

    .line 29
    const v3, 0x3b9ac9ff

    .line 32
    invoke-direct {v0, v1, v2, v3}, Lkotlin/time/Instant;-><init>(JI)V

    .line 35
    sput-object v0, Lkotlin/time/Instant;->e:Lkotlin/time/Instant;

    .line 37
    return-void
.end method

.method public constructor <init>(JI)V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Lkotlin/time/Instant;->a:J

    .line 6
    iput p3, p0, Lkotlin/time/Instant;->b:I

    .line 8
    const-wide v0, -0x701cefeb9bec00L

    .line 13
    cmp-long p3, v0, p1

    .line 15
    if-gtz p3, :cond_0

    .line 17
    const-wide v0, 0x701cd2fa957900L

    .line 22
    cmp-long p1, p1, v0

    .line 24
    if-gez p1, :cond_0

    .line 26
    return-void

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 29
    const-string p2, "Instant exceeds minimum or maximum instant"

    .line 31
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p1
.end method

.method public static final synthetic a()Lkotlin/time/Instant;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/time/Instant;->e:Lkotlin/time/Instant;

    .line 3
    return-object v0
.end method

.method public static final synthetic b()Lkotlin/time/Instant;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/time/Instant;->d:Lkotlin/time/Instant;

    .line 3
    return-object v0
.end method

.method private final i(Ljava/io/ObjectInputStream;)V
    .locals 1

    .prologue
    .line 1
    new-instance p1, Ljava/io/InvalidObjectException;

    .line 3
    const-string v0, "Deserialization is supported via proxy only"

    .line 5
    invoke-direct {p1, v0}, Ljava/io/InvalidObjectException;-><init>(Ljava/lang/String;)V

    .line 8
    throw p1
.end method

.method private final k()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/time/InstantJvmKt;->b(Lkotlin/time/Instant;)Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method


# virtual methods
.method public c(Lkotlin/time/Instant;)I
    .locals 4
    .param p1    # Lkotlin/time/Instant;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-wide v0, p0, Lkotlin/time/Instant;->a:J

    .line 8
    iget-wide v2, p1, Lkotlin/time/Instant;->a:J

    .line 10
    invoke-static {v0, v1, v2, v3}, Lkotlin/jvm/internal/Intrinsics;->u(JJ)I

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_0

    .line 16
    return v0

    .line 17
    :cond_0
    iget v0, p0, Lkotlin/time/Instant;->b:I

    .line 19
    iget p1, p1, Lkotlin/time/Instant;->b:I

    .line 21
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->t(II)I

    .line 24
    move-result p1

    .line 25
    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/time/Instant;

    .line 3
    invoke-virtual {p0, p1}, Lkotlin/time/Instant;->c(Lkotlin/time/Instant;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public final d()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/time/Instant;->a:J

    .line 3
    return-wide v0
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlin/time/Instant;->b:I

    .line 3
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-eq p0, p1, :cond_1

    .line 3
    instance-of v0, p1, Lkotlin/time/Instant;

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-wide v0, p0, Lkotlin/time/Instant;->a:J

    .line 9
    check-cast p1, Lkotlin/time/Instant;

    .line 11
    iget-wide v2, p1, Lkotlin/time/Instant;->a:J

    .line 13
    cmp-long v0, v0, v2

    .line 15
    if-nez v0, :cond_0

    .line 17
    iget v0, p0, Lkotlin/time/Instant;->b:I

    .line 19
    iget p1, p1, Lkotlin/time/Instant;->b:I

    .line 21
    if-ne v0, p1, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p1, 0x0

    .line 25
    return p1

    .line 26
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 27
    return p1
.end method

.method public final f(J)Lkotlin/time/Instant;
    .locals 0
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lkotlin/time/Duration;->g0(J)J

    .line 4
    move-result-wide p1

    .line 5
    invoke-virtual {p0, p1, p2}, Lkotlin/time/Instant;->h(J)Lkotlin/time/Instant;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final g(Lkotlin/time/Instant;)J
    .locals 4
    .param p1    # Lkotlin/time/Instant;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lkotlin/time/Duration;->b:Lkotlin/time/Duration$Companion;

    .line 8
    iget-wide v0, p0, Lkotlin/time/Instant;->a:J

    .line 10
    iget-wide v2, p1, Lkotlin/time/Instant;->a:J

    .line 12
    sub-long/2addr v0, v2

    .line 13
    sget-object v2, Lkotlin/time/DurationUnit;->SECONDS:Lkotlin/time/DurationUnit;

    .line 15
    invoke-static {v0, v1, v2}, Lkotlin/time/DurationKt;->x(JLkotlin/time/DurationUnit;)J

    .line 18
    move-result-wide v0

    .line 19
    iget v2, p0, Lkotlin/time/Instant;->b:I

    .line 21
    iget p1, p1, Lkotlin/time/Instant;->b:I

    .line 23
    sub-int/2addr v2, p1

    .line 24
    sget-object p1, Lkotlin/time/DurationUnit;->NANOSECONDS:Lkotlin/time/DurationUnit;

    .line 26
    invoke-static {v2, p1}, Lkotlin/time/DurationKt;->w(ILkotlin/time/DurationUnit;)J

    .line 29
    move-result-wide v2

    .line 30
    invoke-static {v0, v1, v2, v3}, Lkotlin/time/Duration;->P(JJ)J

    .line 33
    move-result-wide v0

    .line 34
    return-wide v0
.end method

.method public final h(J)Lkotlin/time/Instant;
    .locals 11
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p1, p2}, Lkotlin/time/Duration;->x(J)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {p1, p2}, Lkotlin/time/Duration;->B(J)I

    .line 8
    move-result v2

    .line 9
    const-wide/16 v3, 0x0

    .line 11
    cmp-long v5, v0, v3

    .line 13
    if-nez v5, :cond_0

    .line 15
    if-nez v2, :cond_0

    .line 17
    return-object p0

    .line 18
    :cond_0
    iget-wide v5, p0, Lkotlin/time/Instant;->a:J

    .line 20
    add-long v7, v5, v0

    .line 22
    xor-long v9, v5, v7

    .line 24
    cmp-long v9, v9, v3

    .line 26
    if-gez v9, :cond_2

    .line 28
    xor-long/2addr v0, v5

    .line 29
    cmp-long v0, v0, v3

    .line 31
    if-ltz v0, :cond_2

    .line 33
    invoke-static {p1, p2}, Lkotlin/time/Duration;->N(J)Z

    .line 36
    move-result p1

    .line 37
    if-eqz p1, :cond_1

    .line 39
    sget-object p1, Lkotlin/time/Instant;->e:Lkotlin/time/Instant;

    .line 41
    return-object p1

    .line 42
    :cond_1
    sget-object p1, Lkotlin/time/Instant;->d:Lkotlin/time/Instant;

    .line 44
    return-object p1

    .line 45
    :cond_2
    iget p1, p0, Lkotlin/time/Instant;->b:I

    .line 47
    add-int/2addr p1, v2

    .line 48
    sget-object p2, Lkotlin/time/Instant;->c:Lkotlin/time/Instant$Companion;

    .line 50
    int-to-long v0, p1

    .line 51
    invoke-virtual {p2, v7, v8, v0, v1}, Lkotlin/time/Instant$Companion;->c(JJ)Lkotlin/time/Instant;

    .line 54
    move-result-object p1

    .line 55
    return-object p1
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/time/Instant;->a:J

    .line 3
    invoke-static {v0, v1}, Ljava/lang/Long;->hashCode(J)I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Lkotlin/time/Instant;->b:I

    .line 9
    mul-int/lit8 v1, v1, 0x33

    .line 11
    add-int/2addr v1, v0

    .line 12
    return v1
.end method

.method public final j()J
    .locals 12

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/time/Instant;->a:J

    .line 3
    const-wide/16 v2, 0x0

    .line 5
    cmp-long v4, v0, v2

    .line 7
    const v5, 0xf4240

    .line 10
    const-wide/16 v6, 0x3e8

    .line 12
    const-wide/16 v8, 0x1

    .line 14
    const-wide/high16 v10, -0x8000000000000000L

    .line 16
    if-ltz v4, :cond_4

    .line 18
    cmp-long v4, v0, v8

    .line 20
    const-wide v8, 0x7fffffffffffffffL

    .line 25
    if-nez v4, :cond_0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    cmp-long v4, v0, v2

    .line 30
    if-eqz v4, :cond_2

    .line 32
    mul-long v10, v0, v6

    .line 34
    div-long v6, v10, v6

    .line 36
    cmp-long v0, v6, v0

    .line 38
    if-nez v0, :cond_1

    .line 40
    move-wide v6, v10

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    return-wide v8

    .line 43
    :cond_2
    move-wide v6, v2

    .line 44
    :goto_0
    iget v0, p0, Lkotlin/time/Instant;->b:I

    .line 46
    div-int/2addr v0, v5

    .line 47
    int-to-long v0, v0

    .line 48
    add-long v4, v6, v0

    .line 50
    xor-long v10, v6, v4

    .line 52
    cmp-long v10, v10, v2

    .line 54
    if-gez v10, :cond_3

    .line 56
    xor-long/2addr v0, v6

    .line 57
    cmp-long v0, v0, v2

    .line 59
    if-ltz v0, :cond_3

    .line 61
    return-wide v8

    .line 62
    :cond_3
    return-wide v4

    .line 63
    :cond_4
    add-long/2addr v0, v8

    .line 64
    cmp-long v4, v0, v8

    .line 66
    if-nez v4, :cond_5

    .line 68
    goto :goto_1

    .line 69
    :cond_5
    cmp-long v4, v0, v2

    .line 71
    if-eqz v4, :cond_7

    .line 73
    mul-long v8, v0, v6

    .line 75
    div-long v6, v8, v6

    .line 77
    cmp-long v0, v6, v0

    .line 79
    if-nez v0, :cond_6

    .line 81
    move-wide v6, v8

    .line 82
    goto :goto_1

    .line 83
    :cond_6
    return-wide v10

    .line 84
    :cond_7
    move-wide v6, v2

    .line 85
    :goto_1
    iget v0, p0, Lkotlin/time/Instant;->b:I

    .line 87
    div-int/2addr v0, v5

    .line 88
    add-int/lit16 v0, v0, -0x3e8

    .line 90
    int-to-long v0, v0

    .line 91
    add-long v4, v6, v0

    .line 93
    xor-long v8, v6, v4

    .line 95
    cmp-long v8, v8, v2

    .line 97
    if-gez v8, :cond_8

    .line 99
    xor-long/2addr v0, v6

    .line 100
    cmp-long v0, v0, v2

    .line 102
    if-ltz v0, :cond_8

    .line 104
    return-wide v10

    .line 105
    :cond_8
    return-wide v4
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lkotlin/time/InstantKt;->g(Lkotlin/time/Instant;)Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
