.class public final Lkotlin/time/InstantJvmKt;
.super Ljava/lang/Object;
.source "InstantJvm.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\"\u001a\u0010\u000b\u001a\u00020\u00078\u0002X\u0083\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u0012\u0004\u0008\u0008\u0010\n\u00a8\u0006\u000c"
    }
    d2 = {
        "Lkotlin/time/Instant;",
        "c",
        "()Lkotlin/time/Instant;",
        "instant",
        "",
        "b",
        "(Lkotlin/time/Instant;)Ljava/lang/Object;",
        "Lkotlin/time/Clock;",
        "a",
        "Lkotlin/time/Clock;",
        "()V",
        "systemClock",
        "kotlin-stdlib"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Lkotlin/time/Clock;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/internal/PlatformImplementationsKt;->a:Lkotlin/internal/PlatformImplementations;

    .line 3
    invoke-virtual {v0}, Lkotlin/internal/PlatformImplementations;->e()Lkotlin/time/Clock;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lkotlin/time/InstantJvmKt;->a:Lkotlin/time/Clock;

    .line 9
    return-void
.end method

.method private static synthetic a()V
    .locals 0
    .annotation build Lkotlin/time/ExperimentalTime;
    .end annotation

    .prologue
    .line 1
    return-void
.end method

.method public static final b(Lkotlin/time/Instant;)Ljava/lang/Object;
    .locals 3
    .param p0    # Lkotlin/time/Instant;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/time/ExperimentalTime;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "instant"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Lkotlin/time/InstantSerialized;

    .line 8
    invoke-virtual {p0}, Lkotlin/time/Instant;->d()J

    .line 11
    move-result-wide v1

    .line 12
    invoke-virtual {p0}, Lkotlin/time/Instant;->e()I

    .line 15
    move-result p0

    .line 16
    invoke-direct {v0, v1, v2, p0}, Lkotlin/time/InstantSerialized;-><init>(JI)V

    .line 19
    return-object v0
.end method

.method public static final c()Lkotlin/time/Instant;
    .locals 1
    .annotation build Lkotlin/time/ExperimentalTime;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lkotlin/time/InstantJvmKt;->a:Lkotlin/time/Clock;

    .line 3
    invoke-interface {v0}, Lkotlin/time/Clock;->a()Lkotlin/time/Instant;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
