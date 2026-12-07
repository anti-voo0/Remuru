.class public final Lkotlin/time/jdk8/InstantConversionsJDK8Kt;
.super Ljava/lang/Object;
.source "InstantConversions.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0000*\u00020\u0001H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Lkotlin/time/Instant;",
        "Ljava/time/Instant;",
        "a",
        "(Lkotlin/time/Instant;)Ljava/time/Instant;",
        "b",
        "(Ljava/time/Instant;)Lkotlin/time/Instant;",
        "kotlin-stdlib-jdk8"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/JvmName;
    name = "InstantConversionsJDK8Kt"
.end annotation


# direct methods
.method public static final a(Lkotlin/time/Instant;)Ljava/time/Instant;
    .locals 4
    .param p0    # Lkotlin/time/Instant;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/SinceKotlin;
        version = "2.1"
    .end annotation

    .annotation build Lkotlin/time/ExperimentalTime;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lkotlin/time/Instant;->d()J

    .line 9
    move-result-wide v0

    .line 10
    invoke-virtual {p0}, Lkotlin/time/Instant;->e()I

    .line 13
    move-result p0

    .line 14
    int-to-long v2, p0

    .line 15
    invoke-static {v0, v1, v2, v3}, Ljava/time/Instant;->ofEpochSecond(JJ)Ljava/time/Instant;

    .line 18
    move-result-object p0

    .line 19
    const-string v0, "ofEpochSecond(...)"

    .line 21
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    return-object p0
.end method

.method public static final b(Ljava/time/Instant;)Lkotlin/time/Instant;
    .locals 5
    .param p0    # Ljava/time/Instant;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/SinceKotlin;
        version = "2.1"
    .end annotation

    .annotation build Lkotlin/time/ExperimentalTime;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lkotlin/time/Instant;->c:Lkotlin/time/Instant$Companion;

    .line 8
    invoke-virtual {p0}, Ljava/time/Instant;->getEpochSecond()J

    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {p0}, Ljava/time/Instant;->getNano()I

    .line 15
    move-result p0

    .line 16
    int-to-long v3, p0

    .line 17
    invoke-virtual {v0, v1, v2, v3, v4}, Lkotlin/time/Instant$Companion;->c(JJ)Lkotlin/time/Instant;

    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method
