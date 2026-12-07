.class public final Lcom/google/common/base/o0;
.super Ljava/lang/Object;
.source "Splitter.java"


# annotations
.annotation build Lcom/google/common/annotations/b;
    emulated = true
.end annotation

.annotation runtime Lcom/google/common/base/k;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/common/base/o0$h;,
        Lcom/google/common/base/o0$f;,
        Lcom/google/common/base/o0$g;
    }
.end annotation


# instance fields
.field private final a:Lcom/google/common/base/e;

.field private final b:Z

.field private final c:Lcom/google/common/base/o0$h;

.field private final d:I


# direct methods
.method private constructor <init>(Lcom/google/common/base/o0$h;)V
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "strategy"
        }
    .end annotation

    .prologue
    .line 6
    sget-object v0, Lcom/google/common/base/e$y;->c:Lcom/google/common/base/e;

    const v1, 0x7fffffff

    const/4 v2, 0x0

    .line 7
    invoke-direct {p0, p1, v2, v0, v1}, Lcom/google/common/base/o0;-><init>(Lcom/google/common/base/o0$h;ZLcom/google/common/base/e;I)V

    return-void
.end method

.method private constructor <init>(Lcom/google/common/base/o0$h;ZLcom/google/common/base/e;I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "strategy",
            "omitEmptyStrings",
            "trimmer",
            "limit"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/common/base/o0;->c:Lcom/google/common/base/o0$h;

    .line 3
    iput-boolean p2, p0, Lcom/google/common/base/o0;->b:Z

    .line 4
    iput-object p3, p0, Lcom/google/common/base/o0;->a:Lcom/google/common/base/e;

    .line 5
    iput p4, p0, Lcom/google/common/base/o0;->d:I

    return-void
.end method

.method static a(Lcom/google/common/base/o0;Ljava/lang/CharSequence;)Ljava/util/Iterator;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/base/o0;->c:Lcom/google/common/base/o0$h;

    .line 3
    invoke-interface {v0, p0, p1}, Lcom/google/common/base/o0$h;->a(Lcom/google/common/base/o0;Ljava/lang/CharSequence;)Ljava/util/Iterator;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method static synthetic b(Lcom/google/common/base/o0;)Lcom/google/common/base/e;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lcom/google/common/base/o0;->a:Lcom/google/common/base/e;

    .line 3
    return-object p0
.end method

.method static synthetic c(Lcom/google/common/base/o0;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Lcom/google/common/base/o0;->b:Z

    .line 3
    return p0
.end method

.method static synthetic d(Lcom/google/common/base/o0;)I
    .locals 0

    .prologue
    .line 1
    iget p0, p0, Lcom/google/common/base/o0;->d:I

    .line 3
    return p0
.end method

.method public static e(I)Lcom/google/common/base/o0;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "length"
        }
    .end annotation

    .prologue
    .line 1
    if-lez p0, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    const-string v1, "The length may not be less than 1"

    .line 8
    invoke-static {v0, v1}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 11
    new-instance v0, Lcom/google/common/base/o0;

    .line 13
    new-instance v1, Lcom/google/common/base/o0$d;

    .line 15
    invoke-direct {v1, p0}, Lcom/google/common/base/o0$d;-><init>(I)V

    .line 18
    invoke-direct {v0, v1}, Lcom/google/common/base/o0;-><init>(Lcom/google/common/base/o0$h;)V

    .line 21
    return-object v0
.end method

.method public static h(C)Lcom/google/common/base/o0;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "separator"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/e$m;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/common/base/e$m;-><init>(C)V

    .line 6
    invoke-static {v0}, Lcom/google/common/base/o0;->i(Lcom/google/common/base/e;)Lcom/google/common/base/o0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static i(Lcom/google/common/base/e;)Lcom/google/common/base/o0;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "separatorMatcher"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Lcom/google/common/base/o0;

    .line 6
    new-instance v1, Lcom/google/common/base/o0$a;

    .line 8
    invoke-direct {v1, p0}, Lcom/google/common/base/o0$a;-><init>(Lcom/google/common/base/e;)V

    .line 11
    invoke-direct {v0, v1}, Lcom/google/common/base/o0;-><init>(Lcom/google/common/base/o0$h;)V

    .line 14
    return-object v0
.end method

.method public static j(Ljava/lang/String;)Lcom/google/common/base/o0;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "separator"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    const/4 v2, 0x1

    .line 7
    if-eqz v0, :cond_0

    .line 9
    move v0, v2

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    move v0, v1

    .line 12
    :goto_0
    const-string v3, "The separator may not be the empty string."

    .line 14
    invoke-static {v0, v3}, Lcom/google/common/base/j0;->e(ZLjava/lang/Object;)V

    .line 17
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 20
    move-result v0

    .line 21
    if-ne v0, v2, :cond_1

    .line 23
    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    .line 26
    move-result p0

    .line 27
    invoke-static {p0}, Lcom/google/common/base/o0;->h(C)Lcom/google/common/base/o0;

    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_1
    new-instance v0, Lcom/google/common/base/o0;

    .line 34
    new-instance v1, Lcom/google/common/base/o0$b;

    .line 36
    invoke-direct {v1, p0}, Lcom/google/common/base/o0$b;-><init>(Ljava/lang/String;)V

    .line 39
    invoke-direct {v0, v1}, Lcom/google/common/base/o0;-><init>(Lcom/google/common/base/o0$h;)V

    .line 42
    return-object v0
.end method

.method public static k(Ljava/util/regex/Pattern;)Lcom/google/common/base/o0;
    .locals 1
    .annotation build Lcom/google/common/annotations/c;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "separatorPattern"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/z;

    .line 3
    invoke-direct {v0, p0}, Lcom/google/common/base/z;-><init>(Ljava/util/regex/Pattern;)V

    .line 6
    invoke-static {v0}, Lcom/google/common/base/o0;->m(Lcom/google/common/base/h;)Lcom/google/common/base/o0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static l(Ljava/lang/String;)Lcom/google/common/base/o0;
    .locals 0
    .annotation build Lcom/google/common/annotations/c;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "separatorPattern"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Lcom/google/common/base/i0;->a(Ljava/lang/String;)Lcom/google/common/base/h;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lcom/google/common/base/o0;->m(Lcom/google/common/base/h;)Lcom/google/common/base/o0;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method static m(Lcom/google/common/base/h;)Lcom/google/common/base/o0;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "separatorPattern"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, ""

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/common/base/h;->d(Ljava/lang/CharSequence;)Lcom/google/common/base/g;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lcom/google/common/base/z$a;

    .line 9
    iget-object v0, v0, Lcom/google/common/base/z$a;->a:Ljava/util/regex/Matcher;

    .line 11
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 14
    move-result v0

    .line 15
    xor-int/lit8 v0, v0, 0x1

    .line 17
    const-string v1, "The pattern may not match the empty string: %s"

    .line 19
    invoke-static {v0, v1, p0}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 22
    new-instance v0, Lcom/google/common/base/o0;

    .line 24
    new-instance v1, Lcom/google/common/base/o0$c;

    .line 26
    invoke-direct {v1, p0}, Lcom/google/common/base/o0$c;-><init>(Lcom/google/common/base/h;)V

    .line 29
    invoke-direct {v0, v1}, Lcom/google/common/base/o0;-><init>(Lcom/google/common/base/o0$h;)V

    .line 32
    return-object v0
.end method

.method private p(Ljava/lang/CharSequence;)Ljava/util/Iterator;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sequence"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            ")",
            "Ljava/util/Iterator<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/base/o0;->c:Lcom/google/common/base/o0$h;

    .line 3
    invoke-interface {v0, p0, p1}, Lcom/google/common/base/o0$h;->a(Lcom/google/common/base/o0;Ljava/lang/CharSequence;)Ljava/util/Iterator;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method


