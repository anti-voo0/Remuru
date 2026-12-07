.class public final Lcom/squareup/okhttp/s$b;
.super Ljava/lang/Object;
.source "HttpUrl.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/squareup/okhttp/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/squareup/okhttp/s$b$a;
    }
.end annotation


# instance fields
.field a:Ljava/lang/String;

.field b:Ljava/lang/String;

.field c:Ljava/lang/String;

.field d:Ljava/lang/String;

.field e:I

.field final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field h:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-string v0, ""

    .line 6
    iput-object v0, p0, Lcom/squareup/okhttp/s$b;->b:Ljava/lang/String;

    .line 8
    iput-object v0, p0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 10
    const/4 v1, -0x1

    .line 11
    iput v1, p0, Lcom/squareup/okhttp/s$b;->e:I

    .line 13
    new-instance v1, Ljava/util/ArrayList;

    .line 15
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 18
    iput-object v1, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 20
    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 23
    return-void
.end method

.method private static A(Ljava/lang/String;II)I
    .locals 2

    .prologue
    .line 1
    :goto_0
    if-ge p1, p2, :cond_3

    .line 3
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x3a

    .line 9
    if-eq v0, v1, :cond_2

    .line 11
    const/16 v1, 0x5b

    .line 13
    if-eq v0, v1, :cond_0

    .line 15
    goto :goto_1

    .line 16
    :cond_0
    add-int/lit8 p1, p1, 0x1

    .line 18
    if-ge p1, p2, :cond_1

    .line 20
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 23
    move-result v0

    .line 24
    const/16 v1, 0x5d

    .line 26
    if-ne v0, v1, :cond_0

    .line 28
    :cond_1
    :goto_1
    add-int/lit8 p1, p1, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_2
    return p1

    .line 32
    :cond_3
    return p2
.end method

