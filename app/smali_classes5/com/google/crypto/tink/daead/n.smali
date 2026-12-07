.class public final Lcom/google/crypto/tink/daead/n;
.super Ljava/lang/Object;
.source "DeterministicAeadKeyTemplates.java"


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field public static final a:Lcom/google/crypto/tink/proto/m5;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x40

    .line 3
    invoke-static {v0}, Lcom/google/crypto/tink/daead/n;->a(I)Lcom/google/crypto/tink/proto/m5;

    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lcom/google/crypto/tink/daead/n;->a:Lcom/google/crypto/tink/proto/m5;

    .line 9
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(I)Lcom/google/crypto/tink/proto/m5;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "keySize"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/proto/f1;->X9()Lcom/google/crypto/tink/proto/f1$b;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/f1$b;->s9(I)Lcom/google/crypto/tink/proto/f1$b;

    .line 8
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 11
    move-result-object p0

    .line 12
    check-cast p0, Lcom/google/crypto/tink/proto/f1;

    .line 14
    invoke-static {}, Lcom/google/crypto/tink/proto/m5;->ca()Lcom/google/crypto/tink/proto/m5$b;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/a;->z1()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 21
    move-result-object p0

    .line 22
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/m5$b;->x9(Lcom/google/crypto/tink/shaded/protobuf/u;)Lcom/google/crypto/tink/proto/m5$b;

    .line 25
    invoke-static {}, Lcom/google/crypto/tink/daead/g;->g()Ljava/lang/String;

    .line 28
    const-string p0, "type.googleapis.com/google.crypto.tink.AesSivKey"

    .line 30
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/m5$b;->v9(Ljava/lang/String;)Lcom/google/crypto/tink/proto/m5$b;

    .line 33
    sget-object p0, Lcom/google/crypto/tink/proto/e6;->TINK:Lcom/google/crypto/tink/proto/e6;

    .line 35
    invoke-virtual {v0, p0}, Lcom/google/crypto/tink/proto/m5$b;->t9(Lcom/google/crypto/tink/proto/e6;)Lcom/google/crypto/tink/proto/m5$b;

    .line 38
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/k1$b;->c9()Lcom/google/crypto/tink/shaded/protobuf/k1;

    .line 41
    move-result-object p0

    .line 42
    check-cast p0, Lcom/google/crypto/tink/proto/m5;

    .line 44
    return-object p0
.end method
