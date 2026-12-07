.class final Landroidx/compose/runtime/i8$a;
.super Landroidx/compose/runtime/snapshots/e1;
.source "SnapshotDoubleState.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/i8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\r\u0008\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/runtime/i8$a;",
        "Landroidx/compose/runtime/snapshots/e1;",
        "",
        "Landroidx/compose/runtime/snapshots/SnapshotId;",
        "snapshotId",
        "",
        "value",
        "<init>",
        "(JD)V",
        "",
        "b",
        "(Landroidx/compose/runtime/snapshots/e1;)V",
        "c",
        "()Landroidx/compose/runtime/snapshots/e1;",
        "f",
        "(J)Landroidx/compose/runtime/snapshots/e1;",
        "d",
        "D",
        "k",
        "()D",
        "l",
        "(D)V",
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
.field private d:D


# direct methods
.method public constructor <init>(JD)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/snapshots/e1;-><init>(J)V

    .line 4
    iput-wide p3, p0, Landroidx/compose/runtime/i8$a;->d:D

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
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableDoubleStateImpl.DoubleStateStateRecord"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Landroidx/compose/runtime/i8$a;

    .line 8
    iget-wide v0, p1, Landroidx/compose/runtime/i8$a;->d:D

    .line 10
    iput-wide v0, p0, Landroidx/compose/runtime/i8$a;->d:D

    .line 12
    return-void
.end method

.method public c()Landroidx/compose/runtime/snapshots/e1;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/e1;->h()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, v0, v1}, Landroidx/compose/runtime/i8$a;->f(J)Landroidx/compose/runtime/snapshots/e1;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public f(J)Landroidx/compose/runtime/snapshots/e1;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/i8$a;

    .line 3
    iget-wide v1, p0, Landroidx/compose/runtime/i8$a;->d:D

    .line 5
    invoke-direct {v0, p1, p2, v1, v2}, Landroidx/compose/runtime/i8$a;-><init>(JD)V

    .line 8
    return-object v0
.end method

.method public final k()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/runtime/i8$a;->d:D

    .line 3
    return-wide v0
.end method

.method public final l(D)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/runtime/i8$a;->d:D

    .line 3
    return-void
.end method
