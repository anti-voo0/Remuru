.class public final Lokio/b0;
.super Ljava/lang/Object;
.source "GzipSource.kt"

# interfaces
.implements Lokio/c1;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nGzipSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 GzipSource.kt\nokio/-GzipSourceExtensions\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,222:1\n1#2:223\n62#3:224\n62#3:226\n62#3:228\n62#3:229\n62#3:230\n62#3:232\n62#3:234\n204#4:225\n204#4:227\n204#4:231\n204#4:233\n89#5:235\n*S KotlinDebug\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n*L\n103#1:224\n105#1:226\n117#1:228\n118#1:229\n120#1:230\n131#1:232\n142#1:234\n104#1:225\n115#1:227\n128#1:231\n139#1:233\n185#1:235\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0005\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\u0008\u001a\u00020\u0005H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\u0007J\'\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\'\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u0007R\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u001fR\u0014\u0010\u0002\u001a\u00020!8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\"R\u0018\u0010&\u001a\u00060#j\u0002`$8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010%R\u0014\u0010)\u001a\u00020\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010(R\u0018\u0010.\u001a\u00060*j\u0002`+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008,\u0010-\u00a8\u0006/"
    }
    d2 = {
        "Lokio/b0;",
        "Lokio/c1;",
        "source",
        "<init>",
        "(Lokio/c1;)V",
        "",
        "b",
        "()V",
        "c",
        "Lokio/l;",
        "buffer",
        "",
        "offset",
        "byteCount",
        "d",
        "(Lokio/l;JJ)V",
        "",
        "name",
        "",
        "expected",
        "actual",
        "a",
        "(Ljava/lang/String;II)V",
        "sink",
        "D4",
        "(Lokio/l;J)J",
        "Lokio/f1;",
        "I",
        "()Lokio/f1;",
        "close",
        "",
        "B",
        "section",
        "Lokio/w0;",
        "Lokio/w0;",
        "Ljava/util/zip/Inflater;",
        "Lokio/Inflater;",
        "Ljava/util/zip/Inflater;",
        "inflater",
        "Lokio/e0;",
        "Lokio/e0;",
        "inflaterSource",
        "Ljava/util/zip/CRC32;",
        "Lokio/internal/CRC32;",
        "e",
        "Ljava/util/zip/CRC32;",
        "crc",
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
        "SMAP\nGzipSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 RealBufferedSource.kt\nokio/RealBufferedSource\n+ 4 GzipSource.kt\nokio/-GzipSourceExtensions\n+ 5 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,222:1\n1#2:223\n62#3:224\n62#3:226\n62#3:228\n62#3:229\n62#3:230\n62#3:232\n62#3:234\n204#4:225\n204#4:227\n204#4:231\n204#4:233\n89#5:235\n*S KotlinDebug\n*F\n+ 1 GzipSource.kt\nokio/GzipSource\n*L\n103#1:224\n105#1:226\n117#1:228\n118#1:229\n120#1:230\n131#1:232\n142#1:234\n104#1:225\n115#1:227\n128#1:231\n139#1:233\n185#1:235\n*E\n"
    }
.end annotation


# instance fields
.field private a:B

.field private final b:Lokio/w0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Ljava/util/zip/Inflater;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Lokio/e0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Ljava/util/zip/CRC32;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lokio/c1;)V
    .locals 2
    .param p1    # Lokio/c1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "source"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance v0, Lokio/w0;

    .line 11
    invoke-direct {v0, p1}, Lokio/w0;-><init>(Lokio/c1;)V

    .line 14
    iput-object v0, p0, Lokio/b0;->b:Lokio/w0;

    .line 16
    new-instance p1, Ljava/util/zip/Inflater;

    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-direct {p1, v1}, Ljava/util/zip/Inflater;-><init>(Z)V

    .line 22
    iput-object p1, p0, Lokio/b0;->c:Ljava/util/zip/Inflater;

    .line 24
    new-instance v1, Lokio/e0;

    .line 26
    invoke-direct {v1, v0, p1}, Lokio/e0;-><init>(Lokio/n;Ljava/util/zip/Inflater;)V

    .line 29
    iput-object v1, p0, Lokio/b0;->d:Lokio/e0;

    .line 31
    new-instance p1, Ljava/util/zip/CRC32;

    .line 33
    invoke-direct {p1}, Ljava/util/zip/CRC32;-><init>()V

    .line 36
    iput-object p1, p0, Lokio/b0;->e:Ljava/util/zip/CRC32;

    .line 38
    return-void