.method private B(Ljava/lang/String;IIZZ)V
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    const/4 v6, 0x1

    .line 3
    const-string v3, " \"<>^`{}|/\\?#"

    .line 5
    move-object v0, p1

    .line 6
    move v1, p2

    .line 7
    move v2, p3

    .line 8
    move v4, p5

    .line 9
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 12
    move-result-object p1

    .line 13
    invoke-direct {p0, p1}, Lcom/squareup/okhttp/s$b;->t(Ljava/lang/String;)Z

    .line 16
    move-result p2

    .line 17
    if-eqz p2, :cond_0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-direct {p0, p1}, Lcom/squareup/okhttp/s$b;->u(Ljava/lang/String;)Z

    .line 23
    move-result p2

    .line 24
    if-eqz p2, :cond_1

    .line 26
    invoke-direct {p0}, Lcom/squareup/okhttp/s$b;->y()V

    .line 29
    return-void

    .line 30
    :cond_1
    iget-object p2, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 32
    const/4 p3, 0x1

    .line 33
    invoke-static {p2, p3}, Landroidx/appcompat/view/menu/d;->a(Ljava/util/List;I)Ljava/lang/Object;

    .line 36
    move-result-object p2

    .line 37
    check-cast p2, Ljava/lang/String;

    .line 39
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 42
    move-result p2

    .line 43
    if-eqz p2, :cond_2

    .line 45
    iget-object p2, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 47
    invoke-interface {p2}, Ljava/util/List;->size()I

    .line 50
    move-result p5

    .line 51
    sub-int/2addr p5, p3

    .line 52
    invoke-interface {p2, p5, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 55
    goto :goto_0

    .line 56
    :cond_2
    iget-object p2, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 58
    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 61
    :goto_0
    if-eqz p4, :cond_3

    .line 63
    iget-object p1, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 65
    const-string p2, ""

    .line 67
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 70
    :cond_3
    :goto_1
    return-void
.end method

.method private E(Ljava/lang/String;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    add-int/lit8 v0, v0, -0x2

    .line 9
    :goto_0
    if-ltz v0, :cond_1

    .line 11
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 13
    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_0

    .line 23
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 25
    add-int/lit8 v2, v0, 0x1

    .line 27
    invoke-interface {v1, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 30
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 32
    invoke-interface {v1, v0}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 35
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 37
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_0

    .line 43
    const/4 p1, 0x0

    .line 44
    iput-object p1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 46
    return-void

    .line 47
    :cond_0
    add-int/lit8 v0, v0, -0x2

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    return-void
.end method

.method private I(Ljava/lang/String;II)V
    .locals 10

    .prologue
    .line 1
    if-ne p2, p3, :cond_0

    .line 3
    goto :goto_4

    .line 4
    :cond_0
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 7
    move-result v0

    .line 8
    const/16 v1, 0x2f

    .line 10
    const-string v2, ""

    .line 12
    const/4 v3, 0x1

    .line 13
    if-eq v0, v1, :cond_2

    .line 15
    const/16 v1, 0x5c

    .line 17
    if-ne v0, v1, :cond_1

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 22
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 25
    move-result v1

    .line 26
    sub-int/2addr v1, v3

    .line 27
    invoke-interface {v0, v1, v2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    :goto_0
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 33
    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 36
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 38
    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    add-int/lit8 p2, p2, 0x1

    .line 43
    :goto_1
    move v6, p2

    .line 44
    :goto_2
    if-ge v6, p3, :cond_5

    .line 46
    const-string p2, "/\\"

    .line 48
    invoke-static {p1, v6, p3, p2}, Lcom/squareup/okhttp/s;->b(Ljava/lang/String;IILjava/lang/String;)I

    .line 51
    move-result v7

    .line 52
    if-ge v7, p3, :cond_3

    .line 54
    move v8, v3

    .line 55
    goto :goto_3

    .line 56
    :cond_3
    const/4 p2, 0x0

    .line 57
    move v8, p2

    .line 58
    :goto_3
    const/4 v9, 0x1

    .line 59
    move-object v4, p0

    .line 60
    move-object v5, p1

    .line 61
    invoke-direct/range {v4 .. v9}, Lcom/squareup/okhttp/s$b;->B(Ljava/lang/String;IIZZ)V

    .line 64
    if-eqz v8, :cond_4

    .line 66
    add-int/lit8 v7, v7, 0x1

    .line 68
    :cond_4
    move v6, v7

    .line 69
    move-object p1, v5

    .line 70
    goto :goto_2

    .line 71
    :cond_5
    :goto_4
    return-void
.end method

.method private static K(Ljava/lang/String;II)I
    .locals 7

    .prologue
    .line 1
    sub-int v0, p2, p1

    .line 3
    const/4 v1, 0x2

    .line 4
    const/4 v2, -0x1

    .line 5
    if-ge v0, v1, :cond_0

    .line 7
    return v2

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 11
    move-result v0

    .line 12
    const/16 v1, 0x5a

    .line 14
    const/16 v3, 0x41

    .line 16
    const/16 v4, 0x7a

    .line 18
    const/16 v5, 0x61

    .line 20
    if-lt v0, v5, :cond_1

    .line 22
    if-le v0, v4, :cond_2

    .line 24
    :cond_1
    if-lt v0, v3, :cond_7

    .line 26
    if-le v0, v1, :cond_2

    .line 28
    goto :goto_1

    .line 29
    :cond_2
    :goto_0
    add-int/lit8 p1, p1, 0x1

    .line 31
    if-ge p1, p2, :cond_7

    .line 33
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 36
    move-result v0

    .line 37
    if-lt v0, v5, :cond_3

    .line 39
    if-le v0, v4, :cond_2

    .line 41
    :cond_3
    if-lt v0, v3, :cond_4

    .line 43
    if-le v0, v1, :cond_2

    .line 45
    :cond_4
    const/16 v6, 0x30

    .line 47
    if-lt v0, v6, :cond_5

    .line 49
    const/16 v6, 0x39

    .line 51
    if-le v0, v6, :cond_2

    .line 53
    :cond_5
    const/16 v6, 0x2b

    .line 55
    if-eq v0, v6, :cond_2

    .line 57
    const/16 v6, 0x2d

    .line 59
    if-eq v0, v6, :cond_2

    .line 61
    const/16 v6, 0x2e

    .line 63
    if-ne v0, v6, :cond_6

    .line 65
    goto :goto_0

    .line 66
    :cond_6
    const/16 p0, 0x3a

    .line 68
    if-ne v0, p0, :cond_7

    .line 70
    return p1

    .line 71
    :cond_7
    :goto_1
    return v2
.end method

.method private P(Ljava/lang/String;II)I
    .locals 2

    .prologue
    .line 1
    :goto_0
    if-ge p2, p3, :cond_1

    .line 3
    invoke-virtual {p1, p2}, Ljava/lang/String;->charAt(I)C

    .line 6
    move-result v0

    .line 7
    const/16 v1, 0x9

    .line 9
    if-eq v0, v1, :cond_0

    .line 11
    const/16 v1, 0xa

    .line 13
    if-eq v0, v1, :cond_0

    .line 15
    const/16 v1, 0xc

    .line 17
    if-eq v0, v1, :cond_0

    .line 19
    const/16 v1, 0xd

    .line 21
    if-eq v0, v1, :cond_0

    .line 23
    const/16 v1, 0x20

    .line 25
    if-eq v0, v1, :cond_0

    .line 27
    return p2

    .line 28
    :cond_0
    add-int/lit8 p2, p2, 0x1

    .line 30
    goto :goto_0

    .line 31
    :cond_1
    return p3
.end method

.method private Q(Ljava/lang/String;II)I
    .locals 2

    .prologue
    .line 1
    add-int/lit8 p3, p3, -0x1

    .line 3
    :goto_0
    if-lt p3, p2, :cond_1

    .line 5
    invoke-virtual {p1, p3}, Ljava/lang/String;->charAt(I)C

    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x9

    .line 11
    if-eq v0, v1, :cond_0

    .line 13
    const/16 v1, 0xa

    .line 15
    if-eq v0, v1, :cond_0

    .line 17
    const/16 v1, 0xc

    .line 19
    if-eq v0, v1, :cond_0

    .line 21
    const/16 v1, 0xd

    .line 23
    if-eq v0, v1, :cond_0

    .line 25
    const/16 v1, 0x20

    .line 27
    if-eq v0, v1, :cond_0

    .line 29
    add-int/lit8 p3, p3, 0x1

    .line 31
    return p3

    .line 32
    :cond_0
    add-int/lit8 p3, p3, -0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    return p2
.end method

.method private static R(Ljava/lang/String;II)I
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge p1, p2, :cond_1

    .line 4
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 7
    move-result v1

    .line 8
    const/16 v2, 0x5c

    .line 10
    if-eq v1, v2, :cond_0

    .line 12
    const/16 v2, 0x2f

    .line 14
    if-ne v1, v2, :cond_1

    .line 16
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 18
    add-int/lit8 p1, p1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_1
    return v0
.end method

.method private static f(Ljava/lang/String;II)Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, p2, v0}, Lcom/squareup/okhttp/s;->D(Ljava/lang/String;IIZ)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    const-string p1, "["

    .line 8
    invoke-virtual {p0, p1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_2

    .line 14
    const-string p1, "]"

    .line 16
    invoke-virtual {p0, p1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_2

    .line 22
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 25
    move-result p1

    .line 26
    const/4 p2, 0x1

    .line 27
    sub-int/2addr p1, p2

    .line 28
    invoke-static {p0, p2, p1}, Lcom/squareup/okhttp/s$b;->i(Ljava/lang/String;II)Ljava/net/InetAddress;

    .line 31
    move-result-object p0

    .line 32
    if-nez p0, :cond_0

    .line 34
    const/4 p0, 0x0

    .line 35
    return-object p0

    .line 36
    :cond_0
    invoke-virtual {p0}, Ljava/net/InetAddress;->getAddress()[B

    .line 39
    move-result-object p0

    .line 40
    array-length p1, p0

    .line 41
    const/16 p2, 0x10

    .line 43
    if-ne p1, p2, :cond_1

    .line 45
    invoke-static {p0}, Lcom/squareup/okhttp/s$b;->s([B)Ljava/lang/String;

    .line 48
    move-result-object p0

    .line 49
    return-object p0

    .line 50
    :cond_1
    new-instance p0, Ljava/lang/AssertionError;

    .line 52
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 55
    throw p0

    .line 56
    :cond_2
    invoke-static {p0}, Lcom/squareup/okhttp/s$b;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 59
    move-result-object p0

    .line 60
    return-object p0
.end method

.method private static g(Ljava/lang/String;)Z
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    if-ge v1, v2, :cond_3

    .line 9
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 12
    move-result v2

    .line 13
    const/16 v3, 0x1f

    .line 15
    const/4 v4, 0x1

    .line 16
    if-le v2, v3, :cond_2

    .line 18
    const/16 v3, 0x7f

    .line 20
    if-lt v2, v3, :cond_0

    .line 22
    goto :goto_1

    .line 23
    :cond_0
    const-string v3, " #%/:?@[\\]"

    .line 25
    invoke-virtual {v3, v2}, Ljava/lang/String;->indexOf(I)I

    .line 28
    move-result v2

    .line 29
    const/4 v3, -0x1

    .line 30
    if-eq v2, v3, :cond_1

    .line 32
    return v4

    .line 33
    :cond_1
    add-int/lit8 v1, v1, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_2
    :goto_1
    return v4

    .line 37
    :cond_3
    return v0
.end method

.method private static h(Ljava/lang/String;II[BI)Z
    .locals 7

    .prologue
    .line 1
    move v0, p4

    .line 2
    :goto_0
    const/4 v1, 0x0

    .line 3
    if-ge p1, p2, :cond_8

    .line 5
    array-length v2, p3

    .line 6
    if-ne v0, v2, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    if-eq v0, p4, :cond_2

    .line 11
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 14
    move-result v2

    .line 15
    const/16 v3, 0x2e

    .line 17
    if-eq v2, v3, :cond_1

    .line 19
    return v1

    .line 20
    :cond_1
    add-int/lit8 p1, p1, 0x1

    .line 22
    :cond_2
    move v2, p1

    .line 23
    move v3, v1

    .line 24
    :goto_1
    if-ge v2, p2, :cond_6

    .line 26
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    .line 29
    move-result v4

    .line 30
    const/16 v5, 0x30

    .line 32
    if-lt v4, v5, :cond_6

    .line 34
    const/16 v6, 0x39

    .line 36
    if-le v4, v6, :cond_3

    .line 38
    goto :goto_2

    .line 39
    :cond_3
    if-nez v3, :cond_4

    .line 41
    if-eq p1, v2, :cond_4

    .line 43
    return v1

    .line 44
    :cond_4
    mul-int/lit8 v3, v3, 0xa

    .line 46
    add-int/2addr v3, v4

    .line 47
    sub-int/2addr v3, v5

    .line 48
    const/16 v4, 0xff

    .line 50
    if-le v3, v4, :cond_5

    .line 52
    return v1

    .line 53
    :cond_5
    add-int/lit8 v2, v2, 0x1

    .line 55
    goto :goto_1

    .line 56
    :cond_6
    :goto_2
    sub-int p1, v2, p1

    .line 58
    if-nez p1, :cond_7

    .line 60
    return v1

    .line 61
    :cond_7
    add-int/lit8 p1, v0, 0x1

    .line 63
    int-to-byte v1, v3

    .line 64
    aput-byte v1, p3, v0

    .line 66
    move v0, p1

    .line 67
    move p1, v2

    .line 68
    goto :goto_0

    .line 69
    :cond_8
    add-int/lit8 p4, p4, 0x4

    .line 71
    if-eq v0, p4, :cond_9

    .line 73
    return v1

    .line 74
    :cond_9
    const/4 p0, 0x1

    .line 75
    return p0
.end method

.method private static i(Ljava/lang/String;II)Ljava/net/InetAddress;
    .locals 12

    .prologue
    .line 1
    const/16 v0, 0x10

    .line 3
    new-array v1, v0, [B

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, -0x1

    .line 7
    move v4, v2

    .line 8
    move v5, v3

    .line 9
    move v6, v5

    .line 10
    :goto_0
    const/4 v7, 0x0

    .line 11
    if-ge p1, p2, :cond_c

    .line 13
    if-ne v4, v0, :cond_0

    .line 15
    return-object v7

    .line 16
    :cond_0
    add-int/lit8 v8, p1, 0x2

    .line 18
    const/4 v9, 0x2

    .line 19
    if-gt v8, p2, :cond_3

    .line 21
    const-string v10, "::"

    .line 23
    invoke-virtual {p0, p1, v10, v2, v9}, Ljava/lang/String;->regionMatches(ILjava/lang/String;II)Z

    .line 26
    move-result v10

    .line 27
    if-eqz v10, :cond_3

    .line 29
    if-eq v5, v3, :cond_1

    .line 31
    return-object v7

    .line 32
    :cond_1
    add-int/lit8 v4, v4, 0x2

    .line 34
    move v5, v4

    .line 35
    if-ne v8, p2, :cond_2

    .line 37
    goto :goto_5

    .line 38
    :cond_2
    move v6, v8

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    if-eqz v4, :cond_4

    .line 42
    const-string v8, ":"

    .line 44
    const/4 v10, 0x1

    .line 45
    invoke-virtual {p0, p1, v8, v2, v10}, Ljava/lang/String;->regionMatches(ILjava/lang/String;II)Z

    .line 48
    move-result v8

    .line 49
    if-eqz v8, :cond_5

    .line 51
    add-int/lit8 p1, p1, 0x1

    .line 53
    :cond_4
    move v6, p1

    .line 54
    goto :goto_1

    .line 55
    :cond_5
    const-string v8, "."

    .line 57
    invoke-virtual {p0, p1, v8, v2, v10}, Ljava/lang/String;->regionMatches(ILjava/lang/String;II)Z

    .line 60
    move-result p1

    .line 61
    if-eqz p1, :cond_7

    .line 63
    add-int/lit8 p1, v4, -0x2

    .line 65
    invoke-static {p0, v6, p2, v1, p1}, Lcom/squareup/okhttp/s$b;->h(Ljava/lang/String;II[BI)Z

    .line 68
    move-result p0

    .line 69
    if-nez p0, :cond_6

    .line 71
    return-object v7

    .line 72
    :cond_6
    add-int/lit8 v4, v4, 0x2

    .line 74
    goto :goto_5

    .line 75
    :cond_7
    return-object v7

    .line 76
    :goto_1
    move v8, v2

    .line 77
    move p1, v6

    .line 78
    :goto_2
    if-ge p1, p2, :cond_9

    .line 80
    invoke-virtual {p0, p1}, Ljava/lang/String;->charAt(I)C

    .line 83
    move-result v10

    .line 84
    invoke-static {v10}, Lcom/squareup/okhttp/s;->h(C)I

    .line 87
    move-result v10

    .line 88
    if-ne v10, v3, :cond_8

    .line 90
    goto :goto_3

    .line 91
    :cond_8
    shl-int/lit8 v8, v8, 0x4

    .line 93
    add-int/2addr v8, v10

    .line 94
    add-int/lit8 p1, p1, 0x1

    .line 96
    goto :goto_2

    .line 97
    :cond_9
    :goto_3
    sub-int v10, p1, v6

    .line 99
    if-eqz v10, :cond_b

    .line 101
    const/4 v11, 0x4

    .line 102
    if-le v10, v11, :cond_a

    .line 104
    goto :goto_4

    .line 105
    :cond_a
    add-int/lit8 v7, v4, 0x1

    .line 107
    ushr-int/lit8 v10, v8, 0x8

    .line 109
    and-int/lit16 v10, v10, 0xff

    .line 111
    int-to-byte v10, v10

    .line 112
    aput-byte v10, v1, v4

    .line 114
    add-int/2addr v4, v9

    .line 115
    and-int/lit16 v8, v8, 0xff

    .line 117
    int-to-byte v8, v8

    .line 118
    aput-byte v8, v1, v7

    .line 120
    goto :goto_0

    .line 121
    :cond_b
    :goto_4
    return-object v7

    .line 122
    :cond_c
    :goto_5
    if-eq v4, v0, :cond_e

    .line 124
    if-ne v5, v3, :cond_d

    .line 126
    return-object v7

    .line 127
    :cond_d
    sub-int p0, v4, v5

    .line 129
    rsub-int/lit8 p1, p0, 0x10

    .line 131
    invoke-static {v1, v5, v1, p1, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 134
    sub-int/2addr v0, v4

    .line 135
    add-int/2addr v0, v5

    .line 136
    invoke-static {v1, v5, v0, v2}, Ljava/util/Arrays;->fill([BIIB)V

    .line 139
    :cond_e
    :try_start_0
    invoke-static {v1}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    .line 142
    move-result-object p0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    .line 143
    return-object p0

    .line 144
    :catch_0
    new-instance p0, Ljava/lang/AssertionError;

    .line 146
    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    .line 149
    throw p0
.end method

.method private static j(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    invoke-static {p0}, Ljava/net/IDN;->toASCII(Ljava/lang/String;)Ljava/lang/String;

    .line 5
    move-result-object p0

    .line 6
    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 8
    invoke-virtual {p0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 11
    move-result-object p0

    .line 12
    invoke-virtual {p0}, Ljava/lang/String;->isEmpty()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    return-object v0

    .line 19
    :cond_0
    invoke-static {p0}, Lcom/squareup/okhttp/s$b;->g(Ljava/lang/String;)Z

    .line 22
    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    if-eqz v1, :cond_1

    .line 25
    return-object v0

    .line 26
    :cond_1
    return-object p0

    .line 27
    :catch_0
    return-object v0
.end method

.method private static s([B)Ljava/lang/String;
    .locals 8

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    move v2, v1

    .line 4
    move v3, v2

    .line 5
    :goto_0
    array-length v4, p0

    .line 6
    const/16 v5, 0x10

    .line 8
    if-ge v2, v4, :cond_2

    .line 10
    move v4, v2

    .line 11
    :goto_1
    if-ge v4, v5, :cond_0

    .line 13
    aget-byte v6, p0, v4

    .line 15
    if-nez v6, :cond_0

    .line 17
    add-int/lit8 v6, v4, 0x1

    .line 19
    aget-byte v6, p0, v6

    .line 21
    if-nez v6, :cond_0

    .line 23
    add-int/lit8 v4, v4, 0x2

    .line 25
    goto :goto_1

    .line 26
    :cond_0
    sub-int v5, v4, v2

    .line 28
    if-le v5, v3, :cond_1

    .line 30
    move v0, v2

    .line 31
    move v3, v5

    .line 32
    :cond_1
    add-int/lit8 v2, v4, 0x2

    .line 34
    goto :goto_0

    .line 35
    :cond_2
    new-instance v2, Lokio/l;

    .line 37
    invoke-direct {v2}, Lokio/l;-><init>()V

    .line 40
    :cond_3
    :goto_2
    array-length v4, p0

    .line 41
    if-ge v1, v4, :cond_6

    .line 43
    const/16 v4, 0x3a

    .line 45
    if-ne v1, v0, :cond_4

    .line 47
    invoke-virtual {v2, v4}, Lokio/l;->p0(I)Lokio/l;

    .line 50
    add-int/2addr v1, v3

    .line 51
    if-ne v1, v5, :cond_3

    .line 53
    invoke-virtual {v2, v4}, Lokio/l;->p0(I)Lokio/l;

    .line 56
    goto :goto_2

    .line 57
    :cond_4
    if-lez v1, :cond_5

    .line 59
    invoke-virtual {v2, v4}, Lokio/l;->p0(I)Lokio/l;

    .line 62
    :cond_5
    aget-byte v4, p0, v1

    .line 64
    and-int/lit16 v4, v4, 0xff

    .line 66
    shl-int/lit8 v4, v4, 0x8

    .line 68
    add-int/lit8 v6, v1, 0x1

    .line 70
    aget-byte v6, p0, v6

    .line 72
    and-int/lit16 v6, v6, 0xff

    .line 74
    or-int/2addr v4, v6

    .line 75
    int-to-long v6, v4

    .line 76
    invoke-virtual {v2, v6, v7}, Lokio/l;->t0(J)Lokio/l;

    .line 79
    add-int/lit8 v1, v1, 0x2

    .line 81
    goto :goto_2

    .line 82
    :cond_6
    invoke-virtual {v2}, Lokio/l;->r2()Ljava/lang/String;

    .line 85
    move-result-object p0

    .line 86
    return-object p0
.end method

.method private t(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, "."

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    const-string v0, "%2e"

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 14
    move-result p1

    .line 15
    if-eqz p1, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    return p1
.end method

.method private u(Ljava/lang/String;)Z
    .locals 1

    .prologue
    .line 1
    const-string v0, ".."

    .line 3
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    const-string v0, "%2e."

    .line 11
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 14
    move-result v0

    .line 15
    if-nez v0, :cond_1

    .line 17
    const-string v0, ".%2e"

    .line 19
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    const-string v0, "%2e%2e"

    .line 27
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 30
    move-result p1

    .line 31
    if-eqz p1, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 p1, 0x0

    .line 35
    return p1

    .line 36
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 37
    return p1
.end method

.method private static w(Ljava/lang/String;II)I
    .locals 8

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    :try_start_0
    const-string v4, ""

    .line 4
    const/4 v6, 0x0

    .line 5
    const/4 v7, 0x1

    .line 6
    const/4 v5, 0x0

    .line 7
    move-object v1, p0

    .line 8
    move v2, p1

    .line 9
    move v3, p2

    .line 10
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 13
    move-result-object p0

    .line 14
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    .line 17
    move-result p0
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    if-lez p0, :cond_0

    .line 20
    const p1, 0xffff

    .line 23
    if-gt p0, p1, :cond_0

    .line 25
    return p0

    .line 26
    :catch_0
    :cond_0
    return v0
.end method

.method private y()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v1

    .line 7
    add-int/lit8 v1, v1, -0x1

    .line 9
    invoke-interface {v0, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 12
    move-result-object v0

    .line 13
    check-cast v0, Ljava/lang/String;

    .line 15
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    .line 18
    move-result v0

    .line 19
    const-string v1, ""

    .line 21
    if-eqz v0, :cond_0

    .line 23
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 25
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    .line 28
    move-result v0

    .line 29
    if-nez v0, :cond_0

    .line 31
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 33
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 36
    move-result v2

    .line 37
    add-int/lit8 v2, v2, -0x1

    .line 39
    invoke-interface {v0, v2, v1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 42
    return-void

    .line 43
    :cond_0
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 45
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 48
    return-void
.end method


# virtual methods
.method public C(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v3, " \"\'<>#"

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x1

    .line 12
    const/4 v6, 0x1

    .line 13
    move-object v0, p1

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/squareup/okhttp/s;->P(Ljava/lang/String;)Ljava/util/List;

    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    iput-object p1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 26
    return-object p0
.end method

.method D()Lcom/squareup/okhttp/s$b;
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 3
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    const/4 v3, 0x1

    .line 10
    if-ge v2, v0, :cond_0

    .line 12
    iget-object v4, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 14
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v4

    .line 18
    check-cast v4, Ljava/lang/String;

    .line 20
    iget-object v5, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 22
    const-string v6, "[]"

    .line 24
    invoke-static {v4, v6, v3, v1, v3}, Lcom/squareup/okhttp/s;->f(Ljava/lang/String;Ljava/lang/String;ZZZ)Ljava/lang/String;

    .line 27
    move-result-object v3

    .line 28
    invoke-interface {v5, v2, v3}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 31
    add-int/lit8 v2, v2, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 36
    if-eqz v0, :cond_2

    .line 38
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 41
    move-result v0

    .line 42
    move v2, v1

    .line 43
    :goto_1
    if-ge v2, v0, :cond_2

    .line 45
    iget-object v4, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 47
    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 50
    move-result-object v4

    .line 51
    move-object v5, v4

    .line 52
    check-cast v5, Ljava/lang/String;

    .line 54
    if-eqz v5, :cond_1

    .line 56
    iget-object v4, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 58
    invoke-virtual {v5}, Ljava/lang/String;->length()I

    .line 61
    move-result v7

    .line 62
    const/4 v6, 0x0

    .line 63
    const-string v8, "\\^`{|}"

    .line 65
    const/4 v9, 0x1

    .line 66
    const/4 v10, 0x1

    .line 67
    const/4 v11, 0x1

    .line 68
    invoke-static/range {v5 .. v11}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 71
    move-result-object v5

    .line 72
    invoke-interface {v4, v2, v5}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 75
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_2
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->h:Ljava/lang/String;

    .line 80
    if-eqz v0, :cond_3

    .line 82
    const-string v2, " \"#<>\\^`{|}"

    .line 84
    invoke-static {v0, v2, v3, v1, v1}, Lcom/squareup/okhttp/s;->f(Ljava/lang/String;Ljava/lang/String;ZZZ)Ljava/lang/String;

    .line 87
    move-result-object v0

    .line 88
    iput-object v0, p0, Lcom/squareup/okhttp/s$b;->h:Ljava/lang/String;

    .line 90
    :cond_3
    return-object p0
.end method

.method public F(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 8

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 11
    move-result v3

    .line 12
    const/4 v2, 0x0

    .line 13
    const-string v4, " \"\'<>#&="

    .line 15
    const/4 v5, 0x1

    .line 16
    const/4 v6, 0x1

    .line 17
    const/4 v7, 0x1

    .line 18
    move-object v1, p1

    .line 19
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1}, Lcom/squareup/okhttp/s$b;->E(Ljava/lang/String;)V

    .line 26
    return-object p0

    .line 27
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 29
    const-string v0, "encodedName == null"

    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p1
.end method

.method public G(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 8

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-object p0

    .line 8
    :cond_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 11
    move-result v3

    .line 12
    const/4 v2, 0x0

    .line 13
    const-string v4, " \"\'<>#&="

    .line 15
    const/4 v5, 0x0

    .line 16
    const/4 v6, 0x1

    .line 17
    const/4 v7, 0x1

    .line 18
    move-object v1, p1

    .line 19
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 22
    move-result-object p1

    .line 23
    invoke-direct {p0, p1}, Lcom/squareup/okhttp/s$b;->E(Ljava/lang/String;)V

    .line 26
    return-object p0

    .line 27
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 29
    const-string v0, "name == null"

    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p1
.end method

.method public H(I)Lcom/squareup/okhttp/s$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 3
    invoke-interface {v0, p1}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    .line 6
    iget-object p1, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 8
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 11
    move-result p1

    .line 12
    if-eqz p1, :cond_0

    .line 14
    iget-object p1, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 16
    const-string v0, ""

    .line 18
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    :cond_0
    return-object p0
.end method

.method public J(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    const-string v0, "http"

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    iput-object v0, p0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 13
    return-object p0

    .line 14
    :cond_0
    const-string v0, "https"

    .line 16
    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 19
    move-result v1

    .line 20
    if-eqz v1, :cond_1

    .line 22
    iput-object v0, p0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 27
    const-string v1, "unexpected scheme: "

    .line 29
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 32
    move-result-object p1

    .line 33
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    throw v0

    .line 37
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 39
    const-string v0, "scheme == null"

    .line 41
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 44
    throw p1
.end method

.method public L(ILjava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    const-string v3, " \"<>^`{}|/\\?#"

    .line 12
    const/4 v4, 0x1

    .line 13
    move-object v0, p2

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p2

    .line 18
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 20
    invoke-interface {v1, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 23
    invoke-direct {p0, p2}, Lcom/squareup/okhttp/s$b;->t(Ljava/lang/String;)Z

    .line 26
    move-result p1

    .line 27
    if-nez p1, :cond_0

    .line 29
    invoke-direct {p0, p2}, Lcom/squareup/okhttp/s$b;->u(Ljava/lang/String;)Z

    .line 32
    move-result p1

    .line 33
    if-nez p1, :cond_0

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    const-string p2, "unexpected path segment: "

    .line 40
    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    move-result-object p2

    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p1

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 50
    const-string p2, "encodedPathSegment == null"

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1
.end method

.method public M(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/squareup/okhttp/s$b;->F(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/squareup/okhttp/s$b;->b(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/s$b;

    .line 7
    return-object p0
.end method

.method public N(ILjava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p2, :cond_1

    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v5, 0x0

    .line 8
    const/4 v6, 0x1

    .line 9
    const/4 v1, 0x0

    .line 10
    const-string v3, " \"<>^`{}|/\\?#"

    .line 12
    const/4 v4, 0x0

    .line 13
    move-object v0, p2

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p2

    .line 18
    invoke-direct {p0, p2}, Lcom/squareup/okhttp/s$b;->t(Ljava/lang/String;)Z

    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_0

    .line 24
    invoke-direct {p0, p2}, Lcom/squareup/okhttp/s$b;->u(Ljava/lang/String;)Z

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_0

    .line 30
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 32
    invoke-interface {v0, p1, p2}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 38
    const-string p2, "unexpected path segment: "

    .line 40
    invoke-virtual {p2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 43
    move-result-object p2

    .line 44
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 47
    throw p1

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 50
    const-string p2, "pathSegment == null"

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1
.end method

.method public O(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Lcom/squareup/okhttp/s$b;->G(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;

    .line 4
    invoke-virtual {p0, p1, p2}, Lcom/squareup/okhttp/s$b;->d(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/s$b;

    .line 7
    return-object p0
.end method

.method public S(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v3, " \"\':;<=>@[]^`{}|/\\?#"

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    move-object v0, p1

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/squareup/okhttp/s$b;->b:Ljava/lang/String;

    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 23
    const-string v0, "username == null"

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1
.end method

.method public a(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 6

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v3

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x1

    .line 9
    const/4 v2, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/squareup/okhttp/s$b;->B(Ljava/lang/String;IIZZ)V

    .line 15
    return-object v0

    .line 16
    :cond_0
    move-object v0, p0

    .line 17
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    const-string v1, "encodedPathSegment == null"

    .line 21
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 8

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    iput-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 19
    move-result v3

    .line 20
    const/4 v2, 0x0

    .line 21
    const-string v4, " \"\'<>#&="

    .line 23
    const/4 v5, 0x1

    .line 24
    const/4 v6, 0x1

    .line 25
    const/4 v7, 0x1

    .line 26
    move-object v1, p1

    .line 27
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    iget-object p1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 36
    if-eqz p2, :cond_1

    .line 38
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 41
    move-result v2

    .line 42
    const/4 v1, 0x0

    .line 43
    const-string v3, " \"\'<>#&="

    .line 45
    const/4 v4, 0x1

    .line 46
    const/4 v5, 0x1

    .line 47
    const/4 v6, 0x1

    .line 48
    move-object v0, p2

    .line 49
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 52
    move-result-object p2

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 p2, 0x0

    .line 55
    :goto_0
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 58
    return-object p0

    .line 59
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 61
    const-string p2, "encodedName == null"

    .line 63
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    throw p1
.end method

.method public c(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 6

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v3

    .line 7
    const/4 v4, 0x0

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v2, 0x0

    .line 10
    move-object v0, p0

    .line 11
    move-object v1, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/squareup/okhttp/s$b;->B(Ljava/lang/String;IIZZ)V

    .line 15
    return-object v0

    .line 16
    :cond_0
    move-object v0, p0

    .line 17
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    const-string v1, "pathSegment == null"

    .line 21
    invoke-direct {p1, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 8

    .prologue
    .line 1
    if-eqz p1, :cond_2

    .line 3
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 5
    if-nez v0, :cond_0

    .line 7
    new-instance v0, Ljava/util/ArrayList;

    .line 9
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    iput-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 16
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 19
    move-result v3

    .line 20
    const/4 v2, 0x0

    .line 21
    const-string v4, " \"\'<>#&="

    .line 23
    const/4 v5, 0x0

    .line 24
    const/4 v6, 0x1

    .line 25
    const/4 v7, 0x1

    .line 26
    move-object v1, p1

    .line 27
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 30
    move-result-object p1

    .line 31
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    iget-object p1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 36
    if-eqz p2, :cond_1

    .line 38
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 41
    move-result v2

    .line 42
    const/4 v1, 0x0

    .line 43
    const-string v3, " \"\'<>#&="

    .line 45
    const/4 v4, 0x0

    .line 46
    const/4 v5, 0x1

    .line 47
    const/4 v6, 0x1

    .line 48
    move-object v0, p2

    .line 49
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 52
    move-result-object p2

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/4 p2, 0x0

    .line 55
    :goto_0
    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 58
    return-object p0

    .line 59
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 61
    const-string p2, "name == null"

    .line 63
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 66
    throw p1
.end method

.method public e()Lcom/squareup/okhttp/s;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->d:Ljava/lang/String;

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Lcom/squareup/okhttp/s;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, p0, v1}, Lcom/squareup/okhttp/s;-><init>(Lcom/squareup/okhttp/s$b;Lcom/squareup/okhttp/s$a;)V

    .line 15
    return-object v0

    .line 16
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 18
    const-string v1, "host == null"

    .line 20
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    throw v0

    .line 24
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 26
    const-string v1, "scheme == null"

    .line 28
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 31
    throw v0
.end method

.method k()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/squareup/okhttp/s$b;->e:I

    .line 3
    const/4 v1, -0x1

    .line 4
    if-eq v0, v1, :cond_0

    .line 6
    return v0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 9
    invoke-static {v0}, Lcom/squareup/okhttp/s;->i(Ljava/lang/String;)I

    .line 12
    move-result v0

    .line 13
    return v0
.end method

.method public l(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v3, ""

    .line 10
    const/4 v4, 0x1

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x0

    .line 13
    move-object v0, p1

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iput-object p1, p0, Lcom/squareup/okhttp/s$b;->h:Ljava/lang/String;

    .line 22
    return-object p0
.end method

.method public m(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v3, " \"\':;<=>@[]^`{}|/\\?#"

    .line 10
    const/4 v4, 0x1

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    move-object v0, p1

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 23
    const-string v0, "encodedPassword == null"

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1
.end method

.method public n(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    const-string v0, "/"

    .line 5
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x0

    .line 12
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 15
    move-result v1

    .line 16
    invoke-direct {p0, p1, v0, v1}, Lcom/squareup/okhttp/s$b;->I(Ljava/lang/String;II)V

    .line 19
    return-object p0

    .line 20
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 22
    const-string v1, "unexpected encodedPath: "

    .line 24
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 31
    throw v0

    .line 32
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 34
    const-string v0, "encodedPath == null"

    .line 36
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 39
    throw p1
.end method

.method public o(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v3, " \"\'<>#"

    .line 10
    const/4 v4, 0x1

    .line 11
    const/4 v5, 0x1

    .line 12
    const/4 v6, 0x1

    .line 13
    move-object v0, p1

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    invoke-static {p1}, Lcom/squareup/okhttp/s;->P(Ljava/lang/String;)Ljava/util/List;

    .line 21
    move-result-object p1

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p1, 0x0

    .line 24
    :goto_0
    iput-object p1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 26
    return-object p0
.end method

.method public p(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v3, " \"\':;<=>@[]^`{}|/\\?#"

    .line 10
    const/4 v4, 0x1

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    move-object v0, p1

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/squareup/okhttp/s$b;->b:Ljava/lang/String;

    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 23
    const-string v0, "encodedUsername == null"

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1
.end method

.method public q(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v3, ""

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x0

    .line 13
    move-object v0, p1

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    const/4 p1, 0x0

    .line 20
    :goto_0
    iput-object p1, p0, Lcom/squareup/okhttp/s$b;->h:Ljava/lang/String;

    .line 22
    return-object p0
.end method

.method public r(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 2

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    const/4 v0, 0x0

    .line 4
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 7
    move-result v1

    .line 8
    invoke-static {p1, v0, v1}, Lcom/squareup/okhttp/s$b;->f(Ljava/lang/String;II)Ljava/lang/String;

    .line 11
    move-result-object v0

    .line 12
    if-eqz v0, :cond_0

    .line 14
    iput-object v0, p0, Lcom/squareup/okhttp/s$b;->d:Ljava/lang/String;

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 19
    const-string v1, "unexpected host: "

    .line 21
    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 24
    move-result-object p1

    .line 25
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    throw v0

    .line 29
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 31
    const-string v0, "host == null"

    .line 33
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 36
    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 8
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    const-string v1, "://"

    .line 13
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 16
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->b:Ljava/lang/String;

    .line 18
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 21
    move-result v1

    .line 22
    const/16 v2, 0x3a

    .line 24
    if-eqz v1, :cond_0

    .line 26
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 28
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_2

    .line 34
    :cond_0
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->b:Ljava/lang/String;

    .line 36
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 39
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 41
    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_1

    .line 47
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 50
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 52
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 55
    :cond_1
    const/16 v1, 0x40

    .line 57
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    :cond_2
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->d:Ljava/lang/String;

    .line 62
    invoke-virtual {v1, v2}, Ljava/lang/String;->indexOf(I)I

    .line 65
    move-result v1

    .line 66
    const/4 v3, -0x1

    .line 67
    if-eq v1, v3, :cond_3

    .line 69
    const/16 v1, 0x5b

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 74
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->d:Ljava/lang/String;

    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 79
    const/16 v1, 0x5d

    .line 81
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 84
    goto :goto_0

    .line 85
    :cond_3
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->d:Ljava/lang/String;

    .line 87
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    :goto_0
    invoke-virtual {p0}, Lcom/squareup/okhttp/s$b;->k()I

    .line 93
    move-result v1

    .line 94
    iget-object v3, p0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 96
    invoke-static {v3}, Lcom/squareup/okhttp/s;->i(Ljava/lang/String;)I

    .line 99
    move-result v3

    .line 100
    if-eq v1, v3, :cond_4

    .line 102
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 105
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 108
    :cond_4
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 110
    invoke-static {v0, v1}, Lcom/squareup/okhttp/s;->B(Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 113
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 115
    if-eqz v1, :cond_5

    .line 117
    const/16 v1, 0x3f

    .line 119
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 122
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 124
    invoke-static {v0, v1}, Lcom/squareup/okhttp/s;->w(Ljava/lang/StringBuilder;Ljava/util/List;)V

    .line 127
    :cond_5
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->h:Ljava/lang/String;

    .line 129
    if-eqz v1, :cond_6

    .line 131
    const/16 v1, 0x23

    .line 133
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 136
    iget-object v1, p0, Lcom/squareup/okhttp/s$b;->h:Ljava/lang/String;

    .line 138
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 141
    :cond_6
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 144
    move-result-object v0

    .line 145
    return-object v0
.end method

.method v(Lcom/squareup/okhttp/s;Ljava/lang/String;)Lcom/squareup/okhttp/s$b$a;
    .locals 18

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 8
    move-result v2

    .line 9
    const/4 v7, 0x0

    .line 10
    invoke-direct {v0, v1, v7, v2}, Lcom/squareup/okhttp/s$b;->P(Ljava/lang/String;II)I

    .line 13
    move-result v3

    .line 14
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 17
    move-result v2

    .line 18
    invoke-direct {v0, v1, v3, v2}, Lcom/squareup/okhttp/s$b;->Q(Ljava/lang/String;II)I

    .line 21
    move-result v8

    .line 22
    invoke-static {v1, v3, v8}, Lcom/squareup/okhttp/s$b;->K(Ljava/lang/String;II)I

    .line 25
    move-result v2

    .line 26
    const/4 v9, -0x1

    .line 27
    if-eq v2, v9, :cond_2

    .line 29
    const/4 v5, 0x0

    .line 30
    const/4 v6, 0x6

    .line 31
    const/4 v2, 0x1

    .line 32
    const-string v4, "https:"

    .line 34
    invoke-virtual/range {v1 .. v6}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 37
    move-result v2

    .line 38
    if-eqz v2, :cond_0

    .line 40
    const-string v1, "https"

    .line 42
    iput-object v1, v0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 44
    add-int/lit8 v3, v3, 0x6

    .line 46
    move-object/from16 v1, p2

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    const/4 v5, 0x0

    .line 50
    const/4 v6, 0x5

    .line 51
    const/4 v2, 0x1

    .line 52
    const-string v4, "http:"

    .line 54
    move-object/from16 v1, p2

    .line 56
    invoke-virtual/range {v1 .. v6}, Ljava/lang/String;->regionMatches(ZILjava/lang/String;II)Z

    .line 59
    move-result v2

    .line 60
    if-eqz v2, :cond_1

    .line 62
    const-string v2, "http"

    .line 64
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 66
    add-int/lit8 v3, v3, 0x5

    .line 68
    goto :goto_0

    .line 69
    :cond_1
    sget-object v1, Lcom/squareup/okhttp/s$b$a;->UNSUPPORTED_SCHEME:Lcom/squareup/okhttp/s$b$a;

    .line 71
    return-object v1

    .line 72
    :cond_2
    if-eqz p1, :cond_12

    .line 74
    invoke-static/range {p1 .. p1}, Lcom/squareup/okhttp/s;->a(Lcom/squareup/okhttp/s;)Ljava/lang/String;

    .line 77
    move-result-object v2

    .line 78
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 80
    :goto_0
    invoke-static {v1, v3, v8}, Lcom/squareup/okhttp/s$b;->R(Ljava/lang/String;II)I

    .line 83
    move-result v2

    .line 84
    const/4 v4, 0x2

    .line 85
    const/16 v10, 0x3f

    .line 87
    const/16 v11, 0x23

    .line 89
    if-ge v2, v4, :cond_6

    .line 91
    if-eqz p1, :cond_6

    .line 93
    invoke-static/range {p1 .. p1}, Lcom/squareup/okhttp/s;->a(Lcom/squareup/okhttp/s;)Ljava/lang/String;

    .line 96
    move-result-object v4

    .line 97
    iget-object v5, v0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 99
    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 102
    move-result v4

    .line 103
    if-nez v4, :cond_3

    .line 105
    goto :goto_1

    .line 106
    :cond_3
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/okhttp/s;->p()Ljava/lang/String;

    .line 109
    move-result-object v2

    .line 110
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->b:Ljava/lang/String;

    .line 112
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/okhttp/s;->l()Ljava/lang/String;

    .line 115
    move-result-object v2

    .line 116
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 118
    invoke-static/range {p1 .. p1}, Lcom/squareup/okhttp/s;->c(Lcom/squareup/okhttp/s;)Ljava/lang/String;

    .line 121
    move-result-object v2

    .line 122
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->d:Ljava/lang/String;

    .line 124
    invoke-static/range {p1 .. p1}, Lcom/squareup/okhttp/s;->d(Lcom/squareup/okhttp/s;)I

    .line 127
    move-result v2

    .line 128
    iput v2, v0, Lcom/squareup/okhttp/s$b;->e:I

    .line 130
    iget-object v2, v0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 132
    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 135
    iget-object v2, v0, Lcom/squareup/okhttp/s$b;->f:Ljava/util/List;

    .line 137
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/okhttp/s;->n()Ljava/util/List;

    .line 140
    move-result-object v4

    .line 141
    invoke-interface {v2, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 144
    if-eq v3, v8, :cond_4

    .line 146
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 149
    move-result v2

    .line 150
    if-ne v2, v11, :cond_5

    .line 152
    :cond_4
    invoke-virtual/range {p1 .. p1}, Lcom/squareup/okhttp/s;->o()Ljava/lang/String;

    .line 155
    move-result-object v2

    .line 156
    invoke-virtual {v0, v2}, Lcom/squareup/okhttp/s$b;->o(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;

    .line 159
    :cond_5
    const/16 v17, 0x1

    .line 161
    goto/16 :goto_6

    .line 163
    :cond_6
    :goto_1
    add-int/2addr v3, v2

    .line 164
    move v2, v3

    .line 165
    move v13, v7

    .line 166
    move v14, v13

    .line 167
    :goto_2
    const-string v3, "@/\\?#"

    .line 169
    invoke-static {v1, v2, v8, v3}, Lcom/squareup/okhttp/s;->b(Ljava/lang/String;IILjava/lang/String;)I

    .line 172
    move-result v15

    .line 173
    if-eq v15, v8, :cond_7

    .line 175
    invoke-virtual {v1, v15}, Ljava/lang/String;->charAt(I)C

    .line 178
    move-result v3

    .line 179
    goto :goto_3

    .line 180
    :cond_7
    move v3, v9

    .line 181
    :goto_3
    if-eq v3, v9, :cond_c

    .line 183
    if-eq v3, v11, :cond_c

    .line 185
    const/16 v4, 0x2f

    .line 187
    if-eq v3, v4, :cond_c

    .line 189
    const/16 v4, 0x5c

    .line 191
    if-eq v3, v4, :cond_c

    .line 193
    if-eq v3, v10, :cond_c

    .line 195
    const/16 v4, 0x40

    .line 197
    if-eq v3, v4, :cond_8

    .line 199
    const/16 v17, 0x1

    .line 201
    goto :goto_2

    .line 202
    :cond_8
    const-string v3, "%40"

    .line 204
    if-nez v13, :cond_b

    .line 206
    const-string v4, ":"

    .line 208
    invoke-static {v1, v2, v15, v4}, Lcom/squareup/okhttp/s;->b(Ljava/lang/String;IILjava/lang/String;)I

    .line 211
    move-result v4

    .line 212
    const/4 v6, 0x0

    .line 213
    const/4 v7, 0x1

    .line 214
    move-object v5, v3

    .line 215
    move v3, v4

    .line 216
    const-string v4, " \"\':;<=>@[]^`{}|/\\?#"

    .line 218
    move-object/from16 v16, v5

    .line 220
    const/4 v5, 0x1

    .line 221
    move-object/from16 v12, v16

    .line 223
    const/16 v17, 0x1

    .line 225
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 228
    move-result-object v2

    .line 229
    if-eqz v14, :cond_9

    .line 231
    new-instance v1, Ljava/lang/StringBuilder;

    .line 233
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 236
    iget-object v4, v0, Lcom/squareup/okhttp/s$b;->b:Ljava/lang/String;

    .line 238
    invoke-static {v1, v4, v12, v2}, Landroidx/fragment/app/v0;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 241
    move-result-object v2

    .line 242
    :cond_9
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->b:Ljava/lang/String;

    .line 244
    if-eq v3, v15, :cond_a

    .line 246
    add-int/lit8 v2, v3, 0x1

    .line 248
    const/4 v6, 0x0

    .line 249
    const/4 v7, 0x1

    .line 250
    const-string v4, " \"\':;<=>@[]^`{}|/\\?#"

    .line 252
    const/4 v5, 0x1

    .line 253
    move-object/from16 v1, p2

    .line 255
    move v3, v15

    .line 256
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 259
    move-result-object v2

    .line 260
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 262
    move/from16 v13, v17

    .line 264
    goto :goto_4

    .line 265
    :cond_a
    move v3, v15

    .line 266
    :goto_4
    move-object/from16 v1, p2

    .line 268
    move/from16 v14, v17

    .line 270
    goto :goto_5

    .line 271
    :cond_b
    move-object v12, v3

    .line 272
    move v3, v15

    .line 273
    const/16 v17, 0x1

    .line 275
    new-instance v15, Ljava/lang/StringBuilder;

    .line 277
    invoke-direct {v15}, Ljava/lang/StringBuilder;-><init>()V

    .line 280
    iget-object v1, v0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 282
    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 285
    invoke-virtual {v15, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 288
    const/4 v6, 0x0

    .line 289
    const/4 v7, 0x1

    .line 290
    const-string v4, " \"\':;<=>@[]^`{}|/\\?#"

    .line 292
    const/4 v5, 0x1

    .line 293
    move-object/from16 v1, p2

    .line 295
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 298
    move-result-object v2

    .line 299
    invoke-virtual {v15, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 302
    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 305
    move-result-object v2

    .line 306
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 308
    :goto_5
    add-int/lit8 v15, v3, 0x1

    .line 310
    move v2, v15

    .line 311
    goto/16 :goto_2

    .line 313
    :cond_c
    move v3, v15

    .line 314
    const/16 v17, 0x1

    .line 316
    invoke-static {v1, v2, v3}, Lcom/squareup/okhttp/s$b;->A(Ljava/lang/String;II)I

    .line 319
    move-result v4

    .line 320
    add-int/lit8 v5, v4, 0x1

    .line 322
    if-ge v5, v3, :cond_d

    .line 324
    invoke-static {v1, v2, v4}, Lcom/squareup/okhttp/s$b;->f(Ljava/lang/String;II)Ljava/lang/String;

    .line 327
    move-result-object v2

    .line 328
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->d:Ljava/lang/String;

    .line 330
    invoke-static {v1, v5, v3}, Lcom/squareup/okhttp/s$b;->w(Ljava/lang/String;II)I

    .line 333
    move-result v2

    .line 334
    iput v2, v0, Lcom/squareup/okhttp/s$b;->e:I

    .line 336
    if-ne v2, v9, :cond_e

    .line 338
    sget-object v1, Lcom/squareup/okhttp/s$b$a;->INVALID_PORT:Lcom/squareup/okhttp/s$b$a;

    .line 340
    return-object v1

    .line 341
    :cond_d
    invoke-static {v1, v2, v4}, Lcom/squareup/okhttp/s$b;->f(Ljava/lang/String;II)Ljava/lang/String;

    .line 344
    move-result-object v2

    .line 345
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->d:Ljava/lang/String;

    .line 347
    iget-object v2, v0, Lcom/squareup/okhttp/s$b;->a:Ljava/lang/String;

    .line 349
    invoke-static {v2}, Lcom/squareup/okhttp/s;->i(Ljava/lang/String;)I

    .line 352
    move-result v2

    .line 353
    iput v2, v0, Lcom/squareup/okhttp/s$b;->e:I

    .line 355
    :cond_e
    iget-object v2, v0, Lcom/squareup/okhttp/s$b;->d:Ljava/lang/String;

    .line 357
    if-nez v2, :cond_f

    .line 359
    sget-object v1, Lcom/squareup/okhttp/s$b$a;->INVALID_HOST:Lcom/squareup/okhttp/s$b$a;

    .line 361
    return-object v1

    .line 362
    :cond_f
    :goto_6
    const-string v2, "?#"

    .line 364
    invoke-static {v1, v3, v8, v2}, Lcom/squareup/okhttp/s;->b(Ljava/lang/String;IILjava/lang/String;)I

    .line 367
    move-result v2

    .line 368
    invoke-direct {v0, v1, v3, v2}, Lcom/squareup/okhttp/s$b;->I(Ljava/lang/String;II)V

    .line 371
    if-ge v2, v8, :cond_10

    .line 373
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 376
    move-result v3

    .line 377
    if-ne v3, v10, :cond_10

    .line 379
    const-string v3, "#"

    .line 381
    invoke-static {v1, v2, v8, v3}, Lcom/squareup/okhttp/s;->b(Ljava/lang/String;IILjava/lang/String;)I

    .line 384
    move-result v3

    .line 385
    add-int/lit8 v2, v2, 0x1

    .line 387
    const/4 v6, 0x1

    .line 388
    const/4 v7, 0x1

    .line 389
    const-string v4, " \"\'<>#"

    .line 391
    const/4 v5, 0x1

    .line 392
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 395
    move-result-object v2

    .line 396
    invoke-static {v2}, Lcom/squareup/okhttp/s;->P(Ljava/lang/String;)Ljava/util/List;

    .line 399
    move-result-object v2

    .line 400
    iput-object v2, v0, Lcom/squareup/okhttp/s$b;->g:Ljava/util/List;

    .line 402
    move v2, v3

    .line 403
    :cond_10
    if-ge v2, v8, :cond_11

    .line 405
    invoke-virtual {v1, v2}, Ljava/lang/String;->charAt(I)C

    .line 408
    move-result v3

    .line 409
    if-ne v3, v11, :cond_11

    .line 411
    add-int/lit8 v2, v2, 0x1

    .line 413
    const/4 v6, 0x0

    .line 414
    const/4 v7, 0x0

    .line 415
    const-string v4, ""

    .line 417
    const/4 v5, 0x1

    .line 418
    move v3, v8

    .line 419
    invoke-static/range {v1 .. v7}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 422
    move-result-object v1

    .line 423
    iput-object v1, v0, Lcom/squareup/okhttp/s$b;->h:Ljava/lang/String;

    .line 425
    :cond_11
    sget-object v1, Lcom/squareup/okhttp/s$b$a;->SUCCESS:Lcom/squareup/okhttp/s$b$a;

    .line 427
    return-object v1

    .line 428
    :cond_12
    sget-object v1, Lcom/squareup/okhttp/s$b$a;->MISSING_SCHEME:Lcom/squareup/okhttp/s$b$a;

    .line 430
    return-object v1
.end method

.method public x(Ljava/lang/String;)Lcom/squareup/okhttp/s$b;
    .locals 7

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 6
    move-result v2

    .line 7
    const/4 v1, 0x0

    .line 8
    const-string v3, " \"\':;<=>@[]^`{}|/\\?#"

    .line 10
    const/4 v4, 0x0

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v6, 0x1

    .line 13
    move-object v0, p1

    .line 14
    invoke-static/range {v0 .. v6}, Lcom/squareup/okhttp/s;->e(Ljava/lang/String;IILjava/lang/String;ZZZ)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lcom/squareup/okhttp/s$b;->c:Ljava/lang/String;

    .line 20
    return-object p0

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 23
    const-string v0, "password == null"

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1
.end method

.method public z(I)Lcom/squareup/okhttp/s$b;
    .locals 2

    .prologue
    .line 1
    if-lez p1, :cond_0

    .line 3
    const v0, 0xffff

    .line 6
    if-gt p1, v0, :cond_0

    .line 8
    iput p1, p0, Lcom/squareup/okhttp/s$b;->e:I

    .line 10
    return-object p0

    .line 11
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 13
    const-string v1, "unexpected port: "

    .line 15
    invoke-static {v1, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 22
    throw v0
.end method
