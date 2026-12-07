.class final Lretrofit2/r$a;
.super Ljava/lang/Object;
.source "RequestFactory.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lretrofit2/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "a"
.end annotation


# static fields
.field private static final x:Ljava/lang/String;

.field private static final y:Ljava/util/regex/Pattern;

.field private static final z:Ljava/util/regex/Pattern;


# instance fields
.field final a:Lretrofit2/t;

.field final b:Ljava/lang/reflect/Method;

.field final c:[Ljava/lang/annotation/Annotation;

.field final d:[[Ljava/lang/annotation/Annotation;

.field final e:[Ljava/lang/reflect/Type;

.field f:Z

.field g:Z

.field h:Z

.field i:Z

.field j:Z

.field k:Z

.field l:Z

.field m:Z

.field n:Ljava/lang/String;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field o:Z

.field p:Z

.field q:Z

.field r:Ljava/lang/String;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field s:Lokhttp3/u;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field t:Lokhttp3/x;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field u:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation runtime Ltb/h;
    .end annotation
.end field

.field v:[Lretrofit2/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lretrofit2/o<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ltb/h;
    .end annotation
.end field

.field w:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "[a-zA-Z][a-zA-Z0-9_-]*"

    sput-object v0, Lretrofit2/r$a;->x:Ljava/lang/String;

    .line 1
    const-string v0, "\\{([a-zA-Z][a-zA-Z0-9_-]*)\\}"

    .line 3
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lretrofit2/r$a;->y:Ljava/util/regex/Pattern;

    .line 9
    const-string v0, "[a-zA-Z][a-zA-Z0-9_-]*"

    .line 11
    invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lretrofit2/r$a;->z:Ljava/util/regex/Pattern;

    .line 17
    return-void
.end method

.method constructor <init>(Lretrofit2/t;Ljava/lang/reflect/Method;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 6
    iput-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 8
    invoke-virtual {p2}, Ljava/lang/reflect/AccessibleObject;->getAnnotations()[Ljava/lang/annotation/Annotation;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lretrofit2/r$a;->c:[Ljava/lang/annotation/Annotation;

    .line 14
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getGenericParameterTypes()[Ljava/lang/reflect/Type;

    .line 17
    move-result-object p1

    .line 18
    iput-object p1, p0, Lretrofit2/r$a;->e:[Ljava/lang/reflect/Type;

    .line 20
    invoke-virtual {p2}, Ljava/lang/reflect/Method;->getParameterAnnotations()[[Ljava/lang/annotation/Annotation;

    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lretrofit2/r$a;->d:[[Ljava/lang/annotation/Annotation;

    .line 26
    return-void
.end method

.method private static a(Ljava/lang/Class;)Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    .line 3
    if-ne v0, p0, :cond_0

    .line 5
    const-class p0, Ljava/lang/Boolean;

    .line 7
    return-object p0

    .line 8
    :cond_0
    sget-object v0, Ljava/lang/Byte;->TYPE:Ljava/lang/Class;

    .line 10
    if-ne v0, p0, :cond_1

    .line 12
    const-class p0, Ljava/lang/Byte;

    .line 14
    return-object p0

    .line 15
    :cond_1
    sget-object v0, Ljava/lang/Character;->TYPE:Ljava/lang/Class;

    .line 17
    if-ne v0, p0, :cond_2

    .line 19
    const-class p0, Ljava/lang/Character;

    .line 21
    return-object p0

    .line 22
    :cond_2
    sget-object v0, Ljava/lang/Double;->TYPE:Ljava/lang/Class;

    .line 24
    if-ne v0, p0, :cond_3

    .line 26
    const-class p0, Ljava/lang/Double;

    .line 28
    return-object p0

    .line 29
    :cond_3
    sget-object v0, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    .line 31
    if-ne v0, p0, :cond_4

    .line 33
    const-class p0, Ljava/lang/Float;

    .line 35
    return-object p0

    .line 36
    :cond_4
    sget-object v0, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    .line 38
    if-ne v0, p0, :cond_5

    .line 40
    const-class p0, Ljava/lang/Integer;

    .line 42
    return-object p0

    .line 43
    :cond_5
    sget-object v0, Ljava/lang/Long;->TYPE:Ljava/lang/Class;

    .line 45
    if-ne v0, p0, :cond_6

    .line 47
    const-class p0, Ljava/lang/Long;

    .line 49
    return-object p0

    .line 50
    :cond_6
    sget-object v0, Ljava/lang/Short;->TYPE:Ljava/lang/Class;

    .line 52
    if-ne v0, p0, :cond_7

    .line 54
    const-class p0, Ljava/lang/Short;

    .line 56
    :cond_7
    return-object p0
.end method

.method private c([Ljava/lang/String;)Lokhttp3/u;
    .locals 7

    .prologue
    .line 1
    new-instance v0, Lokhttp3/u$a;

    .line 3
    invoke-direct {v0}, Lokhttp3/u$a;-><init>()V

    .line 6
    array-length v1, p1

    .line 7
    const/4 v2, 0x0

    .line 8
    move v3, v2

    .line 9
    :goto_0
    if-ge v3, v1, :cond_2

    .line 11
    aget-object v4, p1, v3

    .line 13
    const/16 v5, 0x3a

    .line 15
    invoke-virtual {v4, v5}, Ljava/lang/String;->indexOf(I)I

    .line 18
    move-result v5

    .line 19
    const/4 v6, -0x1

    .line 20
    if-eq v5, v6, :cond_1

    .line 22
    if-eqz v5, :cond_1

    .line 24
    invoke-virtual {v4}, Ljava/lang/String;->length()I

    .line 27
    move-result v6

    .line 28
    add-int/lit8 v6, v6, -0x1

    .line 30
    if-eq v5, v6, :cond_1

    .line 32
    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 35
    move-result-object v6

    .line 36
    add-int/lit8 v5, v5, 0x1

    .line 38
    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 41
    move-result-object v4

    .line 42
    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    .line 45
    move-result-object v4

    .line 46
    const-string v5, "Content-Type"

    .line 48
    invoke-virtual {v5, v6}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    .line 51
    move-result v5

    .line 52
    if-eqz v5, :cond_0

    .line 54
    :try_start_0
    invoke-static {v4}, Lokhttp3/x;->h(Ljava/lang/String;)Lokhttp3/x;

    .line 57
    move-result-object v5

    .line 58
    iput-object v5, p0, Lretrofit2/r$a;->t:Lokhttp3/x;
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 60
    goto :goto_1

    .line 61
    :catch_0
    move-exception p1

    .line 62
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 64
    const-string v1, "Malformed content type: %s"

    .line 66
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 69
    move-result-object v2

    .line 70
    invoke-static {v0, p1, v1, v2}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 73
    move-result-object p1

    .line 74
    throw p1

    .line 75
    :cond_0
    invoke-virtual {v0, v6, v4}, Lokhttp3/u$a;->b(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/u$a;

    .line 78
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    iget-object p1, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 83
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 86
    move-result-object v0

    .line 87
    const/4 v1, 0x0

    .line 88
    const-string v2, "@Headers value must be in the form \"Name: Value\". Found: \"%s\""

    .line 90
    invoke-static {p1, v1, v2, v0}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 93
    move-result-object p1

    .line 94
    throw p1

    .line 95
    :cond_2
    invoke-virtual {v0}, Lokhttp3/u$a;->i()Lokhttp3/u;

    .line 98
    move-result-object p1

    .line 99
    return-object p1
.end method

.method private d(Ljava/lang/String;Ljava/lang/String;Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lretrofit2/r$a;->n:Ljava/lang/String;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_3

    .line 6
    iput-object p1, p0, Lretrofit2/r$a;->n:Ljava/lang/String;

    .line 8
    iput-boolean p3, p0, Lretrofit2/r$a;->o:Z

    .line 10
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    .line 13
    move-result p1

    .line 14
    if-eqz p1, :cond_0

    .line 16
    return-void

    .line 17
    :cond_0
    const/16 p1, 0x3f

    .line 19
    invoke-virtual {p2, p1}, Ljava/lang/String;->indexOf(I)I

    .line 22
    move-result p1

    .line 23
    const/4 p3, -0x1

    .line 24
    if-eq p1, p3, :cond_2

    .line 26
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    .line 29
    move-result p3

    .line 30
    add-int/lit8 p3, p3, -0x1

    .line 32
    if-ge p1, p3, :cond_2

    .line 34
    add-int/lit8 p1, p1, 0x1

    .line 36
    invoke-virtual {p2, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    .line 39
    move-result-object p1

    .line 40
    sget-object p3, Lretrofit2/r$a;->y:Ljava/util/regex/Pattern;

    .line 42
    invoke-virtual {p3, p1}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 45
    move-result-object p3

    .line 46
    invoke-virtual {p3}, Ljava/util/regex/Matcher;->find()Z

    .line 49
    move-result p3

    .line 50
    if-nez p3, :cond_1

    .line 52
    goto :goto_0

    .line 53
    :cond_1
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 55
    filled-new-array {p1}, [Ljava/lang/Object;

    .line 58
    move-result-object p1

    .line 59
    const-string p3, "URL query string \"%s\" must not have replace block. For dynamic query parameters use @Query."

    .line 61
    invoke-static {p2, v1, p3, p1}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 64
    move-result-object p1

    .line 65
    throw p1

    .line 66
    :cond_2
    :goto_0
    iput-object p2, p0, Lretrofit2/r$a;->r:Ljava/lang/String;

    .line 68
    invoke-static {p2}, Lretrofit2/r$a;->h(Ljava/lang/String;)Ljava/util/Set;

    .line 71
    move-result-object p1

    .line 72
    iput-object p1, p0, Lretrofit2/r$a;->u:Ljava/util/Set;

    .line 74
    return-void

    .line 75
    :cond_3
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 77
    filled-new-array {v0, p1}, [Ljava/lang/Object;

    .line 80
    move-result-object p1

    .line 81
    const-string p3, "Only one HTTP method is allowed. Found: %s and %s."

    .line 83
    invoke-static {p2, v1, p3, p1}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 86
    move-result-object p1

    .line 87
    throw p1
.end method

.method private e(Ljava/lang/annotation/Annotation;)V
    .locals 5

    .prologue
    .line 1
    instance-of v0, p1, Lvd/b;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    check-cast p1, Lvd/b;

    .line 8
    invoke-interface {p1}, Lvd/b;->value()Ljava/lang/String;

    .line 11
    move-result-object p1

    .line 12
    const-string v0, "DELETE"

    .line 14
    invoke-direct {p0, v0, p1, v1}, Lretrofit2/r$a;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 17
    return-void

    .line 18
    :cond_0
    instance-of v0, p1, Lvd/f;

    .line 20
    if-eqz v0, :cond_1

    .line 22
    check-cast p1, Lvd/f;

    .line 24
    invoke-interface {p1}, Lvd/f;->value()Ljava/lang/String;

    .line 27
    move-result-object p1

    .line 28
    const-string v0, "GET"

    .line 30
    invoke-direct {p0, v0, p1, v1}, Lretrofit2/r$a;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 33
    return-void

    .line 34
    :cond_1
    instance-of v0, p1, Lvd/g;

    .line 36
    if-eqz v0, :cond_2

    .line 38
    check-cast p1, Lvd/g;

    .line 40
    invoke-interface {p1}, Lvd/g;->value()Ljava/lang/String;

    .line 43
    move-result-object p1

    .line 44
    const-string v0, "HEAD"

    .line 46
    invoke-direct {p0, v0, p1, v1}, Lretrofit2/r$a;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 49
    return-void

    .line 50
    :cond_2
    instance-of v0, p1, Lvd/n;

    .line 52
    const/4 v2, 0x1

    .line 53
    if-eqz v0, :cond_3

    .line 55
    check-cast p1, Lvd/n;

    .line 57
    invoke-interface {p1}, Lvd/n;->value()Ljava/lang/String;

    .line 60
    move-result-object p1

    .line 61
    const-string v0, "PATCH"

    .line 63
    invoke-direct {p0, v0, p1, v2}, Lretrofit2/r$a;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 66
    return-void

    .line 67
    :cond_3
    instance-of v0, p1, Lvd/o;

    .line 69
    if-eqz v0, :cond_4

    .line 71
    check-cast p1, Lvd/o;

    .line 73
    invoke-interface {p1}, Lvd/o;->value()Ljava/lang/String;

    .line 76
    move-result-object p1

    .line 77
    const-string v0, "POST"

    .line 79
    invoke-direct {p0, v0, p1, v2}, Lretrofit2/r$a;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 82
    return-void

    .line 83
    :cond_4
    instance-of v0, p1, Lvd/p;

    .line 85
    if-eqz v0, :cond_5

    .line 87
    check-cast p1, Lvd/p;

    .line 89
    invoke-interface {p1}, Lvd/p;->value()Ljava/lang/String;

    .line 92
    move-result-object p1

    .line 93
    const-string v0, "PUT"

    .line 95
    invoke-direct {p0, v0, p1, v2}, Lretrofit2/r$a;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 98
    return-void

    .line 99
    :cond_5
    instance-of v0, p1, Lvd/m;

    .line 101
    if-eqz v0, :cond_6

    .line 103
    check-cast p1, Lvd/m;

    .line 105
    invoke-interface {p1}, Lvd/m;->value()Ljava/lang/String;

    .line 108
    move-result-object p1

    .line 109
    const-string v0, "OPTIONS"

    .line 111
    invoke-direct {p0, v0, p1, v1}, Lretrofit2/r$a;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 114
    return-void

    .line 115
    :cond_6
    instance-of v0, p1, Lvd/h;

    .line 117
    if-eqz v0, :cond_7

    .line 119
    check-cast p1, Lvd/h;

    .line 121
    invoke-interface {p1}, Lvd/h;->method()Ljava/lang/String;

    .line 124
    move-result-object v0

    .line 125
    invoke-interface {p1}, Lvd/h;->path()Ljava/lang/String;

    .line 128
    move-result-object v1

    .line 129
    invoke-interface {p1}, Lvd/h;->hasBody()Z

    .line 132
    move-result p1

    .line 133
    invoke-direct {p0, v0, v1, p1}, Lretrofit2/r$a;->d(Ljava/lang/String;Ljava/lang/String;Z)V

    .line 136
    return-void

    .line 137
    :cond_7
    instance-of v0, p1, Lvd/k;

    .line 139
    const/4 v3, 0x0

    .line 140
    if-eqz v0, :cond_9

    .line 142
    check-cast p1, Lvd/k;

    .line 144
    invoke-interface {p1}, Lvd/k;->value()[Ljava/lang/String;

    .line 147
    move-result-object p1

    .line 148
    array-length v0, p1

    .line 149
    if-eqz v0, :cond_8

    .line 151
    invoke-direct {p0, p1}, Lretrofit2/r$a;->c([Ljava/lang/String;)Lokhttp3/u;

    .line 154
    move-result-object p1

    .line 155
    iput-object p1, p0, Lretrofit2/r$a;->s:Lokhttp3/u;

    .line 157
    return-void

    .line 158
    :cond_8
    iget-object p1, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 160
    new-array v0, v1, [Ljava/lang/Object;

    .line 162
    const-string v1, "@Headers annotation is empty."

    .line 164
    invoke-static {p1, v3, v1, v0}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 167
    move-result-object p1

    .line 168
    throw p1

    .line 169
    :cond_9
    instance-of v0, p1, Lvd/l;

    .line 171
    const-string v4, "Only one encoding annotation is allowed."

    .line 173
    if-eqz v0, :cond_b

    .line 175
    iget-boolean p1, p0, Lretrofit2/r$a;->p:Z

    .line 177
    if-nez p1, :cond_a

    .line 179
    iput-boolean v2, p0, Lretrofit2/r$a;->q:Z

    .line 181
    return-void

    .line 182
    :cond_a
    iget-object p1, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 184
    new-array v0, v1, [Ljava/lang/Object;

    .line 186
    invoke-static {p1, v3, v4, v0}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 189
    move-result-object p1

    .line 190
    throw p1

    .line 191
    :cond_b
    instance-of p1, p1, Lvd/e;

    .line 193
    if-eqz p1, :cond_d

    .line 195
    iget-boolean p1, p0, Lretrofit2/r$a;->q:Z

    .line 197
    if-nez p1, :cond_c

    .line 199
    iput-boolean v2, p0, Lretrofit2/r$a;->p:Z

    .line 201
    return-void

    .line 202
    :cond_c
    iget-object p1, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 204
    new-array v0, v1, [Ljava/lang/Object;

    .line 206
    invoke-static {p1, v3, v4, v0}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 209
    move-result-object p1

    .line 210
    throw p1

    .line 211
    :cond_d
    return-void
.end method

.method private f(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Z)Lretrofit2/o;
    .locals 6
    .param p3    # [Ljava/lang/annotation/Annotation;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Z)",
            "Lretrofit2/o<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    if-eqz p3, :cond_2

    .line 5
    array-length v2, p3

    .line 6
    move v3, v0

    .line 7
    move-object v4, v1

    .line 8
    :goto_0
    if-ge v3, v2, :cond_3

    .line 10
    aget-object v5, p3, v3

    .line 12
    invoke-direct {p0, p1, p2, p3, v5}, Lretrofit2/r$a;->g(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lretrofit2/o;

    .line 15
    move-result-object v5

    .line 16
    if-nez v5, :cond_0

    .line 18
    goto :goto_1

    .line 19
    :cond_0
    if-nez v4, :cond_1

    .line 21
    move-object v4, v5

    .line 22
    :goto_1
    add-int/lit8 v3, v3, 0x1

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 27
    const-string p3, "Multiple Retrofit annotations found, only one allowed."

    .line 29
    new-array p4, v0, [Ljava/lang/Object;

    .line 31
    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 34
    move-result-object p1

    .line 35
    throw p1

    .line 36
    :cond_2
    move-object v4, v1

    .line 37
    :cond_3
    if-nez v4, :cond_5

    .line 39
    if-eqz p4, :cond_4

    .line 41
    :try_start_0
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    .line 44
    move-result-object p2

    .line 45
    const-class p3, Lkotlin/coroutines/Continuation;

    .line 47
    if-ne p2, p3, :cond_4

    .line 49
    const/4 p2, 0x1

    .line 50
    iput-boolean p2, p0, Lretrofit2/r$a;->w:Z
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_0

    .line 52
    return-object v1

    .line 53
    :catch_0
    :cond_4
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 55
    const-string p3, "No Retrofit annotation found."

    .line 57
    new-array p4, v0, [Ljava/lang/Object;

    .line 59
    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 62
    move-result-object p1

    .line 63
    throw p1

    .line 64
    :cond_5
    return-object v4
.end method

.method private g(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Ljava/lang/annotation/Annotation;)Lretrofit2/o;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Ljava/lang/reflect/Type;",
            "[",
            "Ljava/lang/annotation/Annotation;",
            "Ljava/lang/annotation/Annotation;",
            ")",
            "Lretrofit2/o<",
            "*>;"
        }
    .end annotation

    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    instance-of v0, p4, Lvd/y;

    const-string v1, "@Path parameters may not be used with @Url."

    const-class v2, Ljava/lang/String;

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v0, :cond_8

    .line 2
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 3
    iget-boolean p3, p0, Lretrofit2/r$a;->m:Z

    if-nez p3, :cond_7

    .line 4
    iget-boolean p3, p0, Lretrofit2/r$a;->i:Z

    if-nez p3, :cond_6

    .line 5
    iget-boolean p3, p0, Lretrofit2/r$a;->j:Z

    if-nez p3, :cond_5

    .line 6
    iget-boolean p3, p0, Lretrofit2/r$a;->k:Z

    if-nez p3, :cond_4

    .line 7
    iget-boolean p3, p0, Lretrofit2/r$a;->l:Z

    if-nez p3, :cond_3

    .line 8
    iget-object p3, p0, Lretrofit2/r$a;->r:Ljava/lang/String;

    if-nez p3, :cond_2

    .line 9
    iput-boolean v3, p0, Lretrofit2/r$a;->m:Z

    .line 10
    const-class p3, Lokhttp3/v;

    if-eq p2, p3, :cond_1

    if-eq p2, v2, :cond_1

    const-class p3, Ljava/net/URI;

    if-eq p2, p3, :cond_1

    instance-of p3, p2, Ljava/lang/Class;

    if-eqz p3, :cond_0

    check-cast p2, Ljava/lang/Class;

    .line 11
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    const-string p3, "android.net.Uri"

    invoke-virtual {p3, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_0

    .line 12
    :cond_0
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@Url must be okhttp3.HttpUrl, String, java.net.URI, or android.net.Uri type."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 13
    :cond_1
    :goto_0
    new-instance p2, Lretrofit2/o$p;

    iget-object p3, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    invoke-direct {p2, p3, p1}, Lretrofit2/o$p;-><init>(Ljava/lang/reflect/Method;I)V

    return-object p2

    .line 14
    :cond_2
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    iget-object p3, p0, Lretrofit2/r$a;->n:Ljava/lang/String;

    filled-new-array {p3}, [Ljava/lang/Object;

    move-result-object p3

    const-string p4, "@Url cannot be used with @%s URL"

    invoke-static {p2, p1, p4, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 15
    :cond_3
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "A @Url parameter must not come after a @QueryMap."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 16
    :cond_4
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "A @Url parameter must not come after a @QueryName."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 17
    :cond_5
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "A @Url parameter must not come after a @Query."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 18
    :cond_6
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, v1, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 19
    :cond_7
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "Multiple @Url method annotations found."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 20
    :cond_8
    instance-of v0, p4, Lvd/s;

    if-eqz v0, :cond_e

    .line 21
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 22
    iget-boolean v0, p0, Lretrofit2/r$a;->j:Z

    if-nez v0, :cond_d

    .line 23
    iget-boolean v0, p0, Lretrofit2/r$a;->k:Z

    if-nez v0, :cond_c

    .line 24
    iget-boolean v0, p0, Lretrofit2/r$a;->l:Z

    if-nez v0, :cond_b

    .line 25
    iget-boolean v0, p0, Lretrofit2/r$a;->m:Z

    if-nez v0, :cond_a

    .line 26
    iget-object v0, p0, Lretrofit2/r$a;->r:Ljava/lang/String;

    if-eqz v0, :cond_9

    .line 27
    iput-boolean v3, p0, Lretrofit2/r$a;->i:Z

    .line 28
    check-cast p4, Lvd/s;

    .line 29
    invoke-interface {p4}, Lvd/s;->value()Ljava/lang/String;

    move-result-object v3

    .line 30
    invoke-direct {p0, p1, v3}, Lretrofit2/r$a;->i(ILjava/lang/String;)V

    .line 31
    iget-object v0, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    invoke-virtual {v0, p2, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object v4

    .line 32
    new-instance v0, Lretrofit2/o$k;

    iget-object v1, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    invoke-interface {p4}, Lvd/s;->encoded()Z

    move-result v5

    move v2, p1

    invoke-direct/range {v0 .. v5}, Lretrofit2/o$k;-><init>(Ljava/lang/reflect/Method;ILjava/lang/String;Lretrofit2/f;Z)V

    return-object v0

    .line 33
    :cond_9
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    iget-object p3, p0, Lretrofit2/r$a;->n:Ljava/lang/String;

    filled-new-array {p3}, [Ljava/lang/Object;

    move-result-object p3

    const-string p4, "@Path can only be used with relative url on @%s"

    invoke-static {p2, p1, p4, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 34
    :cond_a
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, v1, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 35
    :cond_b
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "A @Path parameter must not come after a @QueryMap."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 36
    :cond_c
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "A @Path parameter must not come after a @QueryName."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 37
    :cond_d
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "A @Path parameter must not come after a @Query."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 38
    :cond_e
    instance-of v0, p4, Lvd/t;

    const-string v1, "<String>)"

    const-string v5, " must include generic type (e.g., "

    const-class v6, Ljava/lang/Iterable;

    if-eqz v0, :cond_12

    .line 39
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 40
    check-cast p4, Lvd/t;

    .line 41
    invoke-interface {p4}, Lvd/t;->value()Ljava/lang/String;

    move-result-object v0

    .line 42
    invoke-interface {p4}, Lvd/t;->encoded()Z

    move-result p4

    .line 43
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v2

    .line 44
    iput-boolean v3, p0, Lretrofit2/r$a;->j:Z

    .line 45
    invoke-virtual {v6, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_10

    .line 46
    instance-of v3, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz v3, :cond_f

    .line 47
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 48
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p1

    .line 49
    iget-object p2, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 50
    invoke-virtual {p2, p1, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 51
    new-instance p2, Lretrofit2/o$l;

    invoke-direct {p2, v0, p1, p4}, Lretrofit2/o$l;-><init>(Ljava/lang/String;Lretrofit2/f;Z)V

    .line 52
    new-instance p1, Lretrofit2/o$a;

    invoke-direct {p1, p2}, Lretrofit2/o$a;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 53
    :cond_f
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    .line 55
    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 56
    :cond_10
    invoke-virtual {v2}, Ljava/lang/Class;->isArray()Z

    move-result p1

    if-eqz p1, :cond_11

    .line 57
    invoke-virtual {v2}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object p1

    invoke-static {p1}, Lretrofit2/r$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object p1

    .line 58
    iget-object p2, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 59
    invoke-virtual {p2, p1, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 60
    new-instance p2, Lretrofit2/o$l;

    invoke-direct {p2, v0, p1, p4}, Lretrofit2/o$l;-><init>(Ljava/lang/String;Lretrofit2/f;Z)V

    .line 61
    new-instance p1, Lretrofit2/o$b;

    invoke-direct {p1, p2}, Lretrofit2/o$b;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 62
    :cond_11
    iget-object p1, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 63
    invoke-virtual {p1, p2, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 64
    new-instance p2, Lretrofit2/o$l;

    invoke-direct {p2, v0, p1, p4}, Lretrofit2/o$l;-><init>(Ljava/lang/String;Lretrofit2/f;Z)V

    return-object p2

    .line 65
    :cond_12
    instance-of v0, p4, Lvd/v;

    if-eqz v0, :cond_16

    .line 66
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 67
    check-cast p4, Lvd/v;

    .line 68
    invoke-interface {p4}, Lvd/v;->encoded()Z

    move-result p4

    .line 69
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    .line 70
    iput-boolean v3, p0, Lretrofit2/r$a;->k:Z

    .line 71
    invoke-virtual {v6, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-eqz v2, :cond_14

    .line 72
    instance-of v2, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz v2, :cond_13

    .line 73
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 74
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p1

    .line 75
    iget-object p2, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 76
    invoke-virtual {p2, p1, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 77
    new-instance p2, Lretrofit2/o$n;

    invoke-direct {p2, p1, p4}, Lretrofit2/o$n;-><init>(Lretrofit2/f;Z)V

    .line 78
    new-instance p1, Lretrofit2/o$a;

    invoke-direct {p1, p2}, Lretrofit2/o$a;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 79
    :cond_13
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 80
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    .line 81
    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 82
    :cond_14
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    move-result p1

    if-eqz p1, :cond_15

    .line 83
    invoke-virtual {v0}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object p1

    invoke-static {p1}, Lretrofit2/r$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object p1

    .line 84
    iget-object p2, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 85
    invoke-virtual {p2, p1, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 86
    new-instance p2, Lretrofit2/o$n;

    invoke-direct {p2, p1, p4}, Lretrofit2/o$n;-><init>(Lretrofit2/f;Z)V

    .line 87
    new-instance p1, Lretrofit2/o$b;

    invoke-direct {p1, p2}, Lretrofit2/o$b;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 88
    :cond_15
    iget-object p1, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 89
    invoke-virtual {p1, p2, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 90
    new-instance p2, Lretrofit2/o$n;

    invoke-direct {p2, p1, p4}, Lretrofit2/o$n;-><init>(Lretrofit2/f;Z)V

    return-object p2

    .line 91
    :cond_16
    instance-of v0, p4, Lvd/u;

    const-string v7, "Map must include generic types (e.g., Map<String, String>)"

    const-class v8, Ljava/util/Map;

    if-eqz v0, :cond_1a

    .line 92
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 93
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    .line 94
    iput-boolean v3, p0, Lretrofit2/r$a;->l:Z

    .line 95
    invoke-virtual {v8, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_19

    .line 96
    invoke-static {p2, v0, v8}, Lretrofit2/x;->i(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 97
    instance-of v0, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz v0, :cond_18

    .line 98
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 99
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object v0

    if-ne v2, v0, :cond_17

    .line 100
    invoke-static {v3, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 101
    iget-object v0, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 102
    invoke-virtual {v0, p2, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p2

    .line 103
    new-instance p3, Lretrofit2/o$m;

    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    check-cast p4, Lvd/u;

    .line 104
    invoke-interface {p4}, Lvd/u;->encoded()Z

    move-result p4

    invoke-direct {p3, v0, p1, p2, p4}, Lretrofit2/o$m;-><init>(Ljava/lang/reflect/Method;ILretrofit2/f;Z)V

    return-object p3

    .line 105
    :cond_17
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "@QueryMap keys must be of type String: "

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 106
    :cond_18
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, v7, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 107
    :cond_19
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@QueryMap parameter type must be Map."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 108
    :cond_1a
    instance-of v0, p4, Lvd/i;

    if-eqz v0, :cond_1e

    .line 109
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 110
    check-cast p4, Lvd/i;

    .line 111
    invoke-interface {p4}, Lvd/i;->value()Ljava/lang/String;

    move-result-object p4

    .line 112
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    .line 113
    invoke-virtual {v6, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v2

    if-eqz v2, :cond_1c

    .line 114
    instance-of v2, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz v2, :cond_1b

    .line 115
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 116
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p1

    .line 117
    iget-object p2, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 118
    invoke-virtual {p2, p1, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 119
    new-instance p2, Lretrofit2/o$f;

    invoke-direct {p2, p4, p1}, Lretrofit2/o$f;-><init>(Ljava/lang/String;Lretrofit2/f;)V

    .line 120
    new-instance p1, Lretrofit2/o$a;

    invoke-direct {p1, p2}, Lretrofit2/o$a;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 121
    :cond_1b
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    .line 123
    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 124
    :cond_1c
    invoke-virtual {v0}, Ljava/lang/Class;->isArray()Z

    move-result p1

    if-eqz p1, :cond_1d

    .line 125
    invoke-virtual {v0}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object p1

    invoke-static {p1}, Lretrofit2/r$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object p1

    .line 126
    iget-object p2, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 127
    invoke-virtual {p2, p1, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 128
    new-instance p2, Lretrofit2/o$f;

    invoke-direct {p2, p4, p1}, Lretrofit2/o$f;-><init>(Ljava/lang/String;Lretrofit2/f;)V

    .line 129
    new-instance p1, Lretrofit2/o$b;

    invoke-direct {p1, p2}, Lretrofit2/o$b;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 130
    :cond_1d
    iget-object p1, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 131
    invoke-virtual {p1, p2, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 132
    new-instance p2, Lretrofit2/o$f;

    invoke-direct {p2, p4, p1}, Lretrofit2/o$f;-><init>(Ljava/lang/String;Lretrofit2/f;)V

    return-object p2

    .line 133
    :cond_1e
    instance-of v0, p4, Lvd/j;

    if-eqz v0, :cond_23

    .line 134
    const-class p4, Lokhttp3/u;

    if-ne p2, p4, :cond_1f

    .line 135
    new-instance p2, Lretrofit2/o$h;

    iget-object p3, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    invoke-direct {p2, p3, p1}, Lretrofit2/o$h;-><init>(Ljava/lang/reflect/Method;I)V

    return-object p2

    .line 136
    :cond_1f
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 137
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object p4

    .line 138
    invoke-virtual {v8, p4}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_22

    .line 139
    invoke-static {p2, p4, v8}, Lretrofit2/x;->i(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 140
    instance-of p4, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz p4, :cond_21

    .line 141
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 142
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p4

    if-ne v2, p4, :cond_20

    .line 143
    invoke-static {v3, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 144
    iget-object p4, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 145
    invoke-virtual {p4, p2, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p2

    .line 146
    new-instance p3, Lretrofit2/o$g;

    iget-object p4, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    invoke-direct {p3, p4, p1, p2}, Lretrofit2/o$g;-><init>(Ljava/lang/reflect/Method;ILretrofit2/f;)V

    return-object p3

    .line 147
    :cond_20
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "@HeaderMap keys must be of type String: "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 148
    :cond_21
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, v7, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 149
    :cond_22
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@HeaderMap parameter type must be Map."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 150
    :cond_23
    instance-of v0, p4, Lvd/c;

    if-eqz v0, :cond_28

    .line 151
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 152
    iget-boolean v0, p0, Lretrofit2/r$a;->p:Z

    if-eqz v0, :cond_27

    .line 153
    check-cast p4, Lvd/c;

    .line 154
    invoke-interface {p4}, Lvd/c;->value()Ljava/lang/String;

    move-result-object v0

    .line 155
    invoke-interface {p4}, Lvd/c;->encoded()Z

    move-result p4

    .line 156
    iput-boolean v3, p0, Lretrofit2/r$a;->f:Z

    .line 157
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v2

    .line 158
    invoke-virtual {v6, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v3

    if-eqz v3, :cond_25

    .line 159
    instance-of v3, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz v3, :cond_24

    .line 160
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 161
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p1

    .line 162
    iget-object p2, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 163
    invoke-virtual {p2, p1, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 164
    new-instance p2, Lretrofit2/o$d;

    invoke-direct {p2, v0, p1, p4}, Lretrofit2/o$d;-><init>(Ljava/lang/String;Lretrofit2/f;Z)V

    .line 165
    new-instance p1, Lretrofit2/o$a;

    invoke-direct {p1, p2}, Lretrofit2/o$a;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 166
    :cond_24
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    .line 168
    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 169
    :cond_25
    invoke-virtual {v2}, Ljava/lang/Class;->isArray()Z

    move-result p1

    if-eqz p1, :cond_26

    .line 170
    invoke-virtual {v2}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object p1

    invoke-static {p1}, Lretrofit2/r$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object p1

    .line 171
    iget-object p2, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 172
    invoke-virtual {p2, p1, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 173
    new-instance p2, Lretrofit2/o$d;

    invoke-direct {p2, v0, p1, p4}, Lretrofit2/o$d;-><init>(Ljava/lang/String;Lretrofit2/f;Z)V

    .line 174
    new-instance p1, Lretrofit2/o$b;

    invoke-direct {p1, p2}, Lretrofit2/o$b;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 175
    :cond_26
    iget-object p1, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 176
    invoke-virtual {p1, p2, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p1

    .line 177
    new-instance p2, Lretrofit2/o$d;

    invoke-direct {p2, v0, p1, p4}, Lretrofit2/o$d;-><init>(Ljava/lang/String;Lretrofit2/f;Z)V

    return-object p2

    .line 178
    :cond_27
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@Field parameters can only be used with form encoding."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 179
    :cond_28
    instance-of v0, p4, Lvd/d;

    if-eqz v0, :cond_2d

    .line 180
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 181
    iget-boolean v0, p0, Lretrofit2/r$a;->p:Z

    if-eqz v0, :cond_2c

    .line 182
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    .line 183
    invoke-virtual {v8, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_2b

    .line 184
    invoke-static {p2, v0, v8}, Lretrofit2/x;->i(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 185
    instance-of v0, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz v0, :cond_2a

    .line 186
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 187
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object v0

    if-ne v2, v0, :cond_29

    .line 188
    invoke-static {v3, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 189
    iget-object v0, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 190
    invoke-virtual {v0, p2, p3}, Lretrofit2/t;->o(Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p2

    .line 191
    iput-boolean v3, p0, Lretrofit2/r$a;->f:Z

    .line 192
    new-instance p3, Lretrofit2/o$e;

    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    check-cast p4, Lvd/d;

    .line 193
    invoke-interface {p4}, Lvd/d;->encoded()Z

    move-result p4

    invoke-direct {p3, v0, p1, p2, p4}, Lretrofit2/o$e;-><init>(Ljava/lang/reflect/Method;ILretrofit2/f;Z)V

    return-object p3

    .line 194
    :cond_29
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "@FieldMap keys must be of type String: "

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 195
    :cond_2a
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, v7, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 196
    :cond_2b
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@FieldMap parameter type must be Map."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 197
    :cond_2c
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@FieldMap parameters can only be used with form encoding."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 198
    :cond_2d
    instance-of v0, p4, Lvd/q;

    const/4 v9, 0x0

    const-class v10, Lokhttp3/y$c;

    if-eqz v0, :cond_3c

    .line 199
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 200
    iget-boolean v0, p0, Lretrofit2/r$a;->q:Z

    if-eqz v0, :cond_3b

    .line 201
    check-cast p4, Lvd/q;

    .line 202
    iput-boolean v3, p0, Lretrofit2/r$a;->g:Z

    .line 203
    invoke-interface {p4}, Lvd/q;->value()Ljava/lang/String;

    move-result-object v0

    .line 204
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v2

    .line 205
    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_34

    .line 206
    invoke-virtual {v6, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p3

    const-string p4, "@Part annotation must supply a name or use MultipartBody.Part parameter type."

    if-eqz p3, :cond_30

    .line 207
    instance-of p3, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz p3, :cond_2f

    .line 208
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 209
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 210
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object p2

    invoke-virtual {v10, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-eqz p2, :cond_2e

    .line 211
    sget-object p1, Lretrofit2/o$o;->a:Lretrofit2/o$o;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 212
    new-instance p2, Lretrofit2/o$a;

    invoke-direct {p2, p1}, Lretrofit2/o$a;-><init>(Lretrofit2/o;)V

    return-object p2

    .line 213
    :cond_2e
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p4, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 214
    :cond_2f
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 215
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    .line 216
    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 217
    :cond_30
    invoke-virtual {v2}, Ljava/lang/Class;->isArray()Z

    move-result p2

    if-eqz p2, :cond_32

    .line 218
    invoke-virtual {v2}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object p2

    .line 219
    invoke-virtual {v10, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-eqz p2, :cond_31

    .line 220
    sget-object p1, Lretrofit2/o$o;->a:Lretrofit2/o$o;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 221
    new-instance p2, Lretrofit2/o$b;

    invoke-direct {p2, p1}, Lretrofit2/o$b;-><init>(Lretrofit2/o;)V

    return-object p2

    .line 222
    :cond_31
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p4, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 223
    :cond_32
    invoke-virtual {v10, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result p2

    if-eqz p2, :cond_33

    .line 224
    sget-object p1, Lretrofit2/o$o;->a:Lretrofit2/o$o;

    return-object p1

    .line 225
    :cond_33
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p4, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 226
    :cond_34
    const-string v3, "form-data; name=\""

    const-string v7, "\""

    .line 227
    invoke-static {v3, v0, v7}, Landroid/support/v4/media/d;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 228
    invoke-interface {p4}, Lvd/q;->encoding()Ljava/lang/String;

    move-result-object p4

    const-string v3, "Content-Disposition"

    const-string v7, "Content-Transfer-Encoding"

    filled-new-array {v3, v0, v7, p4}, [Ljava/lang/String;

    move-result-object p4

    .line 229
    sget-object v0, Lokhttp3/u;->b:Lokhttp3/u$b;

    invoke-virtual {v0, p4}, Lokhttp3/u$b;->j([Ljava/lang/String;)Lokhttp3/u;

    move-result-object p4

    .line 230
    invoke-virtual {v6, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    const-string v3, "@Part parameters using the MultipartBody.Part must not include a part name in the annotation."

    if-eqz v0, :cond_37

    .line 231
    instance-of v0, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz v0, :cond_36

    .line 232
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 233
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 234
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-nez v0, :cond_35

    .line 235
    iget-object v0, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    iget-object v1, p0, Lretrofit2/r$a;->c:[Ljava/lang/annotation/Annotation;

    .line 236
    invoke-virtual {v0, v9, p2, p3, v1}, Lretrofit2/t;->k(Lretrofit2/f$a;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p2

    .line 237
    new-instance p3, Lretrofit2/o$i;

    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    invoke-direct {p3, v0, p1, p4, p2}, Lretrofit2/o$i;-><init>(Ljava/lang/reflect/Method;ILokhttp3/u;Lretrofit2/f;)V

    .line 238
    new-instance p1, Lretrofit2/o$a;

    invoke-direct {p1, p3}, Lretrofit2/o$a;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 239
    :cond_35
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, v3, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 240
    :cond_36
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 241
    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    .line 242
    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 243
    :cond_37
    invoke-virtual {v2}, Ljava/lang/Class;->isArray()Z

    move-result v0

    if-eqz v0, :cond_39

    .line 244
    invoke-virtual {v2}, Ljava/lang/Class;->getComponentType()Ljava/lang/Class;

    move-result-object p2

    invoke-static {p2}, Lretrofit2/r$a;->a(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object p2

    .line 245
    invoke-virtual {v10, p2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-nez v0, :cond_38

    .line 246
    iget-object v0, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    iget-object v1, p0, Lretrofit2/r$a;->c:[Ljava/lang/annotation/Annotation;

    .line 247
    invoke-virtual {v0, v9, p2, p3, v1}, Lretrofit2/t;->k(Lretrofit2/f$a;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p2

    .line 248
    new-instance p3, Lretrofit2/o$i;

    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    invoke-direct {p3, v0, p1, p4, p2}, Lretrofit2/o$i;-><init>(Ljava/lang/reflect/Method;ILokhttp3/u;Lretrofit2/f;)V

    .line 249
    new-instance p1, Lretrofit2/o$b;

    invoke-direct {p1, p3}, Lretrofit2/o$b;-><init>(Lretrofit2/o;)V

    return-object p1

    .line 250
    :cond_38
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, v3, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 251
    :cond_39
    invoke-virtual {v10, v2}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-nez v0, :cond_3a

    .line 252
    iget-object v0, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    iget-object v1, p0, Lretrofit2/r$a;->c:[Ljava/lang/annotation/Annotation;

    .line 253
    invoke-virtual {v0, v9, p2, p3, v1}, Lretrofit2/t;->k(Lretrofit2/f$a;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p2

    .line 254
    new-instance p3, Lretrofit2/o$i;

    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    invoke-direct {p3, v0, p1, p4, p2}, Lretrofit2/o$i;-><init>(Ljava/lang/reflect/Method;ILokhttp3/u;Lretrofit2/f;)V

    return-object p3

    .line 255
    :cond_3a
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, v3, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 256
    :cond_3b
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@Part parameters can only be used with multipart encoding."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 257
    :cond_3c
    instance-of v0, p4, Lvd/r;

    if-eqz v0, :cond_42

    .line 258
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 259
    iget-boolean v0, p0, Lretrofit2/r$a;->q:Z

    if-eqz v0, :cond_41

    .line 260
    iput-boolean v3, p0, Lretrofit2/r$a;->g:Z

    .line 261
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    .line 262
    invoke-virtual {v8, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v1

    if-eqz v1, :cond_40

    .line 263
    invoke-static {p2, v0, v8}, Lretrofit2/x;->i(Ljava/lang/reflect/Type;Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 264
    instance-of v0, p2, Ljava/lang/reflect/ParameterizedType;

    if-eqz v0, :cond_3f

    .line 265
    check-cast p2, Ljava/lang/reflect/ParameterizedType;

    .line 266
    invoke-static {v4, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object v0

    if-ne v2, v0, :cond_3e

    .line 267
    invoke-static {v3, p2}, Lretrofit2/x;->g(ILjava/lang/reflect/ParameterizedType;)Ljava/lang/reflect/Type;

    move-result-object p2

    .line 268
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v0

    if-nez v0, :cond_3d

    .line 269
    iget-object v0, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    iget-object v1, p0, Lretrofit2/r$a;->c:[Ljava/lang/annotation/Annotation;

    .line 270
    invoke-virtual {v0, v9, p2, p3, v1}, Lretrofit2/t;->k(Lretrofit2/f$a;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p2

    .line 271
    check-cast p4, Lvd/r;

    .line 272
    new-instance p3, Lretrofit2/o$j;

    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    invoke-interface {p4}, Lvd/r;->encoding()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, v0, p1, p2, p4}, Lretrofit2/o$j;-><init>(Ljava/lang/reflect/Method;ILretrofit2/f;Ljava/lang/String;)V

    return-object p3

    .line 273
    :cond_3d
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@PartMap values cannot be MultipartBody.Part. Use @Part List<Part> or a different value type instead."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 274
    :cond_3e
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "@PartMap keys must be of type String: "

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 275
    :cond_3f
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-array p3, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, v7, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 276
    :cond_40
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@PartMap parameter type must be Map."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 277
    :cond_41
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@PartMap parameters can only be used with multipart encoding."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 278
    :cond_42
    instance-of v0, p4, Lvd/a;

    if-eqz v0, :cond_45

    .line 279
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 280
    iget-boolean p4, p0, Lretrofit2/r$a;->p:Z

    if-nez p4, :cond_44

    iget-boolean p4, p0, Lretrofit2/r$a;->q:Z

    if-nez p4, :cond_44

    .line 281
    iget-boolean p4, p0, Lretrofit2/r$a;->h:Z

    if-nez p4, :cond_43

    .line 282
    :try_start_0
    iget-object p4, p0, Lretrofit2/r$a;->a:Lretrofit2/t;

    iget-object v0, p0, Lretrofit2/r$a;->c:[Ljava/lang/annotation/Annotation;

    .line 283
    invoke-virtual {p4, v9, p2, p3, v0}, Lretrofit2/t;->k(Lretrofit2/f$a;Ljava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;[Ljava/lang/annotation/Annotation;)Lretrofit2/f;

    move-result-object p2
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 284
    iput-boolean v3, p0, Lretrofit2/r$a;->h:Z

    .line 285
    new-instance p3, Lretrofit2/o$c;

    iget-object p4, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    invoke-direct {p3, p4, p1, p2}, Lretrofit2/o$c;-><init>(Ljava/lang/reflect/Method;ILretrofit2/f;)V

    return-object p3

    :catch_0
    move-exception v0

    move-object p3, v0

    .line 286
    iget-object p4, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string v0, "Unable to create @Body converter for %s"

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-static {p4, p3, p1, v0, p2}, Lretrofit2/x;->p(Ljava/lang/reflect/Method;Ljava/lang/Throwable;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 287
    :cond_43
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "Multiple @Body method annotations found."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 288
    :cond_44
    iget-object p2, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    const-string p3, "@Body parameters cannot be used with form or multi-part encoding."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-static {p2, p1, p3, p4}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    .line 289
    :cond_45
    instance-of p3, p4, Lvd/x;

    if-eqz p3, :cond_49

    .line 290
    invoke-direct {p0, p1, p2}, Lretrofit2/r$a;->j(ILjava/lang/reflect/Type;)V

    .line 291
    invoke-static {p2}, Lretrofit2/x;->h(Ljava/lang/reflect/Type;)Ljava/lang/Class;

    move-result-object p2

    add-int/lit8 p3, p1, -0x1

    :goto_1
    if-ltz p3, :cond_48

    .line 292
    iget-object p4, p0, Lretrofit2/r$a;->v:[Lretrofit2/o;

    aget-object p4, p4, p3

    .line 293
    instance-of v0, p4, Lretrofit2/o$q;

    if-eqz v0, :cond_47

    check-cast p4, Lretrofit2/o$q;

    iget-object p4, p4, Lretrofit2/o$q;->a:Ljava/lang/Class;

    .line 294
    invoke-virtual {p4, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-nez p4, :cond_46

    goto :goto_2

    .line 295
    :cond_46
    iget-object p4, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "@Tag type "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 296
    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " is duplicate of parameter #"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/2addr p3, v3

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, " and would always overwrite its value."

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    new-array p3, v4, [Ljava/lang/Object;

    .line 297
    invoke-static {p4, p1, p2, p3}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    move-result-object p1

    throw p1

    :cond_47
    :goto_2
    add-int/lit8 p3, p3, -0x1

    goto :goto_1

    .line 298
    :cond_48
    new-instance p1, Lretrofit2/o$q;

    invoke-direct {p1, p2}, Lretrofit2/o$q;-><init>(Ljava/lang/Class;)V

    return-object p1

    :cond_49
    return-object v9
.end method

.method static h(Ljava/lang/String;)Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lretrofit2/r$a;->y:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {v0, p0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 6
    move-result-object p0

    .line 7
    new-instance v0, Ljava/util/LinkedHashSet;

    .line 9
    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    .line 12
    :goto_0
    invoke-virtual {p0}, Ljava/util/regex/Matcher;->find()Z

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_0

    .line 18
    const/4 v1, 0x1

    .line 19
    invoke-virtual {p0, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    .line 22
    move-result-object v1

    .line 23
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    return-object v0
.end method

.method private i(ILjava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lretrofit2/r$a;->z:Ljava/util/regex/Pattern;

    .line 3
    invoke-virtual {v0, p2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Ljava/util/regex/Matcher;->matches()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_1

    .line 13
    iget-object v0, p0, Lretrofit2/r$a;->u:Ljava/util/Set;

    .line 15
    invoke-interface {v0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 18
    move-result v0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    return-void

    .line 22
    :cond_0
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 24
    iget-object v1, p0, Lretrofit2/r$a;->r:Ljava/lang/String;

    .line 26
    filled-new-array {v1, p2}, [Ljava/lang/Object;

    .line 29
    move-result-object p2

    .line 30
    const-string v1, "URL \"%s\" does not contain \"{%s}\"."

    .line 32
    invoke-static {v0, p1, v1, p2}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 35
    move-result-object p1

    .line 36
    throw p1

    .line 37
    :cond_1
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 39
    sget-object v1, Lretrofit2/r$a;->y:Ljava/util/regex/Pattern;

    .line 41
    invoke-virtual {v1}, Ljava/util/regex/Pattern;->pattern()Ljava/lang/String;

    .line 44
    move-result-object v1

    .line 45
    filled-new-array {v1, p2}, [Ljava/lang/Object;

    .line 48
    move-result-object p2

    .line 49
    const-string v1, "@Path parameter name must match %s. Found: %s"

    .line 51
    invoke-static {v0, p1, v1, p2}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 54
    move-result-object p1

    .line 55
    throw p1
.end method

.method private j(ILjava/lang/reflect/Type;)V
    .locals 2

    .prologue
    .line 1
    invoke-static {p2}, Lretrofit2/x;->j(Ljava/lang/reflect/Type;)Z

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 10
    const-string v1, "Parameter type must not include a type variable or wildcard: %s"

    .line 12
    filled-new-array {p2}, [Ljava/lang/Object;

    .line 15
    move-result-object p2

    .line 16
    invoke-static {v0, p1, v1, p2}, Lretrofit2/x;->o(Ljava/lang/reflect/Method;ILjava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 19
    move-result-object p1

    .line 20
    throw p1
.end method


# virtual methods
.method b()Lretrofit2/r;
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Lretrofit2/r$a;->c:[Ljava/lang/annotation/Annotation;

    .line 3
    array-length v1, v0

    .line 4
    const/4 v2, 0x0

    .line 5
    move v3, v2

    .line 6
    :goto_0
    if-ge v3, v1, :cond_0

    .line 8
    aget-object v4, v0, v3

    .line 10
    invoke-direct {p0, v4}, Lretrofit2/r$a;->e(Ljava/lang/annotation/Annotation;)V

    .line 13
    add-int/lit8 v3, v3, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    iget-object v0, p0, Lretrofit2/r$a;->n:Ljava/lang/String;

    .line 18
    const/4 v1, 0x0

    .line 19
    if-eqz v0, :cond_e

    .line 21
    iget-boolean v0, p0, Lretrofit2/r$a;->o:Z

    .line 23
    if-nez v0, :cond_3

    .line 25
    iget-boolean v0, p0, Lretrofit2/r$a;->q:Z

    .line 27
    if-nez v0, :cond_2

    .line 29
    iget-boolean v0, p0, Lretrofit2/r$a;->p:Z

    .line 31
    if-nez v0, :cond_1

    .line 33
    goto :goto_1

    .line 34
    :cond_1
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 36
    new-array v2, v2, [Ljava/lang/Object;

    .line 38
    const-string v3, "FormUrlEncoded can only be specified on HTTP methods with request body (e.g., @POST)."

    .line 40
    invoke-static {v0, v1, v3, v2}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 43
    move-result-object v0

    .line 44
    throw v0

    .line 45
    :cond_2
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 47
    new-array v2, v2, [Ljava/lang/Object;

    .line 49
    const-string v3, "Multipart can only be specified on HTTP methods with request body (e.g., @POST)."

    .line 51
    invoke-static {v0, v1, v3, v2}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 54
    move-result-object v0

    .line 55
    throw v0

    .line 56
    :cond_3
    :goto_1
    iget-object v0, p0, Lretrofit2/r$a;->d:[[Ljava/lang/annotation/Annotation;

    .line 58
    array-length v0, v0

    .line 59
    new-array v3, v0, [Lretrofit2/o;

    .line 61
    iput-object v3, p0, Lretrofit2/r$a;->v:[Lretrofit2/o;

    .line 63
    add-int/lit8 v3, v0, -0x1

    .line 65
    move v4, v2

    .line 66
    :goto_2
    if-ge v4, v0, :cond_5

    .line 68
    iget-object v5, p0, Lretrofit2/r$a;->v:[Lretrofit2/o;

    .line 70
    iget-object v6, p0, Lretrofit2/r$a;->e:[Ljava/lang/reflect/Type;

    .line 72
    aget-object v6, v6, v4

    .line 74
    iget-object v7, p0, Lretrofit2/r$a;->d:[[Ljava/lang/annotation/Annotation;

    .line 76
    aget-object v7, v7, v4

    .line 78
    if-ne v4, v3, :cond_4

    .line 80
    const/4 v8, 0x1

    .line 81
    goto :goto_3

    .line 82
    :cond_4
    move v8, v2

    .line 83
    :goto_3
    invoke-direct {p0, v4, v6, v7, v8}, Lretrofit2/r$a;->f(ILjava/lang/reflect/Type;[Ljava/lang/annotation/Annotation;Z)Lretrofit2/o;

    .line 86
    move-result-object v6

    .line 87
    aput-object v6, v5, v4

    .line 89
    add-int/lit8 v4, v4, 0x1

    .line 91
    goto :goto_2

    .line 92
    :cond_5
    iget-object v0, p0, Lretrofit2/r$a;->r:Ljava/lang/String;

    .line 94
    if-nez v0, :cond_7

    .line 96
    iget-boolean v0, p0, Lretrofit2/r$a;->m:Z

    .line 98
    if-eqz v0, :cond_6

    .line 100
    goto :goto_4

    .line 101
    :cond_6
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 103
    iget-object v2, p0, Lretrofit2/r$a;->n:Ljava/lang/String;

    .line 105
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 108
    move-result-object v2

    .line 109
    const-string v3, "Missing either @%s URL or @Url parameter."

    .line 111
    invoke-static {v0, v1, v3, v2}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 114
    move-result-object v0

    .line 115
    throw v0

    .line 116
    :cond_7
    :goto_4
    iget-boolean v0, p0, Lretrofit2/r$a;->p:Z

    .line 118
    if-nez v0, :cond_9

    .line 120
    iget-boolean v3, p0, Lretrofit2/r$a;->q:Z

    .line 122
    if-nez v3, :cond_9

    .line 124
    iget-boolean v3, p0, Lretrofit2/r$a;->o:Z

    .line 126
    if-nez v3, :cond_9

    .line 128
    iget-boolean v3, p0, Lretrofit2/r$a;->h:Z

    .line 130
    if-nez v3, :cond_8

    .line 132
    goto :goto_5

    .line 133
    :cond_8
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 135
    new-array v2, v2, [Ljava/lang/Object;

    .line 137
    const-string v3, "Non-body HTTP method cannot contain @Body."

    .line 139
    invoke-static {v0, v1, v3, v2}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 142
    move-result-object v0

    .line 143
    throw v0

    .line 144
    :cond_9
    :goto_5
    if-eqz v0, :cond_b

    .line 146
    iget-boolean v0, p0, Lretrofit2/r$a;->f:Z

    .line 148
    if-eqz v0, :cond_a

    .line 150
    goto :goto_6

    .line 151
    :cond_a
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 153
    new-array v2, v2, [Ljava/lang/Object;

    .line 155
    const-string v3, "Form-encoded method must contain at least one @Field."

    .line 157
    invoke-static {v0, v1, v3, v2}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 160
    move-result-object v0

    .line 161
    throw v0

    .line 162
    :cond_b
    :goto_6
    iget-boolean v0, p0, Lretrofit2/r$a;->q:Z

    .line 164
    if-eqz v0, :cond_d

    .line 166
    iget-boolean v0, p0, Lretrofit2/r$a;->g:Z

    .line 168
    if-eqz v0, :cond_c

    .line 170
    goto :goto_7

    .line 171
    :cond_c
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 173
    new-array v2, v2, [Ljava/lang/Object;

    .line 175
    const-string v3, "Multipart method must contain at least one @Part."

    .line 177
    invoke-static {v0, v1, v3, v2}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 180
    move-result-object v0

    .line 181
    throw v0

    .line 182
    :cond_d
    :goto_7
    new-instance v0, Lretrofit2/r;

    .line 184
    invoke-direct {v0, p0}, Lretrofit2/r;-><init>(Lretrofit2/r$a;)V

    .line 187
    return-object v0

    .line 188
    :cond_e
    iget-object v0, p0, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 190
    new-array v2, v2, [Ljava/lang/Object;

    .line 192
    const-string v3, "HTTP method annotation is required (e.g., @GET, @POST, etc.)."

    .line 194
    invoke-static {v0, v1, v3, v2}, Lretrofit2/x;->n(Ljava/lang/reflect/Method;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/RuntimeException;

    .line 197
    move-result-object v0

    .line 198
    throw v0
.end method
