.class public final Lokhttp3/internal/cache/c$a;
.super Ljava/lang/Object;
.source "CacheStrategy.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokhttp3/internal/cache/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Lokhttp3/internal/cache/c$a;",
        "",
        "<init>",
        "()V",
        "Lokhttp3/f0;",
        "response",
        "Lokhttp3/d0;",
        "request",
        "",
        "a",
        "(Lokhttp3/f0;Lokhttp3/d0;)Z",
        "okhttp"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Lokhttp3/f0;Lokhttp3/d0;)Z
    .locals 3
    .param p1    # Lokhttp3/f0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lokhttp3/d0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "response"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "request"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Lokhttp3/f0;->y()I

    .line 14
    move-result v0

    .line 15
    const/16 v1, 0xc8

    .line 17
    const/4 v2, 0x0

    .line 18
    if-eq v0, v1, :cond_1

    .line 20
    const/16 v1, 0x19a

    .line 22
    if-eq v0, v1, :cond_1

    .line 24
    const/16 v1, 0x19e

    .line 26
    if-eq v0, v1, :cond_1

    .line 28
    const/16 v1, 0x1f5

    .line 30
    if-eq v0, v1, :cond_1

    .line 32
    const/16 v1, 0xcb

    .line 34
    if-eq v0, v1, :cond_1

    .line 36
    const/16 v1, 0xcc

    .line 38
    if-eq v0, v1, :cond_1

    .line 40
    const/16 v1, 0x133

    .line 42
    if-eq v0, v1, :cond_0

    .line 44
    const/16 v1, 0x134

    .line 46
    if-eq v0, v1, :cond_1

    .line 48
    const/16 v1, 0x194

    .line 50
    if-eq v0, v1, :cond_1

    .line 52
    const/16 v1, 0x195

    .line 54
    if-eq v0, v1, :cond_1

    .line 56
    packed-switch v0, :pswitch_data_0

    .line 59
    return v2

    .line 60
    :cond_0
    :pswitch_0
    const-string v0, "Expires"

    .line 62
    const/4 v1, 0x0

    .line 63
    invoke-virtual {p1, v0, v1}, Lokhttp3/f0;->D(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 66
    move-result-object v0

    .line 67
    if-nez v0, :cond_1

    .line 69
    invoke-virtual {p1}, Lokhttp3/f0;->u()Lokhttp3/d;

    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {v0}, Lokhttp3/d;->n()I

    .line 76
    move-result v0

    .line 77
    const/4 v1, -0x1

    .line 78
    if-ne v0, v1, :cond_1

    .line 80
    invoke-virtual {p1}, Lokhttp3/f0;->u()Lokhttp3/d;

    .line 83
    move-result-object v0

    .line 84
    invoke-virtual {v0}, Lokhttp3/d;->m()Z

    .line 87
    move-result v0

    .line 88
    if-nez v0, :cond_1

    .line 90
    invoke-virtual {p1}, Lokhttp3/f0;->u()Lokhttp3/d;

    .line 93
    move-result-object v0

    .line 94
    invoke-virtual {v0}, Lokhttp3/d;->l()Z

    .line 97
    move-result v0

    .line 98
    if-nez v0, :cond_1

    .line 100
    return v2

    .line 101
    :cond_1
    :pswitch_1
    invoke-virtual {p1}, Lokhttp3/f0;->u()Lokhttp3/d;

    .line 104
    move-result-object p1

    .line 105
    invoke-virtual {p1}, Lokhttp3/d;->s()Z

    .line 108
    move-result p1

    .line 109
    if-nez p1, :cond_2

    .line 111
    invoke-virtual {p2}, Lokhttp3/d0;->g()Lokhttp3/d;

    .line 114
    move-result-object p1

    .line 115
    invoke-virtual {p1}, Lokhttp3/d;->s()Z

    .line 118
    move-result p1

    .line 119
    if-nez p1, :cond_2

    .line 121
    const/4 p1, 0x1

    .line 122
    return p1

    .line 123
    :cond_2
    return v2

    .line 56
    nop

    :pswitch_data_0
    .packed-switch 0x12c
        :pswitch_1
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
