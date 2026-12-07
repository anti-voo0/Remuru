.class public final Lcom/squareup/okhttp/l$b;
.super Ljava/lang/Object;
.source "ConnectionSpec.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/squareup/okhttp/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private a:Z

.field private b:[Ljava/lang/String;

.field private c:[Ljava/lang/String;

.field private d:Z


# direct methods
.method public constructor <init>(Lcom/squareup/okhttp/l;)V
    .locals 1

    .prologue
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {p1}, Lcom/squareup/okhttp/l;->a(Lcom/squareup/okhttp/l;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/squareup/okhttp/l$b;->a:Z

    .line 5
    invoke-static {p1}, Lcom/squareup/okhttp/l;->b(Lcom/squareup/okhttp/l;)[Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/squareup/okhttp/l$b;->b:[Ljava/lang/String;

    .line 6
    invoke-static {p1}, Lcom/squareup/okhttp/l;->c(Lcom/squareup/okhttp/l;)[Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/squareup/okhttp/l$b;->c:[Ljava/lang/String;

    .line 7
    invoke-static {p1}, Lcom/squareup/okhttp/l;->d(Lcom/squareup/okhttp/l;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/squareup/okhttp/l$b;->d:Z

    return-void
.end method

.method constructor <init>(Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p1, p0, Lcom/squareup/okhttp/l$b;->a:Z

    return-void
.end method

.method static synthetic a(Lcom/squareup/okhttp/l$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/squareup/okhttp/l$b;->a:Z

    .line 3
    return p0
.end method

.method static synthetic b(Lcom/squareup/okhttp/l$b;)[Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/squareup/okhttp/l$b;->b:[Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic c(Lcom/squareup/okhttp/l$b;)[Ljava/lang/String;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/squareup/okhttp/l$b;->c:[Ljava/lang/String;

    .line 3
    return-object p0
.end method

.method static synthetic d(Lcom/squareup/okhttp/l$b;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/squareup/okhttp/l$b;->d:Z

    .line 3
    return p0
.end method


# virtual methods
.method public e()Lcom/squareup/okhttp/l$b;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/l$b;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/squareup/okhttp/l$b;->b:[Ljava/lang/String;

    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    const-string v1, "no cipher suites for cleartext connections"

    .line 13
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    throw v0
.end method

.method public f()Lcom/squareup/okhttp/l$b;
    .locals 2

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/l$b;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lcom/squareup/okhttp/l$b;->c:[Ljava/lang/String;

    .line 8
    return-object p0

    .line 9
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 11
    const-string v1, "no TLS versions for cleartext connections"

    .line 13
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    throw v0
.end method

.method public g()Lcom/squareup/okhttp/l;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/squareup/okhttp/l;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1}, Lcom/squareup/okhttp/l;-><init>(Lcom/squareup/okhttp/l$b;Lcom/squareup/okhttp/l$a;)V

    .line 7
    return-object v0
.end method

.method public varargs h([Lcom/squareup/okhttp/i;)Lcom/squareup/okhttp/l$b;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/l$b;->a:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v0, p1

    .line 6
    new-array v0, v0, [Ljava/lang/String;

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, p1

    .line 10
    if-ge v1, v2, :cond_0

    .line 12
    aget-object v2, p1, v1

    .line 14
    iget-object v2, v2, Lcom/squareup/okhttp/i;->javaName:Ljava/lang/String;

    .line 16
    aput-object v2, v0, v1

    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0, v0}, Lcom/squareup/okhttp/l$b;->i([Ljava/lang/String;)Lcom/squareup/okhttp/l$b;

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    const-string v0, "no cipher suites for cleartext connections"

    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p1
.end method

.method public varargs i([Ljava/lang/String;)Lcom/squareup/okhttp/l$b;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/l$b;->a:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v0, p1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, [Ljava/lang/String;

    .line 14
    iput-object p1, p0, Lcom/squareup/okhttp/l$b;->b:[Ljava/lang/String;

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    const-string v0, "At least one cipher suite is required"

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    const-string v0, "no cipher suites for cleartext connections"

    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p1
.end method

.method public j(Z)Lcom/squareup/okhttp/l$b;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/l$b;->a:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iput-boolean p1, p0, Lcom/squareup/okhttp/l$b;->d:Z

    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 10
    const-string v0, "no TLS extensions for cleartext connections"

    .line 12
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    throw p1
.end method

.method public varargs k([Lcom/squareup/okhttp/d0;)Lcom/squareup/okhttp/l$b;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/l$b;->a:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v0, p1

    .line 6
    new-array v0, v0, [Ljava/lang/String;

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    array-length v2, p1

    .line 10
    if-ge v1, v2, :cond_0

    .line 12
    aget-object v2, p1, v1

    .line 14
    iget-object v2, v2, Lcom/squareup/okhttp/d0;->javaName:Ljava/lang/String;

    .line 16
    aput-object v2, v0, v1

    .line 18
    add-int/lit8 v1, v1, 0x1

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p0, v0}, Lcom/squareup/okhttp/l$b;->l([Ljava/lang/String;)Lcom/squareup/okhttp/l$b;

    .line 24
    return-object p0

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    const-string v0, "no TLS versions for cleartext connections"

    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p1
.end method

.method public varargs l([Ljava/lang/String;)Lcom/squareup/okhttp/l$b;
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lcom/squareup/okhttp/l$b;->a:Z

    .line 3
    if-eqz v0, :cond_1

    .line 5
    array-length v0, p1

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {p1}, [Ljava/lang/String;->clone()Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, [Ljava/lang/String;

    .line 14
    iput-object p1, p0, Lcom/squareup/okhttp/l$b;->c:[Ljava/lang/String;

    .line 16
    return-object p0

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 19
    const-string v0, "At least one TLS version is required"

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1

    .line 25
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 27
    const-string v0, "no TLS versions for cleartext connections"

    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 32
    throw p1
.end method
