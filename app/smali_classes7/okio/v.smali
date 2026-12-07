.class public abstract Lokio/v;
.super Ljava/lang/Object;
.source "FileSystem.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokio/v$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,165:1\n52#2,22:166\n52#2,22:188\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n*L\n67#1:166,22\n81#1:188,22\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0002\n\u0002\u0008\u0012\u0008&\u0018\u0000 +2\u00020\u0001:\u0001+B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0015\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00102\u0006\u0010\u000f\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00102\u0006\u0010\u000f\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0013\u0010\u0012J\'\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u000f\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0014\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00152\u0006\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ+\u0010 \u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u000c2\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008 \u0010!J\u0015\u0010\"\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\"\u0010\u001dJ\u0017\u0010$\u001a\u00020#2\u0006\u0010\u001a\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008$\u0010%J:\u0010+\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010&2\u0006\u0010\u001a\u001a\u00020\u00042\u0017\u0010*\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00028\u00000\'\u00a2\u0006\u0002\u0008)H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008+\u0010,J!\u0010.\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008.\u0010/J\u0015\u00100\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u0004\u00a2\u0006\u0004\u00080\u00101JD\u00104\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010&2\u0006\u0010\u001a\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u000c2\u0017\u00103\u001a\u0013\u0012\u0004\u0012\u000202\u0012\u0004\u0012\u00028\u00000\'\u00a2\u0006\u0002\u0008)H\u0087\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u00084\u00105J!\u00106\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u000cH&\u00a2\u0006\u0004\u00086\u0010/J\u0015\u00107\u001a\u00020-2\u0006\u0010\u001a\u001a\u00020\u0004\u00a2\u0006\u0004\u00087\u00101J!\u00109\u001a\u0002082\u0006\u0010\u000f\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u000cH&\u00a2\u0006\u0004\u00089\u0010:J\u0015\u0010;\u001a\u0002082\u0006\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0004\u0008;\u0010<J\u001f\u0010=\u001a\u0002082\u0006\u0010\u000f\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001e\u001a\u00020\u000c\u00a2\u0006\u0004\u0008=\u0010:J\u0015\u0010>\u001a\u0002082\u0006\u0010\u000f\u001a\u00020\u0004\u00a2\u0006\u0004\u0008>\u0010<J\u001f\u0010A\u001a\u0002082\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008A\u0010BJ\u001f\u0010C\u001a\u0002082\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008C\u0010BJ!\u0010D\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u000cH&\u00a2\u0006\u0004\u0008D\u0010:J\u0015\u0010E\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008E\u0010<J!\u0010G\u001a\u0002082\u0006\u0010F\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u001f\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008G\u0010:J\u0015\u0010H\u001a\u0002082\u0006\u0010F\u001a\u00020\u0004\u00a2\u0006\u0004\u0008H\u0010<J\u001f\u0010I\u001a\u0002082\u0006\u0010?\u001a\u00020\u00042\u0006\u0010@\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008I\u0010B\u0082\u0002\u0007\n\u0005\u0008\u009920\u0001\u00a8\u0006J"
    }
    d2 = {
        "Lokio/v;",
        "",
        "<init>",
        "()V",
        "Lokio/s0;",
        "path",
        "h",
        "(Lokio/s0;)Lokio/s0;",
        "Lokio/u;",
        "D",
        "(Lokio/s0;)Lokio/u;",
        "E",
        "",
        "w",
        "(Lokio/s0;)Z",
        "dir",
        "",
        "y",
        "(Lokio/s0;)Ljava/util/List;",
        "z",
        "followSymlinks",
        "Lkotlin/sequences/Sequence;",
        "B",
        "(Lokio/s0;Z)Lkotlin/sequences/Sequence;",
        "A",
        "(Lokio/s0;)Lkotlin/sequences/Sequence;",
        "file",
        "Lokio/t;",
        "F",
        "(Lokio/s0;)Lokio/t;",
        "mustCreate",
        "mustExist",
        "H",
        "(Lokio/s0;ZZ)Lokio/t;",
        "G",
        "Lokio/c1;",
        "M",
        "(Lokio/s0;)Lokio/c1;",
        "T",
        "Lkotlin/Function1;",
        "Lokio/n;",
        "Lkotlin/ExtensionFunctionType;",
        "readerAction",
        "a",
        "(Lokio/s0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "Lokio/a1;",
        "K",
        "(Lokio/s0;Z)Lokio/a1;",
        "J",
        "(Lokio/s0;)Lokio/a1;",
        "Lokio/m;",
        "writerAction",
        "b",
        "(Lokio/s0;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;",
        "e",
        "d",
        "",
        "n",
        "(Lokio/s0;Z)V",
        "m",
        "(Lokio/s0;)V",
        "k",
        "j",
        "source",
        "target",
        "g",
        "(Lokio/s0;Lokio/s0;)V",
        "i",
        "r",
        "q",
        "fileOrDirectory",
        "u",
        "t",
        "p",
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
        "SMAP\nFileSystem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n+ 2 Okio.kt\nokio/Okio__OkioKt\n*L\n1#1,165:1\n52#2,22:166\n52#2,22:188\n*S KotlinDebug\n*F\n+ 1 FileSystem.kt\nokio/FileSystem\n*L\n67#1:166,22\n81#1:188,22\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Lokio/v$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final b:Lokio/v;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:Lokio/s0;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final d:Lokio/v;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lokio/v$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lokio/v;->a:Lokio/v$a;

    .line 8
    :try_start_0
    const-string v0, "java.nio.file.Files"

    .line 10
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 13
    new-instance v0, Lokio/l0;

    .line 15
    invoke-direct {v0}, Lokio/i0;-><init>()V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    goto :goto_0

    .line 19
    :catch_0
    new-instance v0, Lokio/i0;

    .line 21
    invoke-direct {v0}, Lokio/i0;-><init>()V

    .line 24
    :goto_0
    sput-object v0, Lokio/v;->b:Lokio/v;

    .line 26
    sget-object v0, Lokio/s0;->b:Lokio/s0$a;

    .line 28
    const-string v1, "java.io.tmpdir"

    .line 30
    invoke-static {v1}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    const-string v2, "getProperty(...)"

    .line 36
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 39
    const/4 v2, 0x1

    .line 40
    const/4 v3, 0x0

    .line 41
    const/4 v4, 0x0

    .line 42
    invoke-static {v0, v1, v4, v2, v3}, Lokio/s0$a;->h(Lokio/s0$a;Ljava/lang/String;ZILjava/lang/Object;)Lokio/s0;

    .line 45
    move-result-object v0

    .line 46
    sput-object v0, Lokio/v;->c:Lokio/s0;

    .line 48
    new-instance v1, Lokio/internal/k;

    .line 50
    const-class v0, Lokio/internal/k;

    .line 52
    invoke-virtual {v0}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    .line 55
    move-result-object v2

    .line 56
    const-string v0, "getClassLoader(...)"

    .line 58
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 61
    const/4 v5, 0x4

    .line 62
    const/4 v6, 0x0

    .line 63
    const/4 v3, 0x0

    .line 64
    const/4 v4, 0x0

    .line 65
    invoke-direct/range {v1 .. v6}, Lokio/internal/k;-><init>(Ljava/lang/ClassLoader;ZLokio/v;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 68
    sput-object v1, Lokio/v;->d:Lokio/v;

    .line 70
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic C(Lokio/v;Lokio/s0;ZILjava/lang/Object;)Lkotlin/sequences/Sequence;
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/v;->B(Lokio/s0;Z)Lkotlin/sequences/Sequence;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: listRecursively"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static synthetic I(Lokio/v;Lokio/s0;ZZILjava/lang/Object;)Lokio/t;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p5, :cond_2

    .line 3
    and-int/lit8 p5, p4, 0x2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p5, :cond_0

    .line 8
    move p2, v0

    .line 9
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 11
    if-eqz p4, :cond_1

    .line 13
    move p3, v0

    .line 14
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lokio/v;->H(Lokio/s0;ZZ)Lokio/t;

    .line 17
    move-result-object p0

    .line 18
    return-object p0

    .line 19
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 21
    const-string p1, "Super calls with default arguments not supported in this target, function: openReadWrite"

    .line 23
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 26
    throw p0
.end method

.method public static synthetic L(Lokio/v;Lokio/s0;ZILjava/lang/Object;)Lokio/a1;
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
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/v;->K(Lokio/s0;Z)Lokio/a1;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: sink"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static c(Lokio/v;Lokio/s0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p5, :cond_2

    .line 3
    and-int/lit8 p4, p4, 0x2

    .line 5
    if-eqz p4, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    const-string p4, "file"

    .line 10
    invoke-static {p1, p4}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    const-string p4, "writerAction"

    .line 15
    invoke-static {p3, p4}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    invoke-virtual {p0, p1, p2}, Lokio/v;->K(Lokio/s0;Z)Lokio/a1;

    .line 21
    move-result-object p0

    .line 22
    invoke-static {p0}, Lokio/o0;->b(Lokio/a1;)Lokio/m;

    .line 25
    move-result-object p0

    .line 26
    const/4 p1, 0x0

    .line 27
    :try_start_0
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 31
    :try_start_1
    check-cast p0, Lokio/v0;

    .line 33
    invoke-virtual {p0}, Lokio/v0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 36
    goto :goto_0

    .line 37
    :catchall_0
    move-exception p0

    .line 38
    move-object p1, p0

    .line 39
    :goto_0
    move-object v0, p2

    .line 40
    move-object p2, p1

    .line 41
    move-object p1, v0

    .line 42
    goto :goto_1

    .line 43
    :catchall_1
    move-exception p2

    .line 44
    :try_start_2
    check-cast p0, Lokio/v0;

    .line 46
    invoke-virtual {p0}, Lokio/v0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 49
    goto :goto_1

    .line 50
    :catchall_2
    move-exception p0

    .line 51
    invoke-static {p2, p0}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 54
    :goto_1
    if-nez p2, :cond_1

    .line 56
    return-object p1

    .line 57
    :cond_1
    throw p2

    .line 58
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 60
    const-string p1, "Super calls with default arguments not supported in this target, function: write"

    .line 62
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p0
.end method

.method public static synthetic f(Lokio/v;Lokio/s0;ZILjava/lang/Object;)Lokio/a1;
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
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/v;->e(Lokio/s0;Z)Lokio/a1;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: appendingSink"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static synthetic l(Lokio/v;Lokio/s0;ZILjava/lang/Object;)V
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
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/v;->k(Lokio/s0;Z)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: createDirectories"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static synthetic o(Lokio/v;Lokio/s0;ZILjava/lang/Object;)V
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
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/v;->n(Lokio/s0;Z)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: createDirectory"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static synthetic s(Lokio/v;Lokio/s0;ZILjava/lang/Object;)V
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
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/v;->r(Lokio/s0;Z)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: delete"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static synthetic v(Lokio/v;Lokio/s0;ZILjava/lang/Object;)V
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
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/4 p2, 0x0

    .line 8
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/v;->u(Lokio/s0;Z)V

    .line 11
    return-void

    .line 12
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    const-string p1, "Super calls with default arguments not supported in this target, function: deleteRecursively"

    .line 16
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 19
    throw p0
.end method

.method public static final x(Ljava/nio/file/FileSystem;)Lokio/v;
    .locals 1
    .param p0    # Ljava/nio/file/FileSystem;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmName;
        name = "get"
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/v;->a:Lokio/v$a;

    .line 3
    invoke-virtual {v0, p0}, Lokio/v$a;->a(Ljava/nio/file/FileSystem;)Lokio/v;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method


# virtual methods
.method public final A(Lokio/s0;)Lkotlin/sequences/Sequence;
    .locals 1
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokio/s0;",
            ")",
            "Lkotlin/sequences/Sequence<",
            "Lokio/s0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "dir"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Lokio/v;->B(Lokio/s0;Z)Lkotlin/sequences/Sequence;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public B(Lokio/s0;Z)Lkotlin/sequences/Sequence;
    .locals 1
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokio/s0;",
            "Z)",
            "Lkotlin/sequences/Sequence<",
            "Lokio/s0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "dir"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p1, p2}, Lokio/internal/d;->f(Lokio/v;Lokio/s0;Z)Lkotlin/sequences/Sequence;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public final D(Lokio/s0;)Lokio/u;
    .locals 1
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "path"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p1}, Lokio/internal/d;->g(Lokio/v;Lokio/s0;)Lokio/u;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public abstract E(Lokio/s0;)Lokio/u;
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end method

.method public abstract F(Lokio/s0;)Lokio/t;
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public final G(Lokio/s0;)Lokio/t;
    .locals 1
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "file"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0, v0}, Lokio/v;->H(Lokio/s0;ZZ)Lokio/t;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public abstract H(Lokio/s0;ZZ)Lokio/t;
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public final J(Lokio/s0;)Lokio/a1;
    .locals 1
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "file"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Lokio/v;->K(Lokio/s0;Z)Lokio/a1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public abstract K(Lokio/s0;Z)Lokio/a1;
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract M(Lokio/s0;)Lokio/c1;
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public final a(Lokio/s0;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lokio/s0;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lokio/n;",
            "+TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-read"
    .end annotation

    .prologue
    .line 1
    const-string v0, "file"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "readerAction"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1}, Lokio/v;->M(Lokio/s0;)Lokio/c1;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lokio/o0;->c(Lokio/c1;)Lokio/n;

    .line 18
    move-result-object p1

    .line 19
    const/4 v0, 0x0

    .line 20
    :try_start_0
    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 24
    :try_start_1
    check-cast p1, Lokio/w0;

    .line 26
    invoke-virtual {p1}, Lokio/w0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    move-object v0, p1

    .line 32
    :goto_0
    move-object v1, v0

    .line 33
    move-object v0, p2

    .line 34
    move-object p2, v1

    .line 35
    goto :goto_1

    .line 36
    :catchall_1
    move-exception p2

    .line 37
    :try_start_2
    check-cast p1, Lokio/w0;

    .line 39
    invoke-virtual {p1}, Lokio/w0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 42
    goto :goto_1

    .line 43
    :catchall_2
    move-exception p1

    .line 44
    invoke-static {p2, p1}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 47
    :goto_1
    if-nez p2, :cond_0

    .line 49
    return-object v0

    .line 50
    :cond_0
    throw p2
