.class public Lcom/google/crypto/tink/hybrid/internal/t;
.super Ljava/lang/Object;
.source "HpkeKemPrivateKey.java"


# annotations
.annotation runtime Ly5/j;
.end annotation


# instance fields
.field private final a:Lx5/a;

.field private final b:Lx5/a;


# direct methods
.method public constructor <init>(Lx5/a;Lx5/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "serializedPrivate",
            "serializedPublic"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/crypto/tink/hybrid/internal/t;->a:Lx5/a;

    .line 6
    iput-object p2, p0, Lcom/google/crypto/tink/hybrid/internal/t;->b:Lx5/a;

    .line 8
    return-void
.end method


# virtual methods
.method a()Lx5/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/hybrid/internal/t;->a:Lx5/a;

    .line 3
    return-object v0
.end method

.method b()Lx5/a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/hybrid/internal/t;->b:Lx5/a;

    .line 3
    return-object v0
.end method
