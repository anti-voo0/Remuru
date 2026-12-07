.class public final synthetic Landroidx/media3/datasource/b1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"


# direct methods
.method public static synthetic a(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    :goto_0
    if-lez v0, :cond_1

    .line 7
    invoke-static {p0, v0}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    .line 10
    move-result v1

    .line 11
    invoke-static {v1}, Ljava/lang/Character;->isWhitespace(I)Z

    .line 14
    move-result v2

    .line 15
    if-nez v2, :cond_0

    .line 17
    goto :goto_1

    .line 18
    :cond_0
    invoke-static {v1}, Ljava/lang/Character;->charCount(I)I

    .line 21
    move-result v1

    .line 22
    sub-int/2addr v0, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    :goto_1
    const/4 v1, 0x0

    .line 25
    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 28
    move-result-object p0

    .line 29
    return-object p0
.end method
