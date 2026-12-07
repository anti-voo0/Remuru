.class public final Lkotlin/time/InstantParseResult$Success;
.super Ljava/lang/Object;
.source "Instant.kt"

# interfaces
.implements Lkotlin/time/InstantParseResult;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlin/time/InstantParseResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Success"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lkotlin/time/InstantParseResult$Success;",
        "Lkotlin/time/InstantParseResult;",
        "",
        "epochSeconds",
        "",
        "nanosecondsOfSecond",
        "<init>",
        "(JI)V",
        "Lkotlin/time/Instant;",
        "b",
        "()Lkotlin/time/Instant;",
        "a",
        "J",
        "c",
        "()J",
        "I",
        "d",
        "()I",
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


# instance fields
.field private final a:J

.field private final b:I


# direct methods
.method public constructor <init>(JI)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Lkotlin/time/InstantParseResult$Success;->a:J

    .line 6
    iput p3, p0, Lkotlin/time/InstantParseResult$Success;->b:I

    .line 8
    return-void
.end method


# virtual methods
.method public a()Lkotlin/time/Instant;
    .locals 5
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/time/InstantParseResult$Success;->a:J

    .line 3
    sget-object v2, Lkotlin/time/Instant;->c:Lkotlin/time/Instant$Companion;

    .line 5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Lkotlin/time/Instant;->b()Lkotlin/time/Instant;

    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {v3}, Lkotlin/time/Instant;->d()J

    .line 15
    move-result-wide v3

    .line 16
    cmp-long v0, v0, v3

    .line 18
    if-ltz v0, :cond_1

    .line 20
    iget-wide v0, p0, Lkotlin/time/InstantParseResult$Success;->a:J

    .line 22
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Lkotlin/time/Instant;->a()Lkotlin/time/Instant;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Lkotlin/time/Instant;->d()J

    .line 32
    move-result-wide v3

    .line 33
    cmp-long v0, v0, v3

    .line 35
    if-lez v0, :cond_0

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    iget-wide v0, p0, Lkotlin/time/InstantParseResult$Success;->a:J

    .line 40
    iget v3, p0, Lkotlin/time/InstantParseResult$Success;->b:I

    .line 42
    int-to-long v3, v3

    .line 43
    invoke-virtual {v2, v0, v1, v3, v4}, Lkotlin/time/Instant$Companion;->c(JJ)Lkotlin/time/Instant;

    .line 46
    move-result-object v0

    .line 47
    return-object v0

    .line 48
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 49
    return-object v0
.end method

.method public b()Lkotlin/time/Instant;
    .locals 5
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/time/InstantParseResult$Success;->a:J

    .line 3
    sget-object v2, Lkotlin/time/Instant;->c:Lkotlin/time/Instant$Companion;

    .line 5
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Lkotlin/time/Instant;->b()Lkotlin/time/Instant;

    .line 11
    move-result-object v3

    .line 12
    invoke-virtual {v3}, Lkotlin/time/Instant;->d()J

    .line 15
    move-result-wide v3

    .line 16
    cmp-long v0, v0, v3

    .line 18
    if-ltz v0, :cond_0

    .line 20
    iget-wide v0, p0, Lkotlin/time/InstantParseResult$Success;->a:J

    .line 22
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    invoke-static {}, Lkotlin/time/Instant;->a()Lkotlin/time/Instant;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3}, Lkotlin/time/Instant;->d()J

    .line 32
    move-result-wide v3

    .line 33
    cmp-long v0, v0, v3

    .line 35
    if-gtz v0, :cond_0

    .line 37
    iget-wide v0, p0, Lkotlin/time/InstantParseResult$Success;->a:J

    .line 39
    iget v3, p0, Lkotlin/time/InstantParseResult$Success;->b:I

    .line 41
    int-to-long v3, v3

    .line 42
    invoke-virtual {v2, v0, v1, v3, v4}, Lkotlin/time/Instant$Companion;->c(JJ)Lkotlin/time/Instant;

    .line 45
    move-result-object v0

    .line 46
    return-object v0

    .line 47
    :cond_0
    new-instance v0, Lkotlin/time/c;

    .line 49
    new-instance v1, Ljava/lang/StringBuilder;

    .line 51
    const-string v2, "The parsed date is outside the range representable by Instant (Unix epoch second "

    .line 53
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 56
    iget-wide v2, p0, Lkotlin/time/InstantParseResult$Success;->a:J

    .line 58
    const/16 v4, 0x29

    .line 60
    invoke-static {v1, v2, v3, v4}, Landroidx/activity/l;->a(Ljava/lang/StringBuilder;JC)Ljava/lang/String;

    .line 63
    move-result-object v1

    .line 64
    invoke-direct {v0, v1}, Lkotlin/time/c;-><init>(Ljava/lang/String;)V

    .line 67
    throw v0
.end method

.method public final c()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lkotlin/time/InstantParseResult$Success;->a:J

    .line 3
    return-wide v0
.end method

.method public final d()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lkotlin/time/InstantParseResult$Success;->b:I

    .line 3
    return v0
.end method
