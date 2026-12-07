.class public final Lcoil3/gif/i;
.super Ljava/lang/Object;
.source "decodeUtils.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0006\u0010\u0005\u001a\u0019\u0010\u0007\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0007\u0010\u0005\u001a\u0019\u0010\u0008\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0008\u0010\u0005\u001a\u0019\u0010\t\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\t\u0010\u0005\"\u0014\u0010\u000c\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000b\"\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u000b\"\u0014\u0010\u000e\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u000b\"\u0014\u0010\u000f\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u000b\"\u0014\u0010\u0012\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u000b\"\u0014\u0010\u0014\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u000b\"\u0014\u0010\u0016\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u000b\"\u0014\u0010\u0018\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u000b\u00a8\u0006\u0019"
    }
    d2 = {
        "Lcoil3/decode/j;",
        "Lokio/n;",
        "source",
        "",
        "c",
        "(Lcoil3/decode/j;Lokio/n;)Z",
        "e",
        "b",
        "d",
        "a",
        "Lokio/o;",
        "Lokio/o;",
        "GIF_HEADER_87A",
        "GIF_HEADER_89A",
        "WEBP_HEADER_RIFF",
        "WEBP_HEADER_WEBP",
        "WEBP_HEADER_VPX8",
        "f",
        "HEIF_HEADER_FTYP",
        "g",
        "HEIF_HEADER_MSF1",
        "h",
        "HEIF_HEADER_HEVC",
        "i",
        "HEIF_HEADER_HEVX",
        "coil-gif_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final g:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final h:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final i:Lokio/o;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lokio/o;->d:Lokio/o$a;

    .line 3
    const-string v1, "GIF87a"

    .line 5
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 8
    move-result-object v1

    .line 9
    sput-object v1, Lcoil3/gif/i;->a:Lokio/o;

    .line 11
    const-string v1, "GIF89a"

    .line 13
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 16
    move-result-object v1

    .line 17
    sput-object v1, Lcoil3/gif/i;->b:Lokio/o;

    .line 19
    const-string v1, "RIFF"

    .line 21
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 24
    move-result-object v1

    .line 25
    sput-object v1, Lcoil3/gif/i;->c:Lokio/o;

    .line 27
    const-string v1, "WEBP"

    .line 29
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 32
    move-result-object v1

    .line 33
    sput-object v1, Lcoil3/gif/i;->d:Lokio/o;

    .line 35
    const-string v1, "VP8X"

    .line 37
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 40
    move-result-object v1

    .line 41
    sput-object v1, Lcoil3/gif/i;->e:Lokio/o;

    .line 43
    const-string v1, "ftyp"

    .line 45
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 48
    move-result-object v1

    .line 49
    sput-object v1, Lcoil3/gif/i;->f:Lokio/o;

    .line 51
    const-string v1, "msf1"

    .line 53
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 56
    move-result-object v1

    .line 57
    sput-object v1, Lcoil3/gif/i;->g:Lokio/o;

    .line 59
    const-string v1, "hevc"

    .line 61
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 64
    move-result-object v1

    .line 65
    sput-object v1, Lcoil3/gif/i;->h:Lokio/o;

    .line 67
    const-string v1, "hevx"

    .line 69
    invoke-virtual {v0, v1}, Lokio/o$a;->l(Ljava/lang/String;)Lokio/o;

    .line 72
    move-result-object v0

    .line 73
    sput-object v0, Lcoil3/gif/i;->i:Lokio/o;

    .line 75
    return-void
.end method

.method public static final a(Lcoil3/decode/j;Lokio/n;)Z
    .locals 2
    .param p0    # Lcoil3/decode/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcoil3/gif/i;->d(Lcoil3/decode/j;Lokio/n;)Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_1

    .line 7
    sget-object p0, Lcoil3/gif/i;->g:Lokio/o;

    .line 9
    const-wide/16 v0, 0x8

    .line 11
    invoke-interface {p1, v0, v1, p0}, Lokio/n;->Y0(JLokio/o;)Z

    .line 14
    move-result p0

    .line 15
    if-nez p0, :cond_0

    .line 17
    sget-object p0, Lcoil3/gif/i;->h:Lokio/o;

    .line 19
    invoke-interface {p1, v0, v1, p0}, Lokio/n;->Y0(JLokio/o;)Z

    .line 22
    move-result p0

    .line 23
    if-nez p0, :cond_0

    .line 25
    sget-object p0, Lcoil3/gif/i;->i:Lokio/o;

    .line 27
    invoke-interface {p1, v0, v1, p0}, Lokio/n;->Y0(JLokio/o;)Z

    .line 30
    move-result p0

    .line 31
    if-eqz p0, :cond_1

    .line 33
    :cond_0
    const/4 p0, 0x1

    .line 34
    return p0

    .line 35
    :cond_1
    const/4 p0, 0x0

    .line 36
    return p0
.end method

.method public static final b(Lcoil3/decode/j;Lokio/n;)Z
    .locals 2
    .param p0    # Lcoil3/decode/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p1}, Lcoil3/gif/i;->e(Lcoil3/decode/j;Lokio/n;)Z

    .line 4
    move-result p0

    .line 5
    if-eqz p0, :cond_0

    .line 7
    const-wide/16 v0, 0xc

    .line 9
    sget-object p0, Lcoil3/gif/i;->e:Lokio/o;

    .line 11
    invoke-interface {p1, v0, v1, p0}, Lokio/n;->Y0(JLokio/o;)Z

    .line 14
    move-result p0

    .line 15
    if-eqz p0, :cond_0

    .line 17
    const-wide/16 v0, 0x15

    .line 19
    invoke-interface {p1, v0, v1}, Lokio/n;->request(J)Z

    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_0

    .line 25
    invoke-interface {p1}, Lokio/n;->getBuffer()Lokio/l;

    .line 28
    move-result-object p0

    .line 29
    const-wide/16 v0, 0x14

    .line 31
    invoke-virtual {p0, v0, v1}, Lokio/l;->y(J)B

    .line 34
    move-result p0

    .line 35
    and-int/lit8 p0, p0, 0x2

    .line 37
    int-to-byte p0, p0

    .line 38
    if-lez p0, :cond_0

    .line 40
    const/4 p0, 0x1

    .line 41
    return p0

    .line 42
    :cond_0
    const/4 p0, 0x0

    .line 43
    return p0
.end method

.method public static final c(Lcoil3/decode/j;Lokio/n;)Z
    .locals 2
    .param p0    # Lcoil3/decode/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object p0, Lcoil3/gif/i;->b:Lokio/o;

    .line 3
    const-wide/16 v0, 0x0

    .line 5
    invoke-interface {p1, v0, v1, p0}, Lokio/n;->Y0(JLokio/o;)Z

    .line 8
    move-result p0

    .line 9
    if-nez p0, :cond_1

    .line 11
    sget-object p0, Lcoil3/gif/i;->a:Lokio/o;

    .line 13
    invoke-interface {p1, v0, v1, p0}, Lokio/n;->Y0(JLokio/o;)Z

    .line 16
    move-result p0

    .line 17
    if-eqz p0, :cond_0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 23
    return p0
.end method

.method public static final d(Lcoil3/decode/j;Lokio/n;)Z
    .locals 2
    .param p0    # Lcoil3/decode/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide/16 v0, 0x4

    .line 3
    sget-object p0, Lcoil3/gif/i;->f:Lokio/o;

    .line 5
    invoke-interface {p1, v0, v1, p0}, Lokio/n;->Y0(JLokio/o;)Z

    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public static final e(Lcoil3/decode/j;Lokio/n;)Z
    .locals 2
    .param p0    # Lcoil3/decode/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Lokio/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    sget-object p0, Lcoil3/gif/i;->c:Lokio/o;

    .line 5
    invoke-interface {p1, v0, v1, p0}, Lokio/n;->Y0(JLokio/o;)Z

    .line 8
    move-result p0

    .line 9
    if-eqz p0, :cond_0

    .line 11
    const-wide/16 v0, 0x8

    .line 13
    sget-object p0, Lcoil3/gif/i;->d:Lokio/o;

    .line 15
    invoke-interface {p1, v0, v1, p0}, Lokio/n;->Y0(JLokio/o;)Z

    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_0

    .line 21
    const/4 p0, 0x1

    .line 22
    return p0

    .line 23
    :cond_0
    const/4 p0, 0x0

    .line 24
    return p0
.end method
