.class public final Lza/b;
.super Ljava/lang/Object;
.source "StringExtension.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0010\u000e\n\u0002\u0010\u0012\n\u0002\u0008\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "",
        "",
        "a",
        "(Ljava/lang/String;)[B",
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


# direct methods
.method public static final a(Ljava/lang/String;)[B
    .locals 6
    .param p0    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-eqz p0, :cond_2

    .line 3
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 9
    goto :goto_1

    .line 10
    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 13
    move-result v0

    .line 14
    const/4 v1, 0x2

    .line 15
    div-int/2addr v0, v1

    .line 16
    new-array v0, v0, [B

    .line 18
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 21
    move-result v2

    .line 22
    add-int/lit8 v2, v2, -0x1

    .line 24
    const/4 v3, 0x0

    .line 25
    invoke-static {v3, v2, v1}, Lkotlin/internal/ProgressionUtilKt;->c(III)I

    .line 28
    move-result v1

    .line 29
    if-ltz v1, :cond_1

    .line 31
    :goto_0
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    .line 34
    move-result v2

    .line 35
    const/16 v4, 0x10

    .line 37
    invoke-static {v2, v4}, Ljava/lang/Character;->digit(CI)I

    .line 40
    move-result v2

    .line 41
    add-int/lit8 v5, v3, 0x1

    .line 43
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    .line 46
    move-result v5

    .line 47
    invoke-static {v5, v4}, Ljava/lang/Character;->digit(CI)I

    .line 50
    move-result v4

    .line 51
    div-int/lit8 v5, v3, 0x2

    .line 53
    shl-int/lit8 v2, v2, 0x4

    .line 55
    add-int/2addr v2, v4

    .line 56
    int-to-byte v2, v2

    .line 57
    aput-byte v2, v0, v5

    .line 59
    if-eq v3, v1, :cond_1

    .line 61
    add-int/lit8 v3, v3, 0x2

    .line 63
    goto :goto_0

    .line 64
    :cond_1
    return-object v0

    .line 65
    :cond_2
    :goto_1
    const/4 p0, 0x0

    .line 66
    return-object p0
.end method
