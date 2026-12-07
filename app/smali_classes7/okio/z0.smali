.class public final Lokio/z0;
.super Lokio/o;
.source "SegmentedByteString.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n+ 2 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n63#2,12:141\n63#2,12:153\n104#2,2:165\n106#2,26:168\n135#2,5:194\n142#2:199\n145#2,3:200\n63#2,8:203\n148#2,8:211\n71#2,4:219\n156#2:223\n63#2,12:224\n160#2:236\n85#2,10:237\n161#2,9:247\n95#2,4:256\n170#2,2:260\n179#2,4:262\n85#2,10:266\n183#2,3:276\n95#2,4:279\n186#2:283\n195#2,8:284\n85#2,10:292\n203#2,3:302\n95#2,4:305\n206#2:309\n215#2,5:310\n85#2,10:315\n220#2,3:325\n95#2,4:328\n223#2:332\n226#2,4:333\n234#2,6:337\n63#2,8:343\n240#2,7:351\n71#2,4:358\n247#2,2:362\n1#3:167\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n*L\n54#1:141,12\n66#1:153,12\n78#1:165,2\n78#1:168,26\n80#1:194,5\n82#1:199\n84#1:200,3\n84#1:203,8\n84#1:211,8\n84#1:219,4\n84#1:223\n90#1:224,12\n96#1:236\n96#1:237,10\n96#1:247,9\n96#1:256,4\n96#1:260,2\n103#1:262,4\n103#1:266,10\n103#1:276,3\n103#1:279,4\n103#1:283\n110#1:284,8\n110#1:292,10\n110#1:302,3\n110#1:305,4\n110#1:309\n117#1:310,5\n117#1:315,10\n117#1:325,3\n117#1:328,4\n117#1:332\n131#1:333,4\n133#1:337,6\n133#1:343,8\n133#1:351,7\n133#1:358,4\n133#1:362,2\n78#1:167\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000e\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0010\u0005\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0002\u0008\r\n\u0002\u0010\u0000\n\u0002\u0008\u000c\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0008\u0000\u0012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u000f\u0010\t\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\u0001H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\nJ\u0017\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0010H\u0010\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u0001H\u0010\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u0014J\u001f\u0010\"\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u001fH\u0010\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u00020\u001fH\u0010\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016\u00a2\u0006\u0004\u0008-\u0010.J\u0017\u00102\u001a\u0002012\u0006\u00100\u001a\u00020/H\u0016\u00a2\u0006\u0004\u00082\u00103J\'\u00108\u001a\u0002012\u0006\u00105\u001a\u0002042\u0006\u00106\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001fH\u0010\u00a2\u0006\u0004\u00088\u00109J/\u0010=\u001a\u00020<2\u0006\u00106\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u00012\u0006\u0010;\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008=\u0010>J/\u0010?\u001a\u00020<2\u0006\u00106\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008?\u0010@J/\u0010C\u001a\u0002012\u0006\u00106\u001a\u00020\u001f2\u0006\u0010A\u001a\u00020\u00032\u0006\u0010B\u001a\u00020\u001f2\u0006\u00107\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008C\u0010DJ\u001f\u0010F\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008F\u0010GJ\u001f\u0010H\u001a\u00020\u001f2\u0006\u0010:\u001a\u00020\u00032\u0006\u0010E\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008H\u0010GJ\u000f\u0010I\u001a\u00020\u0003H\u0010\u00a2\u0006\u0004\u0008I\u0010+J\u001a\u0010K\u001a\u00020<2\u0008\u0010:\u001a\u0004\u0018\u00010JH\u0096\u0002\u00a2\u0006\u0004\u0008K\u0010LJ\u000f\u0010M\u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008M\u0010)J\u000f\u0010N\u001a\u00020\u0010H\u0016\u00a2\u0006\u0004\u0008N\u0010\u0014R \u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008C\u0010O\u001a\u0004\u0008P\u0010QR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008R\u0010S\u001a\u0004\u0008T\u0010U\u00a8\u0006V"
    }
    d2 = {
        "Lokio/z0;",
        "Lokio/o;",
        "",
        "",
        "segments",
        "",
        "directory",
        "<init>",
        "([[B[I)V",
        "z0",
        "()Lokio/o;",
        "Ljava/lang/Object;",
        "A0",
        "()Ljava/lang/Object;",
        "Ljava/nio/charset/Charset;",
        "charset",
        "",
        "f0",
        "(Ljava/nio/charset/Charset;)Ljava/lang/String;",
        "d",
        "()Ljava/lang/String;",
        "u",
        "k0",
        "q0",
        "algorithm",
        "k",
        "(Ljava/lang/String;)Lokio/o;",
        "key",
        "v",
        "(Ljava/lang/String;Lokio/o;)Lokio/o;",
        "e",
        "",
        "beginIndex",
        "endIndex",
        "i0",
        "(II)Lokio/o;",
        "pos",
        "",
        "G",
        "(I)B",
        "s",
        "()I",
        "r0",
        "()[B",
        "Ljava/nio/ByteBuffer;",
        "c",
        "()Ljava/nio/ByteBuffer;",
        "Ljava/io/OutputStream;",
        "out",
        "",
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
        "fromIndex",
        "C",
        "([BI)I",
        "K",
        "F",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "hashCode",
        "toString",
        "[[B",
        "y0",
        "()[[B",
        "h",
        "[I",
        "x0",
        "()[I",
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
        "SMAP\nSegmentedByteString.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n+ 2 SegmentedByteString.kt\nokio/internal/-SegmentedByteString\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,140:1\n63#2,12:141\n63#2,12:153\n104#2,2:165\n106#2,26:168\n135#2,5:194\n142#2:199\n145#2,3:200\n63#2,8:203\n148#2,8:211\n71#2,4:219\n156#2:223\n63#2,12:224\n160#2:236\n85#2,10:237\n161#2,9:247\n95#2,4:256\n170#2,2:260\n179#2,4:262\n85#2,10:266\n183#2,3:276\n95#2,4:279\n186#2:283\n195#2,8:284\n85#2,10:292\n203#2,3:302\n95#2,4:305\n206#2:309\n215#2,5:310\n85#2,10:315\n220#2,3:325\n95#2,4:328\n223#2:332\n226#2,4:333\n234#2,6:337\n63#2,8:343\n240#2,7:351\n71#2,4:358\n247#2,2:362\n1#3:167\n*S KotlinDebug\n*F\n+ 1 SegmentedByteString.kt\nokio/SegmentedByteString\n*L\n54#1:141,12\n66#1:153,12\n78#1:165,2\n78#1:168,26\n80#1:194,5\n82#1:199\n84#1:200,3\n84#1:203,8\n84#1:211,8\n84#1:219,4\n84#1:223\n90#1:224,12\n96#1:236\n96#1:237,10\n96#1:247,9\n96#1:256,4\n96#1:260,2\n103#1:262,4\n103#1:266,10\n103#1:276,3\n103#1:279,4\n103#1:283\n110#1:284,8\n110#1:292,10\n110#1:302,3\n110#1:305,4\n110#1:309\n117#1:310,5\n117#1:315,10\n117#1:325,3\n117#1:328,4\n117#1:332\n131#1:333,4\n133#1:337,6\n133#1:343,8\n133#1:351,7\n133#1:358,4\n133#1:362,2\n78#1:167\n*E\n"
    }
