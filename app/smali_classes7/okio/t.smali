.class public abstract Lokio/t;
.super Ljava/lang/Object;
.source "FileHandle.kt"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokio/t$a;,
        Lokio/t$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n+ 2 -JvmPlatform.kt\nokio/_JvmPlatformKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 5 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 6 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,444:1\n33#2:445\n33#2:447\n33#2:448\n33#2:449\n33#2:450\n33#2:451\n33#2:452\n33#2:453\n33#2:457\n33#2:459\n1#3:446\n62#4:454\n62#4:455\n62#4:456\n51#5:458\n86#6:460\n86#6:461\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n*L\n69#1:445\n81#1:447\n92#1:448\n105#1:449\n119#1:450\n129#1:451\n139#1:452\n151#1:453\n221#1:457\n287#1:459\n169#1:454\n195#1:455\n202#1:456\n248#1:458\n345#1:460\n374#1:461\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008&\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002:>B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\'\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J-\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J%\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0018\u0010\rJ\r\u0010\u0019\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ-\u0010\u001d\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u001f\u0010\u0011J\r\u0010 \u001a\u00020\u000f\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010#\u001a\u00020\"2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008#\u0010$J\u0015\u0010%\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\"\u00a2\u0006\u0004\u0008%\u0010&J\u001d\u0010(\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\"2\u0006\u0010\'\u001a\u00020\u0007\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010+\u001a\u00020*2\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008+\u0010,J\r\u0010-\u001a\u00020*\u00a2\u0006\u0004\u0008-\u0010.J\u0015\u0010/\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020*\u00a2\u0006\u0004\u0008/\u00100J\u001d\u00101\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020*2\u0006\u0010\'\u001a\u00020\u0007\u00a2\u0006\u0004\u00081\u00102J\r\u00103\u001a\u00020\u000f\u00a2\u0006\u0004\u00083\u0010!J/\u00104\u001a\u00020\u00142\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H$\u00a2\u0006\u0004\u00084\u0010\u0017J/\u00105\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\u0014H$\u00a2\u0006\u0004\u00085\u0010\u001eJ\u000f\u00106\u001a\u00020\u000fH$\u00a2\u0006\u0004\u00086\u0010!J\u0017\u00107\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u0007H$\u00a2\u0006\u0004\u00087\u0010\u001cJ\u000f\u00108\u001a\u00020\u0007H$\u00a2\u0006\u0004\u00088\u0010\u001aJ\u000f\u00109\u001a\u00020\u000fH$\u00a2\u0006\u0004\u00089\u0010!R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008:\u0010;\u001a\u0004\u0008<\u0010=R\u0016\u0010?\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010;R\u0016\u0010B\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u001b\u0010I\u001a\u00060Cj\u0002`D8\u0006\u00a2\u0006\u000c\n\u0004\u0008E\u0010F\u001a\u0004\u0008G\u0010H\u00a8\u0006J"
    }
    d2 = {
        "Lokio/t;",
        "Ljava/io/Closeable;",
        "Lokio/Closeable;",
        "",
        "readWrite",
        "<init>",
        "(Z)V",
        "",
        "fileOffset",
        "Lokio/l;",
        "sink",
        "byteCount",
        "z",
        "(JLokio/l;J)J",
        "source",
        "",
        "R",
        "(JLokio/l;J)V",
        "",
        "array",
        "",
        "arrayOffset",
        "x",
        "(J[BII)I",
        "y",
        "size",
        "()J",
        "D",
        "(J)V",
        "Q",
        "(J[BII)V",
        "P",
        "flush",
        "()V",
        "Lokio/c1;",
        "L",
        "(J)Lokio/c1;",
        "k",
        "(Lokio/c1;)J",
        "position",
        "C",
        "(Lokio/c1;J)V",
        "Lokio/a1;",
        "H",
        "(J)Lokio/a1;",
        "f",
        "()Lokio/a1;",
        "i",
        "(Lokio/a1;)J",
        "A",
        "(Lokio/a1;J)V",
        "close",
        "r",
        "v",
        "p",
        "t",
        "u",
        "o",
        "a",
        "Z",
        "h",
        "()Z",
        "b",
        "closed",
        "c",
        "I",
        "openStreamCount",
        "Ljava/util/concurrent/locks/ReentrantLock;",
        "Lokio/Lock;",
        "d",
        "Ljava/util/concurrent/locks/ReentrantLock;",
        "g",
        "()Ljava/util/concurrent/locks/ReentrantLock;",
        "lock",
        "okio"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nFileHandle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n+ 2 -JvmPlatform.kt\nokio/_JvmPlatformKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 5 RealBufferedSink.kt\nokio/RealBufferedSink\n+ 6 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,444:1\n33#2:445\n33#2:447\n33#2:448\n33#2:449\n33#2:450\n33#2:451\n33#2:452\n33#2:453\n33#2:457\n33#2:459\n1#3:446\n62#4:454\n62#4:455\n62#4:456\n51#5:458\n86#6:460\n86#6:461\n*S KotlinDebug\n*F\n+ 1 FileHandle.kt\nokio/FileHandle\n*L\n69#1:445\n81#1:447\n92#1:448\n105#1:449\n119#1:450\n129#1:451\n139#1:452\n151#1:453\n221#1:457\n287#1:459\n169#1:454\n195#1:455\n202#1:456\n248#1:458\n345#1:460\n374#1:461\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Z

.field private b:Z

.field private c:I

.field private final d:Ljava/util/concurrent/locks/ReentrantLock;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-boolean p1, p0, Lokio/t;->a:Z

    .line 6
    new-instance p1, Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 11
    iput-object p1, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 13
    return-void
.end method

.method public static synthetic K(Lokio/t;JILjava/lang/Object;)Lokio/a1;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const-wide/16 p1, 0x0

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/t;->H(J)Lokio/a1;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: sink"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method

.method public static synthetic N(Lokio/t;JILjava/lang/Object;)Lokio/c1;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const-wide/16 p1, 0x0

    .line 9
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/t;->L(J)Lokio/c1;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: source"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method

.method private final R(JLokio/l;J)V
    .locals 7

    .prologue
    .line 1
    invoke-virtual {p3}, Lokio/l;->size()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    move-wide v4, p4

    .line 8
    invoke-static/range {v0 .. v5}, Lokio/i;->e(JJJ)V

    .line 11
    add-long p4, p1, v4

    .line 13
    move-wide v1, p1

    .line 14
    :cond_0
    :goto_0
    cmp-long p1, v1, p4

    .line 16
    if-gez p1, :cond_1

    .line 18
    iget-object p1, p3, Lokio/l;->a:Lokio/x0;

    .line 20
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 23
    sub-long v3, p4, v1

    .line 25
    iget p2, p1, Lokio/x0;->c:I

    .line 27
    iget v0, p1, Lokio/x0;->b:I

    .line 29
    sub-int/2addr p2, v0

    .line 30
    int-to-long v5, p2

    .line 31
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    .line 34
    move-result-wide v3

    .line 35
    long-to-int v5, v3

    .line 36
    iget-object v3, p1, Lokio/x0;->a:[B

    .line 38
    iget v4, p1, Lokio/x0;->b:I

    .line 40
    move-object v0, p0

    .line 41
    invoke-virtual/range {v0 .. v5}, Lokio/t;->v(J[BII)V

    .line 44
    iget p2, p1, Lokio/x0;->b:I

    .line 46
    add-int/2addr p2, v5

    .line 47
    iput p2, p1, Lokio/x0;->b:I

    .line 49
    int-to-long v3, v5

    .line 50
    add-long/2addr v1, v3

    .line 51
    invoke-virtual {p3}, Lokio/l;->size()J

    .line 54
    move-result-wide v5

    .line 55
    sub-long/2addr v5, v3

    .line 56
    invoke-virtual {p3, v5, v6}, Lokio/l;->a0(J)V

    .line 59
    iget p2, p1, Lokio/x0;->b:I

    .line 61
    iget v0, p1, Lokio/x0;->c:I

    .line 63
    if-ne p2, v0, :cond_0

    .line 65
    invoke-virtual {p1}, Lokio/x0;->b()Lokio/x0;

    .line 68
    move-result-object p2

    .line 69
    iput-object p2, p3, Lokio/l;->a:Lokio/x0;

    .line 71
    invoke-static {p1}, Lokio/y0;->d(Lokio/x0;)V

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    return-void
.end method

.method public static final synthetic a(Lokio/t;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lokio/t;->b:Z

    .line 3
    return p0
.end method

.method public static final synthetic b(Lokio/t;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lokio/t;->c:I

    .line 3
    return p0
.end method

.method public static final synthetic c(Lokio/t;JLokio/l;J)J
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Lokio/t;->z(JLokio/l;J)J

    .line 4
    move-result-wide p0

    .line 5
    return-wide p0
.end method

.method public static final synthetic d(Lokio/t;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lokio/t;->c:I

    .line 3
    return-void
.end method

.method public static final synthetic e(Lokio/t;JLokio/l;J)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Lokio/t;->R(JLokio/l;J)V

    .line 4
    return-void
.end method

.method private final z(JLokio/l;J)J
    .locals 14

    .prologue
    .line 1
    move-object/from16 v0, p3

    .line 3
    move-wide/from16 v1, p4

    .line 5
    const-wide/16 v3, 0x0

    .line 7
    cmp-long v3, v1, v3

    .line 9
    if-ltz v3, :cond_3

    .line 11
    add-long/2addr v1, p1

    .line 12
    move-wide v4, p1

    .line 13
    :goto_0
    cmp-long v3, v4, v1

    .line 15
    if-gez v3, :cond_2

    .line 17
    const/4 v3, 0x1

    .line 18
    invoke-virtual {v0, v3}, Lokio/l;->g0(I)Lokio/x0;

    .line 21
    move-result-object v9

    .line 22
    iget-object v6, v9, Lokio/x0;->a:[B

    .line 24
    iget v7, v9, Lokio/x0;->c:I

    .line 26
    sub-long v10, v1, v4

    .line 28
    rsub-int v3, v7, 0x2000

    .line 30
    int-to-long v12, v3

    .line 31
    invoke-static {v10, v11, v12, v13}, Ljava/lang/Math;->min(JJ)J

    .line 34
    move-result-wide v10

    .line 35
    long-to-int v8, v10

    .line 36
    move-object v3, p0

    .line 37
    invoke-virtual/range {v3 .. v8}, Lokio/t;->r(J[BII)I

    .line 40
    move-result v6

    .line 41
    const/4 v3, -0x1

    .line 42
    if-ne v6, v3, :cond_1

    .line 44
    iget v1, v9, Lokio/x0;->b:I

    .line 46
    iget v2, v9, Lokio/x0;->c:I

    .line 48
    if-ne v1, v2, :cond_0

    .line 50
    invoke-virtual {v9}, Lokio/x0;->b()Lokio/x0;

    .line 53
    move-result-object v1

    .line 54
    iput-object v1, v0, Lokio/l;->a:Lokio/x0;

    .line 56
    invoke-static {v9}, Lokio/y0;->d(Lokio/x0;)V

    .line 59
    :cond_0
    cmp-long v0, p1, v4

    .line 61
    if-nez v0, :cond_2

    .line 63
    const-wide/16 v0, -0x1

    .line 65
    return-wide v0

    .line 66
    :cond_1
    iget v3, v9, Lokio/x0;->c:I

    .line 68
    add-int/2addr v3, v6

    .line 69
    iput v3, v9, Lokio/x0;->c:I

    .line 71
    int-to-long v6, v6

    .line 72
    add-long/2addr v4, v6

    .line 73
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 76
    move-result-wide v8

    .line 77
    add-long/2addr v8, v6

    .line 78
    invoke-virtual {v0, v8, v9}, Lokio/l;->a0(J)V

    .line 81
    goto :goto_0

    .line 82
    :cond_2
    sub-long/2addr v4, p1

    .line 83
    return-wide v4

    .line 84
    :cond_3
    const-string v0, "byteCount < 0: "

    .line 86
    invoke-static {v0, v1, v2}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 89
    move-result-object v0

    .line 90
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 92
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 95
    move-result-object v0

    .line 96
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 99
    throw v1
.end method


# virtual methods
.method public final A(Lokio/a1;J)V
    .locals 4
    .param p1    # Lokio/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    instance-of v0, p1, Lokio/v0;

    .line 8
    const-string v1, "closed"

    .line 10
    const-string v2, "sink was not created by this FileHandle"

    .line 12
    if-eqz v0, :cond_2

    .line 14
    check-cast p1, Lokio/v0;

    .line 16
    iget-object v0, p1, Lokio/v0;->a:Lokio/a1;

    .line 18
    instance-of v3, v0, Lokio/t$a;

    .line 20
    if-eqz v3, :cond_1

    .line 22
    move-object v3, v0

    .line 23
    check-cast v3, Lokio/t$a;

    .line 25
    invoke-virtual {v3}, Lokio/t$a;->b()Lokio/t;

    .line 28
    move-result-object v3

    .line 29
    if-ne v3, p0, :cond_1

    .line 31
    check-cast v0, Lokio/t$a;

    .line 33
    invoke-virtual {v0}, Lokio/t$a;->a()Z

    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_0

    .line 39
    invoke-virtual {p1}, Lokio/v0;->L2()Lokio/m;

    .line 42
    invoke-virtual {v0, p2, p3}, Lokio/t$a;->e(J)V

    .line 45
    return-void

    .line 46
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p1

    .line 52
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 54
    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1

    .line 58
    :cond_2
    instance-of v0, p1, Lokio/t$a;

    .line 60
    if-eqz v0, :cond_4

    .line 62
    move-object v0, p1

    .line 63
    check-cast v0, Lokio/t$a;

    .line 65
    invoke-virtual {v0}, Lokio/t$a;->b()Lokio/t;

    .line 68
    move-result-object v0

    .line 69
    if-ne v0, p0, :cond_4

    .line 71
    check-cast p1, Lokio/t$a;

    .line 73
    invoke-virtual {p1}, Lokio/t$a;->a()Z

    .line 76
    move-result v0

    .line 77
    if-nez v0, :cond_3

    .line 79
    invoke-virtual {p1, p2, p3}, Lokio/t$a;->e(J)V

    .line 82
    return-void

    .line 83
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 85
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 88
    throw p1

    .line 89
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 91
    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 94
    throw p1
.end method

.method public final C(Lokio/c1;J)V
    .locals 7
    .param p1    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    instance-of v0, p1, Lokio/w0;

    .line 8
    const-string v1, "closed"

    .line 10
    const-string v2, "source was not created by this FileHandle"

    .line 12
    if-eqz v0, :cond_3

    .line 14
    check-cast p1, Lokio/w0;

    .line 16
    iget-object v0, p1, Lokio/w0;->a:Lokio/c1;

    .line 18
    instance-of v3, v0, Lokio/t$b;

    .line 20
    if-eqz v3, :cond_2

    .line 22
    move-object v3, v0

    .line 23
    check-cast v3, Lokio/t$b;

    .line 25
    invoke-virtual {v3}, Lokio/t$b;->b()Lokio/t;

    .line 28
    move-result-object v3

    .line 29
    if-ne v3, p0, :cond_2

    .line 31
    check-cast v0, Lokio/t$b;

    .line 33
    invoke-virtual {v0}, Lokio/t$b;->a()Z

    .line 36
    move-result v2

    .line 37
    if-nez v2, :cond_1

    .line 39
    iget-object v1, p1, Lokio/w0;->b:Lokio/l;

    .line 41
    invoke-virtual {v1}, Lokio/l;->size()J

    .line 44
    move-result-wide v1

    .line 45
    invoke-virtual {v0}, Lokio/t$b;->c()J

    .line 48
    move-result-wide v3

    .line 49
    sub-long/2addr v3, v1

    .line 50
    sub-long v3, p2, v3

    .line 52
    const-wide/16 v5, 0x0

    .line 54
    cmp-long v5, v5, v3

    .line 56
    if-gtz v5, :cond_0

    .line 58
    cmp-long v1, v3, v1

    .line 60
    if-gez v1, :cond_0

    .line 62
    invoke-virtual {p1, v3, v4}, Lokio/w0;->skip(J)V

    .line 65
    return-void

    .line 66
    :cond_0
    iget-object p1, p1, Lokio/w0;->b:Lokio/l;

    .line 68
    invoke-virtual {p1}, Lokio/l;->c()V

    .line 71
    invoke-virtual {v0, p2, p3}, Lokio/t$b;->e(J)V

    .line 74
    return-void

    .line 75
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 77
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 80
    throw p1

    .line 81
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 83
    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 86
    throw p1

    .line 87
    :cond_3
    instance-of v0, p1, Lokio/t$b;

    .line 89
    if-eqz v0, :cond_5

    .line 91
    move-object v0, p1

    .line 92
    check-cast v0, Lokio/t$b;

    .line 94
    invoke-virtual {v0}, Lokio/t$b;->b()Lokio/t;

    .line 97
    move-result-object v0

    .line 98
    if-ne v0, p0, :cond_5

    .line 100
    check-cast p1, Lokio/t$b;

    .line 102
    invoke-virtual {p1}, Lokio/t$b;->a()Z

    .line 105
    move-result v0

    .line 106
    if-nez v0, :cond_4

    .line 108
    invoke-virtual {p1, p2, p3}, Lokio/t$b;->e(J)V

    .line 111
    return-void

    .line 112
    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 114
    invoke-direct {p1, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 117
    throw p1

    .line 118
    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 120
    invoke-direct {p1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 123
    throw p1
.end method

.method public final D(J)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lokio/t;->a:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 7
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 10
    :try_start_0
    iget-boolean v1, p0, Lokio/t;->b:Z

    .line 12
    if-nez v1, :cond_0

    .line 14
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 19
    invoke-virtual {p0, p1, p2}, Lokio/t;->t(J)V

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    :try_start_1
    const-string p1, "closed"

    .line 27
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 29
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 36
    throw p1

    .line 37
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 39
    const-string p2, "file handle is read-only"

    .line 41
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    throw p1
.end method

.method public final H(J)Lokio/a1;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lokio/t;->a:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 7
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 10
    :try_start_0
    iget-boolean v1, p0, Lokio/t;->b:Z

    .line 12
    if-nez v1, :cond_0

    .line 14
    iget v1, p0, Lokio/t;->c:I

    .line 16
    add-int/lit8 v1, v1, 0x1

    .line 18
    iput v1, p0, Lokio/t;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 20
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 23
    new-instance v0, Lokio/t$a;

    .line 25
    invoke-direct {v0, p0, p1, p2}, Lokio/t$a;-><init>(Lokio/t;J)V

    .line 28
    return-object v0

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    :try_start_1
    const-string p1, "closed"

    .line 33
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 35
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 42
    throw p1

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string p2, "file handle is read-only"

    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1
.end method

.method public final L(J)Lokio/c1;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 6
    :try_start_0
    iget-boolean v1, p0, Lokio/t;->b:Z

    .line 8
    if-nez v1, :cond_0

    .line 10
    iget v1, p0, Lokio/t;->c:I

    .line 12
    add-int/lit8 v1, v1, 0x1

    .line 14
    iput v1, p0, Lokio/t;->c:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 19
    new-instance v0, Lokio/t$b;

    .line 21
    invoke-direct {v0, p0, p1, p2}, Lokio/t$b;-><init>(Lokio/t;J)V

    .line 24
    return-object v0

    .line 25
    :catchall_0
    move-exception p1

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    :try_start_1
    const-string p1, "closed"

    .line 29
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 31
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 35
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 38
    throw p1
.end method

.method public final P(JLokio/l;J)V
    .locals 2
    .param p3    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-boolean v0, p0, Lokio/t;->a:Z

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v1, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 12
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 15
    :try_start_0
    iget-boolean v0, p0, Lokio/t;->b:Z

    .line 17
    if-nez v0, :cond_0

    .line 19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 24
    invoke-direct/range {p0 .. p5}, Lokio/t;->R(JLokio/l;J)V

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    move-object p1, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    :try_start_1
    const-string p1, "closed"

    .line 33
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 35
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    :goto_0
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 42
    throw p1

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string p2, "file handle is read-only"

    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1
.end method

.method public final Q(J[BII)V
    .locals 2
    .param p3    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "array"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-boolean v0, p0, Lokio/t;->a:Z

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v1, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 12
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 15
    :try_start_0
    iget-boolean v0, p0, Lokio/t;->b:Z

    .line 17
    if-nez v0, :cond_0

    .line 19
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 24
    invoke-virtual/range {p0 .. p5}, Lokio/t;->v(J[BII)V

    .line 27
    return-void

    .line 28
    :catchall_0
    move-exception v0

    .line 29
    move-object p1, v0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    :try_start_1
    const-string p1, "closed"

    .line 33
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 35
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 39
    :goto_0
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 42
    throw p1

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string p2, "file handle is read-only"

    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1
.end method

.method public final close()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 6
    :try_start_0
    iget-boolean v1, p0, Lokio/t;->b:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 13
    return-void

    .line 14
    :cond_0
    const/4 v1, 0x1

    .line 15
    :try_start_1
    iput-boolean v1, p0, Lokio/t;->b:Z

    .line 17
    iget v1, p0, Lokio/t;->c:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 19
    if-eqz v1, :cond_1

    .line 21
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 24
    return-void

    .line 25
    :cond_1
    :try_start_2
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 27
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 30
    invoke-virtual {p0}, Lokio/t;->o()V

    .line 33
    return-void

    .line 34
    :catchall_0
    move-exception v1

    .line 35
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 38
    throw v1
.end method

.method public final f()Lokio/a1;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/t;->size()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-virtual {p0, v0, v1}, Lokio/t;->H(J)Lokio/a1;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final flush()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Lokio/t;->a:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 7
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 10
    :try_start_0
    iget-boolean v1, p0, Lokio/t;->b:Z

    .line 12
    if-nez v1, :cond_0

    .line 14
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 19
    invoke-virtual {p0}, Lokio/t;->p()V

    .line 22
    return-void

    .line 23
    :catchall_0
    move-exception v1

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    :try_start_1
    const-string v1, "closed"

    .line 27
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 29
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 33
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 36
    throw v1

    .line 37
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 39
    const-string v1, "file handle is read-only"

    .line 41
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 44
    throw v0
.end method

.method public final g()Ljava/util/concurrent/locks/ReentrantLock;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lokio/t;->a:Z

    .line 3
    return v0
.end method

.method public final i(Lokio/a1;)J
    .locals 4
    .param p1    # Lokio/a1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    instance-of v0, p1, Lokio/v0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    check-cast p1, Lokio/v0;

    .line 12
    iget-object v0, p1, Lokio/v0;->b:Lokio/l;

    .line 14
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 17
    move-result-wide v0

    .line 18
    iget-object p1, p1, Lokio/v0;->a:Lokio/a1;

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-wide/16 v0, 0x0

    .line 23
    :goto_0
    instance-of v2, p1, Lokio/t$a;

    .line 25
    if-eqz v2, :cond_2

    .line 27
    move-object v2, p1

    .line 28
    check-cast v2, Lokio/t$a;

    .line 30
    invoke-virtual {v2}, Lokio/t$a;->b()Lokio/t;

    .line 33
    move-result-object v2

    .line 34
    if-ne v2, p0, :cond_2

    .line 36
    check-cast p1, Lokio/t$a;

    .line 38
    invoke-virtual {p1}, Lokio/t$a;->a()Z

    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_1

    .line 44
    invoke-virtual {p1}, Lokio/t$a;->c()J

    .line 47
    move-result-wide v2

    .line 48
    add-long/2addr v2, v0

    .line 49
    return-wide v2

    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    const-string v0, "closed"

    .line 54
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1

    .line 58
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 60
    const-string v0, "sink was not created by this FileHandle"

    .line 62
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p1
.end method

.method public final k(Lokio/c1;)J
    .locals 4
    .param p1    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    instance-of v0, p1, Lokio/w0;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    check-cast p1, Lokio/w0;

    .line 12
    iget-object v0, p1, Lokio/w0;->b:Lokio/l;

    .line 14
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 17
    move-result-wide v0

    .line 18
    iget-object p1, p1, Lokio/w0;->a:Lokio/c1;

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    const-wide/16 v0, 0x0

    .line 23
    :goto_0
    instance-of v2, p1, Lokio/t$b;

    .line 25
    if-eqz v2, :cond_2

    .line 27
    move-object v2, p1

    .line 28
    check-cast v2, Lokio/t$b;

    .line 30
    invoke-virtual {v2}, Lokio/t$b;->b()Lokio/t;

    .line 33
    move-result-object v2

    .line 34
    if-ne v2, p0, :cond_2

    .line 36
    check-cast p1, Lokio/t$b;

    .line 38
    invoke-virtual {p1}, Lokio/t$b;->a()Z

    .line 41
    move-result v2

    .line 42
    if-nez v2, :cond_1

    .line 44
    invoke-virtual {p1}, Lokio/t$b;->c()J

    .line 47
    move-result-wide v2

    .line 48
    sub-long/2addr v2, v0

    .line 49
    return-wide v2

    .line 50
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    const-string v0, "closed"

    .line 54
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1

    .line 58
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 60
    const-string v0, "source was not created by this FileHandle"

    .line 62
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p1
.end method

.method protected abstract o()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method protected abstract p()V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method protected abstract r(J[BII)I
    .param p3    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public final size()J
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 3
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 6
    :try_start_0
    iget-boolean v1, p0, Lokio/t;->b:Z

    .line 8
    if-nez v1, :cond_0

    .line 10
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 12
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 15
    invoke-virtual {p0}, Lokio/t;->u()J

    .line 18
    move-result-wide v0

    .line 19
    return-wide v0

    .line 20
    :catchall_0
    move-exception v1

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    :try_start_1
    const-string v1, "closed"

    .line 24
    new-instance v2, Ljava/lang/IllegalStateException;

    .line 26
    invoke-direct {v2, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 30
    :goto_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 33
    throw v1
.end method

.method protected abstract t(J)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method protected abstract u()J
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method protected abstract v(J[BII)V
    .param p3    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public final x(J[BII)I
    .locals 2
    .param p3    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "array"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v1, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-boolean v0, p0, Lokio/t;->b:Z

    .line 13
    if-nez v0, :cond_0

    .line 15
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 20
    invoke-virtual/range {p0 .. p5}, Lokio/t;->r(J[BII)I

    .line 23
    move-result p1

    .line 24
    return p1

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    move-object p1, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_1
    const-string p1, "closed"

    .line 30
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 32
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :goto_0
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 39
    throw p1
.end method

.method public final y(JLokio/l;J)J
    .locals 2
    .param p3    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "sink"

    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v1, p0, Lokio/t;->d:Ljava/util/concurrent/locks/ReentrantLock;

    .line 8
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->lock()V

    .line 11
    :try_start_0
    iget-boolean v0, p0, Lokio/t;->b:Z

    .line 13
    if-nez v0, :cond_0

    .line 15
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 17
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 20
    invoke-direct/range {p0 .. p5}, Lokio/t;->z(JLokio/l;J)J

    .line 23
    move-result-wide p1

    .line 24
    return-wide p1

    .line 25
    :catchall_0
    move-exception v0

    .line 26
    move-object p1, v0

    .line 27
    goto :goto_0

    .line 28
    :cond_0
    :try_start_1
    const-string p1, "closed"

    .line 30
    new-instance p2, Ljava/lang/IllegalStateException;

    .line 32
    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    throw p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    :goto_0
    invoke-interface {v1}, Ljava/util/concurrent/locks/Lock;->unlock()V

    .line 39
    throw p1
.end method
