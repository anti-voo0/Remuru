.class public Lokio/o;
.super Ljava/lang/Object;
.source "ByteString.kt"

# interfaces
.implements Ljava/io/Serializable;
.implements Ljava/lang/Comparable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lokio/o$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/io/Serializable;",
        "Ljava/lang/Comparable<",
        "Lokio/o;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 Util.kt\nokio/-SegmentedByteString\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n43#2,7:365\n53#2:372\n56#2:373\n64#2,4:374\n68#2:379\n70#2:381\n76#2,23:382\n104#2,23:405\n131#2,2:428\n133#2,9:431\n145#2:440\n148#2:441\n151#2:442\n154#2:443\n162#2:444\n172#2,3:445\n171#2:448\n185#2,2:449\n190#2:451\n194#2:452\n198#2:453\n202#2:454\n206#2,7:455\n219#2:462\n223#2,8:463\n235#2,4:471\n244#2,5:475\n253#2,6:480\n259#2,9:487\n322#2,8:496\n131#2,2:504\n133#2,9:507\n333#2,9:516\n68#3:378\n74#3:380\n74#3:486\n1#4:430\n1#4:506\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString\n*L\n66#1:365,7\n71#1:372\n108#1:373\n110#1:374,4\n110#1:379\n110#1:381\n112#1:382,23\n114#1:405,23\n118#1:428,2\n118#1:431,9\n120#1:440\n129#1:441\n131#1:442\n133#1:443\n152#1:444\n159#1:445,3\n159#1:448\n166#1:449,2\n168#1:451\n170#1:452\n172#1:453\n174#1:454\n180#1:455,7\n183#1:462\n186#1:463,8\n188#1:471,4\n190#1:475,5\n192#1:480,6\n192#1:487,9\n194#1:496,8\n194#1:504,2\n194#1:507,9\n194#1:516,9\n110#1:378\n110#1:380\n192#1:486\n118#1:430\n194#1:506\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0017\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u0005\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\u0017\n\u0002\u0010\u0000\n\u0002\u0008\u0015\u0008\u0016\u0018\u0000 \u00172\u00020\u00012\u0008\u0012\u0004\u0012\u00020\u00000\u0002:\u0001hB\u0011\u0008\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0008\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u0019J\r\u0010\u001c\u001a\u00020\u0000\u00a2\u0006\u0004\u0008\u001c\u0010\u0019J\u0017\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0010H\u0010\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010#\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008#\u0010\"J\u0017\u0010$\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008$\u0010\"J\u001f\u0010%\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0000H\u0010\u00a2\u0006\u0004\u0008%\u0010&J\u000f\u0010\'\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\'\u0010\u0012J\u000f\u0010(\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008)\u0010\u0019J\u000f\u0010*\u001a\u00020\u0000H\u0016\u00a2\u0006\u0004\u0008*\u0010\u0019J#\u0010.\u001a\u00020\u00002\u0008\u0008\u0002\u0010,\u001a\u00020+2\u0008\u0008\u0002\u0010-\u001a\u00020+H\u0017\u00a2\u0006\u0004\u0008.\u0010/J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020+H\u0010\u00a2\u0006\u0004\u00082\u00103J\u0018\u00105\u001a\u0002012\u0006\u00104\u001a\u00020+H\u0087\u0002\u00a2\u0006\u0004\u00085\u00103J\u000f\u00106\u001a\u00020+H\u0010\u00a2\u0006\u0004\u00086\u00107J\u000f\u00108\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u00088\u00109J\u000f\u0010:\u001a\u00020\u0003H\u0010\u00a2\u0006\u0004\u0008:\u00109J\u000f\u0010<\u001a\u00020;H\u0016\u00a2\u0006\u0004\u0008<\u0010=J\u0017\u0010?\u001a\u00020\t2\u0006\u0010\r\u001a\u00020>H\u0016\u00a2\u0006\u0004\u0008?\u0010@J\'\u0010E\u001a\u00020\t2\u0006\u0010B\u001a\u00020A2\u0006\u0010C\u001a\u00020+2\u0006\u0010D\u001a\u00020+H\u0010\u00a2\u0006\u0004\u0008E\u0010FJ/\u0010J\u001a\u00020I2\u0006\u0010C\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00002\u0006\u0010H\u001a\u00020+2\u0006\u0010D\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008J\u0010KJ/\u0010L\u001a\u00020I2\u0006\u0010C\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00032\u0006\u0010H\u001a\u00020+2\u0006\u0010D\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008L\u0010MJ3\u0010P\u001a\u00020\t2\u0008\u0008\u0002\u0010C\u001a\u00020+2\u0006\u0010N\u001a\u00020\u00032\u0008\u0008\u0002\u0010O\u001a\u00020+2\u0006\u0010D\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008P\u0010QJ\u0015\u0010S\u001a\u00020I2\u0006\u0010R\u001a\u00020\u0000\u00a2\u0006\u0004\u0008S\u0010TJ\u0015\u0010U\u001a\u00020I2\u0006\u0010R\u001a\u00020\u0003\u00a2\u0006\u0004\u0008U\u0010VJ\u0015\u0010X\u001a\u00020I2\u0006\u0010W\u001a\u00020\u0000\u00a2\u0006\u0004\u0008X\u0010TJ\u0015\u0010Y\u001a\u00020I2\u0006\u0010W\u001a\u00020\u0003\u00a2\u0006\u0004\u0008Y\u0010VJ!\u0010[\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00002\u0008\u0008\u0002\u0010Z\u001a\u00020+H\u0007\u00a2\u0006\u0004\u0008[\u0010\\J!\u0010]\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00032\u0008\u0008\u0002\u0010Z\u001a\u00020+H\u0017\u00a2\u0006\u0004\u0008]\u0010^J!\u0010_\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00002\u0008\u0008\u0002\u0010Z\u001a\u00020+H\u0007\u00a2\u0006\u0004\u0008_\u0010\\J!\u0010`\u001a\u00020+2\u0006\u0010G\u001a\u00020\u00032\u0008\u0008\u0002\u0010Z\u001a\u00020+H\u0017\u00a2\u0006\u0004\u0008`\u0010^J\u001a\u0010b\u001a\u00020I2\u0008\u0010G\u001a\u0004\u0018\u00010aH\u0096\u0002\u00a2\u0006\u0004\u0008b\u0010cJ\u000f\u0010d\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008d\u00107J\u0018\u0010e\u001a\u00020+2\u0006\u0010G\u001a\u00020\u0000H\u0096\u0002\u00a2\u0006\u0004\u0008e\u0010fJ\u000f\u0010g\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008g\u0010\u0012J\u0017\u0010h\u001a\u0002012\u0006\u00104\u001a\u00020+H\u0007\u00a2\u0006\u0004\u0008h\u00103J\u000f\u0010i\u001a\u00020+H\u0007\u00a2\u0006\u0004\u0008i\u00107R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008h\u0010j\u001a\u0004\u0008k\u00109R\"\u0010d\u001a\u00020+8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008i\u0010_\u001a\u0004\u0008l\u00107\"\u0004\u0008m\u0010nR$\u0010s\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008<\u0010o\u001a\u0004\u0008p\u0010\u0012\"\u0004\u0008q\u0010rR\u0011\u0010u\u001a\u00020+8G\u00a2\u0006\u0006\u001a\u0004\u0008t\u00107\u00a8\u0006v"
    }
    d2 = {
        "Lokio/o;",
        "Ljava/io/Serializable;",
        "",
        "",
        "data",
        "<init>",
        "([B)V",
        "Ljava/io/ObjectInputStream;",
        "in",
        "",
        "U",
        "(Ljava/io/ObjectInputStream;)V",
        "Ljava/io/ObjectOutputStream;",
        "out",
        "v0",
        "(Ljava/io/ObjectOutputStream;)V",
        "",
        "s0",
        "()Ljava/lang/String;",
        "Ljava/nio/charset/Charset;",
        "charset",
        "f0",
        "(Ljava/nio/charset/Charset;)Ljava/lang/String;",
        "d",
        "N",
        "()Lokio/o;",
        "X",
        "Y",
        "Z",
        "algorithm",
        "k",
        "(Ljava/lang/String;)Lokio/o;",
        "key",
        "w",
        "(Lokio/o;)Lokio/o;",
        "x",
        "y",
        "v",
        "(Ljava/lang/String;Lokio/o;)Lokio/o;",
        "e",
        "u",
        "k0",
        "q0",
        "",
        "beginIndex",
        "endIndex",
        "i0",
        "(II)Lokio/o;",
        "pos",
        "",
        "G",
        "(I)B",
        "index",
        "p",
        "s",
        "()I",
        "r0",
        "()[B",
        "F",
        "Ljava/nio/ByteBuffer;",
        "c",
        "()Ljava/nio/ByteBuffer;",
        "Ljava/io/OutputStream;",
        "t0",
        "(Ljava/io/OutputStream;)V",
        "Lokio/l;",
        "buffer",
        "offset",
        "byteCount",
        "u0",
        "(Lokio/l;II)V",
        "other",
        "otherOffset",
        "",
        "R",
        "(ILokio/o;II)Z",
        "S",
        "(I[BII)Z",
        "target",
        "targetOffset",
        "g",
        "(I[BII)V",
        "prefix",
        "c0",
        "(Lokio/o;)Z",
        "d0",
        "([B)Z",
        "suffix",
        "n",
        "o",
        "fromIndex",
        "A",
        "(Lokio/o;I)I",
        "C",
        "([BI)I",
        "I",
        "K",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "f",
        "(Lokio/o;)I",
        "toString",
        "a",
        "b",
        "[B",
        "q",
        "r",
        "V",
        "(I)V",
        "Ljava/lang/String;",
        "t",
        "W",
        "(Ljava/lang/String;)V",
        "utf8",
        "b0",
        "size",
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
        "SMAP\nByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ByteString.kt\nokio/ByteString\n+ 2 ByteString.kt\nokio/internal/-ByteString\n+ 3 Util.kt\nokio/-SegmentedByteString\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n43#2,7:365\n53#2:372\n56#2:373\n64#2,4:374\n68#2:379\n70#2:381\n76#2,23:382\n104#2,23:405\n131#2,2:428\n133#2,9:431\n145#2:440\n148#2:441\n151#2:442\n154#2:443\n162#2:444\n172#2,3:445\n171#2:448\n185#2,2:449\n190#2:451\n194#2:452\n198#2:453\n202#2:454\n206#2,7:455\n219#2:462\n223#2,8:463\n235#2,4:471\n244#2,5:475\n253#2,6:480\n259#2,9:487\n322#2,8:496\n131#2,2:504\n133#2,9:507\n333#2,9:516\n68#3:378\n74#3:380\n74#3:486\n1#4:430\n1#4:506\n*S KotlinDebug\n*F\n+ 1 ByteString.kt\nokio/ByteString\n*L\n66#1:365,7\n71#1:372\n108#1:373\n110#1:374,4\n110#1:379\n110#1:381\n112#1:382,23\n114#1:405,23\n118#1:428,2\n118#1:431,9\n120#1:440\n129#1:441\n131#1:442\n133#1:443\n152#1:444\n159#1:445,3\n159#1:448\n166#1:449,2\n168#1:451\n170#1:452\n172#1:453\n174#1:454\n180#1:455,7\n183#1:462\n186#1:463,8\n188#1:471,4\n190#1:475,5\n192#1:480,6\n192#1:487,9\n194#1:496,8\n194#1:504,2\n194#1:507,9\n194#1:516,9\n110#1:378\n110#1:380\n192#1:486\n118#1:430\n194#1:506\n*E\n"
    }
