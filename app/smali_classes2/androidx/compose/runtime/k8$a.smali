.class final Landroidx/compose/runtime/k8$a;
.super Landroidx/compose/runtime/snapshots/e1;
.source "SnapshotFloatState.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/runtime/k8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\r\u0008\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\u000c\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u00012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u0015\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/compose/runtime/k8$a;",
        "Landroidx/compose/runtime/snapshots/e1;",
        "",
        "Landroidx/compose/runtime/snapshots/SnapshotId;",
        "snapshotId",
        "",
        "value",
        "<init>",
        "(JF)V",
        "",
        "b",
        "(Landroidx/compose/runtime/snapshots/e1;)V",
        "c",
        "()Landroidx/compose/runtime/snapshots/e1;",
        "f",
        "(J)Landroidx/compose/runtime/snapshots/e1;",
        "d",
        "F",
        "k",
        "()F",
        "l",
        "(F)V",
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
.field private d:F


# direct methods
.method public constructor <init>(JF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/runtime/snapshots/e1;-><init>(J)V

    .line 4
    iput p3, p0, Landroidx/compose/runtime/k8$a;->d:F

    .line 6
    return-void
.end method


# virtual methods
.method public b(Landroidx/compose/runtime/snapshots/e1;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/snapshots/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    check-cast p1, Landroidx/compose/runtime/k8$a;

    .line 8
    iget p1, p1, Landroidx/compose/runtime/k8$a;->d:F

    .line 10
    iput p1, p0, Landroidx/compose/runtime/k8$a;->d:F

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
    invoke-virtual {p0, v0, v1}, Landroidx/compose/runtime/k8$a;->f(J)Landroidx/compose/runtime/snapshots/e1;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public f(J)Landroidx/compose/runtime/snapshots/e1;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/k8$a;

    .line 3
    iget v1, p0, Landroidx/compose/runtime/k8$a;->d:F

    .line 5
    invoke-direct {v0, p1, p2, v1}, Landroidx/compose/runtime/k8$a;-><init>(JF)V

    .line 8
    return-object v0
.end method

.method public final k()F
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/runtime/k8$a;->d:F

    .line 3
    return v0
.end method

.method public final l(F)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/runtime/k8$a;->d:F

    .line 3
    return-void
.end method
