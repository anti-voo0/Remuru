.class public final Lza/a;
.super Ljava/lang/Object;
.source "ByteArrayExtension.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0019\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\"\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0002\u0010\u0005\u00a8\u0006\u0007"
    }
    d2 = {
        "",
        "",
        "a",
        "([B)Ljava/lang/String;",
        "",
        "[C",
        "HEX_ARRAY",
        "NetworkModule_release"
    }
    k = 0x2
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:[C
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    const-string v0, "0123456789abcdef"

    .line 3
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 6
    move-result-object v0

    .line 7
    const-string v1, "toCharArray(...)"

    .line 9
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    sput-object v0, Lza/a;->a:[C

    .line 14
    return-void
.end method

.method public static final a([B)Ljava/lang/String;
    .locals 7
    .param p0    # [B
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "<this>"

    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    array-length v0, p0

    .line 7
    mul-int/lit8 v0, v0, 0x2

    .line 9
    new-array v0, v0, [C

    .line 11
    array-length v1, p0

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, v1, :cond_0

    .line 15
    aget-byte v3, p0, v2

    .line 17
    and-int/lit16 v4, v3, 0xff

    .line 19
    mul-int/lit8 v5, v2, 0x2

    .line 21
    sget-object v6, Lza/a;->a:[C

    .line 23
    ushr-int/lit8 v4, v4, 0x4

    .line 25
    aget-char v4, v6, v4

    .line 27
    aput-char v4, v0, v5

    .line 29
    add-int/lit8 v5, v5, 0x1

    .line 31
    and-int/lit8 v3, v3, 0xf

    .line 33
    aget-char v3, v6, v3

    .line 35
    aput-char v3, v0, v5

    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 39
    goto :goto_0

    .line 40
    :cond_0
    new-instance p0, Ljava/lang/String;

    .line 42
    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([C)V

    .line 45
    return-object p0
.end method
