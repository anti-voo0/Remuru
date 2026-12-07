.class final Landroidx/compose/runtime/o8$a;
.super Landroidx/compose/runtime/snapshots/e1;
.source "SnapshotLongState.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/o8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\r\u0008\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u001b\u0010\r\u001a\u00020\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\"\u0010\u0005\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/compose/runtime/o8$a;",
        "Landroidx/compose/runtime/snapshots/e1;",
        "",
        "Landroidx/compose/runtime/snapshots/SnapshotId;",
        "snapshotId",
        "value",
        "<init>",
        "(JJ)V",
        "",
        "b",
        "(Landroidx/compose/runtime/snapshots/e1;)V",
        "c",
        "()Landroidx/compose/runtime/snapshots/e1;",
        "f",
        "(J)Landroidx/compose/runtime/snapshots/e1;",
        "d",
        "J",
        "k",
        "()J",
        "l",
        "(J)V",
        "runtime"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private d:J


# direct methods
.method public constructor <init>(JJ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/snapshots/e1;-><init>(J)V

    .line 4
    iput-wide p3, p0, Landroidx/compose/runtime/o8$a;->d:J

    .line 6
    return-void
.end method


# virtual methods
.method public b(Landroidx/compose/runtime/snapshots/e1;)V
    .locals 2
    .param p1    # Landroidx/compose/runtime/snapshots/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableLongStateImpl.LongStateStateRecord"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Landroidx/compose/runtime/o8$a;

    .line 8
    iget-wide v0, p1, Landroidx/compose/runtime/o8$a;->d:J

    .line 10
    iput-wide v0, p0, Landroidx/compose/runtime/o8$a;->d:J

    .line 12
    return-void
.end method

.method public c()Landroidx/compose/runtime/snapshots/e1;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m;->p()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p0, v0, v1}, Landroidx/compose/runtime/o8$a;->f(J)Landroidx/compose/runtime/snapshots/e1;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public f(J)Landroidx/compose/runtime/snapshots/e1;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/o8$a;

    .line 3
    iget-wide v1, p0, Landroidx/compose/runtime/o8$a;->d:J

    .line 5
    invoke-direct {v0, p1, p2, v1, v2}, Landroidx/compose/runtime/o8$a;-><init>(JJ)V

    .line 8
    return-object v0
.end method

.method public final k()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/runtime/o8$a;->d:J

    .line 3
    return-wide v0
.end method

.method public final l(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/runtime/o8$a;->d:J

    .line 3
    return-void
.end method
