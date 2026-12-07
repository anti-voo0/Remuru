.class final Lnet/time4j/format/expert/p;
.super Ljava/lang/Object;
.source "LocalizedGMTProcessor.java"

# interfaces
.implements Lnet/time4j/format/expert/i;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lnet/time4j/format/expert/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lnet/time4j/format/expert/i<",
        "Lnet/time4j/tz/k;",
        ">;"
    }
.end annotation


# static fields
.field private static final i:Lnet/time4j/tz/p;

.field private static final j:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Ljava/util/Locale;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private static final k:Ljava/util/concurrent/ConcurrentMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentMap<",
            "Ljava/util/Locale;",
            "Lnet/time4j/format/expert/p$a;",
            ">;"
        }
    .end annotation
.end field

.field static final synthetic l:Z


# instance fields
.field private final a:Z

.field private final b:Z

.field private final c:Z

.field private final d:Ljava/util/Locale;

.field private final e:Ljava/lang/String;

.field private final f:Ljava/lang/String;

.field private final g:C

.field private final h:Lnet/time4j/format/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const v0, 0xfd20

    .line 4
    invoke-static {v0}, Lnet/time4j/tz/p;->s(I)Lnet/time4j/tz/p;

    .line 7
    move-result-object v0

    .line 8
    sput-object v0, Lnet/time4j/format/expert/p;->i:Lnet/time4j/tz/p;

    .line 10
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 12
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 15
    sput-object v0, Lnet/time4j/format/expert/p;->j:Ljava/util/concurrent/ConcurrentMap;

    .line 17
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    .line 19
    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 22
    sput-object v0, Lnet/time4j/format/expert/p;->k:Ljava/util/concurrent/ConcurrentMap;

    .line 24
    return-void
.end method

.method constructor <init>(Z)V
    .locals 9

    .prologue
    .line 1
    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const/16 v7, 0x30

    sget-object v8, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    const/4 v2, 0x1

    const/4 v3, 0x0

    const-string v5, "+"

    const-string v6, "-"

    move-object v0, p0

    move v1, p1

    invoke-direct/range {v0 .. v8}, Lnet/time4j/format/expert/p;-><init>(ZZZLjava/util/Locale;Ljava/lang/String;Ljava/lang/String;CLnet/time4j/format/g;)V

    return-void
.end method

