.class public final Lkotlin/time/Instant$Companion;
.super Ljava/lang/Object;
.source "Instant.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlin/time/Instant;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n+ 2 Instant.kt\nkotlin/time/InstantKt\n*L\n1#1,864:1\n786#2,6:865\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n*L\n312#1:865,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\r\n\u0002\u0008\u000e\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u000c\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0007\u00a2\u0006\u0004\u0008\u0016\u0010\u0015R\u0011\u0010\u0018\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008\u0017\u0010\u0006R\u0011\u0010\u001a\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008\u0019\u0010\u0006R\u001a\u0010\u001b\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001b\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u0006R\u001a\u0010\u001e\u001a\u00020\u00048\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001c\u001a\u0004\u0008\u001f\u0010\u0006\u00a8\u0006 "
    }
    d2 = {
        "Lkotlin/time/Instant$Companion;",
        "",
        "<init>",
        "()V",
        "Lkotlin/time/Instant;",
        "i",
        "()Lkotlin/time/Instant;",
        "",
        "epochMilliseconds",
        "a",
        "(J)Lkotlin/time/Instant;",
        "epochSeconds",
        "nanosecondAdjustment",
        "c",
        "(JJ)Lkotlin/time/Instant;",
        "",
        "b",
        "(JI)Lkotlin/time/Instant;",
        "",
        "input",
        "j",
        "(Ljava/lang/CharSequence;)Lkotlin/time/Instant;",
        "k",
        "f",
        "DISTANT_PAST",
        "e",
        "DISTANT_FUTURE",
        "MIN",
        "Lkotlin/time/Instant;",
        "h",
        "MAX",
        "g",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nInstant.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n+ 2 Instant.kt\nkotlin/time/InstantKt\n*L\n1#1,864:1\n786#2,6:865\n*S KotlinDebug\n*F\n+ 1 Instant.kt\nkotlin/time/Instant$Companion\n*L\n312#1:865,6\n*E\n"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lkotlin/time/Instant$Companion;-><init>()V

    return-void
.end method

.method public static synthetic d(Lkotlin/time/Instant$Companion;JJILjava/lang/Object;)Lkotlin/time/Instant;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p5, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const-wide/16 p3, 0x0

    .line 7
    :cond_0
    invoke-virtual {p0, p1, p2, p3, p4}, Lkotlin/time/Instant$Companion;->c(JJ)Lkotlin/time/Instant;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method


# virtual methods
.method public final a(J)Lkotlin/time/Instant;
    .locals 8
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x3e8

    .line 3
    div-long v2, p1, v0

    .line 5
    xor-long v4, p1, v0

    .line 7
    const-wide/16 v6, 0x0

    .line 9
    cmp-long v4, v4, v6

    .line 11
    if-gez v4, :cond_0

    .line 13
    mul-long v4, v2, v0

    .line 15
    cmp-long v4, v4, p1

    .line 17
    if-eqz v4, :cond_0

    .line 19
    const-wide/16 v4, -0x1

    .line 21
    add-long/2addr v2, v4

    .line 22
    :cond_0
    rem-long/2addr p1, v0

    .line 23
    xor-long v4, p1, v0

    .line 25
    neg-long v6, p1

    .line 26
    or-long/2addr v6, p1

    .line 27
    and-long/2addr v4, v6

    .line 28
    const/16 v6, 0x3f

    .line 30
    shr-long/2addr v4, v6

    .line 31
    and-long/2addr v0, v4

    .line 32
    add-long/2addr p1, v0

    .line 33
    const v0, 0xf4240

    .line 36
    int-to-long v0, v0

    .line 37
    mul-long/2addr p1, v0

    .line 38
    long-to-int p1, p1

    .line 39
    const-wide v0, -0x701cefeb9bec00L

    .line 44
    cmp-long p2, v2, v0

    .line 46
    if-gez p2, :cond_1

    .line 48
    invoke-static {}, Lkotlin/time/Instant;->b()Lkotlin/time/Instant;

    .line 51
    move-result-object p1

    .line 52
    return-object p1

    .line 53
    :cond_1
    const-wide v0, 0x701cd2fa9578ffL

    .line 58
    cmp-long p2, v2, v0

    .line 60
    if-lez p2, :cond_2

    .line 62
    invoke-static {}, Lkotlin/time/Instant;->a()Lkotlin/time/Instant;

    .line 65
    move-result-object p1

    .line 66
    return-object p1

    .line 67
    :cond_2
    int-to-long p1, p1

    .line 68
    invoke-virtual {p0, v2, v3, p1, p2}, Lkotlin/time/Instant$Companion;->c(JJ)Lkotlin/time/Instant;

    .line 71
    move-result-object p1

    .line 72
    return-object p1
.end method

.method public final b(JI)Lkotlin/time/Instant;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    int-to-long v0, p3

    .line 2
    invoke-virtual {p0, p1, p2, v0, v1}, Lkotlin/time/Instant$Companion;->c(JJ)Lkotlin/time/Instant;

    .line 5
    move-result-object p1

    .line 6
    return-object p1
.end method

.method public final c(JJ)Lkotlin/time/Instant;
    .locals 10
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-wide/32 v0, 0x3b9aca00

    .line 4
    div-long v2, p3, v0

    .line 6
    xor-long v4, p3, v0

    .line 8
    const-wide/16 v6, 0x0

    .line 10
    cmp-long v4, v4, v6

    .line 12
    if-gez v4, :cond_0

    .line 14
    mul-long v4, v2, v0

    .line 16
    cmp-long v4, v4, p3

    .line 18
    if-eqz v4, :cond_0

    .line 20
    const-wide/16 v4, -0x1

    .line 22
    add-long/2addr v2, v4

    .line 23
    :cond_0
    add-long v4, p1, v2

    .line 25
    xor-long v8, p1, v4

    .line 27
    cmp-long v8, v8, v6

    .line 29
    if-gez v8, :cond_2

    .line 31
    xor-long/2addr v2, p1

    .line 32
    cmp-long v2, v2, v6

    .line 34
    if-ltz v2, :cond_2

    .line 36
    cmp-long p1, p1, v6

    .line 38
    if-lez p1, :cond_1

    .line 40
    sget-object p1, Lkotlin/time/Instant;->c:Lkotlin/time/Instant$Companion;

    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 45
    invoke-static {}, Lkotlin/time/Instant;->a()Lkotlin/time/Instant;

    .line 48
    move-result-object p1

    .line 49
    return-object p1

    .line 50
    :cond_1
    sget-object p1, Lkotlin/time/Instant;->c:Lkotlin/time/Instant$Companion;

    .line 52
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 55
    invoke-static {}, Lkotlin/time/Instant;->b()Lkotlin/time/Instant;

    .line 58
    move-result-object p1

    .line 59
    return-object p1

    .line 60
    :cond_2
    const-wide p1, -0x701cefeb9bec00L

    .line 65
    cmp-long p1, v4, p1

    .line 67
    if-gez p1, :cond_3

    .line 69
    invoke-static {}, Lkotlin/time/Instant;->b()Lkotlin/time/Instant;

    .line 72
    move-result-object p1

    .line 73
    return-object p1

    .line 74
    :cond_3
    const-wide p1, 0x701cd2fa9578ffL

    .line 79
    cmp-long p1, v4, p1

    .line 81
    if-lez p1, :cond_4

    .line 83
    invoke-static {}, Lkotlin/time/Instant;->a()Lkotlin/time/Instant;

    .line 86
    move-result-object p1

    .line 87
    return-object p1

    .line 88
    :cond_4
    rem-long/2addr p3, v0

    .line 89
    xor-long p1, p3, v0

    .line 91
    neg-long v2, p3

    .line 92
    or-long/2addr v2, p3

    .line 93
    and-long/2addr p1, v2

    .line 94
    const/16 v2, 0x3f

    .line 96
    shr-long/2addr p1, v2

    .line 97
    and-long/2addr p1, v0

    .line 98
    add-long/2addr p3, p1

    .line 99
    long-to-int p1, p3

    .line 100
    new-instance p2, Lkotlin/time/Instant;

    .line 102
    invoke-direct {p2, v4, v5, p1}, Lkotlin/time/Instant;-><init>(JI)V

    .line 105
    return-object p2
.end method

.method public final e()Lkotlin/time/Instant;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    int-to-long v0, v0

    .line 3
    const-wide v2, 0x2d044a2eb00L

    .line 8
    invoke-virtual {p0, v2, v3, v0, v1}, Lkotlin/time/Instant$Companion;->c(JJ)Lkotlin/time/Instant;

    .line 11
    move-result-object v0

    .line 12
    return-object v0
.end method

.method public final f()Lkotlin/time/Instant;
    .locals 4
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const v0, 0x3b9ac9ff

    .line 4
    int-to-long v0, v0

    .line 5
    const-wide v2, -0x2ed378be301L

    .line 10
    invoke-virtual {p0, v2, v3, v0, v1}, Lkotlin/time/Instant$Companion;->c(JJ)Lkotlin/time/Instant;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final g()Lkotlin/time/Instant;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/time/Instant;->a()Lkotlin/time/Instant;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final h()Lkotlin/time/Instant;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lkotlin/time/Instant;->b()Lkotlin/time/Instant;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final i()Lkotlin/time/Instant;
    .locals 3
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "Use Clock.System.now() instead"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "Clock.System.now()"
            imports = {
                "kotlin.time.Clock"
            }
        .end subannotation
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/NotImplementedError;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, v1}, Lkotlin/NotImplementedError;-><init>(Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    throw v0
.end method

.method public final j(Ljava/lang/CharSequence;)Lkotlin/time/Instant;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, Lkotlin/time/InstantKt;->h(Ljava/lang/CharSequence;)Lkotlin/time/InstantParseResult;

    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Lkotlin/time/InstantParseResult;->b()Lkotlin/time/Instant;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public final k(Ljava/lang/CharSequence;)Lkotlin/time/Instant;
    .locals 1
    .param p1    # Ljava/lang/CharSequence;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/SinceKotlin;
        version = "2.2"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "input"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, Lkotlin/time/InstantKt;->h(Ljava/lang/CharSequence;)Lkotlin/time/InstantParseResult;

    .line 9
    move-result-object p1

    .line 10
    invoke-interface {p1}, Lkotlin/time/InstantParseResult;->a()Lkotlin/time/Instant;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method
