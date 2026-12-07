.class public abstract Landroidx/compose/runtime/snapshots/e1;
.super Ljava/lang/Object;
.source "Snapshot.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/StateRecord\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2541:1\n1#2:2542\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0012\u0008\'\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006B\t\u0008\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0007B\u0011\u0008\u0017\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u0005\u0010\nJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\u0000H&\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0000H&\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0008H\u0017\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001b\u0010\u0013\u001a\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R&\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u0006R$\u0010\u001d\u001a\u0004\u0018\u00010\u00008\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\r\u0010\u001a\u001a\u0004\u0008\u001b\u0010\u0010\"\u0004\u0008\u001c\u0010\u000e\u00a8\u0006\u001e"
    }
    d2 = {
        "Landroidx/compose/runtime/snapshots/e1;",
        "",
        "",
        "Landroidx/compose/runtime/snapshots/SnapshotId;",
        "snapshotId",
        "<init>",
        "(J)V",
        "()V",
        "",
        "id",
        "(I)V",
        "value",
        "",
        "b",
        "(Landroidx/compose/runtime/snapshots/e1;)V",
        "c",
        "()Landroidx/compose/runtime/snapshots/e1;",
        "e",
        "(I)Landroidx/compose/runtime/snapshots/e1;",
        "f",
        "(J)Landroidx/compose/runtime/snapshots/e1;",
        "a",
        "J",
        "h",
        "()J",
        "j",
        "Landroidx/compose/runtime/snapshots/e1;",
        "g",
        "i",
        "next",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSnapshot.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Snapshot.kt\nandroidx/compose/runtime/snapshots/StateRecord\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2541:1\n1#2:2542\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private a:J

.field private b:Landroidx/compose/runtime/snapshots/e1;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 2

    .prologue
    .line 3
    invoke-static {}, Landroidx/compose/runtime/snapshots/a0;->L()Landroidx/compose/runtime/snapshots/m;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/m;->p()J

    move-result-wide v0

    invoke-direct {p0, v0, v1}, Landroidx/compose/runtime/snapshots/e1;-><init>(J)V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2
    .annotation runtime Lkotlin/Deprecated;
        message = "Use snapshotId: Long constructor instead"
    .end annotation

    .prologue
    int-to-long v0, p1

    .line 4
    invoke-direct {p0, v0, v1}, Landroidx/compose/runtime/snapshots/e1;-><init>(J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Landroidx/compose/runtime/snapshots/e1;->a:J

    return-void
.end method


# virtual methods
.method public abstract b(Landroidx/compose/runtime/snapshots/e1;)V
    .param p1    # Landroidx/compose/runtime/snapshots/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract c()Landroidx/compose/runtime/snapshots/e1;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public e(I)Landroidx/compose/runtime/snapshots/e1;
    .locals 3
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Use snapshotId: Long version instead"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/e1;->c()Landroidx/compose/runtime/snapshots/e1;

    .line 4
    move-result-object v0

    .line 5
    int-to-long v1, p1

    .line 6
    iput-wide v1, v0, Landroidx/compose/runtime/snapshots/e1;->a:J

    .line 8
    return-object v0
.end method

.method public f(J)Landroidx/compose/runtime/snapshots/e1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/snapshots/e1;->c()Landroidx/compose/runtime/snapshots/e1;

    .line 4
    move-result-object v0

    .line 5
    iput-wide p1, v0, Landroidx/compose/runtime/snapshots/e1;->a:J

    .line 7
    return-object v0
.end method

.method public final g()Landroidx/compose/runtime/snapshots/e1;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/snapshots/e1;->b:Landroidx/compose/runtime/snapshots/e1;

    .line 3
    return-object v0
.end method

.method public final h()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/runtime/snapshots/e1;->a:J

    .line 3
    return-wide v0
.end method

.method public final i(Landroidx/compose/runtime/snapshots/e1;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/snapshots/e1;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/snapshots/e1;->b:Landroidx/compose/runtime/snapshots/e1;

    .line 3
    return-void
.end method

.method public final j(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/runtime/snapshots/e1;->a:J

    .line 3
    return-void
.end method
