.class Lcom/google/android/material/color/m$c;
.super Ljava/lang/Object;
.source "ColorResourcesTableCreator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/android/material/color/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation


# static fields
.field private static final f:S = 0x120s

.field private static final g:I = 0x80


# instance fields
.field private final a:Lcom/google/android/material/color/m$e;

.field private final b:Lcom/google/android/material/color/m$d;

.field private final c:Lcom/google/android/material/color/m$h;

.field private final d:Lcom/google/android/material/color/m$h;

.field private final e:Lcom/google/android/material/color/m$k;


# direct methods
.method constructor <init>(Lcom/google/android/material/color/m$d;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/material/color/m$d;",
            "Ljava/util/List<",
            "Lcom/google/android/material/color/m$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/material/color/m$c;->b:Lcom/google/android/material/color/m$d;

    .line 6
    new-instance p1, Lcom/google/android/material/color/m$h;

    .line 8
    invoke-direct {p0, p2}, Lcom/google/android/material/color/m$c;->b(Ljava/util/List;)[Ljava/lang/String;

    .line 11
    move-result-object v0

    .line 12
    const/4 v1, 0x0

    .line 13
    invoke-direct {p1, v1, v0}, Lcom/google/android/material/color/m$h;-><init>(Z[Ljava/lang/String;)V

    .line 16
    iput-object p1, p0, Lcom/google/android/material/color/m$c;->c:Lcom/google/android/material/color/m$h;

    .line 18
    new-instance p1, Lcom/google/android/material/color/m$h;

    .line 20
    invoke-direct {p0, p2}, Lcom/google/android/material/color/m$c;->a(Ljava/util/List;)[Ljava/lang/String;

    .line 23
    move-result-object v0

    .line 24
    const/4 v1, 0x1

    .line 25
    invoke-direct {p1, v1, v0}, Lcom/google/android/material/color/m$h;-><init>(Z[Ljava/lang/String;)V

    .line 28
    iput-object p1, p0, Lcom/google/android/material/color/m$c;->d:Lcom/google/android/material/color/m$h;

    .line 30
    new-instance p1, Lcom/google/android/material/color/m$k;

    .line 32
    invoke-direct {p1, p2}, Lcom/google/android/material/color/m$k;-><init>(Ljava/util/List;)V

    .line 35
    iput-object p1, p0, Lcom/google/android/material/color/m$c;->e:Lcom/google/android/material/color/m$k;

    .line 37
    new-instance p1, Lcom/google/android/material/color/m$e;

    .line 39
    const/16 p2, 0x120

    .line 41
    invoke-virtual {p0}, Lcom/google/android/material/color/m$c;->c()I

    .line 44
    move-result v0

    .line 45
    const/16 v1, 0x200

    .line 47
    invoke-direct {p1, v1, p2, v0}, Lcom/google/android/material/color/m$e;-><init>(SSI)V

    .line 50
    iput-object p1, p0, Lcom/google/android/material/color/m$c;->a:Lcom/google/android/material/color/m$e;

    .line 52
    return-void
.end method

.method private a(Ljava/util/List;)[Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/color/m$b;",
            ">;)[",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 4
    move-result v0

    .line 5
    new-array v0, v0, [Ljava/lang/String;

    .line 7
    const/4 v1, 0x0

    .line 8
    :goto_0
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 11
    move-result v2

    .line 12
    if-ge v1, v2, :cond_0

    .line 14
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 17
    move-result-object v2

    .line 18
    check-cast v2, Lcom/google/android/material/color/m$b;

    .line 20
    invoke-static {v2}, Lcom/google/android/material/color/m$b;->b(Lcom/google/android/material/color/m$b;)Ljava/lang/String;

    .line 23
    move-result-object v2

    .line 24
    aput-object v2, v0, v1

    .line 26
    add-int/lit8 v1, v1, 0x1

    .line 28
    goto :goto_0

    .line 29
    :cond_0
    return-object v0
.end method

.method private b(Ljava/util/List;)[Ljava/lang/String;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/google/android/material/color/m$b;",
            ">;)[",
            "Ljava/lang/String;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_1

    .line 8
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/google/android/material/color/m$b;

    .line 14
    invoke-static {p1}, Lcom/google/android/material/color/m$b;->d(Lcom/google/android/material/color/m$b;)B

    .line 17
    move-result p1

    .line 18
    new-array v0, p1, [Ljava/lang/String;

    .line 20
    :goto_0
    add-int/lit8 v2, p1, -0x1

    .line 22
    if-ge v1, v2, :cond_0

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    .line 26
    const-string v3, "?"

    .line 28
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    add-int/lit8 v3, v1, 0x1

    .line 33
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 36
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 39
    move-result-object v2

    .line 40
    aput-object v2, v0, v1

    .line 42
    move v1, v3

    .line 43
    goto :goto_0

    .line 44
    :cond_0
    const-string p1, "color"

    .line 46
    aput-object p1, v0, v2

    .line 48
    return-object v0

    .line 49
    :cond_1
    new-array p1, v1, [Ljava/lang/String;

    .line 51
    return-object p1
.end method


# virtual methods
.method c()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/color/m$c;->c:Lcom/google/android/material/color/m$h;

    .line 3
    invoke-virtual {v0}, Lcom/google/android/material/color/m$h;->a()I

    .line 6
    move-result v0

    .line 7
    add-int/lit16 v0, v0, 0x120

    .line 9
    iget-object v1, p0, Lcom/google/android/material/color/m$c;->d:Lcom/google/android/material/color/m$h;

    .line 11
    invoke-virtual {v1}, Lcom/google/android/material/color/m$h;->a()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v0, v1

    .line 16
    iget-object v1, p0, Lcom/google/android/material/color/m$c;->e:Lcom/google/android/material/color/m$k;

    .line 18
    invoke-virtual {v1}, Lcom/google/android/material/color/m$k;->b()I

    .line 21
    move-result v1

    .line 22
    add-int/2addr v0, v1

    .line 23
    return v0
.end method

.method d(Ljava/io/ByteArrayOutputStream;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/material/color/m$c;->a:Lcom/google/android/material/color/m$e;

    .line 3
    invoke-virtual {v0, p1}, Lcom/google/android/material/color/m$e;->a(Ljava/io/ByteArrayOutputStream;)V

    .line 6
    iget-object v0, p0, Lcom/google/android/material/color/m$c;->b:Lcom/google/android/material/color/m$d;

    .line 8
    invoke-static {v0}, Lcom/google/android/material/color/m$d;->a(Lcom/google/android/material/color/m$d;)I

    .line 11
    move-result v0

    .line 12
    invoke-static {v0}, Lcom/google/android/material/color/m;->d(I)[B

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p1, v0}, Ljava/io/OutputStream;->write([B)V

    .line 19
    iget-object v0, p0, Lcom/google/android/material/color/m$c;->b:Lcom/google/android/material/color/m$d;

    .line 21
    invoke-static {v0}, Lcom/google/android/material/color/m$d;->b(Lcom/google/android/material/color/m$d;)Ljava/lang/String;

    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {v0}, Ljava/lang/String;->toCharArray()[C

    .line 28
    move-result-object v0

    .line 29
    const/4 v1, 0x0

    .line 30
    move v2, v1

    .line 31
    :goto_0
    const/16 v3, 0x80

    .line 33
    if-ge v2, v3, :cond_1

    .line 35
    array-length v3, v0

    .line 36
    if-ge v2, v3, :cond_0

    .line 38
    aget-char v3, v0, v2

    .line 40
    invoke-static {v3}, Lcom/google/android/material/color/m;->a(C)[B

    .line 43
    move-result-object v3

    .line 44
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write([B)V

    .line 47
    goto :goto_1

    .line 48
    :cond_0
    invoke-static {v1}, Lcom/google/android/material/color/m;->a(C)[B

    .line 51
    move-result-object v3

    .line 52
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write([B)V

    .line 55
    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 57
    goto :goto_0

    .line 58
    :cond_1
    const/16 v0, 0x120

    .line 60
    invoke-static {v0}, Lcom/google/android/material/color/m;->d(I)[B

    .line 63
    move-result-object v2

    .line 64
    invoke-virtual {p1, v2}, Ljava/io/OutputStream;->write([B)V

    .line 67
    invoke-static {v1}, Lcom/google/android/material/color/m;->d(I)[B

    .line 70
    move-result-object v2

    .line 71
    invoke-virtual {p1, v2}, Ljava/io/OutputStream;->write([B)V

    .line 74
    iget-object v2, p0, Lcom/google/android/material/color/m$c;->c:Lcom/google/android/material/color/m$h;

    .line 76
    invoke-virtual {v2}, Lcom/google/android/material/color/m$h;->a()I

    .line 79
    move-result v2

    .line 80
    add-int/2addr v2, v0

    .line 81
    invoke-static {v2}, Lcom/google/android/material/color/m;->d(I)[B

    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {p1, v0}, Ljava/io/OutputStream;->write([B)V

    .line 88
    invoke-static {v1}, Lcom/google/android/material/color/m;->d(I)[B

    .line 91
    move-result-object v0

    .line 92
    invoke-virtual {p1, v0}, Ljava/io/OutputStream;->write([B)V

    .line 95
    invoke-static {v1}, Lcom/google/android/material/color/m;->d(I)[B

    .line 98
    move-result-object v0

    .line 99
    invoke-virtual {p1, v0}, Ljava/io/OutputStream;->write([B)V

    .line 102
    iget-object v0, p0, Lcom/google/android/material/color/m$c;->c:Lcom/google/android/material/color/m$h;

    .line 104
    invoke-virtual {v0, p1}, Lcom/google/android/material/color/m$h;->c(Ljava/io/ByteArrayOutputStream;)V

    .line 107
    iget-object v0, p0, Lcom/google/android/material/color/m$c;->d:Lcom/google/android/material/color/m$h;

    .line 109
    invoke-virtual {v0, p1}, Lcom/google/android/material/color/m$h;->c(Ljava/io/ByteArrayOutputStream;)V

    .line 112
    iget-object v0, p0, Lcom/google/android/material/color/m$c;->e:Lcom/google/android/material/color/m$k;

    .line 114
    invoke-virtual {v0, p1}, Lcom/google/android/material/color/m$k;->c(Ljava/io/ByteArrayOutputStream;)V

    .line 117
    return-void
.end method
