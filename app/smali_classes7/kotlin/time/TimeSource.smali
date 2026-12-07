.class public interface abstract Lkotlin/time/TimeSource;
.super Ljava/lang/Object;
.source "TimeSource.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlin/time/TimeSource$Companion;,
        Lkotlin/time/TimeSource$Monotonic;,
        Lkotlin/time/TimeSource$WithComparableMarks;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008g\u0018\u0000 \u00032\u00020\u0001:\u0003\u0005\u0006\u0007J\u000f\u0010\u0003\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0008"
    }
    d2 = {
        "Lkotlin/time/TimeSource;",
        "",
        "Lkotlin/time/TimeMark;",
        "a",
        "()Lkotlin/time/TimeMark;",
        "WithComparableMarks",
        "Monotonic",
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
    version = "1.9"
.end annotation

.annotation build Lkotlin/WasExperimental;
    markerClass = {
        Lkotlin/time/ExperimentalTime;
    }
.end annotation


# static fields
.field public static final a:Lkotlin/time/TimeSource$Companion;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/time/TimeSource$Companion;->a:Lkotlin/time/TimeSource$Companion;

    .line 3
    sput-object v0, Lkotlin/time/TimeSource;->a:Lkotlin/time/TimeSource$Companion;

    .line 5
    return-void
.end method


# virtual methods
.method public abstract a()Lkotlin/time/TimeMark;
    .annotation build Lqd/l;
    .end annotation
.end method
