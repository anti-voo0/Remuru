.class public final Lcom/google/crypto/tink/aead/l;
.super Lcom/google/crypto/tink/aead/g;
.source "AesCtrHmacAeadKey.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/crypto/tink/aead/l$b;
    }
.end annotation


# instance fields
.field private final a:Lcom/google/crypto/tink/aead/r;

.field private final b:Lx5/c;

.field private final c:Lx5/c;

.field private final d:Lx5/a;

.field private final e:Ljava/lang/Integer;
    .annotation runtime Ltb/h;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/google/crypto/tink/aead/r;Lx5/c;Lx5/c;Lx5/a;Ljava/lang/Integer;)V
    .locals 0
    .param p5    # Ljava/lang/Integer;
        .annotation runtime Ltb/h;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "parameters",
            "aesKeyBytes",
            "hmacKeyBytes",
            "outputPrefix",
            "idRequirement"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Lcom/google/crypto/tink/aead/g;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/google/crypto/tink/aead/l;->a:Lcom/google/crypto/tink/aead/r;

    .line 4
    iput-object p2, p0, Lcom/google/crypto/tink/aead/l;->b:Lx5/c;

    .line 5
    iput-object p3, p0, Lcom/google/crypto/tink/aead/l;->c:Lx5/c;

    .line 6
    iput-object p4, p0, Lcom/google/crypto/tink/aead/l;->d:Lx5/a;

    .line 7
    iput-object p5, p0, Lcom/google/crypto/tink/aead/l;->e:Ljava/lang/Integer;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/crypto/tink/aead/r;Lx5/c;Lx5/c;Lx5/a;Ljava/lang/Integer;Lcom/google/crypto/tink/aead/l$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Lcom/google/crypto/tink/aead/l;-><init>(Lcom/google/crypto/tink/aead/r;Lx5/c;Lx5/c;Lx5/a;Ljava/lang/Integer;)V

    return-void
.end method

.method public static f()Lcom/google/crypto/tink/aead/l$b;
    .locals 2
    .annotation build Ly5/t;
        allowedOnPath = ".*Test\\.java"
        allowlistAnnotations = {
            Lcom/google/crypto/tink/a;
        }
        explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey"
        link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/crypto/tink/aead/l$b;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/google/crypto/tink/aead/l$b;-><init>(Lcom/google/crypto/tink/aead/l$a;)V

    .line 7
    return-object v0
.end method


# virtual methods
.method public a(Lcom/google/crypto/tink/x0;)Z
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "o"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Lcom/google/crypto/tink/aead/l;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return v1

    .line 7
    :cond_0
    check-cast p1, Lcom/google/crypto/tink/aead/l;

    .line 9
    iget-object v0, p1, Lcom/google/crypto/tink/aead/l;->a:Lcom/google/crypto/tink/aead/r;

    .line 11
    iget-object v2, p0, Lcom/google/crypto/tink/aead/l;->a:Lcom/google/crypto/tink/aead/r;

    .line 13
    invoke-virtual {v0, v2}, Lcom/google/crypto/tink/aead/r;->equals(Ljava/lang/Object;)Z

    .line 16
    move-result v0

    .line 17
    if-eqz v0, :cond_1

    .line 19
    iget-object v0, p1, Lcom/google/crypto/tink/aead/l;->b:Lx5/c;

    .line 21
    iget-object v2, p0, Lcom/google/crypto/tink/aead/l;->b:Lx5/c;

    .line 23
    invoke-virtual {v0, v2}, Lx5/c;->b(Lx5/c;)Z

    .line 26
    move-result v0

    .line 27
    if-eqz v0, :cond_1

    .line 29
    iget-object v0, p1, Lcom/google/crypto/tink/aead/l;->c:Lx5/c;

    .line 31
    iget-object v2, p0, Lcom/google/crypto/tink/aead/l;->c:Lx5/c;

    .line 33
    invoke-virtual {v0, v2}, Lx5/c;->b(Lx5/c;)Z

    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 39
    iget-object p1, p1, Lcom/google/crypto/tink/aead/l;->e:Ljava/lang/Integer;

    .line 41
    iget-object v0, p0, Lcom/google/crypto/tink/aead/l;->e:Ljava/lang/Integer;

    .line 43
    invoke-static {p1, v0}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    move-result p1

    .line 47
    if-eqz p1, :cond_1

    .line 49
    const/4 p1, 0x1

    .line 50
    return p1

    .line 51
    :cond_1
    return v1
.end method

.method public b()Ljava/lang/Integer;
    .locals 1
    .annotation runtime Ltb/h;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/l;->e:Ljava/lang/Integer;

    .line 3
    return-object v0
.end method

.method public c()Lcom/google/crypto/tink/o1;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/l;->a:Lcom/google/crypto/tink/aead/r;

    .line 3
    return-object v0
.end method

.method public d()Lx5/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/l;->d:Lx5/a;

    .line 3
    return-object v0
.end method

.method public e()Lcom/google/crypto/tink/aead/i;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/l;->a:Lcom/google/crypto/tink/aead/r;

    .line 3
    return-object v0
.end method

.method public g()Lx5/c;
    .locals 1
    .annotation build Ly5/t;
        allowedOnPath = ".*Test\\.java"
        allowlistAnnotations = {
            Lcom/google/crypto/tink/a;
        }
        explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey"
        link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/l;->b:Lx5/c;

    .line 3
    return-object v0
.end method

.method public i()Lx5/c;
    .locals 1
    .annotation build Ly5/t;
        allowedOnPath = ".*Test\\.java"
        allowlistAnnotations = {
            Lcom/google/crypto/tink/a;
        }
        explanation = "Accessing parts of keys can produce unexpected incompatibilities, annotate the function with @AccessesPartialKey"
        link = "https://developers.google.com/tink/design/access_control#accessing_partial_keys"
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/l;->c:Lx5/c;

    .line 3
    return-object v0
.end method

.method public j()Lcom/google/crypto/tink/aead/r;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/aead/l;->a:Lcom/google/crypto/tink/aead/r;

    .line 3
    return-object v0
.end method
