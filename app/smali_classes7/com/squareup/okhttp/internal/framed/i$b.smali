.class final Lcom/squareup/okhttp/internal/framed/i$b;
.super Ljava/lang/Object;
.source "Http2.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/squareup/okhttp/internal/framed/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation


# static fields
.field private static final a:[Ljava/lang/String;

.field private static final b:[Ljava/lang/String;

.field private static final c:[Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    .prologue
    .line 1
    const-string v8, "WINDOW_UPDATE"

    .line 3
    const-string v9, "CONTINUATION"

    .line 5
    const-string v0, "DATA"

    .line 7
    const-string v1, "HEADERS"

    .line 9
    const-string v2, "PRIORITY"

    .line 11
    const-string v3, "RST_STREAM"

    .line 13
    const-string v4, "SETTINGS"

    .line 15
    const-string v5, "PUSH_PROMISE"

    .line 17
    const-string v6, "PING"

    .line 19
    const-string v7, "GOAWAY"

    .line 21
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    sput-object v0, Lcom/squareup/okhttp/internal/framed/i$b;->a:[Ljava/lang/String;

    .line 27
    const/16 v0, 0x40

    .line 29
    new-array v0, v0, [Ljava/lang/String;

    .line 31
    sput-object v0, Lcom/squareup/okhttp/internal/framed/i$b;->b:[Ljava/lang/String;

    .line 33
    const/16 v0, 0x100

    .line 35
    new-array v0, v0, [Ljava/lang/String;

    .line 37
    sput-object v0, Lcom/squareup/okhttp/internal/framed/i$b;->c:[Ljava/lang/String;

    .line 39
    const/4 v0, 0x0

    .line 40
    move v1, v0

    .line 41
    :goto_0
    sget-object v2, Lcom/squareup/okhttp/internal/framed/i$b;->c:[Ljava/lang/String;

    .line 43
    array-length v3, v2

    .line 44
    const/16 v4, 0x20

    .line 46
    if-ge v1, v3, :cond_0

    .line 48
    invoke-static {v1}, Ljava/lang/Integer;->toBinaryString(I)Ljava/lang/String;

    .line 51
    move-result-object v3

    .line 52
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 55
    move-result-object v3

    .line 56
    const-string v5, "%8s"

    .line 58
    invoke-static {v5, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 61
    move-result-object v3

    .line 62
    const/16 v5, 0x30

    .line 64
    invoke-virtual {v3, v4, v5}, Ljava/lang/String;->replace(CC)Ljava/lang/String;

    .line 67
    move-result-object v3

    .line 68
    aput-object v3, v2, v1

    .line 70
    add-int/lit8 v1, v1, 0x1

    .line 72
    goto :goto_0

    .line 73
    :cond_0
    sget-object v1, Lcom/squareup/okhttp/internal/framed/i$b;->b:[Ljava/lang/String;

    .line 75
    const-string v2, ""

    .line 77
    aput-object v2, v1, v0

    .line 79
    const-string v2, "END_STREAM"

    .line 81
    const/4 v3, 0x1

    .line 82
    aput-object v2, v1, v3

    .line 84
    filled-new-array {v3}, [I

    .line 87
    move-result-object v2

    .line 88
    const-string v3, "PADDED"

    .line 90
    const/16 v5, 0x8

    .line 92
    aput-object v3, v1, v5

    .line 94
    aget v3, v2, v0

    .line 96
    or-int/lit8 v6, v3, 0x8

    .line 98
    new-instance v7, Ljava/lang/StringBuilder;

    .line 100
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 103
    aget-object v3, v1, v3

    .line 105
    const-string v8, "|PADDED"

    .line 107
    invoke-static {v7, v3, v8}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    move-result-object v3

    .line 111
    aput-object v3, v1, v6

    .line 113
    const-string v3, "END_HEADERS"

    .line 115
    const/4 v6, 0x4

    .line 116
    aput-object v3, v1, v6

    .line 118
    const-string v3, "PRIORITY"

    .line 120
    aput-object v3, v1, v4

    .line 122
    const-string v3, "END_HEADERS|PRIORITY"

    .line 124
    const/16 v7, 0x24

    .line 126
    aput-object v3, v1, v7

    .line 128
    filled-new-array {v6, v4, v7}, [I

    .line 131
    move-result-object v1

    .line 132
    move v3, v0

    .line 133
    :goto_1
    const/4 v4, 0x3

    .line 134
    if-ge v3, v4, :cond_1

    .line 136
    aget v4, v1, v3

    .line 138
    aget v6, v2, v0

    .line 140
    sget-object v7, Lcom/squareup/okhttp/internal/framed/i$b;->b:[Ljava/lang/String;

    .line 142
    or-int v9, v6, v4

    .line 144
    new-instance v10, Ljava/lang/StringBuilder;

    .line 146
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 149
    aget-object v11, v7, v6

    .line 151
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 154
    const/16 v11, 0x7c

    .line 156
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 159
    aget-object v12, v7, v4

    .line 161
    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 167
    move-result-object v10

    .line 168
    aput-object v10, v7, v9

    .line 170
    or-int/2addr v9, v5

    .line 171
    new-instance v10, Ljava/lang/StringBuilder;

    .line 173
    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    .line 176
    aget-object v6, v7, v6

    .line 178
    invoke-virtual {v10, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 181
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 184
    aget-object v4, v7, v4

    .line 186
    invoke-static {v10, v4, v8}, Landroid/support/v4/media/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 189
    move-result-object v4

    .line 190
    aput-object v4, v7, v9

    .line 192
    add-int/lit8 v3, v3, 0x1

    .line 194
    goto :goto_1

    .line 195
    :cond_1
    :goto_2
    sget-object v1, Lcom/squareup/okhttp/internal/framed/i$b;->b:[Ljava/lang/String;

    .line 197
    array-length v2, v1

    .line 198
    if-ge v0, v2, :cond_3

    .line 200
    aget-object v2, v1, v0

    .line 202
    if-nez v2, :cond_2

    .line 204
    sget-object v2, Lcom/squareup/okhttp/internal/framed/i$b;->c:[Ljava/lang/String;

    .line 206
    aget-object v2, v2, v0

    .line 208
    aput-object v2, v1, v0

    .line 210
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 212
    goto :goto_2

    .line 213
    :cond_3
    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(BB)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const-string p0, ""

    .line 5
    return-object p0

    .line 6
    :cond_0
    const/4 v0, 0x2

    .line 7
    if-eq p0, v0, :cond_6

    .line 9
    const/4 v0, 0x3

    .line 10
    if-eq p0, v0, :cond_6

    .line 12
    const/4 v0, 0x4

    .line 13
    if-eq p0, v0, :cond_4

    .line 15
    const/4 v0, 0x6

    .line 16
    if-eq p0, v0, :cond_4

    .line 18
    const/4 v0, 0x7

    .line 19
    if-eq p0, v0, :cond_6

    .line 21
    const/16 v0, 0x8

    .line 23
    if-eq p0, v0, :cond_6

    .line 25
    sget-object v0, Lcom/squareup/okhttp/internal/framed/i$b;->b:[Ljava/lang/String;

    .line 27
    array-length v1, v0

    .line 28
    if-ge p1, v1, :cond_1

    .line 30
    aget-object v0, v0, p1

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    sget-object v0, Lcom/squareup/okhttp/internal/framed/i$b;->c:[Ljava/lang/String;

    .line 35
    aget-object v0, v0, p1

    .line 37
    :goto_0
    const/4 v1, 0x5

    .line 38
    if-ne p0, v1, :cond_2

    .line 40
    and-int/lit8 v1, p1, 0x4

    .line 42
    if-eqz v1, :cond_2

    .line 44
    const-string p0, "HEADERS"

    .line 46
    const-string p1, "PUSH_PROMISE"

    .line 48
    invoke-virtual {v0, p0, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 51
    move-result-object p0

    .line 52
    return-object p0

    .line 53
    :cond_2
    if-nez p0, :cond_3

    .line 55
    and-int/lit8 p0, p1, 0x20

    .line 57
    if-eqz p0, :cond_3

    .line 59
    const-string p0, "PRIORITY"

    .line 61
    const-string p1, "COMPRESSED"

    .line 63
    invoke-virtual {v0, p0, p1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 66
    move-result-object p0

    .line 67
    return-object p0

    .line 68
    :cond_3
    return-object v0

    .line 69
    :cond_4
    const/4 p0, 0x1

    .line 70
    if-ne p1, p0, :cond_5

    .line 72
    const-string p0, "ACK"

    .line 74
    return-object p0

    .line 75
    :cond_5
    sget-object p0, Lcom/squareup/okhttp/internal/framed/i$b;->c:[Ljava/lang/String;

    .line 77
    aget-object p0, p0, p1

    .line 79
    return-object p0

    .line 80
    :cond_6
    sget-object p0, Lcom/squareup/okhttp/internal/framed/i$b;->c:[Ljava/lang/String;

    .line 82
    aget-object p0, p0, p1

    .line 84
    return-object p0
.end method

.method static b(ZIIBB)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/squareup/okhttp/internal/framed/i$b;->a:[Ljava/lang/String;

    .line 3
    array-length v1, v0

    .line 4
    if-ge p3, v1, :cond_0

    .line 6
    aget-object v0, v0, p3

    .line 8
    goto :goto_0

    .line 9
    :cond_0
    invoke-static {p3}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 12
    move-result-object v0

    .line 13
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 16
    move-result-object v0

    .line 17
    const-string v1, "0x%02x"

    .line 19
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 22
    move-result-object v0

    .line 23
    :goto_0
    invoke-static {p3, p4}, Lcom/squareup/okhttp/internal/framed/i$b;->a(BB)Ljava/lang/String;

    .line 26
    move-result-object p3

    .line 27
    if-eqz p0, :cond_1

    .line 29
    const-string p0, "<<"

    .line 31
    goto :goto_1

    .line 32
    :cond_1
    const-string p0, ">>"

    .line 34
    :goto_1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 37
    move-result-object p1

    .line 38
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 41
    move-result-object p2

    .line 42
    filled-new-array {p0, p1, p2, v0, p3}, [Ljava/lang/Object;

    .line 45
    move-result-object p0

    .line 46
    const-string p1, "%s 0x%08x %5d %-13s %s"

    .line 48
    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 51
    move-result-object p0

    .line 52
    return-object p0
.end method
