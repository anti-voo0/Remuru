.class public Lcom/google/crypto/tink/prf/internal/p;
.super Ljava/lang/Object;
.source "LegacyFullPrf.java"

# interfaces
.implements Lcom/google/crypto/tink/prf/z;


# annotations
.annotation runtime Ly5/j;
.end annotation


# instance fields
.field private final a:Lcom/google/crypto/tink/prf/z;


# direct methods
.method private constructor <init>(Lcom/google/crypto/tink/prf/z;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rawPrf"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/prf/internal/p;->a:Lcom/google/crypto/tink/prf/z;

    .line 6
    return-void
.end method

.method public static b(Lcom/google/crypto/tink/internal/s;)Lcom/google/crypto/tink/prf/z;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "key"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/u0;->a()Lcom/google/crypto/tink/w1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/internal/s;->f(Lcom/google/crypto/tink/w1;)Lcom/google/crypto/tink/internal/q0;

    .line 8
    move-result-object p0

    .line 9
    invoke-static {}, Lcom/google/crypto/tink/proto/j5;->ca()Lcom/google/crypto/tink/proto/j5$b;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->f()Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/j5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/j5$b;

    .line 20
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->g()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 23
    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/google/crypto/tink/proto/j5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/j5$b;

    .line 27
    invoke-virtual {p0}, Lcom/google/crypto/tink/internal/q0;->d()Lcom/google/crypto/tink/proto/j5$c;

    .line 30
    move-result-object p0

    .line 31
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/j5$b;->t9(Lcom/google/crypto/tink/proto/j5$c;)Lcom/google/crypto/tink/proto/j5$b;

    .line 34
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 37
    move-result-object p0

    .line 38
    check-cast p0, Lcom/google/crypto/tink/proto/j5;

    .line 40
    new-instance v0, Lcom/google/crypto/tink/prf/internal/p;

    .line 42
    const-class v1, Lcom/google/crypto/tink/prf/z;

    .line 44
    invoke-static {p0, v1}, Lcom/google/crypto/tink/u1;->g(Lcom/google/crypto/tink/proto/j5;Ljava/lang/Class;)Ljava/lang/Object;

    .line 47
    move-result-object p0

    .line 48
    check-cast p0, Lcom/google/crypto/tink/prf/z;

    .line 50
    invoke-direct {v0, p0}, Lcom/google/crypto/tink/prf/internal/p;-><init>(Lcom/google/crypto/tink/prf/z;)V

    .line 53
    return-object v0
.end method


# virtual methods
.method public a([BI)[B
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "input",
            "outputLength"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/security/GeneralSecurityException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/prf/internal/p;->a:Lcom/google/crypto/tink/prf/z;

    .line 3
    invoke-interface {v0, p1, p2}, Lcom/google/crypto/tink/prf/z;->a([BI)[B

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