.end annotation


# instance fields
.field private final transient g:[[B
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final transient h:[I
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>([[B[I)V
    .locals 1
    .param p1    # [[B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "segments"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "directory"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Lokio/o;->f:Lokio/o;

    .line 13
    invoke-virtual {v0}, Lokio/o;->q()[B

    .line 16
    move-result-object v0

    .line 17
    invoke-direct {p0, v0}, Lokio/o;-><init>([B)V

    .line 20
    iput-object p1, p0, Lokio/z0;->g:[[B

    .line 22
    iput-object p2, p0, Lokio/z0;->h:[I

    .line 24
    return-void
.end method

.method private final A0()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private final z0()Lokio/o;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lokio/o;

    .line 3
    invoke-virtual {p0}, Lokio/z0;->r0()[B

    .line 6
    move-result-object v1

    .line 7
    invoke-direct {v0, v1}, Lokio/o;-><init>([B)V

    .line 10
    return-object v0
.end method


# virtual methods
.method public C([BI)I
    .locals 1
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1, p2}, Lokio/o;->C([BI)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public F()[B
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/z0;->r0()[B

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public G(I)B
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lokio/z0;->h:[I

    .line 3
    iget-object v1, p0, Lokio/z0;->g:[[B

    .line 5
    array-length v1, v1

    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 8
    aget v0, v0, v1

    .line 10
    int-to-long v1, v0

    .line 11
    int-to-long v3, p1

    .line 12
    const-wide/16 v5, 0x1

    .line 14
    invoke-static/range {v1 .. v6}, Lokio/i;->e(JJJ)V

    .line 17
    invoke-static {p0, p1}, Lokio/internal/h;->n(Lokio/z0;I)I

    .line 20
    move-result v0

    .line 21
    if-nez v0, :cond_0

    .line 23
    const/4 v1, 0x0

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    iget-object v1, p0, Lokio/z0;->h:[I

    .line 27
    add-int/lit8 v2, v0, -0x1

    .line 29
    aget v1, v1, v2

    .line 31
    :goto_0
    iget-object v2, p0, Lokio/z0;->h:[I

    .line 33
    iget-object v3, p0, Lokio/z0;->g:[[B

    .line 35
    array-length v4, v3

    .line 36
    add-int/2addr v4, v0

    .line 37
    aget v2, v2, v4

    .line 39
    aget-object v0, v3, v0

    .line 41
    sub-int/2addr p1, v1

    .line 42
    add-int/2addr p1, v2

    .line 43
    aget-byte p1, v0, p1

    .line 45
    return p1
.end method

.method public K([BI)I
    .locals 1
    .param p1    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "other"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1, p2}, Lokio/o;->K([BI)I

    .line 13
    move-result p1

    .line 14
    return p1
.end method

.method public R(ILokio/o;II)Z
    .locals 6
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
    const/4 v0, 0x0

    .line 7
    if-ltz p1, :cond_4

    .line 9
    invoke-virtual {p0}, Lokio/z0;->s()I

    .line 12
    move-result v1

    .line 13
    sub-int/2addr v1, p4

    .line 14
    if-le p1, v1, :cond_0

    .line 16
    goto :goto_2

    .line 17
    :cond_0
    add-int/2addr p4, p1

    .line 18
    invoke-static {p0, p1}, Lokio/internal/h;->n(Lokio/z0;I)I

    .line 21
    move-result v1

    .line 22
    :goto_0
    if-ge p1, p4, :cond_3

    .line 24
    if-nez v1, :cond_1

    .line 26
    move v2, v0

    .line 27
    goto :goto_1

    .line 28
    :cond_1
    iget-object v2, p0, Lokio/z0;->h:[I

    .line 30
    add-int/lit8 v3, v1, -0x1

    .line 32
    aget v2, v2, v3

    .line 34
    :goto_1
    iget-object v3, p0, Lokio/z0;->h:[I

    .line 36
    aget v4, v3, v1

    .line 38
    sub-int/2addr v4, v2

    .line 39
    iget-object v5, p0, Lokio/z0;->g:[[B

    .line 41
    array-length v5, v5

    .line 42
    add-int/2addr v5, v1

    .line 43
    aget v3, v3, v5

    .line 45
    add-int/2addr v4, v2

    .line 46
    invoke-static {p4, v4}, Ljava/lang/Math;->min(II)I

    .line 49
    move-result v4

    .line 50
    sub-int/2addr v4, p1

    .line 51
    sub-int v2, p1, v2

    .line 53
    add-int/2addr v2, v3

    .line 54
    iget-object v3, p0, Lokio/z0;->g:[[B

    .line 56
    aget-object v3, v3, v1

    .line 58
    invoke-virtual {p2, p3, v3, v2, v4}, Lokio/o;->S(I[BII)Z

    .line 61
    move-result v2

    .line 62
    if-nez v2, :cond_2

    .line 64
    goto :goto_2

    .line 65
    :cond_2
    add-int/2addr p3, v4

    .line 66
    add-int/2addr p1, v4

    .line 67
    add-int/lit8 v1, v1, 0x1

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    const/4 p1, 0x1

    .line 71
    return p1

    .line 72
    :cond_4
    :goto_2
    return v0
.end method

.method public S(I[BII)Z
    .locals 6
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
    const/4 v0, 0x0

    .line 7
    if-ltz p1, :cond_4

    .line 9
    invoke-virtual {p0}, Lokio/z0;->s()I

    .line 12
    move-result v1

    .line 13
    sub-int/2addr v1, p4

    .line 14
    if-gt p1, v1, :cond_4

    .line 16
    if-ltz p3, :cond_4

    .line 18
    array-length v1, p2

    .line 19
    sub-int/2addr v1, p4

    .line 20
    if-le p3, v1, :cond_0

    .line 22
    goto :goto_2

    .line 23
    :cond_0
    add-int/2addr p4, p1

    .line 24
    invoke-static {p0, p1}, Lokio/internal/h;->n(Lokio/z0;I)I

    .line 27
    move-result v1

    .line 28
    :goto_0
    if-ge p1, p4, :cond_3

    .line 30
    if-nez v1, :cond_1

    .line 32
    move v2, v0

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v2, p0, Lokio/z0;->h:[I

    .line 36
    add-int/lit8 v3, v1, -0x1

    .line 38
    aget v2, v2, v3

    .line 40
    :goto_1
    iget-object v3, p0, Lokio/z0;->h:[I

    .line 42
    aget v4, v3, v1

    .line 44
    sub-int/2addr v4, v2

    .line 45
    iget-object v5, p0, Lokio/z0;->g:[[B

    .line 47
    array-length v5, v5

    .line 48
    add-int/2addr v5, v1

    .line 49
    aget v3, v3, v5

    .line 51
    add-int/2addr v4, v2

    .line 52
    invoke-static {p4, v4}, Ljava/lang/Math;->min(II)I

    .line 55
    move-result v4

    .line 56
    sub-int/2addr v4, p1

    .line 57
    sub-int v2, p1, v2

    .line 59
    add-int/2addr v2, v3

    .line 60
    iget-object v3, p0, Lokio/z0;->g:[[B

    .line 62
    aget-object v3, v3, v1

    .line 64
    invoke-static {v3, v2, p2, p3, v4}, Lokio/i;->d([BI[BII)Z

    .line 67
    move-result v2

    .line 68
    if-nez v2, :cond_2

    .line 70
    return v0

    .line 71
    :cond_2
    add-int/2addr p3, v4

    .line 72
    add-int/2addr p1, v4

    .line 73
    add-int/lit8 v1, v1, 0x1

    .line 75
    goto :goto_0

    .line 76
    :cond_3
    const/4 p1, 0x1

    .line 77
    return p1

    .line 78
    :cond_4
    :goto_2
    return v0
.end method

.method public c()Ljava/nio/ByteBuffer;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/z0;->r0()[B

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 12
    move-result-object v0

    .line 13
    const-string v1, "asReadOnlyBuffer(...)"

    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    return-object v0
.end method

.method public d()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lokio/o;->d()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public e()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lokio/o;->e()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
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
    const/4 v0, 0x1

    .line 2
    if-ne p1, p0, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lokio/o;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lokio/o;

    .line 12
    invoke-virtual {p1}, Lokio/o;->s()I

    .line 15
    move-result v1

    .line 16
    invoke-virtual {p0}, Lokio/z0;->s()I

    .line 19
    move-result v3

    .line 20
    if-ne v1, v3, :cond_1

    .line 22
    invoke-virtual {p0}, Lokio/z0;->s()I

    .line 25
    move-result v1

    .line 26
    invoke-virtual {p0, v2, p1, v2, v1}, Lokio/z0;->R(ILokio/o;II)Z

    .line 29
    move-result p1

    .line 30
    if-eqz p1, :cond_1

    .line 32
    return v0

    .line 33
    :cond_1
    return v2
.end method

.method public f0(Ljava/nio/charset/Charset;)Ljava/lang/String;
    .locals 1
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
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 9
    move-result-object v0

    .line 10
    invoke-virtual {v0, p1}, Lokio/o;->f0(Ljava/nio/charset/Charset;)Ljava/lang/String;

    .line 13
    move-result-object p1

    .line 14
    return-object p1
.end method

.method public g(I[BII)V
    .locals 11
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
    invoke-virtual {p0}, Lokio/z0;->s()I

    .line 9
    move-result v0

    .line 10
    int-to-long v1, v0

    .line 11
    int-to-long v3, p1

    .line 12
    int-to-long v5, p4

    .line 13
    invoke-static/range {v1 .. v6}, Lokio/i;->e(JJJ)V

    .line 16
    array-length v0, p2

    .line 17
    int-to-long v0, v0

    .line 18
    int-to-long v7, p3

    .line 19
    move-wide v9, v5

    .line 20
    move-wide v5, v0

    .line 21
    invoke-static/range {v5 .. v10}, Lokio/i;->e(JJJ)V

    .line 24
    add-int/2addr p4, p1

    .line 25
    invoke-static {p0, p1}, Lokio/internal/h;->n(Lokio/z0;I)I

    .line 28
    move-result v0

    .line 29
    :goto_0
    if-ge p1, p4, :cond_1

    .line 31
    if-nez v0, :cond_0

    .line 33
    const/4 v1, 0x0

    .line 34
    goto :goto_1

    .line 35
    :cond_0
    iget-object v1, p0, Lokio/z0;->h:[I

    .line 37
    add-int/lit8 v2, v0, -0x1

    .line 39
    aget v1, v1, v2

    .line 41
    :goto_1
    iget-object v2, p0, Lokio/z0;->h:[I

    .line 43
    aget v3, v2, v0

    .line 45
    sub-int/2addr v3, v1

    .line 46
    iget-object v4, p0, Lokio/z0;->g:[[B

    .line 48
    array-length v4, v4

    .line 49
    add-int/2addr v4, v0

    .line 50
    aget v2, v2, v4

    .line 52
    add-int/2addr v3, v1

    .line 53
    invoke-static {p4, v3}, Ljava/lang/Math;->min(II)I

    .line 56
    move-result v3

    .line 57
    sub-int/2addr v3, p1

    .line 58
    sub-int v1, p1, v1

    .line 60
    add-int/2addr v1, v2

    .line 61
    iget-object v2, p0, Lokio/z0;->g:[[B

    .line 63
    aget-object v2, v2, v0

    .line 65
    add-int v4, v1, v3

    .line 67
    invoke-static {v2, p2, p3, v1, v4}, Lkotlin/collections/ArraysKt;->v0([B[BIII)[B

    .line 70
    add-int/2addr p3, v3

    .line 71
    add-int/2addr p1, v3

    .line 72
    add-int/lit8 v0, v0, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_1
    return-void
.end method

.method public hashCode()I
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/o;->r()I

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    return v0

    .line 8
    :cond_0
    iget-object v0, p0, Lokio/z0;->g:[[B

    .line 10
    array-length v0, v0

    .line 11
    const/4 v1, 0x0

    .line 12
    const/4 v2, 0x1

    .line 13
    move v3, v2

    .line 14
    move v2, v1

    .line 15
    :goto_0
    if-ge v1, v0, :cond_2

    .line 17
    iget-object v4, p0, Lokio/z0;->h:[I

    .line 19
    add-int v5, v0, v1

    .line 21
    aget v5, v4, v5

    .line 23
    aget v4, v4, v1

    .line 25
    iget-object v6, p0, Lokio/z0;->g:[[B

    .line 27
    aget-object v6, v6, v1

    .line 29
    sub-int v2, v4, v2

    .line 31
    add-int/2addr v2, v5

    .line 32
    :goto_1
    if-ge v5, v2, :cond_1

    .line 34
    mul-int/lit8 v3, v3, 0x1f

    .line 36
    aget-byte v7, v6, v5

    .line 38
    add-int/2addr v3, v7

    .line 39
    add-int/lit8 v5, v5, 0x1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 44
    move v2, v4

    .line 45
    goto :goto_0

    .line 46
    :cond_2
    invoke-virtual {p0, v3}, Lokio/o;->V(I)V

    .line 49
    return v3
.end method

.method public i0(II)Lokio/o;
    .locals 10
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p2}, Lokio/i;->l(Lokio/o;I)I

    .line 4
    move-result p2

    .line 5
    if-ltz p1, :cond_6

    .line 7
    invoke-virtual {p0}, Lokio/z0;->s()I

    .line 10
    move-result v0

    .line 11
    const-string v1, "endIndex="

    .line 13
    if-gt p2, v0, :cond_5

    .line 15
    sub-int v0, p2, p1

    .line 17
    if-ltz v0, :cond_4

    .line 19
    if-nez p1, :cond_0

    .line 21
    invoke-virtual {p0}, Lokio/z0;->s()I

    .line 24
    move-result v1

    .line 25
    if-ne p2, v1, :cond_0

    .line 27
    return-object p0

    .line 28
    :cond_0
    if-ne p1, p2, :cond_1

    .line 30
    sget-object p1, Lokio/o;->f:Lokio/o;

    .line 32
    return-object p1

    .line 33
    :cond_1
    invoke-static {p0, p1}, Lokio/internal/h;->n(Lokio/z0;I)I

    .line 36
    move-result v1

    .line 37
    add-int/lit8 p2, p2, -0x1

    .line 39
    invoke-static {p0, p2}, Lokio/internal/h;->n(Lokio/z0;I)I

    .line 42
    move-result p2

    .line 43
    iget-object v2, p0, Lokio/z0;->g:[[B

    .line 45
    add-int/lit8 v3, p2, 0x1

    .line 47
    invoke-static {v2, v1, v3}, Lkotlin/collections/ArraysKt;->l1([Ljava/lang/Object;II)[Ljava/lang/Object;

    .line 50
    move-result-object v2

    .line 51
    check-cast v2, [[B

    .line 53
    array-length v3, v2

    .line 54
    mul-int/lit8 v3, v3, 0x2

    .line 56
    new-array v3, v3, [I

    .line 58
    const/4 v4, 0x0

    .line 59
    if-gt v1, p2, :cond_2

    .line 61
    move v6, v1

    .line 62
    move v5, v4

    .line 63
    :goto_0
    iget-object v7, p0, Lokio/z0;->h:[I

    .line 65
    aget v7, v7, v6

    .line 67
    sub-int/2addr v7, p1

    .line 68
    invoke-static {v7, v0}, Ljava/lang/Math;->min(II)I

    .line 71
    move-result v7

    .line 72
    aput v7, v3, v5

    .line 74
    add-int/lit8 v7, v5, 0x1

    .line 76
    array-length v8, v2

    .line 77
    add-int/2addr v5, v8

    .line 78
    iget-object v8, p0, Lokio/z0;->h:[I

    .line 80
    iget-object v9, p0, Lokio/z0;->g:[[B

    .line 82
    array-length v9, v9

    .line 83
    add-int/2addr v9, v6

    .line 84
    aget v8, v8, v9

    .line 86
    aput v8, v3, v5

    .line 88
    if-eq v6, p2, :cond_2

    .line 90
    add-int/lit8 v6, v6, 0x1

    .line 92
    move v5, v7

    .line 93
    goto :goto_0

    .line 94
    :cond_2
    if-nez v1, :cond_3

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    iget-object p2, p0, Lokio/z0;->h:[I

    .line 99
    add-int/lit8 v1, v1, -0x1

    .line 101
    aget v4, p2, v1

    .line 103
    :goto_1
    array-length p2, v2

    .line 104
    aget v0, v3, p2

    .line 106
    sub-int/2addr p1, v4

    .line 107
    add-int/2addr p1, v0

    .line 108
    aput p1, v3, p2

    .line 110
    new-instance p1, Lokio/z0;

    .line 112
    invoke-direct {p1, v2, v3}, Lokio/z0;-><init>([[B[I)V

    .line 115
    return-object p1

    .line 116
    :cond_4
    const-string v0, " < beginIndex="

    .line 118
    invoke-static {v1, p2, v0, p1}, Landroidx/compose/foundation/text/input/j;->a(Ljava/lang/String;ILjava/lang/String;I)Ljava/lang/String;

    .line 121
    move-result-object p1

    .line 122
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 124
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 127
    move-result-object p1

    .line 128
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 131
    throw p2

    .line 132
    :cond_5
    const-string p1, " > length("

    .line 134
    invoke-static {v1, p2, p1}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    move-result-object p1

    .line 138
    invoke-virtual {p0}, Lokio/z0;->s()I

    .line 141
    move-result p2

    .line 142
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 145
    const/16 p2, 0x29

    .line 147
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 150
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 153
    move-result-object p1

    .line 154
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 156
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 159
    move-result-object p1

    .line 160
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 163
    throw p2

    .line 164
    :cond_6
    const-string p2, "beginIndex="

    .line 166
    const-string v0, " < 0"

    .line 168
    invoke-static {p2, p1, v0}, Landroidx/camera/camera2/internal/y4;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    .line 171
    move-result-object p1

    .line 172
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 174
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 177
    move-result-object p1

    .line 178
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 181
    throw p2
.end method

.method public k(Ljava/lang/String;)Lokio/o;
    .locals 6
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
    iget-object v0, p0, Lokio/z0;->g:[[B

    .line 12
    array-length v0, v0

    .line 13
    const/4 v1, 0x0

    .line 14
    move v2, v1

    .line 15
    :goto_0
    if-ge v1, v0, :cond_0

    .line 17
    iget-object v3, p0, Lokio/z0;->h:[I

    .line 19
    add-int v4, v0, v1

    .line 21
    aget v4, v3, v4

    .line 23
    aget v3, v3, v1

    .line 25
    iget-object v5, p0, Lokio/z0;->g:[[B

    .line 27
    aget-object v5, v5, v1

    .line 29
    sub-int v2, v3, v2

    .line 31
    invoke-virtual {p1, v5, v4, v2}, Ljava/security/MessageDigest;->update([BII)V

    .line 34
    add-int/lit8 v1, v1, 0x1

    .line 36
    move v2, v3

    .line 37
    goto :goto_0

    .line 38
    :cond_0
    invoke-virtual {p1}, Ljava/security/MessageDigest;->digest()[B

    .line 41
    move-result-object p1

    .line 42
    new-instance v0, Lokio/o;

    .line 44
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 47
    invoke-direct {v0, p1}, Lokio/o;-><init>([B)V

    .line 50
    return-object v0
.end method

.method public k0()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lokio/o;->k0()Lokio/o;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public q0()Lokio/o;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lokio/o;->q0()Lokio/o;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public r0()[B
    .locals 9
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lokio/z0;->s()I

    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [B

    .line 7
    iget-object v1, p0, Lokio/z0;->g:[[B

    .line 9
    array-length v1, v1

    .line 10
    const/4 v2, 0x0

    .line 11
    move v3, v2

    .line 12
    move v4, v3

    .line 13
    :goto_0
    if-ge v2, v1, :cond_0

    .line 15
    iget-object v5, p0, Lokio/z0;->h:[I

    .line 17
    add-int v6, v1, v2

    .line 19
    aget v6, v5, v6

    .line 21
    aget v5, v5, v2

    .line 23
    iget-object v7, p0, Lokio/z0;->g:[[B

    .line 25
    aget-object v7, v7, v2

    .line 27
    sub-int v3, v5, v3

    .line 29
    add-int v8, v6, v3

    .line 31
    invoke-static {v7, v0, v4, v6, v8}, Lkotlin/collections/ArraysKt;->v0([B[BIII)[B

    .line 34
    add-int/2addr v4, v3

    .line 35
    add-int/lit8 v2, v2, 0x1

    .line 37
    move v3, v5

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    return-object v0
.end method

.method public s()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lokio/z0;->h:[I

    .line 3
    iget-object v1, p0, Lokio/z0;->g:[[B

    .line 5
    array-length v1, v1

    .line 6
    add-int/lit8 v1, v1, -0x1

    .line 8
    aget v0, v0, v1

    .line 10
    return v0
.end method

.method public t0(Ljava/io/OutputStream;)V
    .locals 6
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
    iget-object v0, p0, Lokio/z0;->g:[[B

    .line 8
    array-length v0, v0

    .line 9
    const/4 v1, 0x0

    .line 10
    move v2, v1

    .line 11
    :goto_0
    if-ge v1, v0, :cond_0

    .line 13
    iget-object v3, p0, Lokio/z0;->h:[I

    .line 15
    add-int v4, v0, v1

    .line 17
    aget v4, v3, v4

    .line 19
    aget v3, v3, v1

    .line 21
    iget-object v5, p0, Lokio/z0;->g:[[B

    .line 23
    aget-object v5, v5, v1

    .line 25
    sub-int v2, v3, v2

    .line 27
    invoke-virtual {p1, v5, v4, v2}, Ljava/io/OutputStream;->write([BII)V

    .line 30
    add-int/lit8 v1, v1, 0x1

    .line 32
    move v2, v3

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lokio/o;->toString()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public u()Ljava/lang/String;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lokio/z0;->z0()Lokio/o;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Lokio/o;->u()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public u0(Lokio/l;II)V
    .locals 11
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
    add-int v0, p2, p3

    .line 8
    invoke-static {p0, p2}, Lokio/internal/h;->n(Lokio/z0;I)I

    .line 11
    move-result v1

    .line 12
    :goto_0
    if-ge p2, v0, :cond_2

    .line 14
    if-nez v1, :cond_0

    .line 16
    const/4 v2, 0x0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    iget-object v2, p0, Lokio/z0;->h:[I

    .line 20
    add-int/lit8 v3, v1, -0x1

    .line 22
    aget v2, v2, v3

    .line 24
    :goto_1
    iget-object v3, p0, Lokio/z0;->h:[I

    .line 26
    aget v4, v3, v1

    .line 28
    sub-int/2addr v4, v2

    .line 29
    iget-object v5, p0, Lokio/z0;->g:[[B

    .line 31
    array-length v5, v5

    .line 32
    add-int/2addr v5, v1

    .line 33
    aget v3, v3, v5

    .line 35
    add-int/2addr v4, v2

    .line 36
    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    .line 39
    move-result v4

    .line 40
    sub-int/2addr v4, p2

    .line 41
    sub-int v2, p2, v2

    .line 43
    add-int v7, v2, v3

    .line 45
    iget-object v2, p0, Lokio/z0;->g:[[B

    .line 47
    aget-object v6, v2, v1

    .line 49
    new-instance v5, Lokio/x0;

    .line 51
    add-int v8, v7, v4

    .line 53
    const/4 v9, 0x1

    .line 54
    const/4 v10, 0x0

    .line 55
    invoke-direct/range {v5 .. v10}, Lokio/x0;-><init>([BIIZZ)V

    .line 58
    iget-object v2, p1, Lokio/l;->a:Lokio/x0;

    .line 60
    if-nez v2, :cond_1

    .line 62
    iput-object v5, v5, Lokio/x0;->g:Lokio/x0;

    .line 64
    iput-object v5, v5, Lokio/x0;->f:Lokio/x0;

    .line 66
    iput-object v5, p1, Lokio/l;->a:Lokio/x0;

    .line 68
    goto :goto_2

    .line 69
    :cond_1
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 72
    iget-object v2, v2, Lokio/x0;->g:Lokio/x0;

    .line 74
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 77
    invoke-virtual {v2, v5}, Lokio/x0;->c(Lokio/x0;)Lokio/x0;

    .line 80
    :goto_2
    add-int/2addr p2, v4

    .line 81
    add-int/lit8 v1, v1, 0x1

    .line 83
    goto :goto_0

    .line 84
    :cond_2
    invoke-virtual {p1}, Lokio/l;->size()J

    .line 87
    move-result-wide v0

    .line 88
    int-to-long p2, p3

    .line 89
    add-long/2addr v0, p2

    .line 90
    invoke-virtual {p1, v0, v1}, Lokio/l;->a0(J)V

    .line 93
    return-void
.end method

.method public v(Ljava/lang/String;Lokio/o;)Lokio/o;
    .locals 5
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
    iget-object p1, p0, Lokio/z0;->g:[[B

    .line 29
    array-length p1, p1

    .line 30
    const/4 p2, 0x0

    .line 31
    move v1, p2

    .line 32
    :goto_0
    if-ge p2, p1, :cond_0

    .line 34
    iget-object v2, p0, Lokio/z0;->h:[I

    .line 36
    add-int v3, p1, p2

    .line 38
    aget v3, v2, v3

    .line 40
    aget v2, v2, p2

    .line 42
    iget-object v4, p0, Lokio/z0;->g:[[B

    .line 44
    aget-object v4, v4, p2

    .line 46
    sub-int v1, v2, v1

    .line 48
    invoke-virtual {v0, v4, v3, v1}, Ljavax/crypto/Mac;->update([BII)V

    .line 51
    add-int/lit8 p2, p2, 0x1

    .line 53
    move v1, v2

    .line 54
    goto :goto_0

    .line 55
    :catch_0
    move-exception p1

    .line 56
    goto :goto_1

    .line 57
    :cond_0
    new-instance p1, Lokio/o;

    .line 59
    invoke-virtual {v0}, Ljavax/crypto/Mac;->doFinal()[B

    .line 62
    move-result-object p2

    .line 63
    const-string v0, "doFinal(...)"

    .line 65
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 68
    invoke-direct {p1, p2}, Lokio/o;-><init>([B)V
    :try_end_0
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_0

    .line 71
    return-object p1

    .line 72
    :goto_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 74
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/Throwable;)V

    .line 77
    throw p2
.end method

.method public final x0()[I
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/z0;->h:[I

    .line 3
    return-object v0
.end method

.method public final y0()[[B
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/z0;->g:[[B

    .line 3
    return-object v0
.end method