# virtual methods
.method public f(I)Lcom/google/common/base/o0;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "maxItems"
        }
    .end annotation

    .prologue
    .line 1
    if-lez p1, :cond_0

    .line 3
    const/4 v0, 0x1

    .line 4
    goto :goto_0

    .line 5
    :cond_0
    const/4 v0, 0x0

    .line 6
    :goto_0
    const-string v1, "must be greater than zero: %s"

    .line 8
    invoke-static {v0, v1, p1}, Lcom/google/common/base/j0;->k(ZLjava/lang/String;I)V

    .line 11
    new-instance v0, Lcom/google/common/base/o0;

    .line 13
    iget-object v1, p0, Lcom/google/common/base/o0;->c:Lcom/google/common/base/o0$h;

    .line 15
    iget-boolean v2, p0, Lcom/google/common/base/o0;->b:Z

    .line 17
    iget-object v3, p0, Lcom/google/common/base/o0;->a:Lcom/google/common/base/e;

    .line 19
    invoke-direct {v0, v1, v2, v3, p1}, Lcom/google/common/base/o0;-><init>(Lcom/google/common/base/o0$h;ZLcom/google/common/base/e;I)V

    .line 22
    return-object v0
.end method

.method public g()Lcom/google/common/base/o0;
    .locals 5

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/o0;

    .line 3
    iget-object v1, p0, Lcom/google/common/base/o0;->c:Lcom/google/common/base/o0$h;

    .line 5
    iget-object v2, p0, Lcom/google/common/base/o0;->a:Lcom/google/common/base/e;

    .line 7
    iget v3, p0, Lcom/google/common/base/o0;->d:I

    .line 9
    const/4 v4, 0x1

    .line 10
    invoke-direct {v0, v1, v4, v2, v3}, Lcom/google/common/base/o0;-><init>(Lcom/google/common/base/o0$h;ZLcom/google/common/base/e;I)V

    .line 13
    return-object v0
