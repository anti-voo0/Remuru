.class final Landroidx/emoji2/text/k$f;
.super Ljava/lang/Object;
.source "EmojiProcessor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/emoji2/text/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "f"
.end annotation


# static fields
.field private static final i:I = 0x1

.field private static final j:I = 0x2


# instance fields
.field private a:I

.field private final b:Landroidx/emoji2/text/q$a;

.field private c:Landroidx/emoji2/text/q$a;

.field private d:Landroidx/emoji2/text/q$a;

.field private e:I

.field private f:I

.field private final g:Z

.field private final h:[I


# direct methods
.method constructor <init>(Landroidx/emoji2/text/q$a;Z[I)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x1

    .line 5
    iput v0, p0, Landroidx/emoji2/text/k$f;->a:I

    .line 7
    iput-object p1, p0, Landroidx/emoji2/text/k$f;->b:Landroidx/emoji2/text/q$a;

    .line 9
    iput-object p1, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 11
    iput-boolean p2, p0, Landroidx/emoji2/text/k$f;->g:Z

    .line 13
    iput-object p3, p0, Landroidx/emoji2/text/k$f;->h:[I

    .line 15
    return-void
.end method

.method private static d(I)Z
    .locals 1

    .prologue
    .line 1
    const v0, 0xfe0f

    .line 4
    if-ne p0, v0, :cond_0

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method private static f(I)Z
    .locals 1

    .prologue
    .line 1
    const v0, 0xfe0e

    .line 4
    if-ne p0, v0, :cond_0

    .line 6
    const/4 p0, 0x1

    .line 7
    return p0

    .line 8
    :cond_0
    const/4 p0, 0x0

    .line 9
    return p0
.end method

.method private g()I
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iput v0, p0, Landroidx/emoji2/text/k$f;->a:I

    .line 4
    iget-object v1, p0, Landroidx/emoji2/text/k$f;->b:Landroidx/emoji2/text/q$a;

    .line 6
    iput-object v1, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 8
    const/4 v1, 0x0

    .line 9
    iput v1, p0, Landroidx/emoji2/text/k$f;->f:I

    .line 11
    return v0
.end method

.method private h()Z
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 3
    invoke-virtual {v0}, Landroidx/emoji2/text/q$a;->b()Landroidx/emoji2/text/s;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/emoji2/text/s;->l()Z

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eqz v0, :cond_0

    .line 14
    return v1

    .line 15
    :cond_0
    iget v0, p0, Landroidx/emoji2/text/k$f;->e:I

    .line 17
    invoke-static {v0}, Landroidx/emoji2/text/k$f;->d(I)Z

    .line 20
    move-result v0

    .line 21
    if-eqz v0, :cond_1

    .line 23
    return v1

    .line 24
    :cond_1
    iget-boolean v0, p0, Landroidx/emoji2/text/k$f;->g:Z

    .line 26
    const/4 v2, 0x0

    .line 27
    if-eqz v0, :cond_3

    .line 29
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->h:[I

    .line 31
    if-nez v0, :cond_2

    .line 33
    return v1

    .line 34
    :cond_2
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 36
    invoke-virtual {v0}, Landroidx/emoji2/text/q$a;->b()Landroidx/emoji2/text/s;

    .line 39
    move-result-object v0

    .line 40
    invoke-virtual {v0, v2}, Landroidx/emoji2/text/s;->b(I)I

    .line 43
    move-result v0

    .line 44
    iget-object v3, p0, Landroidx/emoji2/text/k$f;->h:[I

    .line 46
    invoke-static {v3, v0}, Ljava/util/Arrays;->binarySearch([II)I

    .line 49
    move-result v0

    .line 50
    if-gez v0, :cond_3

    .line 52
    return v1

    .line 53
    :cond_3
    return v2
.end method


# virtual methods
.method a(I)I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/emoji2/text/q$a;->a(I)Landroidx/emoji2/text/q$a;

    .line 6
    move-result-object v0

    .line 7
    iget v1, p0, Landroidx/emoji2/text/k$f;->a:I

    .line 9
    const/4 v2, 0x1

    .line 10
    const/4 v3, 0x2

    .line 11
    if-eq v1, v3, :cond_1

    .line 13
    if-nez v0, :cond_0

    .line 15
    invoke-direct {p0}, Landroidx/emoji2/text/k$f;->g()I

    .line 18
    goto :goto_2

    .line 19
    :cond_0
    iput v3, p0, Landroidx/emoji2/text/k$f;->a:I

    .line 21
    iput-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 23
    iput v2, p0, Landroidx/emoji2/text/k$f;->f:I

    .line 25
    :goto_0
    move v2, v3

    .line 26
    goto :goto_2

    .line 27
    :cond_1
    if-eqz v0, :cond_2

    .line 29
    iput-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 31
    iget v0, p0, Landroidx/emoji2/text/k$f;->f:I

    .line 33
    add-int/2addr v0, v2

    .line 34
    iput v0, p0, Landroidx/emoji2/text/k$f;->f:I

    .line 36
    goto :goto_0

    .line 37
    :cond_2
    invoke-static {p1}, Landroidx/emoji2/text/k$f;->f(I)Z

    .line 40
    move-result v0

    .line 41
    if-eqz v0, :cond_3

    .line 43
    invoke-direct {p0}, Landroidx/emoji2/text/k$f;->g()I

    .line 46
    goto :goto_2

    .line 47
    :cond_3
    invoke-static {p1}, Landroidx/emoji2/text/k$f;->d(I)Z

    .line 50
    move-result v0

    .line 51
    if-eqz v0, :cond_4

    .line 53
    goto :goto_0

    .line 54
    :cond_4
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 56
    invoke-virtual {v0}, Landroidx/emoji2/text/q$a;->b()Landroidx/emoji2/text/s;

    .line 59
    move-result-object v0

    .line 60
    if-eqz v0, :cond_7

    .line 62
    iget v0, p0, Landroidx/emoji2/text/k$f;->f:I

    .line 64
    const/4 v1, 0x3

    .line 65
    if-ne v0, v2, :cond_6

    .line 67
    invoke-direct {p0}, Landroidx/emoji2/text/k$f;->h()Z

    .line 70
    move-result v0

    .line 71
    if-eqz v0, :cond_5

    .line 73
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 75
    iput-object v0, p0, Landroidx/emoji2/text/k$f;->d:Landroidx/emoji2/text/q$a;

    .line 77
    invoke-direct {p0}, Landroidx/emoji2/text/k$f;->g()I

    .line 80
    :goto_1
    move v2, v1

    .line 81
    goto :goto_2

    .line 82
    :cond_5
    invoke-direct {p0}, Landroidx/emoji2/text/k$f;->g()I

    .line 85
    goto :goto_2

    .line 86
    :cond_6
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 88
    iput-object v0, p0, Landroidx/emoji2/text/k$f;->d:Landroidx/emoji2/text/q$a;

    .line 90
    invoke-direct {p0}, Landroidx/emoji2/text/k$f;->g()I

    .line 93
    goto :goto_1

    .line 94
    :cond_7
    invoke-direct {p0}, Landroidx/emoji2/text/k$f;->g()I

    .line 97
    :goto_2
    iput p1, p0, Landroidx/emoji2/text/k$f;->e:I

    .line 99
    return v2
.end method

.method b()Landroidx/emoji2/text/s;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 3
    invoke-virtual {v0}, Landroidx/emoji2/text/q$a;->b()Landroidx/emoji2/text/s;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method c()Landroidx/emoji2/text/s;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->d:Landroidx/emoji2/text/q$a;

    .line 3
    invoke-virtual {v0}, Landroidx/emoji2/text/q$a;->b()Landroidx/emoji2/text/s;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method e()Z
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/emoji2/text/k$f;->a:I

    .line 3
    const/4 v1, 0x2

    .line 4
    if-ne v0, v1, :cond_1

    .line 6
    iget-object v0, p0, Landroidx/emoji2/text/k$f;->c:Landroidx/emoji2/text/q$a;

    .line 8
    invoke-virtual {v0}, Landroidx/emoji2/text/q$a;->b()Landroidx/emoji2/text/s;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    iget v0, p0, Landroidx/emoji2/text/k$f;->f:I

    .line 16
    const/4 v1, 0x1

    .line 17
    if-gt v0, v1, :cond_0

    .line 19
    invoke-direct {p0}, Landroidx/emoji2/text/k$f;->h()Z

    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_1

    .line 25
    :cond_0
    return v1

    .line 26
    :cond_1
    const/4 v0, 0x0

    .line 27
    return v0
.end method