.end method

.method public final b(Lokio/s0;ZLkotlin/jvm/functions/Function1;)Ljava/lang/Object;
    .locals 2
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lokio/s0;",
            "Z",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lokio/m;",
            "+TT;>;)TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-write"
    .end annotation

    .prologue
    .line 1
    const-string v0, "file"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "writerAction"

    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1, p2}, Lokio/v;->K(Lokio/s0;Z)Lokio/a1;

    .line 14
    move-result-object p1

    .line 15
    invoke-static {p1}, Lokio/o0;->b(Lokio/a1;)Lokio/m;

    .line 18
    move-result-object p1

    .line 19
    const/4 p2, 0x0

    .line 20
    :try_start_0
    invoke-interface {p3, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    move-result-object p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 24
    :try_start_1
    check-cast p1, Lokio/v0;

    .line 26
    invoke-virtual {p1}, Lokio/v0;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 29
    goto :goto_0

    .line 30
    :catchall_0
    move-exception p1

    .line 31
    move-object p2, p1

    .line 32
    :goto_0
    move-object v1, p3

    .line 33
    move-object p3, p2

    .line 34
    move-object p2, v1

    .line 35
    goto :goto_1

    .line 36
    :catchall_1
    move-exception p3

    .line 37
    :try_start_2
    check-cast p1, Lokio/v0;

    .line 39
    invoke-virtual {p1}, Lokio/v0;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 42
    goto :goto_1

    .line 43
    :catchall_2
    move-exception p1

    .line 44
    invoke-static {p3, p1}, Lkotlin/ExceptionsKt;->a(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 47
    :goto_1
    if-nez p3, :cond_0

    .line 49
    return-object p2

    .line 50
    :cond_0
    throw p3
.end method

.method public final d(Lokio/s0;)Lokio/a1;
    .locals 1
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "file"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Lokio/v;->e(Lokio/s0;Z)Lokio/a1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method

.method public abstract e(Lokio/s0;Z)Lokio/a1;
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract g(Lokio/s0;Lokio/s0;)V
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract h(Lokio/s0;)Lokio/s0;
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public i(Lokio/s0;Lokio/s0;)V
    .locals 1
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokio/s0;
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
    const-string v0, "target"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p0, p1, p2}, Lokio/internal/d;->b(Lokio/v;Lokio/s0;Lokio/s0;)V

    .line 14
    return-void
.end method

.method public final j(Lokio/s0;)V
    .locals 1
    .param p1    # Lokio/s0;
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
    const-string v0, "dir"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-static {p0, p1, v0}, Lokio/internal/d;->c(Lokio/v;Lokio/s0;Z)V

    .line 10
    return-void
.end method

.method public final k(Lokio/s0;Z)V
    .locals 1
    .param p1    # Lokio/s0;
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
    const-string v0, "dir"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p1, p2}, Lokio/internal/d;->c(Lokio/v;Lokio/s0;Z)V

    .line 9
    return-void