.end method

.method public n(Ljava/lang/CharSequence;)Ljava/lang/Iterable;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "sequence"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            ")",
            "Ljava/lang/Iterable<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Lcom/google/common/base/o0$e;

    .line 6
    invoke-direct {v0, p0, p1}, Lcom/google/common/base/o0$e;-><init>(Lcom/google/common/base/o0;Ljava/lang/CharSequence;)V

    .line 9
    return-object v0
.end method

.method public o(Ljava/lang/CharSequence;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sequence"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    iget-object v0, p0, Lcom/google/common/base/o0;->c:Lcom/google/common/base/o0$h;

    .line 6
    invoke-interface {v0, p0, p1}, Lcom/google/common/base/o0$h;->a(Lcom/google/common/base/o0;Ljava/lang/CharSequence;)Ljava/util/Iterator;

    .line 9
    move-result-object p1

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    .line 12
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 15
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 18
    move-result v1

    .line 19
    if-eqz v1, :cond_0

    .line 21
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 24
    move-result-object v1

    .line 25
    check-cast v1, Ljava/lang/String;

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public q()Lcom/google/common/base/o0;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/google/common/base/e$c0;->f:Lcom/google/common/base/e;

    .line 3
    invoke-virtual {p0, v0}, Lcom/google/common/base/o0;->r(Lcom/google/common/base/e;)Lcom/google/common/base/o0;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public r(Lcom/google/common/base/e;)Lcom/google/common/base/o0;
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "trimmer"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 4
    new-instance v0, Lcom/google/common/base/o0;

    .line 6
    iget-object v1, p0, Lcom/google/common/base/o0;->c:Lcom/google/common/base/o0$h;

    .line 8
    iget-boolean v2, p0, Lcom/google/common/base/o0;->b:Z

    .line 10
    iget v3, p0, Lcom/google/common/base/o0;->d:I

    .line 12
    invoke-direct {v0, v1, v2, p1, v3}, Lcom/google/common/base/o0;-><init>(Lcom/google/common/base/o0$h;ZLcom/google/common/base/e;I)V

    .line 15
    return-object v0
.end method

.method public s(C)Lcom/google/common/base/o0$f;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "separator"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/base/o0;->h(C)Lcom/google/common/base/o0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/common/base/o0;->t(Lcom/google/common/base/o0;)Lcom/google/common/base/o0$f;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public t(Lcom/google/common/base/o0;)Lcom/google/common/base/o0$f;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "keyValueSplitter"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/common/base/o0$f;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Lcom/google/common/base/o0$f;-><init>(Lcom/google/common/base/o0;Lcom/google/common/base/o0;Lcom/google/common/base/o0$a;)V

    .line 7
    return-object v0
.end method

.method public u(Ljava/lang/String;)Lcom/google/common/base/o0$f;
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "separator"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p1}, Lcom/google/common/base/o0;->j(Ljava/lang/String;)Lcom/google/common/base/o0;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Lcom/google/common/base/o0;->t(Lcom/google/common/base/o0;)Lcom/google/common/base/o0$f;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