.method private constructor <init>(ZZZLjava/util/Locale;Ljava/lang/String;Ljava/lang/String;CLnet/time4j/format/g;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-boolean p1, p0, Lnet/time4j/format/expert/p;->a:Z

    .line 4
    iput-boolean p2, p0, Lnet/time4j/format/expert/p;->b:Z

    .line 5
    iput-boolean p3, p0, Lnet/time4j/format/expert/p;->c:Z

    .line 6
    iput-object p4, p0, Lnet/time4j/format/expert/p;->d:Ljava/util/Locale;

    .line 7
    iput-object p5, p0, Lnet/time4j/format/expert/p;->e:Ljava/lang/String;

    .line 8
    iput-object p6, p0, Lnet/time4j/format/expert/p;->f:Ljava/lang/String;

    .line 9
    iput-char p7, p0, Lnet/time4j/format/expert/p;->g:C

    .line 10
    iput-object p8, p0, Lnet/time4j/format/expert/p;->h:Lnet/time4j/format/g;

    return-void
.end method

.method private static g(CC)Z
    .locals 2

    .prologue
    .line 1
    if-eq p0, p1, :cond_1

    .line 3
    invoke-static {p0}, Ljava/lang/Character;->toUpperCase(C)C

    .line 6
    move-result v0

    .line 7
    invoke-static {p1}, Ljava/lang/Character;->toUpperCase(C)C

    .line 10
    move-result v1

    .line 11
    if-eq v0, v1, :cond_1

    .line 13
    invoke-static {p0}, Ljava/lang/Character;->toLowerCase(C)C

    .line 16
    move-result p0

    .line 17
    invoke-static {p1}, Ljava/lang/Character;->toLowerCase(C)C

    .line 20
    move-result p1

    .line 21
    if-ne p0, p1, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/4 p0, 0x0

    .line 25
    return p0

    .line 26
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 27
    return p0
.end method

.method private static h(Ljava/util/Locale;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/expert/p;->j:Ljava/util/concurrent/ConcurrentMap;

    .line 3
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v1

    .line 7
    check-cast v1, Ljava/lang/String;

    .line 9
    if-nez v1, :cond_0

    .line 11
    sget-object v1, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 13
    invoke-virtual {v1, p0}, Lnet/time4j/tz/p;->p(Ljava/util/Locale;)Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-interface {v0, p0, v1}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    move-result-object p0

    .line 21
    check-cast p0, Ljava/lang/String;

    .line 23
    if-eqz p0, :cond_0

    .line 25
    return-object p0

    .line 26
    :cond_0
    return-object v1
.end method

.method private static i(Lnet/time4j/engine/p;Lnet/time4j/engine/d;)Lnet/time4j/tz/p;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/a;->d:Lnet/time4j/engine/c;

    .line 3
    invoke-interface {p1, v0}, Lnet/time4j/engine/d;->c(Lnet/time4j/engine/c;)Z

    .line 6
    move-result v1

    .line 7
    if-eqz v1, :cond_0

    .line 9
    invoke-interface {p1, v0}, Lnet/time4j/engine/d;->a(Lnet/time4j/engine/c;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Lnet/time4j/tz/k;

    .line 15
    instance-of v0, p1, Lnet/time4j/tz/p;

    .line 17
    if-eqz v0, :cond_0

    .line 19
    check-cast p1, Lnet/time4j/tz/p;

    .line 21
    return-object p1

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 24
    new-instance v0, Ljava/lang/StringBuilder;

    .line 26
    const-string v1, "Cannot extract timezone offset from format attributes for: "

    .line 28
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 31
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 37
    move-result-object p0

    .line 38
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 41
    throw p1
.end method

.method private static j(Ljava/util/Locale;)Lnet/time4j/format/expert/p$a;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/expert/p;->k:Ljava/util/concurrent/ConcurrentMap;

    .line 3
    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lnet/time4j/format/expert/p$a;

    .line 9
    if-nez v0, :cond_2

    .line 11
    sget-object v1, Lnet/time4j/format/expert/p;->i:Lnet/time4j/tz/p;

    .line 13
    invoke-virtual {v1, p0}, Lnet/time4j/tz/p;->p(Ljava/util/Locale;)Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 20
    move-result v2

    .line 21
    const/4 v3, 0x0

    .line 22
    :goto_0
    if-ge v3, v2, :cond_2

    .line 24
    invoke-virtual {v1, v3}, Ljava/lang/String;->charAt(I)C

    .line 27
    move-result v4

    .line 28
    const/16 v5, 0xb1

    .line 30
    if-ne v4, v5, :cond_1

    .line 32
    const-string v0, "hh"

    .line 34
    invoke-virtual {v1, v0, v3}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 37
    move-result v0

    .line 38
    add-int/lit8 v0, v0, 0x2

    .line 40
    const-string v2, "mm"

    .line 42
    invoke-virtual {v1, v2, v0}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    .line 45
    move-result v2

    .line 46
    new-instance v4, Lnet/time4j/format/expert/p$a;

    .line 48
    invoke-virtual {v1, v0, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 51
    move-result-object v0

    .line 52
    add-int/lit8 v2, v2, 0x2

    .line 54
    invoke-direct {v4, v1, v0, v3, v2}, Lnet/time4j/format/expert/p$a;-><init>(Ljava/lang/String;Ljava/lang/String;II)V

    .line 57
    sget-object v0, Lnet/time4j/format/expert/p;->k:Ljava/util/concurrent/ConcurrentMap;

    .line 59
    invoke-interface {v0, p0, v4}, Ljava/util/concurrent/ConcurrentMap;->putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    move-result-object p0

    .line 63
    check-cast p0, Lnet/time4j/format/expert/p$a;

    .line 65
    if-eqz p0, :cond_0

    .line 67
    return-object p0

    .line 68
    :cond_0
    return-object v4

    .line 69
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_2
    return-object v0
.end method

.method private static k(Ljava/lang/CharSequence;IC)I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/4 v2, 0x2

    .line 4
    if-ge v0, v2, :cond_4

    .line 6
    add-int v2, p1, v0

    .line 8
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v3

    .line 12
    const/16 v4, -0x3e8

    .line 14
    if-lt v2, v3, :cond_1

    .line 16
    if-nez v0, :cond_0

    .line 18
    return v4

    .line 19
    :cond_0
    not-int p0, v1

    .line 20
    return p0

    .line 21
    :cond_1
    invoke-interface {p0, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 24
    move-result v2

    .line 25
    sub-int/2addr v2, p2

    .line 26
    if-ltz v2, :cond_2

    .line 28
    const/16 v3, 0x9

    .line 30
    if-gt v2, v3, :cond_2

    .line 32
    mul-int/lit8 v1, v1, 0xa

    .line 34
    add-int/2addr v1, v2

    .line 35
    add-int/lit8 v0, v0, 0x1

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    if-nez v0, :cond_3

    .line 40
    return v4

    .line 41
    :cond_3
    not-int p0, v1

    .line 42
    return p0

    .line 43
    :cond_4
    return v1
.end method

.method private static l(Ljava/lang/CharSequence;IC)I
    .locals 5

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    move v1, v0

    .line 3
    :goto_0
    const/4 v2, 0x2

    .line 4
    if-ge v0, v2, :cond_2

    .line 6
    add-int v2, p1, v0

    .line 8
    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    .line 11
    move-result v3

    .line 12
    const/16 v4, -0x3e8

    .line 14
    if-lt v2, v3, :cond_0

    .line 16
    return v4

    .line 17
    :cond_0
    invoke-interface {p0, v2}, Ljava/lang/CharSequence;->charAt(I)C

    .line 20
    move-result v2

    .line 21
    sub-int/2addr v2, p2

    .line 22
    if-ltz v2, :cond_1

    .line 24
    const/16 v3, 0x9

    .line 26
    if-gt v2, v3, :cond_1

    .line 28
    mul-int/lit8 v1, v1, 0xa

    .line 30
    add-int/2addr v1, v2

    .line 31
    add-int/lit8 v0, v0, 0x1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    return v4

    .line 35
    :cond_2
    return v1
.end method

.method private static m(Ljava/lang/CharSequence;IILjava/util/Locale;Z)I
    .locals 6

    .prologue
    .line 1
    invoke-static {p3}, Lnet/time4j/format/expert/p;->h(Ljava/util/Locale;)Ljava/lang/String;

    .line 4
    move-result-object p3

    .line 5
    const-string v0, "UT"

    .line 7
    const-string v1, "GMT"

    .line 9
    const-string v2, "UTC"

    .line 11
    filled-new-array {v1, p3, v2, v0}, [Ljava/lang/String;

    .line 14
    move-result-object p3

    .line 15
    const/4 v0, 0x0

    .line 16
    move v1, v0

    .line 17
    :goto_0
    const/4 v2, 0x4

    .line 18
    if-ge v1, v2, :cond_3

    .line 20
    aget-object v2, p3, v1

    .line 22
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    .line 25
    move-result v3

    .line 26
    sub-int v4, p1, p2

    .line 28
    if-lt v4, v3, :cond_2

    .line 30
    add-int v4, p2, v3

    .line 32
    invoke-interface {p0, p2, v4}, Ljava/lang/CharSequence;->subSequence(II)Ljava/lang/CharSequence;

    .line 35
    move-result-object v4

    .line 36
    invoke-interface {v4}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    .line 39
    move-result-object v4

    .line 40
    if-eqz p4, :cond_0

    .line 42
    invoke-virtual {v4, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 45
    move-result v5

    .line 46
    if-nez v5, :cond_1

    .line 48
    :cond_0
    if-nez p4, :cond_2

    .line 50
    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v2

    .line 54
    if-eqz v2, :cond_2

    .line 56
    :cond_1
    return v3

    .line 57
    :cond_2
    add-int/lit8 v1, v1, 0x1

    .line 59
    goto :goto_0

    .line 60
    :cond_3
    return v0
.end method


# virtual methods
.method public a()Lnet/time4j/engine/q;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lnet/time4j/format/expert/f0;->TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;

    .line 3
    return-object v0
.end method

.method public b(Lnet/time4j/engine/q;)Lnet/time4j/format/expert/i;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/q<",
            "Lnet/time4j/tz/k;",
            ">;)",
            "Lnet/time4j/format/expert/i<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    return-object p0
.end method

.method public c(Lnet/time4j/format/expert/c;Lnet/time4j/engine/d;I)Lnet/time4j/format/expert/i;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/format/expert/c<",
            "*>;",
            "Lnet/time4j/engine/d;",
            "I)",
            "Lnet/time4j/format/expert/i<",
            "Lnet/time4j/tz/k;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lnet/time4j/format/expert/p;

    .line 3
    iget-boolean v1, p0, Lnet/time4j/format/expert/p;->a:Z

    .line 5
    sget-object p1, Lnet/time4j/format/a;->i:Lnet/time4j/engine/c;

    .line 7
    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 9
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    check-cast p1, Ljava/lang/Boolean;

    .line 15
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 18
    move-result v2

    .line 19
    sget-object p1, Lnet/time4j/format/a;->n:Lnet/time4j/engine/c;

    .line 21
    sget-object p3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 23
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    check-cast p1, Ljava/lang/Boolean;

    .line 29
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 32
    move-result v3

    .line 33
    sget-object p1, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 35
    sget-object p3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 37
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    move-result-object p1

    .line 41
    move-object v4, p1

    .line 42
    check-cast v4, Ljava/util/Locale;

    .line 44
    sget-object p1, Lnet/time4j/format/expert/b;->g:Lnet/time4j/engine/c;

    .line 46
    const-string p3, "+"

    .line 48
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object p1

    .line 52
    move-object v5, p1

    .line 53
    check-cast v5, Ljava/lang/String;

    .line 55
    sget-object p1, Lnet/time4j/format/expert/b;->h:Lnet/time4j/engine/c;

    .line 57
    const-string p3, "-"

    .line 59
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    move-result-object p1

    .line 63
    move-object v6, p1

    .line 64
    check-cast v6, Ljava/lang/String;

    .line 66
    sget-object p1, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 68
    const/16 p3, 0x30

    .line 70
    invoke-static {p3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 73
    move-result-object p3

    .line 74
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    move-result-object p1

    .line 78
    check-cast p1, Ljava/lang/Character;

    .line 80
    invoke-virtual {p1}, Ljava/lang/Character;->charValue()C

    .line 83
    move-result v7

    .line 84
    sget-object p1, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 86
    sget-object p3, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 88
    invoke-interface {p2, p1, p3}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    move-result-object p1

    .line 92
    move-object v8, p1

    .line 93
    check-cast v8, Lnet/time4j/format/g;

    .line 95
    invoke-direct/range {v0 .. v8}, Lnet/time4j/format/expert/p;-><init>(ZZZLjava/util/Locale;Ljava/lang/String;Ljava/lang/String;CLnet/time4j/format/g;)V

    .line 98
    return-object v0
.end method

.method public d(Ljava/lang/CharSequence;Lnet/time4j/format/expert/w;Lnet/time4j/engine/d;Lnet/time4j/format/expert/x;Z)V
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            "Lnet/time4j/format/expert/w;",
            "Lnet/time4j/engine/d;",
            "Lnet/time4j/format/expert/x<",
            "*>;Z)V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    .line 14
    move-result v5

    .line 15
    invoke-virtual {v2}, Lnet/time4j/format/expert/w;->f()I

    .line 18
    move-result v6

    .line 19
    if-lt v6, v5, :cond_0

    .line 21
    const-string v1, "Missing localized time zone offset."

    .line 23
    invoke-virtual {v2, v6, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 26
    return-void

    .line 27
    :cond_0
    if-eqz p5, :cond_1

    .line 29
    iget-object v7, v0, Lnet/time4j/format/expert/p;->d:Ljava/util/Locale;

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    sget-object v7, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 34
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 36
    invoke-interface {v3, v7, v8}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 39
    move-result-object v7

    .line 40
    check-cast v7, Ljava/util/Locale;

    .line 42
    :goto_0
    invoke-static {v7}, Lnet/time4j/format/b;->s(Ljava/util/Locale;)Z

    .line 45
    move-result v8

    .line 46
    if-eqz p5, :cond_2

    .line 48
    iget-boolean v9, v0, Lnet/time4j/format/expert/p;->c:Z

    .line 50
    goto :goto_1

    .line 51
    :cond_2
    sget-object v9, Lnet/time4j/format/a;->n:Lnet/time4j/engine/c;

    .line 53
    sget-object v10, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 55
    invoke-interface {v3, v9, v10}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 58
    move-result-object v9

    .line 59
    check-cast v9, Ljava/lang/Boolean;

    .line 61
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    .line 64
    move-result v9

    .line 65
    :goto_1
    if-eqz p5, :cond_3

    .line 67
    iget-boolean v10, v0, Lnet/time4j/format/expert/p;->b:Z

    .line 69
    goto :goto_2

    .line 70
    :cond_3
    sget-object v10, Lnet/time4j/format/a;->i:Lnet/time4j/engine/c;

    .line 72
    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 74
    invoke-interface {v3, v10, v11}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    move-result-object v10

    .line 78
    check-cast v10, Ljava/lang/Boolean;

    .line 80
    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    .line 83
    move-result v10

    .line 84
    :goto_2
    if-eqz p5, :cond_4

    .line 86
    iget-char v11, v0, Lnet/time4j/format/expert/p;->g:C

    .line 88
    goto :goto_3

    .line 89
    :cond_4
    sget-object v11, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 91
    const/16 v12, 0x30

    .line 93
    invoke-static {v12}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 96
    move-result-object v12

    .line 97
    invoke-interface {v3, v11, v12}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 100
    move-result-object v11

    .line 101
    check-cast v11, Ljava/lang/Character;

    .line 103
    invoke-virtual {v11}, Ljava/lang/Character;->charValue()C

    .line 106
    move-result v11

    .line 107
    :goto_3
    if-eqz p5, :cond_5

    .line 109
    iget-object v12, v0, Lnet/time4j/format/expert/p;->e:Ljava/lang/String;

    .line 111
    goto :goto_4

    .line 112
    :cond_5
    sget-object v12, Lnet/time4j/format/expert/b;->g:Lnet/time4j/engine/c;

    .line 114
    const-string v13, "+"

    .line 116
    invoke-interface {v3, v12, v13}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    move-result-object v12

    .line 120
    check-cast v12, Ljava/lang/String;

    .line 122
    :goto_4
    if-eqz p5, :cond_6

    .line 124
    iget-object v13, v0, Lnet/time4j/format/expert/p;->f:Ljava/lang/String;

    .line 126
    goto :goto_5

    .line 127
    :cond_6
    sget-object v13, Lnet/time4j/format/expert/b;->h:Lnet/time4j/engine/c;

    .line 129
    const-string v14, "-"

    .line 131
    invoke-interface {v3, v13, v14}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 134
    move-result-object v13

    .line 135
    check-cast v13, Ljava/lang/String;

    .line 137
    :goto_5
    invoke-static {v7}, Lnet/time4j/format/expert/p;->j(Ljava/util/Locale;)Lnet/time4j/format/expert/p$a;

    .line 140
    move-result-object v14

    .line 141
    invoke-static {v14}, Lnet/time4j/format/expert/p$a;->a(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 144
    move-result-object v15

    .line 145
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    .line 148
    move-result v15

    .line 149
    move/from16 v16, v9

    .line 151
    const/16 v17, 0x0

    .line 153
    move-object/from16 v19, v14

    .line 155
    move-object/from16 v18, v17

    .line 157
    const/4 v9, 0x0

    .line 158
    move v14, v6

    .line 159
    :goto_6
    if-ge v9, v15, :cond_21

    .line 161
    move/from16 v20, v15

    .line 163
    invoke-static/range {v19 .. v19}, Lnet/time4j/format/expert/p$a;->a(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 166
    move-result-object v15

    .line 167
    invoke-virtual {v15, v9}, Ljava/lang/String;->charAt(I)C

    .line 170
    move-result v15

    .line 171
    move/from16 v21, v15

    .line 173
    invoke-static/range {v19 .. v19}, Lnet/time4j/format/expert/p$a;->b(Lnet/time4j/format/expert/p$a;)I

    .line 176
    move-result v15

    .line 177
    if-gt v15, v9, :cond_7

    .line 179
    invoke-static/range {v19 .. v19}, Lnet/time4j/format/expert/p$a;->c(Lnet/time4j/format/expert/p$a;)I

    .line 182
    move-result v15

    .line 183
    if-gt v15, v9, :cond_8

    .line 185
    :cond_7
    move-object/from16 v22, v12

    .line 187
    move-object/from16 v23, v13

    .line 189
    const/4 v12, 0x0

    .line 190
    goto/16 :goto_10

    .line 192
    :cond_8
    invoke-static {v1, v14, v12, v10, v8}, Lnet/time4j/format/expert/o;->n(Ljava/lang/CharSequence;ILjava/lang/CharSequence;ZZ)I

    .line 195
    move-result v9

    .line 196
    const/4 v15, -0x1

    .line 197
    if-ne v9, v15, :cond_c

    .line 199
    invoke-static {v1, v14, v13, v10, v8}, Lnet/time4j/format/expert/o;->n(Ljava/lang/CharSequence;ILjava/lang/CharSequence;ZZ)I

    .line 202
    move-result v9

    .line 203
    if-ne v9, v15, :cond_b

    .line 205
    if-eqz v16, :cond_9

    .line 207
    const/4 v9, 0x0

    .line 208
    goto :goto_7

    .line 209
    :cond_9
    invoke-static {v1, v5, v6, v7, v10}, Lnet/time4j/format/expert/p;->m(Ljava/lang/CharSequence;IILjava/util/Locale;Z)I

    .line 212
    move-result v9

    .line 213
    :goto_7
    if-lez v9, :cond_a

    .line 215
    sget-object v1, Lnet/time4j/format/expert/f0;->TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;

    .line 217
    sget-object v3, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 219
    invoke-virtual {v4, v1, v3}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 222
    add-int/2addr v6, v9

    .line 223
    invoke-virtual {v2, v6}, Lnet/time4j/format/expert/w;->m(I)V

    .line 226
    return-void

    .line 227
    :cond_a
    const-string v1, "Missing sign in localized time zone offset."

    .line 229
    invoke-virtual {v2, v6, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 232
    return-void

    .line 233
    :cond_b
    sget-object v18, Lnet/time4j/tz/f;->BEHIND_UTC:Lnet/time4j/tz/f;

    .line 235
    :goto_8
    move-object/from16 v15, v18

    .line 237
    goto :goto_9

    .line 238
    :cond_c
    sget-object v18, Lnet/time4j/tz/f;->AHEAD_OF_UTC:Lnet/time4j/tz/f;

    .line 240
    goto :goto_8

    .line 241
    :goto_9
    add-int/2addr v14, v9

    .line 242
    invoke-static {v1, v14, v11}, Lnet/time4j/format/expert/p;->k(Ljava/lang/CharSequence;IC)I

    .line 245
    move-result v9

    .line 246
    move-object/from16 v22, v12

    .line 248
    const/16 v12, -0x3e8

    .line 250
    if-ne v9, v12, :cond_d

    .line 252
    const-string v1, "Missing hour part in localized time zone offset."

    .line 254
    invoke-virtual {v2, v14, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 257
    return-void

    .line 258
    :cond_d
    if-gez v9, :cond_e

    .line 260
    not-int v9, v9

    .line 261
    add-int/lit8 v14, v14, 0x1

    .line 263
    goto :goto_a

    .line 264
    :cond_e
    add-int/lit8 v14, v14, 0x2

    .line 266
    :goto_a
    if-lt v14, v5, :cond_10

    .line 268
    iget-boolean v1, v0, Lnet/time4j/format/expert/p;->a:Z

    .line 270
    if-eqz v1, :cond_f

    .line 272
    sget-object v1, Lnet/time4j/format/expert/f0;->TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;

    .line 274
    const/4 v3, 0x0

    .line 275
    invoke-static {v15, v9, v3}, Lnet/time4j/tz/p;->r(Lnet/time4j/tz/f;II)Lnet/time4j/tz/p;

    .line 278
    move-result-object v3

    .line 279
    invoke-virtual {v4, v1, v3}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 282
    invoke-virtual {v2, v14}, Lnet/time4j/format/expert/w;->m(I)V

    .line 285
    return-void

    .line 286
    :cond_f
    const-string v1, "Missing minute part in localized time zone offset."

    .line 288
    invoke-virtual {v2, v14, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 291
    return-void

    .line 292
    :cond_10
    if-eqz p5, :cond_11

    .line 294
    iget-object v12, v0, Lnet/time4j/format/expert/p;->h:Lnet/time4j/format/g;

    .line 296
    move-object/from16 v23, v13

    .line 298
    goto :goto_b

    .line 299
    :cond_11
    sget-object v12, Lnet/time4j/format/a;->f:Lnet/time4j/engine/c;

    .line 301
    move-object/from16 v23, v13

    .line 303
    sget-object v13, Lnet/time4j/format/g;->SMART:Lnet/time4j/format/g;

    .line 305
    invoke-interface {v3, v12, v13}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 308
    move-result-object v12

    .line 309
    check-cast v12, Lnet/time4j/format/g;

    .line 311
    :goto_b
    invoke-static/range {v19 .. v19}, Lnet/time4j/format/expert/p$a;->d(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 314
    move-result-object v13

    .line 315
    invoke-static {v1, v14, v13, v10, v8}, Lnet/time4j/format/expert/o;->n(Ljava/lang/CharSequence;ILjava/lang/CharSequence;ZZ)I

    .line 318
    move-result v13

    .line 319
    const/4 v3, -0x1

    .line 320
    if-eq v13, v3, :cond_12

    .line 322
    add-int/2addr v14, v13

    .line 323
    goto :goto_c

    .line 324
    :cond_12
    iget-boolean v3, v0, Lnet/time4j/format/expert/p;->a:Z

    .line 326
    if-eqz v3, :cond_13

    .line 328
    sget-object v1, Lnet/time4j/format/expert/f0;->TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;

    .line 330
    const/4 v3, 0x0

    .line 331
    invoke-static {v15, v9, v3}, Lnet/time4j/tz/p;->r(Lnet/time4j/tz/f;II)Lnet/time4j/tz/p;

    .line 334
    move-result-object v3

    .line 335
    invoke-virtual {v4, v1, v3}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 338
    invoke-virtual {v2, v14}, Lnet/time4j/format/expert/w;->m(I)V

    .line 341
    return-void

    .line 342
    :cond_13
    invoke-virtual {v12}, Lnet/time4j/format/g;->c()Z

    .line 345
    move-result v3

    .line 346
    if-eqz v3, :cond_14

    .line 348
    const-string v1, "Mismatch of localized time zone offset separator."

    .line 350
    invoke-virtual {v2, v14, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 353
    return-void

    .line 354
    :cond_14
    :goto_c
    invoke-static {v1, v14, v11}, Lnet/time4j/format/expert/p;->l(Ljava/lang/CharSequence;IC)I

    .line 357
    move-result v3

    .line 358
    const/16 v12, -0x3e8

    .line 360
    if-ne v3, v12, :cond_15

    .line 362
    const-string v1, "Minute part in localized time zone offset does not match expected pattern mm."

    .line 364
    invoke-virtual {v2, v14, v1}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 367
    return-void

    .line 368
    :cond_15
    add-int/lit8 v14, v14, 0x2

    .line 370
    if-ge v14, v5, :cond_17

    .line 372
    invoke-static/range {v19 .. v19}, Lnet/time4j/format/expert/p$a;->d(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 375
    move-result-object v12

    .line 376
    invoke-static {v1, v14, v12, v10, v8}, Lnet/time4j/format/expert/o;->n(Ljava/lang/CharSequence;ILjava/lang/CharSequence;ZZ)I

    .line 379
    move-result v12

    .line 380
    const/4 v13, -0x1

    .line 381
    if-eq v12, v13, :cond_17

    .line 383
    add-int/2addr v14, v12

    .line 384
    invoke-static {v1, v14, v11}, Lnet/time4j/format/expert/p;->l(Ljava/lang/CharSequence;IC)I

    .line 387
    move-result v13

    .line 388
    const/16 v0, -0x3e8

    .line 390
    if-ne v13, v0, :cond_16

    .line 392
    sub-int/2addr v14, v12

    .line 393
    goto :goto_d

    .line 394
    :cond_16
    add-int/lit8 v14, v14, 0x2

    .line 396
    goto :goto_d

    .line 397
    :cond_17
    const/16 v0, -0x3e8

    .line 399
    const/4 v13, 0x0

    .line 400
    :goto_d
    if-eqz v13, :cond_18

    .line 402
    if-ne v13, v0, :cond_19

    .line 404
    :cond_18
    const/4 v12, 0x0

    .line 405
    goto :goto_e

    .line 406
    :cond_19
    mul-int/lit16 v9, v9, 0xe10

    .line 408
    const/16 v0, 0x3c

    .line 410
    invoke-static {v3, v0, v9, v13}, Landroidx/compose/runtime/composer/gapbuffer/b;->a(IIII)I

    .line 413
    move-result v0

    .line 414
    sget-object v3, Lnet/time4j/tz/f;->BEHIND_UTC:Lnet/time4j/tz/f;

    .line 416
    if-ne v15, v3, :cond_1a

    .line 418
    neg-int v0, v0

    .line 419
    :cond_1a
    const/4 v12, 0x0

    .line 420
    invoke-static {v0, v12}, Lnet/time4j/tz/p;->t(II)Lnet/time4j/tz/p;

    .line 423
    move-result-object v0

    .line 424
    goto :goto_f

    .line 425
    :goto_e
    invoke-static {v15, v9, v3}, Lnet/time4j/tz/p;->r(Lnet/time4j/tz/f;II)Lnet/time4j/tz/p;

    .line 428
    move-result-object v0

    .line 429
    :goto_f
    invoke-static/range {v19 .. v19}, Lnet/time4j/format/expert/p$a;->c(Lnet/time4j/format/expert/p$a;)I

    .line 432
    move-result v3

    .line 433
    add-int/lit8 v9, v3, -0x1

    .line 435
    move-object/from16 v18, v0

    .line 437
    goto :goto_12

    .line 438
    :goto_10
    if-nez v16, :cond_20

    .line 440
    if-ge v14, v5, :cond_1b

    .line 442
    invoke-interface {v1, v14}, Ljava/lang/CharSequence;->charAt(I)C

    .line 445
    move-result v3

    .line 446
    goto :goto_11

    .line 447
    :cond_1b
    move v3, v12

    .line 448
    :goto_11
    move/from16 v0, v21

    .line 450
    if-nez v10, :cond_1c

    .line 452
    if-eq v0, v3, :cond_1d

    .line 454
    :cond_1c
    if-eqz v10, :cond_1e

    .line 456
    invoke-static {v0, v3}, Lnet/time4j/format/expert/p;->g(CC)Z

    .line 459
    move-result v0

    .line 460
    if-eqz v0, :cond_1e

    .line 462
    :cond_1d
    add-int/lit8 v14, v14, 0x1

    .line 464
    goto :goto_12

    .line 465
    :cond_1e
    invoke-static {v1, v5, v6, v7, v10}, Lnet/time4j/format/expert/p;->m(Ljava/lang/CharSequence;IILjava/util/Locale;Z)I

    .line 468
    move-result v0

    .line 469
    if-lez v0, :cond_1f

    .line 471
    sget-object v1, Lnet/time4j/format/expert/f0;->TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;

    .line 473
    sget-object v3, Lnet/time4j/tz/p;->k:Lnet/time4j/tz/p;

    .line 475
    invoke-virtual {v4, v1, v3}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 478
    add-int/2addr v6, v0

    .line 479
    invoke-virtual {v2, v6}, Lnet/time4j/format/expert/w;->m(I)V

    .line 482
    return-void

    .line 483
    :cond_1f
    const-string v0, "Literal mismatched in localized time zone offset."

    .line 485
    invoke-virtual {v2, v6, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 488
    return-void

    .line 489
    :cond_20
    :goto_12
    add-int/lit8 v9, v9, 0x1

    .line 491
    move-object/from16 v0, p0

    .line 493
    move-object/from16 v3, p3

    .line 495
    move/from16 v15, v20

    .line 497
    move-object/from16 v12, v22

    .line 499
    move-object/from16 v13, v23

    .line 501
    goto/16 :goto_6

    .line 503
    :cond_21
    move-object/from16 v0, v18

    .line 505
    if-nez v0, :cond_22

    .line 507
    const-string v0, "Unable to determine localized time zone offset."

    .line 509
    invoke-virtual {v2, v14, v0}, Lnet/time4j/format/expert/w;->l(ILjava/lang/String;)V

    .line 512
    return-void

    .line 513
    :cond_22
    sget-object v1, Lnet/time4j/format/expert/f0;->TIMEZONE_OFFSET:Lnet/time4j/format/expert/f0;

    .line 515
    invoke-virtual {v4, v1, v0}, Lnet/time4j/format/expert/x;->N(Lnet/time4j/engine/q;Ljava/lang/Object;)V

    .line 518
    invoke-virtual {v2, v14}, Lnet/time4j/format/expert/w;->m(I)V

    .line 521
    return-void
.end method

.method public e()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lnet/time4j/format/expert/p;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_1

    .line 10
    check-cast p1, Lnet/time4j/format/expert/p;

    .line 12
    iget-boolean v1, p0, Lnet/time4j/format/expert/p;->a:Z

    .line 14
    iget-boolean p1, p1, Lnet/time4j/format/expert/p;->a:Z

    .line 16
    if-ne v1, p1, :cond_1

    .line 18
    return v0

    .line 19
    :cond_1
    return v2
.end method

.method public f(Lnet/time4j/engine/p;Ljava/lang/Appendable;Lnet/time4j/engine/d;Ljava/util/Set;Z)I
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lnet/time4j/engine/p;",
            "Ljava/lang/Appendable;",
            "Lnet/time4j/engine/d;",
            "Ljava/util/Set<",
            "Lnet/time4j/format/expert/h;",
            ">;Z)I"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    move-object/from16 v2, p2

    .line 7
    move-object/from16 v3, p3

    .line 9
    move-object/from16 v4, p4

    .line 11
    instance-of v5, v2, Ljava/lang/CharSequence;

    .line 13
    if-eqz v5, :cond_0

    .line 15
    move-object v5, v2

    .line 16
    check-cast v5, Ljava/lang/CharSequence;

    .line 18
    invoke-interface {v5}, Ljava/lang/CharSequence;->length()I

    .line 21
    move-result v5

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 v5, -0x1

    .line 24
    :goto_0
    invoke-interface {v1}, Lnet/time4j/engine/p;->f()Z

    .line 27
    move-result v7

    .line 28
    if-eqz v7, :cond_1

    .line 30
    invoke-interface {v1}, Lnet/time4j/engine/p;->x()Lnet/time4j/tz/k;

    .line 33
    move-result-object v7

    .line 34
    goto :goto_1

    .line 35
    :cond_1
    const/4 v7, 0x0

    .line 36
    :goto_1
    if-nez v7, :cond_2

    .line 38
    invoke-static {v1, v3}, Lnet/time4j/format/expert/p;->i(Lnet/time4j/engine/p;Lnet/time4j/engine/d;)Lnet/time4j/tz/p;

    .line 41
    move-result-object v1

    .line 42
    goto :goto_2

    .line 43
    :cond_2
    instance-of v8, v7, Lnet/time4j/tz/p;

    .line 45
    if-eqz v8, :cond_3

    .line 47
    move-object v1, v7

    .line 48
    check-cast v1, Lnet/time4j/tz/p;

    .line 50
    goto :goto_2

    .line 51
    :cond_3
    instance-of v8, v1, Lnet/time4j/base/f;

    .line 53
    if-eqz v8, :cond_19

    .line 55
    invoke-static {v7}, Lnet/time4j/tz/l;->c0(Lnet/time4j/tz/k;)Lnet/time4j/tz/l;

    .line 58
    move-result-object v7

    .line 59
    check-cast v1, Lnet/time4j/base/f;

    .line 61
    invoke-virtual {v7, v1}, Lnet/time4j/tz/l;->I(Lnet/time4j/base/f;)Lnet/time4j/tz/p;

    .line 64
    move-result-object v1

    .line 65
    :goto_2
    if-eqz p5, :cond_4

    .line 67
    iget-object v7, v0, Lnet/time4j/format/expert/p;->d:Ljava/util/Locale;

    .line 69
    goto :goto_3

    .line 70
    :cond_4
    sget-object v7, Lnet/time4j/format/a;->c:Lnet/time4j/engine/c;

    .line 72
    sget-object v8, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 74
    invoke-interface {v3, v7, v8}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 77
    move-result-object v7

    .line 78
    check-cast v7, Ljava/util/Locale;

    .line 80
    :goto_3
    const/16 v8, 0x30

    .line 82
    if-eqz p5, :cond_5

    .line 84
    iget-char v9, v0, Lnet/time4j/format/expert/p;->g:C

    .line 86
    goto :goto_4

    .line 87
    :cond_5
    sget-object v9, Lnet/time4j/format/a;->m:Lnet/time4j/engine/c;

    .line 89
    invoke-static {v8}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    .line 92
    move-result-object v10

    .line 93
    invoke-interface {v3, v9, v10}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 96
    move-result-object v9

    .line 97
    check-cast v9, Ljava/lang/Character;

    .line 99
    invoke-virtual {v9}, Ljava/lang/Character;->charValue()C

    .line 102
    move-result v9

    .line 103
    :goto_4
    if-eqz p5, :cond_6

    .line 105
    iget-object v10, v0, Lnet/time4j/format/expert/p;->e:Ljava/lang/String;

    .line 107
    goto :goto_5

    .line 108
    :cond_6
    sget-object v10, Lnet/time4j/format/expert/b;->g:Lnet/time4j/engine/c;

    .line 110
    const-string v11, "+"

    .line 112
    invoke-interface {v3, v10, v11}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 115
    move-result-object v10

    .line 116
    check-cast v10, Ljava/lang/String;

    .line 118
    :goto_5
    if-eqz p5, :cond_7

    .line 120
    iget-object v11, v0, Lnet/time4j/format/expert/p;->f:Ljava/lang/String;

    .line 122
    goto :goto_6

    .line 123
    :cond_7
    sget-object v11, Lnet/time4j/format/expert/b;->h:Lnet/time4j/engine/c;

    .line 125
    const-string v12, "-"

    .line 127
    invoke-interface {v3, v11, v12}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    move-result-object v11

    .line 131
    check-cast v11, Ljava/lang/String;

    .line 133
    :goto_6
    if-eqz p5, :cond_8

    .line 135
    iget-boolean v3, v0, Lnet/time4j/format/expert/p;->c:Z

    .line 137
    goto :goto_7

    .line 138
    :cond_8
    sget-object v12, Lnet/time4j/format/a;->n:Lnet/time4j/engine/c;

    .line 140
    sget-object v13, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 142
    invoke-interface {v3, v12, v13}, Lnet/time4j/engine/d;->b(Lnet/time4j/engine/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    move-result-object v3

    .line 146
    check-cast v3, Ljava/lang/Boolean;

    .line 148
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 151
    move-result v3

    .line 152
    :goto_7
    invoke-virtual {v1}, Lnet/time4j/tz/p;->m()I

    .line 155
    move-result v12

    .line 156
    invoke-virtual {v1}, Lnet/time4j/tz/p;->l()I

    .line 159
    move-result v13

    .line 160
    if-nez v3, :cond_9

    .line 162
    if-nez v12, :cond_9

    .line 164
    if-nez v13, :cond_9

    .line 166
    invoke-static {v7}, Lnet/time4j/format/expert/p;->h(Ljava/util/Locale;)Ljava/lang/String;

    .line 169
    move-result-object v1

    .line 170
    invoke-interface {v2, v1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 173
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 176
    move-result v1

    .line 177
    :goto_8
    const/4 v2, -0x1

    .line 178
    goto/16 :goto_13

    .line 180
    :cond_9
    invoke-static {v7}, Lnet/time4j/format/expert/p;->j(Ljava/util/Locale;)Lnet/time4j/format/expert/p$a;

    .line 183
    move-result-object v7

    .line 184
    invoke-static {v7}, Lnet/time4j/format/expert/p$a;->a(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 187
    move-result-object v12

    .line 188
    invoke-virtual {v12}, Ljava/lang/String;->length()I

    .line 191
    move-result v12

    .line 192
    const/4 v14, 0x0

    .line 193
    const/4 v15, 0x0

    .line 194
    :goto_9
    if-ge v15, v12, :cond_17

    .line 196
    move/from16 p1, v8

    .line 198
    invoke-static {v7}, Lnet/time4j/format/expert/p$a;->a(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 201
    move-result-object v8

    .line 202
    invoke-virtual {v8, v15}, Ljava/lang/String;->charAt(I)C

    .line 205
    move-result v8

    .line 206
    invoke-static {v7}, Lnet/time4j/format/expert/p$a;->b(Lnet/time4j/format/expert/p$a;)I

    .line 209
    move-result v13

    .line 210
    if-gt v13, v15, :cond_a

    .line 212
    invoke-static {v7}, Lnet/time4j/format/expert/p$a;->c(Lnet/time4j/format/expert/p$a;)I

    .line 215
    move-result v13

    .line 216
    if-gt v13, v15, :cond_b

    .line 218
    :cond_a
    move-object/from16 v16, v1

    .line 220
    goto/16 :goto_11

    .line 222
    :cond_b
    invoke-virtual {v1}, Lnet/time4j/tz/p;->o()Lnet/time4j/tz/f;

    .line 225
    move-result-object v8

    .line 226
    sget-object v13, Lnet/time4j/tz/f;->BEHIND_UTC:Lnet/time4j/tz/f;

    .line 228
    if-ne v8, v13, :cond_c

    .line 230
    invoke-interface {v2, v11}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 233
    invoke-virtual {v11}, Ljava/lang/String;->length()I

    .line 236
    move-result v8

    .line 237
    :goto_a
    add-int/2addr v8, v14

    .line 238
    goto :goto_b

    .line 239
    :cond_c
    invoke-interface {v2, v10}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 242
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    .line 245
    move-result v8

    .line 246
    goto :goto_a

    .line 247
    :goto_b
    invoke-virtual {v1}, Lnet/time4j/tz/p;->i()I

    .line 250
    move-result v13

    .line 251
    invoke-virtual {v1}, Lnet/time4j/tz/p;->j()I

    .line 254
    move-result v14

    .line 255
    invoke-virtual {v1}, Lnet/time4j/tz/p;->k()I

    .line 258
    move-result v15

    .line 259
    const/16 v6, 0xa

    .line 261
    if-ge v13, v6, :cond_d

    .line 263
    iget-boolean v6, v0, Lnet/time4j/format/expert/p;->a:Z

    .line 265
    if-nez v6, :cond_d

    .line 267
    invoke-interface {v2, v9}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 270
    add-int/lit8 v8, v8, 0x1

    .line 272
    :cond_d
    invoke-static {v13}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 275
    move-result-object v6

    .line 276
    move-object/from16 v16, v1

    .line 278
    const/4 v13, 0x0

    .line 279
    :goto_c
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 282
    move-result v1

    .line 283
    if-ge v13, v1, :cond_e

    .line 285
    invoke-virtual {v6, v13}, Ljava/lang/String;->charAt(I)C

    .line 288
    move-result v1

    .line 289
    add-int/lit8 v1, v1, -0x30

    .line 291
    add-int/2addr v1, v9

    .line 292
    int-to-char v1, v1

    .line 293
    invoke-interface {v2, v1}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 296
    add-int/lit8 v8, v8, 0x1

    .line 298
    add-int/lit8 v13, v13, 0x1

    .line 300
    goto :goto_c

    .line 301
    :cond_e
    if-nez v14, :cond_10

    .line 303
    if-nez v15, :cond_10

    .line 305
    iget-boolean v1, v0, Lnet/time4j/format/expert/p;->a:Z

    .line 307
    if-nez v1, :cond_f

    .line 309
    goto :goto_d

    .line 310
    :cond_f
    move v14, v8

    .line 311
    goto :goto_10

    .line 312
    :cond_10
    :goto_d
    invoke-static {v7}, Lnet/time4j/format/expert/p$a;->d(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 315
    move-result-object v1

    .line 316
    invoke-interface {v2, v1}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 319
    invoke-static {v7}, Lnet/time4j/format/expert/p$a;->d(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 322
    move-result-object v1

    .line 323
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 326
    move-result v1

    .line 327
    add-int/2addr v1, v8

    .line 328
    const/16 v6, 0xa

    .line 330
    if-ge v14, v6, :cond_11

    .line 332
    invoke-interface {v2, v9}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 335
    add-int/lit8 v1, v1, 0x1

    .line 337
    :cond_11
    invoke-static {v14}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 340
    move-result-object v6

    .line 341
    const/4 v8, 0x0

    .line 342
    :goto_e
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 345
    move-result v13

    .line 346
    if-ge v8, v13, :cond_12

    .line 348
    invoke-virtual {v6, v8}, Ljava/lang/String;->charAt(I)C

    .line 351
    move-result v13

    .line 352
    add-int/lit8 v13, v13, -0x30

    .line 354
    add-int/2addr v13, v9

    .line 355
    int-to-char v13, v13

    .line 356
    invoke-interface {v2, v13}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 359
    add-int/lit8 v1, v1, 0x1

    .line 361
    add-int/lit8 v8, v8, 0x1

    .line 363
    goto :goto_e

    .line 364
    :cond_12
    if-eqz v15, :cond_15

    .line 366
    invoke-static {v7}, Lnet/time4j/format/expert/p$a;->d(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 369
    move-result-object v6

    .line 370
    invoke-interface {v2, v6}, Ljava/lang/Appendable;->append(Ljava/lang/CharSequence;)Ljava/lang/Appendable;

    .line 373
    invoke-static {v7}, Lnet/time4j/format/expert/p$a;->d(Lnet/time4j/format/expert/p$a;)Ljava/lang/String;

    .line 376
    move-result-object v6

    .line 377
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    .line 380
    move-result v6

    .line 381
    add-int/2addr v6, v1

    .line 382
    const/16 v1, 0xa

    .line 384
    if-ge v15, v1, :cond_13

    .line 386
    invoke-interface {v2, v9}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 389
    add-int/lit8 v6, v6, 0x1

    .line 391
    :cond_13
    invoke-static {v15}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 394
    move-result-object v1

    .line 395
    const/4 v8, 0x0

    .line 396
    :goto_f
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 399
    move-result v13

    .line 400
    if-ge v8, v13, :cond_14

    .line 402
    invoke-virtual {v1, v8}, Ljava/lang/String;->charAt(I)C

    .line 405
    move-result v13

    .line 406
    add-int/lit8 v13, v13, -0x30

    .line 408
    add-int/2addr v13, v9

    .line 409
    int-to-char v13, v13

    .line 410
    invoke-interface {v2, v13}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 413
    add-int/lit8 v6, v6, 0x1

    .line 415
    add-int/lit8 v8, v8, 0x1

    .line 417
    goto :goto_f

    .line 418
    :cond_14
    move v14, v6

    .line 419
    goto :goto_10

    .line 420
    :cond_15
    move v14, v1

    .line 421
    :goto_10
    invoke-static {v7}, Lnet/time4j/format/expert/p$a;->c(Lnet/time4j/format/expert/p$a;)I

    .line 424
    move-result v1

    .line 425
    add-int/lit8 v15, v1, -0x1

    .line 427
    goto :goto_12

    .line 428
    :goto_11
    if-nez v3, :cond_16

    .line 430
    invoke-interface {v2, v8}, Ljava/lang/Appendable;->append(C)Ljava/lang/Appendable;

    .line 433
    add-int/lit8 v14, v14, 0x1

    .line 435
    :cond_16
    :goto_12
    add-int/lit8 v15, v15, 0x1

    .line 437
    move/from16 v8, p1

    .line 439
    move-object/from16 v1, v16

    .line 441
    goto/16 :goto_9

    .line 443
    :cond_17
    move v1, v14

    .line 444
    goto/16 :goto_8

    .line 446
    :goto_13
    if-eq v5, v2, :cond_18

    .line 448
    if-lez v1, :cond_18

    .line 450
    if-eqz v4, :cond_18

    .line 452
    new-instance v2, Lnet/time4j/format/expert/h;

    .line 454
    sget-object v3, Lnet/time4j/format/expert/f0;->TIMEZONE_ID:Lnet/time4j/format/expert/f0;

    .line 456
    add-int v6, v5, v1

    .line 458
    invoke-direct {v2, v3, v5, v6}, Lnet/time4j/format/expert/h;-><init>(Lnet/time4j/engine/q;II)V

    .line 461
    invoke-interface {v4, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 464
    :cond_18
    return v1

    .line 465
    :cond_19
    new-instance v2, Ljava/lang/IllegalArgumentException;

    .line 467
    new-instance v3, Ljava/lang/StringBuilder;

    .line 469
    const-string v4, "Cannot extract timezone offset from: "

    .line 471
    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 474
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 477
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 480
    move-result-object v1

    .line 481
    invoke-direct {v2, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 484
    throw v2
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Lnet/time4j/format/expert/p;->a:Z

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const/16 v1, 0x40

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 8
    const-class v1, Lnet/time4j/format/expert/p;

    .line 10
    const-string v2, "[abbreviated="

    .line 12
    invoke-static {v1, v0, v2}, Landroidx/datastore/preferences/protobuf/m2;->a(Ljava/lang/Class;Ljava/lang/StringBuilder;Ljava/lang/String;)V

    .line 15
    iget-boolean v1, p0, Lnet/time4j/format/expert/p;->a:Z

    .line 17
    const/16 v2, 0x5d

    .line 19
    invoke-static {v0, v1, v2}, Landroidx/camera/core/impl/r3;->a(Ljava/lang/StringBuilder;ZC)Ljava/lang/String;

    .line 22
    move-result-object v0

    .line 23
    return-object v0
.end method