.end method

.method public final m(Lokio/s0;)V
    .locals 1
    .param p1    # Lokio/s0;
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
    const-string v0, "dir"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Lokio/v;->n(Lokio/s0;Z)V

    .line 10
    return-void
.end method

.method public abstract n(Lokio/s0;Z)V
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public abstract p(Lokio/s0;Lokio/s0;)V
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public final q(Lokio/s0;)V
    .locals 1
    .param p1    # Lokio/s0;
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
    const-string v0, "path"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Lokio/v;->r(Lokio/s0;Z)V

    .line 10
    return-void
.end method

.method public abstract r(Lokio/s0;Z)V
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method

.method public final t(Lokio/s0;)V
    .locals 1
    .param p1    # Lokio/s0;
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
    const-string v0, "fileOrDirectory"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-virtual {p0, p1, v0}, Lokio/v;->u(Lokio/s0;Z)V

    .line 10
    return-void
.end method

.method public u(Lokio/s0;Z)V
    .locals 1
    .param p1    # Lokio/s0;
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
    const-string v0, "fileOrDirectory"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p1, p2}, Lokio/internal/d;->d(Lokio/v;Lokio/s0;Z)V

    .line 9
    return-void
.end method

.method public final w(Lokio/s0;)Z
    .locals 1
    .param p1    # Lokio/s0;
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
    const-string v0, "path"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p1}, Lokio/internal/d;->e(Lokio/v;Lokio/s0;)Z

    .line 9
    move-result p1

    .line 10
    return p1
.end method

.method public abstract y(Lokio/s0;)Ljava/util/List;
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokio/s0;",
            ")",
            "Ljava/util/List<",
            "Lokio/s0;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract z(Lokio/s0;)Ljava/util/List;
    .param p1    # Lokio/s0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lokio/s0;",
            ")",
            "Ljava/util/List<",
            "Lokio/s0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end method
