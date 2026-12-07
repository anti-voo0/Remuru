.class public final Landroidx/compose/runtime/snapshots/t;
.super Ljava/lang/Object;
.source "SnapshotId.jvmAndAndroid.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSnapshotId.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotIdArrayBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LongList.kt\nandroidx/collection/LongListKt\n+ 4 LongList.kt\nandroidx/collection/MutableLongList\n+ 5 LongList.kt\nandroidx/collection/LongList\n*L\n1#1,149:1\n1#2:150\n1#2:152\n939#3:151\n908#3:155\n673#4,2:153\n65#5:156\n251#5,6:157\n*S KotlinDebug\n*F\n+ 1 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotIdArrayBuilder\n*L\n129#1:152\n129#1:151\n129#1:155\n129#1:153,2\n136#1:156\n139#1:157,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0016\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0019\u0010\u000b\u001a\u00020\n2\n\u0010\t\u001a\u00060\u0007j\u0002`\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\r\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0010\u00a8\u0006\u0012"
    }
    d2 = {
        "Landroidx/compose/runtime/snapshots/t;",
        "",
        "",
        "Landroidx/compose/runtime/snapshots/SnapshotIdArray;",
        "array",
        "<init>",
        "([J)V",
        "",
        "Landroidx/compose/runtime/snapshots/SnapshotId;",
        "id",
        "",
        "a",
        "(J)V",
        "b",
        "()[J",
        "Landroidx/collection/f2;",
        "Landroidx/collection/f2;",
        "list",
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
        "SMAP\nSnapshotId.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotIdArrayBuilder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 LongList.kt\nandroidx/collection/LongListKt\n+ 4 LongList.kt\nandroidx/collection/MutableLongList\n+ 5 LongList.kt\nandroidx/collection/LongList\n*L\n1#1,149:1\n1#2:150\n1#2:152\n939#3:151\n908#3:155\n673#4,2:153\n65#5:156\n251#5,6:157\n*S KotlinDebug\n*F\n+ 1 SnapshotId.jvmAndAndroid.kt\nandroidx/compose/runtime/snapshots/SnapshotIdArrayBuilder\n*L\n129#1:152\n129#1:151\n129#1:155\n129#1:153,2\n136#1:156\n139#1:157,6\n*E\n"
    }
.end annotation


# static fields
.field public static final b:I = 0x8


# instance fields
.field private final a:Landroidx/collection/f2;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>([J)V
    .locals 3
    .param p1    # [J
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    if-eqz p1, :cond_0

    .line 7
    array-length v1, p1

    .line 8
    invoke-static {p1, v1}, Ljava/util/Arrays;->copyOf([JI)[J

    .line 11
    move-result-object p1

    .line 12
    new-instance v1, Landroidx/collection/f2;

    .line 14
    array-length v2, p1

    .line 15
    invoke-direct {v1, v2, v0}, Landroidx/collection/z0;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 18
    iget v0, v1, Landroidx/collection/z0;->b:I

    .line 20
    invoke-virtual {v1, v0, p1}, Landroidx/collection/f2;->d0(I[J)Z

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    new-instance v1, Landroidx/collection/f2;

    .line 26
    const/4 p1, 0x0

    .line 27
    const/4 v2, 0x1

    .line 28
    invoke-direct {v1, p1, v2, v0}, Landroidx/collection/f2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 31
    :goto_0
    iput-object v1, p0, Landroidx/compose/runtime/snapshots/t;->a:Landroidx/collection/f2;

    .line 33
    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/snapshots/t;->a:Landroidx/collection/f2;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/collection/f2;->b0(J)Z

    .line 6
    return-void
.end method

.method public final b()[J
    .locals 6
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/snapshots/t;->a:Landroidx/collection/f2;

    .line 3
    iget v1, v0, Landroidx/collection/z0;->b:I

    .line 5
    if-nez v1, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    return-object v0

    .line 9
    :cond_0
    new-array v2, v1, [J

    .line 11
    iget-object v0, v0, Landroidx/collection/z0;->a:[J

    .line 13
    const/4 v3, 0x0

    .line 14
    :goto_0
    if-ge v3, v1, :cond_1

    .line 16
    aget-wide v4, v0, v3

    .line 18
    aput-wide v4, v2, v3

    .line 20
    add-int/lit8 v3, v3, 0x1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    return-object v2
.end method