.end method

.method private final a(Ljava/lang/String;II)V
    .locals 3

    .prologue
    .line 1
    if-ne p3, p2, :cond_0

    .line 3
    return-void

    .line 4
    :cond_0
    new-instance v0, Ljava/io/IOException;

    .line 6
    const-string v1, ": actual 0x"

    .line 8
    invoke-static {p1, v1}, Landroidx/camera/core/processing/util/e;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {p3}, Lokio/i;->v(I)Ljava/lang/String;

    .line 15
    move-result-object p3

    .line 16
    const/16 v1, 0x8

    .line 18
    const/16 v2, 0x30

    .line 20
    invoke-static {p3, v1, v2}, Lkotlin/text/StringsKt;->m4(Ljava/lang/String;IC)Ljava/lang/String;

    .line 23
    move-result-object p3

    .line 24
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 27
    const-string p3, " != expected 0x"

    .line 29
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-static {p2}, Lokio/i;->v(I)Ljava/lang/String;

    .line 35
    move-result-object p2

    .line 36
    invoke-static {p2, v1, v2}, Lkotlin/text/StringsKt;->m4(Ljava/lang/String;IC)Ljava/lang/String;

    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 46
    move-result-object p1

    .line 47
    invoke-direct {v0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 50
    throw v0
.end method

.method private final b()V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 5
    const-wide/16 v2, 0xa

    .line 7
    invoke-virtual {v1, v2, v3}, Lokio/w0;->M3(J)V

    .line 10
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 12
    iget-object v1, v1, Lokio/w0;->b:Lokio/l;

    .line 14
    const-wide/16 v2, 0x3

    .line 16
    invoke-virtual {v1, v2, v3}, Lokio/l;->y(J)B

    .line 19
    move-result v6

    .line 20
    shr-int/lit8 v1, v6, 0x1

    .line 22
    const/4 v7, 0x1

    .line 23
    and-int/2addr v1, v7

    .line 24
    const/4 v8, 0x0

    .line 25
    if-ne v1, v7, :cond_0

    .line 27
    move v9, v7

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    move v9, v8

    .line 30
    :goto_0
    if-eqz v9, :cond_1

    .line 32
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 34
    iget-object v1, v1, Lokio/w0;->b:Lokio/l;

    .line 36
    const-wide/16 v2, 0x0

    .line 38
    const-wide/16 v4, 0xa

    .line 40
    invoke-direct/range {v0 .. v5}, Lokio/b0;->d(Lokio/l;JJ)V

    .line 43
    :cond_1
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 45
    invoke-virtual {v1}, Lokio/w0;->readShort()S

    .line 48
    move-result v1

    .line 49
    const-string v2, "ID1ID2"

    .line 51
    const/16 v3, 0x1f8b

    .line 53
    invoke-direct {v0, v2, v3, v1}, Lokio/b0;->a(Ljava/lang/String;II)V

    .line 56
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 58
    const-wide/16 v2, 0x8

    .line 60
    invoke-virtual {v1, v2, v3}, Lokio/w0;->skip(J)V

    .line 63
    shr-int/lit8 v1, v6, 0x2

    .line 65
    and-int/2addr v1, v7

    .line 66
    if-ne v1, v7, :cond_4

    .line 68
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 70
    const-wide/16 v2, 0x2

    .line 72
    invoke-virtual {v1, v2, v3}, Lokio/w0;->M3(J)V

    .line 75
    if-eqz v9, :cond_2

    .line 77
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 79
    iget-object v1, v1, Lokio/w0;->b:Lokio/l;

    .line 81
    const-wide/16 v2, 0x0

    .line 83
    const-wide/16 v4, 0x2

    .line 85
    invoke-direct/range {v0 .. v5}, Lokio/b0;->d(Lokio/l;JJ)V

    .line 88
    :cond_2
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 90
    iget-object v1, v1, Lokio/w0;->b:Lokio/l;

    .line 92
    invoke-virtual {v1}, Lokio/l;->l1()S

    .line 95
    move-result v1

    .line 96
    const v2, 0xffff

    .line 99
    and-int/2addr v1, v2

    .line 100
    int-to-long v4, v1

    .line 101
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 103
    invoke-virtual {v1, v4, v5}, Lokio/w0;->M3(J)V

    .line 106
    if-eqz v9, :cond_3

    .line 108
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 110
    iget-object v1, v1, Lokio/w0;->b:Lokio/l;

    .line 112
    const-wide/16 v2, 0x0

    .line 114
    invoke-direct/range {v0 .. v5}, Lokio/b0;->d(Lokio/l;JJ)V

    .line 117
    :cond_3
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 119
    invoke-virtual {v1, v4, v5}, Lokio/w0;->skip(J)V

    .line 122
    :cond_4
    shr-int/lit8 v1, v6, 0x3

    .line 124
    and-int/2addr v1, v7

    .line 125
    const-wide/16 v10, -0x1

    .line 127
    const-wide/16 v12, 0x1

    .line 129
    if-ne v1, v7, :cond_7

    .line 131
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 133
    invoke-virtual {v1, v8}, Lokio/w0;->t1(B)J

    .line 136
    move-result-wide v14

    .line 137
    cmp-long v1, v14, v10

    .line 139
    if-eqz v1, :cond_6

    .line 141
    if-eqz v9, :cond_5

    .line 143
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 145
    iget-object v1, v1, Lokio/w0;->b:Lokio/l;

    .line 147
    const-wide/16 v2, 0x0

    .line 149
    add-long v4, v14, v12

    .line 151
    invoke-direct/range {v0 .. v5}, Lokio/b0;->d(Lokio/l;JJ)V

    .line 154
    :cond_5
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 156
    add-long/2addr v14, v12

    .line 157
    invoke-virtual {v1, v14, v15}, Lokio/w0;->skip(J)V

    .line 160
    goto :goto_1

    .line 161
    :cond_6
    new-instance v1, Ljava/io/EOFException;

    .line 163
    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    .line 166
    throw v1

    .line 167
    :cond_7
    :goto_1
    shr-int/lit8 v1, v6, 0x4

    .line 169
    and-int/2addr v1, v7

    .line 170
    if-ne v1, v7, :cond_a

    .line 172
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 174
    invoke-virtual {v1, v8}, Lokio/w0;->t1(B)J

    .line 177
    move-result-wide v6

    .line 178
    cmp-long v1, v6, v10

    .line 180
    if-eqz v1, :cond_9

    .line 182
    if-eqz v9, :cond_8

    .line 184
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 186
    iget-object v1, v1, Lokio/w0;->b:Lokio/l;

    .line 188
    const-wide/16 v2, 0x0

    .line 190
    add-long v4, v6, v12

    .line 192
    invoke-direct/range {v0 .. v5}, Lokio/b0;->d(Lokio/l;JJ)V

    .line 195
    :cond_8
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 197
    add-long/2addr v6, v12

    .line 198
    invoke-virtual {v1, v6, v7}, Lokio/w0;->skip(J)V

    .line 201
    goto :goto_2

    .line 202
    :cond_9
    new-instance v1, Ljava/io/EOFException;

    .line 204
    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    .line 207
    throw v1

    .line 208
    :cond_a
    :goto_2
    if-eqz v9, :cond_b

    .line 210
    iget-object v1, v0, Lokio/b0;->b:Lokio/w0;

    .line 212
    invoke-virtual {v1}, Lokio/w0;->l1()S

    .line 215
    move-result v1

    .line 216
    iget-object v2, v0, Lokio/b0;->e:Ljava/util/zip/CRC32;

    .line 218
    invoke-virtual {v2}, Ljava/util/zip/CRC32;->getValue()J

    .line 221
    move-result-wide v2

    .line 222
    long-to-int v2, v2

    .line 223
    int-to-short v2, v2

    .line 224
    const-string v3, "FHCRC"

    .line 226
    invoke-direct {v0, v3, v1, v2}, Lokio/b0;->a(Ljava/lang/String;II)V

    .line 229
    iget-object v1, v0, Lokio/b0;->e:Ljava/util/zip/CRC32;

    .line 231
    invoke-virtual {v1}, Ljava/util/zip/CRC32;->reset()V

    .line 234
    :cond_b
    return-void
.end method

.method private final c()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/b0;->b:Lokio/w0;

    .line 3
    invoke-virtual {v0}, Lokio/w0;->z4()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lokio/b0;->e:Ljava/util/zip/CRC32;

    .line 9
    invoke-virtual {v1}, Ljava/util/zip/CRC32;->getValue()J

    .line 12
    move-result-wide v1

    .line 13
    long-to-int v1, v1

    .line 14
    const-string v2, "CRC"

    .line 16
    invoke-direct {p0, v2, v0, v1}, Lokio/b0;->a(Ljava/lang/String;II)V

    .line 19
    iget-object v0, p0, Lokio/b0;->b:Lokio/w0;

    .line 21
    invoke-virtual {v0}, Lokio/w0;->z4()I

    .line 24
    move-result v0

    .line 25
    iget-object v1, p0, Lokio/b0;->c:Ljava/util/zip/Inflater;

    .line 27
    invoke-virtual {v1}, Ljava/util/zip/Inflater;->getBytesWritten()J

    .line 30
    move-result-wide v1

    .line 31
    long-to-int v1, v1

    .line 32
    const-string v2, "ISIZE"

    .line 34
    invoke-direct {p0, v2, v0, v1}, Lokio/b0;->a(Ljava/lang/String;II)V

    .line 37
    return-void
.end method

.method private final d(Lokio/l;JJ)V
    .locals 4

    .prologue
    .line 1
    iget-object p1, p1, Lokio/l;->a:Lokio/x0;

    .line 3
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 6
    :goto_0
    iget v0, p1, Lokio/x0;->c:I

    .line 8
    iget v1, p1, Lokio/x0;->b:I

    .line 10
    sub-int v2, v0, v1

    .line 12
    int-to-long v2, v2

    .line 13
    cmp-long v2, p2, v2

    .line 15
    if-ltz v2, :cond_0

    .line 17
    sub-int/2addr v0, v1

    .line 18
    int-to-long v0, v0

    .line 19
    sub-long/2addr p2, v0

    .line 20
    iget-object p1, p1, Lokio/x0;->f:Lokio/x0;

    .line 22
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    :goto_1
    const-wide/16 v0, 0x0

    .line 28
    cmp-long v2, p4, v0

    .line 30
    if-lez v2, :cond_1

    .line 32
    iget v2, p1, Lokio/x0;->b:I

    .line 34
    int-to-long v2, v2

    .line 35
    add-long/2addr v2, p2

    .line 36
    long-to-int p2, v2

    .line 37
    iget p3, p1, Lokio/x0;->c:I

    .line 39
    sub-int/2addr p3, p2

    .line 40
    int-to-long v2, p3

    .line 41
    invoke-static {v2, v3, p4, p5}, Ljava/lang/Math;->min(JJ)J

    .line 44
    move-result-wide v2

    .line 45
    long-to-int p3, v2

    .line 46
    iget-object v2, p0, Lokio/b0;->e:Ljava/util/zip/CRC32;

    .line 48
    iget-object v3, p1, Lokio/x0;->a:[B

    .line 50
    invoke-virtual {v2, v3, p2, p3}, Ljava/util/zip/CRC32;->update([BII)V

    .line 53
    int-to-long p2, p3

    .line 54
    sub-long/2addr p4, p2

    .line 55
    iget-object p1, p1, Lokio/x0;->f:Lokio/x0;

    .line 57
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 60
    move-wide p2, v0

    .line 61
    goto :goto_1

    .line 62
    :cond_1
    return-void
.end method


# virtual methods
.method public D4(Lokio/l;J)J
    .locals 11
    .param p1    # Lokio/l;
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
    const-wide/16 v0, 0x0

    .line 8
    cmp-long v2, p2, v0

    .line 10
    if-ltz v2, :cond_6

    .line 12
    if-nez v2, :cond_0

    .line 14
    return-wide v0

    .line 15
    :cond_0
    iget-byte v0, p0, Lokio/b0;->a:B

    .line 17
    const/4 v1, 0x1

    .line 18
    if-nez v0, :cond_1

    .line 20
    invoke-direct {p0}, Lokio/b0;->b()V

    .line 23
    iput-byte v1, p0, Lokio/b0;->a:B

    .line 25
    :cond_1
    iget-byte v0, p0, Lokio/b0;->a:B

    .line 27
    const/4 v2, 0x2

    .line 28
    const-wide/16 v3, -0x1

    .line 30
    if-ne v0, v1, :cond_3

    .line 32
    invoke-virtual {p1}, Lokio/l;->size()J

    .line 35
    move-result-wide v7

    .line 36
    iget-object v0, p0, Lokio/b0;->d:Lokio/e0;

    .line 38
    invoke-virtual {v0, p1, p2, p3}, Lokio/e0;->D4(Lokio/l;J)J

    .line 41
    move-result-wide v9

    .line 42
    cmp-long p2, v9, v3

    .line 44
    if-eqz p2, :cond_2

    .line 46
    move-object v5, p0

    .line 47
    move-object v6, p1

    .line 48
    invoke-direct/range {v5 .. v10}, Lokio/b0;->d(Lokio/l;JJ)V

    .line 51
    return-wide v9

    .line 52
    :cond_2
    move-object v5, p0

    .line 53
    iput-byte v2, v5, Lokio/b0;->a:B

    .line 55
    goto :goto_0

    .line 56
    :cond_3
    move-object v5, p0

    .line 57
    :goto_0
    iget-byte p1, v5, Lokio/b0;->a:B

    .line 59
    if-ne p1, v2, :cond_5

    .line 61
    invoke-direct {p0}, Lokio/b0;->c()V

    .line 64
    const/4 p1, 0x3

    .line 65
    iput-byte p1, v5, Lokio/b0;->a:B

    .line 67
    iget-object p1, v5, Lokio/b0;->b:Lokio/w0;

    .line 69
    invoke-virtual {p1}, Lokio/w0;->c4()Z

    .line 72
    move-result p1

    .line 73
    if-eqz p1, :cond_4

    .line 75
    goto :goto_1

    .line 76
    :cond_4
    new-instance p1, Ljava/io/IOException;

    .line 78
    const-string p2, "gzip finished without exhausting source"

    .line 80
    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 83
    throw p1

    .line 84
    :cond_5
    :goto_1
    return-wide v3

    .line 85
    :cond_6
    move-object v5, p0

    .line 86
    const-string p1, "byteCount < 0: "

    .line 88
    invoke-static {p1, p2, p3}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 91
    move-result-object p1

    .line 92
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 94
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 97
    move-result-object p1

    .line 98
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 101
    throw p2
.end method

.method public I()Lokio/f1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/b0;->b:Lokio/w0;

    .line 3
    iget-object v0, v0, Lokio/w0;->a:Lokio/c1;

    .line 5
    invoke-interface {v0}, Lokio/c1;->I()Lokio/f1;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/b0;->d:Lokio/e0;

    .line 3
    invoke-virtual {v0}, Lokio/e0;->close()V

    .line 6
    return-void
.end method