.end annotation


# static fields
.field public static final d:Lokio/o$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:J = 0x1L

.field public static final f:Lokio/o;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final a:[B
    .annotation build Lqd/l;
    .end annotation
.end field

.field private transient b:I

.field private transient c:Ljava/lang/String;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lokio/o$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lokio/o;->d:Lokio/o$a;

    .line 8
    new-instance v0, Lokio/o;

    .line 10
    const/4 v1, 0x0

    .line 11
    new-array v1, v1, [B

    .line 13
    invoke-direct {v0, v1}, Lokio/o;-><init>([B)V

    .line 16
    sput-object v0, Lokio/o;->f:Lokio/o;

    .line 18
    return-void
.end method

.method public constructor <init>([B)V
    .locals 1
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "data"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lokio/o;->a:[B

    .line 11
    return-void
.end method

.method public static synthetic D(Lokio/o;Lokio/o;IILjava/lang/Object;)I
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
    invoke-virtual {p0, p1, p2}, Lokio/o;->A(Lokio/o;I)I

    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: indexOf"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static synthetic E(Lokio/o;[BIILjava/lang/Object;)I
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
    invoke-virtual {p0, p1, p2}, Lokio/o;->C([BI)I

    .line 11
    move-result p0

    .line 12
    return p0

    .line 13
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 15
    const-string p1, "Super calls with default arguments not supported in this target, function: indexOf"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method

.method public static synthetic L(Lokio/o;Lokio/o;IILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    invoke-static {}, Lokio/i;->f()I

    .line 10
    move-result p2

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/o;->I(Lokio/o;I)I

    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 18
    const-string p1, "Super calls with default arguments not supported in this target, function: lastIndexOf"

    .line 20
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 23
    throw p0
.end method

.method public static synthetic M(Lokio/o;[BIILjava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x2

    .line 5
    if-eqz p3, :cond_0

    .line 7
    invoke-static {}, Lokio/i;->f()I

    .line 10
    move-result p2

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2}, Lokio/o;->K([BI)I

    .line 14
    move-result p0

    .line 15
    return p0

    .line 16
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 18
    const-string p1, "Super calls with default arguments not supported in this target, function: lastIndexOf"

    .line 20
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 23
    throw p0
.end method

.method public static final O(Ljava/nio/ByteBuffer;)Lokio/o;
    .locals 1
    .param p0    # Ljava/nio/ByteBuffer;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmName;
        name = "of"
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 3
    invoke-virtual {v0, p0}, Lokio/o$a;->m(Ljava/nio/ByteBuffer;)Lokio/o;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final varargs P([B)Lokio/o;
    .locals 1
    .param p0    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 3
    invoke-virtual {v0, p0}, Lokio/o$a;->n([B)Lokio/o;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final Q([BII)Lokio/o;
    .locals 1
    .param p0    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmName;
        name = "of"
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 3
    invoke-virtual {v0, p0, p1, p2}, Lokio/o$a;->o([BII)Lokio/o;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final T(Ljava/io/InputStream;I)Lokio/o;
    .locals 1
    .param p0    # Ljava/io/InputStream;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "read"
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 3
    invoke-virtual {v0, p0, p1}, Lokio/o$a;->q(Ljava/io/InputStream;I)Lokio/o;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final U(Ljava/io/ObjectInputStream;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->readInt()I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Lokio/o;->d:Lokio/o$a;

    .line 7
    invoke-virtual {v1, p1, v0}, Lokio/o$a;->q(Ljava/io/InputStream;I)Lokio/o;

    .line 10
    move-result-object p1

    .line 11
    const-class v0, Lokio/o;

    .line 13
    const-string v1, "a"

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x1

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    .line 23
    iget-object p1, p1, Lokio/o;->a:[B

    .line 25
    invoke-virtual {v0, p0, p1}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 28
    return-void
.end method

.method public static synthetic h(Lokio/o;I[BIIILjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    if-nez p6, :cond_2

    .line 3
    and-int/lit8 p6, p5, 0x1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p6, :cond_0

    .line 8
    move p1, v0

    .line 9
    :cond_0
    and-int/lit8 p5, p5, 0x4

    .line 11
    if-eqz p5, :cond_1

    .line 13
    move p3, v0

    .line 14
    :cond_1
    invoke-virtual {p0, p1, p2, p3, p4}, Lokio/o;->g(I[BII)V

    .line 17
    return-void

    .line 18
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 20
    const-string p1, "Super calls with default arguments not supported in this target, function: copyInto"

    .line 22
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p0
.end method

.method public static final i(Ljava/lang/String;)Lokio/o;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 3
    invoke-virtual {v0, p0}, Lokio/o$a;->h(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final j(Ljava/lang/String;)Lokio/o;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 3
    invoke-virtual {v0, p0}, Lokio/o$a;->i(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static synthetic j0(Lokio/o;IIILjava/lang/Object;)Lokio/o;
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_2

    .line 3
    and-int/lit8 p4, p3, 0x1

    .line 5
    if-eqz p4, :cond_0

    .line 7
    const/4 p1, 0x0

    .line 8
    :cond_0
    and-int/lit8 p3, p3, 0x2

    .line 10
    if-eqz p3, :cond_1

    .line 12
    invoke-static {}, Lokio/i;->f()I

    .line 15
    move-result p2

    .line 16
    :cond_1
    invoke-virtual {p0, p1, p2}, Lokio/o;->i0(II)Lokio/o;

    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 23
    const-string p1, "Super calls with default arguments not supported in this target, function: substring"

    .line 25
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p0
.end method

.method public static final l(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/o;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Ljava/nio/charset/Charset;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmName;
        name = "encodeString"
    .end annotation

    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 3
    invoke-virtual {v0, p0, p1}, Lokio/o$a;->j(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/o;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static final m(Ljava/lang/String;)Lokio/o;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 3
    invoke-virtual {v0, p0}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method private final v0(Ljava/io/ObjectOutputStream;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    array-length v0, v0

    .line 4
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->writeInt(I)V

    .line 7
    iget-object v0, p0, Lokio/o;->a:[B

    .line 9
    invoke-virtual {p1, v0}, Ljava/io/ObjectOutputStream;->write([B)V

    .line 12
    return-void
.end method


# virtual methods
.method public final A(Lokio/o;I)I
    .locals 1
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lokio/o;->F()[B

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lokio/o;->C([BI)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final B([B)I
    .locals 3
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {p0, p1, v2, v0, v1}, Lokio/o;->E(Lokio/o;[BIILjava/lang/Object;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public C([BI)I
    .locals 4
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokio/o;->a:[B

    .line 8
    array-length v0, v0

    .line 9
    array-length v1, p1

    .line 10
    sub-int/2addr v0, v1

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-static {p2, v1}, Ljava/lang/Math;->max(II)I

    .line 15
    move-result p2

    .line 16
    if-gt p2, v0, :cond_1

    .line 18
    :goto_0
    iget-object v2, p0, Lokio/o;->a:[B

    .line 20
    array-length v3, p1

    .line 21
    invoke-static {v2, p2, p1, v1, v3}, Lokio/i;->d([BI[BII)Z

    .line 24
    move-result v2

    .line 25
    if-eqz v2, :cond_0

    .line 27
    return p2

    .line 28
    :cond_0
    if-eq p2, v0, :cond_1

    .line 30
    add-int/lit8 p2, p2, 0x1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    const/4 p1, -0x1

    .line 34
    return p1
.end method

.method public F()[B
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    return-object v0
.end method

.method public G(I)B
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    aget-byte p1, v0, p1

    .line 5
    return p1
.end method

.method public final H(Lokio/o;)I
    .locals 3
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {p0, p1, v2, v0, v1}, Lokio/o;->L(Lokio/o;Lokio/o;IILjava/lang/Object;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public final I(Lokio/o;I)I
    .locals 1
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lokio/o;->F()[B

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0, p1, p2}, Lokio/o;->K([BI)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public final J([B)I
    .locals 3
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {p0, p1, v2, v0, v1}, Lokio/o;->M(Lokio/o;[BIILjava/lang/Object;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method

.method public K([BI)I
    .locals 3
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p2}, Lokio/i;->l(Lokio/o;I)I

    .line 9
    move-result p2

    .line 10
    iget-object v0, p0, Lokio/o;->a:[B

    .line 12
    array-length v0, v0

    .line 13
    array-length v1, p1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    .line 18
    move-result p2

    .line 19
    :goto_0
    const/4 v0, -0x1

    .line 20
    if-ge v0, p2, :cond_1

    .line 22
    iget-object v0, p0, Lokio/o;->a:[B

    .line 24
    const/4 v1, 0x0

    .line 25
    array-length v2, p1

    .line 26
    invoke-static {v0, p2, p1, v1, v2}, Lokio/i;->d([BI[BII)Z

    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_0

    .line 32
    return p2

    .line 33
    :cond_0
    add-int/lit8 p2, p2, -0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_1
    return v0
.end method

.method public final N()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "MD5"

    .line 3
    invoke-virtual {p0, v0}, Lokio/o;->k(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public R(ILokio/o;II)Z
    .locals 1
    .param p2    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokio/o;->a:[B

    .line 8
    invoke-virtual {p2, p3, v0, p1, p4}, Lokio/o;->S(I[BII)Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public S(I[BII)Z
    .locals 2
    .param p2    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-ltz p1, :cond_0

    .line 8
    iget-object v0, p0, Lokio/o;->a:[B

    .line 10
    array-length v1, v0

    .line 11
    sub-int/2addr v1, p4

    .line 12
    if-gt p1, v1, :cond_0

    .line 14
    if-ltz p3, :cond_0

    .line 16
    array-length v1, p2

    .line 17
    sub-int/2addr v1, p4

    .line 18
    if-gt p3, v1, :cond_0

    .line 20
    invoke-static {v0, p1, p2, p3, p4}, Lokio/i;->d([BI[BII)Z

    .line 23
    move-result p1

    .line 24
    if-eqz p1, :cond_0

    .line 26
    const/4 p1, 0x1

    .line 27
    return p1

    .line 28
    :cond_0
    const/4 p1, 0x0

    .line 29
    return p1
.end method

.method public final V(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lokio/o;->b:I

    .line 3
    return-void
.end method

.method public final W(Ljava/lang/String;)V
    .locals 0
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lokio/o;->c:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public final X()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "SHA-1"

    .line 3
    invoke-virtual {p0, v0}, Lokio/o;->k(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final Y()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "SHA-256"

    .line 3
    invoke-virtual {p0, v0}, Lokio/o;->k(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final Z()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "SHA-512"

    .line 3
    invoke-virtual {p0, v0}, Lokio/o;->k(Ljava/lang/String;)Lokio/o;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final a(I)B
    .locals 0
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to operator function"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "this[index]"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_getByte"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/o;->G(I)B

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final b()I
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->ERROR:Lkotlin/DeprecationLevel;
        message = "moved to val"
        replaceWith = .subannotation Lkotlin/ReplaceWith;
            expression = "size"
            imports = {}
        .end subannotation
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "-deprecated_size"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/o;->s()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public final b0()I
    .locals 1
    .annotation build Lkotlin/jvm/JvmName;
        name = "size"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/o;->s()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public c()Ljava/nio/ByteBuffer;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 10
    move-result-object v0

    .line 11
    const-string v1, "asReadOnlyBuffer(...)"

    .line 13
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    return-object v0
.end method

.method public final c0(Lokio/o;)Z
    .locals 2
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "prefix"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 9
    move-result v0

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-virtual {p0, v1, p1, v1, v0}, Lokio/o;->R(ILokio/o;II)Z

    .line 14
    move-result p1

    .line 15
    return p1
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lokio/o;

    .line 3
    invoke-virtual {p0, p1}, Lokio/o;->f(Lokio/o;)I

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public d()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-static {v0, v2, v1, v2}, Lokio/a;->c([B[BILjava/lang/Object;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public final d0([B)Z
    .locals 2
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "prefix"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x0

    .line 7
    array-length v1, p1

    .line 8
    invoke-virtual {p0, v0, p1, v0, v1}, Lokio/o;->S(I[BII)Z

    .line 11
    move-result p1

    .line 12
    return p1
.end method

.method public e()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    invoke-static {}, Lokio/a;->f()[B

    .line 6
    move-result-object v1

    .line 7
    invoke-static {v0, v1}, Lokio/a;->b([B[B)Ljava/lang/String;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Lokio/o;

    .line 6
    const/4 v1, 0x0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    check-cast p1, Lokio/o;

    .line 11
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 14
    move-result v0

    .line 15
    iget-object v2, p0, Lokio/o;->a:[B

    .line 17
    array-length v3, v2

    .line 18
    if-ne v0, v3, :cond_1

    .line 20
    array-length v0, v2

    .line 21
    invoke-virtual {p1, v1, v2, v1, v0}, Lokio/o;->S(I[BII)Z

    .line 24
    move-result p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    :goto_0
    const/4 p1, 0x1

    .line 28
    return p1

    .line 29
    :cond_1
    return v1
.end method

.method public f(Lokio/o;)I
    .locals 9
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lokio/o;->s()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 13
    move-result v1

    .line 14
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 17
    move-result v2

    .line 18
    const/4 v3, 0x0

    .line 19
    move v4, v3

    .line 20
    :goto_0
    const/4 v5, -0x1

    .line 21
    const/4 v6, 0x1

    .line 22
    if-ge v4, v2, :cond_2

    .line 24
    invoke-virtual {p0, v4}, Lokio/o;->G(I)B

    .line 27
    move-result v7

    .line 28
    and-int/lit16 v7, v7, 0xff

    .line 30
    invoke-virtual {p1, v4}, Lokio/o;->G(I)B

    .line 33
    move-result v8

    .line 34
    and-int/lit16 v8, v8, 0xff

    .line 36
    if-ne v7, v8, :cond_0

    .line 38
    add-int/lit8 v4, v4, 0x1

    .line 40
    goto :goto_0

    .line 41
    :cond_0
    if-ge v7, v8, :cond_1

    .line 43
    return v5

    .line 44
    :cond_1
    return v6

    .line 45
    :cond_2
    if-ne v0, v1, :cond_3

    .line 47
    return v3

    .line 48
    :cond_3
    if-ge v0, v1, :cond_4

    .line 50
    return v5

    .line 51
    :cond_4
    return v6
.end method

.method public f0(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 2
    .param p1    # Ljava/nio/charset/Charset;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "charset"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    new-instance v0, Ljava/lang/String;

    .line 8
    iget-object v1, p0, Lokio/o;->a:[B

    .line 10
    invoke-direct {v0, v1, p1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 13
    return-object v0
.end method

.method public g(I[BII)V
    .locals 1
    .param p2    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "target"

    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokio/o;->a:[B

    .line 8
    add-int/2addr p4, p1

    .line 9
    invoke-static {v0, p2, p3, p1, p4}, Lkotlin/collections/ArraysKt;->v0([B[BIII)[B

    .line 12
    return-void
.end method

.method public final g0()Lokio/o;
    .locals 3
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, v2, v2, v0, v1}, Lokio/o;->j0(Lokio/o;IIILjava/lang/Object;)Lokio/o;

    .line 7
    move-result-object v0

    .line 8
    return-object v0
.end method

.method public final h0(I)Lokio/o;
    .locals 3
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    const/4 v1, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    invoke-static {p0, p1, v2, v0, v1}, Lokio/o;->j0(Lokio/o;IIILjava/lang/Object;)Lokio/o;

    .line 7
    move-result-object p1

    .line 8
    return-object p1
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lokio/o;->b:I

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return v0

    .line 6
    :cond_0
    iget-object v0, p0, Lokio/o;->a:[B

    .line 8
    invoke-static {v0}, Ljava/util/Arrays;->hashCode([B)I

    .line 11
    move-result v0

    .line 12
    iput v0, p0, Lokio/o;->b:I

    .line 14
    return v0
.end method

.method public i0(II)Lokio/o;
    .locals 2
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p2}, Lokio/i;->l(Lokio/o;I)I

    .line 4
    move-result p2

    .line 5
    if-ltz p1, :cond_3

    .line 7
    iget-object v0, p0, Lokio/o;->a:[B

    .line 9
    array-length v1, v0

    .line 10
    if-gt p2, v1, :cond_2

    .line 12
    sub-int v1, p2, p1

    .line 14
    if-ltz v1, :cond_1

    .line 16
    if-nez p1, :cond_0

    .line 18
    array-length v1, v0

    .line 19
    if-ne p2, v1, :cond_0

    .line 21
    return-object p0

    .line 22
    :cond_0
    new-instance v1, Lokio/o;

    .line 24
    invoke-static {v0, p1, p2}, Lkotlin/collections/ArraysKt;->f1([BII)[B

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v1, p1}, Lokio/o;-><init>([B)V

    .line 31
    return-object v1

    .line 32
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 34
    const-string p2, "endIndex < beginIndex"

    .line 36
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    throw p1

    .line 40
    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    .line 42
    const-string p2, "endIndex > length("

    .line 44
    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 47
    iget-object p2, p0, Lokio/o;->a:[B

    .line 49
    array-length p2, p2

    .line 50
    const/16 v0, 0x29

    .line 52
    invoke-static {p1, p2, v0}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 55
    move-result-object p1

    .line 56
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 58
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 61
    move-result-object p1

    .line 62
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p2

    .line 66
    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 68
    const-string p2, "beginIndex < 0"

    .line 70
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 73
    throw p1
.end method

.method public k(Ljava/lang/String;)Lokio/o;
    .locals 3
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "algorithm"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    .line 9
    move-result-object p1

    .line 10
    iget-object v0, p0, Lokio/o;->a:[B

    .line 12
    invoke-virtual {p0}, Lokio/o;->s()I

    .line 15
    move-result v1

    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-virtual {p1, v0, v2, v1}, Ljava/security/MessageDigest;->update([BII)V

    .line 20
    invoke-virtual {p1}, Ljava/security/MessageDigest;->digest()[B

    .line 23
    move-result-object p1

    .line 24
    new-instance v0, Lokio/o;

    .line 26
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 29
    invoke-direct {v0, p1}, Lokio/o;-><init>([B)V

    .line 32
    return-object v0
.end method

.method public k0()Lokio/o;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lokio/o;->a:[B

    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_5

    .line 7
    aget-byte v2, v1, v0

    .line 9
    const/16 v3, 0x41

    .line 11
    if-lt v2, v3, :cond_4

    .line 13
    const/16 v4, 0x5a

    .line 15
    if-le v2, v4, :cond_0

    .line 17
    goto :goto_3

    .line 18
    :cond_0
    array-length v5, v1

    .line 19
    invoke-static {v1, v5}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 22
    move-result-object v1

    .line 23
    const-string v5, "copyOf(...)"

    .line 25
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    add-int/lit8 v5, v0, 0x1

    .line 30
    add-int/lit8 v2, v2, 0x20

    .line 32
    int-to-byte v2, v2

    .line 33
    aput-byte v2, v1, v0

    .line 35
    :goto_1
    array-length v0, v1

    .line 36
    if-ge v5, v0, :cond_3

    .line 38
    aget-byte v0, v1, v5

    .line 40
    if-lt v0, v3, :cond_2

    .line 42
    if-le v0, v4, :cond_1

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    add-int/lit8 v0, v0, 0x20

    .line 47
    int-to-byte v0, v0

    .line 48
    aput-byte v0, v1, v5

    .line 50
    :cond_2
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    new-instance v0, Lokio/o;

    .line 55
    invoke-direct {v0, v1}, Lokio/o;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_4
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_5
    return-object p0
.end method

.method public final n(Lokio/o;)Z
    .locals 3
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "suffix"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lokio/o;->s()I

    .line 9
    move-result v0

    .line 10
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 13
    move-result v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 18
    move-result v1

    .line 19
    const/4 v2, 0x0

    .line 20
    invoke-virtual {p0, v0, p1, v2, v1}, Lokio/o;->R(ILokio/o;II)Z

    .line 23
    move-result p1

    .line 24
    return p1
.end method

.method public final o([B)Z
    .locals 3
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "suffix"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lokio/o;->s()I

    .line 9
    move-result v0

    .line 10
    array-length v1, p1

    .line 11
    sub-int/2addr v0, v1

    .line 12
    const/4 v1, 0x0

    .line 13
    array-length v2, p1

    .line 14
    invoke-virtual {p0, v0, p1, v1, v2}, Lokio/o;->S(I[BII)Z

    .line 17
    move-result p1

    .line 18
    return p1
.end method

.method public final p(I)B
    .locals 0
    .annotation build Lkotlin/jvm/JvmName;
        name = "getByte"
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lokio/o;->G(I)B

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public final q()[B
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    return-object v0
.end method

.method public q0()Lokio/o;
    .locals 6
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    iget-object v1, p0, Lokio/o;->a:[B

    .line 4
    array-length v2, v1

    .line 5
    if-ge v0, v2, :cond_5

    .line 7
    aget-byte v2, v1, v0

    .line 9
    const/16 v3, 0x61

    .line 11
    if-lt v2, v3, :cond_4

    .line 13
    const/16 v4, 0x7a

    .line 15
    if-le v2, v4, :cond_0

    .line 17
    goto :goto_3

    .line 18
    :cond_0
    array-length v5, v1

    .line 19
    invoke-static {v1, v5}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 22
    move-result-object v1

    .line 23
    const-string v5, "copyOf(...)"

    .line 25
    invoke-static {v1, v5}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 28
    add-int/lit8 v5, v0, 0x1

    .line 30
    add-int/lit8 v2, v2, -0x20

    .line 32
    int-to-byte v2, v2

    .line 33
    aput-byte v2, v1, v0

    .line 35
    :goto_1
    array-length v0, v1

    .line 36
    if-ge v5, v0, :cond_3

    .line 38
    aget-byte v0, v1, v5

    .line 40
    if-lt v0, v3, :cond_2

    .line 42
    if-le v0, v4, :cond_1

    .line 44
    goto :goto_2

    .line 45
    :cond_1
    add-int/lit8 v0, v0, -0x20

    .line 47
    int-to-byte v0, v0

    .line 48
    aput-byte v0, v1, v5

    .line 50
    :cond_2
    :goto_2
    add-int/lit8 v5, v5, 0x1

    .line 52
    goto :goto_1

    .line 53
    :cond_3
    new-instance v0, Lokio/o;

    .line 55
    invoke-direct {v0, v1}, Lokio/o;-><init>([B)V

    .line 58
    return-object v0

    .line 59
    :cond_4
    :goto_3
    add-int/lit8 v0, v0, 0x1

    .line 61
    goto :goto_0

    .line 62
    :cond_5
    return-object p0
.end method

.method public final r()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lokio/o;->b:I

    .line 3
    return v0
.end method

.method public r0()[B
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    array-length v1, v0

    .line 4
    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    .line 7
    move-result-object v0

    .line 8
    const-string v1, "copyOf(...)"

    .line 10
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    return-object v0
.end method

.method public s()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    array-length v0, v0

    .line 4
    return v0
.end method

.method public s0()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->c:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p0}, Lokio/o;->F()[B

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lokio/j1;->c([B)Ljava/lang/String;

    .line 12
    move-result-object v0

    .line 13
    iput-object v0, p0, Lokio/o;->c:Ljava/lang/String;

    .line 15
    :cond_0
    return-object v0
.end method

.method public final t()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->c:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public t0(Ljava/io/OutputStream;)V
    .locals 1
    .param p1    # Ljava/io/OutputStream;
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
    const-string v0, "out"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lokio/o;->a:[B

    .line 8
    invoke-virtual {p1, v0}, Ljava/io/OutputStream;->write([B)V

    .line 11
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 20
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lokio/o;->a:[B

    .line 5
    array-length v2, v1

    .line 6
    if-nez v2, :cond_0

    .line 8
    const-string v1, "[size=0]"

    .line 10
    return-object v1

    .line 11
    :cond_0
    const/16 v2, 0x40

    .line 13
    invoke-static {v1, v2}, Lokio/internal/c;->a([BI)I

    .line 16
    move-result v1

    .line 17
    const/4 v3, -0x1

    .line 18
    const-string v4, "\u2026]"

    .line 20
    const/4 v5, 0x0

    .line 21
    const-string v6, "[size="

    .line 23
    const/16 v7, 0x5d

    .line 25
    if-ne v1, v3, :cond_5

    .line 27
    iget-object v1, v0, Lokio/o;->a:[B

    .line 29
    array-length v1, v1

    .line 30
    if-gt v1, v2, :cond_1

    .line 32
    new-instance v1, Ljava/lang/StringBuilder;

    .line 34
    const-string v2, "[hex="

    .line 36
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 39
    invoke-virtual {v0}, Lokio/o;->u()Ljava/lang/String;

    .line 42
    move-result-object v2

    .line 43
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 46
    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    move-result-object v1

    .line 53
    return-object v1

    .line 54
    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    .line 56
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 59
    iget-object v3, v0, Lokio/o;->a:[B

    .line 61
    array-length v3, v3

    .line 62
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 65
    const-string v3, " hex="

    .line 67
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    invoke-static {v0, v2}, Lokio/i;->l(Lokio/o;I)I

    .line 73
    move-result v2

    .line 74
    iget-object v3, v0, Lokio/o;->a:[B

    .line 76
    array-length v6, v3

    .line 77
    if-gt v2, v6, :cond_4

    .line 79
    if-ltz v2, :cond_3

    .line 81
    array-length v6, v3

    .line 82
    if-ne v2, v6, :cond_2

    .line 84
    move-object v6, v0

    .line 85
    goto :goto_0

    .line 86
    :cond_2
    new-instance v6, Lokio/o;

    .line 88
    invoke-static {v3, v5, v2}, Lkotlin/collections/ArraysKt;->f1([BII)[B

    .line 91
    move-result-object v2

    .line 92
    invoke-direct {v6, v2}, Lokio/o;-><init>([B)V

    .line 95
    :goto_0
    invoke-virtual {v6}, Lokio/o;->u()Ljava/lang/String;

    .line 98
    move-result-object v2

    .line 99
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 102
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 105
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 108
    move-result-object v1

    .line 109
    return-object v1

    .line 110
    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 112
    const-string v2, "endIndex < beginIndex"

    .line 114
    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 117
    throw v1

    .line 118
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 120
    const-string v2, "endIndex > length("

    .line 122
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 125
    iget-object v2, v0, Lokio/o;->a:[B

    .line 127
    array-length v2, v2

    .line 128
    const/16 v3, 0x29

    .line 130
    invoke-static {v1, v2, v3}, Landroidx/collection/j0;->a(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    .line 133
    move-result-object v1

    .line 134
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 136
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 139
    move-result-object v1

    .line 140
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 143
    throw v2

    .line 144
    :cond_5
    invoke-virtual {v0}, Lokio/o;->s0()Ljava/lang/String;

    .line 147
    move-result-object v2

    .line 148
    invoke-virtual {v2, v5, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 151
    move-result-object v8

    .line 152
    const-string v3, "substring(...)"

    .line 154
    invoke-static {v8, v3}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 157
    const-string v10, "\\\\"

    .line 159
    const/4 v11, 0x0

    .line 160
    const-string v9, "\\"

    .line 162
    const/4 v12, 0x4

    .line 163
    const/4 v13, 0x0

    .line 164
    invoke-static/range {v8 .. v13}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 167
    move-result-object v14

    .line 168
    const-string v16, "\\n"

    .line 170
    const/16 v17, 0x0

    .line 172
    const-string v15, "\n"

    .line 174
    const/16 v18, 0x4

    .line 176
    const/16 v19, 0x0

    .line 178
    invoke-static/range {v14 .. v19}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 181
    move-result-object v8

    .line 182
    const-string v10, "\\r"

    .line 184
    const-string v9, "\r"

    .line 186
    invoke-static/range {v8 .. v13}, Lkotlin/text/StringsKt;->z2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    .line 189
    move-result-object v3

    .line 190
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 193
    move-result v2

    .line 194
    if-ge v1, v2, :cond_6

    .line 196
    new-instance v1, Ljava/lang/StringBuilder;

    .line 198
    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 201
    iget-object v2, v0, Lokio/o;->a:[B

    .line 203
    array-length v2, v2

    .line 204
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 207
    const-string v2, " text="

    .line 209
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 212
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 218
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 221
    move-result-object v1

    .line 222
    return-object v1

    .line 223
    :cond_6
    const-string v1, "[text="

    .line 225
    invoke-static {v1, v3, v7}, La0/c;->a(Ljava/lang/String;Ljava/lang/String;C)Ljava/lang/String;

    .line 228
    move-result-object v1

    .line 229
    return-object v1
.end method

.method public u()Ljava/lang/String;
    .locals 9
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/o;->a:[B

    .line 3
    array-length v1, v0

    .line 4
    mul-int/lit8 v1, v1, 0x2

    .line 6
    new-array v1, v1, [C

    .line 8
    array-length v2, v0

    .line 9
    const/4 v3, 0x0

    .line 10
    move v4, v3

    .line 11
    :goto_0
    if-ge v3, v2, :cond_0

    .line 13
    aget-byte v5, v0, v3

    .line 15
    add-int/lit8 v6, v4, 0x1

    .line 17
    invoke-static {}, Lokio/internal/c;->J()[C

    .line 20
    move-result-object v7

    .line 21
    shr-int/lit8 v8, v5, 0x4

    .line 23
    and-int/lit8 v8, v8, 0xf

    .line 25
    aget-char v7, v7, v8

    .line 27
    aput-char v7, v1, v4

    .line 29
    add-int/lit8 v4, v4, 0x2

    .line 31
    invoke-static {}, Lokio/internal/c;->J()[C

    .line 34
    move-result-object v7

    .line 35
    and-int/lit8 v5, v5, 0xf

    .line 37
    aget-char v5, v7, v5

    .line 39
    aput-char v5, v1, v6

    .line 41
    add-int/lit8 v3, v3, 0x1

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    invoke-static {v1}, Lkotlin/text/StringsKt;->L1([C)Ljava/lang/String;

    .line 47
    move-result-object v0

    .line 48
    return-object v0
.end method

.method public u0(Lokio/l;II)V
    .locals 1
    .param p1    # Lokio/l;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "buffer"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-static {p0, p1, p2, p3}, Lokio/internal/c;->H(Lokio/o;Lokio/l;II)V

    .line 9
    return-void
.end method

.method public v(Ljava/lang/String;Lokio/o;)Lokio/o;
    .locals 2
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "algorithm"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "key"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    :try_start_0
    invoke-static {p1}, Ljavax/crypto/Mac;->getInstance(Ljava/lang/String;)Ljavax/crypto/Mac;

    .line 14
    move-result-object v0

    .line 15
    new-instance v1, Ljavax/crypto/spec/SecretKeySpec;

    .line 17
    invoke-virtual {p2}, Lokio/o;->r0()[B

    .line 20
    move-result-object p2

    .line 21
    invoke-direct {v1, p2, p1}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    .line 24
    invoke-virtual {v0, v1}, Ljavax/crypto/Mac;->init(Ljava/security/Key;)V

    .line 27
    new-instance p1, Lokio/o;

    .line 29
    iget-object p2, p0, Lokio/o;->a:[B

    .line 31
    invoke-virtual {v0, p2}, Ljavax/crypto/Mac;->doFinal([B)[B

    .line 34
    move-result-object p2

    .line 35
    const-string v0, "doFinal(...)"

    .line 37
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    invoke-direct {p1, p2}, Lokio/o;-><init>([B)V
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 43
    return-object p1

    .line 44
    :catch_0
    move-exception p1

    .line 45
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 47
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 50
    throw p2
.end method

.method public w(Lokio/o;)Lokio/o;
    .locals 1
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "HmacSHA1"

    .line 8
    invoke-virtual {p0, v0, p1}, Lokio/o;->v(Ljava/lang/String;Lokio/o;)Lokio/o;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public x(Lokio/o;)Lokio/o;
    .locals 1
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "HmacSHA256"

    .line 8
    invoke-virtual {p0, v0, p1}, Lokio/o;->v(Ljava/lang/String;Lokio/o;)Lokio/o;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public y(Lokio/o;)Lokio/o;
    .locals 1
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "key"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "HmacSHA512"

    .line 8
    invoke-virtual {p0, v0, p1}, Lokio/o;->v(Ljava/lang/String;Lokio/o;)Lokio/o;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public final z(Lokio/o;)I
    .locals 3
    .param p1    # Lokio/o;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lkotlin/jvm/JvmOverloads;
    .end annotation

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const/4 v0, 0x2

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x0

    .line 9
    invoke-static {p0, p1, v2, v0, v1}, Lokio/o;->D(Lokio/o;Lokio/o;IILjava/lang/Object;)I

    .line 12
    move-result p1

    .line 13
    return p1
.end method
