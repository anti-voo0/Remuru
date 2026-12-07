.class final Lretrofit2/r;
.super Ljava/lang/Object;
.source "RequestFactory.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lretrofit2/r$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/reflect/Method;

.field private final b:Lokhttp3/v;

.field final c:Ljava/lang/String;

.field private final d:Ljava/lang/String;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private final e:Lokhttp3/u;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private final f:Lokhttp3/x;
    .annotation runtime Ltb/h;
    .end annotation
.end field

.field private final g:Z

.field private final h:Z

.field private final i:Z

.field private final j:[Lretrofit2/o;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lretrofit2/o<",
            "*>;"
        }
    .end annotation
.end field

.field final k:Z


# direct methods
.method constructor <init>(Lretrofit2/r$a;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget-object v0, p1, Lretrofit2/r$a;->b:Ljava/lang/reflect/Method;

    .line 6
    iput-object v0, p0, Lretrofit2/r;->a:Ljava/lang/reflect/Method;

    .line 8
    iget-object v0, p1, Lretrofit2/r$a;->a:Lretrofit2/t;

    .line 10
    iget-object v0, v0, Lretrofit2/t;->c:Lokhttp3/v;

    .line 12
    iput-object v0, p0, Lretrofit2/r;->b:Lokhttp3/v;

    .line 14
    iget-object v0, p1, Lretrofit2/r$a;->n:Ljava/lang/String;

    .line 16
    iput-object v0, p0, Lretrofit2/r;->c:Ljava/lang/String;

    .line 18
    iget-object v0, p1, Lretrofit2/r$a;->r:Ljava/lang/String;

    .line 20
    iput-object v0, p0, Lretrofit2/r;->d:Ljava/lang/String;

    .line 22
    iget-object v0, p1, Lretrofit2/r$a;->s:Lokhttp3/u;

    .line 24
    iput-object v0, p0, Lretrofit2/r;->e:Lokhttp3/u;

    .line 26
    iget-object v0, p1, Lretrofit2/r$a;->t:Lokhttp3/x;

    .line 28
    iput-object v0, p0, Lretrofit2/r;->f:Lokhttp3/x;

    .line 30
    iget-boolean v0, p1, Lretrofit2/r$a;->o:Z

    .line 32
    iput-boolean v0, p0, Lretrofit2/r;->g:Z

    .line 34
    iget-boolean v0, p1, Lretrofit2/r$a;->p:Z

    .line 36
    iput-boolean v0, p0, Lretrofit2/r;->h:Z

    .line 38
    iget-boolean v0, p1, Lretrofit2/r$a;->q:Z

    .line 40
    iput-boolean v0, p0, Lretrofit2/r;->i:Z

    .line 42
    iget-object v0, p1, Lretrofit2/r$a;->v:[Lretrofit2/o;

    .line 44
    iput-object v0, p0, Lretrofit2/r;->j:[Lretrofit2/o;

    .line 46
    iget-boolean p1, p1, Lretrofit2/r$a;->w:Z

    .line 48
    iput-boolean p1, p0, Lretrofit2/r;->k:Z

    .line 50
    return-void
.end method

.method static b(Lretrofit2/t;Ljava/lang/reflect/Method;)Lretrofit2/r;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lretrofit2/r$a;

    .line 3
    invoke-direct {v0, p0, p1}, Lretrofit2/r$a;-><init>(Lretrofit2/t;Ljava/lang/reflect/Method;)V

    .line 6
    invoke-virtual {v0}, Lretrofit2/r$a;->b()Lretrofit2/r;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method a([Ljava/lang/Object;)Lokhttp3/d0;
    .locals 12
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lretrofit2/r;->j:[Lretrofit2/o;

    .line 3
    array-length v1, p1

    .line 4
    array-length v2, v0

    .line 5
    if-ne v1, v2, :cond_2

    .line 7
    new-instance v3, Lretrofit2/q;

    .line 9
    iget-object v4, p0, Lretrofit2/r;->c:Ljava/lang/String;

    .line 11
    iget-object v5, p0, Lretrofit2/r;->b:Lokhttp3/v;

    .line 13
    iget-object v6, p0, Lretrofit2/r;->d:Ljava/lang/String;

    .line 15
    iget-object v7, p0, Lretrofit2/r;->e:Lokhttp3/u;

    .line 17
    iget-object v8, p0, Lretrofit2/r;->f:Lokhttp3/x;

    .line 19
    iget-boolean v9, p0, Lretrofit2/r;->g:Z

    .line 21
    iget-boolean v10, p0, Lretrofit2/r;->h:Z

    .line 23
    iget-boolean v11, p0, Lretrofit2/r;->i:Z

    .line 25
    invoke-direct/range {v3 .. v11}, Lretrofit2/q;-><init>(Ljava/lang/String;Lokhttp3/v;Ljava/lang/String;Lokhttp3/u;Lokhttp3/x;ZZZ)V

    .line 28
    iget-boolean v2, p0, Lretrofit2/r;->k:Z

    .line 30
    if-eqz v2, :cond_0

    .line 32
    add-int/lit8 v1, v1, -0x1

    .line 34
    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    .line 36
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 39
    const/4 v4, 0x0

    .line 40
    :goto_0
    if-ge v4, v1, :cond_1

    .line 42
    aget-object v5, p1, v4

    .line 44
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 47
    aget-object v5, v0, v4

    .line 49
    aget-object v6, p1, v4

    .line 51
    invoke-virtual {v5, v3, v6}, Lretrofit2/o;->a(Lretrofit2/q;Ljava/lang/Object;)V

    .line 54
    add-int/lit8 v4, v4, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    invoke-virtual {v3}, Lretrofit2/q;->k()Lokhttp3/d0$a;

    .line 60
    move-result-object p1

    .line 61
    new-instance v0, Lretrofit2/k;

    .line 63
    iget-object v1, p0, Lretrofit2/r;->a:Ljava/lang/reflect/Method;

    .line 65
    invoke-direct {v0, v1, v2}, Lretrofit2/k;-><init>(Ljava/lang/reflect/Method;Ljava/util/List;)V

    .line 68
    const-class v1, Lretrofit2/k;

    .line 70
    invoke-virtual {p1, v1, v0}, Lokhttp3/d0$a;->z(Ljava/lang/Class;Ljava/lang/Object;)Lokhttp3/d0$a;

    .line 73
    move-result-object p1

    .line 74
    invoke-virtual {p1}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    .line 77
    move-result-object p1

    .line 78
    return-object p1

    .line 79
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 81
    const-string v2, "Argument count ("

    .line 83
    const-string v3, ") doesn\'t match expected count ("

    .line 85
    invoke-static {v2, v1, v3}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    move-result-object v1

    .line 89
    array-length v0, v0

    .line 90
    const-string v2, ")"

    .line 92
    invoke-static {v1, v0, v2}, Landroid/support/v4/media/b;->a(Ljava/lang/StringBuilder;ILjava/lang/String;)Ljava/lang/String;

    .line 95
    move-result-object v0

    .line 96
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 99
    throw p1
.end method
